// apps/backend/src/accounting/accounting.service.enhanced.ts
// WRAPPER: Adds signatures and integrity on top of base AccountingService
// NEVER modifies base service logic

import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import { Decimal } from '@prisma/client/runtime/library';
import { EntryType, TransactionType } from '@prisma/client';
import { AuditSignatureService } from './audit-signature.service';
import { AccountingService } from './accounting.service';

interface LedgerEntryInput {
  accountId: string;
  contraAccountId?: string;
  entryType: EntryType;
  amount: Decimal | number;
  description: string;
}

interface TransactionInput {
  type: TransactionType;
  description: string;
  amount: Decimal | number;
  fee?: Decimal | number;
  currency?: string;
  userId?: string;
  escrowId?: string;
  paymentId?: string;
  metadata?: any;
  ipAddress?: string;
  userAgent?: string;
  operator?: string;
}

export interface LedgerEntryWithSignature {
  id: string;
  transactionId: string;
  accountId: string;
  entryType: EntryType;
  amount: Decimal;
  balanceAfter: Decimal;
  sequence: number;
  hash: string | null;
  signature: string;
  createdAt: Date;
}

@Injectable()
export class EnhancedAccountingService {
  private readonly logger = new Logger(EnhancedAccountingService.name);

  constructor(
    private baseAccountingService: AccountingService,
    private prisma: PrismaService,
    @InjectRedis() private redis: Redis,
    private signatureService: AuditSignatureService,
  ) {}

  /**
   * WRAPPER: Create transaction with signatures
   * Delegates to base service, then adds signatures
   */
  async createTransaction(
    idempotencyKey: string,
    transactionData: TransactionInput,
    entries: LedgerEntryInput[],
  ) {
    // Step 1: Use base service (unchanged, proven logic)
    const transaction = await this.baseAccountingService.createTransaction(
      idempotencyKey,
      transactionData,
      entries,
    );

    // Step 2: Add signatures AFTER transaction completes
    try {
      const ledgerEntries = await this.prisma.ledgerEntry.findMany({
        where: { transactionId: transaction.id },
      });

      const entriesWithSignatures: LedgerEntryWithSignature[] = [];
      const operator = transactionData.operator || 'SYSTEM';

      // ✅ FIX: Store operator on transaction metadata for signature verification
      const existingMetadata = transaction.metadata && typeof transaction.metadata === 'object' 
        ? transaction.metadata as Record<string, any>
        : {};

      await this.prisma.transaction.update({
        where: { id: transaction.id },
        data: {
          metadata: {
            ...existingMetadata,
            signatureOperator: operator,
          },
        },
      });

      for (const entry of ledgerEntries) {
        // Generate signature with correct operator
        const signature = this.signatureService.signLedgerEntry({
          transactionId: entry.transactionId,
          accountId: entry.accountId,
          entryType: entry.entryType,
          amount: entry.amount.toString(),
          timestamp: entry.createdAt.toISOString(),
          operator,
        });

        // ✅ Store signature in database (permanent storage)
        await this.prisma.ledgerEntry.update({
          where: { id: entry.id },
          data: { signature },
        });

        // ✅ Keep Redis as cache for fast lookup (with TTL)
        await this.redis.hset(
          `ledger:signatures:${entry.id}`,
          'signature',
          signature,
        );
        await this.redis.expire(`ledger:signatures:${entry.id}`, 31536000);

        entriesWithSignatures.push({
          ...entry,
          sequence: 0, // Not used - DB trigger handles hashing
          signature,
        } as LedgerEntryWithSignature);
      }

      return {
        transaction,
        ledgerEntries: entriesWithSignatures,
      };
    } catch (error) {
      this.logger.error(
        'Failed to add signatures (transaction still valid):',
        error,
      );
      // Transaction already completed successfully
      return { transaction, ledgerEntries: [] };
    }
  }

  /**
   * Get ledger entry with signature
   */
  async getLedgerEntryWithSignature(
    entryId: string,
  ): Promise<LedgerEntryWithSignature | null> {
    const entry = await this.prisma.ledgerEntry.findUnique({
      where: { id: entryId },
    });

    if (!entry) {
      return null;
    }

    // ✅ Try Redis cache first, fallback to database
    let signature = '';
    
    const cachedSignature = await this.redis.hget(
      `ledger:signatures:${entryId}`,
      'signature',
    );

    if (cachedSignature) {
      signature = cachedSignature;
    } else if (entry.signature) {
      // Fallback to database if Redis cache miss
      signature = entry.signature;
      
      // Repopulate Redis cache
      await this.redis.hset(
        `ledger:signatures:${entryId}`,
        'signature',
        signature,
      );
      await this.redis.expire(`ledger:signatures:${entryId}`, 31536000);
    }

    return {
      ...entry,
      sequence: 0, // Not used
      signature,
    } as LedgerEntryWithSignature;
  }

  /**
   * Verify signature
   */
  async verifyLedgerEntrySignature(entryId: string): Promise<boolean> {
    const entry = await this.getLedgerEntryWithSignature(entryId);

    if (!entry || !entry.signature) {
      return false;
    }

    // ✅ FIX: Retrieve the operator from the transaction metadata
    const transaction = await this.prisma.transaction.findUnique({
      where: { id: entry.transactionId },
      select: { metadata: true },
    });

    const operator = 
      transaction?.metadata && 
      typeof transaction.metadata === 'object' && 
      'signatureOperator' in transaction.metadata
        ? String(transaction.metadata.signatureOperator)
        : 'SYSTEM';

    const result = this.signatureService.verifySignature(
      {
        transactionId: entry.transactionId,
        accountId: entry.accountId,
        entryType: entry.entryType,
        amount: entry.amount.toString(),
        timestamp: entry.createdAt.toISOString(),
        operator,
      },
      entry.signature,
    );

    return result.isValid;
  }

  /**
   * Get account ledger with signatures
   */
  async getAccountLedgerWithSignatures(
    accountId: string,
    limit = 100,
  ): Promise<LedgerEntryWithSignature[]> {
    const entries = await this.prisma.ledgerEntry.findMany({
      where: { accountId },
      orderBy: { createdAt: 'desc' },
      take: limit,
    });

    const entriesWithSignatures: LedgerEntryWithSignature[] = [];

    for (const entry of entries) {
      // ✅ Try Redis cache first, fallback to database
      let signature = '';
      
      const cachedSignature = await this.redis.hget(
        `ledger:signatures:${entry.id}`,
        'signature',
      );

      if (cachedSignature) {
        signature = cachedSignature;
      } else if (entry.signature) {
        // Fallback to database if Redis cache miss
        signature = entry.signature;
        
        // Repopulate Redis cache
        await this.redis.hset(
          `ledger:signatures:${entry.id}`,
          'signature',
          signature,
        );
        await this.redis.expire(`ledger:signatures:${entry.id}`, 31536000);
      }

      entriesWithSignatures.push({
        ...entry,
        sequence: 0, // Not used
        signature,
      } as LedgerEntryWithSignature);
    }

    return entriesWithSignatures;
  }
}
