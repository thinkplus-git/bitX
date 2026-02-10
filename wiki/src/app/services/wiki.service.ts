import { Injectable } from '@angular/core';
import { TreeNode, WikiPage } from '../models/tree-node.model';

@Injectable({
  providedIn: 'root'
})
export class WikiService {

  private pages: Map<string, WikiPage> = new Map();

  constructor() {
    this.initializePages();
  }

  getNavigationTree(): TreeNode[] {
    return [
      {
        id: 'dashboard',
        text: 'Dashboard',
        path: 'dashboard',
        expanded: false
      },
      // IT4IT Dashboard
      {
        id: 'it4it-dashboard',
        text: 'IT4IT Dashboard',
        path: 'it4it',
        expanded: false
      },
      // IT4IT Value Stream: Strategy to Portfolio (S2P)
      {
        id: 's2p',
        text: 'Strategy to Portfolio',
        expanded: true,
        children: [
          {
            id: 's2p-strategy',
            text: 'Strategic Planning',
            expanded: false,
            children: [
              { id: 'brd-001', text: 'BRD-001 Platform Overview', path: 'requirements/business/brd-001' }
            ]
          },
          {
            id: 's2p-portfolio',
            text: 'Portfolio Management',
            expanded: false,
            children: [
              { id: 'stakeholders', text: 'Stakeholders', path: 'requirements/stakeholders' },
              { id: 'traceability', text: 'Traceability Matrix', path: 'requirements/traceability' }
            ]
          }
        ]
      },
      // IT4IT Value Stream: Requirement to Deploy (R2D)
      {
        id: 'r2d',
        text: 'Requirement to Deploy',
        expanded: true,
        children: [
          {
            id: 'r2d-conceptualize',
            text: 'Conceptualize',
            expanded: true,
            children: [
              {
                id: 'r2d-requirements',
                text: 'Requirements',
                expanded: false,
                children: [
                  { id: 'requirements-overview', text: 'Overview', path: 'requirements/overview' },
                  { id: 'frs-001', text: 'FRS-001 Core Modules', path: 'requirements/functional/frs-001' },
                  { id: 'frs-002', text: 'FRS-002 Notification Center', path: 'requirements/functional/frs-002' }
                ]
              },
              {
                id: 'r2d-nfr',
                text: 'Non-Functional Requirements',
                expanded: false,
                children: [
                  { id: 'nfr-001', text: 'NFR-001 Security', path: 'requirements/nfr/security' },
                  { id: 'nfr-002', text: 'NFR-002 Performance', path: 'requirements/nfr/performance' }
                ]
              },
              {
                id: 'r2d-usecases',
                text: 'Use Cases',
                expanded: false,
                children: [
                  { id: 'uc-001', text: 'UC-001 Actors & Diagrams', path: 'requirements/usecases/actors' },
                  { id: 'uc-002', text: 'UC-002 Detailed Descriptions', path: 'requirements/usecases/detailed' }
                ]
              }
            ]
          },
          {
            id: 'r2d-design',
            text: 'Design',
            expanded: false,
            children: [
              {
                id: 'r2d-architecture',
                text: 'Architecture',
                expanded: false,
                children: [
                  { id: 'design-overview', text: 'Overview', path: 'design/overview' },
                  { id: 'design-architecture', text: 'Solution Architecture', path: 'design/architecture' }
                ]
              },
              {
                id: 'r2d-hld',
                text: 'High-Level Design',
                expanded: false,
                children: [
                  { id: 'hld-001', text: 'HLD-001 System Design', path: 'design/hld/system' }
                ]
              },
              {
                id: 'r2d-database',
                text: 'Database Design',
                expanded: false,
                children: [
                  { id: 'db-001', text: 'DB-001 Database Design', path: 'design/database/db-001' }
                ]
              },
              {
                id: 'r2d-api',
                text: 'API Specifications',
                expanded: false,
                children: [
                  { id: 'api-001', text: 'API-001 OpenAPI Spec', path: 'design/api/openapi' }
                ]
              },
              {
                id: 'r2d-security',
                text: 'Security Architecture',
                expanded: false,
                children: [
                  { id: 'sec-001', text: 'SEC-001 Security Design', path: 'design/security/sec-001' }
                ]
              },
              { id: 'r2d-lld', text: 'Low-Level Design', path: 'design/lld' },
              { id: 'r2d-uiux', text: 'UI/UX Design', path: 'design/uiux' }
            ]
          },
          {
            id: 'r2d-build',
            text: 'Build',
            expanded: false,
            children: [
              { id: 'build-overview', text: 'Overview', path: 'build/overview' },
              { id: 'build-infrastructure', text: 'Infrastructure', path: 'build/infrastructure' },
              { id: 'build-backend', text: 'Backend Services', path: 'build/backend' },
              { id: 'build-frontend', text: 'Frontend', path: 'build/frontend' },
              { id: 'build-database', text: 'Database', path: 'build/database' },
              { id: 'build-pipelines', text: 'CI/CD Pipelines', path: 'build/pipelines' }
            ]
          },
          {
            id: 'r2d-test',
            text: 'Test',
            expanded: false,
            children: [
              { id: 'test-overview', text: 'Overview', path: 'test/overview' },
              { id: 'test-strategy', text: 'Test Strategy', path: 'test/strategy' },
              { id: 'test-plans', text: 'Test Plans', path: 'test/plans' },
              { id: 'test-cases', text: 'Test Cases', path: 'test/cases' },
              { id: 'test-automation', text: 'Automation', path: 'test/automation' },
              { id: 'test-reports', text: 'Reports', path: 'test/reports' }
            ]
          },
          { id: 'r2d-deploy', text: 'Deploy', expanded: false },
          { id: 'r2d-products', text: 'Digital Products', path: 'r2d/digital-products' }
        ]
      },
      // IT4IT Value Stream: Request to Fulfill (R2F)
      {
        id: 'r2f',
        text: 'Request to Fulfill',
        expanded: false,
        children: [
          { id: 'r2f-catalog', text: 'Service Catalog', path: 'r2f/service-catalog' },
          { id: 'r2f-subscriptions', text: 'Subscriptions', path: 'r2f/subscriptions' },
          { id: 'r2f-orders', text: 'Orders', path: 'r2f/orders' }
        ]
      },
      // IT4IT Value Stream: Detect to Correct (D2C)
      {
        id: 'd2c',
        text: 'Detect to Correct',
        expanded: false,
        children: [
          { id: 'd2c-events', text: 'Event Management', path: 'd2c/events' },
          { id: 'd2c-incidents', text: 'Incident Management', path: 'd2c/incidents' },
          { id: 'd2c-problems', text: 'Problem Management', path: 'd2c/problems' },
          { id: 'd2c-changes', text: 'Change Management', path: 'd2c/changes' }
        ]
      },
      // IT4IT Value Streams
      {
        id: 'it4it-value-streams',
        text: 'IT4IT Value Streams',
        expanded: false,
        children: [
          { id: 'vs-s2p', text: 'Strategy to Portfolio', path: 'it4it/s2p' },
          { id: 'vs-r2d', text: 'Requirement to Deploy', path: 'it4it/r2d' },
          { id: 'vs-r2f', text: 'Request to Fulfill', path: 'it4it/r2f' },
          { id: 'vs-d2c', text: 'Detect to Correct', path: 'it4it/d2c' }
        ]
      },
      // IT4IT Reference
      {
        id: 'it4it-reference',
        text: 'IT4IT Reference',
        expanded: false,
        children: [
          { id: 'glossary', text: 'Glossary', path: 'requirements/glossary' },
          { id: 'it4it-capabilities', text: 'Capabilities', path: 'it4it/capabilities' },
          { id: 'it4it-dataobjects', text: 'Data Objects', path: 'it4it/data-objects' }
        ]
      },
      // Project Reference
      {
        id: 'project-reference',
        text: 'Project Reference',
        expanded: false,
        children: [
          { id: 'ref-decisions', text: 'Decisions Log', path: 'reference/decisions' },
          { id: 'ref-artifacts', text: 'Artifact Registry', path: 'reference/artifacts' },
          { id: 'ref-agent', text: 'Agent Manifest', path: 'reference/agent' },
          { id: 'ref-status', text: 'Project Status', path: 'reference/status' },
          { id: 'ref-style', text: 'Style Guide', path: 'reference/style' }
        ]
      }
    ];
  }

