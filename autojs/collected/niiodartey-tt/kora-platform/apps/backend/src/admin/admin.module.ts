// apps/backend/src/admin/admin.module.ts
import { Module } from '@nestjs/common';
import { JwtModule } from '@nestjs/jwt';
import { ConfigModule, ConfigService } from '@nestjs/config';
import { AdminController } from './admin.controller';
import { AdminAuthController } from './admin-auth.controller';
import { AdminDashboardController } from './admin-dashboard.controller';
import { AdminUsersController } from './admin-users.controller';
import { AdminEscrowsController } from './admin-escrows.controller';
import { AdminDisputesController } from './admin-disputes.controller';
import { AdminFinanceController } from './admin-finance.controller';
import { AdminHealthController } from './admin-health.controller';
import { AdminAuditController } from './admin-audit.controller';
import { AdminAnalyticsController } from './admin-analytics.controller';
import { AdminSettingsController } from './admin-settings.controller';
import { AdminUsersManagementController } from './admin-users-management.controller';
import { AdminService } from './admin.service';
import { AdminUsersService } from './admin-users.service';
import { AdminEscrowsService } from './admin-escrows.service';
import { AdminDisputesService } from './admin-disputes.service';
import { AdminFinanceService } from './admin-finance.service';
import { AdminHealthService } from './admin-health.service';
import { AdminAuditService } from './admin-audit.service';
import { AdminAnalyticsService } from './admin-analytics.service';
import { AdminSettingsService } from './admin-settings.service';
import { AdminUsersManagementService } from './admin-users-management.service';
import { AdminGateway } from './admin.gateway';
import { AdminEventsService } from './admin-events.service';
import { PaymentModule } from '../payment/payment.module';
import { PrismaModule } from '../prisma/prisma.module';
import { AuthModule } from '../auth/auth.module';
import { ChatModule } from '../chat/chat.module';
import { E2EEncryptionService } from '../chat/encryption/e2e-encryption.service';

@Module({
  imports: [
    PaymentModule,
    PrismaModule,
    AuthModule,
    ChatModule,
    JwtModule.registerAsync({
      imports: [ConfigModule],
      inject: [ConfigService],
      useFactory: (config: ConfigService) => ({
        secret: config.get('JWT_SECRET'),
        signOptions: {
          expiresIn: config.get('JWT_EXPIRES_IN', '15m'),
        },
      }),
    }),
  ],
  controllers: [
    AdminController,
    AdminAuthController,
    AdminDashboardController,
    AdminUsersController,
    AdminEscrowsController,
    AdminDisputesController,
    AdminFinanceController,
    AdminHealthController,
    AdminAuditController,
    AdminAnalyticsController,
    AdminSettingsController,
    AdminUsersManagementController,
  ],
  providers: [
    AdminService,
    AdminUsersService,
    AdminEscrowsService,
    AdminDisputesService,
    AdminFinanceService,
    AdminHealthService,
    AdminAuditService,
    AdminAnalyticsService,
    AdminSettingsService,
    AdminGateway,
    AdminEventsService,
    AdminUsersManagementService,
    E2EEncryptionService,
  ],
  exports: [
    AdminService,
    AdminUsersService,
    AdminEscrowsService,
    AdminDisputesService,
    AdminFinanceService,
    AdminHealthService,
    AdminAnalyticsService,
    AdminSettingsService,
    AdminAuditService,
    AdminGateway,
    AdminEventsService,
    AdminUsersManagementService,
  ],
})
export class AdminModule {
  constructor(
    private adminEventsService: AdminEventsService,
    private adminGateway: AdminGateway,
  ) {
    // Inject gateway into events service
    this.adminEventsService.setGateway(this.adminGateway);
  }
}