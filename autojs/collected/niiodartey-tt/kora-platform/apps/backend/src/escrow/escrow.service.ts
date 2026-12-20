import {
  Injectable,
  Logger,
  NotFoundException,
  BadRequestException,
  ForbiddenException,
  Inject,
  forwardRef,
  ConflictException,
  InternalServerErrorException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AccountingService } from '../accounting/accounting.service';
import { ChatService } from '../chat/chat.service';
import { FeesService } from '../fees/fees.service';
import { PinService } from '../auth/pin.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import {
  EscrowStatus,
  TransactionType,
  EntryType,
  MessageType,
} from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';
import { CreateEscrowDto } from './dto/create-escrow.dto';
import { FundEscrowDto } from './dto/fund-escrow.dto';
import { ReleaseEscrowDto } from './dto/release-escrow.dto';
import { RefundEscrowDto } from './dto/refund-escrow.dto';
import { DistributedLockService } from '../common/services/distributed-lock.service';
import { MtnMomoService } from '../payment/providers/mtn/mtn.service';
import { EscrowTimerService } from './escrow-timer.service';
import { FundEscrowDirectDto } from './dto/fund-escrow-direct.dto';
import { DashboardStatsDto } from './dto/dashboard-stats.dto';
import { ChatGateway } from '../chat/chat.gateway';
import { AdminEventsService } from '../admin/admin-events.service';

@Injectable()
export class EscrowService {
  private readonly logger = new Logger(EscrowService.name);

  constructor(
    private prisma: PrismaService,
    private adminEventsService: AdminEventsService,
    private accounting: AccountingService,
    private chat: ChatService,
    @Inject(forwardRef(() => FeesService)) private fees: FeesService,
    private pinService: PinService,
    @InjectRedis() private redis: Redis, 
    private readonly lockService: DistributedLockService, 
    private readonly mtnService: MtnMomoService,
    private chatGateway: ChatGateway,
    @Inject(forwardRef(() => EscrowTimerService)) private escrowTimerService: EscrowTimerService,
  ) {}

  async createEscrow(dto: CreateEscrowDto, buyerId: string) {
  // Resolve seller by phone
  const seller = await this.prisma.user.findUnique({
    where: { phone: dto.sellerPhone },
  });

  if (!seller) {
    throw new NotFoundException(
      `Seller not found with phone: ${dto.sellerPhone}`,
    );
  }

  // Get buyer
  const buyer = await this.prisma.user.findUnique({
    where: { id: buyerId },
  });

  if (!buyer) {
    throw new NotFoundException(`Buyer not found: ${buyerId}`);
  }

  if (buyerId === seller.id) {
    throw new BadRequestException('Buyer and seller cannot be the same user');
  }

  const reference = this.generateReference();
  let baseFee: Decimal,
    vat: Decimal,
    totalFee: Decimal,
    feePercentage: number | undefined;

  // Convert string amount to Decimal
  const amountDecimal = new Decimal(dto.amount);

  // ✅ ALWAYS calculate fees - ignore dto.fee if provided
  try {
    // calculateEscrowFee expects number, so convert Decimal to number
    const feeBreakdown = await this.fees.calculateEscrowFee(
      amountDecimal.toNumber(),
      'GHS',
    );
    baseFee = new Decimal(feeBreakdown.baseFee);
    vat = new Decimal(feeBreakdown.vat);
    totalFee = new Decimal(feeBreakdown.totalFee);
    feePercentage = feeBreakdown.breakdown.feePercentage / 100;
  } catch (error) {
    this.logger.warn('No fee configuration found, using fallback 2%');
    baseFee = amountDecimal.mul(0.02);
    vat = new Decimal(0);
    totalFee = baseFee;
    feePercentage = 0.02;
  }

  const escrow = await this.prisma.escrow.create({
    data: {
      reference,
      buyerId: buyerId,
      sellerId: seller.id,
      amount: amountDecimal,
      baseFee,
      vat,
      fee: totalFee,
      feePercentage,
      currency: 'GHS',
      status: EscrowStatus.PENDING,
      itemDescription: dto.itemDescription,
      itemCategory: dto.itemCategory,
      deliveryMethod: dto.deliveryMethod,
    },
    include: {
      buyer: {
        select: { id: true, firstName: true, lastName: true, email: true },
      },
      seller: {
        select: { id: true, firstName: true, lastName: true, email: true },
      },
    },
  });

  this.logger.log(`Created escrow ${escrow.id} (${reference})`);

  // Create chat between buyer and seller
  if (!dto.skipChatCreation) {
    try {
      await this.chat.createChat({
        buyerId: buyer.id,
        sellerId: seller.id,
        escrowId: escrow.id,
      });

      const chat = await this.prisma.chat.findFirst({
        where: { escrowId: escrow.id },
      });

      if (chat) {
        await this.chat.injectSystemMessage({
          chatId: chat.id,
          content: `🛡️ Escrow created: ${dto.itemDescription} (GHS ${dto.amount})`,
          type: MessageType.ESCROW_EVENT,
          metadata: {
            escrowId: escrow.id,
            reference: escrow.reference,
            status: 'PENDING',
          },
        });
      }

      this.logger.log(`Chat created for escrow ${escrow.id}`);
    } catch (error) {
      this.logger.error(`Failed to create chat for escrow ${escrow.id}:`, error);
    }
  }

  // ✅ SEND NOTIFICATION - OUTSIDE CHAT TRY-CATCH (ALWAYS RUNS)
  try {
    await this.prisma.notification.create({
      data: {
        userId: seller.id,
        type: 'PUSH',
        channel: 'MOBILE',
        title: 'New Escrow Created',
        body: `${buyer.firstName} created escrow for ${dto.itemDescription} - GHS ${dto.amount}`,
        data: {
          type: 'escrow',
          escrowId: escrow.id,
          status: 'PENDING',
        },
        status: 'PENDING',
      },
    });

    await this.chatGateway.emitNotificationToUser(seller.id, {
      id: `escrow-created-${escrow.id}`,
      type: 'escrow',
      title: 'New Escrow Created',
      body: `${buyer.firstName} created escrow for ${dto.itemDescription} - GHS ${dto.amount}`,
      data: {
        type: 'escrow',
        escrowId: escrow.id,
        status: 'PENDING',
      },
    });

    this.logger.log(`✅ Notification sent to seller ${seller.id} for escrow ${escrow.id}`);
  } catch (error) {
    this.logger.error(`Failed to send notification for escrow ${escrow.id}:`, error);
  }

  // Set expiry timer
  await this.escrowTimerService.setExpiryForNewEscrow(escrow.id);

  // 🔥 Emit real-time event to admin dashboard
  this.adminEventsService.notifyNewEscrow(escrow);

  return escrow;
}





