import { Test, TestingModule } from '@nestjs/testing';
import {
  RiderVerificationService,
  PickupVerification,
  DeliveryVerification,
} from '../rider-verification.service';
import { PrismaService } from '../../prisma/prisma.service';

describe('RiderVerificationService', () => {
  let service: RiderVerificationService;

  const mockPrisma = {
    riderVerification: {
      create: jest.fn().mockResolvedValue({}),
      findMany: jest.fn(),
      findFirst: jest.fn(),
    },
  };

  beforeEach(async () => {
    const module: TestingModule = await Test.createTestingModule({
      providers: [
        RiderVerificationService,
        { provide: PrismaService, useValue: mockPrisma },
      ],
    }).compile();

    service = module.get<RiderVerificationService>(RiderVerificationService);
    jest.clearAllMocks();
    mockPrisma.riderVerification.create.mockResolvedValue({});
  });

  describe('verifyPickup', () => {
    const createValidPickup = (): PickupVerification => {
      const now = new Date();
      return {
        riderId: 'rider-123',
        escrowId: 'escrow-123',
        sellerGPS: { lat: 5.6037, lon: -0.187 },
        riderGPS: { lat: 5.6037, lon: -0.187 },
        photo: {
          photoUrl: 'https://storage.example.com/pickup.jpg',
          timestamp: now,
          gps: { lat: 5.6037, lon: -0.187 },
          deviceId: 'device-123',
          photoHash: 'abc123hash',
          exifTimestamp: now,
        },
        sellerConfirmed: true,
      };
    };

    it('should pass valid pickup verification with matching GPS', async () => {
      const result = await service.verifyPickup(createValidPickup());

      expect(result.verified).toBe(true);
      expect(result.flags).toHaveLength(0);
      expect(result.confidence).toBe(1.0);
    });

    it('should flag GPS mismatch when rider far from seller', async () => {
      const pickup = createValidPickup();
      pickup.riderGPS = { lat: 6.0, lon: 0.0 }; // Far away
      pickup.photo.gps = { lat: 6.0, lon: 0.0 };

      const result = await service.verifyPickup(pickup);

      // GPS mismatch: -0.3, Photo GPS mismatch from seller: could be flagged
      expect(result.flags.some((f) => f.includes('GPS mismatch'))).toBe(true);
      expect(result.confidence).toBeLessThan(1.0);
    });

    it('should flag stale photos', async () => {
      const pickup = createValidPickup();
      pickup.photo.timestamp = new Date(Date.now() - 10 * 60 * 1000); // 10 minutes old

      const result = await service.verifyPickup(pickup);

      expect(result.flags.some((f) => f.includes('Stale photo'))).toBe(true);
    });

    it('should flag EXIF timestamp mismatch', async () => {
      const pickup = createValidPickup();
      pickup.photo.exifTimestamp = new Date(Date.now() - 5 * 60 * 1000); // 5 minutes different

      const result = await service.verifyPickup(pickup);

      expect(
        result.flags.some((f) => f.includes('EXIF timestamp mismatch')),
      ).toBe(true);
    });

    it('should flag when seller has not confirmed', async () => {
      const pickup = createValidPickup();
      pickup.sellerConfirmed = false;

      const result = await service.verifyPickup(pickup);

      expect(
        result.flags.some((f) => f.includes('Seller has not confirmed')),
      ).toBe(true);
    });
  });

  describe('verifyDelivery', () => {
    const createValidDelivery = (): DeliveryVerification => {
      const now = new Date();
      return {
        riderId: 'rider-123',
        escrowId: 'escrow-123',
        buyerGPS: { lat: 5.55, lon: -0.2 },
        riderGPS: { lat: 5.55, lon: -0.2 },
        photo: {
          photoUrl: 'https://storage.example.com/delivery.jpg',
          timestamp: now,
          gps: { lat: 5.55, lon: -0.2 },
          deviceId: 'device-123',
          photoHash: 'def456hash',
          exifTimestamp: now,
        },
        buyerConfirmed: true,
      };
    };

    it('should pass valid delivery verification', async () => {
      const result = await service.verifyDelivery(createValidDelivery());

      expect(result.verified).toBe(true);
      expect(result.confidence).toBeGreaterThanOrEqual(0.6);
    });

    it('should flag GPS mismatch at delivery', async () => {
      const delivery = createValidDelivery();
      delivery.riderGPS = { lat: 6.0, lon: 0.0 }; // Far from buyer
      delivery.photo.gps = { lat: 6.0, lon: 0.0 };

      const result = await service.verifyDelivery(delivery);

      expect(result.flags.some((f) => f.includes('GPS mismatch'))).toBe(true);
    });

    it('should flag when buyer has not confirmed', async () => {
      const delivery = createValidDelivery();
      delivery.buyerConfirmed = false;

      const result = await service.verifyDelivery(delivery);

      expect(
        result.flags.some((f) => f.includes('Buyer has not confirmed')),
      ).toBe(true);
    });
  });
});
