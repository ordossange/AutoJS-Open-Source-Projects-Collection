// apps/backend/src/notification/notification.controller.ts
import {
  Controller,
  Post,
  Get,
  Delete,
  Body,
  UseGuards,
  HttpCode,
  HttpStatus,
  Param,
  Query,
} from '@nestjs/common';
import { FcmService } from './fcm.service';
import { PrismaService } from '../prisma/prisma.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { CurrentUser } from '../auth/decorators/current-user.decorator';
import { IsString, IsOptional, IsNotEmpty } from 'class-validator';

class RegisterDeviceDto {
  @IsString()
  @IsNotEmpty()
  token: string;

  @IsString()
  @IsNotEmpty()
  platform: string; // 'ios' | 'android'

  @IsString()
  @IsOptional()
  model?: string;

  @IsString()
  @IsOptional()
  appVersion?: string;
}

class RemoveDeviceDto {
  @IsString()
  @IsNotEmpty()
  token: string;
}

class SubscribeTopicDto {
  @IsString()
  @IsNotEmpty()
  token: string;

  @IsString()
  @IsNotEmpty()
  topic: string;
}

@Controller('notifications')
@UseGuards(JwtAuthGuard)
export class NotificationController {
  constructor(
    private fcmService: FcmService,
    private prisma: PrismaService,
  ) {}

  /**
   * Get all notifications for current user
   * GET /notifications
   */
  @Get()
  async getNotifications(
    @CurrentUser() user: { id: string },
    @Query('limit') limit?: string,
    @Query('offset') offset?: string,
  ) {
    const take = limit ? parseInt(limit) : 50;
    const skip = offset ? parseInt(offset) : 0;

    const notifications = await this.prisma.notification.findMany({
      where: { userId: user.id },
      orderBy: { createdAt: 'desc' },
      take,
      skip,
      select: {
        id: true,
        type: true,
        channel: true,
        title: true,
        body: true,
        data: true,
        status: true,
        readAt: true,
        createdAt: true,
      },
    });

    // Map to frontend format
    return notifications.map((n) => ({
      id: n.id,
      type: this.mapNotificationType(n.type, n.data),
      title: n.title,
      body: n.body,
      data: n.data || {},
      read: !!n.readAt,
      createdAt: n.createdAt.toISOString(),
    }));
  }

  /**
   * Get unread counts
   * GET /notifications/unread-counts
   */
  @Get('unread-counts')
  async getUnreadCounts(@CurrentUser() user: { id: string }) {
    // Get total unread notifications
    const totalUnread = await this.prisma.notification.count({
      where: {
        userId: user.id,
        readAt: null,
      },
    });

    // Get unread escrow notifications (filter by data field)
    const allUnreadNotifications = await this.prisma.notification.findMany({
      where: {
        userId: user.id,
        readAt: null,
      },
      select: {
        id: true,
        data: true,
      },
    });

    const escrowUnread = allUnreadNotifications.filter((n) => {
      const data = n.data as any;
      return data?.escrowId || data?.type?.includes('ESCROW');
    }).length;

    // Get unread chat messages per chat
    const chats = await this.prisma.chat.findMany({
      where: {
        participants: {
          has: user.id,
        },
      },
      select: {
        id: true,
        _count: {
          select: {
            messages: {
              where: {
                senderId: { not: user.id },
                readAt: null,
              },
            },
          },
        },
      },
    });

    const chatUnread: Record<string, number> = {};
    chats.forEach((chat) => {
      if (chat._count.messages > 0) {
        chatUnread[chat.id] = chat._count.messages;
      }
    });

    return {
      chat: chatUnread,
      escrow: escrowUnread,
      total: totalUnread,
    };
  }

  /**
   * Mark single notification as read
   * POST /notifications/:id/read
   */
  @Post(':id/read')
  @HttpCode(HttpStatus.OK)
  async markAsRead(
    @CurrentUser() user: { id: string },
    @Param('id') notificationId: string,
  ) {
    await this.prisma.notification.updateMany({
      where: {
        id: notificationId,
        userId: user.id,
        readAt: null,
      },
      data: {
        readAt: new Date(),
        status: 'DELIVERED',
      },
    });

    return { success: true };
  }

  /**
   * Mark all notifications as read
   * POST /notifications/mark-all-read
   */
  @Post('mark-all-read')
  @HttpCode(HttpStatus.OK)
  async markAllAsRead(@CurrentUser() user: { id: string }) {
    await this.prisma.notification.updateMany({
      where: {
        userId: user.id,
        readAt: null,
      },
      data: {
        readAt: new Date(),
        status: 'DELIVERED',
      },
    });

    return { success: true };
  }

  /**
   * Delete notification
   * DELETE /notifications/:id
   */
  @Delete(':id')
  @HttpCode(HttpStatus.OK)
  async deleteNotification(
    @CurrentUser() user: { id: string },
    @Param('id') notificationId: string,
  ) {
    await this.prisma.notification.deleteMany({
      where: {
        id: notificationId,
        userId: user.id,
      },
    });

    return { success: true };
  }

  /**
   * Register device for push notifications
   * POST /notifications/register-device
   */
  @Post('register-device')
  @HttpCode(HttpStatus.OK)
  async registerDevice(
    @CurrentUser() user: { id: string },
    @Body() dto: RegisterDeviceDto,
  ) {
    await this.fcmService.registerDeviceToken(user.id, dto.token, {
      platform: dto.platform,
      model: dto.model,
      appVersion: dto.appVersion,
    });

    return {
      success: true,
      message: 'Device registered for notifications',
    };
  }

  /**
   * Remove device token
   * DELETE /notifications/remove-device
   */
  @Delete('remove-device')
  @HttpCode(HttpStatus.OK)
  async removeDevice(
    @CurrentUser() user: { id: string },
    @Body() dto: RemoveDeviceDto,
  ) {
    await this.fcmService.removeDeviceToken(dto.token);

    return {
      success: true,
      message: 'Device removed from notifications',
    };
  }

  /**
   * Subscribe to topic
   * POST /notifications/subscribe-topic
   */
  @Post('subscribe-topic')
  @HttpCode(HttpStatus.OK)
  async subscribeTopic(@Body() dto: SubscribeTopicDto) {
    const success = await this.fcmService.subscribeToTopic(dto.token, dto.topic);

    return {
      success,
      message: success
        ? `Subscribed to topic: ${dto.topic}`
        : 'Failed to subscribe',
    };
  }

  /**
   * Unsubscribe from topic
   * POST /notifications/unsubscribe-topic
   */
  @Post('unsubscribe-topic')
  @HttpCode(HttpStatus.OK)
  async unsubscribeTopic(@Body() dto: SubscribeTopicDto) {
    const success = await this.fcmService.unsubscribeFromTopic(
      dto.token,
      dto.topic,
    );

    return {
      success,
      message: success
        ? `Unsubscribed from topic: ${dto.topic}`
        : 'Failed to unsubscribe',
    };
  }

  /**
   * Helper to map notification type to frontend format
   */
  private mapNotificationType(type: string, data: any): string {
    const dataObj = data as Record<string, any> || {};
    
    if (dataObj.chatId) return 'chat';
    if (dataObj.escrowId) return 'escrow';
    if (type === 'PUSH') return 'system';
    if (type.includes('PAYMENT')) return 'payment';
    
    return 'system';
  }
}