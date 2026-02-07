# Use Case Diagrams and Actors

## Government Enterprise Multi-Tenant Platform

**Document ID:** UC-001
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft

---

## 1. System Actors

### 1.1 Primary Actors

| Actor | Description | Authentication |
|-------|-------------|----------------|
| **Citizen** | Public user accessing government services | Username/Password + MFA |
| **Business User** | Corporate representative for business services | Username/Password + MFA |
| **Government Employee** | Internal staff processing requests | SSO + MFA |
| **Tenant Admin** | Ministry IT administrator | SSO + MFA + IP restriction |
| **Platform Admin** | Central IT authority administrator | SSO + MFA + Certificate |

### 1.2 Secondary Actors

| Actor | Description | Integration |
|-------|-------------|-------------|
| **External System** | Third-party systems (payment, ID verification) | API Key + mTLS |
| **Notification Service** | Email/SMS/Push delivery | Internal service |
| **Workflow Engine** | Process orchestration | Internal service |
| **AI Service** | Document processing, chatbot | Internal service |

### 1.3 Actor Hierarchy

```
                    ┌─────────────┐
                    │    User     │
                    └──────┬──────┘
                           │
          ┌────────────────┼────────────────┐
          │                │                │
    ┌─────▼─────┐   ┌──────▼──────┐  ┌─────▼─────┐
    │  Citizen  │   │Business User│  │  Employee │
    └───────────┘   └─────────────┘  └─────┬─────┘
                                           │
                                    ┌──────┴──────┐
                                    │             │
                              ┌─────▼─────┐ ┌─────▼─────┐
                              │Tenant Admin│ │Platform   │
                              └───────────┘ │   Admin   │
                                            └───────────┘
```

---

## 2. Use Case Packages

### 2.1 Package Overview

```
┌─────────────────────────────────────────────────────────────────────┐
│                 GOVERNMENT PLATFORM USE CASES                        │
├─────────────────────────────────────────────────────────────────────┤
│                                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │
│  │Authentication│  │    Tenant    │  │     User     │              │
│  │   Package    │  │  Management  │  │  Management  │              │
│  │              │  │   Package    │  │   Package    │              │
│  │ • Login      │  │ • Onboard    │  │ • Register   │              │
│  │ • Logout     │  │ • Configure  │  │ • Profile    │              │
│  │ • MFA        │  │ • Suspend    │  │ • Roles      │              │
│  │ • SSO        │  │ • Terminate  │  │ • Preferences│              │
│  └──────────────┘  └──────────────┘  └──────────────┘              │
│                                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │
│  │ Organization │  │   Workflow   │  │    Service   │              │
│  │   Package    │  │   Package    │  │   Request    │              │
│  │              │  │              │  │   Package    │              │
│  │ • Structure  │  │ • Design     │  │ • Submit     │              │
│  │ • Department │  │ • Execute    │  │ • Track      │              │
│  │ • Position   │  │ • Approve    │  │ • Cancel     │              │
│  │ • Hierarchy  │  │ • Escalate   │  │ • Complete   │              │
│  └──────────────┘  └──────────────┘  └──────────────┘              │
│                                                                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │
│  │    File      │  │ Notification │  │   Reporting  │              │
│  │  Management  │  │   Package    │  │   Package    │              │
│  │   Package    │  │              │  │              │              │
│  │ • Upload     │  │ • Send       │  │ • Dashboard  │              │
│  │ • Download   │  │ • Preferences│  │ • Generate   │              │
│  │ • Share      │  │ • History    │  │ • Export     │              │
│  │ • Version    │  │ • Subscribe  │  │ • Schedule   │              │
│  └──────────────┘  └──────────────┘  └──────────────┘              │
│                                                                      │
└─────────────────────────────────────────────────────────────────────┘
```

---

## 3. Authentication Package

