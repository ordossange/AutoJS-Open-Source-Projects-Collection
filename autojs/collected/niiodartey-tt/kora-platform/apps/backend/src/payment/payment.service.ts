import {
  Injectable,
  Logger,
  BadRequestException,
  NotFoundException,
  ConflictException,              
  InternalServerErrorException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AccountingService } from '../accounting/accounting.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import {
  PaymentMethod,
  PaymentStatus,
  TransactionType,
  EntryType,
  AccountType,
} from '@prisma/client';
import { Prisma } from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';
import { IPaymentProvider } from './providers/payment-provider.interface';
import { MtnMomoService } from './providers/mtn/mtn.service';
import { VodafoneService } from './providers/vodafone/vodafone.service';
import { AirtelTigoService } from './providers/airteltigo/airteltigo.service';
import { maskPhone } from '../common/utils/mask-pii';
import { randomUUID } from 'crypto';
import { CreateLedgerEntryDto } from '../accounting/dto/create-ledger-entry.dto'; 
import { DistributedLockService } from '../common/services/distributed-lock.service'; 

interface LedgerEntryInput {
  accountId: string;
  contraAccountId?: string;
  entryType: EntryType;
  amount: Decimal | number;
  description: string;
}

interface DepositRequest {
  userId: string;
  amount: number;
  currency?: string;
  method: PaymentMethod;
  phoneNumber: string;
  ipAddress?: string;
  userAgent?: string;
}

interface DepositResponse {
  paymentId: string;
  reference: string;
  amount: number;
  status: PaymentStatus;
  providerReference: string;
  message: string;
}

@Injectable()
export class PaymentService {
  private readonly logger = new Logger(PaymentService.name);
  private readonly providers: Map<string, IPaymentProvider> = new Map();

  constructor(
    private prisma: PrismaService,
    private accounting: AccountingService,
    private accountingService: AccountingService,  
    private lockService: DistributedLockService,
    @InjectRedis() private redis: Redis,
    private mtnService: MtnMomoService,
    // private vodafoneService: VodafoneService,
    // private airtelTigoService: AirtelTigoService,
  ) {
    // Register providers
    this.providers.set('MOMO_MTN', mtnService);
    // this.providers.set('MOMO_VODAFONE', vodafoneService);
    // this.providers.set('MOMO_AIRTELTIGO', airtelTigoService);
  }

  // Float accounts are created via prisma/seed.ts or migrations
  // No runtime initialization needed - they are infrastructure accounts

  /**
   * Get provider for payment method
   */
  private getProvider(method: PaymentMethod): IPaymentProvider {
    const provider = this.providers.get(method);

    if (!provider) {
      this.logger.error(
        `Payment method not supported: ${method}. Available: ${Array.from(this.providers.keys()).join(', ')}`,
      );
      throw new BadRequestException(`Payment method ${method} not supported`);
    }

    return provider;
  }

  /**
   * Calculate fees based on payment method and amount
   */
  private calculateFee(method: PaymentMethod, amount: number): number {
    // Ghana MoMo fees (example - adjust based on actual rates)
    if (method.startsWith('MOMO_')) {
      // Flat fee structure
      if (amount <= 100) return 0;
      if (amount <= 500) return 2;
      if (amount <= 1000) return 5;
      return amount * 0.01; // 1% for large amounts
    }

    return 0;
  }

