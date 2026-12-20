// Background service worker with auto-execution and keepalive
import { CONFIG, log, logError, logWarn } from './config.js';

// Service worker state
let state = {
  ws: null,
  connected: false,
  reconnectAttempts: 0,
  reconnectTimeout: null,
  keepaliveAlarm: 'keepalive',
  currentTestTab: null,
  pendingTests: new Map(),
  extensionId: null
};

// ============================================================================
// Extension Lifecycle
// ============================================================================

// Initialize extension on startup
chrome.runtime.onStartup.addListener(() => {
  log('Extension started');
  initializeExtension();
});

// Initialize on extension install/update
chrome.runtime.onInstalled.addListener((details) => {
  log('Extension installed/updated:', details.reason);
  initializeExtension();
});

// Initialize extension
async function initializeExtension() {
  log('Initializing extension...');

  // Generate unique extension ID
  state.extensionId = await getExtensionId();

  // Setup keepalive alarm
  setupKeepaliveAlarm();

  // Connect to server
  connectToServer();

  // Setup health check
  setupHealthCheck();

  log('Extension initialized with ID:', state.extensionId);
}

// ============================================================================
// WebSocket Connection with Keepalive
// ============================================================================

function connectToServer() {
  // Clear any existing reconnect timeout
  if (state.reconnectTimeout) {
    clearTimeout(state.reconnectTimeout);
    state.reconnectTimeout = null;
  }

  try {
    log('Connecting to server:', CONFIG.serverUrl);

    state.ws = new WebSocket(CONFIG.serverUrl);

    state.ws.onopen = handleWebSocketOpen;
    state.ws.onmessage = handleWebSocketMessage;
    state.ws.onerror = handleWebSocketError;
    state.ws.onclose = handleWebSocketClose;

  } catch (error) {
    logError('Failed to create WebSocket:', error);
    scheduleReconnect();
  }
}

function handleWebSocketOpen() {
  log('Connected to server');
  state.connected = true;
  state.reconnectAttempts = 0;

  // Register extension with server
  sendToServer({
    type: 'register_extension',
    extensionId: state.extensionId,
    version: chrome.runtime.getManifest().version,
    capabilities: {
      autoExecution: true,
      keepalive: true,
      screenshotCapture: false // Can be added later
    }
  });

  // Update badge
  updateBadge('connected');
}

function handleWebSocketMessage(event) {
  try {
    const data = JSON.parse(event.data);
    log('Received message:', data.type);

    switch (data.type) {
      case 'registered':
        log('Successfully registered as extension');
        break;

      case 'execute_test':
        handleExecuteTestMessage(data);
        break;

      case 'cancel_test':
        handleCancelTestMessage(data);
        break;

      case 'ping':
        // Respond to server ping
        sendToServer({ type: 'pong' });
        break;

      default:
        logWarn('Unknown message type:', data.type);
    }
  } catch (error) {
    logError('Failed to parse message:', error);
  }
}

function handleWebSocketError(error) {
  logError('WebSocket error:', error);
  state.connected = false;
}

function handleWebSocketClose(event) {
  log('Disconnected from server. Code:', event.code, 'Reason:', event.reason);
  state.connected = false;
  state.ws = null;

  // Update badge
  updateBadge('disconnected');

  // Schedule reconnection
  scheduleReconnect();
}

// Send message to server
function sendToServer(data) {
  if (state.ws && state.ws.readyState === WebSocket.OPEN) {
    state.ws.send(JSON.stringify(data));
    return true;
  } else {
    logWarn('Cannot send message, WebSocket not open');
    return false;
  }
}

// ============================================================================
// Keepalive System (Chrome 116+ compatible)
// ============================================================================

