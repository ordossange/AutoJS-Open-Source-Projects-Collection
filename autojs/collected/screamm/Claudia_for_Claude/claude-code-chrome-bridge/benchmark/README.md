# Chrome Bridge Performance Benchmark Suite

Comprehensive benchmarking and load testing tools for the Chrome Bridge system.

## Quick Start

```bash
# Install dependencies
npm install

# Run performance benchmark
npm run benchmark

# Run load test
npm run load-test

# Run all tests
npm run all
```

## Tools Overview

### 1. Performance Benchmark (`performance-benchmark.js`)

Measures key performance metrics across 6 test categories:

**Tests:**
1. **WebSocket Latency** - Ping roundtrip timing (100 samples)
2. **Message Throughput** - Messages per second capacity
3. **Test Creation** - Test submission and acknowledgment timing
4. **Memory Profiling** - Heap usage over 30 seconds
5. **Concurrency Testing** - Performance at 1, 2, 5, 10 concurrent connections
6. **Stress Testing** - System behavior under burst load

**Output:**
```
PERFORMANCE BENCHMARK RESULTS

LATENCY METRICS
  Ping Latency:
    p50: 75.23ms
    p95: 120.45ms
    p99: 180.67ms
    max: 250.12ms

THROUGHPUT METRICS
  Messages: 95.3 msg/sec

MEMORY METRICS
  Heap Usage:
    Average: 45.67 MB
    Peak:    78.23 MB
    Minimum: 38.45 MB

PERFORMANCE TARGETS
  Ping Latency (p95): 120.45ms / 50ms (241%) ✗ NEEDS WORK
  Test Creation (p95): 95.23ms / 100ms (95%) ✓ PASS
  Heap Memory (avg): 45.67MB / 50MB (91%) ✓ PASS
```

**Usage:**
```bash
# Basic benchmark
node performance-benchmark.js

# Save results to file
node performance-benchmark.js > benchmark-results.txt

# Compare before/after
node performance-benchmark.js > before.txt
# (make changes)
node performance-benchmark.js > after.txt
diff before.txt after.txt
```

### 2. Load Test (`load-test.js`)

Tests system behavior under various load conditions:

**Tests:**
1. **Concurrent Load** - Test 1, 5, 10, 20 concurrent connections
2. **Sustained Load** - 5 concurrent tests for 5 minutes
3. **Burst Load** - 100 tests submitted simultaneously
4. **Stress Test** - Resource exhaustion scenarios

**Output:**
```
CHROME BRIDGE LOAD TESTING SUITE

[1/4] Concurrent Load Test (1, 5, 10, 20 concurrent)...
  Testing 5 concurrent tests...
    ✓ Success rate: 95.2%
    ✓ Avg latency: 3456ms
    ✓ Throughput: 48.3 tests/sec

[2/4] Sustained Load Test (5 concurrent, 5 minutes)...
  ✓ Test completed:
    Duration: 300s
    Submitted: 150 tests
    Completed: 143 tests
    Success rate: 95.3%
    Throughput: 47.7 tests/sec

[3/4] Burst Load Test (100 tests at once)...
  ✓ Burst test results:
    Submitted: 100 tests in 2345ms
    Responses: 98 (98.0%)
    First response: 123ms
    Last response: 2189ms

[4/4] Stress Test (Resource exhaustion)...
  [4.1] Connection flood test (50 concurrent connections)...
    ✓ Established: 50/50 connections

  [4.2] Message flood test (1000 messages/sec)...
    ✓ Sent: 10234 messages (1023.4/sec)
    ✓ Received: 10198 messages (1019.8/sec)
```

**Usage:**
```bash
# Full load test suite
node load-test.js

# Individual test scenarios
# (edit load-test.js to comment out unwanted tests)
```

## Prerequisites

**Required:**
- Node.js 16+
- Chrome Bridge server running at `ws://localhost:3000`

**Installation:**
```bash
# From benchmark directory
npm install
```

## Configuration

Both tools connect to `ws://localhost:3000` by default.

To change server URL:

