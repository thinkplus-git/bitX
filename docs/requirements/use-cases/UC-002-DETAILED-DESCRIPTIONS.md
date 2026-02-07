# Use Case Detailed Descriptions

## Government Enterprise Multi-Tenant Platform

**Document ID:** UC-002
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft

---

## UC-AUTH-001: User Login

### Basic Information
| Attribute | Value |
|-----------|-------|
| **Use Case ID** | UC-AUTH-001 |
| **Use Case Name** | User Login |
| **Primary Actor** | User (Citizen, Business User, Employee) |
| **Priority** | Critical |
| **Source** | FR-AUTH-001, FR-AUTH-002 |

### Description
Allows a user to authenticate and access the platform using their credentials and multi-factor authentication.

### Preconditions
1. User has a registered account
2. User account is active (not suspended/terminated)
3. User has configured MFA method

### Postconditions
1. User session is created
2. JWT access token is issued
3. Login event is logged in audit trail

### Main Flow
| Step | Actor | System |
|------|-------|--------|
| 1 | User navigates to login page | System displays login form with tenant branding |
| 2 | User enters username/email | System validates input format |
| 3 | User enters password | System masks password input |
| 4 | User clicks "Login" | System validates credentials against database |
| 5 | - | System initiates MFA verification (UC-AUTH-002) |
| 6 | User completes MFA | System verifies MFA code |
| 7 | - | System generates JWT tokens (access + refresh) |
| 8 | - | System creates session record |
| 9 | - | System redirects to dashboard |
| 10 | - | System logs successful login event |

### Alternative Flows

**AF1: Invalid Credentials**
| Step | Description |
|------|-------------|
| 4a | System detects invalid username or password |
| 4b | System increments failed attempt counter |
| 4c | System displays generic error "Invalid credentials" |
| 4d | Return to step 2 |

**AF2: Account Locked**
| Step | Description |
|------|-------------|
| 4a | System detects account is locked (5 failed attempts) |
| 4b | System displays "Account locked. Contact administrator." |
| 4c | System logs security event |
| 4d | Use case ends |

**AF3: Password Expired**
| Step | Description |
|------|-------------|
| 4a | System detects password has expired |
| 4b | System redirects to password reset (UC-AUTH-003) |
| 4c | After password reset, return to step 1 |

### Exception Flows

**EF1: System Unavailable**
| Step | Description |
|------|-------------|
| Any | System detects service unavailable |
| - | System displays maintenance message |
| - | Use case ends |

### Business Rules
| ID | Rule |
|----|------|
| BR-AUTH-001 | Password must be validated against stored hash (bcrypt) |
| BR-AUTH-002 | Failed attempts reset after successful login |
| BR-AUTH-003 | Account locks after 5 consecutive failed attempts |
| BR-AUTH-004 | Session timeout is 30 minutes (configurable per tenant) |
| BR-AUTH-005 | JWT access token expires in 15 minutes |
| BR-AUTH-006 | JWT refresh token expires in 24 hours |

### UI Mockup Reference
`/02-design/ui-ux/wireframes/AUTH-001-LOGIN.png`

---

## UC-TNT-001: Onboard New Tenant

### Basic Information
| Attribute | Value |
|-----------|-------|
| **Use Case ID** | UC-TNT-001 |
| **Use Case Name** | Onboard New Tenant |
| **Primary Actor** | Platform Admin |
| **Priority** | Critical |
| **Source** | FR-TNT-001, FR-TNT-002, BR-MT-001 |

### Description
Registers a new government entity (ministry/department) as a tenant on the platform, including schema provisioning and initial configuration.

### Preconditions
1. Platform Admin is authenticated with appropriate permissions
2. Tenant registration request has been approved (external process)
3. Tenant subdomain/domain is available

### Postconditions
1. Tenant record created in platform database
2. Tenant schema provisioned in PostgreSQL
3. Tenant graph space created in JanusGraph
4. Initial admin user created for tenant
5. Default configuration applied
6. Tenant ready for use

### Main Flow
| Step | Actor | System |
|------|-------|--------|
| 1 | Admin navigates to Tenant Management | System displays tenant list |
| 2 | Admin clicks "Onboard New Tenant" | System displays onboarding wizard |
| 3 | Admin enters tenant details (name, code, domain) | System validates uniqueness |
| 4 | Admin configures license tier | System displays tier features |
| 5 | Admin enters initial admin user details | System validates email format |
| 6 | Admin reviews configuration summary | System displays all settings |
| 7 | Admin clicks "Provision Tenant" | System starts provisioning workflow |
| 8 | - | System creates tenant record |
| 9 | - | System provisions PostgreSQL schema |
| 10 | - | System creates JanusGraph tenant space |
| 11 | - | System applies default configurations |
| 12 | - | System creates initial admin user |
| 13 | - | System sends welcome email to admin |
| 14 | - | System displays success message with details |

