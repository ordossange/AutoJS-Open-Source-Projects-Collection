// Enhanced popup UI logic
import { CONFIG } from './config.js';

// UI state
let statusCheckInterval = null;

// ============================================================================
// Initialization
// ============================================================================

document.addEventListener('DOMContentLoaded', async () => {
  console.log('[Bridge Popup] Initializing...');

  // Setup event listeners
  setupEventListeners();

  // Initial status check
  await updateStatus();

  // Start periodic status updates
  startStatusUpdates();

  // Set version
  const manifest = chrome.runtime.getManifest();
  document.getElementById('extension-version').textContent = manifest.version;

  console.log('[Bridge Popup] Initialized');
});

// ============================================================================
// Event Listeners
// ============================================================================

function setupEventListeners() {
  // Open Bridge UI button
  document.getElementById('open-ui-btn').addEventListener('click', handleOpenUI);

  // Reconnect button
  document.getElementById('reconnect-btn').addEventListener('click', handleReconnect);

  // Disconnect button
  document.getElementById('disconnect-btn').addEventListener('click', handleDisconnect);

  // GitHub link
  document.getElementById('github-link').addEventListener('click', (e) => {
    e.preventDefault();
    chrome.tabs.create({ url: 'https://github.com/yourusername/claude-code-chrome-bridge' });
  });

  // Keyboard shortcuts
  document.addEventListener('keydown', (e) => {
    // Alt+O: Open UI
    if (e.altKey && e.key === 'o') {
      e.preventDefault();
      handleOpenUI();
    }
    // Alt+R: Reconnect
    if (e.altKey && e.key === 'r') {
      e.preventDefault();
      handleReconnect();
    }
  });
}

// ============================================================================
// Status Updates
// ============================================================================

async function updateStatus() {
  try {
    // Request status from background script
    const status = await chrome.runtime.sendMessage({ type: 'get_status' });

    if (!status) {
      console.error('[Bridge Popup] No status received');
      setDisconnectedState();
      return;
    }

    // Update UI based on status
    const indicator = document.getElementById('status-indicator');
    const title = document.getElementById('status-title');
    const text = document.getElementById('status-text');
    const activeTests = document.getElementById('active-tests');
    const reconnectAttempts = document.getElementById('reconnect-attempts');
    const disconnectBtn = document.getElementById('disconnect-btn');
    const reconnectBtn = document.getElementById('reconnect-btn');

    // Update connection status
    indicator.className = 'status-indicator';
    if (status.connected) {
      indicator.classList.add('connected');
      title.textContent = 'Connected';

      if (status.activeTest) {
        text.textContent = 'Test in progress...';
      } else if (status.pendingTests > 0) {
        text.textContent = `${status.pendingTests} test(s) pending`;
      } else {
        text.textContent = 'Ready for testing';
      }

      disconnectBtn.disabled = false;
      reconnectBtn.disabled = true;
    } else {
      title.textContent = 'Disconnected';

      if (status.reconnectAttempts > 0) {
        indicator.classList.add('connecting');
        text.textContent = `Reconnecting... (attempt ${status.reconnectAttempts})`;
      } else {
        text.textContent = 'Not connected to server';
      }

      disconnectBtn.disabled = true;
      reconnectBtn.disabled = false;
    }

    // Update metrics
    activeTests.textContent = status.pendingTests || 0;
    reconnectAttempts.textContent = status.reconnectAttempts || 0;

    // Store status in session
    sessionStorage.setItem('lastStatus', JSON.stringify(status));

  } catch (error) {
    console.error('[Bridge Popup] Status update failed:', error);
    setDisconnectedState();
  }
}

function setDisconnectedState() {
  const indicator = document.getElementById('status-indicator');
  const title = document.getElementById('status-title');
  const text = document.getElementById('status-text');
  const disconnectBtn = document.getElementById('disconnect-btn');
  const reconnectBtn = document.getElementById('reconnect-btn');

  indicator.className = 'status-indicator';
  title.textContent = 'Disconnected';
  text.textContent = 'Extension not responding';

  disconnectBtn.disabled = true;
  reconnectBtn.disabled = false;

  document.getElementById('active-tests').textContent = '?';
  document.getElementById('reconnect-attempts').textContent = '?';
}

function startStatusUpdates() {
  // Update every 2 seconds
  statusCheckInterval = setInterval(updateStatus, 2000);
}

// Stop updates when popup closes
window.addEventListener('unload', () => {
  if (statusCheckInterval) {
    clearInterval(statusCheckInterval);
  }
});

