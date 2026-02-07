import { Injectable } from '@angular/core';
import { FactSheetData, RequirementTypeSheet } from '../components/fact-sheet/fact-sheet.component';

@Injectable({
  providedIn: 'root'
})
export class FactSheetService {
  private factSheets: Map<string, FactSheetData> = new Map([
    // ========================================
    // PHASE 1: REQUIREMENTS
    // ========================================
    ['phase-1-requirements', {
      phase: 'Phase 1',
      title: 'Requirements',
      status: 'Complete',
      progress: 100,
      description: 'Comprehensive requirements gathering and documentation phase covering all business, functional, and non-functional requirements.',
      metrics: [
        { label: 'Business Reqs', value: 52, icon: '📋', color: 'teal' },
        { label: 'Functional Reqs', value: 139, icon: '⚙️', color: 'blue' },
        { label: 'Use Cases', value: 86, icon: '📝', color: 'green' },
        { label: 'NFRs', value: 24, icon: '🔒', color: 'purple' },
        { label: 'Stakeholders', value: 12, icon: '👥', color: 'orange' },
        { label: 'ADRs', value: 7, icon: '📑', color: 'teal' }
      ],
      timeline: {
        start: 'Jan 2024',
        end: 'Mar 2024',
        duration: '12 weeks'
      },
      keyDeliverables: [
        'Business Requirements Document (BRD)',
        'Functional Requirements Specification (FRS)',
        'Non-Functional Requirements (NFR)',
        'Use Case Specifications',
        'Stakeholder Analysis',
        'Requirements Traceability Matrix',
        'Glossary of Terms'
      ],
      requirementTypes: [
        {
          id: 'business-requirements',
          type: 'BUSINESS',
          title: 'Business Requirements',
          description: 'High-level business needs and objectives that drive the platform development. These define what the business wants to achieve.',
          status: 'Complete',
          progress: 100,
          count: 52,
          icon: '📋',
          metrics: [
            { label: 'Total BRDs', value: 52, icon: '📄', color: 'teal' },
            { label: 'Approved', value: 52, icon: '✅', color: 'green' },
            { label: 'Priority High', value: 18, icon: '🔴', color: 'orange' },
            { label: 'Stakeholders', value: 8, icon: '👥', color: 'blue' }
          ],
          keyDeliverables: [
            'BRD-001 Platform Overview',
            'BRD-002 Tenant Management',
            'BRD-003 User Management',
            'BRD-004 Graph Services',
            'BRD-005 Notification System'
          ]
        },
        {
          id: 'functional-requirements',
          type: 'FUNCTIONAL',
          title: 'Functional Requirements',
          description: 'Detailed specifications of system behaviors and features. These define what the system must do.',
          status: 'Complete',
          progress: 100,
          count: 139,
          icon: '⚙️',
          metrics: [
            { label: 'Total FRs', value: 139, icon: '📄', color: 'blue' },
            { label: 'Core Modules', value: 12, icon: '📦', color: 'teal' },
            { label: 'APIs', value: 55, icon: '🔌', color: 'green' },
            { label: 'Validated', value: 139, icon: '✅', color: 'green' }
          ],
          keyDeliverables: [
            'FRS-001 Authentication Module',
            'FRS-002 Authorization Module',
            'FRS-003 Tenant Management Module',
            'FRS-004 Graph Query Engine',
            'FRS-005 Notification Engine'
          ]
        },
        {
          id: 'non-functional-requirements',
          type: 'NON_FUNCTIONAL',
          title: 'Non-Functional Requirements',
          description: 'Quality attributes, constraints, and cross-cutting concerns including performance, security, scalability, and compliance.',
          status: 'Complete',
          progress: 100,
          count: 24,
          icon: '🔒',
          metrics: [
            { label: 'Security', value: 8, icon: '🔐', color: 'purple' },
            { label: 'Performance', value: 6, icon: '⚡', color: 'orange' },
            { label: 'Scalability', value: 5, icon: '📈', color: 'teal' },
            { label: 'Compliance', value: 5, icon: '📋', color: 'blue' }
          ],
          keyDeliverables: [
            'NFR-001 Security Requirements',
            'NFR-002 Performance Requirements',
            'NFR-003 Scalability Requirements',
            'NFR-004 Availability Requirements',
            'NFR-005 Compliance Requirements'
          ]
        },
        {
          id: 'use-cases',
          type: 'USE_CASE',
          title: 'Use Cases',
          description: 'User interaction scenarios documenting how actors interact with the system to achieve specific goals.',
          status: 'Complete',
          progress: 100,
          count: 86,
          icon: '📝',
          metrics: [
            { label: 'Total UCs', value: 86, icon: '📝', color: 'green' },
            { label: 'Actors', value: 6, icon: '👤', color: 'teal' },
            { label: 'Flows', value: 156, icon: '🔀', color: 'blue' },
            { label: 'Documented', value: 86, icon: '✅', color: 'green' }
          ],
          keyDeliverables: [
            'UC-001 User Authentication',
            'UC-002 Tenant Onboarding',
            'UC-003 Graph Query Execution',
            'UC-004 Report Generation',
            'UC-005 Notification Management'
          ]
        }
      ]
    }],

    // ========================================
    // PHASE 2: DESIGN
    // ========================================
    ['phase-2-design', {
      phase: 'Phase 2',
      title: 'Design',
      status: 'In Progress',
      progress: 50,
      description: 'System architecture and detailed design phase including high-level design, database design, and API specifications.',
      metrics: [
        { label: 'Services', value: 14, icon: '🏗️', color: 'teal' },
        { label: 'API Endpoints', value: '55+', icon: '🔌', color: 'blue' },
        { label: 'DB Tables', value: 48, icon: '🗃️', color: 'green' },
        { label: 'Diagrams', value: 23, icon: '📊', color: 'purple' },
        { label: 'Completed', value: '5/10', icon: '✅', color: 'orange' }
      ],
      timeline: {
        start: 'Apr 2024',
        end: 'Jul 2024',
        duration: '16 weeks'
      },
      keyDeliverables: [
        'Solution Architecture Document',
        'High-Level Design (HLD)',
        'Database Design Document',
        'API Specification (OpenAPI)',
        'Security Architecture',
        'Low-Level Designs (LLDs)',
        'UI/UX Design System'
      ],
      requirementTypes: [
        {
          id: 'solution-architecture',
          type: 'ARCHITECTURE',
          title: 'Solution Architecture',
          description: 'High-level system architecture defining components, their interactions, and technology choices.',
          status: 'Complete',
          progress: 100,
          count: 8,
          icon: '🏗️',
          metrics: [
            { label: 'Components', value: 14, icon: '📦', color: 'teal' },
            { label: 'Integrations', value: 8, icon: '🔗', color: 'blue' },
            { label: 'Diagrams', value: 12, icon: '📊', color: 'green' },
            { label: 'ADRs', value: 7, icon: '📑', color: 'purple' }
          ],
          keyDeliverables: [
            'System Context Diagram',
            'Container Diagram',
            'Component Diagrams',
            'Technology Stack Document',
            'Architecture Decision Records'
          ]
        },
        {
          id: 'database-design',
          type: 'DATABASE',
          title: 'Database Design',
          description: 'Data model design including Neo4j graph schema, entity relationships, and data migration strategies.',
          status: 'In Progress',
          progress: 75,
          count: 48,
          icon: '🗃️',
          metrics: [
            { label: 'Node Types', value: 24, icon: '⭕', color: 'teal' },
            { label: 'Relationships', value: 18, icon: '↔️', color: 'blue' },
            { label: 'Indexes', value: 12, icon: '📇', color: 'green' },
            { label: 'Constraints', value: 8, icon: '🔒', color: 'purple' }
          ],
          keyDeliverables: [
            'Graph Schema Document',
            'Entity Relationship Diagram',
            'Index Strategy',
            'Data Migration Plan'
          ]
        },
        {
          id: 'api-design',
          type: 'API',
          title: 'API Design',
          description: 'RESTful API specifications, endpoints, request/response contracts, and authentication flows.',
          status: 'In Progress',
          progress: 60,
          count: 55,
          icon: '🔌',
          metrics: [
            { label: 'Endpoints', value: 55, icon: '🔌', color: 'blue' },
            { label: 'Resources', value: 14, icon: '📁', color: 'teal' },
            { label: 'Auth Flows', value: 4, icon: '🔐', color: 'purple' },
            { label: 'Documented', value: 38, icon: '📝', color: 'green' }
          ],
          keyDeliverables: [
            'OpenAPI Specification',
            'API Authentication Guide',
            'Rate Limiting Strategy',
            'Versioning Strategy'
          ]
        },
        {
          id: 'ui-ux-design',
          type: 'UI_UX',
          title: 'UI/UX Design',
          description: 'User interface designs, wireframes, prototypes, and design system components.',
          status: 'In Progress',
          progress: 40,
          count: 32,
          icon: '🎨',
          metrics: [
            { label: 'Screens', value: 32, icon: '📱', color: 'teal' },
            { label: 'Components', value: 48, icon: '🧩', color: 'blue' },
            { label: 'Prototypes', value: 5, icon: '🎭', color: 'purple' },
            { label: 'Approved', value: 18, icon: '✅', color: 'green' }
          ],
          keyDeliverables: [
            'Design System',
            'Component Library',
            'Interactive Prototypes',
            'Accessibility Guidelines'
          ]
        }
      ]
    }],

    // ========================================
    // PHASE 3: BUILD
    // ========================================
    ['phase-3-build', {
      phase: 'Phase 3',
      title: 'Build',
      status: 'Pending',
      progress: 0,
      description: 'Implementation phase covering backend services, frontend development, and infrastructure setup.',
      metrics: [
        { label: 'Backend Services', value: 0, icon: '⚙️', color: 'teal' },
        { label: 'Frontend Modules', value: 0, icon: '🖥️', color: 'blue' },
        { label: 'Infra Components', value: 0, icon: '☁️', color: 'green' },
        { label: 'Unit Tests', value: 0, icon: '🧪', color: 'purple' },
        { label: 'Code Coverage', value: '0%', icon: '📈', color: 'orange' }
      ],
      timeline: {
        start: 'Aug 2024',
        end: 'Dec 2024',
        duration: '20 weeks'
      },
      keyDeliverables: [
        'Authentication Service',
        'Tenant Management Service',
        'Graph Service',
        'Notification Service',
        'Frontend Application',
        'Infrastructure (Terraform)',
        'CI/CD Pipelines'
      ],
      requirementTypes: [
        {
          id: 'backend-services',
          type: 'BACKEND',
          title: 'Backend Services',
          description: 'Spring Boot microservices implementing business logic, API endpoints, and data access layers.',
          status: 'Pending',
          progress: 0,
          count: 14,
          icon: '⚙️',
          metrics: [
            { label: 'Services', value: 14, icon: '📦', color: 'teal' },
            { label: 'Endpoints', value: 55, icon: '🔌', color: 'blue' },
            { label: 'Tests', value: 0, icon: '🧪', color: 'purple' },
            { label: 'Coverage', value: '0%', icon: '📊', color: 'orange' }
          ],
          keyDeliverables: [
            'Auth Service',
            'Tenant Service',
            'Graph Service',
            'Notification Service',
            'API Gateway'
          ]
        },
        {
          id: 'frontend-modules',
          type: 'FRONTEND',
          title: 'Frontend Application',
          description: 'Angular application with reusable components, state management, and responsive design.',
          status: 'Pending',
          progress: 0,
          count: 12,
          icon: '🖥️',
          metrics: [
            { label: 'Modules', value: 12, icon: '📦', color: 'blue' },
            { label: 'Components', value: 48, icon: '🧩', color: 'teal' },
            { label: 'Tests', value: 0, icon: '🧪', color: 'purple' },
            { label: 'Coverage', value: '0%', icon: '📊', color: 'orange' }
          ],
          keyDeliverables: [
            'Core Module',
            'Auth Module',
            'Dashboard Module',
            'Graph Visualization',
            'Admin Module'
          ]
        },
        {
          id: 'infrastructure',
          type: 'INFRASTRUCTURE',
          title: 'Infrastructure',
          description: 'Cloud infrastructure, containerization, orchestration, and deployment configurations.',
          status: 'Pending',
          progress: 0,
          count: 8,
          icon: '☁️',
          metrics: [
            { label: 'Terraform', value: 8, icon: '📜', color: 'purple' },
            { label: 'Containers', value: 6, icon: '🐳', color: 'blue' },
            { label: 'Secrets', value: 12, icon: '🔐', color: 'orange' },
            { label: 'Envs', value: 3, icon: '🌍', color: 'green' }
          ],
          keyDeliverables: [
            'Terraform Modules',
            'Docker Configurations',
            'Kubernetes Manifests',
            'CI/CD Pipelines'
          ]
        },
        {
          id: 'database-implementation',
          type: 'DATABASE_IMPL',
          title: 'Database Implementation',
          description: 'Neo4j database setup, schema creation, indexes, and seed data.',
          status: 'Pending',
          progress: 0,
          count: 6,
          icon: '🗄️',
          metrics: [
            { label: 'Schemas', value: 3, icon: '📋', color: 'teal' },
            { label: 'Migrations', value: 8, icon: '🔄', color: 'blue' },
            { label: 'Seeds', value: 5, icon: '🌱', color: 'green' },
            { label: 'Indexes', value: 12, icon: '📇', color: 'purple' }
          ],
          keyDeliverables: [
            'Schema Scripts',
            'Migration Scripts',
            'Seed Data',
            'Backup Strategy'
          ]
        }
      ]
    }],

    // ========================================
    // PHASE 4: TEST
    // ========================================
    ['phase-4-test', {
      phase: 'Phase 4',
      title: 'Test',
      status: 'Pending',
      progress: 0,
      description: 'Quality assurance phase including unit testing, integration testing, performance testing, and security testing.',
      metrics: [
        { label: 'Test Cases', value: 0, icon: '📋', color: 'teal' },
        { label: 'Executed', value: 0, icon: '▶️', color: 'blue' },
        { label: 'Passed', value: 0, icon: '✅', color: 'green' },
        { label: 'Failed', value: 0, icon: '❌', color: 'orange' },
        { label: 'Coverage', value: '0%', icon: '📊', color: 'purple' }
      ],
      timeline: {
        start: 'Jan 2025',
        end: 'Mar 2025',
        duration: '12 weeks'
      },
      keyDeliverables: [
        'Test Strategy Document',
        'Test Plans',
        'Unit Test Suite',
        'Integration Test Suite',
        'Performance Test Results',
        'Security Audit Report',
        'UAT Sign-off'
      ],
      requirementTypes: [
        {
          id: 'unit-testing',
          type: 'UNIT_TEST',
          title: 'Unit Testing',
          description: 'Isolated component and function testing with mocked dependencies.',
          status: 'Pending',
          progress: 0,
          count: 0,
          icon: '🧪',
          metrics: [
            { label: 'Test Cases', value: 0, icon: '📋', color: 'teal' },
            { label: 'Coverage', value: '0%', icon: '📊', color: 'blue' },
            { label: 'Passed', value: 0, icon: '✅', color: 'green' },
            { label: 'Failed', value: 0, icon: '❌', color: 'orange' }
          ],
          keyDeliverables: [
            'Unit Test Suite',
            'Mock Configurations',
            'Coverage Reports'
          ]
        },
        {
          id: 'integration-testing',
          type: 'INTEGRATION_TEST',
          title: 'Integration Testing',
          description: 'End-to-end testing of service interactions and API contracts.',
          status: 'Pending',
          progress: 0,
          count: 0,
          icon: '🔗',
          metrics: [
            { label: 'Test Cases', value: 0, icon: '📋', color: 'teal' },
            { label: 'APIs Tested', value: 0, icon: '🔌', color: 'blue' },
            { label: 'Passed', value: 0, icon: '✅', color: 'green' },
            { label: 'Failed', value: 0, icon: '❌', color: 'orange' }
          ],
          keyDeliverables: [
            'Integration Test Suite',
            'Test Environment Setup',
            'API Contract Tests'
          ]
        },
        {
          id: 'performance-testing',
          type: 'PERFORMANCE_TEST',
          title: 'Performance Testing',
          description: 'Load testing, stress testing, and performance benchmarking.',
          status: 'Pending',
          progress: 0,
          count: 0,
          icon: '⚡',
          metrics: [
            { label: 'Scenarios', value: 0, icon: '📋', color: 'teal' },
            { label: 'Load Tests', value: 0, icon: '📈', color: 'blue' },
            { label: 'Stress Tests', value: 0, icon: '💪', color: 'orange' },
            { label: 'Benchmarks', value: 0, icon: '🎯', color: 'green' }
          ],
          keyDeliverables: [
            'Performance Test Plan',
            'JMeter Scripts',
            'Performance Report',
            'Optimization Recommendations'
          ]
        },
        {
          id: 'security-testing',
          type: 'SECURITY_TEST',
          title: 'Security Testing',
          description: 'Vulnerability assessment, penetration testing, and security audit.',
          status: 'Pending',
          progress: 0,
          count: 0,
          icon: '🔐',
          metrics: [
            { label: 'Scans', value: 0, icon: '🔍', color: 'purple' },
            { label: 'Vulnerabilities', value: 0, icon: '⚠️', color: 'orange' },
            { label: 'Critical', value: 0, icon: '🔴', color: 'orange' },
            { label: 'Resolved', value: 0, icon: '✅', color: 'green' }
          ],
          keyDeliverables: [
            'Security Audit Report',
            'Penetration Test Report',
            'OWASP Compliance Checklist',
            'Remediation Plan'
          ]
        }
      ]
    }]
  ]);