```javascript
// In performance-benchmark.js or load-test.js
const benchmark = new PerformanceBenchmark('ws://your-server:port');
```

## Performance Targets

These tools validate against the following targets:

| Metric | Target | Priority |
|--------|--------|----------|
| Ping Latency (p95) | <50ms | HIGH |
| Test Creation (p95) | <100ms | HIGH |
| Server Memory (avg) | <50MB | MEDIUM |
| Concurrent Tests | 10+ | MEDIUM |
| Success Rate | >98% | HIGH |

## Interpreting Results

### Latency Percentiles

- **p50 (median):** Half of operations complete faster than this
- **p95:** 95% of operations complete faster than this (key SLA metric)
- **p99:** 99% complete faster (catches outliers)
- **max:** Worst case observed

**Example:**
```
Ping Latency:
  p50: 75ms   ← Typical case
  p95: 120ms  ← 95% are this fast or faster
  p99: 180ms  ← Outliers
  max: 250ms  ← Worst case (likely network spike)
```

**Analysis:**
- Large gap between p95 and p99 → inconsistent performance
- Small gap → stable, predictable performance

### Throughput Metrics

**Messages/sec:** How many messages system can process
- Compare against expected load
- Identify if message processing is bottleneck

**Tests/min:** How many tests system can complete
- Measures end-to-end throughput
- Accounts for test execution time + overhead

### Memory Usage

**Average:** Steady-state memory consumption
**Peak:** Maximum observed (indicates potential leaks if growing)
**Minimum:** Baseline after GC

**Healthy Pattern:**
- Stable average over time
- Peak < 2x average
- Returns to baseline after load

**Unhealthy Pattern:**
- Rising average (memory leak)
- Peak >> average (poor GC)
- Never returns to baseline

### Success Rate

**>98%:** Excellent - system is stable
**95-98%:** Good - investigate occasional failures
**90-95%:** Concerning - systematic issues exist
**<90%:** Critical - major stability problems

## Common Issues

### Issue: Connection Refused

**Symptoms:**
```
Error: connect ECONNREFUSED 127.0.0.1:3000
```

**Solution:**
1. Ensure Chrome Bridge server is running:
   ```bash
   cd ../server
   npm start
   ```
2. Verify port in configuration

### Issue: Timeout Errors

**Symptoms:**
```
Error: Test submission timeout
```

**Solutions:**
1. Increase timeout in test configuration
2. Check server capacity (may be overloaded)
3. Verify network connectivity

### Issue: High Latency

**Symptoms:**
```
Ping Latency p95: 250ms (target: <50ms)
```

**Solutions:**
1. Check server CPU usage (may be saturated)
2. Enable binary keepalive in server config
3. Enable message batching
4. See PERFORMANCE_TUNING.md for detailed optimization

### Issue: Memory Leaks

**Symptoms:**
```
Memory growing over time:
  Sample 1: 45MB
  Sample 10: 78MB
  Sample 20: 112MB
```

**Solutions:**
1. Enable cleanup in server config
2. Check for orphaned event listeners
3. Verify test cleanup in extension
4. See PERFORMANCE_ANALYSIS.md section 1.2

## Integration with CI/CD

### GitHub Actions Example

```yaml
name: Performance Tests

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  benchmark:
    runs-on: ubuntu-latest

    steps:
    - uses: actions/checkout@v2

    - name: Setup Node.js
      uses: actions/setup-node@v2
      with:
        node-version: '18'

    - name: Install dependencies
      run: |
        cd server && npm install
        cd ../benchmark && npm install

    - name: Start server
      run: |
        cd server
        npm start &
        sleep 5

    - name: Run performance benchmark
      run: |
        cd benchmark
        npm run benchmark

    - name: Check performance targets
      run: |
        cd benchmark
        node performance-benchmark.js | tee results.txt
        # Parse results and fail if targets not met
        grep "NEEDS WORK" results.txt && exit 1 || exit 0
```

### Performance Regression Detection

