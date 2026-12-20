// apps/backend/src/auth/dto/login-new.dto.ts
import { IsString, Matches, IsOptional, Length } from 'class-validator';

export class LoginDto {
  @IsString()
  @Matches(/^(\+233|233|0)[2-5][0-9]{8}$/, {
    message: 'Invalid Ghana phone number format',
  })
  phone: string;

  @IsOptional()
  @IsString()
  @Length(4, 6, { message: 'PIN must be 4-6 digits' })
  @Matches(/^\d+$/, { message: 'PIN must contain only digits' })
  pin?: string;

  @IsOptional()
  @IsString()
  biometricToken?: string; // Token from device biometric verification

  @IsOptional()
  @IsString()
  @Length(6, 6, { message: 'OTP must be 6 digits' })
  @Matches(/^\d{6}$/, { message: 'OTP must contain only digits' })
  otp?: string;

  @IsString()
  deviceFingerprint: string;
}