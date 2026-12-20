import { IsNumber, IsString, IsEnum, Min, IsOptional } from 'class-validator';
import { ApiProperty } from '@nestjs/swagger';

export class InitiateWithdrawalDto {
  @ApiProperty({ example: 100, description: 'Amount to withdraw' })
  @IsNumber()
  @Min(1)
  amount: number;

  @ApiProperty({ example: 'GHS', description: 'Currency code' })
  @IsString()
  @IsOptional()
  currency?: string = 'GHS';

  @ApiProperty({
    example: 'MTN_MOMO',
    enum: ['MTN_MOMO', 'VODAFONE_CASH', 'AIRTEL_MONEY'],
  })
  @IsEnum(['MTN_MOMO', 'VODAFONE_CASH', 'AIRTEL_MONEY'])
  provider: string;

  @ApiProperty({ example: '+233241234567', description: 'Mobile money number' })
  @IsString()
  phoneNumber: string;
}

export class WithdrawalResponseDto {
  @ApiProperty()
  id: string;

  @ApiProperty()
  status: string;

  @ApiProperty()
  amount: number;

  @ApiProperty()
  currency: string;

  @ApiProperty()
  provider: string;

  @ApiProperty()
  phoneNumber: string;

  @ApiProperty()
  providerReference?: string;

  @ApiProperty()
  createdAt: Date;

  @ApiProperty()
  message: string;
}
