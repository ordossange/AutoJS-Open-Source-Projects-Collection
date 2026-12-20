// apps/backend/src/auth/dto/verify-otp.dto.ts
import { IsString, Matches, Length } from 'class-validator';

export class VerifyOtpDto {
  @IsString()
  @Matches(/^(\+233|233|0)[2-5][0-9]{8}$/, {
    message: 'Invalid Ghana phone number format',
  })
  phone: string;

  @IsString()
  @Length(6, 6, { message: 'OTP must be 6 digits' })
  @Matches(/^\d{6}$/, { message: 'OTP must contain only digits' })
  code: string;
}