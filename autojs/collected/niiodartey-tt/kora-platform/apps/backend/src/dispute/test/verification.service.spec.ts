import { Test, TestingModule } from '@nestjs/testing';
import {
  VerificationService,
  FingerprintData,
  MatchResult,
} from '../verification.service';
import { PrismaService } from '../../prisma/prisma.service';
import {
  ItemCategory,
  VerificationType,
  MismatchSeverity,
} from '@prisma/client';

describe('VerificationService', () => {
  let service: VerificationService;
  let prisma: PrismaService;

  // Mock fingerprint data
  const mockSellerFingerprint: FingerprintData = {
    clipEmbedding: Array(512).fill(0.5),
    colorSignature: Array(64).fill(128),
    edgeMap: Array(256).fill(1),
    textureSignature: Array(128).fill(0.5),
    shapeMap: Array(64).fill(50),
    serialHash: 'ABC123SERIAL',
    imeiHash: '123456789012345',
    captureDevice: 'iPhone 14 Pro',
    captureTime: new Date(),
    captureLocation: { lat: 5.6037, lon: -0.187 },
  };

  const mockBuyerFingerprintMatching: FingerprintData = {
    ...mockSellerFingerprint,
    clipEmbedding: Array(512).fill(0.48), // Slightly different
    colorSignature: Array(64).fill(125),
  };

  const mockBuyerFingerprintDifferent: FingerprintData = {
    clipEmbedding: Array(512).fill(0.1),
    colorSignature: Array(64).fill(50),
    edgeMap: Array(256).fill(0),
    textureSignature: Array(128).fill(0.1),
    shapeMap: Array(64).fill(10),
    serialHash: 'DIFFERENT_SERIAL',
    imeiHash: '999999999999999',
    captureDevice: 'Tecno Spark',
    captureTime: new Date(),
  };

  const mockPrisma = {
    escrow: {
      findUnique: jest.fn(),
    },
    itemVerification: {
      create: jest.fn(),
      findUnique: jest.fn(),
      update: jest.fn(),
    },
    verificationAttempt: {
      create: jest.fn(),
    },
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        VerificationService,
        { provide: PrismaService, useValue: mockPrisma },
      ],
    }).compile();

    service = module.get<VerificationService>(VerificationService);
    prisma = module.get<PrismaService>(PrismaService);

    jest.clearAllMocks();
  });

  describe('createSellerBaseline', () => {
    it('should create verification baseline for seller', async () => {
      const escrowId = 'escrow-123';
      const sellerId = 'seller-123';
      const photos = ['https://s3.example.com/photo1.jpg'];

      mockPrisma.escrow.findUnique.mockResolvedValue({
        id: escrowId,
        sellerId,
        buyerId: 'buyer-123',
      });

      mockPrisma.itemVerification.create.mockResolvedValue({
        id: 'verification-123',
        escrowId,
        sellerPhotos: photos,
        itemCategory: ItemCategory.ELECTRONICS,
        itemType: VerificationType.ELECTRONIC,
        fingerprint: mockSellerFingerprint,
      });

      const result = await service.createSellerBaseline(
        escrowId,
        sellerId,
        photos,
        ItemCategory.ELECTRONICS,
        VerificationType.ELECTRONIC,
        mockSellerFingerprint,
      );

      expect(result).toBeDefined();
      expect(result.escrowId).toBe(escrowId);
      expect(mockPrisma.itemVerification.create).toHaveBeenCalled();
    });

    it('should reject if user is not the seller', async () => {
      mockPrisma.escrow.findUnique.mockResolvedValue({
        id: 'escrow-123',
        sellerId: 'other-seller',
        buyerId: 'buyer-123',
      });

      await expect(
        service.createSellerBaseline(
          'escrow-123',
          'wrong-seller',
          ['photo.jpg'],
          ItemCategory.ELECTRONICS,
          VerificationType.ELECTRONIC,
          mockSellerFingerprint,
        ),
      ).rejects.toThrow('Only seller can create verification baseline');
    });
  });

  describe('verifyItem', () => {
    const mockVerification = {
      id: 'verification-123',
      escrowId: 'escrow-123',
      itemCategory: ItemCategory.ELECTRONICS,
      itemType: VerificationType.ELECTRONIC,
      attemptsUsed: 0,
      maxAttempts: 3,
      fingerprint: {
        clipEmbedding: mockSellerFingerprint.clipEmbedding,
        colorSignature: mockSellerFingerprint.colorSignature,
        edgeMap: mockSellerFingerprint.edgeMap,
        textureSignature: mockSellerFingerprint.textureSignature,
        shapeMap: mockSellerFingerprint.shapeMap,
        serialHash: mockSellerFingerprint.serialHash,
        imeiHash: mockSellerFingerprint.imeiHash,
      },
      attempts: [],
    };

    it('should verify matching item successfully', async () => {
      mockPrisma.itemVerification.findUnique.mockResolvedValue(
        mockVerification,
      );
      mockPrisma.escrow.findUnique.mockResolvedValue({
        id: 'escrow-123',
        buyerId: 'buyer-123',
        sellerId: 'seller-123',
      });
      mockPrisma.verificationAttempt.create.mockResolvedValue({});
      mockPrisma.itemVerification.update.mockResolvedValue({
        ...mockVerification,
        attemptsUsed: 1,
        verified: true,
        finalMatchScore: 0.95,
      });

      const result = await service.verifyItem(
        'escrow-123',
        'buyer-123',
        ['photo.jpg'],
        mockBuyerFingerprintMatching,
      );

      expect(result.matchResult.score).toBeGreaterThan(0.8);
      expect(result.matchResult.severity).toBe(MismatchSeverity.NONE);
    });

    it('should detect serial mismatch for electronics', async () => {
      mockPrisma.itemVerification.findUnique.mockResolvedValue(
        mockVerification,
      );
      mockPrisma.escrow.findUnique.mockResolvedValue({
        id: 'escrow-123',
        buyerId: 'buyer-123',
        sellerId: 'seller-123',
      });
      mockPrisma.verificationAttempt.create.mockResolvedValue({});
      mockPrisma.itemVerification.update.mockResolvedValue({
        ...mockVerification,
        attemptsUsed: 1,
        verified: false,
        finalMatchScore: 0.2,
        buyerFraud: true,
      });

      const result = await service.verifyItem(
        'escrow-123',
        'buyer-123',
        ['photo.jpg'],
        mockBuyerFingerprintDifferent,
      );

      expect(result.matchResult.score).toBeLessThan(0.5);
      expect(result.matchResult.severity).toBe(MismatchSeverity.CRITICAL);
      expect(result.matchResult.breakdown.serialMatch).toBe(false);
    });

    it('should reject after max attempts exceeded', async () => {
      mockPrisma.itemVerification.findUnique.mockResolvedValue({
        ...mockVerification,
        attemptsUsed: 3,
        maxAttempts: 3,
      });

      await expect(
        service.verifyItem(
          'escrow-123',
          'buyer-123',
          ['photo.jpg'],
          mockBuyerFingerprintMatching,
        ),
      ).rejects.toThrow('Maximum verification attempts reached');
    });
  });

  describe('shouldRaiseAutoDispute', () => {
    it('should return true when max attempts reached and not verified', async () => {
      mockPrisma.itemVerification.findUnique.mockResolvedValue({
        attemptsUsed: 3,
        maxAttempts: 3,
        verified: false,
        autoDisputeRaised: false,
      });

      const result = await service.shouldRaiseAutoDispute('escrow-123');
      expect(result).toBe(true);
    });

    it('should return false when item is verified', async () => {
      mockPrisma.itemVerification.findUnique.mockResolvedValue({
        attemptsUsed: 1,
        maxAttempts: 3,
        verified: true,
        autoDisputeRaised: false,
      });

      const result = await service.shouldRaiseAutoDispute('escrow-123');
      expect(result).toBe(false);
    });

    it('should return false when dispute already raised', async () => {
      mockPrisma.itemVerification.findUnique.mockResolvedValue({
        attemptsUsed: 3,
        maxAttempts: 3,
        verified: false,
        autoDisputeRaised: true,
      });

      const result = await service.shouldRaiseAutoDispute('escrow-123');
      expect(result).toBe(false);
    });
  });
});

