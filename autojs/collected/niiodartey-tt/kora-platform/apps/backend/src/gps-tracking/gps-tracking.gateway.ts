import {
  WebSocketGateway,
  WebSocketServer,
  SubscribeMessage,
  OnGatewayConnection,
  OnGatewayDisconnect,
  ConnectedSocket,
  MessageBody,
} from '@nestjs/websockets';
import { Server, Socket } from 'socket.io';
import { Logger, UseGuards } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { WsJwtGuard } from '../auth/guards/ws-jwt.guard';

interface LocationUpdate {
  riderId: string;
  latitude: number;
  longitude: number;
  accuracy: number;
  speed?: number;
  heading?: number;
  timestamp: number;
}

interface TrackingSubscription {
  tripId: string;
  role: 'buyer' | 'seller' | 'rider' | 'admin';
}

@WebSocketGateway({
  cors: { origin: '*' },
  namespace: '/gps',
})
export class GpsTrackingGateway
  implements OnGatewayConnection, OnGatewayDisconnect
{
  @WebSocketServer()
  server: Server;

  private readonly logger = new Logger(GpsTrackingGateway.name);
  private activeRiders: Map<string, Socket> = new Map();
  private tripSubscribers: Map<string, Set<string>> = new Map();

  constructor(private prisma: PrismaService) {}

  handleConnection(client: Socket) {
    this.logger.log(`Client connected: ${client.id}`);
  }

  handleDisconnect(client: Socket) {
    this.logger.log(`Client disconnected: ${client.id}`);
    
    // Clean up rider
    for (const [riderId, socket] of this.activeRiders.entries()) {
      if (socket.id === client.id) {
        this.activeRiders.delete(riderId);
        this.logger.log(`Rider ${riderId} went offline`);
        break;
      }
    }

    // Clean up subscriptions
    for (const [tripId, subscribers] of this.tripSubscribers.entries()) {
      subscribers.delete(client.id);
      if (subscribers.size === 0) {
        this.tripSubscribers.delete(tripId);
      }
    }
  }

  @UseGuards(WsJwtGuard)
  @SubscribeMessage('rider:online')
  handleRiderOnline(
    @ConnectedSocket() client: Socket,
    @MessageBody() data: { riderId: string },
  ) {
    this.activeRiders.set(data.riderId, client);
    this.logger.log(`Rider ${data.riderId} is now online`);

    // Broadcast to admins
    this.server.to('admin-room').emit('rider:status', {
      riderId: data.riderId,
      status: 'online',
      timestamp: Date.now(),
    });

    return { success: true, message: 'Rider marked as online' };
  }

  @UseGuards(WsJwtGuard)
  @SubscribeMessage('rider:location')
  async handleLocationUpdate(
    @ConnectedSocket() client: Socket,
    @MessageBody() data: LocationUpdate,
  ) {
    const { riderId, latitude, longitude, accuracy, speed, heading, timestamp } = data;

    // Validate coordinates
    if (latitude < -90 || latitude > 90 || longitude < -180 || longitude > 180) {
      return { success: false, error: 'Invalid coordinates' };
    }

    // Store in Redis for real-time access (optional)
    // await this.redis.set(`rider:location:${riderId}`, JSON.stringify(data), 'EX', 60);

    // Find active trip for this rider
    const activeTrip = await this.prisma.trip.findFirst({
      where: {
        riderId,
        status: { in: ['ACCEPTED', 'PICKED_UP', 'IN_TRANSIT'] },
      },
    });

    if (activeTrip) {
      // Broadcast to trip subscribers (buyer, seller)
      const subscribers = this.tripSubscribers.get(activeTrip.id);
      if (subscribers) {
        subscribers.forEach((socketId) => {
          this.server.to(socketId).emit('trip:location', {
            tripId: activeTrip.id,
            riderId,
            latitude,
            longitude,
            accuracy,
            speed,
            heading,
            timestamp,
          });
        });
      }

      // Check if rider is near pickup/delivery location
      await this.checkProximity(activeTrip, latitude, longitude);
    }

    // Broadcast to admin room
    this.server.to('admin-room').emit('rider:location', data);

    return { success: true, timestamp: Date.now() };
  }

  @UseGuards(WsJwtGuard)
  @SubscribeMessage('trip:subscribe')
  handleTripSubscribe(
    @ConnectedSocket() client: Socket,
    @MessageBody() data: TrackingSubscription,
  ) {
    const { tripId, role } = data;

    if (!this.tripSubscribers.has(tripId)) {
      this.tripSubscribers.set(tripId, new Set());
    }

    this.tripSubscribers.get(tripId).add(client.id);

    this.logger.log(`${role} subscribed to trip ${tripId}`);

    return {
      success: true,
      message: `Subscribed to trip ${tripId}`,
      subscriberCount: this.tripSubscribers.get(tripId).size,
    };
  }

  @UseGuards(WsJwtGuard)
  @SubscribeMessage('trip:unsubscribe')
  handleTripUnsubscribe(
    @ConnectedSocket() client: Socket,
    @MessageBody() data: { tripId: string },
  ) {
    const subscribers = this.tripSubscribers.get(data.tripId);
    if (subscribers) {
      subscribers.delete(client.id);
      if (subscribers.size === 0) {
        this.tripSubscribers.delete(data.tripId);
      }
    }

    return { success: true, message: `Unsubscribed from trip ${data.tripId}` };
  }

  @UseGuards(WsJwtGuard)
  @SubscribeMessage('admin:subscribe')
  handleAdminSubscribe(@ConnectedSocket() client: Socket) {
    client.join('admin-room');
    this.logger.log(`Admin ${client.id} joined monitoring room`);

    // Send current active riders
    const activeRiderIds = Array.from(this.activeRiders.keys());
    
    return {
      success: true,
      activeRiders: activeRiderIds,
      message: 'Subscribed to admin monitoring',
    };
  }

  private async checkProximity(
    trip: any,
    latitude: number,
    longitude: number,
  ) {
    const PROXIMITY_THRESHOLD = 0.0009; // ~100 meters

    // Check pickup proximity
    if (trip.status === 'ACCEPTED') {
      const pickupDistance = this.calculateDistance(
        latitude,
        longitude,
        Number(trip.pickupLat),
        Number(trip.pickupLong),
      );

      if (pickupDistance <= PROXIMITY_THRESHOLD) {
        // Rider near pickup location
        this.server.to('admin-room').emit('trip:proximity:pickup', {
          tripId: trip.id,
          riderId: trip.riderId,
          distance: pickupDistance,
        });
      }
    }

    // Check delivery proximity
    if (trip.status === 'PICKED_UP' || trip.status === 'IN_TRANSIT') {
      const deliveryDistance = this.calculateDistance(
        latitude,
        longitude,
        Number(trip.deliveryLat),
        Number(trip.deliveryLong),
      );

      if (deliveryDistance <= PROXIMITY_THRESHOLD) {
        // Rider near delivery location
        this.server.to('admin-room').emit('trip:proximity:delivery', {
          tripId: trip.id,
          riderId: trip.riderId,
          distance: deliveryDistance,
        });
      }
    }
  }

  private calculateDistance(
    lat1: number,
    lon1: number,
    lat2: number,
    lon2: number,
  ): number {
    const R = 6371; // Earth's radius in km
    const dLat = this.deg2rad(lat2 - lat1);
    const dLon = this.deg2rad(lon2 - lon1);
    const a =
      Math.sin(dLat / 2) * Math.sin(dLat / 2) +
      Math.cos(this.deg2rad(lat1)) *
        Math.cos(this.deg2rad(lat2)) *
        Math.sin(dLon / 2) *
        Math.sin(dLon / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c;
  }

  private deg2rad(deg: number): number {
    return deg * (Math.PI / 180);
  }

  // Emit location to specific trip subscribers
  emitLocationToTrip(tripId: string, location: LocationUpdate) {
    const subscribers = this.tripSubscribers.get(tripId);
    if (subscribers) {
      subscribers.forEach((socketId) => {
        this.server.to(socketId).emit('trip:location', {
          tripId,
          ...location,
        });
      });
    }
  }

  // Get active riders count
  getActiveRidersCount(): number {
    return this.activeRiders.size;
  }

  // Get trip subscribers count
  getTripSubscribersCount(tripId: string): number {
    return this.tripSubscribers.get(tripId)?.size || 0;
  }
}