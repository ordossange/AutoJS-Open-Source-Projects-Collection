import { Injectable, Logger } from '@nestjs/common';

/**
 * Mock MTN Payout Service for E2E tests
 * Returns mock provider references without making real API calls
 */
@Injectable()
export class MockMtnPayoutService {
  private readonly logger = new Logger('MockMtnPayoutService');

  async requestPayout(request: {
    amount: number;
    phoneNumber: string;
    externalId: string;
    description: string;
  }): Promise<string> {
    this.logger.log(
      `[MOCK] MTN payout request: ${request.amount} GHS to ${request.phoneNumber}`,
    );

    // Simulate successful payout initiation
    const mockReference = `mock-mtn-${Date.now()}-${Math.random().toString(36).substring(7)}`;

    // Validate phone number format (basic check)
    if (!this.validatePhoneNumber(request.phoneNumber)) {
      throw new Error('Invalid MTN phone number');
    }

    return mockReference;
  }

  async checkPayoutStatus(providerReference: string): Promise<{
    status: string;
    providerTransactionId?: string;
    reason?: string;
  }> {
    this.logger.log(`[MOCK] Checking MTN payout status: ${providerReference}`);

    // Always return successful for tests
    return {
      status: 'COMPLETED',
      providerTransactionId: `mtn-txn-${Date.now()}`,
    };
  }

  async getAccountBalance(): Promise<number> {
    this.logger.log('[MOCK] Getting MTN account balance');

    // Return mock balance
    return 1000000;
  }

  private validatePhoneNumber(phone: string): boolean {
    const cleaned = phone.replace(/[\s-]/g, '');
    const mtnPrefixes = ['024', '054', '055', '059'];

    if (/^0\d{9}$/.test(cleaned)) {
      return mtnPrefixes.includes(cleaned.substring(0, 3));
    }
    if (/^233\d{9}$/.test(cleaned)) {
      return mtnPrefixes.includes('0' + cleaned.substring(3, 5));
    }
    return false;
  }
}

/**
 * Mock Vodafone Payout Service for E2E tests
 */
@Injectable()
export class MockVodafonePayoutService {
  private readonly logger = new Logger('MockVodafonePayoutService');

  async requestPayout(request: {
    amount: number;
    phoneNumber: string;
    externalId: string;
    description: string;
  }): Promise<string> {
    this.logger.log(
      `[MOCK] Vodafone payout request: ${request.amount} GHS to ${request.phoneNumber}`,
    );

    const mockReference = `mock-vodafone-${Date.now()}-${Math.random().toString(36).substring(7)}`;

    return mockReference;
  }

  async checkPayoutStatus(providerReference: string): Promise<{
    status: string;
    providerTransactionId?: string;
    reason?: string;
  }> {
    this.logger.log(
      `[MOCK] Checking Vodafone payout status: ${providerReference}`,
    );

    return {
      status: 'COMPLETED',
      providerTransactionId: `vodafone-txn-${Date.now()}`,
    };
  }

  async getAccountBalance(): Promise<number> {
    this.logger.log('[MOCK] Getting Vodafone account balance');

    return 1000000;
  }
}

/**
 * Mock Airtel Payout Service for E2E tests
 */
@Injectable()
export class MockAirtelPayoutService {
  private readonly logger = new Logger('MockAirtelPayoutService');

  async requestPayout(request: {
    amount: number;
    phoneNumber: string;
    externalId: string;
    description: string;
  }): Promise<string> {
    this.logger.log(
      `[MOCK] Airtel payout request: ${request.amount} GHS to ${request.phoneNumber}`,
    );

    const mockReference = `mock-airtel-${Date.now()}-${Math.random().toString(36).substring(7)}`;

    return mockReference;
  }

  async checkPayoutStatus(providerReference: string): Promise<{
    status: string;
    providerTransactionId?: string;
    reason?: string;
  }> {
    this.logger.log(
      `[MOCK] Checking Airtel payout status: ${providerReference}`,
    );

    return {
      status: 'COMPLETED',
      providerTransactionId: `airtel-txn-${Date.now()}`,
    };
  }

  async getAccountBalance(): Promise<number> {
    this.logger.log('[MOCK] Getting Airtel account balance');

    return 1000000;
  }
}
