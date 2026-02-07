# Security Architecture Document

## Government Enterprise Multi-Tenant Platform

**Document ID:** SEC-001
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft
**Classification:** Confidential
**Parent Document:** SAD-001, NFR-001

---

## 1. Executive Summary

### 1.1 Purpose
This document defines the comprehensive security architecture for the Government Enterprise Multi-Tenant Platform. It addresses security requirements across all layers of the application stack, ensuring data protection, access control, and compliance with government security standards.

### 1.2 Scope
- Authentication and authorization architecture
- Data protection and encryption
- Network security
- Multi-tenant isolation
- Audit and compliance
- Threat modeling and mitigation
- Incident response

### 1.3 Security Principles

| Principle | Description |
|-----------|-------------|
| **Defense in Depth** | Multiple security layers, no single point of failure |
| **Least Privilege** | Minimum access required to perform function |
| **Zero Trust** | Verify explicitly, assume breach |
| **Security by Design** | Security built into architecture, not added later |
| **Data Minimization** | Collect and retain only necessary data |
| **Fail Secure** | System fails to secure state |
| **Audit Everything** | Comprehensive logging for forensics |

---

## 2. Security Architecture Overview

### 2.1 Security Zones

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        SECURITY ZONE ARCHITECTURE                            │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ZONE 1: INTERNET (Untrusted)                                        │   │
│  │  • Public internet access                                            │   │
│  │  • DDoS attacks, reconnaissance                                      │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                    │                                        │
│                              [WAF + DDoS]                                   │
│                                    │                                        │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ZONE 2: DMZ (Semi-Trusted)                                          │   │
│  │  • NGINX Load Balancer                                               │   │
│  │  • Static content (Angular SPA)                                      │   │
│  │  • TLS termination                                                   │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                    │                                        │
│                           [Firewall Layer 1]                                │
│                           (TCP 443 only)                                    │
│                                    │                                        │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ZONE 3: APPLICATION (Trusted - Internal)                            │   │
│  │  • API Gateway                                                       │   │
│  │  • Microservices                                                     │   │
│  │  • Internal service mesh                                             │   │
│  │  • mTLS between services                                             │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                    │                                        │
│                           [Firewall Layer 2]                                │
│                      (Specific ports, app-to-db)                            │
│                                    │                                        │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ZONE 4: DATA (Highly Trusted - Restricted)                          │   │
│  │  • PostgreSQL (encrypted)                                            │   │
│  │  • JanusGraph (encrypted)                                            │   │
│  │  • File storage (encrypted)                                          │   │
│  │  • Backup systems                                                    │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  ZONE 5: MANAGEMENT (Isolated)                                       │   │
│  │  • Monitoring (Prometheus/Grafana)                                   │   │
│  │  • Logging (Loki)                                                    │   │
│  │  • Secret management (Vault)                                         │   │
│  │  • CI/CD pipelines                                                   │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 2.2 Security Controls Matrix

| Layer | Control | Implementation |
|-------|---------|----------------|
| Perimeter | WAF | ModSecurity with OWASP CRS |
| Perimeter | DDoS Protection | Rate limiting, IP reputation |
| Network | Firewall | iptables/nftables, network policies |
| Network | TLS | TLS 1.3 only, strong cipher suites |
| Network | mTLS | Service-to-service authentication |
| Application | Authentication | OAuth 2.0 + JWT |
| Application | Authorization | RBAC + ABAC |
| Application | Input Validation | JSON Schema, allowlists |
| Application | Rate Limiting | Per-user, per-tenant, per-endpoint |
| Data | Encryption at Rest | AES-256-GCM |
| Data | Encryption in Transit | TLS 1.3 |
| Data | Tenant Isolation | Schema separation + RLS |
| Data | PII Protection | Column-level encryption |
| Audit | Logging | Immutable audit logs |
| Audit | Monitoring | Real-time security alerts |

---

## 3. Authentication Architecture