### Alternative Flows

**AF1: Duplicate Tenant Code**
| Step | Description |
|------|-------------|
| 3a | System detects tenant code already exists |
| 3b | System displays error with suggestion |
| 3c | Return to step 3 |

**AF2: Schema Provisioning Failure**
| Step | Description |
|------|-------------|
| 9a | Schema creation fails |
| 9b | System rolls back tenant record |
| 9c | System logs error details |
| 9d | System displays error to admin |
| 9e | Use case ends with failure |

### Business Rules
| ID | Rule |
|----|------|
| BR-TNT-001 | Tenant code must be unique and alphanumeric (3-20 chars) |
| BR-TNT-002 | Tenant subdomain follows pattern: {code}.gov-platform.ae |
| BR-TNT-003 | Initial admin receives temporary password via email |
| BR-TNT-004 | Schema name follows pattern: tenant_{code} |
| BR-TNT-005 | Tenant starts in "Pending Activation" status |

### Data Requirements
| Field | Type | Required | Validation |
|-------|------|----------|------------|
| Tenant Name | String | Yes | 3-100 characters |
| Tenant Code | String | Yes | 3-20 alphanumeric, unique |
| Domain | String | No | Valid domain format |
| License Tier | Enum | Yes | Basic/Standard/Premium |
| Admin Email | Email | Yes | Valid email, unique |
| Admin Name | String | Yes | 2-100 characters |

---

## UC-SRV-002: Submit Service Request

### Basic Information
| Attribute | Value |
|-----------|-------|
| **Use Case ID** | UC-SRV-002 |
| **Use Case Name** | Submit Service Request |
| **Primary Actor** | Citizen / Business User |
| **Priority** | Critical |
| **Source** | BR-WF-001, FR-WFL-010 |

### Description
Allows a citizen or business user to submit a request for a government service, including filling forms and uploading required documents.

### Preconditions
1. User is authenticated
2. User has selected a service from the catalog
3. Service is available for the user's profile type
4. User has not exceeded submission limits (if any)

### Postconditions
1. Service request record created
2. Request assigned a unique tracking number
3. Workflow instance initiated
4. Documents stored securely
5. Confirmation sent to user
6. Request appears in employee queue

### Main Flow
| Step | Actor | System |
|------|-------|--------|
| 1 | User selects service from catalog | System displays service details and requirements |
| 2 | User clicks "Start Application" | System displays dynamic form based on service type |
| 3 | User fills required fields | System validates input in real-time |
| 4 | User uploads required documents | System validates file type/size, scans for malware |
| 5 | User reviews application summary | System displays all entered data |
| 6 | User agrees to terms and conditions | System records consent with timestamp |
| 7 | User clicks "Submit" | System validates completeness |
| 8 | - | System generates tracking number |
| 9 | - | System creates request record |
| 10 | - | System initiates workflow (UC-WFL-020) |
| 11 | - | System sends confirmation notification |
| 12 | - | System displays success page with tracking number |

### Alternative Flows

**AF1: Save as Draft**
| Step | Description |
|------|-------------|
| 3a | User clicks "Save Draft" |
| 3b | System saves current progress |
| 3c | System displays "Draft saved" message |
| 3d | User can resume later from My Requests |

**AF2: Document Validation Failure**
| Step | Description |
|------|-------------|
| 4a | System detects invalid file type or size |
| 4b | System displays specific error message |
| 4c | Return to step 4 |

**AF3: Payment Required**
| Step | Description |
|------|-------------|
| 7a | Service requires payment |
| 7b | System redirects to payment gateway |
| 7c | User completes payment |
| 7d | System receives payment confirmation |
| 7e | Continue to step 8 |

### Exception Flows

**EF1: Duplicate Request**
| Step | Description |
|------|-------------|
| 7a | System detects similar pending request |
| 7b | System warns user about potential duplicate |
| 7c | User confirms to proceed or cancels |

### Business Rules
| ID | Rule |
|----|------|
| BR-SRV-001 | Tracking number format: {TenantCode}-{Year}-{Sequence} |
| BR-SRV-002 | Draft expires after 30 days |
| BR-SRV-003 | Maximum 5 documents per request (configurable) |
| BR-SRV-004 | Maximum file size 10MB per document |
| BR-SRV-005 | Allowed file types: PDF, JPG, PNG, DOC, DOCX |
| BR-SRV-006 | Request immutable after submission |

