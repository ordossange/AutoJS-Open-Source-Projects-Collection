// Extension configuration
export const CONFIG = {
  // Server connection settings
  serverUrl: 'ws://localhost:3000',
  serverHost: 'http://localhost:3000',

  // Keepalive settings for Chrome Manifest V3 (minimum 60 seconds for chrome.alarms API)
  keepaliveInterval: 60000, // 60 seconds (Chrome alarms API minimum)

  // Reconnection settings with exponential backoff
  reconnect: {
    initialDelay: 1000,      // 1 second
    maxDelay: 30000,         // 30 seconds
    multiplier: 1.5,         // Exponential factor
    maxAttempts: 10          // Max retry attempts before giving up
  },

  // Test execution settings
  test: {
    actionDelay: 500,        // Delay between actions (ms)
    pageLoadTimeout: 30000,  // Max time to wait for page load
    resultWaitDelay: 2000    // Wait after actions for async operations
  },

  // Extension health check
  health: {
    checkInterval: 60000     // Check extension health every minute
  },

  // Debug mode
  debug: true
};

// Log helper for consistent logging
export function log(...args) {
  if (CONFIG.debug) {
    console.log('[Bridge]', ...args);
  }
}

export function logError(...args) {
  console.error('[Bridge Error]', ...args);
}

export function logWarn(...args) {
  console.warn('[Bridge Warning]', ...args);
}