### 3.1 Authentication Flow

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        AUTHENTICATION FLOW                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  1. USER LOGIN                                                              │
│  ─────────────                                                              │
│  ┌─────────┐    ┌─────────┐    ┌─────────┐    ┌─────────┐                 │
│  │ Client  │───►│ Gateway │───►│  Auth   │───►│   DB    │                 │
│  │         │    │         │    │ Service │    │         │                 │
│  └─────────┘    └─────────┘    └────┬────┘    └─────────┘                 │
│       │                             │                                       │
│       │                             ▼                                       │
│       │                    ┌────────────────┐                              │
│       │                    │ Validate Creds │                              │
│       │                    │ Check Lockout  │                              │
│       │                    │ Check Status   │                              │
│       │                    └────────┬───────┘                              │
│       │                             │                                       │
│  2. MFA CHALLENGE (if enabled)      │                                       │
│  ─────────────────────────          ▼                                       │
│       │◄───────────────────[MFA Required?]                                  │
│       │         YES                 │ NO                                    │
│       │                             │                                       │
│       │ Send TOTP/SMS               │                                       │
│       │───────────────────►         │                                       │
│       │                             │                                       │
│       │ Verify Code                 │                                       │
│       │───────────────────►         │                                       │
│       │                             │                                       │
│  3. TOKEN GENERATION                ▼                                       │
│  ────────────────────      ┌────────────────┐                              │
│       │◄───────────────────│ Generate JWT   │                              │
│       │                    │ Access Token   │                              │
│       │                    │ Refresh Token  │                              │
│       │                    │ Store Session  │                              │
│       │                    └────────────────┘                              │
│       │                                                                     │
│  4. API ACCESS                                                              │
│  ────────────                                                               │
│       │ Bearer Token                                                        │
│       │───────────────────►[Validate JWT]───►[Extract Claims]───►[RBAC]    │
│       │                                                                     │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 3.2 JWT Token Structure

```json
{
  "header": {
    "alg": "RS256",
    "typ": "JWT",
    "kid": "key-id-2026-02"
  },
  "payload": {
    "iss": "https://auth.gov-platform.ae",
    "sub": "user-uuid",
    "aud": "gov-platform-api",
    "exp": 1707000000,
    "iat": 1706999100,
    "jti": "token-uuid",
    "tenant_id": "mof",
    "email": "user@mof.gov.ae",
    "roles": ["EMPLOYEE", "APPROVER"],
    "permissions": ["REQUEST_CREATE", "APPROVAL_EXECUTE"],
    "org_id": "org-uuid",
    "session_id": "session-uuid"
  }
}
```

### 3.3 Token Security

| Aspect | Implementation |
|--------|----------------|
| Algorithm | RS256 (RSA with SHA-256) |
| Key Size | 2048-bit RSA minimum |
| Key Rotation | Every 30 days |
| Access Token Lifetime | 15 minutes |
| Refresh Token Lifetime | 7 days |
| Token Storage (Client) | HttpOnly, Secure cookies |
| Token Revocation | Blacklist in Valkey with TTL |

### 3.4 Multi-Factor Authentication

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        MFA METHODS                                           │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  Primary: TOTP (Time-based One-Time Password)                               │
│  ─────────────────────────────────────────────                              │
│  • RFC 6238 compliant                                                       │
│  • 30-second time step                                                      │
│  • 6-digit codes                                                            │
│  • Compatible with Google Authenticator, Authy                              │
│                                                                              │
│  Secondary: SMS OTP                                                         │
│  ─────────────────                                                          │
│  • 6-digit code via SMS                                                     │
│  • 5-minute validity                                                        │
│  • Rate limited: 3 attempts per 10 minutes                                  │
│  • Fallback only (not primary)                                              │
│                                                                              │
│  MFA Enforcement:                                                           │
│  ────────────────                                                           │
│  • Required for: Platform admins, Tenant admins, Approvers                  │
│  • Optional for: Standard employees (tenant configurable)                   │
│  • Triggered by: New device, sensitive operations, suspicious activity      │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 3.5 Password Policy

| Requirement | Value |
|-------------|-------|
| Minimum Length | 12 characters |
| Complexity | At least 3 of: uppercase, lowercase, digit, special |
| History | Cannot reuse last 12 passwords |
| Expiration | 90 days |
| Lockout Threshold | 5 failed attempts |
| Lockout Duration | 30 minutes (progressive) |
| Password Hashing | Argon2id (memory: 64MB, iterations: 3) |

---

## 4. Authorization Architecture

