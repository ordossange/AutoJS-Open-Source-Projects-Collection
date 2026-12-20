import { Injectable, Logger } from '@nestjs/common';
import { OnEvent } from '@nestjs/event-emitter';
import { PrismaService } from '../prisma/prisma.service';

interface TripPickedUpEvent {
  tripId: string;
  escrowId: string;
  buyerId: string;
  sellerId: string;
}

interface TripDeliveredEvent {
  tripId: string;
  escrowId: string;
  buyerId: string;
  autoReleaseAt: Date;
  buyerConfirmCode: string;
}

interface TripAutoReleaseWarningEvent {
  tripId: string;
  escrowId: string;
  buyerId: string;
  hoursRemaining: number;
  autoReleaseAt: Date;
}

interface TripAutoReleasedEvent {
  tripId: string;
  escrowId: string;
  buyerId: string;
  sellerId: string;
}

interface TripBuyerConfirmedEvent {
  tripId: string;
  escrowId: string;
  sellerId: string;
}

@Injectable()
export class NotificationService {
  private readonly logger = new Logger(NotificationService.name);

  constructor(private prisma: PrismaService) {}

  /**
   * Handle trip pickup event
   */
  @OnEvent('trip.picked_up')
  async handlePickup(payload: TripPickedUpEvent) {
    const { buyerId, sellerId, escrowId, tripId } = payload;

    // Send push notification to buyer
    await this.sendPush(buyerId, {
      title: 'Package Picked Up',
      body: 'Rider has collected your item. Track delivery in real-time.',
      data: { 
        type: 'TRIP_PICKUP', 
        escrowId,
        tripId,
      },
    });

    // Send notification to seller
    await this.sendPush(sellerId, {
      title: 'Package Collected',
      body: 'Rider has picked up the item from you.',
      data: { 
        type: 'TRIP_PICKUP', 
        escrowId,
        tripId,
      },
    });

    this.logger.log(`Pickup notifications sent for trip ${tripId}`);
  }

  /**
   * Handle trip delivery event
   */
  @OnEvent('trip.delivered')
  async handleDelivery(payload: TripDeliveredEvent) {
    const { buyerId, autoReleaseAt, buyerConfirmCode, escrowId, tripId } = payload;

    // Send push notification to buyer
    await this.sendPush(buyerId, {
      title: 'Package Delivered!',
      body: `Confirm receipt with code: ${buyerConfirmCode}. Auto-release in 24h if not confirmed.`,
      data: { 
        type: 'TRIP_DELIVERED', 
        autoReleaseAt: autoReleaseAt.toISOString(),
        buyerConfirmCode,
        escrowId,
        tripId,
      },
    });

    this.logger.log(`Delivery notification sent to buyer ${buyerId}`);
  }

  /**
   * Handle auto-release warning (2h before)
   */
  @OnEvent('trip.auto_release_warning')
  async handleAutoReleaseWarning(payload: TripAutoReleaseWarningEvent) {
    const { buyerId, hoursRemaining, escrowId, tripId } = payload;

    await this.sendPush(buyerId, {
      title: '⚠️ Confirm Delivery Soon',
      body: `Funds will auto-release to seller in ${hoursRemaining} hours if you don't confirm receipt.`,
      data: { 
        type: 'AUTO_RELEASE_WARNING',
        hoursRemaining: hoursRemaining.toString(),
        escrowId,
        tripId,
      },
    });

    this.logger.log(`Auto-release warning sent to buyer ${buyerId} (${hoursRemaining}h remaining)`);
  }

  /**
   * Handle auto-release completion
   */
  @OnEvent('trip.auto_released')
  async handleAutoRelease(payload: TripAutoReleasedEvent) {
    const { buyerId, sellerId, escrowId, tripId } = payload;

    // Notify buyer
    await this.sendPush(buyerId, {
      title: 'Funds Released',
      body: 'Payment has been automatically released to seller after 24h timeout.',
      data: { 
        type: 'AUTO_RELEASE_COMPLETE',
        escrowId,
        tripId,
      },
    });

    // Notify seller
    await this.sendPush(sellerId, {
      title: 'Payment Received',
      body: 'Funds have been automatically released to your account.',
      data: { 
        type: 'AUTO_RELEASE_COMPLETE',
        escrowId,
        tripId,
      },
    });

    this.logger.log(`Auto-release notifications sent for trip ${tripId}`);
  }

  /**
   * Handle buyer confirmation
   */
  @OnEvent('trip.buyer_confirmed')
  async handleBuyerConfirmed(payload: TripBuyerConfirmedEvent) {
    const { sellerId, escrowId, tripId } = payload;

    // Notify seller
    await this.sendPush(sellerId, {
      title: 'Delivery Confirmed',
      body: 'Buyer has confirmed receipt. Funds are being released.',
      data: { 
        type: 'BUYER_CONFIRMED',
        escrowId,
        tripId,
      },
    });

    this.logger.log(`Buyer confirmation notification sent to seller ${sellerId}`);
  }