  getFactSheet(pagePath: string): FactSheetData | null {
    const normalizedPath = pagePath.toLowerCase();

    // Check for direct match
    if (this.factSheets.has(pagePath)) {
      return this.factSheets.get(pagePath) || null;
    }

    // Check for Phase 1 Requirements overview page
    if (normalizedPath === 'requirements/overview' ||
        normalizedPath === 'requirements-overview' ||
        normalizedPath.includes('phase-1') ||
        normalizedPath.includes('phase1')) {
      return this.factSheets.get('phase-1-requirements') || null;
    }

    // Check for Phase 2 Design overview page
    if (normalizedPath === 'design/overview' ||
        normalizedPath === 'design-overview' ||
        normalizedPath.includes('phase-2') ||
        normalizedPath.includes('phase2')) {
      return this.factSheets.get('phase-2-design') || null;
    }

    // Check for Phase 3 Build overview page
    if (normalizedPath === 'build/overview' ||
        normalizedPath === 'build-overview' ||
        normalizedPath.includes('phase-3') ||
        normalizedPath.includes('phase3')) {
      return this.factSheets.get('phase-3-build') || null;
    }

    // Check for Phase 4 Test overview page
    if (normalizedPath === 'test/overview' ||
        normalizedPath === 'test-overview' ||
        normalizedPath.includes('phase-4') ||
        normalizedPath.includes('phase4')) {
      return this.factSheets.get('phase-4-test') || null;
    }

    return null;
  }

  getRequirementTypeSheet(phaseKey: string, typeId: string): RequirementTypeSheet | null {
    const phaseSheet = this.factSheets.get(phaseKey);
    if (!phaseSheet?.requirementTypes) {
      return null;
    }
    return phaseSheet.requirementTypes.find(rt => rt.id === typeId) || null;
  }

  isPhaseOverviewPage(pagePath: string): boolean {
    const phaseOverviewPaths = [
      'phase-1-requirements',
      'phase-2-design',
      'phase-3-build',
      'phase-4-test',
      'requirements-overview',
      'design-overview',
      'build-overview',
      'test-overview'
    ];

    return phaseOverviewPaths.some(p => pagePath.includes(p) || pagePath === p);
  }
}
