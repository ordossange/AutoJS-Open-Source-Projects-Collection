// apps/backend/src/auth/otp.service.ts
import { Injectable, BadRequestException, Logger } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import Redis from 'ioredis';
import { InjectRedis } from '@nestjs-modules/ioredis';
import * as crypto from 'crypto';

@Injectable()
export class OtpService {
  private readonly logger = new Logger(OtpService.name);
  private readonly OTP_LENGTH = 6;
  private readonly OTP_TTL = 300; // 5 minutes
  private readonly MAX_ATTEMPTS = 3;
  private readonly RATE_LIMIT_TTL = 60; // 1 minute between sends

  constructor(
    @InjectRedis() private readonly redis: Redis,
    private readonly config: ConfigService,
  ) {}

  /**
   * Generate and send OTP to phone number
   */
  async sendOtp(phone: string, purpose: 'SIGNUP' | 'LOGIN' = 'SIGNUP'): Promise<void> {
    // Rate limiting check
    const rateLimitKey = `otp:ratelimit:${phone}`;
    const lastSent = await this.redis.get(rateLimitKey);
    
    if (lastSent) {
      throw new BadRequestException(
        'Please wait before requesting another OTP',
      );
    }

    // Generate 6-digit OTP
    const otp = this.generateOtp();
    
    // Store OTP in Redis with TTL
    const otpKey = `otp:${phone}:${purpose}`;
    await this.redis.setex(otpKey, this.OTP_TTL, otp);
    
    // Store attempt counter
    const attemptsKey = `otp:attempts:${phone}:${purpose}`;
    await this.redis.setex(attemptsKey, this.OTP_TTL, '0');
    
    // Set rate limit
    await this.redis.setex(rateLimitKey, this.RATE_LIMIT_TTL, Date.now().toString());

    // Send OTP via SMS
    await this.sendSms(phone, otp, purpose);
    
    this.logger.log(`OTP sent to ${this.maskPhone(phone)} for ${purpose}`);
  }

  /**
   * Verify OTP code
   */
  async verifyOtp(
    phone: string,
    code: string,
    purpose: 'SIGNUP' | 'LOGIN' = 'SIGNUP',
  ): Promise<boolean> {
    const otpKey = `otp:${phone}:${purpose}`;
    const attemptsKey = `otp:attempts:${phone}:${purpose}`;

    // Check attempts
    const attempts = parseInt(await this.redis.get(attemptsKey) || '0');
    
    if (attempts >= this.MAX_ATTEMPTS) {
      await this.redis.del(otpKey, attemptsKey);
      throw new BadRequestException(
        'Too many failed attempts. Please request a new OTP.',
      );
    }

    // Get stored OTP
    const storedOtp = await this.redis.get(otpKey);
    
    if (!storedOtp) {
      throw new BadRequestException('OTP expired or not found. Please request a new one.');
    }

    // Verify OTP
    if (storedOtp !== code) {
      // Increment attempts
      await this.redis.incr(attemptsKey);
      
      const remainingAttempts = this.MAX_ATTEMPTS - attempts - 1;
      throw new BadRequestException(
        `Invalid OTP. ${remainingAttempts} attempt(s) remaining.`,
      );
    }

    // OTP is valid - clean up
    await this.redis.del(otpKey, attemptsKey);
    
    this.logger.log(`OTP verified for ${this.maskPhone(phone)}`);
    return true;
  }

  /**
   * Generate random 6-digit OTP
   */
  private generateOtp(): string {
    return crypto.randomInt(100000, 999999).toString();
  }

  /**
   * Send OTP via SMS (using MTN SMS or Africa's Talking)
   */
  private async sendSms(phone: string, otp: string, purpose: string): Promise<void> {
    const message = this.buildSmsMessage(otp, purpose);
    
    // TODO: Integrate with MTN SMS API or Africa's Talking
    // For now, log the OTP (REMOVE IN PRODUCTION)
    if (this.config.get('NODE_ENV') !== 'production') {
      this.logger.debug(`[DEV MODE] OTP for ${phone}: ${otp}`);
    }
    
    // Production SMS integration
    const smsProvider = this.config.get('SMS_PROVIDER');
    
    if (smsProvider === 'africas_talking') {
      await this.sendViaAfricasTalking(phone, message);
    } else if (smsProvider === 'twilio') {
      await this.sendViaTwilio(phone, message);
    } else {
      this.logger.warn('No SMS provider configured. OTP not sent.');
    }
  }

  /**
   * Send SMS via Africa's Talking
   */
  private async sendViaAfricasTalking(phone: string, message: string): Promise<void> {
    const apiKey = this.config.get('AFRICAS_TALKING_API_KEY');
    const username = this.config.get('AFRICAS_TALKING_USERNAME');
    
    if (!apiKey || !username) {
      this.logger.warn('Africa\'s Talking credentials not configured');
      return;
    }

    try {
      const response = await fetch('https://api.africastalking.com/version1/messaging', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
          'apiKey': apiKey,
        },
        body: new URLSearchParams({
          username,
          to: phone,
          message,
        }),
      });

      if (!response.ok) {
        throw new Error(`SMS send failed: ${response.statusText}`);
      }

      this.logger.log(`SMS sent via Africa's Talking to ${this.maskPhone(phone)}`);
    } catch (error) {
      this.logger.error(`Failed to send SMS via Africa's Talking: ${error.message}`);
      throw new BadRequestException('Failed to send OTP. Please try again.');
    }
  }

  /**
   * Send SMS via Twilio
   */
  private async sendViaTwilio(phone: string, message: string): Promise<void> {
    const accountSid = this.config.get('TWILIO_ACCOUNT_SID');
    const authToken = this.config.get('TWILIO_AUTH_TOKEN');
    const fromNumber = this.config.get('TWILIO_PHONE_NUMBER');
    
    if (!accountSid || !authToken || !fromNumber) {
      this.logger.warn('Twilio credentials not configured');
      return;
    }

    try {
      const auth = Buffer.from(`${accountSid}:${authToken}`).toString('base64');
      
      const response = await fetch(
        `https://api.twilio.com/2010-04-01/Accounts/${accountSid}/Messages.json`,
        {
          method: 'POST',
          headers: {
            'Authorization': `Basic ${auth}`,
            'Content-Type': 'application/x-www-form-urlencoded',
          },
          body: new URLSearchParams({
            To: phone,
            From: fromNumber,
            Body: message,
          }),
        },
      );

      if (!response.ok) {
        throw new Error(`SMS send failed: ${response.statusText}`);
      }

      this.logger.log(`SMS sent via Twilio to ${this.maskPhone(phone)}`);
    } catch (error) {
      this.logger.error(`Failed to send SMS via Twilio: ${error.message}`);
      throw new BadRequestException('Failed to send OTP. Please try again.');
    }
  }

  /**
   * Build SMS message
   */
  private buildSmsMessage(otp: string, purpose: string): string {
    const action = purpose === 'SIGNUP' ? 'sign up' : 'log in';
    return `Your Kora verification code is: ${otp}. Valid for 5 minutes. Do not share this code.`;
  }

  /**
   * Mask phone number for logging
   */
  private maskPhone(phone: string): string {
    if (phone.length < 6) return '***';
    return phone.slice(0, 3) + '****' + phone.slice(-4);
  }

  /**
   * Check if OTP exists (for testing/debugging)
   */
  async hasActiveOtp(phone: string, purpose: 'SIGNUP' | 'LOGIN'): Promise<boolean> {
    const otpKey = `otp:${phone}:${purpose}`;
    const exists = await this.redis.exists(otpKey);
    return exists === 1;
  }
}