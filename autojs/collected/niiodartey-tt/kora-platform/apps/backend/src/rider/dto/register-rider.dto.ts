import {
  IsString,
  IsEnum,
  IsNotEmpty,
  IsPhoneNumber,
  IsOptional,
  MinLength,
  MaxLength,
  Matches,
} from 'class-validator';

export enum VehicleType {
  MOTORCYCLE = 'MOTORCYCLE',
  BICYCLE = 'BICYCLE',
  CAR = 'CAR',
  VAN = 'VAN',
}

export class RegisterRiderDto {
  @IsString()
  @IsNotEmpty()
  @MinLength(2)
  @MaxLength(50)
  firstName: string;

  @IsString()
  @IsNotEmpty()
  @MinLength(2)
  @MaxLength(50)
  lastName: string;

  @IsPhoneNumber('GH')
  @IsNotEmpty()
  phone: string;

  @IsString()
  @IsNotEmpty()
  @Matches(/^GH-\d{4}[A-Z]?$/, {
    message: 'License plate must be in format GH-1234 or GH-1234A',
  })
  licensePlate: string;

  @IsEnum(VehicleType)
  @IsNotEmpty()
  vehicleType: VehicleType;

  @IsString()
  @IsNotEmpty()
  @MinLength(8)
  @MaxLength(20)
  licenseNumber: string;

  @IsString()
  @IsOptional()
  vehicleMake?: string;

  @IsString()
  @IsOptional()
  vehicleModel?: string;

  @IsString()
  @IsOptional()
  vehicleColor?: string;

  @IsString()
  @IsOptional()
  vehicleYear?: string;

  @IsString()
  @IsNotEmpty()
  emergencyContactName: string;

  @IsPhoneNumber('GH')
  @IsNotEmpty()
  emergencyContactPhone: string;

  @IsString()
  @IsNotEmpty()
  address: string;

  @IsString()
  @IsNotEmpty()
  city: string;

  @IsString()
  @IsOptional()
  region?: string;
}

export class UploadLicenseDto {
  @IsString()
  @IsNotEmpty()
  riderId: string;

  @IsString()
  @IsNotEmpty()
  fileKey: string; // S3 key after upload

  @IsString()
  @IsNotEmpty()
  fileName: string;

  @IsString()
  @IsNotEmpty()
  licenseNumber: string;
}

export class UploadVehicleDocDto {
  @IsString()
  @IsNotEmpty()
  riderId: string;

  @IsString()
  @IsNotEmpty()
  documentType: 'INSURANCE' | 'REGISTRATION' | 'ROADWORTHY';

  @IsString()
  @IsNotEmpty()
  fileKey: string;

  @IsString()
  @IsNotEmpty()
  fileName: string;
}

export class UpdateRiderProfileDto {
  @IsString()
  @IsOptional()
  vehicleMake?: string;

  @IsString()
  @IsOptional()
  vehicleModel?: string;

  @IsString()
  @IsOptional()
  vehicleColor?: string;

  @IsString()
  @IsOptional()
  address?: string;

  @IsString()
  @IsOptional()
  city?: string;

  @IsPhoneNumber('GH')
  @IsOptional()
  emergencyContactPhone?: string;
}

export class ApproveRiderDto {
  @IsString()
  @IsNotEmpty()
  riderId: string;

  @IsString()
  @IsOptional()
  notes?: string;
}

export class RejectRiderDto {
  @IsString()
  @IsNotEmpty()
  riderId: string;

  @IsString()
  @IsNotEmpty()
  reason: string;
}

export class SuspendRiderDto {
  @IsString()
  @IsNotEmpty()
  riderId: string;

  @IsString()
  @IsNotEmpty()
  reason: string;

  @IsOptional()
  suspendUntil?: Date;
}