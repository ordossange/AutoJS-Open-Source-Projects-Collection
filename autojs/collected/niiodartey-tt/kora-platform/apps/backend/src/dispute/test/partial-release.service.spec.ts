import { Test, TestingModule } from '@nestjs/testing';
import { PartialReleaseService } from '../partial-release.service';
import { PrismaService } from '../../prisma/prisma.service';
import { EscrowService } from '../../escrow/escrow.service';
import { ChatService } from '../../chat/chat.service';
import { BadRequestException } from '@nestjs/common';
import { EscrowStatus, DisputeResolution } from '@prisma/client';

describe('PartialReleaseService', () => {
  let service: PartialReleaseService;

  const mockPrisma = {
    advancedDispute: {
      findUnique: jest.fn(),
      update: jest.fn(),
      count: jest.fn(),
    },
    escrow: {
      update: jest.fn(),
    },
    account: {
      findFirst: jest.fn(),
      findUnique: jest.fn(),
      update: jest.fn(),
    },
    partialRelease: {
      create: jest.fn(),
    },
    damageAssessment: {
      create: jest.fn(),
    },
    disputeEscalation: {
      create: jest.fn(),
    },
    $transaction: jest.fn((callback) => callback(mockPrisma)),
  };

  const mockEscrowService = {};
  const mockChatService = {
    injectSystemMessage: jest.fn(),
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        PartialReleaseService,
        { provide: PrismaService, useValue: mockPrisma },
        { provide: EscrowService, useValue: mockEscrowService },
        { provide: ChatService, useValue: mockChatService },
      ],
    }).compile();

    service = module.get<PartialReleaseService>(PartialReleaseService);
    jest.clearAllMocks();
  });

  describe('executePartialRelease', () => {
    const validRequest = {
      escrowId: 'escrow-123',
      disputeId: 'dispute-123',
      buyerPercentage: 40,
      sellerPercentage: 60,
      reason: 'Partial damage to item',
    };

    it('should reject if percentages do not sum to 100', async () => {
      const invalidRequest = { ...validRequest, buyerPercentage: 30 }; // 30 + 60 = 90

      await expect(
        service.executePartialRelease(invalidRequest, 'admin-123'),
      ).rejects.toThrow('Buyer and seller percentages must sum to 100');
    });

    it('should reject negative percentages', async () => {
      const invalidRequest = {
        ...validRequest,
        buyerPercentage: -10,
        sellerPercentage: 110,
      };

      await expect(
        service.executePartialRelease(invalidRequest, 'admin-123'),
      ).rejects.toThrow('Percentages cannot be negative');
    });

    it('should reject if dispute not found', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue(null);

      await expect(
        service.executePartialRelease(validRequest, 'admin-123'),
      ).rejects.toThrow('Dispute not found');
    });

    it('should reject if escrow not in DISPUTED status', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        escrow: {
          status: EscrowStatus.FUNDED, // Not DISPUTED
          amount: { toNumber: () => 100 },
          fee: { toNumber: () => 3 },
        },
      });

      await expect(
        service.executePartialRelease(validRequest, 'admin-123'),
      ).rejects.toThrow('Escrow must be in DISPUTED status');
    });
  });

  describe('assessDamageAndSuggestSplit', () => {
    it('should suggest full refund for total loss', async () => {
      mockPrisma.damageAssessment.create.mockResolvedValue({});

      const result = await service.assessDamageAndSuggestSplit({
        disputeId: 'dispute-123',
        damageLevel: 'TOTAL_LOSS',
        estimatedValue: 0,
        originalValue: 100,
        assessmentNotes: 'Item completely destroyed',
        photoEvidence: ['photo1.jpg'],
      });

      expect(result.suggestedBuyerPercent).toBe(100);
      expect(result.suggestedSellerPercent).toBe(0);
    });

    it('should suggest no refund for no damage', async () => {
      mockPrisma.damageAssessment.create.mockResolvedValue({});

      const result = await service.assessDamageAndSuggestSplit({
        disputeId: 'dispute-123',
        damageLevel: 'NONE',
        estimatedValue: 100,
        originalValue: 100,
        assessmentNotes: 'Item in perfect condition',
        photoEvidence: [],
      });

      expect(result.suggestedBuyerPercent).toBe(0);
      expect(result.suggestedSellerPercent).toBe(100);
    });

    it('should suggest moderate split for moderate damage', async () => {
      mockPrisma.damageAssessment.create.mockResolvedValue({});

      const result = await service.assessDamageAndSuggestSplit({
        disputeId: 'dispute-123',
        damageLevel: 'MODERATE',
        estimatedValue: 50,
        originalValue: 100,
        assessmentNotes: 'Screen cracked but functional',
        photoEvidence: ['damage.jpg'],
      });

      expect(result.suggestedBuyerPercent).toBe(40);
      expect(result.suggestedSellerPercent).toBe(60);
    });

    it('should adjust based on value ratio', async () => {
      mockPrisma.damageAssessment.create.mockResolvedValue({});

      const result = await service.assessDamageAndSuggestSplit({
        disputeId: 'dispute-123',
        damageLevel: 'MINOR',
        estimatedValue: 90, // 90% value retained
        originalValue: 100,
        assessmentNotes: 'Small scratch',
        photoEvidence: [],
      });

      // Minor damage (10/90) but high value retention should favor seller more
      expect(result.suggestedSellerPercent).toBeGreaterThanOrEqual(90);
    });
  });

  describe('checkEscalationTriggers', () => {
    it('should throw if dispute not found', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue(null);

      await expect(
        service.checkEscalationTriggers('dispute-123'),
      ).rejects.toThrow('Dispute not found');
    });

    it('should flag missing evidence', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        evidences: [], // No evidence
        escrow: { amount: { toNumber: () => 100 } },
        aiConfidence: 0.85,
        sellerFraudEvidence: { fraudScore: 0.1 },
        riderCollusionEvidence: { collusionScore: 0.1 },
        raisedBy: 'user-1',
        respondent: 'user-2',
      });
      mockPrisma.advancedDispute.count.mockResolvedValue(1);
      mockPrisma.advancedDispute.update.mockResolvedValue({});
      mockPrisma.disputeEscalation.create.mockResolvedValue({});

      const result = await service.checkEscalationTriggers('dispute-123');

      expect(result.shouldEscalate).toBe(true);
      expect(result.reasons.some((r) => r.code === 'MISSING_EVIDENCE')).toBe(
        true,
      );
    });

    it('should flag high value transactions', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        evidences: [{ id: 'evidence-1' }],
        escrow: { amount: { toNumber: () => 1000 } }, // > 500 GHS threshold
        aiConfidence: 0.85,
        sellerFraudEvidence: { fraudScore: 0.1 },
        riderCollusionEvidence: { collusionScore: 0.1 },
        raisedBy: 'user-1',
        respondent: 'user-2',
      });
      mockPrisma.advancedDispute.count.mockResolvedValue(1);
      mockPrisma.advancedDispute.update.mockResolvedValue({});
      mockPrisma.disputeEscalation.create.mockResolvedValue({});

      const result = await service.checkEscalationTriggers('dispute-123');

      expect(result.shouldEscalate).toBe(true);
      expect(result.reasons.some((r) => r.code === 'HIGH_VALUE')).toBe(true);
    });

    it('should flag low AI confidence', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        evidences: [{ id: 'evidence-1' }],
        escrow: { amount: { toNumber: () => 100 } },
        aiConfidence: 0.5, // < 0.7 threshold
        sellerFraudEvidence: { fraudScore: 0.1 },
        riderCollusionEvidence: { collusionScore: 0.1 },
        raisedBy: 'user-1',
        respondent: 'user-2',
      });
      mockPrisma.advancedDispute.count.mockResolvedValue(1);
      mockPrisma.advancedDispute.update.mockResolvedValue({});
      mockPrisma.disputeEscalation.create.mockResolvedValue({});

      const result = await service.checkEscalationTriggers('dispute-123');

      expect(result.shouldEscalate).toBe(true);
      expect(result.reasons.some((r) => r.code === 'INCONCLUSIVE_AI')).toBe(
        true,
      );
    });
  });

  describe('getSplitOptions', () => {
    it('should return predefined split options', () => {
      const options = service.getSplitOptions();

      expect(options).toBeInstanceOf(Array);
      expect(options.length).toBeGreaterThan(0);

      // Check for common scenarios
      const fullRefund = options.find((o) => o.buyer === 100 && o.seller === 0);
      const fullRelease = options.find(
        (o) => o.buyer === 0 && o.seller === 100,
      );
      const equalSplit = options.find((o) => o.buyer === 50 && o.seller === 50);

      expect(fullRefund).toBeDefined();
      expect(fullRelease).toBeDefined();
      expect(equalSplit).toBeDefined();
    });
  });
});