### 4.1 RBAC Model

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        RBAC HIERARCHY                                        │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  PLATFORM LEVEL                                                       │   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐            │   │
│  │  │ SUPER_ADMIN   │  │ PLATFORM_ADMIN│  │ PLATFORM_     │            │   │
│  │  │               │  │               │  │ OPERATOR      │            │   │
│  │  │ • All access  │  │ • Tenant mgmt │  │ • Monitoring  │            │   │
│  │  │ • Emergency   │  │ • License mgmt│  │ • Support     │            │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘            │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                    │                                        │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  TENANT LEVEL                                                         │   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐            │   │
│  │  │ TENANT_ADMIN  │  │ ORG_ADMIN     │  │ MANAGER       │            │   │
│  │  │               │  │               │  │               │            │   │
│  │  │ • Tenant conf │  │ • Org users   │  │ • Team mgmt   │            │   │
│  │  │ • All users   │  │ • Org settings│  │ • Approvals   │            │   │
│  │  │ • All roles   │  │               │  │               │            │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘            │   │
│  │  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐            │   │
│  │  │ APPROVER      │  │ EMPLOYEE      │  │ VIEWER        │            │   │
│  │  │               │  │               │  │               │            │   │
│  │  │ • Approve req │  │ • Submit req  │  │ • Read only   │            │   │
│  │  │ • View team   │  │ • View own    │  │ • No actions  │            │   │
│  │  └───────────────┘  └───────────────┘  └───────────────┘            │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 4.2 Permission Model

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        PERMISSION STRUCTURE                                  │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  Permission = Resource + Action + Scope                                     │
│                                                                              │
│  Resources:                     Actions:           Scopes:                  │
│  ──────────                     ────────           ───────                  │
│  • USER                         • CREATE           • GLOBAL                 │
│  • ORGANIZATION                 • READ             • TENANT                 │
│  • SERVICE_REQUEST              • UPDATE           • ORGANIZATION           │
│  • WORKFLOW                     • DELETE           • SELF                   │
│  • DOCUMENT                     • EXECUTE                                   │
│  • APPROVAL                     • APPROVE                                   │
│  • REPORT                       • DELEGATE                                  │
│  • AUDIT_LOG                    • EXPORT                                    │
│  • SYSTEM_CONFIG                                                            │
│                                                                              │
│  Examples:                                                                   │
│  ─────────                                                                   │
│  • USER:CREATE:ORGANIZATION     - Create users in own organization          │
│  • SERVICE_REQUEST:READ:SELF    - Read only own requests                    │
│  • APPROVAL:EXECUTE:TENANT      - Approve across tenant (if delegated)      │
│  • AUDIT_LOG:READ:GLOBAL        - Read all audit logs (platform admin)      │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 4.3 Authorization Decision Flow

```java
// Pseudocode for authorization check
public boolean isAuthorized(User user, String resource, String action, Context context) {
    // 1. Get user's effective permissions (including delegations)
    Set<Permission> permissions = permissionService.getEffectivePermissions(user);

    // 2. Check if any permission matches
    for (Permission perm : permissions) {
        if (perm.matches(resource, action)) {
            // 3. Validate scope
            if (perm.getScope() == Scope.GLOBAL) return true;
            if (perm.getScope() == Scope.TENANT &&
                user.getTenantId().equals(context.getTenantId())) return true;
            if (perm.getScope() == Scope.ORGANIZATION &&
                isInOrgHierarchy(user, context.getOrganizationId())) return true;
            if (perm.getScope() == Scope.SELF &&
                user.getId().equals(context.getTargetUserId())) return true;
        }
    }

    // 4. Log denial for audit
    auditService.logAccessDenied(user, resource, action, context);
    return false;
}
```

---

## 5. Multi-Tenant Security

