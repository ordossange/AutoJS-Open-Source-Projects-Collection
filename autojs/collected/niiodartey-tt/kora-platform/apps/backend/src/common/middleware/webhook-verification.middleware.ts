// apps/backend/src/common/middleware/webhook-verification.middleware.ts
// TEMPORARY: Verification disabled for testing

import { Injectable, NestMiddleware, Logger } from '@nestjs/common';
import { Request, Response, NextFunction } from 'express';
import { ConfigService } from '@nestjs/config';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';

@Injectable()
export class WebhookVerificationMiddleware implements NestMiddleware {
  private readonly logger = new Logger(WebhookVerificationMiddleware.name);
  private readonly webhookSecret: string;

  constructor(
    private configService: ConfigService,
    @InjectRedis() private redis: Redis,
  ) {
    this.webhookSecret =
      this.configService.get<string>('app.webhooks.secret') || '';
  }

  async use(req: Request, res: Response, next: NextFunction) {
    // TEMP: Bypass verification for testing
    this.logger.warn('⚠️  Webhook verification DISABLED for testing');
    return next();
  }
}
