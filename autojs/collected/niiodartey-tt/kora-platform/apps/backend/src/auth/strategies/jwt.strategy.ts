// apps/backend/src/auth/strategies/jwt.strategy.ts
// FIXED: Added Redis caching to prevent DB hammering
// FIXED: Corrected JWT_SECRET configuration key to match auth service

import { Injectable, UnauthorizedException } from '@nestjs/common';
import { PassportStrategy } from '@nestjs/passport';
import { ExtractJwt, Strategy } from 'passport-jwt';
import { ConfigService } from '@nestjs/config';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import { PrismaService } from '../../prisma/prisma.service';
import { ErrorCodes } from '../../common/constants/error-codes';

@Injectable()
export class JwtStrategy extends PassportStrategy(Strategy, 'jwt') {
  constructor(
    private prisma: PrismaService,
    @InjectRedis() private readonly redis: Redis,
    configService: ConfigService,
  ) {
    const secret = configService.get<string>('JWT_SECRET');
    if (!secret) {
      throw new Error('JWT_SECRET is not configured');
    }

    super({
      jwtFromRequest: ExtractJwt.fromAuthHeaderAsBearerToken(),
      ignoreExpiration: false,
      secretOrKey: secret,
    });
  }

  async validate(payload: any) {
    const userId = payload.sub;

    // FIX: Try to get user from Redis cache first
    const cacheKey = `user:${userId}`;
    const cached = await this.redis.get(cacheKey);

    if (cached) {
      try {
        const user = JSON.parse(cached);

        // FIX: Still check if user is active (don't cache suspended status)
        if (user.status !== 'ACTIVE') {
          await this.redis.del(cacheKey); // Invalidate cache
          throw new UnauthorizedException({
            code: ErrorCodes.USER_SUSPENDED,
            message: 'Account is not active',
          });
        }

        return user;
      } catch (error) {
        // Cache corrupted, fetch from DB
        await this.redis.del(cacheKey);
      }
    }

    // FIX: Fetch from database if not in cache
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: {
        id: true,
        email: true,
        phone: true,
        firstName: true,
        lastName: true,
        role: true,
        status: true,
        kycStatus: true,
        riskLevel: true,
      },
    });

    if (!user) {
      throw new UnauthorizedException({
        code: ErrorCodes.USER_NOT_FOUND,
        message: 'User not found',
      });
    }

    if (user.status === 'SUSPENDED' || user.status === 'BANNED') {
      throw new UnauthorizedException({
        code: ErrorCodes.USER_SUSPENDED,
        message: 'Account is not active',
      });
    }

    // FIX: Cache user for 5 minutes
    await this.redis.setex(cacheKey, 300, JSON.stringify(user));

    return user;
  }
}

// FIX: Create helper service to invalidate user cache when user data changes
@Injectable()
export class UserCacheService {
  constructor(@InjectRedis() private readonly redis: Redis) {}

  async invalidateUser(userId: string): Promise<void> {
    await this.redis.del(`user:${userId}`);
  }

  async invalidateMultipleUsers(userIds: string[]): Promise<void> {
    if (userIds.length === 0) return;

    const keys = userIds.map((id) => `user:${id}`);
    await this.redis.del(...keys);
  }
}
