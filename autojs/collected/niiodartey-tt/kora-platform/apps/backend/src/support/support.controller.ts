// apps/backend/src/support/support.controller.ts
import {
    Controller,
    Post,
    Body,
    UseGuards,
    HttpCode,
    HttpStatus,
  } from '@nestjs/common';
  import { PrismaService } from '../prisma/prisma.service';
  import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
  import { CurrentUser } from '../common/decorators/current-user.decorator';
  
  @Controller('support')
  @UseGuards(JwtAuthGuard)
  export class SupportController {
    constructor(private prisma: PrismaService) {}
  
    @Post('ticket')
    @HttpCode(HttpStatus.OK)
    async createTicket(
      @CurrentUser() user: { id: string },
      @Body() data: { subject: string; message: string },
    ) {
      const ticketId = `TICKET-${Date.now()}`;
  
      // TODO: Implement actual ticket storage in database
      // For now, log to audit trail
      await this.prisma.auditLog.create({
        data: {
          userId: user.id,
          action: 'CREATE',
          entity: 'SUPPORT_TICKET',
          entityId: ticketId,
          entityType: 'SUPPORT_TICKET',
          metadata: {
            subject: data.subject,
            message: data.message,
          },
          ipAddress: 'unknown',
          userAgent: 'unknown',
        },
      });
  
      return {
        success: true,
        ticketId,
        message: 'Support ticket created. We will respond within 24 hours.',
      };
    }
  }