function setupKeepaliveAlarm() {
  // Remove existing alarm
  chrome.alarms.clear(state.keepaliveAlarm, () => {
    // Create keepalive alarm with 25 second interval
    chrome.alarms.create(state.keepaliveAlarm, {
      periodInMinutes: CONFIG.keepaliveInterval / 60000
    });
    log('Keepalive alarm created (interval:', CONFIG.keepaliveInterval, 'ms)');
  });
}

// Handle keepalive alarm
chrome.alarms.onAlarm.addListener((alarm) => {
  if (alarm.name === state.keepaliveAlarm) {
    log('Keepalive ping');

    // Send ping to server if connected
    if (state.connected) {
      sendToServer({ type: 'ping' });
    } else {
      // Try to reconnect if not connected
      log('Not connected, attempting reconnection...');
      connectToServer();
    }

    // This keeps the service worker alive
    chrome.runtime.getPlatformInfo(() => {
      log('Service worker keepalive tick');
    });
  }
});

// ============================================================================
// Reconnection with Exponential Backoff
// ============================================================================

function scheduleReconnect() {
  if (state.reconnectAttempts >= CONFIG.reconnect.maxAttempts) {
    logError('Max reconnection attempts reached. Giving up.');
    updateBadge('error');
    return;
  }

  // Calculate delay with exponential backoff
  const delay = Math.min(
    CONFIG.reconnect.initialDelay * Math.pow(CONFIG.reconnect.multiplier, state.reconnectAttempts),
    CONFIG.reconnect.maxDelay
  );

  state.reconnectAttempts++;
  log(`Reconnecting in ${delay}ms (attempt ${state.reconnectAttempts}/${CONFIG.reconnect.maxAttempts})`);

  state.reconnectTimeout = setTimeout(() => {
    connectToServer();
  }, delay);
}

// ============================================================================
// Test Execution
// ============================================================================

async function handleExecuteTestMessage(data) {
  const { testId, url, actions, description } = data;
  log('Starting test execution:', testId);

  // Store test info
  state.pendingTests.set(testId, {
    url,
    actions,
    description,
    startTime: Date.now()
  });

  try {
    // Execute test
    const results = await executeTest(testId, url, actions, description);

    // Send results back to server
    sendToServer({
      type: 'test_results',
      testId,
      results
    });

    log('Test completed successfully:', testId);

  } catch (error) {
    logError('Test execution failed:', error);

    // Send error results
    sendToServer({
      type: 'test_results',
      testId,
      results: {
        success: false,
        error: error.message,
        stack: error.stack
      }
    });
  } finally {
    // Clean up
    state.pendingTests.delete(testId);
  }
}

async function handleCancelTestMessage(data) {
  const { testId } = data;
  log('Cancelling test:', testId);

  if (state.currentTestTab) {
    try {
      await chrome.tabs.remove(state.currentTestTab);
    } catch (error) {
      logError('Failed to close test tab:', error);
    }
    state.currentTestTab = null;
  }

  state.pendingTests.delete(testId);
}

async function executeTest(testId, url, actions, description) {
  log('Executing test:', testId, 'URL:', url);

  const results = {
    testId,
    url,
    description,
    startTime: Date.now(),
    logs: [],
    errors: [],
    network: [],
    performance: {},
    screenshots: [],
    success: false
  };

  try {
    // Create new tab for testing
    const tab = await chrome.tabs.create({
      url: url,
      active: true
    });

    state.currentTestTab = tab.id;
    log('Created test tab:', tab.id);

    // Wait for content script to be ready
    await waitForContentScript(tab.id);

    // Send test configuration to content script
    await chrome.tabs.sendMessage(tab.id, {
      type: 'configure_test',
      testId,
      actions
    });

    // Wait for page load
    await waitForPageLoad(tab.id);
    log('Page loaded');

    // Execute test actions via content script
    const testResults = await chrome.tabs.sendMessage(tab.id, {
      type: 'execute_test',
      testId,
      actions
    });

    // Merge results
    Object.assign(results, testResults);
    results.endTime = Date.now();
    results.duration = results.endTime - results.startTime;
    results.success = true;

    log('Test execution completed');

  } catch (error) {
    logError('Test execution error:', error);
    results.error = error.message;
    results.stack = error.stack;
    results.endTime = Date.now();
    results.duration = results.endTime - results.startTime;
  } finally {
    // Close test tab
    if (state.currentTestTab) {
      try {
        await chrome.tabs.remove(state.currentTestTab);
      } catch (error) {
        logError('Failed to close test tab:', error);
      }
      state.currentTestTab = null;
    }
  }

  return results;
}

