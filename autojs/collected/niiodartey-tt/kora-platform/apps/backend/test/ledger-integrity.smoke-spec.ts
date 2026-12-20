// apps/backend/test/ledger-integrity.smoke-spec.ts
// Quick smoke test to verify services compile

import { Test } from '@nestjs/testing';
import { LedgerIntegrityService } from '../src/accounting/ledger-integrity.service';
import { EnhancedAccountingService } from '../src/accounting/accounting.service.enhanced';
import { AuditSignatureService } from '../src/accounting/audit-signature.service';
import { PrismaService } from '../src/prisma/prisma.service';
import { ConfigService } from '@nestjs/config';

describe('Ledger Integrity Smoke Test', () => {
  let integrityService: LedgerIntegrityService;
  let accountingService: EnhancedAccountingService;
  let signatureService: AuditSignatureService;

  beforeAll(async () => {
    const mockRedis = {
      set: jest.fn(),
      get: jest.fn(),
      del: jest.fn(),
      hset: jest.fn(),
      hgetall: jest.fn(),
      incr: jest.fn(),
      expire: jest.fn(),
      setex: jest.fn(),
      keys: jest.fn(),
      zadd: jest.fn(),
      lpush: jest.fn(),
      ltrim: jest.fn(),
      lrange: jest.fn(),
    };

    const moduleRef = await Test.createTestingModule({
      providers: [
        LedgerIntegrityService,
        EnhancedAccountingService,
        AuditSignatureService,
        {
          provide: PrismaService,
          useValue: {
            $transaction: jest.fn(),
            ledgerEntry: {
              findMany: jest.fn(),
              findUnique: jest.fn(),
              findFirst: jest.fn(),
              create: jest.fn(),
            },
            account: {
              findMany: jest.fn(),
              findUnique: jest.fn(),
              update: jest.fn(),
            },
            transaction: {
              findMany: jest.fn(),
              create: jest.fn(),
              update: jest.fn(),
            },
          },
        },
        {
          provide: ConfigService,
          useValue: {
            get: jest.fn().mockReturnValue(null),
          },
        },
        {
          provide: 'default_IORedisModuleConnectionToken',
          useValue: mockRedis,
        },
      ],
    }).compile();

    integrityService = moduleRef.get(LedgerIntegrityService);
    accountingService = moduleRef.get(EnhancedAccountingService);
    signatureService = moduleRef.get(AuditSignatureService);
  });

  it('services should be defined', () => {
    expect(integrityService).toBeDefined();
    expect(accountingService).toBeDefined();
    expect(signatureService).toBeDefined();
  });

  it('signature service should generate keys', () => {
    const publicKey = signatureService.getPublicKey();
    expect(publicKey).toBeDefined();
    expect(publicKey).toContain('BEGIN PUBLIC KEY');
  });

  it('should have verification methods', () => {
    expect(typeof integrityService.verifyAccountHashChain).toBe('function');
    expect(typeof integrityService.reconcileAccountBalances).toBe('function');
    expect(typeof integrityService.verifyTransactionBalances).toBe('function');
    expect(typeof integrityService.runFullIntegrityCheck).toBe('function');
  });

  it('should have signature methods', () => {
    expect(typeof signatureService.signLedgerEntry).toBe('function');
    expect(typeof signatureService.verifySignature).toBe('function');
    expect(typeof signatureService.getPublicKey).toBe('function');
  });
});
