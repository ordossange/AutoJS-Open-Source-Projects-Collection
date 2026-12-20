/**
 * Enhanced Bridge Server
 *
 * Features:
 * - WebSocket protocol with Chrome 116+ keepalive
 * - Client registry with state tracking
 * - Fallback coordinator for extension vs mcp-chrome routing
 * - Event bus for decoupled communication
 * - Test queue with priority management
 * - State machine for test execution flow
 */

const express = require('express');
const http = require('http');
const WebSocket = require('ws');
const cors = require('cors');
const path = require('path');
const fs = require('fs');

// Import enhanced modules
const EventBus = require('./event-bus');
const ConnectionManager = require('./connection-manager');
const TestOrchestrator = require('./test-orchestrator');
const FallbackCoordinator = require('./fallback-coordinator');

// Load configuration
const configPath = path.join(__dirname, 'server-config.json');
const config = fs.existsSync(configPath)
  ? JSON.parse(fs.readFileSync(configPath, 'utf-8'))
  : {};

// Create Express app and HTTP server
const app = express();
const server = http.createServer(app);
const wss = new WebSocket.Server({ server });

// Middleware
app.use(cors());
app.use(express.json());
app.use(express.static(path.join(__dirname, '../web-ui')));

// Initialize enhanced components
const eventBus = new EventBus();
const connectionManager = new ConnectionManager(eventBus, config.connection);
const testOrchestrator = new TestOrchestrator(eventBus, connectionManager, config.orchestrator);
const fallbackCoordinator = new FallbackCoordinator(eventBus, connectionManager, config.fallback);

// WebSocket connection handler
wss.on('connection', (ws, req) => {
  console.log('New WebSocket connection');

  let clientId = null;

  ws.on('message', (message) => {
    try {
      const data = JSON.parse(message);
      clientId = handleWebSocketMessage(ws, data, clientId);
    } catch (error) {
      console.error('Error parsing message:', error);
      ws.send(JSON.stringify({
        type: 'error',
        message: error.message
      }));
    }
  });

  ws.on('close', () => {
    if (clientId) {
      connectionManager.unregisterClient(clientId);
    }
  });

  ws.on('error', (error) => {
    console.error('WebSocket error:', error);
  });
});

/**
 * Handle WebSocket messages
 * @param {WebSocket} ws - WebSocket connection
 * @param {Object} data - Message data
 * @param {string} currentClientId - Current client ID (if registered)
 * @returns {string} Client ID
 */
function handleWebSocketMessage(ws, data, currentClientId) {
  console.log('Received message:', data.type);

  switch (data.type) {
    // Registration messages
    case 'register_claude_code':
      return handleRegistration(ws, {
        role: 'claude_code',
        capabilities: data.capabilities || {},
        metadata: data.metadata || {}
      });

    case 'register_extension':
      return handleRegistration(ws, {
        role: 'extension',
        capabilities: data.capabilities || {
          automation: true,
          screenshots: true,
          console_logs: true
        },
        metadata: data.metadata || {}
      });

    case 'register_mcp_chrome':
      return handleRegistration(ws, {
        role: 'mcp_chrome',
        capabilities: data.capabilities || {
          automation: true,
          playwright: true
        },
        metadata: data.metadata || {}
      });

    case 'register_web_ui':
      return handleRegistration(ws, {
        role: 'web_ui',
        capabilities: {},
        metadata: data.metadata || {}
      });

    // Keepalive messages
    case 'ping':
      ws.send(JSON.stringify({
        type: 'pong',
        timestamp: Date.now()
      }));
      return currentClientId;

    case 'pong':
      if (currentClientId) {
        connectionManager.handlePong(currentClientId);
      }
      return currentClientId;

    // Test management messages
    case 'start_test':
      handleStartTest(currentClientId, data);
      return currentClientId;

    case 'test_acknowledged':
      handleTestAcknowledged(currentClientId, data);
      return currentClientId;

    case 'test_started':
      handleTestStarted(currentClientId, data);
      return currentClientId;

    case 'test_progress':
      handleTestProgress(currentClientId, data);
      return currentClientId;

    case 'test_results':
      handleTestResults(currentClientId, data);
      return currentClientId;

    case 'test_failed':
      handleTestFailed(currentClientId, data);
      return currentClientId;

    case 'get_test':
      handleGetTest(ws, currentClientId, data);
      return currentClientId;

    default:
      ws.send(JSON.stringify({
        type: 'error',
        message: `Unknown message type: ${data.type}`
      }));
      return currentClientId;
  }
}

/**
 * Handle client registration
 * @param {WebSocket} ws - WebSocket connection
 * @param {Object} registrationData - Registration data
 * @returns {string} Client ID
 */
