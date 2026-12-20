export interface CreateEscrowDto {
  buyerContact: string;
  itemDescription: string;
  amount: string;
  requireDelivery: boolean;
}

export interface FundEscrowDto {
  escrowId: string;
  provider: PaymentProvider;
  phoneNumber: string;
  pin: string;
}

export interface ReleaseEscrowDto {
  escrowId: string;
  pin: string;
  rating?: number;
  review?: string;
}

export interface CreateDisputeDto {
  escrowId: string;
  reason: DisputeReason;
  description: string;
  evidence: File[];
}