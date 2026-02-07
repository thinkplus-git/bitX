# High-Level Design Document (HLD)

## Government Enterprise Multi-Tenant Platform

**Document ID:** HLD-001
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft
**Parent Document:** SAD-001 Solution Architecture Document

---

## 1. Introduction

### 1.1 Purpose
This High-Level Design document provides detailed technical design specifications for the Government Enterprise Multi-Tenant Platform. It expands on the Solution Architecture Document (SAD-001) with C4 diagrams, component specifications, and interface definitions.

### 1.2 Scope
This document covers:
- C4 Model diagrams (Context, Container, Component)
- Component specifications and responsibilities
- Data flow diagrams
- Interface definitions
- Technology mappings

### 1.3 Audience
- Development teams
- Technical architects
- DevOps engineers
- Quality assurance teams

---

## 2. C4 Model Diagrams

### 2.1 Level 1: System Context Diagram

```mermaid
graph TB
    subgraph External Users
        CU[Citizen User]
        GE[Government Employee]
        SA[System Administrator]
    end

    subgraph External Systems
        NID[National ID System]
        PG[Payment Gateway]
        SMS[SMS Provider]
        EMAIL[Email Provider]
        LEGACY[Legacy Systems]
    end

    GOV[Government Enterprise<br/>Multi-Tenant Platform]

    CU -->|"Submits requests,<br/>tracks status"| GOV
    GE -->|"Processes requests,<br/>manages workflows"| GOV
    SA -->|"Manages tenants,<br/>configures system"| GOV

    GOV <-->|"Verifies identity"| NID
    GOV <-->|"Processes payments"| PG
    GOV -->|"Sends notifications"| SMS
    GOV -->|"Sends notifications"| EMAIL
    GOV <-->|"Data integration"| LEGACY

    style GOV fill:#058192,stroke:#046d7a,color:#fff
```

**System Context Description:**

| Actor/System | Description | Interaction |
|--------------|-------------|-------------|
| Citizen User | End users accessing government services | Web/Mobile portal |
| Government Employee | Staff processing service requests | Internal applications |
| System Administrator | Platform and tenant administrators | Admin console |
| National ID System | UAE ICA identity verification | REST API (mTLS) |
| Payment Gateway | Government payment processing | REST API (mTLS) |
| SMS Provider | Mobile notification delivery | REST API |
| Email Provider | Email notification delivery | SMTP/API |
| Legacy Systems | Existing ministry systems | VPN/API adapters |

---

### 2.2 Level 2: Container Diagram

```mermaid
graph TB
    subgraph Users
        USER[Users]
    end

    subgraph "Presentation Tier"
        WEB[Web Application<br/>Angular 17<br/>SPA]
        MOBILE[Mobile Apps<br/>iOS/Android<br/>Native]
    end

    subgraph "Application Tier"
        LB[Load Balancer<br/>NGINX<br/>TLS/Routing]
        GW[API Gateway<br/>Spring Cloud Gateway<br/>Auth/Rate Limit]

        subgraph "Microservices"
            AUTH[Auth Service<br/>Spring Boot<br/>JWT/MFA]
            TENANT[Tenant Service<br/>Spring Boot<br/>Multi-tenancy]
            USER_SVC[User Service<br/>Spring Boot<br/>Identity]
            ORG[Org Service<br/>Spring Boot<br/>Hierarchy]
            WF[Workflow Service<br/>Flowable<br/>BPM]
            FILE[File Service<br/>Spring Boot<br/>Storage]
            NOTIF[Notification Service<br/>Spring Boot<br/>Alerts]
            GRAPH[Graph Query Service<br/>Spring Boot<br/>Traversals]
            SYNC[Graph Sync Service<br/>Spring Boot<br/>CDC]
            AUDIT[Audit Service<br/>Spring Boot<br/>Logging]
            SEARCH[Search Service<br/>Spring Boot<br/>Full-text]
            REPORT[Report Service<br/>Spring Boot<br/>Analytics]
        end
    end

    subgraph "Data Tier"
        PG[(PostgreSQL<br/>Primary DB<br/>ACID)]
        JG[(JanusGraph<br/>Graph DB<br/>Traversals)]
        PULSAR[(Apache Pulsar<br/>Event Stream<br/>Messaging)]
        VALKEY[(Valkey<br/>Cache<br/>Sessions)]
        MEILI[(Meilisearch<br/>Search Index<br/>Full-text)]
        SWFS[(SeaweedFS<br/>Object Storage<br/>Files)]
    end

    USER --> WEB
    USER --> MOBILE
    WEB --> LB
    MOBILE --> LB
    LB --> GW

    GW --> AUTH
    GW --> TENANT
    GW --> USER_SVC
    GW --> ORG
    GW --> WF
    GW --> FILE
    GW --> GRAPH
    GW --> SEARCH
    GW --> REPORT

    AUTH --> PG
    AUTH --> VALKEY
    TENANT --> PG
    USER_SVC --> PG
    USER_SVC --> PULSAR
    ORG --> PG
    ORG --> PULSAR
    WF --> PG
    WF --> PULSAR
    FILE --> SWFS
    NOTIF --> PULSAR
    GRAPH --> JG
    GRAPH --> VALKEY
    SYNC --> PULSAR
    SYNC --> JG
    AUDIT --> PG
    AUDIT --> PULSAR
    SEARCH --> MEILI
    REPORT --> PG

    style GW fill:#058192,stroke:#046d7a,color:#fff
    style PG fill:#336791,stroke:#264d73,color:#fff
    style JG fill:#ff6b35,stroke:#cc5529,color:#fff
```

