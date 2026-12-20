// Content script that collects data from web pages
(function() {
    'use strict';

    console.log('[Collector] Initialized');

    // Store collected data in page context
    window.__claudeTestData = {
        logs: [],
        errors: [],
        interactions: []
    };

    // Override console methods to capture logs
    const originalLog = console.log;
    const originalWarn = console.warn;
    const originalError = console.error;

    console.log = function(...args) {
        window.__claudeTestData.logs.push({
            type: 'log',
            message: args.map(arg => String(arg)).join(' '),
            timestamp: Date.now()
        });
        originalLog.apply(console, args);
    };

    console.warn = function(...args) {
        window.__claudeTestData.logs.push({
            type: 'warn',
            message: args.map(arg => String(arg)).join(' '),
            timestamp: Date.now()
        });
        originalWarn.apply(console, args);
    };

    console.error = function(...args) {
        window.__claudeTestData.logs.push({
            type: 'error',
            message: args.map(arg => String(arg)).join(' '),
            timestamp: Date.now()
        });
        originalError.apply(console, args);
    };

    // Capture uncaught errors
    window.addEventListener('error', (event) => {
        window.__claudeTestData.errors.push({
            message: event.message,
            filename: event.filename,
            line: event.lineno,
            column: event.colno,
            stack: event.error?.stack,
            timestamp: Date.now()
        });
    });

    // Capture unhandled promise rejections
    window.addEventListener('unhandledrejection', (event) => {
        window.__claudeTestData.errors.push({
            message: 'Unhandled Promise Rejection: ' + event.reason,
            timestamp: Date.now()
        });
    });

    // Track user interactions
    document.addEventListener('click', (event) => {
        window.__claudeTestData.interactions.push({
            type: 'click',
            target: event.target.tagName + (event.target.id ? '#' + event.target.id : ''),
            timestamp: Date.now()
        });
    }, true);

    // Expose function to retrieve collected data
    window.getClaudeTestData = function() {
        return window.__claudeTestData;
    };
})();
