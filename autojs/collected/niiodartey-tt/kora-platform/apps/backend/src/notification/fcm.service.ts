import { Injectable, Logger } from '@nestjs/common';
import { ConfigService } from '@nestjs/config';
import * as admin from 'firebase-admin';
import { PrismaService } from '../prisma/prisma.service';

export interface PushNotification {
  title: string;
  body: string;
  data?: Record<string, string>;
  imageUrl?: string;
}

@Injectable()
export class FcmService {
  private readonly logger = new Logger(FcmService.name);
  private firebaseApp: admin.app.App;

  constructor(
    private config: ConfigService,
    private prisma: PrismaService,
  ) {
    this.initializeFirebase();
  }

  private initializeFirebase() {
    try {
      const serviceAccount = JSON.parse(
        this.config.get('FIREBASE_SERVICE_ACCOUNT_JSON') || '{}',
      );

      this.firebaseApp = admin.initializeApp({
        credential: admin.credential.cert(serviceAccount),
      });

      this.logger.log('Firebase initialized successfully');
    } catch (error) {
      this.logger.error('Failed to initialize Firebase:', error.message);
    }
  }

  /**
   * Send notification to single device
   */
  async sendToDevice(
    deviceToken: string,
    notification: PushNotification,
  ): Promise<boolean> {
    try {
      const message: admin.messaging.Message = {
        token: deviceToken,
        notification: {
          title: notification.title,
          body: notification.body,
          imageUrl: notification.imageUrl,
        },
        data: notification.data,
        android: {
          priority: 'high',
          notification: {
            sound: 'default',
            channelId: 'kora_notifications',
          },
        },
        apns: {
          payload: {
            aps: {
              sound: 'default',
              badge: 1,
            },
          },
        },
      };

      const response = await admin.messaging().send(message);
      this.logger.log(`Notification sent successfully: ${response}`);
      return true;
    } catch (error) {
      this.logger.error(`FCM error: ${error.message}`);
      
      // Invalid token - remove from database
      if (error.code === 'messaging/invalid-registration-token' ||
          error.code === 'messaging/registration-token-not-registered') {
        await this.removeDeviceToken(deviceToken);
      }
      
      return false;
    }
  }

  /**
   * Send notification to user (all their devices)
   */
  async sendToUser(
    userId: string,
    notification: PushNotification,
  ): Promise<number> {
    const devices = await this.prisma.deviceToken.findMany({
      where: { userId, isActive: true },
    });

    if (devices.length === 0) {
      this.logger.warn(`No active devices for user ${userId}`);
      return 0;
    }

    let successCount = 0;

    for (const device of devices) {
      const sent = await this.sendToDevice(device.token, notification);
      if (sent) successCount++;
    }

    return successCount;
  }

  /**
   * Send notification to multiple users
   */
  async sendToUsers(
    userIds: string[],
    notification: PushNotification,
  ): Promise<number> {
    let totalSent = 0;

    for (const userId of userIds) {
      const sent = await this.sendToUser(userId, notification);
      totalSent += sent;
    }

    return totalSent;
  }

  /**
   * Send notification to topic subscribers
   */
  async sendToTopic(
    topic: string,
    notification: PushNotification,
  ): Promise<boolean> {
    try {
      const message: admin.messaging.Message = {
        topic,
        notification: {
          title: notification.title,
          body: notification.body,
          imageUrl: notification.imageUrl,
        },
        data: notification.data,
      };

      const response = await admin.messaging().send(message);
      this.logger.log(`Topic notification sent: ${response}`);
      return true;
    } catch (error) {
      this.logger.error(`Topic notification error: ${error.message}`);
      return false;
    }
  }

  /**
   * Register device token
   */
  async registerDeviceToken(
    userId: string,
    token: string,
    deviceInfo?: {
      platform: string;
      model?: string;
      appVersion?: string;
    },
  ): Promise<void> {
    // Check if token already exists
    const existing = await this.prisma.deviceToken.findUnique({
      where: { token },
    });

    if (existing) {
      // Update if belongs to different user
      if (existing.userId !== userId) {
        await this.prisma.deviceToken.update({
          where: { token },
          data: {
            userId,
            platform: deviceInfo?.platform,
            model: deviceInfo?.model,
            appVersion: deviceInfo?.appVersion,
            lastUsedAt: new Date(),
          },
        });
      } else {
        // Just update last used
        await this.prisma.deviceToken.update({
          where: { token },
          data: { lastUsedAt: new Date() },
        });
      }
    } else {
      // Create new token
      await this.prisma.deviceToken.create({
        data: {
          userId,
          token,
          platform: deviceInfo?.platform || 'unknown',
          model: deviceInfo?.model,
          appVersion: deviceInfo?.appVersion,
          isActive: true,
        },
      });
    }

    this.logger.log(`Device token registered for user ${userId}`);
  }

  /**
   * Remove device token
   */
  async removeDeviceToken(token: string): Promise<void> {
    await this.prisma.deviceToken.updateMany({
      where: { token },
      data: { isActive: false },
    });
  }

  /**
   * Subscribe device to topic
   */
  async subscribeToTopic(token: string, topic: string): Promise<boolean> {
    try {
      await admin.messaging().subscribeToTopic([token], topic);
      this.logger.log(`Device subscribed to topic: ${topic}`);
      return true;
    } catch (error) {
      this.logger.error(`Topic subscription error: ${error.message}`);
      return false;
    }
  }

  /**
   * Unsubscribe device from topic
   */
  async unsubscribeFromTopic(token: string, topic: string): Promise<boolean> {
    try {
      await admin.messaging().unsubscribeFromTopic([token], topic);
      this.logger.log(`Device unsubscribed from topic: ${topic}`);
      return true;
    } catch (error) {
      this.logger.error(`Topic unsubscription error: ${error.message}`);
      return false;
    }
  }

  // Predefined notification templates
  async sendTripAcceptedNotification(userId: string, tripId: string, riderName: string) {
    return this.sendToUser(userId, {
      title: 'Trip Accepted!',
      body: `${riderName} accepted your delivery request`,
      data: { type: 'TRIP_ACCEPTED', tripId },
    });
  }

  async sendTripPickedUpNotification(userId: string, tripId: string) {
    return this.sendToUser(userId, {
      title: 'Item Picked Up',
      body: 'Rider has picked up your item and is on the way',
      data: { type: 'TRIP_PICKED_UP', tripId },
    });
  }

  async sendTripDeliveredNotification(userId: string, tripId: string, code: string) {
    return this.sendToUser(userId, {
      title: 'Item Delivered',
      body: `Your item has arrived! Confirmation code: ${code}`,
      data: { type: 'TRIP_DELIVERED', tripId, code },
    });
  }

  async sendTripCompletedNotification(userId: string, tripId: string) {
    return this.sendToUser(userId, {
      title: 'Trip Completed',
      body: 'Funds have been released to the seller',
      data: { type: 'TRIP_COMPLETED', tripId },
    });
  }

  async sendDisputeOpenedNotification(userId: string, disputeId: string) {
    return this.sendToUser(userId, {
      title: 'Dispute Opened',
      body: 'A dispute has been opened for your transaction',
      data: { type: 'DISPUTE_OPENED', disputeId },
    });
  }

  async sendDisputeResolvedNotification(
    userId: string,
    disputeId: string,
    resolution: string,
  ) {
    return this.sendToUser(userId, {
      title: 'Dispute Resolved',
      body: `Your dispute has been resolved: ${resolution}`,
      data: { type: 'DISPUTE_RESOLVED', disputeId, resolution },
    });
  }
}