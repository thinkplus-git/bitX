# Database Design Document

## Government Enterprise Multi-Tenant Platform

**Document ID:** DB-001
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft
**Parent Document:** SAD-001, HLD-001

---

## 1. Introduction

### 1.1 Purpose
This document defines the database design for the Government Enterprise Multi-Tenant Platform, covering both the relational database (PostgreSQL) and graph database (JanusGraph) architectures.

### 1.2 Scope
- PostgreSQL schema design with multi-tenant isolation
- JanusGraph graph model design
- Data synchronization between databases
- Indexing and performance optimization
- Security and access control

### 1.3 Design Principles

| Principle | Description |
|-----------|-------------|
| **Schema-per-Tenant** | Each tenant has isolated schema in PostgreSQL |
| **Row Level Security** | Additional RLS policies for defense in depth |
| **CQRS** | Write to PostgreSQL, read from JanusGraph for hierarchy queries |
| **Event Sourcing** | State changes published to Pulsar for sync |
| **Soft Deletes** | Records marked as deleted, not physically removed |
| **Audit Trail** | All changes tracked with timestamp and user |

---

## 2. PostgreSQL Database Design

### 2.1 Multi-Tenant Architecture

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        PostgreSQL Instance                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  Schema: platform_admin                                              │   │
│  │  ─────────────────────                                               │   │
│  │  • tenants              (Tenant registry)                            │   │
│  │  • platform_users       (Platform administrators)                    │   │
│  │  • licenses             (Tenant licenses)                            │   │
│  │  • platform_audit_logs  (Cross-tenant audit)                         │   │
│  │  • system_config        (Platform configuration)                     │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐            │
│  │ Schema:         │  │ Schema:         │  │ Schema:         │            │
│  │ tenant_mof      │  │ tenant_moe      │  │ tenant_moh      │  ...       │
│  │                 │  │                 │  │                 │            │
│  │ • users         │  │ • users         │  │ • users         │            │
│  │ • organizations │  │ • organizations │  │ • organizations │            │
│  │ • roles         │  │ • roles         │  │ • roles         │            │
│  │ • permissions   │  │ • permissions   │  │ • permissions   │            │
│  │ • requests      │  │ • requests      │  │ • requests      │            │
│  │ • workflows     │  │ • workflows     │  │ • workflows     │            │
│  │ • documents     │  │ • documents     │  │ • documents     │            │
│  │ • audit_logs    │  │ • audit_logs    │  │ • audit_logs    │            │
│  │ • ...           │  │ • ...           │  │ • ...           │            │
│  │                 │  │                 │  │                 │            │
│  │ [RLS ENABLED]   │  │ [RLS ENABLED]   │  │ [RLS ENABLED]   │            │
│  └─────────────────┘  └─────────────────┘  └─────────────────┘            │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 2.2 Platform Admin Schema

#### 2.2.1 tenants

```sql
CREATE TABLE platform_admin.tenants (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code            VARCHAR(50) UNIQUE NOT NULL,
    name            VARCHAR(255) NOT NULL,
    name_ar         VARCHAR(255),
    description     TEXT,
    domain          VARCHAR(255) UNIQUE,
    status          VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    tier            VARCHAR(20) NOT NULL DEFAULT 'STANDARD',
    config          JSONB DEFAULT '{}',
    license_id      UUID REFERENCES platform_admin.licenses(id),
    max_users       INTEGER DEFAULT 100,
    max_storage_gb  INTEGER DEFAULT 10,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      UUID,
    updated_by      UUID,
    CONSTRAINT status_check CHECK (status IN ('PENDING', 'ACTIVE', 'SUSPENDED', 'TERMINATED')),
    CONSTRAINT tier_check CHECK (tier IN ('BASIC', 'STANDARD', 'PREMIUM', 'ENTERPRISE'))
);

CREATE INDEX idx_tenants_code ON platform_admin.tenants(code);
CREATE INDEX idx_tenants_status ON platform_admin.tenants(status);
CREATE INDEX idx_tenants_domain ON platform_admin.tenants(domain);
```

#### 2.2.2 licenses

```sql
CREATE TABLE platform_admin.licenses (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    license_key     VARCHAR(255) UNIQUE NOT NULL,
    tenant_id       UUID REFERENCES platform_admin.tenants(id),
    type            VARCHAR(50) NOT NULL,
    features        JSONB DEFAULT '[]',
    start_date      DATE NOT NULL,
    end_date        DATE NOT NULL,
    max_users       INTEGER,
    max_storage_gb  INTEGER,
    status          VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT license_status_check CHECK (status IN ('ACTIVE', 'EXPIRED', 'REVOKED'))
);

CREATE INDEX idx_licenses_tenant ON platform_admin.licenses(tenant_id);
CREATE INDEX idx_licenses_status ON platform_admin.licenses(status);
CREATE INDEX idx_licenses_end_date ON platform_admin.licenses(end_date);
```

#### 2.2.3 platform_users

