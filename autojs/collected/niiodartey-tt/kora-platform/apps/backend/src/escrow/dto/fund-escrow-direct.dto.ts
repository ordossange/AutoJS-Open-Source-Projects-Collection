import { IsString, IsIn } from 'class-validator';

export class FundEscrowDirectDto {
  @IsString()
  escrowId: string;

  @IsIn(['MTN_MOMO', 'VODAFONE_CASH', 'AIRTEL_MONEY'])
  provider: string;

  @IsString()
  phoneNumber: string;
}
