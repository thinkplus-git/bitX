# Government Enterprise Multi-Tenant Platform

## Claude Agent for Product Management

This directory contains a comprehensive Claude Agent setup for managing the complete product lifecycle of a government-wide enterprise multi-tenant platform.

---

## Documentation Portal

### Quick Start - View the Portal

```bash
# Install dependencies (first time only)
pip install -r requirements.txt

# Start the documentation portal
./scripts/setup-portal.sh serve
```

Then open **http://localhost:8000** in your browser.

### Portal Features

- Real-time project dashboard
- Phase progress tracking
- All artifacts in searchable format
- Dark/light theme support
- Mobile responsive

---

## Claude Agent Quick Start

### 1. Using with Claude Code CLI
```bash
cd /Users/mksulty/Claude/gov-platform-agent
claude
```

### 2. Using with Claude.ai Projects
1. Create a new Project in Claude.ai
2. Upload all files from this directory
3. Copy contents from `CLAUDE_AGENT_PROMPT.md` to Project Instructions

### 3. Using with Claude API
See `CLAUDE_AGENT_PROMPT.md` for API integration example.

---

## Directory Structure

```
gov-platform-agent/
├── README.md                   # This file
├── AGENT_MANIFEST.md           # Agent configuration and capabilities
├── PROJECT_STATUS.md           # Current progress tracking
├── DECISIONS_LOG.md            # Architecture Decision Records (ADRs)
├── CLAUDE_AGENT_PROMPT.md      # System prompt for Claude
│
├── 01-requirements/            # Phase 1: Requirement Discovery
│   ├── business-requirements/
│   │   └── BRD-001-PLATFORM-OVERVIEW.md
│   ├── functional-requirements/
│   │   └── FRS-001-CORE-MODULES.md
│   ├── non-functional-requirements/
│   │   ├── NFR-001-SECURITY.md
│   │   └── NFR-002-PERFORMANCE.md
│   ├── stakeholders/
│   │   └── STAKEHOLDER-ANALYSIS.md
│   ├── use-cases/
│   └── traceability/
│
├── 02-design/                  # Phase 2: Design (pending)
├── 03-build/                   # Phase 3: Build (pending)
├── 04-test/                    # Phase 4: Test (pending)
│
└── artifacts/
    └── ARTIFACT_REGISTRY.md    # Index of all artifacts
```

---

## Current Status

| Phase | Progress | Status |
|-------|----------|--------|
| 1. Requirement Discovery | 60% | 🔄 In Progress |
| 2. Design | 0% | ⏳ Pending |
| 3. Build | 0% | ⏳ Pending |
| 4. Test | 0% | ⏳ Pending |

---

## Completed Artifacts

### Phase 1: Requirements
- ✅ Agent Manifest
- ✅ Project Status Dashboard
- ✅ Architecture Decisions (7 ADRs)
- ✅ Business Requirements Document
- ✅ NFR - Security Requirements
- ✅ NFR - Performance Requirements
- ✅ Stakeholder Analysis
- ✅ Functional Requirements Specification
- ✅ Artifact Registry

---

## Key Architecture Decisions

| ID | Decision | Status |
|----|----------|--------|
| ADR-001 | Dual Database (PostgreSQL + JanusGraph) | Accepted |
| ADR-002 | Schema-per-Tenant Multi-tenancy | Accepted |
| ADR-003 | 3-Tier DMZ Architecture | Accepted |
| ADR-004 | Apache Pulsar for Events | Accepted |
| ADR-005 | Open Source Only (MIT/Apache/BSD) | Accepted |
| ADR-006 | JanusGraph with Cassandra Backend | Accepted |
| ADR-007 | Custom Authentication Service | Accepted |

---

## Technology Stack

| Layer | Technology | License |
|-------|------------|---------|
| Frontend | Angular 17 + Material | MIT |
| API Gateway | Spring Cloud Gateway | Apache 2.0 |
| Backend | Spring Boot 3.x | Apache 2.0 |
| Relational DB | PostgreSQL | PostgreSQL |
| Graph DB | JanusGraph | Apache 2.0 |
| Search | Meilisearch | MIT |
| Cache | Valkey | BSD-3 |
| Message Queue | Apache Pulsar | Apache 2.0 |
| Workflow | Flowable Community | Apache 2.0 |
| File Storage | SeaweedFS | Apache 2.0 |
| Containers | Kubernetes | Apache 2.0 |
| Monitoring | Prometheus + Grafana | Apache 2.0 |

---

## Agent Commands

| Command | Description |
|---------|-------------|
| `/phase status` | Show current phase progress |
| `/phase next` | Move to next phase |
| `/generate [type]` | Generate specific artifact |
| `/list artifacts` | List all artifacts |
| `/status` | Overall project status |
| `/decisions` | View architecture decisions |

---

## Next Steps

1. Complete remaining Phase 1 artifacts:
   - Use Case Diagrams
   - Use Case Descriptions
   - Requirements Traceability Matrix

2. Validate Phase 1 completion

3. Begin Phase 2 (Design):
   - Solution Architecture Document
   - High-Level Design
   - Database Schema Design
   - API Specifications

---

## Contact

For questions or issues with the agent setup, refer to the `CLAUDE_AGENT_PROMPT.md` for customization options.