**Container Specifications:**

| Container | Technology | Purpose | Scaling |
|-----------|------------|---------|---------|
| Web Application | Angular 17, Nginx | Single Page Application | CDN + Static hosting |
| Mobile Apps | Swift (iOS), Kotlin (Android) | Native mobile experience | App stores |
| Load Balancer | NGINX 1.25+ | TLS termination, routing | Active-passive HA |
| API Gateway | Spring Cloud Gateway 4.1+ | Auth, rate limiting, routing | Horizontal (3+ pods) |
| Auth Service | Spring Boot 3.2+ | Authentication, JWT, MFA | Horizontal (3+ pods) |
| Tenant Service | Spring Boot 3.2+ | Tenant management | Horizontal (2+ pods) |
| User Service | Spring Boot 3.2+ | User identity management | Horizontal (3+ pods) |
| Org Service | Spring Boot 3.2+ | Organization hierarchy | Horizontal (2+ pods) |
| Workflow Service | Flowable 7.0+ | BPM engine | Horizontal (3+ pods) |
| File Service | Spring Boot 3.2+ | File upload/download | Horizontal (2+ pods) |
| Notification Service | Spring Boot 3.2+ | Multi-channel notifications | Horizontal (2+ pods) |
| Graph Query Service | Spring Boot 3.2+ | Graph traversals | Horizontal (3+ pods) |
| Graph Sync Service | Spring Boot 3.2+ | CDC to graph | Horizontal (2+ pods) |
| Audit Service | Spring Boot 3.2+ | Security logging | Horizontal (2+ pods) |
| Search Service | Spring Boot 3.2+ | Full-text search | Horizontal (2+ pods) |
| Report Service | Spring Boot 3.2+ | Analytics, dashboards | Horizontal (2+ pods) |
| PostgreSQL | PostgreSQL 16+ | Primary transactional DB | Primary + 2 replicas |
| JanusGraph | JanusGraph 1.0+ | Graph database | 3-node cluster |
| Apache Pulsar | Pulsar 3.0+ | Event streaming | 3 brokers + 3 bookies |
| Valkey | Valkey 7.2+ | Distributed cache | 3-node sentinel |
| Meilisearch | Meilisearch 1.6+ | Search engine | 2-node cluster |
| SeaweedFS | SeaweedFS 3.6+ | Object storage | 3-volume servers |

---

### 2.3 Level 3: Component Diagrams

#### 2.3.1 Auth Service Components

