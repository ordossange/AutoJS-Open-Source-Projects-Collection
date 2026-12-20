// apps/backend/src/auth/dto/confirm-name.dto.ts
import { IsString, MinLength, MaxLength, IsOptional } from 'class-validator';

export class ConfirmNameDto {
  @IsString()
  @MinLength(2, { message: 'First name must be at least 2 characters' })
  @MaxLength(50, { message: 'First name too long' })
  firstName: string;

  @IsString()
  @MinLength(2, { message: 'Last name must be at least 2 characters' })
  @MaxLength(50, { message: 'Last name too long' })
  lastName: string;

  @IsOptional()
  @IsString()
  legalName?: string; // Fetched from MTN, user can confirm or edit
}