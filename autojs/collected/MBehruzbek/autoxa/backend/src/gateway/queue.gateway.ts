import { WebSocketGateway, WebSocketServer, OnGatewayInit, OnGatewayConnection, OnGatewayDisconnect } from '@nestjs/websockets';
import { Server, Socket } from 'socket.io';

@WebSocketGateway({ cors: { origin: '*' } })
export class QueueGateway implements OnGatewayInit, OnGatewayConnection, OnGatewayDisconnect {
  @WebSocketServer() server: Server;

  afterInit(server: Server) {
    console.log('WebSocket Gateway initialized');
  }

  handleConnection(client: Socket) {
    const apiKey = client.handshake.query.apiKey || client.handshake.headers['x-api-key'];
    if (apiKey !== process.env.INTERNAL_API_KEY) {
      console.log(`Connection rejected for client: ${client.id}`);
      client.disconnect();
      return;
    }
    console.log(`Bot connected: ${client.id}`);
  }

  handleDisconnect(client: Socket) {
    console.log(`Client disconnected: ${client.id}`);
  }

  notifyQueueUpdate(serviceId: number) {
    this.server.emit('queue_updated', { serviceId });
  }

  notifyClient(telegramId: string, eventType: string, payload: any) {
    this.server.emit('client_notification', { telegramId, eventType, payload });
  }
}