function handleRegistration(ws, registrationData) {
  const clientState = connectionManager.registerClient(ws, registrationData);

  // Send registration confirmation
  ws.send(JSON.stringify({
    type: 'registered',
    clientId: clientState.id,
    role: registrationData.role,
    message: `Successfully registered as ${registrationData.role}`,
    serverTime: Date.now()
  }));

  // For web UI, also send active tests
  if (registrationData.role === 'web_ui') {
    ws.send(JSON.stringify({
      type: 'active_tests',
      tests: testOrchestrator.getAllTests()
    }));
  }

  return clientState.id;
}

/**
 * Handle start test request
 * @param {string} clientId - Client ID
 * @param {Object} data - Test data
 */
function handleStartTest(clientId, data) {
  if (!clientId) {
    console.error('Start test request from unregistered client');
    return;
  }

  const test = testOrchestrator.createTest({
    url: data.url,
    actions: data.actions || [],
    description: data.description || 'No description provided',
    priority: data.priority || 'normal',
    metadata: data.metadata || {}
  }, clientId);

  // Send confirmation to requesting client
  connectionManager.sendToClient(clientId, {
    type: 'test_created',
    testId: test.testId,
    message: 'Test created and queued for execution',
    webUIUrl: `http://localhost:${config.server?.port || 3000}?test=${test.testId}`
  });

  // Broadcast to web UI
  connectionManager.sendToRole('web_ui', {
    type: 'new_test',
    test
  });
}

/**
 * Handle test acknowledged by executor
 * @param {string} clientId - Client ID
 * @param {Object} data - Message data
 */
function handleTestAcknowledged(clientId, data) {
  testOrchestrator.acknowledgeTest(data.testId, clientId);

  eventBus.emit('test_acknowledged', {
    testId: data.testId,
    executorClientId: clientId
  });
}

/**
 * Handle test started by executor
 * @param {string} clientId - Client ID
 * @param {Object} data - Message data
 */
function handleTestStarted(clientId, data) {
  testOrchestrator.startTest(data.testId);

  eventBus.emit('test_started', {
    testId: data.testId,
    executorClientId: clientId
  });
}

/**
 * Handle test progress update
 * @param {string} clientId - Client ID
 * @param {Object} data - Message data
 */
function handleTestProgress(clientId, data) {
  testOrchestrator.updateProgress(
    data.testId,
    data.progress,
    {
      currentAction: data.currentAction,
      message: data.message
    }
  );
}

/**
 * Handle test results
 * @param {string} clientId - Client ID
 * @param {Object} data - Message data
 */
function handleTestResults(clientId, data) {
  const { testId, results } = data;

  if (!testOrchestrator.getTest(testId)) {
    console.error(`Test ${testId} not found`);
    return;
  }

  testOrchestrator.completeTest(testId, results);

  // Clear fallback attempts
  fallbackCoordinator.clearAttempts(testId);
}

/**
 * Handle test failure
 * @param {string} clientId - Client ID
 * @param {Object} data - Message data
 */
function handleTestFailed(clientId, data) {
  const { testId, error } = data;

  const test = testOrchestrator.getTest(testId);
  if (!test) {
    console.error(`Test ${testId} not found`);
    return;
  }

  // Get executor role
  const client = connectionManager.getClient(clientId);
  const executorRole = client?.role || 'unknown';

  // Notify fallback coordinator
  eventBus.emit('test_execution_failed', {
    testId,
    executor: executorRole,
    error
  });
}

/**
 * Handle get test request
 * @param {WebSocket} ws - WebSocket connection
 * @param {string} clientId - Client ID
 * @param {Object} data - Message data
 */
function handleGetTest(ws, clientId, data) {
  const { testId } = data;
  const test = testOrchestrator.getTest(testId);
  const results = testOrchestrator.getResults(testId);

  if (test) {
    ws.send(JSON.stringify({
      type: 'test_data',
      test,
      results
    }));
  } else {
    ws.send(JSON.stringify({
      type: 'error',
      message: `Test ${testId} not found`
    }));
  }
}

// REST API Endpoints

/**
 * Health check endpoint
 */
app.get('/api/health', (req, res) => {
  res.json({
    status: 'ok',
    uptime: process.uptime(),
    connections: connectionManager.getStats(),
    tests: testOrchestrator.getStats(),
    fallback: fallbackCoordinator.getStats(),
    timestamp: Date.now()
  });
});

/**
 * Get all tests
 */
app.get('/api/tests', (req, res) => {
  const filters = {};
  if (req.query.state) filters.state = req.query.state;
  if (req.query.priority) filters.priority = req.query.priority;

  res.json({
    tests: testOrchestrator.getAllTests(filters)
  });
});

/**
 * Get specific test
 */
