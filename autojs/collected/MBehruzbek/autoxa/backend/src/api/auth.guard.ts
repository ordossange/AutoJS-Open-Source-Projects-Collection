import { CanActivate, ExecutionContext, Injectable, UnauthorizedException } from '@nestjs/common';
import * as crypto from 'crypto';

@Injectable()
export class TelegramAuthGuard implements CanActivate {
  canActivate(context: ExecutionContext): boolean {
    const request = context.switchToHttp().getRequest();
    const initData = request.headers['x-telegram-init-data'];
    
    // Admin access via internal API key for development/bot usage
    const internalKey = request.headers['x-internal-api-key'];
    if (internalKey && internalKey === process.env.INTERNAL_API_KEY) {
      return true;
    }

    if (!initData) {
      throw new UnauthorizedException('InitData is missing');
    }

    const botToken = process.env.BOT_TOKEN;
    if (!botToken) {
      throw new UnauthorizedException('Bot token not configured');
    }

    if (!this.validateInitData(initData, botToken)) {
      throw new UnauthorizedException('Invalid initData');
    }

    // Extract user for later usage
    const urlParams = new URLSearchParams(initData);
    const userStr = urlParams.get('user');
    if (userStr) {
      request.user = JSON.parse(userStr);
    }

    return true;
  }

  private validateInitData(initData: string, botToken: string): boolean {
    try {
      const urlParams = new URLSearchParams(initData);
      const hash = urlParams.get('hash');
      urlParams.delete('hash');

      const keys = Array.from(urlParams.keys());
      keys.sort();

      const dataCheckString = keys.map(key => `${key}=${urlParams.get(key)}`).join('\n');
      
      const secretKey = crypto.createHmac('sha256', 'WebAppData').update(botToken).digest();
      const calculatedHash = crypto.createHmac('sha256', secretKey).update(dataCheckString).digest('hex');

      return calculatedHash === hash;
    } catch (e) {
      return false;
    }
  }
}
