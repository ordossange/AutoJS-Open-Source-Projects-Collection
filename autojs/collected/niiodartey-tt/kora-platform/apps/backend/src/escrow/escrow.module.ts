import { Module, forwardRef } from '@nestjs/common';
import { PrismaModule } from '../prisma/prisma.module';
import { AccountingModule } from '../accounting/accounting.module';
import { AuthModule } from '../auth/auth.module';
import { ChatModule } from '../chat/chat.module';
import { FeesModule } from '../fees/fees.module';
import { AdminModule } from '../admin/admin.module';
import { EscrowService } from './escrow.service';
import { EscrowController } from './escrow.controller';
import { PaymentRequestService } from './payment-request.service';
import { EscrowCronService } from './escrow.cron';
import { EscrowTimerService } from './escrow-timer.service';
import { CommonModule } from '../common/common.module';
import { MtnMomoService } from '../payment/providers/mtn/mtn.service';

@Module({
  imports: [
    PrismaModule,
    AccountingModule,
    AuthModule,
    ChatModule,
    forwardRef(() => FeesModule),
    AdminModule,
    CommonModule,
  ],
  controllers: [EscrowController],
  providers: [EscrowService, PaymentRequestService, MtnMomoService, EscrowCronService, EscrowTimerService],
  exports: [EscrowService, EscrowCronService],
})
export class EscrowModule {}