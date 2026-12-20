// apps/backend/src/user/user.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';

@Injectable()
export class UserService {
  constructor(private prisma: PrismaService) {}

  async updateProfile(
    userId: string,
    data: { firstName?: string; lastName?: string; email?: string },
  ) {
    return this.prisma.user.update({
      where: { id: userId },
      data,
      select: {
        id: true,
        firstName: true,
        lastName: true,
        email: true,
        phone: true,
        status: true,
      },
    });
  }

  async updateNotificationSettings(
    userId: string,
    settings: Record<string, boolean>,
  ) {
    // Store in user metadata JSON field or create separate NotificationSettings table
    // For now, returning success - implement based on your schema
    return {
      success: true,
      settings,
    };
  }
}