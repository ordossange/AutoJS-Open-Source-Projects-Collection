import { BridgeClient } from './client.js';
import { McpChromeIntegration } from './mcp-chrome-integration.js';
import { RecoveryManager } from './recovery-manager.js';

/**
 * Enhanced Bridge Client
 *
 * Unified execution client supporting dual-mode operation:
 * - Primary: Extension-based execution via WebSocket bridge
 * - Fallback: Direct browser automation via mcp-chrome/Puppeteer
 *
 * Implements automatic path selection, health checking, and intelligent recovery.
 */
export class EnhancedBridgeClient {
    constructor(serverUrl = 'ws://localhost:3000') {
        this.extensionClient = new BridgeClient(serverUrl);
        this.mcpChrome = new McpChromeIntegration();
        this.recovery = new RecoveryManager();

        this.preferredPath = 'extension'; // 'extension' or 'mcp-chrome' or 'auto'
        this.lastHealthCheck = null;
        this.healthCheckInterval = 30000; // 30 seconds
        this.forceMode = null; // Can be set to override path selection
    }

    /**
     * Execute test with automatic path selection
     */
    async executeTest(url, actions = [], description = 'Browser Test', timeout = 300000) {
        const testId = `test_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`;
        let attemptCount = 0;
        let lastError = null;
        let executionPath = this.determineInitialPath();

        console.error(`[Enhanced Bridge] Starting test: ${testId}`);
        console.error(`[Enhanced Bridge] Initial execution path: ${executionPath}`);

        while (attemptCount < this.recovery.retryConfig.maxRetries + 1) {
            try {
                console.error(`[Enhanced Bridge] Attempt ${attemptCount + 1} via ${executionPath}...`);

                // Record attempt
                this.recovery.recordAttempt(testId, {
                    attemptNumber: attemptCount + 1,
                    executionPath,
                    url,
                    actionsCount: actions.length
                });

                // Execute based on path
                let result;
                if (executionPath === 'extension') {
                    result = await this.executeViaExtension(url, actions, description, timeout);
                } else {
                    result = await this.executeViaMcpChrome(url, actions, description, timeout);
                }

                // Success - record and return
                this.recovery.recordAttempt(testId, {
                    attemptNumber: attemptCount + 1,
                    executionPath,
                    success: true,
                    url,
                    actionsCount: actions.length
                });

                console.error(`[Enhanced Bridge] ✓ Test completed successfully via ${executionPath}`);

                return {
                    testId,
                    success: true,
                    executionPath,
                    attempts: attemptCount + 1,
                    ...result
                };

            } catch (error) {
                lastError = error;
                console.error(`[Enhanced Bridge] ✗ Attempt ${attemptCount + 1} failed:`, error.message);

                // Record failed attempt
                this.recovery.recordAttempt(testId, {
                    attemptNumber: attemptCount + 1,
                    executionPath,
                    success: false,
                    error: error.message,
                    errorClassification: this.recovery.classifyError(error),
                    url,
                    actionsCount: actions.length
                });

                // Determine recovery strategy
                const strategy = this.recovery.determineStrategy(
                    error,
                    attemptCount,
                    executionPath
                );

                console.error(`[Enhanced Bridge] Recovery strategy: ${strategy.strategy}`);

                // Execute recovery
                const recoveryResult = await this.recovery.executeRecovery(strategy, {
                    currentPath: executionPath,
                    timeout,
                    attemptCount,
                    testId
                });

                if (recoveryResult.action === 'fail') {
                    // No recovery possible
                    throw new Error(
                        `Test failed after ${attemptCount + 1} attempts: ${recoveryResult.reason}\n` +
                        `Last error: ${lastError.message}`
                    );
                }

                if (recoveryResult.action === 'fallback') {
                    // Switch to fallback path
                    executionPath = recoveryResult.executionPath;
                    console.error(`[Enhanced Bridge] Switching to ${executionPath} path`);
                }

                if (recoveryResult.action === 'retry') {
                    // Adjust timeout if recommended
                    if (recoveryResult.adjustedTimeout) {
                        timeout = recoveryResult.adjustedTimeout;
                        console.error(`[Enhanced Bridge] Adjusted timeout to ${timeout}ms`);
                    }
                }

                attemptCount++;
            }
        }

        // If we get here, all attempts failed
        throw new Error(
            `Test failed after ${attemptCount} attempts. Last error: ${lastError?.message || 'Unknown'}`
        );
    }

