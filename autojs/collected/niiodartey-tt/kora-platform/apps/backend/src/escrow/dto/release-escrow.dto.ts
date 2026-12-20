import { IsString, IsNotEmpty, Length } from 'class-validator';

export class ReleaseEscrowDto {
  @IsString()
  @IsNotEmpty()
  escrowId: string;

  @IsString()
  @IsNotEmpty()
  @Length(4, 6, { message: 'PIN must be 4-6 digits' })
  pin: string;
}
