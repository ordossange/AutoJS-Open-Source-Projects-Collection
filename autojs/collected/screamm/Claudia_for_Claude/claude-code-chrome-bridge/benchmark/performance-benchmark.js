#!/usr/bin/env node

/**
 * Performance Benchmark Suite
 *
 * Comprehensive benchmarking for chrome-bridge system:
 * - WebSocket latency measurements
 * - Test execution timing
 * - Memory profiling
 * - Throughput testing
 * - Concurrency stress testing
 */

const WebSocket = require('ws');
const { performance } = require('perf_hooks');

class PerformanceBenchmark {
  constructor(serverUrl = 'ws://localhost:3000') {
    this.serverUrl = serverUrl;
    this.results = {
      latency: {
        ping: [],
        messageRoundtrip: [],
        testCreation: [],
        testCompletion: []
      },
      throughput: {
        messagesPerSecond: 0,
        testsPerMinute: 0
      },
      memory: {
        samples: []
      },
      errors: []
    };
  }

  /**
   * Run all benchmarks
   */
  async runAll() {
    console.log('═'.repeat(70));
    console.log('CHROME BRIDGE PERFORMANCE BENCHMARK SUITE');
    console.log('═'.repeat(70));
    console.log();

    try {
      console.log('[1/6] Testing WebSocket Connection...');
      await this.benchmarkWebSocketLatency();

      console.log('\n[2/6] Measuring Message Throughput...');
      await this.benchmarkMessageThroughput();

      console.log('\n[3/6] Testing Test Creation Performance...');
      await this.benchmarkTestCreation();

      console.log('\n[4/6] Profiling Memory Usage...');
      await this.benchmarkMemory();

      console.log('\n[5/6] Testing Concurrent Execution...');
      await this.benchmarkConcurrency();

      console.log('\n[6/6] Stress Testing...');
      await this.benchmarkStress();

      this.generateReport();

    } catch (error) {
      console.error('Benchmark failed:', error);
      this.results.errors.push({
        test: 'general',
        error: error.message,
        stack: error.stack
      });
    }
  }

  /**
   * Benchmark 1: WebSocket Latency
   */
  async benchmarkWebSocketLatency() {
    const samples = 100;
    const latencies = [];

    const ws = new WebSocket(this.serverUrl);

    await new Promise((resolve, reject) => {
      ws.on('open', resolve);
      ws.on('error', reject);
    });

    // Register as test client
    ws.send(JSON.stringify({
      type: 'register_claude_code',
      capabilities: { benchmark: true }
    }));

    // Wait for registration
    await new Promise(resolve => {
      ws.once('message', () => resolve());
    });

    console.log(`  Running ${samples} ping samples...`);

    for (let i = 0; i < samples; i++) {
      const start = performance.now();

      ws.send(JSON.stringify({ type: 'ping' }));

      await new Promise(resolve => {
        ws.once('message', () => {
          const end = performance.now();
          latencies.push(end - start);
          resolve();
        });
      });

      // Small delay between pings
      await this.sleep(10);
    }

    ws.close();

    const stats = this.calculateStats(latencies);
    this.results.latency.ping = stats;

    console.log(`  ✓ Ping latency: ${stats.p50.toFixed(2)}ms (p50), ${stats.p95.toFixed(2)}ms (p95)`);
  }

  /**
   * Benchmark 2: Message Throughput
   */
  async benchmarkMessageThroughput() {
    const duration = 10000; // 10 seconds
    let messageCount = 0;

    const ws = new WebSocket(this.serverUrl);

    await new Promise((resolve, reject) => {
      ws.on('open', resolve);
      ws.on('error', reject);
    });

    // Register
    ws.send(JSON.stringify({
      type: 'register_claude_code'
    }));

    await new Promise(resolve => {
      ws.once('message', () => resolve());
    });

    console.log(`  Sending messages for ${duration/1000} seconds...`);

    const startTime = Date.now();
    const endTime = startTime + duration;

    ws.on('message', () => {
      messageCount++;
    });

    while (Date.now() < endTime) {
      ws.send(JSON.stringify({
        type: 'ping'
      }));
      await this.sleep(10); // 100 msg/sec target
    }

    const actualDuration = (Date.now() - startTime) / 1000;
    const messagesPerSecond = messageCount / actualDuration;

    this.results.throughput.messagesPerSecond = messagesPerSecond;

    ws.close();

    console.log(`  ✓ Throughput: ${messagesPerSecond.toFixed(1)} messages/second`);
  }

