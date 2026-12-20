import { IsString, IsNotEmpty, Length, Matches, IsUUID } from 'class-validator';

export class FundEscrowDto {
  @IsUUID()
  @IsNotEmpty()
  escrowId: string;

  @IsString()
  @IsNotEmpty()
  @Length(4, 6, { message: 'PIN must be 4-6 digits' })
  @Matches(/^\d+$/, { message: 'PIN must contain only digits' })
  pin: string;
}