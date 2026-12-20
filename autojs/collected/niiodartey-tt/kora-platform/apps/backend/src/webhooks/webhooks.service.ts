import {
  Injectable,
  Logger,
  forwardRef,
  Inject,
  InternalServerErrorException,
  NotFoundException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { PaymentService } from '../payment/payment.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import { PaymentStatus } from '@prisma/client';
import { maskWebhookPayload } from '../common/utils/mask-pii';
import { WithdrawalService } from '../withdrawal/withdrawal.service';
import { Decimal } from '@prisma/client/runtime/library';

@Injectable()
export class WebhooksService {
  private readonly logger = new Logger(WebhooksService.name);

  constructor(
    private prisma: PrismaService,
    @Inject(forwardRef(() => PaymentService))
    private paymentService: PaymentService,
    @Inject(forwardRef(() => WithdrawalService))
    private withdrawalService: WithdrawalService,
    @InjectRedis() private redis: Redis,
  ) {}

  async processMoMoWebhook(provider: string, payload: any) {
    const externalId =
      payload.externalId ||
      payload.external_id ||
      payload.merchantTransactionId;
    const rawReference =
      payload.referenceId || payload.reference || payload.transactionId;
    const event = payload.event || 'payment';

    const reference =
      rawReference && rawReference !== 'null' && rawReference !== 'undefined'
        ? rawReference
        : undefined;

    if (!externalId) {
      this.logger.error('Webhook missing externalId', {
        provider,
        payload: maskWebhookPayload(payload),
      });
      return { status: 'error', message: 'Missing externalId' };
    }

    const idempotencyKey = `webhook:${provider}:${externalId}`;

    const luaScript = `
      if redis.call("exists", KEYS[1]) == 1 then
        return 0
      else
        redis.call("setex", KEYS[1], ARGV[1], "1")
        return 1
      end
    `;

    let allowed: number;
    try {
      allowed = (await this.redis.eval(
        luaScript,
        1,
        idempotencyKey,
        86400,
      )) as number;
    } catch (error) {
      this.logger.error('Redis Lua script failed for idempotency check', {
        error: error instanceof Error ? error.message : String(error),
        provider,
        externalId,
        idempotencyKey,
      });
      throw new InternalServerErrorException(
        'Idempotency check failed - webhook cannot be processed',
      );
    }

    if (allowed === 0) {
      this.logger.warn('Webhook rejected by Redis idempotency check', {
        provider,
        externalId,
        idempotencyKey,
      });
      return { status: 'already_processed', message: 'Webhook already handled' };
    }

    this.logger.log('Webhook processing started (Redis check passed)', {
      provider,
      externalId,
      event,
      reference,
    });

    try {
      const status = this.mapWebhookStatus(payload);

      if (
        event === 'withdrawal.success' ||
        event === 'payout.successful' ||
        event === 'payout.failed' ||
        event === 'withdrawal.failed'
      ) {
        const withdrawal = await this.prisma.withdrawal.findUnique({
          where: { id: externalId },
          include: { user: true },
        });

        if (!withdrawal) {
          this.logger.warn('Withdrawal not found for webhook', {
            provider,
            externalId,
            reference,
          });
          return {
            status: 'not_found',
            message: 'Withdrawal not found - webhook discarded',
          };
        }

        // ✅ FIX: Create webhook event FIRST as idempotency gate
        // Generate a deterministic providerReference using ALL possible provider identifiers
        const providerReference = 
          reference || 
          payload.transactionId || 
          payload.referenceId || 
          payload.externalId || 
          withdrawal.id;

        let webhookEvent;
        try {
          webhookEvent = await this.prisma.withdrawalWebhookEvent.create({
            data: {
              withdrawalId: withdrawal.id,
              provider,
              providerReference: providerReference,
              eventType: event,
              status: status,
              rawPayload: payload,
              headers: {},
              amount: payload.amount ? new Decimal(payload.amount) : null,
            },
          });

          this.logger.log('Webhook event created successfully', {
            webhookEventId: webhookEvent.id,
            withdrawalId: withdrawal.id,
            provider,
            externalId,
            status,
            providerReference,
          });
        } catch (dbError: any) {
          if (
            dbError.code === 'P2002' ||
            dbError.message?.includes('Unique constraint')
          ) {
            this.logger.warn('Webhook already processed (database idempotency check)', {
              provider,
              externalId,
              reference,
              withdrawalId: withdrawal.id,
              errorCode: dbError.code,
              providerReference,
            });
            return {
              status: 'already_processed',
              message: 'Webhook already processed (database check)',
            };
          }

          this.logger.error('Failed to create webhook event', {
            provider,
            externalId,
            withdrawalId: withdrawal.id,
            errorCode: dbError.code,
            errorMessage: dbError.message,
          });
          throw dbError;
        }

        // ✅ Only proceed if webhook event was successfully created above
        if (status === PaymentStatus.COMPLETED) {
          if (withdrawal.status === 'COMPLETED') {
            this.logger.warn('Withdrawal already completed - skipping', {
              withdrawalId: withdrawal.id,
              currentStatus: withdrawal.status,
              provider,
              externalId,
            });
            return {
              status: 'already_completed',
              message: 'Withdrawal already in completed state',
            };
          }

          await this.withdrawalService.completeWithdrawal(withdrawal.id);
          
          this.logger.log('Withdrawal completed successfully', {
            withdrawalId: withdrawal.id,
            webhookEventId: webhookEvent.id,
            provider,
            externalId,
          });
        } else if (status === PaymentStatus.FAILED) {
          if (withdrawal.status === 'FAILED' || withdrawal.status === 'COMPLETED') {
            this.logger.warn('Withdrawal already in terminal state - skipping', {
              withdrawalId: withdrawal.id,
              currentStatus: withdrawal.status,
              provider,
              externalId,
            });
            return {
              status: 'already_terminal',
              message: 'Withdrawal already in terminal state',
            };
          }

          const reason = payload.reason || 'Provider rejected payout';
          await this.withdrawalService.failWithdrawal(withdrawal.id, reason);
          
          this.logger.log('Withdrawal failed successfully', {
            withdrawalId: withdrawal.id,
            webhookEventId: webhookEvent.id,
            provider,
            externalId,
            reason,
          });
        }

        return { status: 'success', message: 'Withdrawal webhook processed' };
      }

      const payment = await this.prisma.payment.findFirst({
        where: {
          OR: [
            { id: externalId },
            { reference: reference },
            { providerReference: reference },
          ],
        },
      });

      if (!payment) {
        this.logger.warn('Payment not found for webhook', {
          provider,
          externalId,
          reference,
        });
        return {
          status: 'not_found',
          message: 'Payment not found - webhook discarded',
        };
      }

      try {
        await this.prisma.webhookLog.create({
          data: {
            provider,
            event,
            payload: maskWebhookPayload(payload),
            headers: {},
            isVerified: true,
            status: 'PENDING',
            externalId: externalId,
          },
        });
      } catch (dbError: any) {
        if (dbError.code === 'P2002') {
          this.logger.warn('Payment webhook already processed', {
            provider,
            externalId,
            reference,
            paymentId: payment.id,
          });
          return {
            status: 'already_processed',
            message: 'Payment webhook already processed',
          };
        }
        throw dbError;
      }

      await this.paymentService.updatePaymentFromWebhook(payment.id, {
        status,
        providerReference: reference,
        providerResponse: payload,
      });

      this.logger.log('Payment webhook processed successfully', {
        provider,
        externalId,
        reference,
        paymentId: payment.id,
        status,
      });

      return { status: 'success', message: 'Webhook processed successfully' };
    } catch (error) {
      if (error instanceof NotFoundException) {
        this.logger.warn('Webhook for unknown reference', {
          provider,
          externalId,
          reference,
          event,
        });
        return {
          status: 'not_found',
          message: 'Reference not found - webhook discarded',
        };
      }

      // Handle duplicate execution gracefully (defensive validation caught it)
      if (
        error &&
        typeof error === 'object' &&
        'name' in error &&
        error.name === 'ConflictException'
      ) {
        this.logger.warn('Duplicate webhook execution blocked by defensive validation', {
          provider,
          externalId,
          reference,
          event,
          errorMessage: error instanceof Error ? error.message : String(error),
        });
        return {
          status: 'already_processed',
          message: 'Duplicate webhook blocked - withdrawal already completed',
        };
      }

      this.logger.error('Webhook processing failed due to unexpected error', {
        provider,
        externalId,
        reference,
        event,
        errorName: error instanceof Error ? error.constructor.name : 'Unknown',
        errorMessage: error instanceof Error ? error.message : String(error),
        errorStack: error instanceof Error ? error.stack : undefined,
      });

      throw new InternalServerErrorException(
        'Webhook processing failed due to an internal server error',
      );
    }
  }

  private mapWebhookStatus(payload: any): PaymentStatus {
    const status = (payload.status || payload.state || '').toUpperCase();

    const statusMap: Record<string, PaymentStatus> = {
      SUCCESSFUL: PaymentStatus.COMPLETED,
      SUCCESS: PaymentStatus.COMPLETED,
      COMPLETED: PaymentStatus.COMPLETED,
      FAILED: PaymentStatus.FAILED,
      REJECTED: PaymentStatus.FAILED,
      TIMEOUT: PaymentStatus.FAILED,
      PENDING: PaymentStatus.PROCESSING,
      PROCESSING: PaymentStatus.PROCESSING,
    };

    return statusMap[status] || PaymentStatus.PENDING;
  }
}