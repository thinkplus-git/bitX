# Security Architecture

**Status:** Complete

This section contains the security architecture specifications for the Government Enterprise Multi-Tenant Platform.

## Documents

| Document | Description | Status |
|----------|-------------|--------|
| [SEC-001: Security Architecture](SEC-001-SECURITY-ARCHITECTURE.md) | Complete security design | Complete |

## Overview

The security architecture implements defense-in-depth with:

### Security Layers

- **Perimeter**: WAF, DDoS protection, rate limiting
- **Network**: 3-tier DMZ, TLS 1.3, mTLS, firewall rules
- **Application**: OAuth 2.0, JWT, RBAC/ABAC
- **Data**: Schema isolation, RLS, AES-256 encryption
- **Audit**: Immutable logs, real-time alerts, compliance

### Key Security Features

- Multi-factor authentication (TOTP, SMS)
- Tenant isolation at all layers
- Column-level encryption for PII
- Comprehensive audit logging
- STRIDE threat model
- ISO 27001 / SOC 2 aligned controls

---

[Back to Design Overview](../index.md)
