import { describe, it, expect, beforeEach, afterEach, jest } from '@jest/globals';
import { BridgeClient } from '../../../mcp-server/client.js';
import { MockWebSocket, waitForWebSocketState } from '../../helpers/mock-websocket.js';
import { assertions, waitFor, sleep } from '../../helpers/assertions.js';

describe('BridgeClient', () => {
  let client;
  let mockWs;

  beforeEach(() => {
    // Mock WebSocket globally
    global.WebSocket = jest.fn((url) => {
      mockWs = new MockWebSocket(url);
      return mockWs;
    });

    client = new BridgeClient('ws://test:3000');
  });

  afterEach(() => {
    if (client) {
      client.disconnect();
    }
    delete global.WebSocket;
  });

  describe('Connection Management', () => {
    it('should connect to server successfully', async () => {
      const connectionPromise = client.connect();

      // Simulate server registration response
      setTimeout(() => {
        mockWs.simulateMessage({
          type: 'registered',
          role: 'claude_code',
          message: 'Successfully registered'
        });
      }, 50);

      await connectionPromise;

      expect(client.connected).toBe(true);
      expect(mockWs.readyState).toBe(MockWebSocket.OPEN);

      // Verify registration message was sent
      const messages = mockWs.getAllMessages();
      expect(messages).toContainEqual({
        type: 'register_claude_code'
      });
    });

    it('should handle connection errors', async () => {
      const connectionPromise = client.connect();

      // Simulate connection error
      setTimeout(() => {
        mockWs.simulateError(new Error('Connection failed'));
      }, 10);

      await expect(connectionPromise).rejects.toThrow('Connection failed');
      expect(client.connected).toBe(false);
    });

    it('should timeout if registration takes too long', async () => {
      const connectionPromise = client.connect();

      // Don't send registration response - let it timeout
      await expect(connectionPromise).rejects.toThrow('Connection timeout');
    });

    it('should disconnect cleanly', async () => {
      await client.connect();
      mockWs.simulateMessage({
        type: 'registered',
        role: 'claude_code'
      });

      client.disconnect();

      await waitFor(() => mockWs.readyState === MockWebSocket.CLOSED, 1000);
      expect(client.connected).toBe(false);
    });

    it('should handle reconnection', async () => {
      // First connection
      const promise1 = client.connect();
      mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
      await promise1;

      expect(client.connected).toBe(true);

      // Disconnect
      client.disconnect();
      await sleep(100);

      // Reconnect
      const promise2 = client.connect();
      mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
      await promise2;

      expect(client.connected).toBe(true);
    });
  });

  describe('Test Management', () => {
    beforeEach(async () => {
      const promise = client.connect();
      mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
      await promise;
    });

    it('should start a test', async () => {
      const testPromise = client.startTest(
        'https://example.com',
        [{ type: 'click', selector: '#button' }],
        'Test description'
      );

      // Simulate server response
      setTimeout(() => {
        mockWs.simulateMessage({
          type: 'test_created',
          testId: 'test-123',
          message: 'Test created'
        });
      }, 50);

      const testId = await testPromise;

      expect(testId).toBe('test-123');

      // Verify test creation message
      const messages = mockWs.getAllMessages();
      const createMessage = messages.find(m => m.type === 'start_test');
      expect(createMessage).toBeDefined();
      expect(createMessage.url).toBe('https://example.com');
      expect(createMessage.actions).toHaveLength(1);
      expect(createMessage.description).toBe('Test description');
    });

    it('should wait for test results', async () => {
      const resultsPromise = client.waitForResults('test-123', 5000);

      // Simulate results after delay
      setTimeout(() => {
        mockWs.simulateMessage({
          type: 'test_completed',
          testId: 'test-123',
          results: {
            logs: [],
            errors: [],
            network: []
          }
        });
      }, 100);

      const results = await resultsPromise;

      assertions.expectValidResults(results);
      expect(results.logs).toEqual([]);
      expect(results.errors).toEqual([]);
    });

    it('should timeout waiting for results', async () => {
      const resultsPromise = client.waitForResults('test-123', 500);

      // Don't send results - let it timeout
      await expect(resultsPromise).rejects.toThrow('Timeout waiting for results');
    });

    it('should get test status', async () => {
      const statusPromise = client.getTestStatus('test-123');

      setTimeout(() => {
        mockWs.simulateMessage({
          type: 'test_data',
          test: {
            testId: 'test-123',
            url: 'https://example.com',
            status: 'pending',
            actions: [],
            timestamp: new Date().toISOString()
          }
        });
      }, 50);

      const test = await statusPromise;

      assertions.expectValidTest(test);
      expect(test.testId).toBe('test-123');
      expect(test.url).toBe('https://example.com');
    });

    it('should handle test not found error', async () => {
      const statusPromise = client.getTestStatus('nonexistent');

      setTimeout(() => {
        mockWs.simulateMessage({
          type: 'error',
          message: 'Test nonexistent not found'
        });
      }, 50);

      await expect(statusPromise).rejects.toThrow('Test nonexistent not found');
    });
  });

  describe('Message Handling', () => {
    beforeEach(async () => {
      const promise = client.connect();
      mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
      await promise;
    });

    it('should handle incoming messages', () => {
      const handler = jest.fn();
      client.on('test_completed', handler);

      mockWs.simulateMessage({
        type: 'test_completed',
        testId: 'test-123',
        results: {}
      });

      expect(handler).toHaveBeenCalledWith(expect.objectContaining({
        type: 'test_completed',
        testId: 'test-123'
      }));
    });

    it('should support one-time handlers', () => {
      const handler = jest.fn();
      client.once('test_completed', handler);

      mockWs.simulateMessage({ type: 'test_completed', testId: 'test-1' });
      mockWs.simulateMessage({ type: 'test_completed', testId: 'test-2' });

      expect(handler).toHaveBeenCalledTimes(1);
    });

    it('should remove handlers', () => {
      const handler = jest.fn();
      client.on('test_completed', handler);

      mockWs.simulateMessage({ type: 'test_completed' });
      expect(handler).toHaveBeenCalledTimes(1);

      client.off('test_completed', handler);

      mockWs.simulateMessage({ type: 'test_completed' });
      expect(handler).toHaveBeenCalledTimes(1); // Not called again
    });

    it('should send messages to server', () => {
      client.send({ type: 'custom_message', data: 'test' });

      const messages = mockWs.getAllMessages();
      const customMessage = messages.find(m => m.type === 'custom_message');

      expect(customMessage).toBeDefined();
      expect(customMessage.data).toBe('test');
    });

    it('should throw error when sending with closed connection', () => {
      client.disconnect();

      expect(() => {
        client.send({ type: 'test' });
      }).toThrow('WebSocket not connected');
    });
  });

  describe('Result Formatting', () => {
    it('should format results with errors', () => {
      const results = {
        errors: [
          { message: 'Error 1', stack: 'stack trace' },
          { message: 'Error 2' }
        ],
        logs: [],
        network: []
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('ERRORS');
      expect(formatted).toContain('Error 1');
      expect(formatted).toContain('Error 2');
    });

    it('should format results with console logs', () => {
      const results = {
        errors: [],
        logs: [
          { type: 'log', message: 'Log message' },
          { type: 'warn', message: 'Warning message' }
        ],
        network: []
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('CONSOLE LOGS');
      expect(formatted).toContain('Log message');
      expect(formatted).toContain('Warning message');
    });

    it('should format results with network issues', () => {
      const results = {
        errors: [],
        logs: [],
        network: [
          { url: 'https://api.example.com/test', status: 404 },
          { url: 'https://api.example.com/data', status: 500 }
        ]
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('NETWORK ISSUES');
      expect(formatted).toContain('404');
      expect(formatted).toContain('500');
    });

    it('should format raw text results', () => {
      const results = {
        rawText: 'Custom formatted results from extension'
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('Custom formatted results');
    });

    it('should show success summary with no issues', () => {
      const results = {
        errors: [],
        logs: [],
        network: []
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('Test passed with no critical issues');
    });

    it('should show issue summary with problems', () => {
      const results = {
        errors: [{ message: 'Error' }],
        logs: [],
        network: [{ url: 'test', status: 500 }]
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('1 errors and 1 network issues');
    });

    it('should truncate long log lists', () => {
      const results = {
        errors: [],
        logs: Array(30).fill({ type: 'log', message: 'Log entry' }),
        network: []
      };

      const formatted = client.formatResults(results);

      expect(formatted).toContain('and 10 more');
    });
  });

  describe('Edge Cases', () => {
    it('should handle malformed messages gracefully', async () => {
      const promise = client.connect();
      mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
      await promise;

      // Simulate malformed message
      mockWs.emit('message', { data: 'invalid json{' });

      // Should not crash - error is logged
      expect(client.connected).toBe(true);
    });

    it('should handle rapid connect/disconnect cycles', async () => {
      for (let i = 0; i < 5; i++) {
        const promise = client.connect();
        mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
        await promise;

        client.disconnect();
        await sleep(50);
      }

      expect(client.connected).toBe(false);
    });

    it('should handle concurrent test operations', async () => {
      const promise = client.connect();
      mockWs.simulateMessage({ type: 'registered', role: 'claude_code' });
      await promise;

      // Start multiple tests concurrently
      const promises = [
        client.startTest('https://test1.com', [], 'Test 1'),
        client.startTest('https://test2.com', [], 'Test 2'),
        client.startTest('https://test3.com', [], 'Test 3')
      ];

      // Respond to all
      setTimeout(() => {
        mockWs.simulateMessage({ type: 'test_created', testId: 'test-1' });
        mockWs.simulateMessage({ type: 'test_created', testId: 'test-2' });
        mockWs.simulateMessage({ type: 'test_created', testId: 'test-3' });
      }, 50);

      const testIds = await Promise.all(promises);

      expect(testIds).toHaveLength(3);
      expect(testIds).toContain('test-1');
      expect(testIds).toContain('test-2');
      expect(testIds).toContain('test-3');
    });
  });
});
