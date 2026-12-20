import {
  Injectable,
  BadRequestException,
  NotFoundException,
  Logger,
  ConflictException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AuditService } from '../audit/audit.service';
import { RiderStatus, AuditAction } from '@prisma/client';
import {
  RegisterRiderDto,
  UploadLicenseDto,
  UploadVehicleDocDto,
  UpdateRiderProfileDto,
  ApproveRiderDto,
  RejectRiderDto,
  SuspendRiderDto,
} from './dto/register-rider.dto';

@Injectable()
export class RiderService {
  private readonly logger = new Logger(RiderService.name);

  constructor(
    private prisma: PrismaService,
    private audit: AuditService,
  ) {}

  /**
   * Register new rider
   * Creates user account + rider profile
   */
  async registerRider(dto: RegisterRiderDto, userId?: string) {
    // Check if user already has rider profile
    if (userId) {
      const existing = await this.prisma.rider.findUnique({
        where: { userId },
      });

      if (existing) {
        throw new ConflictException('User already registered as rider');
      }
    }

    // Check if license plate already registered
    const existingPlate = await this.prisma.rider.findUnique({
      where: { licensePlate: dto.licensePlate },
    });

    if (existingPlate) {
      throw new ConflictException('License plate already registered');
    }

    // Check if license number already registered
    const existingLicense = await this.prisma.rider.findFirst({
      where: { licenseNumber: dto.licenseNumber },
    });

    if (existingLicense) {
      throw new ConflictException('License number already registered');
    }

    // If no userId provided, create new user account
    let finalUserId = userId;
    if (!finalUserId) {
      // Generate random password (rider will reset via SMS)
      const tempPassword = Math.random().toString(36).slice(-12);

      const user = await this.prisma.user.create({
        data: {
          email: `${dto.phone.replace('+', '')}@rider.kora.com`,
          phone: dto.phone,
          firstName: dto.firstName,
          lastName: dto.lastName,
          password: tempPassword, // TODO: Hash this
          role: 'BUYER', // Will be upgraded to RIDER role
          status: 'PENDING_VERIFICATION',
        },
      });

      finalUserId = user.id;
    }

    // Create rider profile
    const rider = await this.prisma.rider.create({
      data: {
        userId: finalUserId,
        vehicleType: dto.vehicleType,
        licensePlate: dto.licensePlate,
        licenseNumber: dto.licenseNumber,
        vehicleMake: dto.vehicleMake,
        vehicleModel: dto.vehicleModel,
        vehicleColor: dto.vehicleColor,
        vehicleYear: dto.vehicleYear,
        emergencyContactName: dto.emergencyContactName,
        emergencyContactPhone: dto.emergencyContactPhone,
        address: dto.address,
        city: dto.city,
        region: dto.region,
        status: RiderStatus.AVAILABLE, // Start as pending verification
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.RIDER_REGISTERED,
      entityType: 'Rider',
      entityId: rider.id,
      actorId: finalUserId,
      after: rider,
      metadata: {
        licensePlate: dto.licensePlate,
        vehicleType: dto.vehicleType,
      },
    });

    this.logger.log(`Rider ${rider.id} registered for user ${finalUserId}`);

    return {
      riderId: rider.id,
      userId: finalUserId,
      status: rider.status,
      message: 'Rider registered successfully. Please upload required documents.',
    };
  }

  /**
   * Upload driver's license
   */
  async uploadLicense(dto: UploadLicenseDto, uploadedBy: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: dto.riderId },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    // Create document record
    const document = await this.prisma.riderDocument.create({
      data: {
        riderId: dto.riderId,
        documentType: 'DRIVERS_LICENSE',
        fileKey: dto.fileKey,
        fileName: dto.fileName,
        licenseNumber: dto.licenseNumber,
        status: 'PENDING',
        uploadedAt: new Date(),
      },
    });

    // Update rider license info
    await this.prisma.rider.update({
      where: { id: dto.riderId },
      data: {
        licenseNumber: dto.licenseNumber,
        licenseFileKey: dto.fileKey,
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.RIDER_STATUS_CHANGED,
      entityType: 'Rider',
      entityId: dto.riderId,
      actorId: uploadedBy,
      metadata: {
        action: 'LICENSE_UPLOADED',
        documentId: document.id,
      },
    });

    this.logger.log(`License uploaded for rider ${dto.riderId}`);

    return {
      documentId: document.id,
      status: 'PENDING',
      message: 'License uploaded successfully. Awaiting admin verification.',
    };
  }

  /**
   * Upload vehicle documents (insurance, registration, roadworthy)
   */
  async uploadVehicleDocument(dto: UploadVehicleDocDto, uploadedBy: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: dto.riderId },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    const document = await this.prisma.riderDocument.create({
      data: {
        riderId: dto.riderId,
        documentType: dto.documentType,
        fileKey: dto.fileKey,
        fileName: dto.fileName,
        status: 'PENDING',
        uploadedAt: new Date(),
      },
    });

    this.logger.log(
      `${dto.documentType} uploaded for rider ${dto.riderId}`,
    );

    return {
      documentId: document.id,
      status: 'PENDING',
      message: `${dto.documentType} uploaded successfully.`,
    };
  }