```mermaid
graph TB
    subgraph "Auth Service"
        AC[Auth Controller<br/>REST API]
        AS[Auth Orchestrator<br/>Business Logic]

        subgraph "Components"
            UP[User Provider<br/>Credential Lookup]
            TP[Token Provider<br/>JWT Generation]
            MFA[MFA Provider<br/>TOTP/SMS]
            SP[Session Provider<br/>Session Management]
            LP[Lockout Provider<br/>Brute Force Protection]
        end

        subgraph "Repositories"
            UR[User Repository<br/>PostgreSQL]
            SR[Session Repository<br/>Valkey]
            ALR[Audit Log Repository<br/>PostgreSQL]
        end
    end

    subgraph "External"
        PG[(PostgreSQL)]
        VK[(Valkey)]
        PUL[(Pulsar)]
    end

    AC --> AS
    AS --> UP
    AS --> TP
    AS --> MFA
    AS --> SP
    AS --> LP

    UP --> UR
    SP --> SR
    AS --> ALR
    AS --> PUL

    UR --> PG
    SR --> VK
    ALR --> PG

    style AC fill:#058192,stroke:#046d7a,color:#fff
```

**Auth Service Components:**

| Component | Responsibility |
|-----------|----------------|
| Auth Controller | REST endpoints for login, logout, refresh, MFA |
| Auth Orchestrator | Coordinates authentication flow |
| User Provider | Retrieves user credentials, validates password |
| Token Provider | Generates/validates JWT access and refresh tokens |
| MFA Provider | TOTP generation, SMS OTP delivery, verification |
| Session Provider | Creates/revokes sessions, tracks active sessions |
| Lockout Provider | Account lockout after failed attempts |
| User Repository | User credential storage in PostgreSQL |
| Session Repository | Active sessions in Valkey with TTL |
| Audit Log Repository | Security events for compliance |

---

#### 2.3.2 Tenant Service Components

```mermaid
graph TB
    subgraph "Tenant Service"
        TC[Tenant Controller<br/>REST API]
        TS[Tenant Orchestrator<br/>Business Logic]

        subgraph "Components"
            TM[Tenant Manager<br/>CRUD Operations]
            SP[Schema Provisioner<br/>DB Schema Setup]
            LC[License Checker<br/>Entitlement Validation]
            CM[Config Manager<br/>Tenant Settings]
            QM[Quota Manager<br/>Resource Limits]
        end

        subgraph "Repositories"
            TR[Tenant Repository<br/>PostgreSQL]
            CR[Config Repository<br/>PostgreSQL]
            LR[License Repository<br/>PostgreSQL]
        end
    end

    subgraph "External"
        PG[(PostgreSQL)]
        PUL[(Pulsar)]
        VK[(Valkey)]
    end

    TC --> TS
    TS --> TM
    TS --> SP
    TS --> LC
    TS --> CM
    TS --> QM

    TM --> TR
    CM --> CR
    LC --> LR
    SP --> PG
    TS --> PUL
    LC --> VK

    TR --> PG
    CR --> PG
    LR --> PG

    style TC fill:#058192,stroke:#046d7a,color:#fff
```

**Tenant Service Components:**

| Component | Responsibility |
|-----------|----------------|
| Tenant Controller | REST endpoints for tenant management |
| Tenant Orchestrator | Coordinates tenant operations |
| Tenant Manager | CRUD operations for tenant entities |
| Schema Provisioner | Creates/migrates tenant database schemas |
| License Checker | Validates tenant license entitlements |
| Config Manager | Manages tenant-specific configuration |
| Quota Manager | Enforces user, storage, API quotas |

---

#### 2.3.3 Workflow Service Components

```mermaid
graph TB
    subgraph "Workflow Service"
        WC[Workflow Controller<br/>REST API]
        WO[Workflow Orchestrator<br/>Business Logic]

        subgraph "Flowable Engine"
            PE[Process Engine<br/>BPMN Execution]
            TE[Task Engine<br/>Human Tasks]
            FE[Form Engine<br/>Dynamic Forms]
            RE[Rules Engine<br/>DMN Decisions]
        end

        subgraph "Components"
            PD[Process Deployer<br/>BPMN Deployment]
            TM[Task Manager<br/>Task Assignment]
            DM[Delegation Manager<br/>Authority Delegation]
            EM[Escalation Manager<br/>SLA Monitoring]
            HM[History Manager<br/>Process History]
        end

        subgraph "Repositories"
            PR[Process Repository<br/>PostgreSQL]
            TDR[Task Repository<br/>PostgreSQL]
        end
    end

    subgraph "External"
        PG[(PostgreSQL)]
        PUL[(Pulsar)]
        JG[(JanusGraph)]
    end

    WC --> WO
    WO --> PE
    WO --> TE
    WO --> FE
    WO --> RE

    WO --> PD
    WO --> TM
    WO --> DM
    WO --> EM
    WO --> HM

    TM --> JG
    PE --> PR
    TE --> TDR
    WO --> PUL

    PR --> PG
    TDR --> PG

    style WC fill:#058192,stroke:#046d7a,color:#fff
    style PE fill:#ff6b35,stroke:#cc5529,color:#fff
```