```sql
CREATE TABLE platform_admin.platform_users (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email           VARCHAR(255) UNIQUE NOT NULL,
    password_hash   VARCHAR(255) NOT NULL,
    first_name      VARCHAR(100) NOT NULL,
    last_name       VARCHAR(100) NOT NULL,
    role            VARCHAR(50) NOT NULL DEFAULT 'OPERATOR',
    status          VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    mfa_enabled     BOOLEAN DEFAULT FALSE,
    mfa_secret      VARCHAR(255),
    last_login      TIMESTAMPTZ,
    failed_attempts INTEGER DEFAULT 0,
    locked_until    TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT platform_role_check CHECK (role IN ('SUPER_ADMIN', 'ADMIN', 'OPERATOR', 'VIEWER')),
    CONSTRAINT platform_status_check CHECK (status IN ('ACTIVE', 'INACTIVE', 'LOCKED'))
);

CREATE INDEX idx_platform_users_email ON platform_admin.platform_users(email);
CREATE INDEX idx_platform_users_status ON platform_admin.platform_users(status);
```

### 2.3 Tenant Schema Tables

The following tables are created in each tenant schema (e.g., `tenant_mof`):

#### 2.3.1 users

```sql
CREATE TABLE tenant_{code}.users (
    id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    employee_id         VARCHAR(50),
    email               VARCHAR(255) NOT NULL,
    password_hash       VARCHAR(255),
    first_name          VARCHAR(100) NOT NULL,
    first_name_ar       VARCHAR(100),
    last_name           VARCHAR(100) NOT NULL,
    last_name_ar        VARCHAR(100),
    phone               VARCHAR(20),
    national_id         VARCHAR(50),
    organization_id     UUID REFERENCES tenant_{code}.organizations(id),
    manager_id          UUID REFERENCES tenant_{code}.users(id),
    job_title           VARCHAR(100),
    job_title_ar        VARCHAR(100),
    department          VARCHAR(100),
    status              VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    type                VARCHAR(20) NOT NULL DEFAULT 'INTERNAL',
    mfa_enabled         BOOLEAN DEFAULT FALSE,
    mfa_secret          VARCHAR(255),
    last_login          TIMESTAMPTZ,
    failed_attempts     INTEGER DEFAULT 0,
    locked_until        TIMESTAMPTZ,
    password_changed_at TIMESTAMPTZ,
    profile_image       VARCHAR(500),
    preferences         JSONB DEFAULT '{}',
    metadata            JSONB DEFAULT '{}',
    created_at          TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at          TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by          UUID,
    updated_by          UUID,
    deleted_at          TIMESTAMPTZ,
    version             INTEGER NOT NULL DEFAULT 1,
    CONSTRAINT user_status_check CHECK (status IN ('ACTIVE', 'INACTIVE', 'LOCKED', 'PENDING')),
    CONSTRAINT user_type_check CHECK (type IN ('INTERNAL', 'EXTERNAL', 'SERVICE'))
);

-- Indexes
CREATE UNIQUE INDEX idx_users_email ON tenant_{code}.users(email) WHERE deleted_at IS NULL;
CREATE INDEX idx_users_employee_id ON tenant_{code}.users(employee_id);
CREATE INDEX idx_users_organization ON tenant_{code}.users(organization_id);
CREATE INDEX idx_users_manager ON tenant_{code}.users(manager_id);
CREATE INDEX idx_users_status ON tenant_{code}.users(status);
CREATE INDEX idx_users_national_id ON tenant_{code}.users(national_id);
CREATE INDEX idx_users_department ON tenant_{code}.users(department);
CREATE INDEX idx_users_created_at ON tenant_{code}.users(created_at);

-- Full-text search
CREATE INDEX idx_users_search ON tenant_{code}.users
    USING GIN (to_tsvector('english', coalesce(first_name, '') || ' ' || coalesce(last_name, '') || ' ' || coalesce(email, '')));
```

#### 2.3.2 organizations

```sql
CREATE TABLE tenant_{code}.organizations (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code            VARCHAR(50) NOT NULL,
    name            VARCHAR(255) NOT NULL,
    name_ar         VARCHAR(255),
    parent_id       UUID REFERENCES tenant_{code}.organizations(id),
    type            VARCHAR(50) NOT NULL,
    level           INTEGER NOT NULL DEFAULT 0,
    path            VARCHAR(1000),
    head_id         UUID REFERENCES tenant_{code}.users(id),
    status          VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    config          JSONB DEFAULT '{}',
    metadata        JSONB DEFAULT '{}',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      UUID,
    updated_by      UUID,
    deleted_at      TIMESTAMPTZ,
    CONSTRAINT org_status_check CHECK (status IN ('ACTIVE', 'INACTIVE')),
    CONSTRAINT org_type_check CHECK (type IN ('MINISTRY', 'DEPARTMENT', 'SECTION', 'UNIT', 'TEAM'))
);

CREATE UNIQUE INDEX idx_org_code ON tenant_{code}.organizations(code) WHERE deleted_at IS NULL;
CREATE INDEX idx_org_parent ON tenant_{code}.organizations(parent_id);
CREATE INDEX idx_org_path ON tenant_{code}.organizations(path);
CREATE INDEX idx_org_type ON tenant_{code}.organizations(type);
CREATE INDEX idx_org_level ON tenant_{code}.organizations(level);
```

