# API Specifications

## Government Enterprise Multi-Tenant Platform

**Document ID:** API-001
**Version:** 1.0
**Date:** 2026-02-03
**Status:** Draft
**OpenAPI Version:** 3.1.0

---

## 1. Overview

### 1.1 Introduction
This document defines the REST API specifications for the Government Enterprise Multi-Tenant Platform. All APIs follow REST principles and use JSON for request/response payloads.

### 1.2 Base URL

| Environment | Base URL |
|-------------|----------|
| Development | `https://api-dev.gov-platform.ae/api/v1` |
| Staging | `https://api-staging.gov-platform.ae/api/v1` |
| Production | `https://api.gov-platform.ae/api/v1` |

### 1.3 API Conventions

| Convention | Description |
|------------|-------------|
| Versioning | URL path versioning (`/api/v1/`) |
| Format | JSON (`application/json`) |
| Date/Time | ISO 8601 format (`2026-02-03T12:00:00Z`) |
| UUID | Standard UUID v4 format |
| Pagination | Offset-based with `page` and `size` parameters |
| Sorting | `sort` parameter with format `field,direction` |

---

## 2. Authentication

### 2.1 Overview
The platform uses OAuth 2.0 with JWT tokens for authentication.

### 2.2 Token Types

| Token | Purpose | Lifetime |
|-------|---------|----------|
| Access Token | API authorization | 15 minutes |
| Refresh Token | Obtain new access token | 7 days |
| ID Token | User identity claims | 15 minutes |

### 2.3 Authentication Endpoints

#### POST /auth/login

Authenticate user and obtain tokens.

**Request:**
```json
{
  "email": "user@ministry.gov.ae",
  "password": "SecurePassword123!"
}
```

**Response (200 OK):**
```json
{
  "accessToken": "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "dGhpcyBpcyBhIHJlZnJlc2ggdG9rZW4...",
  "idToken": "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 900,
  "user": {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "email": "user@ministry.gov.ae",
    "firstName": "Ahmed",
    "lastName": "Hassan",
    "tenantId": "mof"
  }
}
```

**Response (401 Unauthorized):**
```json
{
  "error": {
    "code": "INVALID_CREDENTIALS",
    "message": "Invalid email or password",
    "traceId": "abc123"
  }
}
```

#### POST /auth/mfa/verify

Verify MFA code after initial login.

**Request:**
```json
{
  "mfaToken": "temporary-mfa-token",
  "code": "123456"
}
```

**Response (200 OK):**
```json
{
  "accessToken": "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "dGhpcyBpcyBhIHJlZnJlc2ggdG9rZW4...",
  "tokenType": "Bearer",
  "expiresIn": 900
}
```

#### POST /auth/refresh

Refresh access token using refresh token.

**Request:**
```json
{
  "refreshToken": "dGhpcyBpcyBhIHJlZnJlc2ggdG9rZW4..."
}
```

**Response (200 OK):**
```json
{
  "accessToken": "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 900
}
```

#### POST /auth/logout

Invalidate current session.

**Headers:**
```
Authorization: Bearer <access_token>
```

**Response (204 No Content)**

---

## 3. User Management API

### 3.1 Users

#### GET /users

