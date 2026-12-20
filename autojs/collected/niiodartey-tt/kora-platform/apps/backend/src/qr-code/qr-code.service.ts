import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import * as QRCode from 'qrcode';
import { PrismaService } from '../prisma/prisma.service';
import * as crypto from 'crypto';

export interface QRCodeData {
  type: 'PICKUP' | 'DELIVERY';
  tripId: string;
  code: string;
  expiresAt: number;
  signature: string;
}

@Injectable()
export class QrCodeService {
  private readonly logger = new Logger(QrCodeService.name);
  private readonly SECRET_KEY: string;

  constructor(private prisma: PrismaService) {
    this.SECRET_KEY = process.env.QR_SECRET_KEY || 'change-this-in-production';
  }

  /**
   * Generate QR code for pickup
   */
  async generatePickupQR(tripId: string): Promise<string> {
    const trip = await this.prisma.trip.findUnique({
      where: { id: tripId },
    });

    if (!trip) {
      throw new BadRequestException('Trip not found');
    }

    const expiresAt = Date.now() + 60 * 60 * 1000; // 1 hour

    const qrData: QRCodeData = {
      type: 'PICKUP',
      tripId,
      code: trip.pickupCode,
      expiresAt,
      signature: this.generateSignature(tripId, trip.pickupCode, expiresAt),
    };

    return this.generateQRCode(qrData);
  }

  /**
   * Generate QR code for delivery
   */
  async generateDeliveryQR(tripId: string): Promise<string> {
    const trip = await this.prisma.trip.findUnique({
      where: { id: tripId },
    });

    if (!trip) {
      throw new BadRequestException('Trip not found');
    }

    const expiresAt = Date.now() + 60 * 60 * 1000; // 1 hour

    const qrData: QRCodeData = {
      type: 'DELIVERY',
      tripId,
      code: trip.deliveryCode,
      expiresAt,
      signature: this.generateSignature(tripId, trip.deliveryCode, expiresAt),
    };

    return this.generateQRCode(qrData);
  }

  /**
   * Generate buyer confirmation QR code
   */
  async generateBuyerConfirmationQR(tripId: string): Promise<string> {
    const trip = await this.prisma.trip.findUnique({
      where: { id: tripId },
    });

    if (!trip) {
      throw new BadRequestException('Trip not found');
    }

    const expiresAt = Date.now() + 24 * 60 * 60 * 1000; // 24 hours

    const qrData: QRCodeData = {
      type: 'DELIVERY',
      tripId,
      code: trip.buyerConfirmCode,
      expiresAt,
      signature: this.generateSignature(tripId, trip.buyerConfirmCode, expiresAt),
    };

    return this.generateQRCode(qrData);
  }

  /**
   * Verify QR code data
   */
  async verifyQRCode(qrDataStr: string): Promise<QRCodeData> {
    try {
      const qrData: QRCodeData = JSON.parse(qrDataStr);

      // Check expiration
      if (Date.now() > qrData.expiresAt) {
        throw new BadRequestException('QR code has expired');
      }

      // Verify signature
      const expectedSignature = this.generateSignature(
        qrData.tripId,
        qrData.code,
        qrData.expiresAt,
      );

      if (qrData.signature !== expectedSignature) {
        throw new BadRequestException('Invalid QR code signature');
      }

      return qrData;
    } catch (error) {
      this.logger.error(`QR verification failed: ${error.message}`);
      throw new BadRequestException('Invalid QR code');
    }
  }

  /**
   * Verify pickup with QR code
   */
  async verifyPickupQR(qrDataStr: string, riderId: string): Promise<boolean> {
    const qrData = await this.verifyQRCode(qrDataStr);

    if (qrData.type !== 'PICKUP') {
      throw new BadRequestException('Invalid QR code type for pickup');
    }

    const trip = await this.prisma.trip.findUnique({
      where: { id: qrData.tripId },
    });

    if (!trip || trip.riderId !== riderId) {
      throw new BadRequestException('Invalid trip or rider');
    }

    if (trip.pickupCode !== qrData.code) {
      throw new BadRequestException('Invalid pickup code');
    }

    return true;
  }

  /**
   * Verify delivery with QR code
   */
  async verifyDeliveryQR(qrDataStr: string, riderId: string): Promise<boolean> {
    const qrData = await this.verifyQRCode(qrDataStr);

    if (qrData.type !== 'DELIVERY') {
      throw new BadRequestException('Invalid QR code type for delivery');
    }

    const trip = await this.prisma.trip.findUnique({
      where: { id: qrData.tripId },
    });

    if (!trip || trip.riderId !== riderId) {
      throw new BadRequestException('Invalid trip or rider');
    }

    if (trip.deliveryCode !== qrData.code) {
      throw new BadRequestException('Invalid delivery code');
    }

    return true;
  }

  /**
   * Generate verification code (6 digits)
   */
  generateVerificationCode(): string {
    return Math.floor(100000 + Math.random() * 900000).toString();
  }

  /**
   * Generate QR code image (Base64)
   */
  private async generateQRCode(data: QRCodeData): Promise<string> {
    try {
      const dataString = JSON.stringify(data);
      
      // Generate QR code as data URL
      const qrCode = await QRCode.toDataURL(dataString, {
        errorCorrectionLevel: 'H',
        type: 'image/png',
        width: 300,
        margin: 2,
      });

      return qrCode; // Returns base64 data URL
    } catch (error) {
      this.logger.error(`QR generation failed: ${error.message}`);
      throw new BadRequestException('Failed to generate QR code');
    }
  }

  /**
   * Generate signature for QR code
   */
  private generateSignature(
    tripId: string,
    code: string,
    expiresAt: number,
  ): string {
    const data = `${tripId}:${code}:${expiresAt}`;
    return crypto
      .createHmac('sha256', this.SECRET_KEY)
      .update(data)
      .digest('hex');
  }
}