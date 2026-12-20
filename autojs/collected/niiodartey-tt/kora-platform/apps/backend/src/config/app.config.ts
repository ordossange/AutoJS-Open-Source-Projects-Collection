// apps/backend/src/config/app.config.ts
import { registerAs } from '@nestjs/config';

/**
 * Safely parse integer with fallback
 */
function parseIntSafe(value: string | undefined, defaultValue: number): number {
  if (!value) return defaultValue;
  const parsed = parseInt(value, 10);
  return isNaN(parsed) ? defaultValue : parsed;
}

/**
 * Convert time strings to seconds (NestJS JWT expects numbers)
 *
 * Supported formats:
 * - "15m" → 900 seconds
 * - "7d" → 604800 seconds
 * - "1h" → 3600 seconds
 * - "300" → 300 seconds (already numeric)
 *
 * @param value Time string from .env
 * @param defaultSeconds Fallback value if parsing fails
 * @returns Time in seconds
 */
function parseTimeToSeconds(
  value: string | undefined,
  defaultSeconds: number,
): number {
  if (!value) return defaultSeconds;

  // Already a number (seconds)
  if (/^\d+$/.test(value)) {
    return parseInt(value, 10);
  }

  // Parse time strings: 15m, 7d, 1h, 30s
  const match = value.match(/^(\d+)([smhd])$/);
  if (!match) {
    console.warn(
      `⚠️  Invalid time format "${value}", using default ${defaultSeconds}s`,
    );
    return defaultSeconds;
  }

  const [, amount, unit] = match;
  const num = parseInt(amount, 10);

  switch (unit) {
    case 's':
      return num; // seconds
    case 'm':
      return num * 60; // minutes
    case 'h':
      return num * 3600; // hours
    case 'd':
      return num * 86400; // days
    default:
      console.warn(
        `⚠️  Unknown time unit "${unit}", using default ${defaultSeconds}s`,
      );
      return defaultSeconds;
  }
}

/**
 * Parse boolean environment variables
 */
function parseBoolean(
  value: string | undefined,
  defaultValue: boolean,
): boolean {
  if (!value) return defaultValue;
  return value.toLowerCase() === 'true' || value === '1';
}

/**
 * Application configuration
 *
 * All values loaded from environment variables with safe defaults
 */