### UI Requirements
- Form supports Arabic (RTL) and English (LTR)
- Real-time validation with clear error messages
- Progress indicator for multi-step forms
- Document upload with drag-and-drop support
- Mobile-responsive design

---

## UC-WFL-011: Complete Workflow Task

### Basic Information
| Attribute | Value |
|-----------|-------|
| **Use Case ID** | UC-WFL-011 |
| **Use Case Name** | Complete Workflow Task |
| **Primary Actor** | Government Employee |
| **Priority** | Critical |
| **Source** | FR-WFL-011, BR-WF-001 |

### Description
Allows a government employee to review and complete an assigned workflow task, including approval, rejection, or requesting additional information.

### Preconditions
1. Employee is authenticated
2. Task is assigned to employee or employee's role
3. Task is in "Pending" status
4. Employee has permission to act on task

### Postconditions
1. Task marked as completed
2. Decision recorded with comments
3. Workflow advances to next step (or completes)
4. Applicant notified of progress
5. Audit trail updated

### Main Flow
| Step | Actor | System |
|------|-------|--------|
| 1 | Employee views task inbox | System displays prioritized task list |
| 2 | Employee selects task | System displays task details and request data |
| 3 | Employee reviews attached documents | System displays document viewer |
| 4 | Employee reviews applicant history | System queries graph for related requests |
| 5 | Employee enters decision (Approve/Reject) | System validates decision |
| 6 | Employee enters comments (mandatory for reject) | System captures comments |
| 7 | Employee clicks "Submit Decision" | System validates completeness |
| 8 | - | System records decision with timestamp |
| 9 | - | System advances workflow to next step |
| 10 | - | System sends notification to applicant |
| 11 | - | System updates task inbox |

### Alternative Flows

**AF1: Request Additional Information**
| Step | Description |
|------|-------------|
| 5a | Employee selects "Request Information" |
| 5b | Employee specifies required information |
| 5c | System pauses workflow |
| 5d | System notifies applicant |
| 5e | Task moves to "Waiting for Info" status |

**AF2: Delegate Task**
| Step | Description |
|------|-------------|
| 2a | Employee clicks "Delegate" |
| 2b | Employee selects delegate |
| 2c | System validates delegate permissions |
| 2d | System transfers task ownership |
| 2e | System notifies delegate |

**AF3: Escalate Task**
| Step | Description |
|------|-------------|
| 2a | Employee clicks "Escalate" |
| 2b | System identifies supervisor from org hierarchy |
| 2c | System transfers task to supervisor |
| 2d | System logs escalation reason |

### Business Rules
| ID | Rule |
|----|------|
| BR-WFL-001 | Comments mandatory for rejection (min 20 characters) |
| BR-WFL-002 | Decision cannot be changed after submission |
| BR-WFL-003 | Task SLA tracked from assignment time |
| BR-WFL-004 | Auto-escalate if SLA exceeded |
| BR-WFL-005 | Graph DB used for org hierarchy queries |

### Performance Requirements
- Task list load: <500ms
- Document preview: <1s
- Org hierarchy query: <100ms (via JanusGraph)
- Decision submission: <1s

---

## UC-ORG-020: Query Organization Hierarchy

### Basic Information
| Attribute | Value |
|-----------|-------|
| **Use Case ID** | UC-ORG-020 |
| **Use Case Name** | Query Organization Hierarchy |
| **Primary Actor** | System (Workflow Engine, Authorization Service) |
| **Priority** | Critical |
| **Source** | FR-ORG-020, BR-PF-004, NFR-GRF-P002 |

### Description
Performs high-performance queries on organizational hierarchy using the graph database for workflow routing, permission checks, and reporting.

### Preconditions
1. Organization structure defined in graph database
2. Tenant context established
3. Graph database available

### Postconditions
1. Query results returned within SLA
2. Query logged for analytics

### Query Types

#### Q1: Get All Reports (Direct + Indirect)
```gremlin
g.V().has('Employee', 'employeeId', managerId)
  .repeat(in('REPORTS_TO'))
  .emit()
  .has('tenantId', tenantId)
  .valueMap('employeeId', 'name', 'position')
```
**SLA:** <50ms for 5 levels

#### Q2: Get Approval Chain
```gremlin
g.V().has('Employee', 'employeeId', employeeId)
  .repeat(out('REPORTS_TO'))
  .until(has('approvalAuthority', true).or().loops().is(10))
  .path()
  .by(valueMap('employeeId', 'name', 'position'))
```
**SLA:** <30ms

#### Q3: Check Permission Path
```gremlin
g.V().has('User', 'userId', userId)
  .out('HAS_ROLE')
  .out('HAS_PERMISSION')
  .has('resource', resource)
  .has('action', action)
  .hasNext()
```
**SLA:** <10ms

