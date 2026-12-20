import {
  Controller,
  Post,
  Get,
  Body,
  Param,
  UseGuards,
  Req,
  HttpCode,
  HttpStatus,
} from '@nestjs/common';
import { PaymentService } from './payment.service';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';
import { DepositDto } from './dto/deposit.dto';
import type { Request } from 'express';

@Controller('payments')
@UseGuards(JwtAuthGuard)
export class PaymentController {
  constructor(private paymentService: PaymentService) {}

  /**
   * Initiate wallet deposit
   * POST /payments/deposit
   */
  @Post('deposit')
  @HttpCode(HttpStatus.CREATED)
  async deposit(
    @CurrentUser() user: any,
    @Body() dto: DepositDto,
    @Req() req: Request,
  ): Promise<{
    paymentId: string;
    reference: string;
    amount: number;
    status: any;
    providerReference: string;
    message: string;
  }> {
    return this.paymentService.initiateDeposit({
      userId: user.id,
      amount: dto.amount,
      currency: dto.currency,
      method: dto.method,
      phoneNumber: dto.phoneNumber,
      ipAddress: req.ip || 'unknown',
      userAgent: req.get('user-agent') || 'unknown',
    });
  }

  /**
   * Check payment status
   * GET /payments/:paymentId/status
   */
  @Get(':paymentId/status')
  @HttpCode(HttpStatus.OK)
  async checkStatus(
    @CurrentUser() user: any,
    @Param('paymentId') paymentId: string,
  ) {
    return this.paymentService.checkPaymentStatus(paymentId);
  }
}
