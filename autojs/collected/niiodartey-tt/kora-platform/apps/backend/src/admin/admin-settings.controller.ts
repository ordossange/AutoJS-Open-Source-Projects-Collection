// apps/backend/src/admin/admin-settings.controller.ts
import { Controller, Get, Post, Put, Delete, Body, Param, UseGuards } from '@nestjs/common';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { AdminSettingsService } from './admin-settings.service';

@Controller('admin/settings')
@UseGuards(JwtAuthGuard)
export class AdminSettingsController {
  constructor(private adminSettingsService: AdminSettingsService) {}

  @Get('feature-flags')
  async getFeatureFlags() {
    return this.adminSettingsService.getFeatureFlags();
  }

  @Post('feature-flags')
  async createFeatureFlag(@Body() data: any) {
    return this.adminSettingsService.createFeatureFlag(data);
  }

  @Put('feature-flags/:id')
  async updateFeatureFlag(@Param('id') id: string, @Body() data: any) {
    return this.adminSettingsService.updateFeatureFlag(id, data);
  }

  @Delete('feature-flags/:id')
  async deleteFeatureFlag(@Param('id') id: string) {
    return this.adminSettingsService.deleteFeatureFlag(id);
  }

  @Get('fee-config')
  async getFeeConfig() {
    return this.adminSettingsService.getFeeConfig();
  }

  @Put('fee-config')
  async updateFeeConfig(@Body() data: any) {
    return this.adminSettingsService.updateFeeConfig(data);
  }

  @Get('notification-templates')
  async getNotificationTemplates() {
    return this.adminSettingsService.getNotificationTemplates();
  }

  @Post('notification-templates')
  async createNotificationTemplate(@Body() data: any) {
    return this.adminSettingsService.createNotificationTemplate(data);
  }

  @Put('notification-templates/:id')
  async updateNotificationTemplate(@Param('id') id: string, @Body() data: any) {
    return this.adminSettingsService.updateNotificationTemplate(id, data);
  }

  @Delete('notification-templates/:id')
  async deleteNotificationTemplate(@Param('id') id: string) {
    return this.adminSettingsService.deleteNotificationTemplate(id);
  }
}