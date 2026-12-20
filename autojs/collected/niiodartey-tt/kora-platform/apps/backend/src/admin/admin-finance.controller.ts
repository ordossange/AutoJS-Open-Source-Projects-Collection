// apps/backend/src/admin/admin-finance.controller.ts
import { Controller, Get, Query, Param, UseGuards } from '@nestjs/common';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { AdminFinanceService } from './admin-finance.service';

@Controller('admin/finance')
@UseGuards(JwtAuthGuard)
export class AdminFinanceController {
  constructor(private adminFinanceService: AdminFinanceService) {}

  @Get('overview')
  async getOverview() {
    return this.adminFinanceService.getFinanceOverview();
  }

  @Get('revenue-chart')
  async getRevenueChart(@Query('days') days?: string) {
    return this.adminFinanceService.getRevenueChart(
      days ? parseInt(days, 10) : undefined,
    );
  }

  @Get('transactions-by-type')
  async getTransactionsByType() {
    return this.adminFinanceService.getTransactionsByType();
  }

  @Get('transaction-volume')
  async getTransactionVolume(@Query('days') days?: string) {
    return this.adminFinanceService.getTransactionVolume(
      days ? parseInt(days, 10) : undefined,
    );
  }

  @Get('top-revenue-users')
  async getTopRevenueUsers(@Query('limit') limit?: string) {
    return this.adminFinanceService.getTopRevenueUsers(
      limit ? parseInt(limit, 10) : undefined,
    );
  }

  @Get('withdrawal-stats')
  async getWithdrawalStats() {
    return this.adminFinanceService.getWithdrawalStats();
  }

  @Get('escrow-stats')
  async getEscrowStats() {
    return this.adminFinanceService.getEscrowStats();
  }

  @Get('recent-transactions')
  async getRecentTransactions(@Query('limit') limit?: string) {
    return this.adminFinanceService.getRecentTransactions(
      limit ? parseInt(limit, 10) : undefined,
    );
  }

  @Get('payment-methods')
  async getPaymentMethodStats() {
    return this.adminFinanceService.getPaymentMethodStats();
  }

  @Get('transactions/:id')
  async getTransactionById(@Param('id') transactionId: string) {
    return this.adminFinanceService.getTransactionById(transactionId);
  }

  @Get('transactions/:id/ledger-entries')
  async getTransactionLedgerEntries(@Param('id') transactionId: string) {
    return this.adminFinanceService.getTransactionLedgerEntries(transactionId);
  }
}