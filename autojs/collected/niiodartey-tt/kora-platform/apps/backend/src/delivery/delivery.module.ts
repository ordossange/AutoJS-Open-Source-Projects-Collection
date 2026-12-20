import { Module } from '@nestjs/common';
import { PrismaModule } from '../prisma/prisma.module';
import { ChatModule } from '../chat/chat.module';
import { AuditModule } from '../audit/audit.module';
import { EscrowModule } from '../escrow/escrow.module';

// Services
import { DeliveryService } from './delivery.service';
import { RiderService } from './rider.service';
import { QRVerificationService } from './qr-verification.service';
import { TripService } from './trip.service';
import { TripDeliveryService } from './trip-delivery.service';
import { TripAutoReleaseService } from './trip-auto-release.service';
import { RiderPenaltyService } from './rider-penalty.service';
import { RiderPenaltyCronService } from './rider-penalty-cron.service';

@Module({
  imports: [
    PrismaModule, 
    ChatModule,
    AuditModule,
    EscrowModule, // Needed for auto-release escrow functionality
  ],
  providers: [
    DeliveryService,
    RiderService,
    QRVerificationService,
    TripService,
    TripDeliveryService,
    TripAutoReleaseService,
    RiderPenaltyService,
    RiderPenaltyCronService,
  ],
  exports: [
    DeliveryService,
    RiderService,
    TripService,
    TripDeliveryService,
    TripAutoReleaseService,
    RiderPenaltyService,
  ],
})
export class DeliveryModule {}