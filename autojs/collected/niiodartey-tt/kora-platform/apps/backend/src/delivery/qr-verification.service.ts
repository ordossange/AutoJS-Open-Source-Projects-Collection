import { Injectable, Logger } from '@nestjs/common';
import * as crypto from 'crypto';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';

@Injectable()
export class QRVerificationService {
  private readonly logger = new Logger(QRVerificationService.name);
  private readonly QR_TTL = 600; // 10 minutes

  constructor(@InjectRedis() private redis: Redis) {}

  /**
   * Generate QR code for pickup/delivery verification
   */
  async generateQRCode(
    escrowId: string,
    type: 'pickup' | 'delivery',
  ): Promise<string> {
    // Generate random code
    const code = crypto.randomBytes(16).toString('hex');
    const qrCode = `KORA-${type.toUpperCase()}-${code}`;

    // Store in Redis with TTL
    const cacheKey = `qr:${type}:${escrowId}`;
    await this.redis.setex(cacheKey, this.QR_TTL, qrCode);

    this.logger.debug(`Generated ${type} QR code for escrow ${escrowId}`);
    return qrCode;
  }

  /**
   * Verify QR code
   */
  async verifyQRCode(
    escrowId: string,
    qrCode: string,
    type: 'pickup' | 'delivery',
  ): Promise<boolean> {
    const cacheKey = `qr:${type}:${escrowId}`;
    const stored = await this.redis.get(cacheKey);

    if (!stored) {
      this.logger.warn(`QR code expired or not found for escrow ${escrowId}`);
      return false;
    }

    const isValid = stored === qrCode;

    if (isValid) {
      // Delete after successful verification (one-time use)
      await this.redis.del(cacheKey);
      this.logger.log(`${type} QR code verified for escrow ${escrowId}`);
    }

    return isValid;
  }
}