  /**
   * Send push notification
   * 
   * TODO: Implement actual push notification service (FCM/APNS)
   * For now, storing in database
   */
  private async sendPush(userId: string, notification: {
    title: string;
    body: string;
    data: Record<string, any>;
  }) {
    try {
      // Store in database (without metadata - not in schema)
      await this.prisma.notification.create({
        data: {
          userId,
          type: 'PUSH', // NotificationType enum value
          channel: 'MOBILE',
          title: notification.title,
          body: notification.body,
          data: notification.data, // This is allowed (it's Json type)
          status: 'PENDING',
        },
      });

      // TODO: Integrate with FCM/APNS
      // await this.fcm.send(userId, notification);

      this.logger.debug(`Notification stored for user ${userId}: ${notification.title}`);
    } catch (error) {
      this.logger.error(`Failed to send notification to ${userId}: ${error.message}`, error.stack);
    }
  }

  /**
   * ✅ NEW METHOD: Send critical alerts for reconciliation failures
   * Integrates with email/Slack/PagerDuty for ops team notifications
   */
  async sendAlert(alert: {
    type: 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';
    subject: string;
    message: string;
    metadata?: any;
  }): Promise<void> {
    this.logger.log(`Sending ${alert.type} alert: ${alert.subject}`);

    try {
      // ✅ Send email notification
      await this.sendEmail({
        to: process.env.OPS_TEAM_EMAIL || 'ops@yourdomain.com',
        subject: alert.subject,
        body: `
          <h2>${alert.subject}</h2>
          <p>${alert.message}</p>
          ${alert.metadata ? `<pre>${JSON.stringify(alert.metadata, null, 2)}</pre>` : ''}
          <p><strong>Time:</strong> ${new Date().toISOString()}</p>
        `,
      });

      // ✅ Send Slack notification for HIGH/CRITICAL alerts
      if (alert.type === 'HIGH' || alert.type === 'CRITICAL') {
        await this.sendSlackAlert(alert);
      }

      // ✅ Send PagerDuty for CRITICAL alerts
      if (alert.type === 'CRITICAL') {
        await this.sendPagerDutyAlert(alert);
      }

      this.logger.log(`Alert sent successfully: ${alert.subject}`);
    } catch (error) {
      this.logger.error('Failed to send alert', {
        error: error.message,
        alert: alert.subject,
      });
      // Don't throw - alerting failures shouldn't break reconciliation
    }
  }

  /**
   * ✅ HELPER: Send Slack notification
   */
  private async sendSlackAlert(alert: any): Promise<void> {
    const slackWebhookUrl = process.env.SLACK_WEBHOOK_URL;
    
    if (!slackWebhookUrl) {
      this.logger.warn('SLACK_WEBHOOK_URL not configured');
      return;
    }

    try {
      await fetch(slackWebhookUrl, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          text: alert.subject,
          blocks: [
            {
              type: 'section',
              text: {
                type: 'mrkdwn',
                text: `*${alert.subject}*\n${alert.message}`,
              },
            },
            {
              type: 'context',
              elements: [
                {
                  type: 'mrkdwn',
                  text: `Severity: *${alert.type}* | Time: ${new Date().toISOString()}`,
                },
              ],
            },
          ],
        }),
      });
    } catch (error) {
      this.logger.error('Slack notification failed', error);
    }
  }

  /**
   * ✅ HELPER: Send PagerDuty alert
   */
  private async sendPagerDutyAlert(alert: any): Promise<void> {
    const pagerDutyKey = process.env.PAGERDUTY_INTEGRATION_KEY;
    
    if (!pagerDutyKey) {
      this.logger.warn('PAGERDUTY_INTEGRATION_KEY not configured');
      return;
    }

    try {
      await fetch('https://events.pagerduty.com/v2/enqueue', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          routing_key: pagerDutyKey,
          event_action: 'trigger',
          payload: {
            summary: alert.subject,
            severity: 'critical',
            source: 'Kora Reconciliation Service',
            custom_details: alert.metadata,
          },
        }),
      });
    } catch (error) {
      this.logger.error('PagerDuty notification failed', error);
    }
  }

  /**
   * ✅ HELPER: Send email (use existing email service if available)
   */
  private async sendEmail(params: {
    to: string;
    subject: string;
    body: string;
  }): Promise<void> {
    // ✅ TODO: Integrate with your existing email service
    // Example integrations:
    // - AWS SES
    // - SendGrid
    // - Mailgun
    // - Nodemailer
    
    this.logger.log(`Email would be sent to: ${params.to}`);
    // await this.emailService.send(params); // Implement this
  }
}