import {
  Controller,
  Post,
  Get,
  Body,
  Param,
  UseGuards,
  HttpCode,
  HttpStatus,
  BadRequestException,
} from '@nestjs/common';
import { JwtAuthGuard } from '../common/guards/jwt-auth.guard';
import { CurrentUser } from '../common/decorators/current-user.decorator';
import { VerificationService } from './verification.service';
import { SellerFraudService } from './seller-fraud.service';
import { RiderCollusionService } from './rider-collusion.service';
import { AIResolverService } from './ai-resolver.service';
import { DisputeService } from './dispute.service';
import { PrismaService } from '../prisma/prisma.service';

// Enhanced services
import { AdaptiveThresholdService } from './adaptive-threshold.service';
import {
  DisputeFeedbackService,
  DisputeFeedbackDto,
} from './dispute-feedback.service';
import { RiderVerificationService } from './rider-verification.service';
import {
  PartialReleaseService,
  PartialReleaseRequest,
  DamageAssessment,
} from './partial-release.service';
import { DisputeReportingService } from './dispute-reporting.service';
import {
  CreateSellerBaselineDto,
  VerifyItemDto,
  CheckSellerFraudDto,
  CheckCollusionDto,
  OpenDisputeDto,
  ManualResolveDto,
  SubmitEvidenceDto,
} from './dto';
import { UserRole } from '@prisma/client';

@Controller('disputes')
@UseGuards(JwtAuthGuard)
export class DisputeController {
  constructor(
    private verificationService: VerificationService,
    private sellerFraudService: SellerFraudService,
    private riderCollusionService: RiderCollusionService,
    private aiResolverService: AIResolverService,
    private disputeService: DisputeService,
    private prisma: PrismaService,
    // Enhanced services
    private adaptiveThreshold: AdaptiveThresholdService,
    private feedbackService: DisputeFeedbackService,
    private riderVerification: RiderVerificationService,
    private partialRelease: PartialReleaseService,
    private reportingService: DisputeReportingService,
  ) {}

  // ============================================
  // VERIFICATION ENDPOINTS
  // ============================================

  /**
   * Seller creates verification baseline
   */
  @Post('verification/baseline')
  @HttpCode(HttpStatus.CREATED)
  async createSellerBaseline(
    @CurrentUser() user: { id: string },
    @Body() dto: CreateSellerBaselineDto,
  ) {
    // Check seller fraud first
    const fraudResult = await this.sellerFraudService.detectSellerFraud(
      user.id,
      'temp', // Will be updated after verification created
      dto.photos,
      [
        {
          timestamp: dto.fingerprint.captureTime,
          device: dto.fingerprint.captureDevice,
        },
      ],
    );

    if (fraudResult.blockUpload) {
      throw new BadRequestException({
        message: 'Upload blocked due to fraud indicators',
        reasons: fraudResult.reasons,
        fraudScore: fraudResult.fraudScore,
      });
    }

    const verification = await this.verificationService.createSellerBaseline(
      dto.escrowId,
      user.id,
      dto.photos,
      dto.category,
      dto.itemType,
      dto.fingerprint,
    );

    // Update forensics record with correct verification ID
    await this.prisma.sellerPhotoForensics.updateMany({
      where: { sellerId: user.id, itemVerificationId: 'temp' },
      data: { itemVerificationId: verification.id },
    });

    return {
      verification,
      fraudCheck: {
        score: fraudResult.fraudScore,
        requiresReview: fraudResult.requiresReview,
        reasons: fraudResult.reasons,
      },
    };
  }

  /**
   * Buyer verifies item
   * FIXED: Added include to fetch relations
   */
  @Post('verification/verify')
  @HttpCode(HttpStatus.OK)
  async verifyItem(
    @CurrentUser() user: { id: string },
    @Body() dto: VerifyItemDto,
  ) {
    const { verification, matchResult } =
      await this.verificationService.verifyItem(
        dto.escrowId,
        user.id,
        dto.photos,
        dto.fingerprint,
      );

    // Check if auto-dispute should be raised
    if (await this.verificationService.shouldRaiseAutoDispute(dto.escrowId)) {
      // FIXED: Add include to fetch relations
      const fullVerification = await this.prisma.itemVerification.findUnique({
        where: { escrowId: dto.escrowId },
        include: {
          fingerprint: true,        // Now accessible
          attempts: true,           // Now accessible
          sellerForensics: true,    // Now accessible
          riderTracking: true,      // Now accessible
        },
      });

      const dispute = await this.aiResolverService.createAutoDispute(
        dto.escrowId,
        verification.id,
        {
          sellerBaseline: fullVerification?.fingerprint,
          buyerAttempts: fullVerification?.attempts,
          matchScores: fullVerification?.attempts?.map((a) => a.matchScore) || [],
          finalScore: verification.finalMatchScore,
          itemCategory: verification.itemCategory,
          itemType: verification.itemType,
        },
        fullVerification?.sellerForensics,
        fullVerification?.riderTracking,
      );

      return {
        verification,
        matchResult,
        autoDisputeRaised: true,
        dispute: {
          id: dispute.id,
          deliberationEnds: dispute.deliberationEnds,
        },
      };
    }

    return {
      verification,
      matchResult,
      autoDisputeRaised: false,
    };
  }

