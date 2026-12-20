import { Controller, Post, Body, Logger, HttpCode } from '@nestjs/common';
import { ApiTags, ApiOperation } from '@nestjs/swagger';
import { EscrowService } from '../escrow/escrow.service';

interface MTNWebhookPayload {
  status: 'SUCCESSFUL' | 'FAILED';
  externalId: string;
  amount: number;
  currency: string;
  financialTransactionId: string;
}

@ApiTags('webhooks')
@Controller('webhooks/momo/mtn-direct')
export class MtnDirectWebhookController {
  private readonly logger = new Logger(MtnDirectWebhookController.name);

  constructor(private readonly escrowService: EscrowService) {}

  /**
   * MTN webhook for direct escrow payments
   * Handles both funding (ESC-xxx) and releases (REL-xxx)
   */
  @Post()
  @HttpCode(200)
  @ApiOperation({ summary: 'MTN webhook for direct escrow transactions' })
  async handleMtnDirectWebhook(@Body() payload: MTNWebhookPayload) {
    this.logger.log('MTN direct webhook received', {
        externalId: payload.externalId,
        status: payload.status,
    });

    try {
        // Check if this is escrow funding (ESC-xxx)
        if (payload.externalId && payload.externalId.startsWith('ESC-')) {
        // Extract just the prefix, not the full escrowId
        // We'll search by reference prefix instead
        await this.escrowService.processDirectFundingWebhook(
            payload.externalId, // Pass full reference
            payload.status,
            payload.financialTransactionId,
        );
        }
      // Check if this is escrow release (REL-xxx)
      else if (payload.externalId && payload.externalId.startsWith('REL-')) {
        this.logger.log('Disbursement confirmed', {
          externalId: payload.externalId,
          status: payload.status,
        });
        // Disbursement confirmation - just log (money already moved)
      }
      // Unknown format
      else {
        this.logger.warn('Unknown webhook externalId format', {
          externalId: payload.externalId,
        });
      }

      return {
        status: 'success',
        message: 'Webhook processed',
      };
    } catch (error) {
      this.logger.error('Webhook processing failed', {
        error: error.message,
        externalId: payload.externalId,
      });

      // Return 200 to prevent MTN from retrying
      return {
        status: 'error',
        message: 'Webhook processing failed',
      };
    }
  }
}