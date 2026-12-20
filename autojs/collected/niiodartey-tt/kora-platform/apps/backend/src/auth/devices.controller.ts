// apps/backend/src/auth/devices.controller.ts
import {
    Controller,
    Get,
    Delete,
    Param,
    UseGuards,
    HttpCode,
    HttpStatus,
  } from '@nestjs/common';
  import { PrismaService } from '../prisma/prisma.service';
  import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
  import { CurrentUser } from '../common/decorators/current-user.decorator';
  
  @Controller('auth/devices')
  @UseGuards(JwtAuthGuard)
  export class DevicesController {
    constructor(private prisma: PrismaService) {}
  
    @Get()
    async getDevices(@CurrentUser() user: { id: string }) {
      const devices = await this.prisma.device.findMany({
        where: { userId: user.id },
        select: {
          id: true,
          deviceName: true,
          deviceType: true,
          lastSeenAt: true,
          createdAt: true,
          sessions: {
            where: {
              expiresAt: { gt: new Date() },
            },
            select: {
              id: true,
            },
            take: 1,
          },
        },
        orderBy: { lastSeenAt: 'desc' },
      });
  
      return devices.map((d) => ({
        id: d.id,
        name: d.deviceName || 'Unknown Device',
        type: d.deviceType || 'Unknown',
        lastActive: this.formatLastActive(d.lastSeenAt),
        isCurrent: d.sessions.length > 0,
      }));
    }
  
    @Delete(':id')
    @HttpCode(HttpStatus.OK)
    async removeDevice(
      @CurrentUser() user: { id: string },
      @Param('id') deviceId: string,
    ) {
      // Delete all sessions for this device
      await this.prisma.session.deleteMany({
        where: {
          deviceId,
          userId: user.id,
        },
      });
  
      // Optionally delete the device itself
      await this.prisma.device.deleteMany({
        where: {
          id: deviceId,
          userId: user.id,
        },
      });
  
      return { success: true };
    }
  
    private formatLastActive(date: Date): string {
      const now = new Date();
      const diff = now.getTime() - date.getTime();
      const minutes = Math.floor(diff / 60000);
      const hours = Math.floor(minutes / 60);
      const days = Math.floor(hours / 24);
  
      if (minutes < 5) return 'Active now';
      if (minutes < 60) return `${minutes}m ago`;
      if (hours < 24) return `${hours}h ago`;
      if (days === 1) return 'Yesterday';
      return `${days}d ago`;
    }
  }