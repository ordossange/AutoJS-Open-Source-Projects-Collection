import WebSocket from 'ws';

/**
 * WebSocket client for communicating with Bridge Server
 */
export class BridgeClient {
    constructor(serverUrl = 'ws://localhost:3000') {
        this.serverUrl = serverUrl;
        this.ws = null;
        this.connected = false;
        this.messageHandlers = new Map();
        this.pendingTests = new Map();
    }

    /**
     * Connect to bridge server
     */
    async connect() {
        if (this.connected && this.ws?.readyState === WebSocket.OPEN) {
            return true;
        }

        return new Promise((resolve, reject) => {
            console.error(`Connecting to bridge server: ${this.serverUrl}`);

            this.ws = new WebSocket(this.serverUrl);

            this.ws.on('open', () => {
                console.error('✓ Connected to bridge server');

                // Register as Claude Code client
                this.send({
                    type: 'register_claude_code'
                });
            });

            this.ws.on('message', (data) => {
                try {
                    const message = JSON.parse(data.toString());
                    this.handleMessage(message);
                } catch (error) {
                    console.error('Error parsing message:', error);
                }
            });

            this.ws.on('error', (error) => {
                console.error('WebSocket error:', error.message);
                reject(error);
            });

            this.ws.on('close', () => {
                console.error('Disconnected from bridge server');
                this.connected = false;
            });

            // Wait for registration confirmation
            this.once('registered', (data) => {
                if (data.role === 'claude_code') {
                    console.error('✓ Registered as Claude Code client');
                    this.connected = true;
                    resolve(true);
                } else {
                    reject(new Error('Failed to register with bridge server'));
                }
            });

            // Timeout after 10 seconds
            setTimeout(() => {
                if (!this.connected) {
                    reject(new Error('Connection timeout'));
                }
            }, 10000);
        });
    }

    /**
     * Disconnect from bridge server
     */
    disconnect() {
        if (this.ws) {
            this.ws.close();
            this.ws = null;
            this.connected = false;
        }
    }

    /**
     * Create a new test
     */
    async startTest(url, actions = [], description = 'Browser Test') {
        if (!this.connected) {
            throw new Error('Not connected to bridge server');
        }

        return new Promise((resolve, reject) => {
            // Send test creation request
            this.send({
                type: 'start_test',
                url,
                actions,
                description
            });

            // Wait for test_created response
            this.once('test_created', (data) => {
                const testId = data.testId;
                console.error(`✓ Test created: ${testId}`);
                console.error(`  URL: ${url}`);
                console.error(`  Actions: ${actions.length} steps`);
                console.error(`\n📋 Instructions:`);
                console.error(`  1. Open http://localhost:3000 in browser`);
                console.error(`  2. Use Claude for Chrome to execute the test`);
                console.error(`  3. Results will be returned automatically\n`);

                resolve(testId);
            });

            // Timeout after 5 seconds
            setTimeout(() => {
                reject(new Error('Timeout waiting for test creation'));
            }, 5000);
        });
    }

    /**
     * Wait for test results
     */
    async waitForResults(testId, timeout = 300000) {
        if (!this.connected) {
            throw new Error('Not connected to bridge server');
        }

        console.error(`⏳ Waiting for results (timeout: ${timeout / 1000}s)...`);

        return new Promise((resolve, reject) => {
            // Set up result handler
            const handler = (data) => {
                if (data.testId === testId) {
                    console.error('✓ Test results received!');
                    this.off('test_completed', handler);
                    resolve(data.results);
                }
            };

            this.on('test_completed', handler);

            // Timeout
            setTimeout(() => {
                this.off('test_completed', handler);
                reject(new Error(`Timeout waiting for results (${timeout}ms)`));
            }, timeout);
        });
    }

    /**
     * Get test status
     */
    async getTestStatus(testId) {
        if (!this.connected) {
            throw new Error('Not connected to bridge server');
        }

        this.send({
            type: 'get_test',
            testId
        });

        return new Promise((resolve, reject) => {
            this.once('test_data', (data) => {
                resolve(data.test);
            });

            this.once('error', (data) => {
                reject(new Error(data.message));
            });

            setTimeout(() => {
                reject(new Error('Timeout getting test status'));
            }, 5000);
        });
    }

    /**
     * Send message to server
     */
    send(message) {
        if (this.ws?.readyState === WebSocket.OPEN) {
            this.ws.send(JSON.stringify(message));
        } else {
            throw new Error('WebSocket not connected');
        }
    }

    /**
     * Handle incoming message
     */
    handleMessage(message) {
        const { type } = message;

        // Emit to registered handlers
        const handlers = this.messageHandlers.get(type);
        if (handlers) {
            handlers.forEach(handler => handler(message));
        }
    }

    /**
     * Register message handler
     */
    on(type, handler) {
        if (!this.messageHandlers.has(type)) {
            this.messageHandlers.set(type, []);
        }
        this.messageHandlers.get(type).push(handler);
    }

    /**
     * Register one-time message handler
     */
    once(type, handler) {
        const wrappedHandler = (data) => {
            handler(data);
            this.off(type, wrappedHandler);
        };
        this.on(type, wrappedHandler);
    }

    /**
     * Remove message handler
     */
    off(type, handler) {
        const handlers = this.messageHandlers.get(type);
        if (handlers) {
            const index = handlers.indexOf(handler);
            if (index > -1) {
                handlers.splice(index, 1);
            }
        }
    }

    /**
     * Format results for display
     */
    formatResults(results) {
        const lines = [];
        lines.push('═'.repeat(70));
        lines.push('TEST RESULTS');
        lines.push('═'.repeat(70));

        // Check for raw text
        if (results.rawText) {
            lines.push('\n' + results.rawText);
            return lines.join('\n');
        }

        // Errors
        if (results.errors && results.errors.length > 0) {
            lines.push('\n❌ ERRORS:');
            lines.push('─'.repeat(70));
            results.errors.forEach((error, i) => {
                lines.push(`\nError ${i + 1}:`);
                lines.push(`  ${error.message || error}`);
            });
        }

        // Console logs
        if (results.logs && results.logs.length > 0) {
            lines.push('\n📝 CONSOLE LOGS:');
            lines.push('─'.repeat(70));
            results.logs.slice(0, 20).forEach(log => {
                lines.push(`  [${log.type || 'log'}] ${log.message || log}`);
            });
            if (results.logs.length > 20) {
                lines.push(`  ... and ${results.logs.length - 20} more`);
            }
        }

        // Network issues
        if (results.network) {
            const failed = results.network.filter(r => r.status >= 400);
            if (failed.length > 0) {
                lines.push('\n🌐 NETWORK ISSUES:');
                lines.push('─'.repeat(70));
                failed.forEach(req => {
                    lines.push(`  ${req.status} - ${req.url}`);
                });
            }
        }

        // Summary
        lines.push('\n' + '═'.repeat(70));
        const errorCount = results.errors?.length || 0;
        const networkIssues = results.network?.filter(r => r.status >= 400).length || 0;

        lines.push(`Errors: ${errorCount} | Network Issues: ${networkIssues}`);

        if (errorCount === 0 && networkIssues === 0) {
            lines.push('\n✅ Test passed with no critical issues!');
        } else {
            lines.push(`\n⚠️  Test completed with ${errorCount} errors and ${networkIssues} network issues`);
        }

        lines.push('═'.repeat(70));

        return lines.join('\n');
    }
}
