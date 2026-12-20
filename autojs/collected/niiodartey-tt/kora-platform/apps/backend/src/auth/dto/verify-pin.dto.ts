import { IsString, Matches, Length } from 'class-validator';

export class VerifyPinDto {
  @IsString()
  @Length(4, 6, { message: 'PIN must be 4-6 digits' })
  @Matches(/^\d+$/, { message: 'PIN must contain only digits' })
  pin: string;
}
