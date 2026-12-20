// apps/backend/src/admin/admin.gateway.ts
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
  import { WsJwtGuard } from '../auth/guards/ws-jwt.guard';
  
  interface AdminClient {
    socketId: string;
    userId: string;
    connectedAt: Date;
  }
  
  @WebSocketGateway({
    cors: { origin: '*' },
    namespace: '/admin',
  })
  export class AdminGateway
    implements OnGatewayConnection, OnGatewayDisconnect
  {
    @WebSocketServer()
    server: Server;
  
    private readonly logger = new Logger(AdminGateway.name);
    private adminClients: Map<string, AdminClient> = new Map();
  
    handleConnection(client: Socket) {
      this.logger.log(`Admin client connected: ${client.id}`);
    }
  
    handleDisconnect(client: Socket) {
      this.logger.log(`Admin client disconnected: ${client.id}`);
      
      // Remove from active admins
      this.adminClients.delete(client.id);
    }
  
    @UseGuards(WsJwtGuard)
    @SubscribeMessage('admin:subscribe')
    handleAdminSubscribe(
      @ConnectedSocket() client: Socket,
      @MessageBody() data: { userId: string },
    ) {
      // Join admin room for broadcasts
      client.join('admin-room');
      
      // Track admin client
      this.adminClients.set(client.id, {
        socketId: client.id,
        userId: data.userId,
        connectedAt: new Date(),
      });
  
      this.logger.log(`Admin ${data.userId} subscribed (${client.id})`);
  
      return {
        success: true,
        message: 'Subscribed to admin events',
        connectedAdmins: this.adminClients.size,
      };
    }
  
    @UseGuards(WsJwtGuard)
    @SubscribeMessage('admin:unsubscribe')
    handleAdminUnsubscribe(@ConnectedSocket() client: Socket) {
      client.leave('admin-room');
      this.adminClients.delete(client.id);
  
      return { success: true, message: 'Unsubscribed from admin events' };
    }
  
    // Emit new escrow event
    emitNewEscrow(escrowData: any) {
      this.server.to('admin-room').emit('escrow:created', {
        type: 'escrow:created',
        data: escrowData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted escrow:created event`);
    }
  
    // Emit escrow status change
    emitEscrowStatusChange(escrowData: any) {
      this.server.to('admin-room').emit('escrow:status_changed', {
        type: 'escrow:status_changed',
        data: escrowData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted escrow:status_changed event`);
    }
  
    // Emit new dispute event
    emitNewDispute(disputeData: any) {
      this.server.to('admin-room').emit('dispute:created', {
        type: 'dispute:created',
        data: disputeData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted dispute:created event`);
    }
  
    // Emit dispute resolved event
    emitDisputeResolved(disputeData: any) {
      this.server.to('admin-room').emit('dispute:resolved', {
        type: 'dispute:resolved',
        data: disputeData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted dispute:resolved event`);
    }
  
    // Emit new transaction event
    emitNewTransaction(transactionData: any) {
      this.server.to('admin-room').emit('transaction:created', {
        type: 'transaction:created',
        data: transactionData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted transaction:created event`);
    }
  
    // Emit transaction status change
    emitTransactionStatusChange(transactionData: any) {
      this.server.to('admin-room').emit('transaction:status_changed', {
        type: 'transaction:status_changed',
        data: transactionData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted transaction:status_changed event`);
    }
  
    // Emit new user registration
    emitNewUser(userData: any) {
      this.server.to('admin-room').emit('user:registered', {
        type: 'user:registered',
        data: userData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted user:registered event`);
    }
  
    // Emit withdrawal request
    emitWithdrawalRequest(withdrawalData: any) {
      this.server.to('admin-room').emit('withdrawal:requested', {
        type: 'withdrawal:requested',
        data: withdrawalData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted withdrawal:requested event`);
    }
  
    // Emit system alert
    emitSystemAlert(alertData: { level: 'info' | 'warning' | 'error' | 'critical'; message: string; details?: any }) {
      this.server.to('admin-room').emit('system:alert', {
        type: 'system:alert',
        data: alertData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted system:alert event: ${alertData.level}`);
    }
  
    // Emit error event
    emitSystemError(errorData: any) {
      this.server.to('admin-room').emit('system:error', {
        type: 'system:error',
        data: errorData,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Emitted system:error event`);
    }
  
    // Get connected admins count
    getConnectedAdminsCount(): number {
      return this.adminClients.size;
    }
  
    // Get all connected admins
    getConnectedAdmins(): AdminClient[] {
      return Array.from(this.adminClients.values());
    }
  
    // Broadcast to all admins
    broadcastToAdmins(event: string, data: any) {
      this.server.to('admin-room').emit(event, {
        type: event,
        data,
        timestamp: new Date().toISOString(),
      });
      this.logger.log(`Broadcasted ${event} to admins`);
    }
  }