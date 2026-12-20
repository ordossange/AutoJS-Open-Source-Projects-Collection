// apps/backend/src/common/guards/throttle.guard.ts
import { Injectable, ExecutionContext, Logger } from '@nestjs/common';
import { ThrottlerGuard, ThrottlerRequest } from '@nestjs/throttler';
import * as crypto from 'crypto';

@Injectable()
export class CustomThrottlerGuard extends ThrottlerGuard {
  private readonly logger = new Logger(CustomThrottlerGuard.name);

  /**
   * Generate unique tracker key for rate limiting
   *
   * Uses separate namespaces for:
   * - Authenticated users (tracked by user ID)
   * - Anonymous users (tracked by IP + user agent hash)
   *
   * This prevents:
   * - IP-based limits affecting legitimate users sharing IPs
   * - User-based limits being bypassed via IP rotation
   */
  protected async getTracker(req: Record<string, any>): Promise<string> {
    // Authenticated users: Track by user ID
    if (req.user?.id) {
      return `user:${req.user.id}`;
    }

    // Anonymous users: Track by IP + User Agent hash
    const ip = req.ip || req.connection?.remoteAddress || 'unknown';
    const userAgent = req.get('user-agent') || 'unknown';

    // Hash user agent to keep key short but unique per client
    // Prevents abuse from different bots/tools on same IP
    const uaHash = crypto
      .createHash('md5')
      .update(userAgent)
      .digest('hex')
      .substring(0, 8);

    return `ip:${ip}:${uaHash}`;
  }

  /**
   * Adjust rate limits based on user risk profile
   *
   * Limit multipliers:
   * - Anonymous: 0.5x (stricter)
   * - KYC Approved: 2x (more lenient)
   * - High Risk: 0.5x (stricter)
   * - Critical Risk: 0.25x (very strict)
   */
  protected async handleRequest(
    requestProps: ThrottlerRequest,
  ): Promise<boolean> {
    const { context, limit, ttl, throttler } = requestProps;
    const request = context.switchToHttp().getRequest();

    let adjustedLimit = limit;

    // Authenticated users: Risk-based adjustment
    if (request.user?.id) {
      const { kycStatus, riskLevel } = request.user;

      // KYC-approved users get higher limits
      if (kycStatus === 'APPROVED') {
        adjustedLimit = Math.floor(limit * 2);
        this.logger.debug(
          `User ${request.user.id} (KYC approved): ${adjustedLimit} req/min`,
        );
      }

      // High-risk users get reduced limits
      if (riskLevel === 'HIGH') {
        adjustedLimit = Math.floor(limit * 0.5);
        this.logger.warn(
          `User ${request.user.id} (HIGH risk): ${adjustedLimit} req/min`,
        );
      } else if (riskLevel === 'CRITICAL') {
        adjustedLimit = Math.floor(limit * 0.25);
        this.logger.error(
          `User ${request.user.id} (CRITICAL risk): ${adjustedLimit} req/min`,
        );
      }
    } else {
      // Anonymous users: Reduced limits (prevent abuse)
      adjustedLimit = Math.floor(limit * 0.5);
      this.logger.debug(`Anonymous request: ${adjustedLimit} req/min`);
    }

    // Special case: Auth endpoints get even stricter limits
    if (this.isAuthEndpoint(request.path)) {
      adjustedLimit = Math.floor(adjustedLimit * 0.5);
      this.logger.debug(
        `Auth endpoint ${request.path}: ${adjustedLimit} req/min`,
      );
    }

    // Call parent with adjusted limit
    return super.handleRequest({
      ...requestProps,
      limit: adjustedLimit,
    });
  }

  /**
   * Custom error response with retry information
   */
  protected async throwThrottlingException(
    context: ExecutionContext,
    throttlerLimitDetail: any,
  ): Promise<void> {
    const request = context.switchToHttp().getRequest();
    const response = context.switchToHttp().getResponse();

    const retryAfter = Math.ceil((throttlerLimitDetail?.ttl || 60000) / 1000);

    // Log throttling event for monitoring
    this.logger.warn(
      `Rate limit exceeded: ${request.method} ${request.path} ` +
        `(${request.user?.id || request.ip})`,
    );

    // Return structured error response
    response.status(429).json({
      statusCode: 429,
      message: 'Too many requests',
      error: 'ThrottlerException',
      retryAfter, // Seconds until limit resets
      authenticated: !!request.user?.id,
      // Help message based on user type
      details: request.user?.id
        ? 'You have exceeded your rate limit. Please wait before trying again.'
        : 'Anonymous users have lower rate limits. Consider creating an account for higher limits.',
    });
  }

  /**
   * Check if path is an authentication endpoint (stricter limits)
   */
  private isAuthEndpoint(path: string): boolean {
    const authPaths = [
      '/auth/login',
      '/auth/signup',
      '/auth/refresh',
      '/auth/forgot-password',
      '/auth/reset-password',
      '/auth/verify-email',
      '/auth/verify-phone',
    ];

    return authPaths.some((authPath) => path.includes(authPath));
  }

  /**
   * Override to add custom logging and monitoring
   */
  protected async getTrackersFromRequest(
    context: ExecutionContext,
  ): Promise<Array<string>> {
    const request = context.switchToHttp().getRequest();

    // Get base tracker
    const tracker = await this.getTracker(request);

    // Add endpoint-specific tracking (optional)
    // This allows per-endpoint rate limits in addition to global
    const endpoint = `${request.method}:${request.path}`;

    return [
      tracker, // Global limit per user/IP
      `${tracker}:${endpoint}`, // Per-endpoint limit
    ];
  }
}

/**
 * Custom decorator for endpoint-specific rate limits
 *
 * Usage:
 * @Throttle({ default: { limit: 5, ttl: 60000 } })
 * @Post('auth/login')
 * async login() { ... }
 */
export { Throttle } from '@nestjs/throttler';

/**
 * Skip rate limiting for specific endpoints (use sparingly)
 *
 * Usage:
 * @SkipThrottle()
 * @Get('health')
 * async health() { ... }
 */
export { SkipThrottle } from '@nestjs/throttler';
