/**
 * ServicePortfolio Model - IT4IT S2P Value Stream
 * Collection of IT services
 */

export enum ServicePortfolioStatus {
  DRAFT = 'DRAFT',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  ACTIVE = 'ACTIVE',
  DEPRECATED = 'DEPRECATED',
  RETIRED = 'RETIRED',
  ARCHIVED = 'ARCHIVED'
}

export interface ServicePortfolio {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: ServicePortfolioStatus;
  owner?: string;
  portfolioManager?: string;
  category?: string;
  businessDomain?: string;
  strategicAlignment?: string;
  investmentProfile?: string;
  riskProfile?: string;
  version?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ServicePortfolioStats {
  total: number;
  byStatus?: Record<string, number>;
  byCategory?: Record<string, number>;
}

export interface CreateServicePortfolioRequest {
  name: string;
  description?: string;
  status?: ServicePortfolioStatus;
  owner?: string;
  portfolioManager?: string;
  category?: string;
  businessDomain?: string;
  strategicAlignment?: string;
  investmentProfile?: string;
  riskProfile?: string;
  version?: string;
  tags?: string[];
}

export interface UpdateServicePortfolioRequest {
  name: string;
  description?: string;
  status: ServicePortfolioStatus;
  owner?: string;
  portfolioManager?: string;
  category?: string;
  businessDomain?: string;
  strategicAlignment?: string;
  investmentProfile?: string;
  riskProfile?: string;
  version?: string;
  tags?: string[];
}
