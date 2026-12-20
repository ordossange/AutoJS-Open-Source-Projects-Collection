import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { QueueGateway } from '../gateway/queue.gateway';

@Injectable()
export class ApiService {
  constructor(
    private prisma: PrismaService,
    private queueGateway: QueueGateway,
  ) {}

  async getServices() {
    return this.prisma.service.findMany();
  }

  async getServiceTypes() {
    return this.prisma.serviceType.findMany();
  }

  async getClientByTelegramId(telegramId: string) {
    return this.prisma.client.findUnique({
      where: { telegramId },
      include: {
        vehicles: true,
        queues: {
          include: { service: true, serviceType: true },
          orderBy: { createdAt: 'desc' },
          take: 1,
        },
      },
    });
  }

  async joinQueue(data: any) {
    const { telegramId, serviceId, serviceTypeId, vehicleData } = data;
    
    let client = await this.prisma.client.findUnique({ where: { telegramId } });
    if (!client) {
      client = await this.prisma.client.create({
        data: { telegramId, name: data.name || 'Mijoz' }
      });
    }

    // Check if already in queue
    const activeQueue = await this.prisma.queueEntry.findFirst({
      where: { clientId: client.id, status: 'WAITING' }
    });
    if (activeQueue) {
      throw new Error('Sizda allaqachon faol navbat mavjud.');
    }

    let vehicle;
    if (vehicleData.id) {
      vehicle = await this.prisma.vehicle.findUnique({ where: { id: vehicleData.id } });
    } else {
      vehicle = await this.prisma.vehicle.create({
        data: { ...vehicleData, clientId: client.id }
      });
    }

    const waitingCount = await this.prisma.queueEntry.count({
      where: { serviceId, status: 'WAITING' }
    });

    const entry = await this.prisma.queueEntry.create({
      data: {
        clientId: client.id,
        serviceId,
        serviceTypeId,
        queueNumber: waitingCount + 1,
        status: 'WAITING',
      },
      include: {
        client: true,
        service: true,
        serviceType: true,
      }
    });

    // Notify websocket clients
    this.queueGateway.notifyQueueUpdate(serviceId);

    // Notify bot
    this.queueGateway.notifyClient(client.telegramId, 'JOIN', { waitingCount, queueNumber: entry.queueNumber });

    return entry;
  }

  async getAdminQueue(serviceId: number, admin: any) {
    if (admin && admin.role === 'ADMIN' && admin.serviceId !== serviceId) {
      throw new Error('No permission for this branch');
    }
    return this.prisma.queueEntry.findMany({
      where: { serviceId, status: { in: ['WAITING', 'IN_PROGRESS'] } },
      include: { client: { include: { vehicles: true } }, serviceType: true },
      orderBy: { queueNumber: 'asc' },
    });
  }

  async updateQueueStatus(entryId: number, status: string, admin: any) {
    const entryCheck = await this.prisma.queueEntry.findUnique({ where: { id: entryId }});
    if (admin && admin.role === 'ADMIN' && admin.serviceId !== entryCheck.serviceId) {
      throw new Error('No permission to update this branch');
    }

    const entry = await this.prisma.queueEntry.update({
      where: { id: entryId },
      data: { status },
      include: { client: true, service: true },
    });

    this.queueGateway.notifyQueueUpdate(entry.serviceId);

    if (status === 'COMPLETED' || status === 'CANCELLED') {
      const waitingQueue = await this.prisma.queueEntry.findMany({
        where: { serviceId: entry.serviceId, status: 'WAITING' },
        orderBy: { queueNumber: 'asc' },
        include: { client: true },
      });

      for (let i = 0; i < waitingQueue.length; i++) {
        const waitingEntry = waitingQueue[i];
        if (i === 3) {
          this.queueGateway.notifyClient(waitingEntry.client.telegramId, 'AHEAD', { remaining: 3 });
        } else if (i === 1) {
          this.queueGateway.notifyClient(waitingEntry.client.telegramId, 'AHEAD', { remaining: 1 });
        } else if (i === 0) {
          this.queueGateway.notifyClient(waitingEntry.client.telegramId, 'AHEAD', { remaining: 0 });
        }
      }

      if (status === 'COMPLETED') {
        this.queueGateway.notifyClient(entry.client.telegramId, 'RATE_REQUEST', { entryId: entry.id, serviceName: entry.service.name });
      }
    }

    return entry;
  }

  async getClients() {
    return this.prisma.client.findMany({
      include: {
        vehicles: true,
        queues: {
          include: { service: true, serviceType: true },
          orderBy: { createdAt: 'desc' }
        },
        ratings: true
      },
      orderBy: { createdAt: 'desc' }
    });
  }

  async rateQueueEntry(entryId: number, telegramId: string, rating: number, comment?: string) {
    const client = await this.prisma.client.findUnique({ where: { telegramId } });
    if (!client) throw new Error('Client not found');
    return this.prisma.rating.create({
      data: { queueEntryId: entryId, clientId: client.id, rating, comment }
    });
  }
}
