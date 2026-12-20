import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { RiderPenaltyService } from './rider-penalty.service';

@Injectable()
export class RiderPenaltyCronService {
  private readonly logger = new Logger(RiderPenaltyCronService.name);

  constructor(private riderPenalty: RiderPenaltyService) {}

  /**
   * Auto-unsuspend riders (runs every hour)
   */
  @Cron(CronExpression.EVERY_HOUR)
  async handleAutoUnsuspend() {
    this.logger.log('Running auto-unsuspend check...');
    
    try {
      const count = await this.riderPenalty.autoUnsuspend();
      
      if (count > 0) {
        this.logger.log(`Auto-unsuspended ${count} riders`);
      }
    } catch (error) {
      this.logger.error(`Auto-unsuspend failed: ${error.message}`, error.stack);
    }
  }
}