List users with pagination and filtering.

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| page | integer | Page number (default: 0) |
| size | integer | Page size (default: 20, max: 100) |
| sort | string | Sort field and direction (e.g., `lastName,asc`) |
| status | string | Filter by status (ACTIVE, INACTIVE, LOCKED) |
| organizationId | uuid | Filter by organization |
| search | string | Search by name or email |

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": "123e4567-e89b-12d3-a456-426614174000",
      "employeeId": "EMP001",
      "email": "ahmed.hassan@mof.gov.ae",
      "firstName": "Ahmed",
      "lastName": "Hassan",
      "jobTitle": "Senior Analyst",
      "department": "Finance",
      "organizationId": "org-uuid",
      "organizationName": "Ministry of Finance",
      "managerId": "manager-uuid",
      "managerName": "Mohammed Ali",
      "status": "ACTIVE",
      "roles": ["EMPLOYEE", "APPROVER"],
      "createdAt": "2026-01-15T10:30:00Z",
      "updatedAt": "2026-02-01T14:00:00Z"
    }
  ],
  "page": {
    "number": 0,
    "size": 20,
    "totalElements": 150,
    "totalPages": 8
  }
}
```

#### POST /users

Create a new user.

**Request:**
```json
{
  "email": "new.user@mof.gov.ae",
  "firstName": "Fatima",
  "lastName": "Mohammed",
  "employeeId": "EMP002",
  "jobTitle": "Analyst",
  "department": "Finance",
  "organizationId": "org-uuid",
  "managerId": "manager-uuid",
  "phone": "+971501234567",
  "roles": ["EMPLOYEE"]
}
```

**Response (201 Created):**
```json
{
  "id": "new-user-uuid",
  "email": "new.user@mof.gov.ae",
  "firstName": "Fatima",
  "lastName": "Mohammed",
  "status": "PENDING",
  "createdAt": "2026-02-03T12:00:00Z"
}
```

#### GET /users/{id}

Get user details by ID.

**Response (200 OK):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "employeeId": "EMP001",
  "email": "ahmed.hassan@mof.gov.ae",
  "firstName": "Ahmed",
  "firstNameAr": "أحمد",
  "lastName": "Hassan",
  "lastNameAr": "حسن",
  "jobTitle": "Senior Analyst",
  "jobTitleAr": "محلل أول",
  "department": "Finance",
  "phone": "+971501234567",
  "nationalId": "784-1985-1234567-1",
  "organization": {
    "id": "org-uuid",
    "code": "MOF-FIN",
    "name": "Finance Department"
  },
  "manager": {
    "id": "manager-uuid",
    "name": "Mohammed Ali",
    "email": "mohammed.ali@mof.gov.ae"
  },
  "roles": [
    {
      "id": "role-uuid",
      "code": "EMPLOYEE",
      "name": "Employee"
    },
    {
      "id": "role-uuid-2",
      "code": "APPROVER",
      "name": "Approver"
    }
  ],
  "permissions": [
    "REQUEST_CREATE",
    "REQUEST_READ",
    "REQUEST_UPDATE",
    "APPROVAL_EXECUTE"
  ],
  "status": "ACTIVE",
  "mfaEnabled": true,
  "lastLogin": "2026-02-03T08:30:00Z",
  "createdAt": "2026-01-15T10:30:00Z",
  "updatedAt": "2026-02-01T14:00:00Z"
}
```

#### PUT /users/{id}

Update user details.

**Request:**
```json
{
  "firstName": "Ahmed",
  "lastName": "Hassan",
  "jobTitle": "Lead Analyst",
  "department": "Finance",
  "phone": "+971501234567",
  "organizationId": "org-uuid",
  "managerId": "new-manager-uuid"
}
```

**Response (200 OK):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "email": "ahmed.hassan@mof.gov.ae",
  "firstName": "Ahmed",
  "lastName": "Hassan",
  "jobTitle": "Lead Analyst",
  "updatedAt": "2026-02-03T12:00:00Z"
}
```

#### DELETE /users/{id}

Soft delete a user (deactivate).

**Response (204 No Content)**

#### PUT /users/{id}/roles

Assign roles to user.

**Request:**
```json
{
  "roleIds": ["role-uuid-1", "role-uuid-2"],
  "organizationId": "org-uuid"
}
```

**Response (200 OK):**
```json
{
  "userId": "user-uuid",
  "roles": [
    {
      "id": "role-uuid-1",
      "code": "APPROVER",
      "name": "Approver",
      "grantedAt": "2026-02-03T12:00:00Z"
    }
  ]
}
```

#### GET /users/me

Get current authenticated user profile.

**Response (200 OK):**
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "email": "ahmed.hassan@mof.gov.ae",
  "firstName": "Ahmed",
  "lastName": "Hassan",
  "tenant": {
    "id": "tenant-uuid",
    "code": "mof",
    "name": "Ministry of Finance"
  },
  "organization": {
    "id": "org-uuid",
    "name": "Finance Department"
  },
  "roles": ["EMPLOYEE", "APPROVER"],
  "permissions": ["REQUEST_CREATE", "REQUEST_READ", "APPROVAL_EXECUTE"],
  "preferences": {
    "language": "en",
    "theme": "light",
    "notifications": {
      "email": true,
      "sms": false,
      "push": true
    }
  }
}
```