describe('Fingerprint Comparison - Category Thresholds', () => {
  // Test that different categories have different thresholds
  describe('Dynamic Thresholds', () => {
    it('ELECTRONICS should have highest threshold (0.90)', () => {
      const { MATCH_THRESHOLDS } = require('../constants/thresholds');
      expect(MATCH_THRESHOLDS.ELECTRONICS.good).toBe(0.9);
    });

    it('FASHION should have lower threshold (0.80)', () => {
      const { MATCH_THRESHOLDS } = require('../constants/thresholds');
      expect(MATCH_THRESHOLDS.FASHION.good).toBe(0.8);
    });

    it('BEAUTY should have lowest threshold (0.75)', () => {
      const { MATCH_THRESHOLDS } = require('../constants/thresholds');
      expect(MATCH_THRESHOLDS.BEAUTY.good).toBe(0.75);
    });

    it('should adjust threshold for budget phones', () => {
      const { getAdjustedThreshold } = require('../constants/thresholds');
      const standard = getAdjustedThreshold(
        ItemCategory.ELECTRONICS,
        'iPhone 14',
        12,
      );
      const budget = getAdjustedThreshold(
        ItemCategory.ELECTRONICS,
        'Tecno Spark',
        12,
      );

      expect(budget.good).toBeLessThan(standard.good);
      expect(budget.good).toBe(standard.good - 0.05);
    });

    it('should adjust threshold for night photos', () => {
      const { getAdjustedThreshold } = require('../constants/thresholds');
      const dayPhoto = getAdjustedThreshold(
        ItemCategory.FASHION,
        'iPhone 14',
        12,
      ); // noon
      const nightPhoto = getAdjustedThreshold(
        ItemCategory.FASHION,
        'iPhone 14',
        22,
      ); // 10pm

      expect(nightPhoto.good).toBeLessThan(dayPhoto.good);
    });
  });
});

