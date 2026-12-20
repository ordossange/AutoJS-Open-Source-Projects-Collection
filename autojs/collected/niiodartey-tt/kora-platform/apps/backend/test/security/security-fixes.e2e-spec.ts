// apps/backend/test/security/security-fixes.e2e-spec.ts
//
// E2E tests to verify all critical security fixes
// Run with: npm run test:e2e -- security-fixes.e2e-spec.ts

import { Test, TestingModule } from '@nestjs/testing';
import { INestApplication, ValidationPipe } from '@nestjs/common';
import request from 'supertest';
import { AppModule } from '../../src/app.module';
import { PrismaService } from '../../src/prisma/prisma.service';
import { EncryptionService } from '../../src/common/encryption/encryption.service';
import {
  generateDeviceFingerprint,
  verifyDeviceFingerprint,
} from '../../src/common/utils/device-fingerprint.util';

describe('Security Fixes - E2E Tests', () => {
  let app: INestApplication;
  let prisma: PrismaService;
  let encryptionService: EncryptionService;

  beforeAll(async () => {
    const moduleFixture: TestingModule = await Test.createTestingModule({
      imports: [AppModule],
    }).compile();

    app = moduleFixture.createNestApplication();
    app.useGlobalPipes(
      new ValidationPipe({
        whitelist: true,
        forbidNonWhitelisted: true,
        transform: true,
      }),
    );

    await app.init();
    prisma = app.get(PrismaService);
    encryptionService = app.get(EncryptionService);
  });

  afterAll(async () => {
    await prisma.$disconnect();
    await app.close();
  });

  describe('FIX 1: JWT Refresh Token Flow', () => {
    let accessToken: string;
    let refreshToken: string;
    let userId: string;
    const deviceFingerprint = 'test-device-123';

    beforeEach(async () => {
      // Create test user
      const signupRes = await request(app.getHttpServer())
        .post('/auth/signup')
        .send({
          email: `test-${Date.now()}@example.com`,
          phone: `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
          firstName: 'Test',
          lastName: 'User',
          password: 'SecurePass123!',
          deviceFingerprint,
        })
        .expect(201);

      accessToken = signupRes.body.accessToken;
      refreshToken = signupRes.body.refreshToken;
      userId = signupRes.body.user.id;
    });

    it('should successfully refresh tokens with valid refresh token', async () => {
      const res = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({ refreshToken, deviceFingerprint })
        .expect(200);

      expect(res.body.accessToken).toBeDefined();
      expect(res.body.refreshToken).toBeDefined();
      expect(res.body.accessToken).not.toBe(accessToken);
      expect(res.body.refreshToken).not.toBe(refreshToken);
    });

    it('should reject refresh token with wrong device fingerprint (theft detection)', async () => {
      const res = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({
          refreshToken,
          deviceFingerprint: 'different-device',
        })
        .expect(401);

      expect(res.body.message).toContain('Device mismatch');

      // Verify all tokens were revoked
      const tokens = await prisma.refreshToken.findMany({
        where: { userId, isRevoked: false },
      });
      expect(tokens).toHaveLength(0);
    });

    it('should reject reused refresh token (token rotation)', async () => {
      // Use token once
      const firstRefresh = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({ refreshToken, deviceFingerprint })
        .expect(200);

      // Try to reuse old token
      const res = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({ refreshToken, deviceFingerprint })
        .expect(401);

      expect(res.body.message).toContain('Token reuse detected');
    });

    it('should reject expired refresh token', async () => {
      // Create token with immediate expiry
      const expiredToken = await prisma.refreshToken.create({
        data: {
          userId,
          token: encryptionService.hashToken('expired-token'),
          deviceId: deviceFingerprint,
          expiresAt: new Date(Date.now() - 1000), // Already expired
        },
      });

      const res = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({
          refreshToken: 'expired-token',
          deviceFingerprint,
        })
        .expect(401);

      expect(res.body.message).toContain('expired');
    });

    it('should reject malformed JWT', async () => {
      const res = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({
          refreshToken: 'not-a-valid-jwt',
          deviceFingerprint,
        })
        .expect(401);

      expect(res.body.code).toBe('AUTH_005'); // AUTH_TOKEN_INVALID
    });
  });

  describe('FIX 2: Device Fingerprinting', () => {
    const deviceInfo = {
      userAgent:
        'Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X) AppleWebKit/605.1.15',
      acceptLanguage: 'en-US,en;q=0.9',
      acceptEncoding: 'gzip, deflate, br',
      ip: '192.168.1.100',
      screenResolution: '390x844',
      timezone: 'Africa/Accra',
    };

    it('should generate consistent fingerprint for same device', () => {
      const fingerprint1 = generateDeviceFingerprint(deviceInfo);
      const fingerprint2 = generateDeviceFingerprint(deviceInfo);

      expect(fingerprint1).toBe(fingerprint2);
      expect(fingerprint1).toHaveLength(64); // SHA-256 hex
    });

    it('should generate different fingerprint for different devices', () => {
      const fingerprint1 = generateDeviceFingerprint(deviceInfo);

      const differentDevice = {
        ...deviceInfo,
        userAgent: 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) Chrome/96.0',
      };
      const fingerprint2 = generateDeviceFingerprint(differentDevice);

      expect(fingerprint1).not.toBe(fingerprint2);
    });

    it('should verify valid fingerprint', () => {
      const fingerprint = generateDeviceFingerprint(deviceInfo);
      const isValid = verifyDeviceFingerprint(fingerprint, deviceInfo);

      expect(isValid).toBe(true);
    });

    it('should reject tampered fingerprint', () => {
      const fingerprint = generateDeviceFingerprint(deviceInfo);

      // Tamper with fingerprint (change one character)
      const tamperedFingerprint =
        fingerprint.substring(0, 10) + 'X' + fingerprint.substring(11);

      const isValid = verifyDeviceFingerprint(tamperedFingerprint, deviceInfo);
      expect(isValid).toBe(false);
    });

    it('should rotate fingerprint after 24 hours', () => {
      // Generate fingerprint today
      const today = generateDeviceFingerprint(deviceInfo);

      // Simulate tomorrow (by mocking Date.now)
      const originalDateNow = Date.now;
      Date.now = jest.fn(() => originalDateNow() + 86400000 + 1000); // +24h +1s

      const tomorrow = generateDeviceFingerprint(deviceInfo);

      // Restore Date.now
      Date.now = originalDateNow;

      expect(today).not.toBe(tomorrow);
    });
  });

  describe('FIX 3: Risk-Based Rate Limiting', () => {
    it('should allow more requests for KYC-approved users', async () => {
      // Create KYC-approved user
      const signupRes = await request(app.getHttpServer())
        .post('/auth/signup')
        .send({
          email: `kyc-${Date.now()}@example.com`,
          phone: `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
          firstName: 'KYC',
          lastName: 'User',
          password: 'SecurePass123!',
          deviceFingerprint: 'kyc-device',
        })
        .expect(201);

      // Update to KYC approved
      await prisma.user.update({
        where: { id: signupRes.body.user.id },
        data: { kycStatus: 'APPROVED' },
      });

      const { accessToken } = signupRes.body;

      // Make 150 requests (should succeed for KYC user with 200 limit)
      const requests = Array(150)
        .fill(null)
        .map(() =>
          request(app.getHttpServer())
            .get('/health')
            .set('Authorization', `Bearer ${accessToken}`),
        );

      const results = await Promise.all(requests);
      const successCount = results.filter((r) => r.status === 200).length;

      expect(successCount).toBeGreaterThan(100); // Should allow 200/min for KYC
    });

    it('should limit high-risk users more strictly', async () => {
      // Create high-risk user
      const signupRes = await request(app.getHttpServer())
        .post('/auth/signup')
        .send({
          email: `risk-${Date.now()}@example.com`,
          phone: `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
          firstName: 'Risk',
          lastName: 'User',
          password: 'SecurePass123!',
          deviceFingerprint: 'risk-device',
        })
        .expect(201);

      // Update to high risk
      await prisma.user.update({
        where: { id: signupRes.body.user.id },
        data: { riskLevel: 'HIGH' },
      });

      const { accessToken } = signupRes.body;

      // Make 100 requests (should be rate limited at ~50 for high risk)
      const requests = Array(100)
        .fill(null)
        .map(() =>
          request(app.getHttpServer())
            .get('/health')
            .set('Authorization', `Bearer ${accessToken}`),
        );

      const results = await Promise.all(requests);
      const rateLimitedCount = results.filter((r) => r.status === 429).length;

      expect(rateLimitedCount).toBeGreaterThan(0); // Should hit rate limit
    });

    it('should return proper retry-after header on rate limit', async () => {
      // Spam requests as anonymous user
      const requests = Array(200)
        .fill(null)
        .map(() => request(app.getHttpServer()).get('/health'));

      const results = await Promise.all(requests);
      const rateLimited = results.find((r) => r.status === 429);

      expect(rateLimited).toBeDefined();
      expect(rateLimited?.body.retryAfter).toBeDefined();
      expect(rateLimited?.body.retryAfter).toBeGreaterThan(0);
    });
  });

  describe('FIX 4: JWT Config Time Parsing', () => {
    it('should issue access token with correct expiry (15 minutes)', async () => {
      const signupRes = await request(app.getHttpServer())
        .post('/auth/signup')
        .send({
          email: `time-${Date.now()}@example.com`,
          phone: `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
          firstName: 'Time',
          lastName: 'User',
          password: 'SecurePass123!',
          deviceFingerprint: 'time-device',
        })
        .expect(201);

      expect(signupRes.body.expiresIn).toBe(900); // 15 minutes in seconds
    });

    it('should issue refresh token with 7 day expiry', async () => {
      const signupRes = await request(app.getHttpServer())
        .post('/auth/signup')
        .send({
          email: `refresh-time-${Date.now()}@example.com`,
          phone: `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
          firstName: 'Refresh',
          lastName: 'User',
          password: 'SecurePass123!',
          deviceFingerprint: 'refresh-device',
        })
        .expect(201);

      const { refreshToken } = signupRes.body;

      // Check token in database has correct expiry
      const hashedToken = encryptionService.hashToken(refreshToken);
      const storedToken = await prisma.refreshToken.findUnique({
        where: { token: hashedToken },
      });

      expect(storedToken).toBeDefined();

      const expiryDiff = storedToken!.expiresAt.getTime() - Date.now();
      const daysUntilExpiry = expiryDiff / (1000 * 60 * 60 * 24);

      expect(daysUntilExpiry).toBeGreaterThan(6.9); // ~7 days
      expect(daysUntilExpiry).toBeLessThan(7.1);
    });
  });

  describe('Integration: Full Auth Flow with All Fixes', () => {
    const deviceInfo = {
      userAgent: 'Kora-Mobile-App/1.0.0 (iOS 14.0)',
      acceptLanguage: 'en-GB',
      acceptEncoding: 'gzip',
      ip: '196.216.0.1', // Ghana IP
      screenResolution: '390x844',
      timezone: 'Africa/Accra',
    };

    it('should complete full secure auth flow', async () => {
      // 1. Generate device fingerprint
      const deviceFingerprint = generateDeviceFingerprint(deviceInfo);

      // 2. Signup
      const signupRes = await request(app.getHttpServer())
        .post('/auth/signup')
        .send({
          email: `full-test-${Date.now()}@example.com`,
          phone: `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
          firstName: 'Full',
          lastName: 'Test',
          password: 'SecurePass123!',
          deviceFingerprint,
        })
        .expect(201);

      expect(signupRes.body.accessToken).toBeDefined();
      expect(signupRes.body.refreshToken).toBeDefined();

      const { accessToken, refreshToken, user } = signupRes.body;

      // 3. Verify device was saved
      const device = await prisma.device.findUnique({
        where: {
          userId_fingerprint: {
            userId: user.id,
            fingerprint: deviceFingerprint,
          },
        },
      });
      expect(device).toBeDefined();

      // 4. Refresh tokens
      const refreshRes = await request(app.getHttpServer())
        .post('/auth/refresh')
        .send({ refreshToken, deviceFingerprint })
        .expect(200);

      expect(refreshRes.body.accessToken).not.toBe(accessToken);

      // 5. Verify old token is revoked
      const hashedOldToken = encryptionService.hashToken(refreshToken);
      const oldToken = await prisma.refreshToken.findUnique({
        where: { token: hashedOldToken },
      });
      expect(oldToken?.isRevoked).toBe(true);

      // 6. Logout
      await request(app.getHttpServer())
        .post('/auth/logout')
        .set('Authorization', `Bearer ${refreshRes.body.accessToken}`)
        .send({ deviceFingerprint })
        .expect(200);

      // 7. Verify all tokens revoked
      const remainingTokens = await prisma.refreshToken.findMany({
        where: { userId: user.id, isRevoked: false },
      });
      expect(remainingTokens).toHaveLength(0);
    });
  });
});
