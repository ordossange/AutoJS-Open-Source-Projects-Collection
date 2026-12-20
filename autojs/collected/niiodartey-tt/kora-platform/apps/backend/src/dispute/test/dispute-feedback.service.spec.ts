import { Test, TestingModule } from '@nestjs/testing';
import { DisputeFeedbackService } from '../dispute-feedback.service';
import { AdaptiveThresholdService } from '../adaptive-threshold.service';
import { PrismaService } from '../../prisma/prisma.service';
import { NotFoundException } from '@nestjs/common';
import { ItemCategory, DisputeResolution } from '@prisma/client';

describe('DisputeFeedbackService', () => {
  let service: DisputeFeedbackService;

  const mockPrisma = {
    advancedDispute: {
      findUnique: jest.fn(),
    },
    disputeFeedback: {
      findFirst: jest.fn(),
      findMany: jest.fn(),
      create: jest.fn(),
      update: jest.fn(),
    },
    disputeReviewFlag: {
      create: jest.fn(),
    },
  };

  const mockAdaptiveThreshold = {
    recordDisputeOutcome: jest.fn(),
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        DisputeFeedbackService,
        { provide: PrismaService, useValue: mockPrisma },
        { provide: AdaptiveThresholdService, useValue: mockAdaptiveThreshold },
      ],
    }).compile();

    service = module.get<DisputeFeedbackService>(DisputeFeedbackService);
    jest.clearAllMocks();
  });

  describe('submitFeedback', () => {
    const validFeedback = {
      disputeId: 'dispute-123',
      rating: 4,
      fairnessRating: 4,
      speedRating: 3,
      communicationRating: 5,
      wouldUseAgain: true,
      comments: 'Good resolution',
    };

    it('should throw NotFoundException if dispute not found', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue(null);

      await expect(
        service.submitFeedback('user-123', validFeedback),
      ).rejects.toThrow(NotFoundException);
    });

    it('should throw error if user not party to dispute', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        raisedBy: 'other-user',
        respondent: 'another-user',
        escrow: {},
      });

      await expect(
        service.submitFeedback('user-123', validFeedback),
      ).rejects.toThrow('Only dispute parties can submit feedback');
    });

    it('should create new feedback for authorized user', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        raisedBy: 'user-123',
        respondent: 'seller-123',
        verificationEvidence: { itemCategory: ItemCategory.ELECTRONICS },
        escrow: {},
      });
      mockPrisma.disputeFeedback.findFirst.mockResolvedValue(null);
      mockPrisma.disputeFeedback.create.mockResolvedValue({});

      const result = await service.submitFeedback('user-123', validFeedback);

      expect(result.success).toBe(true);
      expect(mockPrisma.disputeFeedback.create).toHaveBeenCalled();
    });

    it('should update existing feedback', async () => {
      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        raisedBy: 'user-123',
        respondent: 'seller-123',
        escrow: {},
      });
      mockPrisma.disputeFeedback.findFirst.mockResolvedValue({
        id: 'feedback-123',
      });
      mockPrisma.disputeFeedback.update.mockResolvedValue({});

      const result = await service.submitFeedback('user-123', validFeedback);

      expect(result.success).toBe(true);
      expect(result.message).toContain('updated');
      expect(mockPrisma.disputeFeedback.update).toHaveBeenCalled();
    });

    it('should flag low-rated disputes for review', async () => {
      const lowRatingFeedback = { ...validFeedback, rating: 1 };

      mockPrisma.advancedDispute.findUnique.mockResolvedValue({
        id: 'dispute-123',
        raisedBy: 'user-123',
        respondent: 'seller-123',
        verificationEvidence: {},
        escrow: {},
      });
      mockPrisma.disputeFeedback.findFirst.mockResolvedValue(null);
      mockPrisma.disputeFeedback.create.mockResolvedValue({});
      mockPrisma.disputeReviewFlag.create.mockResolvedValue({});

      await service.submitFeedback('user-123', lowRatingFeedback);

      expect(mockPrisma.disputeReviewFlag.create).toHaveBeenCalledWith({
        data: expect.objectContaining({
          reason: 'LOW_FEEDBACK_RATING',
          priority: 'HIGH', // rating 1 = HIGH priority
        }),
      });
    });
  });

  describe('getFeedbackSummary', () => {
    it('should return empty summary when no feedback', async () => {
      mockPrisma.disputeFeedback.findMany.mockResolvedValue([]);

      const summary = await service.getFeedbackSummary();

      expect(summary.totalFeedback).toBe(0);
      expect(summary.avgRating).toBe(0);
    });

    it('should calculate correct averages', async () => {
      mockPrisma.disputeFeedback.findMany
        .mockResolvedValueOnce([
          {
            rating: 4,
            fairnessRating: 5,
            speedRating: 3,
            communicationRating: 4,
            wouldUseAgain: true,
            category: ItemCategory.ELECTRONICS,
          },
          {
            rating: 5,
            fairnessRating: 5,
            speedRating: 5,
            communicationRating: 5,
            wouldUseAgain: true,
            category: ItemCategory.ELECTRONICS,
          },
        ])
        .mockResolvedValueOnce([]) // Recent feedback
        .mockResolvedValueOnce([]); // Previous feedback

      const summary = await service.getFeedbackSummary();

      expect(summary.totalFeedback).toBe(2);
      expect(summary.avgRating).toBe(4.5);
      expect(summary.avgFairness).toBe(5);
      expect(summary.wouldUseAgainPercent).toBe(100);
    });
  });

  describe('getDisputeFeedback', () => {
    it('should return feedback for specific dispute', async () => {
      mockPrisma.disputeFeedback.findMany.mockResolvedValue([
        { id: 'feedback-1', rating: 4 },
        { id: 'feedback-2', rating: 5 },
      ]);

      const feedback = await service.getDisputeFeedback('dispute-123');

      expect(feedback).toHaveLength(2);
      expect(mockPrisma.disputeFeedback.findMany).toHaveBeenCalledWith({
        where: { disputeId: 'dispute-123' },
      });
    });
  });

  describe('getImprovementSuggestions', () => {
    it('should return suggestions from feedback', async () => {
      mockPrisma.disputeFeedback.findMany.mockResolvedValue([
        { suggestedImprovement: 'Faster resolution' },
        { suggestedImprovement: 'Better communication' },
      ]);

      const suggestions = await service.getImprovementSuggestions();

      expect(suggestions).toContain('Faster resolution');
      expect(suggestions).toContain('Better communication');
    });
  });
});