---

## 4. Organization API

### 4.1 Organizations

#### GET /organizations

List organizations in a tree structure.

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| flat | boolean | Return flat list instead of tree (default: false) |
| status | string | Filter by status |

**Response (200 OK) - Tree:**
```json
{
  "id": "root-org-uuid",
  "code": "MOF",
  "name": "Ministry of Finance",
  "nameAr": "وزارة المالية",
  "type": "MINISTRY",
  "level": 0,
  "status": "ACTIVE",
  "children": [
    {
      "id": "dept-uuid",
      "code": "MOF-FIN",
      "name": "Finance Department",
      "type": "DEPARTMENT",
      "level": 1,
      "status": "ACTIVE",
      "head": {
        "id": "user-uuid",
        "name": "Mohammed Ali"
      },
      "children": [
        {
          "id": "section-uuid",
          "code": "MOF-FIN-ACC",
          "name": "Accounting Section",
          "type": "SECTION",
          "level": 2,
          "status": "ACTIVE"
        }
      ]
    }
  ]
}
```

#### POST /organizations

Create a new organization.

**Request:**
```json
{
  "code": "MOF-HR",
  "name": "Human Resources Department",
  "nameAr": "إدارة الموارد البشرية",
  "type": "DEPARTMENT",
  "parentId": "ministry-uuid",
  "headId": "user-uuid"
}
```

**Response (201 Created):**
```json
{
  "id": "new-org-uuid",
  "code": "MOF-HR",
  "name": "Human Resources Department",
  "type": "DEPARTMENT",
  "level": 1,
  "path": "/MOF/MOF-HR",
  "createdAt": "2026-02-03T12:00:00Z"
}
```

#### GET /organizations/{id}

Get organization details.

**Response (200 OK):**
```json
{
  "id": "org-uuid",
  "code": "MOF-FIN",
  "name": "Finance Department",
  "nameAr": "إدارة المالية",
  "type": "DEPARTMENT",
  "level": 1,
  "path": "/MOF/MOF-FIN",
  "parent": {
    "id": "ministry-uuid",
    "code": "MOF",
    "name": "Ministry of Finance"
  },
  "head": {
    "id": "user-uuid",
    "name": "Mohammed Ali",
    "email": "mohammed.ali@mof.gov.ae"
  },
  "statistics": {
    "totalUsers": 45,
    "activeUsers": 42,
    "childOrganizations": 3
  },
  "status": "ACTIVE",
  "createdAt": "2025-01-01T00:00:00Z",
  "updatedAt": "2026-01-15T10:00:00Z"
}
```

#### GET /organizations/{id}/users

List users in organization.

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| includeChildren | boolean | Include users from child orgs (default: false) |
| page | integer | Page number |
| size | integer | Page size |

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": "user-uuid",
      "name": "Ahmed Hassan",
      "email": "ahmed.hassan@mof.gov.ae",
      "jobTitle": "Senior Analyst",
      "status": "ACTIVE"
    }
  ],
  "page": {
    "number": 0,
    "size": 20,
    "totalElements": 45,
    "totalPages": 3
  }
}
```

---

## 5. Service Request API

### 5.1 Service Requests

#### GET /requests

List service requests with filtering.

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| page | integer | Page number |
| size | integer | Page size |
| status | string | Filter by status |
| requestType | string | Filter by request type |
| assignedToMe | boolean | Only my assigned requests |
| createdByMe | boolean | Only requests I created |
| fromDate | date | Created after date |
| toDate | date | Created before date |

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": "request-uuid",
      "referenceNumber": "REQ-2026-000123",
      "requestType": "LEAVE_REQUEST",
      "category": "HR",
      "subject": "Annual Leave Request - February 2026",
      "status": "PENDING_APPROVAL",
      "priority": "NORMAL",
      "requester": {
        "id": "user-uuid",
        "name": "Ahmed Hassan"
      },
      "currentAssignee": {
        "id": "manager-uuid",
        "name": "Mohammed Ali"
      },
      "dueDate": "2026-02-10T17:00:00Z",
      "slaStatus": "ON_TRACK",
      "createdAt": "2026-02-03T09:00:00Z",
      "updatedAt": "2026-02-03T10:00:00Z"
    }
  ],
  "page": {
    "number": 0,
    "size": 20,
    "totalElements": 50,
    "totalPages": 3
  }
}
```

