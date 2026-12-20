/**
 * Connection Manager - Enhanced WebSocket connection handling with keepalive
 * Supports Chrome 116+ WebSocket keepalive and client state tracking
 */

const WebSocket = require('ws');

class ConnectionManager {
  constructor(eventBus, config = {}) {
    this.eventBus = eventBus;
    this.config = {
      keepaliveInterval: config.keepaliveInterval || 30000, // 30 seconds
      keepaliveTimeout: config.keepaliveTimeout || 10000,   // 10 seconds
      maxReconnectAttempts: config.maxReconnectAttempts || 3,
      ...config
    };

    // Client registry with state tracking
    this.clients = new Map(); // clientId -> ClientState
    this.connectionsByRole = {
      claude_code: null,
      extension: null,
      mcp_chrome: null,
      web_ui: []
    };

    // Keepalive tracking
    this.keepaliveTimers = new Map();
    this.keepaliveTimeouts = new Map();
  }

  /**
   * Register a new client connection
   * @param {WebSocket} ws - WebSocket connection
   * @param {Object} registrationData - Client registration info
   * @returns {Object} Client state object
   */
  registerClient(ws, registrationData) {
    const clientId = this.generateClientId();
    const clientState = {
      id: clientId,
      ws,
      role: registrationData.role,
      capabilities: registrationData.capabilities || {},
      metadata: registrationData.metadata || {},
      connectedAt: Date.now(),
      lastPingAt: Date.now(),
      lastPongAt: Date.now(),
      reconnectAttempts: 0,
      isAlive: true
    };

    this.clients.set(clientId, clientState);

    // Update role-based registry
    if (registrationData.role === 'web_ui') {
      this.connectionsByRole.web_ui.push(clientId);
    } else {
      this.connectionsByRole[registrationData.role] = clientId;
    }

    // Setup keepalive
    this.startKeepalive(clientId);

    // Emit registration event
    this.eventBus.emit('client_registered', {
      clientId,
      role: registrationData.role,
      capabilities: registrationData.capabilities
    });

    console.log(`✓ Client registered: ${clientId} (${registrationData.role})`);

    return clientState;
  }

  /**
   * Unregister a client connection
   * @param {string} clientId - Client ID
   */
  unregisterClient(clientId) {
    const client = this.clients.get(clientId);
    if (!client) return;

    // Stop keepalive
    this.stopKeepalive(clientId);

    // Remove from role-based registry
    if (client.role === 'web_ui') {
      const index = this.connectionsByRole.web_ui.indexOf(clientId);
      if (index > -1) {
        this.connectionsByRole.web_ui.splice(index, 1);
      }
    } else {
      if (this.connectionsByRole[client.role] === clientId) {
        this.connectionsByRole[client.role] = null;
      }
    }

    // Remove from clients
    this.clients.delete(clientId);

    // Emit disconnection event
    this.eventBus.emit('client_disconnected', {
      clientId,
      role: client.role
    });

    console.log(`✗ Client disconnected: ${clientId} (${client.role})`);
  }

  /**
   * Start keepalive for a client
   * @param {string} clientId - Client ID
   */
  startKeepalive(clientId) {
    const client = this.clients.get(clientId);
    if (!client) return;

    // Clear existing timers
    this.stopKeepalive(clientId);

    // Setup ping interval
    const timer = setInterval(() => {
      if (client.ws.readyState === WebSocket.OPEN) {
        client.lastPingAt = Date.now();
        client.ws.send(JSON.stringify({
          type: 'ping',
          timestamp: client.lastPingAt
        }));

        // Setup pong timeout
        const timeout = setTimeout(() => {
          console.warn(`⚠ Keepalive timeout for client ${clientId}`);
          client.isAlive = false;
          this.eventBus.emit('keepalive_timeout', { clientId });

          // Terminate unresponsive connection
          client.ws.terminate();
        }, this.config.keepaliveTimeout);

        this.keepaliveTimeouts.set(clientId, timeout);
      }
    }, this.config.keepaliveInterval);

    this.keepaliveTimers.set(clientId, timer);
  }

  /**
   * Stop keepalive for a client
   * @param {string} clientId - Client ID
   */
  stopKeepalive(clientId) {
    const timer = this.keepaliveTimers.get(clientId);
    if (timer) {
      clearInterval(timer);
      this.keepaliveTimers.delete(clientId);
    }

    const timeout = this.keepaliveTimeouts.get(clientId);
    if (timeout) {
      clearTimeout(timeout);
      this.keepaliveTimeouts.delete(clientId);
    }
  }

