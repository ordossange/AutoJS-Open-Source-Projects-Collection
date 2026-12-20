import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';

@Injectable()
export class VodafonePayoutService {
  private readonly logger = new Logger(VodafonePayoutService.name);

  constructor(private config: ConfigService) {}

  async requestPayout(request: any): Promise<string> {
    this.logger.warn(
      'Vodafone payout not implemented - returning mock reference',
    );
    return 'VODAFONE-' + Date.now();
  }

  async checkPayoutStatus(ref: string): Promise<any> {
    return { status: 'PROCESSING' };
  }

  async getAccountBalance(): Promise<number> {
    return 0;
  }
}
