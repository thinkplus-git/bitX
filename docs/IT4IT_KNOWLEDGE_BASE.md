# IT4IT Reference Architecture Knowledge Base

## Overview

The IT4IT Reference Architecture is an Open Group standard that provides a comprehensive, end-to-end framework for managing the business of IT. It defines a reference architecture and value chain for managing the IT function, focused on delivering IT services efficiently and effectively.

**Version:** IT4IT 3.0
**Source:** The Open Group (ArchiMate Model)
**Parsed:** 2026-02-07

---

## IT4IT Value Streams

The IT4IT architecture is organized around four primary value streams:

### 1. Strategy to Portfolio (S2P)
**Purpose:** Transform business strategy into an IT portfolio of digital products and services.

Key Capabilities:
- **Strategy Management** - Create and establish business strategies to increase customer value and lead organizational direction
- **Product Portfolio Management** - Manage the portfolio of services in plan, transition, production, and retirement
- **Policy Management** - Define and maintain policies, principles, rules, and standards
- **Financial Management** - Manage IT financial accounts, billing, and payments

### 2. Requirement to Deploy (R2D)
**Purpose:** Transform requirements into deployed digital products and services.

Key Capabilities:
- **Product Backlog Management** - Plan, resource, and execute sequenced activities to achieve defined deliverables
- **Release Management** - Plan, schedule, and control the movement of release configurations to environments
- **Service Catalog Management** - Publish and maintain information about all live IT services

### 3. Request to Fulfill (R2F)
**Purpose:** Fulfill service requests from consumers.

Key Capabilities:
- **Product Sales Management** - Generate, accept, approve, and manage customer orders
- **Customer Relationship Management** - Maintain relationships with service consumers

### 4. Detect to Correct (D2C)
**Purpose:** Detect and correct issues in the operational environment.

Key Capabilities:
- **Event Management** - Manage events throughout their lifecycle
- **Incident Management** - Restore normal service operation as quickly as possible
- **Problem Management** - Identify and remove the root cause of incidents

---

## Value Stream Stages

### Strategy to Portfolio Value Stages

| Stage | Purpose |
|-------|---------|
| **Define Backlog Mandates** | Determine if there are mandates that will impact the Product Portfolio |
| **Propose Investments** | Prioritize opportunities and Scope Agreements based on business value |
| **Refine Product Backlog** | Translate Scope Agreements into smaller assignable work items |

### Requirement to Deploy Value Stages

| Stage | Purpose |
|-------|---------|
| **Plan Product Release** | Plan all development and testing activities for creating the Product Release |
| **Design & Develop** | Analyze requirements, create design artifacts, develop changes and test cases |
| **Plan & Approve Deployment** | Create deployment plan and sign off with stakeholders |
| **Publish Service Offer** | Activate or release the Service Offer for ordering |

### Request to Fulfill Value Stages

| Stage | Purpose |
|-------|---------|
| **Select an Offer** | Help customer select Digital Product Service Offers suited to their needs |
| **Agree to Service Offer** | Get agreement from customer to terms and conditions |
| **Provision & Configure** | Provision and configure the requested services |

### Detect to Correct Value Stages

| Stage | Purpose |
|-------|---------|
| **Diagnose Issue** | Prepare best course of action to retain or restore normal operations |
| **Resolve Issue** | Execute remediation activities to resolve the issue |
| **Report & Improve** | Document lessons learned and implement improvements |

---

## IT4IT Data Objects

### Core Data Objects

#### Digital Product Backbone

| Data Object | Purpose |
|-------------|---------|
| **Strategic Objective** | Defines specific actionable goals and measurable outcomes for stakeholders |
| **Portfolio Backlog Item** | Discrete statement of work with acceptance criteria and funding requirements |
| **Value Stream** | End-to-end view of how value is achieved for a given stakeholder |
| **Architecture Roadmap Item** | Lists individual work packages in a timeline to realize Target Architecture |

#### Service & Product Objects

| Data Object | Purpose |
|-------------|---------|
| **Service Offer** | Describes available IT services for consumption |
| **Service Contract** | Defines terms and conditions between provider and consumer |
| **Digital Product** | Represents a deployable unit of IT capability |
| **Actual Product Instance** | Represents the realized deployment of a Desired Product Instance |

#### Development & Release Objects

| Data Object | Purpose |
|-------------|---------|
| **Build Package** | Collection of build artifacts packaged into a deployable unit |
| **Test Plan** | Dynamic plan defining test scope, coverage, and test cases |
| **Release Package** | Collection of changes approved for release |
| **Fulfillment Book** | Runbook for fulfillment of individual resources |

#### Operations Objects

| Data Object | Purpose |
|-------------|---------|
| **Identity** | Identifies, authenticates, and authorizes individuals and machines |
| **Log** | Captures information related to CIs for performance, health, and usage |
| **Event** | Represents a change in state detected by monitoring |
| **Incident** | Unplanned interruption or reduction in quality of an IT service |

---

## IT4IT Capabilities (Full List)

