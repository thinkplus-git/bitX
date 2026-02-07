# Glossary of Terms

## Government Enterprise Multi-Tenant Platform

**Document ID:** GLO-001
**Version:** 1.0
**Date:** 2026-02-03

---

## A

**ADR (Architecture Decision Record)**
A document that captures an important architectural decision along with its context and consequences.

**API (Application Programming Interface)**
A set of protocols and tools that allows different software applications to communicate with each other.

**Apache AGE**
An open-source PostgreSQL extension that adds graph database functionality, enabling Cypher queries on PostgreSQL.

**Apache Pulsar**
An open-source distributed messaging and streaming platform used for event-driven communication between services.

**Audit Trail**
A chronological record of system activities that provides documentary evidence of actions performed on the platform.

---

## B

**BRD (Business Requirements Document)**
A formal document describing the business solution for a project including user needs and expectations.

**BPMN (Business Process Model and Notation)**
A graphical notation standard for specifying business processes in a workflow.

---

## C

**CQRS (Command Query Responsibility Segregation)**
An architectural pattern that separates read (query) and write (command) operations into different models.

**Citizen**
A public user who accesses government services through the platform.

**Cross-Tenant**
Relating to interactions or data sharing between different tenants on the platform.

---

## D

**DMZ (Demilitarized Zone)**
A network security architecture that separates external-facing systems from internal systems using firewalls.

**DES (Design Document)**
Reference prefix for design artifacts (e.g., DES-AUTH-001).

---

## E

**ERD (Entity Relationship Diagram)**
A visual representation of database entities and their relationships.

**Event Sourcing**
A pattern where state changes are logged as a sequence of events rather than storing just the current state.

---

## F

**Flowable**
An open-source workflow and Business Process Management (BPM) platform.

**FR (Functional Requirement)**
A requirement that specifies what the system should do.

**FRS (Functional Requirements Specification)**
A document detailing the functional requirements of the system.

---

## G

**Graph Database**
A database that uses graph structures with nodes, edges, and properties to store and query data.

**Gremlin**
A graph traversal language used to query graph databases like JanusGraph.

**Government Employee**
An internal user who processes requests and manages workflows within a tenant.

---

## H

**HLD (High-Level Design)**
A document describing the system architecture at a high level of abstraction.

---

## I

**Idempotent**
An operation that produces the same result regardless of how many times it is executed.

---

## J

**JanusGraph**
An open-source, distributed graph database optimized for storing and querying graphs with billions of vertices and edges.

**JWT (JSON Web Token)**
A compact, URL-safe token format used for securely transmitting information between parties.

---

## K

**Kubernetes**
An open-source container orchestration platform for automating deployment, scaling, and management of containerized applications.

---

## L

**LLD (Low-Level Design)**
A document describing the detailed design of individual components and modules.

**LTR (Left-to-Right)**
Text direction used for English and other left-to-right languages.

---

## M

**MFA (Multi-Factor Authentication)**
An authentication method requiring two or more verification factors to gain access.

**mTLS (Mutual TLS)**
A security protocol where both client and server authenticate each other using certificates.

**Multi-Tenancy**
An architecture where a single instance of software serves multiple tenants (customers) with data isolation.

---

## N

**NFR (Non-Functional Requirement)**
A requirement that specifies criteria for judging system operation (performance, security, etc.).

---

## O

**OIDC (OpenID Connect)**
An identity layer on top of OAuth 2.0 for authentication.

**OpenAPI**
A specification for machine-readable interface files for describing, producing, and consuming RESTful APIs.

---

## P

**P50/P95/P99**
Percentile metrics indicating the value below which 50%, 95%, or 99% of observations fall.

**Platform Admin**
A central IT authority administrator with oversight across all tenants.

**PostgreSQL**
An open-source relational database management system.

---

## Q

**QPS (Queries Per Second)**
A measure of the rate of queries processed by a database or search engine.

---

## R

**RBAC (Role-Based Access Control)**
A method of restricting system access based on roles assigned to users.

**RLS (Row Level Security)**
A PostgreSQL feature that restricts row access based on user context.

**RPS (Requests Per Second)**
A measure of throughput indicating how many requests a system handles per second.

**RTL (Right-to-Left)**
Text direction used for Arabic and other right-to-left languages.

**RTM (Requirements Traceability Matrix)**
A document linking requirements throughout the development lifecycle.

**RTO (Recovery Time Objective)**
The maximum acceptable time to restore a system after a disaster.

**RPO (Recovery Point Objective)**
The maximum acceptable amount of data loss measured in time.

---

## S

**SAD (Solution Architecture Document)**
A document describing the overall solution architecture.

**SAML (Security Assertion Markup Language)**
An XML-based standard for exchanging authentication and authorization data.

**Schema-per-Tenant**
A multi-tenancy pattern where each tenant has a separate database schema.

**SLA (Service Level Agreement)**
A commitment between a service provider and client regarding service quality.

**SSO (Single Sign-On)**
An authentication scheme allowing users to log in once and access multiple systems.

---

## T

**TC (Test Case)**
A set of conditions to determine whether a system works correctly.

**Tenant**
A government entity (ministry, department) using the platform as an isolated customer.

**Tenant Admin**
An administrator responsible for managing their tenant's configuration and users.

**TLS (Transport Layer Security)**
A cryptographic protocol for secure communication over networks.

**TPS (Transactions Per Second)**
A measure of database transaction throughput.

---

## U

**UC (Use Case)**
A description of how a user interacts with the system to achieve a goal.

**UAT (User Acceptance Testing)**
Testing performed by end users to validate the system meets requirements.

---

## V

**Valkey**
An open-source, BSD-licensed fork of Redis used for caching.

---

## W

**WAF (Web Application Firewall)**
A firewall that filters and monitors HTTP traffic to protect web applications.

**Workflow**
A sequence of tasks that processes a set of data through defined steps.

---

## Acronym Quick Reference

| Acronym | Full Form |
|---------|-----------|
| ADR | Architecture Decision Record |
| API | Application Programming Interface |
| BPM | Business Process Management |
| BPMN | Business Process Model and Notation |
| BRD | Business Requirements Document |
| CQRS | Command Query Responsibility Segregation |
| DMZ | Demilitarized Zone |
| ERD | Entity Relationship Diagram |
| FR | Functional Requirement |
| FRS | Functional Requirements Specification |
| HLD | High-Level Design |
| JWT | JSON Web Token |
| LLD | Low-Level Design |
| LTR | Left-to-Right |
| MFA | Multi-Factor Authentication |
| mTLS | Mutual TLS |
| NFR | Non-Functional Requirement |
| OIDC | OpenID Connect |
| P50/P95/P99 | Percentile metrics |
| QPS | Queries Per Second |
| RBAC | Role-Based Access Control |
| RLS | Row Level Security |
| RPS | Requests Per Second |
| RPO | Recovery Point Objective |
| RTL | Right-to-Left |
| RTM | Requirements Traceability Matrix |
| RTO | Recovery Time Objective |
| SAD | Solution Architecture Document |
| SAML | Security Assertion Markup Language |
| SLA | Service Level Agreement |
| SSO | Single Sign-On |
| TC | Test Case |
| TLS | Transport Layer Security |
| TPS | Transactions Per Second |
| UAT | User Acceptance Testing |
| UC | Use Case |
| WAF | Web Application Firewall |
