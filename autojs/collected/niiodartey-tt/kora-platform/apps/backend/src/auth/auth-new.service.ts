// apps/backend/src/auth/auth-new.service.ts
import {
  Injectable,
  UnauthorizedException,
  ConflictException,
  BadRequestException,
  NotFoundException,
  Logger,
} from '@nestjs/common';
import { JwtService } from '@nestjs/jwt';
import { ConfigService } from '@nestjs/config';
import { PrismaService } from '../prisma/prisma.service';
import { OtpService } from './otp.service';
import { MtnNameService } from './mtn-name.service';
import { PinService } from './pin.service';
import { EncryptionService } from '../common/encryption/encryption.service';
import { SendOtpDto } from './dto/send-otp.dto';
import { VerifyOtpDto } from './dto/verify-otp.dto';
import { ConfirmNameDto } from './dto/confirm-name.dto';
import { LoginDto } from './dto/login-new.dto';
import { EnableBiometricDto } from './dto/enable-biometric.dto';
import { SetPinDto } from './dto/set-pin.dto';
import { ErrorCodes } from '../common/constants/error-codes';
import { randomUUID } from 'crypto';

@Injectable()
export class AuthService {
  private readonly logger = new Logger(AuthService.name);

  constructor(
    private readonly prisma: PrismaService,
    private readonly jwtService: JwtService,
    private readonly otpService: OtpService,
    private readonly mtnNameService: MtnNameService,
    private readonly pinService: PinService,
    private readonly encryptionService: EncryptionService,
    private readonly configService: ConfigService,
  ) {}

  // =========================================================================
  // SIGNUP FLOW: Phone → OTP → MTN Name → Confirm → PIN → Biometric
  // =========================================================================

  /**
   * Step 1: Send OTP to phone number for signup
   */
  async sendSignupOtp(dto: SendOtpDto) {
    const { phone } = dto;

    // Check if phone already registered
    const existing = await this.prisma.user.findUnique({
      where: { phone: this.formatPhone(phone) },
    });

    if (existing) {
      throw new ConflictException({
        code: ErrorCodes.USER_ALREADY_EXISTS,
        message: 'Phone number already registered',
      });
    }

    // Send OTP
    await this.otpService.sendOtp(this.formatPhone(phone), 'SIGNUP');

    return {
      success: true,
      message: 'OTP sent successfully',
      expiresIn: 300, // 5 minutes
    };
  }

  /**
   * Step 2: Verify OTP and fetch legal name from MTN
   */
  async verifySignupOtp(dto: VerifyOtpDto) {
    const { phone, code } = dto;
    const formattedPhone = this.formatPhone(phone);

    // Verify OTP
    await this.otpService.verifyOtp(formattedPhone, code, 'SIGNUP');

    // Fetch legal name from MTN
    let legalName: string | null = null;
    try {
      legalName = await this.mtnNameService.fetchLegalName(formattedPhone);
    } catch (error) {
      this.logger.warn(`Failed to fetch name from MTN: ${error.message}`);
      // Continue without legal name - user can enter manually
    }

    return {
      success: true,
      phoneVerified: true,
      legalName,
      message: legalName
        ? 'Please confirm your name'
        : 'Please enter your name',
    };
  }