  /**
   * Benchmark 3: Test Creation Performance
   */
  async benchmarkTestCreation() {
    const samples = 50;
    const creationTimes = [];

    const ws = new WebSocket(this.serverUrl);

    await new Promise((resolve, reject) => {
      ws.on('open', resolve);
      ws.on('error', reject);
    });

    ws.send(JSON.stringify({
      type: 'register_claude_code'
    }));

    await new Promise(resolve => {
      ws.once('message', () => resolve());
    });

    console.log(`  Creating ${samples} tests...`);

    for (let i = 0; i < samples; i++) {
      const start = performance.now();

      ws.send(JSON.stringify({
        type: 'start_test',
        url: 'https://example.com',
        description: `Benchmark test ${i}`,
        priority: 'normal'
      }));

      await new Promise(resolve => {
        ws.once('message', () => {
          const end = performance.now();
          creationTimes.push(end - start);
          resolve();
        });
      });

      await this.sleep(50); // Avoid overwhelming
    }

    ws.close();

    const stats = this.calculateStats(creationTimes);
    this.results.latency.testCreation = stats;

    console.log(`  ✓ Test creation: ${stats.p50.toFixed(2)}ms (p50), ${stats.p95.toFixed(2)}ms (p95)`);
  }

  /**
   * Benchmark 4: Memory Profiling
   */
  async benchmarkMemory() {
    const sampleInterval = 1000; // 1 second
    const duration = 30000; // 30 seconds
    const samples = [];

    console.log(`  Profiling memory for ${duration/1000} seconds...`);

    const startTime = Date.now();

    const interval = setInterval(() => {
      const memUsage = process.memoryUsage();
      samples.push({
        timestamp: Date.now() - startTime,
        heapUsed: memUsage.heapUsed / 1024 / 1024, // MB
        heapTotal: memUsage.heapTotal / 1024 / 1024,
        external: memUsage.external / 1024 / 1024,
        rss: memUsage.rss / 1024 / 1024
      });
    }, sampleInterval);

    // Simulate activity
    const ws = new WebSocket(this.serverUrl);
    await new Promise(resolve => ws.on('open', resolve));

    // Create some tests
    for (let i = 0; i < 10; i++) {
      ws.send(JSON.stringify({
        type: 'start_test',
        url: 'https://example.com',
        description: `Memory test ${i}`
      }));
      await this.sleep(1000);
    }

    await this.sleep(duration - 10000);

    clearInterval(interval);
    ws.close();

    this.results.memory.samples = samples;

    const avgHeap = samples.reduce((sum, s) => sum + s.heapUsed, 0) / samples.length;
    const maxHeap = Math.max(...samples.map(s => s.heapUsed));

    console.log(`  ✓ Memory: ${avgHeap.toFixed(2)}MB average, ${maxHeap.toFixed(2)}MB peak`);
  }

  /**
   * Benchmark 5: Concurrent Test Execution
   */
  async benchmarkConcurrency() {
    const concurrentLevels = [1, 2, 5, 10];

    for (const level of concurrentLevels) {
      console.log(`  Testing ${level} concurrent connections...`);

      const connections = [];
      const startTime = performance.now();

      // Create concurrent connections
      for (let i = 0; i < level; i++) {
        const ws = new WebSocket(this.serverUrl);
        connections.push(ws);

        await new Promise(resolve => ws.on('open', resolve));

        ws.send(JSON.stringify({
          type: 'register_claude_code',
          metadata: { connectionId: i }
        }));
      }

      // Wait for all registrations
      await Promise.all(connections.map(ws =>
        new Promise(resolve => ws.once('message', resolve))
      ));

      const setupTime = performance.now() - startTime;

      // Send pings from all
      const pingStart = performance.now();
      await Promise.all(connections.map(ws =>
        new Promise(resolve => {
          ws.send(JSON.stringify({ type: 'ping' }));
          ws.once('message', resolve);
        })
      ));
      const pingTime = performance.now() - pingStart;

      // Cleanup
      connections.forEach(ws => ws.close());

      console.log(`    ✓ ${level} connections: ${setupTime.toFixed(2)}ms setup, ${pingTime.toFixed(2)}ms ping`);
    }
  }

  /**
   * Benchmark 6: Stress Testing
   */
  async benchmarkStress() {
    const testBatch = 100;

    console.log(`  Submitting ${testBatch} tests simultaneously...`);

    const ws = new WebSocket(this.serverUrl);
    await new Promise(resolve => ws.on('open', resolve));

    ws.send(JSON.stringify({ type: 'register_claude_code' }));
    await new Promise(resolve => ws.once('message', resolve));

    const startTime = performance.now();

    // Submit all tests rapidly
    const submissions = [];
    for (let i = 0; i < testBatch; i++) {
      const submitStart = performance.now();
      ws.send(JSON.stringify({
        type: 'start_test',
        url: 'https://example.com',
        description: `Stress test ${i}`,
        priority: i < 10 ? 'high' : 'normal'
      }));

      submissions.push(
        new Promise(resolve => {
          ws.once('message', () => {
            resolve(performance.now() - submitStart);
          });
        })
      );

      // No delay - flood the server
    }

    const responseTimes = await Promise.all(submissions);
    const totalTime = performance.now() - startTime;

    const stats = this.calculateStats(responseTimes);

    console.log(`    ✓ ${testBatch} tests in ${totalTime.toFixed(0)}ms`);
    console.log(`    ✓ Response time: ${stats.p50.toFixed(2)}ms (p50), ${stats.p95.toFixed(2)}ms (p95)`);

    ws.close();
  }

