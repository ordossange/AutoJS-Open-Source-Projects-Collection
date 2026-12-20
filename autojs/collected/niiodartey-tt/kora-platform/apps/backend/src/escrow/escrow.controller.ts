import {
  Controller,
  Post,
  Get,
  Body,
  Param,
  Query,
  UseGuards,
  HttpCode,
  HttpStatus,
  Logger,
  UnauthorizedException,
  DefaultValuePipe,
  ParseIntPipe,
  BadRequestException, 
  NotFoundException,
} from '@nestjs/common';
import { EscrowService } from './escrow.service';
import { PaymentRequestService } from './payment-request.service';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';
import { CreateEscrowDto } from './dto/create-escrow.dto';
import { FundEscrowDto } from './dto/fund-escrow.dto';
import { ReleaseEscrowDto } from './dto/release-escrow.dto';
import { RefundEscrowDto } from './dto/refund-escrow.dto';
import { PaymentRequestDto } from './dto/payment-request.dto';
import { FundEscrowDirectDto } from './dto/fund-escrow-direct.dto';
import { FeesService } from '../fees/fees.service';

interface AuthenticatedUser {
  id: string;
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  role: string;
  status: string;
  kycStatus: string;
  riskLevel: string;
}

@Controller('escrow')
@UseGuards(JwtAuthGuard)
export class EscrowController {
  private readonly logger = new Logger(EscrowController.name);

  constructor(
    private escrowService: EscrowService,
    private paymentRequestService: PaymentRequestService,
    private feesService: FeesService,
  ) {}

  /**
   * Create new escrow
   * POST /escrow
   */
  @Post()
  @HttpCode(HttpStatus.CREATED)
  async createEscrow(
    @CurrentUser() user: AuthenticatedUser,
    @Body() dto: CreateEscrowDto,
  ) {
    const escrow = await this.escrowService.createEscrow(dto, user.id);

    // Record fee history
    if (escrow.fee && parseFloat(escrow.fee.toString()) > 0) {
      try {
        const feeBreakdown = await this.feesService.calculateEscrowFee(
          parseFloat(escrow.amount.toString()),
          'GHS',
        );
        
        await this.feesService.recordFeeHistory(
          escrow.id,
          parseFloat(escrow.amount.toString()),
          feeBreakdown,
          escrow.reference,
        );

        this.logger.log(`Fee history recorded for escrow ${escrow.id}`);
      } catch (error) {
        this.logger.error(`Failed to record fee history`, { 
          error: error instanceof Error ? error.message : String(error),
        });
      }
    }

    return escrow;
  }

  /**
   * Get user's escrows with pagination
   * GET /escrow?page=1&limit=20&role=buyer|seller
   */
  @Get()
  @HttpCode(HttpStatus.OK)
  async getUserEscrows(
    @CurrentUser() user: AuthenticatedUser,
    @Query('page', new DefaultValuePipe(1), ParseIntPipe) page: number,
    @Query('limit', new DefaultValuePipe(20), ParseIntPipe) limit: number,
    @Query('role') role?: 'buyer' | 'seller',
  ) {
    // Validate pagination bounds
    const validatedPage = Math.max(1, page);
    const validatedLimit = Math.min(100, Math.max(1, limit));

    return this.escrowService.getUserEscrows(
      user.id,
      role,
      validatedPage,
      validatedLimit,
    );
  }

  /**
   * Get dashboard statistics
   * GET /escrow/dashboard/stats
   */
  @Get('dashboard/stats')
  @HttpCode(HttpStatus.OK)
  async getDashboardStats(@CurrentUser() user: AuthenticatedUser) {
    return this.escrowService.getDashboardStats(user.id);
  }

