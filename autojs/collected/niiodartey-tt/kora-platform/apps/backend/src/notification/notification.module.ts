// apps/backend/src/notification/notification.module.ts
import { Module } from '@nestjs/common';
import { FcmService } from './fcm.service';
import { NotificationService } from './notification.service';
import { NotificationController } from './notification.controller';
import { PrismaModule } from '../prisma/prisma.module';

@Module({
  imports: [PrismaModule],
  controllers: [NotificationController],
  providers: [FcmService, NotificationService],
  exports: [FcmService, NotificationService],
})
export class NotificationModule {}