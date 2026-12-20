// apps/backend/src/webhooks/webhooks.module.ts

import {
  Module,
  NestModule,
  MiddlewareConsumer,
  forwardRef,
} from '@nestjs/common';
import { WebhooksController } from './webhooks.controller';
import { WebhooksService } from './webhooks.service';
import { WebhookVerificationMiddleware } from '../common/middleware/webhook-verification.middleware';
import { PrismaModule } from '../prisma/prisma.module';
import { PaymentModule } from '../payment/payment.module';
import { WithdrawalModule } from '../withdrawal/withdrawal.module'; // Ensure this import exists
import { MtnDirectWebhookController } from './mtn-direct-webhook.controller';
import { EscrowModule } from '../escrow/escrow.module'; 

@Module({
  imports: [
    PrismaModule,
    EscrowModule,
    forwardRef(() => PaymentModule),
    forwardRef(() => WithdrawalModule), // CRITICAL: Added for WebhooksService dependency
  ],
  controllers: [WebhooksController, MtnDirectWebhookController],
  providers: [WebhooksService],
  exports: [WebhooksService], // Export WebhooksService if needed elsewhere
})
export class WebhooksModule implements NestModule {
  configure(consumer: MiddlewareConsumer) {
    consumer.apply(WebhookVerificationMiddleware).forRoutes(WebhooksController);
  }
}
