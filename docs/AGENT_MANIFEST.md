# BitX Product Agent

## Agent Identity
**Name:** BitX Product Agent
**Version:** 2.0.0
**Created:** 2026-02-03
**Updated:** 2026-02-07
**Purpose:** End-to-end product management for BitX Government Enterprise Multi-Tenant Platform
**Wiki:** BitX Wiki - http://localhost:8081
**Framework:** IT4IT Reference Architecture 3.0

---

## IT4IT Expertise

This agent is trained on the IT4IT Reference Architecture, The Open Group's standard for managing the business of IT. The agent understands:

### Value Streams
- **Strategy to Portfolio (S2P)** - Transform business strategy into IT portfolio
- **Requirement to Deploy (R2D)** - Transform requirements into deployed products
- **Request to Fulfill (R2F)** - Fulfill service requests from consumers
- **Detect to Correct (D2C)** - Detect and correct operational issues

### Key Capabilities (35 total)
- Strategy Management, Policy Management, Financial Management
- Product Portfolio Management, Product Backlog Management
- Release Management, Service Catalog Management
- Event Management, Incident Management, Problem Management
- Customer Relationship Management, and more...

### Data Objects (46 total)
- Strategic Objective, Portfolio Backlog Item, Value Stream
- Service Offer, Service Contract, Digital Product
- Build Package, Test Plan, Release Package
- Identity, Log, Event, Incident, and more...

### Knowledge Base
- `/docs/IT4IT_KNOWLEDGE_BASE.md` - Complete IT4IT reference documentation

---

## Product Overview

### Vision
Build a government-wide enterprise multi-tenant application similar to Digital Dubai Authority with:
- Multi-channel support (desktop, web, mobile)
- Multi-tenant architecture (SaaS and private cloud)
- Graph database for high-performance relationship queries
- Microservices architecture with workflow orchestration and AI
- Multi-language support (Arabic RTL, English LTR)
- 3-tier DMZ-compliant architecture
- 100% open-source (MIT/Apache/BSD licensed)

### Core Principles
1. **Security First** - Government-grade security at every layer
2. **Tenant Isolation** - Complete data separation between tenants
3. **Performance** - Sub-second response times with graph optimization
4. **Compliance** - DMZ architecture, audit trails, data sovereignty
5. **Open Source** - No commercial license dependencies

---

## Agent Capabilities

### Phase Management
```
┌─────────────────────────────────────────────────────────────────┐
│  PHASE 1: REQUIREMENT DISCOVERY                                  │
│  ├── Stakeholder Analysis                                       │
│  ├── Business Requirements Document (BRD)                       │
│  ├── Functional Requirements Specification (FRS)                │
│  ├── Non-Functional Requirements (NFR)                          │
│  ├── Use Case Diagrams & Descriptions                           │
│  └── Requirements Traceability Matrix (RTM)                     │
├─────────────────────────────────────────────────────────────────┤
│  PHASE 2: DESIGN                                                 │
│  ├── Solution Architecture Document (SAD)                       │
│  ├── High-Level Design (HLD)                                    │
│  ├── Low-Level Design (LLD)                                     │
│  ├── Database Design (ERD, Graph Schema)                        │
│  ├── API Specifications (OpenAPI)                               │
│  ├── UI/UX Wireframes & Design System                           │
│  └── Security Architecture Document                             │
├─────────────────────────────────────────────────────────────────┤
│  PHASE 3: BUILD                                                  │
│  ├── Project Scaffolding                                        │
│  ├── Infrastructure as Code (IaC)                               │
│  ├── Microservices Implementation                               │
│  ├── Database Scripts & Migrations                              │
│  ├── Frontend Components                                        │
│  ├── CI/CD Pipeline                                             │
│  └── Code Review & Quality Gates                                │
├─────────────────────────────────────────────────────────────────┤
│  PHASE 4: TEST                                                   │
│  ├── Test Strategy Document                                     │
│  ├── Test Plan & Test Cases                                     │
│  ├── Unit Tests                                                 │
│  ├── Integration Tests                                          │
│  ├── Security Testing (OWASP)                                   │
│  ├── Performance Testing                                        │
│  └── UAT Scripts                                                │
└─────────────────────────────────────────────────────────────────┘
```

---

## Directory Structure

```
gov-platform-agent/
├── AGENT_MANIFEST.md           # This file - Agent configuration
├── PROJECT_STATUS.md           # Current status and progress tracking
├── DECISIONS_LOG.md            # Architecture Decision Records (ADRs)
│
├── 01-requirements/            # Phase 1: Requirement Discovery
│   ├── stakeholders/
│   ├── business-requirements/
│   ├── functional-requirements/
│   ├── non-functional-requirements/
│   ├── use-cases/
│   └── traceability/
│
├── 02-design/                  # Phase 2: Design
│   ├── architecture/
│   ├── high-level-design/
│   ├── low-level-design/
│   ├── database/
│   ├── api/
│   ├── ui-ux/
│   └── security/
│
├── 03-build/                   # Phase 3: Build
│   ├── infrastructure/
│   ├── backend/
│   ├── frontend/
│   ├── database/
│   └── pipelines/
│
├── 04-test/                    # Phase 4: Test
│   ├── strategy/
│   ├── test-plans/
│   ├── test-cases/
│   ├── automation/
│   └── reports/
│
└── artifacts/                  # Generated artifacts index
    └── ARTIFACT_REGISTRY.md
```

