import { Injectable, Logger, NotFoundException, ConflictException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { RiderStatus } from '@prisma/client';

@Injectable()
export class RiderService {
  private readonly logger = new Logger(RiderService.name);

  constructor(private prisma: PrismaService) {}

  /**
   * Seller adds personal rider
   */
  async addPersonalRider(sellerId: string, riderData: any) {
    const rider = await this.prisma.rider.create({
      data: {
        userId: riderData.userId,
        sellerId,
        vehicleType: riderData.vehicleType,
        licensePlate: riderData.licensePlate,
        status: RiderStatus.AVAILABLE,
      },
    });

    this.logger.log(`Seller ${sellerId} added personal rider ${rider.id}`);
    return rider;
  }

  /**
   * Check if rider is available
   */
  async isRiderAvailable(riderId: string): Promise<boolean> {
    const rider = await this.prisma.rider.findUnique({
      where: { id: riderId },
    });

    if (!rider) {
      throw new NotFoundException(`Rider not found: ${riderId}`);
    }

    return rider.status === RiderStatus.AVAILABLE;
  }

  /**
   * Assign rider to escrow (FIXED - Truly Atomic with escrow assignment)
   */
  async assignRider(escrowId: string, riderId: string) {
    // ✅ FIX: Atomic check-and-update with escrow assignment in a single operation
    const result = await this.prisma.rider.updateMany({
      where: {
        id: riderId,
        status: RiderStatus.AVAILABLE, // Only update if AVAILABLE
      },
      data: {
        status: RiderStatus.BUSY,
        currentEscrowId: escrowId, // ✅ Link rider to escrow/trip
      },
    });

    // Check if update actually happened
    if (result.count === 0) {
      // Either rider doesn't exist or is not available
      const rider = await this.prisma.rider.findUnique({
        where: { id: riderId },
      });

      if (!rider) {
        throw new NotFoundException(`Rider not found: ${riderId}`);
      }

      throw new ConflictException(
        `Rider ${riderId} is not available (status: ${rider.status})`
      );
    }

    this.logger.log(`Rider ${riderId} assigned to escrow ${escrowId}`);
  }
}