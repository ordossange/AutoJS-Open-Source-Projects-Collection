import { Injectable, Logger } from '@nestjs/common';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import * as crypto from 'crypto';

/**
 * Key exchange service for establishing secure chat sessions
 * Simplified version for server-side encryption
 */
@Injectable()
export class KeyExchangeService {
  private readonly logger = new Logger(KeyExchangeService.name);
  private readonly SESSION_KEY_TTL = 3600; // 1 hour

  constructor(@InjectRedis() private redis: Redis) {}

  /**
   * Generate a temporary session key for initial handshake
   * Used when clients first connect to a chat
   */
  async generateSessionKey(chatId: string, userId: string): Promise<string> {
    const sessionKey = crypto.randomBytes(32).toString('base64');
    const cacheKey = `chat:session:${chatId}:${userId}`;

    await this.redis.setex(cacheKey, this.SESSION_KEY_TTL, sessionKey);

    this.logger.debug(
      `Generated session key for user ${userId} in chat ${chatId}`,
    );
    return sessionKey;
  }

  /**
   * Verify session key is valid
   */
  async verifySessionKey(
    chatId: string,
    userId: string,
    providedKey: string,
  ): Promise<boolean> {
    const cacheKey = `chat:session:${chatId}:${userId}`;
    const stored = await this.redis.get(cacheKey);

    if (!stored) {
      return false;
    }

    return crypto.timingSafeEqual(
      Buffer.from(stored),
      Buffer.from(providedKey),
    );
  }

  /**
   * Revoke session key (logout, security)
   */
  async revokeSessionKey(chatId: string, userId: string): Promise<void> {
    const cacheKey = `chat:session:${chatId}:${userId}`;
    await this.redis.del(cacheKey);

    this.logger.log(`Revoked session key for user ${userId} in chat ${chatId}`);
  }

  /**
   * Check if user has active session in chat
   */
  async hasActiveSession(chatId: string, userId: string): Promise<boolean> {
    const cacheKey = `chat:session:${chatId}:${userId}`;
    const exists = await this.redis.exists(cacheKey);
    return exists === 1;
  }
}