### 5.1 Tenant Isolation Model

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        TENANT ISOLATION                                      │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  LAYER 1: APPLICATION LAYER                                                 │
│  ─────────────────────────────                                              │
│  • Tenant context extracted from: subdomain → header → JWT                  │
│  • Every request validated against tenant_id                                │
│  • ThreadLocal tenant context for request lifetime                          │
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  TenantContextFilter:                                                │   │
│  │  1. Extract tenant from request                                      │   │
│  │  2. Validate tenant exists and is active                             │   │
│  │  3. Validate user belongs to tenant                                  │   │
│  │  4. Set TenantContext.setTenantId(tenantId)                         │   │
│  │  5. All downstream operations use context                            │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  LAYER 2: DATABASE LAYER                                                    │
│  ────────────────────────                                                   │
│  • Schema-per-tenant in PostgreSQL                                          │
│  • Connection provider routes to correct schema                             │
│  • RLS policies as additional safeguard                                     │
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  MultiTenantConnectionProvider:                                      │   │
│  │  1. Get tenant from TenantContext                                    │   │
│  │  2. SET search_path TO tenant_{code}                                 │   │
│  │  3. Execute query in tenant schema                                   │   │
│  │  4. Reset connection on return to pool                               │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  LAYER 3: GRAPH DATABASE                                                    │
│  ───────────────────────                                                    │
│  • All vertices include tenant_id property                                  │
│  • All queries MUST filter by tenant_id                                     │
│  • Traversals limited to tenant boundary                                    │
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  g.V().has('tenant_id', tenantId).has('user_id', userId)...         │   │
│  │                                                                      │   │
│  │  // NEVER allow cross-tenant traversal                               │   │
│  │  // All queries validated at repository layer                        │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  LAYER 4: FILE STORAGE                                                      │
│  ─────────────────────                                                      │
│  • Bucket-per-tenant in SeaweedFS                                           │
│  • Path includes tenant_id: /{tenant_id}/files/{file_id}                   │
│  • Pre-signed URLs scoped to tenant bucket                                  │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 5.2 Cross-Tenant Attack Prevention

| Attack Vector | Mitigation |
|---------------|------------|
| URL manipulation | Tenant from subdomain, not URL parameter |
| Header injection | Validate X-Tenant-ID against JWT claims |
| SQL injection | Parameterized queries, schema isolation |
| Graph injection | Tenant filter in all Gremlin queries |
| Session hijacking | Session bound to tenant, IP, user-agent |
| Privilege escalation | Role scope validation on every request |

---

## 6. Data Protection

### 6.1 Encryption Architecture

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        ENCRYPTION ARCHITECTURE                               │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ENCRYPTION IN TRANSIT                                                      │
│  ─────────────────────                                                      │
│  • TLS 1.3 for all external connections                                     │
│  • mTLS for internal service-to-service                                     │
│  • Certificate management via cert-manager                                  │
│                                                                              │
│  TLS Configuration:                                                          │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  Protocols: TLSv1.3 only                                             │   │
│  │  Cipher Suites:                                                      │   │
│  │    - TLS_AES_256_GCM_SHA384                                          │   │
│  │    - TLS_CHACHA20_POLY1305_SHA256                                    │   │
│  │    - TLS_AES_128_GCM_SHA256                                          │   │
│  │  Key Exchange: X25519, secp384r1                                     │   │
│  │  Certificate: RSA-2048 or ECDSA P-384                                │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  ENCRYPTION AT REST                                                         │
│  ──────────────────                                                         │
│  • PostgreSQL: Transparent Data Encryption (TDE)                            │
│  • File Storage: Server-side encryption with tenant keys                    │
│  • Backups: Encrypted with master backup key                                │
│                                                                              │
│  Key Hierarchy:                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │                    Master Key (HSM)                                  │   │
│  │                          │                                           │   │
│  │         ┌────────────────┼────────────────┐                         │   │
│  │         ▼                ▼                ▼                         │   │
│  │    Data Encryption   Tenant Keys    Backup Key                      │   │
│  │        Key (DEK)        (TEK)         (BEK)                         │   │
│  │         │                │                                          │   │
│  │         ▼                ▼                                          │   │
│  │    Database Data    Tenant Files                                    │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
│  COLUMN-LEVEL ENCRYPTION (PII)                                              │
│  ─────────────────────────────                                              │
│  • National ID: Encrypted with tenant key                                   │
│  • Phone numbers: Encrypted with tenant key                                 │
│  • Email: Hashed for lookup, encrypted for display                          │
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────┐   │
│  │  Implementation:                                                     │   │
│  │  • Algorithm: AES-256-GCM                                            │   │
│  │  • Key derivation: HKDF with tenant salt                            │   │
│  │  • Searchable: HMAC-SHA256 blind index                               │   │
│  └─────────────────────────────────────────────────────────────────────┘   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 6.2 Key Management

| Key Type | Storage | Rotation | Access |
|----------|---------|----------|--------|
| Master Key | HSM | Annual | 2-person rule |
| Data Encryption Key | Vault | Quarterly | App service accounts |
| Tenant Keys | Vault | Quarterly | Tenant-specific service |
| JWT Signing Key | Vault | Monthly | Auth service only |
| TLS Certificates | Kubernetes Secrets | 90 days | Ingress controller |

