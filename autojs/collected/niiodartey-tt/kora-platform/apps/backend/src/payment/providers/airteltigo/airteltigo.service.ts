// apps/backend/src/payment/providers/airteltigo/airteltigo.service.ts

import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import {
  IPaymentProvider,
  PaymentRequest,
  PaymentStatus,
} from '../payment-provider.interface';

@Injectable()
export class AirtelTigoService implements IPaymentProvider {
  private readonly logger = new Logger(AirtelTigoService.name);

  constructor(private config: ConfigService) {}

  getProviderName(): string {
    return 'AIRTELTIGO';
  }

  getProviderAccountCode(): string {
    return 'FLOAT_AIRTELTIGO';
  }

  validatePhoneNumber(phone: string): boolean {
    // AirtelTigo Ghana prefixes: 027, 057, 026, 056
    const cleaned = phone.replace(/[\s-]/g, '');
    const airtelTigoPrefixes = ['027', '057', '026', '056'];

    if (/^0\d{9}$/.test(cleaned)) {
      const prefix = cleaned.substring(0, 3);
      return airtelTigoPrefixes.includes(prefix);
    }

    if (/^233\d{9}$/.test(cleaned)) {
      const prefix = '0' + cleaned.substring(3, 5);
      return airtelTigoPrefixes.includes(prefix);
    }

    return false;
  }

  async initiateCollection(request: PaymentRequest): Promise<string> {
    // TODO: Implement AirtelTigo API integration
    this.logger.warn('AirtelTigo integration not implemented yet');
    throw new BadRequestException('AirtelTigo Money coming soon');
  }

  async checkPaymentStatus(providerReference: string): Promise<PaymentStatus> {
    // TODO: Implement status check
    throw new BadRequestException('AirtelTigo Money coming soon');
  }
}
