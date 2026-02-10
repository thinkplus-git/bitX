/**
 * Product Health Model - IT4IT Value Stream Health Metrics
 */

export interface ValueStreamMetrics {
  total: number;
  open: number;
  critical: number;
}

export interface ProductHealth {
  productId: string;
  productName: string;
  status: string;
  s2p: ValueStreamMetrics;
  r2d: ValueStreamMetrics;
  r2f: ValueStreamMetrics;
  d2c: ValueStreamMetrics;
  overallScore: number;
  healthStatus: 'HEALTHY' | 'WARNING' | 'CRITICAL';
}

export interface ValueStreamSummary {
  total: number;
  open: number;
  critical: number;
}

export interface Dashboard {
  workspaceId: string;
  workspaceName: string;
  totalProducts: number;
  healthyProducts: number;
  warningProducts: number;
  criticalProducts: number;
  s2pSummary: ValueStreamSummary;
  r2dSummary: ValueStreamSummary;
  r2fSummary: ValueStreamSummary;
  d2cSummary: ValueStreamSummary;
  products: ProductHealth[];
}

export interface S2PArtifacts {
  valueStream: string;
  productId: string;
  strategies: any[];
  initiatives: any[];
  demands: any[];
  policies: any[];
}

export interface R2DArtifacts {
  valueStream: string;
  productId: string;
  requirements: any[];
  defects: any[];
  releases: any[];
}

export interface R2FArtifacts {
  valueStream: string;
  productId: string;
  offers: any[];
  subscriptions: any[];
  usageRecords: any[];
}

export interface D2CArtifacts {
  valueStream: string;
  productId: string;
  incidents: any[];
  problems: any[];
  changes: any[];
}

export type ValueStreamArtifacts = S2PArtifacts | R2DArtifacts | R2FArtifacts | D2CArtifacts;
