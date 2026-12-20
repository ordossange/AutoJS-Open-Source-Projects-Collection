import { Module } from '@nestjs/common';
import { ScheduleModule } from '@nestjs/schedule';
import { PrismaModule } from '../prisma/prisma.module';
import { AuditModule } from '../audit/audit.module';
import { ChatModule } from '../chat/chat.module';
import { EscrowModule } from '../escrow/escrow.module';
import { AccountingModule } from '../accounting/accounting.module';

// Core Services
import { DisputeService } from './dispute.service';
import { VerificationService } from './verification.service';
import { SellerFraudService } from './seller-fraud.service';
import { RiderCollusionService } from './rider-collusion.service';
import { AIResolverService } from './ai-resolver.service';

// Enhanced Services (v1.4.0+)
import { AdaptiveThresholdService } from './adaptive-threshold.service';
import { DisputeFeedbackService } from './dispute-feedback.service';
import { RiderVerificationService } from './rider-verification.service';
import { PartialReleaseService } from './partial-release.service';
import { DisputeReportingService } from './dispute-reporting.service';
import { DisputeDeliveryService } from './dispute-delivery.service';

// Controller
import { DisputeController } from './dispute.controller';
import { AdminModule } from '../admin/admin.module';

@Module({
  imports: [
    PrismaModule,
    ChatModule,
    AuditModule,
    EscrowModule,
    AccountingModule,
    AdminModule,
    ScheduleModule.forRoot(), // For cron jobs (AI resolution scheduler, reports)
  ],
  controllers: [DisputeController],
  providers: [
    // Core dispute services
    DisputeService,
    VerificationService,
    SellerFraudService,
    RiderCollusionService,
    AIResolverService,
    DisputeDeliveryService,

    // Enhanced services
    AdaptiveThresholdService,
    DisputeFeedbackService,
    RiderVerificationService,
    PartialReleaseService,
    DisputeReportingService,
    DisputeDeliveryService,
  ],
  exports: [
    // Core
    DisputeService,
    VerificationService,
    SellerFraudService,
    RiderCollusionService,
    AIResolverService,
    DisputeDeliveryService,

    // Enhanced
    AdaptiveThresholdService,
    DisputeFeedbackService,
    RiderVerificationService,
    PartialReleaseService,
    DisputeReportingService,
    DisputeDeliveryService,
  ],
})
export class DisputeModule {}
