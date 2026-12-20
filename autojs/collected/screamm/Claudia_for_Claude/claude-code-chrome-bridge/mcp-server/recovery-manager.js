/**
 * Recovery Manager
 *
 * Implements error classification, recovery strategies, and intelligent fallback logic
 * for the dual-mode execution system.
 */
export class RecoveryManager {
    constructor() {
        this.retryConfig = {
            maxRetries: 3,
            baseDelay: 1000,
            maxDelay: 30000,
            exponentialBase: 2
        };

        this.errorClassifications = {
            TRANSIENT: 'transient',      // Temporary errors that may resolve
            PERMANENT: 'permanent',       // Permanent errors requiring fallback
            CONFIGURATION: 'configuration', // Configuration issues
            TIMEOUT: 'timeout',           // Timeout errors
            NETWORK: 'network'            // Network-related errors
        };

        this.recoveryStrategies = {
            RETRY: 'retry',
            FALLBACK: 'fallback',
            FAIL: 'fail',
            RECONFIGURE: 'reconfigure'
        };

        this.attemptHistory = new Map();
    }

    /**
     * Classify error to determine appropriate recovery strategy
     */
    classifyError(error) {
        const message = error.message?.toLowerCase() || '';
        const code = error.code;

        // Network errors
        if (
            code === 'ECONNREFUSED' ||
            code === 'ENOTFOUND' ||
            code === 'ETIMEDOUT' ||
            code === 'ECONNRESET' ||
            message.includes('network') ||
            message.includes('connection refused') ||
            message.includes('dns')
        ) {
            return this.errorClassifications.NETWORK;
        }

        // Timeout errors
        if (
            message.includes('timeout') ||
            message.includes('timed out') ||
            code === 'ETIMEDOUT'
        ) {
            return this.errorClassifications.TIMEOUT;
        }

        // Configuration errors
        if (
            message.includes('not found') ||
            message.includes('not installed') ||
            message.includes('not available') ||
            message.includes('configuration') ||
            message.includes('not registered')
        ) {
            return this.errorClassifications.CONFIGURATION;
        }

        // Extension-specific errors (permanent)
        if (
            message.includes('extension') ||
            message.includes('not connected') ||
            message.includes('no extension')
        ) {
            return this.errorClassifications.PERMANENT;
        }

        // Browser errors (transient)
        if (
            message.includes('browser') ||
            message.includes('page') ||
            message.includes('navigation')
        ) {
            return this.errorClassifications.TRANSIENT;
        }

        // Default to transient for unknown errors
        return this.errorClassifications.TRANSIENT;
    }

    /**
     * Determine recovery strategy based on error classification
     */
    determineStrategy(error, attemptCount = 0, executionPath = 'extension') {
        const classification = this.classifyError(error);

        // Check if max retries exceeded
        if (attemptCount >= this.retryConfig.maxRetries) {
            // If we've exhausted retries on extension, try fallback
            if (executionPath === 'extension') {
                return {
                    strategy: this.recoveryStrategies.FALLBACK,
                    reason: 'Max retries exceeded on extension path',
                    targetPath: 'mcp-chrome'
                };
            }

            // If fallback also failed, give up
            return {
                strategy: this.recoveryStrategies.FAIL,
                reason: 'Max retries exceeded on all paths',
                classification
            };
        }

        // Strategy based on classification
        switch (classification) {
            case this.errorClassifications.PERMANENT:
                return {
                    strategy: this.recoveryStrategies.FALLBACK,
                    reason: 'Permanent error detected',
                    targetPath: 'mcp-chrome',
                    classification
                };

            case this.errorClassifications.CONFIGURATION:
                if (executionPath === 'extension') {
                    return {
                        strategy: this.recoveryStrategies.FALLBACK,
                        reason: 'Configuration issue with extension',
                        targetPath: 'mcp-chrome',
                        classification
                    };
                }
                return {
                    strategy: this.recoveryStrategies.FAIL,
                    reason: 'Configuration issue on fallback path',
                    classification
                };

            case this.errorClassifications.TIMEOUT:
                return {
                    strategy: this.recoveryStrategies.RETRY,
                    reason: 'Timeout error - retrying with longer timeout',
                    delay: this.calculateDelay(attemptCount),
                    classification
                };

            case this.errorClassifications.NETWORK:
                if (attemptCount < 2) {
                    return {
                        strategy: this.recoveryStrategies.RETRY,
                        reason: 'Network error - retrying',
                        delay: this.calculateDelay(attemptCount),
                        classification
                    };
                }
                // After 2 network failures, try fallback
                return {
                    strategy: this.recoveryStrategies.FALLBACK,
                    reason: 'Persistent network issues',
                    targetPath: 'mcp-chrome',
                    classification
                };

            case this.errorClassifications.TRANSIENT:
            default:
                return {
                    strategy: this.recoveryStrategies.RETRY,
                    reason: 'Transient error - retrying',
                    delay: this.calculateDelay(attemptCount),
                    classification
                };
        }
    }

