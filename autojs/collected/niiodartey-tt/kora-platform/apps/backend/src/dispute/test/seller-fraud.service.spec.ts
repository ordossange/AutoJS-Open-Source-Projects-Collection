import { Test, TestingModule } from '@nestjs/testing';
import {
  SellerFraudService,
  PhotoMetadata,
  FraudResult,
} from '../seller-fraud.service';
import { PrismaService } from '../../prisma/prisma.service';

describe('SellerFraudService', () => {
  let service: SellerFraudService;
  let prisma: PrismaService;

  const mockPrisma = {
    sellerPhotoForensics: {
      findMany: jest.fn(),
      create: jest.fn(),
      count: jest.fn(),
    },
    escrow: {
      count: jest.fn(),
    },
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        SellerFraudService,
        { provide: PrismaService, useValue: mockPrisma },
      ],
    }).compile();

    service = module.get<SellerFraudService>(SellerFraudService);
    prisma = module.get<PrismaService>(PrismaService);

    jest.clearAllMocks();
  });

  describe('detectSellerFraud', () => {
    const sellerId = 'seller-123';
    const verificationId = 'verification-123';
    const photos = ['photo1.jpg', 'photo2.jpg'];

    it('should pass for legitimate seller with recent photos', async () => {
      const metadata: PhotoMetadata[] = [
        {
          timestamp: new Date(), // Fresh photo
          device: 'iPhone 14',
          gps: { lat: 5.6037, lon: -0.187 },
          exifData: { make: 'Apple', model: 'iPhone 14' },
        },
      ];

      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([]);
      mockPrisma.escrow.count
        .mockResolvedValueOnce(10) // total escrows
        .mockResolvedValueOnce(0); // disputed escrows
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(0);
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeLessThan(0.4);
      expect(result.blockUpload).toBe(false);
      expect(result.requiresReview).toBe(false);
    });

    it('should flag seller with missing EXIF data', async () => {
      const metadata: PhotoMetadata[] = [
        { device: 'Unknown' }, // No EXIF, no timestamp
      ];

      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([]);
      mockPrisma.escrow.count.mockResolvedValueOnce(5).mockResolvedValueOnce(0);
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(0);
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeGreaterThan(0.2);
      expect(result.reasons).toContain(
        'Missing or stripped EXIF data from all photos',
      );
    });

    it('should flag seller with old photos (>7 days)', async () => {
      const oldDate = new Date();
      oldDate.setDate(oldDate.getDate() - 10); // 10 days ago

      const metadata: PhotoMetadata[] = [
        {
          timestamp: oldDate,
          device: 'iPhone 14',
          exifData: { make: 'Apple' },
        },
      ];

      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([]);
      mockPrisma.escrow.count.mockResolvedValueOnce(5).mockResolvedValueOnce(0);
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(0);
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeGreaterThanOrEqual(0.3);
      expect(result.reasons.some((r) => r.includes('days ago'))).toBe(true);
    });

    it('should flag seller reusing photos', async () => {
      const metadata: PhotoMetadata[] = [
        {
          timestamp: new Date(),
          device: 'iPhone 14',
          exifData: { make: 'Apple' },
        },
      ];

      // Seller has used these photos before
      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([
        { previousPhotos: ['photo1.jpg', 'other.jpg'] },
      ]);
      mockPrisma.escrow.count.mockResolvedValueOnce(5).mockResolvedValueOnce(0);
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(0);
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeGreaterThanOrEqual(0.4);
      expect(result.reasons.some((r) => r.includes('reused'))).toBe(true);
    });

    it('should flag seller with high dispute rate', async () => {
      const metadata: PhotoMetadata[] = [
        {
          timestamp: new Date(),
          device: 'iPhone 14',
          exifData: { make: 'Apple' },
        },
      ];

      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([]);
      mockPrisma.escrow.count
        .mockResolvedValueOnce(10) // total escrows
        .mockResolvedValueOnce(5); // disputed (50% rate)
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(0);
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeGreaterThanOrEqual(0.3);
      expect(result.reasons.some((r) => r.includes('dispute rate'))).toBe(true);
    });

    it('should block upload for high fraud score', async () => {
      const oldDate = new Date();
      oldDate.setDate(oldDate.getDate() - 10);

      const metadata: PhotoMetadata[] = [
        { timestamp: oldDate }, // Old photo, no EXIF
      ];

      // Multiple fraud indicators
      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([
        { previousPhotos: ['photo1.jpg'] }, // Reused
      ]);
      mockPrisma.escrow.count
        .mockResolvedValueOnce(10)
        .mockResolvedValueOnce(5); // High dispute rate
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(2); // Previous flags
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeGreaterThan(0.7);
      expect(result.blockUpload).toBe(true);
    });

    it('should flag inconsistent device metadata', async () => {
      const metadata: PhotoMetadata[] = [
        {
          timestamp: new Date(),
          device: 'iPhone 14',
          gps: { lat: 5.6037, lon: -0.187 },
          exifData: { make: 'Apple' },
        },
        {
          timestamp: new Date(),
          device: 'Samsung Galaxy', // Different device
          gps: { lat: 6.6885, lon: -1.6244 }, // Different location (250km away)
          exifData: { make: 'Samsung' },
        },
      ];

      mockPrisma.sellerPhotoForensics.findMany.mockResolvedValue([]);
      mockPrisma.escrow.count.mockResolvedValueOnce(5).mockResolvedValueOnce(0);
      mockPrisma.sellerPhotoForensics.count.mockResolvedValue(0);
      mockPrisma.sellerPhotoForensics.create.mockResolvedValue({});

      const result = await service.detectSellerFraud(
        sellerId,
        verificationId,
        photos,
        metadata,
      );

      expect(result.fraudScore).toBeGreaterThan(0.3);
      expect(result.reasons.some((r) => r.includes('different devices'))).toBe(
        true,
      );
      expect(result.reasons.some((r) => r.includes('apart'))).toBe(true);
    });
  });

  describe('getSellerDisputeRate', () => {
    it('should calculate correct dispute rate', async () => {
      mockPrisma.escrow.count
        .mockResolvedValueOnce(20) // total
        .mockResolvedValueOnce(4); // disputed

      const rate = await service.getSellerDisputeRate('seller-123');
      expect(rate).toBe(0.2); // 20%
    });

    it('should return 0 for new seller', async () => {
      mockPrisma.escrow.count
        .mockResolvedValueOnce(0) // no escrows
        .mockResolvedValueOnce(0);

      const rate = await service.getSellerDisputeRate('new-seller');
      expect(rate).toBe(0);
    });
  });
});