#### 2.3.3 roles

```sql
CREATE TABLE tenant_{code}.roles (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code            VARCHAR(50) NOT NULL,
    name            VARCHAR(100) NOT NULL,
    name_ar         VARCHAR(100),
    description     TEXT,
    type            VARCHAR(20) NOT NULL DEFAULT 'CUSTOM',
    scope           VARCHAR(20) NOT NULL DEFAULT 'TENANT',
    parent_id       UUID REFERENCES tenant_{code}.roles(id),
    status          VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    metadata        JSONB DEFAULT '{}',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      UUID,
    updated_by      UUID,
    deleted_at      TIMESTAMPTZ,
    CONSTRAINT role_type_check CHECK (type IN ('SYSTEM', 'CUSTOM')),
    CONSTRAINT role_scope_check CHECK (scope IN ('GLOBAL', 'TENANT', 'ORG')),
    CONSTRAINT role_status_check CHECK (status IN ('ACTIVE', 'INACTIVE'))
);

CREATE UNIQUE INDEX idx_role_code ON tenant_{code}.roles(code) WHERE deleted_at IS NULL;
CREATE INDEX idx_role_type ON tenant_{code}.roles(type);
CREATE INDEX idx_role_scope ON tenant_{code}.roles(scope);
```

#### 2.3.4 permissions

```sql
CREATE TABLE tenant_{code}.permissions (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    code            VARCHAR(100) NOT NULL,
    name            VARCHAR(100) NOT NULL,
    name_ar         VARCHAR(100),
    description     TEXT,
    resource        VARCHAR(100) NOT NULL,
    action          VARCHAR(50) NOT NULL,
    scope           VARCHAR(20) NOT NULL DEFAULT 'TENANT',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT perm_action_check CHECK (action IN ('CREATE', 'READ', 'UPDATE', 'DELETE', 'EXECUTE', 'APPROVE', 'DELEGATE'))
);

CREATE UNIQUE INDEX idx_permission_code ON tenant_{code}.permissions(code);
CREATE INDEX idx_permission_resource ON tenant_{code}.permissions(resource);
CREATE INDEX idx_permission_action ON tenant_{code}.permissions(action);
```

#### 2.3.5 role_permissions

```sql
CREATE TABLE tenant_{code}.role_permissions (
    role_id         UUID NOT NULL REFERENCES tenant_{code}.roles(id),
    permission_id   UUID NOT NULL REFERENCES tenant_{code}.permissions(id),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      UUID,
    PRIMARY KEY (role_id, permission_id)
);

CREATE INDEX idx_rp_role ON tenant_{code}.role_permissions(role_id);
CREATE INDEX idx_rp_permission ON tenant_{code}.role_permissions(permission_id);
```

#### 2.3.6 user_roles

```sql
CREATE TABLE tenant_{code}.user_roles (
    user_id         UUID NOT NULL REFERENCES tenant_{code}.users(id),
    role_id         UUID NOT NULL REFERENCES tenant_{code}.roles(id),
    organization_id UUID REFERENCES tenant_{code}.organizations(id),
    granted_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    granted_by      UUID,
    expires_at      TIMESTAMPTZ,
    PRIMARY KEY (user_id, role_id, COALESCE(organization_id, '00000000-0000-0000-0000-000000000000'::uuid))
);

CREATE INDEX idx_ur_user ON tenant_{code}.user_roles(user_id);
CREATE INDEX idx_ur_role ON tenant_{code}.user_roles(role_id);
CREATE INDEX idx_ur_org ON tenant_{code}.user_roles(organization_id);
CREATE INDEX idx_ur_expires ON tenant_{code}.user_roles(expires_at);
```

#### 2.3.7 service_requests