**Workflow Service Components:**

| Component | Responsibility |
|-----------|----------------|
| Workflow Controller | REST endpoints for process and task operations |
| Workflow Orchestrator | Coordinates workflow operations |
| Process Engine | Flowable BPMN process execution |
| Task Engine | Human task management and assignment |
| Form Engine | Dynamic form rendering for user tasks |
| Rules Engine | DMN decision table execution |
| Process Deployer | BPMN/DMN deployment and versioning |
| Task Manager | Task assignment based on roles and delegation |
| Delegation Manager | Authority delegation chains |
| Escalation Manager | SLA monitoring and escalation triggers |
| History Manager | Process execution history and audit |

---

#### 2.3.4 Graph Query Service Components

```mermaid
graph TB
    subgraph "Graph Query Service"
        GC[Graph Controller<br/>REST API]
        GO[Graph Orchestrator<br/>Business Logic]

        subgraph "Query Components"
            HQ[Hierarchy Query<br/>Org Traversal]
            PQ[Permission Query<br/>RBAC Resolution]
            RQ[Relationship Query<br/>Entity Relations]
            AQ[Approval Query<br/>Workflow Chains]
            SQ[Shortest Path Query<br/>Path Finding]
        end

        subgraph "Caching"
            CC[Cache Coordinator<br/>Cache Strategy]
            HC[Hierarchy Cache<br/>Org Tree Cache]
            PC[Permission Cache<br/>RBAC Cache]
        end

        subgraph "Repositories"
            GR[Graph Repository<br/>JanusGraph]
            VR[Valkey Repository<br/>Cache Store]
        end
    end

    subgraph "External"
        JG[(JanusGraph)]
        VK[(Valkey)]
    end

    GC --> GO
    GO --> HQ
    GO --> PQ
    GO --> RQ
    GO --> AQ
    GO --> SQ

    GO --> CC
    CC --> HC
    CC --> PC

    HQ --> GR
    PQ --> GR
    RQ --> GR
    AQ --> GR
    SQ --> GR

    HC --> VR
    PC --> VR

    GR --> JG
    VR --> VK

    style GC fill:#058192,stroke:#046d7a,color:#fff
    style JG fill:#ff6b35,stroke:#cc5529,color:#fff
```

**Graph Query Service Components:**

| Component | Responsibility |
|-----------|----------------|
| Graph Controller | REST endpoints for graph queries |
| Graph Orchestrator | Coordinates query execution and caching |
| Hierarchy Query | Organization tree traversals |
| Permission Query | RBAC permission resolution via graph |
| Relationship Query | Entity relationship lookups |
| Approval Query | Approval chain determination |
| Shortest Path Query | Find shortest path between entities |
| Cache Coordinator | Determines cache hit/miss, TTL management |
| Hierarchy Cache | Cached organization hierarchies |
| Permission Cache | Cached permission resolutions |

---

## 3. Data Flow Diagrams

### 3.1 User Registration Flow

```mermaid
sequenceDiagram
    participant C as Client
    participant GW as API Gateway
    participant US as User Service
    participant TS as Tenant Service
    participant PG as PostgreSQL
    participant PUL as Pulsar
    participant GS as Graph Sync
    participant JG as JanusGraph
    participant NS as Notification Service

    C->>GW: POST /api/v1/users
    GW->>GW: Validate JWT, Extract Tenant
    GW->>US: Forward Request + Tenant Context

    US->>TS: Validate Tenant Active
    TS-->>US: Tenant Valid

    US->>US: Validate User Data
    US->>PG: INSERT user (tenant schema)
    PG-->>US: User Created (ID: 123)

    US->>PUL: Publish UserCreated Event
    US-->>GW: 201 Created
    GW-->>C: User Response

    PUL->>GS: Consume UserCreated
    GS->>JG: Create User Vertex
    GS->>JG: Create Edges (Reports To, etc.)

    PUL->>NS: Consume UserCreated
    NS->>NS: Send Welcome Email
```

