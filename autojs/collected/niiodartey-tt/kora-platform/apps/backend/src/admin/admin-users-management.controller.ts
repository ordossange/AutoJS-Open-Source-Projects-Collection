// apps/backend/src/admin/admin-users-management.controller.ts
import {
    Controller,
    Get,
    Post,
    Put,
    Delete,
    Patch,
    Body,
    Param,
    Query,
    UseGuards,
    HttpCode,
    HttpStatus,
  } from '@nestjs/common';
  import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
  import { AdminUsersManagementService } from './admin-users-management.service';
  import { CurrentUser } from '../common/decorators/current-user.decorator';
  
  @Controller('admin/admin-users')
  @UseGuards(JwtAuthGuard)
  export class AdminUsersManagementController {
    constructor(
      private adminUsersManagementService: AdminUsersManagementService,
    ) {}
  
    /**
     * Get all admin users
     * GET /admin/admin-users
     */
    @Get()
    @HttpCode(HttpStatus.OK)
    async getAllAdmins() {
      const admins = await this.adminUsersManagementService.getAllAdmins();
      return {
        success: true,
        data: admins,
      };
    }
  
    /**
     * Get admin statistics
     * GET /admin/admin-users/stats
     */
    @Get('stats')
    @HttpCode(HttpStatus.OK)
    async getAdminStats() {
      const stats = await this.adminUsersManagementService.getAdminStats();
      return {
        success: true,
        data: stats,
      };
    }
  
    /**
     * Get admin by ID
     * GET /admin/admin-users/:id
     */
    @Get(':id')
    @HttpCode(HttpStatus.OK)
    async getAdminById(@Param('id') id: string) {
      const admin = await this.adminUsersManagementService.getAdminById(id);
      return {
        success: true,
        data: admin,
      };
    }
  
    /**
     * Get admin activity log
     * GET /admin/admin-users/:id/activity
     */
    @Get(':id/activity')
    @HttpCode(HttpStatus.OK)
    async getAdminActivity(
      @Param('id') id: string,
      @Query('limit') limit?: string,
    ) {
      const activityLimit = limit ? parseInt(limit, 10) : 50;
      const activities =
        await this.adminUsersManagementService.getAdminActivity(
          id,
          activityLimit,
        );
      return {
        success: true,
        data: activities,
      };
    }
  
    /**
     * Create new admin user
     * POST /admin/admin-users
     */
    @Post()
    @HttpCode(HttpStatus.CREATED)
    async createAdmin(
      @Body()
      body: {
        email: string;
        phone: string;
        firstName: string;
        lastName: string;
        password: string;
        role: 'ADMIN' | 'SUPER_ADMIN';
      },
    ) {
      const admin = await this.adminUsersManagementService.createAdmin(body);
      return {
        success: true,
        message: 'Admin user created successfully',
        data: admin,
      };
    }
  
    /**
     * Update admin user
     * PUT /admin/admin-users/:id
     */
    @Put(':id')
    @HttpCode(HttpStatus.OK)
    async updateAdmin(
      @Param('id') id: string,
      @Body()
      body: {
        email?: string;
        phone?: string;
        firstName?: string;
        lastName?: string;
        role?: 'ADMIN' | 'SUPER_ADMIN';
        isActive?: boolean;
      },
    ) {
      const updated = await this.adminUsersManagementService.updateAdmin(
        id,
        body,
      );
      return {
        success: true,
        message: 'Admin updated successfully',
        data: updated,
      };
    }
  
    /**
     * Reset admin password
     * PATCH /admin/admin-users/:id/reset-password
     */
    @Patch(':id/reset-password')
    @HttpCode(HttpStatus.OK)
    async resetAdminPassword(
      @Param('id') id: string,
      @Body() body: { newPassword: string },
    ) {
      const result = await this.adminUsersManagementService.resetAdminPassword(
        id,
        body.newPassword,
      );
      return {
        success: true,
        message: result.message,
      };
    }
  
    /**
     * Toggle admin status (suspend/activate)
     * PATCH /admin/admin-users/:id/toggle-status
     */
    @Patch(':id/toggle-status')
    @HttpCode(HttpStatus.OK)
    async toggleAdminStatus(
      @Param('id') id: string,
      @Body() body: { isActive: boolean },
      @CurrentUser() currentUser: any,
    ) {
      // Prevent self-suspension
      if (id === currentUser.id && !body.isActive) {
        return {
          success: false,
          message: 'You cannot suspend your own account',
        };
      }
  
      const result = await this.adminUsersManagementService.toggleAdminStatus(
        id,
        body.isActive,
      );
      return {
        success: true,
        message: body.isActive
          ? 'Admin activated successfully'
          : 'Admin suspended successfully',
        data: result,
      };
    }
  
    /**
     * Delete admin (soft delete)
     * DELETE /admin/admin-users/:id
     */
    @Delete(':id')
    @HttpCode(HttpStatus.OK)
    async deleteAdmin(@Param('id') id: string, @CurrentUser() currentUser: any) {
      // Prevent self-deletion
      if (id === currentUser.id) {
        return {
          success: false,
          message: 'You cannot delete your own account',
        };
      }
  
      const result = await this.adminUsersManagementService.deleteAdmin(id);
      return {
        success: true,
        message: result.message,
      };
    }
  }