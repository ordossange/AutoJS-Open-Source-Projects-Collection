// apps/backend/src/admin/admin-auth.controller.ts
import {
    Controller,
    Post,
    Get,
    Body,
    UseGuards,
    HttpCode,
    HttpStatus,
    UnauthorizedException,
  } from '@nestjs/common';
  import { PrismaService } from '../prisma/prisma.service';
  import { JwtService } from '@nestjs/jwt';
  import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
  import { CurrentUser } from '../common/decorators/current-user.decorator';
  import * as argon2 from 'argon2';
  
  @Controller('admin/auth')
  export class AdminAuthController {
    constructor(
      private prisma: PrismaService,
      private jwtService: JwtService,
    ) {}
  
    @Post('login')
    @HttpCode(HttpStatus.OK)
    async login(@Body() body: { email: string; password: string }) {
      const { email, password } = body;
  
      // Find admin user
      const user = await this.prisma.user.findUnique({
        where: { email },
      });
  
      if (!user || user.status !== 'ACTIVE') {
        throw new UnauthorizedException('Invalid credentials');
      }
  
      // ✅ FIX: Check if user is admin using role field
      if (user.role !== 'ADMIN' && user.role !== 'SUPER_ADMIN') {
        throw new UnauthorizedException('Access denied - Admin only');
      }
  
      // ✅ FIX: Verify password using argon2 (not PIN)
      if (!user.password) {
        throw new UnauthorizedException('Invalid credentials');
      }
  
      let isPasswordValid = false;
      try {
        isPasswordValid = await argon2.verify(user.password, password);
      } catch (error) {
        throw new UnauthorizedException('Invalid credentials');
      }
  
      if (!isPasswordValid) {
        throw new UnauthorizedException('Invalid credentials');
      }
  
      // Check if 2FA is enabled (mock for now)
      const twoFactorEnabled = false;
  
      if (twoFactorEnabled) {
        // Generate temporary token for 2FA
        const tempToken = this.jwtService.sign(
          { userId: user.id, temp: true },
          { expiresIn: '5m' },
        );
  
        return {
          requiresTwoFactor: true,
          tempToken,
        };
      }
  
      // Generate access and refresh tokens
      const accessToken = this.jwtService.sign({
        sub: user.id,
        email: user.email,
      });
  
      const refreshToken = this.jwtService.sign(
        { sub: user.id, type: 'refresh' },
        { expiresIn: '7d' },
      );
  
      // Update last login
      await this.prisma.user.update({
        where: { id: user.id },
        data: { lastLoginAt: new Date() },
      });
  
      return {
        requiresTwoFactor: false,
        accessToken,
        refreshToken,
        user: {
          id: user.id,
          email: user.email,
          firstName: user.firstName,
          lastName: user.lastName,
          role: user.role,
          status: user.status,
          twoFactorEnabled: false,
          lastLoginAt: user.lastLoginAt?.toISOString(),
          createdAt: user.createdAt.toISOString(),
        },
      };
    }
  
    @Post('verify-2fa')
    @HttpCode(HttpStatus.OK)
    async verifyTwoFactor(@Body() body: { tempToken: string; code: string }) {
      const { tempToken, code } = body;
  
      try {
        const payload = this.jwtService.verify(tempToken);
  
        if (!payload.temp) {
          throw new UnauthorizedException('Invalid token');
        }
  
        // Verify 2FA code (mock verification)
        if (code !== '123456') {
          throw new UnauthorizedException('Invalid code');
        }
  
        const user = await this.prisma.user.findUnique({
          where: { id: payload.userId },
        });
  
        if (!user) {
          throw new UnauthorizedException('User not found');
        }
  
        // Generate access and refresh tokens
        const accessToken = this.jwtService.sign({
          sub: user.id,
          email: user.email,
        });
  
        const refreshToken = this.jwtService.sign(
          { sub: user.id, type: 'refresh' },
          { expiresIn: '7d' },
        );
  
        return {
          accessToken,
          refreshToken,
          user: {
            id: user.id,
            email: user.email,
            firstName: user.firstName,
            lastName: user.lastName,
            role: user.role,
            status: user.status,
            twoFactorEnabled: true,
            lastLoginAt: user.lastLoginAt?.toISOString(),
            createdAt: user.createdAt.toISOString(),
          },
        };
      } catch (error) {
        throw new UnauthorizedException('Invalid or expired token');
      }
    }
  
    @Post('logout')
    @UseGuards(JwtAuthGuard)
    @HttpCode(HttpStatus.OK)
    async logout(@CurrentUser() user: { id: string }) {
      // Invalidate refresh token (you can store them in Redis)
      return { success: true };
    }
  
    @Get('me')
    @UseGuards(JwtAuthGuard)
    async getCurrentUser(@CurrentUser() user: { id: string }) {
      const userData = await this.prisma.user.findUnique({
        where: { id: user.id },
      });
  
      if (!userData) {
        throw new UnauthorizedException('User not found');
      }
  
      return {
        id: userData.id,
        email: userData.email,
        firstName: userData.firstName,
        lastName: userData.lastName,
        role: userData.role,
        status: userData.status,
        twoFactorEnabled: false,
        lastLoginAt: userData.lastLoginAt?.toISOString(),
        createdAt: userData.createdAt.toISOString(),
      };
    }
  }