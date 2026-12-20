// apps/backend/src/auth/strategies/local.strategy.ts
// NOTE: This strategy is deprecated. New auth flow uses OTP/PIN/Biometric
// Keeping for backward compatibility with existing password-based users only

import { Injectable, UnauthorizedException } from '@nestjs/common';
import { PassportStrategy } from '@nestjs/passport';
import { Strategy } from 'passport-local';
import { AuthService } from '../auth.service';

@Injectable()
export class LocalStrategy extends PassportStrategy(Strategy) {
  constructor(private authService: AuthService) {
    super({ usernameField: 'phone' }); // Changed from 'identifier' to 'phone'
  }

  async validate(phone: string, password: string): Promise<any> {
    // This is only for legacy users with passwords
    // New users use OTP/PIN/Biometric flow
    
    throw new UnauthorizedException({
      code: 'AUTH_METHOD_DEPRECATED',
      message: 'Password login is no longer supported. Please use PIN or OTP.',
    });
  }
}