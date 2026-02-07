# Solution Architecture Document (SAD)

## Government Enterprise Multi-Tenant Platform

**Document ID:** SAD-001
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft

---

## 1. Executive Summary

### 1.1 Purpose
This Solution Architecture Document describes the technical architecture for the Government Enterprise Multi-Tenant Platform, a shared digital services platform serving multiple government entities.

### 1.2 Scope
This document covers:
- System architecture and components
- Technology stack decisions
- Integration patterns
- Security architecture
- Deployment architecture
- Data architecture

### 1.3 Architecture Principles

| Principle | Description |
|-----------|-------------|
| **Open Source First** | All components use MIT/Apache/BSD licensed software |
| **Security by Design** | Security built into every layer, not bolted on |
| **Multi-Tenant Native** | Tenant isolation is a core architectural concern |
| **Cloud Agnostic** | No cloud vendor lock-in, deployable on any Kubernetes |
| **CQRS Architecture** | Separate read and write paths for performance |
| **Event-Driven** | Asynchronous communication via event streaming |
| **API First** | All functionality exposed through well-defined APIs |

---

## 2. Architecture Overview

### 2.1 High-Level Architecture

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                              INTERNET                                        │
└─────────────────────────────────────────────────────────────────────────────┘
                                    │
                            [WAF / DDoS Protection]
                                    │
┌─────────────────────────────────────────────────────────────────────────────┐
│  TIER 1: PRESENTATION ZONE (DMZ)                                             │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────────────────────┐  │
│  │   NGINX     │  │   Angular   │  │     Mobile Apps (iOS/Android)       │  │
│  │   (LB/TLS)  │  │   (Static)  │  │                                     │  │
│  └──────┬──────┘  └─────────────┘  └─────────────────────────────────────┘  │
└─────────┼───────────────────────────────────────────────────────────────────┘
          │
    [Firewall 1]
          │
┌─────────┼───────────────────────────────────────────────────────────────────┐
│  TIER 2: APPLICATION ZONE                                                    │
│         │                                                                    │
│  ┌──────▼─────────────────────────────────────────────────────────────────┐ │
│  │                    KUBERNETES CLUSTER                                   │ │
│  │                                                                         │ │
│  │  ┌─────────────────────────────────────────────────────────────────┐   │ │
│  │  │                    API GATEWAY LAYER                             │   │ │
│  │  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐       │   │ │
│  │  │  │Spring Cloud   │  │  Rate Limiter │  │  Auth Filter  │       │   │ │
│  │  │  │Gateway        │  │               │  │               │       │   │ │
│  │  │  └───────────────┘  └───────────────┘  └───────────────┘       │   │ │
│  │  └─────────────────────────────────────────────────────────────────┘   │ │
│  │                              │                                          │ │
│  │  ┌───────────────────────────┼───────────────────────────────────────┐ │ │
│  │  │              MICROSERVICES LAYER                                   │ │ │
│  │  │                           │                                        │ │ │
│  │  │  ┌─────────┐  ┌─────────┐ │ ┌─────────┐  ┌─────────┐  ┌─────────┐│ │ │
│  │  │  │  Auth   │  │ Tenant  │ │ │  User   │  │Workflow │  │  File   ││ │ │
│  │  │  │ Service │  │ Service │ │ │ Service │  │ Service │  │ Service ││ │ │
│  │  │  └─────────┘  └─────────┘ │ └─────────┘  └─────────┘  └─────────┘│ │ │
│  │  │                           │                                        │ │ │
│  │  │  ┌─────────┐  ┌─────────┐ │ ┌─────────┐  ┌─────────┐  ┌─────────┐│ │ │
│  │  │  │ Graph   │  │Notific. │ │ │ Report  │  │  Audit  │  │License  ││ │ │
│  │  │  │ Query   │  │ Service │ │ │ Service │  │ Service │  │ Service ││ │ │
│  │  │  └─────────┘  └─────────┘ │ └─────────┘  └─────────┘  └─────────┘│ │ │
│  │  └───────────────────────────┼───────────────────────────────────────┘ │ │
│  │                              │                                          │ │
│  │  ┌───────────────────────────┼───────────────────────────────────────┐ │ │
│  │  │              SYNC LAYER                                            │ │ │
│  │  │  ┌─────────────────────┐  │  ┌─────────────────────┐              │ │ │
│  │  │  │   Event Publisher   │  │  │   Graph Sync        │              │ │ │
│  │  │  │                     │◄─┼──│   Consumer          │              │ │ │
│  │  │  └─────────────────────┘  │  └─────────────────────┘              │ │ │
│  │  └───────────────────────────┼───────────────────────────────────────┘ │ │
│  └──────────────────────────────┼─────────────────────────────────────────┘ │
└─────────────────────────────────┼───────────────────────────────────────────┘
                                  │
                            [Firewall 2]
                                  │
