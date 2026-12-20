import { expect } from '@jest/globals';

/**
 * Custom assertions for testing chrome-bridge
 */

export const assertions = {
  /**
   * Assert WebSocket message was sent
   */
  expectMessageSent(ws, type, properties = {}) {
    const messages = ws.getAllMessages();
    const matching = messages.find(msg =>
      msg.type === type &&
      Object.entries(properties).every(([key, value]) => msg[key] === value)
    );

    expect(matching).toBeDefined();
    return matching;
  },

  /**
   * Assert WebSocket is in specific state
   */
  expectWebSocketState(ws, state) {
    expect(ws.readyState).toBe(state);
  },

  /**
   * Assert test object has required fields
   */
  expectValidTest(test) {
    expect(test).toMatchObject({
      testId: expect.any(String),
      url: expect.any(String),
      actions: expect.any(Array),
      timestamp: expect.any(String),
      status: expect.stringMatching(/pending|running|completed|failed/)
    });
  },

  /**
   * Assert test results have required fields
   */
  expectValidResults(results) {
    expect(results).toMatchObject({
      logs: expect.any(Array),
      errors: expect.any(Array),
      network: expect.any(Array)
    });
  },

  /**
   * Assert error response
   */
  expectErrorResponse(response, messagePattern) {
    expect(response).toMatchObject({
      type: 'error',
      message: expect.stringMatching(messagePattern)
    });
  },

  /**
   * Assert successful response
   */
  expectSuccessResponse(response, type = null) {
    if (type) {
      expect(response.type).toBe(type);
    }
    expect(response).not.toHaveProperty('error');
    expect(response).not.toHaveProperty('isError');
  },

  /**
   * Assert connection state
   */
  expectConnectionState(connections, expectedState) {
    expect(connections).toMatchObject(expectedState);
  },

  /**
   * Assert performance metrics
   */
  expectPerformanceMetrics(metrics) {
    expect(metrics).toMatchObject({
      domContentLoaded: expect.any(Number),
      loadComplete: expect.any(Number),
      domInteractive: expect.any(Number)
    });

    // Metrics should be non-negative
    expect(metrics.domContentLoaded).toBeGreaterThanOrEqual(0);
    expect(metrics.loadComplete).toBeGreaterThanOrEqual(0);
    expect(metrics.domInteractive).toBeGreaterThanOrEqual(0);
  },

  /**
   * Assert network response
   */
  expectNetworkResponse(response, url, status) {
    expect(response).toMatchObject({
      url,
      status,
      statusText: expect.any(String),
      mimeType: expect.any(String)
    });
  },

  /**
   * Assert console log entry
   */
  expectConsoleLog(log, type, messagePattern) {
    expect(log).toMatchObject({
      type,
      args: expect.any(Array)
    });

    if (messagePattern) {
      const message = log.args.join(' ');
      expect(message).toMatch(messagePattern);
    }
  },

  /**
   * Assert error log entry
   */
  expectErrorLog(error, messagePattern) {
    expect(error).toMatchObject({
      message: expect.stringMatching(messagePattern)
    });

    expect(error).toHaveProperty('stack');
  },

  /**
   * Assert action execution result
   */
  expectActionResult(result, success = true) {
    expect(result).toMatchObject({
      success,
      action: expect.any(String)
    });
  },

  /**
   * Assert MCP tool response
   */
  expectMCPToolResponse(response, hasContent = true) {
    expect(response).toHaveProperty('content');
    expect(Array.isArray(response.content)).toBe(true);

    if (hasContent) {
      expect(response.content.length).toBeGreaterThan(0);
      expect(response.content[0]).toMatchObject({
        type: 'text',
        text: expect.any(String)
      });
    }
  },

  /**
   * Assert health status
   */
  expectHealthStatus(health) {
    expect(health).toMatchObject({
      status: 'ok',
      connections: expect.any(Object),
      activeTests: expect.any(Number),
      completedTests: expect.any(Number)
    });
  }
};

/**
 * Wait for condition to be true
 */
export async function waitFor(condition, timeout = 5000, interval = 100) {
  const startTime = Date.now();

  while (Date.now() - startTime < timeout) {
    if (await condition()) {
      return true;
    }
    await sleep(interval);
  }

  throw new Error(`Timeout waiting for condition after ${timeout}ms`);
}

/**
 * Wait for value to equal expected
 */
export async function waitForValue(getValue, expected, timeout = 5000) {
  return waitFor(async () => {
    const value = await getValue();
    return value === expected;
  }, timeout);
}

/**
 * Sleep helper
 */
export function sleep(ms) {
  return new Promise(resolve => setTimeout(resolve, ms));
}

/**
 * Create spy that tracks calls
 */
export function createSpy(implementation = () => {}) {
  const calls = [];

  const spy = (...args) => {
    calls.push(args);
    return implementation(...args);
  };

  spy.calls = calls;
  spy.callCount = () => calls.length;
  spy.calledWith = (...expectedArgs) => {
    return calls.some(actualArgs =>
      expectedArgs.every((expected, i) => actualArgs[i] === expected)
    );
  };
  spy.reset = () => {
    calls.length = 0;
  };

  return spy;
}