  /**
   * Handle pong response
   * @param {string} clientId - Client ID
   */
  handlePong(clientId) {
    const client = this.clients.get(clientId);
    if (!client) return;

    client.lastPongAt = Date.now();
    client.isAlive = true;

    // Clear pong timeout
    const timeout = this.keepaliveTimeouts.get(clientId);
    if (timeout) {
      clearTimeout(timeout);
      this.keepaliveTimeouts.delete(clientId);
    }

    // Emit keepalive event
    this.eventBus.emit('keepalive_success', {
      clientId,
      latency: client.lastPongAt - client.lastPingAt
    });
  }

  /**
   * Send message to a specific client
   * @param {string} clientId - Client ID
   * @param {Object} message - Message to send
   * @returns {boolean} Success status
   */
  sendToClient(clientId, message) {
    const client = this.clients.get(clientId);
    if (!client || client.ws.readyState !== WebSocket.OPEN) {
      return false;
    }

    try {
      client.ws.send(JSON.stringify(message));
      return true;
    } catch (error) {
      console.error(`Error sending to client ${clientId}:`, error);
      return false;
    }
  }

  /**
   * Send message to clients by role
   * @param {string} role - Client role
   * @param {Object} message - Message to send
   * @returns {number} Number of clients reached
   */
  sendToRole(role, message) {
    let count = 0;

    if (role === 'web_ui') {
      this.connectionsByRole.web_ui.forEach(clientId => {
        if (this.sendToClient(clientId, message)) {
          count++;
        }
      });
    } else {
      const clientId = this.connectionsByRole[role];
      if (clientId && this.sendToClient(clientId, message)) {
        count++;
      }
    }

    return count;
  }

  /**
   * Broadcast message to all clients
   * @param {Object} message - Message to send
   * @param {string} excludeClientId - Optional client ID to exclude
   * @returns {number} Number of clients reached
   */
  broadcast(message, excludeClientId = null) {
    let count = 0;

    this.clients.forEach((client, clientId) => {
      if (clientId !== excludeClientId && this.sendToClient(clientId, message)) {
        count++;
      }
    });

    return count;
  }

  /**
   * Get client by ID
   * @param {string} clientId - Client ID
   * @returns {Object|null} Client state
   */
  getClient(clientId) {
    return this.clients.get(clientId);
  }

  /**
   * Get clients by role
   * @param {string} role - Client role
   * @returns {Array} Array of client states
   */
  getClientsByRole(role) {
    if (role === 'web_ui') {
      return this.connectionsByRole.web_ui
        .map(id => this.clients.get(id))
        .filter(c => c);
    } else {
      const clientId = this.connectionsByRole[role];
      const client = clientId ? this.clients.get(clientId) : null;
      return client ? [client] : [];
    }
  }

  /**
   * Check if a role is connected
   * @param {string} role - Client role
   * @returns {boolean} Connection status
   */
  isRoleConnected(role) {
    if (role === 'web_ui') {
      return this.connectionsByRole.web_ui.length > 0;
    } else {
      return this.connectionsByRole[role] !== null;
    }
  }

  /**
   * Get connection statistics
   * @returns {Object} Connection stats
   */
  getStats() {
    return {
      totalClients: this.clients.size,
      byRole: {
        claude_code: this.isRoleConnected('claude_code'),
        extension: this.isRoleConnected('extension'),
        mcp_chrome: this.isRoleConnected('mcp_chrome'),
        web_ui: this.connectionsByRole.web_ui.length
      },
      aliveClients: Array.from(this.clients.values()).filter(c => c.isAlive).length
    };
  }

  /**
   * Generate unique client ID
   * @returns {string} Client ID
   */
  generateClientId() {
    return `client_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
  }

  /**
   * Cleanup all connections
   */
  cleanup() {
    this.clients.forEach((client, clientId) => {
      this.stopKeepalive(clientId);
      if (client.ws.readyState === WebSocket.OPEN) {
        client.ws.close();
      }
    });

    this.clients.clear();
    this.connectionsByRole = {
      claude_code: null,
      extension: null,
      mcp_chrome: null,
      web_ui: []
    };
  }
}

module.exports = ConnectionManager;
