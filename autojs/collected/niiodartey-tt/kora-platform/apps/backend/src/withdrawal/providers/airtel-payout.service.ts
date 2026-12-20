import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';

@Injectable()
export class AirtelPayoutService {
  private readonly logger = new Logger(AirtelPayoutService.name);

  constructor(private config: ConfigService) {}

  async requestPayout(request: any): Promise<string> {
    this.logger.warn(
      'Airtel payout not implemented - returning mock reference',
    );
    return 'AIRTEL-' + Date.now();
  }

  async checkPayoutStatus(ref: string): Promise<any> {
    return { status: 'PROCESSING' };
  }

  async getAccountBalance(): Promise<number> {
    return 0;
  }
}
