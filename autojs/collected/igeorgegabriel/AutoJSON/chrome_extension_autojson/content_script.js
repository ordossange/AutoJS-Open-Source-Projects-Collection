/**
 * AutoJSON Content Script
 *
 * Injects into web pages to capture JavaScript errors and unhandled promise rejections.
 * Applies pre-filtering to drop obvious noise before sending to background worker.
 */

(function() {
  'use strict';

  // Configuration
  const CONFIG = {
    // Domains that should be monitored (checked against window.location)
    allowedDomains: [
      'localhost:3000',
      'localhost:3001',
      'localhost:5173',
      'localhost:8000',
      'localhost:8080',
      '127.0.0.1:3000',
      '127.0.0.1:3001',
      '127.0.0.1:5173',
      '127.0.0.1:8000',
      '127.0.0.1:8080'
    ],

    // Pre-filter: Drop messages matching these patterns
    noisePatterns: [
      /favicon\.ico/i,
      /ResizeObserver/i,
      /ERR_BLOCKED_BY_CLIENT/i,
      /chrome-extension:\/\//i,
      /ERR_INTERNET_DISCONNECTED/i,
      /Failed to fetch.*chrome:\/\//i,
      /^Script error\.?$/i // Generic cross-origin errors
    ],

    // Only capture these levels
    allowedLevels: ['error']
  };

  /**
   * Check if current page should be monitored
   */
  function shouldMonitorPage() {
    const currentHost = window.location.host;
    return CONFIG.allowedDomains.some(domain => currentHost.includes(domain));
  }

  /**
   * Check if error message is noise
   */
  function isNoise(message) {
    return CONFIG.noisePatterns.some(pattern => pattern.test(message));
  }

  /**
   * Send error to background worker
   */
  function sendError(errorData) {
    // Apply pre-filters
    if (isNoise(errorData.message)) {
      console.debug('[AutoJSON] Filtered noise:', errorData.message.substring(0, 50));
      return;
    }

    // Send to background worker
    chrome.runtime.sendMessage(
      {
        type: 'FRONTEND_ERROR',
        payload: errorData
      },
      (response) => {
        if (chrome.runtime.lastError) {
          console.warn('[AutoJSON] Failed to send error:', chrome.runtime.lastError.message);
        } else {
          console.debug('[AutoJSON] Error sent:', response?.status);
        }
      }
    );
  }

  /**
   * Extract clean file path from error source
   */
  function cleanSource(source) {
    if (!source) return null;

    // Remove query params and hash
    source = source.split('?')[0].split('#')[0];

    // Try to extract relative path
    try {
      const url = new URL(source);
      return url.pathname;
    } catch {
      return source;
    }
  }

  /**
   * Capture window.onerror events
   */
  window.addEventListener('error', (event) => {
    if (!shouldMonitorPage()) return;

    const errorData = {
      message: event.message || 'Unknown error',
      source: cleanSource(event.filename),
      line: event.lineno || null,
      column: event.colno || null,
      url: window.location.href,
      stack: event.error?.stack || null,
      severity: 'error',
      timestamp: new Date().toISOString()
    };

    sendError(errorData);
  }, true); // Use capture phase

  /**
   * Capture unhandled promise rejections
   */
  window.addEventListener('unhandledrejection', (event) => {
    if (!shouldMonitorPage()) return;

    let message = 'Unhandled Promise Rejection';
    let stack = null;

    if (event.reason) {
      if (event.reason instanceof Error) {
        message = `${event.reason.name}: ${event.reason.message}`;
        stack = event.reason.stack;
      } else if (typeof event.reason === 'string') {
        message = event.reason;
      } else {
        message = String(event.reason);
      }
    }

    const errorData = {
      message: message,
      source: null, // Promise rejections don't have reliable source info
      line: null,
      column: null,
      url: window.location.href,
      stack: stack,
      severity: 'error',
      timestamp: new Date().toISOString()
    };

    sendError(errorData);
  });

  /**
   * Optional: Capture console.error calls
   * Uncomment if you want to also capture manual console.error() calls
   */
  /*
  const originalConsoleError = console.error;
  console.error = function(...args) {
    if (shouldMonitorPage()) {
      const message = args.map(arg => {
        if (arg instanceof Error) return arg.message;
        if (typeof arg === 'object') return JSON.stringify(arg);
        return String(arg);
      }).join(' ');

      const errorData = {
        message: `Console Error: ${message}`,
        source: null,
        line: null,
        column: null,
        url: window.location.href,
        stack: new Error().stack,
        severity: 'error',
        timestamp: new Date().toISOString()
      };

      sendError(errorData);
    }

    // Call original console.error
    originalConsoleError.apply(console, args);
  };
  */

  // Log initialization (only in allowed domains)
  if (shouldMonitorPage()) {
    console.log('[AutoJSON] Error collector initialized on', window.location.host);
  }

})();
