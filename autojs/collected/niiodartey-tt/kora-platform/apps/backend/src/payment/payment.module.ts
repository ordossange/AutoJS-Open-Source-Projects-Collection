// apps/backend/src/payment/payment.module.ts

import { Module } from '@nestjs/common';
import { PaymentController } from './payment.controller';
import { PaymentService } from './payment.service';
import { MtnMomoService } from './providers/mtn/mtn.service';
import { VodafoneService } from './providers/vodafone/vodafone.service';
import { AirtelTigoService } from './providers/airteltigo/airteltigo.service';
import { PrismaModule } from '../prisma/prisma.module';
import { AccountingModule } from '../accounting/accounting.module';
import { FixOrphanedPaymentsService } from './fix-orphaned-payments.service';
import { DistributedLockService } from '../common/services/distributed-lock.service';

@Module({
  imports: [PrismaModule, AccountingModule],
  controllers: [PaymentController],
  providers: [
    PaymentService,
    DistributedLockService,
    FixOrphanedPaymentsService,
    MtnMomoService,
    VodafoneService,
    AirtelTigoService,
  ],
  exports: [PaymentService, FixOrphanedPaymentsService], // Export for WebhooksModule
})
export class PaymentModule {}