```sql
CREATE TABLE tenant_{code}.service_requests (
    id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    reference_number    VARCHAR(50) NOT NULL,
    request_type        VARCHAR(100) NOT NULL,
    category            VARCHAR(100),
    subject             VARCHAR(500) NOT NULL,
    description         TEXT,
    requester_id        UUID NOT NULL REFERENCES tenant_{code}.users(id),
    organization_id     UUID REFERENCES tenant_{code}.organizations(id),
    status              VARCHAR(50) NOT NULL DEFAULT 'DRAFT',
    priority            VARCHAR(20) NOT NULL DEFAULT 'NORMAL',
    process_instance_id VARCHAR(100),
    current_task_id     VARCHAR(100),
    current_assignee_id UUID REFERENCES tenant_{code}.users(id),
    due_date            TIMESTAMPTZ,
    sla_deadline        TIMESTAMPTZ,
    completed_at        TIMESTAMPTZ,
    completed_by        UUID,
    outcome             VARCHAR(50),
    outcome_reason      TEXT,
    data                JSONB DEFAULT '{}',
    metadata            JSONB DEFAULT '{}',
    created_at          TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at          TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by          UUID,
    updated_by          UUID,
    deleted_at          TIMESTAMPTZ,
    version             INTEGER NOT NULL DEFAULT 1,
    CONSTRAINT request_status_check CHECK (status IN ('DRAFT', 'SUBMITTED', 'IN_PROGRESS', 'PENDING_APPROVAL', 'APPROVED', 'REJECTED', 'COMPLETED', 'CANCELLED')),
    CONSTRAINT request_priority_check CHECK (priority IN ('LOW', 'NORMAL', 'HIGH', 'URGENT'))
);

CREATE UNIQUE INDEX idx_request_ref ON tenant_{code}.service_requests(reference_number) WHERE deleted_at IS NULL;
CREATE INDEX idx_request_type ON tenant_{code}.service_requests(request_type);
CREATE INDEX idx_request_requester ON tenant_{code}.service_requests(requester_id);
CREATE INDEX idx_request_organization ON tenant_{code}.service_requests(organization_id);
CREATE INDEX idx_request_status ON tenant_{code}.service_requests(status);
CREATE INDEX idx_request_priority ON tenant_{code}.service_requests(priority);
CREATE INDEX idx_request_assignee ON tenant_{code}.service_requests(current_assignee_id);
CREATE INDEX idx_request_created ON tenant_{code}.service_requests(created_at DESC);
CREATE INDEX idx_request_due ON tenant_{code}.service_requests(due_date);
CREATE INDEX idx_request_process ON tenant_{code}.service_requests(process_instance_id);

-- JSONB indexes for common query patterns
CREATE INDEX idx_request_data ON tenant_{code}.service_requests USING GIN (data jsonb_path_ops);
```

#### 2.3.8 request_comments

```sql
CREATE TABLE tenant_{code}.request_comments (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    request_id      UUID NOT NULL REFERENCES tenant_{code}.service_requests(id),
    user_id         UUID NOT NULL REFERENCES tenant_{code}.users(id),
    comment_type    VARCHAR(20) NOT NULL DEFAULT 'USER',
    content         TEXT NOT NULL,
    is_internal     BOOLEAN DEFAULT FALSE,
    attachments     JSONB DEFAULT '[]',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    deleted_at      TIMESTAMPTZ,
    CONSTRAINT comment_type_check CHECK (comment_type IN ('USER', 'SYSTEM', 'APPROVAL', 'REJECTION'))
);

CREATE INDEX idx_comment_request ON tenant_{code}.request_comments(request_id);
CREATE INDEX idx_comment_user ON tenant_{code}.request_comments(user_id);
CREATE INDEX idx_comment_created ON tenant_{code}.request_comments(created_at);
```

#### 2.3.9 documents

```sql
CREATE TABLE tenant_{code}.documents (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name            VARCHAR(255) NOT NULL,
    original_name   VARCHAR(255) NOT NULL,
    mime_type       VARCHAR(100) NOT NULL,
    size_bytes      BIGINT NOT NULL,
    storage_path    VARCHAR(500) NOT NULL,
    storage_bucket  VARCHAR(100) NOT NULL,
    checksum_sha256 VARCHAR(64),
    entity_type     VARCHAR(100),
    entity_id       UUID,
    uploaded_by     UUID NOT NULL REFERENCES tenant_{code}.users(id),
    category        VARCHAR(100),
    tags            TEXT[],
    metadata        JSONB DEFAULT '{}',
    is_public       BOOLEAN DEFAULT FALSE,
    expires_at      TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    deleted_at      TIMESTAMPTZ
);

CREATE INDEX idx_doc_entity ON tenant_{code}.documents(entity_type, entity_id);
CREATE INDEX idx_doc_uploaded_by ON tenant_{code}.documents(uploaded_by);
CREATE INDEX idx_doc_category ON tenant_{code}.documents(category);
CREATE INDEX idx_doc_tags ON tenant_{code}.documents USING GIN (tags);
CREATE INDEX idx_doc_created ON tenant_{code}.documents(created_at);
```

#### 2.3.10 audit_logs

