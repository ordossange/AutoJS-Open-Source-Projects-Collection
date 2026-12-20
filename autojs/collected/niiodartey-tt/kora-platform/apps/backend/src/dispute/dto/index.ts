import {
  IsString,
  IsArray,
  IsEnum,
  IsOptional,
  IsNumber,
  IsObject,
  ValidateNested,
  Min,
  Max,
  ArrayMinSize,
} from 'class-validator';
import { Type } from 'class-transformer';
import {
  ItemCategory,
  VerificationType,
  DisputeCategory,
  DisputeResolution,
} from '@prisma/client';

// GPS Coordinates DTO
export class GPSCoordsDto {
  @IsNumber()
  lat: number;

  @IsNumber()
  lon: number;
}

// Fingerprint data DTO
export class FingerprintDataDto {
  @IsArray()
  @ArrayMinSize(1)
  clipEmbedding: number[];

  @IsArray()
  @ArrayMinSize(1)
  colorSignature: number[];

  @IsArray()
  @ArrayMinSize(1)
  edgeMap: number[];

  @IsArray()
  @ArrayMinSize(1)
  textureSignature: number[];

  @IsArray()
  @ArrayMinSize(1)
  shapeMap: number[];

  @IsOptional()
  @IsString()
  barcodeSignature?: string;

  @IsOptional()
  @IsString()
  serialHash?: string;

  @IsOptional()
  @IsString()
  imeiHash?: string;

  @IsString()
  captureDevice: string;

  @Type(() => Date)
  captureTime: Date;

  @IsOptional()
  @ValidateNested()
  @Type(() => GPSCoordsDto)
  captureLocation?: GPSCoordsDto;

  @IsOptional()
  @IsObject()
  exifData?: Record<string, unknown>;
}

// Create seller baseline DTO
export class CreateSellerBaselineDto {
  @IsString()
  escrowId: string;

  @IsArray()
  @ArrayMinSize(1)
  photos: string[];

  @IsEnum(ItemCategory)
  category: ItemCategory;

  @IsEnum(VerificationType)
  itemType: VerificationType;

  @ValidateNested()
  @Type(() => FingerprintDataDto)
  fingerprint: FingerprintDataDto;
}

// Buyer verification DTO
export class VerifyItemDto {
  @IsString()
  escrowId: string;

  @IsArray()
  @ArrayMinSize(1)
  photos: string[];

  @ValidateNested()
  @Type(() => FingerprintDataDto)
  fingerprint: FingerprintDataDto;
}

// Photo metadata DTO
export class PhotoMetadataDto {
  @IsOptional()
  @Type(() => Date)
  timestamp?: Date;

  @IsOptional()
  @IsString()
  device?: string;

  @IsOptional()
  @ValidateNested()
  @Type(() => GPSCoordsDto)
  gps?: GPSCoordsDto;

  @IsOptional()
  @IsObject()
  exifData?: Record<string, unknown>;
}

// Seller fraud check DTO
export class CheckSellerFraudDto {
  @IsString()
  verificationId: string;

  @IsArray()
  @ArrayMinSize(1)
  photos: string[];

  @IsArray()
  @ValidateNested({ each: true })
  @Type(() => PhotoMetadataDto)
  metadata: PhotoMetadataDto[];
}

// Rider collusion check DTO
export class CheckCollusionDto {
  @IsString()
  escrowId: string;

  @IsString()
  verificationId: string;

  @IsString()
  riderId: string;

  @ValidateNested()
  @Type(() => GPSCoordsDto)
  riderGPS: GPSCoordsDto;

  @ValidateNested()
  @Type(() => GPSCoordsDto)
  buyerGPS: GPSCoordsDto;

  @Type(() => Date)
  arrivalTime: Date;

  @Type(() => Date)
  scanTime: Date;
}

// Open dispute DTO
export class OpenDisputeDto {
  @IsString()
  escrowId: string;

  @IsEnum(DisputeCategory)
  category: DisputeCategory;

  @IsString()
  reason: string;

  @IsOptional()
  @IsArray()
  evidenceKeys?: string[];
}

// Manual resolution DTO
export class ManualResolveDto {
  @IsString()
  disputeId: string;

  @IsEnum(DisputeResolution)
  decision: DisputeResolution;

  @IsString()
  note: string;

  @IsOptional()
  @IsNumber()
  @Min(0)
  buyerAmount?: number;

  @IsOptional()
  @IsNumber()
  @Min(0)
  sellerAmount?: number;
}

// Submit evidence DTO
export class SubmitEvidenceDto {
  @IsString()
  disputeId: string;

  @IsString()
  evidenceType: string;

  @IsString()
  fileKey: string;

  @IsOptional()
  @IsString()
  description?: string;
}
