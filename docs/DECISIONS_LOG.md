# Architecture Decision Records (ADR)

## Government Enterprise Multi-Tenant Platform

---

## ADR-001: Dual Database Architecture (PostgreSQL + JanusGraph)

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team

### Context
The platform requires handling complex object relationships (organizational hierarchies, permissions, workflows) while maintaining ACID compliance for transactional data. Previous experience showed that heavy JOIN queries in relational databases cause deadlocks and performance degradation.

### Decision
Implement CQRS (Command Query Responsibility Segregation) with:
- **PostgreSQL** as the source of truth for write operations (ACID, transactions)
- **JanusGraph** as the query layer for relationship-heavy read operations

### Consequences
**Positive:**
- Eliminates deadlocks from complex relationship queries
- O(1) graph traversal vs O(n²) SQL JOINs
- Clear separation of concerns

**Negative:**
- Increased infrastructure complexity
- Eventual consistency between databases (~100ms)
- Additional sync logic required

**Risks:**
- Data inconsistency if sync fails (mitigated by idempotent handlers)
- Increased operational overhead (mitigated by comprehensive monitoring)

---

## ADR-002: Schema-Per-Tenant Multi-Tenancy

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team

### Context
The platform must support multiple government entities (tenants) with strict data isolation requirements while maintaining operational efficiency.

### Options Considered
1. **Database-per-tenant:** Complete isolation, high resource cost
2. **Schema-per-tenant:** Good isolation, moderate resource cost
3. **Shared schema with tenant_id:** Low isolation, low cost

### Decision
Implement schema-per-tenant with Row Level Security (RLS) as additional protection.

```
PostgreSQL Instance
├── Schema: platform_admin
├── Schema: tenant_mof
├── Schema: tenant_moe
└── Schema: tenant_moh
```

### Consequences
**Positive:**
- Strong tenant isolation at database level
- Easier backup/restore per tenant
- Tenant-specific customizations possible

**Negative:**
- Schema management complexity
- Connection pool per schema
- Migration coordination required

---

## ADR-003: 3-Tier DMZ Architecture

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team, Security Team

### Context
Government deployment requires compliance with security standards including network segmentation and defense in depth.

### Decision
Implement 3-tier architecture:
- **Tier 1 (DMZ):** NGINX, WAF, Static assets
- **Tier 2 (Application):** Kubernetes cluster with microservices
- **Tier 3 (Database):** PostgreSQL, JanusGraph, Pulsar, Valkey

### Network Rules
- Internet → Tier 1: Port 443 only
- Tier 1 → Tier 2: Port 8443 only
- Tier 2 → Tier 3: Specific ports, specific IPs
- No direct Internet access from Tier 2 or Tier 3

### Consequences
**Positive:**
- Defense in depth
- Compliance with government security standards
- Clear security boundaries

**Negative:**
- Increased latency (minimal)
- Complex firewall management
- Certificate management across tiers

---

## ADR-004: Apache Pulsar for Event Streaming

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team

### Context
Need event streaming for CQRS sync, workflow events, and inter-service communication. Must be open source with permissive license.

### Options Considered
| Option | License | Multi-tenancy | Verdict |
|--------|---------|---------------|---------|
| Apache Kafka | Apache 2.0 | Limited | ❌ |
| Apache Pulsar | Apache 2.0 | Native | ✅ |
| RabbitMQ | MPL 2.0 | Limited | ❌ |
| NATS | Apache 2.0 | Limited | ❌ |

### Decision
Use Apache Pulsar for its native multi-tenancy support and Apache 2.0 license.

### Consequences
**Positive:**
- Native tenant isolation at topic level
- Tiered storage (hot/cold)
- Geo-replication support

**Negative:**
- Smaller community than Kafka
- More complex setup
- Higher resource requirements

---

## ADR-005: Open Source Only (MIT/Apache/BSD)

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team, Legal

### Context
The platform must avoid commercial licenses and copyleft licenses (GPL) that could impose restrictions on deployment or derivative works.

### Decision
All technology components must be licensed under:
- MIT License
- Apache License 2.0
- BSD License (2-clause or 3-clause)
- PostgreSQL License

### Excluded Licenses
- GPL (any version)
- LGPL
- AGPL
- Commercial/Proprietary
- BSL (Business Source License)

### Technology Replacements Made
| Original | Replacement | License |
|----------|-------------|---------|
| Neo4j Enterprise | JanusGraph | Apache 2.0 |
| Keycloak | Custom Auth | Apache 2.0 |
| Elasticsearch | Meilisearch | MIT |
| Redis | Valkey | BSD-3 |
| Kong | Spring Cloud Gateway | Apache 2.0 |

---

## ADR-006: JanusGraph with Cassandra Backend

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team

### Context
JanusGraph requires a storage backend. Options include Cassandra, HBase, and BerkeleyDB.

### Decision
Use Apache Cassandra as JanusGraph storage backend.

### Rationale
- Apache 2.0 license
- Horizontal scalability
- High availability
- Production-proven at scale

### Consequences
**Positive:**
- Linear scalability
- No single point of failure
- Strong community support

**Negative:**
- Additional infrastructure component
- Cassandra operational complexity
- Eventual consistency model

---

## ADR-007: Custom Authentication Service

**Date:** 2026-02-03
**Status:** Accepted
**Deciders:** Product Team, Security Team

### Context
Need identity and access management. Keycloak was considered but has licensing complexity for government deployments.

### Decision
Build custom authentication service using:
- Spring Security (Apache 2.0)
- JWT tokens with RSA signing
- OAuth 2.0 / OpenID Connect protocols

### Consequences
**Positive:**
- Full control over authentication flow
- No external license dependencies
- Customizable for government requirements

**Negative:**
- Development effort required
- Security review responsibility
- Maintenance burden

---

## ADR Template

```markdown
## ADR-XXX: [Title]

**Date:** YYYY-MM-DD
**Status:** Proposed | Accepted | Deprecated | Superseded
**Deciders:** [List of people involved]

### Context
[Describe the issue that motivates this decision]

### Decision
[Describe the decision and its rationale]

### Consequences
**Positive:**
- [List positive outcomes]

**Negative:**
- [List negative outcomes or trade-offs]

**Risks:**
- [List identified risks and mitigations]
```