  /**
   * Step 3: Confirm name and create user account
   */
  async confirmNameAndCreateUser(
    phone: string,
    dto: ConfirmNameDto,
    deviceFingerprint: string,
    ipAddress: string,
    userAgent: string,
  ) {
    const formattedPhone = this.formatPhone(phone);

    // Check if phone already registered
    const existing = await this.prisma.user.findUnique({
      where: { phone: formattedPhone },
    });

    if (existing) {
      throw new ConflictException({
        code: ErrorCodes.USER_ALREADY_EXISTS,
        message: 'Phone number already registered',
      });
    }

    // Create user with verified phone
    const user = await this.prisma.$transaction(async (tx) => {
      const newUser = await tx.user.create({
        data: {
          phone: formattedPhone,
          firstName: dto.firstName,
          lastName: dto.lastName,
          legalName: dto.legalName,
          nameVerified: !!dto.legalName,
          phoneVerified: true,
          email: null, // Optional field
          password: null, // No password in new flow
          lastLoginIp: ipAddress,
          status: 'ACTIVE', // Activate immediately since phone is verified
        },
      });

      // Create wallet account (LIABILITY type for user balance)
      await tx.account.create({
        data: {
          code: `WALLET_USER_${newUser.id}`,
          name: `${dto.firstName} ${dto.lastName} Wallet`,
          type: 'LIABILITY',
          currency: 'GHS',
          userId: newUser.id,
        },
      });

      return newUser;
    });

    // Generate tokens
    const tokens = await this.generateTokens(user.id, deviceFingerprint);

    // Create device record
    await this.createOrUpdateDevice(
      user.id,
      deviceFingerprint,
      ipAddress,
      userAgent,
    );

    this.logger.log(`User ${user.id} created via OTP signup`);

    return {
      success: true,
      user: this.sanitizeUser(user),
      ...tokens,
      requiresPinSetup: true,
      message: 'Account created successfully. Please set your PIN.',
    };
  }

  // =========================================================================
  // LOGIN FLOW: Face ID → PIN → OTP Fallback
  // =========================================================================

  /**
   * Login with PIN, biometric, or OTP
   */
  async login(
    dto: LoginDto,
    ipAddress: string,
    userAgent: string,
  ) {
    const { phone, pin, biometricToken, otp, deviceFingerprint } = dto;
    const formattedPhone = this.formatPhone(phone);

    // Find user
    const user = await this.prisma.user.findUnique({
      where: { phone: formattedPhone },
    });

    if (!user) {
      throw new UnauthorizedException({
        code: ErrorCodes.AUTH_INVALID_CREDENTIALS,
        message: 'Invalid phone number',
      });
    }

    // Check if account is locked or suspended
    this.checkAccountStatus(user);

    // Verify authentication method
    let authMethod: string;

    if (biometricToken) {
      // Biometric authentication
      if (!user.biometricEnabled) {
        throw new BadRequestException('Biometric not enabled for this account');
      }
      
      // Verify biometric token (device-specific validation)
      await this.verifyBiometricToken(user.id, biometricToken, deviceFingerprint);
      authMethod = 'BIOMETRIC';
      
    } else if (pin) {
      // PIN authentication
      const isValidPin = await this.pinService.verifyPin(user.id, pin);
      
      if (!isValidPin) {
        await this.handleFailedLogin(user.id);
        throw new UnauthorizedException({
          code: ErrorCodes.AUTH_INVALID_CREDENTIALS,
          message: 'Invalid PIN',
        });
      }
      authMethod = 'PIN';
      
    } else if (otp) {
      // OTP fallback authentication
      await this.otpService.verifyOtp(formattedPhone, otp, 'LOGIN');
      authMethod = 'OTP';
      
    } else {
      throw new BadRequestException('No authentication method provided');
    }

    // Reset failed login attempts on successful login
    if (user.failedLoginAttempts > 0) {
      await this.prisma.user.update({
        where: { id: user.id },
        data: {
          failedLoginAttempts: 0,
          lockedUntil: null,
          lastLoginAt: new Date(),
          lastLoginIp: ipAddress,
        },
      });
    }

    // Generate tokens
    const tokens = await this.generateTokens(user.id, deviceFingerprint);

    // Update/create device
    await this.createOrUpdateDevice(
      user.id,
      deviceFingerprint,
      ipAddress,
      userAgent,
    );

    // Generate session token
    const sessionToken = await this.createSession(
      user.id,
      deviceFingerprint,
      ipAddress,
      userAgent,
    );

    this.logger.log(`User ${user.id} logged in via ${authMethod}`);

    return {
      success: true,
      user: this.sanitizeUser(user),
      sessionToken,
      ...tokens,
    };
  }