  /**
   * Get rider profile
   */
  async getRiderProfile(riderId: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: riderId },
      include: {
        user: {
          select: {
            id: true,
            email: true,
            phone: true,
            firstName: true,
            lastName: true,
            status: true,
          },
        },
        documents: {
          orderBy: { uploadedAt: 'desc' },
        },
        trips: {
          where: {
            status: { in: ['ACCEPTED', 'PICKED_UP', 'IN_TRANSIT'] },
          },
          orderBy: { createdAt: 'desc' },
        },
        penalties: {
          where: { isActive: true },
          orderBy: { createdAt: 'desc' },
        },
      },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    return rider;
  }

  /**
   * Update rider profile
   */
  async updateRiderProfile(
    riderId: string,
    dto: UpdateRiderProfileDto,
    updatedBy: string,
  ) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: riderId },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    const updated = await this.prisma.rider.update({
      where: { id: riderId },
      data: dto,
    });

    await this.audit.log({
      action: AuditAction.RIDER_STATUS_CHANGED,
      entityType: 'Rider',
      entityId: riderId,
      actorId: updatedBy,
      before: rider,
      after: updated,
      metadata: { action: 'PROFILE_UPDATED' },
    });

    this.logger.log(`Rider ${riderId} profile updated`);

    return updated;
  }

  /**
   * ADMIN: Approve rider
   */
  async approveRider(dto: ApproveRiderDto, approvedBy: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: dto.riderId },
      include: { user: true },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    // Check all required documents uploaded
    const documents = await this.prisma.riderDocument.count({
      where: {
        riderId: dto.riderId,
        documentType: { in: ['DRIVERS_LICENSE'] },
      },
    });

    if (documents === 0) {
      throw new BadRequestException(
        'Cannot approve rider without uploaded license',
      );
    }

    // Update rider status
    const updated = await this.prisma.rider.update({
      where: { id: dto.riderId },
      data: {
        status: RiderStatus.AVAILABLE,
        verifiedAt: new Date(),
        verifiedBy: approvedBy,
      },
    });

    // Update user role to RIDER (if not already)
    await this.prisma.user.update({
      where: { id: rider.userId },
      data: {
        status: 'ACTIVE',
      },
    });

    // Approve all documents
    await this.prisma.riderDocument.updateMany({
      where: { riderId: dto.riderId },
      data: {
        status: 'APPROVED',
        verifiedAt: new Date(),
        verifiedBy: approvedBy,
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.ADMIN_ACTION,
      entityType: 'Rider',
      entityId: dto.riderId,
      actorId: approvedBy,
      before: { status: rider.status },
      after: { status: RiderStatus.AVAILABLE },
      metadata: {
        action: 'RIDER_APPROVED',
        notes: dto.notes,
      },
    });

    this.logger.log(`Rider ${dto.riderId} approved by ${approvedBy}`);

    // TODO: Send SMS notification to rider

    return {
      riderId: dto.riderId,
      status: RiderStatus.AVAILABLE,
      message: 'Rider approved successfully',
    };
  }

  /**
   * ADMIN: Reject rider application
   */
  async rejectRider(dto: RejectRiderDto, rejectedBy: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: dto.riderId },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    // Update rider status
    await this.prisma.rider.update({
      where: { id: dto.riderId },
      data: {
        status: RiderStatus.SUSPENDED,
      },
    });

    // Reject all pending documents
    await this.prisma.riderDocument.updateMany({
      where: {
        riderId: dto.riderId,
        status: 'PENDING',
      },
      data: {
        status: 'REJECTED',
        verifiedAt: new Date(),
        verifiedBy: rejectedBy,
        rejectionReason: dto.reason,
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.ADMIN_ACTION,
      entityType: 'Rider',
      entityId: dto.riderId,
      actorId: rejectedBy,
      metadata: {
        action: 'RIDER_REJECTED',
        reason: dto.reason,
      },
    });

    this.logger.log(`Rider ${dto.riderId} rejected by ${rejectedBy}`);

    // TODO: Send SMS notification to rider

    return {
      riderId: dto.riderId,
      status: RiderStatus.SUSPENDED,
      message: 'Rider application rejected',
    };
  }

  /**
   * ADMIN: Suspend rider
   */
  async suspendRider(dto: SuspendRiderDto, suspendedBy: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: dto.riderId },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    // Create penalty record
    await this.prisma.riderPenalty.create({
      data: {
        riderId: dto.riderId,
        type: 'SUSPENSION',
        reason: dto.reason,
        isActive: true,
        suspensionUntil: dto.suspendUntil,
        issuedBy: suspendedBy,
      },
    });

    // Update rider status
    await this.prisma.rider.update({
      where: { id: dto.riderId },
      data: {
        status: RiderStatus.SUSPENDED,
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.RIDER_SUSPENDED,
      entityType: 'Rider',
      entityId: dto.riderId,
      actorId: suspendedBy,
      metadata: {
        reason: dto.reason,
        suspendUntil: dto.suspendUntil,
      },
    });

    this.logger.log(`Rider ${dto.riderId} suspended by ${suspendedBy}`);

    // TODO: Send SMS notification to rider

    return {
      riderId: dto.riderId,
      status: RiderStatus.SUSPENDED,
      message: 'Rider suspended successfully',
    };
  }

  /**
   * Get all riders (admin)
   */
  async getAllRiders(
    page: number = 1,
    limit: number = 20,
    status?: RiderStatus,
  ) {
    const skip = (page - 1) * limit;

    const where = status ? { status } : {};

    const [riders, total] = await Promise.all([
      this.prisma.rider.findMany({
        where,
        skip,
        take: limit,
        include: {
          user: {
            select: {
              id: true,
              firstName: true,
              lastName: true,
              phone: true,
              status: true,
            },
          },
          _count: {
            select: {
              trips: true,
              penalties: true,
            },
          },
        },
        orderBy: { createdAt: 'desc' },
      }),
      this.prisma.rider.count({ where }),
    ]);

    return {
      riders,
      pagination: {
        page,
        limit,
        total,
        totalPages: Math.ceil(total / limit),
      },
    };
  }

  /**
   * Get rider statistics
   */
  async getRiderStats(riderId: string) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: riderId },
    });

    if (!rider) {
      throw new NotFoundException('Rider not found');
    }

    const [totalTrips, completedTrips, cancelledTrips, activePenalties] =
      await Promise.all([
        this.prisma.trip.count({
          where: { riderId },
        }),
        this.prisma.trip.count({
          where: {
            riderId,
            status: 'COMPLETED',
          },
        }),
        this.prisma.trip.count({
          where: {
            riderId,
            status: 'CANCELLED',
          },
        }),
        this.prisma.riderPenalty.count({
          where: {
            riderId,
            isActive: true,
          },
        }),
      ]);

    const completionRate =
      totalTrips > 0 ? (completedTrips / totalTrips) * 100 : 0;

    return {
      riderId,
      totalTrips,
      completedTrips,
      cancelledTrips,
      activePenalties,
      completionRate: Math.round(completionRate * 100) / 100,
      rating: rider.rating?.toNumber() || 0,
      totalRatings: rider.totalRatings,
      status: rider.status,
    };
  }
}