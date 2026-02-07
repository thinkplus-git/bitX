/**
 * IT4IT Reference Architecture Models
 * System-level (global) data - shared across all workspaces
 */

export interface ValueStream {
  id: string;
  name: string;
  abbreviation: string;
  description?: string;
  sortOrder: number;
  color?: string;
  icon?: string;
  version?: string;
  capabilities?: Capability[];
  stages?: ValueStreamStage[];
}

export interface Capability {
  id: string;
  name: string;
  description?: string;
  valueStreamId: string;
  category?: string;
  sortOrder: number;
  icon?: string;
  version?: string;
}

export interface DataObjectSchema {
  id: string;
  name: string;
  description?: string;
  category?: string;
  valueStreamId: string;
  keyAttributes?: string[];
  relationships?: string[];
  icon?: string;
  color?: string;
  sortOrder: number;
  version?: string;
}

export interface ValueStreamStage {
  id: string;
  name: string;
  description?: string;
  valueStreamId: string;
  sortOrder: number;
  icon?: string;
  color?: string;
  version?: string;
}

export interface IT4ITStats {
  valueStreams: number;
  capabilities: number;
  dataObjectSchemas: number;
  valueStreamStages: number;
}
