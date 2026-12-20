export type PaymentProvider = 'MTN_MOMO' | 'VODAFONE_CASH' | 'AIRTEL_MONEY';

export interface DirectPayment {
  id: string;
  escrowId: string;
  provider: PaymentProvider;
  phoneNumber: string;
  amount: string;
  status: 'PENDING' | 'COMPLETED' | 'FAILED' | 'EXPIRED';
  providerReference?: string;
  createdAt: string;
  completedAt?: string;
}