```sql
CREATE TABLE tenant_{code}.audit_logs (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    event_type      VARCHAR(100) NOT NULL,
    entity_type     VARCHAR(100) NOT NULL,
    entity_id       UUID NOT NULL,
    action          VARCHAR(50) NOT NULL,
    user_id         UUID,
    user_email      VARCHAR(255),
    ip_address      INET,
    user_agent      TEXT,
    old_values      JSONB,
    new_values      JSONB,
    changes         JSONB,
    metadata        JSONB DEFAULT '{}',
    correlation_id  VARCHAR(100),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
) PARTITION BY RANGE (created_at);

-- Monthly partitions
CREATE TABLE tenant_{code}.audit_logs_2026_01 PARTITION OF tenant_{code}.audit_logs
    FOR VALUES FROM ('2026-01-01') TO ('2026-02-01');
CREATE TABLE tenant_{code}.audit_logs_2026_02 PARTITION OF tenant_{code}.audit_logs
    FOR VALUES FROM ('2026-02-01') TO ('2026-03-01');
-- Continue for each month...

CREATE INDEX idx_audit_entity ON tenant_{code}.audit_logs(entity_type, entity_id);
CREATE INDEX idx_audit_user ON tenant_{code}.audit_logs(user_id);
CREATE INDEX idx_audit_action ON tenant_{code}.audit_logs(action);
CREATE INDEX idx_audit_event_type ON tenant_{code}.audit_logs(event_type);
CREATE INDEX idx_audit_created ON tenant_{code}.audit_logs(created_at);
CREATE INDEX idx_audit_correlation ON tenant_{code}.audit_logs(correlation_id);
```

#### 2.3.11 delegations

```sql
CREATE TABLE tenant_{code}.delegations (
    id              UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    delegator_id    UUID NOT NULL REFERENCES tenant_{code}.users(id),
    delegate_id     UUID NOT NULL REFERENCES tenant_{code}.users(id),
    type            VARCHAR(50) NOT NULL,
    scope           JSONB DEFAULT '{}',
    start_date      DATE NOT NULL,
    end_date        DATE NOT NULL,
    reason          TEXT,
    status          VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    created_by      UUID,
    revoked_at      TIMESTAMPTZ,
    revoked_by      UUID,
    CONSTRAINT delegation_type_check CHECK (type IN ('FULL', 'APPROVAL', 'SIGNATURE', 'VIEW')),
    CONSTRAINT delegation_status_check CHECK (status IN ('ACTIVE', 'EXPIRED', 'REVOKED')),
    CONSTRAINT delegation_date_check CHECK (end_date >= start_date)
);

CREATE INDEX idx_delegation_delegator ON tenant_{code}.delegations(delegator_id);
CREATE INDEX idx_delegation_delegate ON tenant_{code}.delegations(delegate_id);
CREATE INDEX idx_delegation_status ON tenant_{code}.delegations(status);
CREATE INDEX idx_delegation_dates ON tenant_{code}.delegations(start_date, end_date);
```

### 2.4 Row Level Security Policies

```sql
-- Enable RLS on tenant tables
ALTER TABLE tenant_{code}.users ENABLE ROW LEVEL SECURITY;
ALTER TABLE tenant_{code}.organizations ENABLE ROW LEVEL SECURITY;
ALTER TABLE tenant_{code}.service_requests ENABLE ROW LEVEL SECURITY;
ALTER TABLE tenant_{code}.documents ENABLE ROW LEVEL SECURITY;

-- Policy: Users can only see active users in their organization hierarchy
CREATE POLICY user_org_policy ON tenant_{code}.users
    FOR SELECT
    USING (
        organization_id IN (
            SELECT id FROM tenant_{code}.organizations
            WHERE path LIKE (
                SELECT path || '%' FROM tenant_{code}.organizations
                WHERE id = current_setting('app.current_user_org')::uuid
            )
        )
        OR current_setting('app.is_admin')::boolean = true
    );

-- Policy: Users can only see requests they created or are assigned to
CREATE POLICY request_access_policy ON tenant_{code}.service_requests
    FOR SELECT
    USING (
        requester_id = current_setting('app.current_user_id')::uuid
        OR current_assignee_id = current_setting('app.current_user_id')::uuid
        OR current_setting('app.is_admin')::boolean = true
    );

-- Policy: Documents visible based on entity access
CREATE POLICY document_access_policy ON tenant_{code}.documents
    FOR SELECT
    USING (
        uploaded_by = current_setting('app.current_user_id')::uuid
        OR is_public = true
        OR current_setting('app.is_admin')::boolean = true
    );
```

---

## 3. JanusGraph Database Design

