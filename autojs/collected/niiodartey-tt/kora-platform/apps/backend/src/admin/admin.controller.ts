import { Controller, Post, Logger, UseGuards } from '@nestjs/common';
import { FixOrphanedPaymentsService } from '../payment/fix-orphaned-payments.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { AdminAuthGuard } from '../auth/guards/admin-auth.guard';

/**
 * Admin controller for one-time fixes
 * ✅ FIXED: Admin authentication guards applied
 */
@Controller('admin')
@UseGuards(JwtAuthGuard, AdminAuthGuard) // ✅ FIXED: Added security guards
export class AdminController {
  private readonly logger = new Logger(AdminController.name);

  constructor(private readonly fixService: FixOrphanedPaymentsService) {}

  @Post('fix-orphaned-payments')
  async fixOrphanedPayments() {
    this.logger.warn('🔧 Manual fix triggered for orphaned payments');
    const result = await this.fixService.fixOrphanedPayments();
    return {
      success: result.failed === 0,
      message: `Fixed ${result.fixed} payments, skipped ${result.skipped}, failed ${result.failed}`,
      ...result,
    };
  }
}