// Wait for content script to be ready
function waitForContentScript(tabId, timeout = 5000) {
  return new Promise((resolve, reject) => {
    const startTime = Date.now();

    const checkReady = async () => {
      try {
        const response = await chrome.tabs.sendMessage(tabId, { type: 'ping' });
        if (response && response.ready) {
          resolve();
          return;
        }
      } catch (error) {
        // Content script not ready yet
      }

      if (Date.now() - startTime > timeout) {
        reject(new Error('Content script timeout'));
        return;
      }

      setTimeout(checkReady, 100);
    };

    checkReady();
  });
}

// Wait for page to load
function waitForPageLoad(tabId, timeout = CONFIG.test.pageLoadTimeout) {
  return new Promise((resolve, reject) => {
    const timeoutId = setTimeout(() => {
      chrome.tabs.onUpdated.removeListener(listener);
      reject(new Error('Page load timeout'));
    }, timeout);

    function listener(updatedTabId, info) {
      if (updatedTabId === tabId && info.status === 'complete') {
        clearTimeout(timeoutId);
        chrome.tabs.onUpdated.removeListener(listener);
        resolve();
      }
    }

    chrome.tabs.onUpdated.addListener(listener);
  });
}

// ============================================================================
// Extension Health & Utilities
// ============================================================================

function setupHealthCheck() {
  setInterval(() => {
    const health = {
      connected: state.connected,
      reconnectAttempts: state.reconnectAttempts,
      activeTests: state.pendingTests.size,
      currentTestTab: state.currentTestTab,
      timestamp: Date.now()
    };

    log('Health check:', health);

    // Store health status in storage
    chrome.storage.local.set({ health });

  }, CONFIG.health.checkInterval);
}

async function getExtensionId() {
  // Try to get stored ID
  const stored = await chrome.storage.local.get('extensionId');

  if (stored.extensionId) {
    return stored.extensionId;
  }

  // Generate new ID
  const id = `ext_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
  await chrome.storage.local.set({ extensionId: id });
  return id;
}

function updateBadge(status) {
  const badges = {
    connected: { text: '✓', color: '#10b981' },
    disconnected: { text: '✗', color: '#ef4444' },
    error: { text: '!', color: '#f59e0b' }
  };

  const badge = badges[status] || badges.disconnected;

  chrome.action.setBadgeText({ text: badge.text });
  chrome.action.setBadgeBackgroundColor({ color: badge.color });
}

// ============================================================================
// Message Handling from Popup
// ============================================================================

chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  log('Message from popup:', message.type);

  switch (message.type) {
    case 'get_status':
      sendResponse({
        connected: state.connected,
        activeTest: state.currentTestTab !== null,
        pendingTests: state.pendingTests.size,
        reconnectAttempts: state.reconnectAttempts
      });
      break;

    case 'reconnect':
      log('Manual reconnection requested');
      state.reconnectAttempts = 0;
      connectToServer();
      sendResponse({ success: true });
      break;

    case 'disconnect':
      log('Manual disconnection requested');
      if (state.ws) {
        state.ws.close();
      }
      sendResponse({ success: true });
      break;

    default:
      sendResponse({ error: 'Unknown message type' });
  }

  return true; // Keep message channel open for async response
});

// ============================================================================
// Initialize on load
// ============================================================================

log('Service worker loaded');
initializeExtension();
