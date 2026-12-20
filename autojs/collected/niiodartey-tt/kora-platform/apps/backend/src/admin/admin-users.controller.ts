// apps/backend/src/admin/admin-users.controller.ts
import {
    Controller,
    Get,
    Put,
    Param,
    Query,
    Body,
    UseGuards,
  } from '@nestjs/common';
  import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
  import { AdminUsersService } from './admin-users.service';
  import { UserStatus } from '@prisma/client';
  
  @Controller('admin/users')
  @UseGuards(JwtAuthGuard)
  export class AdminUsersController {
    constructor(private adminUsersService: AdminUsersService) {}
  
    @Get()
    async getUsers(
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
      @Query('search') search?: string,
      @Query('status') status?: UserStatus,
      @Query('sortBy') sortBy?: string,
      @Query('sortOrder') sortOrder?: 'asc' | 'desc',
    ) {
      return this.adminUsersService.getUsers({
        page: page ? parseInt(page, 10) : undefined,
        pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
        search,
        status,
        sortBy,
        sortOrder,
      });
    }
  
    @Get(':id')
    async getUserDetails(@Param('id') userId: string) {
      return this.adminUsersService.getUserDetails(userId);
    }
  
    @Put(':id/status')
    async updateUserStatus(
      @Param('id') userId: string,
      @Body() body: { status: UserStatus; reason?: string },
    ) {
      return this.adminUsersService.updateUserStatus(
        userId,
        body.status,
        body.reason,
      );
    }
  
    @Get(':id/escrows')
    async getUserEscrows(
      @Param('id') userId: string,
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
    ) {
      return this.adminUsersService.getUserEscrows(userId, {
        page: page ? parseInt(page, 10) : undefined,
        pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
      });
    }
  
    @Get(':id/transactions')
    async getUserTransactions(
      @Param('id') userId: string,
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
    ) {
      return this.adminUsersService.getUserTransactions(userId, {
        page: page ? parseInt(page, 10) : undefined,
        pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
      });
    }
  
    @Get(':id/wallets')
    async getUserWallets(@Param('id') userId: string) {
      return this.adminUsersService.getUserWallets(userId);
    }
  
    @Get(':id/disputes')
    async getUserDisputes(
      @Param('id') userId: string,
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
    ) {
      return this.adminUsersService.getUserDisputes(userId, {
        page: page ? parseInt(page, 10) : undefined,
        pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
      });
    }
  
    @Get(':id/activity')
    async getUserActivity(
      @Param('id') userId: string,
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
    ) {
      return this.adminUsersService.getUserActivity(userId, {
        page: page ? parseInt(page, 10) : undefined,
        pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
      });
    }
  }