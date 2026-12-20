import { Module } from '@nestjs/common';
import { ReconciliationService } from './reconciliation.service';
import { PrismaModule } from '../prisma/prisma.module';
import { WithdrawalModule } from '../withdrawal/withdrawal.module';
import { AccountingModule } from '../accounting/accounting.module';

@Module({
  imports: [
    PrismaModule,
    AccountingModule,
    WithdrawalModule, // Import to access provider services
  ],
  providers: [ReconciliationService],
  exports: [ReconciliationService],
})
export class ReconciliationModule {}
