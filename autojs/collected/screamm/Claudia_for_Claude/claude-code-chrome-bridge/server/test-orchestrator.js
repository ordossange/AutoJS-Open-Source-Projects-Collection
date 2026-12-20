/**
 * Test Orchestrator - State machine for test execution flow
 * Manages test lifecycle, priority queue, and execution coordination
 */

class TestOrchestrator {
  constructor(eventBus, connectionManager, config = {}) {
    this.eventBus = eventBus;
    this.connectionManager = connectionManager;
    this.config = {
      maxConcurrentTests: config.maxConcurrentTests || 5,
      testTimeout: config.testTimeout || 120000, // 2 minutes
      ...config
    };

    // Test storage
    this.tests = new Map(); // testId -> TestState
    this.testQueue = []; // Priority queue
    this.runningTests = new Set();
    this.results = new Map(); // testId -> results

    // Setup event listeners
    this.setupEventListeners();
  }

  /**
   * Setup event listeners
   */
  setupEventListeners() {
    this.eventBus.on('client_disconnected', ({ clientId, role }) => {
      if (role === 'extension' || role === 'mcp_chrome') {
        // Mark running tests as failed if executor disconnects
        this.runningTests.forEach(testId => {
          const test = this.tests.get(testId);
          if (test && test.executorClientId === clientId) {
            this.transitionState(testId, 'failed', {
              error: 'Executor disconnected during test execution'
            });
          }
        });
      }
    });
  }

  /**
   * Create a new test
   * @param {Object} testData - Test configuration
   * @param {string} sourceClientId - Client that created the test
   * @returns {Object} Created test state
   */
  createTest(testData, sourceClientId) {
    const testId = this.generateTestId();
    const testState = {
      testId,
      url: testData.url,
      actions: testData.actions || [],
      description: testData.description || 'No description provided',
      priority: testData.priority || 'normal',
      sourceClientId,
      executorClientId: null,
      state: 'created',
      createdAt: Date.now(),
      updatedAt: Date.now(),
      startedAt: null,
      completedAt: null,
      progress: 0,
      error: null,
      metadata: testData.metadata || {}
    };

    this.tests.set(testId, testState);

    // Emit creation event
    this.eventBus.emit('test_created', { testId, test: testState });

    console.log(`✓ Test created: ${testId} (priority: ${testState.priority})`);

    // Automatically queue the test
    this.queueTest(testId);

    return testState;
  }

  /**
   * Queue a test for execution
   * @param {string} testId - Test ID
   */
  queueTest(testId) {
    const test = this.tests.get(testId);
    if (!test) {
      console.error(`Test ${testId} not found`);
      return;
    }

    // Add to priority queue
    this.testQueue.push(testId);
    this.sortQueue();

    this.transitionState(testId, 'queued');

    // Try to start execution
    this.processQueue();
  }

  /**
   * Sort queue by priority
   */
  sortQueue() {
    const priorityOrder = { high: 0, normal: 1, low: 2 };
    this.testQueue.sort((a, b) => {
      const testA = this.tests.get(a);
      const testB = this.tests.get(b);
      return priorityOrder[testA.priority] - priorityOrder[testB.priority];
    });
  }

  /**
   * Process test queue
   */
  processQueue() {
    // Check if we can run more tests
    if (this.runningTests.size >= this.config.maxConcurrentTests) {
      return;
    }

    // Get next test from queue
    while (this.testQueue.length > 0 && this.runningTests.size < this.config.maxConcurrentTests) {
      const testId = this.testQueue.shift();
      this.executeTest(testId);
    }
  }

  /**
   * Execute a test
   * @param {string} testId - Test ID
   */
  executeTest(testId) {
    const test = this.tests.get(testId);
    if (!test) {
      console.error(`Test ${testId} not found`);
      return;
    }

    // Mark as running
    this.runningTests.add(testId);
    this.transitionState(testId, 'executing');

    // Emit execution event
    this.eventBus.emit('test_execution_started', { testId, test });

    // Send to appropriate executor (will be handled by fallback coordinator)
    this.eventBus.emit('test_needs_execution', { testId, test });

    // Setup timeout
    setTimeout(() => {
      if (this.runningTests.has(testId)) {
        this.transitionState(testId, 'timeout', {
          error: 'Test execution timeout'
        });
      }
    }, this.config.testTimeout);
  }

  /**
   * Acknowledge test reception by executor
   * @param {string} testId - Test ID
   * @param {string} executorClientId - Executor client ID
   */
  acknowledgeTest(testId, executorClientId) {
    const test = this.tests.get(testId);
    if (!test) return;

    test.executorClientId = executorClientId;
    this.transitionState(testId, 'acknowledged');

    console.log(`✓ Test ${testId} acknowledged by ${executorClientId}`);
  }

  /**
   * Start test execution
   * @param {string} testId - Test ID
   */
  startTest(testId) {
    const test = this.tests.get(testId);
    if (!test) return;

    test.startedAt = Date.now();
    this.transitionState(testId, 'running');

    console.log(`▶ Test ${testId} started`);
  }

