import {
  Controller,
  Post,
  Get,
  Param,
  UseGuards,
  UseInterceptors,
  UploadedFile,
  BadRequestException,
  HttpCode,
  HttpStatus,
} from '@nestjs/common';
import { FileInterceptor } from '@nestjs/platform-express';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { CurrentUser } from '../auth/decorators/current-user.decorator';
import { S3Service } from './s3.service';

@Controller('upload')
export class UploadController {
  constructor(private s3Service: S3Service) {}

  /**
   * Upload rider license photo
   * POST /upload/rider/license
   */
  @Post('rider/license')
  @UseGuards(JwtAuthGuard)
  @UseInterceptors(FileInterceptor('file'))
  @HttpCode(HttpStatus.CREATED)
  async uploadRiderLicense(
    @CurrentUser() user: { id: string; riderId?: string },
    @UploadedFile() file: Express.Multer.File,
  ) {
    if (!file) {
      throw new BadRequestException('No file uploaded');
    }

    // Validate file size (max 5MB)
    if (file.size > 5 * 1024 * 1024) {
      throw new BadRequestException('File size must be less than 5MB');
    }

    const result = await this.s3Service.uploadRiderLicense(
      file.buffer,
      file.originalname,
      file.mimetype,
      user.riderId || user.id,
    );

    return {
      success: true,
      fileKey: result.fileKey,
      fileUrl: result.fileUrl,
      message: 'License photo uploaded successfully',
    };
  }

  /**
   * Upload vehicle document (insurance, registration, roadworthy)
   * POST /upload/rider/vehicle/:docType
   */
  @Post('rider/vehicle/:docType')
  @UseGuards(JwtAuthGuard)
  @UseInterceptors(FileInterceptor('file'))
  @HttpCode(HttpStatus.CREATED)
  async uploadVehicleDocument(
    @CurrentUser() user: { id: string; riderId?: string },
    @Param('docType') docType: string,
    @UploadedFile() file: Express.Multer.File,
  ) {
    if (!file) {
      throw new BadRequestException('No file uploaded');
    }

    const allowedTypes = ['INSURANCE', 'REGISTRATION', 'ROADWORTHY'];
    const upperDocType = docType.toUpperCase();

    if (!allowedTypes.includes(upperDocType)) {
      throw new BadRequestException(
        'Invalid document type. Allowed: INSURANCE, REGISTRATION, ROADWORTHY',
      );
    }

    // Validate file size (max 5MB)
    if (file.size > 5 * 1024 * 1024) {
      throw new BadRequestException('File size must be less than 5MB');
    }

    const result = await this.s3Service.uploadVehicleDocument(
      file.buffer,
      file.originalname,
      file.mimetype,
      user.riderId || user.id,
      upperDocType,
    );

    return {
      success: true,
      fileKey: result.fileKey,
      fileUrl: result.fileUrl,
      documentType: upperDocType,
      message: `${upperDocType} uploaded successfully`,
    };
  }

  /**
   * Upload trip pickup proof photo
   * POST /upload/trip/:tripId/pickup-proof
   */
  @Post('trip/:tripId/pickup-proof')
  @UseGuards(JwtAuthGuard)
  @UseInterceptors(FileInterceptor('file'))
  @HttpCode(HttpStatus.CREATED)
  async uploadPickupProof(
    @CurrentUser() user: { id: string },
    @Param('tripId') tripId: string,
    @UploadedFile() file: Express.Multer.File,
  ) {
    if (!file) {
      throw new BadRequestException('No file uploaded');
    }

    // Validate file size (max 10MB for photos)
    if (file.size > 10 * 1024 * 1024) {
      throw new BadRequestException('File size must be less than 10MB');
    }

    const result = await this.s3Service.uploadPickupProof(
      file.buffer,
      file.originalname,
      file.mimetype,
      tripId,
    );

    return {
      success: true,
      fileKey: result.fileKey,
      tripId,
      message: 'Pickup proof uploaded successfully',
    };
  }

  /**
   * Upload trip delivery proof photo
   * POST /upload/trip/:tripId/delivery-proof
   */
  @Post('trip/:tripId/delivery-proof')
  @UseGuards(JwtAuthGuard)
  @UseInterceptors(FileInterceptor('file'))
  @HttpCode(HttpStatus.CREATED)
  async uploadDeliveryProof(
    @CurrentUser() user: { id: string },
    @Param('tripId') tripId: string,
    @UploadedFile() file: Express.Multer.File,
  ) {
    if (!file) {
      throw new BadRequestException('No file uploaded');
    }

    // Validate file size (max 10MB)
    if (file.size > 10 * 1024 * 1024) {
      throw new BadRequestException('File size must be less than 10MB');
    }

    const result = await this.s3Service.uploadDeliveryProof(
      file.buffer,
      file.originalname,
      file.mimetype,
      tripId,
    );

    return {
      success: true,
      fileKey: result.fileKey,
      tripId,
      message: 'Delivery proof uploaded successfully',
    };
  }

  /**
   * Get signed URL for private file access
   * GET /upload/signed-url/:fileKey
   */
  @Get('signed-url/*fileKey') 
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async getSignedUrl(@Param('fileKey') fileKey: string) {
    const signedUrl = await this.s3Service.getSignedUrl(fileKey);

    return {
      success: true,
      signedUrl,
      expiresIn: 3600, // 1 hour
    };
  }
}