### 3.1 Graph Model Overview

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        GRAPH MODEL                                           │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│                         ┌─────────────┐                                     │
│                         │    TENANT   │                                     │
│                         │  (Vertex)   │                                     │
│                         └──────┬──────┘                                     │
│                                │                                             │
│                          BELONGS_TO                                          │
│                                │                                             │
│                                ▼                                             │
│    ┌─────────────┐     ┌─────────────┐      ┌─────────────┐                │
│    │    USER     │────►│ORGANIZATION │◄─────│    ROLE     │                │
│    │  (Vertex)   │     │  (Vertex)   │      │  (Vertex)   │                │
│    └──────┬──────┘     └──────┬──────┘      └──────┬──────┘                │
│           │                   │                    │                        │
│           │              PARENT_OF                 │                        │
│           │                   │                    │                        │
│    REPORTS_TO                 ▼               HAS_PERMISSION               │
│           │            ┌─────────────┐             │                        │
│           │            │ORGANIZATION │             ▼                        │
│           │            │  (Child)    │      ┌─────────────┐                │
│           ▼            └─────────────┘      │ PERMISSION  │                │
│    ┌─────────────┐                          │  (Vertex)   │                │
│    │    USER     │                          └─────────────┘                │
│    │  (Manager)  │                                                          │
│    └─────────────┘                                                          │
│                                                                              │
│    Edges:                                                                    │
│    ───────                                                                   │
│    • BELONGS_TO (User → Organization, User → Tenant)                        │
│    • REPORTS_TO (User → User)                                               │
│    • PARENT_OF (Organization → Organization)                                │
│    • HAS_ROLE (User → Role, within Organization context)                    │
│    • HAS_PERMISSION (Role → Permission)                                     │
│    • DELEGATED_TO (User → User)                                             │
│    • APPROVES_FOR (User → RequestType)                                      │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 3.2 Vertex Types

#### 3.2.1 Tenant Vertex

```groovy
schema.vertexLabel('tenant').create()
schema.propertyKey('tenant_id').Text().single().create()
schema.propertyKey('tenant_code').Text().single().create()
schema.propertyKey('tenant_name').Text().single().create()
schema.propertyKey('tenant_status').Text().single().create()
schema.propertyKey('created_at').Date().single().create()

// Composite index for lookups
schema.buildIndex('byTenantId', Vertex.class).addKey('tenant_id').unique().buildCompositeIndex()
schema.buildIndex('byTenantCode', Vertex.class).addKey('tenant_code').buildCompositeIndex()
```

#### 3.2.2 User Vertex

```groovy
schema.vertexLabel('user').create()
schema.propertyKey('user_id').Text().single().create()
schema.propertyKey('tenant_id').Text().single().create()
schema.propertyKey('email').Text().single().create()
schema.propertyKey('first_name').Text().single().create()
schema.propertyKey('last_name').Text().single().create()
schema.propertyKey('employee_id').Text().single().create()
schema.propertyKey('status').Text().single().create()
schema.propertyKey('sync_version').Long().single().create()

// Indexes
schema.buildIndex('byUserId', Vertex.class).addKey('user_id').unique().buildCompositeIndex()
schema.buildIndex('byUserEmail', Vertex.class).addKey('tenant_id').addKey('email').buildCompositeIndex()
schema.buildIndex('byUserTenant', Vertex.class).addKey('tenant_id').buildCompositeIndex()
```

#### 3.2.3 Organization Vertex

```groovy
schema.vertexLabel('organization').create()
schema.propertyKey('org_id').Text().single().create()
schema.propertyKey('tenant_id').Text().single().create()
schema.propertyKey('org_code').Text().single().create()
schema.propertyKey('org_name').Text().single().create()
schema.propertyKey('org_type').Text().single().create()
schema.propertyKey('org_level').Integer().single().create()
schema.propertyKey('status').Text().single().create()
schema.propertyKey('sync_version').Long().single().create()

// Indexes
schema.buildIndex('byOrgId', Vertex.class).addKey('org_id').unique().buildCompositeIndex()
schema.buildIndex('byOrgCode', Vertex.class).addKey('tenant_id').addKey('org_code').buildCompositeIndex()
schema.buildIndex('byOrgTenant', Vertex.class).addKey('tenant_id').buildCompositeIndex()
```

#### 3.2.4 Role Vertex

```groovy
schema.vertexLabel('role').create()
schema.propertyKey('role_id').Text().single().create()
schema.propertyKey('tenant_id').Text().single().create()
schema.propertyKey('role_code').Text().single().create()
schema.propertyKey('role_name').Text().single().create()
schema.propertyKey('role_type').Text().single().create()
schema.propertyKey('status').Text().single().create()

// Indexes
schema.buildIndex('byRoleId', Vertex.class).addKey('role_id').unique().buildCompositeIndex()
schema.buildIndex('byRoleCode', Vertex.class).addKey('tenant_id').addKey('role_code').buildCompositeIndex()
```

#### 3.2.5 Permission Vertex

```groovy
schema.vertexLabel('permission').create()
schema.propertyKey('permission_id').Text().single().create()
schema.propertyKey('tenant_id').Text().single().create()
schema.propertyKey('permission_code').Text().single().create()
schema.propertyKey('resource').Text().single().create()
schema.propertyKey('action').Text().single().create()

// Indexes
schema.buildIndex('byPermissionId', Vertex.class).addKey('permission_id').unique().buildCompositeIndex()
schema.buildIndex('byPermissionCode', Vertex.class).addKey('tenant_id').addKey('permission_code').buildCompositeIndex()
```

### 3.3 Edge Types

