import express from 'express';
import http from 'http';
import WebSocket from 'ws';

/**
 * Test HTTP/WebSocket server for integration tests
 */
export class TestServer {
  constructor(port = 0) {
    this.port = port;
    this.app = express();
    this.server = null;
    this.wss = null;
    this.clients = new Set();
    this.messages = [];
    this.messageHandlers = new Map();
  }

  async start() {
    this.app.use(express.json());

    // Basic health endpoint
    this.app.get('/health', (req, res) => {
      res.json({ status: 'ok' });
    });

    // Create HTTP server
    this.server = http.createServer(this.app);

    // Create WebSocket server
    this.wss = new WebSocket.Server({ server: this.server });

    this.wss.on('connection', (ws) => {
      this.clients.add(ws);

      ws.on('message', (data) => {
        const message = JSON.parse(data.toString());
        this.messages.push(message);

        // Trigger registered handlers
        const handlers = this.messageHandlers.get(message.type) || [];
        handlers.forEach(handler => handler(message, ws));
      });

      ws.on('close', () => {
        this.clients.delete(ws);
      });
    });

    return new Promise((resolve, reject) => {
      this.server.listen(this.port, (err) => {
        if (err) {
          reject(err);
        } else {
          this.port = this.server.address().port;
          resolve(this.port);
        }
      });
    });
  }

  async stop() {
    // Close all WebSocket connections
    for (const client of this.clients) {
      client.close();
    }
    this.clients.clear();

    // Close WebSocket server
    if (this.wss) {
      await new Promise((resolve) => {
        this.wss.close(resolve);
      });
    }

    // Close HTTP server
    if (this.server) {
      await new Promise((resolve) => {
        this.server.close(resolve);
      });
    }
  }

  // Register message handler
  on(messageType, handler) {
    if (!this.messageHandlers.has(messageType)) {
      this.messageHandlers.set(messageType, []);
    }
    this.messageHandlers.get(messageType).push(handler);
  }

  // Send message to all clients
  broadcast(message) {
    const data = JSON.stringify(message);
    this.clients.forEach(client => {
      if (client.readyState === WebSocket.OPEN) {
        client.send(data);
      }
    });
  }

  // Send message to specific client
  sendTo(client, message) {
    if (client.readyState === WebSocket.OPEN) {
      client.send(JSON.stringify(message));
    }
  }

  // Get all received messages
  getMessages(type = null) {
    if (type) {
      return this.messages.filter(msg => msg.type === type);
    }
    return this.messages;
  }

  // Clear message history
  clearMessages() {
    this.messages = [];
  }

  // Wait for specific message
  async waitForMessage(type, timeout = 5000) {
    return new Promise((resolve, reject) => {
      const existing = this.messages.find(msg => msg.type === type);
      if (existing) {
        return resolve(existing);
      }

      const timer = setTimeout(() => {
        reject(new Error(`Timeout waiting for message type: ${type}`));
      }, timeout);

      const handler = (message) => {
        if (message.type === type) {
          clearTimeout(timer);
          this.messageHandlers.get(type).splice(
            this.messageHandlers.get(type).indexOf(handler),
            1
          );
          resolve(message);
        }
      };

      this.on(type, handler);
    });
  }

  // Get server URL
  getUrl() {
    return `http://localhost:${this.port}`;
  }

  // Get WebSocket URL
  getWsUrl() {
    return `ws://localhost:${this.port}`;
  }
}

/**
 * Create a test server instance
 */
export async function createTestServer(port = 0) {
  const server = new TestServer(port);
  await server.start();
  return server;
}
