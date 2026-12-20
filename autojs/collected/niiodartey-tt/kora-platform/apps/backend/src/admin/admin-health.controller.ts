// apps/backend/src/admin/admin-health.controller.ts
import { Controller, Get, Query, UseGuards } from '@nestjs/common';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { AdminHealthService } from './admin-health.service';

@Controller('admin/health')
@UseGuards(JwtAuthGuard)
export class AdminHealthController {
  constructor(private adminHealthService: AdminHealthService) {}

  @Get('system')
  async getSystemHealth() {
    return this.adminHealthService.getSystemHealth();
  }

  @Get('database')
  async getDatabaseHealth() {
    return this.adminHealthService.getDatabaseHealth();
  }

  @Get('redis')
  async getRedisHealth() {
    return this.adminHealthService.getRedisHealth();
  }

  @Get('errors')
  async getRecentErrors(@Query('limit') limit?: string) {
    return this.adminHealthService.getRecentErrors(
      limit ? parseInt(limit, 10) : undefined,
    );
  }

  @Get('errors/by-service')
  async getErrorsByService(@Query('hours') hours?: string) {
    return this.adminHealthService.getErrorsByService(
      hours ? parseInt(hours, 10) : undefined,
    );
  }

  @Get('api-metrics')
  async getApiMetrics() {
    return this.adminHealthService.getApiMetrics();
  }
}