#### Q4: Find Common Manager
```gremlin
g.V().has('Employee', 'employeeId', employee1)
  .repeat(out('REPORTS_TO')).emit().as('chain1')
  .V().has('Employee', 'employeeId', employee2)
  .repeat(out('REPORTS_TO')).emit()
  .where(eq('chain1'))
  .limit(1)
```
**SLA:** <100ms

### Business Rules
| ID | Rule |
|----|------|
| BR-ORG-001 | All queries must include tenantId filter |
| BR-ORG-002 | Maximum traversal depth: 10 levels |
| BR-ORG-003 | Query timeout: 5 seconds |
| BR-ORG-004 | Cache results for 5 minutes |
| BR-ORG-005 | Fallback to PostgreSQL if graph unavailable |

### Performance Requirements
| Query Type | Target P50 | Target P95 | Target P99 |
|------------|------------|------------|------------|
| All Reports | 20ms | 50ms | 100ms |
| Approval Chain | 10ms | 30ms | 50ms |
| Permission Check | 3ms | 10ms | 20ms |
| Common Manager | 30ms | 100ms | 200ms |

---

## UC-AUD-001: Log Security Event

### Basic Information
| Attribute | Value |
|-----------|-------|
| **Use Case ID** | UC-AUD-001 |
| **Use Case Name** | Log Security Event |
| **Primary Actor** | System (All Services) |
| **Priority** | Critical |
| **Source** | FR-AUD-001, NFR-AUD-001, NFR-AUD-004 |

### Description
Captures and stores security-relevant events in an immutable audit log for compliance and forensic analysis.

### Event Types
| Event | Severity | Retention |
|-------|----------|-----------|
| LOGIN_SUCCESS | Info | 7 years |
| LOGIN_FAILURE | Warning | 7 years |
| LOGOUT | Info | 7 years |
| PASSWORD_CHANGE | Info | 7 years |
| PERMISSION_DENIED | Warning | 7 years |
| DATA_ACCESS | Info | 7 years |
| DATA_MODIFY | Info | 7 years |
| DATA_DELETE | Warning | 7 years |
| ADMIN_ACTION | Info | 7 years |
| SECURITY_ALERT | Critical | Permanent |
| CROSS_TENANT_ATTEMPT | Critical | Permanent |

### Audit Record Structure
```json
{
  "eventId": "uuid",
  "timestamp": "2026-02-03T10:30:00Z",
  "tenantId": "uuid",
  "userId": "uuid",
  "sessionId": "uuid",
  "eventType": "LOGIN_SUCCESS",
  "severity": "INFO",
  "resource": "/api/v1/users/profile",
  "action": "READ",
  "sourceIp": "192.168.1.100",
  "userAgent": "Mozilla/5.0...",
  "outcome": "SUCCESS",
  "details": {
    "beforeValue": null,
    "afterValue": null,
    "additionalContext": {}
  },
  "checksum": "sha256hash"
}
```

### Business Rules
| ID | Rule |
|----|------|
| BR-AUD-001 | All audit records must be signed with checksum |
| BR-AUD-002 | Audit logs are append-only (no updates/deletes) |
| BR-AUD-003 | Retention period: minimum 7 years |
| BR-AUD-004 | Security alerts trigger real-time notification |
| BR-AUD-005 | Cross-tenant attempts always logged as Critical |

---

## Use Case Traceability

| Use Case | Business Req | Functional Req | NFR | Test Case |
|----------|--------------|----------------|-----|-----------|
| UC-AUTH-001 | BR-SE-004 | FR-AUTH-001 | NFR-SEC-010 | TC-AUTH-001 |
| UC-AUTH-002 | BR-SE-004 | FR-AUTH-002 | NFR-SEC-010 | TC-AUTH-002 |
| UC-TNT-001 | BR-MT-001 | FR-TNT-001 | - | TC-TNT-001 |
| UC-SRV-002 | BR-WF-001 | FR-WFL-010 | NFR-PERF-003 | TC-SRV-002 |
| UC-WFL-011 | BR-WF-001 | FR-WFL-011 | NFR-GRF-P001 | TC-WFL-011 |
| UC-ORG-020 | BR-PF-004 | FR-ORG-020 | NFR-GRF-P002 | TC-ORG-020 |
| UC-AUD-001 | BR-SE-003 | FR-AUD-001 | NFR-AUD-001 | TC-AUD-001 |

---

## Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| Business Analyst | | | |
| Product Owner | | | |
| Technical Lead | | | |
| QA Lead | | | |
