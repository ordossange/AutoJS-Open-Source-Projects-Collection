// apps/backend/src/withdrawal/withdrawal.module.ts
// COMPLETE MODULE with all provider services + FeesModule

import { Module } from '@nestjs/common';
import { BullModule } from '@nestjs/bullmq';
import { WithdrawalController } from './withdrawal.controller';
import { WithdrawalService } from './withdrawal.service';
import { WithdrawalProcessor } from './withdrawal.processor';
import { MtnPayoutService } from './providers/mtn-payout.service';
import { VodafonePayoutService } from './providers/vodafone-payout.service';
import { AirtelPayoutService } from './providers/airtel-payout.service';
import { PrismaModule } from '../prisma/prisma.module';
import { AccountingModule } from '../accounting/accounting.module';
import { CommonModule } from '../common/common.module';
import { FeesModule } from '../fees/fees.module'; // ✅ ADDED: Import FeesModule

@Module({
  imports: [
    BullModule.registerQueue({
      name: 'withdrawal-payout',
    }),
    PrismaModule,
    CommonModule, // NECESSARY: For distributed locking
    AccountingModule, // CRITICAL: Must import for ledger operations
    FeesModule, // ✅ ADDED: Import FeesModule for centralized fee calculation
  ],
  controllers: [WithdrawalController],
  providers: [
    WithdrawalService,
    WithdrawalProcessor, // ✅ CRITICAL: BullMQ worker for processing payouts
    MtnPayoutService, // ✅ MTN MoMo payout service
    VodafonePayoutService, // ✅ Vodafone Cash payout service
    AirtelPayoutService, // ✅ AirtelTigo Money payout service
  ],
  exports: [WithdrawalService],
})
export class WithdrawalModule {}