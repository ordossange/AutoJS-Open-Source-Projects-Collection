import {
  IsNumber,
  IsString,
  IsEnum,
  IsOptional,
  Min,
  Matches,
} from 'class-validator';
import { PaymentMethod } from '@prisma/client';

export class DepositDto {
  @IsNumber()
  @Min(1, { message: 'Amount must be at least 1 GHS' })
  amount: number;

  @IsString()
  @IsOptional()
  currency?: string = 'GHS';

  @IsEnum(PaymentMethod, {
    message: 'Method must be one of: MOMO_MTN, MOMO_VODAFONE, MOMO_AIRTELTIGO',
  })
  method: PaymentMethod;

  @IsString()
  @Matches(/^(\+?233|0)\d{9}$/, {
    message: 'Invalid phone number format. Use 0XXXXXXXXX or 233XXXXXXXXX',
  })
  phoneNumber: string;
}
