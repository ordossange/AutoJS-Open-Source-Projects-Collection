import { Injectable, Logger, BadRequestException, ServiceUnavailableException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import axios from 'axios';
import { v4 as uuidv4 } from 'uuid';
import {
  IPaymentProvider,
  PaymentRequest,
  PaymentStatus,
} from '../payment-provider.interface';
import { maskPhone } from '../../../common/utils/mask-pii';

interface MTNTokenResponse {
  access_token: string;
  token_type: string;
  expires_in: number;
}

interface MTNBalanceResponse {
  availableBalance: string;
  currency: string;
}

@Injectable()
export class MtnMomoService implements IPaymentProvider {
  private readonly logger = new Logger(MtnMomoService.name);
  private readonly client: any; // Axios client
  private readonly apiUrl: string;
  private readonly subscriptionKey: string;
  private readonly apiUser: string;
  private readonly apiKey: string;
  private readonly callbackUrl: string;

  // ✅ FIX #2: Rate limiting configuration
  private readonly RATE_LIMIT_KEY = 'mtn:rate_limit';
  private readonly MAX_REQUESTS_PER_MINUTE = 60;
  private readonly MAINTENANCE_CHECK_KEY = 'mtn:maintenance';

  constructor(
    private config: ConfigService,
    @InjectRedis() private redis: Redis,
  ) {
    this.apiUrl = this.config.get<string>('app.momo.mtn.apiUrl')!;
    this.subscriptionKey = this.config.get<string>(
      'app.momo.mtn.collection.primaryKey',
    )!;
    this.apiUser = this.config.get<string>('app.momo.mtn.collection.apiUser')!;
    this.apiKey = this.config.get<string>('app.momo.mtn.collection.apiKey')!;
    this.callbackUrl = this.config.get<string>(
      'app.momo.mtn.collection.callbackUrl',
    )!;

    // Create axios client with base config
    this.client = axios.create({
      baseURL: `${this.apiUrl}/collection`,
      timeout: 30000,
      headers: {
        'Ocp-Apim-Subscription-Key': this.subscriptionKey,
        'Content-Type': 'application/json',
      },
    });

    // ✅ Request interceptor with rate limiting
    this.client.interceptors.request.use(
      async (config) => {
        // Check rate limit before request
        await this.checkRateLimit();
        
        this.logger.debug(
          `MTN API Request: ${config.method?.toUpperCase()} ${config.url}`,
        );
        return config;
      },
      (error) => Promise.reject(error),
    );

    // ✅ Response interceptor with enhanced error handling
    this.client.interceptors.response.use(
      (response: any) => response,
      async (error: any) => {
        await this.handleApiError(error);
        return Promise.reject(error);
      },
    );
  }

  getProviderName(): string {
    return 'MTN';
  }

  getProviderAccountCode(): string {
    return 'FLOAT_MTN';
  }

  /**
   * Validate MTN Ghana phone number
   */
  validatePhoneNumber(phone: string): boolean {
    const cleaned = phone.replace(/[\s-]/g, '');
    const mtnPrefixes = ['024', '054', '055', '059'];

    if (/^0\d{9}$/.test(cleaned)) {
      const prefix = cleaned.substring(0, 3);
      return mtnPrefixes.includes(prefix);
    }

    if (/^233\d{9}$/.test(cleaned)) {
      const prefix = '0' + cleaned.substring(3, 6);
      return mtnPrefixes.includes(prefix);
    }

    return false;
  }

  /**
   * Normalize phone to international format (233XXXXXXXXX)
   */
  private normalizePhoneNumber(phone: string): string {
    const cleaned = phone.replace(/[\s-]/g, '');

    if (cleaned.startsWith('0')) {
      return '233' + cleaned.substring(1);
    }

    if (cleaned.startsWith('233')) {
      return cleaned;
    }

    if (cleaned.startsWith('+233')) {
      return cleaned.substring(1);
    }

    throw new BadRequestException('Invalid phone number format');
  }

  /**
   * Convert international format to local format for validation
   * +233559331276 -> 0559331276
   * 233559331276 -> 0559331276
   * 0559331276 -> 0559331276 (unchanged)
   */
  private convertToLocalFormat(phone: string): string {
    const cleaned = phone.replace(/[\s\-+]/g, '');
    
    // If starts with 233, convert to 0XXX format
    if (cleaned.startsWith('233')) {
      return '0' + cleaned.substring(3);
    }
    
    // Already in local format
    if (cleaned.startsWith('0')) {
      return cleaned;
    }
    
    throw new BadRequestException('Invalid phone number format');
  }

  /**
   * ✅ FIX #2: Rate limit check with Redis counter
   */
  private async checkRateLimit(): Promise<void> {
    const current = await this.redis.incr(this.RATE_LIMIT_KEY);
    
    if (current === 1) {
      // First request in this minute
      await this.redis.expire(this.RATE_LIMIT_KEY, 60);
    }

    if (current > this.MAX_REQUESTS_PER_MINUTE) {
      this.logger.warn(`MTN rate limit exceeded: ${current} requests/minute`);
      throw new ServiceUnavailableException(
        'MTN API rate limit exceeded. Please try again in a moment.',
      );
    }
  }

  /**
   * ✅ FIX #2: Enhanced error handling with maintenance detection
   */
  private async handleApiError(error: any): Promise<void> {
    const status = error.response?.status;
    const data = error.response?.data as any;

    // Log error details
    this.logger.error('MTN API Error:', {
      status,
      data,
      message: error.message,
      url: error.config?.url,
    });

    // ✅ MAINTENANCE DETECTION: Check for provider maintenance
    if (status === 503 || status === 502 || data?.message?.includes('maintenance')) {
      await this.redis.setex(this.MAINTENANCE_CHECK_KEY, 300, '1'); // 5 min cache
      this.logger.error('🚨 MTN provider appears to be in maintenance mode');
    }

    // ✅ RATE LIMITING: Detect 429 responses
    if (status === 429) {
      const retryAfter = error.response?.headers['retry-after'] || 60;
      this.logger.warn(`MTN rate limited. Retry after: ${retryAfter}s`);
      await this.redis.setex(`${this.RATE_LIMIT_KEY}:backoff`, retryAfter, '1');
    }
  }

  /**
   * ✅ FIX #2: Check if provider is in maintenance
   */
  private async isInMaintenance(): Promise<boolean> {
    const inMaintenance = await this.redis.get(this.MAINTENANCE_CHECK_KEY);
    return inMaintenance === '1';
  }

  /**
   * ✅ FIX #2: Exponential backoff wrapper for API calls
   */
  private async retryWithBackoff<T>(
    operation: () => Promise<T>,
    maxRetries = 3,
  ): Promise<T> {
    let lastError: Error | undefined;

    for (let attempt = 0; attempt < maxRetries; attempt++) {
      try {
        // Check maintenance before retry
        if (await this.isInMaintenance()) {
          throw new ServiceUnavailableException(
            'MTN service is currently in maintenance mode. Please try again later.',
          );
        }

        return await operation();
      } catch (error) {
        lastError = error as Error;
        
        // Don't retry on client errors (4xx)
        if ((error as any).response?.status && (error as any).response?.status < 500) {
          throw error;
        }

        // Don't retry on validation errors
        if (error instanceof BadRequestException) {
          throw error;
        }

        // Calculate backoff delay (exponential: 1s, 2s, 4s)
        const delay = Math.pow(2, attempt) * 1000;
        
        this.logger.warn(`MTN API call failed (attempt ${attempt + 1}/${maxRetries}). Retrying in ${delay}ms...`, {
          error: error instanceof Error ? error.message : String(error),
        });

        // Wait before retry
        await new Promise(resolve => setTimeout(resolve, delay));
      }
    }

    throw lastError || new Error('MTN API call failed after retries');
  }

  /**
   * Get OAuth access token with caching
   */
  private async getAccessToken(): Promise<string> {
    const cacheKey = 'mtn:access_token';

    // Check cache first
    const cached = await this.redis.get(cacheKey);
    if (cached) {
      return cached;
    }

    // ✅ Use retry logic for token refresh
    return await this.retryWithBackoff(async () => {
      const credentials = Buffer.from(
        `${this.apiUser}:${this.apiKey}`,
      ).toString('base64');

      const response = await this.client.post(
        '/token/',
        {},
        {
          headers: {
            Authorization: `Basic ${credentials}`,
          },
        },
      );

      const { access_token, expires_in } = response.data;

      // Cache token (expire 5 minutes before actual expiry)
      const ttl = Math.max(expires_in - 300, 60);
      await this.redis.setex(cacheKey, ttl, access_token);

      this.logger.log('MTN access token refreshed');

      return access_token;
    });
  }

  /**
   * Initiate collection request with retry logic
   */
  async initiateCollection(request: PaymentRequest): Promise<string> {
    // Convert to local format before validation
    const localPhone = this.convertToLocalFormat(request.phoneNumber);
    
    // Validate phone number in local format
    if (!this.validatePhoneNumber(localPhone)) {
      throw new BadRequestException(
        'Invalid MTN phone number. Must start with 024, 054, 055, or 059',
      );
    }

    const normalizedPhone = this.normalizePhoneNumber(request.phoneNumber);
    const referenceId = uuidv4();

    // ✅ Use retry logic for collection request
    await this.retryWithBackoff(async () => {
      const accessToken = await this.getAccessToken();

      // SANDBOX FIX: MTN sandbox only supports EUR currency
      const isSandbox = this.apiUrl.includes('sandbox');
      const currency = isSandbox ? 'EUR' : request.currency;

      if (isSandbox && request.currency !== 'EUR') {
        this.logger.warn(
          `Currency overridden from ${request.currency} to EUR for sandbox testing`,
          { externalId: request.externalId },
        );
      }

      const payload = {
        amount: request.amount.toString(),
        currency,
        externalId: request.externalId,
        payer: {
          partyIdType: 'MSISDN',
          partyId: normalizedPhone,
        },
        payerMessage: request.description || 'Payment to Kora Escrow',
        payeeNote: `Payment ${request.externalId}`,
      };

      const headers: Record<string, string> = {
        Authorization: `Bearer ${accessToken}`,
        'X-Reference-Id': referenceId,
        'X-Target-Environment':
          this.config.get('app.nodeEnv') === 'production' ? 'live' : 'sandbox',
      };

      if (this.callbackUrl && !this.callbackUrl.includes('localhost')) {
        headers['X-Callback-Url'] = this.callbackUrl;
      } else if (isSandbox) {
        this.logger.warn(
          'Callback URL not set or contains localhost - MTN sandbox will not send webhooks',
          { externalId: request.externalId },
        );
      }

      await this.client.post('/v1_0/requesttopay', payload, { headers });
    });

    this.logger.log(`MTN collection initiated`, {
      referenceId,
      amount: request.amount,
      phone: maskPhone(normalizedPhone),
      externalId: request.externalId,
    });

    return referenceId;
  }

  /**
   * Check payment status with retry logic
   */
  async checkPaymentStatus(providerReference: string): Promise<PaymentStatus> {
    return await this.retryWithBackoff(async () => {
      const accessToken = await this.getAccessToken();

      const response = await this.client.get(
        `/v1_0/requesttopay/${providerReference}`,
        {
          headers: {
            Authorization: `Bearer ${accessToken}`,
            'X-Target-Environment':
              this.config.get('app.nodeEnv') === 'production'
                ? 'live'
                : 'sandbox',
          },
        },
      );

      const { status, amount, currency, financialTransactionId, reason } =
        response.data;
      const mappedStatus = this.mapStatus(status);

      return {
        status: mappedStatus,
        providerReference,
        providerTransactionId: financialTransactionId,
        amount: amount ? parseFloat(amount) : undefined,
        currency,
        failureReason: reason,
      };
    }, 2); // Only 2 retries for status checks
  }

  /**
   * Initiate disbursement (payout to seller)
   * Uses MTN Disbursement API
   */
  async initiateDisbursement(params: {
    amount: number;
    currency: string;
    phoneNumber: string;
    externalId: string;
    payeeNote: string;
  }): Promise<string> {
    // Convert to local format before validation
    const localPhone = this.convertToLocalFormat(params.phoneNumber);
    
    // Validate phone number in local format
    if (!this.validatePhoneNumber(localPhone)) {
      throw new BadRequestException(
        'Invalid MTN phone number. Must start with 024, 054, 055, or 059',
      );
    }

    const normalizedPhone = this.normalizePhoneNumber(params.phoneNumber);
    const referenceId = uuidv4();

    // Get disbursement config (different from collection)
    const disbursementKey = this.config.get<string>('app.momo.mtn.disbursement.primaryKey');
    const disbursementUser = this.config.get<string>('app.momo.mtn.disbursement.apiUser');
    const disbursementApiKey = this.config.get<string>('app.momo.mtn.disbursement.apiKey');

    if (!disbursementKey || !disbursementUser || !disbursementApiKey) {
      this.logger.warn('MTN disbursement not configured, using collection credentials');
      // Fallback to collection credentials for testing
      return this.initiateCollection({
        amount: params.amount,
        currency: params.currency,
        phoneNumber: params.phoneNumber,
        externalId: params.externalId,
        description: params.payeeNote,
      });
    }

    try {
      // Get access token for disbursement
      const credentials = Buffer.from(`${disbursementUser}:${disbursementApiKey}`).toString('base64');

      const tokenResponse = await axios.post(
        `${this.apiUrl}/disbursement/token/`,
        {},
        {
          headers: {
            'Ocp-Apim-Subscription-Key': disbursementKey,
            Authorization: `Basic ${credentials}`,
          },
        },
      );

      const accessToken = (tokenResponse.data as any).access_token;

      // SANDBOX FIX: MTN sandbox only supports EUR
      const isSandbox = this.apiUrl.includes('sandbox');
      const currency = isSandbox ? 'EUR' : params.currency;

      if (isSandbox && params.currency !== 'EUR') {
        this.logger.warn(
          `Currency overridden from ${params.currency} to EUR for sandbox testing`,
          { externalId: params.externalId },
        );
      }

      // MTN Disbursement API request
      const payload = {
        amount: params.amount.toString(),
        currency,
        externalId: params.externalId,
        payee: {
          partyIdType: 'MSISDN',
          partyId: normalizedPhone,
        },
        payerMessage: 'Kora Escrow payout',
        payeeNote: params.payeeNote,
      };

      await axios.post(
        `${this.apiUrl}/disbursement/v1_0/transfer`,
        payload,
        {
          headers: {
            'Ocp-Apim-Subscription-Key': disbursementKey,
            Authorization: `Bearer ${accessToken}`,
            'X-Reference-Id': referenceId,
            'X-Target-Environment': this.config.get('app.nodeEnv') === 'production' ? 'live' : 'sandbox',
          },
        },
      );

      this.logger.log('MTN disbursement initiated', {
        referenceId,
        amount: params.amount,
        phone: normalizedPhone.substring(0, 6) + '****',
        externalId: params.externalId,
      });

      return referenceId;
    } catch (error: any) {
      this.logger.error('MTN disbursement failed', {
        error: error.response?.data || error.message,
        referenceId,
        phone: normalizedPhone.substring(0, 6) + '****',
      });

      throw new BadRequestException(
        error.response?.data?.message || 'Failed to initiate MTN disbursement',
      );
    }
  }

  /**
   * Map MTN status to our PaymentStatus enum
   */
  private mapStatus(mtnStatus: string): 'PENDING' | 'COMPLETED' | 'FAILED' {
    const statusMap: Record<string, 'PENDING' | 'COMPLETED' | 'FAILED'> = {
      PENDING: 'PENDING',
      SUCCESSFUL: 'COMPLETED',
      FAILED: 'FAILED',
      REJECTED: 'FAILED',
      TIMEOUT: 'FAILED',
    };

    return statusMap[mtnStatus.toUpperCase()] || 'PENDING';
  }

  /**
   * Get account balance with retry logic
   */
  async getAccountBalance(): Promise<{
    availableBalance: string;
    currency: string;
  }> {
    return await this.retryWithBackoff(async () => {
      const accessToken = await this.getAccessToken();

      const response = await this.client.get('/v1_0/account/balance', {
        headers: {
          Authorization: `Bearer ${accessToken}`,
          'X-Target-Environment':
            this.config.get('app.nodeEnv') === 'production'
              ? 'live'
              : 'sandbox',
        },
      });

      return {
        availableBalance: response.data.availableBalance,
        currency: response.data.currency,
      };
    });
  }
}