### 6.3 Data Classification

| Classification | Examples | Controls |
|----------------|----------|----------|
| **Highly Sensitive** | Passwords, MFA secrets, National ID | Encrypted at rest, masked in logs, no export |
| **Sensitive** | Names, emails, phone numbers | Encrypted, audit access |
| **Internal** | Job titles, org structure | Tenant-scoped access |
| **Public** | Published announcements | No special controls |

---

## 7. Network Security

### 7.1 Firewall Rules

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        FIREWALL RULES                                        │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  LAYER 1 FIREWALL (DMZ → Internet)                                         │
│  ─────────────────────────────────                                          │
│  │ Source        │ Dest        │ Port    │ Protocol │ Action │            │
│  ├───────────────┼─────────────┼─────────┼──────────┼────────┤            │
│  │ Internet      │ DMZ LB      │ 443     │ TCP      │ ALLOW  │            │
│  │ Internet      │ DMZ LB      │ 80      │ TCP      │ ALLOW  │ (→443)     │
│  │ DMZ LB        │ Internet    │ Any     │ Any      │ DENY   │            │
│  │ Any           │ Any         │ Any     │ Any      │ DENY   │            │
│                                                                              │
│  LAYER 2 FIREWALL (Application → DMZ)                                       │
│  ───────────────────────────────────                                        │
│  │ Source        │ Dest        │ Port    │ Protocol │ Action │            │
│  ├───────────────┼─────────────┼─────────┼──────────┼────────┤            │
│  │ DMZ LB        │ App Gateway │ 8080    │ TCP      │ ALLOW  │            │
│  │ App Gateway   │ Services    │ 8080    │ TCP      │ ALLOW  │            │
│  │ Services      │ Services    │ 8080    │ TCP      │ ALLOW  │ (mTLS)     │
│  │ Any           │ Any         │ Any     │ Any      │ DENY   │            │
│                                                                              │
│  LAYER 3 FIREWALL (Data → Application)                                      │
│  ─────────────────────────────────────                                      │
│  │ Source        │ Dest        │ Port    │ Protocol │ Action │            │
│  ├───────────────┼─────────────┼─────────┼──────────┼────────┤            │
│  │ Services      │ PostgreSQL  │ 5432    │ TCP      │ ALLOW  │            │
│  │ Services      │ JanusGraph  │ 8182    │ TCP      │ ALLOW  │            │
│  │ Services      │ Pulsar      │ 6650    │ TCP      │ ALLOW  │            │
│  │ Services      │ Valkey      │ 6379    │ TCP      │ ALLOW  │            │
│  │ Any           │ Any         │ Any     │ Any      │ DENY   │            │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

### 7.2 Network Policies (Kubernetes)

```yaml
# Allow API Gateway to reach auth-service
apiVersion: networking.k8s.io/v1
kind: NetworkPolicy
metadata:
  name: allow-gateway-to-auth
  namespace: gov-platform-apps
spec:
  podSelector:
    matchLabels:
      app: auth-service
  policyTypes:
    - Ingress
  ingress:
    - from:
        - podSelector:
            matchLabels:
              app: api-gateway
      ports:
        - protocol: TCP
          port: 8080
```

### 7.3 WAF Rules

| Rule Category | Description |
|---------------|-------------|
| OWASP CRS 4.0 | Core Rule Set for common attacks |
| SQL Injection | Parameterized query patterns |
| XSS | Script injection patterns |
| Path Traversal | Directory traversal attempts |
| Command Injection | Shell command patterns |
| Rate Limiting | Request frequency limits |
| IP Reputation | Known bad actor blocking |
| Geo Blocking | Country-based restrictions (configurable) |

---

## 8. Security Monitoring

### 8.1 Security Event Categories

| Category | Events | Alert Level |
|----------|--------|-------------|
| Authentication | Failed logins, MFA failures, session anomalies | HIGH |
| Authorization | Permission denials, privilege escalation attempts | HIGH |
| Data Access | Bulk exports, unusual queries, cross-tenant attempts | HIGH |
| Configuration | Security setting changes, role modifications | MEDIUM |
| Network | Firewall blocks, rate limit triggers, suspicious IPs | MEDIUM |
| Application | Errors, crashes, health check failures | LOW |

### 8.2 Security Alerts