describe('Fingerprint Utils', () => {
  const utils = require('../utils/fingerprint.utils');

  describe('cosineSimilarity', () => {
    it('should return 1 for identical vectors', () => {
      const vector = [1, 2, 3, 4, 5];
      expect(utils.cosineSimilarity(vector, vector)).toBeCloseTo(1, 5);
    });

    it('should return 0 for orthogonal vectors', () => {
      const a = [1, 0, 0];
      const b = [0, 1, 0];
      expect(utils.cosineSimilarity(a, b)).toBeCloseTo(0, 5);
    });

    it('should return high similarity for similar vectors', () => {
      const a = [1, 2, 3, 4, 5];
      const b = [1.1, 2.1, 3.1, 4.1, 5.1];
      expect(utils.cosineSimilarity(a, b)).toBeGreaterThan(0.99);
    });
  });

  describe('histogramIntersection', () => {
    it('should return 1 for identical histograms', () => {
      const hist = [10, 20, 30, 40];
      expect(utils.histogramIntersection(hist, hist)).toBeCloseTo(1, 5);
    });

    it('should return 0 for non-overlapping histograms', () => {
      const a = [100, 0, 0, 0];
      const b = [0, 0, 0, 100];
      expect(utils.histogramIntersection(a, b)).toBe(0);
    });
  });

  describe('hammingDistance', () => {
    it('should return 1 for identical binary arrays', () => {
      const arr = [0, 1, 1, 0, 1];
      expect(utils.hammingDistance(arr, arr)).toBe(1);
    });

    it('should return 0 for completely different arrays', () => {
      const a = [0, 0, 0, 0];
      const b = [1, 1, 1, 1];
      expect(utils.hammingDistance(a, b)).toBe(0);
    });
  });

  describe('calculateGPSDistance', () => {
    it('should return 0 for same location', () => {
      expect(utils.calculateGPSDistance(5.6037, -0.187, 5.6037, -0.187)).toBe(
        0,
      );
    });

    it('should calculate correct distance between Accra and Kumasi (~200km)', () => {
      // Accra: 5.6037, -0.1870
      // Kumasi: 6.6885, -1.6244
      const distance = utils.calculateGPSDistance(
        5.6037,
        -0.187,
        6.6885,
        -1.6244,
      );
      expect(distance).toBeGreaterThan(190000); // > 190km
      expect(distance).toBeLessThan(210000); // < 210km
    });

    it('should detect locations 100m apart', () => {
      // ~0.001 degrees ≈ 111 meters
      const distance = utils.calculateGPSDistance(
        5.6037,
        -0.187,
        5.6047,
        -0.187,
      );
      expect(distance).toBeGreaterThan(50);
      expect(distance).toBeLessThan(200);
    });
  });
});
