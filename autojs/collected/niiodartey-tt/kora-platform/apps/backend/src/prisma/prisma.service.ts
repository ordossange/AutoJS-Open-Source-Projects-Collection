import {
  Injectable,
  OnModuleInit,
  OnModuleDestroy,
  Logger,
} from '@nestjs/common';
import { PrismaClient } from '@prisma/client';


@Injectable()
export class PrismaService
  extends PrismaClient
  implements OnModuleInit, OnModuleDestroy
{
  private readonly logger = new Logger(PrismaService.name);

  constructor() {
    super({
      log:
        process.env.NODE_ENV === 'development'
          ? ['query', 'error', 'warn']
          : ['error'],
      errorFormat: 'pretty',
    });
  }

  async onModuleInit() {
    try {
      await this.$connect();
      this.logger.log('✅ Database connected successfully');
    } catch (error) {
      this.logger.error('❌ Database connection failed', error);
      throw error;
    }
  }

  async onModuleDestroy() {
    await this.$disconnect();
    this.logger.log('Database disconnected');
  }

  async executeTransaction<T>(
    fn: (tx: any) => Promise<T>,
    maxRetries = 3,
  ): Promise<T> {
    let lastError: Error | undefined;

    for (let attempt = 1; attempt <= maxRetries; attempt++) {
      try {
        return await this.$transaction(fn);
      } catch (error) {
        lastError = error as Error;

        if (this.isRetryableError(error) && attempt < maxRetries) {
          const delay = Math.pow(2, attempt) * 100;
          await new Promise((resolve) => setTimeout(resolve, delay));
          continue;
        }

        throw error;
      }
    }

    throw lastError!;
  }

  private isRetryableError(error: any): boolean {
    const retryableCodes = ['P2034', 'P2024'];
    return retryableCodes.includes(error?.code);
  }

  async softDelete(model: string, where: any) {
    const modelDelegate = (this as any)[model];
    if (!modelDelegate || typeof modelDelegate.update !== 'function') {
      throw new Error(`Invalid model: ${model}`);
    }

    return modelDelegate.update({
      where,
      data: { deletedAt: new Date() },
    });
  }

  async cleanDatabase() {
    if (process.env.NODE_ENV === 'production') {
      throw new Error('Cannot clean database in production');
    }

    const modelNames = [
      'user',
      'account',
      'transaction',
      'ledgerEntry',
      'escrow',
      'session',
      'device',
      'refreshToken',
      'kYCDocument',
      'auditLog',
    ];

    for (const modelName of modelNames) {
      const modelDelegate = (this as any)[modelName];
      if (modelDelegate && typeof modelDelegate.deleteMany === 'function') {
        await modelDelegate.deleteMany({});
      }
    }
  }
}
