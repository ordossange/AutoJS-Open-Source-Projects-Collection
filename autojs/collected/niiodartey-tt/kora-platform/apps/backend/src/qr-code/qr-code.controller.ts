import {
  Controller,
  Get,
  Post,
  Body,
  Param,
  UseGuards,
  HttpCode,
  HttpStatus,
} from '@nestjs/common';
import { QrCodeService } from './qr-code.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { CurrentUser } from '../auth/decorators/current-user.decorator';
import { IsString, IsNotEmpty } from 'class-validator';

class VerifyQRDto {
  @IsString()
  @IsNotEmpty()
  qrData: string;
}

@Controller('qr')
@UseGuards(JwtAuthGuard)
export class QrCodeController {
  constructor(private qrCodeService: QrCodeService) {}

  /**
   * Generate pickup QR code
   * GET /qr/pickup/:tripId
   */
  @Get('pickup/:tripId')
  @HttpCode(HttpStatus.OK)
  async generatePickupQR(@Param('tripId') tripId: string) {
    const qrCode = await this.qrCodeService.generatePickupQR(tripId);

    return {
      success: true,
      qrCode, // Base64 data URL
      type: 'PICKUP',
      tripId,
    };
  }

  /**
   * Generate delivery QR code
   * GET /qr/delivery/:tripId
   */
  @Get('delivery/:tripId')
  @HttpCode(HttpStatus.OK)
  async generateDeliveryQR(@Param('tripId') tripId: string) {
    const qrCode = await this.qrCodeService.generateDeliveryQR(tripId);

    return {
      success: true,
      qrCode, // Base64 data URL
      type: 'DELIVERY',
      tripId,
    };
  }

  /**
   * Generate buyer confirmation QR code
   * GET /qr/buyer-confirm/:tripId
   */
  @Get('buyer-confirm/:tripId')
  @HttpCode(HttpStatus.OK)
  async generateBuyerConfirmQR(@Param('tripId') tripId: string) {
    const qrCode = await this.qrCodeService.generateBuyerConfirmationQR(tripId);

    return {
      success: true,
      qrCode, // Base64 data URL
      type: 'BUYER_CONFIRMATION',
      tripId,
    };
  }

  /**
   * Verify pickup QR code
   * POST /qr/verify/pickup
   */
  @Post('verify/pickup')
  @HttpCode(HttpStatus.OK)
  async verifyPickupQR(
    @CurrentUser() user: { id: string; riderId?: string },
    @Body() dto: VerifyQRDto,
  ) {
    const valid = await this.qrCodeService.verifyPickupQR(
      dto.qrData,
      user.riderId || user.id,
    );

    return {
      success: true,
      valid,
      message: valid ? 'Pickup verified' : 'Invalid pickup code',
    };
  }

  /**
   * Verify delivery QR code
   * POST /qr/verify/delivery
   */
  @Post('verify/delivery')
  @HttpCode(HttpStatus.OK)
  async verifyDeliveryQR(
    @CurrentUser() user: { id: string; riderId?: string },
    @Body() dto: VerifyQRDto,
  ) {
    const valid = await this.qrCodeService.verifyDeliveryQR(
      dto.qrData,
      user.riderId || user.id,
    );

    return {
      success: true,
      valid,
      message: valid ? 'Delivery verified' : 'Invalid delivery code',
    };
  }

  /**
   * Verify any QR code (returns data)
   * POST /qr/verify
   */
  @Post('verify')
  @HttpCode(HttpStatus.OK)
  async verifyQR(@Body() dto: VerifyQRDto) {
    const qrData = await this.qrCodeService.verifyQRCode(dto.qrData);

    return {
      success: true,
      data: qrData,
      message: 'QR code verified',
    };
  }
}