```yaml
# Prometheus Alert Rules
groups:
  - name: security-alerts
    rules:
      - alert: HighFailedLoginRate
        expr: rate(auth_login_failures_total[5m]) > 10
        for: 2m
        labels:
          severity: high
        annotations:
          summary: High rate of failed logins

      - alert: PrivilegeEscalationAttempt
        expr: auth_permission_denied_total{reason="escalation"} > 0
        for: 0m
        labels:
          severity: critical
        annotations:
          summary: Privilege escalation attempt detected

      - alert: CrossTenantAccess
        expr: tenant_cross_access_attempts_total > 0
        for: 0m
        labels:
          severity: critical
        annotations:
          summary: Cross-tenant access attempt blocked
```

### 8.3 Audit Log Structure

```json
{
  "timestamp": "2026-02-03T12:00:00.000Z",
  "eventId": "evt-uuid",
  "eventType": "AUTHENTICATION",
  "eventSubtype": "LOGIN_SUCCESS",
  "severity": "INFO",
  "tenantId": "mof",
  "userId": "user-uuid",
  "userEmail": "user@mof.gov.ae",
  "sourceIp": "192.168.1.100",
  "userAgent": "Mozilla/5.0...",
  "resource": "AUTH_SESSION",
  "action": "CREATE",
  "result": "SUCCESS",
  "details": {
    "sessionId": "session-uuid",
    "mfaUsed": true,
    "mfaMethod": "TOTP"
  },
  "correlationId": "req-uuid"
}
```

---

## 9. Threat Model

### 9.1 STRIDE Analysis

| Threat | Category | Target | Mitigation |
|--------|----------|--------|------------|
| Impersonation | Spoofing | Authentication | MFA, strong passwords, session binding |
| Data modification | Tampering | Database | Checksums, audit logs, ACID transactions |
| Denial of activity | Repudiation | Actions | Immutable audit logs, digital signatures |
| Data breach | Information Disclosure | PII data | Encryption, access controls, masking |
| Service outage | Denial of Service | Platform | Rate limiting, WAF, auto-scaling |
| Unauthorized access | Elevation of Privilege | Admin functions | RBAC, MFA, audit |

### 9.2 Attack Scenarios

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        ATTACK SCENARIOS & MITIGATIONS                        │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  SCENARIO 1: Tenant Data Breach                                             │
│  ──────────────────────────────                                             │
│  Attack: Attacker gains access to one tenant's credentials                  │
│  Goal: Access other tenants' data                                           │
│                                                                              │
│  Mitigations:                                                                │
│  ✓ Schema isolation prevents cross-schema queries                           │
│  ✓ RLS policies as backup enforcement                                       │
│  ✓ Graph queries require tenant_id filter                                   │
│  ✓ Audit logs detect unusual access patterns                                │
│  ✓ Session tied to tenant, cannot switch                                    │
│                                                                              │
│  SCENARIO 2: Privilege Escalation                                           │
│  ───────────────────────────────                                            │
│  Attack: Employee attempts to grant themselves admin role                   │
│  Goal: Gain unauthorized administrative access                              │
│                                                                              │
│  Mitigations:                                                                │
│  ✓ Role assignment requires ROLE_ADMIN permission                           │
│  ✓ Cannot assign role higher than own level                                 │
│  ✓ All role changes logged and alerted                                      │
│  ✓ Periodic access review process                                           │
│                                                                              │
│  SCENARIO 3: SQL Injection                                                  │
│  ─────────────────────────                                                  │
│  Attack: Malicious input in search field                                    │
│  Goal: Extract or modify database data                                      │
│                                                                              │
│  Mitigations:                                                                │
│  ✓ All queries use parameterized statements                                 │
│  ✓ Input validation with strict schemas                                     │
│  ✓ WAF rules block common patterns                                          │
│  ✓ Database user has minimal privileges                                     │
│  ✓ Query logging detects anomalies                                          │
│                                                                              │
│  SCENARIO 4: Session Hijacking                                              │
│  ─────────────────────────────                                              │
│  Attack: Attacker steals session token                                      │
│  Goal: Impersonate legitimate user                                          │
│                                                                              │
│  Mitigations:                                                                │
│  ✓ Short token lifetime (15 min)                                            │
│  ✓ Session bound to IP and user-agent                                       │
│  ✓ Secure, HttpOnly, SameSite cookies                                       │
│  ✓ Refresh token rotation on use                                            │
│  ✓ Anomaly detection for location changes                                   │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 10. Compliance & Standards