  /**
   * Fund escrow
   * 
   * FIXES:
   * 1. ✅ Domain error translation (no raw errors to client)
   * 2. ✅ Structured logging
   * 3. ✅ Lock release in finally block (already exists)
   */
  async fundEscrow(dto: FundEscrowDto, userId: string) {
    this.logger.log(`[fundEscrow] Starting`, {
      userId,
      escrowId: dto.escrowId,
    });

    await this.checkRateLimit(userId, 'escrow:fund');

    const redisLockKey = `escrow:fund:${dto.escrowId}`;
    const lockToken = await this.lockService.acquireLock(redisLockKey, 60);

    if (!lockToken) {
      this.logger.warn(
        `[LOCK] Escrow ${dto.escrowId} funding already in progress`,
      );
      throw new ConflictException(
        'This escrow is being funded by another request. Please wait.',
      );
    }

    this.logger.log(`[LOCK] Acquired lock for escrow ${dto.escrowId}`);

    try {
      await this.pinService.verifyPin(userId, dto.pin);

      const result = await this.prisma.$transaction(
        async (tx) => {
          const escrowLockRows: any[] = await tx.$queryRawUnsafe(
            `SELECT e.id, e.status, e."buyerId", e.amount, e.fee, e.reference
            FROM escrows e
            WHERE e.id = $1
            FOR UPDATE`,
            dto.escrowId,
          );

          if (!escrowLockRows || escrowLockRows.length === 0) {
            throw new NotFoundException('Escrow not found');
          }

          const lockedEscrow = escrowLockRows[0];

          if (lockedEscrow.buyerId !== userId) {
            throw new ForbiddenException('Only the buyer can fund this escrow');
          }

          if (lockedEscrow.status !== 'PENDING') {
            this.logger.warn(
              `Escrow ${dto.escrowId} already processed: ${lockedEscrow.status}`,
            );
            throw new BadRequestException('Escrow already funded');
          }

          const wallet = await tx.account.findFirst({
            where: { userId, type: 'LIABILITY', isActive: true },
          });

          if (!wallet) {
            throw new NotFoundException('Wallet not found');
          }

          if (wallet.isFrozen) {
            throw new BadRequestException('Your wallet is frozen');
          }

          const totalAmount = new Decimal(lockedEscrow.amount).plus(
            lockedEscrow.fee,
          );
          const currentBalance = new Decimal(wallet.availableBalance);

          if (currentBalance.lessThan(totalAmount)) {
            throw new BadRequestException(
              `Insufficient balance. Required: ${totalAmount}, Available: ${currentBalance}`,
            );
          }

          let holdAccount = await tx.account.findFirst({
            where: { escrowId: dto.escrowId },
          });

          if (!holdAccount) {
            holdAccount = await tx.account.create({
              data: {
                code: `ESCROW_HOLD_${dto.escrowId}`,
                name: `Escrow Hold - ${dto.escrowId}`,
                type: 'LIABILITY',
                currency: 'GHS',
                escrowId: dto.escrowId,
              },
            });
          }

          const transaction = await this.accounting.createTransaction(
            `escrow-fund-${dto.escrowId}`,
            {
              type: TransactionType.ESCROW_FUND,
              description: `Fund escrow ${lockedEscrow.reference}`,
              amount: new Decimal(lockedEscrow.amount),
              fee: new Decimal(lockedEscrow.fee),
              userId,
              escrowId: dto.escrowId,
            },
            [
              {
                accountId: wallet.id,
                entryType: EntryType.DEBIT,
                amount: totalAmount,
                description: 'Escrow payment',
              },
              {
                accountId: holdAccount.id,
                entryType: EntryType.CREDIT,
                amount: totalAmount,
                description: 'Escrow hold',
              },
            ],
            tx,
          );

          await tx.escrow.update({
            where: { id: dto.escrowId },
            data: {
              status: 'FUNDED',
              fundedAt: new Date(),
              autoReleaseAt: new Date(Date.now() + 30 * 24 * 60 * 60 * 1000),
            },
          });

          const escrow = await tx.escrow.findUnique({
            where: { id: dto.escrowId },
            include: { chat: true },
          });

          if (escrow?.chat) {
            await this.chat.injectSystemMessage({
              chatId: escrow.chat.id,
              content: `💰 GHS ${lockedEscrow.amount} locked in escrow (Fee: GHS ${lockedEscrow.fee})`,
              type: 'ESCROW_EVENT',
              metadata: {
                escrowId: dto.escrowId,
                status: 'FUNDED',
                transactionRef: transaction.reference,
              },
            });
          }

          this.logger.log(
            `✅ Escrow ${dto.escrowId} funded: ${totalAmount} (${transaction.reference})`,
          );

          return {
            escrow: { ...escrow, status: 'FUNDED' },
            transaction,
            message: `Escrow funded successfully. GHS ${lockedEscrow.amount} locked.`,
          };
        },
        {
          isolationLevel: 'Serializable',
          timeout: 15000,
          maxWait: 5000,
        },
      );

      return result;
    } catch (error) {
      // ✅ FIX: Domain error translation
      if (
        error instanceof NotFoundException ||
        error instanceof BadRequestException ||
        error instanceof ConflictException ||
        error instanceof ForbiddenException
      ) {
        throw error;
      }

      // Log unexpected errors
      this.logger.error('Escrow funding failed due to unexpected error', {
        userId,
        escrowId: dto.escrowId,
        errorName: error instanceof Error ? error.constructor.name : 'Unknown',
        errorMessage: error instanceof Error ? error.message : String(error),
        errorStack: error instanceof Error ? error.stack : undefined,
      });

      // Never expose raw error to client
      throw new InternalServerErrorException(
        'Failed to complete escrow funding due to a system error',
      );
    } finally {
      await this.lockService.releaseLock(redisLockKey, lockToken);
      this.logger.log(`[LOCK] Released lock for escrow ${dto.escrowId}`);
    }
  }

