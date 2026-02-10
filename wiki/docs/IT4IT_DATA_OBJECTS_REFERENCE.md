# IT4IT Reference Architecture 3.0 - Complete Data Objects Reference

This document contains all **46 official IT4IT Data Objects** with their attributes and relationships.

---

## Table of Contents

1. [S2P - Evaluate/Explore Value Stream (10 Objects)](#s2p---evaluateexplore-value-stream)
2. [R2D - Integrate Value Stream (11 Objects)](#r2d---integrate-value-stream)
3. [R2F - Release/Consume Value Stream (13 Objects)](#r2f---releaseconsume-value-stream)
4. [D2C - Operate Value Stream (8 Objects)](#d2c---operate-value-stream)
5. [Cross-Cutting Objects (4 Objects)](#cross-cutting-objects)
6. [Relationship Diagram](#relationship-diagram)

---

## S2P - Evaluate/Explore Value Stream

### 1. Strategic Theme

**Purpose:** A statement of direction and priorities that summarize Strategic Objectives to provide business context for portfolio decision-making.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Descriptive name of the Strategic Theme |
| description | String | Description/details of the Strategic Theme |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Strategic Theme → Strategic Objective | n:m | A Strategic Theme may contribute to many strategic initiatives |

---

### 2. Strategic Objective

**Purpose:** Defines specific actionable goals and measurable outcomes for identified stakeholders.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Descriptive name of the Strategic Objective |
| description | String | Description/details of the Strategic Objective |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Strategic Objective → Strategic Theme | n:m | Defines details of Strategic Themes |
| Strategic Objective → Portfolio Backlog Item | n:m | Portfolio Backlog Items deliver on objectives |
| Strategic Objective → Architecture Roadmap Item | n:m | Defines what activities deliver an objective |

---

### 3. Policy

**Purpose:** Defines and maintains governance policies and standards for the digital organization.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier of the Policy |
| name | String | Name of the Policy |
| description | String | Description/details of the Policy |
| applicableGeography | String | Geographies where the Policy applies |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Policy → Digital Product | n:m | Policies applicable to products |
| Policy → Architecture Roadmap Item | n:m | Policies applicable to roadmap items |
| Policy → Portfolio Backlog Item | n:m | Portfolio items sourced from or referencing policies |
| Policy → Requirement | n:m | Requirements sourced from policies |

---

### 4. Portfolio Backlog Item

**Purpose:** A discrete and specific statement of work with acceptance criteria, funding requirements, and detailed work definitions.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Descriptive title |
| description | String | Short description of the work |
| prioritization | Integer | Current priority on the Portfolio Backlog |
| acceptanceCriteria | String | Criteria for completion |
| relatedProducts | List<String> | Products impacted by this work |
| demandProfile | String | Resource consumption details |
| costEstimation | Decimal | Estimated cost |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Portfolio Backlog Item → Strategic Objective | n:m | Satisfies strategic objectives |
| Portfolio Backlog Item → Architecture Roadmap Item | n:1 | Aligns to authoritative roadmap |
| Portfolio Backlog Item → Policy | n:m | References policies for compliance |
| Portfolio Backlog Item → Scope Agreement | 1:1 | Has one corresponding Scope Agreement |
| Portfolio Backlog Item → Digital Product | n:m | Impacts Digital Products |
| Portfolio Backlog Item → Product Backlog Item | 1:n | Contains Product Backlog Items |
| Requirement → Portfolio Backlog Item | n:m | Requirements associated with items |

---

### 5. Architecture Roadmap Item

**Purpose:** Work packages in a timeline that will realize the Target Architecture.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name of the Architecture Roadmap Item |
| status | String | Lifecycle status |
| targetDate | Date | Planned date of realized architecture |
| roadmaps | List<String> | Name of roadmap(s) containing this item |
| description | String | Description |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Architecture Roadmap Item → Product Backlog Item | n:m | Program increments implementing the roadmap |
| Architecture Roadmap Item → Value Stream | n:m | Value streams created/improved |
| Architecture Roadmap Item → Architecture Blueprint | n:m | Blueprints supported by the work |
| Architecture Roadmap Item → Strategic Objective | n:m | Strategic rationale |
| Architecture Roadmap Item → Policy | n:m | Applicable policies |

---

### 6. Architecture Blueprint

**Purpose:** Enterprise Architecture detailing building blocks and their relationships.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Purpose description |
| version | String | Version |
| artifactList | List<String> | List of architectural artifacts (Business, Data, Application, Technology) |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Architecture Roadmap Item → Architecture Blueprint | n:m | Roadmap items described by blueprints |
| Architecture Blueprint → Digital Product | n:m | Traceability to Digital Products |

---

### 7. Scope Agreement

**Purpose:** Proposal to implement Portfolio Backlog Items and Budget Items with agreed work, budget, and timeline.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| description | String | Details of the Scope Agreement |
| businessEntity | String | Business or geographic unit |
| anticipatedBusinessValue | Decimal | Projected business value (optional) |
| proposedBudget | Decimal | Requested budget (build + run) |
| approvedBudget | Decimal | Approved budget (build + run) |
| status | String | Status (created, proposed, approved, rejected, deferred) |
| context | String | Portfolio level or product level |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Scope Agreement → Portfolio Backlog Item | n:m | Associated demand items |
| Scope Agreement → Budget Item | n:1 | Tracks budget allocation |
| Scope Agreement → Product Backlog Item | 1:n | Tracks Digital Products |

---

### 8. Budget Item

**Purpose:** An approved investment pertaining to one or more Digital Products.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| financialPeriod | String | Financial period |
| investmentType | String | Nature (run, development, overhead) |
| approvedBudget | Decimal | Approved budget |
| spend | Decimal | Actual spend |
| forecast | Decimal | Estimated spend at period end |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Budget Item → Digital Product | n:1 | Holds budget for a Digital Product |
| Budget Item → Scope Agreement | 1:n | Tracks allocation to Scope Agreements |

---

### 9. Value Stream

**Purpose:** End-to-end view of how value is achieved for a given stakeholder.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name of the Value Stream |
| description | String | Description |
| stakeholder | String | Stakeholder who triggers and gets value |
| relatedValueStreamIds | List<String> | Related Value Streams |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Value Stream → Architecture Roadmap Item | n:m | Roadmap items creating/improving the stream |
| Value Stream → Digital Product | n:m | Products contributing to the value stream |

---

### 10. Digital Product

**Purpose:** Entity representing the Digital Product throughout its entire lifecycle across all value streams.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique product identifier |
| name | String | Descriptive, common name |
| description | String | Short description |
| productManager | String | Name of the Digital Product Manager |
| investmentStatus | String | Status (invest, divest, sustain, retired) |
| portfolio | String | Portfolio to which it belongs |
| businessCriticality | String | Importance for business |
| securityRisk | String | Business risk if compromised |
| budget | Decimal | Approved budget |
| totalCostOfOwnership | Decimal | Total cost including all charges |
| profitLoss | Decimal | Calculated chargeback against TCO |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Digital Product → Policy | n:m | Applicable policies |
| Digital Product → Value Stream | n:m | Supported value streams |
| Digital Product → Portfolio Backlog Item | 1:n | Related portfolio items |
| Digital Product → Architecture Blueprint | n:m | Related blueprints |
| Digital Product → Scope Agreement | n:m | Associated scope agreements |
| Digital Product → Product Design | 1:n | Associated designs |
| Digital Product → Digital Product | n:m | Dependencies on other products |

---

## R2D - Integrate Value Stream

### 11. Requirement

**Purpose:** Records functionality or non-functional conditions to meet for a product.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Short description/title |
| description | String | Detailed description |
| purpose | String | Purpose of the Requirement |
| type | String | Category (functional, security, compliance, etc.) |
| status | String | Status |
| reference | String | Reference to authoritative sources |
| priority | String | Priority |
| owner | String | Person or team owning the requirement |
| version | String | Version |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Product Backlog Item → Requirement | n:m | Tracks how requirement is fulfilled |
| Requirement → Product Design | n:m | Defines behavior of design |
| Requirement → Requirement | n:m | Hierarchical/recursive mapping |
| Requirement → Test Case | 1:n | Traced to test cases |
| Policy → Requirement | n:m | Sourced from policies |
| Requirement → Portfolio Backlog Item | n:m | Associated portfolio items |
| Requirement → Defect | n:m | Associated defects |

---

### 12. Product Design

**Purpose:** Collection of design artifacts for a Digital Product and specific Product Release.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Purpose description |
| version | String | Version |
| artifacts | List<String> | UML diagrams, data models, UX designs, etc. |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Digital Product → Product Design | 1:n | Designs for the product |
| Product Design → Requirement | n:m | Requirements defining behavior |
| Product Design → Product Backlog Item | 1:n | Items changing/realizing design |
| Product Design → Product Release | 1:n | Releases based on design |

---

### 13. Product Backlog Item

**Purpose:** Work item associated with a Digital Product that will be associated with a Product Release.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| title | String | Short description |
| type | String | Type (epic, feature, story) |
| description | String | Detailed description |
| status | String | Status |
| parentId | String | Parent item ID (decomposition) |
| budget | Decimal | Budget |
| actualSpend | Decimal | Actual spend |
| startDate | Date | Start date |
| endDate | Date | Completion date |
| size | Integer | Size (story points) |
| definitionOfDone | String | Criteria for "done" |
| priority | String | Priority |
| value | Integer | Business value score |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Product Backlog Item → Digital Product | n:1 | Belongs to one product |
| Portfolio Backlog Item → Product Backlog Item | 1:n | Decomposed from portfolio |
| Product Backlog Item → Product Backlog Item | 1:n | Parent-child hierarchy |
| Product Backlog Item → Product Release | n:1 | Associated with release |
| Product Backlog Item → Product Design | n:1 | Modifies/realizes design |
| Product Backlog Item → Source | n:m | Linked source code |
| Product Backlog Item → Defect | n:m | Related defects |
| Product Backlog Item → Requirement | n:m | Associated requirements |
| Product Backlog Item → Test Case | n:m | Defined test cases |

---

### 14. Source

**Purpose:** Source code and configuration settings under version control.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| version | String | Version |
| repository | String | Link to repository |
| owner | String | Organizational owner |
| dateTime | DateTime | Last update timestamp |
| personIds | List<String> | Contributors |
| tags | List<String> | Associated tags |
| comments | String | Update comments |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Source → Pipeline | n:m | Triggers pipelines |
| Source → Product Backlog Item | n:m | References backlog items |
| Source → Build Package | n:m | Built into packages |
| Source → Test Case | n:m | Related test cases |
| Source → Defect | n:m | Related defects |
| Source → Digital Product | n:1 | Owned by product |

---

### 15. Pipeline

**Purpose:** Defines and controls execution of build, deployment, and testing activities.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| version | String | Version |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Pipeline → Source | n:m | Linked to repositories |
| Pipeline → Test Plan | n:m | Triggers test plans |
| Pipeline → Build Package | 1:n | Creates build packages |
| Pipeline → Product Release Blueprint | 1:n | Creates release blueprints |
| Pipeline → Change | 1:n | Raises changes |

---

### 16. Build Package

**Purpose:** Collection of build artifacts packaged into a deployable unit.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Short description |
| type | String | Type (e.g., container image) |
| status | String | Lifecycle status |
| complianceStatus | String | Compliance status |
| version | String | Version |
| tagsAndMetadata | Map | Tags and properties |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Source → Build Package | n:m | Built from source |
| Build Package → Test Plan | n:m | Related test plans |
| Build Package → Product Release Blueprint | n:m | Assembled into blueprints |
| Build Package → Pipeline | n:1 | Created by pipeline |
| Build Package → Build Package | n:m | Dependencies |

---

### 17. Test Plan

**Purpose:** Dynamic plan defining test scope, coverage, and associated Test Cases.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Summary |
| status | String | Lifecycle status |
| version | String | Version |
| testRuns | List | Overview of executions |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Test Case → Test Plan | n:m | Test cases in plan |
| Product Release → Test Plan | n:m | Associated releases |
| Test Plan → Pipeline | n:1 | Initiated by pipeline |
| Test Plan → Test Plan | n:m | Linked test plans |
| Test Plan → Build Package | n:m | Scans build packages |

---

### 18. Test Case

**Purpose:** Defines how to validate a particular aspect of a Product Release.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Summary |
| status | String | Lifecycle status |
| result | String | Last execution outcome |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Test Case → Requirement | n:m | Covered requirements |
| Test Case → Product Backlog Item | n:m | Associated backlog items |
| Test Case → Test Plan | n:m | Related test plans |
| Test Case → Build Package | n:m | Validates packages |
| Test Case → Defect | 1:n | Reported defects |
| Test Case → Source | 1:n | Associated source code |
| Test Case → Test Case | 1:n | Related test cases |

---

### 19. Defect

**Purpose:** Records an issue with the Product Release that should be remediated.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| title | String | Short description |
| description | String | Description |
| status | String | Status |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Defect → Test Case | n:1 | Detected by test case |
| Defect → Product Release | n:m | Associated releases |
| Problem → Defect | 1:n | Source for defects |
| Defect → Product Backlog Item | 1:n | Added to backlog |
| Defect → Requirement | n:m | Associated requirements |

---

### 20. Product Release

**Purpose:** Candidate or actual release of the Digital Product.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Description |
| status | String | Lifecycle status |
| version | String | Version |
| tags | List<String> | Categorization tags |
| deploymentModel | String | Deployable components representation |
| actualSpend | Decimal | Actual development spend |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Product Design → Product Release | 1:n | Design leads to releases |
| Product Backlog Item → Product Release | n:1 | Work for release |
| Product Release → Product Release Blueprint | n:1 | Has one blueprint |
| Product Release → Defect | n:m | Associated defects |
| Product Release → Desired Product Instance | 1:n | Translated to instances |
| Product Release → Product Release | n:m | Dependencies |

---

### 21. Product Release Blueprint

**Purpose:** Definition and specification of release with components, dependencies, and configurations.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Meaningful name |
| description | String | Description |
| version | String | Version |
| deploymentModel | String | Parameters and configuration options |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Product Release Blueprint → Pipeline | n:1 | Created by pipeline |
| Product Release → Product Release Blueprint | 1:n | One blueprint per release |
| Product Release Blueprint → Build Package | n:m | Deployed build packages |
| Service Offer → Product Release Blueprint | n:m | Based on blueprints |

---

## R2F - Release/Consume Value Stream

### 22. Service Offer Catalog

**Purpose:** Collection of Service Offers grouped for certain consumers or consumer groups.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Catalog name for consumers |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Service Offer Catalog → Service Offer | n:m | Collection of offers |

---

### 23. Service Offer

**Purpose:** Defines how a Service Offer template will be instantiated with terms and conditions.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| catalogId | String | Catalog containing this offer |
| name | String | Description for consumers |
| startDate | DateTime | When offer may be consumed |
| expiryDate | DateTime | When offer expires |
| status | String | Status (draft, published, retired) |
| price | Decimal | Pricing information |
| requiredValue | Map | Mandatory options/variables |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Service Offer → Product Release Blueprint | n:1 | Based on blueprint |
| Service Offer → Order | 1:n | Manages orders |
| Service Offer → Subscription | n:m | Contract terms from subscription |
| Service Offer → Entitlement | 1:n | Consumer entitlements |
| Service Offer → Interaction | n:1 | Available through portal |
| Service Offer → Service Offer | n:m | Composite offers |

---

### 24. Subscription

**Purpose:** Rights to access a service that has been provided to a consumer.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| status | String | Status (WIP, RFI, completed, closed) |
| startDate | Date | Creation date |
| expiryDate | Date | End date |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Subscription → Service Offer | n:1 | Traceability to service contract |
| Subscription → Chargeback Contract | 1:n | Chargeback calculations |
| Subscription → Desired Product Instance | n:1 | Traceability to instances |
| Subscription → Identity | n:1 | Owner identity |
| Subscription → Service Contract | 1:1 | Instantiated service contract |

---

### 25. Order

**Purpose:** Formal request for creation, modification, or deletion of service consumption.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| status | String | Fulfillment status |
| date | DateTime | Order received date |
| latestFulfillDate | DateTime | Maximum fulfillment date |
| actualFulfillDate | DateTime | Actual fulfillment date |
| requiredValue | Map | Values/options for fulfillment |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Order → Interaction | 1:1 | Result of interaction |
| Order → Identity | n:1 | Validates and approves |
| Order → Subscription | n:m | Traceability to subscription |
| Order → Service Offer | n:1 | Service offer details |
| Order → Change | 1:n | Tracked through change management |

---

### 26. Entitlement

**Purpose:** Attributes granting or denying access to Service Offers and resources.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| type | String | View-only or orderable |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Entitlement → Service Offer | n:1 | Attached entitlement policy |
| Entitlement → Identity | n:m | Identities with entitlement |

---

### 27. Chargeback Contract

**Purpose:** Financial obligations between service consumer and provider(s).

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| status | String | Status (active, inactive) |
| rule | String | Pricing rule/formula |
| frequency | String | Charging frequency (daily, weekly, monthly, quarterly) |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Chargeback Contract → Subscription | n:1 | Traceability to service |
| Chargeback Contract → Chargeback Record | 1:n | Generated billing records |

---

### 28. Chargeback Record

**Purpose:** Actual charge or showback amount based on usage in a time period.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| status | String | Status (initiated, recorded) |
| fromDate | Date | Start date |
| toDate | Date | End date |
| amount | Decimal | Amount charged |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Chargeback Record → Chargeback Contract | 1:n | Related contract |
| Chargeback Record → Usage Record | 1:n | Calculated from usage |

---

### 29. Usage Record

**Purpose:** Measurement of consumption of a service or service component.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| usageDateFrom | Date | Capture start date |
| usageDateTo | Date | Capture end date |
| units | Decimal | Consumption units |
| unitType | String | Type of units (CPU seconds, disk space, etc.) |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Usage Record → Chargeback Contract | n:1 | Associated contract |
| Usage Record → Resource | n:1 | Dedicated resource consumption |

---

### 30. Desired Product Instance

**Purpose:** Specifies product deployment to meet Order or Change requirements.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| type | String | Type |
| configurationItems | Map | Configuration as interconnected CIs |
| createTime | DateTime | Creation time |
| lastModifiedTime | DateTime | Last modified time |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Desired Product Instance → Subscription | 1:n | Traceability to subscription |
| Desired Product Instance → Product Release | n:1 | Service information for fulfillment |
| Desired Product Instance → Actual Product Instance | 1:1 | Traceability to actual |
| Desired Product Instance → Fulfillment Book | m:n | Fulfillment plans |
| Desired Product Instance → Resource | 1:n | Requested resources |
| Desired Product Instance → Change | 1:n | Orchestration details |
| Desired Product Instance → Desired Product Instance | n:m | Service dependencies |

---

### 31. Actual Product Instance

**Purpose:** Realized deployment of a specific Desired Product Instance.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| type | String | Type (infrastructure, customer-facing, enabling, front office) |
| configurationItems | Map | Configuration as interconnected CIs |
| createTime | DateTime | Creation time |
| lastModifiedTime | DateTime | Last modified time |
| owner | String | Owner actor |
| location | String | Location (country to building/room) |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Desired Product Instance → Actual Product Instance | 1:1 | Traceable to planned config |
| Problem → Actual Product Instance | n:m | Affected instances |
| Runbook → Actual Product Instance | n:m | Associated runbooks |
| Incident → Actual Product Instance | n:m | Associated incidents |
| Actual Product Instance → Event | n:m | Associated events |
| Actual Product Instance → Service Contract | 1:n | Measurement contracts |
| Service Monitor → Actual Product Instance | 1:n | Being monitored |
| Actual Product Instance → Actual Product Instance | n:m | Service dependencies |

---

### 32. Fulfillment Book

**Purpose:** Runbook for fulfillment of individual Resources (automated or manual).

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| category | String | Associates with Desired Product Instance |
| description | String | Description |
| executionTime | DateTime | Creation date/time |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Desired Product Instance → Fulfillment Book | m:n | Fulfillment plans |

---

### 33. Resource

**Purpose:** Asset or entity that is limited and can be allocated to a Digital Product.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| type | String | Resource pool type |
| status | String | Availability status |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Resource → Desired Product Instance | n:1 | Allocated to instance |
| Resource → Usage Record | 1:n | Usage details for cost |

---

### 34. Interaction

**Purpose:** Manages Consumption Experience representing a request for assistance.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| description | String | Consumer needs description |
| status | String | Current stage |
| openedFor | String | Consumer who initiated |
| assignedTo | String | Fulfiller (live/virtual agent) |
| opened | DateTime | Start time |
| updated | DateTime | Last update time |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Interaction → Identity | n:1 | Consumer profile |
| Interaction → Order | n:1 | Initiates order |
| Interaction → Incident | 1:n | Submit incidents |
| Interaction → Knowledge Item | 1:n | Search for information |

---

## D2C - Operate Value Stream

### 35. Service Monitor

**Purpose:** Monitoring policies for CIs and Actual Product Instances.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| description | String | Description |
| type | String | Type (system, application, network, security) |
| measurementDefinitions | Map | Measurement definitions |
| lastRunTime | DateTime | Last run time |
| lastRunStatus | String | Success status |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Service Monitor → Log | 1:n | Created log entries |
| Service Monitor → Event | 1:n | Created/updated events |
| Service Monitor → Actual Product Instance | 1:n | Monitored instances |

---

### 36. Log

**Purpose:** Captures information about CI performance, health, and usage.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| timestamp | DateTime | Log event time |
| data | String | Collected log text |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Log → Event | n:m | Forwarded as service events |
| Log → Service Monitor | n:1 | Associated monitor |

---

### 37. Event

**Purpose:** Alert/notification signifying change of state of monitored CI.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| category | String | Category (info, warning, error) |
| type | String | Causal or symptom type |
| status | String | Lifecycle status |
| statusTime | DateTime | Status timestamp |
| severity | String | Severity |
| thresholdDefinitions | Map | Threshold definitions |
| assignedTo | String | Handler |
| isCorrelated | Boolean | Correlated to other events |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Event → Incident | n:m | Connected incidents |
| Event → Change | 1:n | Available for change processing |
| Event → Actual Product Instance | n:m | Associated instances |
| Event → Log | n:m | Originated from logs |
| Event → Service Monitor | n:1 | Created by monitor |
| Event → Event | n:m | Correlated events |

---

### 38. Incident

**Purpose:** Hosts and manages Incident data and lifecycle.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| title | String | Title |
| category | String | Assignment/prioritization aid |
| subcategory | String | Second level categorization |
| status | String | Lifecycle stage |
| statusTime | DateTime | Status timestamp |
| outageStartTime | DateTime | Downtime start |
| outageEndTime | DateTime | Downtime end |
| severity | String | Severity |
| priority | String | Priority |
| description | String | Description |
| assignedTo | String | Handler |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Interaction → Incident | 1:n | Consumer-submitted incidents |
| Incident → Problem | n:m | Converted to problems |
| Incident → Knowledge Item | n:m | Resolution knowledge |
| Incident → Runbook | n:m | Resolution runbooks |
| Incident → Change | 1:n | Emergency changes |
| Incident → Actual Product Instance | n:m | Associated instances |
| Incident → Service Contract | n:m | Applicable service levels |
| Event → Incident | n:m | Connected events |
| Incident → Incident | n:m | Related incidents |

---

### 39. Problem

**Purpose:** Defines and manages Problem lifecycle for root cause analysis.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| title | String | Title |
| category | String | Assignment/prioritization aid |
| subcategory | String | Second level categorization |
| description | String | Description |
| status | String | Lifecycle stage |
| statusTime | DateTime | Status timestamp |
| assignedTo | String | Handler |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Problem → Change | 1:n | Resolution requires change |
| Problem → Portfolio Backlog Item | 1:1 | Future enhancement |
| Problem → Defect | 1:n | Emergency fixes |
| Problem → Knowledge Item | n:m | Known errors |
| Problem → Actual Product Instance | n:m | Affected instances |
| Incident → Problem | n:m | Converted incidents |

---

### 40. Change

**Purpose:** Details of proposed Change to one or more CIs.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| title | String | Title |
| description | String | Description |
| category | String | Type (emergency, standard, normal) |
| approvalStatus | String | Approval status |
| risk | String | Probability of harm/loss |
| plannedStartTime | DateTime | Planned start |
| plannedEndTime | DateTime | Planned end |
| assignedTo | String | Implementer |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Change → Order | 1:n | Change request from order |
| Change → Desired Product Instance | 1:n | Desired system info |
| Change → Pipeline | n:1 | Pipeline supplies info |
| Change → Change | n:m | Dependencies/decomposition |
| Incident → Change | n:1 | Incidents caused by change |
| Change → Incident | 1:n | Emergency changes for incidents |
| Problem → Change | 1:n | Fix for problem |

---

### 41. Runbook

**Purpose:** Routine compilation of procedures and operations (manual or automated).

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| description | String | Description |
| category | String | Assignment/prioritization aid |
| executionTime | DateTime | Last execution time |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Actual Product Instance → Runbook | n:m | Associated runbooks |
| Event → Runbook | n:m | Event resolution |
| Incident → Runbook | n:m | Incident resolution |

---

### 42. Knowledge Item

**Purpose:** Structured searchable content for operators and consumers.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| title | String | Title |
| status | String | Status (draft, revise, published, review, archived) |
| authorId | String | Author identifier |
| publishDate | Date | Publication date |
| expiryDate | Date | Expiry date |
| body | String | Content (text, video, etc.) |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Knowledge Item → Problem | n:m | Links to problems |
| Knowledge Item → Interaction | n:m | Self-service searches |
| Knowledge Item → Incident | n:m | Incident resolution |
| Knowledge Item → Knowledge Item | n:m | Related knowledge |

---

## Cross-Cutting Objects

### 43. Identity

**Purpose:** Identifies, authenticates, and authorizes individuals (users and machines).

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| discriminator | String | Type (user, agent, group, role) |
| location | String | Location (if person) |
| creationDate | Date | Creation date |
| expiryDate | Date | Expiry date |
| organizationId | String | Organization |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Identity → Interaction | n:1 | Validates consumer access |
| Identity → Order | 1:n | Validates order access |
| Identity → Entitlement | 1:n | Consumer entitlements |
| Subscription → Identity | n:1 | Subscription owner |

---

### 44. Service Contract

**Purpose:** Service characteristics supporting measurement tracking, governance, and audit.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| type | String | Type (SLA, OLA, UC) |
| provider | String | Provider |
| consumer | String | Consumer |
| startDate | DateTime | Start date |
| endDate | DateTime | End date |
| supportCalendar | String | Support hours |
| adherenceCalculationPeriodicity | String | Measurement period |
| maintenanceWindow | String | Maintenance timeframes |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Incident → Service Contract | n:m | Applicable service levels |
| Actual Product Instance → Service Contract | 1:n | Component traceability |
| Service Contract → KPI | n:m | Associated measurements |
| Subscription → Service Contract | 1:1 | Instantiated contract |

---

### 45. KPI

**Purpose:** Definition of measured objective, thresholds, and calculation method.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Name |
| timestamp | DateTime | Measurement time |
| metric | String | Data collected for calculation |
| algorithm | String | Calculation algorithm |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| KPI → Service Contract | 1:n | Associates with contracts |

---

### 46. Cost Model

**Purpose:** Defines how a Digital Product accounts for cost of delivered services.

| Attribute | Type | Description |
|-----------|------|-------------|
| id | String | Unique identifier |
| name | String | Descriptive name |
| description | String | Purpose and construction principles |
| status | String | Status (in use, deprecated, experimental) |
| version | String | Version |
| calculation | String | Cost calculation formula |
| resourceType | String | Resource type (hardware, software, HR, IaaS, PaaS, SaaS) |
| resourceId | String | Resource identifier |
| resourceUnitOfWork | String | Granular cost element (hours, GB, CPUs) |
| costPerUnitOfWork | Decimal | Monetary amount per unit |
| timePeriod | String | Time span for calculation |

**Relationships:**
| Relationship | Cardinality | Description |
|-------------|-------------|-------------|
| Cost Model → Chargeback Record | 1:n | Informs cost per unit |
| Cost Model → Resource | 1:n | Structured by resource types |

---

## Relationship Diagram

```
┌─────────────────────────────────────────────────────────────────────────────────────────┐
│                                    S2P VALUE STREAM                                      │
├─────────────────────────────────────────────────────────────────────────────────────────┤
│  Strategic Theme ←──n:m──→ Strategic Objective ←──n:m──→ Portfolio Backlog Item         │
│         │                          │                              │                      │
│         │                          │n:m                           │1:1                   │
│         │                          ▼                              ▼                      │
│         │               Architecture Roadmap Item ←────→ Scope Agreement                 │
│         │                          │                              │                      │
│         │                          │n:m                           │n:1                   │
│         │                          ▼                              ▼                      │
│         │               Architecture Blueprint              Budget Item                  │
│         │                          │                              │                      │
│         └──────────────────────────┼──────────────────────────────┘                      │
│                                    │n:m                                                  │
│                                    ▼                                                     │
│  Policy ←──────────────────→ Digital Product ←──────────────→ Value Stream              │
│    │                              │                                                      │
└────┼──────────────────────────────┼──────────────────────────────────────────────────────┘
     │                              │
     │                              │1:n
     │                              ▼
┌────┼──────────────────────────────────────────────────────────────────────────────────────┐
│    │                          R2D VALUE STREAM                                            │
├────┼──────────────────────────────────────────────────────────────────────────────────────┤
│    │n:m                                                                                   │
│    ▼                                                                                      │
│  Requirement ←──n:m──→ Product Design ←──1:n──→ Product Backlog Item                     │
│    │                         │                         │                                  │
│    │1:n                      │1:n                      │n:m                               │
│    ▼                         ▼                         ▼                                  │
│  Test Case ←──────────→ Product Release ←──n:1── Source ←──n:m──→ Pipeline               │
│    │                         │                                        │                   │
│    │1:n                      │n:1                                     │1:n                │
│    ▼                         ▼                                        ▼                   │
│  Defect ←────────────→ Product Release Blueprint ←──n:m──→ Build Package                 │
│                              │                                        │                   │
│                              │                                        │n:m                │
│                              │                                        ▼                   │
│                              │                              Test Plan ←────────────┘      │
└──────────────────────────────┼────────────────────────────────────────────────────────────┘
                               │n:m
                               ▼
┌──────────────────────────────────────────────────────────────────────────────────────────┐
│                               R2F VALUE STREAM                                            │
├──────────────────────────────────────────────────────────────────────────────────────────┤
│  Service Offer Catalog ←──n:m──→ Service Offer ←──n:1──→ Order ←──1:1──→ Interaction     │
│                                      │                      │                │            │
│                                      │n:m                   │n:m             │n:1         │
│                                      ▼                      ▼                ▼            │
│                              Subscription ←──1:1──→ Service Contract ←── Identity        │
│                                      │                                       │            │
│                                      │1:n                                    │1:n         │
│                                      ▼                                       ▼            │
│                           Chargeback Contract ←──1:n──→ Chargeback Record   Entitlement  │
│                                      │                         │                          │
│                                      │                         │1:n                       │
│                                      │                         ▼                          │
│                                      │                   Usage Record ←──n:1── Resource  │
│                                      │                                                    │
│                                      │n:1                                                 │
│                                      ▼                                                    │
│  Fulfillment Book ←──m:n──→ Desired Product Instance ←──1:1──→ Actual Product Instance  │
└──────────────────────────────────────────────────────────────────────────────────────────┘
                                                                       │
                                                                       │n:m
                                                                       ▼
┌──────────────────────────────────────────────────────────────────────────────────────────┐
│                               D2C VALUE STREAM                                            │
├──────────────────────────────────────────────────────────────────────────────────────────┤
│  Service Monitor ←──1:n──→ Log ←──n:m──→ Event                                           │
│        │                                   │                                              │
│        │1:n                                │n:m                                           │
│        ▼                                   ▼                                              │
│  (monitors)                            Incident ←──n:m──→ Problem                        │
│        │                                   │                  │                           │
│        └───────────────────────────────────┼──────────────────┤                           │
│                                            │1:n               │1:n                        │
│                                            ▼                  ▼                           │
│  Runbook ←──n:m──────────────────────→ Change ←──────────→ Defect                        │
│     │                                      │                                              │
│     │n:m                                   │n:1                                           │
│     ▼                                      ▼                                              │
│  Knowledge Item ←──n:m──→ Incident    Pipeline                                           │
└──────────────────────────────────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────────────────────────────────┐
│                              CROSS-CUTTING OBJECTS                                        │
├──────────────────────────────────────────────────────────────────────────────────────────┤
│  Identity ←──→ Interaction, Order, Subscription, Entitlement                             │
│  Service Contract ←──→ Actual Product Instance, Incident, KPI, Subscription              │
│  KPI ←──→ Service Contract                                                               │
│  Cost Model ←──→ Chargeback Record, Resource                                             │
└──────────────────────────────────────────────────────────────────────────────────────────┘
```

---

## Summary Statistics

| Category | Count |
|----------|-------|
| **S2P Objects** | 10 |
| **R2D Objects** | 11 |
| **R2F Objects** | 13 |
| **D2C Objects** | 8 |
| **Cross-Cutting Objects** | 4 |
| **Total Data Objects** | **46** |
| **Total Attributes** | ~180 |
| **Total Relationships** | ~120 |
