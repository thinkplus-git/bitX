/**
 * Stakeholder Model - IT4IT S2P Value Stream
 * Key person with interest in initiatives/projects
 */

export enum StakeholderType {
  BUSINESS_OWNER = 'BUSINESS_OWNER',
  EXECUTIVE_SPONSOR = 'EXECUTIVE_SPONSOR',
  PROJECT_MANAGER = 'PROJECT_MANAGER',
  TECHNICAL_LEAD = 'TECHNICAL_LEAD',
  END_USER = 'END_USER',
  SUBJECT_MATTER_EXPERT = 'SUBJECT_MATTER_EXPERT',
  VENDOR = 'VENDOR',
  REGULATORY = 'REGULATORY',
  EXTERNAL_PARTNER = 'EXTERNAL_PARTNER',
  OTHER = 'OTHER'
}

export interface Stakeholder {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  stakeholderType: StakeholderType;
  email?: string;
  phone?: string;
  organization?: string;
  department?: string;
  role?: string;
  influenceLevel?: string;
  interestLevel?: string;
  engagementStrategy?: string;
  communicationPreference?: string;
  expectations?: string;
  concerns?: string;
  supportLevel?: string;
  isActive?: boolean;
  notes?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface StakeholderStats {
  total: number;
  byType?: Record<string, number>;
  activeCount?: number;
}

export interface CreateStakeholderRequest {
  name: string;
  description?: string;
  stakeholderType?: StakeholderType;
  email?: string;
  phone?: string;
  organization?: string;
  department?: string;
  role?: string;
  influenceLevel?: string;
  interestLevel?: string;
  engagementStrategy?: string;
  communicationPreference?: string;
  expectations?: string;
  concerns?: string;
  supportLevel?: string;
  isActive?: boolean;
  notes?: string;
  tags?: string[];
}

export interface UpdateStakeholderRequest {
  name: string;
  description?: string;
  stakeholderType: StakeholderType;
  email?: string;
  phone?: string;
  organization?: string;
  department?: string;
  role?: string;
  influenceLevel?: string;
  interestLevel?: string;
  engagementStrategy?: string;
  communicationPreference?: string;
  expectations?: string;
  concerns?: string;
  supportLevel?: string;
  isActive?: boolean;
  notes?: string;
  tags?: string[];
}