```groovy
// User relationships
schema.edgeLabel('REPORTS_TO').create()
schema.edgeLabel('BELONGS_TO').create()
schema.edgeLabel('HAS_ROLE').create()
schema.edgeLabel('DELEGATED_TO').create()

// Organization relationships
schema.edgeLabel('PARENT_OF').create()
schema.edgeLabel('HEADS').create()

// Role/Permission relationships
schema.edgeLabel('HAS_PERMISSION').create()
schema.edgeLabel('INHERITS').create()

// Approval chain
schema.edgeLabel('APPROVES_FOR').create()

// Edge properties
schema.propertyKey('granted_at').Date().single().create()
schema.propertyKey('expires_at').Date().single().create()
schema.propertyKey('organization_context').Text().single().create()
schema.propertyKey('delegation_type').Text().single().create()
schema.propertyKey('priority').Integer().single().create()
```

### 3.4 Common Graph Queries

#### 3.4.1 Get User's Reporting Chain

```groovy
// Get all managers up to root
g.V().has('user', 'user_id', userId)
  .repeat(out('REPORTS_TO'))
  .emit()
  .path()
  .by('user_id')
```

#### 3.4.2 Get All Subordinates

```groovy
// Get all direct and indirect reports
g.V().has('user', 'user_id', managerId)
  .repeat(in('REPORTS_TO'))
  .emit()
  .valueMap('user_id', 'first_name', 'last_name', 'email')
```

#### 3.4.3 Get Organization Hierarchy

```groovy
// Get org tree from root
g.V().has('organization', 'org_id', rootOrgId)
  .repeat(out('PARENT_OF'))
  .emit()
  .tree()
  .by('org_name')
```

#### 3.4.4 Get User's Effective Permissions

```groovy
// Resolve all permissions including inherited roles
g.V().has('user', 'user_id', userId)
  .out('HAS_ROLE')
  .union(
    identity(),
    repeat(out('INHERITS')).emit()
  )
  .out('HAS_PERMISSION')
  .dedup()
  .valueMap('permission_code', 'resource', 'action')
```

#### 3.4.5 Get Approval Chain

```groovy
// Get approval chain for request type
g.V().has('user', 'user_id', requesterId)
  .out('BELONGS_TO').hasLabel('organization')
  .repeat(in('PARENT_OF'))
  .emit()
  .in('HEADS')
  .has('status', 'ACTIVE')
  .limit(approvalLevels)
  .valueMap('user_id', 'first_name', 'last_name')
```

---

## 4. Data Synchronization

### 4.1 PostgreSQL to JanusGraph Sync

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        SYNC ARCHITECTURE                                     │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────────┐        ┌─────────────┐        ┌─────────────┐             │
│  │ PostgreSQL  │───────►│   Pulsar    │───────►│ Graph Sync  │             │
│  │  (Source)   │ Events │  (Queue)    │ Consume│  Service    │             │
│  └─────────────┘        └─────────────┘        └──────┬──────┘             │
│                                                       │                     │
│                                                       │ Upsert              │
│                                                       ▼                     │
│                                                ┌─────────────┐             │
│                                                │ JanusGraph  │             │
│                                                │  (Target)   │             │
│                                                └─────────────┘             │
│                                                                              │
│  Event Types:                                                                │
│  ────────────                                                                │
│  • UserCreated    → Create user vertex + edges                              │
│  • UserUpdated    → Update vertex properties, modify edges                  │
│  • UserDeleted    → Remove vertex and all edges                             │
│  • OrgCreated     → Create org vertex + parent edge                         │
│  • OrgUpdated     → Update vertex, potentially move in hierarchy            │
│  • RoleAssigned   → Create HAS_ROLE edge                                    │
│  • RoleRevoked    → Remove HAS_ROLE edge                                    │
│  • DelegationCreated → Create DELEGATED_TO edge                             │
│  • DelegationRevoked → Remove DELEGATED_TO edge                             │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 4.2 Sync Event Schema

```json
{
  "eventId": "uuid",
  "eventType": "UserUpdated",
  "tenantId": "mof",
  "entityType": "user",
  "entityId": "user-uuid",
  "timestamp": "2026-02-03T12:00:00Z",
  "version": 5,
  "changes": {
    "manager_id": {
      "old": "old-manager-uuid",
      "new": "new-manager-uuid"
    }
  },
  "fullEntity": {
    "id": "user-uuid",
    "email": "user@mof.gov.ae",
    "firstName": "Ahmed",
    "lastName": "Hassan",
    "managerId": "new-manager-uuid",
    "organizationId": "org-uuid"
  }
}
```

### 4.3 Sync Processor Logic

```java
@Component
public class GraphSyncProcessor {

    @PulsarListener(topics = "persistent://tenant/sync/user-events")
    public void processUserEvent(SyncEvent event) {
        switch (event.getEventType()) {
            case "UserCreated":
                createUserVertex(event);
                createReportsToEdge(event);
                createBelongsToEdge(event);
                break;
            case "UserUpdated":
                updateUserVertex(event);
                if (event.hasChange("manager_id")) {
                    updateReportsToEdge(event);
                }
                if (event.hasChange("organization_id")) {
                    updateBelongsToEdge(event);
                }
                break;
            case "UserDeleted":
                deleteUserVertex(event);
                break;
        }
        invalidateCache(event);
    }
}
```

