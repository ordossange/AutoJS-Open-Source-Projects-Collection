import {
  Controller,
  Post,
  Get,
  Body,
  Param,
  Query,
  UseGuards,
  Request,
  Logger,
  BadRequestException,
} from '@nestjs/common';
import {
  ApiTags,
  ApiOperation,
  ApiResponse,
  ApiBearerAuth,
} from '@nestjs/swagger';
import { WithdrawalService } from './withdrawal.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import {
  InitiateWithdrawalDto,
  WithdrawalResponseDto,
} from './dto';

@ApiTags('withdrawals')
@Controller('withdrawals')
export class WithdrawalController {
  private readonly logger = new Logger(WithdrawalController.name);

  constructor(private readonly withdrawalService: WithdrawalService) {}

  /**
   * Initiate a new withdrawal
   */
  @Post()
  @UseGuards(JwtAuthGuard)
  @ApiBearerAuth()
  @ApiOperation({ summary: 'Initiate withdrawal to mobile money' })
  @ApiResponse({
    status: 201,
    description: 'Withdrawal initiated successfully',
    type: WithdrawalResponseDto,
  })
  @ApiResponse({
    status: 400,
    description: 'Invalid request or insufficient balance',
  })
  @ApiResponse({ status: 401, description: 'Unauthorized' })
  async initiateWithdrawal(
    @Request() req: any,
    @Body() dto: InitiateWithdrawalDto,
  ) {
    const userId = req.user.id;
    return this.withdrawalService.initiateWithdrawal(userId, dto);
  }

  /**
   * Get user's withdrawal history
   */
  @Get()
  @UseGuards(JwtAuthGuard)
  @ApiBearerAuth()
  @ApiOperation({ summary: 'Get withdrawal history' })
  @ApiResponse({ status: 200, description: 'Withdrawal history retrieved' })
  async getUserWithdrawals(
    @Request() req: any,
    @Query('page') page: number = 1,
    @Query('limit') limit: number = 20,
  ) {
    const userId = req.user.id;
    return this.withdrawalService.getUserWithdrawals(userId, page, limit);
  }

  /**
   * Get single withdrawal details
   */
  @Get(':id')
  @UseGuards(JwtAuthGuard)
  @ApiBearerAuth()
  @ApiOperation({ summary: 'Get withdrawal details' })
  @ApiResponse({ status: 200, description: 'Withdrawal details retrieved' })
  @ApiResponse({ status: 404, description: 'Withdrawal not found' })
  async getWithdrawalById(
    @Request() req: any,
    @Param('id') withdrawalId: string,
  ) {
    const userId = req.user.id;
    return this.withdrawalService.getWithdrawalById(withdrawalId, userId);
  }

  // ✅ REMOVED: All webhook endpoints (lines 105-157 deleted)
  // Webhooks now handled centrally by /webhooks/momo/{provider}
}