const express = require('express');
const http = require('http');
const WebSocket = require('ws');
const cors = require('cors');
const path = require('path');
const { v4: uuidv4 } = require('uuid');

const app = express();
const server = http.createServer(app);
const wss = new WebSocket.Server({ server });

// Middleware
app.use(cors());
app.use(express.json());
app.use(express.static(path.join(__dirname, '../web-ui')));

// State management
const connections = {
  claudeCode: null,
  webUI: [],
  extension: null
};

const tests = new Map(); // testId -> test object
const results = new Map(); // testId -> results

// WebSocket connection handler
wss.on('connection', (ws, req) => {
  console.log('New WebSocket connection');

  ws.on('message', (message) => {
    try {
      const data = JSON.parse(message);
      handleWebSocketMessage(ws, data);
    } catch (error) {
      console.error('Error parsing message:', error);
      ws.send(JSON.stringify({ type: 'error', message: error.message }));
    }
  });

  ws.on('close', () => {
    // Remove disconnected client
    if (connections.claudeCode === ws) {
      connections.claudeCode = null;
      console.log('Claude Code disconnected');
    }
    const uiIndex = connections.webUI.indexOf(ws);
    if (uiIndex > -1) {
      connections.webUI.splice(uiIndex, 1);
      console.log('Web UI disconnected');
    }
    if (connections.extension === ws) {
      connections.extension = null;
      console.log('Extension disconnected');
    }
  });

  ws.on('error', (error) => {
    console.error('WebSocket error:', error);
  });
});

function handleWebSocketMessage(ws, data) {
  console.log('Received message:', data.type);

  switch (data.type) {
    case 'register_claude_code':
      connections.claudeCode = ws;
      ws.send(JSON.stringify({
        type: 'registered',
        role: 'claude_code',
        message: 'Successfully registered as Claude Code client'
      }));
      console.log('Claude Code registered');
      break;

    case 'register_web_ui':
      if (!connections.webUI.includes(ws)) {
        connections.webUI.push(ws);
      }
      ws.send(JSON.stringify({
        type: 'registered',
        role: 'web_ui',
        activeTests: Array.from(tests.values())
      }));
      console.log('Web UI registered');
      break;

    case 'register_extension':
      connections.extension = ws;
      ws.send(JSON.stringify({
        type: 'registered',
        role: 'extension',
        message: 'Successfully registered as Chrome Extension'
      }));
      console.log('Chrome Extension registered');
      break;

    case 'start_test':
      handleStartTest(ws, data);
      break;

    case 'test_results':
      handleTestResults(ws, data);
      break;

    case 'get_test':
      handleGetTest(ws, data);
      break;

    case 'ping':
      ws.send(JSON.stringify({ type: 'pong' }));
      break;

    default:
      ws.send(JSON.stringify({
        type: 'error',
        message: `Unknown message type: ${data.type}`
      }));
  }
}

function handleStartTest(ws, data) {
  const testId = uuidv4();
  const test = {
    testId,
    url: data.url,
    actions: data.actions || [],
    timestamp: new Date().toISOString(),
    status: 'pending',
    description: data.description || 'No description provided'
  };

  tests.set(testId, test);

  // Notify Claude Code that test is created
  if (ws === connections.claudeCode) {
    ws.send(JSON.stringify({
      type: 'test_created',
      testId,
      message: `Test created. Open http://localhost:3000 to view and execute.`
    }));
  }

  // Broadcast to all Web UI clients
  broadcastToWebUI({
    type: 'new_test',
    test
  });

  // Automatically send test to Extension for execution
  if (connections.extension && connections.extension.readyState === WebSocket.OPEN) {
    connections.extension.send(JSON.stringify({
      type: 'run_test',
      test
    }));
    console.log(`Test sent to Extension for execution: ${testId}`);
  } else {
    console.log(`⚠️  Extension not connected - test created but not executed: ${testId}`);
  }

  console.log(`Test created: ${testId}`);
}

function handleTestResults(ws, data) {
  const { testId, results: testResults } = data;

  if (!tests.has(testId)) {
    if (ws) {
      ws.send(JSON.stringify({
        type: 'error',
        message: `Test ${testId} not found`
      }));
    }
    return;
  }

  // Store results
  results.set(testId, testResults);

  // Update test status
  const test = tests.get(testId);
  test.status = 'completed';
  test.completedAt = new Date().toISOString();

  // Send results back to Claude Code
  if (connections.claudeCode) {
    connections.claudeCode.send(JSON.stringify({
      type: 'test_completed',
      testId,
      results: testResults
    }));
  }

  // Notify Web UI
  broadcastToWebUI({
    type: 'test_completed',
    testId,
    results: testResults
  });

  console.log(`Test completed: ${testId}`);
}

function handleGetTest(ws, data) {
  const { testId } = data;
  const test = tests.get(testId);

  if (test) {
    ws.send(JSON.stringify({
      type: 'test_data',
      test
    }));
  } else {
    ws.send(JSON.stringify({
      type: 'error',
      message: `Test ${testId} not found`
    }));
  }
}

function broadcastToWebUI(message) {
  connections.webUI.forEach(client => {
    if (client.readyState === WebSocket.OPEN) {
      client.send(JSON.stringify(message));
    }
  });
}

// REST API Endpoints
app.get('/api/health', (req, res) => {
  res.json({
    status: 'ok',
    connections: {
      claudeCode: !!connections.claudeCode,
      webUI: connections.webUI.length,
      extension: !!connections.extension
    },
    activeTests: tests.size,
    completedTests: results.size
  });
});

app.get('/api/tests', (req, res) => {
  res.json({
    tests: Array.from(tests.values())
  });
});

app.get('/api/tests/:testId', (req, res) => {
  const test = tests.get(req.params.testId);
  if (test) {
    res.json({ test, results: results.get(req.params.testId) });
  } else {
    res.status(404).json({ error: 'Test not found' });
  }
});

app.post('/api/results', (req, res) => {
  const { testId, results: testResults } = req.body;

  if (!testId || !testResults) {
    return res.status(400).json({ error: 'Missing testId or results' });
  }

  handleTestResults(null, { testId, results: testResults });
  res.json({ success: true, message: 'Results received' });
});

// Serve Web UI
app.get('/', (req, res) => {
  res.sendFile(path.join(__dirname, '../web-ui/index.html'));
});

// Start server
const PORT = process.env.PORT || 3000;
const WS_PORT = process.env.WS_PORT || 8080;

server.listen(PORT, () => {
  console.log(`
╔════════════════════════════════════════════════════════╗
║   Claude Code Chrome Bridge Server                     ║
╠════════════════════════════════════════════════════════╣
║   HTTP Server:      http://localhost:${PORT}              ║
║   WebSocket:        ws://localhost:${WS_PORT}             ║
║                                                        ║
║   Status:           Running ✓                          ║
╚════════════════════════════════════════════════════════╝
  `);
});

// Graceful shutdown
process.on('SIGINT', () => {
  console.log('\nShutting down gracefully...');
  server.close(() => {
    console.log('Server closed');
    process.exit(0);
  });
});
