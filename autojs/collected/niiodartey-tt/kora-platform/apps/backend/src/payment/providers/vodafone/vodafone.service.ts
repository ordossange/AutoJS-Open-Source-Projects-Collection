// apps/backend/src/payment/providers/vodafone/vodafone.service.ts

import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import {
  IPaymentProvider,
  PaymentRequest,
  PaymentStatus,
} from '../payment-provider.interface';

@Injectable()
export class VodafoneService implements IPaymentProvider {
  private readonly logger = new Logger(VodafoneService.name);

  constructor(private config: ConfigService) {}

  getProviderName(): string {
    return 'VODAFONE';
  }

  getProviderAccountCode(): string {
    return 'FLOAT_VODAFONE';
  }

  validatePhoneNumber(phone: string): boolean {
    // Vodafone Ghana prefixes: 020, 050
    const cleaned = phone.replace(/[\s-]/g, '');
    const vodafonePrefixes = ['020', '050'];

    if (/^0\d{9}$/.test(cleaned)) {
      const prefix = cleaned.substring(0, 3);
      return vodafonePrefixes.includes(prefix);
    }

    if (/^233\d{9}$/.test(cleaned)) {
      const prefix = '0' + cleaned.substring(3, 5);
      return vodafonePrefixes.includes(prefix);
    }

    return false;
  }

  async initiateCollection(request: PaymentRequest): Promise<string> {
    // TODO: Implement Vodafone API integration
    this.logger.warn('Vodafone integration not implemented yet');
    throw new BadRequestException('Vodafone Cash coming soon');
  }

  async checkPaymentStatus(providerReference: string): Promise<PaymentStatus> {
    // TODO: Implement status check
    throw new BadRequestException('Vodafone Cash coming soon');
  }
}
