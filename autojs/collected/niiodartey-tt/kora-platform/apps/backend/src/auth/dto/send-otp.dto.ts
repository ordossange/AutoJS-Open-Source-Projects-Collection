// apps/backend/src/auth/dto/send-otp.dto.ts
import { IsString, Matches } from 'class-validator';

export class SendOtpDto {
  @IsString()
  @Matches(/^(\+233|233|0)[2-5][0-9]{8}$/, {
    message: 'Invalid Ghana phone number format',
  })
  phone: string;
}