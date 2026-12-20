// apps/backend/src/auth/dto/enable-biometric.dto.ts
import { IsString, IsBoolean } from 'class-validator';

export class EnableBiometricDto {
  @IsBoolean()
  enabled: boolean;

  @IsString()
  deviceFingerprint: string;

  @IsString()
  biometricPublicKey?: string; // Optional: store device public key for verification
}