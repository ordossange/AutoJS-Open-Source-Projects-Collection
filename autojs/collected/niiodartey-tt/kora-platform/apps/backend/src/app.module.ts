import { Module } from '@nestjs/common';
import { ConfigModule, ConfigService } from '@nestjs/config';
import { ThrottlerModule } from '@nestjs/throttler';
import { RedisModule } from '@nestjs-modules/ioredis';
import { ScheduleModule } from '@nestjs/schedule';
import { EventEmitterModule } from '@nestjs/event-emitter';
import { APP_GUARD, APP_FILTER, APP_INTERCEPTOR } from '@nestjs/core';
import { PrismaModule } from './prisma/prisma.module';
import { AuthModule } from './auth/auth.module';
import { EncryptionModule } from './common/encryption/encryption.module';
import { HealthModule } from './health/health.module';
import { PaymentModule } from './payment/payment.module';
import { WithdrawalModule } from './withdrawal/withdrawal.module';
import { WebhooksModule } from './webhooks/webhooks.module';
import { AccountingModule } from './accounting/accounting.module';
import { EscrowModule } from './escrow/escrow.module';
import { ChatModule } from './chat/chat.module';
import { DeliveryModule } from './delivery/delivery.module';
import { DisputeModule } from './dispute/dispute.module';
import { FeesModule } from './fees/fees.module';
import { AuditModule } from './audit/audit.module';
import { IdempotencyModule } from './common/idempotency/idempotency.module';
import { NotificationModule } from './notification/notification.module';
import { ReconciliationCronService } from './reconciliation/reconciliation.cron';
import { CustomThrottlerGuard } from './common/guards/throttle.guard';
import { AllExceptionsFilter } from './common/filters/all-exceptions.filter';
import { LoggingInterceptor } from './common/interceptors/logging.interceptor';
import { IdempotencyInterceptor } from './common/interceptors/idempotency.interceptor';
import { validateEnvironment } from './common/validation/env.validation';
import appConfig from './config/app.config';
import { AdminModule } from './admin/admin.module';
import { RiderModule } from './rider/rider.module';
import { UploadModule } from './upload/upload.module';
import { QrCodeModule } from './qr-code/qr-code.module';
import { GpsTrackingModule } from './gps-tracking/gps-tracking.module';
import { ReportModule } from './report/report.module';
import { BullModule } from '@nestjs/bullmq';
import { UserModule } from './user/user.module';
import { SupportModule } from './support/support.module';

@Module({
  imports: [
    AdminModule,
    UserModule,
    SupportModule,
    BullModule.forRoot({
      connection: {
        host: process.env.REDIS_HOST || 'localhost',
        port: parseInt(process.env.REDIS_PORT || '6379'),
        password: process.env.REDIS_PASSWORD,
      },
    }),

    ConfigModule.forRoot({
      isGlobal: true,
      envFilePath: ['.env'],
      load: [appConfig],
      validate: validateEnvironment,
      cache: true,
    }),

    RedisModule.forRootAsync({
      imports: [ConfigModule],
      inject: [ConfigService],
      useFactory: (configService: ConfigService) => ({
        type: 'single',
        url: `redis://${configService.get('app.redis.host')}:${configService.get('app.redis.port')}`,
        options: {
          password: configService.get('app.redis.password'),
          retryStrategy: (times: number) => {
            const delay = Math.min(times * 50, 2000);
            return delay;
          },
        },
      }),
    }),

    ScheduleModule.forRoot(),

    EventEmitterModule.forRoot({
      wildcard: true,
      delimiter: '.',
      newListener: false,
      removeListener: false,
      maxListeners: 20,
      verboseMemoryLeak: true,
      ignoreErrors: false,
    }),

    ThrottlerModule.forRoot([
      {
        ttl: 60000,
        limit: 100,
      },
    ]),

    PrismaModule,
    AuthModule,
    EncryptionModule,
    HealthModule,
    PaymentModule,
    WithdrawalModule,
    WebhooksModule,
    AccountingModule,
    EscrowModule,
    ChatModule,
    DeliveryModule,
    DisputeModule,
    FeesModule,
    AuditModule,
    IdempotencyModule,
    QrCodeModule,
    RiderModule,   
    GpsTrackingModule,
    NotificationModule,    
    UploadModule,
    ReportModule,
  ],
  providers: [
    {
      provide: APP_GUARD,
      useClass: CustomThrottlerGuard,
    },
    {
      provide: APP_FILTER,
      useClass: AllExceptionsFilter,
    },
    {
      provide: APP_INTERCEPTOR,
      useClass: LoggingInterceptor,
    },
    ReconciliationCronService,
  ],
})
export class AppModule {}