import { Controller, Get, Post, Body, Param, UseGuards, Request } from '@nestjs/common';
import { ApiService } from './api.service';
import { TelegramAuthGuard } from './auth.guard';
import { AdminGuard } from './admin.guard';

@Controller('api')
@UseGuards(TelegramAuthGuard)
export class ApiController {
  constructor(private readonly apiService: ApiService) {}

  @Get('services')
  getServices() {
    return this.apiService.getServices();
  }

  @Get('service-types')
  getServiceTypes() {
    return this.apiService.getServiceTypes();
  }

  @Get('client/:telegramId')
  getClient(@Param('telegramId') telegramId: string) {
    return this.apiService.getClientByTelegramId(telegramId);
  }

  @Post('queue/join')
  joinQueue(@Body() data: any) {
    return this.apiService.joinQueue(data);
  }

  @UseGuards(AdminGuard)
  @Get('admin/queue/:serviceId')
  getAdminQueue(@Param('serviceId') serviceId: string, @Request() req: any) {
    return this.apiService.getAdminQueue(parseInt(serviceId), req.admin);
  }

  @UseGuards(AdminGuard)
  @Post('admin/queue/:entryId/status')
  updateQueueStatus(@Param('entryId') entryId: string, @Body() data: { status: string }, @Request() req: any) {
    return this.apiService.updateQueueStatus(parseInt(entryId), data.status, req.admin);
  }

  @UseGuards(AdminGuard)
  @Get('admin/clients')
  getClients() {
    return this.apiService.getClients();
  }

  @Post('queue/:entryId/rate')
  rateQueueEntry(@Param('entryId') entryId: string, @Body() data: { telegramId: string, rating: number, comment?: string }) {
    return this.apiService.rateQueueEntry(parseInt(entryId), data.telegramId, data.rating, data.comment);
  }
}
