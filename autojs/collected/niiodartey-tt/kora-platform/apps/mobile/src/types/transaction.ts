export type TransactionType = 
  | 'ESCROW_FUNDED'
  | 'ESCROW_RELEASED'
  | 'ESCROW_REFUNDED'
  | 'PAYMENT_REQUEST';

export interface Transaction {
  id: string;
  type: TransactionType;
  escrowId: string;
  escrowReference: string;
  itemDescription: string;
  amount: string;
  status: 'COMPLETED' | 'PENDING' | 'FAILED';
  direction: 'DEBIT' | 'CREDIT' | 'NEUTRAL';
  otherParty: string;
  createdAt: string;
}