  /**
   * Get verification status
   */
  @Get('verification/:escrowId')
  @HttpCode(HttpStatus.OK)
  async getVerificationStatus(
    @CurrentUser() user: { id: string },
    @Param('escrowId') escrowId: string,
  ) {
    // Verify user is involved in escrow
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (
      !escrow ||
      (escrow.buyerId !== user.id && escrow.sellerId !== user.id)
    ) {
      throw new BadRequestException('Not authorized to view this verification');
    }

    return this.verificationService.getVerificationStatus(escrowId);
  }

  // ============================================
  // COLLUSION DETECTION ENDPOINTS
  // ============================================

  /**
   * Check for rider-buyer collusion (called on delivery confirmation)
   */
  @Post('collusion/check')
  @HttpCode(HttpStatus.OK)
  async checkCollusion(
    @CurrentUser() user: { id: string },
    @Body() dto: CheckCollusionDto,
  ) {
    const result = await this.riderCollusionService.detectCollusion(
      dto.riderId,
      user.id, // buyer
      dto.escrowId,
      dto.verificationId,
      dto.riderGPS,
      dto.buyerGPS,
      new Date(dto.arrivalTime),
      new Date(dto.scanTime),
    );

    if (result.blockDelivery) {
      throw new BadRequestException({
        message: 'Delivery blocked due to suspected collusion',
        flags: result.flags,
        collusionScore: result.collusionScore,
      });
    }

    return {
      collusionScore: result.collusionScore,
      flags: result.flags,
      requireInspection: result.requireInspection,
    };
  }

  // ============================================
  // DISPUTE ENDPOINTS
  // ============================================

  /**
   * Open manual dispute
   */
  @Post('open')
  @HttpCode(HttpStatus.CREATED)
  async openDispute(
    @CurrentUser() user: { id: string },
    @Body() dto: OpenDisputeDto,
  ) {
    return this.disputeService.openDispute(
      dto.escrowId,
      user.id,
      dto.reason,
      dto.evidenceKeys || [],
    );
  }