  getPage(path: string): WikiPage | undefined {
    return this.pages.get(path);
  }

  private initializePages(): void {
    // Home page
    this.pages.set('home', {
      id: 'home',
      title: 'BitX Wiki',
      path: 'home',
      content: `
## Business and IT Transformation Technology

*Transformation Savvy*

Welcome to the **BitX Wiki** - your central knowledge base for the Government Enterprise Multi-Tenant Platform development.

---

## Quick Status

| Phase | Status | Progress |
|-------|--------|----------|
| Phase 1: Requirements | Complete | 100% |
| Phase 2: Design | In Progress | 50% |
| Phase 3: Build | Pending | 0% |
| Phase 4: Test | Pending | 0% |

---

## Project Overview

### Vision

Build a government-wide enterprise multi-tenant application with:

- **Multi-channel support** - Desktop, web, mobile
- **Multi-tenant architecture** - SaaS and private cloud
- **Graph database** - High-performance relationship queries
- **Microservices** - Workflow orchestration and AI
- **Multi-language** - Arabic (RTL) and English (LTR)
- **Security** - 3-tier DMZ-compliant architecture
- **Open Source** - 100% MIT/Apache/BSD licensed

### Technology Stack

| Layer | Technology | License |
|-------|------------|---------|
| Frontend | Angular 17 | MIT |
| API Gateway | Spring Cloud Gateway | Apache 2.0 |
| Backend | Spring Boot 3.x | Apache 2.0 |
| Primary DB | PostgreSQL | PostgreSQL |
| Graph DB | JanusGraph | Apache 2.0 |
| Search | Meilisearch | MIT |
| Cache | Valkey | BSD-3 |
| Events | Apache Pulsar | Apache 2.0 |

---

## Recent Updates

| Date | Update |
|------|--------|
| 2026-02-03 | Security Architecture (SEC-001) completed |
| 2026-02-03 | API Specifications (API-001) completed |
| 2026-02-03 | Database Design (DB-001) completed |
| 2026-02-03 | High-Level Design (HLD-001) completed |
| 2026-02-03 | BitX Wiki Angular application created |
`
    });

    // Dashboard
    this.pages.set('dashboard', {
      id: 'dashboard',
      title: 'Project Dashboard',
      path: 'dashboard',
      content: `
## Project Metrics

### Phase Progress

| Phase | Artifacts | Complete | Progress |
|-------|-----------|----------|----------|
| Requirements | 14 | 14 | 100% |
| Design | 10 | 5 | 50% |
| Build | 6 | 0 | 0% |
| Test | 6 | 0 | 0% |

### Key Metrics

| Metric | Target | Current |
|--------|--------|---------|
| Business Requirements | 50 | 50 |
| Functional Requirements | 127 | 127 |
| Use Cases | 78 | 78 |
| Architecture Decisions | 7 | 7 |
| Services Designed | 13 | 13 |
| APIs Specified | 50+ | 50+ |
| Test Cases | 200+ | 0 |

---

## Overall Progress

**38% Complete**

Next milestone: Complete Phase 2 Design (Low-Level Design, UI/UX)
`
    });

    // Requirements Overview
    this.pages.set('requirements/overview', {
      id: 'requirements-overview',
      title: 'Phase 1: Requirements',
      path: 'requirements/overview',
      content: `
## Status: Complete

All requirement artifacts have been finalized and approved.

---

## Artifacts

| Document | Description | Status |
|----------|-------------|--------|
| Business Requirements | BRD-001 Platform Overview | Complete |
| Functional Requirements | FRS-001 Core Modules (127 requirements) | Complete |
| NFR - Security | NFR-001 Security Requirements | Complete |
| NFR - Performance | NFR-002 Performance Requirements | Complete |
| Use Cases | 78 use cases documented | Complete |
| Stakeholder Analysis | Stakeholder identification and analysis | Complete |
| Traceability Matrix | Requirements to design mapping | Complete |
| Glossary | Terms and definitions | Complete |

---

## Key Highlights

- **50** Business Requirements defined
- **127** Functional Requirements across 8 modules
- **78** Use Cases with detailed descriptions
- **7** Architecture Decision Records
`
    });

    // Design Overview
    this.pages.set('design/overview', {
      id: 'design-overview',
      title: 'Phase 2: Design',
      path: 'design/overview',
      content: `
## Status: In Progress (50%)

Solution Architecture complete. Core design documents completed.

---

## Artifacts

| Document | Description | Status |
|----------|-------------|--------|
| Solution Architecture | SAD-001 CQRS pattern, multi-tenancy | Complete |
| High-Level Design | HLD-001 C4 diagrams, data flows | Complete |
| Database Design | DB-001 PostgreSQL + JanusGraph | Complete |
| API Specifications | API-001 OpenAPI 3.1 REST APIs | Complete |
| Security Architecture | SEC-001 Defense in depth | Complete |
| Low-Level Design | Service-level designs | Pending |
| UI/UX Design | Component library | Pending |

---

## Architecture Highlights

- **CQRS Pattern**: PostgreSQL for writes, JanusGraph for reads
- **Multi-Tenancy**: Schema-per-tenant with Row Level Security
- **3-Tier DMZ**: Presentation → Application → Database zones
- **Microservices**: 13 services with event-driven sync
- **100% Open Source**: MIT/Apache/BSD licensed components
`
    });

    // Solution Architecture
    this.pages.set('design/architecture', {
      id: 'design-architecture',
      title: 'Solution Architecture',
      path: 'design/architecture',
      content: `
## Solution Architecture Document (SAD)

**Document ID:** SAD-001
**Version:** 1.0

---

## Architecture Overview

\`\`\`
┌─────────────────────────────────────────────────────────────┐
│  TIER 1: DMZ (Presentation)                                  │
│  NGINX + Angular + WAF                                       │
└─────────────────────────────────────────────────────────────┘
                              │
                       [Firewall 1]
                              │
┌─────────────────────────────────────────────────────────────┐
│  TIER 2: Application Zone                                    │
│  Kubernetes: Gateway + 13 Microservices                     │
└─────────────────────────────────────────────────────────────┘
                              │
                       [Firewall 2]
                              │
┌─────────────────────────────────────────────────────────────┐
│  TIER 3: Database Zone                                       │
│  PostgreSQL + JanusGraph + Pulsar + Valkey + Meilisearch    │
└─────────────────────────────────────────────────────────────┘
\`\`\`

---

## Architecture Principles

| Principle | Description |
|-----------|-------------|
| **Open Source First** | All components use MIT/Apache/BSD licensed software |
| **Security by Design** | Security built into every layer |
| **Multi-Tenant Native** | Tenant isolation is a core concern |
| **Cloud Agnostic** | Deployable on any Kubernetes |
| **CQRS Architecture** | Separate read and write paths |
| **Event-Driven** | Asynchronous communication via Pulsar |
| **API First** | All functionality via well-defined APIs |
`
    });

    // BRD-001 Business Requirements
    this.pages.set('requirements/business/brd-001', {
      id: 'brd-001',
      title: 'BRD-001 Platform Overview',
      path: 'requirements/business/brd-001',
      content: `
## Business Requirements Document

**Document ID:** BRD-001
**Version:** 1.0
**Status:** Approved

---

## Executive Summary

BitX is a government-wide enterprise multi-tenant platform designed to modernize and unify government services across multiple channels, languages, and deployment models.

---

## Business Requirements Summary

### Multi-Tenancy Requirements (7)

| ID | Requirement | Priority |
|----|-------------|----------|
| BR-MT-001 | Support schema-per-tenant isolation | Critical |
| BR-MT-002 | Tenant-specific branding and configuration | Critical |
| BR-MT-003 | Cross-tenant reporting capabilities | Critical |
| BR-MT-004 | Tenant provisioning automation | High |
| BR-MT-005 | Tenant resource quota management | High |
| BR-MT-006 | Tenant data export capabilities | High |
| BR-MT-007 | Tenant archival and deletion | Medium |

### Multi-Channel Requirements (5)

| ID | Requirement | Priority |
|----|-------------|----------|
| BR-MC-001 | Responsive web application | Critical |
| BR-MC-002 | Native mobile applications | Critical |
| BR-MC-003 | Desktop application support | High |
| BR-MC-004 | API-first architecture | High |
| BR-MC-005 | Consistent UX across channels | Medium |

### Multi-Language Requirements (5)

| ID | Requirement | Priority |
|----|-------------|----------|
| BR-ML-001 | Arabic RTL support | Critical |
| BR-ML-002 | English LTR support | Critical |
| BR-ML-003 | Dynamic language switching | High |
| BR-ML-004 | Content localization | High |
| BR-ML-005 | Date/number formatting | Medium |

### Security Requirements (8)

| ID | Requirement | Priority |
|----|-------------|----------|
| BR-SEC-001 | 3-tier DMZ architecture | Critical |
| BR-SEC-002 | Role-based access control | Critical |
| BR-SEC-003 | Multi-factor authentication | Critical |
| BR-SEC-004 | End-to-end encryption | Critical |
| BR-SEC-005 | Audit logging | Critical |
| BR-SEC-006 | Session management | High |
| BR-SEC-007 | Data masking | High |
| BR-SEC-008 | Security compliance | Medium |

### Integration Requirements (5)

| ID | Requirement | Priority |
|----|-------------|----------|
| BR-INT-001 | Government system integration | Critical |
| BR-INT-002 | Payment gateway integration | Critical |
| BR-INT-003 | SMS/Email notification | High |
| BR-INT-004 | Document management | High |
| BR-INT-005 | External API support | Medium |

---

## Total: 50 Business Requirements
`
    });

    // FRS-001 Functional Requirements
    this.pages.set('requirements/functional/frs-001', {
      id: 'frs-001',
      title: 'FRS-001 Core Modules',
      path: 'requirements/functional/frs-001',
      content: `
## Functional Requirements Specification

**Document ID:** FRS-001
**Version:** 1.0
**Status:** Approved

---

## Module Summary

| Module | Requirements | Critical | High | Medium |
|--------|--------------|----------|------|--------|
| Authentication | 15 | 7 | 5 | 3 |
| Tenant Management | 18 | 5 | 8 | 5 |
| User Management | 20 | 6 | 9 | 5 |
| Organization | 14 | 4 | 6 | 4 |
| Service Request | 18 | 8 | 7 | 3 |
| Workflow | 16 | 6 | 7 | 3 |
| File Management | 12 | 4 | 5 | 3 |
| Notification | 14 | 4 | 6 | 4 |

**Total: 127 Functional Requirements**

---

## Authentication Module (15 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-AUTH-001 | Username/password authentication | Critical |
| FR-AUTH-002 | Multi-factor authentication | Critical |
| FR-AUTH-003 | SSO integration | Critical |
| FR-AUTH-004 | OAuth2/OIDC support | Critical |
| FR-AUTH-005 | Password policy enforcement | Critical |
| FR-AUTH-006 | Account lockout policy | Critical |
| FR-AUTH-007 | Session management | Critical |
| FR-AUTH-008 | Token refresh mechanism | High |
| FR-AUTH-009 | Device registration | High |
| FR-AUTH-010 | Biometric authentication | High |
| FR-AUTH-011 | Password reset workflow | High |
| FR-AUTH-012 | Login audit logging | High |
| FR-AUTH-013 | Remember me functionality | Medium |
| FR-AUTH-014 | Concurrent session control | Medium |
| FR-AUTH-015 | Guest access support | Medium |

---

## Tenant Management Module (18 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-TEN-001 | Tenant registration | Critical |
| FR-TEN-002 | Tenant configuration | Critical |
| FR-TEN-003 | Tenant branding | Critical |
| FR-TEN-004 | Tenant isolation | Critical |
| FR-TEN-005 | Schema provisioning | Critical |
| FR-TEN-006 | License management | High |
| FR-TEN-007 | Resource quotas | High |
| FR-TEN-008 | Feature toggles | High |
| FR-TEN-009 | Subscription management | High |
| FR-TEN-010 | Billing integration | High |
| FR-TEN-011 | Usage analytics | High |
| FR-TEN-012 | Tenant backup | High |
| FR-TEN-013 | Tenant restore | High |
| FR-TEN-014 | Custom domains | Medium |
| FR-TEN-015 | Tenant migration | Medium |
| FR-TEN-016 | Trial management | Medium |
| FR-TEN-017 | Tenant hierarchy | Medium |
| FR-TEN-018 | Tenant archival | Medium |
`
    });

    // FRS-002 Notification Center Requirements
    this.pages.set('requirements/functional/frs-002', {
      id: 'frs-002',
      title: 'FRS-002 Notification Center',
      path: 'requirements/functional/frs-002',
      content: `
## Notification Center Requirements

**Document ID:** FRS-002
**Version:** 1.0
**Status:** Approved

---

## Overview

The Notification Center provides a unified multi-channel communication system supporting In-App, Email, WhatsApp, and SMS notifications with tenant-specific configuration and templates.

---

## Notification Channels

| Channel | Provider | Priority | Status |
|---------|----------|----------|--------|
| In-App | Native | Critical | Complete |
| Email | SMTP/SendGrid | Critical | Complete |
| WhatsApp | WhatsApp Business API | High | Complete |
| SMS | Twilio/Local Gateway | High | Complete |

---

## In-App Notifications (12 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-NOTIF-001 | Real-time notification delivery | Critical |
| FR-NOTIF-002 | Notification bell/badge counter | Critical |
| FR-NOTIF-003 | Notification center panel | Critical |
| FR-NOTIF-004 | Mark as read/unread | Critical |
| FR-NOTIF-005 | Notification categories/filters | High |
| FR-NOTIF-006 | Notification preferences | High |
| FR-NOTIF-007 | Click-through deep linking | High |
| FR-NOTIF-008 | Notification history | High |
| FR-NOTIF-009 | Bulk mark as read | Medium |
| FR-NOTIF-010 | Notification sound settings | Medium |
| FR-NOTIF-011 | Do not disturb mode | Medium |
| FR-NOTIF-012 | Desktop push notifications | Medium |

---

## Email Notifications (12 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-EMAIL-001 | Transactional email delivery | Critical |
| FR-EMAIL-002 | Email template management | Critical |
| FR-EMAIL-003 | Multi-language email templates | Critical |
| FR-EMAIL-004 | Tenant-specific email branding | Critical |
| FR-EMAIL-005 | Email delivery tracking | High |
| FR-EMAIL-006 | Bounce/complaint handling | High |
| FR-EMAIL-007 | Email queue management | High |
| FR-EMAIL-008 | Retry on failure | High |
| FR-EMAIL-009 | Unsubscribe management | High |
| FR-EMAIL-010 | Email analytics | Medium |
| FR-EMAIL-011 | Attachment support | Medium |
| FR-EMAIL-012 | Scheduled email delivery | Medium |

---

## WhatsApp Notifications (8 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-WA-001 | WhatsApp Business API integration | Critical |
| FR-WA-002 | Template message approval workflow | Critical |
| FR-WA-003 | Session message support | High |
| FR-WA-004 | Rich media messages (images, docs) | High |
| FR-WA-005 | Interactive buttons/lists | High |
| FR-WA-006 | Delivery status tracking | High |
| FR-WA-007 | Opt-in/opt-out management | Medium |
| FR-WA-008 | WhatsApp analytics | Medium |

---

## SMS Notifications (7 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-SMS-001 | SMS gateway integration | Critical |
| FR-SMS-002 | OTP/verification codes | Critical |
| FR-SMS-003 | Transactional SMS | Critical |
| FR-SMS-004 | SMS template management | High |
| FR-SMS-005 | Delivery status tracking | High |
| FR-SMS-006 | SMS character optimization | Medium |
| FR-SMS-007 | Sender ID management | Medium |

---

## Cross-Channel Features (6 Requirements)

| ID | Requirement | Priority |
|----|-------------|----------|
| FR-NC-001 | Unified notification preferences | Critical |
| FR-NC-002 | Channel fallback (SMS if WhatsApp fails) | Critical |
| FR-NC-003 | Notification scheduling | High |
| FR-NC-004 | Rate limiting per channel | High |
| FR-NC-005 | Notification audit log | High |
| FR-NC-006 | A/B testing for templates | Medium |

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /notifications/send | Send notification |
| GET | /notifications | Get user notifications |
| PUT | /notifications/{id}/read | Mark as read |
| PUT | /notifications/read-all | Mark all as read |
| GET | /notifications/preferences | Get preferences |
| PUT | /notifications/preferences | Update preferences |
| GET | /notifications/templates | List templates |
| POST | /notifications/templates | Create template |

**Total: 45 Functional Requirements**
`
    });

    // NFR-001 Security Requirements
    this.pages.set('requirements/nfr/security', {
      id: 'nfr-001',
      title: 'NFR-001 Security Requirements',
      path: 'requirements/nfr/security',
      content: `
## Non-Functional Requirements: Security

**Document ID:** NFR-001
**Version:** 1.0
**Status:** Approved

---

## Security Architecture

### 3-Tier DMZ Architecture

| Zone | Components | Security Controls |
|------|------------|-------------------|
| **DMZ** | NGINX, WAF, Static Assets | Rate limiting, DDoS protection |
| **Application** | Kubernetes, Microservices | Network policies, mTLS |
| **Database** | PostgreSQL, JanusGraph | Encryption at rest, RLS |

---

## Security Requirements

### Authentication Security

| ID | Requirement | Priority |
|----|-------------|----------|
| NFR-SEC-001 | TLS 1.3 for all communications | Critical |
| NFR-SEC-002 | JWT token expiration < 15 min | Critical |
| NFR-SEC-003 | Refresh token rotation | Critical |
| NFR-SEC-004 | Argon2id password hashing | Critical |
| NFR-SEC-005 | Rate limiting (100 req/min) | Critical |

### Data Security

| ID | Requirement | Priority |
|----|-------------|----------|
| NFR-SEC-006 | AES-256 encryption at rest | Critical |
| NFR-SEC-007 | Field-level encryption for PII | Critical |
| NFR-SEC-008 | Database connection encryption | Critical |
| NFR-SEC-009 | Secure key management (HSM) | Critical |
| NFR-SEC-010 | Data masking in logs | High |

### Access Control

| ID | Requirement | Priority |
|----|-------------|----------|
| NFR-SEC-011 | RBAC with granular permissions | Critical |
| NFR-SEC-012 | Row Level Security (RLS) | Critical |
| NFR-SEC-013 | API key management | High |
| NFR-SEC-014 | IP whitelisting support | High |
| NFR-SEC-015 | Session timeout (30 min) | High |

### Compliance

| ID | Requirement | Priority |
|----|-------------|----------|
| NFR-SEC-016 | OWASP Top 10 compliance | Critical |
| NFR-SEC-017 | Government security standards | Critical |
| NFR-SEC-018 | Audit trail retention (7 years) | Critical |
| NFR-SEC-019 | Penetration testing annually | High |
| NFR-SEC-020 | Vulnerability scanning | High |
`
    });

    // NFR-002 Performance Requirements
    this.pages.set('requirements/nfr/performance', {
      id: 'nfr-002',
      title: 'NFR-002 Performance Requirements',
      path: 'requirements/nfr/performance',
      content: `
## Non-Functional Requirements: Performance

**Document ID:** NFR-002
**Version:** 1.0
**Status:** Approved

---

## Performance Targets

### Response Time

| Operation Type | Target | Maximum |
|----------------|--------|---------|
| Simple queries | < 100ms | 200ms |
| Complex queries | < 500ms | 1000ms |
| Graph traversals | < 200ms | 500ms |
| Report generation | < 2s | 5s |
| File upload (10MB) | < 3s | 5s |

### Throughput

| Metric | Target | Peak |
|--------|--------|------|
| Concurrent users | 10,000 | 50,000 |
| Requests/second | 5,000 | 20,000 |
| Events/second | 10,000 | 50,000 |
| File uploads/hour | 1,000 | 5,000 |

### Availability

| Metric | Target |
|--------|--------|
| Uptime | 99.9% |
| RTO | < 15 min |
| RPO | < 5 min |
| Failover time | < 30 sec |

---

## Performance Requirements

| ID | Requirement | Priority |
|----|-------------|----------|
| NFR-PERF-001 | API response < 200ms (P95) | Critical |
| NFR-PERF-002 | 10,000 concurrent users | Critical |
| NFR-PERF-003 | Horizontal scaling support | Critical |
| NFR-PERF-004 | Auto-scaling capabilities | Critical |
| NFR-PERF-005 | Database connection pooling | Critical |
| NFR-PERF-006 | Query caching (Valkey) | High |
| NFR-PERF-007 | CDN for static assets | High |
| NFR-PERF-008 | Gzip compression | High |
| NFR-PERF-009 | Lazy loading | Medium |
| NFR-PERF-010 | Performance monitoring | High |
`
    });

    // UC-001 Use Cases Actors
    this.pages.set('requirements/usecases/actors', {
      id: 'uc-001',
      title: 'UC-001 Actors & Diagrams',
      path: 'requirements/usecases/actors',
      content: `
## Use Case Analysis: Actors & Diagrams

**Document ID:** UC-001
**Version:** 1.0
**Status:** Approved

---

## Actor Definitions

### Primary Actors

| Actor | Description | Access Level |
|-------|-------------|--------------|
| **System Admin** | Platform-wide administration | Super Admin |
| **Tenant Admin** | Tenant-level administration | Tenant Admin |
| **Organization Admin** | Organization management | Org Admin |
| **Manager** | Team and workflow management | Manager |
| **Employee** | Standard user operations | User |
| **Customer** | External service consumer | External |

### Secondary Actors

| Actor | Description | Type |
|-------|-------------|------|
| **Authentication Service** | Identity verification | System |
| **Payment Gateway** | Financial transactions | External |
| **Notification Service** | Communications | System |
| **Document Service** | File management | System |

---

## Use Case Summary by Module

| Module | Use Cases | Critical | High | Medium |
|--------|-----------|----------|------|--------|
| Authentication | 7 | 3 | 3 | 1 |
| Tenant Management | 9 | 2 | 5 | 2 |
| User Management | 12 | 3 | 6 | 3 |
| Organization | 8 | 2 | 4 | 2 |
| Service Request | 10 | 5 | 4 | 1 |
| Workflow | 10 | 4 | 5 | 1 |
| File Management | 8 | 3 | 4 | 1 |
| Notification | 6 | 2 | 3 | 1 |
| Reporting | 8 | 2 | 4 | 2 |

**Total: 78 Use Cases**

---

## Use Case Diagram (Authentication)

\`\`\`
                    ┌─────────────────────┐
                    │   Authentication    │
                    │      System         │
                    └─────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
   ┌────▼────┐          ┌────▼────┐          ┌────▼────┐
   │  Login  │          │  MFA    │          │  SSO    │
   └─────────┘          └─────────┘          └─────────┘
        │                     │                     │
        └─────────────────────┴─────────────────────┘
                              │
                    ┌─────────▼─────────┐
                    │       User        │
                    └───────────────────┘
\`\`\`
`
    });

    // UC-002 Detailed Use Cases
    this.pages.set('requirements/usecases/detailed', {
      id: 'uc-002',
      title: 'UC-002 Detailed Descriptions',
      path: 'requirements/usecases/detailed',
      content: `
## Use Case Detailed Descriptions

**Document ID:** UC-002
**Version:** 1.0
**Status:** Approved

---

## UC-AUTH-001: User Login

**Priority:** Critical

### Basic Flow

| Step | Actor | Action |
|------|-------|--------|
| 1 | User | Navigate to login page |
| 2 | System | Display login form |
| 3 | User | Enter credentials |
| 4 | System | Validate credentials |
| 5 | System | Generate JWT tokens |
| 6 | System | Redirect to dashboard |

### Alternative Flows

- **A1:** Invalid credentials → Show error, increment attempt counter
- **A2:** Account locked → Show lockout message, send notification
- **A3:** MFA required → Redirect to MFA verification

### Postconditions

- User session established
- Audit log entry created
- Last login timestamp updated

---

## UC-TEN-001: Create Tenant

**Priority:** Critical

### Basic Flow

| Step | Actor | Action |
|------|-------|--------|
| 1 | System Admin | Select "New Tenant" |
| 2 | System | Display tenant form |
| 3 | System Admin | Enter tenant details |
| 4 | System | Validate configuration |
| 5 | System | Create database schema |
| 6 | System | Provision resources |
| 7 | System | Send welcome notification |

### Technical Requirements

- Schema isolation enforced
- Resource quotas applied
- Branding configuration saved
- Admin user created

---

## UC-WF-001: Submit Service Request

**Priority:** Critical

### Basic Flow

| Step | Actor | Action |
|------|-------|--------|
| 1 | Employee | Select service type |
| 2 | System | Display request form |
| 3 | Employee | Fill required fields |
| 4 | Employee | Attach documents |
| 5 | System | Validate submission |
| 6 | System | Create workflow instance |
| 7 | System | Route to approver |
| 8 | System | Send notifications |

### Workflow States

\`\`\`
Draft → Submitted → Under Review → Approved/Rejected → Completed
\`\`\`
`
    });

    // Stakeholders
    this.pages.set('requirements/stakeholders', {
      id: 'stakeholders',
      title: 'Stakeholder Analysis',
      path: 'requirements/stakeholders',
      content: `
## Stakeholder Analysis

---

## Key Stakeholders

| Stakeholder | Role | Interest | Influence |
|-------------|------|----------|-----------|
| Government CIO | Executive Sponsor | High | High |
| IT Department | Technical Owner | High | High |
| Ministry Heads | Business Owners | High | Medium |
| End Users | System Users | Medium | Low |
| Vendors | External Partners | Low | Low |

---

## Stakeholder Requirements

### Government CIO
- Platform consolidation
- Cost reduction
- Security compliance
- Citizen satisfaction

### IT Department
- Technical feasibility
- Maintainability
- Performance
- Integration capabilities

### Ministry Heads
- Service delivery improvement
- Process automation
- Reporting capabilities
- User adoption
`
    });

    // Traceability Matrix
    this.pages.set('requirements/traceability', {
      id: 'traceability',
      title: 'Requirements Traceability Matrix',
      path: 'requirements/traceability',
      content: `
## Requirements Traceability Matrix

**Document ID:** RTM-001
**Version:** 1.0

---

## Traceability Overview

| Source | Target | Coverage |
|--------|--------|----------|
| Business Requirements → Functional Requirements | 100% |
| Functional Requirements → Use Cases | 100% |
| Use Cases → Design Components | 100% |
| Design Components → Test Cases | Pending |

---

## Business to Functional Mapping

| Business Req | Functional Requirements |
|--------------|------------------------|
| BR-MT-001 | FR-TEN-001, FR-TEN-004, FR-TEN-005 |
| BR-MT-002 | FR-TEN-003, FR-TEN-008 |
| BR-SEC-001 | NFR-SEC-001 through NFR-SEC-005 |
| BR-SEC-002 | FR-AUTH-001 through FR-AUTH-015 |

---

## Functional to Use Case Mapping

| Functional Req | Use Cases |
|----------------|-----------|
| FR-AUTH-001 | UC-AUTH-001, UC-AUTH-002 |
| FR-AUTH-002 | UC-AUTH-003 |
| FR-TEN-001 | UC-TEN-001, UC-TEN-002 |
| FR-TEN-003 | UC-TEN-003 |
`
    });

    // Glossary
    this.pages.set('requirements/glossary', {
      id: 'glossary',
      title: 'Glossary',
      path: 'requirements/glossary',
      content: `
## Glossary of Terms

---

## Technical Terms

| Term | Definition |
|------|------------|
| **CQRS** | Command Query Responsibility Segregation - Pattern separating read and write operations |
| **DMZ** | Demilitarized Zone - Network security architecture with isolated zones |
| **JWT** | JSON Web Token - Secure token format for authentication |
| **mTLS** | Mutual TLS - Two-way certificate authentication |
| **RLS** | Row Level Security - Database-level access control |
| **SSO** | Single Sign-On - Unified authentication across systems |

---

## Business Terms

| Term | Definition |
|------|------------|
| **Tenant** | An organization using the platform with isolated data |
| **Service Request** | A formal request for service processing |
| **Workflow** | Automated business process with defined steps |
| **Approval Chain** | Sequence of approvers for a request |

---

## Acronyms

| Acronym | Meaning |
|---------|---------|
| API | Application Programming Interface |
| BRD | Business Requirements Document |
| FRS | Functional Requirements Specification |
| HLD | High-Level Design |
| LLD | Low-Level Design |
| NFR | Non-Functional Requirements |
| SAD | Solution Architecture Document |
| UAT | User Acceptance Testing |
`
    });

    // HLD-001 High-Level Design
    this.pages.set('design/hld/system', {
      id: 'hld-001',
      title: 'HLD-001 System Design',
      path: 'design/hld/system',
      content: `
## High-Level Design Document

**Document ID:** HLD-001
**Version:** 1.0
**Status:** Approved

---

## System Context (C4 Level 1)

\`\`\`
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│   Citizens   │    │  Employees   │    │    Admins    │
└──────┬───────┘    └──────┬───────┘    └──────┬───────┘
       │                   │                   │
       └───────────────────┼───────────────────┘
                           │
                    ┌──────▼──────┐
                    │   BitX      │
                    │  Platform   │
                    └──────┬──────┘
                           │
       ┌───────────────────┼───────────────────┐
       │                   │                   │
┌──────▼──────┐    ┌──────▼──────┐    ┌──────▼──────┐
│  Payment    │    │    SMS      │    │  Document   │
│  Gateway    │    │  Gateway    │    │  Storage    │
└─────────────┘    └─────────────┘    └─────────────┘
\`\`\`

---

## Container Diagram (C4 Level 2)

| Container | Technology | Purpose |
|-----------|------------|---------|
| Web App | Angular 17 | User interface |
| Mobile App | Ionic | Mobile access |
| API Gateway | Spring Cloud | Request routing |
| Auth Service | Spring Boot | Authentication |
| Tenant Service | Spring Boot | Multi-tenancy |
| User Service | Spring Boot | User management |
| Workflow Service | Spring Boot + Flowable | Process automation |
| Graph Service | Spring Boot + JanusGraph | Relationship queries |
| Notification Service | Spring Boot | Communications |
| File Service | Spring Boot + SeaweedFS | Document management |
| Search Service | Spring Boot + Meilisearch | Full-text search |
| Report Service | Spring Boot | Analytics |
| Audit Service | Spring Boot | Logging |

---

## Data Flow

\`\`\`
User Request → API Gateway → Auth Check → Service → Database
                    ↓
              Event Published → Apache Pulsar → Graph Sync
\`\`\`
`
    });

    // DB-001 Database Design
    this.pages.set('design/database/db-001', {
      id: 'db-001',
      title: 'DB-001 Database Design',
      path: 'design/database/db-001',
      content: `
## Database Design Document

**Document ID:** DB-001
**Version:** 1.0
**Status:** Approved

---

## CQRS Architecture

| Database | Purpose | License |
|----------|---------|---------|
| PostgreSQL | Write operations (source of truth) | PostgreSQL |
| JanusGraph | Read operations (relationship queries) | Apache 2.0 |

---

## Schema Strategy

### Multi-Tenant Isolation

\`\`\`sql
-- Schema per tenant
CREATE SCHEMA tenant_gov_ministry_a;
CREATE SCHEMA tenant_gov_ministry_b;

-- Row Level Security
ALTER TABLE users ENABLE ROW LEVEL SECURITY;
CREATE POLICY tenant_isolation ON users
  USING (tenant_id = current_setting('app.tenant_id')::uuid);
\`\`\`

---

## Core Tables

| Table | Description | Estimated Rows |
|-------|-------------|----------------|
| tenants | Tenant configuration | 100 |
| users | User accounts | 100,000 |
| organizations | Org hierarchy | 10,000 |
| service_requests | Request records | 1,000,000 |
| workflow_instances | Process instances | 500,000 |
| audit_logs | System events | 10,000,000 |

---

## JanusGraph Model

### Vertices

| Vertex | Properties |
|--------|------------|
| User | id, name, email, tenantId |
| Organization | id, name, type |
| Role | id, name, permissions |
| ServiceRequest | id, type, status |

### Edges

| Edge | From | To |
|------|------|-----|
| BELONGS_TO | User | Organization |
| HAS_ROLE | User | Role |
| REPORTS_TO | User | User |
| ASSIGNED_TO | ServiceRequest | User |
`
    });

    // API-001 OpenAPI Spec
    this.pages.set('design/api/openapi', {
      id: 'api-001',
      title: 'API-001 OpenAPI Specification',
      path: 'design/api/openapi',
      content: `
## API Specifications

**Document ID:** API-001
**Version:** 1.0
**Status:** Approved

---

## API Overview

| Service | Endpoints | Authentication |
|---------|-----------|----------------|
| Auth API | 12 | Public/JWT |
| Tenant API | 15 | JWT + Admin |
| User API | 18 | JWT |
| Org API | 10 | JWT |
| Workflow API | 14 | JWT |
| File API | 8 | JWT |
| Notification API | 6 | JWT |
| Report API | 8 | JWT |

**Total: 50+ API Endpoints**

---

## Authentication API

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /auth/login | User authentication |
| POST | /auth/refresh | Token refresh |
| POST | /auth/logout | Session termination |
| POST | /auth/mfa/verify | MFA verification |
| POST | /auth/password/reset | Password reset |
| GET | /auth/me | Current user info |

---

## Tenant API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /tenants | List tenants |
| POST | /tenants | Create tenant |
| GET | /tenants/{id} | Get tenant |
| PUT | /tenants/{id} | Update tenant |
| DELETE | /tenants/{id} | Delete tenant |
| GET | /tenants/{id}/config | Get configuration |
| PUT | /tenants/{id}/config | Update configuration |
| GET | /tenants/{id}/usage | Get usage stats |

---

## Response Format

\`\`\`json
{
  "success": true,
  "data": { },
  "meta": {
    "page": 1,
    "size": 20,
    "total": 100
  },
  "timestamp": "2026-02-03T10:00:00Z"
}
\`\`\`
`
    });

    // SEC-001 Security Design
    this.pages.set('design/security/sec-001', {
      id: 'sec-001',
      title: 'SEC-001 Security Architecture',
      path: 'design/security/sec-001',
      content: `
## Security Architecture Document

**Document ID:** SEC-001
**Version:** 1.0
**Status:** Approved

---

## Defense in Depth

| Layer | Security Control |
|-------|------------------|
| **Network** | Firewall, WAF, DDoS protection |
| **Transport** | TLS 1.3, mTLS between services |
| **Application** | JWT, RBAC, input validation |
| **Data** | Encryption at rest, field-level encryption |
| **Access** | MFA, session management, audit logging |

---

## Authentication Architecture

\`\`\`
User → WAF → Gateway → Auth Service → JWT Issued
                           ↓
                     Token Validation
                           ↓
                   Service Authorization
\`\`\`

---

## Token Security

| Token Type | Expiration | Storage |
|------------|------------|---------|
| Access Token | 15 minutes | Memory |
| Refresh Token | 7 days | HttpOnly Cookie |
| MFA Token | 5 minutes | Memory |

---

## Data Protection

### Encryption Standards

| Data Type | Algorithm | Key Size |
|-----------|-----------|----------|
| Data at Rest | AES-256-GCM | 256-bit |
| Data in Transit | TLS 1.3 | 256-bit |
| Passwords | Argon2id | N/A |
| PII Fields | AES-256-GCM | 256-bit |

---

## Audit Requirements

| Event | Retention | Format |
|-------|-----------|--------|
| Authentication | 7 years | JSON |
| Authorization | 7 years | JSON |
| Data Access | 7 years | JSON |
| Configuration Change | 7 years | JSON |
`
    });

    // LLD Overview
    this.pages.set('design/lld', {
      id: 'lld-overview',
      title: 'Low-Level Design',
      path: 'design/lld',
      content: `
## Low-Level Design Documents

**Status:** Pending

---

## Planned LLD Documents

| Document | Service | Status |
|----------|---------|--------|
| LLD-AUTH | Authentication Service | Pending |
| LLD-TENANT | Tenant Service | Pending |
| LLD-USER | User Service | Pending |
| LLD-ORG | Organization Service | Pending |
| LLD-WORKFLOW | Workflow Service | Pending |
| LLD-GRAPH | Graph Service | Pending |
| LLD-FILE | File Service | Pending |
| LLD-NOTIFY | Notification Service | Pending |

---

## LLD Template

Each LLD will contain:

1. **Class Diagrams** - Service structure
2. **Sequence Diagrams** - Interaction flows
3. **API Contracts** - Detailed specifications
4. **Database Schemas** - Table definitions
5. **Error Handling** - Exception scenarios
6. **Configuration** - Service settings
`
    });

    // UI/UX Design
    this.pages.set('design/uiux', {
      id: 'uiux-design',
      title: 'UI/UX Design',
      path: 'design/uiux',
      content: `
## UI/UX Design System

**Status:** Pending

---

## Planned Components

### Core Components

| Component | Description | Status |
|-----------|-------------|--------|
| Design Tokens | Colors, typography, spacing | Pending |
| Layout System | Grid, containers, responsive | Pending |
| Navigation | Header, sidebar, breadcrumbs | Pending |
| Forms | Inputs, validation, wizards | Pending |
| Data Display | Tables, cards, lists | Pending |
| Feedback | Alerts, toasts, modals | Pending |

### Accessibility

| Requirement | Standard |
|-------------|----------|
| WCAG Level | AA |
| RTL Support | Full |
| Keyboard Navigation | Full |
| Screen Reader | Full |

---

## Theme Support

| Theme | Primary Color | Usage |
|-------|---------------|-------|
| Government | #054239 | Default |
| Light | #ffffff | Optional |
| Dark | #1f2937 | Optional |
`
    });

    // Build Phase
    this.pages.set('build/overview', {
      id: 'build-overview',
      title: 'Phase 3: Build',
      path: 'build/overview',
      content: `
## Build Phase Overview

**Status:** Pending (0%)

---

## Build Artifacts

| Artifact | Description | Status |
|----------|-------------|--------|
| Infrastructure | Kubernetes manifests, Terraform | Pending |
| Backend Services | 13 microservices | Pending |
| Frontend | Angular web application | Pending |
| Mobile | Ionic mobile apps | Pending |
| Database | Migrations, seeds | Pending |
| CI/CD | GitHub Actions pipelines | Pending |

---

## Technology Readiness

| Technology | License | Evaluation |
|------------|---------|------------|
| Angular 17 | MIT | Ready |
| Spring Boot 3.x | Apache 2.0 | Ready |
| PostgreSQL 16 | PostgreSQL | Ready |
| JanusGraph 1.0 | Apache 2.0 | Ready |
| Apache Pulsar | Apache 2.0 | Ready |
| Valkey 8 | BSD-3 | Ready |
| Kubernetes | Apache 2.0 | Ready |
`
    });

    // Test Phase
    this.pages.set('test/overview', {
      id: 'test-overview',
      title: 'Phase 4: Test',
      path: 'test/overview',
      content: `
## Test Phase Overview

**Status:** Pending (0%)

---

## Test Strategy

| Test Type | Tool | Coverage Target |
|-----------|------|-----------------|
| Unit Tests | JUnit 5, Jest | 80% |
| Integration | TestContainers | Key flows |
| E2E | Playwright | Critical paths |
| Performance | k6, Gatling | SLAs |
| Security | OWASP ZAP | All endpoints |

---

## Test Artifacts

| Artifact | Description | Status |
|----------|-------------|--------|
| Test Strategy | Overall approach | Pending |
| Test Plans | Per-module plans | Pending |
| Test Cases | Detailed scenarios | Pending |
| Automation | Automated scripts | Pending |
| Reports | Execution results | Pending |
`
    });

    // Reference - Decisions
    this.pages.set('reference/decisions', {
      id: 'ref-decisions',
      title: 'Architecture Decision Records',
      path: 'reference/decisions',
      content: `
## Architecture Decision Records (ADRs)

---

## ADR Index

| ID | Decision | Status | Date |
|----|----------|--------|------|
| ADR-001 | Dual Database (PostgreSQL + JanusGraph) | Approved | 2026-02-03 |
| ADR-002 | Schema-per-Tenant Multi-tenancy | Approved | 2026-02-03 |
| ADR-003 | 3-Tier DMZ Architecture | Approved | 2026-02-03 |
| ADR-004 | Apache Pulsar for Events | Approved | 2026-02-03 |
| ADR-005 | Open Source Only (MIT/Apache/BSD) | Approved | 2026-02-03 |
| ADR-006 | JanusGraph with Cassandra Backend | Approved | 2026-02-03 |
| ADR-007 | Custom Authentication Service | Approved | 2026-02-03 |

---

## ADR-001: Dual Database Architecture

**Context:** Need both transactional integrity and complex relationship queries.

**Decision:** Use PostgreSQL as source of truth, JanusGraph for graph queries.

**Rationale:**
- CQRS pattern for optimal read/write performance
- PostgreSQL provides ACID transactions
- JanusGraph excels at relationship traversals
- Event-driven sync maintains consistency

---

## ADR-007: Custom Authentication

**Context:** Need complete control over authentication without external dependencies.

**Decision:** Build custom authentication service instead of using Keycloak.

**Rationale:**
- Full control over security implementation
- No LGPL license concerns
- Tailored to government requirements
- Simplified deployment model
`
    });

    // Reference - Artifacts
    this.pages.set('reference/artifacts', {
      id: 'ref-artifacts',
      title: 'Artifact Registry',
      path: 'reference/artifacts',
      content: `
## Project Artifact Registry

---

## Phase 1: Requirements (Complete)

| ID | Artifact | Status |
|----|----------|--------|
| BRD-001 | Business Requirements | Complete |
| FRS-001 | Functional Requirements | Complete |
| NFR-001 | Security Requirements | Complete |
| NFR-002 | Performance Requirements | Complete |
| UC-001 | Use Case Actors & Diagrams | Complete |
| UC-002 | Use Case Descriptions | Complete |
| RTM-001 | Traceability Matrix | Complete |
| GLO-001 | Glossary | Complete |

---

## Phase 2: Design (In Progress)

| ID | Artifact | Status |
|----|----------|--------|
| SAD-001 | Solution Architecture | Complete |
| HLD-001 | High-Level Design | Complete |
| DB-001 | Database Design | Complete |
| API-001 | API Specifications | Complete |
| SEC-001 | Security Architecture | Complete |
| LLD-AUTH | Auth Service LLD | Pending |
| LLD-TENANT | Tenant Service LLD | Pending |
| LLD-GRAPH | Graph Service LLD | Pending |
| UI-001 | UI/UX Design System | Pending |

---

## Artifact Metrics

| Phase | Total | Complete | Progress |
|-------|-------|----------|----------|
| Requirements | 14 | 14 | 100% |
| Design | 10 | 5 | 50% |
| Build | 6 | 0 | 0% |
| Test | 6 | 0 | 0% |
`
    });

    // Reference - Agent
    this.pages.set('reference/agent', {
      id: 'ref-agent',
      title: 'Claude Agent Manifest',
      path: 'reference/agent',
      content: `
## BitX Claude Agent

---

## Agent Configuration

| Property | Value |
|----------|-------|
| Name | BitX Product Agent |
| Version | 1.0.0 |
| Purpose | SDLC Automation |
| Phases | Requirements, Design, Build, Test |

---

## Phase Capabilities

### Phase 1: Requirements
- Business requirement analysis
- Functional requirement specification
- Non-functional requirement definition
- Use case modeling
- Stakeholder analysis

### Phase 2: Design
- Solution architecture
- High-level design
- Low-level design
- Database design
- API specification
- Security architecture

### Phase 3: Build
- Code generation
- Infrastructure as code
- CI/CD pipeline setup
- Database migrations

### Phase 4: Test
- Test strategy
- Test case generation
- Automation scripts
- Performance testing
`
    });

    // Reference - Status
    this.pages.set('reference/status', {
      id: 'ref-status',
      title: 'Project Status',
      path: 'reference/status',
      content: `
## Project Status Report

**Last Updated:** 2026-02-03

---

## Overall Progress

| Phase | Status | Progress |
|-------|--------|----------|
| Phase 1: Requirements | Complete | 100% |
| Phase 2: Design | In Progress | 50% |
| Phase 3: Build | Pending | 0% |
| Phase 4: Test | Pending | 0% |

**Overall: 38% Complete**

---

## Current Focus

- Complete remaining Phase 2 artifacts
- Low-Level Design documents
- UI/UX Design System

---

## Metrics Summary

| Metric | Value |
|--------|-------|
| Business Requirements | 50 |
| Functional Requirements | 127 |
| Use Cases | 78 |
| ADRs | 7 |
| Services | 13 |
| API Endpoints | 50+ |
| Test Cases | 0 (Pending) |

---

## Risks & Issues

| Risk | Impact | Mitigation |
|------|--------|------------|
| Graph DB complexity | Medium | POC validation |
| Multi-tenant security | High | Security review |
| Performance at scale | High | Load testing |
`
    });

    // Reference - Style Guide
    this.pages.set('reference/style', {
      id: 'ref-style',
      title: 'Documentation Style Guide',
      path: 'reference/style',
      content: `
## Documentation Style Guide

---

## Document Standards

### Naming Convention

| Type | Pattern | Example |
|------|---------|---------|
| Business Req | BRD-XXX | BRD-001 |
| Functional Req | FRS-XXX | FRS-001 |
| Non-Functional | NFR-XXX | NFR-001 |
| Use Case | UC-XXX | UC-001 |
| Architecture | SAD/HLD/LLD-XXX | HLD-001 |
| API Spec | API-XXX | API-001 |
| Security | SEC-XXX | SEC-001 |
| Database | DB-XXX | DB-001 |

---

## Markdown Guidelines

### Headers
- H1 (#): Document title only
- H2 (##): Major sections
- H3 (###): Subsections

### Tables
- Use for structured data
- Include header row
- Align columns appropriately

### Code Blocks
- Use triple backticks
- Specify language for syntax highlighting
- Use for diagrams (ASCII art)
`
    });

    // Placeholder pages for Build and Test phases
    this.pages.set('build/infrastructure', { id: 'build-infra', title: 'Infrastructure', path: 'build/infrastructure', content: '## Infrastructure\n\n**Status:** Pending\n\nKubernetes manifests and Terraform configurations will be documented here.' });
    this.pages.set('build/backend', { id: 'build-backend', title: 'Backend Services', path: 'build/backend', content: '## Backend Services\n\n**Status:** Pending\n\nSpring Boot microservices implementation details will be documented here.' });
    this.pages.set('build/frontend', { id: 'build-frontend', title: 'Frontend', path: 'build/frontend', content: '## Frontend\n\n**Status:** Pending\n\nAngular application implementation details will be documented here.' });
    this.pages.set('build/database', { id: 'build-database', title: 'Database', path: 'build/database', content: '## Database\n\n**Status:** Pending\n\nDatabase migrations and seed data will be documented here.' });
    this.pages.set('build/pipelines', { id: 'build-pipelines', title: 'CI/CD Pipelines', path: 'build/pipelines', content: '## CI/CD Pipelines\n\n**Status:** Pending\n\nGitHub Actions workflows will be documented here.' });
    this.pages.set('test/strategy', { id: 'test-strategy', title: 'Test Strategy', path: 'test/strategy', content: '## Test Strategy\n\n**Status:** Pending\n\nOverall testing approach and methodology will be documented here.' });
    this.pages.set('test/plans', { id: 'test-plans', title: 'Test Plans', path: 'test/plans', content: '## Test Plans\n\n**Status:** Pending\n\nDetailed test plans per module will be documented here.' });
    this.pages.set('test/cases', { id: 'test-cases', title: 'Test Cases', path: 'test/cases', content: '## Test Cases\n\n**Status:** Pending\n\nTest case specifications will be documented here.' });
    this.pages.set('test/automation', { id: 'test-automation', title: 'Test Automation', path: 'test/automation', content: '## Test Automation\n\n**Status:** Pending\n\nAutomated testing scripts and frameworks will be documented here.' });
    this.pages.set('test/reports', { id: 'test-reports', title: 'Test Reports', path: 'test/reports', content: '## Test Reports\n\n**Status:** Pending\n\nTest execution results will be documented here.' });
  }
}
