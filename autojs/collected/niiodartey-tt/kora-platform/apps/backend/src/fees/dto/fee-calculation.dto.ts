import {
  IsNumber,
  IsString,
  IsEnum,
  IsOptional,
  Min,
  IsPositive,
} from 'class-validator';
import { FeeType } from '../fees.service';

export class CalculateFeeDto {
  @IsNumber()
  @IsPositive()
  @Min(0.01)
  amount: number;

  @IsString()
  @IsOptional()
  currency?: string = 'GHS';

  @IsEnum(FeeType)
  @IsOptional()
  feeType?: FeeType = FeeType.ESCROW;
}

export class FeeBreakdownDto {
  amount: number;
  baseFee: number;
  vat: number;
  totalFee: number;
  grandTotal: number;
  breakdown: {
    feePercentage: number;
    minFee: number;
    maxFee: number;
    vatRate: number;
    appliedRate: string; // 'percentage', 'minimum', or 'maximum'
  };
}

export class CreateFeeConfigDto {
  @IsEnum(FeeType)
  feeType: FeeType;

  @IsString()
  @IsOptional()
  currency?: string = 'GHS';

  @IsNumber()
  @Min(0)
  percentage: number; // e.g., 1.5 for 1.5%

  @IsNumber()
  @Min(0)
  minAmount: number;

  @IsNumber()
  @Min(0)
  maxAmount: number;

  @IsNumber()
  @Min(0)
  vatRate: number; // e.g., 15 for 15%

  @IsString()
  @IsOptional()
  name?: string;

  @IsString()
  @IsOptional()
  description?: string;
}

export class UpdateFeeConfigDto {
  @IsNumber()
  @Min(0)
  @IsOptional()
  percentage?: number;

  @IsNumber()
  @Min(0)
  @IsOptional()
  minAmount?: number;

  @IsNumber()
  @Min(0)
  @IsOptional()
  maxAmount?: number;

  @IsNumber()
  @Min(0)
  @IsOptional()
  vatRate?: number;

  @IsString()
  @IsOptional()
  name?: string;

  @IsString()
  @IsOptional()
  description?: string;
}