### 3.2 Service Request Processing Flow

```mermaid
sequenceDiagram
    participant C as Citizen
    participant GW as API Gateway
    participant WS as Workflow Service
    participant GQ as Graph Query
    participant PG as PostgreSQL
    participant PUL as Pulsar
    participant NS as Notification

    C->>GW: POST /api/v1/requests
    GW->>WS: Start Process Instance

    WS->>PG: Create Request Record
    WS->>WS: Start BPMN Process
    WS->>GQ: Get Approval Chain
    GQ-->>WS: Approvers List

    WS->>WS: Create First Task
    WS->>PG: Save Task Assignment
    WS->>PUL: Publish TaskAssigned
    WS-->>GW: 201 Process Started
    GW-->>C: Request ID + Status

    PUL->>NS: Consume TaskAssigned
    NS->>NS: Notify Approver (Email/SMS)
```

### 3.3 Graph Synchronization Flow (CQRS)

```mermaid
sequenceDiagram
    participant US as User Service
    participant PG as PostgreSQL
    participant PUL as Pulsar
    participant GS as Graph Sync Service
    participant JG as JanusGraph
    participant VK as Valkey
    participant GQ as Graph Query Service

    Note over US,GQ: WRITE PATH
    US->>PG: UPDATE user SET manager_id = 456
    US->>PUL: Publish UserUpdated (manager changed)

    Note over US,GQ: ASYNC SYNC
    PUL->>GS: Consume UserUpdated
    GS->>GS: Transform to Graph Operations
    GS->>JG: Remove old REPORTS_TO edge
    GS->>JG: Create new REPORTS_TO edge
    GS->>VK: Invalidate hierarchy cache

    Note over US,GQ: READ PATH
    GQ->>VK: Check cache for hierarchy
    VK-->>GQ: Cache Miss
    GQ->>JG: g.V(userId).repeat(out('REPORTS_TO')).emit()
    JG-->>GQ: Hierarchy Result
    GQ->>VK: Store in cache (TTL 5min)
    GQ-->>US: Return Hierarchy
```

---

## 4. Interface Specifications

### 4.1 Internal Service Interfaces

#### 4.1.1 Auth Service API

| Endpoint | Method | Description | Auth Required |
|----------|--------|-------------|---------------|
| `/api/v1/auth/login` | POST | User login with credentials | No |
| `/api/v1/auth/logout` | POST | Invalidate session | Yes |
| `/api/v1/auth/refresh` | POST | Refresh access token | Refresh Token |
| `/api/v1/auth/mfa/setup` | POST | Initialize MFA setup | Yes |
| `/api/v1/auth/mfa/verify` | POST | Verify MFA code | Partial |
| `/api/v1/auth/sessions` | GET | List active sessions | Yes |
| `/api/v1/auth/sessions/{id}` | DELETE | Revoke specific session | Yes |

#### 4.1.2 Tenant Service API

| Endpoint | Method | Description | Auth Required |
|----------|--------|-------------|---------------|
| `/api/v1/tenants` | GET | List all tenants | Platform Admin |
| `/api/v1/tenants` | POST | Create new tenant | Platform Admin |
| `/api/v1/tenants/{id}` | GET | Get tenant details | Tenant Admin |
| `/api/v1/tenants/{id}` | PUT | Update tenant | Platform Admin |
| `/api/v1/tenants/{id}/activate` | POST | Activate tenant | Platform Admin |
| `/api/v1/tenants/{id}/suspend` | POST | Suspend tenant | Platform Admin |
| `/api/v1/tenants/{id}/config` | GET | Get tenant config | Tenant Admin |
| `/api/v1/tenants/{id}/config` | PATCH | Update config | Tenant Admin |

