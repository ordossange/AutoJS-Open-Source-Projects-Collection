// apps/backend/src/admin/admin-analytics.controller.ts
import { Controller, Get, Query, UseGuards, Res } from '@nestjs/common';
import { Response } from 'express';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { AdminAnalyticsService } from './admin-analytics.service';

@Controller('admin/analytics')
@UseGuards(JwtAuthGuard)
export class AdminAnalyticsController {
  constructor(private adminAnalyticsService: AdminAnalyticsService) {}

  @Get('overview')
  async getOverview(
    @Query('startDate') startDate?: string,
    @Query('endDate') endDate?: string,
  ) {
    return this.adminAnalyticsService.getAnalyticsOverview({
      startDate,
      endDate,
    });
  }

  @Get('revenue-chart')
  async getRevenueChart(@Query('days') days?: string) {
    return this.adminAnalyticsService.getRevenueChartData({
      days: days ? parseInt(days, 10) : undefined,
    });
  }

  @Get('transaction-volume-chart')
  async getTransactionVolumeChart(@Query('days') days?: string) {
    return this.adminAnalyticsService.getTransactionVolumeChart({
      days: days ? parseInt(days, 10) : undefined,
    });
  }

  @Get('escrow-distribution')
  async getEscrowDistribution() {
    return this.adminAnalyticsService.getEscrowStatusDistribution();
  }

  @Get('user-growth-chart')
  async getUserGrowthChart(@Query('days') days?: string) {
    return this.adminAnalyticsService.getUserGrowthChart({
      days: days ? parseInt(days, 10) : undefined,
    });
  }

  @Get('top-users')
  async getTopUsers(
    @Query('limit') limit?: string,
    @Query('metric') metric?: 'volume' | 'transactions',
  ) {
    return this.adminAnalyticsService.getTopPerformingUsers({
      limit: limit ? parseInt(limit, 10) : undefined,
      metric: metric || 'volume',
    });
  }

  @Get('payment-methods')
  async getPaymentMethods() {
    return this.adminAnalyticsService.getPaymentMethodStats();
  }

  @Get('dispute-resolutions')
  async getDisputeResolutions() {
    return this.adminAnalyticsService.getDisputeResolutionBreakdown();
  }

  @Get('export')
  async exportReport(
    @Query('startDate') startDate?: string,
    @Query('endDate') endDate?: string,
    @Query('format') format?: 'csv' | 'json',
    @Res() res?: Response,
  ) {
    const data = await this.adminAnalyticsService.exportAnalyticsReport({
      startDate,
      endDate,
      format: format || 'json',
    });

    if (format === 'csv') {
      res?.setHeader('Content-Type', 'text/csv');
      res?.setHeader('Content-Disposition', 'attachment; filename=analytics-report.csv');
      return res?.send(data);
    }

    return data;
  }
}