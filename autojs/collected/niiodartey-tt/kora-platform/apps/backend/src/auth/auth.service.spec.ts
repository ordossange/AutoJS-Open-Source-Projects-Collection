import { Test, TestingModule } from '@nestjs/testing';
import { AuthService } from './auth.service';
import { PrismaService } from '../prisma/prisma.service';
import { JwtService } from '@nestjs/jwt';
import { EncryptionService } from '../common/encryption/encryption.service';
import { UnauthorizedException, ConflictException } from '@nestjs/common';
import { UserFactory } from '../../test/factories/user.factory';
import * as argon2 from 'argon2';

describe('AuthService', () => {
  let service: AuthService;
  let prisma: PrismaService;

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [AuthService, PrismaService, JwtService, EncryptionService],
    }).compile();

    service = module.get<AuthService>(AuthService);
    prisma = module.get<PrismaService>(PrismaService);
  });

  describe('signup', () => {
    it('should create a new user with wallet account', async () => {
      const signupDto = {
        email: 'test@example.com',
        phone: '+233241234567',
        firstName: 'John',
        lastName: 'Doe',
        password: 'SecurePass123!',
        deviceFingerprint: 'test-fingerprint',
      };

      const result = await service.signup(signupDto, '127.0.0.1', 'test-agent');

      expect(result.user.email).toBe(signupDto.email);
      expect(result.accessToken).toBeDefined();
      expect(result.refreshToken).toBeDefined();

      // Verify wallet created
      const account = await prisma.account.findFirst({
        where: { userId: result.user.id },
      });
      expect(account).toBeDefined();
      expect(account.type).toBe('ASSET');
    });

    it('should throw error if email already exists', async () => {
      const user = await UserFactory.create({ email: 'existing@example.com' });

      await expect(
        service.signup(
          {
            email: user.email,
            phone: '+233241111111',
            firstName: 'Test',
            lastName: 'User',
            password: 'Test123!',
            deviceFingerprint: 'test',
          },
          '127.0.0.1',
          'test',
        ),
      ).rejects.toThrow(ConflictException);
    });

    it('should hash password with argon2', async () => {
      const signupDto = {
        email: 'test2@example.com',
        phone: '+233242222222',
        firstName: 'Jane',
        lastName: 'Doe',
        password: 'MyPassword123!',
        deviceFingerprint: 'test-fp',
      };

      await service.signup(signupDto, '127.0.0.1', 'test');

      const user = await prisma.user.findUnique({
        where: { email: signupDto.email },
      });

      expect(user.password).not.toBe(signupDto.password);
      const isValid = await argon2.verify(user.password, signupDto.password);
      expect(isValid).toBe(true);
    });
  });

  describe('login', () => {
    it('should login user with correct credentials', async () => {
      const password = 'TestPassword123!';
      const user = await UserFactory.create({
        email: 'login@example.com',
        password: await argon2.hash(password),
      });

      const result = await service.login(
        {
          identifier: user.email,
          password,
          deviceFingerprint: 'test-fp',
        },
        '127.0.0.1',
        'test-agent',
      );

      expect(result.user.id).toBe(user.id);
      expect(result.accessToken).toBeDefined();
    });

    it('should throw error with invalid password', async () => {
      const user = await UserFactory.create({
        email: 'test@example.com',
      });

      await expect(
        service.login(
          {
            identifier: user.email,
            password: 'WrongPassword',
            deviceFingerprint: 'test',
          },
          '127.0.0.1',
          'test',
        ),
      ).rejects.toThrow(UnauthorizedException);
    });

    it('should lock account after 5 failed attempts', async () => {
      const user = await UserFactory.create();

      // Make 5 failed login attempts
      for (let i = 0; i < 5; i++) {
        try {
          await service.login(
            {
              identifier: user.email,
              password: 'WrongPassword',
              deviceFingerprint: 'test',
            },
            '127.0.0.1',
            'test',
          );
        } catch (e) {}
      }

      const lockedUser = await prisma.user.findUnique({
        where: { id: user.id },
      });

      expect(lockedUser.lockedUntil).toBeDefined();
      expect(lockedUser.lockedUntil.getTime()).toBeGreaterThan(Date.now());
    });
  });

  describe('refreshTokens', () => {
    it('should generate new tokens with valid refresh token', async () => {
      const user = await UserFactory.create();
      const deviceFingerprint = 'test-device';

      // Create initial tokens
      const tokens = await service['generateTokens'](
        user.id,
        deviceFingerprint,
      );

      // Refresh
      const newTokens = await service.refreshTokens(
        tokens.refreshToken,
        deviceFingerprint,
      );

      expect(newTokens.accessToken).toBeDefined();
      expect(newTokens.refreshToken).toBeDefined();
      expect(newTokens.accessToken).not.toBe(tokens.accessToken);
    });

    it('should revoke all tokens on device mismatch', async () => {
      const user = await UserFactory.create();
      const deviceFingerprint = 'device-1';

      const tokens = await service['generateTokens'](
        user.id,
        deviceFingerprint,
      );

      await expect(
        service.refreshTokens(tokens.refreshToken, 'different-device'),
      ).rejects.toThrow(UnauthorizedException);
    });
  });
});
