// apps/backend/src/accounting/accounting.module.ts
// ENHANCED: Integrated module with all integrity services

import { Module } from '@nestjs/common';
import { ScheduleModule } from '@nestjs/schedule';
import { PrismaModule } from '../prisma/prisma.module';
import { AccountingService } from './accounting.service';
import { CommonModule } from '../common/common.module';
import { EnhancedAccountingService } from './accounting.service.enhanced';
import { LedgerIntegrityService } from './ledger-integrity.service';
import { AuditSignatureService } from './audit-signature.service';
import { LedgerIntegrityCron } from './ledger-integrity.cron';
import { LedgerIntegrityController } from './ledger-integrity.controller';
import { RedisLockMonitorService } from '../common/services/redis-lock-monitor.service';

@Module({
  imports: [
    PrismaModule,
    CommonModule,
    ScheduleModule.forRoot(), // Enable cron jobs
  ],
  controllers: [LedgerIntegrityController],
  providers: [
    AccountingService,
    EnhancedAccountingService,
    LedgerIntegrityService,
    AuditSignatureService,
    LedgerIntegrityCron,
    RedisLockMonitorService,
  ],
  exports: [
    AccountingService,
    EnhancedAccountingService,
    LedgerIntegrityService,
    AuditSignatureService,
    RedisLockMonitorService,
  ],
})
export class AccountingModule {}