  /**
   * Initiate deposit (wallet funding)
   *
   * Flow:
   * 1. Create Payment record (PENDING)
   * 2. Create Transaction record (PENDING)
   * 3. Call provider to initiate collection
   * 4. Update Payment with provider reference
   * 5. Wait for webhook callback to complete
   */
  async initiateDeposit(request: DepositRequest): Promise<DepositResponse> {
    const {
      userId,
      amount,
      currency = 'GHS',
      method,
      phoneNumber,
      ipAddress,
      userAgent,
    } = request;

    // Validate amount
    if (amount <= 0) {
      throw new BadRequestException('Amount must be greater than 0');
    }

    // Get provider and validate phone number
    const provider = this.getProvider(method);

    if (!provider.validatePhoneNumber(phoneNumber)) {
      throw new BadRequestException(
        `Invalid phone number for ${provider.getProviderName()}. Please check the number and try again.`,
      );
    }

    // Calculate fee
    const fee = this.calculateFee(method, amount);
    const totalAmount = amount + fee;

    // Get user's ASSET account (wallet)
    const userAccount = await this.prisma.account.findFirst({
      where: {
        userId,
        type: 'LIABILITY',
        isActive: true,
      },
    });

    if (!userAccount) {
      throw new NotFoundException(
        'User wallet not found. Please contact support.',
      );
    }

    // Get provider float account (LIABILITY - we owe the provider)
    const providerAccountCode = provider.getProviderAccountCode();
    const providerAccount = await this.prisma.account.findUnique({
      where: { code: providerAccountCode },
    });

    if (!providerAccount) {
      this.logger.error(
        `Provider float account not found: ${providerAccountCode}`,
      );
      throw new BadRequestException(
        'Payment provider not configured. Please contact support.',
      );
    }

    // Generate idempotency key with UUID for true uniqueness
    const idempotencyKey = `deposit:${userId}:${randomUUID()}`;

    try {
      // Create payment record
      const payment = await this.prisma.payment.create({
        data: {
          reference: this.generatePaymentReference('DEP'),
          method,
          provider: provider.getProviderName(), // Keep provider as field, NOT in metadata
          amount: new Decimal(amount),
          fee: new Decimal(fee),
          currency,
          status: PaymentStatus.PENDING,
          phoneNumber,
          metadata: {
            userId,
            initiatedAt: new Date().toISOString(),
          },
          expiresAt: new Date(Date.now() + 10 * 60 * 1000), // 10 minutes
        },
      });

      // SECURITY: Mask phone in logs
      this.logger.log(`Payment created: ${payment.reference}`, {
        paymentId: payment.id,
        userId,
        amount,
        method,
        phone: maskPhone(phoneNumber), // PII MASKED
      });

      // Create transaction record (PENDING - will complete on webhook)
      const transaction = await this.prisma.transaction.create({
        data: {
          reference: this.generateTransactionReference('DEP'),
          idempotencyKey,
          type: TransactionType.DEPOSIT,
          description: `Wallet deposit via ${provider.getProviderName()} MoMo`,
          status: 'PENDING',
          amount: new Decimal(amount),
          fee: new Decimal(fee),
          totalAmount: new Decimal(totalAmount),
          currency,
          userId,
          paymentId: payment.id,
          metadata: {
            method,
            phoneNumber: maskPhone(phoneNumber), // PII MASKED in metadata
            providerAccountCode,
          },
          ipAddress,
          userAgent,
        },
      });

      this.logger.log(`Transaction created: ${transaction.reference}`, {
        transactionId: transaction.id,
        paymentId: payment.id,
      });

      // Initiate provider collection
      let providerReference: string;

      try {
        providerReference = await provider.initiateCollection({
          amount: totalAmount,
          currency,
          phoneNumber,
          externalId: payment.id, // Our payment ID
          description: `Kora Wallet Deposit - ${payment.reference}`,
        });

        this.logger.log(`Provider collection initiated: ${providerReference}`, {
          provider: provider.getProviderName(),
          paymentId: payment.id,
          amount: totalAmount,
        });
      } catch (error: any) {
        this.logger.error('Provider collection failed', {
          error: error.message,
          paymentId: payment.id,
        });

        // Update payment and transaction as FAILED
        await this.prisma.payment.update({
          where: { id: payment.id },
          data: {
            status: PaymentStatus.FAILED,
            failedAt: new Date(),
            metadata: {
              error: error.message,
            },
          },
        });

        await this.prisma.transaction.update({
          where: { id: transaction.id },
          data: {
            status: 'FAILED',
            errorMessage: error.message,
          },
        });

        throw new BadRequestException(
          `Failed to initiate payment: ${error.message}`,
        );
      }

      // Update payment with provider reference
      await this.prisma.payment.update({
        where: { id: payment.id },
        data: {
          providerReference,
          status: PaymentStatus.PROCESSING,
        },
      });

      return {
        paymentId: payment.id,
        reference: payment.reference,
        amount,
        status: PaymentStatus.PROCESSING,
        providerReference,
        message: `Please approve the payment on your ${provider.getProviderName()} phone (${maskPhone(phoneNumber)})`,
      };
    } catch (error) {
      this.logger.error('Deposit initiation failed', error);
      throw error;
    }
  }


