import { Injectable, ConflictException } from '@nestjs/common';
import { PrismaService } from '../../prisma/prisma.service';

@Injectable()
export class IdempotencyService {
  constructor(private prisma: PrismaService) {}

  /**
   * Check if request is duplicate
   */
  async checkDuplicate(
    key: string,
    userId: string,
    endpoint: string,
  ): Promise<{ isDuplicate: boolean; response?: any }> {
    const existing = await this.prisma.idempotencyKey.findUnique({
      where: { key },
    });

    if (!existing) {
      return { isDuplicate: false };
    }

    // Check if key expired (24h)
    if (new Date() > existing.expiresAt) {
      await this.prisma.idempotencyKey.delete({ where: { key } });
      return { isDuplicate: false };
    }

    // Verify same user + endpoint
    if (existing.userId !== userId || existing.endpoint !== endpoint) {
      throw new ConflictException('Idempotency key mismatch');
    }

    // Return cached response
    return {
      isDuplicate: true,
      response: {
        status: existing.status,
        body: existing.responseBody,
      },
    };
  }

  /**
   * Store idempotency key
   */
  async store(
    key: string,
    userId: string,
    endpoint: string,
    method: string,
    payload: any,
    status: number,
    responseBody: any,
  ) {
    const expiresAt = new Date();
    expiresAt.setHours(expiresAt.getHours() + 24);

    await this.prisma.idempotencyKey.create({
      data: {
        key,
        userId,
        endpoint,
        method,
        payload,
        status,
        responseBody,
        expiresAt,
      },
    });
  }

  /**
   * Cleanup expired keys (run daily)
   */
  async cleanup() {
    const deleted = await this.prisma.idempotencyKey.deleteMany({
      where: { expiresAt: { lt: new Date() } },
    });

    return deleted.count;
  }
}