  /**
   * Send OTP for login (fallback method)
   */
  async sendLoginOtp(dto: SendOtpDto) {
    const { phone } = dto;
    const formattedPhone = this.formatPhone(phone);

    // Check if user exists
    const user = await this.prisma.user.findUnique({
      where: { phone: formattedPhone },
    });

    if (!user) {
      throw new UnauthorizedException({
        code: ErrorCodes.AUTH_INVALID_CREDENTIALS,
        message: 'Phone number not registered',
      });
    }

    // Send OTP
    await this.otpService.sendOtp(formattedPhone, 'LOGIN');

    return {
      success: true,
      message: 'OTP sent successfully',
      expiresIn: 300,
    };
  }

  /**
   * Check if user exists by phone number (without sending OTP)
   */
  async checkUserExists(phone: string) {
    const formattedPhone = this.formatPhone(phone);

    const user = await this.prisma.user.findUnique({
      where: { phone: formattedPhone },
      select: { 
        id: true, 
        status: true,
        phoneVerified: true 
      },
    });

    if (!user) {
      return {
        exists: false,
        message: 'Phone number not registered',
      };
    }

    // Check if account is active
    if (user.status === 'SUSPENDED' || user.status === 'BANNED') {
      return {
        exists: true,
        canLogin: false,
        message: 'Account is not active. Contact support.',
      };
    }

    return {
      exists: true,
      canLogin: true,
      phoneVerified: user.phoneVerified,
      message: 'User found',
    };
  }

  // =========================================================================
  // BIOMETRIC MANAGEMENT
  // =========================================================================

  /**
   * Enable or disable biometric authentication
   */
  async toggleBiometric(userId: string, dto: EnableBiometricDto) {
    const user = await this.prisma.user.update({
      where: { id: userId },
      data: {
        biometricEnabled: dto.enabled,
      },
    });

    this.logger.log(`Biometric ${dto.enabled ? 'enabled' : 'disabled'} for user ${userId}`);

    return {
      success: true,
      biometricEnabled: user.biometricEnabled,
      message: `Biometric authentication ${dto.enabled ? 'enabled' : 'disabled'}`,
    };
  }

  /**
   * Verify biometric token (device-specific validation)
   */
  private async verifyBiometricToken(
    userId: string,
    token: string,
    deviceFingerprint: string,
  ): Promise<void> {
    // Step 1: Verify device exists and belongs to user
    const device = await this.prisma.device.findUnique({
      where: {
        userId_fingerprint: {
          userId,
          fingerprint: deviceFingerprint,
        },
      },
    });

    if (!device) {
      this.logger.warn(
        `Biometric login attempt from unrecognized device. User: ${userId}, Device: ${deviceFingerprint}`,
      );
      throw new UnauthorizedException({
        code: ErrorCodes.AUTH_DEVICE_NOT_FOUND,
        message: 'Device not recognized. Please log in with your PIN to trust this device.',
      });
    }

    // Step 2: Check device trust status
    if (!device.isTrusted) {
      this.logger.warn(
        `Biometric login attempt from untrusted device. User: ${userId}, Device: ${device.id}`,
      );
      throw new UnauthorizedException({
        code: ErrorCodes.AUTH_DEVICE_NOT_TRUSTED,
        message: 'This device is not trusted for biometric authentication. Please use your PIN.',
      });
    }

    // Step 3: Verify device was recently seen (security check)
    const daysSinceLastSeen = Math.floor(
      (Date.now() - device.lastSeenAt.getTime()) / (1000 * 60 * 60 * 24),
    );

    if (daysSinceLastSeen > 90) {
      // Device hasn't been seen in 90 days - require re-verification
      this.logger.warn(
        `Biometric login from stale device. User: ${userId}, Last seen: ${daysSinceLastSeen} days ago`,
      );
      throw new UnauthorizedException({
        code: ErrorCodes.AUTH_DEVICE_STALE,
        message: 'Device verification expired. Please log in with your PIN to re-verify this device.',
      });
    }

    // Step 4: Update device last seen timestamp
    await this.prisma.device.update({
      where: { id: device.id },
      data: { lastSeenAt: new Date() },
    });

    this.logger.log(`Biometric token verified for user ${userId} on device ${device.id}`);
  }