  /**
   * Fund escrow directly from MTN (no wallet pre-loading)
   * User pays directly via MTN MoMo prompt
   */
  async fundEscrowDirect(
    escrowId: string,
    userId: string,
    provider: string,
    phoneNumber: string,
  ): Promise<{
    escrow: any;
    paymentReference: string;
    message: string;
  }> {
    this.logger.log('Direct escrow funding initiated', {
      escrowId,
      userId,
      provider,
      phone: phoneNumber.substring(0, 6) + '****',
    });

    await this.checkRateLimit(userId, 'escrow:fund');

    const lockKey = `escrow:fund:${escrowId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 60);

    if (!lockToken) {
      throw new ConflictException('Escrow funding already in progress');
    }

    try {
      // Get and lock escrow
      const escrow = await this.prisma.$queryRawUnsafe<any[]>(
        `SELECT * FROM escrows WHERE id = $1 FOR UPDATE`,
        escrowId,
      );

      if (!escrow || escrow.length === 0) {
        throw new NotFoundException('Escrow not found');
      }

      const escrowData = escrow[0];

      if (escrowData.buyerId !== userId) {
        throw new ForbiddenException('Only buyer can fund escrow');
      }

      if (escrowData.status !== 'PENDING') {
        throw new BadRequestException(
          `Cannot fund escrow in ${escrowData.status} state`,
        );
      }

      // Calculate total (amount + fee)
      const amount = new Decimal(escrowData.amount);
      const fee = new Decimal(escrowData.fee);
      const totalAmount = amount.plus(fee);

      // Generate payment reference
      const paymentReference = `ESC-${escrowId.substring(0, 8).toUpperCase()}`;

      // Initiate MTN MoMo collection
      if (provider === 'MTN_MOMO') {
        await this.mtnService.initiateCollection({
          amount: totalAmount.toNumber(),
          currency: 'GHS',
          phoneNumber: phoneNumber,
          externalId: paymentReference,
          description: `Kora Escrow ${paymentReference}`,
        });

        this.logger.log('MTN collection initiated', {
          escrowId,
          reference: paymentReference,
          amount: totalAmount.toString(),
        });

        return {
          escrow: escrowData,
          paymentReference,
          message: `Payment request sent to ${phoneNumber.substring(0, 6)}****. Please approve on your phone to fund escrow.`,
        };
      }

      throw new BadRequestException('Provider not supported yet');
    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  /**
   * Process MTN webhook for direct escrow funding
   * Called when buyer approves payment on phone
   */
  async processDirectFundingWebhook(
    paymentReference: string, // ESC-F8F63B31 or ESC-EF49BB86
    status: 'SUCCESSFUL' | 'FAILED',
    financialTransactionId: string,
  ): Promise<void> {
    this.logger.log('Processing direct funding webhook', {
      paymentReference,
      status,
    });

    // Extract escrow prefix from reference (remove ESC- prefix)
    const escrowPrefix = paymentReference.replace('ESC-', '').toLowerCase();
    
    // Find escrow by matching first 8 chars of UUID (without dashes)
    const escrows = await this.prisma.escrow.findMany({
      where: {
        status: 'PENDING',
      },
    });

    // Remove dashes from UUID for comparison
    const escrow = escrows.find(e => {
      const uuidWithoutDashes = e.id.replace(/-/g, '').toLowerCase();
      return uuidWithoutDashes.startsWith(escrowPrefix);
    });

    if (!escrow) {
      this.logger.error('Escrow not found for webhook', {
        paymentReference,
        escrowPrefix,
        pendingEscrows: escrows.length,
        pendingEscrowIds: escrows.map(e => e.id.substring(0, 8)),
      });
      throw new NotFoundException('Escrow not found');
    }

    const escrowId = escrow.id;
    this.logger.log('Found escrow for webhook', { escrowId, paymentReference });

    const lockKey = `escrow:fund:${escrowId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 120);

    if (!lockToken) {
      throw new ConflictException('Escrow funding already in progress');
    }

    try {
      if (status === 'SUCCESSFUL') {
        await this.prisma.$transaction(
          async (tx) => {
            // Get escrow
            const escrow = await tx.escrow.findUnique({
              where: { id: escrowId },
            });

            if (!escrow) {
              throw new NotFoundException('Escrow not found');
            }

            if (escrow.status !== 'PENDING') {
              this.logger.warn('Escrow already funded', { escrowId });
              return;
            }

            // Get/create escrow hold account
            let holdAccount = await tx.account.findFirst({
              where: { escrowId: escrowId },
            });

            if (!holdAccount) {
              holdAccount = await tx.account.create({
                data: {
                  code: `ESCROW_HOLD_${escrowId}`,
                  name: `Escrow Hold - ${escrowId}`,
                  type: 'LIABILITY',
                  currency: 'GHS',
                  escrowId: escrowId,
                },
              });
            }

            // Get float account (where MTN money arrives)
            const floatAccount = await tx.account.findFirst({
              where: { code: 'FLOAT_MTN', type: 'ASSET' },
            });

            if (!floatAccount) {
              throw new InternalServerErrorException('MTN float account not found');
            }

            // Get platform fees account
            const platformFeesAccount = await tx.account.findFirst({
              where: { code: 'PLATFORM_FEES', type: 'REVENUE' },
            });

            const amount = new Decimal(escrow.amount);
            const fee = new Decimal(escrow.fee);
            const hasFee = fee.greaterThan(0);
            const totalAmount = hasFee ? amount.plus(fee) : amount;

            // Create accounting entries
            const entries = [
              // DEBIT float (money leaves float)
              {
                accountId: floatAccount.id,
                entryType: EntryType.DEBIT,
                amount: totalAmount,
                description: `Direct funding - ${escrow.reference}`,
              },
              // CREDIT escrow hold (money locked in escrow)
              {
                accountId: holdAccount.id,
                entryType: EntryType.CREDIT,
                amount: amount,
                description: `Escrow hold - ${escrow.reference}`,
              },
            ];

            // Add fee entry only if fee > 0
            if (hasFee && platformFeesAccount) {
              entries.push({
                accountId: platformFeesAccount.id,
                entryType: EntryType.CREDIT,
                amount: fee,
                description: `Escrow fee - ${escrow.reference}`,
              });
            }

            // Create transaction
            await this.accounting.createTransaction(
              `escrow-direct-fund-${escrowId}`,
              {
                type: TransactionType.ESCROW_FUND,
                description: `Direct funding - ${escrow.reference}`,
                amount: amount,
                fee: fee,
                userId: escrow.buyerId,
                escrowId: escrowId,
              },
              entries,
              tx,
            );

            // Update escrow status
            await tx.escrow.update({
              where: { id: escrowId },
              data: {
                status: 'FUNDED',
                fundedAt: new Date(),
                autoReleaseAt: new Date(Date.now() + 30 * 24 * 60 * 60 * 1000),
              },
            });

            // ✅ GET ESCROW WITH CHAT FOR NOTIFICATIONS
            const escrowWithChat = await tx.escrow.findUnique({
              where: { id: escrowId },
              include: { chat: true, seller: true },
            });

            if (escrowWithChat?.chat) {
              // ✅ CREATE NOTIFICATION FOR SELLER
              await tx.notification.create({
                data: {
                  userId: escrowWithChat.sellerId,
                  type: 'PUSH',
                  channel: 'MOBILE',
                  title: 'Escrow Funded',
                  body: `Buyer funded escrow #${escrowWithChat.reference} - GHS ${amount}`,
                  data: {
                    type: 'escrow',
                    escrowId,
                    status: 'FUNDED',
                  },
                  status: 'PENDING',
                },
              });

              // ✅ EMIT SOCKET NOTIFICATION TO SELLER
              await this.chatGateway.emitNotificationToUser(escrowWithChat.sellerId, {
                id: `escrow-funded-${escrowId}`,
                type: 'escrow',
                title: 'Escrow Funded',
                body: `Buyer funded escrow #${escrowWithChat.reference} - GHS ${amount}`,
                data: {
                  type: 'escrow',
                  escrowId,
                  status: 'FUNDED',
                },
              });

              this.logger.log(`Notification sent to seller ${escrowWithChat.sellerId} for funded escrow`);
            }

            this.logger.log('Direct funding completed', {
              escrowId,
              amount: totalAmount.toString(),
              transactionId: financialTransactionId,
            });
          },
          {
            isolationLevel: 'Serializable',
            timeout: 15000,
          },
        );

        // CRITICAL FIX: Set shipment deadline after funding
        await this.escrowTimerService.setShipmentDeadline(escrowId);
        this.logger.log(`⏰ Shipment deadline set for escrow ${escrowId}`);

      } else {
        this.logger.warn('Direct funding failed', { paymentReference, status });
      }
    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  /**
   * Release escrow directly to seller MTN (no wallet)
   * Queues MTN disbursement instead of crediting wallet
   */
  async releaseEscrowDirect(
    escrowId: string,
    userId: string,
    pin: string,
  ): Promise<any> {
    this.logger.log('Direct escrow release initiated', {
      escrowId,
      userId,
    });

    await this.checkRateLimit(userId, 'escrow:release');

    const lockKey = `escrow:release:${escrowId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 120);

    if (!lockToken) {
      throw new ConflictException('Escrow release already in progress');
    }

    try {
      return await this.prisma.$transaction(
        async (tx) => {
          // Get and lock escrow
          const escrow = await tx.$queryRawUnsafe<any[]>(
            `SELECT * FROM escrows WHERE id = $1 FOR UPDATE`,
            escrowId,
          );

          if (!escrow || escrow.length === 0) {
            throw new NotFoundException('Escrow not found');
          }

          const escrowData = escrow[0];

          // Verify buyer
          if (escrowData.buyerId !== userId) {
            throw new ForbiddenException('Only buyer can release escrow');
          }

          // Verify status
          if (!['FUNDED', 'GOODS_DELIVERED'].includes(escrowData.status)) {
            throw new BadRequestException(
              `Cannot release escrow in ${escrowData.status} state`,
            );
          }

          // Verify PIN
          await this.pinService.verifyPin(userId, pin);

          // Get seller with phone
          const seller = await tx.user.findUnique({
            where: { id: escrowData.sellerId },
            select: { id: true, phone: true, firstName: true },
          });

          if (!seller || !seller.phone) {
            throw new BadRequestException('Seller phone number not found');
          }

          // ✅ FIXED: Calculate amounts correctly
          const releaseAmount = new Decimal(escrowData.amount);
          const feeAmount = new Decimal(escrowData.fee);

          // Get accounts
          const holdAccount = await tx.account.findFirst({
            where: { code: `ESCROW_HOLD_${escrowId}`, type: 'LIABILITY' },
          });

          const floatAccount = await tx.account.findFirst({
            where: { code: 'FLOAT_MTN', type: 'ASSET' },
          });

          if (!holdAccount || !floatAccount) {
            throw new InternalServerErrorException('Required accounts not found');
          }

          // ✅ FIXED: Create accounting entries - NO FEE (fee already credited during funding)
          const entries = [
            // DEBIT escrow hold - only the amount (fee already taken during funding)
            {
              accountId: holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: releaseAmount,  // ✅ Only 50.00, not 53.45
              description: `Direct release - ${escrowData.reference}`,
            },
            // CREDIT float (money goes to float for MTN payout)
            {
              accountId: floatAccount.id,
              entryType: EntryType.CREDIT,
              amount: releaseAmount,
              description: `Seller payout - ${escrowData.reference}`,
            },
            // ✅ NO FEE ENTRY - fee was already credited to PLATFORM_FEES during funding
          ];

          // Create transaction
          await this.accounting.createTransaction(
            `escrow-direct-release-${escrowId}`,
            {
              type: TransactionType.ESCROW_RELEASE,
              description: `Direct release - ${escrowData.reference}`,
              amount: releaseAmount,
              fee: feeAmount,
              userId: userId,
              escrowId: escrowId,
            },
            entries,
            tx,
          );

          // Update escrow status
          const updatedEscrow = await tx.escrow.update({
            where: { id: escrowId },
            data: {
              status: 'COMPLETED',
              completedAt: new Date(),
            },
          });

          // ✅ GET ESCROW WITH CHAT FOR NOTIFICATIONS
          const escrowWithChat = await tx.escrow.findUnique({
            where: { id: escrowId },
            include: { chat: true, buyer: true },
          });

          if (escrowWithChat) {
            // ✅ CREATE NOTIFICATIONS FOR BOTH PARTIES
            await tx.notification.create({
              data: {
                userId: escrowData.sellerId,
                type: 'PUSH',
                channel: 'MOBILE',
                title: 'Funds Released',
                body: `GHS ${releaseAmount} sent to your MTN account for escrow #${escrowData.reference}`,
                data: {
                  type: 'escrow',
                  escrowId,
                  status: 'COMPLETED',
                },
                status: 'PENDING',
              },
            });

            await tx.notification.create({
              data: {
                userId: escrowData.buyerId,
                type: 'PUSH',
                channel: 'MOBILE',
                title: 'Escrow Completed',
                body: `Escrow #${escrowData.reference} completed - Funds released to seller`,
                data: {
                  type: 'escrow',
                  escrowId,
                  status: 'COMPLETED',
                },
                status: 'PENDING',
              },
            });

            // ✅ EMIT SOCKET NOTIFICATIONS TO BOTH PARTIES
            await this.chatGateway.emitNotificationToUser(escrowData.sellerId, {
              id: `escrow-released-seller-${escrowId}`,
              type: 'escrow',
              title: 'Funds Released',
              body: `GHS ${releaseAmount} sent to your MTN account for escrow #${escrowData.reference}`,
              data: {
                type: 'escrow',
                escrowId,
                status: 'COMPLETED',
              },
            });