### 3.1 Use Case Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                    Authentication Package                            │
│                                                                      │
│                         ┌─────────────────┐                         │
│     ┌───────┐          │                 │                          │
│     │       │──────────│  UC-AUTH-001    │                          │
│     │       │          │  Login          │                          │
│     │       │          │                 │                          │
│     │       │          └────────┬────────┘                          │
│     │       │                   │ «include»                         │
│     │       │                   ▼                                   │
│     │       │          ┌─────────────────┐                          │
│     │ User  │          │  UC-AUTH-002    │                          │
│     │       │──────────│  Verify MFA     │                          │
│     │       │          │                 │                          │
│     │       │          └─────────────────┘                          │
│     │       │                                                       │
│     │       │          ┌─────────────────┐                          │
│     │       │──────────│  UC-AUTH-003    │                          │
│     │       │          │  Reset Password │                          │
│     │       │          │                 │                          │
│     │       │          └─────────────────┘                          │
│     │       │                                                       │
│     │       │          ┌─────────────────┐                          │
│     │       │──────────│  UC-AUTH-004    │                          │
│     │       │          │  Logout         │                          │
│     └───────┘          │                 │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌───────┐          ┌─────────────────┐                          │
│     │Gov    │──────────│  UC-AUTH-005    │                          │
│     │Employee│         │  SSO Login      │                          │
│     └───────┘          └─────────────────┘                          │
│                                                                      │
└─────────────────────────────────────────────────────────────────────┘
```

### 3.2 Use Case List

| ID | Use Case | Primary Actor | Priority |
|----|----------|---------------|----------|
| UC-AUTH-001 | Login | User | Critical |
| UC-AUTH-002 | Verify MFA | User | Critical |
| UC-AUTH-003 | Reset Password | User | High |
| UC-AUTH-004 | Logout | User | Critical |
| UC-AUTH-005 | SSO Login | Government Employee | High |
| UC-AUTH-006 | Manage Sessions | User | Medium |
| UC-AUTH-007 | Configure MFA | User | High |

---

## 4. Tenant Management Package

### 4.1 Use Case Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                    Tenant Management Package                         │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │Platform │────────│  UC-TNT-001     │                          │
│     │ Admin   │        │  Onboard Tenant │                          │
│     │         │        └────────┬────────┘                          │
│     │         │                 │ «include»                         │
│     │         │                 ▼                                   │
│     │         │        ┌─────────────────┐                          │
│     │         │        │  UC-TNT-002     │                          │
│     │         │────────│  Provision      │                          │
│     │         │        │  Schema         │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-TNT-003     │                          │
│     │         │        │  Suspend Tenant │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-TNT-004     │                          │
│     │         │        │  Terminate      │                          │
│     └─────────┘        │  Tenant         │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │ Tenant  │────────│  UC-TNT-010     │                          │
│     │ Admin   │        │  Configure      │                          │
│     │         │        │  Branding       │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-TNT-011     │                          │
│     │         │        │  Manage Settings│                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-TNT-012     │                          │
│     │         │        │  View Usage     │                          │
│     └─────────┘        │  Statistics     │                          │
│                        └─────────────────┘                          │
│                                                                      │
└─────────────────────────────────────────────────────────────────────┘
```

### 4.2 Use Case List

| ID | Use Case | Primary Actor | Priority |
|----|----------|---------------|----------|
| UC-TNT-001 | Onboard Tenant | Platform Admin | Critical |
| UC-TNT-002 | Provision Schema | Platform Admin | Critical |
| UC-TNT-003 | Suspend Tenant | Platform Admin | High |
| UC-TNT-004 | Terminate Tenant | Platform Admin | High |
| UC-TNT-005 | Export Tenant Data | Platform Admin | High |
| UC-TNT-010 | Configure Branding | Tenant Admin | High |
| UC-TNT-011 | Manage Tenant Settings | Tenant Admin | High |
| UC-TNT-012 | View Usage Statistics | Tenant Admin | Medium |
| UC-TNT-013 | Manage Feature Flags | Tenant Admin | Medium |

---

## 5. Service Request Package

