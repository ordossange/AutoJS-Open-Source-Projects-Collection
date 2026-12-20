import { IsString, IsEnum, IsNumber, IsOptional } from 'class-validator';

export class WithdrawalWebhookDto {
  @IsString()
  referenceId: string;

  @IsEnum(['SUCCESSFUL', 'FAILED', 'PENDING'])
  status: string;

  @IsNumber()
  @IsOptional()
  amount?: number;

  @IsString()
  @IsOptional()
  currency?: string;

  @IsString()
  @IsOptional()
  financialTransactionId?: string;

  @IsString()
  @IsOptional()
  reason?: string;

  @IsString()
  event: string;
}