---

## 5. Performance Optimization

### 5.1 PostgreSQL Optimization

#### 5.1.1 Connection Pooling

```yaml
# HikariCP configuration
spring:
  datasource:
    hikari:
      minimum-idle: 10
      maximum-pool-size: 50
      idle-timeout: 300000
      max-lifetime: 1800000
      connection-timeout: 30000
```

#### 5.1.2 Query Optimization Rules

| Rule | Description |
|------|-------------|
| Use indexes | All WHERE, JOIN, ORDER BY columns indexed |
| Limit scans | Always use LIMIT for lists |
| Avoid N+1 | Use JOIN or batch queries |
| Use projections | SELECT only needed columns |
| Partition large tables | Audit logs partitioned by month |
| Use read replicas | Reports use read replicas |

#### 5.1.3 Vacuum and Analyze Schedule

```sql
-- Weekly vacuum for tenant tables
VACUUM ANALYZE tenant_{code}.users;
VACUUM ANALYZE tenant_{code}.service_requests;
VACUUM ANALYZE tenant_{code}.audit_logs;

-- Configure auto-vacuum
ALTER TABLE tenant_{code}.audit_logs SET (
    autovacuum_vacuum_scale_factor = 0.1,
    autovacuum_analyze_scale_factor = 0.05
);
```

### 5.2 JanusGraph Optimization

#### 5.2.1 Index Configuration

```groovy
// Composite indexes for exact match
schema.buildIndex('byUserId', Vertex.class)
    .addKey('user_id')
    .unique()
    .buildCompositeIndex()

// Mixed indexes for range queries
schema.buildIndex('byCreatedAt', Vertex.class)
    .addKey('created_at')
    .buildMixedIndex("search")
```

#### 5.2.2 Traversal Optimization

```groovy
// BAD: Full scan
g.V().has('tenant_id', 'mof').has('first_name', 'Ahmed')

// GOOD: Use indexed property first
g.V().has('user_id', userId)

// BAD: Loading all properties
g.V().has('user_id', userId).valueMap()

// GOOD: Select specific properties
g.V().has('user_id', userId).valueMap('first_name', 'last_name', 'email')
```

### 5.3 Caching Strategy

| Data Type | Cache | TTL | Invalidation |
|-----------|-------|-----|--------------|
| User profile | Valkey | 5 min | On UserUpdated event |
| Org hierarchy | Valkey | 10 min | On OrgStructureChanged event |
| Permission set | Valkey | 5 min | On RoleAssigned/Revoked event |
| Tenant config | Valkey | 30 min | On config change |

---

## 6. Backup and Recovery

### 6.1 PostgreSQL Backup Strategy

| Type | Frequency | Retention | Method |
|------|-----------|-----------|--------|
| WAL Archive | Continuous | 7 days | pg_receivewal to S3 |
| Base Backup | Daily | 30 days | pg_basebackup |
| Logical Backup | Weekly | 90 days | pg_dump per tenant |

### 6.2 JanusGraph Backup Strategy

| Type | Frequency | Retention | Method |
|------|-----------|-----------|--------|
| Cassandra Snapshot | Daily | 7 days | nodetool snapshot |
| Full Export | Weekly | 30 days | Gremlin export to JSON |

### 6.3 Recovery Procedures

```bash
# PostgreSQL Point-in-Time Recovery
pg_restore -d gov_platform \
    --target-time="2026-02-03 11:00:00" \
    /backups/base_backup.tar

# JanusGraph Recovery from Events
# Rebuild graph from Pulsar events
./graph-sync --rebuild --from-timestamp="2026-02-01T00:00:00Z"
```

---

## 7. Migration Scripts

### 7.1 Tenant Schema Creation

```sql
-- Create new tenant schema
CREATE SCHEMA IF NOT EXISTS tenant_{code};

-- Grant permissions
GRANT USAGE ON SCHEMA tenant_{code} TO app_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA tenant_{code} TO app_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA tenant_{code}
    GRANT ALL ON TABLES TO app_user;

-- Create tables (call each DDL from section 2.3)
-- Create indexes
-- Enable RLS
-- Seed default data (roles, permissions)
```

### 7.2 Schema Versioning

```sql
-- Migration tracking table
CREATE TABLE platform_admin.schema_migrations (
    version     VARCHAR(50) PRIMARY KEY,
    description TEXT,
    applied_at  TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    applied_by  VARCHAR(100)
);

-- Example migration
INSERT INTO platform_admin.schema_migrations (version, description, applied_by)
VALUES ('V1.0.0', 'Initial schema creation', 'system');
```

---

## 8. Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Database Architect | | | |
| Solution Architect | | | |
| Security Architect | | | |
| Development Lead | | | |

---

## 9. Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-02-03 | Claude | Initial document creation |