  /**
   * Calculate statistics from samples
   */
  calculateStats(samples) {
    if (samples.length === 0) {
      return { min: 0, max: 0, mean: 0, median: 0, p50: 0, p95: 0, p99: 0 };
    }

    const sorted = [...samples].sort((a, b) => a - b);
    const sum = sorted.reduce((a, b) => a + b, 0);

    return {
      min: sorted[0],
      max: sorted[sorted.length - 1],
      mean: sum / sorted.length,
      median: sorted[Math.floor(sorted.length / 2)],
      p50: sorted[Math.floor(sorted.length * 0.5)],
      p95: sorted[Math.floor(sorted.length * 0.95)],
      p99: sorted[Math.floor(sorted.length * 0.99)]
    };
  }

  /**
   * Generate performance report
   */
  generateReport() {
    console.log('\n' + '═'.repeat(70));
    console.log('PERFORMANCE BENCHMARK RESULTS');
    console.log('═'.repeat(70));

    console.log('\n📊 LATENCY METRICS');
    console.log('─'.repeat(70));

    if (this.results.latency.ping.mean) {
      const p = this.results.latency.ping;
      console.log(`  Ping Latency:`);
      console.log(`    p50: ${p.p50.toFixed(2)}ms`);
      console.log(`    p95: ${p.p95.toFixed(2)}ms`);
      console.log(`    p99: ${p.p99.toFixed(2)}ms`);
      console.log(`    max: ${p.max.toFixed(2)}ms`);
    }

    if (this.results.latency.testCreation.mean) {
      const t = this.results.latency.testCreation;
      console.log(`\n  Test Creation:`);
      console.log(`    p50: ${t.p50.toFixed(2)}ms`);
      console.log(`    p95: ${t.p95.toFixed(2)}ms`);
      console.log(`    p99: ${t.p99.toFixed(2)}ms`);
    }

    console.log('\n⚡ THROUGHPUT METRICS');
    console.log('─'.repeat(70));
    console.log(`  Messages: ${this.results.throughput.messagesPerSecond.toFixed(1)} msg/sec`);

    if (this.results.memory.samples.length > 0) {
      console.log('\n💾 MEMORY METRICS');
      console.log('─'.repeat(70));

      const samples = this.results.memory.samples;
      const avgHeap = samples.reduce((sum, s) => sum + s.heapUsed, 0) / samples.length;
      const maxHeap = Math.max(...samples.map(s => s.heapUsed));
      const minHeap = Math.min(...samples.map(s => s.heapUsed));

      console.log(`  Heap Usage:`);
      console.log(`    Average: ${avgHeap.toFixed(2)} MB`);
      console.log(`    Peak:    ${maxHeap.toFixed(2)} MB`);
      console.log(`    Minimum: ${minHeap.toFixed(2)} MB`);
    }

    console.log('\n🎯 PERFORMANCE TARGETS');
    console.log('─'.repeat(70));

    const targets = {
      'Ping Latency (p95)': {
        current: this.results.latency.ping.p95,
        target: 50,
        unit: 'ms'
      },
      'Test Creation (p95)': {
        current: this.results.latency.testCreation.p95,
        target: 100,
        unit: 'ms'
      },
      'Heap Memory (avg)': {
        current: this.results.memory.samples.length > 0 ?
          this.results.memory.samples.reduce((sum, s) => sum + s.heapUsed, 0) / this.results.memory.samples.length :
          0,
        target: 50,
        unit: 'MB'
      }
    };

    Object.entries(targets).forEach(([name, data]) => {
      if (data.current > 0) {
        const status = data.current <= data.target ? '✓ PASS' : '✗ NEEDS WORK';
        const percentage = ((data.current / data.target) * 100).toFixed(0);
        console.log(`  ${name}: ${data.current.toFixed(2)}${data.unit} / ${data.target}${data.unit} (${percentage}%) ${status}`);
      }
    });

    if (this.results.errors.length > 0) {
      console.log('\n❌ ERRORS');
      console.log('─'.repeat(70));
      this.results.errors.forEach((err, i) => {
        console.log(`  ${i + 1}. ${err.test}: ${err.error}`);
      });
    }

    console.log('\n' + '═'.repeat(70));
    console.log('Benchmark completed successfully!');
    console.log('═'.repeat(70));
  }

  /**
   * Utility: Sleep
   */
  sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
  }
}

// Run if executed directly
if (require.main === module) {
  const benchmark = new PerformanceBenchmark();

  benchmark.runAll()
    .then(() => {
      console.log('\nBenchmark suite completed.');
      process.exit(0);
    })
    .catch(error => {
      console.error('Benchmark failed:', error);
      process.exit(1);
    });
}

module.exports = PerformanceBenchmark;
