/**
 * Fallback Coordinator - Execution path selection logic
 * Routes tests to extension or mcp-chrome based on availability and capabilities
 */

class FallbackCoordinator {
  constructor(eventBus, connectionManager, config = {}) {
    this.eventBus = eventBus;
    this.connectionManager = connectionManager;
    this.config = {
      preferredExecutor: config.preferredExecutor || 'extension', // 'extension' or 'mcp_chrome'
      fallbackTimeout: config.fallbackTimeout || 5000, // Time to wait before fallback
      ...config
    };

    // Execution tracking
    this.executionAttempts = new Map(); // testId -> attempts
    this.fallbackHistory = []; // History of fallback decisions

    // Setup event listeners
    this.setupEventListeners();
  }

  /**
   * Setup event listeners
   */
  setupEventListeners() {
    this.eventBus.on('test_needs_execution', ({ testId, test }) => {
      this.routeTest(testId, test);
    });

    this.eventBus.on('test_execution_failed', ({ testId, executor, error }) => {
      this.handleExecutionFailure(testId, executor, error);
    });
  }

  /**
   * Route test to appropriate executor
   * @param {string} testId - Test ID
   * @param {Object} test - Test object
   */
  routeTest(testId, test) {
    // Get execution attempt count
    const attempts = this.executionAttempts.get(testId) || {
      extension: 0,
      mcp_chrome: 0,
      total: 0
    };

    // Determine executor based on availability and preference
    const executor = this.selectExecutor(test, attempts);

    if (!executor) {
      console.error(`✗ No executor available for test ${testId}`);
      this.eventBus.emit('test_execution_failed', {
        testId,
        executor: null,
        error: 'No executor available'
      });
      return;
    }

    // Update attempts
    attempts[executor]++;
    attempts.total++;
    this.executionAttempts.set(testId, attempts);

    // Record fallback decision
    const isFallback = attempts.total > 1;
    this.recordFallbackDecision(testId, executor, isFallback, attempts);

    // Send test to executor
    const sent = this.sendTestToExecutor(testId, test, executor);

    if (!sent) {
      console.error(`✗ Failed to send test ${testId} to ${executor}`);
      this.handleExecutionFailure(testId, executor, 'Failed to send test to executor');
    } else {
      console.log(`→ Test ${testId} routed to ${executor} (attempt ${attempts.total})`);
    }
  }

  /**
   * Select executor based on availability and capabilities
   * @param {Object} test - Test object
   * @param {Object} attempts - Previous execution attempts
   * @returns {string|null} Selected executor ('extension' or 'mcp_chrome') or null
   */
  selectExecutor(test, attempts) {
    const extensionAvailable = this.connectionManager.isRoleConnected('extension');
    const mcpAvailable = this.connectionManager.isRoleConnected('mcp_chrome');

    // If this is the first attempt, use preference
    if (attempts.total === 0) {
      if (this.config.preferredExecutor === 'extension' && extensionAvailable) {
        return 'extension';
      } else if (this.config.preferredExecutor === 'mcp_chrome' && mcpAvailable) {
        return 'mcp_chrome';
      }
    }

    // For retry attempts, try the other executor
    const lastExecutor = this.getLastExecutor(attempts);

    if (lastExecutor === 'extension' && mcpAvailable) {
      return 'mcp_chrome';
    } else if (lastExecutor === 'mcp_chrome' && extensionAvailable) {
      return 'extension';
    }

    // Fallback: try any available executor
    if (extensionAvailable) return 'extension';
    if (mcpAvailable) return 'mcp_chrome';

    return null;
  }

  /**
   * Get last executor used for a test
   * @param {Object} attempts - Execution attempts
   * @returns {string|null} Last executor
   */
  getLastExecutor(attempts) {
    if (attempts.extension > attempts.mcp_chrome) {
      return 'extension';
    } else if (attempts.mcp_chrome > 0) {
      return 'mcp_chrome';
    }
    return null;
  }

  /**
   * Send test to executor
   * @param {string} testId - Test ID
   * @param {Object} test - Test object
   * @param {string} executor - Executor role
   * @returns {boolean} Success status
   */
  sendTestToExecutor(testId, test, executor) {
    const message = {
      type: 'run_test',
      testId,
      test
    };

    const sent = this.connectionManager.sendToRole(executor, message);

    if (sent > 0) {
      // Emit routing event
      this.eventBus.emit('test_routed', {
        testId,
        executor,
        attempts: this.executionAttempts.get(testId)
      });

      return true;
    }

    return false;
  }

