# Chrome Bridge Performance Tuning Guide

**Version:** 1.0
**Last Updated:** 2025-10-10
**Audience:** DevOps Engineers, System Administrators, Performance Engineers

## Table of Contents

1. [Quick Start](#quick-start)
2. [Configuration Optimization](#configuration-optimization)
3. [Component-Specific Tuning](#component-specific-tuning)
4. [Monitoring and Profiling](#monitoring-and-profiling)
5. [Troubleshooting Performance Issues](#troubleshooting-performance-issues)
6. [Capacity Planning](#capacity-planning)
7. [Advanced Optimizations](#advanced-optimizations)

---

## Quick Start

### 5-Minute Performance Boost

Apply these settings for immediate performance improvement:

**1. Server Configuration (`server/server-config.json`):**

```json
{
  "server": {
    "port": 3000
  },
  "connection": {
    "keepaliveInterval": 30000,
    "keepaliveTimeout": 10000,
    "batchInterval": 20,
    "useBinaryKeepalive": true
  },
  "orchestrator": {
    "maxConcurrentTests": 10,
    "testTimeout": 120000
  },
  "cleanup": {
    "enabled": true,
    "interval": 1800000,
    "maxTestAge": 3600000
  }
}
```

**Impact:** 40-60% latency reduction, 70% keepalive overhead reduction

**2. Enable Optimized Connection Manager:**

```javascript
// In server-enhanced.js
const ConnectionManager = require('./connection-manager-optimized');
// ... rest of setup
```

**Impact:** Binary keepalive + message batching

**3. Run Performance Benchmark:**

```bash
cd benchmark
node performance-benchmark.js
```

**Expected Results:**
- Ping latency (p95): <50ms
- Test creation (p95): <100ms
- Memory usage: <50MB average

---

## Configuration Optimization

### 1. WebSocket Keepalive Settings

**Problem:** Frequent keepalives waste bandwidth; infrequent keepalives cause timeouts

**Optimal Configuration:**

```json
{
  "connection": {
    "keepaliveInterval": 30000,     // 30 seconds (Chrome 116+ default)
    "keepaliveTimeout": 10000,      // 10 seconds timeout
    "useBinaryKeepalive": true      // 70% overhead reduction
  }
}
```

**Tuning Guidelines:**

| Environment | Keepalive Interval | Timeout | Binary Protocol |
|-------------|-------------------|---------|-----------------|
| Development | 60000ms (1 min) | 15000ms | false (easier debugging) |
| Production | 30000ms (30 sec) | 10000ms | true (optimal) |
| High-Latency Network | 45000ms | 20000ms | true |
| Low-Latency Network | 20000ms | 5000ms | true |

**Trade-offs:**
- Shorter interval = faster disconnect detection + higher overhead
- Longer interval = lower overhead + slower disconnect detection
- Binary protocol = minimal overhead but harder to debug

### 2. Message Batching Configuration

**Problem:** Each message incurs send overhead (syscall, serialization, network)

**Optimal Configuration:**

```json
{
  "connection": {
    "batchInterval": 20  // 20ms batching window
  }
}
```

**Tuning Guidelines:**

| Scenario | Batch Interval | Reasoning |
|----------|----------------|-----------|
| Real-time updates | 10-15ms | Minimize latency |
| Normal operation | 20-25ms | Balance latency/throughput |
| Bulk operations | 50-100ms | Maximize batching efficiency |
| Interactive UI | 16ms | Match 60fps refresh rate |

**When to Disable Batching:**
- Critical real-time events (test failures, errors)
- Single message scenarios (no batching benefit)
- Very low message frequency (<1 msg/sec)

### 3. Test Queue Configuration

**Problem:** Queue overflow or underutilization

**Optimal Configuration:**

```json
{
  "orchestrator": {
    "maxConcurrentTests": 10,      // Parallel test execution
    "testTimeout": 120000,         // 2 minutes per test
    "priorityLevels": ["high", "normal", "low"]
  }
}
```

**Tuning Guidelines:**

**CPU-Bound Workload:**
```json
{
  "maxConcurrentTests": <number_of_cores>,  // Match CPU cores
  "testTimeout": 180000  // Longer timeout for CPU tasks
}
```

**I/O-Bound Workload (typical browser automation):**
```json
{
  "maxConcurrentTests": <number_of_cores> * 2,  // 2x CPU cores
  "testTimeout": 120000  // Standard timeout
}
```

**Memory-Constrained:**
```json
{
  "maxConcurrentTests": <available_ram_gb> / 0.2,  // 200MB per test estimate
  "testTimeout": 90000  // Shorter timeout to free resources
}
```

**Example:**
- 8-core CPU, 16GB RAM → maxConcurrentTests: 16 (I/O-bound assumption)
- 4-core CPU, 8GB RAM → maxConcurrentTests: 8 (balanced)
- 2-core CPU, 4GB RAM → maxConcurrentTests: 4 (conservative)

### 4. Cleanup and Memory Management

**Problem:** Memory leaks from unbounded test storage

**Optimal Configuration:**

```json
{
  "cleanup": {
    "enabled": true,
    "interval": 1800000,    // 30 minutes
    "maxTestAge": 3600000,  // 1 hour retention
    "maxTestCount": 1000    // Hard limit on stored tests
  }
}
```

**Tuning Guidelines:**

| Environment | Cleanup Interval | Max Age | Max Count |
|-------------|-----------------|---------|-----------|
| Development | 3600000 (1h) | 7200000 (2h) | 500 |
| Production | 1800000 (30m) | 3600000 (1h) | 1000 |
| High-Volume | 900000 (15m) | 1800000 (30m) | 2000 |
| Memory-Constrained | 600000 (10m) | 900000 (15m) | 200 |

**Memory Estimation:**
- Average test: ~10KB storage
- 1000 tests = ~10MB
- Add 40MB baseline = 50MB total server memory

---

## Component-Specific Tuning

### 1. Bridge Server Optimization

#### Node.js Runtime Tuning

**Increase V8 Heap Size:**
```bash
# For 4GB servers
node --max-old-space-size=2048 server-enhanced.js

# For 8GB+ servers
node --max-old-space-size=4096 server-enhanced.js
```

**Enable V8 Optimizations:**
```bash
node --optimize-for-size \
     --max-old-space-size=2048 \
     --gc-interval=100 \
     server-enhanced.js
```

**Production Startup Script:**
```bash
#!/bin/bash
# start-server.sh

export NODE_ENV=production
export UV_THREADPOOL_SIZE=16  # Increase thread pool for I/O

node --max-old-space-size=4096 \
     --optimize-for-size \
     --gc-interval=100 \
     --trace-warnings \
     server-enhanced.js
```

#### WebSocket Server Tuning

**Increase Connection Limits:**
```javascript
// In server-enhanced.js
const wss = new WebSocket.Server({
  server,
  perMessageDeflate: false,  // Disable compression for speed
  clientTracking: false,     // Manual tracking (we have ConnectionManager)
  maxPayload: 100 * 1024 * 1024  // 100MB max message size
});
```

**Enable TCP Tuning (Linux):**
```bash
# /etc/sysctl.conf
net.core.somaxconn = 1024
net.ipv4.tcp_max_syn_backlog = 2048
net.ipv4.tcp_fin_timeout = 15
net.ipv4.tcp_keepalive_time = 30
```

### 2. Chrome Extension Optimization

#### Service Worker Memory Management

**Problem:** Service worker accumulates test results in memory

**Solution:** Implement streaming results

```javascript
// In chrome-extension/background.js

async function executeTest(testId, url, actions, description) {
  const results = {
    testId,
    url,
    description,
    startTime: Date.now(),
    // DON'T accumulate large arrays
    // logs: [],
    // errors: [],
    // network: []
  };

  // Stream results as they happen
  function streamResult(type, data) {
    sendToServer({
      type: 'test_progress',
      testId,
      resultType: type,
      data
    });
  }

  // Use streaming instead of accumulation
  // ...execution logic...

  return results;  // Minimal final result
}
```

**Impact:** 60-80% memory reduction

#### Content Script Pre-Injection

**Problem:** 100-500ms delay waiting for content script to load

**Solution:** Pre-inject content scripts

```json
// In manifest.json
{
  "content_scripts": [
    {
      "matches": ["<all_urls>"],
      "js": ["content.js"],
      "run_at": "document_start",
      "all_frames": true
    }
  ]
}
```

```javascript
// In background.js
// Remove waitForContentScript polling
// Content script is always ready
```

**Impact:** 300-500ms faster test starts

#### Concurrent Test Tab Management

**Problem:** Single test execution at a time

**Solution:** Track multiple test tabs

```javascript
// In background.js
let state = {
  // OLD: currentTestTab: null,
  // NEW:
  activeTests: new Map(),  // testId -> tabId
  maxConcurrentTests: 3    // Configurable
};

async function executeTest(testId, url, actions, description) {
  // Check capacity
  if (state.activeTests.size >= state.maxConcurrentTests) {
    throw new Error('Max concurrent tests reached');
  }

  const tab = await chrome.tabs.create({ url, active: false });
  state.activeTests.set(testId, tab.id);

  try {
    // ... execution logic ...
  } finally {
    state.activeTests.delete(testId);
    await chrome.tabs.remove(tab.id);
  }
}
```

**Impact:** 3x throughput increase

### 3. MCP-Chrome Path Optimization

#### Browser Instance Pooling

**Problem:** 1-2 second browser launch overhead per test

**Solution:** Maintain warm browser pool

```javascript
// In mcp-server/mcp-chrome-integration.js

class BrowserPool {
  constructor(poolSize = 3) {
    this.browsers = [];
    this.poolSize = poolSize;
    this.initPool();
  }

  async initPool() {
    for (let i = 0; i < this.poolSize; i++) {
      const browser = await puppeteer.launch({
        headless: true,
        args: ['--no-sandbox', '--disable-dev-shm-usage']
      });
      this.browsers.push({ browser, busy: false });
    }
  }

  async acquireBrowser() {
    const available = this.browsers.find(b => !b.busy);
    if (available) {
      available.busy = true;
      return available.browser;
    }

    // Wait for browser to become available
    return new Promise(resolve => {
      const interval = setInterval(() => {
        const available = this.browsers.find(b => !b.busy);
        if (available) {
          clearInterval(interval);
          available.busy = true;
          resolve(available.browser);
        }
      }, 100);
    });
  }

  releaseBrowser(browser) {
    const entry = this.browsers.find(b => b.browser === browser);
    if (entry) entry.busy = false;
  }
}
```

**Impact:** 50% latency reduction for MCP-Chrome tests

#### Page Context Reuse

```javascript
async executeTest(url, actions) {
  const browser = await this.pool.acquireBrowser();

  try {
    // Reuse existing page if clean
    let page = await this.getCleanPage(browser);

    if (!page) {
      page = await browser.newPage();
    }

    // ... test execution ...

    // Mark page as reusable if no errors
    this.markPageClean(page);

  } finally {
    this.pool.releaseBrowser(browser);
  }
}
```

**Impact:** 200-300ms faster test execution

---

## Monitoring and Profiling

### 1. Real-Time Performance Dashboard

**Use Built-in Health Endpoint:**

```bash
# Check system health
curl http://localhost:3000/api/health | jq

# Expected response:
{
  "status": "ok",
  "uptime": 3600.5,
  "connections": {
    "totalClients": 4,
    "byRole": {
      "claude_code": true,
      "extension": true,
      "mcp_chrome": true,
      "web_ui": 1
    },
    "aliveClients": 4
  },
  "tests": {
    "totalTests": 150,
    "queuedTests": 2,
    "runningTests": 5,
    "completedTests": 143
  },
  "fallback": {
    "totalAttempts": 10,
    "successfulFallbacks": 8
  },
  "timestamp": 1728562800000
}
```

**Setup Monitoring Script:**

```bash
#!/bin/bash
# monitor-performance.sh

while true; do
  response=$(curl -s http://localhost:3000/api/health)

  # Extract metrics
  uptime=$(echo $response | jq -r '.uptime')
  running=$(echo $response | jq -r '.tests.runningTests')
  queued=$(echo $response | jq -r '.tests.queuedTests')

  # Log to file
  echo "$(date),${uptime},${running},${queued}" >> performance-log.csv

  sleep 30
done
```

### 2. Latency Percentile Tracking

**Custom Metrics Collection:**

```javascript
// Add to server-enhanced.js

class PerformanceMetrics {
  constructor() {
    this.latencies = [];
    this.maxSamples = 10000;
  }

  recordLatency(operation, latency) {
    this.latencies.push({ operation, latency, timestamp: Date.now() });

    if (this.latencies.length > this.maxSamples) {
      this.latencies.shift();
    }
  }

  getPercentiles(operation) {
    const samples = this.latencies
      .filter(l => l.operation === operation)
      .map(l => l.latency)
      .sort((a, b) => a - b);

    if (samples.length === 0) return null;

    return {
      p50: samples[Math.floor(samples.length * 0.5)],
      p95: samples[Math.floor(samples.length * 0.95)],
      p99: samples[Math.floor(samples.length * 0.99)],
      max: samples[samples.length - 1]
    };
  }
}

const metrics = new PerformanceMetrics();

// Record keepalive latency
eventBus.on('keepalive_success', ({ latency }) => {
  metrics.recordLatency('keepalive', latency);
});

// Expose metrics endpoint
app.get('/api/metrics/latency', (req, res) => {
  res.json({
    keepalive: metrics.getPercentiles('keepalive'),
    testCreation: metrics.getPercentiles('test_creation')
  });
});
```

### 3. Memory Profiling

**Node.js Memory Monitoring:**

```javascript
// Add to server-enhanced.js

setInterval(() => {
  const memUsage = process.memoryUsage();

  console.log('Memory Usage:', {
    heapUsed: `${(memUsage.heapUsed / 1024 / 1024).toFixed(2)} MB`,
    heapTotal: `${(memUsage.heapTotal / 1024 / 1024).toFixed(2)} MB`,
    external: `${(memUsage.external / 1024 / 1024).toFixed(2)} MB`,
    rss: `${(memUsage.rss / 1024 / 1024).toFixed(2)} MB`
  });

  // Alert if memory exceeds threshold
  if (memUsage.heapUsed > 500 * 1024 * 1024) {  // 500MB
    console.warn('⚠ HIGH MEMORY USAGE - Consider restarting or cleanup');
  }

}, 60000);  // Every minute
```

**Chrome DevTools Profiling:**

1. Open `chrome://inspect`
2. Find Node.js process
3. Click "Inspect"
4. Go to "Memory" tab
5. Take heap snapshot
6. Analyze retention tree for leaks

---

## Troubleshooting Performance Issues

### Issue 1: High WebSocket Latency (>100ms)

**Symptoms:**
- Slow test creation
- Delayed keepalive responses
- UI lag

**Diagnosis:**

```bash
# Check network latency
node benchmark/performance-benchmark.js

# Expected: p95 <50ms
# If higher, investigate network or CPU
```

**Solutions:**

1. **Enable Binary Keepalive:**
   ```json
   { "connection": { "useBinaryKeepalive": true } }
   ```

2. **Reduce Keepalive Frequency:**
   ```json
   { "connection": { "keepaliveInterval": 60000 } }
   ```

3. **Check CPU Usage:**
   ```bash
   top -p $(pgrep -f "server-enhanced")
   # If >80%, scale horizontally or reduce concurrent tests
   ```

### Issue 2: Memory Leaks

**Symptoms:**
- Steadily increasing memory usage
- Eventual crashes or OOM errors
- Service worker restarts

**Diagnosis:**

```javascript
// Add to server-enhanced.js
setInterval(() => {
  console.log({
    tests: testOrchestrator.tests.size,
    results: testOrchestrator.results.size,
    clients: connectionManager.clients.size,
    memory: process.memoryUsage().heapUsed / 1024 / 1024
  });
}, 60000);
```

**Solutions:**

1. **Enable Cleanup:**
   ```json
   {
     "cleanup": {
       "enabled": true,
       "interval": 900000,  // 15 minutes
       "maxTestAge": 1800000  // 30 minutes
     }
   }
   ```

2. **Limit Test Storage:**
   ```javascript
   // In test-orchestrator.js
   createTest(testData, sourceClientId) {
     // Add limit check
     if (this.tests.size > 1000) {
       this.cleanup(0);  // Immediate cleanup
     }
     // ... rest of creation
   }
   ```

3. **Service Worker Cleanup:**
   ```javascript
   // In chrome-extension/background.js
   finally {
     state.pendingTests.delete(testId);  // FIX: Was missing!
   }
   ```

### Issue 3: Test Queue Backlog

**Symptoms:**
- Tests stuck in "queued" state
- Increasing queue length
- Long wait times

**Diagnosis:**

```bash
curl http://localhost:3000/api/health | jq '.tests'

# Check queuedTests vs runningTests
# If queuedTests growing, increase concurrency
```

**Solutions:**

1. **Increase Concurrency:**
   ```json
   { "orchestrator": { "maxConcurrentTests": 15 } }
   ```

2. **Reduce Test Timeout:**
   ```json
   { "orchestrator": { "testTimeout": 90000 } }
   ```

3. **Prioritize Tests:**
   ```javascript
   // Submit with priority
   client.startTest(url, actions, 'description', { priority: 'high' });
   ```

### Issue 4: Service Worker Instability

**Symptoms:**
- Frequent service worker restarts
- Tests failing with "executor disconnected"
- Extension badge shows disconnected

**Diagnosis:**

```javascript
// Check extension health
chrome.storage.local.get('health', (data) => {
  console.log('Extension health:', data.health);
});
```

**Solutions:**

1. **Reduce Memory Usage:**
   - Implement result streaming (see extension optimization)
   - Limit concurrent tests in extension to 2-3

2. **Fix Keepalive:**
   ```javascript
   // Ensure alarm is set correctly
   chrome.alarms.create('keepalive', {
     periodInMinutes: 0.5  // 30 seconds (minimum is 0.5 = 30s)
   });
   ```

3. **Background Tab Prevention:**
   ```javascript
   // Keep extension active
   chrome.runtime.onSuspend.addListener(() => {
     console.warn('Service worker suspending - force keep alive');
     chrome.runtime.getPlatformInfo(() => {});
   });
   ```

---

## Capacity Planning

### Hardware Requirements

**Minimum Production Setup:**
- CPU: 2 cores
- RAM: 4GB
- Network: 10Mbps
- Concurrent Tests: 5
- Throughput: ~40 tests/min

**Recommended Production Setup:**
- CPU: 4 cores
- RAM: 8GB
- Network: 100Mbps
- Concurrent Tests: 10
- Throughput: ~80 tests/min

**High-Volume Setup:**
- CPU: 8+ cores
- RAM: 16GB+
- Network: 1Gbps
- Concurrent Tests: 20+
- Throughput: ~150 tests/min

### Scaling Guidelines

**Vertical Scaling (Single Server):**

| Cores | RAM | Max Concurrent | Throughput | Cost |
|-------|-----|----------------|------------|------|
| 2 | 4GB | 5 | 40/min | $ |
| 4 | 8GB | 10 | 80/min | $$ |
| 8 | 16GB | 20 | 150/min | $$$ |
| 16 | 32GB | 40 | 250/min | $$$$ |

**Horizontal Scaling (Multiple Servers):**

```
Load Balancer
    ├── Bridge Server 1 (10 concurrent)
    ├── Bridge Server 2 (10 concurrent)
    └── Bridge Server 3 (10 concurrent)
    = 30 total concurrent, ~240 tests/min
```

**When to Scale:**
- Queue backlog consistently >20 tests
- CPU usage >70% sustained
- Memory usage >80%
- Latency p95 >100ms

---

## Advanced Optimizations

### 1. WebSocket Compression (Use with Caution)

**Enable permessage-deflate:**

```javascript
const wss = new WebSocket.Server({
  server,
  perMessageDeflate: {
    zlibDeflateOptions: {
      chunkSize: 1024,
      memLevel: 7,
      level: 3  // Low compression for speed
    },
    zlibInflateOptions: {
      chunkSize: 10 * 1024
    },
    threshold: 1024  // Only compress messages >1KB
  }
});
```

**Trade-offs:**
- Reduces bandwidth by 30-50%
- Increases CPU usage by 10-20%
- Adds 2-5ms latency per message
- Only beneficial for high-bandwidth scenarios

### 2. Priority Queue with Heap

**Replace array sorting with heap:**

```javascript
// In test-orchestrator.js
const { Heap } = require('heap-js');

class TestOrchestrator {
  constructor(...) {
    // Replace testQueue array with heap
    this.testQueue = new Heap((a, b) => {
      const priorityOrder = { high: 0, normal: 1, low: 2 };
      return priorityOrder[this.tests.get(a).priority] -
             priorityOrder[this.tests.get(b).priority];
    });
  }

  queueTest(testId) {
    // O(log n) insertion instead of O(n log n) sort
    this.testQueue.push(testId);
    this.transitionState(testId, 'queued');
    this.processQueue();
  }

  processQueue() {
    while (this.testQueue.size() > 0 &&
           this.runningTests.size < this.config.maxConcurrentTests) {
      const testId = this.testQueue.pop();  // O(log n)
      this.executeTest(testId);
    }
  }
}
```

**Impact:** 10x faster queue operations for >100 queued tests

### 3. Event Bus Optimization

**Add event filtering and subscription management:**

```javascript
class EventBus {
  constructor() {
    this.listeners = new Map();  // event -> Set of listeners
    this.history = [];
    this.historyLimit = 1000;  // Circular buffer
  }

  on(event, handler, filter = null) {
    if (!this.listeners.has(event)) {
      this.listeners.set(event, new Set());
    }

    const wrappedHandler = filter
      ? (data) => filter(data) && handler(data)
      : handler;

    this.listeners.get(event).add(wrappedHandler);
    return () => this.off(event, wrappedHandler);  // Unsubscribe function
  }

  emit(event, data) {
    // Add to circular history
    this.history.push({ event, data, timestamp: Date.now() });
    if (this.history.length > this.historyLimit) {
      this.history.shift();
    }

    // Notify listeners (if any)
    const listeners = this.listeners.get(event);
    if (listeners) {
      listeners.forEach(handler => handler(data));
    }
  }
}
```

**Impact:** Prevents memory leaks from orphaned listeners

---

## Appendix: Configuration Templates

### Development Configuration

```json
{
  "server": { "port": 3000 },
  "connection": {
    "keepaliveInterval": 60000,
    "keepaliveTimeout": 15000,
    "batchInterval": 50,
    "useBinaryKeepalive": false
  },
  "orchestrator": {
    "maxConcurrentTests": 3,
    "testTimeout": 180000
  },
  "cleanup": {
    "enabled": true,
    "interval": 3600000,
    "maxTestAge": 7200000
  }
}
```

### Production Configuration

```json
{
  "server": { "port": 3000 },
  "connection": {
    "keepaliveInterval": 30000,
    "keepaliveTimeout": 10000,
    "batchInterval": 20,
    "useBinaryKeepalive": true
  },
  "orchestrator": {
    "maxConcurrentTests": 10,
    "testTimeout": 120000
  },
  "fallback": {
    "preferredExecutor": "extension",
    "maxFallbackAttempts": 2
  },
  "cleanup": {
    "enabled": true,
    "interval": 1800000,
    "maxTestAge": 3600000,
    "maxTestCount": 1000
  }
}
```

### High-Performance Configuration

```json
{
  "server": { "port": 3000 },
  "connection": {
    "keepaliveInterval": 30000,
    "keepaliveTimeout": 8000,
    "batchInterval": 15,
    "useBinaryKeepalive": true
  },
  "orchestrator": {
    "maxConcurrentTests": 20,
    "testTimeout": 90000
  },
  "fallback": {
    "preferredExecutor": "extension",
    "maxFallbackAttempts": 1
  },
  "cleanup": {
    "enabled": true,
    "interval": 900000,
    "maxTestAge": 1800000,
    "maxTestCount": 2000
  }
}
```

---

## Quick Reference Card

**Common Commands:**
```bash
# Run performance benchmark
node benchmark/performance-benchmark.js

# Run load test
node benchmark/load-test.js

# Check health
curl http://localhost:3000/api/health | jq

# Monitor memory
while true; do ps aux | grep server-enhanced; sleep 5; done
```

**Performance Targets:**
- Ping latency (p95): <50ms
- Test creation (p95): <100ms
- Extension test (p50): <2500ms
- MCP-Chrome test (p50): <5000ms
- Memory (server): <50MB steady state
- Success rate: >98%

**When in Doubt:**
1. Run benchmark
2. Check `/api/health`
3. Profile memory
4. Review configuration
5. Consult this guide

---

**Document Version:** 1.0
**Support:** See PERFORMANCE_ANALYSIS.md for detailed metrics and analysis
**Contributing:** Submit performance improvements via pull request with benchmark results
