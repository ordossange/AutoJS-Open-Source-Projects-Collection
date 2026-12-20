// Enhanced content script with auto-execution capabilities
(function() {
  'use strict';

  console.log('[Bridge Content] Initialized');

  // Content script state
  const state = {
    ready: false,
    testId: null,
    actions: [],
    collectedData: {
      logs: [],
      errors: [],
      network: [],
      interactions: [],
      performance: {}
    }
  };

  // ============================================================================
  // Initialization
  // ============================================================================

  function initialize() {
    console.log('[Bridge Content] Setting up collectors...');

    // Setup data collection
    setupConsoleInterceptor();
    setupErrorHandlers();
    setupNetworkObserver();
    setupInteractionTracking();

    state.ready = true;
    console.log('[Bridge Content] Ready for test execution');
  }

  // ============================================================================
  // Console Logging Interceptor
  // ============================================================================

  function setupConsoleInterceptor() {
    const originalLog = console.log;
    const originalWarn = console.warn;
    const originalError = console.error;
    const originalInfo = console.info;

    console.log = function(...args) {
      collectLog('log', args);
      originalLog.apply(console, args);
    };

    console.warn = function(...args) {
      collectLog('warn', args);
      originalWarn.apply(console, args);
    };

    console.error = function(...args) {
      collectLog('error', args);
      originalError.apply(console, args);
    };

    console.info = function(...args) {
      collectLog('info', args);
      originalInfo.apply(console, args);
    };
  }

  function collectLog(type, args) {
    try {
      state.collectedData.logs.push({
        type,
        message: args.map(arg => {
          try {
            return typeof arg === 'object' ? JSON.stringify(arg) : String(arg);
          } catch {
            return String(arg);
          }
        }).join(' '),
        timestamp: Date.now(),
        url: window.location.href
      });
    } catch (error) {
      console.error('[Bridge Content] Failed to collect log:', error);
    }
  }

  // ============================================================================
  // Error Handlers
  // ============================================================================

  function setupErrorHandlers() {
    // Capture uncaught errors
    window.addEventListener('error', (event) => {
      state.collectedData.errors.push({
        type: 'error',
        message: event.message,
        filename: event.filename,
        line: event.lineno,
        column: event.colno,
        stack: event.error?.stack,
        timestamp: Date.now(),
        url: window.location.href
      });
    }, true);

    // Capture unhandled promise rejections
    window.addEventListener('unhandledrejection', (event) => {
      state.collectedData.errors.push({
        type: 'unhandledRejection',
        message: 'Unhandled Promise Rejection: ' + String(event.reason),
        reason: String(event.reason),
        timestamp: Date.now(),
        url: window.location.href
      });
    }, true);
  }

  // ============================================================================
  // Network Observer (Performance API)
  // ============================================================================

  function setupNetworkObserver() {
    // Observe resource timing
    const observer = new PerformanceObserver((list) => {
      for (const entry of list.getEntries()) {
        if (entry.entryType === 'resource') {
          state.collectedData.network.push({
            url: entry.name,
            type: entry.initiatorType,
            duration: entry.duration,
            size: entry.transferSize,
            startTime: entry.startTime,
            responseStatus: entry.responseStatus,
            timestamp: Date.now()
          });
        }
      }
    });

    try {
      observer.observe({ entryTypes: ['resource', 'navigation'] });
    } catch (error) {
      console.warn('[Bridge Content] Performance observer not supported:', error);
    }
  }

  // ============================================================================
  // Interaction Tracking
  // ============================================================================

  function setupInteractionTracking() {
    // Track clicks
    document.addEventListener('click', (event) => {
      try {
        const target = event.target;
        state.collectedData.interactions.push({
          type: 'click',
          element: getElementSelector(target),
          tagName: target.tagName,
          id: target.id,
          className: target.className,
          text: target.textContent?.substring(0, 50),
          timestamp: Date.now(),
          coordinates: { x: event.clientX, y: event.clientY }
        });
      } catch (error) {
        console.error('[Bridge Content] Failed to track click:', error);
      }
    }, true);

    // Track form submissions
    document.addEventListener('submit', (event) => {
      try {
        const form = event.target;
        state.collectedData.interactions.push({
          type: 'submit',
          element: getElementSelector(form),
          action: form.action,
          method: form.method,
          timestamp: Date.now()
        });
      } catch (error) {
        console.error('[Bridge Content] Failed to track submit:', error);
      }
    }, true);

    // Track input changes
    document.addEventListener('input', (event) => {
      try {
        const input = event.target;
        if (input.tagName === 'INPUT' || input.tagName === 'TEXTAREA') {
          state.collectedData.interactions.push({
            type: 'input',
            element: getElementSelector(input),
            inputType: input.type,
            timestamp: Date.now()
            // Note: We don't capture actual input values for privacy/security
          });
        }
      } catch (error) {
        console.error('[Bridge Content] Failed to track input:', error);
      }
    }, true);
  }

  // ============================================================================
  // Test Execution
  // ============================================================================

  async function executeTest(testId, actions) {
    console.log('[Bridge Content] Executing test:', testId);
    state.testId = testId;
    state.actions = actions;

    const executionResults = {
      testId,
      actionsExecuted: [],
      actionsFailed: []
    };

    try {
      // Execute each action in sequence
      for (let i = 0; i < actions.length; i++) {
        const action = actions[i];
        console.log(`[Bridge Content] Executing action ${i + 1}/${actions.length}:`, action.type);

        try {
          const result = await executeAction(action);
          executionResults.actionsExecuted.push({
            index: i,
            action,
            result,
            timestamp: Date.now()
          });

          // Wait between actions
          await sleep(500);

        } catch (error) {
          console.error('[Bridge Content] Action failed:', error);
          executionResults.actionsFailed.push({
            index: i,
            action,
            error: error.message,
            stack: error.stack,
            timestamp: Date.now()
          });

          // Continue with next action even if one fails
        }
      }

      // Wait for any async operations to complete
      await sleep(2000);

      // Capture performance metrics
      const performance = capturePerformanceMetrics();

      // Return complete results
      return {
        ...executionResults,
        logs: state.collectedData.logs,
        errors: state.collectedData.errors,
        network: state.collectedData.network,
        interactions: state.collectedData.interactions,
        performance,
        timestamp: Date.now(),
        url: window.location.href,
        success: executionResults.actionsFailed.length === 0
      };

    } catch (error) {
      console.error('[Bridge Content] Test execution failed:', error);
      throw error;
    }
  }

  // ============================================================================
  // Action Execution
  // ============================================================================

  async function executeAction(action) {
    switch (action.type) {
      case 'click':
        return await executeClickAction(action);

      case 'input':
      case 'type':
        return await executeInputAction(action);

      case 'wait':
        return await executeWaitAction(action);

      case 'scroll':
        return await executeScrollAction(action);

      case 'navigate':
        return await executeNavigateAction(action);

      case 'evaluate':
        return await executeEvaluateAction(action);

      default:
        throw new Error(`Unknown action type: ${action.type}`);
    }
  }

  async function executeClickAction(action) {
    const element = findElement(action.selector);
    if (!element) {
      throw new Error(`Element not found: ${action.selector}`);
    }

    // Scroll element into view
    element.scrollIntoView({ behavior: 'smooth', block: 'center' });
    await sleep(300);

    // Click the element
    element.click();

    return {
      success: true,
      action: 'click',
      selector: action.selector,
      element: getElementSelector(element)
    };
  }

  async function executeInputAction(action) {
    const element = findElement(action.selector);
    if (!element) {
      throw new Error(`Element not found: ${action.selector}`);
    }

    if (!['INPUT', 'TEXTAREA'].includes(element.tagName)) {
      throw new Error(`Element is not an input field: ${element.tagName}`);
    }

    // Focus the element
    element.focus();
    await sleep(100);

    // Clear existing value
    element.value = '';

    // Type the value (simulate typing)
    const text = action.value || action.text || '';
    for (const char of text) {
      element.value += char;
      element.dispatchEvent(new Event('input', { bubbles: true }));
      await sleep(50); // Simulate typing speed
    }

    // Trigger change event
    element.dispatchEvent(new Event('change', { bubbles: true }));
    element.blur();

    return {
      success: true,
      action: 'input',
      selector: action.selector,
      element: getElementSelector(element),
      length: text.length
    };
  }

  async function executeWaitAction(action) {
    const duration = action.duration || action.ms || 1000;
    await sleep(duration);

    return {
      success: true,
      action: 'wait',
      duration
    };
  }

  async function executeScrollAction(action) {
    if (action.selector) {
      // Scroll to element
      const element = findElement(action.selector);
      if (!element) {
        throw new Error(`Element not found: ${action.selector}`);
      }
      element.scrollIntoView({ behavior: 'smooth', block: action.block || 'center' });
    } else {
      // Scroll by amount
      const x = action.x || 0;
      const y = action.y || 0;
      window.scrollBy({ left: x, top: y, behavior: 'smooth' });
    }

    await sleep(500); // Wait for scroll animation

    return {
      success: true,
      action: 'scroll',
      selector: action.selector
    };
  }

  async function executeNavigateAction(action) {
    window.location.href = action.url;

    return {
      success: true,
      action: 'navigate',
      url: action.url
    };
  }

  async function executeEvaluateAction(action) {
    // Execute JavaScript in page context
    try {
      const result = eval(action.code || action.script);

      return {
        success: true,
        action: 'evaluate',
        result: typeof result === 'object' ? JSON.stringify(result) : String(result)
      };
    } catch (error) {
      throw new Error(`Evaluation failed: ${error.message}`);
    }
  }

  // ============================================================================
  // Helper Functions
  // ============================================================================

  function findElement(selector) {
    try {
      // Try standard querySelector
      let element = document.querySelector(selector);
      if (element) return element;

      // Try XPath if selector starts with //
      if (selector.startsWith('//')) {
        const result = document.evaluate(
          selector,
          document,
          null,
          XPathResult.FIRST_ORDERED_NODE_TYPE,
          null
        );
        element = result.singleNodeValue;
        if (element) return element;
      }

      // Try finding by text content
      const allElements = document.querySelectorAll('*');
      for (const el of allElements) {
        if (el.textContent?.trim() === selector.trim()) {
          return el;
        }
      }

      return null;
    } catch (error) {
      console.error('[Bridge Content] Element find error:', error);
      return null;
    }
  }

  function getElementSelector(element) {
    try {
      // Try ID
      if (element.id) {
        return `#${element.id}`;
      }

      // Try unique class combination
      if (element.className && typeof element.className === 'string') {
        const classes = element.className.split(' ').filter(c => c);
        if (classes.length > 0) {
          const selector = element.tagName.toLowerCase() + '.' + classes.join('.');
          if (document.querySelectorAll(selector).length === 1) {
            return selector;
          }
        }
      }

      // Build path from body
      const path = [];
      let current = element;
      while (current && current !== document.body) {
        let selector = current.tagName.toLowerCase();
        if (current.id) {
          selector += `#${current.id}`;
          path.unshift(selector);
          break;
        } else {
          const siblings = Array.from(current.parentNode?.children || []);
          const index = siblings.indexOf(current);
          if (siblings.length > 1) {
            selector += `:nth-child(${index + 1})`;
          }
          path.unshift(selector);
        }
        current = current.parentNode;
      }

      return path.join(' > ');
    } catch (error) {
      return element.tagName?.toLowerCase() || 'unknown';
    }
  }

  function capturePerformanceMetrics() {
    try {
      const nav = performance.getEntriesByType('navigation')[0];
      const paint = performance.getEntriesByType('paint');

      return {
        navigation: nav ? {
          domContentLoaded: nav.domContentLoadedEventEnd - nav.domContentLoadedEventStart,
          loadComplete: nav.loadEventEnd - nav.loadEventStart,
          domInteractive: nav.domInteractive,
          transferSize: nav.transferSize,
          duration: nav.duration
        } : null,
        paint: paint.reduce((acc, entry) => {
          acc[entry.name] = entry.startTime;
          return acc;
        }, {}),
        resources: {
          count: performance.getEntriesByType('resource').length,
          totalSize: performance.getEntriesByType('resource').reduce(
            (sum, r) => sum + (r.transferSize || 0), 0
          )
        },
        memory: performance.memory ? {
          usedJSHeapSize: performance.memory.usedJSHeapSize,
          totalJSHeapSize: performance.memory.totalJSHeapSize,
          limit: performance.memory.jsHeapSizeLimit
        } : null
      };
    } catch (error) {
      console.error('[Bridge Content] Failed to capture performance:', error);
      return {};
    }
  }

  function sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
  }

  // ============================================================================
  // Message Handling from Background
  // ============================================================================

  chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
    console.log('[Bridge Content] Message received:', message.type);

    switch (message.type) {
      case 'ping':
        sendResponse({ ready: state.ready });
        break;

      case 'configure_test':
        state.testId = message.testId;
        state.actions = message.actions;
        sendResponse({ success: true });
        break;

      case 'execute_test':
        // Execute test asynchronously and send response
        executeTest(message.testId, message.actions)
          .then(results => {
            sendResponse(results);
          })
          .catch(error => {
            sendResponse({
              success: false,
              error: error.message,
              stack: error.stack
            });
          });
        return true; // Keep message channel open for async response

      case 'get_data':
        sendResponse({
          testId: state.testId,
          collectedData: state.collectedData
        });
        break;

      case 'clear_data':
        state.collectedData = {
          logs: [],
          errors: [],
          network: [],
          interactions: [],
          performance: {}
        };
        sendResponse({ success: true });
        break;

      default:
        sendResponse({ error: 'Unknown message type' });
    }

    return false;
  });

  // ============================================================================
  // Initialize
  // ============================================================================

  initialize();

})();
