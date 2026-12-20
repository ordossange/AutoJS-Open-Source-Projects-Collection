// apps/backend/src/admin/admin-audit.controller.ts
import { Controller, Get, Param, Query, UseGuards } from '@nestjs/common';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { AdminAuditService } from './admin-audit.service';
import { AuditAction } from '@prisma/client';

@Controller('admin/audit')
@UseGuards(JwtAuthGuard)
export class AdminAuditController {
  constructor(private adminAuditService: AdminAuditService) {}

  @Get('logs')
  async getAuditLogs(
    @Query('page') page?: string,
    @Query('pageSize') pageSize?: string,
    @Query('search') search?: string,
    @Query('userId') userId?: string,
    @Query('action') action?: AuditAction,
    @Query('entity') entity?: string,
    @Query('startDate') startDate?: string,
    @Query('endDate') endDate?: string,
    @Query('sortBy') sortBy?: string,
    @Query('sortOrder') sortOrder?: 'asc' | 'desc',
  ) {
    return this.adminAuditService.getAuditLogs({
      page: page ? parseInt(page, 10) : undefined,
      pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
      search,
      userId,
      action,
      entity,
      startDate,
      endDate,
      sortBy,
      sortOrder,
    });
  }

  @Get('logs/:id')
  async getAuditLogDetails(@Param('id') logId: string) {
    return this.adminAuditService.getAuditLogDetails(logId);
  }

  @Get('stats')
  async getActivityStats() {
    return this.adminAuditService.getActivityStats();
  }

  @Get('timeline')
  async getActivityTimeline(@Query('hours') hours?: string) {
    return this.adminAuditService.getActivityTimeline(
      hours ? parseInt(hours, 10) : undefined,
    );
  }

  @Get('user/:userId')
  async getUserActivity(
    @Param('userId') userId: string,
    @Query('limit') limit?: string,
  ) {
    return this.adminAuditService.getUserActivity(
      userId,
      limit ? parseInt(limit, 10) : undefined,
    );
  }

  @Get('admin-actions')
  async getAdminActions(
    @Query('days') days?: string,
    @Query('limit') limit?: string,
  ) {
    return this.adminAuditService.getAdminActions(
      days ? parseInt(days, 10) : undefined,
      limit ? parseInt(limit, 10) : undefined,
    );
  }

  @Get('suspicious')
  async getSuspiciousActivity(@Query('days') days?: string) {
    return this.adminAuditService.getSuspiciousActivity(
      days ? parseInt(days, 10) : undefined,
    );
  }
}