┌─────────────────────────────────┼───────────────────────────────────────────┐
│  TIER 3: DATA ZONE              │                                            │
│                                 │                                            │
│  ┌──────────────────────────────┼──────────────────────────────────────────┐│
│  │                              │                                           ││
│  │  ┌─────────────┐  ┌─────────▼─────┐  ┌─────────────┐  ┌─────────────┐  ││
│  │  │ PostgreSQL  │  │Apache Pulsar  │  │ JanusGraph  │  │   Valkey    │  ││
│  │  │  (Primary)  │  │(Event Stream) │  │ (Graph DB)  │  │  (Cache)    │  ││
│  │  │             │  │               │  │             │  │             │  ││
│  │  │  WRITE      │  │               │  │  READ       │  │  READ       │  ││
│  │  │  PATH       │──┼──────────────►│  │  PATH       │  │  PATH       │  ││
│  │  └─────────────┘  └───────────────┘  └─────────────┘  └─────────────┘  ││
│  │                                                                          ││
│  │  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐                     ││
│  │  │ Meilisearch │  │  SeaweedFS  │  │  Cassandra  │                     ││
│  │  │  (Search)   │  │   (Files)   │  │(JanusGraph  │                     ││
│  │  │             │  │             │  │  Backend)   │                     ││
│  │  └─────────────┘  └─────────────┘  └─────────────┘                     ││
│  │                                                                          ││
│  └──────────────────────────────────────────────────────────────────────────┘│
└─────────────────────────────────────────────────────────────────────────────┘
```

### 2.2 Component Inventory

| Component | Technology | Version | License | Purpose |
|-----------|------------|---------|---------|---------|
| Load Balancer | NGINX | 1.25+ | BSD-2 | TLS termination, routing |
| Web Frontend | Angular | 17+ | MIT | Single Page Application |
| API Gateway | Spring Cloud Gateway | 4.1+ | Apache 2.0 | Request routing, auth |
| Microservices | Spring Boot | 3.2+ | Apache 2.0 | Business logic |
| Primary Database | PostgreSQL | 16+ | PostgreSQL | Source of truth (ACID) |
| Graph Database | JanusGraph | 1.0+ | Apache 2.0 | Relationship queries |
| Graph Backend | Apache Cassandra | 4.1+ | Apache 2.0 | JanusGraph storage |
| Event Stream | Apache Pulsar | 3.0+ | Apache 2.0 | Async messaging |
| Cache | Valkey | 7.2+ | BSD-3 | Distributed caching |
| Search | Meilisearch | 1.6+ | MIT | Full-text search |
| File Storage | SeaweedFS | 3.6+ | Apache 2.0 | Object storage |
| Workflow Engine | Flowable | 7.0+ | Apache 2.0 | BPM engine |
| Container Runtime | Kubernetes | 1.28+ | Apache 2.0 | Orchestration |
| Monitoring | Prometheus | 2.48+ | Apache 2.0 | Metrics collection |
| Visualization | Grafana | 10.2+ | AGPL-3/Apache 2.0* | Dashboards |
| Logging | Loki | 2.9+ | AGPL-3/Apache 2.0* | Log aggregation |

*Note: Grafana/Loki AGPL applies to modifications; self-hosting is permitted.

---

## 3. CQRS Architecture

### 3.1 Command and Query Separation

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                          CQRS PATTERN                                        │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  COMMAND PATH (Write)                    QUERY PATH (Read)                  │
│  ─────────────────────                   ─────────────────                  │
│                                                                              │
│  ┌─────────────┐                         ┌─────────────┐                    │
│  │   Client    │                         │   Client    │                    │
│  └──────┬──────┘                         └──────┬──────┘                    │
│         │                                       │                            │
│         ▼                                       ▼                            │
│  ┌─────────────┐                         ┌─────────────┐                    │
│  │  Command    │                         │   Query     │                    │
│  │  Service    │                         │   Service   │                    │
│  └──────┬──────┘                         └──────┬──────┘                    │
│         │                                       │                            │
│         ▼                                       ├─────────────┐              │
│  ┌─────────────┐                         ┌─────▼─────┐ ┌─────▼─────┐        │
│  │ PostgreSQL  │─────── Events ─────────►│JanusGraph │ │  Valkey   │        │
│  │  (ACID)     │                         │  (Graph)  │ │  (Cache)  │        │
│  └─────────────┘                         └───────────┘ └───────────┘        │
│         │                                                                    │
│         │              ┌─────────────┐                                      │
│         └─────────────►│Apache Pulsar│                                      │
│                        │  (Events)   │                                      │
│                        └──────┬──────┘                                      │
│                               │                                              │
│                        ┌──────▼──────┐                                      │
│                        │ Graph Sync  │                                      │
│                        │  Service    │                                      │
│                        └─────────────┘                                      │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 3.2 Data Flow

| Operation | Path | Database | Latency Target |
|-----------|------|----------|----------------|
| Create User | Command | PostgreSQL | <200ms |
| Update User | Command | PostgreSQL | <200ms |
| Delete User | Command | PostgreSQL | <200ms |
| Get User by ID | Query | Valkey → PostgreSQL | <50ms |
| Get User Permissions | Query | JanusGraph | <10ms |
| Get Org Hierarchy | Query | JanusGraph | <50ms |
| Search Users | Query | Meilisearch | <100ms |
| Get Approval Chain | Query | JanusGraph | <30ms |

---

## 4. Multi-Tenancy Architecture

### 4.1 Tenant Isolation Model

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        MULTI-TENANCY MODEL                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌───────────────────────────────────────────────────────────────────────┐  │
│  │  APPLICATION LAYER (Shared)                                            │  │
│  │  ┌─────────────────────────────────────────────────────────────────┐  │  │
│  │  │                     Tenant Context Filter                        │  │  │
│  │  │  • Extracts tenant from: subdomain / header / JWT                │  │  │
│  │  │  • Sets ThreadLocal tenant context                               │  │  │
│  │  │  • Validates tenant is active                                    │  │  │
│  │  └─────────────────────────────────────────────────────────────────┘  │  │
│  └───────────────────────────────────────────────────────────────────────┘  │
│                                     │                                        │
│                                     ▼                                        │
│  ┌───────────────────────────────────────────────────────────────────────┐  │
│  │  DATA LAYER (Isolated per Tenant)                                      │  │
│  │                                                                         │  │
│  │  PostgreSQL Instance                                                   │  │
│  │  ┌─────────────────────────────────────────────────────────────────┐  │  │
│  │  │                                                                   │  │  │
│  │  │  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐             │  │  │
│  │  │  │   Schema:   │  │   Schema:   │  │   Schema:   │             │  │  │
│  │  │  │ tenant_mof  │  │ tenant_moe  │  │ tenant_moh  │  ...        │  │  │
│  │  │  │             │  │             │  │             │             │  │  │
│  │  │  │ • users     │  │ • users     │  │ • users     │             │  │  │
│  │  │  │ • requests  │  │ • requests  │  │ • requests  │             │  │  │
│  │  │  │ • documents │  │ • documents │  │ • documents │             │  │  │
│  │  │  │ • workflows │  │ • workflows │  │ • workflows │             │  │  │
│  │  │  │             │  │             │  │             │             │  │  │
│  │  │  │ [RLS ON]    │  │ [RLS ON]    │  │ [RLS ON]    │             │  │  │
│  │  │  └─────────────┘  └─────────────┘  └─────────────┘             │  │  │
│  │  │                                                                   │  │  │
│  │  │  ┌─────────────────────────────────────────────────────────────┐│  │  │
│  │  │  │  Schema: platform_admin (Cross-tenant management)           ││  │  │
│  │  │  │  • tenants, licenses, platform_users, audit_logs           ││  │  │
│  │  │  └─────────────────────────────────────────────────────────────┘│  │  │
│  │  └─────────────────────────────────────────────────────────────────┘  │  │
│  │                                                                         │  │
│  │  JanusGraph (Isolated by tenant_id property)                           │  │
│  │  ┌─────────────────────────────────────────────────────────────────┐  │  │
│  │  │  All vertices and edges include tenant_id property               │  │  │
│  │  │  Queries MUST filter by tenant_id                                │  │  │
│  │  └─────────────────────────────────────────────────────────────────┘  │  │
│  │                                                                         │  │
│  └───────────────────────────────────────────────────────────────────────┘  │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 4.2 Tenant Resolution Flow

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        TENANT RESOLUTION FLOW                                │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  Request: https://mof.gov-platform.ae/api/users                             │
│                                                                              │
│  Step 1: NGINX extracts subdomain                                           │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  server_name ~^(?<tenant>[^.]+)\.gov-platform\.ae$;                  │   │
│  │  proxy_set_header X-Tenant-ID $tenant;                               │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                              │                                               │
│                              ▼                                               │
│  Step 2: API Gateway validates tenant                                       │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  TenantFilter.doFilter() {                                           │   │
│  │    String tenantId = request.getHeader("X-Tenant-ID");               │   │
│  │    if (!tenantService.isActive(tenantId)) throw 403;                 │   │
│  │    TenantContext.setTenantId(tenantId);                              │   │
│  │  }                                                                   │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                              │                                               │
│                              ▼                                               │
│  Step 3: Service uses tenant context                                        │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  MultiTenantConnectionProvider.selectConnectionProvider() {          │   │
│  │    return "tenant_" + TenantContext.getTenantId();                   │   │
│  │  }                                                                   │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                              │                                               │
│                              ▼                                               │
│  Step 4: Query executes in tenant schema                                    │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  SET search_path TO tenant_mof;                                      │   │
│  │  SELECT * FROM users WHERE ...;  -- Only sees tenant_mof data       │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 5. Microservices Architecture

### 5.1 Service Catalog

| Service | Responsibility | Database | Cache | Events |
|---------|----------------|----------|-------|--------|
| **auth-service** | Authentication, tokens, sessions | PostgreSQL | Valkey | LOGIN, LOGOUT |
| **tenant-service** | Tenant lifecycle, config | PostgreSQL | Valkey | TENANT_CREATED |
| **user-service** | User management, profiles | PostgreSQL | Valkey | USER_CREATED/UPDATED |
| **org-service** | Organization structure | PostgreSQL | - | ORG_CHANGED |
| **workflow-service** | BPM, task management | PostgreSQL | - | TASK_ASSIGNED |
| **notification-service** | Email, SMS, push | PostgreSQL | - | - |
| **file-service** | Upload, download, storage | SeaweedFS | - | FILE_UPLOADED |
| **graph-query-service** | Hierarchy, permission queries | JanusGraph | Valkey | - |
| **graph-sync-service** | PostgreSQL → JanusGraph sync | JanusGraph | - | Consumes all |
| **audit-service** | Security logging | PostgreSQL | - | Consumes all |
| **license-service** | License validation | PostgreSQL | Valkey | - |
| **search-service** | Full-text search | Meilisearch | - | Indexes data |
| **report-service** | Dashboards, reports | PostgreSQL (read replica) | Valkey | - |

### 5.2 Service Communication

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                     SERVICE COMMUNICATION PATTERNS                           │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  SYNCHRONOUS (REST/gRPC)                                                    │
│  ─────────────────────────                                                  │
│  • Used for: Direct queries, real-time responses                            │
│  • Protocol: HTTPS with mTLS                                                │
│  • Timeout: 30 seconds max                                                  │
│                                                                              │
│  ┌─────────────┐    REST/gRPC    ┌─────────────┐                           │
│  │   Service   │────────────────►│   Service   │                           │
│  │      A      │◄────────────────│      B      │                           │
│  └─────────────┘                 └─────────────┘                           │
│                                                                              │
│  ASYNCHRONOUS (Events via Pulsar)                                           │
│  ─────────────────────────────────                                          │
│  • Used for: State changes, sync, notifications                             │
│  • Pattern: Publish/Subscribe                                               │
│  • Delivery: At-least-once with idempotency                                │
│                                                                              │
│  ┌─────────────┐                 ┌─────────────┐                           │
│  │   Service   │    Publish      │             │    Subscribe              │
│  │      A      │────────────────►│   Pulsar    │────────────────┐          │
│  └─────────────┘                 │   Topic     │                │          │
│                                  └─────────────┘                ▼          │
│                                                          ┌─────────────┐   │
│                                                          │   Service   │   │
│                                                          │      B      │   │
│                                                          └─────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 5.3 Event Catalog

| Event | Publisher | Subscribers | Topic |
|-------|-----------|-------------|-------|
| UserCreated | user-service | graph-sync, audit, search | user-events |
| UserUpdated | user-service | graph-sync, audit, search | user-events |
| UserDeleted | user-service | graph-sync, audit, search | user-events |
| OrgStructureChanged | org-service | graph-sync, audit | org-events |
| TaskAssigned | workflow-service | notification, audit | workflow-events |
| TaskCompleted | workflow-service | notification, audit | workflow-events |
| LoginSuccess | auth-service | audit | security-events |
| LoginFailure | auth-service | audit | security-events |
| PermissionDenied | auth-service | audit | security-events |
| TenantCreated | tenant-service | graph-sync, audit | tenant-events |

---

## 6. Security Architecture

### 6.1 Security Layers

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                          SECURITY LAYERS                                     │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  Layer 1: PERIMETER                                                         │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  • WAF (OWASP rules)                                                 │   │
│  │  • DDoS protection                                                   │   │
│  │  • Rate limiting                                                     │   │
│  │  • IP reputation filtering                                           │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  Layer 2: NETWORK                                                           │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  • 3-tier DMZ architecture                                           │   │
│  │  • Network segmentation                                              │   │
│  │  • TLS 1.3 everywhere                                                │   │
│  │  • mTLS between services                                             │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  Layer 3: APPLICATION                                                       │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  • JWT token validation                                              │   │
│  │  • RBAC enforcement                                                  │   │
│  │  • Input validation                                                  │   │
│  │  • Output encoding                                                   │   │
│  │  • Tenant context validation                                         │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  Layer 4: DATA                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  • Schema isolation (PostgreSQL)                                     │   │
│  │  • Row Level Security                                                │   │
│  │  • Encryption at rest (AES-256)                                      │   │
│  │  • Column-level encryption (PII)                                     │   │
│  │  • Tenant ID in all graph queries                                    │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  Layer 5: AUDIT                                                             │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  • Immutable audit logs                                              │   │
│  │  • Real-time security alerts                                         │   │
│  │  • Compliance reporting                                              │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 6.2 Authentication Flow

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        AUTHENTICATION FLOW                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────┐       ┌─────────┐       ┌─────────┐       ┌─────────┐         │
│  │ Client  │       │ Gateway │       │  Auth   │       │   DB    │         │
│  └────┬────┘       └────┬────┘       └────┬────┘       └────┬────┘         │
│       │                 │                 │                 │               │
│       │ 1. Login Request│                 │                 │               │
│       │────────────────►│                 │                 │               │
│       │                 │ 2. Forward      │                 │               │
│       │                 │────────────────►│                 │               │
│       │                 │                 │ 3. Validate     │               │
│       │                 │                 │────────────────►│               │
│       │                 │                 │◄────────────────│               │
│       │                 │                 │                 │               │
│       │                 │ 4. MFA Challenge│                 │               │
│       │◄────────────────┼─────────────────│                 │               │
│       │                 │                 │                 │               │
│       │ 5. MFA Code     │                 │                 │               │
│       │────────────────►│────────────────►│                 │               │
│       │                 │                 │ 6. Verify MFA   │               │
│       │                 │                 │────────────────►│               │
│       │                 │                 │◄────────────────│               │
│       │                 │                 │                 │               │
│       │                 │ 7. JWT Tokens   │                 │               │
│       │◄────────────────┼─────────────────│                 │               │
│       │                 │                 │                 │               │
│       │ 8. API Request  │                 │                 │               │
│       │ + Bearer Token  │                 │                 │               │
│       │────────────────►│ 9. Validate JWT │                 │               │
│       │                 │ Extract tenant  │                 │               │
│       │                 │ Set context     │                 │               │
│       │                 │────────────────►│                 │               │
│       │                 │                 │                 │               │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 7. Deployment Architecture

### 7.1 Kubernetes Cluster Layout

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        KUBERNETES CLUSTER                                    │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  Namespace: gov-platform-system                                             │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  • ingress-nginx                                                     │   │
│  │  • cert-manager                                                      │   │
│  │  • prometheus                                                        │   │
│  │  • grafana                                                           │   │
│  │  • loki                                                              │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  Namespace: gov-platform-apps                                               │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐           │   │
│  │  │ api-gateway   │  │ auth-service  │  │ tenant-service│           │   │
│  │  │ Replicas: 3   │  │ Replicas: 3   │  │ Replicas: 2   │           │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘           │   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐           │   │
│  │  │ user-service  │  │ workflow-svc  │  │ graph-query   │           │   │
│  │  │ Replicas: 3   │  │ Replicas: 3   │  │ Replicas: 3   │           │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘           │   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐           │   │
│  │  │ notification  │  │ file-service  │  │ graph-sync    │           │   │
│  │  │ Replicas: 2   │  │ Replicas: 2   │  │ Replicas: 2   │           │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘           │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  Namespace: gov-platform-data                                               │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐           │   │
│  │  │ postgresql    │  │ valkey        │  │ pulsar        │           │   │
│  │  │ (StatefulSet) │  │ (StatefulSet) │  │ (StatefulSet) │           │   │
│  │  │ Replicas: 3   │  │ Replicas: 3   │  │ Replicas: 3   │           │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘           │   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐           │   │
│  │  │ janusgraph    │  │ cassandra     │  │ meilisearch   │           │   │
│  │  │ (StatefulSet) │  │ (StatefulSet) │  │ (StatefulSet) │           │   │
│  │  │ Replicas: 3   │  │ Replicas: 3   │  │ Replicas: 2   │           │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘           │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 7.2 Environment Strategy

| Environment | Purpose | Cluster | Data |
|-------------|---------|---------|------|
| **Development** | Developer testing | Shared | Synthetic |
| **Staging** | Integration testing | Dedicated | Masked production |
| **UAT** | User acceptance | Dedicated | Masked production |
| **Production** | Live system | Dedicated (HA) | Real |
| **DR** | Disaster recovery | Dedicated | Replicated |

---

## 8. Integration Architecture

### 8.1 External Integrations

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                      EXTERNAL INTEGRATIONS                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────────┐         ┌─────────────────┐         ┌─────────────┐       │
│  │  National   │◄───────►│   Integration   │◄───────►│  Payment    │       │
│  │  ID System  │  mTLS   │     Gateway     │  mTLS   │  Gateway    │       │
│  └─────────────┘         │                 │         └─────────────┘       │
│                          │  ┌───────────┐  │                               │
│  ┌─────────────┐         │  │  Circuit  │  │         ┌─────────────┐       │
│  │    SMS      │◄───────►│  │  Breaker  │  │◄───────►│   Email     │       │
│  │  Provider   │  TLS    │  │           │  │  TLS    │  Provider   │       │
│  └─────────────┘         │  └───────────┘  │         └─────────────┘       │
│                          │                 │                               │
│  ┌─────────────┐         │  ┌───────────┐  │         ┌─────────────┐       │
│  │   Legacy    │◄───────►│  │  Adapter  │  │◄───────►│   Other     │       │
│  │   Systems   │  VPN    │  │  Pattern  │  │  REST   │   Ministries│       │
│  └─────────────┘         │  └───────────┘  │         └─────────────┘       │
│                          └─────────────────┘                               │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 8.2 API Design Standards

- **Protocol**: REST (primary), gRPC (internal high-performance)
- **Format**: JSON (REST), Protocol Buffers (gRPC)
- **Versioning**: URL path (/api/v1, /api/v2)
- **Authentication**: OAuth 2.0 / JWT Bearer tokens
- **Rate Limiting**: Per tenant, per endpoint
- **Documentation**: OpenAPI 3.1 specification

---

## 9. Monitoring & Observability

### 9.1 Observability Stack

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                       OBSERVABILITY STACK                                    │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  METRICS                 LOGS                    TRACES                     │
│  ─────────               ────                    ──────                     │
│  ┌─────────────┐        ┌─────────────┐        ┌─────────────┐             │
│  │ Prometheus  │        │    Loki     │        │   Jaeger    │             │
│  │             │        │             │        │             │             │
│  │ • Counters  │        │ • App logs  │        │ • Spans     │             │
│  │ • Gauges    │        │ • Audit logs│        │ • Context   │             │
│  │ • Histograms│        │ • Access    │        │ • Latency   │             │
│  └──────┬──────┘        └──────┬──────┘        └──────┬──────┘             │
│         │                      │                      │                     │
│         └──────────────────────┼──────────────────────┘                     │
│                                │                                             │
│                         ┌──────▼──────┐                                     │
│                         │   Grafana   │                                     │
│                         │             │                                     │
│                         │ • Dashboards│                                     │
│                         │ • Alerts    │                                     │
│                         │ • Reports   │                                     │
│                         └─────────────┘                                     │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 9.2 Key Dashboards

| Dashboard | Audience | Metrics |
|-----------|----------|---------|
| Platform Health | SRE | Uptime, error rate, latency P50/P95/P99 |
| Tenant Usage | Platform Admin | Requests per tenant, storage, users |
| Security | Security Team | Login attempts, permission denials, alerts |
| Workflow | Operations | Task completion, SLA compliance, escalations |
| Database | DBA | Query performance, connections, replication lag |
| Graph Performance | Dev Team | Traversal latency, query patterns |

---

## 10. Disaster Recovery

### 10.1 Backup Strategy

| Component | Backup Frequency | Retention | RTO | RPO |
|-----------|------------------|-----------|-----|-----|
| PostgreSQL | Continuous (WAL) | 30 days | 1 hour | 5 minutes |
| JanusGraph | Daily snapshot | 7 days | 4 hours | 24 hours |
| SeaweedFS | Daily incremental | 30 days | 2 hours | 1 hour |
| Configuration | On change | 90 days | 30 min | 0 |
| Secrets | On change | 90 days | 30 min | 0 |

### 10.2 Recovery Procedures

1. **Database Recovery**: Restore from WAL archive to point-in-time
2. **Graph Rebuild**: Replay events from Pulsar to rebuild graph
3. **Full DR**: Failover to DR site with DNS update

---

## 11. Appendices

### 11.1 Technology Decision Matrix

| Decision | Options Considered | Selected | Rationale |
|----------|-------------------|----------|-----------|
| Primary DB | PostgreSQL, MySQL, MariaDB | PostgreSQL | Schema isolation, RLS, Apache AGE |
| Graph DB | Neo4j, JanusGraph, ArangoDB | JanusGraph | Apache 2.0, distributed, Cassandra backend |
| Event Stream | Kafka, Pulsar, RabbitMQ | Pulsar | Native multi-tenancy, Apache 2.0 |
| Cache | Redis, Valkey, Memcached | Valkey | BSD-3 (Redis fork), feature parity |
| Search | Elasticsearch, Meilisearch | Meilisearch | MIT license, simpler ops |

### 11.2 Reference Documents

| Document | ID |
|----------|-----|
| Business Requirements Document | BRD-001 |
| NFR - Security | NFR-001 |
| NFR - Performance | NFR-002 |
| Functional Requirements | FRS-001 |
| Architecture Decision Records | DECISIONS_LOG.md |

---

## Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Solution Architect | | | |
| Security Architect | | | |
| Technical Lead | | | |
| Platform Admin | | | |
