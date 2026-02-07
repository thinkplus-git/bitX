/**
 * ConceptualService Model - IT4IT S2P Value Stream
 * Blueprint for a service
 */

export enum ConceptualServiceStatus {
  CONCEPTUAL = 'CONCEPTUAL',
  DESIGNING = 'DESIGNING',
  DESIGNED = 'DESIGNED',
  APPROVED = 'APPROVED',
  IMPLEMENTING = 'IMPLEMENTING',
  ACTIVE = 'ACTIVE',
  DEPRECATED = 'DEPRECATED',
  RETIRED = 'RETIRED'
}

export interface ConceptualService {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  portfolioId?: string;
  status: ConceptualServiceStatus;
  serviceType?: string;
  serviceCategory?: string;
  owner?: string;
  architect?: string;
  version?: string;
  capabilities?: string;
  interfaces?: string;
  dependencies?: string;
  qualityAttributes?: string;
  constraints?: string;
  assumptions?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ConceptualServiceStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
}

export interface CreateConceptualServiceRequest {
  name: string;
  description?: string;
  portfolioId?: string;
  status?: ConceptualServiceStatus;
  serviceType?: string;
  serviceCategory?: string;
  owner?: string;
  architect?: string;
  version?: string;
  capabilities?: string;
  interfaces?: string;
  dependencies?: string;
  qualityAttributes?: string;
  constraints?: string;
  assumptions?: string;
  tags?: string[];
}

export interface UpdateConceptualServiceRequest {
  name: string;
  description?: string;
  portfolioId?: string;
  status: ConceptualServiceStatus;
  serviceType?: string;
  serviceCategory?: string;
  owner?: string;
  architect?: string;
  version?: string;
  capabilities?: string;
  interfaces?: string;
  dependencies?: string;
  qualityAttributes?: string;
  constraints?: string;
  assumptions?: string;
  tags?: string[];
}
