export type DisputeReason = 
  | 'NON_DELIVERY'
  | 'DAMAGED_GOODS'
  | 'WRONG_ITEM'
  | 'QUALITY_ISSUE'
  | 'PARTIAL_DELIVERY';

export type DisputeStatus = 
  | 'OPEN'
  | 'AI_ANALYZING'
  | 'ADMIN_REVIEW'
  | 'RESOLVED'
  | 'CLOSED';

export interface Dispute {
  id: string;
  escrowId: string;
  openedBy: string;
  reason: DisputeReason;
  description: string;
  evidence: string[];
  status: DisputeStatus;
  resolution?: 'FULL_REFUND' | 'FULL_RELEASE' | 'PARTIAL_RELEASE';
  resolutionDetails?: string;
  createdAt: string;
  resolvedAt?: string;
}