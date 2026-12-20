// apps/backend/src/admin/admin-dashboard.controller.ts
import { Controller, Get, Query, UseGuards } from '@nestjs/common';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { AdminService } from './admin.service';

@Controller('admin/dashboard')
@UseGuards(JwtAuthGuard)
export class AdminDashboardController {
  constructor(private adminService: AdminService) {}

  @Get('metrics')
  async getMetrics() {
    const metrics = await this.adminService.getDashboardMetrics();
    
    // ✅ FIX: Wrap response to match frontend expectations
    return {
      success: true,
      data: metrics,
    };
  }

  @Get('system-health')
  async getSystemHealth() {
    const health = await this.adminService.getSystemHealth();
    
    // ✅ FIX: Wrap response
    return {
      success: true,
      data: health,
    };
  }

  @Get('activity-feed')
  async getActivityFeed(@Query('limit') limit?: string) {
    const feedLimit = limit ? parseInt(limit, 10) : 10;
    const activity = await this.adminService.getActivityFeed(feedLimit);
    
    // ✅ FIX: Wrap response
    return {
      success: true,
      data: activity,
    };
  }
}