app.get('/api/tests/:testId', (req, res) => {
  const test = testOrchestrator.getTest(req.params.testId);
  const results = testOrchestrator.getResults(req.params.testId);

  if (test) {
    res.json({ test, results });
  } else {
    res.status(404).json({ error: 'Test not found' });
  }
});

/**
 * Submit test results (fallback REST endpoint)
 */
app.post('/api/results', (req, res) => {
  const { testId, results } = req.body;

  if (!testId || !results) {
    return res.status(400).json({ error: 'Missing testId or results' });
  }

  const test = testOrchestrator.getTest(testId);
  if (!test) {
    return res.status(404).json({ error: 'Test not found' });
  }

  testOrchestrator.completeTest(testId, results);
  res.json({ success: true, message: 'Results received' });
});

/**
 * Get event history
 */
app.get('/api/events', (req, res) => {
  const event = req.query.event || null;
  const limit = parseInt(req.query.limit) || 100;

  res.json({
    events: eventBus.getHistory(event, limit)
  });
});

/**
 * Get fallback history
 */
app.get('/api/fallback-history', (req, res) => {
  const testId = req.query.testId || null;
  const limit = parseInt(req.query.limit) || 100;

  res.json({
    history: fallbackCoordinator.getHistory(testId, limit)
  });
});

/**
 * Serve Web UI
 */
app.get('/', (req, res) => {
  res.sendFile(path.join(__dirname, '../web-ui/index.html'));
});

// Setup event listeners for logging and monitoring

eventBus.on('test_created', ({ testId, test }) => {
  console.log(`[EVENT] Test created: ${testId} (${test.priority})`);
});

eventBus.on('test_routed', ({ testId, executor, attempts }) => {
  console.log(`[EVENT] Test routed: ${testId} → ${executor} (attempt ${attempts.total})`);
});

eventBus.on('fallback_triggered', ({ testId, toExecutor, attempts }) => {
  console.warn(`[EVENT] Fallback triggered: ${testId} → ${toExecutor} (attempt ${attempts?.total || 'N/A'})`);
});

eventBus.on('test_state_changed', ({ testId, oldState, newState }) => {
  console.log(`[EVENT] Test state: ${testId} ${oldState} → ${newState}`);
});

eventBus.on('keepalive_timeout', ({ clientId }) => {
  console.warn(`[EVENT] Keepalive timeout: ${clientId}`);
});

// Setup cleanup interval
if (config.cleanup?.enabled) {
  setInterval(() => {
    const maxAge = config.cleanup.maxTestAge || 3600000;
    testOrchestrator.cleanup(maxAge);
    fallbackCoordinator.cleanup(maxAge);
  }, config.cleanup.interval || 3600000);
}

// Start server
const PORT = config.server?.port || process.env.PORT || 3000;

server.listen(PORT, () => {
  console.log(`
╔════════════════════════════════════════════════════════╗
║   Enhanced Claude Code Chrome Bridge Server           ║
╠════════════════════════════════════════════════════════╣
║   HTTP Server:      http://localhost:${PORT}              ║
║   WebSocket:        ws://localhost:${PORT}                ║
║                                                        ║
║   Features:                                            ║
║   ✓ Chrome 116+ keepalive monitoring                  ║
║   ✓ Client registry with state tracking               ║
║   ✓ Extension/MCP-Chrome fallback coordination        ║
║   ✓ Event-driven architecture                         ║
║   ✓ Test priority queue management                    ║
║   ✓ State machine execution flow                      ║
║                                                        ║
║   Status:           Running ✓                          ║
╚════════════════════════════════════════════════════════╝
  `);

  console.log('\nConfiguration:');
  console.log(`  - Keepalive interval: ${config.connection?.keepaliveInterval || 30000}ms`);
  console.log(`  - Max concurrent tests: ${config.orchestrator?.maxConcurrentTests || 5}`);
  console.log(`  - Preferred executor: ${config.fallback?.preferredExecutor || 'extension'}`);
  console.log(`  - Cleanup enabled: ${config.cleanup?.enabled !== false}`);
  console.log('');
});

// Graceful shutdown
process.on('SIGINT', () => {
  console.log('\nShutting down gracefully...');

  connectionManager.cleanup();
  eventBus.clear();

  server.close(() => {
    console.log('Server closed');
    process.exit(0);
  });
});

// Error handling
process.on('uncaughtException', (error) => {
  console.error('Uncaught exception:', error);
});

process.on('unhandledRejection', (reason, promise) => {
  console.error('Unhandled rejection at:', promise, 'reason:', reason);
});

module.exports = {
  app,
  server,
  eventBus,
  connectionManager,
  testOrchestrator,
  fallbackCoordinator
};