  /**
   * ✅ CORRECTED: Proper deposit accounting flow using provider float model
   * 
   * ACCOUNTING MODEL CLARIFICATION:
   * 
   * Provider Float Account = ASSET (cash we control via provider relationship)
   * - When user deposits via MTN, our float balance INCREASES
   * - Float increases (DEBIT on ASSET) as we receive funds
   * - User wallet increases (CREDIT on LIABILITY)
   * 
   * CORRECT FLOW (3 entries, BALANCED):
   * 1. DEBIT Provider Float (ASSET ↑) - ₵100 (amount + fee)
   * 2. CREDIT User Wallet (LIABILITY ↑) - ₵95 (net amount)
   * 3. CREDIT Platform Fees (REVENUE ↑) - ₵5 (fee earned)
   * 
   * LEDGER BALANCE: ∑ Debits (₵100) = ∑ Credits (₵95 + ₵5) ✓
   * 
   * REMOVED: Self-cancelling entries from previous version
   * REMOVED: BANK_CASH entry (settlement happens separately via reconciliation)
   * 
   * CRITICAL: DEBIT on ASSET = Increase (not decrease)
   * CRITICAL FIX: availableBalance must be updated alongside balance
   */

  async completeDeposit(paymentId: string): Promise<any> {
    const lockKey = `payment:complete:${paymentId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 180);

    if (!lockToken) {
      throw new ConflictException('Payment completion already in progress');
    }

    try {
      // ============================================================================
      // STEP 1: DURABLE IDEMPOTENCY CHECK (DB-LEVEL)
      // ============================================================================
      const existingLedger = await this.prisma.ledgerEntry.count({
        where: {
          transaction: {
            paymentId,
          },
        },
      });

      if (existingLedger > 0) {
        this.logger.warn('Payment already has ledger entries - idempotent return', {
          paymentId,
          ledgerCount: existingLedger,
        });

        // Ensure status is COMPLETED
        await this.prisma.payment.updateMany({
          where: {
            id: paymentId,
            status: { not: PaymentStatus.COMPLETED },
          },
          data: { status: PaymentStatus.COMPLETED },
        });

        return { status: 'completed', message: 'Already processed' };
      }

      // ============================================================================
      // STEP 2: ATOMIC TRANSACTION (STATUS + LEDGER + BALANCE UPDATE)
      // ============================================================================
      const result = await this.prisma.$transaction(
        async (tx: Prisma.TransactionClient) => { 
          // 1. Lock payment row
          const rows: any[] = await tx.$queryRaw(
            Prisma.sql`SELECT id, status, amount, fee, metadata, provider FROM payments WHERE id = ${paymentId} FOR UPDATE`,
          );

          if (!rows || rows.length === 0) {
            throw new NotFoundException('Payment not found');
          }

          const payment = rows[0];

          // 2. Data validation and extraction
          const userId = payment.metadata?.userId as string;

          if (!userId) {
            throw new BadRequestException('Payment metadata missing userId');
          }

          if (payment.status === PaymentStatus.COMPLETED) {
            this.logger.warn('Payment already completed during lock acquisition', { paymentId });
            return { status: 'completed', message: 'Already processed' };
          }
          if (
            payment.status !== PaymentStatus.PROCESSING &&
            payment.status !== PaymentStatus.PENDING
          ) {
            throw new BadRequestException(`Cannot complete payment in status: ${payment.status}`);
          }

          const amount = new Decimal(payment.amount);
          const fee = new Decimal(payment.fee);
          const totalAmount = amount.plus(fee);

          // 3. Fetch Accounts
          const userWallet = await tx.account.findFirst({
            where: { userId: userId, type: AccountType.LIABILITY, isActive: true },
          });
          const providerAccountCode = this.getProviderAccountCode(payment.provider);
          const providerFloat = await tx.account.findUnique({ where: { code: providerAccountCode } });
          const platformFees = await tx.account.findUnique({ where: { code: 'PLATFORM_FEES' } });

          if (!userWallet || !providerFloat || !platformFees) {
            throw new BadRequestException('Required account not found.');
          }

          // 4. Build Ledger Entries
          const entries: LedgerEntryInput[] = [
            // DEBIT: Provider float increases (Asset +)
            { accountId: providerFloat.id, entryType: EntryType.DEBIT, amount: totalAmount, description: `${payment.provider} float received for user deposit` },
            // CREDIT: User wallet increases (Liability +)
            { accountId: userWallet.id, entryType: EntryType.CREDIT, amount, description: 'Wallet deposit credited' },
          ];

          if (fee.greaterThan(0)) {
            // CREDIT: Platform fees increase (Revenue +)
            entries.push({ accountId: platformFees.id, entryType: EntryType.CREDIT, amount: fee, description: 'Deposit fee revenue' });
          }

          // ============================================================================
          // CREATE TRANSACTION AND LEDGER ENTRIES DIRECTLY
          // ============================================================================
          const idempotencyKey = `deposit-complete:${paymentId}`;
          
          // A. CREATE TRANSACTION 
          const transaction = await tx.transaction.create({
            data: {
              idempotencyKey,
              type: TransactionType.DEPOSIT,
              description: `Deposit completed via ${payment.provider}`,
              amount,
              fee,
              reference: this.generateTransactionReference('DEP'),
              totalAmount: totalAmount,
              currency: 'GHS',
              status: 'COMPLETED',
              user: { connect: { id: userId } }, 
              payment: { connect: { id: paymentId } },
              metadata: {
                provider: payment.provider,
                completedAt: new Date().toISOString(),
                accountingModel: 'float-based',
              },
            },
          });
          
          // B. CREATE LEDGER ENTRIES
          const ledgerEntriesData = entries.map(entry => ({
            ...entry,
            transactionId: transaction.id,
            balanceAfter: new Decimal(0),
          }));

          await tx.ledgerEntry.createMany({
            data: ledgerEntriesData,
            skipDuplicates: true,
          });

          // ============================================================================
          // ✅ CRITICAL FIX: UPDATE ACCOUNT BALANCES (INCLUDING AVAILABLE BALANCE)
          // ============================================================================
          
          // 1. Update User Wallet Balance AND Available Balance
          await tx.account.update({
              where: { id: userWallet.id },
              data: { 
                balance: { increment: amount },
                availableBalance: { increment: amount }, // ✅ FIX: Update availableBalance
              }, 
          });

          // 2. Update Provider Float Balance AND Clear Held Balance
          // CRITICAL: Clear any held balance when deposit completes
          await tx.account.update({
              where: { id: providerFloat.id },
              data: { 
                balance: { increment: totalAmount },
                heldBalance: 0, // Clear any stuck holds
                availableBalance: { increment: totalAmount }, // Update available balance
              }, 
          });

          // 3. Update Platform Fees Account (If fee > 0)
          if (fee.greaterThan(0)) {
              await tx.account.update({
                  where: { id: platformFees.id },
                  data: { balance: { increment: fee } },
              });
          }

          // ============================================================================
          // UPDATE PAYMENT STATUS WITH CORRECT RELATIONSHIP SYNTAX
          // ============================================================================
          await tx.payment.update({
            where: { id: paymentId },
            data: {
              status: PaymentStatus.COMPLETED,
              paidAt: new Date(),
              transaction: { connect: { id: transaction.id } },
            },
          });

          this.logger.log('✅ Deposit completed successfully', {
            paymentId,
            transactionId: transaction.id,
            amount: amount.toString(),
            fee: fee.toString(),
            userId: userId,
            availableBalanceUpdated: true,
          });

          return {
            status: 'completed',
            amount: amount.toNumber(),
            fee: fee.toNumber(),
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
      this.logger.error('❌ Deposit completion failed', {
        paymentId,
        error: error instanceof Error ? error.message : String(error),
        stack: error instanceof Error ? error.stack : undefined,
      });
      throw error; 
    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  /**
   * Helper: Get provider account code
   */
  private getProviderAccountCode(provider: string): string {
    const providerMap: Record<string, string> = {
      MTN: 'FLOAT_MTN',
      MTN_MOMO: 'FLOAT_MTN',
      VODAFONE: 'FLOAT_VODAFONE',
      VODAFONE_CASH: 'FLOAT_VODAFONE',
      AIRTEL: 'FLOAT_AIRTEL',
      AIRTELTIGO_MONEY: 'FLOAT_AIRTEL',
    };

    return providerMap[provider.toUpperCase()] || 'FLOAT_MTN';
  }

  // ============================================================================
  // ACCOUNTING MODEL EXPLANATION (FOR DOCUMENTATION)
  // ============================================================================
  /**
   * WHY THIS MODEL IS CORRECT:
   * 
   * 1. Provider Float = ASSET Account
   *    - Represents cash we control through provider relationship
   *    - When user deposits ₵100 via MTN:
   *      * Our MTN float balance INCREASES by ₵100 (DEBIT on ASSET)
   *      * User's wallet increases by ₵95 (CREDIT on LIABILITY)
   *      * Platform earns ₵5 fee (CREDIT on REVENUE)
   * 
   * 2. Balanced Ledger Equation:
   *    - Total Debits = ₵100 (provider float)
   *    - Total Credits = ₵95 (user) + ₵5 (fee) = ₵100
   *    - ∑ Debits = ∑ Credits ✓
   * 
   * 3. BANK_CASH Not Involved
   *    - Bank cash settlement happens separately via reconciliation
   *    - Deposit flow only tracks: float increase → user wallet increase
   *    - Daily reconciliation ensures float matches actual provider balance
   * 
   * 4. Typical Real-World Flow:
   *    User Action: User sends ₵100 via MTN MoMo
   *    Provider: MTN credits our float account (we receive the funds)
   *    Our System: We DEBIT our float (asset increases), CREDIT user wallet
   *    Settlement: Daily/weekly we settle actual cash with MTN
   * 
   * CRITICAL: DEBIT on ASSET = Increase
   * - When cash comes into our float account, we DEBIT the asset
   * - This increases our available float balance
   * - The corresponding CREDIT to user wallet creates our liability
   */

  /**
   * Check payment status
   */
  async checkPaymentStatus(
    paymentId: string,
    autoComplete = false,
  ): Promise<any> {
    const payment = await this.prisma.payment.findUnique({
      where: { id: paymentId },
      include: { transaction: true },
    });

    if (!payment) {
      throw new NotFoundException('Payment not found');
    }

    // If already completed, return cached status
    if (
      payment.status === PaymentStatus.COMPLETED ||
      payment.status === PaymentStatus.FAILED
    ) {
      return {
        reference: payment.reference,
        status: payment.status,
        amount: payment.amount.toNumber(),
        currency: payment.currency,
        paidAt: payment.paidAt,
      };
    }

    // Query provider for latest status
    if (payment.providerReference) {
      const provider = this.getProvider(payment.method);

      try {
        const providerStatus = await provider.checkPaymentStatus(
          payment.providerReference,
        );

        // Update payment status
        const newStatus =
          providerStatus.status === 'COMPLETED'
            ? PaymentStatus.COMPLETED
            : providerStatus.status === 'FAILED'
              ? PaymentStatus.FAILED
              : PaymentStatus.PROCESSING;

        await this.prisma.payment.update({
          where: { id: payment.id },
          data: { status: newStatus },
        });

        // Only auto-complete if explicitly requested
        if (providerStatus.status === 'COMPLETED' && autoComplete) {
          this.logger.log(
            `Auto-completing payment ${payment.id} via status check`,
          );
          await this.completeDeposit(payment.id);
        } else if (providerStatus.status === 'COMPLETED' && !autoComplete) {
          this.logger.debug(
            `Payment ${payment.id} is COMPLETED but autoComplete=false, not processing`,
          );
        }

        return {
          reference: payment.reference,
          status: providerStatus.status,
          amount: payment.amount.toNumber(),
          currency: payment.currency,
        };
      } catch (error) {
        this.logger.error('Failed to check provider status', {
          error,
          paymentId,
          providerReference: payment.providerReference,
        });
      }
    }

    // Return cached status if provider check fails
    return {
      reference: payment.reference,
      status: payment.status,
      amount: payment.amount.toNumber(),
      currency: payment.currency,
    };
  }

  /**
   * Update payment status from webhook
   * Called by WebhooksService
   */
  async updatePaymentFromWebhook(
    paymentId: string,
    data: {
      status: PaymentStatus;
      providerReference?: string;
      providerResponse?: any;
    },
  ) {
    const lockKey = `payment:update:${paymentId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 30);

    if (!lockToken) {
      this.logger.warn(`Payment ${paymentId} update already in progress`);
      throw new ConflictException('Payment update in progress');
    }

    try {
      const payment = await this.prisma.payment.findUnique({
        where: { id: paymentId },
      });

      if (!payment) {
        throw new NotFoundException('Payment not found');
      }

      // ✅ FIX: Only update webhook metadata, NOT status
      // Status will be updated by completeDeposit
      await this.prisma.payment.update({
        where: { id: paymentId },
        data: {
          lastWebhookAt: new Date(),
          webhookAttempts: { increment: 1 },
        },
      });

      // Complete deposit if successful
      if (data.status === PaymentStatus.COMPLETED) {
        const existingLedger = await this.prisma.ledgerEntry.count({
          where: {
            transaction: {
              paymentId: payment.id,
            },
          },
        });

        if (existingLedger > 0) {
          this.logger.warn('Payment already has ledger entries', {
            paymentId: payment.id,
          });
          return { updated: true, reason: 'idempotent' };
        }

        try {
          await this.completeDeposit(payment.id);
        } catch (error: any) {
          if (error.code === 'P2002') {
            this.logger.warn('Duplicate deposit caught', { paymentId });
            return { updated: true, reason: 'duplicate_caught' };
          }
          throw error;
        }
      }

      this.logger.log('Payment updated from webhook', {
        paymentId,
        status: data.status,
        providerReference: data.providerReference,
      });

      return { updated: true, reason: 'success' };
    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  /**
   * Generate payment reference
   */
  private generatePaymentReference(prefix: string): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = Math.random().toString(36).substring(2, 8).toUpperCase();
    return `${prefix}${timestamp}${random}`;
  }

  /**
   * Generate transaction reference
   */
  private generateTransactionReference(prefix: string): string {
    const timestamp = Date.now().toString(36).toUpperCase();
    const random = Math.random().toString(36).substring(2, 8).toUpperCase();
    return `TXN${prefix}${timestamp}${random}`;
  }
}