  /**
   * Lookup partner by phone number
   * GET /escrow/partner/lookup?phone=+233241234567
   * MUST BE BEFORE :id ROUTE
   */
  @Get('partner/lookup')
  @HttpCode(HttpStatus.OK)
  async lookupPartner(@Query('phone') phone: string) {
    // Trim and remove any spaces
    const cleanPhone = phone?.trim().replace(/\s+/g, '');
    
    this.logger.log(`🔍 Partner lookup request: ${cleanPhone}`);
    
    if (!cleanPhone) {
      this.logger.warn('Partner lookup failed: No phone provided');
      throw new BadRequestException('Phone number is required');
    }

    try {
      const user = await this.escrowService['prisma'].user.findUnique({
        where: { phone: cleanPhone },
        select: {
          id: true,
          firstName: true,
          lastName: true,
          phone: true,
        },
      });

      if (!user) {
        this.logger.log(`❌ Partner not found for phone: ${cleanPhone}`);
        throw new NotFoundException('Partner not found');
      }

      this.logger.log(`✅ Partner found: ${user.firstName} ${user.lastName}`);
      
      return {
        id: user.id,
        firstName: user.firstName,
        lastName: user.lastName,
        phone: user.phone,
        isKoraUser: true,
      };
    } catch (error) {
      this.logger.error('Partner lookup error:', error);
      throw error;
    }
  }

  /**
   * Get escrow by ID
   * GET /escrow/:id
   */
  @Get(':id')
  @HttpCode(HttpStatus.OK)
  async getEscrow(@CurrentUser() user: AuthenticatedUser, @Param('id') id: string) {
    return this.escrowService.getEscrow(id, user.id);
  }

  /**
   * Fund escrow (buyer)
   * POST /escrow/fund
   */
  @Post('fund')
  @HttpCode(HttpStatus.OK)
  async fundEscrow(@CurrentUser() user: AuthenticatedUser, @Body() dto: FundEscrowDto) {
    if (!user || !user.id) {
      this.logger.error('Fund escrow failed: user or user.id is undefined', {
        user,
        hasUser: !!user,
        userId: user?.id,
        escrowId: dto.escrowId,
      });
      throw new UnauthorizedException(
        'User authentication failed. Please log in again.',
      );
    }

    this.logger.log(`Fund escrow request`, {
      userId: user.id,
      escrowId: dto.escrowId,
      userEmail: user.email,
    });

    try {
      const result = await this.escrowService.fundEscrow(dto, user.id);
      this.logger.log(`Escrow funded successfully`, {
        userId: user.id,
        escrowId: dto.escrowId,
      });
      return result;
    } catch (error: unknown) {
      const errorMessage = error instanceof Error ? error.message : String(error);
      const errorStack = error instanceof Error ? error.stack : undefined;
      this.logger.error(`Fund escrow failed`, {
        userId: user.id,
        escrowId: dto.escrowId,
        error: errorMessage,
        stack: errorStack,
      });
      throw error;
    }
  }

  /**
   * Fund escrow directly from MTN (no wallet)
   * POST /escrow/fund-direct
   */
  @Post('fund-direct')
  @HttpCode(HttpStatus.OK)
  async fundEscrowDirect(
    @CurrentUser() user: AuthenticatedUser,
    @Body() dto: FundEscrowDirectDto,
  ) {
    const result = await this.escrowService.fundEscrowDirect(
      dto.escrowId,
      user.id,
      dto.provider,
      dto.phoneNumber,
    );

    // Auto-trigger webhook in development
    if (process.env.NODE_ENV !== 'production') {
      setTimeout(async () => {
        try {
          const paymentRef = result.paymentReference;
          await this.escrowService.processDirectFundingWebhook(
            paymentRef,
            'SUCCESSFUL',
            `DEV-${Date.now()}`,
          );
          this.logger.log(`[DEV] Auto-funded escrow via webhook: ${paymentRef}`);
        } catch (error) {
          this.logger.error('[DEV] Auto-fund failed', error);
        }
      }, 3000); // 3 second delay to simulate real MTN
    }

    return result;
  }

  /**
   * Mark goods as shipped (seller)
   * POST /escrow/:id/ship
   */
  @Post(':id/ship')
  @HttpCode(HttpStatus.OK)
  async markAsShipped(
    @CurrentUser() user: AuthenticatedUser,
    @Param('id') escrowId: string,
  ) {
    return this.escrowService.markAsShipped(escrowId, user.id);
  }

