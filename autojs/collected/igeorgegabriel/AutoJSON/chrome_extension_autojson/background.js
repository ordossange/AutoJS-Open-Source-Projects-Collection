/**
 * AutoJSON Background Service Worker
 *
 * Receives error events from content scripts and forwards them
 * to the AutoJSON aggregator on localhost:9000.
 */

const AGGREGATOR_URL = 'http://localhost:9000/ingest/frontend';
const SEND_TIMEOUT = 2000; // 2 seconds

/**
 * Listen for messages from content scripts
 */
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  if (message.type === 'FRONTEND_ERROR') {
    handleFrontendError(message.payload, sender.tab)
      .then(() => {
        sendResponse({ status: 'sent' });
      })
      .catch((error) => {
        console.error('[AutoJSON] Failed to send error:', error);
        sendResponse({ status: 'failed', error: error.message });
      });

    // Return true to indicate async response
    return true;
  }
});

/**
 * Send frontend error to AutoJSON aggregator
 *
 * @param {Object} payload - Error payload from content script
 * @param {Object} tab - Chrome tab object
 * @returns {Promise<void>}
 */
async function handleFrontendError(payload, tab) {
  try {
    // Add tab context if available
    if (tab) {
      payload.url = payload.url || tab.url;
    }

    // Add timestamp if not present
    if (!payload.timestamp) {
      payload.timestamp = new Date().toISOString();
    }

    // Send to aggregator
    const controller = new AbortController();
    const timeoutId = setTimeout(() => controller.abort(), SEND_TIMEOUT);

    const response = await fetch(AGGREGATOR_URL, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(payload),
      signal: controller.signal
    });

    clearTimeout(timeoutId);

    if (!response.ok) {
      throw new Error(`Aggregator responded with status ${response.status}`);
    }

    console.log('[AutoJSON] Error sent successfully:', payload.message.substring(0, 50) + '...');

  } catch (error) {
    // Fail silently - don't disrupt user experience
    if (error.name === 'AbortError') {
      console.warn('[AutoJSON] Request timeout - aggregator may be offline');
    } else {
      console.warn('[AutoJSON] Failed to send error to aggregator:', error.message);
    }
    throw error;
  }
}

/**
 * Log extension startup
 */
console.log('[AutoJSON] Background service worker started');
console.log('[AutoJSON] Aggregator URL:', AGGREGATOR_URL);