```bash
#!/bin/bash
# regression-check.sh

# Run benchmark and save
npm run benchmark > current-results.txt

# Compare against baseline
if [ -f baseline-results.txt ]; then
  # Extract p95 latency
  BASELINE=$(grep "p95:" baseline-results.txt | head -1 | awk '{print $2}')
  CURRENT=$(grep "p95:" current-results.txt | head -1 | awk '{print $2}')

  # Remove 'ms' suffix
  BASELINE=${BASELINE%ms}
  CURRENT=${CURRENT%ms}

  # Calculate degradation
  THRESHOLD=110  # 10% degradation allowed

  PERCENT=$(echo "scale=2; ($CURRENT / $BASELINE) * 100" | bc)

  if (( $(echo "$PERCENT > $THRESHOLD" | bc -l) )); then
    echo "❌ Performance regression detected!"
    echo "   Baseline: ${BASELINE}ms"
    echo "   Current:  ${CURRENT}ms"
    echo "   Change:   ${PERCENT}%"
    exit 1
  else
    echo "✓ Performance within acceptable range"
    exit 0
  fi
else
  echo "No baseline found, creating..."
  cp current-results.txt baseline-results.txt
fi
```

## Benchmarking Best Practices

1. **Establish Baseline:**
   - Run benchmark on clean system
   - Save results as baseline
   - Compare all future runs against baseline

2. **Consistent Environment:**
   - Run on same hardware
   - Close unnecessary applications
   - Disable power saving modes
   - Use same server configuration

3. **Multiple Runs:**
   - Run benchmark 3-5 times
   - Look for consistency
   - Outliers may indicate environmental issues

4. **Progressive Testing:**
   - Start with performance benchmark
   - Then run load test if benchmark passes
   - Fix issues before proceeding to stress test

5. **Document Changes:**
   - Record configuration changes
   - Note hardware/environment changes
   - Track optimization attempts and results

## Advanced Usage

### Custom Test Scenarios

```javascript
// custom-benchmark.js
const PerformanceBenchmark = require('./performance-benchmark');

const benchmark = new PerformanceBenchmark('ws://localhost:3000');

// Run specific test
async function runCustomTest() {
  await benchmark.benchmarkWebSocketLatency();
  console.log('Latency results:', benchmark.results.latency.ping);
}

runCustomTest();
```

### Programmatic Integration

```javascript
const PerformanceBenchmark = require('./performance-benchmark');

async function validatePerformance() {
  const benchmark = new PerformanceBenchmark();

  await benchmark.benchmarkWebSocketLatency();

  const p95 = benchmark.results.latency.ping.p95;

  if (p95 > 50) {
    throw new Error(`Performance below target: ${p95}ms > 50ms`);
  }

  return { status: 'pass', latency: p95 };
}
```

## Troubleshooting

### Enable Debug Logging

```javascript
// In benchmark files, add at top:
const DEBUG = true;

function log(...args) {
  if (DEBUG) console.log('[DEBUG]', ...args);
}
```

### Increase Timeouts

```javascript
// In performance-benchmark.js
const ws = new WebSocket(this.serverUrl);

await new Promise((resolve, reject) => {
  const timeout = setTimeout(() => reject(new Error('Timeout')), 30000);  // Increase to 30s
  ws.on('open', () => {
    clearTimeout(timeout);
    resolve();
  });
});
```

### Network Debugging

```bash
# Monitor WebSocket traffic
sudo tcpdump -i lo -s 0 -A 'tcp port 3000'

# Check server logs
cd ../server
npm start | tee server.log
```

## Related Documentation

- **PERFORMANCE_ANALYSIS.md** - Detailed performance analysis and bottleneck identification
- **PERFORMANCE_TUNING.md** - Configuration and optimization guide
- **PERFORMANCE_OPTIMIZATION_SUMMARY.md** - Executive summary and roadmap

## Support

For issues or questions:
1. Review documentation above
2. Check server logs
3. Run benchmark with debug logging
4. Consult PERFORMANCE_TUNING.md troubleshooting section

---

**Version:** 1.0
**Last Updated:** 2025-10-10