export default registerAs('app', () => {
  const config = {
    // Environment
    nodeEnv: process.env.NODE_ENV || 'development',
    port: parseIntSafe(process.env.PORT, 3000),
    frontendUrl: process.env.FRONTEND_URL || 'http://localhost:19006',

    // Database
    database: {
      url: process.env.DATABASE_URL || '',
    },

    // JWT Configuration (FIXED: Times in seconds)
    jwt: {
      secret: process.env.JWT_SECRET || '',
      refreshSecret: process.env.JWT_REFRESH_SECRET || '',
      // Convert time strings to seconds
      expiresIn: parseTimeToSeconds(process.env.JWT_EXPIRES_IN, 900), // Default: 15 min
      refreshExpiresIn: parseTimeToSeconds(
        process.env.JWT_REFRESH_EXPIRES_IN,
        604800,
      ), // Default: 7 days
    },

    // Encryption
    encryption: {
      key: process.env.ENCRYPTION_KEY || '',
    },

    // Device Fingerprinting (ADDED)
    fingerprint: {
      salt: process.env.FINGERPRINT_SALT || '',
    },

    // Redis
    redis: {
      host: process.env.REDIS_HOST || 'localhost',
      port: parseIntSafe(process.env.REDIS_PORT, 6379),
      password: process.env.REDIS_PASSWORD,
      tls: parseBoolean(process.env.REDIS_TLS, false),
    },

    // AWS
    aws: {
      region: process.env.AWS_REGION || 'us-east-1',
      accessKeyId: process.env.AWS_ACCESS_KEY_ID,
      secretAccessKey: process.env.AWS_SECRET_ACCESS_KEY,
      s3Bucket: process.env.AWS_S3_BUCKET || '',
    },

    // Mobile Money Integration
    momo: {
      mtn: {
        apiUrl:
          process.env.MOMO_MTN_API_URL ||
          'https://sandbox.momodeveloper.mtn.com',
        // Collections API (for deposits/payments)
        collection: {
          primaryKey: process.env.MOMO_MTN_COLLECTION_PRIMARY_KEY,
          secondaryKey: process.env.MOMO_MTN_COLLECTION_SECONDARY_KEY,
          apiUser: process.env.MOMO_MTN_COLLECTION_API_USER,
          apiKey: process.env.MOMO_MTN_COLLECTION_API_KEY,
          callbackUrl: process.env.MOMO_MTN_COLLECTION_CALLBACK_URL,
        },
        // Disbursements API (for withdrawals/payouts)
        disbursement: {
          primaryKey: process.env.MOMO_MTN_DISBURSEMENT_PRIMARY_KEY,
          secondaryKey: process.env.MOMO_MTN_DISBURSEMENT_SECONDARY_KEY,
          apiUser: process.env.MOMO_MTN_DISBURSEMENT_API_USER,
          apiKey: process.env.MOMO_MTN_DISBURSEMENT_API_KEY,
          callbackUrl: process.env.MOMO_MTN_DISBURSEMENT_CALLBACK_URL,
        },
      },
      vodafone: {
        apiUrl: process.env.VODAFONE_API_URL,
        merchantId: process.env.VODAFONE_MERCHANT_ID,
        apiKey: process.env.VODAFONE_API_KEY,
        callbackUrl: process.env.VODAFONE_CALLBACK_URL,
      },
    },

    // Security Settings
    security: {
      maxLoginAttempts: parseIntSafe(process.env.MAX_LOGIN_ATTEMPTS, 5),
      lockoutDurationMinutes: parseIntSafe(
        process.env.LOCKOUT_DURATION_MINUTES,
        30,
      ),
      requireEmailVerification: parseBoolean(
        process.env.REQUIRE_EMAIL_VERIFICATION,
        true,
      ),
      requirePhoneVerification: parseBoolean(
        process.env.REQUIRE_PHONE_VERIFICATION,
        true,
      ),
      passwordMinLength: parseIntSafe(process.env.PASSWORD_MIN_LENGTH, 8),
    },

    // Rate Limiting (FIXED: Support for risk-based throttling)
    throttle: {
      ttl: parseIntSafe(process.env.THROTTLE_TTL, 60000), // 1 minute
      limit: parseIntSafe(process.env.THROTTLE_LIMIT, 100), // 100 req/min
      // Multipliers for different user types (used in CustomThrottlerGuard)
      anonymousMultiplier: 0.5, // Anonymous users get 50% of limit
      kycApprovedMultiplier: 2.0, // KYC users get 200% of limit
      highRiskMultiplier: 0.5, // High risk users get 50% of limit
      criticalRiskMultiplier: 0.25, // Critical risk users get 25% of limit
    },

    // SMS Provider
    sms: {
      provider: process.env.SMS_PROVIDER || 'africas_talking',
      africastalking: {
        apiKey: process.env.AFRICAS_TALKING_API_KEY,
        username: process.env.AFRICAS_TALKING_USERNAME,
      },
      twilio: {
        accountSid: process.env.TWILIO_ACCOUNT_SID,
        authToken: process.env.TWILIO_AUTH_TOKEN,
        phoneNumber: process.env.TWILIO_PHONE_NUMBER,
      },
    },

    // Email Provider
    email: {
      provider: process.env.EMAIL_PROVIDER || 'sendgrid',
      sendgrid: {
        apiKey: process.env.SENDGRID_API_KEY,
      },
      from: process.env.EMAIL_FROM || 'noreply@kora.com',
      fromName: process.env.EMAIL_FROM_NAME || 'Kora Escrow',
    },

    // Push Notifications
    fcm: {
      serverKey: process.env.FCM_SERVER_KEY,
      projectId: process.env.FCM_PROJECT_ID,
    },

    // Webhooks
    webhooks: {
      secret: process.env.WEBHOOK_SECRET || '',
    },

    // Error Tracking
    sentry: {
      dsn: process.env.SENTRY_DSN,
      environment: process.env.SENTRY_ENVIRONMENT || 'development',
    },

    // KYC Provider
    kyc: {
      provider: process.env.KYC_PROVIDER || '',
      apiKey: process.env.KYC_API_KEY,
      apiSecret: process.env.KYC_API_SECRET,
    },

    // Compliance
    compliance: {
      dataRetentionYears: parseIntSafe(process.env.DATA_RETENTION_YEARS, 7),
      autoEscrowReleaseDays: parseIntSafe(
        process.env.AUTO_ESCROW_RELEASE_DAYS,
        7,
      ),
    },

    // Session Management
    session: {
      maxAge: parseIntSafe(process.env.SESSION_MAX_AGE, 2592000000), // 30 days
      maxSessionsPerUser: parseIntSafe(process.env.MAX_SESSIONS_PER_USER, 5),
    },

    // Feature Flags
    features: {
      enable2FA: parseBoolean(process.env.ENABLE_2FA, false),
      enableBiometricAuth: parseBoolean(
        process.env.ENABLE_BIOMETRIC_AUTH,
        false,
      ),
      enableCardPayments: parseBoolean(process.env.ENABLE_CARD_PAYMENTS, false),
      enableBankTransfers: parseBoolean(
        process.env.ENABLE_BANK_TRANSFERS,
        false,
      ),
    },

    // Logging
    logging: {
      level: process.env.LOG_LEVEL || 'info',
      enableRequestLogging: parseBoolean(
        process.env.ENABLE_REQUEST_LOGGING,
        true,
      ),
      enableAuditLogging: parseBoolean(process.env.ENABLE_AUDIT_LOGGING, true),
    },
  };

  // Validation warnings (only in development)
  if (config.nodeEnv === 'development') {
    if (!config.jwt.secret || config.jwt.secret.length < 32) {
      console.warn('⚠️  JWT_SECRET is weak or missing');
    }
    if (!config.jwt.refreshSecret || config.jwt.refreshSecret.length < 32) {
      console.warn('⚠️  JWT_REFRESH_SECRET is weak or missing');
    }
    if (!config.encryption.key || config.encryption.key.length < 64) {
      console.warn('⚠️  ENCRYPTION_KEY is weak or missing (need 64 hex chars)');
    }
    if (!config.fingerprint.salt || config.fingerprint.salt.length < 64) {
      console.warn(
        '⚠️  FINGERPRINT_SALT is weak or missing (need 64 hex chars)',
      );
    }
  }

  return config;
});