  /**
   * Get dispute by ID
   */
  @Get(':disputeId')
  @HttpCode(HttpStatus.OK)
  async getDispute(
    @CurrentUser() user: { id: string },
    @Param('disputeId') disputeId: string,
  ) {
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: disputeId },
      include: {
        escrow: true,
        evidences: true,
      },
    });

    if (!dispute) {
      // Try legacy dispute
      return this.prisma.dispute.findUnique({
        where: { id: disputeId },
        include: { escrow: true },
      });
    }

    // Verify user is involved
    if (
      dispute.raisedBy !== user.id &&
      dispute.respondent !== user.id &&
      dispute.escrow.buyerId !== user.id &&
      dispute.escrow.sellerId !== user.id
    ) {
      throw new BadRequestException('Not authorized to view this dispute');
    }

    return dispute;
  }

  /**
   * Get disputes for user
   */
  @Get()
  @HttpCode(HttpStatus.OK)
  async getUserDisputes(@CurrentUser() user: { id: string }) {
    const [advancedDisputes, legacyDisputes] = await Promise.all([
      this.prisma.advancedDispute.findMany({
        where: {
          OR: [
            { raisedBy: user.id },
            { respondent: user.id },
            { escrow: { buyerId: user.id } },
            { escrow: { sellerId: user.id } },
          ],
        },
        include: { escrow: true },
        orderBy: { createdAt: 'desc' },
      }),
      this.prisma.dispute.findMany({
        where: {
          OR: [
            { initiatedBy: user.id },
            { escrow: { buyerId: user.id } },
            { escrow: { sellerId: user.id } },
          ],
        },
        include: { escrow: true },
        orderBy: { createdAt: 'desc' },
      }),
    ]);

    return {
      advanced: advancedDisputes,
      legacy: legacyDisputes,
    };
  }

  /**
   * Submit evidence for dispute
   * FIXED: Added null check for evidenceDeadline
   */
  @Post('evidence')
  @HttpCode(HttpStatus.CREATED)
  async submitEvidence(
    @CurrentUser() user: { id: string; role: UserRole },
    @Body() dto: SubmitEvidenceDto,
  ) {
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: dto.disputeId },
      include: { escrow: true },
    });

    if (!dispute) {
      throw new BadRequestException('Dispute not found');
    }

    // Verify user is involved
    if (
      dispute.raisedBy !== user.id &&
      dispute.respondent !== user.id &&
      dispute.escrow.buyerId !== user.id &&
      dispute.escrow.sellerId !== user.id
    ) {
      throw new BadRequestException('Not authorized to submit evidence');
    }

    // FIXED: Add null check before comparison
    if (dispute.evidenceDeadline && new Date() > dispute.evidenceDeadline) {
      throw new BadRequestException('Evidence submission deadline has passed');
    }

    return this.prisma.disputeEvidence.create({
      data: {
        disputeId: dto.disputeId,
        submittedBy: user.id,
        submittedByRole: user.role,
        evidenceType: dto.evidenceType,
        fileKey: dto.fileKey,
        description: dto.description,
      },
    });
  }

  // ============================================
  // ADMIN ENDPOINTS
  // ============================================

  /**
   * Manual resolution by admin
   */
  @Post('admin/resolve')
  @HttpCode(HttpStatus.OK)
  async manualResolve(
    @CurrentUser() user: { id: string; role: UserRole },
    @Body() dto: ManualResolveDto,
  ) {
    // Verify admin role
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException(
        'Only admins can manually resolve disputes',
      );
    }

    return this.aiResolverService.manualResolve(
      dto.disputeId,
      user.id,
      dto.decision,
      dto.note,
      dto.buyerAmount,
      dto.sellerAmount,
    );
  }

  /**
   * Get all disputes (admin only)
   */
  @Get('admin/all')
  @HttpCode(HttpStatus.OK)
  async getAllDisputes(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }

    return this.prisma.advancedDispute.findMany({
      include: {
        escrow: true,
        evidences: true,
      },
      orderBy: { createdAt: 'desc' },
    });
  }

  /**
   * Get pending disputes for agent queue
   */
  @Get('admin/queue')
  @HttpCode(HttpStatus.OK)
  async getAgentQueue(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }

    return this.prisma.advancedDispute.findMany({
      where: {
        status: { in: ['UNDER_REVIEW', 'ESCALATED'] },
        tier: { in: ['FAST_TRACK', 'ESCALATED'] },
      },
      include: {
        escrow: true,
        evidences: true,
      },
      orderBy: [
        { tier: 'desc' }, // Escalated first
        { createdAt: 'asc' }, // Oldest first
      ],
    });
  }

  /**
   * Get dispute metrics
   */
  @Get('admin/metrics')
  @HttpCode(HttpStatus.OK)
  async getMetrics(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }

    const today = new Date();
    today.setHours(0, 0, 0, 0);

    const [
      totalDisputes,
      autoResolved,
      escalated,
      pendingReview,
      avgResolutionTime,
    ] = await Promise.all([
      this.prisma.advancedDispute.count(),
      this.prisma.advancedDispute.count({
        where: { aiDeliberated: true, tier: 'AUTO' },
      }),
      this.prisma.advancedDispute.count({
        where: { tier: { in: ['FAST_TRACK', 'ESCALATED'] } },
      }),
      this.prisma.advancedDispute.count({
        where: { status: 'UNDER_REVIEW' },
      }),
      this.prisma.advancedDispute.aggregate({
        _avg: {
          aiConfidence: true,
        },
        where: {
          resolvedAt: { not: null },
        },
      }),
    ]);

    return {
      totalDisputes,
      autoResolved,
      escalated,
      pendingReview,
      avgAIConfidence: avgResolutionTime._avg.aiConfidence || 0,
      autoResolutionRate: totalDisputes > 0 ? autoResolved / totalDisputes : 0,
    };
  }

  // ============================================
  // FEEDBACK ENDPOINTS
  // ============================================

  /**
   * Submit feedback for dispute resolution
   */
  @Post('feedback')
  @HttpCode(HttpStatus.CREATED)
  async submitFeedback(
    @CurrentUser() user: { id: string },
    @Body() dto: DisputeFeedbackDto,
  ) {
    return this.feedbackService.submitFeedback(user.id, dto);
  }

  /**
   * Get feedback summary (admin)
   */
  @Get('admin/feedback/summary')
  @HttpCode(HttpStatus.OK)
  async getFeedbackSummary(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.feedbackService.getFeedbackSummary();
  }

  // ============================================
  // RIDER VERIFICATION ENDPOINTS
  // ============================================

  /**
   * Verify pickup from seller
   */
  @Post('rider/verify-pickup')
  @HttpCode(HttpStatus.OK)
  async verifyPickup(@Body() dto: any) {
    return this.riderVerification.verifyPickup(dto);
  }

  /**
   * Verify delivery to buyer
   */
  @Post('rider/verify-delivery')
  @HttpCode(HttpStatus.OK)
  async verifyDelivery(@Body() dto: any) {
    return this.riderVerification.verifyDelivery(dto);
  }

  /**
   * Get rider verification stats
   */
  @Get('rider/:riderId/stats')
  @HttpCode(HttpStatus.OK)
  async getRiderStats(@Param('riderId') riderId: string) {
    return this.riderVerification.getRiderVerificationStats(riderId);
  }

  // ============================================
  // PARTIAL RELEASE ENDPOINTS
  // ============================================

  /**
   * Execute partial release (admin)
   */
  @Post('admin/partial-release')
  @HttpCode(HttpStatus.OK)
  async executePartialRelease(
    @CurrentUser() user: { id: string; role: UserRole },
    @Body() dto: PartialReleaseRequest,
  ) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.partialRelease.executePartialRelease(dto, user.id);
  }

  /**
   * Assess damage and suggest split
   */
  @Post('admin/damage-assessment')
  @HttpCode(HttpStatus.OK)
  async assessDamage(
    @CurrentUser() user: { role: UserRole },
    @Body() dto: DamageAssessment,
  ) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.partialRelease.assessDamageAndSuggestSplit(dto);
  }

  /**
   * Get split options
   */
  @Get('admin/split-options')
  @HttpCode(HttpStatus.OK)
  async getSplitOptions(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.partialRelease.getSplitOptions();
  }

  /**
   * Check escalation triggers
   */
  @Post('admin/check-escalation/:disputeId')
  @HttpCode(HttpStatus.OK)
  async checkEscalation(
    @CurrentUser() user: { role: UserRole },
    @Param('disputeId') disputeId: string,
  ) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.partialRelease.checkEscalationTriggers(disputeId);
  }

  // ============================================
  // REPORTING ENDPOINTS
  // ============================================

  /**
   * Get daily report
   */
  @Get('admin/reports/daily')
  @HttpCode(HttpStatus.OK)
  async getDailyReport(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.reportingService.getReports('DAILY', 30);
  }

  /**
   * Get weekly report
   */
  @Get('admin/reports/weekly')
  @HttpCode(HttpStatus.OK)
  async getWeeklyReport(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.reportingService.getReports('WEEKLY', 12);
  }

  /**
   * Get alerts
   */
  @Get('admin/alerts')
  @HttpCode(HttpStatus.OK)
  async getAlerts(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.reportingService.getAlerts('PENDING');
  }

  // ============================================
  // ADAPTIVE THRESHOLD ENDPOINTS
  // ============================================

  /**
   * Get current adjusted thresholds
   */
  @Get('admin/thresholds')
  @HttpCode(HttpStatus.OK)
  async getCurrentThresholds(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.adaptiveThreshold.getCurrentAdjustments();
  }

  /**
   * Get threshold adjustment history
   */
  @Get('admin/thresholds/history')
  @HttpCode(HttpStatus.OK)
  async getThresholdHistory(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    return this.adaptiveThreshold.getAdjustmentHistory();
  }

  /**
   * Reset thresholds to defaults
   */
  @Post('admin/thresholds/reset')
  @HttpCode(HttpStatus.OK)
  async resetThresholds(@CurrentUser() user: { role: UserRole }) {
    if (user.role !== UserRole.ADMIN && user.role !== UserRole.SUPER_ADMIN) {
      throw new BadRequestException('Admin access required');
    }
    this.adaptiveThreshold.resetToDefaults();
    return { message: 'Thresholds reset to defaults' };
  }
}