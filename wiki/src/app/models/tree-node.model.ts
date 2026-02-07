/**
 * Tree Node Model for Wiki Navigation
 * BitX Wiki - Pure Angular Implementation
 */
export interface TreeNode {
  id: string;
  text: string;
  icon?: string;
  expanded?: boolean;
  selected?: boolean;
  path?: string;
  children?: TreeNode[];
  badge?: string;
  badgeColor?: 'green' | 'blue' | 'orange' | 'gray';
  description?: string;
  section?: string;
}

export interface WikiPage {
  id: string;
  title: string;
  path: string;
  content?: string;
  lastModified?: Date;
  icon?: string;
  status?: 'complete' | 'in-progress' | 'pending' | 'new' | 'updated';
  badge?: string;
  description?: string;
  relatedPages?: string[];
}

export interface RelatedLink {
  title: string;
  path: string;
  description?: string;
}

export interface TableOfContentsItem {
  id: string;
  text: string;
  level: number;
  active?: boolean;
}

/**
 * Definition model for glossary/abbreviations system
 * Supports WCAG 3.1.3 (Unusual Words) and 3.1.4 (Abbreviations)
 */
export interface Definition {
  id: string;
  term: string;
  fullForm?: string;
  description: string;
  category?: string;
  isAbbreviation: boolean;
  caseSensitive: boolean;
  createdAt?: string;
  updatedAt?: string;
}

/**
 * Statistics response from definitions API
 */
export interface DefinitionStats {
  total: number;
}