  /**
   * Handle execution failure
   * @param {string} testId - Test ID
   * @param {string} executor - Failed executor
   * @param {string} error - Error message
   */
  handleExecutionFailure(testId, executor, error) {
    const attempts = this.executionAttempts.get(testId);

    if (!attempts || attempts.total >= 2) {
      // Max attempts reached, give up
      console.error(`✗ Test ${testId} failed on all executors`);
      this.eventBus.emit('test_orchestrator_fail', {
        testId,
        error: 'All execution attempts failed'
      });
      return;
    }

    // Try fallback
    console.warn(`⚠ Test ${testId} failed on ${executor}, attempting fallback...`);

    // Schedule fallback after timeout
    setTimeout(() => {
      const test = this.getTestFromOrchestrator(testId);
      if (test) {
        this.eventBus.emit('fallback_triggered', {
          testId,
          fromExecutor: executor,
          reason: error
        });

        this.routeTest(testId, test);
      }
    }, this.config.fallbackTimeout);
  }

  /**
   * Get test from orchestrator
   * @param {string} testId - Test ID
   * @returns {Object|null} Test object
   */
  getTestFromOrchestrator(testId) {
    // This will be populated by the orchestrator through events
    // For now, emit request event
    let test = null;
    this.eventBus.emit('test_data_needed', { testId });
    return test;
  }

  /**
   * Record fallback decision
   * @param {string} testId - Test ID
   * @param {string} executor - Selected executor
   * @param {boolean} isFallback - Whether this is a fallback attempt
   * @param {Object} attempts - Execution attempts
   */
  recordFallbackDecision(testId, executor, isFallback, attempts) {
    const decision = {
      testId,
      executor,
      isFallback,
      attempts: { ...attempts },
      timestamp: Date.now()
    };

    this.fallbackHistory.push(decision);

    // Trim history
    if (this.fallbackHistory.length > 1000) {
      this.fallbackHistory.shift();
    }

    if (isFallback) {
      this.eventBus.emit('fallback_triggered', {
        testId,
        toExecutor: executor,
        attempts
      });

      // Broadcast fallback notification
      this.connectionManager.broadcast({
        type: 'fallback_triggered',
        testId,
        executor,
        attempts
      });
    }
  }

  /**
   * Get executor capabilities
   * @param {string} executor - Executor role
   * @returns {Object} Capabilities
   */
  getExecutorCapabilities(executor) {
    const clients = this.connectionManager.getClientsByRole(executor);
    if (clients.length === 0) return {};

    return clients[0].capabilities || {};
  }

  /**
   * Get fallback statistics
   * @returns {Object} Statistics
   */
  getStats() {
    const stats = {
      totalDecisions: this.fallbackHistory.length,
      fallbackCount: this.fallbackHistory.filter(d => d.isFallback).length,
      executorUsage: {
        extension: 0,
        mcp_chrome: 0
      }
    };

    this.fallbackHistory.forEach(decision => {
      stats.executorUsage[decision.executor]++;
    });

    return stats;
  }

  /**
   * Get fallback history
   * @param {string} testId - Optional test ID filter
   * @param {number} limit - Maximum number of entries
   * @returns {Array} Fallback history
   */
  getHistory(testId = null, limit = 100) {
    let history = this.fallbackHistory;

    if (testId) {
      history = history.filter(d => d.testId === testId);
    }

    return history.slice(-limit);
  }

  /**
   * Clear execution attempts for a test
   * @param {string} testId - Test ID
   */
  clearAttempts(testId) {
    this.executionAttempts.delete(testId);
  }

  /**
   * Cleanup old data
   * @param {number} maxAge - Maximum age in milliseconds
   */
  cleanup(maxAge = 3600000) { // Default 1 hour
    const now = Date.now();

    // Clear old execution attempts
    const oldTests = [];
    this.executionAttempts.forEach((attempts, testId) => {
      // This would require test data, so just clear all for now
    });

    // Trim fallback history
    this.fallbackHistory = this.fallbackHistory.filter(
      decision => now - decision.timestamp < maxAge
    );
  }
}

module.exports = FallbackCoordinator;
