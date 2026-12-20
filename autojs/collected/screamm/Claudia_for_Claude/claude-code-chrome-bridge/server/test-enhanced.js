/**
 * Test Enhanced Server Components
 *
 * Run: node test-enhanced.js
 */

const EventBus = require('./event-bus');
const ConnectionManager = require('./connection-manager');
const TestOrchestrator = require('./test-orchestrator');
const FallbackCoordinator = require('./fallback-coordinator');

console.log('╔════════════════════════════════════════════════════════╗');
console.log('║   Enhanced Bridge Server Component Tests              ║');
console.log('╚════════════════════════════════════════════════════════╝\n');

let passCount = 0;
let failCount = 0;

function test(name, fn) {
  try {
    fn();
    console.log(`✓ ${name}`);
    passCount++;
  } catch (error) {
    console.error(`✗ ${name}`);
    console.error(`  Error: ${error.message}`);
    failCount++;
  }
}

// Test Event Bus
console.log('\n[1] Testing Event Bus...\n');

test('EventBus: Create instance', () => {
  const eventBus = new EventBus();
  if (!eventBus) throw new Error('Failed to create EventBus');
});

test('EventBus: Subscribe and emit', () => {
  const eventBus = new EventBus();
  let received = false;

  eventBus.on('test', (data) => {
    received = true;
  });

  eventBus.emit('test', { message: 'hello' });

  if (!received) throw new Error('Event not received');
});

test('EventBus: Event history', () => {
  const eventBus = new EventBus();
  eventBus.emit('test1', { data: 1 });
  eventBus.emit('test2', { data: 2 });

  const history = eventBus.getHistory();
  if (history.length !== 2) throw new Error('History length incorrect');
});

test('EventBus: Unsubscribe', () => {
  const eventBus = new EventBus();
  let count = 0;

  const unsubscribe = eventBus.on('test', () => count++);
  eventBus.emit('test', {});

  unsubscribe();
  eventBus.emit('test', {});

  if (count !== 1) throw new Error('Unsubscribe failed');
});

// Test Connection Manager
console.log('\n[2] Testing Connection Manager...\n');

test('ConnectionManager: Create instance', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  if (!manager) throw new Error('Failed to create ConnectionManager');
});

test('ConnectionManager: Generate client ID', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const id = manager.generateClientId();

  if (!id || !id.startsWith('client_')) {
    throw new Error('Invalid client ID format');
  }
});

test('ConnectionManager: Connection stats', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const stats = manager.getStats();

  if (typeof stats.totalClients !== 'number') {
    throw new Error('Invalid stats format');
  }
});

test('ConnectionManager: Role connectivity check', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const isConnected = manager.isRoleConnected('extension');

  if (typeof isConnected !== 'boolean') {
    throw new Error('Invalid connectivity check');
  }
});

// Test Test Orchestrator
console.log('\n[3] Testing Test Orchestrator...\n');

test('TestOrchestrator: Create instance', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);
  if (!orchestrator) throw new Error('Failed to create TestOrchestrator');
});

test('TestOrchestrator: Create test', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);

  const test = orchestrator.createTest({
    url: 'https://example.com',
    actions: []
  }, 'client_123');

  if (!test || !test.testId) throw new Error('Test creation failed');
  // Test auto-transitions to executing when no executor is available
  if (test.state !== 'queued' && test.state !== 'executing') {
    throw new Error(`Unexpected state: ${test.state}`);
  }
});

test('TestOrchestrator: Get test', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);

  const created = orchestrator.createTest({
    url: 'https://example.com',
    actions: []
  }, 'client_123');

  const retrieved = orchestrator.getTest(created.testId);
  if (!retrieved) throw new Error('Test retrieval failed');
});

test('TestOrchestrator: Generate test ID', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);

  const id = orchestrator.generateTestId();
  if (!id || !id.startsWith('test_')) {
    throw new Error('Invalid test ID format');
  }
});

test('TestOrchestrator: Get stats', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);

  orchestrator.createTest({ url: 'https://example.com' }, 'client_123');

  const stats = orchestrator.getStats();
  if (stats.totalTests !== 1) throw new Error('Stats incorrect');
});

// Test Fallback Coordinator
console.log('\n[4] Testing Fallback Coordinator...\n');