#### 4.1.3 User Service API

| Endpoint | Method | Description | Auth Required |
|----------|--------|-------------|---------------|
| `/api/v1/users` | GET | List users (paginated) | User Read |
| `/api/v1/users` | POST | Create user | User Create |
| `/api/v1/users/{id}` | GET | Get user details | User Read |
| `/api/v1/users/{id}` | PUT | Update user | User Update |
| `/api/v1/users/{id}` | DELETE | Soft delete user | User Delete |
| `/api/v1/users/{id}/roles` | GET | Get user roles | User Read |
| `/api/v1/users/{id}/roles` | PUT | Assign roles | Role Assign |
| `/api/v1/users/me` | GET | Current user profile | Authenticated |

#### 4.1.4 Workflow Service API

| Endpoint | Method | Description | Auth Required |
|----------|--------|-------------|---------------|
| `/api/v1/processes/definitions` | GET | List process definitions | Process Read |
| `/api/v1/processes/instances` | POST | Start process instance | Process Create |
| `/api/v1/processes/instances/{id}` | GET | Get instance status | Process Read |
| `/api/v1/tasks` | GET | List my tasks | Authenticated |
| `/api/v1/tasks/{id}` | GET | Get task details | Task Assignee |
| `/api/v1/tasks/{id}/complete` | POST | Complete task | Task Assignee |
| `/api/v1/tasks/{id}/claim` | POST | Claim task | Task Candidate |
| `/api/v1/tasks/{id}/delegate` | POST | Delegate task | Task Assignee |

#### 4.1.5 Graph Query Service API

| Endpoint | Method | Description | Auth Required |
|----------|--------|-------------|---------------|
| `/api/v1/graph/hierarchy/{userId}` | GET | Get reporting hierarchy | Graph Read |
| `/api/v1/graph/subordinates/{userId}` | GET | Get all subordinates | Graph Read |
| `/api/v1/graph/permissions/{userId}` | GET | Get effective permissions | Graph Read |
| `/api/v1/graph/approval-chain/{requestType}` | GET | Get approval chain | Graph Read |
| `/api/v1/graph/shortest-path` | POST | Find shortest path | Graph Read |

### 4.2 Event Schemas

#### 4.2.1 UserCreated Event

```json
{
  "eventId": "uuid",
  "eventType": "UserCreated",
  "timestamp": "2026-02-03T12:00:00Z",
  "tenantId": "mof",
  "correlationId": "uuid",
  "payload": {
    "userId": "uuid",
    "email": "user@mof.gov.ae",
    "firstName": "Ahmed",
    "lastName": "Hassan",
    "organizationId": "uuid",
    "managerId": "uuid",
    "roles": ["EMPLOYEE"],
    "createdBy": "uuid"
  }
}
```

#### 4.2.2 TaskAssigned Event

```json
{
  "eventId": "uuid",
  "eventType": "TaskAssigned",
  "timestamp": "2026-02-03T12:00:00Z",
  "tenantId": "mof",
  "correlationId": "uuid",
  "payload": {
    "taskId": "uuid",
    "processInstanceId": "uuid",
    "processDefinitionKey": "service-request",
    "taskName": "Manager Approval",
    "assigneeId": "uuid",
    "candidateGroups": ["MANAGERS"],
    "dueDate": "2026-02-05T12:00:00Z",
    "priority": "NORMAL",
    "variables": {
      "requestId": "uuid",
      "requestType": "LEAVE_REQUEST"
    }
  }
}
```

#### 4.2.3 OrgStructureChanged Event

```json
{
  "eventId": "uuid",
  "eventType": "OrgStructureChanged",
  "timestamp": "2026-02-03T12:00:00Z",
  "tenantId": "mof",
  "correlationId": "uuid",
  "payload": {
    "changeType": "MANAGER_CHANGED",
    "userId": "uuid",
    "previousManagerId": "uuid",
    "newManagerId": "uuid",
    "effectiveDate": "2026-02-03",
    "changedBy": "uuid"
  }
}
```

---

## 5. Component Deployment Mapping

### 5.1 Kubernetes Workloads