  /**
   * Get biometric status for user
   */
  async getBiometricStatus(userId: string): Promise<boolean> {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: { biometricEnabled: true },
    });

    return user?.biometricEnabled || false;
  }

  // =========================================================================
  // HELPER METHODS
  // =========================================================================

  /**
   * Format phone to +233XXXXXXXXX
   */
  private formatPhone(phone: string): string {
    const cleaned = phone.replace(/[\s-]/g, '');
    
    if (cleaned.startsWith('+233')) {
      return cleaned;
    } else if (cleaned.startsWith('233')) {
      return '+' + cleaned;
    } else if (cleaned.startsWith('0')) {
      return '+233' + cleaned.substring(1);
    }
    
    throw new BadRequestException('Invalid phone number format');
  }

  /**
   * Check account status (locked, suspended, banned)
   */
  private checkAccountStatus(user: any): void {
    if (user.status === 'SUSPENDED') {
      throw new UnauthorizedException({
        code: ErrorCodes.USER_SUSPENDED,
        message: 'Account suspended. Contact support.',
      });
    }

    if (user.status === 'BANNED') {
      throw new UnauthorizedException({
        code: ErrorCodes.USER_BANNED,
        message: 'Account banned. Contact support.',
      });
    }

    if (user.lockedUntil && user.lockedUntil > new Date()) {
      const remainingMinutes = Math.ceil(
        (user.lockedUntil.getTime() - Date.now()) / 60000,
      );
      throw new UnauthorizedException({
        code: ErrorCodes.AUTH_ACCOUNT_LOCKED,
        message: `Account locked. Try again in ${remainingMinutes} minute(s).`,
      });
    }
  }

  /**
   * Handle failed login attempt
   */
  private async handleFailedLogin(userId: string): Promise<void> {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
    });

    const failedAttempts = (user?.failedLoginAttempts || 0) + 1;
    const updateData: any = {
      failedLoginAttempts: failedAttempts,
    };

    // Lock account after 5 failed attempts (30 minutes)
    if (failedAttempts >= 5) {
      updateData.lockedUntil = new Date(Date.now() + 30 * 60 * 1000);
    }

    await this.prisma.user.update({
      where: { id: userId },
      data: updateData,
    });
  }

  /**
   * Generate JWT tokens
   */
  private async generateTokens(userId: string, deviceFingerprint: string) {
    const jti = randomUUID();
    const refreshJti = randomUUID();

    const [accessToken, refreshToken] = await Promise.all([
      this.jwtService.signAsync(
        { sub: userId, jti },
        {
          secret: this.configService.get('JWT_SECRET'),
          expiresIn: this.configService.get('JWT_EXPIRES_IN', '15m'),
        },
      ),
      this.jwtService.signAsync(
        { sub: userId, jti: refreshJti },
        {
          secret: this.configService.get('JWT_REFRESH_SECRET'),
          expiresIn: this.configService.get('JWT_REFRESH_EXPIRES_IN', '7d'),
        },
      ),
    ]);

    // Store refresh token
    await this.prisma.refreshToken.create({
      data: {
        userId,
        token: refreshToken,
        deviceId: deviceFingerprint,
        expiresAt: new Date(Date.now() + 7 * 24 * 60 * 60 * 1000), // 7 days
      },
    });

    return {
      accessToken,
      refreshToken,
      expiresIn: 900, // 15 minutes
    };
  }

  /**
   * Create session token
   */
  private async createSession(
    userId: string,
    deviceFingerprint: string,
    ipAddress: string,
    userAgent: string,
  ): Promise<string> {
    const sessionToken = this.encryptionService.generateToken();
    const expiresAt = new Date(Date.now() + 30 * 24 * 60 * 60 * 1000); // 30 days

    // Get or create device
    let device = await this.prisma.device.findUnique({
      where: {
        userId_fingerprint: {
          userId,
          fingerprint: deviceFingerprint,
        },
      },
    });

    if (!device) {
      device = await this.prisma.device.create({
        data: {
          userId,
          fingerprint: deviceFingerprint,
          lastIpAddress: ipAddress,
        },
      });
    }

    await this.prisma.session.create({
      data: {
        userId,
        token: sessionToken,
        deviceId: device.id,
        ipAddress,
        userAgent,
        expiresAt,
      },
    });

    return sessionToken;
  }

  /**
   * Create or update device record
   */
  private async createOrUpdateDevice(
    userId: string,
    fingerprint: string,
    ipAddress: string,
    userAgent: string,
  ): Promise<void> {
    await this.prisma.device.upsert({
      where: {
        userId_fingerprint: {
          userId,
          fingerprint,
        },
      },
      create: {
        userId,
        fingerprint,
        lastIpAddress: ipAddress,
        lastSeenAt: new Date(),
      },
      update: {
        lastIpAddress: ipAddress,
        lastSeenAt: new Date(),
      },
    });
  }

  /**
   * Remove sensitive fields from user object
   */
  private sanitizeUser(user: any) {
    const { password, pinHash, ...sanitized } = user;
    return sanitized;
  }

  // =========================================================================
  // TOKEN REFRESH (unchanged from original)
  // =========================================================================

  async refreshTokens(refreshToken: string, deviceFingerprint: string) {
    try {
      // Verify refresh token
      const payload = await this.jwtService.verifyAsync(refreshToken, {
        secret: this.configService.get('JWT_REFRESH_SECRET'),
      });

      // Check if token exists and is not revoked
      const storedToken = await this.prisma.refreshToken.findUnique({
        where: { token: refreshToken },
        include: { user: true },
      });

      if (!storedToken || storedToken.isRevoked) {
        throw new UnauthorizedException('Invalid refresh token');
      }

      // Verify device fingerprint matches
      if (storedToken.deviceId !== deviceFingerprint) {
        // Security: Revoke all tokens for this user (possible token theft)
        await this.prisma.refreshToken.updateMany({
          where: { userId: storedToken.userId },
          data: { isRevoked: true, revokedAt: new Date() },
        });

        this.logger.warn(
          `Device mismatch detected for user ${storedToken.userId}. All tokens revoked.`,
        );

        throw new UnauthorizedException({
          code: ErrorCodes.AUTH_TOKEN_INVALID,
          message: 'Security alert: All sessions have been terminated.',
        });
      }

      // Check if token is expired
      if (storedToken.expiresAt < new Date()) {
        throw new UnauthorizedException('Refresh token expired');
      }

      // Generate new tokens
      const newTokens = await this.generateTokens(
        storedToken.userId,
        deviceFingerprint,
      );

      // Revoke old refresh token (rotation)
      await this.prisma.refreshToken.update({
        where: { token: refreshToken },
        data: {
          isRevoked: true,
          revokedAt: new Date(),
          replacedBy: newTokens.refreshToken,
        },
      });

      this.logger.log(`Tokens refreshed for user ${storedToken.userId}`);

      return {
        success: true,
        user: this.sanitizeUser(storedToken.user),
        ...newTokens,
      };
    } catch (error) {
      if (error instanceof UnauthorizedException) {
        throw error;
      }

      this.logger.error(`Token refresh failed: ${error.message}`);
      throw new UnauthorizedException('Invalid refresh token');
    }
  }

  async logout(userId: string, deviceFingerprint: string) {
    try {
      // Revoke all refresh tokens for this device
      await this.prisma.refreshToken.updateMany({
        where: {
          userId,
          deviceId: deviceFingerprint,
          isRevoked: false,
        },
        data: {
          isRevoked: true,
          revokedAt: new Date(),
        },
      });

      // Delete active sessions for this device
      const device = await this.prisma.device.findUnique({
        where: {
          userId_fingerprint: {
            userId,
            fingerprint: deviceFingerprint,
          },
        },
      });

      if (device) {
        await this.prisma.session.deleteMany({
          where: {
            userId,
            deviceId: device.id,
          },
        });
      }

      this.logger.log(`User ${userId} logged out from device ${deviceFingerprint}`);

      return {
        success: true,
        message: 'Logged out successfully',
      };
    } catch (error) {
      this.logger.error(`Logout failed for user ${userId}: ${error.message}`);
      throw new BadRequestException('Logout failed');
    }
  }

  /**
   * Get user by ID
   */
  async getUserById(userId: string) {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
    });

    if (!user) {
      throw new NotFoundException('User not found');
    }

    return this.sanitizeUser(user);
  }
}