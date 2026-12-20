export interface PaymentRequest {
  amount: number;
  currency: string;
  phoneNumber: string;
  externalId: string; // Our internal payment ID
  description?: string;
}

export interface PaymentStatus {
  status: 'PENDING' | 'COMPLETED' | 'FAILED';
  providerReference: string; // Provider's transaction ID
  providerTransactionId?: string; // Financial transaction ID
  amount?: number;
  currency?: string;
  failureReason?: string;
}

export interface IPaymentProvider {
  /**
   * Provider name (MTN, VODAFONE, AIRTELTIGO)
   */
  getProviderName(): string;

  /**
   * Get the float account code for this provider
   * Maps to: FLOAT_MTN, FLOAT_VODAFONE, FLOAT_AIRTELTIGO
   */
  getProviderAccountCode(): string;

  /**
   * Initiate a collection request
   * Returns provider reference ID
   */
  initiateCollection(request: PaymentRequest): Promise<string>;

  /**
   * Check payment status
   */
  checkPaymentStatus(providerReference: string): Promise<PaymentStatus>;

  /**
   * Validate phone number for this provider
   */
  validatePhoneNumber(phone: string): boolean;

  /**
   * Get provider account balance (optional)
   */
  getAccountBalance?(): Promise<{ availableBalance: string; currency: string }>;
}
