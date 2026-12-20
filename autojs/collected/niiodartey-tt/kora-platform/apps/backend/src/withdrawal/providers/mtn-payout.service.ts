import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import axios from 'axios';
import { v4 as uuidv4 } from 'uuid';
import { maskPhone } from '../../common/utils/mask-pii';

interface PayoutRequest {
  amount: number;
  phoneNumber: string;
  externalId: string;
  description: string;
}

interface PayoutStatus {
  status: string;
  providerTransactionId?: string;
  reason?: string;
}

interface MTNAuthResponse {
  access_token: string;
  expires_in: number;
}

interface MTNTransferResponse {
  status: string;
  financialTransactionId?: string;
  reason?: string;
}

interface MTNBalanceResponse {
  availableBalance: string;
  currency: string;
}

@Injectable()
export class MtnPayoutService {
  private readonly logger = new Logger(MtnPayoutService.name);
  private readonly client: any; // Simplified type
  private readonly apiUrl: string;
  private readonly subscriptionKey: string;
  private readonly apiUser: string;
  private readonly apiKey: string;

  constructor(
    private config: ConfigService,
    @InjectRedis() private redis: Redis,
  ) {
    this.apiUrl = this.config.get<string>('app.momo.mtn.apiUrl')!;
    this.subscriptionKey = this.config.get<string>(
      'app.momo.mtn.disbursement.primaryKey',
    )!;
    this.apiUser = this.config.get<string>(
      'app.momo.mtn.disbursement.apiUser',
    )!;
    this.apiKey = this.config.get<string>('app.momo.mtn.disbursement.apiKey')!;

    this.client = axios.create({
      baseURL: `${this.apiUrl}/disbursement/v1_0`,
      timeout: 30000,
      headers: {
        'Ocp-Apim-Subscription-Key': this.subscriptionKey,
        'Content-Type': 'application/json',
      },
    });
  }

  async requestPayout(request: PayoutRequest): Promise<string> {
    if (!this.validatePhoneNumber(request.phoneNumber)) {
      throw new BadRequestException('Invalid MTN phone number');
    }

    const normalizedPhone = this.normalizePhoneNumber(request.phoneNumber);
    const referenceId = uuidv4();
    const accessToken = await this.getAccessToken();
    const isSandbox = this.apiUrl.includes('sandbox');
    const currency = isSandbox ? 'EUR' : 'GHS';

    try {
      await this.client.post(
        '/transfer',
        {
          amount: request.amount.toString(),
          currency,
          externalId: request.externalId,
          payee: {
            partyIdType: 'MSISDN',
            partyId: normalizedPhone,
          },
          payerMessage: request.description || 'Withdrawal',
          payeeNote: `Withdrawal ${request.externalId}`,
        },
        {
          headers: {
            Authorization: `Bearer ${accessToken}`,
            'X-Reference-Id': referenceId,
            'X-Target-Environment': isSandbox ? 'sandbox' : 'live',
          },
        },
      );

      this.logger.log('MTN payout initiated', {
        referenceId,
        amount: request.amount,
        phone: maskPhone(normalizedPhone),
        externalId: request.externalId,
      });

      return referenceId;
    } catch (error: any) {
      this.logger.error('MTN payout request failed', {
        error: error.response?.data || error.message,
        referenceId,
        phone: maskPhone(normalizedPhone),
      });

      throw new BadRequestException(
        error.response?.data?.message || 'Failed to initiate MTN payout',
      );
    }
  }

  async checkPayoutStatus(providerReference: string): Promise<PayoutStatus> {
    const accessToken = await this.getAccessToken();

    try {
      const response = await this.client.get(`/transfer/${providerReference}`, {
        headers: {
          Authorization: `Bearer ${accessToken}`,
          'X-Target-Environment': this.apiUrl.includes('sandbox')
            ? 'sandbox'
            : 'live',
        },
      });

      return {
        status: this.mapStatus(response.data.status),
        providerTransactionId: response.data.financialTransactionId,
        reason: response.data.reason,
      };
    } catch (error) {
      this.logger.error('MTN status check failed', error);
      throw new BadRequestException('Failed to check MTN payout status');
    }
  }

  async getAccountBalance(): Promise<number> {
    const accessToken = await this.getAccessToken();

    try {
      const response = await this.client.get('/account/balance', {
        headers: {
          Authorization: `Bearer ${accessToken}`,
          'X-Target-Environment': this.apiUrl.includes('sandbox')
            ? 'sandbox'
            : 'live',
        },
      });

      return parseFloat(response.data.availableBalance);
    } catch (error) {
      this.logger.error('MTN balance check failed', error);
      throw error;
    }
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

  private normalizePhoneNumber(phone: string): string {
    const cleaned = phone.replace(/[\s-]/g, '');
    if (cleaned.startsWith('0')) return '233' + cleaned.substring(1);
    if (cleaned.startsWith('+233')) return cleaned.substring(1);
    if (cleaned.startsWith('233')) return cleaned;
    throw new BadRequestException('Invalid phone number format');
  }

  private async getAccessToken(): Promise<string> {
    const cacheKey = 'mtn:disbursement:access_token';
    const cached = await this.redis.get(cacheKey);
    if (cached) return cached;

    try {
      const credentials = Buffer.from(
        `${this.apiUser}:${this.apiKey}`,
      ).toString('base64');

      const response = await axios.post(
        `${this.apiUrl}/disbursement/token/`,
        {},
        {
          headers: {
            Authorization: `Basic ${credentials}`,
            'Ocp-Apim-Subscription-Key': this.subscriptionKey,
            'Content-Type': 'application/json',
          },
        },
      );

      const { access_token, expires_in } = response.data as any;
      const ttl = Math.max(expires_in - 300, 60);
      await this.redis.setex(cacheKey, ttl, access_token);

      this.logger.log('MTN disbursement token refreshed');

      return access_token;
    } catch (error: any) {
      this.logger.error('Failed to get MTN disbursement token', {
        error: error.response?.data || error.message,
      });
      throw new BadRequestException('Failed to authenticate with MTN');
    }
  }

  private mapStatus(mtnStatus: string): string {
    switch (mtnStatus.toUpperCase()) {
      case 'SUCCESSFUL':
        return 'COMPLETED';
      case 'FAILED':
        return 'FAILED';
      case 'PENDING':
      default:
        return 'PROCESSING';
    }
  }
}
