import {
  Controller,
  Get,
  Post,
  Patch,
  Body,
  Param,
  Query,
  UseGuards,
  HttpCode,
  HttpStatus,
} from '@nestjs/common';
import { FeesService } from './fees.service';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';
import {
  CalculateFeeDto,
  CreateFeeConfigDto,
  UpdateFeeConfigDto,
} from './dto/fee-calculation.dto';
import { FeeType } from './fees.service';

@Controller('admin/fees')
@UseGuards(JwtAuthGuard)
export class FeesController {
  constructor(private feesService: FeesService) {}

  /**
   * Calculate fee for an amount (preview)
   * GET /admin/fees/calculate?amount=100&feeType=ESCROW&currency=GHS
   */
  @Get('calculate')
  @HttpCode(HttpStatus.OK)
  async calculateFee(@Query() query: CalculateFeeDto) {
    return this.feesService.calculateFee(
      query.amount,
      query.feeType || FeeType.ESCROW,
      query.currency || 'GHS',
    );
  }

  /**
   * Get all fee configurations
   * GET /admin/fees
   */
  @Get()
  @HttpCode(HttpStatus.OK)
  async getAllConfigurations(
    @Query('includeInactive') includeInactive?: string,
  ) {
    const configs = await this.feesService.getAllConfigurations(
      includeInactive === 'true',
    );

    // Format response with readable percentages
    return configs.map((config: any) => ({
      ...config,
      percentage: Number(config.percentage) * 100,
      vatRate: Number(config.vatRate) * 100,
      minAmount: Number(config.minAmount),
      maxAmount: Number(config.maxAmount),
    }));
  }

  /**
   * Get fee configuration by ID
   * GET /admin/fees/:id
   */
  @Get(':id')
  @HttpCode(HttpStatus.OK)
  async getConfiguration(@Param('id') id: string) {
    const config = await this.feesService.getConfigurationById(id);
    return {
      ...config,
      percentage: Number(config.percentage) * 100,
      vatRate: Number(config.vatRate) * 100,
      minAmount: Number(config.minAmount),
      maxAmount: Number(config.maxAmount),
    };
  }

  /**
   * Create new fee configuration
   * POST /admin/fees
   */
  @Post()
  @HttpCode(HttpStatus.CREATED)
  async createConfiguration(
    @Body() dto: CreateFeeConfigDto,
    @CurrentUser() user: any,
  ) {
    const config = await this.feesService.createConfiguration(dto, user?.id);
    return {
      message: 'Fee configuration created successfully',
      configuration: {
        ...config,
        percentage: Number(config.percentage) * 100,
        vatRate: Number(config.vatRate) * 100,
        minAmount: Number(config.minAmount),
        maxAmount: Number(config.maxAmount),
      },
    };
  }

  /**
   * Update fee configuration (creates new version)
   * PATCH /admin/fees/:id
   */
  @Patch(':id')
  @HttpCode(HttpStatus.OK)
  async updateConfiguration(
    @Param('id') id: string,
    @Body() dto: UpdateFeeConfigDto,
    @CurrentUser() user: any,
  ) {
    const config = await this.feesService.updateConfiguration(
      id,
      dto,
      user?.id,
    );
    return {
      message: 'Fee configuration updated successfully (new version created)',
      configuration: {
        ...config,
        percentage: Number(config.percentage) * 100,
        vatRate: Number(config.vatRate) * 100,
        minAmount: Number(config.minAmount),
        maxAmount: Number(config.maxAmount),
      },
    };
  }

  /**
   * Get active configuration for a fee type
   * GET /admin/fees/active/:feeType
   */
  @Get('active/:feeType')
  @HttpCode(HttpStatus.OK)
  async getActiveConfiguration(
    @Param('feeType') feeType: FeeType,
    @Query('currency') currency?: string,
  ) {
    const config = await this.feesService.getActiveConfiguration(
      feeType,
      currency || 'GHS',
    );

    if (!config) {
      return { message: 'No active configuration found', configuration: null };
    }

    return {
      configuration: {
        ...config,
        percentage: Number(config.percentage) * 100,
        vatRate: Number(config.vatRate) * 100,
        minAmount: Number(config.minAmount),
        maxAmount: Number(config.maxAmount),
      },
    };
  }
}
