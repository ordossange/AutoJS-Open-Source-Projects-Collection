import { PrismaClient } from '@prisma/client';
import * as argon2 from 'argon2';

const prisma = new PrismaClient();

export class UserFactory {
  static async create(overrides: Partial<any> = {}) {
    const hashedPassword = await argon2.hash('TestPassword123!');

    return prisma.user.create({
      data: {
        email: overrides.email || `test${Date.now()}@example.com`,
        phone:
          overrides.phone ||
          `+233${Math.floor(200000000 + Math.random() * 99999999)}`,
        firstName: overrides.firstName || 'Test',
        lastName: overrides.lastName || 'User',
        password: hashedPassword,
        role: overrides.role || 'BUYER',
        status: overrides.status || 'ACTIVE',
        kycStatus: overrides.kycStatus || 'NOT_STARTED',
        ...overrides,
      },
    });
  }

  static async createWithAccount(overrides: Partial<any> = {}) {
    const user = await this.create(overrides);

    await prisma.account.create({
      data: {
        code: `WALLET_USER_${user.id}`,
        name: `${user.firstName} ${user.lastName} Wallet`,
        type: 'ASSET',
        currency: 'GHS',
        userId: user.id,
      },
    });

    return user;
  }

  static async createKYCApproved(overrides: Partial<any> = {}) {
    return this.createWithAccount({
      kycStatus: 'APPROVED',
      kycCompletedAt: new Date(),
      status: 'ACTIVE',
      ...overrides,
    });
  }
}
