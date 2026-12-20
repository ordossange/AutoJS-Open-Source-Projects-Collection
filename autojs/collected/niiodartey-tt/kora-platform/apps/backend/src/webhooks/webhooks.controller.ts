import { Controller, Post, Body, Headers, Logger } from '@nestjs/common';
import { WebhooksService } from './webhooks.service';
import { maskWebhookPayload } from '../common/utils/mask-pii';

@Controller('webhooks')
export class WebhooksController {
  private readonly logger = new Logger(WebhooksController.name);

  constructor(private webhooksService: WebhooksService) {}

  @Post('momo/mtn')
  async handleMTNWebhook(
    @Body() payload: any,
    @Headers('x-webhook-signature') signature: string,
    @Headers('x-webhook-timestamp') timestamp: string,
  ) {
    this.logger.log('MTN webhook received', {
      event: payload.event || 'payment',
      externalId: payload.externalId || payload.external_id,
      status: payload.status,
      maskedPayload: maskWebhookPayload(payload),
    });

    return this.webhooksService.processMoMoWebhook('MTN', payload);
  }

  @Post('momo/vodafone')
  async handleVodafoneWebhook(
    @Body() payload: any,
    @Headers('x-webhook-signature') signature: string,
    @Headers('x-webhook-timestamp') timestamp: string,
  ) {
    this.logger.log('Vodafone webhook received', {
      event: payload.event || 'payment',
      externalId: payload.externalId || payload.external_id,
      status: payload.status,
      maskedPayload: maskWebhookPayload(payload),
    });

    return this.webhooksService.processMoMoWebhook('VODAFONE', payload);
  }
}