  /**
   * Mark goods as delivered (buyer)
   * POST /escrow/:id/deliver
   */
  @Post(':id/deliver')
  @HttpCode(HttpStatus.OK)
  async markAsDelivered(
    @CurrentUser() user: AuthenticatedUser,
    @Param('id') escrowId: string,
  ) {
    return this.escrowService.markAsDelivered(escrowId, user.id);
  }

  /**
   * Cancel escrow (buyer only, before funding)
   * POST /escrow/:id/cancel
   */
  @Post(':id/cancel')
  @HttpCode(HttpStatus.OK)
  async cancelEscrow(
    @CurrentUser() user: AuthenticatedUser,
    @Param('id') escrowId: string,
  ) {
    return this.escrowService.cancelEscrow(escrowId, user.id);
  }

  /**
   * Release escrow directly to seller MTN (no wallet)
   * POST /escrow/release-direct
   */
  @Post('release-direct')
  @HttpCode(HttpStatus.OK)
  async releaseEscrowDirect(
    @CurrentUser() user: AuthenticatedUser,
    @Body() body: { escrowId: string; pin: string },
  ) {
    return this.escrowService.releaseEscrowDirect(
      body.escrowId,
      user.id,
      body.pin,
    );
  }

  /**
   * Release escrow to seller (buyer)
   * POST /escrow/release
   */
  @Post('release')
  @HttpCode(HttpStatus.OK)
  async releaseEscrow(@CurrentUser() user: AuthenticatedUser, @Body() dto: ReleaseEscrowDto) {
    return this.escrowService.releaseEscrow(dto, user.id);
  }

  /**
   * Refund escrow to buyer (admin/dispute resolution)
   * POST /escrow/refund
   */
  @Post('refund')
  @HttpCode(HttpStatus.OK)
  async refundEscrow(@Body() dto: RefundEscrowDto) {
    return this.escrowService.refundEscrow(dto);
  }

  /**
   * Create payment request in chat (seller)
   * POST /escrow/payment-request
   */
  @Post('payment-request')
  @HttpCode(HttpStatus.CREATED)
  async createPaymentRequest(
    @CurrentUser() user: AuthenticatedUser,
    @Body() dto: PaymentRequestDto,
  ) {
    return this.paymentRequestService.createPaymentRequest(user.id, dto);
  }

  /**
   * Accept payment request (buyer)
   * POST /escrow/payment-request/:escrowId/accept
   */
  @Post('payment-request/:escrowId/accept')
  @HttpCode(HttpStatus.OK)
  async acceptPaymentRequest(
    @CurrentUser() user: AuthenticatedUser,
    @Param('escrowId') escrowId: string,
    @Body('pin') pin: string,
  ) {
    return this.paymentRequestService.acceptPaymentRequest(
      escrowId,
      user.id,
      pin,
    );
  }

  /**
   * Decline payment request (buyer)
   * POST /escrow/payment-request/:escrowId/decline
   */
  @Post('payment-request/:escrowId/decline')
  @HttpCode(HttpStatus.OK)
  async declinePaymentRequest(
    @CurrentUser() user: AuthenticatedUser,
    @Param('escrowId') escrowId: string,
    @Body('reason') reason?: string,
  ) {
    return this.paymentRequestService.declinePaymentRequest(
      escrowId,
      user.id,
      reason,
    );
  }

  /**
   * Update payment request status (admin/automated processes)
   * POST /escrow/payment-request/:escrowId/status
   */
  @Post('payment-request/:escrowId/status')
  @HttpCode(HttpStatus.OK)
  async updatePaymentRequestStatus(
    @CurrentUser() user: AuthenticatedUser,
    @Param('escrowId') escrowId: string,
    @Body('status') status: string,
  ) {
    return this.paymentRequestService.updatePaymentRequestStatus(
      escrowId,
      user.id,
      status,
    );
  }
}