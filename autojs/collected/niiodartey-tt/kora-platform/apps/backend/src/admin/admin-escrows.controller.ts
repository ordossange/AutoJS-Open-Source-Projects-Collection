// apps/backend/src/admin/admin-escrows.controller.ts
import {
    Controller,
    Get,
    Put,
    Post,
    Param,
    Query,
    Body,
    UseGuards,
  } from '@nestjs/common';
  import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
  import { AdminEscrowsService } from './admin-escrows.service';
  import { EscrowStatus } from '@prisma/client';
  import { CurrentUser } from '../common/decorators/current-user.decorator';
  
  @Controller('admin/escrows')
  @UseGuards(JwtAuthGuard)
  export class AdminEscrowsController {
    constructor(private adminEscrowsService: AdminEscrowsService) {}
  
    @Get()
    async getEscrows(
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
      @Query('search') search?: string,
      @Query('status') status?: EscrowStatus,
      @Query('sortBy') sortBy?: string,
      @Query('sortOrder') sortOrder?: 'asc' | 'desc',
    ) {
      return this.adminEscrowsService.getEscrows({
        page: page ? parseInt(page, 10) : undefined,
        pageSize: pageSize ? parseInt(pageSize, 10) : undefined,
        search,
        status,
        sortBy,
        sortOrder,
      });
    }
  
    @Get('statistics')
    async getStatistics() {
      return this.adminEscrowsService.getEscrowStatistics();
    }
  
    @Get(':id')
    async getEscrowDetails(@Param('id') escrowId: string) {
      return this.adminEscrowsService.getEscrowDetails(escrowId);
    }
  
    @Put(':id/status')
    async updateEscrowStatus(
      @Param('id') escrowId: string,
      @Body() body: { status: EscrowStatus; reason?: string },
      @CurrentUser() user: { id: string },
    ) {
      return this.adminEscrowsService.updateEscrowStatus(
        escrowId,
        body.status,
        body.reason,
        user.id,
      );
    }
  
    @Post(':id/release')
    async releaseToSeller(
      @Param('id') escrowId: string,
      @Body() body: { reason?: string },
      @CurrentUser() user: { id: string },
    ) {
      return this.adminEscrowsService.releaseToSeller(
        escrowId,
        body.reason,
        user.id,
      );
    }
  
    @Post(':id/refund')
    async refundToBuyer(
      @Param('id') escrowId: string,
      @Body() body: { reason?: string },
      @CurrentUser() user: { id: string },
    ) {
      return this.adminEscrowsService.refundToBuyer(
        escrowId,
        body.reason,
        user.id,
      );
    }
  
    @Get(':id/timeline')
    async getEscrowTimeline(@Param('id') escrowId: string) {
      return this.adminEscrowsService.getEscrowTimeline(escrowId);
    }
  
    @Get(':id/messages')
    async getEscrowMessages(@Param('id') escrowId: string) {
      return this.adminEscrowsService.getEscrowMessages(escrowId);
    }
  }