// ============================================================================
// Action Handlers
// ============================================================================

async function handleOpenUI() {
  const button = document.getElementById('open-ui-btn');
  const originalText = button.querySelector('span:last-child').textContent;

  try {
    // Add loading state
    button.disabled = true;
    button.querySelector('span:last-child').textContent = 'Opening...';

    // Open Bridge UI in new tab
    await chrome.tabs.create({
      url: CONFIG.serverHost,
      active: true
    });

    // Show success briefly
    button.querySelector('span:last-child').textContent = 'Opened!';

    setTimeout(() => {
      button.disabled = false;
      button.querySelector('span:last-child').textContent = originalText;
    }, 1000);

  } catch (error) {
    console.error('[Bridge Popup] Failed to open UI:', error);

    // Show error
    button.querySelector('span:last-child').textContent = 'Failed';

    setTimeout(() => {
      button.disabled = false;
      button.querySelector('span:last-child').textContent = originalText;
    }, 2000);
  }
}

async function handleReconnect() {
  const button = document.getElementById('reconnect-btn');
  const originalText = button.querySelector('span:last-child').textContent;

  try {
    // Add loading state
    button.disabled = true;
    button.querySelector('span:last-child').innerHTML =
      '<span class="spinner"></span> Reconnecting...';

    // Request reconnection
    const response = await chrome.runtime.sendMessage({ type: 'reconnect' });

    if (response && response.success) {
      // Show success
      button.querySelector('span:last-child').textContent = 'Reconnecting...';

      // Update status immediately
      setTimeout(updateStatus, 500);

      setTimeout(() => {
        button.disabled = false;
        button.querySelector('span:last-child').textContent = originalText;
      }, 2000);
    } else {
      throw new Error('Reconnection failed');
    }

  } catch (error) {
    console.error('[Bridge Popup] Reconnection failed:', error);

    // Show error
    button.querySelector('span:last-child').textContent = 'Failed';

    setTimeout(() => {
      button.disabled = false;
      button.querySelector('span:last-child').textContent = originalText;
    }, 2000);
  }
}

async function handleDisconnect() {
  const button = document.getElementById('disconnect-btn');
  const originalText = button.querySelector('span:last-child').textContent;

  try {
    // Confirm disconnection
    const confirmed = confirm(
      'Are you sure you want to disconnect from the bridge server?\n\n' +
      'Active tests will be cancelled.'
    );

    if (!confirmed) return;

    // Add loading state
    button.disabled = true;
    button.querySelector('span:last-child').textContent = 'Disconnecting...';

    // Request disconnection
    const response = await chrome.runtime.sendMessage({ type: 'disconnect' });

    if (response && response.success) {
      // Show success
      button.querySelector('span:last-child').textContent = 'Disconnected';

      // Update status immediately
      setTimeout(updateStatus, 500);

      setTimeout(() => {
        button.querySelector('span:last-child').textContent = originalText;
      }, 2000);
    } else {
      throw new Error('Disconnection failed');
    }

  } catch (error) {
    console.error('[Bridge Popup] Disconnection failed:', error);

    // Show error
    button.querySelector('span:last-child').textContent = 'Failed';

    setTimeout(() => {
      button.disabled = false;
      button.querySelector('span:last-child').textContent = originalText;
    }, 2000);
  }
}

// ============================================================================
// Accessibility Enhancements
// ============================================================================

// Announce status changes to screen readers
let lastStatusAnnouncement = '';

function announceStatusChange(message) {
  if (message !== lastStatusAnnouncement) {
    lastStatusAnnouncement = message;

    // Create live region announcement
    const announcement = document.createElement('div');
    announcement.setAttribute('role', 'status');
    announcement.setAttribute('aria-live', 'polite');
    announcement.className = 'sr-only';
    announcement.textContent = message;

    document.body.appendChild(announcement);

    // Remove after announcement
    setTimeout(() => {
      document.body.removeChild(announcement);
    }, 1000);
  }
}

// Monitor status changes for announcements
let lastConnectedState = null;

setInterval(() => {
  const indicator = document.getElementById('status-indicator');
  const isConnected = indicator.classList.contains('connected');

  if (lastConnectedState !== null && lastConnectedState !== isConnected) {
    const message = isConnected
      ? 'Connected to bridge server'
      : 'Disconnected from bridge server';
    announceStatusChange(message);
  }

  lastConnectedState = isConnected;
}, 1000);
