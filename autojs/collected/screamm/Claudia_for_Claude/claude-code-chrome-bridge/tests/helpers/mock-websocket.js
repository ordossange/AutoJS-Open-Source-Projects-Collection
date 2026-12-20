import { EventEmitter } from 'events';

/**
 * Mock WebSocket implementation for testing
 */
export class MockWebSocket extends EventEmitter {
  constructor(url) {
    super();
    this.url = url;
    this.readyState = MockWebSocket.CONNECTING;
    this.sentMessages = [];

    // Simulate async connection
    setTimeout(() => {
      this.readyState = MockWebSocket.OPEN;
      this.emit('open');
    }, 10);
  }

  send(data) {
    if (this.readyState !== MockWebSocket.OPEN) {
      throw new Error('WebSocket is not open');
    }
    this.sentMessages.push(data);
    this.emit('send', data);
  }

  close(code, reason) {
    this.readyState = MockWebSocket.CLOSING;
    setTimeout(() => {
      this.readyState = MockWebSocket.CLOSED;
      this.emit('close', { code, reason });
    }, 10);
  }

  // Simulate receiving a message
  simulateMessage(data) {
    this.emit('message', { data: typeof data === 'string' ? data : JSON.stringify(data) });
  }

  // Simulate an error
  simulateError(error) {
    this.emit('error', error);
  }

  // Get last sent message as JSON
  getLastMessage() {
    if (this.sentMessages.length === 0) return null;
    return JSON.parse(this.sentMessages[this.sentMessages.length - 1]);
  }

  // Get all sent messages as JSON
  getAllMessages() {
    return this.sentMessages.map(msg => JSON.parse(msg));
  }
}

// WebSocket ready states
MockWebSocket.CONNECTING = 0;
MockWebSocket.OPEN = 1;
MockWebSocket.CLOSING = 2;
MockWebSocket.CLOSED = 3;

/**
 * Mock WebSocket Server for testing
 */
export class MockWebSocketServer extends EventEmitter {
  constructor(options = {}) {
    super();
    this.options = options;
    this.clients = new Set();
    this.connectionHandlers = [];
  }

  on(event, handler) {
    if (event === 'connection') {
      this.connectionHandlers.push(handler);
    }
    return super.on(event, handler);
  }

  // Simulate a client connection
  simulateConnection() {
    const mockClient = new MockWebSocket('ws://test');
    this.clients.add(mockClient);

    mockClient.on('close', () => {
      this.clients.delete(mockClient);
    });

    // Trigger connection handlers
    this.connectionHandlers.forEach(handler => {
      handler(mockClient, {});
    });

    return mockClient;
  }

  // Broadcast to all clients
  broadcast(data) {
    this.clients.forEach(client => {
      if (client.readyState === MockWebSocket.OPEN) {
        client.simulateMessage(data);
      }
    });
  }

  // Close server
  close(callback) {
    this.clients.forEach(client => client.close());
    this.clients.clear();
    if (callback) callback();
  }
}

/**
 * Create a mock WebSocket connection pair
 */
export function createMockWebSocketPair() {
  const clientSocket = new MockWebSocket('ws://test');
  const serverSocket = new MockWebSocket('ws://test');

  // Connect them bidirectionally
  clientSocket.on('send', (data) => {
    serverSocket.simulateMessage(data);
  });

  serverSocket.on('send', (data) => {
    clientSocket.simulateMessage(data);
  });

  return { clientSocket, serverSocket };
}

/**
 * Wait for WebSocket to be in specific state
 */
export function waitForWebSocketState(ws, state, timeout = 5000) {
  return new Promise((resolve, reject) => {
    if (ws.readyState === state) {
      return resolve();
    }

    const checkState = () => {
      if (ws.readyState === state) {
        clearTimeout(timer);
        resolve();
      }
    };

    const timer = setTimeout(() => {
      reject(new Error(`WebSocket did not reach state ${state} within ${timeout}ms`));
    }, timeout);

    ws.on('open', checkState);
    ws.on('close', checkState);
  });
}
