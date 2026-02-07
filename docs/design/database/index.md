# Database Design

**Status:** Complete

This section contains the database design specifications for the Government Enterprise Multi-Tenant Platform.

## Documents

| Document | Description | Status |
|----------|-------------|--------|
| [DB-001: Database Design](DB-001-DATABASE-DESIGN.md) | Complete database design with schemas and queries | Complete |

## Overview

The database design implements a CQRS architecture with:

- **PostgreSQL**: Primary transactional database with schema-per-tenant isolation
- **JanusGraph**: Graph database for hierarchy and permission queries
- **Data Sync**: Event-driven synchronization via Apache Pulsar

### Key Features

- Schema isolation per tenant for security
- Row Level Security (RLS) for defense in depth
- Partitioned audit logs for performance
- Graph model for complex relationship queries
- Optimized indexes for common query patterns

---

[Back to Design Overview](../index.md)
