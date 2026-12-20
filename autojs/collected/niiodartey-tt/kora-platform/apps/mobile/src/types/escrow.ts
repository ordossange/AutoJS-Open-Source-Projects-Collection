export type EscrowStatus = 
  | 'PENDING'
  | 'FUNDED'
  | 'GOODS_SHIPPED'
  | 'GOODS_DELIVERED'
  | 'DISPUTED'
  | 'COMPLETED'
  | 'CANCELLED'
  | 'REFUNDED';

export interface Escrow {
  id: string;
  reference: string;
  sellerId: string;
  buyerId: string;
  sellerName: string;
  buyerName: string;
  itemDescription: string;
  amount: string;
  platformFee: string;
  totalAmount: string;
  status: EscrowStatus;
  requireDelivery: boolean;
  createdAt: string;
  fundedAt?: string;
  deliveredAt?: string;
  completedAt?: string;
  expiresAt?: string;
}

export interface EscrowSummary {
  totalInEscrows: string;
  activeCount: number;
  breakdown: {
    PENDING: string;
    FUNDED: string;
    GOODS_SHIPPED: string;
    GOODS_DELIVERED: string;
  };
}