    /**
     * Execute test via extension path
     */
    async executeViaExtension(url, actions, description, timeout) {
        // Ensure connected
        if (!this.extensionClient.connected) {
            await this.extensionClient.connect();
        }

        // Create test
        const testId = await this.extensionClient.startTest(url, actions, description);

        // Wait for results
        const results = await this.extensionClient.waitForResults(testId, timeout);

        // Format results
        const formatted = this.extensionClient.formatResults(results);

        return {
            testId,
            results,
            formatted,
            executionPath: 'extension'
        };
    }

    /**
     * Execute test via mcp-chrome path
     */
    async executeViaMcpChrome(url, actions, description, timeout) {
        // Ensure initialized
        if (!this.mcpChrome.isInitialized) {
            await this.mcpChrome.initialize();
        }

        // Execute test
        const result = await this.mcpChrome.executeTest(url, actions, description, timeout);

        if (!result.success) {
            throw new Error(result.error || 'MCP Chrome execution failed');
        }

        // Format results (compatible with extension format)
        const formatted = this.formatMcpChromeResults(result.results);

        return {
            results: result.results,
            formatted,
            executionPath: 'mcp-chrome'
        };
    }

    /**
     * Format mcp-chrome results to match extension format
     */
    formatMcpChromeResults(results) {
        const lines = [];
        lines.push('═'.repeat(70));
        lines.push('TEST RESULTS (via MCP Chrome)');
        lines.push('═'.repeat(70));

        // Page info
        if (results.title || results.url) {
            lines.push('\n📄 PAGE INFORMATION:');
            lines.push('─'.repeat(70));
            if (results.title) lines.push(`  Title: ${results.title}`);
            if (results.url) lines.push(`  URL: ${results.url}`);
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
        if (results.network && results.network.length > 0) {
            lines.push('\n🌐 NETWORK ISSUES:');
            lines.push('─'.repeat(70));
            results.network.forEach(req => {
                lines.push(`  ${req.status || 'FAILED'} - ${req.url}`);
                if (req.error) lines.push(`    Error: ${req.error}`);
            });
        }

        // Performance metrics
        if (results.metrics) {
            lines.push('\n⚡ PERFORMANCE:');
            lines.push('─'.repeat(70));
            if (results.metrics.domContentLoaded) {
                lines.push(`  DOM Content Loaded: ${results.metrics.domContentLoaded}ms`);
            }
            if (results.metrics.loadComplete) {
                lines.push(`  Page Load Complete: ${results.metrics.loadComplete}ms`);
            }
            if (results.metrics.firstPaint) {
                lines.push(`  First Contentful Paint: ${results.metrics.firstPaint.toFixed(2)}ms`);
            }
        }

        // Summary
        lines.push('\n' + '═'.repeat(70));
        const errorCount = results.errors?.length || 0;
        const networkIssues = results.network?.length || 0;

        lines.push(`Errors: ${errorCount} | Network Issues: ${networkIssues}`);

        if (errorCount === 0 && networkIssues === 0) {
            lines.push('\n✅ Test passed with no critical issues!');
        } else {
            lines.push(`\n⚠️  Test completed with ${errorCount} errors and ${networkIssues} network issues`);
        }

        lines.push('═'.repeat(70));

        return lines.join('\n');
    }

    /**
     * Determine initial execution path
     */
    determineInitialPath() {
        // Force mode overrides everything
        if (this.forceMode) {
            return this.forceMode;
        }

        // Check preference
        if (this.preferredPath === 'auto') {
            return this.selectPathByAvailability();
        }

        return this.preferredPath;
    }

    /**
     * Select path based on availability
     */
    selectPathByAvailability() {
        // Check if we have recent health check
        if (this.lastHealthCheck) {
            const age = Date.now() - this.lastHealthCheck.timestamp;
            if (age < this.healthCheckInterval) {
                return this.lastHealthCheck.recommendedPath;
            }
        }

        // Default to extension if no health check
        return 'extension';
    }

    /**
     * Check availability of both paths
     */
    async checkAvailability() {
        const result = {
            timestamp: Date.now(),
            extension: { available: false, latency: null },
            mcpChrome: { available: false, latency: null },
            recommendedPath: 'extension'
        };

        // Check extension
        try {
            const startTime = Date.now();
            const connected = await Promise.race([
                this.extensionClient.connect(),
                new Promise((_, reject) =>
                    setTimeout(() => reject(new Error('Timeout')), 5000)
                )
            ]);

            if (connected) {
                result.extension.available = true;
                result.extension.latency = Date.now() - startTime;
            }
        } catch (error) {
            result.extension.error = error.message;
        }

        // Check mcp-chrome
        try {
            const startTime = Date.now();
            const available = await Promise.race([
                this.mcpChrome.isAvailable(),
                new Promise((_, reject) =>
                    setTimeout(() => reject(new Error('Timeout')), 5000)
                )
            ]);

            if (available) {
                result.mcpChrome.available = true;
                result.mcpChrome.latency = Date.now() - startTime;
            }
        } catch (error) {
            result.mcpChrome.error = error.message;
        }

        // Determine recommended path
        if (result.extension.available && result.mcpChrome.available) {
            // Both available - prefer extension for speed
            result.recommendedPath = 'extension';
            result.reason = 'Extension available and faster';
        } else if (result.extension.available) {
            result.recommendedPath = 'extension';
            result.reason = 'Extension available';
        } else if (result.mcpChrome.available) {
            result.recommendedPath = 'mcp-chrome';
            result.reason = 'Only mcp-chrome available';
        } else {
            result.recommendedPath = 'extension';
            result.reason = 'Default to extension (will retry if needed)';
        }

        this.lastHealthCheck = result;
        return result;
    }

    /**
     * Force specific execution path
     */
    forcePath(path) {
        if (path && !['extension', 'mcp-chrome'].includes(path)) {
            throw new Error('Invalid path. Must be "extension" or "mcp-chrome"');
        }
        this.forceMode = path;
        console.error(`[Enhanced Bridge] Forced execution path: ${path || 'none (auto)'}`);
    }

    /**
     * Set preferred path
     */
    setPreferredPath(path) {
        if (!['extension', 'mcp-chrome', 'auto'].includes(path)) {
            throw new Error('Invalid path. Must be "extension", "mcp-chrome", or "auto"');
        }
        this.preferredPath = path;
        console.error(`[Enhanced Bridge] Preferred path set to: ${path}`);
    }

    /**
     * Get comprehensive status
     */
    async getStatus() {
        const availability = await this.checkAvailability();
        const recoveryStats = this.recovery.getStatistics();
        const errorPatterns = this.recovery.analyzeErrorPatterns();

        return {
            availability,
            recovery: {
                statistics: recoveryStats,
                patterns: {
                    frequentErrors: Array.from(errorPatterns.frequentErrors.entries())
                        .sort((a, b) => b[1] - a[1])
                        .slice(0, 5),
                    failurePaths: errorPatterns.failurePaths,
                    recommendations: errorPatterns.recommendations
                }
            },
            configuration: {
                preferredPath: this.preferredPath,
                forceMode: this.forceMode,
                retryConfig: this.recovery.getConfig()
            },
            health: {
                lastCheck: this.lastHealthCheck?.timestamp,
                nextCheck: this.lastHealthCheck ?
                    this.lastHealthCheck.timestamp + this.healthCheckInterval :
                    null
            }
        };
    }

    /**
     * Cleanup resources
     */
    async cleanup() {
        console.error('[Enhanced Bridge] Cleaning up resources...');

        // Disconnect extension client
        if (this.extensionClient) {
            this.extensionClient.disconnect();
        }

        // Cleanup mcp-chrome
        if (this.mcpChrome) {
            await this.mcpChrome.cleanup();
        }

        console.error('[Enhanced Bridge] ✓ Cleanup completed');
    }

    /**
     * Get recovery statistics
     */
    getRecoveryStatistics() {
        return this.recovery.getStatistics();
    }

    /**
     * Clear recovery history
     */
    clearRecoveryHistory(testId = null) {
        this.recovery.clearHistory(testId);
    }

    /**
     * Update retry configuration
     */
    updateRetryConfig(config) {
        this.recovery.updateRetryConfig(config);
    }
}
