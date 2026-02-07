# API Specifications

**Status:** Complete

This section contains the API specifications for the Government Enterprise Multi-Tenant Platform.

## Documents

| Document | Description | Status |
|----------|-------------|--------|
| [API-001: OpenAPI Specification](API-001-OPENAPI-SPECIFICATION.md) | Complete REST API documentation | Complete |

## Overview

The API follows REST principles with OpenAPI 3.1 specification:

### API Categories

- **Authentication API**: Login, logout, MFA, token refresh
- **User Management API**: User CRUD, role assignment, profile
- **Organization API**: Organization hierarchy, user listing
- **Service Request API**: Request lifecycle, comments, attachments
- **Workflow API**: Task management, claims, delegation
- **Graph Query API**: Hierarchy, permissions, approval chains
- **File Management API**: Upload, download, metadata

### Standards

| Standard | Value |
|----------|-------|
| Protocol | HTTPS (TLS 1.3) |
| Format | JSON |
| Authentication | OAuth 2.0 / JWT |
| Versioning | URL path (/api/v1/) |
| Date Format | ISO 8601 |

---

[Back to Design Overview](../index.md)
