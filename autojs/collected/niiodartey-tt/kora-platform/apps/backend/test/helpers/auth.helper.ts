import { JwtService } from '@nestjs/jwt';
import { UserFactory } from '../factories/user.factory';

export class AuthHelper {
  static jwtService = new JwtService({
    secret: process.env.JWT_SECRET || 'test-secret',
  });

  static async createAuthenticatedUser() {
    const user = await UserFactory.createKYCApproved();
    const token = await this.generateToken(user.id);

    return { user, token };
  }

  static async generateToken(userId: string) {
    return this.jwtService.signAsync({ sub: userId });
  }

  static authHeader(token: string) {
    return { Authorization: `Bearer ${token}` };
  }
}
