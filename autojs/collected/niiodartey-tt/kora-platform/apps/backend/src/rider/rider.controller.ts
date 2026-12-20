import {
  Controller,
  Post,
  Get,
  Patch,
  Body,
  Param,
  Query,
  UseGuards,
  HttpCode,
  HttpStatus,
} from '@nestjs/common';
import { RiderService } from './rider.service';
import { JwtAuthGuard } from '../auth/guards/jwt-auth.guard';
import { RolesGuard } from '../auth/guards/roles.guard';
import { Roles } from '../auth/decorators/roles.decorator';
import { CurrentUser } from '../auth/decorators/current-user.decorator';
import {
  RegisterRiderDto,
  UploadLicenseDto,
  UploadVehicleDocDto,
  UpdateRiderProfileDto,
  ApproveRiderDto,
  RejectRiderDto,
  SuspendRiderDto,
} from './dto/register-rider.dto';
import { RiderStatus } from '@prisma/client';

@Controller('riders')
export class RiderController {
  constructor(private riderService: RiderService) {}

  // ============================================
  // PUBLIC ENDPOINTS (No Auth Required)
  // ============================================

  /**
   * Register new rider
   * POST /riders/register
   */
  @Post('register')
  @HttpCode(HttpStatus.CREATED)
  async registerRider(@Body() dto: RegisterRiderDto) {
    return this.riderService.registerRider(dto);
  }

  // ============================================
  // RIDER ENDPOINTS (Requires Auth)
  // ============================================

  /**
   * Get current rider profile
   * GET /riders/me
   */
  @Get('me')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async getMyProfile(@CurrentUser() user: { id: string; riderId?: string }) {
    // Find rider by userId
    const rider = await this.riderService.getRiderProfile(user.riderId || user.id);
    return rider;
  }

  /**
   * Update rider profile
   * PATCH /riders/me
   */
  @Patch('me')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async updateMyProfile(
    @CurrentUser() user: { id: string; riderId?: string },
    @Body() dto: UpdateRiderProfileDto,
  ) {
    return this.riderService.updateRiderProfile(
      user.riderId || user.id,
      dto,
      user.id,
    );
  }

  /**
   * Get my rider statistics
   * GET /riders/me/stats
   */
  @Get('me/stats')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.OK)
  async getMyStats(@CurrentUser() user: { id: string; riderId?: string }) {
    return this.riderService.getRiderStats(user.riderId || user.id);
  }

  /**
   * Upload driver's license
   * POST /riders/me/upload-license
   */
  @Post('me/upload-license')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.CREATED)
  async uploadLicense(
    @CurrentUser() user: { id: string; riderId?: string },
    @Body() dto: UploadLicenseDto,
  ) {
    return this.riderService.uploadLicense(dto, user.id);
  }

  /**
   * Upload vehicle document
   * POST /riders/me/upload-document
   */
  @Post('me/upload-document')
  @UseGuards(JwtAuthGuard)
  @HttpCode(HttpStatus.CREATED)
  async uploadDocument(
    @CurrentUser() user: { id: string; riderId?: string },
    @Body() dto: UploadVehicleDocDto,
  ) {
    return this.riderService.uploadVehicleDocument(dto, user.id);
  }

  // ============================================
  // ADMIN ENDPOINTS
  // ============================================

  /**
   * Get all riders (paginated)
   * GET /riders/admin/all?page=1&limit=20&status=AVAILABLE
   */
  @Get('admin/all')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async getAllRiders(
    @Query('page') page: string = '1',
    @Query('limit') limit: string = '20',
    @Query('status') status?: RiderStatus,
  ) {
    return this.riderService.getAllRiders(
      parseInt(page),
      parseInt(limit),
      status,
    );
  }

  /**
   * Get specific rider profile (admin)
   * GET /riders/admin/:riderId
   */
  @Get('admin/:riderId')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async getRiderProfile(@Param('riderId') riderId: string) {
    return this.riderService.getRiderProfile(riderId);
  }

  /**
   * Get rider statistics (admin)
   * GET /riders/admin/:riderId/stats
   */
  @Get('admin/:riderId/stats')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async getRiderStats(@Param('riderId') riderId: string) {
    return this.riderService.getRiderStats(riderId);
  }

  /**
   * Approve rider
   * POST /riders/admin/approve
   */
  @Post('admin/approve')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async approveRider(
    @CurrentUser() user: { id: string },
    @Body() dto: ApproveRiderDto,
  ) {
    return this.riderService.approveRider(dto, user.id);
  }

  /**
   * Reject rider application
   * POST /riders/admin/reject
   */
  @Post('admin/reject')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async rejectRider(
    @CurrentUser() user: { id: string },
    @Body() dto: RejectRiderDto,
  ) {
    return this.riderService.rejectRider(dto, user.id);
  }

  /**
   * Suspend rider
   * POST /riders/admin/suspend
   */
  @Post('admin/suspend')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async suspendRider(
    @CurrentUser() user: { id: string },
    @Body() dto: SuspendRiderDto,
  ) {
    return this.riderService.suspendRider(dto, user.id);
  }

  /**
   * Update rider profile (admin)
   * PATCH /riders/admin/:riderId
   */
  @Patch('admin/:riderId')
  @UseGuards(JwtAuthGuard, RolesGuard)
  @Roles('ADMIN', 'SUPER_ADMIN')
  @HttpCode(HttpStatus.OK)
  async updateRiderProfile(
    @CurrentUser() user: { id: string },
    @Param('riderId') riderId: string,
    @Body() dto: UpdateRiderProfileDto,
  ) {
    return this.riderService.updateRiderProfile(riderId, dto, user.id);
  }
}