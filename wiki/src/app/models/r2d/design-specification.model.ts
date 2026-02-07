export type DesignSpecificationStatus = 'DRAFT' | 'IN_REVIEW' | 'APPROVED' | 'DEPRECATED';
export type DesignSpecificationType = 'ARCHITECTURE' | 'API' | 'DATABASE' | 'UI_UX' | 'INTEGRATION';

export interface DesignSpecification {
  id: string;
  workspaceId: string;
  requirementId?: string;
  name: string;
  description?: string;
  type: DesignSpecificationType;
  status: DesignSpecificationStatus;
  version: string;
  documentUrl?: string;
  diagramUrl?: string;
  author?: string;
  reviewers?: string[];
  approvedBy?: string;
  approvedDate?: string;
  technologies?: string[];
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateDesignSpecificationRequest {
  requirementId?: string;
  name: string;
  description?: string;
  type: DesignSpecificationType;
  status?: DesignSpecificationStatus;
  version?: string;
  documentUrl?: string;
  diagramUrl?: string;
  author?: string;
  reviewers?: string[];
  technologies?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateDesignSpecificationRequest {
  name?: string;
  description?: string;
  type?: DesignSpecificationType;
  status?: DesignSpecificationStatus;
  version?: string;
  documentUrl?: string;
  diagramUrl?: string;
  author?: string;
  reviewers?: string[];
  approvedBy?: string;
  technologies?: string[];
  metadata?: Record<string, unknown>;
}

export interface DesignSpecificationStats {
  total: number;
  byStatus: Record<DesignSpecificationStatus, number>;
  byType: Record<DesignSpecificationType, number>;
}
