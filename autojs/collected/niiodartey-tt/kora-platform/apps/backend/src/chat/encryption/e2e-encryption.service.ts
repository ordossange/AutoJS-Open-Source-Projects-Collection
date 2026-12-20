import { Injectable, Logger } from '@nestjs/common';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import * as crypto from 'crypto';

/**
 * Simple AES-256-GCM encryption for chat messages
 * Keys are stored in Redis per chat session
 */
@Injectable()
export class E2EEncryptionService {
  private readonly logger = new Logger(E2EEncryptionService.name);
  private readonly ALGORITHM = 'aes-256-gcm';
  private readonly KEY_LENGTH = 32; // 256 bits
  private readonly IV_LENGTH = 16; // 128 bits
  private readonly AUTH_TAG_LENGTH = 16;
  private readonly KEY_TTL = 86400 * 7; // 7 days

  constructor(@InjectRedis() private redis: Redis) {}

  /**
   * Get encryption key for a chat (for decryption)
   */
  private async getChatKey(chatId: string): Promise<Buffer> {
    const cacheKey = `chat:key:${chatId}`;
    const cached = await this.redis.getBuffer(cacheKey);

    if (cached && cached.length === this.KEY_LENGTH) {
      return cached;
    }

    throw new Error(`Encryption key not found for chat ${chatId}`);
  }

  /**
   * Get or create encryption key for a chat (for encryption)
   */
  private async getOrCreateChatKey(chatId: string): Promise<Buffer> {
    const cacheKey = `chat:key:${chatId}`;
    const cached = await this.redis.getBuffer(cacheKey);

    if (cached && cached.length === this.KEY_LENGTH) {
      return cached;
    }

    // Generate new key
    const key = crypto.randomBytes(this.KEY_LENGTH);
    await this.redis.setex(cacheKey, this.KEY_TTL, key);

    this.logger.debug(`Generated new encryption key for chat ${chatId}`);
    return key;
  }

  /**
   * Encrypt message content
   *
   * @param chatId Chat ID to get encryption key
   * @param plaintext Message content to encrypt
   * @returns Encrypted message in format: iv:authTag:ciphertext (base64)
   */
  async encrypt(chatId: string, plaintext: string): Promise<string> {
    try {
      const key = await this.getOrCreateChatKey(chatId);
      const iv = crypto.randomBytes(this.IV_LENGTH);

      const cipher = crypto.createCipheriv(this.ALGORITHM, key, iv);

      let ciphertext = cipher.update(plaintext, 'utf8', 'base64');
      ciphertext += cipher.final('base64');

      const authTag = cipher.getAuthTag();

      // Format: iv:authTag:ciphertext (all base64)
      const encrypted = [
        iv.toString('base64'),
        authTag.toString('base64'),
        ciphertext,
      ].join(':');

      return encrypted;
    } catch (error) {
      this.logger.error(`Encryption failed for chat ${chatId}:`, error);
      throw new Error('Failed to encrypt message');
    }
  }

  /**
   * Decrypt message content
   *
   * @param chatId Chat ID to get encryption key
   * @param encrypted Encrypted message in format: iv:authTag:ciphertext (base64)
   * @returns Decrypted plaintext
   */
  async decrypt(chatId: string, encrypted: string): Promise<string> {
    try {
      const key = await this.getChatKey(chatId);
      const parts = encrypted.split(':');

      if (parts.length !== 3) {
        throw new Error('Invalid encrypted message format');
      }

      const iv = Buffer.from(parts[0], 'base64');
      const authTag = Buffer.from(parts[1], 'base64');
      const ciphertext = parts[2];

      const decipher = crypto.createDecipheriv(this.ALGORITHM, key, iv);
      decipher.setAuthTag(authTag);

      let plaintext = decipher.update(ciphertext, 'base64', 'utf8');
      plaintext += decipher.final('utf8');

      return plaintext;
    } catch (error) {
      this.logger.error(`Decryption failed for chat ${chatId}:`, error);
      throw new Error('Failed to decrypt message');
    }
  }

  /**
   * Rotate chat encryption key (for security)
   */
  async rotateKey(chatId: string): Promise<void> {
    const cacheKey = `chat:key:${chatId}`;
    await this.redis.del(cacheKey);

    // New key will be generated on next encrypt/decrypt
    this.logger.log(`Rotated encryption key for chat ${chatId}`);
  }

  /**
   * Delete chat encryption key (when chat is deleted)
   */
  async deleteKey(chatId: string): Promise<void> {
    const cacheKey = `chat:key:${chatId}`;
    await this.redis.del(cacheKey);

    this.logger.log(`Deleted encryption key for chat ${chatId}`);
  }
}
