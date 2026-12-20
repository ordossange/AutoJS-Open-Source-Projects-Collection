// apps/backend/src/accounting/ledger-integrity.controller.ts
// Admin endpoints for ledger integrity monitoring
// ✅ FIXED: AdminAuthGuard applied for security

import { Controller, Get, Post, Query, UseGuards, Param } from '@nestjs/common';
import { LedgerIntegrityService } from './ledger-integrity.service';
import { LedgerIntegrityCron } from './ledger-integrity.cron';
import { EnhancedAccountingService } from './accounting.service.enhanced';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { AdminAuthGuard } from '../auth/guards/admin-auth.guard';

@Controller('admin/ledger-integrity')
@UseGuards(JwtAuthGuard, AdminAuthGuard) // ✅ FIXED: Added security guards
export class LedgerIntegrityController {
  constructor(
    private integrityService: LedgerIntegrityService,
    private integrityCron: LedgerIntegrityCron,
    private accountingService: EnhancedAccountingService,
  ) {}

  /**
   * GET /admin/ledger-integrity/status
   * Get overall ledger integrity status
   */
  @Get('status')
  async getIntegrityStatus() {
    const lastCheck = await this.integrityCron.getLastCheckResults();
    const alerts = await this.integrityCron.getCriticalAlerts(10);

    return {
      lastCheck,
      recentAlerts: alerts,
      status: alerts.length === 0 ? 'HEALTHY' : 'ISSUES_DETECTED',
    };
  }

  /**
   * POST /admin/ledger-integrity/verify/account/:accountId
   * Manually verify hash chain for specific account
   */
  @Post('verify/account/:accountId')
  async verifyAccountChain(@Param('accountId') accountId: string) {
    return await this.integrityService.verifyAccountHashChain(accountId);
  }

  /**
   * POST /admin/ledger-integrity/verify/all
   * Manually trigger full integrity check
   */
  @Post('verify/all')
  async verifyAllChains() {
    return await this.integrityCron.triggerManualCheck();
  }

  /**
   * POST /admin/ledger-integrity/reconcile/balances
   * Reconcile all account balances
   */
  @Post('reconcile/balances')
  async reconcileBalances(@Query('accountId') accountId?: string) {
    return await this.integrityService.reconcileAccountBalances(accountId);
  }

  /**
   * POST /admin/ledger-integrity/verify/transactions
   * Verify all transactions are balanced
   */
  @Post('verify/transactions')
  async verifyTransactions() {
    return await this.integrityService.verifyTransactionBalances();
  }

  /**
   * POST /admin/ledger-integrity/anchor
   * Manually trigger ledger state anchoring
   */
  @Post('anchor')
  async anchorLedgerState() {
    return await this.integrityService.anchorLedgerState();
  }

  /**
   * GET /admin/ledger-integrity/alerts
   * Get recent tamper detection alerts
   */
  @Get('alerts')
  async getAlerts(@Query('limit') limit = 50) {
    return await this.integrityService.getRecentAlerts(Number(limit));
  }

  /**
   * GET /admin/ledger-integrity/history
   * Get integrity check history
   */
  @Get('history')
  async getCheckHistory(@Query('limit') limit = 10) {
    return await this.integrityService.getIntegrityCheckHistory(Number(limit));
  }

  /**
   * GET /admin/ledger-integrity/entry/:entryId
   * Get ledger entry with signature verification
   */
  @Get('entry/:entryId')
  async getEntryWithVerification(@Param('entryId') entryId: string) {
    const entry =
      await this.accountingService.getLedgerEntryWithSignature(entryId);

    if (!entry) {
      return { error: 'Entry not found' };
    }

    const isSignatureValid =
      await this.accountingService.verifyLedgerEntrySignature(entryId);

    return {
      entry,
      signatureValid: isSignatureValid,
    };
  }

  /**
   * GET /admin/ledger-integrity/account/:accountId/ledger
   * Get account ledger with all signatures
   */
  @Get('account/:accountId/ledger')
  async getAccountLedger(
    @Param('accountId') accountId: string,
    @Query('limit') limit = 100,
  ) {
    return await this.accountingService.getAccountLedgerWithSignatures(
      accountId,
      Number(limit),
    );
  }
}