#### POST /requests

Create a new service request.

**Request:**
```json
{
  "requestType": "LEAVE_REQUEST",
  "subject": "Annual Leave Request - February 2026",
  "description": "Requesting annual leave for family vacation",
  "priority": "NORMAL",
  "data": {
    "leaveType": "ANNUAL",
    "startDate": "2026-02-15",
    "endDate": "2026-02-20",
    "days": 4,
    "reason": "Family vacation"
  },
  "attachmentIds": ["doc-uuid-1"]
}
```

**Response (201 Created):**
```json
{
  "id": "request-uuid",
  "referenceNumber": "REQ-2026-000124",
  "requestType": "LEAVE_REQUEST",
  "subject": "Annual Leave Request - February 2026",
  "status": "SUBMITTED",
  "processInstanceId": "proc-instance-123",
  "currentTaskId": "task-123",
  "currentAssignee": {
    "id": "manager-uuid",
    "name": "Mohammed Ali"
  },
  "createdAt": "2026-02-03T12:00:00Z"
}
```

#### GET /requests/{id}

Get request details.

**Response (200 OK):**
```json
{
  "id": "request-uuid",
  "referenceNumber": "REQ-2026-000123",
  "requestType": "LEAVE_REQUEST",
  "category": "HR",
  "subject": "Annual Leave Request - February 2026",
  "description": "Requesting annual leave for family vacation",
  "status": "PENDING_APPROVAL",
  "priority": "NORMAL",
  "requester": {
    "id": "user-uuid",
    "name": "Ahmed Hassan",
    "email": "ahmed.hassan@mof.gov.ae",
    "organization": "Finance Department"
  },
  "organization": {
    "id": "org-uuid",
    "name": "Finance Department"
  },
  "currentAssignee": {
    "id": "manager-uuid",
    "name": "Mohammed Ali"
  },
  "currentTask": {
    "id": "task-uuid",
    "name": "Manager Approval",
    "assignee": "Mohammed Ali",
    "dueDate": "2026-02-05T17:00:00Z"
  },
  "data": {
    "leaveType": "ANNUAL",
    "startDate": "2026-02-15",
    "endDate": "2026-02-20",
    "days": 4,
    "reason": "Family vacation"
  },
  "attachments": [
    {
      "id": "doc-uuid",
      "name": "travel_booking.pdf",
      "mimeType": "application/pdf",
      "size": 125000,
      "uploadedAt": "2026-02-03T09:00:00Z"
    }
  ],
  "history": [
    {
      "action": "CREATED",
      "timestamp": "2026-02-03T09:00:00Z",
      "user": "Ahmed Hassan",
      "details": "Request submitted"
    },
    {
      "action": "TASK_ASSIGNED",
      "timestamp": "2026-02-03T09:01:00Z",
      "user": "System",
      "details": "Assigned to Mohammed Ali for approval"
    }
  ],
  "dueDate": "2026-02-10T17:00:00Z",
  "slaDeadline": "2026-02-07T17:00:00Z",
  "slaStatus": "ON_TRACK",
  "createdAt": "2026-02-03T09:00:00Z",
  "updatedAt": "2026-02-03T10:00:00Z"
}
```

#### POST /requests/{id}/comments

Add comment to request.

**Request:**
```json
{
  "content": "Please provide the travel booking confirmation.",
  "isInternal": false,
  "attachmentIds": []
}
```

**Response (201 Created):**
```json
{
  "id": "comment-uuid",
  "content": "Please provide the travel booking confirmation.",
  "author": {
    "id": "user-uuid",
    "name": "Mohammed Ali"
  },
  "isInternal": false,
  "createdAt": "2026-02-03T12:00:00Z"
}
```

#### POST /requests/{id}/cancel

Cancel a request.

**Request:**
```json
{
  "reason": "Plans changed, no longer need leave"
}
```

**Response (200 OK):**
```json
{
  "id": "request-uuid",
  "status": "CANCELLED",
  "updatedAt": "2026-02-03T12:00:00Z"
}
```

---

## 6. Workflow API

### 6.1 Tasks