### Strategy & Planning
1. **Strategy Management** - Create business strategies and plans to increase customer value
2. **Policy Management** - Define and maintain policies, principles, rules, and standards
3. **Financial Management** - Manage IT financial accounts, billing, and payments
4. **Product Portfolio Management** - Manage portfolio of services in plan, transition, production, retirement

### Product Development
5. **Product Backlog Management** - Plan, resource, and execute activities to achieve deliverables
6. **Release Management** - Plan and control movement of release configurations to environments
7. **Service Catalog Management** - Publish and maintain information about live IT services
8. **Test Management** - Plan, manage, and execute testing activities

### Service Delivery
9. **Product Sales Management** - Generate, accept, approve, and manage customer orders
10. **Customer Relationship Management** - Maintain relationships with service consumers
11. **Fulfillment Management** - Orchestrate service fulfillment processes
12. **Subscription Management** - Manage service subscriptions and entitlements

### Operations
13. **Event Management** - Manage events throughout their lifecycle
14. **Incident Management** - Restore normal service operation quickly
15. **Problem Management** - Identify and remove root cause of incidents
16. **Change Management** - Control changes to minimize disruption
17. **Configuration Management** - Maintain information about CIs and relationships

### Supporting Capabilities
18. **Knowledge Management** - Capture, organize, and share knowledge
19. **Service Level Management** - Define, negotiate, and monitor service levels
20. **Capacity Management** - Ensure IT capacity meets current and future needs
21. **Availability Management** - Ensure services are available when needed

---

## IT4IT Requirements (Functional Components)

The IT4IT architecture defines functional components with specific requirements:

### Service Portfolio Functional Component
- Shall compare similar services or applications to identify rationalization opportunities
- Shall ensure traceability through the Requirement functional component
- Shall maintain authoritative source for the list of services IT delivers

### Incident Functional Component
- Can provide business measurements of Incident data if a Service Dependency Map is available
- Shall capture and track incident records throughout their lifecycle
- Shall support incident categorization and prioritization

### Project Functional Component
- May send charge acceptance to the Chargeback/Showback functional component
- Shall track project progress, milestones, and deliverables
- Shall manage project resources and dependencies

### Service Design Functional Component
- Shall ensure traceability through the Requirement functional component
- Shall create and maintain service design packages
- Shall support service blueprint creation

---

## IT4IT Stakeholders

| Stakeholder | Role |
|-------------|------|
| **Business Stakeholder** | Represents business interests and requirements |
| **Product Portfolio Manager** | Manages the product portfolio and prioritization |
| **Catalog Manager** | Maintains the service catalog |
| **Support Specialist** | Provides support for IT services |
| **Release Manager** | Manages release planning and execution |
| **Service Owner** | Accountable for delivery of a specific IT service |

---

## IT4IT Integration with BitX Platform

### Mapping to BitX Modules

| IT4IT Value Stream | BitX Module | Implementation |
|--------------------|-------------|----------------|
| Strategy to Portfolio | Strategic Planning | Product backlog, roadmap management |
| Requirement to Deploy | DevOps Pipeline | CI/CD, release management |
| Request to Fulfill | Service Portal | Self-service catalog, fulfillment |
| Detect to Correct | Operations Center | Monitoring, incident management |

### BitX Data Model Alignment

| IT4IT Data Object | BitX Entity | Graph Relationships |
|-------------------|-------------|---------------------|
| Strategic Objective | Goal | CONTRIBUTES_TO, MEASURED_BY |
| Portfolio Backlog Item | Backlog Item | BELONGS_TO, DEPENDS_ON |
| Service Offer | Service | PROVIDES, CONSUMES |
| Actual Product Instance | Deployment | DEPLOYED_TO, RUNS_ON |
| Identity | User/Machine | HAS_ROLE, BELONGS_TO |
| Incident | Incident | AFFECTS, CAUSED_BY |

### BitX Workflow Integration

IT4IT value streams map to BitX Flowable workflows:

1. **S2P Workflow** - Strategic planning and portfolio management
2. **R2D Workflow** - Development and deployment pipeline
3. **R2F Workflow** - Service request and fulfillment
4. **D2C Workflow** - Incident and problem management

---

## IT4IT Glossary

| Term | Definition |
|------|------------|
| **Actual Product Instance** | The realized deployment of a specific Desired Product Instance |
| **Build Package** | Collection of build artifacts packaged into a deployable unit |
| **Digital Product** | An IT product that can be deployed and consumed as a service |
| **Functional Component** | A building block of IT4IT that provides specific capabilities |
| **Service Contract** | Agreement between provider and consumer defining terms of service |
| **Service Offer** | A published description of an available IT service |
| **Value Stream** | End-to-end collection of value-adding activities creating results |
| **Value Stage** | A specific step within a value stream |

---

## References

- The Open Group IT4IT Reference Architecture, Version 3.0
- ArchiMate 3.1 Specification
- IT4IT Normative Model (ArchiMate Exchange Format)
