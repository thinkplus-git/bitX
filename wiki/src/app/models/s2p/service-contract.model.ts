/**
 * ServiceContract Model - IT4IT S2P Value Stream
 * Agreement for service delivery
 */

export enum ContractStatus {
  DRAFT = 'DRAFT',
  UNDER_NEGOTIATION = 'UNDER_NEGOTIATION',
  PENDING_APPROVAL = 'PENDING_APPROVAL',
  ACTIVE = 'ACTIVE',
  SUSPENDED = 'SUSPENDED',
  EXPIRED = 'EXPIRED',
  TERMINATED = 'TERMINATED',
  RENEWED = 'RENEWED'
}

export interface ServiceContract {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  conceptualServiceId?: string;
  status: ContractStatus;
  contractType?: string;
  version?: string;
  startDate?: string;
  endDate?: string;
  renewalDate?: string;
  provider?: string;
  consumer?: string;
  value?: number;
  currency?: string;
  slaDefinition?: string;
  availabilityTarget?: string;
  responseTimeTarget?: string;
  supportHours?: string;
  escalationPath?: string;
  penalties?: string;
  termsAndConditions?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ServiceContractStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
  totalValue?: number;
}

export interface CreateServiceContractRequest {
  name: string;
  description?: string;
  conceptualServiceId?: string;
  status?: ContractStatus;
  contractType?: string;
  version?: string;
  startDate?: string;
  endDate?: string;
  renewalDate?: string;
  provider?: string;
  consumer?: string;
  value?: number;
  currency?: string;
  slaDefinition?: string;
  availabilityTarget?: string;
  responseTimeTarget?: string;
  supportHours?: string;
  escalationPath?: string;
  penalties?: string;
  termsAndConditions?: string;
  tags?: string[];
}

export interface UpdateServiceContractRequest {
  name: string;
  description?: string;
  conceptualServiceId?: string;
  status: ContractStatus;
  contractType?: string;
  version?: string;
  startDate?: string;
  endDate?: string;
  renewalDate?: string;
  provider?: string;
  consumer?: string;
  value?: number;
  currency?: string;
  slaDefinition?: string;
  availabilityTarget?: string;
  responseTimeTarget?: string;
  supportHours?: string;
  escalationPath?: string;
  penalties?: string;
  termsAndConditions?: string;
  tags?: string[];
}
