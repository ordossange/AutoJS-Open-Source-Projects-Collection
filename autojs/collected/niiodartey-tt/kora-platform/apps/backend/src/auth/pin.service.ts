import {
  Injectable,
  BadRequestException,
  UnauthorizedException,
  ForbiddenException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import * as argon2 from 'argon2';
import { SetPinDto } from './dto/set-pin.dto';
import { ChangePinDto } from './dto/change-pin.dto';
import { VerifyPinDto } from './dto/verify-pin.dto';

@Injectable()
export class PinService {
  constructor(private readonly prisma: PrismaService) {}

  /**
   * Set PIN for user (first-time setup)
   */
  async setPin(userId: string, dto: SetPinDto): Promise<{ message: string }> {
    // Validate PINs match
    if (dto.pin !== dto.confirmPin) {
      throw new BadRequestException('PINs do not match');
    }

    // Check if user already has a PIN
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: { pinHash: true, pinSetAt: true },
    });

    if (!user) {
      throw new BadRequestException('User not found');
    }

    if (user.pinHash) {
      throw new BadRequestException(
        'PIN already set. Use change-pin to update it.',
      );
    }

    // Validate PIN is not common/weak
    this.validatePinStrength(dto.pin);

    // Hash PIN with Argon2
    const pinHash = await argon2.hash(dto.pin, {
      type: argon2.argon2id,
      memoryCost: 65536, // 64 MB
      timeCost: 3,
      parallelism: 4,
    });

    // Store hashed PIN
    await this.prisma.user.update({
      where: { id: userId },
      data: {
        pinHash,
        pinSetAt: new Date(),
        failedPinAttempts: 0,
        pinLockedUntil: null,
      },
    });

    return { message: 'PIN set successfully' };
  }

  /**
   * Change existing PIN
   */
  async changePin(
    userId: string,
    dto: ChangePinDto,
  ): Promise<{ message: string }> {
    // Validate new PINs match
    if (dto.newPin !== dto.confirmPin) {
      throw new BadRequestException('New PINs do not match');
    }

    // Validate new PIN is not the same as current
    if (dto.currentPin === dto.newPin) {
      throw new BadRequestException(
        'New PIN must be different from current PIN',
      );
    }

    // Get user with PIN
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: {
        pinHash: true,
        pinLockedUntil: true,
        failedPinAttempts: true,
      },
    });

    if (!user) {
      throw new BadRequestException('User not found');
    }

    if (!user.pinHash) {
      throw new BadRequestException('No PIN set. Use set-pin first.');
    }

    // Check if PIN is locked
    if (user.pinLockedUntil && user.pinLockedUntil > new Date()) {
      const remainingMinutes = Math.ceil(
        (user.pinLockedUntil.getTime() - Date.now()) / 60000,
      );
      throw new ForbiddenException(
        `PIN is locked. Try again in ${remainingMinutes} minute(s).`,
      );
    }

    // Verify current PIN
    const isValidCurrent = await argon2.verify(user.pinHash, dto.currentPin);

    if (!isValidCurrent) {
      // Increment failed attempts
      const failedAttempts = user.failedPinAttempts + 1;
      const updateData: any = {
        failedPinAttempts: failedAttempts,
      };

      // Lock PIN after 5 failed attempts (30 minutes)
      if (failedAttempts >= 5) {
        updateData.pinLockedUntil = new Date(Date.now() + 30 * 60 * 1000);
      }

      await this.prisma.user.update({
        where: { id: userId },
        data: updateData,
      });

      if (failedAttempts >= 5) {
        throw new ForbiddenException(
          'Too many failed attempts. PIN locked for 30 minutes.',
        );
      }

      throw new UnauthorizedException(
        `Incorrect current PIN. ${5 - failedAttempts} attempts remaining.`,
      );
    }

    // Validate new PIN strength
    this.validatePinStrength(dto.newPin);

    // Hash new PIN
    const newPinHash = await argon2.hash(dto.newPin, {
      type: argon2.argon2id,
      memoryCost: 65536,
      timeCost: 3,
      parallelism: 4,
    });

    // Update PIN
    await this.prisma.user.update({
      where: { id: userId },
      data: {
        pinHash: newPinHash,
        pinSetAt: new Date(),
        failedPinAttempts: 0,
        pinLockedUntil: null,
      },
    });

    return { message: 'PIN changed successfully' };
  }

  /**
   * Verify PIN for transactions
   */
  async verifyPin(userId: string, pin: string): Promise<boolean> {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: {
        pinHash: true,
        pinLockedUntil: true,
        failedPinAttempts: true,
      },
    });

    if (!user) {
      throw new BadRequestException('User not found');
    }

    if (!user.pinHash) {
      throw new BadRequestException('No PIN set. Please set a PIN first.');
    }

    // Check if PIN is locked
    if (user.pinLockedUntil && user.pinLockedUntil > new Date()) {
      const remainingMinutes = Math.ceil(
        (user.pinLockedUntil.getTime() - Date.now()) / 60000,
      );
      throw new ForbiddenException(
        `PIN is locked due to too many failed attempts. Try again in ${remainingMinutes} minute(s).`,
      );
    }

    // Verify PIN
    const isValid = await argon2.verify(user.pinHash, pin);

    if (!isValid) {
      // Increment failed attempts
      const failedAttempts = user.failedPinAttempts + 1;
      const updateData: any = {
        failedPinAttempts: failedAttempts,
      };

      // Lock PIN after 5 failed attempts (30 minutes)
      if (failedAttempts >= 5) {
        updateData.pinLockedUntil = new Date(Date.now() + 30 * 60 * 1000);
      }

      await this.prisma.user.update({
        where: { id: userId },
        data: updateData,
      });

      if (failedAttempts >= 5) {
        throw new ForbiddenException(
          'Too many failed PIN attempts. PIN locked for 30 minutes.',
        );
      }

      throw new UnauthorizedException(
        `Incorrect PIN. ${5 - failedAttempts} attempts remaining.`,
      );
    }

    // Reset failed attempts on successful verification
    if (user.failedPinAttempts > 0) {
      await this.prisma.user.update({
        where: { id: userId },
        data: { failedPinAttempts: 0, pinLockedUntil: null },
      });
    }

    return true;
  }

  /**
   * Check if user has PIN set
   */
  async hasPin(userId: string): Promise<boolean> {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: { pinHash: true },
    });

    return !!user?.pinHash;
  }

  /**
   * Validate PIN strength (prevent common/weak PINs)
   */
  private validatePinStrength(pin: string): void {
    // Check for sequential digits
    const sequential = ['0123', '1234', '2345', '3456', '4567', '5678', '6789'];
    if (sequential.some((seq) => pin.includes(seq))) {
      throw new BadRequestException('PIN cannot contain sequential digits');
    }

    // Check for repeated digits
    if (/^(\d)\1+$/.test(pin)) {
      throw new BadRequestException(
        'PIN cannot be all same digits (e.g., 1111)',
      );
    }

    // Check for common PINs
    const commonPins = [
      '0000',
      '1111',
      '2222',
      '3333',
      '4444',
      '5555',
      '6666',
      '7777',
      '8888',
      '9999',
      '1234',
      '4321',
      '0123',
      '9876',
      '1212',
      '2121',
      '1004',
      '2580',
    ];

    if (commonPins.includes(pin)) {
      throw new BadRequestException(
        'PIN is too common. Please choose a more secure PIN.',
      );
    }
  }

  /**
   * Reset PIN (admin only or with verification)
   */
  async resetPin(userId: string): Promise<{ message: string }> {
    await this.prisma.user.update({
      where: { id: userId },
      data: {
        pinHash: null,
        pinSetAt: null,
        failedPinAttempts: 0,
        pinLockedUntil: null,
      },
    });

    return { message: 'PIN reset successfully. User can set a new PIN.' };
  }
}