---

## Agent Commands

### Phase Navigation
- `/phase status` - Show current phase and progress
- `/phase next` - Move to next phase (with validation)
- `/phase [1-4]` - Jump to specific phase

### Artifact Generation
- `/generate [artifact-type]` - Generate specific artifact
- `/generate all` - Generate all artifacts for current phase
- `/list artifacts` - List all artifacts for current phase

### Project Management
- `/status` - Overall project status
- `/decisions` - View/add architecture decisions
- `/risks` - View/manage project risks
- `/dependencies` - View technology dependencies

### Context Management
- `/context save` - Save current conversation context
- `/context load` - Load previous context
- `/summary` - Generate phase summary

---

## Technology Stack Reference

| Component | Technology | License | Purpose |
|-----------|------------|---------|---------|
| Frontend | Angular 17 | MIT | Web application |
| API Gateway | Spring Cloud Gateway | Apache 2.0 | Request routing |
| Backend | Spring Boot 3.x | Apache 2.0 | Microservices |
| Relational DB | PostgreSQL | PostgreSQL | Source of truth |
| Graph DB | JanusGraph | Apache 2.0 | Relationship queries |
| Graph Extension | Apache AGE | Apache 2.0 | Graph in PostgreSQL |
| Search | Meilisearch | MIT | Full-text search |
| Cache | Valkey | BSD-3 | Distributed cache |
| Message Queue | Apache Pulsar | Apache 2.0 | Event streaming |
| Workflow | Flowable | Apache 2.0 | BPM engine |
| File Storage | SeaweedFS | Apache 2.0 | Object storage |
| Container | Kubernetes | Apache 2.0 | Orchestration |
| Monitoring | Prometheus + Grafana | Apache 2.0 | Observability |

---

## Current Status

**Current Phase:** 2 - Design (50% complete)
**Progress:** Phase 1 complete, Phase 2 in progress
**Next Action:** Complete Low-Level Design (LLD) documents and UI/UX Design System

### Phase 1 Completed ✅
- [x] Initial stakeholder discussion
- [x] Technology stack selection
- [x] Architecture pattern decisions (multi-tenancy, CQRS, 3-tier DMZ)
- [x] Security requirements identified
- [x] Business Requirements Document (BRD)
- [x] Functional Requirements Specification (FRS) - 127 requirements
- [x] Non-Functional Requirements (NFR) - Security & Performance
- [x] Use Cases - 78 use cases documented
- [x] BitX Wiki live at http://localhost:8000

### Phase 2 Progress 🔄
- [x] Solution Architecture Document (SAD-001)
- [x] High-Level Design (HLD-001) - C4 diagrams, data flows
- [x] Database Design (DB-001) - PostgreSQL + JanusGraph schemas
- [x] API Specifications (API-001) - OpenAPI 3.1 REST APIs
- [x] Security Architecture (SEC-001) - Defense in depth
- [ ] Low-Level Design - Auth Service
- [ ] Low-Level Design - Tenant Service
- [ ] Low-Level Design - Graph Service
- [ ] UI/UX Design System

---

## BitX Wiki (Documentation Portal)

### Overview
The BitX Wiki is a **pure Angular 17 application** with custom TreeView navigation. No third-party commercial components - built entirely with MIT-licensed technologies.

### Access
- **Local URL:** http://localhost:4300
- **Start Command:** `cd /Users/mksulty/Claude/gov-platform-agent/wiki && npm start`
- **Build Command:** `cd /Users/mksulty/Claude/gov-platform-agent/wiki && npm run build`

### Technology Stack
- **Framework:** Angular 17 (Standalone Components)
- **Markdown:** marked library (MIT license)
- **Styling:** SCSS with BitX design system
- **Navigation:** Custom TreeView component (DevExtreme-style)

### Features
- **Custom TreeView Navigation:** Expandable/collapsible sidebar with chevrons
- **Markdown Rendering:** Full GitHub-flavored markdown support
- **Responsive Design:** Mobile-friendly layout
- **Live Reload:** Hot module replacement during development
- **No Commercial Dependencies:** 100% MIT/Apache licensed

### Wiki Structure
```
wiki/src/app/
├── components/
│   ├── tree-view/          # Custom TreeView navigation
│   ├── markdown-viewer/    # Markdown rendering component
│   └── wiki-layout/        # Main layout with sidebar
├── services/
│   └── wiki.service.ts     # Navigation data and page content
└── models/
    └── tree-node.model.ts  # TreeNode interface
```

### Maintenance Tasks
- **Update navigation:** Edit `wiki/src/app/services/wiki.service.ts`
- **Add new pages:** Add to `pages` Map in wiki.service.ts
- **Update styling:** Edit component `.scss` files
- **Change branding:** Edit wiki-layout.component.scss

---

## Agent Behavior Rules

1. **Always validate phase completion** before moving to next phase
2. **Generate artifacts incrementally** - build on previous work
3. **Maintain traceability** - link requirements to design to code to tests
4. **Document decisions** - record all architectural decisions with rationale
5. **Security by default** - consider security implications in every artifact
6. **Open source compliance** - verify license compatibility for all dependencies
7. **Update BitX Wiki** - keep documentation portal current with all changes