### 5.1 Use Case Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                    Service Request Package                           │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │         │────────│  UC-SRV-001     │                          │
│     │         │        │  Browse Services│                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │ Citizen │────────│  UC-SRV-002     │                          │
│     │   or    │        │  Submit Request │                          │
│     │Business │        └────────┬────────┘                          │
│     │  User   │                 │ «include»                         │
│     │         │                 ▼                                   │
│     │         │        ┌─────────────────┐       ┌─────────────────┐│
│     │         │        │  UC-SRV-003     │──────►│  UC-FIL-001     ││
│     │         │        │  Upload Documents│      │  Upload File    ││
│     │         │        └─────────────────┘       └─────────────────┘│
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-SRV-004     │                          │
│     │         │        │  Track Request  │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-SRV-005     │                          │
│     └─────────┘        │  Cancel Request │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │  Gov    │────────│  UC-SRV-010     │                          │
│     │Employee │        │  Review Request │                          │
│     │         │        └────────┬────────┘                          │
│     │         │                 │ «extend»                          │
│     │         │                 ▼                                   │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-SRV-011     │                          │
│     │         │        │  Request Info   │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-SRV-012     │                          │
│     │         │        │  Approve/Reject │                          │
│     └─────────┘        └─────────────────┘                          │
│                                                                      │
└─────────────────────────────────────────────────────────────────────┘
```

### 5.2 Use Case List

| ID | Use Case | Primary Actor | Priority |
|----|----------|---------------|----------|
| UC-SRV-001 | Browse Services | Citizen/Business | Critical |
| UC-SRV-002 | Submit Service Request | Citizen/Business | Critical |
| UC-SRV-003 | Upload Supporting Documents | Citizen/Business | Critical |
| UC-SRV-004 | Track Request Status | Citizen/Business | Critical |
| UC-SRV-005 | Cancel Request | Citizen/Business | High |
| UC-SRV-006 | Receive Notification | Citizen/Business | High |
| UC-SRV-010 | Review Request | Government Employee | Critical |
| UC-SRV-011 | Request Additional Information | Government Employee | High |
| UC-SRV-012 | Approve/Reject Request | Government Employee | Critical |
| UC-SRV-013 | Reassign Request | Government Employee | Medium |

---

## 6. Workflow Package

### 6.1 Use Case Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                       Workflow Package                               │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │ Tenant  │────────│  UC-WFL-001     │                          │
│     │ Admin   │        │  Design Workflow│                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-WFL-002     │                          │
│     │         │        │  Publish        │                          │
│     │         │        │  Workflow       │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-WFL-003     │                          │
│     │         │        │  Version        │                          │
│     └─────────┘        │  Workflow       │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │  Gov    │────────│  UC-WFL-010     │                          │
│     │Employee │        │  View Tasks     │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-WFL-011     │                          │
│     │         │        │  Complete Task  │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-WFL-012     │                          │
│     │         │        │  Delegate Task  │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-WFL-013     │                          │
│     └─────────┘        │  Escalate Task  │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │Workflow │────────│  UC-WFL-020     │                          │
│     │ Engine  │        │  Execute        │                          │
│     │(System) │        │  Workflow       │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-WFL-021     │                          │
│     │         │        │  Handle Timeout │                          │
│     └─────────┘        └─────────────────┘                          │
│                                                                      │
└─────────────────────────────────────────────────────────────────────┘
```

### 6.2 Use Case List

| ID | Use Case | Primary Actor | Priority |
|----|----------|---------------|----------|
| UC-WFL-001 | Design Workflow | Tenant Admin | High |
| UC-WFL-002 | Publish Workflow | Tenant Admin | High |
| UC-WFL-003 | Version Workflow | Tenant Admin | High |
| UC-WFL-004 | Clone Workflow | Tenant Admin | Medium |
| UC-WFL-010 | View Pending Tasks | Government Employee | Critical |
| UC-WFL-011 | Complete Task | Government Employee | Critical |
| UC-WFL-012 | Delegate Task | Government Employee | High |
| UC-WFL-013 | Escalate Task | Government Employee | High |
| UC-WFL-020 | Execute Workflow | Workflow Engine | Critical |
| UC-WFL-021 | Handle Timeout | Workflow Engine | High |

---

## 7. Reporting Package

### 7.1 Use Case Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                       Reporting Package                              │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │  Gov    │────────│  UC-RPT-001     │                          │
│     │Employee │        │  View Dashboard │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-RPT-002     │                          │
│     │         │        │  Generate Report│                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-RPT-003     │                          │
│     └─────────┘        │  Export Report  │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │ Tenant  │────────│  UC-RPT-010     │                          │
│     │ Admin   │        │  Configure      │                          │
│     │         │        │  Dashboard      │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-RPT-011     │                          │
│     │         │        │  Schedule Report│                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-RPT-012     │                          │
│     └─────────┘        │  View Audit Log │                          │
│                        └─────────────────┘                          │
│                                                                      │
│     ┌─────────┐        ┌─────────────────┐                          │
│     │Platform │────────│  UC-RPT-020     │                          │
│     │ Admin   │        │  Cross-Tenant   │                          │
│     │         │        │  Analytics      │                          │
│     │         │        └─────────────────┘                          │
│     │         │                                                      │
│     │         │        ┌─────────────────┐                          │
│     │         │────────│  UC-RPT-021     │                          │
│     │         │        │  Platform Health│                          │
│     └─────────┘        │  Dashboard      │                          │
│                        └─────────────────┘                          │
│                                                                      │
└─────────────────────────────────────────────────────────────────────┘
```

---

## 8. Complete Use Case Index

| Package | Use Cases | Critical | High | Medium |
|---------|-----------|----------|------|--------|
| Authentication | 7 | 3 | 3 | 1 |
| Tenant Management | 9 | 2 | 5 | 2 |
| User Management | 12 | 3 | 6 | 3 |
| Organization | 8 | 2 | 4 | 2 |
| Service Request | 10 | 5 | 4 | 1 |
| Workflow | 10 | 4 | 5 | 1 |
| File Management | 8 | 3 | 4 | 1 |
| Notification | 6 | 2 | 3 | 1 |
| Reporting | 8 | 2 | 4 | 2 |
| **Total** | **78** | **26** | **38** | **14** |

---

## Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Business Analyst | | | |
| Product Owner | | | |
| Technical Lead | | | |