  /**
   * Update test progress
   * @param {string} testId - Test ID
   * @param {number} progress - Progress percentage (0-100)
   * @param {Object} progressData - Additional progress data
   */
  updateProgress(testId, progress, progressData = {}) {
    const test = this.tests.get(testId);
    if (!test) return;

    test.progress = Math.min(100, Math.max(0, progress));
    test.updatedAt = Date.now();

    this.eventBus.emit('test_progress', {
      testId,
      progress: test.progress,
      ...progressData
    });
  }

  /**
   * Complete test execution
   * @param {string} testId - Test ID
   * @param {Object} results - Test results
   */
  completeTest(testId, results) {
    const test = this.tests.get(testId);
    if (!test) return;

    test.completedAt = Date.now();
    test.progress = 100;

    // Store results
    this.results.set(testId, results);

    // Determine final state based on results
    const finalState = results.success !== false ? 'completed' : 'failed';
    this.transitionState(testId, finalState, { results });

    // Remove from running tests
    this.runningTests.delete(testId);

    // Notify source client
    if (test.sourceClientId) {
      this.connectionManager.sendToClient(test.sourceClientId, {
        type: 'test_completed',
        testId,
        results
      });
    }

    console.log(`✓ Test ${testId} completed (${finalState})`);

    // Process next tests in queue
    this.processQueue();
  }

  /**
   * Fail test execution
   * @param {string} testId - Test ID
   * @param {string} error - Error message
   */
  failTest(testId, error) {
    const test = this.tests.get(testId);
    if (!test) return;

    test.completedAt = Date.now();
    test.error = error;

    this.transitionState(testId, 'failed', { error });

    // Remove from running tests
    this.runningTests.delete(testId);

    // Notify source client
    if (test.sourceClientId) {
      this.connectionManager.sendToClient(test.sourceClientId, {
        type: 'test_failed',
        testId,
        error
      });
    }

    console.error(`✗ Test ${testId} failed: ${error}`);

    // Process next tests in queue
    this.processQueue();
  }

  /**
   * Transition test state
   * @param {string} testId - Test ID
   * @param {string} newState - New state
   * @param {Object} additionalData - Additional data for the transition
   */
  transitionState(testId, newState, additionalData = {}) {
    const test = this.tests.get(testId);
    if (!test) return;

    const oldState = test.state;
    test.state = newState;
    test.updatedAt = Date.now();

    // Merge additional data
    Object.assign(test, additionalData);

    // Emit state transition event
    this.eventBus.emit('test_state_changed', {
      testId,
      oldState,
      newState,
      test
    });

    // Broadcast to UI clients
    this.connectionManager.sendToRole('web_ui', {
      type: 'test_state_changed',
      testId,
      state: newState,
      test
    });

    console.log(`  State: ${testId} ${oldState} → ${newState}`);
  }

  /**
   * Get test by ID
   * @param {string} testId - Test ID
   * @returns {Object|null} Test state
   */
  getTest(testId) {
    return this.tests.get(testId);
  }

  /**
   * Get all tests
   * @param {Object} filters - Optional filters (state, priority, etc.)
   * @returns {Array} Array of test states
   */
  getAllTests(filters = {}) {
    let tests = Array.from(this.tests.values());

    if (filters.state) {
      tests = tests.filter(t => t.state === filters.state);
    }

    if (filters.priority) {
      tests = tests.filter(t => t.priority === filters.priority);
    }

    return tests;
  }

  /**
   * Get test results
   * @param {string} testId - Test ID
   * @returns {Object|null} Test results
   */
  getResults(testId) {
    return this.results.get(testId);
  }

  /**
   * Get orchestrator statistics
   * @returns {Object} Statistics
   */
  getStats() {
    const states = {};
    this.tests.forEach(test => {
      states[test.state] = (states[test.state] || 0) + 1;
    });

    return {
      totalTests: this.tests.size,
      queuedTests: this.testQueue.length,
      runningTests: this.runningTests.size,
      completedTests: this.results.size,
      stateBreakdown: states
    };
  }

  /**
   * Generate unique test ID
   * @returns {string} Test ID
   */
  generateTestId() {
    return `test_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
  }

  /**
   * Cleanup old tests
   * @param {number} maxAge - Maximum age in milliseconds
   */
  cleanup(maxAge = 3600000) { // Default 1 hour
    const now = Date.now();
    const toDelete = [];

    this.tests.forEach((test, testId) => {
      if (test.state === 'completed' || test.state === 'failed') {
        if (now - test.completedAt > maxAge) {
          toDelete.push(testId);
        }
      }
    });

    toDelete.forEach(testId => {
      this.tests.delete(testId);
      this.results.delete(testId);
    });

    if (toDelete.length > 0) {
      console.log(`✓ Cleaned up ${toDelete.length} old tests`);
    }
  }
}

module.exports = TestOrchestrator;
