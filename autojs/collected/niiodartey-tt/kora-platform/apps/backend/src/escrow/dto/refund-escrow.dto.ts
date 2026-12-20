import { IsString, IsNotEmpty, MaxLength } from 'class-validator';

export class RefundEscrowDto {
  @IsString()
  @IsNotEmpty()
  escrowId: string;

  @IsString()
  @IsNotEmpty()
  @MaxLength(500)
  reason: string;
}