| Component | Workload Type | Replicas | CPU Request | Memory Request | CPU Limit | Memory Limit |
|-----------|---------------|----------|-------------|----------------|-----------|--------------|
| api-gateway | Deployment | 3 | 500m | 512Mi | 2000m | 2Gi |
| auth-service | Deployment | 3 | 250m | 256Mi | 1000m | 1Gi |
| tenant-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| user-service | Deployment | 3 | 250m | 256Mi | 1000m | 1Gi |
| org-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| workflow-service | Deployment | 3 | 500m | 512Mi | 2000m | 2Gi |
| file-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| notification-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| graph-query-service | Deployment | 3 | 500m | 512Mi | 2000m | 2Gi |
| graph-sync-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| audit-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| search-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| report-service | Deployment | 2 | 250m | 256Mi | 1000m | 1Gi |
| postgresql | StatefulSet | 3 | 2000m | 4Gi | 4000m | 8Gi |
| janusgraph | StatefulSet | 3 | 1000m | 2Gi | 2000m | 4Gi |
| pulsar | StatefulSet | 3 | 1000m | 2Gi | 2000m | 4Gi |
| valkey | StatefulSet | 3 | 500m | 1Gi | 1000m | 2Gi |
| meilisearch | StatefulSet | 2 | 500m | 1Gi | 1000m | 2Gi |

### 5.2 Horizontal Pod Autoscaling

| Service | Min Replicas | Max Replicas | CPU Target | Memory Target |
|---------|--------------|--------------|------------|---------------|
| api-gateway | 3 | 10 | 70% | - |
| auth-service | 3 | 8 | 70% | - |
| user-service | 3 | 8 | 70% | - |
| workflow-service | 3 | 10 | 70% | - |
| graph-query-service | 3 | 10 | 70% | - |

---

## 6. Cross-Cutting Concerns

### 6.1 Logging Strategy

All services implement structured logging with consistent fields:

```json
{
  "timestamp": "2026-02-03T12:00:00.000Z",
  "level": "INFO",
  "service": "user-service",
  "traceId": "abc123",
  "spanId": "def456",
  "tenantId": "mof",
  "userId": "user-123",
  "message": "User created successfully",
  "context": {
    "newUserId": "user-456",
    "action": "CREATE_USER"
  }
}
```

### 6.2 Error Handling

Standard error response format:

```json
{
  "error": {
    "code": "USER_NOT_FOUND",
    "message": "User with ID 'xyz' was not found",
    "traceId": "abc123",
    "timestamp": "2026-02-03T12:00:00Z",
    "details": [
      {
        "field": "userId",
        "message": "Invalid user identifier"
      }
    ]
  }
}
```

### 6.3 Health Checks

Each service exposes:
- `/actuator/health/liveness` - Kubernetes liveness probe
- `/actuator/health/readiness` - Kubernetes readiness probe
- `/actuator/health` - Full health status with dependencies

---

## 7. Traceability Matrix

| Requirement | Component | Interface |
|-------------|-----------|-----------|
| FR-001: User Authentication | Auth Service | `/api/v1/auth/*` |
| FR-002: Multi-Factor Auth | Auth Service | `/api/v1/auth/mfa/*` |
| FR-003: Tenant Management | Tenant Service | `/api/v1/tenants/*` |
| FR-004: User Management | User Service | `/api/v1/users/*` |
| FR-005: Org Hierarchy | Org Service, Graph Query | `/api/v1/orgs/*`, `/api/v1/graph/hierarchy/*` |
| FR-006: Workflow Processing | Workflow Service | `/api/v1/processes/*`, `/api/v1/tasks/*` |
| FR-007: Approval Chains | Graph Query Service | `/api/v1/graph/approval-chain/*` |
| FR-008: Notifications | Notification Service | Event-driven (Pulsar) |
| FR-009: File Management | File Service | `/api/v1/files/*` |
| FR-010: Audit Logging | Audit Service | Event-driven (Pulsar) |
| NFR-001: Security | All Services | JWT, mTLS, RLS |
| NFR-002: Performance | Graph Query, Valkey | Caching, Read replicas |

---

## 8. Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Technical Lead | | | |
| Solution Architect | | | |
| Security Architect | | | |
| Development Lead | | | |

---

## 9. Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-02-03 | Claude | Initial document creation |