#### GET /tasks

List tasks assigned to current user.

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| page | integer | Page number |
| size | integer | Page size |
| status | string | Filter by status (ACTIVE, COMPLETED) |
| priority | string | Filter by priority |
| dueDate | string | Filter by due date (OVERDUE, TODAY, THIS_WEEK) |

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": "task-uuid",
      "name": "Manager Approval",
      "description": "Review and approve leave request",
      "processDefinitionKey": "leave-request",
      "processInstanceId": "proc-uuid",
      "requestId": "request-uuid",
      "requestReference": "REQ-2026-000123",
      "requestSubject": "Annual Leave Request",
      "priority": "NORMAL",
      "assignee": {
        "id": "user-uuid",
        "name": "Mohammed Ali"
      },
      "candidateGroups": ["MANAGERS"],
      "dueDate": "2026-02-05T17:00:00Z",
      "createdAt": "2026-02-03T09:00:00Z",
      "formKey": "approval-form"
    }
  ],
  "page": {
    "number": 0,
    "size": 20,
    "totalElements": 5,
    "totalPages": 1
  }
}
```

#### GET /tasks/{id}

Get task details.

**Response (200 OK):**
```json
{
  "id": "task-uuid",
  "name": "Manager Approval",
  "description": "Review and approve leave request",
  "processDefinitionKey": "leave-request",
  "processInstanceId": "proc-uuid",
  "request": {
    "id": "request-uuid",
    "referenceNumber": "REQ-2026-000123",
    "subject": "Annual Leave Request - February 2026",
    "requester": {
      "id": "user-uuid",
      "name": "Ahmed Hassan"
    },
    "data": {
      "leaveType": "ANNUAL",
      "startDate": "2026-02-15",
      "endDate": "2026-02-20",
      "days": 4
    }
  },
  "assignee": {
    "id": "user-uuid",
    "name": "Mohammed Ali"
  },
  "candidateGroups": ["MANAGERS"],
  "dueDate": "2026-02-05T17:00:00Z",
  "priority": "NORMAL",
  "formKey": "approval-form",
  "formFields": [
    {
      "id": "decision",
      "name": "Decision",
      "type": "ENUM",
      "required": true,
      "options": [
        {"value": "APPROVE", "label": "Approve"},
        {"value": "REJECT", "label": "Reject"},
        {"value": "RETURN", "label": "Return for Revision"}
      ]
    },
    {
      "id": "comments",
      "name": "Comments",
      "type": "TEXT",
      "required": false
    }
  ],
  "createdAt": "2026-02-03T09:00:00Z"
}
```

#### POST /tasks/{id}/complete

Complete a task with form data.

**Request:**
```json
{
  "decision": "APPROVE",
  "comments": "Approved. Enjoy your vacation!"
}
```

**Response (200 OK):**
```json
{
  "taskId": "task-uuid",
  "status": "COMPLETED",
  "completedAt": "2026-02-03T12:00:00Z",
  "nextTask": {
    "id": "next-task-uuid",
    "name": "HR Notification",
    "assignee": "HR System"
  }
}
```

#### POST /tasks/{id}/claim

Claim an unassigned task.

**Response (200 OK):**
```json
{
  "taskId": "task-uuid",
  "assignee": {
    "id": "user-uuid",
    "name": "Mohammed Ali"
  },
  "claimedAt": "2026-02-03T12:00:00Z"
}
```

#### POST /tasks/{id}/delegate

Delegate task to another user.

**Request:**
```json
{
  "delegateId": "other-user-uuid",
  "reason": "Out of office - delegating to deputy"
}
```

**Response (200 OK):**
```json
{
  "taskId": "task-uuid",
  "delegatedTo": {
    "id": "other-user-uuid",
    "name": "Sara Ahmed"
  },
  "delegatedAt": "2026-02-03T12:00:00Z"
}
```

---

## 7. Graph Query API

### 7.1 Hierarchy Queries

#### GET /graph/hierarchy/{userId}

Get user's reporting hierarchy (managers up to root).

**Response (200 OK):**
```json
{
  "userId": "user-uuid",
  "userName": "Ahmed Hassan",
  "chain": [
    {
      "id": "manager-uuid",
      "name": "Mohammed Ali",
      "jobTitle": "Finance Manager",
      "level": 1
    },
    {
      "id": "director-uuid",
      "name": "Khalid Ibrahim",
      "jobTitle": "Finance Director",
      "level": 2
    },
    {
      "id": "undersecretary-uuid",
      "name": "Omar Rashid",
      "jobTitle": "Undersecretary",
      "level": 3
    }
  ]
}
```

#### GET /graph/subordinates/{userId}

Get all subordinates (direct and indirect reports).

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| depth | integer | Max depth to traverse (default: unlimited) |
| directOnly | boolean | Only direct reports (default: false) |

**Response (200 OK):**
```json
{
  "managerId": "manager-uuid",
  "managerName": "Mohammed Ali",
  "totalSubordinates": 15,
  "directReports": 5,
  "subordinates": [
    {
      "id": "user-uuid-1",
      "name": "Ahmed Hassan",
      "jobTitle": "Senior Analyst",
      "level": 1,
      "isDirectReport": true
    },
    {
      "id": "user-uuid-2",
      "name": "Fatima Mohammed",
      "jobTitle": "Analyst",
      "level": 1,
      "isDirectReport": true
    },
    {
      "id": "user-uuid-3",
      "name": "Hassan Omar",
      "jobTitle": "Junior Analyst",
      "level": 2,
      "isDirectReport": false,
      "reportsTo": "Ahmed Hassan"
    }
  ]
}
```

#### GET /graph/approval-chain

Get approval chain for a request type.

**Query Parameters:**

| Parameter | Type | Description |
|-----------|------|-------------|
| requestType | string | Type of request |
| requesterId | uuid | User submitting request |
| amount | number | Optional amount for threshold-based routing |

**Response (200 OK):**
```json
{
  "requestType": "LEAVE_REQUEST",
  "requesterId": "user-uuid",
  "approvers": [
    {
      "level": 1,
      "role": "Direct Manager",
      "user": {
        "id": "manager-uuid",
        "name": "Mohammed Ali",
        "email": "mohammed.ali@mof.gov.ae"
      },
      "canDelegate": true
    },
    {
      "level": 2,
      "role": "Department Head",
      "user": {
        "id": "director-uuid",
        "name": "Khalid Ibrahim",
        "email": "khalid.ibrahim@mof.gov.ae"
      },
      "canDelegate": true,
      "condition": "days > 5"
    }
  ]
}
```

#### GET /graph/permissions/{userId}

Get user's effective permissions.

**Response (200 OK):**
```json
{
  "userId": "user-uuid",
  "userName": "Ahmed Hassan",
  "roles": [
    {
      "id": "role-uuid",
      "code": "EMPLOYEE",
      "name": "Employee",
      "scope": "TENANT"
    },
    {
      "id": "role-uuid-2",
      "code": "APPROVER",
      "name": "Approver",
      "scope": "ORG",
      "organizationId": "org-uuid"
    }
  ],
  "permissions": [
    {
      "code": "REQUEST_CREATE",
      "resource": "SERVICE_REQUEST",
      "action": "CREATE"
    },
    {
      "code": "REQUEST_READ",
      "resource": "SERVICE_REQUEST",
      "action": "READ"
    },
    {
      "code": "APPROVAL_EXECUTE",
      "resource": "APPROVAL",
      "action": "EXECUTE",
      "scope": "org-uuid"
    }
  ],
  "delegations": [
    {
      "from": {
        "id": "director-uuid",
        "name": "Khalid Ibrahim"
      },
      "type": "APPROVAL",
      "startDate": "2026-02-01",
      "endDate": "2026-02-15"
    }
  ]
}
```

---

## 8. File Management API

### 8.1 Documents

#### POST /files/upload

Upload a file.

**Request:**
- Content-Type: `multipart/form-data`
- Fields:
  - `file`: Binary file data
  - `category`: Optional category
  - `entityType`: Optional entity type to associate
  - `entityId`: Optional entity ID to associate

**Response (201 Created):**
```json
{
  "id": "doc-uuid",
  "name": "travel_booking.pdf",
  "originalName": "Travel Booking Confirmation.pdf",
  "mimeType": "application/pdf",
  "size": 125000,
  "checksum": "sha256:abc123...",
  "uploadedBy": {
    "id": "user-uuid",
    "name": "Ahmed Hassan"
  },
  "createdAt": "2026-02-03T12:00:00Z"
}
```

#### GET /files/{id}

Get file metadata.

**Response (200 OK):**
```json
{
  "id": "doc-uuid",
  "name": "travel_booking.pdf",
  "originalName": "Travel Booking Confirmation.pdf",
  "mimeType": "application/pdf",
  "size": 125000,
  "checksum": "sha256:abc123...",
  "category": "TRAVEL",
  "tags": ["travel", "booking"],
  "entityType": "SERVICE_REQUEST",
  "entityId": "request-uuid",
  "uploadedBy": {
    "id": "user-uuid",
    "name": "Ahmed Hassan"
  },
  "createdAt": "2026-02-03T12:00:00Z"
}
```

#### GET /files/{id}/download

Download file content.

**Response:**
- Content-Type: `application/pdf` (or appropriate mime type)
- Content-Disposition: `attachment; filename="travel_booking.pdf"`
- Body: Binary file content

#### DELETE /files/{id}

Delete a file.

**Response (204 No Content)**

---

## 9. Error Responses

### 9.1 Standard Error Format

```json
{
  "error": {
    "code": "ERROR_CODE",
    "message": "Human-readable error message",
    "traceId": "correlation-id-for-debugging",
    "timestamp": "2026-02-03T12:00:00Z",
    "details": [
      {
        "field": "fieldName",
        "message": "Field-specific error message"
      }
    ]
  }
}
```

### 9.2 Error Codes

| HTTP Status | Code | Description |
|-------------|------|-------------|
| 400 | VALIDATION_ERROR | Request validation failed |
| 400 | INVALID_REQUEST | Malformed request |
| 401 | UNAUTHORIZED | Authentication required |
| 401 | INVALID_TOKEN | Token expired or invalid |
| 401 | INVALID_CREDENTIALS | Wrong email/password |
| 403 | FORBIDDEN | Insufficient permissions |
| 403 | TENANT_SUSPENDED | Tenant is suspended |
| 404 | NOT_FOUND | Resource not found |
| 404 | USER_NOT_FOUND | User does not exist |
| 409 | CONFLICT | Resource conflict |
| 409 | DUPLICATE_EMAIL | Email already exists |
| 422 | UNPROCESSABLE_ENTITY | Business rule violation |
| 429 | RATE_LIMITED | Too many requests |
| 500 | INTERNAL_ERROR | Server error |
| 503 | SERVICE_UNAVAILABLE | Service temporarily unavailable |

---

## 10. Rate Limiting

### 10.1 Limits

| Scope | Limit | Window |
|-------|-------|--------|
| Per User | 1000 requests | 1 minute |
| Per Tenant | 10000 requests | 1 minute |
| Auth Endpoints | 10 requests | 1 minute |
| File Upload | 100 MB | 1 hour |

### 10.2 Rate Limit Headers

```
X-RateLimit-Limit: 1000
X-RateLimit-Remaining: 950
X-RateLimit-Reset: 1706961600
```

---

## 11. Webhooks

### 11.1 Webhook Events

| Event | Description |
|-------|-------------|
| `request.created` | New request submitted |
| `request.updated` | Request status changed |
| `request.completed` | Request processing completed |
| `task.assigned` | Task assigned to user |
| `task.completed` | Task completed |
| `user.created` | New user created |
| `user.updated` | User profile updated |

### 11.2 Webhook Payload

```json
{
  "eventId": "event-uuid",
  "eventType": "request.created",
  "timestamp": "2026-02-03T12:00:00Z",
  "tenantId": "mof",
  "data": {
    "requestId": "request-uuid",
    "referenceNumber": "REQ-2026-000123",
    "requestType": "LEAVE_REQUEST",
    "status": "SUBMITTED"
  }
}
```

---

## 12. Document Approval

| Role | Name | Signature | Date |
|------|------|-----------|------|
| API Architect | | | |
| Solution Architect | | | |
| Security Architect | | | |
| Development Lead | | | |

---

## 13. Revision History

| Version | Date | Author | Changes |
|---------|------|--------|---------|
| 1.0 | 2026-02-03 | Claude | Initial document creation |
