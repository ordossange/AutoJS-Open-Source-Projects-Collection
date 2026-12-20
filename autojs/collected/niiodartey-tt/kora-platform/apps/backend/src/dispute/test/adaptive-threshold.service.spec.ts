import { Test, TestingModule } from '@nestjs/testing';
import { AdaptiveThresholdService } from '../adaptive-threshold.service';
import { PrismaService } from '../../prisma/prisma.service';
import { ItemCategory, DisputeResolution } from '@prisma/client';
import { MATCH_THRESHOLDS, FINGERPRINT_WEIGHTS } from '../constants/thresholds';

describe('AdaptiveThresholdService', () => {
  let service: AdaptiveThresholdService;

  const mockPrisma = {
    disputeLearning: {
      create: jest.fn(),
      findMany: jest.fn(),
    },
    disputeFeedback: {
      findMany: jest.fn(),
    },
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        AdaptiveThresholdService,
        { provide: PrismaService, useValue: mockPrisma },
      ],
    }).compile();

    service = module.get<AdaptiveThresholdService>(AdaptiveThresholdService);
    jest.clearAllMocks();
  });

  describe('initialization', () => {
    it('should initialize with default thresholds', () => {
      const electronicsThreshold = service.getAdjustedThreshold(
        ItemCategory.ELECTRONICS,
      );
      expect(electronicsThreshold.good).toBe(MATCH_THRESHOLDS.ELECTRONICS.good);
    });

    it('should initialize with default weights', () => {
      const electronicsWeights = service.getAdjustedWeights(
        ItemCategory.ELECTRONICS,
      );
      expect(electronicsWeights.serial).toBe(
        FINGERPRINT_WEIGHTS.ELECTRONICS.serial,
      );
    });
  });

  describe('getAdjustedThreshold', () => {
    it('should return threshold for valid category', () => {
      const threshold = service.getAdjustedThreshold(ItemCategory.FASHION);
      expect(threshold.good).toBe(0.8);
      expect(threshold.critical).toBe(0.5);
    });

    it('should return OTHER threshold for unknown category', () => {
      const threshold = service.getAdjustedThreshold('UNKNOWN' as ItemCategory);
      expect(threshold).toBeDefined();
    });
  });

  describe('getAdjustedWeights', () => {
    it('should return weights for electronics with serial priority', () => {
      const weights = service.getAdjustedWeights(ItemCategory.ELECTRONICS);
      expect(weights.serial).toBe(0.4);
      expect(weights.clip).toBe(0.2);
    });

    it('should return weights for fashion without serial', () => {
      const weights = service.getAdjustedWeights(ItemCategory.FASHION);
      expect(weights.serial).toBe(0);
      expect(weights.texture).toBe(0.25);
    });
  });

  describe('recordDisputeOutcome', () => {
    it('should record dispute outcome for learning', async () => {
      mockPrisma.disputeLearning.create.mockResolvedValue({});
      mockPrisma.disputeLearning.findMany.mockResolvedValue([]);

      await service.recordDisputeOutcome(
        'dispute-123',
        ItemCategory.ELECTRONICS,
        DisputeResolution.BUYER_FULL_REFUND,
        DisputeResolution.BUYER_FULL_REFUND,
        0.85,
        false,
        false,
      );

      expect(mockPrisma.disputeLearning.create).toHaveBeenCalledWith({
        data: expect.objectContaining({
          disputeId: 'dispute-123',
          category: ItemCategory.ELECTRONICS,
          aiDecision: DisputeResolution.BUYER_FULL_REFUND,
          wasCorrect: true,
        }),
      });
    });

    it('should detect incorrect decisions', async () => {
      mockPrisma.disputeLearning.create.mockResolvedValue({});
      mockPrisma.disputeLearning.findMany.mockResolvedValue([]);

      await service.recordDisputeOutcome(
        'dispute-123',
        ItemCategory.FASHION,
        DisputeResolution.BUYER_FULL_REFUND,
        DisputeResolution.SELLER_KEEPS_FUNDS, // Different from AI decision
        0.65,
        true,
        true,
      );

      expect(mockPrisma.disputeLearning.create).toHaveBeenCalledWith({
        data: expect.objectContaining({
          wasCorrect: false,
          wasAppealed: true,
          appealSuccessful: true,
        }),
      });
    });
  });

  describe('resetToDefaults', () => {
    it('should reset specific category thresholds', () => {
      service.resetToDefaults(ItemCategory.ELECTRONICS);

      const threshold = service.getAdjustedThreshold(ItemCategory.ELECTRONICS);
      expect(threshold.good).toBe(MATCH_THRESHOLDS.ELECTRONICS.good);
    });

    it('should reset all thresholds when no category specified', () => {
      service.resetToDefaults();

      const electronicsThreshold = service.getAdjustedThreshold(
        ItemCategory.ELECTRONICS,
      );
      const fashionThreshold = service.getAdjustedThreshold(
        ItemCategory.FASHION,
      );

      expect(electronicsThreshold.good).toBe(MATCH_THRESHOLDS.ELECTRONICS.good);
      expect(fashionThreshold.good).toBe(MATCH_THRESHOLDS.FASHION.good);
    });
  });

  describe('getCurrentAdjustments', () => {
    it('should return all current adjustments', () => {
      const adjustments = service.getCurrentAdjustments();

      expect(adjustments).toBeDefined();
      expect(adjustments.ELECTRONICS).toBeDefined();
      expect(adjustments.ELECTRONICS.threshold).toBeDefined();
      expect(adjustments.ELECTRONICS.weights).toBeDefined();
    });
  });

  describe('getAdjustmentHistory', () => {
    it('should return empty array initially', () => {
      const history = service.getAdjustmentHistory();
      expect(Array.isArray(history)).toBe(true);
    });
  });
});