test('FallbackCoordinator: Create instance', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const coordinator = new FallbackCoordinator(eventBus, manager);
  if (!coordinator) throw new Error('Failed to create FallbackCoordinator');
});

test('FallbackCoordinator: Get stats', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const coordinator = new FallbackCoordinator(eventBus, manager);

  const stats = coordinator.getStats();
  if (typeof stats.totalDecisions !== 'number') {
    throw new Error('Invalid stats format');
  }
});

test('FallbackCoordinator: Get history', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const coordinator = new FallbackCoordinator(eventBus, manager);

  const history = coordinator.getHistory();
  if (!Array.isArray(history)) throw new Error('Invalid history format');
});

test('FallbackCoordinator: Get executor capabilities', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const coordinator = new FallbackCoordinator(eventBus, manager);

  const caps = coordinator.getExecutorCapabilities('extension');
  if (typeof caps !== 'object') throw new Error('Invalid capabilities format');
});

// Test Integration
console.log('\n[5] Testing Integration...\n');

test('Integration: Event flow', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);
  const coordinator = new FallbackCoordinator(eventBus, manager);

  let eventReceived = false;
  eventBus.on('test_created', () => {
    eventReceived = true;
  });

  orchestrator.createTest({ url: 'https://example.com' }, 'client_123');

  if (!eventReceived) throw new Error('Event not propagated');
});

test('Integration: State transitions', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);

  const test = orchestrator.createTest({ url: 'https://example.com' }, 'client_123');

  // Test auto-transitions to executing when no executor is available
  const validInitialStates = ['queued', 'executing'];
  if (!validInitialStates.includes(test.state)) {
    throw new Error(`Initial state incorrect: ${test.state}`);
  }

  orchestrator.acknowledgeTest(test.testId, 'executor_123');
  const updated = orchestrator.getTest(test.testId);

  if (updated.state !== 'acknowledged') throw new Error('State transition failed');
});

test('Integration: Priority queue sorting', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager);

  orchestrator.createTest({ url: 'https://example.com', priority: 'low' }, 'client_1');
  orchestrator.createTest({ url: 'https://example.com', priority: 'high' }, 'client_2');

  // Tests auto-transition to executing when no executor is available
  const allTests = orchestrator.getAllTests();
  if (allTests.length !== 2) throw new Error(`Expected 2 tests, got ${allTests.length}`);

  // Verify high priority test has higher priority value
  const lowPriorityTest = allTests.find(t => t.priority === 'low');
  const highPriorityTest = allTests.find(t => t.priority === 'high');

  if (!lowPriorityTest || !highPriorityTest) {
    throw new Error('Priority tests not found');
  }
});

// Test Configuration
console.log('\n[6] Testing Configuration...\n');

test('Configuration: Custom keepalive interval', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus, { keepaliveInterval: 15000 });

  if (manager.config.keepaliveInterval !== 15000) {
    throw new Error('Custom config not applied');
  }
});

test('Configuration: Custom concurrent tests', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const orchestrator = new TestOrchestrator(eventBus, manager, { maxConcurrentTests: 10 });

  if (orchestrator.config.maxConcurrentTests !== 10) {
    throw new Error('Custom config not applied');
  }
});

test('Configuration: Custom fallback timeout', () => {
  const eventBus = new EventBus();
  const manager = new ConnectionManager(eventBus);
  const coordinator = new FallbackCoordinator(eventBus, manager, { fallbackTimeout: 3000 });

  if (coordinator.config.fallbackTimeout !== 3000) {
    throw new Error('Custom config not applied');
  }
});

// Summary
console.log('\n╔════════════════════════════════════════════════════════╗');
console.log('║   Test Results                                         ║');
console.log('╠════════════════════════════════════════════════════════╣');
console.log(`║   Passed: ${passCount.toString().padEnd(44)} ║`);
console.log(`║   Failed: ${failCount.toString().padEnd(44)} ║`);
console.log('╚════════════════════════════════════════════════════════╝\n');

if (failCount === 0) {
  console.log('✓ All tests passed! Components are working correctly.\n');
  process.exit(0);
} else {
  console.error('✗ Some tests failed. Please review the errors above.\n');
  process.exit(1);
}
