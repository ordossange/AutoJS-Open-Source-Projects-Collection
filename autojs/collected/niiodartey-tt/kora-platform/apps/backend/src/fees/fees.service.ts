import {
  Injectable,
  NotFoundException,
  BadRequestException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import {
  FeeBreakdownDto,
  CreateFeeConfigDto,
  UpdateFeeConfigDto,
} from './dto/fee-calculation.dto';
import { Decimal } from '@prisma/client/runtime/library';

// FeeType enum (matches Prisma schema)
export enum FeeType {
  ESCROW = 'ESCROW',
  DELIVERY = 'DELIVERY',
  WITHDRAWAL = 'WITHDRAWAL',
  DEPOSIT = 'DEPOSIT',
}

@Injectable()
export class FeesService {
  constructor(private prisma: PrismaService) {}

  /**
   * Calculate fee for a given amount
   * Formula: fee = min(max(amount * percentage, minFee), maxFee)
   * Total = baseFee + (baseFee * vatRate)
   */
  async calculateFee(
    amount: number,
    feeType: FeeType = FeeType.ESCROW,
    currency: string = 'GHS',
  ): Promise<FeeBreakdownDto> {
    // Validate amount
    if (amount <= 0) {
      throw new BadRequestException('Amount must be greater than 0');
    }

    // Get active fee configuration
    const config = await this.getActiveConfiguration(feeType, currency);
    if (!config) {
      throw new NotFoundException(
        `No active fee configuration found for ${feeType} in ${currency}`,
      );
    }

    const amountDecimal = new Decimal(amount);
    const percentage = new Decimal(config.percentage);
    const minFee = new Decimal(config.minAmount);
    const maxFee = new Decimal(config.maxAmount);
    const vatRate = new Decimal(config.vatRate);

    // Calculate base fee: min(max(amount * percentage, minFee), maxFee)
    let calculatedFee = amountDecimal.times(percentage);
    let appliedRate = 'percentage';

    if (calculatedFee.lessThan(minFee)) {
      calculatedFee = minFee;
      appliedRate = 'minimum';
    } else if (calculatedFee.greaterThan(maxFee)) {
      calculatedFee = maxFee;
      appliedRate = 'maximum';
    }

    // Round to 2 decimal places
    const baseFee = calculatedFee.toDecimalPlaces(2, Decimal.ROUND_HALF_UP);

    // Calculate VAT
    const vat = baseFee
      .times(vatRate)
      .toDecimalPlaces(2, Decimal.ROUND_HALF_UP);

    // Total fee
    const totalFee = baseFee.plus(vat);

    // Grand total (amount + total fee)
    const grandTotal = amountDecimal.plus(totalFee);

    return {
      amount: amountDecimal.toNumber(),
      baseFee: baseFee.toNumber(),
      vat: vat.toNumber(),
      totalFee: totalFee.toNumber(),
      grandTotal: grandTotal.toNumber(),
      breakdown: {
        feePercentage: percentage.times(100).toNumber(), // Convert back to percentage
        minFee: minFee.toNumber(),
        maxFee: maxFee.toNumber(),
        vatRate: vatRate.times(100).toNumber(), // Convert back to percentage
        appliedRate,
      },
    };
  }

  /**
   * Get active fee configuration for a fee type and currency
   */
  async getActiveConfiguration(feeType: FeeType, currency: string = 'GHS') {
    const now = new Date();

    return this.prisma.feeConfiguration.findFirst({
      where: {
        feeType,
        currency,
        isActive: true,
        effectiveFrom: { lte: now },
        OR: [{ effectiveTo: null }, { effectiveTo: { gte: now } }],
      },
      orderBy: { effectiveFrom: 'desc' },
    });
  }

  /**
   * Get all fee configurations
   */
  async getAllConfigurations(includeInactive: boolean = false) {
    return this.prisma.feeConfiguration.findMany({
      where: includeInactive ? {} : { isActive: true },
      orderBy: [{ feeType: 'asc' }, { effectiveFrom: 'desc' }],
    });
  }

  /**
   * Get fee configuration by ID
   */
  async getConfigurationById(id: string) {
    const config = await this.prisma.feeConfiguration.findUnique({
      where: { id },
    });

    if (!config) {
      throw new NotFoundException(`Fee configuration not found: ${id}`);
    }

    return config;
  }

  /**
   * Create new fee configuration
   */
  async createConfiguration(dto: CreateFeeConfigDto, createdBy?: string) {
    // Convert percentage inputs to decimal (e.g., 1.5% -> 0.015)
    const percentage = new Decimal(dto.percentage).dividedBy(100);
    const vatRate = new Decimal(dto.vatRate).dividedBy(100);

    // Deactivate existing configurations for this type/currency
    await this.prisma.feeConfiguration.updateMany({
      where: {
        feeType: dto.feeType,
        currency: dto.currency || 'GHS',
        isActive: true,
      },
      data: {
        isActive: false,
        effectiveTo: new Date(),
      },
    });

    return this.prisma.feeConfiguration.create({
      data: {
        feeType: dto.feeType,
        currency: dto.currency || 'GHS',
        percentage: percentage.toNumber(),
        minAmount: dto.minAmount,
        maxAmount: dto.maxAmount,
        vatRate: vatRate.toNumber(),
        name: dto.name,
        description: dto.description,
        createdBy,
        isActive: true,
        effectiveFrom: new Date(),
      },
    });
  }

  /**
   * Update fee configuration (creates new version)
   */
  async updateConfiguration(
    id: string,
    dto: UpdateFeeConfigDto,
    updatedBy?: string,
  ) {
    const existing = await this.getConfigurationById(id);

    // Deactivate current configuration
    await this.prisma.feeConfiguration.update({
      where: { id },
      data: {
        isActive: false,
        effectiveTo: new Date(),
      },
    });

    // Create new version with updates
    const percentage =
      dto.percentage !== undefined
        ? new Decimal(dto.percentage).dividedBy(100).toNumber()
        : existing.percentage.toNumber();

    const vatRate =
      dto.vatRate !== undefined
        ? new Decimal(dto.vatRate).dividedBy(100).toNumber()
        : existing.vatRate.toNumber();

    return this.prisma.feeConfiguration.create({
      data: {
        feeType: existing.feeType,
        currency: existing.currency,
        percentage,
        minAmount: dto.minAmount ?? existing.minAmount,
        maxAmount: dto.maxAmount ?? existing.maxAmount,
        vatRate,
        name: dto.name ?? existing.name,
        description: dto.description ?? existing.description,
        createdBy: updatedBy,
        isActive: true,
        effectiveFrom: new Date(),
      },
    });
  }

  /**
   * Record fee calculation in history
   */
  async recordFeeHistory(
    escrowId: string,
    amount: number,
    feeBreakdown: FeeBreakdownDto,
    transactionReference?: string,
  ) {
    return this.prisma.feeHistory.create({
      data: {
        escrowId,
        transactionAmount: amount,
        baseFee: feeBreakdown.baseFee,
        vat: feeBreakdown.vat,
        totalFee: feeBreakdown.totalFee,
        feePercentage: new Decimal(feeBreakdown.breakdown.feePercentage)
          .dividedBy(100)
          .toNumber(),
        minFee: feeBreakdown.breakdown.minFee,
        maxFee: feeBreakdown.breakdown.maxFee,
        vatRate: new Decimal(feeBreakdown.breakdown.vatRate)
          .dividedBy(100)
          .toNumber(),
        transactionReference,
      },
    });
  }

  /**
   * Get fee history for an escrow
   */
  async getFeeHistory(escrowId: string) {
    return this.prisma.feeHistory.findMany({
      where: { escrowId },
      orderBy: { calculatedAt: 'desc' },
    });
  }

  /**
   * Calculate escrow fee (convenience method)
   */
  async calculateEscrowFee(
    amount: number,
    currency: string = 'GHS',
  ): Promise<FeeBreakdownDto> {
    return this.calculateFee(amount, FeeType.ESCROW, currency);
  }

  /**
   * ✅ NEW: Calculate withdrawal fee (convenience method)
   * Centralized fee calculation for withdrawal operations
   * 
   * @param amount - Withdrawal amount in base currency
   * @param provider - Payment provider (MTN_MOMO, VODAFONE, AIRTELTIGO)
   * @param currency - Currency code (default: GHS)
   * @returns Fee breakdown with base fee, VAT, and total
   */
  async calculateWithdrawalFee(
    amount: number,
    provider: string,
    currency: string = 'GHS',
  ): Promise<FeeBreakdownDto> {
    // Use centralized fee calculation from FeeConfiguration table
    // This pulls from database, allowing dynamic fee changes without code deployment
    return this.calculateFee(amount, FeeType.WITHDRAWAL, currency);
  }
}