### 10.1 Compliance Framework

| Standard | Scope | Status |
|----------|-------|--------|
| ISO 27001 | Information Security Management | Target |
| SOC 2 Type II | Security, Availability, Confidentiality | Target |
| GDPR | Data Protection (EU residents) | Compliant by design |
| UAE PDPL | Data Protection (UAE) | Compliant |
| PCI DSS | Payment Data (if applicable) | Not in scope |

### 10.2 Security Controls Mapping

| Control | ISO 27001 | SOC 2 | Implementation |
|---------|-----------|-------|----------------|
| Access Control | A.9 | CC6.1 | RBAC, MFA, session management |
| Cryptography | A.10 | CC6.7 | TLS 1.3, AES-256, key management |
| Operations Security | A.12 | CC7.1 | Logging, monitoring, patching |
| Communications Security | A.13 | CC6.6 | Network segmentation, firewalls |
| System Acquisition | A.14 | CC8.1 | Secure SDLC, code review, SAST |
| Incident Management | A.16 | CC7.3 | Incident response plan |
| Business Continuity | A.17 | CC9.1 | DR plan, backup strategy |

---

## 11. Incident Response

### 11.1 Incident Classification

| Severity | Description | Response Time | Examples |
|----------|-------------|---------------|----------|
| **Critical** | Active breach, data exfiltration | Immediate | Confirmed breach, ransomware |
| **High** | Security control failure | 1 hour | Auth bypass, injection success |
| **Medium** | Attempted attack, anomaly | 4 hours | Brute force, unusual access |
| **Low** | Policy violation, misconfiguration | 24 hours | Failed login spike, missing patch |

### 11.2 Response Procedures

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        INCIDENT RESPONSE FLOW                                │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  1. DETECTION                                                               │
│  ────────────                                                               │
│  • Automated alerts (Prometheus, WAF)                                       │
│  • User reports                                                             │
│  • Security scans                                                           │
│          │                                                                  │
│          ▼                                                                  │
│  2. TRIAGE                                                                  │
│  ─────────                                                                  │
│  • Classify severity                                                        │
│  • Assign incident commander                                                │
│  • Notify stakeholders                                                      │
│          │                                                                  │
│          ▼                                                                  │
│  3. CONTAINMENT                                                             │
│  ──────────────                                                             │
│  • Isolate affected systems                                                 │
│  • Block malicious IPs/users                                                │
│  • Preserve evidence                                                        │
│          │                                                                  │
│          ▼                                                                  │
│  4. ERADICATION                                                             │
│  ──────────────                                                             │
│  • Remove threat                                                            │
│  • Patch vulnerabilities                                                    │
│  • Reset compromised credentials                                            │
│          │                                                                  │
│          ▼                                                                  │
│  5. RECOVERY                                                                │
│  ──────────                                                                 │
│  • Restore services                                                         │
│  • Monitor for recurrence                                                   │
│  • Verify integrity                                                         │
│          │                                                                  │
│          ▼                                                                  │
│  6. POST-INCIDENT                                                           │
│  ────────────────                                                           │
│  • Root cause analysis                                                      │
│  • Update procedures                                                        │
│  • Document lessons learned                                                 │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 12. Security Testing

### 12.1 Testing Schedule

| Test Type | Frequency | Scope |
|-----------|-----------|-------|
| Vulnerability Scan | Weekly | All components |
| Penetration Test | Quarterly | External perimeter |
| Code Analysis (SAST) | Every commit | Application code |
| Dependency Scan | Daily | Third-party libraries |
| Configuration Review | Monthly | Infrastructure |

### 12.2 Security Test Cases

| Category | Test | Expected Result |
|----------|------|-----------------|
| Authentication | Brute force login | Account lockout after 5 attempts |
| Authentication | Session fixation | New session ID after login |
| Authorization | Direct object reference | 403 Forbidden |
| Authorization | Cross-tenant access | 403 Forbidden |
| Input Validation | SQL injection | Query rejected, logged |
| Input Validation | XSS attempt | Input sanitized |
| Encryption | TLS downgrade | Connection refused |
| Audit | Sensitive action | Audit log created |

---

## 13. Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Security Architect | | | |
| Solution Architect | | | |
| CISO | | | |
| Platform Lead | | | |

---

## 14. Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-02-03 | Claude | Initial document creation |
