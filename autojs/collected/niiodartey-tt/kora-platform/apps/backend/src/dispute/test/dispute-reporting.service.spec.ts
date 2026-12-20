import { Test, TestingModule } from '@nestjs/testing';
import { DisputeReportingService } from '../dispute-reporting.service';
import { PrismaService } from '../../prisma/prisma.service';

describe('DisputeReportingService', () => {
  let service: DisputeReportingService;

  const now = new Date();
  const yesterday = new Date(now.getTime() - 24 * 60 * 60 * 1000);

  const mockPrisma = {
    advancedDispute: {
      findMany: jest.fn(),
      count: jest.fn(),
      groupBy: jest.fn(),
    },
    disputeReport: {
      create: jest.fn(),
      findMany: jest.fn(),
    },
    disputeAlert: {
      create: jest.fn(),
      findMany: jest.fn(),
    },
    riderFraudTracking: {
      groupBy: jest.fn(),
      count: jest.fn(),
      findMany: jest.fn(),
    },
    itemVerification: {
      count: jest.fn(),
    },
    rider: {
      findUnique: jest.fn(),
    },
    user: {
      findUnique: jest.fn(),
    },
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        DisputeReportingService,
        { provide: PrismaService, useValue: mockPrisma },
      ],
    }).compile();

    service = module.get<DisputeReportingService>(DisputeReportingService);
    jest.clearAllMocks();
  });

  describe('generateDailyReport', () => {
    it('should generate daily report with dispute statistics', async () => {
      const mockDisputes = [
        {
          id: '1',
          resolution: 'REFUND_BUYER',
          resolvedAt: now,
          createdAt: yesterday,
          escrow: { amount: { toNumber: () => 100 } },
          refundAmount: { toNumber: () => 100 },
          category: 'ELECTRONICS',
        },
        {
          id: '2',
          resolution: 'RELEASE_TO_SELLER',
          resolvedAt: now,
          createdAt: yesterday,
          escrow: { amount: { toNumber: () => 200 } },
          refundAmount: { toNumber: () => 0 },
          category: 'ELECTRONICS',
        },
      ];

      mockPrisma.advancedDispute.findMany.mockResolvedValue(mockDisputes);
      mockPrisma.advancedDispute.count.mockResolvedValue(2);
      mockPrisma.advancedDispute.groupBy.mockResolvedValue([]);
      mockPrisma.riderFraudTracking.groupBy.mockResolvedValue([]);
      mockPrisma.itemVerification.count.mockResolvedValue(10);
      mockPrisma.disputeReport.create.mockResolvedValue({ id: 'report-1' });

      const report = await service.generateDailyReport();

      expect(report).toBeDefined();
      expect(report.totalDisputes).toBe(2);
      expect(mockPrisma.disputeReport.create).toHaveBeenCalled();
    });

    it('should handle empty disputes', async () => {
      mockPrisma.advancedDispute.findMany.mockResolvedValue([]);
      mockPrisma.advancedDispute.count.mockResolvedValue(0);
      mockPrisma.advancedDispute.groupBy.mockResolvedValue([]);
      mockPrisma.riderFraudTracking.groupBy.mockResolvedValue([]);
      mockPrisma.itemVerification.count.mockResolvedValue(0);
      mockPrisma.disputeReport.create.mockResolvedValue({ id: 'report-1' });

      const report = await service.generateDailyReport();

      expect(report.totalDisputes).toBe(0);
    });
  });

  describe('generateWeeklyReport', () => {
    it('should generate weekly report', async () => {
      mockPrisma.advancedDispute.findMany.mockResolvedValue([]);
      mockPrisma.advancedDispute.count.mockResolvedValue(0);
      mockPrisma.advancedDispute.groupBy.mockResolvedValue([]);
      mockPrisma.riderFraudTracking.groupBy.mockResolvedValue([]);
      mockPrisma.itemVerification.count.mockResolvedValue(0);
      mockPrisma.disputeReport.create.mockResolvedValue({ id: 'report-1' });

      const report = await service.generateWeeklyReport();

      expect(report).toBeDefined();
      expect(report.totalDisputes).toBeDefined();
    });
  });

  describe('getAlerts', () => {
    it('should return recent alerts', async () => {
      const mockAlerts = [
        { id: 'alert-1', type: 'HIGH_RISK_SELLER', createdAt: now },
        { id: 'alert-2', type: 'FRAUD_SPIKE', createdAt: yesterday },
      ];

      mockPrisma.disputeAlert.findMany.mockResolvedValue(mockAlerts);

      const alerts = await service.getAlerts();

      expect(alerts).toBeInstanceOf(Array);
      expect(alerts).toHaveLength(2);
    });

    it('should filter alerts by status', async () => {
      mockPrisma.disputeAlert.findMany.mockResolvedValue([]);

      await service.getAlerts('ACKNOWLEDGED');

      expect(mockPrisma.disputeAlert.findMany).toHaveBeenCalledWith(
        expect.objectContaining({
          where: { status: 'ACKNOWLEDGED' },
        }),
      );
    });
  });
});