    /**
     * Execute recovery strategy
     */
    async executeRecovery(strategy, context = {}) {
        console.error(`[Recovery] Executing strategy: ${strategy.strategy}`);
        console.error(`[Recovery] Reason: ${strategy.reason}`);

        switch (strategy.strategy) {
            case this.recoveryStrategies.RETRY:
                if (strategy.delay) {
                    console.error(`[Recovery] Waiting ${strategy.delay}ms before retry...`);
                    await this.sleep(strategy.delay);
                }
                return {
                    action: 'retry',
                    executionPath: context.currentPath,
                    adjustedTimeout: this.calculateAdjustedTimeout(
                        context.timeout,
                        context.attemptCount
                    )
                };

            case this.recoveryStrategies.FALLBACK:
                console.error(`[Recovery] Falling back to ${strategy.targetPath}...`);
                return {
                    action: 'fallback',
                    executionPath: strategy.targetPath,
                    adjustedTimeout: context.timeout
                };

            case this.recoveryStrategies.FAIL:
                console.error(`[Recovery] No recovery possible: ${strategy.reason}`);
                return {
                    action: 'fail',
                    reason: strategy.reason,
                    classification: strategy.classification
                };

            case this.recoveryStrategies.RECONFIGURE:
                console.error(`[Recovery] Configuration change required`);
                return {
                    action: 'reconfigure',
                    message: 'Please check configuration and retry'
                };

            default:
                return {
                    action: 'fail',
                    reason: 'Unknown recovery strategy'
                };
        }
    }

    /**
     * Calculate exponential backoff delay
     */
    calculateDelay(attemptCount) {
        const delay = this.retryConfig.baseDelay *
            Math.pow(this.retryConfig.exponentialBase, attemptCount);

        return Math.min(delay, this.retryConfig.maxDelay);
    }

    /**
     * Calculate adjusted timeout for retry attempts
     */
    calculateAdjustedTimeout(baseTimeout, attemptCount) {
        // Increase timeout by 50% for each retry
        const multiplier = 1 + (attemptCount * 0.5);
        return Math.floor(baseTimeout * multiplier);
    }

    /**
     * Record attempt for tracking and analysis
     */
    recordAttempt(testId, attemptData) {
        if (!this.attemptHistory.has(testId)) {
            this.attemptHistory.set(testId, []);
        }

        const attempts = this.attemptHistory.get(testId);
        attempts.push({
            ...attemptData,
            timestamp: Date.now()
        });

        // Keep only last 10 attempts per test
        if (attempts.length > 10) {
            attempts.shift();
        }
    }

    /**
     * Get attempt history for a test
     */
    getAttemptHistory(testId) {
        return this.attemptHistory.get(testId) || [];
    }

    /**
     * Clear attempt history
     */
    clearHistory(testId = null) {
        if (testId) {
            this.attemptHistory.delete(testId);
        } else {
            this.attemptHistory.clear();
        }
    }

    /**
     * Get recovery statistics
     */
    getStatistics() {
        const stats = {
            totalTests: this.attemptHistory.size,
            totalAttempts: 0,
            successfulRecoveries: 0,
            failedRecoveries: 0,
            fallbackUsage: 0,
            averageAttemptsPerTest: 0,
            errorClassifications: {}
        };

        for (const [testId, attempts] of this.attemptHistory) {
            stats.totalAttempts += attempts.length;

            const lastAttempt = attempts[attempts.length - 1];
            if (lastAttempt.success) {
                stats.successfulRecoveries++;
            } else {
                stats.failedRecoveries++;
            }

            if (attempts.some(a => a.executionPath === 'mcp-chrome')) {
                stats.fallbackUsage++;
            }

            attempts.forEach(attempt => {
                if (attempt.errorClassification) {
                    stats.errorClassifications[attempt.errorClassification] =
                        (stats.errorClassifications[attempt.errorClassification] || 0) + 1;
                }
            });
        }

        if (stats.totalTests > 0) {
            stats.averageAttemptsPerTest = (stats.totalAttempts / stats.totalTests).toFixed(2);
        }

        return stats;
    }

    /**
     * Analyze error patterns
     */
    analyzeErrorPatterns() {
        const patterns = {
            frequentErrors: new Map(),
            failurePaths: { extension: 0, 'mcp-chrome': 0 },
            recoverySuccess: { retry: 0, fallback: 0 },
            recommendations: []
        };

        for (const attempts of this.attemptHistory.values()) {
            attempts.forEach((attempt, index) => {
                if (attempt.error) {
                    const errorKey = attempt.errorClassification || 'unknown';
                    patterns.frequentErrors.set(
                        errorKey,
                        (patterns.frequentErrors.get(errorKey) || 0) + 1
                    );
                }

                if (!attempt.success) {
                    patterns.failurePaths[attempt.executionPath]++;
                }

                // Track recovery success
                if (index > 0 && attempt.success) {
                    if (attempt.executionPath === attempts[0].executionPath) {
                        patterns.recoverySuccess.retry++;
                    } else {
                        patterns.recoverySuccess.fallback++;
                    }
                }
            });
        }

        // Generate recommendations
        const sortedErrors = Array.from(patterns.frequentErrors.entries())
            .sort((a, b) => b[1] - a[1]);

        if (sortedErrors.length > 0) {
            const [topError, count] = sortedErrors[0];
            patterns.recommendations.push(
                `Most frequent error: ${topError} (${count} occurrences)`
            );
        }

        if (patterns.failurePaths.extension > patterns.failurePaths['mcp-chrome'] * 2) {
            patterns.recommendations.push(
                'Extension path shows high failure rate - consider defaulting to mcp-chrome'
            );
        }

        if (patterns.recoverySuccess.fallback > patterns.recoverySuccess.retry) {
            patterns.recommendations.push(
                'Fallback recovery more successful than retry - consider earlier fallback trigger'
            );
        }

        return patterns;
    }

    /**
     * Helper: Sleep for ms
     */
    sleep(ms) {
        return new Promise(resolve => setTimeout(resolve, ms));
    }

    /**
     * Update retry configuration
     */
    updateRetryConfig(config) {
        this.retryConfig = {
            ...this.retryConfig,
            ...config
        };
    }

    /**
     * Get current configuration
     */
    getConfig() {
        return {
            ...this.retryConfig,
            errorClassifications: this.errorClassifications,
            recoveryStrategies: this.recoveryStrategies
        };
    }
}