            await this.chatGateway.emitNotificationToUser(escrowData.buyerId, {
              id: `escrow-released-buyer-${escrowId}`,
              type: 'escrow',
              title: 'Escrow Completed',
              body: `Escrow #${escrowData.reference} completed - Funds released to seller`,
              data: {
                type: 'escrow',
                escrowId,
                status: 'COMPLETED',
              },
            });

            this.logger.log(`Notifications sent for completed escrow ${escrowId}`);
          }

          // Queue MTN disbursement
          const disbursementRef = `REL-${escrowId.substring(0, 8).toUpperCase()}`;

          // Initiate MTN disbursement immediately
          await this.mtnService.initiateDisbursement({
            amount: releaseAmount.toNumber(),
            currency: 'GHS',
            phoneNumber: seller.phone,
            externalId: disbursementRef,
            payeeNote: `Payment for ${escrowData.reference}`,
          });

          this.logger.log('Direct escrow release completed', {
            escrowId,
            sellerId: seller.id,
            amount: releaseAmount.toString(),
            disbursementRef,
          });

          return {
            id: updatedEscrow.id,
            status: updatedEscrow.status,
            completedAt: updatedEscrow.completedAt,
            amount: releaseAmount.toString(),
            fee: feeAmount.toString(),
            message: `GHS ${releaseAmount} released to seller. GHS ${feeAmount} platform fee was collected during funding.`,
          };
        },
        {
          isolationLevel: 'Serializable',
          timeout: 15000,
        },
      );
    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  /**
   * Assign rider to escrow (FUNDED → RIDER_ASSIGNED)
   */
  async assignRider(escrowId: string, riderId: string) {
    return await this.prisma.$transaction(async (tx) => {
      const escrow = await tx.$queryRaw<Array<{
        id: string;
        status: EscrowStatus;
        riderId: string | null;
      }>>`
        SELECT id, status, "riderId"
        FROM escrows
        WHERE id = ${escrowId}::uuid
        FOR UPDATE
      `.then(rows => rows[0]);

      if (!escrow) {
        throw new NotFoundException(`Escrow not found: ${escrowId}`);
      }

      if (escrow.status !== EscrowStatus.FUNDED) {
        throw new BadRequestException(
          `Cannot assign rider. Current status: ${escrow.status}`
        );
      }

      if (escrow.riderId) {
        throw new BadRequestException(
          `Rider already assigned to this escrow`
        );
      }

      const rider = await tx.user.findUnique({
        where: { id: riderId },
        select: { id: true, firstName: true, lastName: true },
      });

      if (!rider) {
        throw new NotFoundException(`Rider not found: ${riderId}`);
      }

      return await tx.escrow.update({
        where: { id: escrowId },
        data: {
          status: EscrowStatus.RIDER_ASSIGNED,
          riderId,
        },
        include: {
          chat: true,
          buyer: { select: { id: true, firstName: true, lastName: true } },
          seller: { select: { id: true, firstName: true, lastName: true } },
          rider: { select: { id: true, firstName: true, lastName: true } },
        },
      });
    }, {
      isolationLevel: 'Serializable',
      timeout: 10000,
    });
  }

  /**
   * Transition escrow to GOODS_SHIPPED (called by delivery service)
   * Ensures atomic state change with proper validation
   */
  async transitionToShipped(escrowId: string, riderId: string) {
    return await this.prisma.$transaction(async (tx) => {
      const escrow = await tx.$queryRaw<Array<{
        id: string;
        status: EscrowStatus;
        riderId: string | null;
      }>>`
        SELECT id, status, "riderId"
        FROM escrows
        WHERE id = ${escrowId}::uuid
        FOR UPDATE
      `.then(rows => rows[0]);

      if (!escrow) {
        throw new NotFoundException(`Escrow not found: ${escrowId}`);
      }

      const validTransitions: EscrowStatus[] = [
        EscrowStatus.FUNDED,
        EscrowStatus.RIDER_ASSIGNED,
      ];

      if (!validTransitions.includes(escrow.status)) {
        throw new BadRequestException(
          `Cannot ship escrow in status: ${escrow.status}`
        );
      }

      // Validate rider authorization
      if (escrow.riderId && escrow.riderId !== riderId) {
        throw new ForbiddenException(
          `Only assigned rider can mark this escrow as shipped`
        );
      }

      return await tx.escrow.update({
        where: { id: escrowId },
        data: {
          status: EscrowStatus.GOODS_SHIPPED,
          shippedAt: new Date(),
          riderId, // Store rider who shipped (may be initial assignment or override)
        },
        include: {
          chat: true,
          buyer: { select: { id: true, firstName: true, lastName: true } },
          seller: { select: { id: true, firstName: true, lastName: true } },
          rider: { select: { id: true, firstName: true, lastName: true } },
        },
      });
    }, {
      isolationLevel: 'Serializable',
      timeout: 10000,
    });
  }

  /**
   * Transition escrow to GOODS_DELIVERED (called by delivery service)
   * Ensures atomic state change with proper validation
   */
  async transitionToDelivered(escrowId: string, riderId: string) {
    return await this.prisma.$transaction(async (tx) => {
      const escrow = await tx.$queryRaw<Array<{
        id: string;
        status: EscrowStatus;
        riderId: string | null;
      }>>`
        SELECT id, status, "riderId"
        FROM escrows
        WHERE id = ${escrowId}::uuid
        FOR UPDATE
      `.then(rows => rows[0]);

      if (!escrow) {
        throw new NotFoundException(`Escrow not found: ${escrowId}`);
      }

      if (escrow.status !== EscrowStatus.GOODS_SHIPPED) {
        throw new BadRequestException(
          `Cannot deliver escrow in status: ${escrow.status}`
        );
      }

      // Validate rider authorization
      if (escrow.riderId && escrow.riderId !== riderId) {
        throw new ForbiddenException(
          `Only assigned rider can mark this escrow as delivered`
        );
      }

      return await tx.escrow.update({
        where: { id: escrowId },
        data: {
          status: EscrowStatus.GOODS_DELIVERED,
          deliveredAt: new Date(),
          autoReleaseAt: new Date(Date.now() + 24 * 60 * 60 * 1000),
          riderId, // Ensure rider is stored (may have been null if shipped without assignment)
        },
        include: {
          chat: true,
          buyer: { select: { id: true, firstName: true, lastName: true } },
          seller: { select: { id: true, firstName: true, lastName: true } },
          rider: { select: { id: true, firstName: true, lastName: true } },
        },
      });
    }, {
      isolationLevel: 'Serializable',
      timeout: 10000,
    });
  }

  async releaseEscrow(
    dto: ReleaseEscrowDto,
    userId: string,
    systemOverride = false,
  ) {
    this.logger.log(`[releaseEscrow] Starting`, {
      userId,
      escrowId: dto.escrowId,
      systemOverride,
    });

    await this.checkRateLimit(userId, 'escrow:release');

    const redisLockKey = `escrow:release:${dto.escrowId}`;
    const lockToken = await this.lockService.acquireLock(redisLockKey, 30);

    if (!lockToken) {
      this.logger.warn(
        `[LOCK] Escrow ${dto.escrowId} release already in progress`,
      );
      throw new ConflictException('Release in progress. Wait 30 seconds.');
    }

    this.logger.log(`[LOCK] Acquired release lock for escrow ${dto.escrowId}`);

    try {
      // Only verify PIN if it's a user-initiated release
      if (!systemOverride) {
        await this.pinService.verifyPin(userId, dto.pin);
      }

      const result = await this.prisma.$transaction(
        async (tx) => {
          // 1. Lock the Escrow record
          const escrowRows: any[] = await tx.$queryRawUnsafe(
            `SELECT e.id, e.status, e."buyerId", e."sellerId", e.amount, e.fee, e.reference
            FROM escrows e WHERE e.id = $1 FOR UPDATE`,
            dto.escrowId,
          );

          if (!escrowRows || escrowRows.length === 0) {
            throw new NotFoundException('Escrow not found');
          }

          const escrow = escrowRows[0];
          
          // ✅ FIXED: Calculate amounts correctly based on fee
          const releaseAmount = new Decimal(escrow.amount);
          const feeAmount = new Decimal(escrow.fee);
          const hasFee = feeAmount.greaterThan(0);

          // Total in escrow ONLY includes fee if fee > 0
          const totalInEscrow = hasFee 
            ? releaseAmount.plus(feeAmount) 
            : releaseAmount;

          this.logger.log(`Releasing escrow ${dto.escrowId}`, {
            releaseAmount: releaseAmount.toString(),
            feeAmount: feeAmount.toString(),
            totalInEscrow: totalInEscrow.toString(),
            hasFee,
          });

          // Security checks
          if (!systemOverride && escrow.buyerId !== userId) {
            throw new ForbiddenException('Only buyer can release');
          }

          if (
            escrow.status !== EscrowStatus.FUNDED &&
            escrow.status !== EscrowStatus.GOODS_DELIVERED
          ) {
            throw new BadRequestException(
              `Cannot release. Status: ${escrow.status}`,
            );
          }

          // 2. Lock the relevant accounts
          const sellerWalletRows: any[] = await tx.$queryRawUnsafe(
            `SELECT id, balance, "availableBalance", "isFrozen"
            FROM accounts
            WHERE "userId" = $1 AND type = 'LIABILITY' AND "isActive" = true
            FOR UPDATE`,
            escrow.sellerId,
          );

          if (!sellerWalletRows || sellerWalletRows.length === 0) {
            throw new InternalServerErrorException('Seller wallet not found');
          }
          const sellerWallet = sellerWalletRows[0];

          if (sellerWallet.isFrozen) {
            throw new BadRequestException('Seller wallet frozen');
          }

          const holdAccount = await tx.account.findFirst({
            where: { escrowId: dto.escrowId },
          });

          const feesAccount = await tx.account.findFirst({
            where: { code: 'PLATFORM_FEES' },
          });

          if (!holdAccount || !feesAccount) {
            throw new InternalServerErrorException('System accounts not found');
          }

          // 3. Build ledger entries array
          const entries = [
            // DEBIT: Escrow Hold Account (money leaves escrow)
            {
              accountId: holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: totalInEscrow,
              description: `Escrow release - ${escrow.reference}`,
            },
            // CREDIT: Seller Wallet (seller receives main amount)
            {
              accountId: sellerWallet.id,
              entryType: EntryType.CREDIT,
              amount: releaseAmount,
              description: `Escrow release - ${escrow.reference}`,
            },
          ];

          // CREDIT: Platform Fees (ONLY if fee > 0)
          if (hasFee) {
            entries.push({
              accountId: feesAccount.id,
              entryType: EntryType.CREDIT,
              amount: feeAmount,
              description: `Escrow release fee earned - ${escrow.reference}`,
            });
          }

          // 4. Create transaction with accounting service
          const transaction = await this.accounting.createTransaction(
            `escrow-release-${dto.escrowId}`,
            {
              type: TransactionType.ESCROW_RELEASE,
              description: `Escrow release to seller for ${escrow.reference}`,
              amount: releaseAmount,
              fee: feeAmount,
              userId: escrow.sellerId,
              escrowId: dto.escrowId,
            },
            entries,
            tx,
          );

          // 5. Update Escrow status
          const updatedEscrow = await tx.escrow.update({
            where: { id: dto.escrowId },
            data: {
              status: EscrowStatus.COMPLETED,
              completedAt: new Date(),
            },
          });

          // 6. Inject chat message (for context/notification)
          const escrowWithChat = await tx.escrow.findUnique({
            where: { id: dto.escrowId },
            include: { chat: true },
          });

          if (escrowWithChat?.chat) {
            await this.chat.injectSystemMessage({
              chatId: escrowWithChat.chat.id,
              content: `💰 GHS ${releaseAmount} released to seller.${hasFee ? ` (Fee: GHS ${feeAmount} retained)` : ''}`,
              type: MessageType.ESCROW_EVENT,
              metadata: {
                escrowId: dto.escrowId,
                status: EscrowStatus.COMPLETED,
                transactionRef: transaction.reference,
              },
            });
          }

          this.logger.log(`✅ Escrow ${dto.escrowId} released successfully.`, {
            transactionRef: transaction.reference,
          });

          return updatedEscrow;
        },
        {
          isolationLevel: 'ReadCommitted',
          timeout: 15000,
        },
      );

      return result;
    } catch (error) {
      this.logger.error(`❌ Escrow release failed for ${dto.escrowId}`, {
        error: error instanceof Error ? error.message : String(error),
      });
      throw error;
    } finally {
      // 💡 CRITICAL: Release the distributed lock regardless of success or failure.
      await this.lockService.releaseLock(redisLockKey, lockToken);
      this.logger.log(`[LOCK] Released release lock for escrow ${dto.escrowId}`);
    }
  }

  async refundEscrow(dto: RefundEscrowDto) {
    this.logger.log(`[refundEscrow] Starting`, { escrowId: dto.escrowId });

    const redisLockKey = `escrow:refund:${dto.escrowId}`;
    const lockAcquired = await this.redis.set(
      redisLockKey,
      '1',
      'EX',
      30,
      'NX',
    );

    if (lockAcquired !== 'OK') {
      this.logger.warn(
        `[LOCK] Escrow ${dto.escrowId} refund already in progress`,
      );
      throw new ConflictException('Refund in progress. Wait 30 seconds.');
    }

    this.logger.log(`[LOCK] Acquired refund lock for escrow ${dto.escrowId}`);

    try {
      const withdrawalPreCheck = await this.prisma.escrow.findUnique({
        where: { id: dto.escrowId },
        select: { id: true, status: true },
      });

      if (!withdrawalPreCheck) {
        await this.redis.del(redisLockKey);
        throw new NotFoundException('Escrow not found');
      }

      if (withdrawalPreCheck.status === 'REFUNDED') {
        this.logger.warn(
          `Escrow ${dto.escrowId} already refunded (idempotent)`,
        );
        await this.redis.del(redisLockKey);
        return;
      }

      const result = await this.prisma.$transaction(
        async (tx) => {
          const escrowRows: any[] = await tx.$queryRawUnsafe(
            `SELECT e.id, e.status, e."buyerId", e."sellerId", e.amount, e.fee, e.reference
           FROM escrows e WHERE e.id = $1 FOR UPDATE`,
            dto.escrowId,
          );

          if (!escrowRows || escrowRows.length === 0) {
            throw new NotFoundException('Escrow not found');
          }

          const escrow = escrowRows[0];

          if (escrow.status === 'REFUNDED') return;

          if (escrow.status !== 'FUNDED' && escrow.status !== 'DISPUTED') {
            throw new BadRequestException(
              `Cannot refund. Status: ${escrow.status}`,
            );
          }

          const buyerWalletRows: any[] = await tx.$queryRawUnsafe(
            `SELECT id, balance, "isFrozen"
           FROM accounts
           WHERE "userId" = $1 AND type = 'LIABILITY' AND "isActive" = true
           FOR UPDATE`,
            escrow.buyerId,
          );

          if (!buyerWalletRows || buyerWalletRows.length === 0) {
            throw new NotFoundException('Buyer wallet not found');
          }

          const buyerWallet = buyerWalletRows[0];
          if (buyerWallet.isFrozen)
            throw new BadRequestException('Buyer wallet frozen');

          const holdAccount = await tx.account.findFirst({
            where: { escrowId: dto.escrowId },
          });
          if (!holdAccount)
            throw new NotFoundException('Hold account not found');

          // ✅ FIXED: Calculate amounts correctly based on fee
          const refundAmount = new Decimal(escrow.amount);
          const feeAmount = new Decimal(escrow.fee);
          const hasFee = feeAmount.greaterThan(0);

          // Total in escrow ONLY includes fee if fee > 0
          const totalInEscrow = hasFee 
            ? refundAmount.plus(feeAmount) 
            : refundAmount;

          const platformFeesAccount = await tx.account.findFirst({
            where: {
              code: 'PLATFORM_FEES',
              isActive: true,
            },
          });
          if (!platformFeesAccount)
            throw new NotFoundException('Platform fees account not found');

          const entries = [
            {
              accountId: holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: totalInEscrow,
              description: `Escrow refunded - ${escrow.reference}`,
            },
            {
              accountId: buyerWallet.id,
              entryType: EntryType.CREDIT,
              amount: refundAmount,
              description: `Escrow refund - ${escrow.reference}`,
            },
          ];

          // ✅ FIXED: Only add fee entry if fee > 0
          if (hasFee) {
            entries.push({
              accountId: platformFeesAccount.id,
              entryType: EntryType.CREDIT,
              amount: feeAmount,
              description: `Platform fee (non-refundable) - ${escrow.reference}`,
            });
          }

          const transaction = await this.accounting.createTransaction(
            `escrow-refund-${escrow.id}`,
            {
              type: TransactionType.ESCROW_REFUND,
              description: `Refund escrow ${escrow.reference} - ${dto.reason}`,
              amount: refundAmount,
              fee: feeAmount,
              userId: escrow.buyerId,
              escrowId: escrow.id,
              metadata: { reason: dto.reason },
            },
            entries,
            tx,
          );

          await tx.escrow.update({
            where: { id: escrow.id },
            data: { status: EscrowStatus.REFUNDED, refundedAt: new Date() },
          });

          const escrowWithChat = await tx.escrow.findUnique({
            where: { id: dto.escrowId },
            include: { chat: true },
          });

          if (escrowWithChat?.chat) {
            await this.chat.injectSystemMessage({
              chatId: escrowWithChat.chat.id,
              content: `🔄 Refund issued to buyer: GHS ${refundAmount}${hasFee ? `\nFee retained: GHS ${feeAmount}` : ''}\nReason: ${dto.reason}`,
              type: MessageType.ESCROW_EVENT,
              metadata: {
                escrowId: escrow.id,
                status: 'REFUNDED',
                transactionRef: transaction.reference,
                amount: refundAmount.toString(),
                reason: dto.reason,
              },
            });
          }

          this.logger.log(
            `✅ Escrow ${escrow.id} refunded: ${refundAmount} (${transaction.reference})`,
          );

          return {
            escrow: escrowWithChat,
            transaction,
            message: `Escrow refunded. GHS ${refundAmount} returned to buyer.`,
          };
        },
        {
          isolationLevel: 'ReadCommitted',
          timeout: 10000,
          maxWait: 5000,
        },
      );

      await this.redis.del(redisLockKey);
      this.logger.log(`[LOCK] Released refund lock for escrow ${dto.escrowId}`);

      return result;
    } catch (error) {
      await this.redis.del(redisLockKey);
      this.logger.warn(
        `[LOCK] Released refund lock after error for escrow ${dto.escrowId}`,
      );
      throw error;
    }
  }

  /**
   * Cancel escrow (buyer only, before funding)
   */
  async cancelEscrow(escrowId: string, userId: string) {
    this.logger.log('Cancel escrow request', { escrowId, userId });

    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: { buyer: true, seller: true, chat: true },
    });

    if (!escrow) {
      throw new NotFoundException('Escrow not found');
    }

    // Only buyer can cancel
    if (escrow.buyerId !== userId) {
      throw new ForbiddenException('Only buyer can cancel escrow');
    }

    // Can only cancel PENDING escrows (not funded yet)
    if (escrow.status !== EscrowStatus.PENDING) {
      throw new BadRequestException(
        `Cannot cancel escrow with status ${escrow.status}. Only PENDING escrows can be cancelled.`
      );
    }

    // Update escrow status
    const updatedEscrow = await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status: EscrowStatus.CANCELLED,
        cancelledAt: new Date(),
      },
    });

    // Inject chat message if chat exists
    if (escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: escrow.chat.id,
        content: '❌ Escrow cancelled by buyer',
        type: MessageType.ESCROW_EVENT,
        metadata: {
          escrowId,
          status: 'CANCELLED',
          cancelledBy: userId,
        },
      });
    }

    this.logger.log('Escrow cancelled successfully', { escrowId });

    return {
      escrow: updatedEscrow,
      message: 'Escrow cancelled successfully',
    };
  }

  async autoReleaseEscrow(escrowId: string) {
    const redisLockKey = `escrow:autorelease:${escrowId}`;
    const lockAcquired = await this.redis.set(
      redisLockKey,
      '1',
      'EX',
      300,
      'NX',
    );

    if (lockAcquired !== 'OK') {
      this.logger.warn(`Auto-release already running for ${escrowId}`);
      return;
    }

    try {
      const escrow = await this.prisma.escrow.findUnique({
        where: { id: escrowId },
      });

      if (!escrow) {
        await this.redis.del(redisLockKey);
        throw new NotFoundException('Escrow not found');
      }

      if (escrow.status !== EscrowStatus.GOODS_DELIVERED) {
        this.logger.warn(
          `Cannot auto-release ${escrowId}: status is ${escrow.status}`,
        );
        await this.redis.del(redisLockKey);
        return;
      }

      if (!escrow.autoReleaseAt || new Date() < escrow.autoReleaseAt) {
        this.logger.warn(`Auto-release deadline not reached for ${escrowId}`);
        await this.redis.del(redisLockKey);
        return;
      }

      const result = await this.releaseEscrowInternal(
        escrowId,
        escrow.buyerId,
        {
          automated: true,
          reason: 'Auto-release deadline reached',
        },
      );

      await this.redis.del(redisLockKey);
      this.logger.log(
        `[LOCK] Released auto-release lock for escrow ${escrowId}`,
      );

      return result;
    } catch (error) {
      await this.redis.del(redisLockKey);
      this.logger.error(`Auto-release failed for ${escrowId}`, error);
      throw error;
    }
  }

  private async releaseEscrowInternal(
    escrowId: string,
    buyerId: string,
    options: { automated: boolean; reason: string },
  ) {
    const redisLockKey = `escrow:release:${escrowId}`;
    const lockAcquired = await this.redis.set(
      redisLockKey,
      '1',
      'EX',
      30,
      'NX',
    );

    if (lockAcquired !== 'OK') {
      this.logger.warn(
        `[LOCK] Escrow ${escrowId} release already in progress (internal)`,
      );
      throw new ConflictException('Release already in progress');
    }

    this.logger.log(
      `[LOCK] Acquired internal release lock for escrow ${escrowId}`,
    );

    try {
      const result = await this.prisma.$transaction(
        async (tx) => {
          const escrowRows: any[] = await tx.$queryRawUnsafe(
            `SELECT e.id, e.status, e."buyerId", e."sellerId", e.amount, e.fee, e.reference
           FROM escrows e WHERE e.id = $1 FOR UPDATE`,
            escrowId,
          );

          if (!escrowRows || escrowRows.length === 0)
            throw new NotFoundException('Escrow not found');

           const escrow = escrowRows[0];
          if (escrow.buyerId !== buyerId)
            throw new ForbiddenException('Buyer mismatch');
          if (
            escrow.status !== 'FUNDED' &&
            escrow.status !== 'GOODS_DELIVERED'
          ) {
            throw new BadRequestException(`Invalid status: ${escrow.status}`);
          }

          // ✅ FIXED: Calculate amounts correctly based on fee
          const releaseAmount = new Decimal(escrow.amount);
          const feeAmount = new Decimal(escrow.fee);
          const hasFee = feeAmount.greaterThan(0);

          // Total in escrow ONLY includes fee if fee > 0
          const totalInEscrow = hasFee 
            ? releaseAmount.plus(feeAmount) 
            : releaseAmount;

          const sellerWalletRows: any[] = await tx.$queryRawUnsafe(
            `SELECT id, balance, "isFrozen" FROM accounts WHERE "userId" = $1 AND type = 'LIABILITY' AND "isActive" = true FOR UPDATE`,
            escrow.sellerId,
          );

          if (!sellerWalletRows || sellerWalletRows.length === 0)
            throw new NotFoundException('Seller wallet not found');

          const sellerWallet = sellerWalletRows[0];
          if (sellerWallet.isFrozen)
            throw new BadRequestException('Seller wallet frozen');

          const holdAccount = await tx.account.findFirst({
            where: { escrowId },
          });
          if (!holdAccount)
            throw new NotFoundException('Hold account not found');

          const platformFeesAccount = await tx.account.findFirst({
            where: {
              code: 'PLATFORM_FEES',
              isActive: true,
            },
          });
          if (!platformFeesAccount)
            throw new NotFoundException('Platform fees account not found');

          const entries = [
            {
              accountId: holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: totalInEscrow,
              description: `Auto-release - ${escrow.reference}`,
            },
            {
              accountId: sellerWallet.id,
              entryType: EntryType.CREDIT,
              amount: releaseAmount,
              description: `Auto-release - ${escrow.reference}`,
            },
          ];

          // ✅ FIXED: Only add fee entry if fee > 0
          if (hasFee) {
            entries.push({
              accountId: platformFeesAccount.id,
              entryType: EntryType.CREDIT,
              amount: feeAmount,
              description: `Platform fee - ${escrow.reference}`,
            });
          }

          const transaction = await this.accounting.createTransaction(
            `escrow-autorelease-${escrow.id}`,
            {
              type: TransactionType.ESCROW_RELEASE,
              description: `Auto-release ${escrow.reference} - ${options.reason}`,
              amount: releaseAmount,
              fee: feeAmount,
              userId: escrow.sellerId,
              escrowId: escrow.id,
              metadata: options,
            },
            entries,
            tx,
          );

          await tx.escrow.update({
            where: { id: escrow.id },
            data: { status: EscrowStatus.COMPLETED, completedAt: new Date() },
          });

          const escrowWithChat = await tx.escrow.findUnique({
            where: { id: escrowId },
            include: { chat: true },
          });

          if (escrowWithChat?.chat) {
            await this.chat.injectSystemMessage({
              chatId: escrowWithChat.chat.id,
              content: `✅ Auto-released to seller: GHS ${releaseAmount}${hasFee ? `\nFee: GHS ${feeAmount}` : ''}\nReason: ${options.reason}`,
              type: MessageType.ESCROW_EVENT,
              metadata: {
                escrowId: escrow.id,
                status: 'COMPLETED',
                transactionRef: transaction.reference,
                automated: true,
              },
            });
          }

          this.logger.log(
            `✅ Auto-released ${escrow.id} (${transaction.reference})`,
          );

          return {
            escrow: escrowWithChat,
            transaction,
            message: 'Auto-release completed.',
          };
        },
        {
          isolationLevel: 'ReadCommitted',
          timeout: 10000,
          maxWait: 5000,
        },
      );

      await this.redis.del(redisLockKey);
      this.logger.log(
        `[LOCK] Released internal release lock for escrow ${escrowId}`,
      );

      return result;
    } catch (error) {
      await this.redis.del(redisLockKey);
      this.logger.error(`Internal release failed for ${escrowId}`, error);
      this.logger.warn(
        `[LOCK] Released internal release lock after error for escrow ${escrowId}`,
      );
      throw error;
    }
  }

  /**
   * Get user's escrows with pagination
   * 
   * FIXES:
   * 1. ✅ Pagination (page/limit)
   * 2. ✅ N+1 query prevention (Promise.all for count + data)
   * 3. ✅ Consistent error handling
   */
  async getUserEscrows(
    userId: string,
    role?: 'buyer' | 'seller',
    page: number = 1,
    limit: number = 20,
  ) {
    try {
      const skip = (page - 1) * limit;

      // Build where clause
      const where: any = {};
      if (role === 'buyer') {
        where.buyerId = userId;
      } else if (role === 'seller') {
        where.sellerId = userId;
      } else {
        where.OR = [{ buyerId: userId }, { sellerId: userId }];
      }

      // ✅ FIX: Fetch data and count concurrently (prevent N+1)
      const [escrows, total] = await Promise.all([
        this.prisma.escrow.findMany({
          where,
          include: {
            buyer: {
              select: { id: true, firstName: true, lastName: true, email: true },
            },
            seller: {
              select: { id: true, firstName: true, lastName: true, email: true },
            },
            chat: { select: { id: true } },
          },
          orderBy: { createdAt: 'desc' },
          skip,
          take: limit,
        }),
        this.prisma.escrow.count({ where }),
      ]);

      return {
        data: escrows,
        pagination: {
          page,
          limit,
          total,
          totalPages: Math.ceil(total / limit),
          hasMore: skip + escrows.length < total,
        },
      };
    } catch (error) {
      // ✅ FIX: Domain error translation
      if (error instanceof NotFoundException || error instanceof ForbiddenException) {
        throw error;
      }

      this.logger.error('Failed to fetch user escrows', {
        userId,
        role,
        page,
        limit,
        error: error instanceof Error ? error.message : String(error),
      });

      throw new InternalServerErrorException(
        'Failed to retrieve escrows due to a system error',
      );
    }
  }

  /**
   * Get dashboard statistics for user
   */
  async getDashboardStats(userId: string): Promise<DashboardStatsDto> {
  
    const [
      buyerVolumeResult, 
      sellerVolumeResult, 
      fundsUnderProtectionResult,
      disputedFundsResult, // ✅ ADD THIS LINE - Query for disputed funds
      pendingFundingCount, 
      pendingReleaseCount, 
      totalDisputeCount,   
      completedCount,      
      cancelledCount,
      shippedCount,
      deliveredCount,
      fundedCount,
      buyerTotalCount,
      buyerActiveCount,
      buyerCompletedCount,
      sellerTotalCount,
      sellerActiveCount,
      sellerCompletedCount,
      totalEscrowsCount,
      recentActivity,
    ] = await this.prisma.$transaction([
      
      // 1. Buyer Commitment - ALL ACTIVE ESCROWS where user is BUYER
      this.prisma.escrow.aggregate({
        _sum: { amount: true },
        where: { 
          buyerId: userId, 
          status: {
            in: [
              EscrowStatus.FUNDED,
              EscrowStatus.GOODS_SHIPPED,
              EscrowStatus.GOODS_DELIVERED,
            ]
          }
        },
      }),

      // 2. Seller Exposure - ALL ACTIVE ESCROWS where user is SELLER
      this.prisma.escrow.aggregate({
        _sum: { amount: true },
        where: { 
          sellerId: userId, 
          status: {
            in: [
              EscrowStatus.FUNDED,
              EscrowStatus.GOODS_SHIPPED,
              EscrowStatus.GOODS_DELIVERED,
            ]
          }
        },
      }),

      // 3. Funds Under Protection - BOTH BUYER AND SELLER
      this.prisma.escrow.aggregate({
        _sum: { amount: true },
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
          status: {
            in: [
              EscrowStatus.FUNDED,
              EscrowStatus.GOODS_SHIPPED,
              EscrowStatus.GOODS_DELIVERED,
            ],
          },
        },
      }),
      
      // ✅ 4. ADD THIS QUERY - Disputed Funds Amount
      this.prisma.escrow.aggregate({
        _sum: { amount: true },
        where: {
          OR: [{ buyerId: userId }, { sellerId: userId }],
          status: EscrowStatus.DISPUTED,
        },
      }),
      
      // 5. pendingFunding (PENDING for buyer)
      this.prisma.escrow.count({
        where: { buyerId: userId, status: EscrowStatus.PENDING },
      }),

      // 6. pendingRelease (FUNDED for buyer)
      this.prisma.escrow.count({
        where: { buyerId: userId, status: EscrowStatus.FUNDED },
      }),

      // 7. totalDisputeCount (DISPUTED for both)
      this.prisma.escrow.count({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], status: EscrowStatus.DISPUTED },
      }),
      
      // 8. completedEscrows (COMPLETED for both)
      this.prisma.escrow.count({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], status: EscrowStatus.COMPLETED },
      }),

      // 9. cancelledEscrows (CANCELLED for both)
      this.prisma.escrow.count({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], status: EscrowStatus.CANCELLED },
      }),

      // 10. goodsShippedEscrows (GOODS_SHIPPED for both)
      this.prisma.escrow.count({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], status: EscrowStatus.GOODS_SHIPPED },
      }),
      
      // 11. goodsDeliveredEscrows (GOODS_DELIVERED for both)
      this.prisma.escrow.count({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], status: EscrowStatus.GOODS_DELIVERED },
      }),
      
      // 12. fundedEscrows (FUNDED for both)
      this.prisma.escrow.count({
        where: { 
          OR: [{ buyerId: userId }, { sellerId: userId }], 
          status: EscrowStatus.FUNDED 
        },
      }),
      
      // 13. buyerTotal
      this.prisma.escrow.count({
        where: { buyerId: userId, status: { notIn: [EscrowStatus.CANCELLED, EscrowStatus.REFUNDED] } },
      }),
      
      // 14. buyerActive
      this.prisma.escrow.count({
        where: { buyerId: userId, status: { in: [EscrowStatus.PENDING, EscrowStatus.FUNDED] } },
      }),

      // 15. buyerCompleted
      this.prisma.escrow.count({
        where: { buyerId: userId, status: EscrowStatus.COMPLETED },
      }),
      
      // 16. sellerTotal
      this.prisma.escrow.count({
        where: { sellerId: userId, status: { notIn: [EscrowStatus.CANCELLED, EscrowStatus.REFUNDED] } },
      }),
      
      // 17. sellerActive
      this.prisma.escrow.count({
        where: { sellerId: userId, status: { in: [EscrowStatus.PENDING, EscrowStatus.FUNDED] } },
      }),

      // 18. sellerCompleted
      this.prisma.escrow.count({
        where: { sellerId: userId, status: EscrowStatus.COMPLETED },
      }),
      
      // 19. totalEscrowsCount
      this.prisma.escrow.count({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], 
                status: { notIn: [EscrowStatus.CANCELLED, EscrowStatus.REFUNDED] }
              },
      }),

      // 20. Recent Activity
      this.prisma.escrow.findMany({
        where: { OR: [{ buyerId: userId }, { sellerId: userId }], status: { notIn: [EscrowStatus.REFUNDED] } },
        select: {
          id: true,
          itemDescription: true,
          status: true,
          amount: true,
          createdAt: true,
          buyerId: true,
        },
        orderBy: { createdAt: 'desc' },
        take: 5,
      }),
    ]);

    // Calculate values
    const totalSaleValue = sellerVolumeResult._sum.amount?.toNumber() || 0;
    const totalPurchaseValue = buyerVolumeResult._sum.amount?.toNumber() || 0;
    const fundsUnderProtection = fundsUnderProtectionResult._sum.amount?.toNumber() || 0;
    const disputedFundsAmount = disputedFundsResult._sum.amount?.toNumber() || 0; // ✅ ADD THIS LINE
    
    const totalVolume = (
      (sellerVolumeResult._sum.amount || new Decimal(0)).plus(
        buyerVolumeResult._sum.amount || new Decimal(0),
      )
    ).toFixed(2);
    
    // Return DTO
    return {
      totalEscrows: totalEscrowsCount,
      totalVolume,
      pendingFunding: pendingFundingCount,
      pendingRelease: pendingReleaseCount, 
      inDispute: totalDisputeCount, 
      totalSaleValue,
      totalPurchaseValue,
      fundsUnderProtection,
      disputedFundsAmount, // ✅ ADD THIS LINE - Include in return object
      fundedEscrows: fundedCount,
      completedEscrows: completedCount,
      cancelledEscrows: cancelledCount,
      disputedEscrows: totalDisputeCount,
      goodsShippedEscrows: shippedCount,
      goodsDeliveredEscrows: deliveredCount,
      
      stats: {
        asBuyer: {
          total: buyerTotalCount,
          active: buyerActiveCount,
          completed: buyerCompletedCount,
          volume: (buyerVolumeResult._sum.amount || new Decimal(0)).toFixed(2),
        },
        asSeller: {
          total: sellerTotalCount,
          active: sellerActiveCount,
          completed: sellerCompletedCount,
          volume: (sellerVolumeResult._sum.amount || new Decimal(0)).toFixed(2),
        },
      },
      recentActivity: recentActivity.map(escrow => ({
          id: escrow.id,
          description: escrow.itemDescription || 'N/A',
          status: escrow.status as any,
          amount: escrow.amount.toFixed(2),
          createdAt: escrow.createdAt,
          buyerId: escrow.buyerId,
      })),
    } as DashboardStatsDto;
  }

  async getEscrow(escrowId: string, userId: string) {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: {
        buyer: {
          select: { id: true, firstName: true, lastName: true, email: true, phone: true, isOnline: true, lastSeen: true },
        },
        seller: {
          select: { id: true, firstName: true, lastName: true, email: true, phone: true, isOnline: true, lastSeen: true },
        },
        chat: { select: { id: true } },
        dispute: true,
      },
    });

    if (!escrow) throw new NotFoundException('Escrow not found');
    if (escrow.buyerId !== userId && escrow.sellerId !== userId) {
      throw new ForbiddenException('Not authorized');
    }

    return escrow;
  }

  async markAsShipped(escrowId: string, userId: string) {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new NotFoundException('Escrow not found');
    }

    if (escrow.sellerId !== userId) {
      throw new ForbiddenException('Only seller can mark as shipped');
    }

    if (escrow.status !== 'FUNDED') {
      throw new BadRequestException('Escrow must be funded to mark as shipped');
    }

    const updated = await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status: 'GOODS_SHIPPED',
        shippedAt: new Date(),
      },
      include: {
        buyer: true,
        seller: true,
      },
    });

    // CRITICAL FIX: Clear deadlines when goods shipped
    await this.escrowTimerService.clearDeadlines(escrowId);
    this.logger.log(`✅ Cleared deadlines for shipped escrow ${escrowId}`);

    return {
      status: 'success',
      message: 'Goods marked as shipped',
      escrow: updated,
    };
  }

  /**
   * Cancel escrow with refund (used by timer service for auto-cancellation)
   */
  async cancelEscrowWithRefund(
    escrowId: string,
    reason: string,
    isAutomatic: boolean = false,
  ) {
    return await this.prisma.$transaction(async (tx) => {
      const escrow = await tx.escrow.findUnique({
        where: { id: escrowId },
        include: { 
          transactions: true,
          buyer: true,
          seller: true,
        },
      });

      if (!escrow) {
        throw new NotFoundException('Escrow not found');
      }

      if (escrow.status !== 'FUNDED') {
        throw new BadRequestException('Can only refund funded escrows');
      }

      // Get accounts
      const holdAccount = await tx.account.findFirst({
        where: { escrowId: escrowId },
      });

      const floatAccount = await tx.account.findFirst({
        where: { code: 'FLOAT_MTN', type: 'ASSET' },
      });

      if (!holdAccount || !floatAccount) {
        throw new InternalServerErrorException('Required accounts not found');
      }

      const amount = new Decimal(escrow.amount);
      const fee = new Decimal(escrow.fee);
      const totalAmount = amount.plus(fee);

      // Create refund accounting entries
      const entries = [
        // DEBIT escrow hold (money leaves escrow)
        {
          accountId: holdAccount.id,
          entryType: EntryType.DEBIT,
          amount: amount,
          description: `Refund - ${escrow.reference} - ${reason}`,
        },
        // CREDIT float (money returns to float for MTN refund)
        {
          accountId: floatAccount.id,
          entryType: EntryType.CREDIT,
          amount: totalAmount,
          description: `Refund to buyer - ${escrow.reference}`,
        },
      ];

      // Add fee refund if applicable
      if (fee.greaterThan(0)) {
        const platformFeesAccount = await tx.account.findFirst({
          where: { code: 'PLATFORM_FEES', type: 'REVENUE' },
        });

        if (platformFeesAccount) {
          entries.push({
            accountId: platformFeesAccount.id,
            entryType: EntryType.DEBIT,
            amount: fee,
            description: `Fee refund - ${escrow.reference}`,
          });
        }
      }

      // Create refund transaction
      await this.accounting.createTransaction(
        `escrow-refund-${escrowId}`,
        {
          type: TransactionType.ESCROW_REFUND,
          description: `Escrow refund - ${reason}`,
          amount: amount,
          fee: fee,
          userId: escrow.buyerId,
          escrowId: escrowId,
        },
        entries,
        tx,
      );

      // Update escrow status
      await tx.escrow.update({
        where: { id: escrowId },
        data: {
          status: 'CANCELLED',
          cancelledAt: new Date(),
          cancellationReason: reason,
          autoRefunded: isAutomatic,
        },
      });

      // Initiate MTN refund disbursement
      try {
        await this.mtnService.initiateDisbursement({
          amount: totalAmount.toNumber(),
          currency: 'GHS',
          phoneNumber: escrow.buyer.phone,
          externalId: `REFUND-${escrow.reference}`,
          payeeNote: `Escrow refund - ${reason}`,
        });
        
        this.logger.log(`✅ MTN refund initiated for escrow ${escrowId} - Amount: ${totalAmount.toString()}`);
      } catch (mtnError) {
        this.logger.error(`⚠️ MTN refund failed for escrow ${escrowId}`, mtnError);
        // Don't throw - escrow is already cancelled, we'll retry refund later
      }

      // Clear deadlines
      await this.escrowTimerService.clearDeadlines(escrowId);

      // Send notification to buyer
      await tx.notification.create({
        data: {
          userId: escrow.buyerId,
          type: 'PUSH',
          channel: 'MOBILE',
          title: 'Escrow Cancelled',
          body: `Escrow #${escrow.reference} was cancelled. Refund initiated.`,
          data: {
            type: 'escrow',
            escrowId,
            status: 'CANCELLED',
          },
          status: 'PENDING',
        },
      });

      this.logger.log(`✅ Escrow ${escrowId} cancelled and refunded: ${reason}`);

      return escrow;
    }, {
      isolationLevel: 'Serializable',
      timeout: 15000,
    });
  }

  async markAsDelivered(escrowId: string, userId: string) {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new NotFoundException('Escrow not found');
    }

    if (escrow.buyerId !== userId) {
      throw new ForbiddenException('Only buyer can mark as delivered');
    }

    if (escrow.status !== 'GOODS_SHIPPED') {
      throw new BadRequestException('Goods must be shipped before marking as delivered');
    }

    const updated = await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status: 'GOODS_DELIVERED',
        deliveredAt: new Date(),
      },
      include: {
        buyer: true,
        seller: true,
      },
    });

    return {
      status: 'success',
      message: 'Goods marked as delivered',
      escrow: updated,
    };
  }

  private async checkRateLimit(
    userId: string,
    operation: string,
  ): Promise<void> {
    const key = `ratelimit:${operation}:${userId}`;
    const attempts = await this.redis.incr(key);

    if (attempts === 1) await this.redis.expire(key, 60);

    if (attempts > 100) {
      this.logger.warn(`Rate limit exceeded for ${userId} on ${operation}`);
      throw new BadRequestException(
        'Rate limit exceeded. Max 100 attempts per minute.',
      );
    }
  }

  private generateReference(): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = Math.random().toString(36).substring(2, 8).toUpperCase();
    return `ESC${timestamp}${random}`;
  }
}