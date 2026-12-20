// apps/backend/src/admin/admin-disputes.controller.ts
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
  import { AdminDisputesService } from './admin-disputes.service';
  import { DisputeStatus } from '@prisma/client';
  import { CurrentUser } from '../common/decorators/current-user.decorator';
  
  @Controller('admin/disputes')
  @UseGuards(JwtAuthGuard)
  export class AdminDisputesController {
    constructor(private adminDisputesService: AdminDisputesService) {}
  
    @Get()
    async getDisputes(
      @Query('page') page?: string,
      @Query('pageSize') pageSize?: string,
      @Query('search') search?: string,
      @Query('status') status?: DisputeStatus,
      @Query('sortBy') sortBy?: string,
      @Query('sortOrder') sortOrder?: 'asc' | 'desc',
    ) {
      return this.adminDisputesService.getDisputes({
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
      return this.adminDisputesService.getDisputeStatistics();
    }
  
    @Get(':id')
    async getDisputeDetails(@Param('id') disputeId: string) {
      return this.adminDisputesService.getDisputeDetails(disputeId);
    }
  
    @Post(':id/resolve')
    async resolveDispute(
      @Param('id') disputeId: string,
      @Body()
      body: {
        decision: 'BUYER' | 'SELLER' | 'SPLIT';
        buyerAmount?: string;
        sellerAmount?: string;
        notes?: string;
      },
      @CurrentUser() user: { id: string },
    ) {
      return this.adminDisputesService.resolveDispute(
        disputeId,
        body,
        user.id,
      );
    }
  
    @Put(':id/status')
    async updateDisputeStatus(
      @Param('id') disputeId: string,
      @Body() body: { status: DisputeStatus; notes?: string },
      @CurrentUser() user: { id: string },
    ) {
      return this.adminDisputesService.updateDisputeStatus(
        disputeId,
        body.status,
        body.notes,
        user.id,
      );
    }
  }