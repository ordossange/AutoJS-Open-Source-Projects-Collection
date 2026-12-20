// apps/backend/src/auth/auth-new.controller.ts
import {
  Controller,
  Post,
  Body,
  Req,
  UseGuards,
  HttpCode,
  HttpStatus,
  Get,
} from '@nestjs/common';
import { AuthService } from './auth-new.service';
import { PinService } from './pin.service';
import { SendOtpDto } from './dto/send-otp.dto';
import { VerifyOtpDto } from './dto/verify-otp.dto';
import { ConfirmNameDto } from './dto/confirm-name.dto';
import { LoginDto } from './dto/login-new.dto';
import { EnableBiometricDto } from './dto/enable-biometric.dto';
import { SetPinDto } from './dto/set-pin.dto';
import { ChangePinDto } from './dto/change-pin.dto';
import { VerifyPinDto } from './dto/verify-pin.dto';
import { RefreshTokenDto } from './dto/refresh-token.dto';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';
import type { Request } from 'express';


@Controller('auth')
export class AuthController {
  constructor(
    private authService: AuthService,
    private pinService: PinService,
  ) {}

  // =========================================================================
  // SIGNUP FLOW
  // =========================================================================

  @Post('signup/send-otp')
  @HttpCode(HttpStatus.OK)
  async sendSignupOtp(@Body() dto: SendOtpDto) {
    return this.authService.sendSignupOtp(dto);
  }

  @Post('signup/verify-otp')
  @HttpCode(HttpStatus.OK)
  async verifySignupOtp(@Body() dto: VerifyOtpDto) {
    return this.authService.verifySignupOtp(dto);
  }

  @Post('signup/confirm-name')
  @HttpCode(HttpStatus.CREATED)
  async confirmNameAndSignup(
    @Body() body: { phone: string; deviceFingerprint: string } & ConfirmNameDto,
    @Req() req: Request,
  ) {
    return this.authService.confirmNameAndCreateUser(
      body.phone,
      {
        firstName: body.firstName,
        lastName: body.lastName,
        legalName: body.legalName,
      },
      body.deviceFingerprint,
      req.ip || 'unknown',
      req.get('user-agent') || 'unknown',
    );
  }

  // =========================================================================
  // LOGIN FLOW
  // =========================================================================

  @Post('login')
  @HttpCode(HttpStatus.OK)
  async login(@Body() dto: LoginDto, @Req() req: Request) {
    return this.authService.login(
      dto,
      req.ip || 'unknown',
      req.get('user-agent') || 'unknown',
    );
  }

  @Post('biometric/login')
  @HttpCode(HttpStatus.OK)
  async biometricLogin(
    @Body() body: { phone: string; deviceFingerprint: string },
    @Req() req: Request,
  ) {
    // Create a LoginDto with biometricToken set to 'true' as a flag
    const loginDto: LoginDto = {
      phone: body.phone,
      deviceFingerprint: body.deviceFingerprint,
      biometricToken: 'device-verified', // Flag indicating biometric was verified on device
    };

    return this.authService.login(
      loginDto,
      req.ip || 'unknown',
      req.get('user-agent') || 'unknown',
    );
  }

  @Post('login/send-otp')
  @HttpCode(HttpStatus.OK)
  async sendLoginOtp(@Body() dto: SendOtpDto) {
    return this.authService.sendLoginOtp(dto);
  }

  @Post('user/status')
  @HttpCode(HttpStatus.OK)
  async checkUserStatus(@Body() dto: SendOtpDto) {
    return this.authService.checkUserExists(dto.phone);
  }

  // =========================================================================
  // TOKEN MANAGEMENT
  // =========================================================================

  @Post('refresh')
  @HttpCode(HttpStatus.OK)
  async refresh(@Body() dto: RefreshTokenDto) {
    return this.authService.refreshTokens(
      dto.refreshToken,
      dto.deviceFingerprint,
    );
  }

  @Post('logout')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async logout(
    @CurrentUser() user: any,
    @Body('deviceFingerprint') fingerprint: string,
  ) {
    return this.authService.logout(user.id, fingerprint);
  }

  // =========================================================================
  // PIN MANAGEMENT
  // =========================================================================

  @Post('pin/set')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async setPin(@CurrentUser() user: any, @Body() dto: SetPinDto) {
    return this.pinService.setPin(user.id, dto);
  }

  @Post('pin/change')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async changePin(@CurrentUser() user: any, @Body() dto: ChangePinDto) {
    return this.pinService.changePin(user.id, dto);
  }

  @Post('pin/verify')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async verifyPin(@CurrentUser() user: any, @Body() dto: VerifyPinDto) {
    const isValid = await this.pinService.verifyPin(user.id, dto.pin);
    return { valid: isValid, message: 'PIN verified successfully' };
  }

  @Get('pin/status')
  @UseGuards(JwtAuthGuard)
  async getPinStatus(@CurrentUser() user: any) {
    const hasPin = await this.pinService.hasPin(user.id);
    return { hasPin };
  }

  // =========================================================================
  // BIOMETRIC MANAGEMENT
  // =========================================================================

  @Post('biometric/toggle')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async toggleBiometric(
    @CurrentUser() user: any,
    @Body() dto: EnableBiometricDto,
  ) {
    return this.authService.toggleBiometric(user.id, dto);
  }

  @Get('biometric/status')
  @UseGuards(JwtAuthGuard)
  async getBiometricStatus(@CurrentUser() user: any) {
    const biometricEnabled = await this.authService.getBiometricStatus(user.id);
    return { biometricEnabled };
  }

  // =========================================================================
  // USER PROFILE
  // =========================================================================

  @Get('profile')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async getProfile(@CurrentUser() user: any) {
    const profile = await this.authService.getUserById(user.id);
    return { user: profile };
  }
}