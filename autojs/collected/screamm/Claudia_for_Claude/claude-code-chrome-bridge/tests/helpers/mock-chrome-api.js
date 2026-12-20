/**
 * Mock Chrome Extension API for testing
 */

export class MockChromeAPI {
  constructor() {
    this.tabs = new MockTabsAPI();
    this.debugger = new MockDebuggerAPI();
    this.scripting = new MockScriptingAPI();
    this.runtime = new MockRuntimeAPI();
  }

  reset() {
    this.tabs.reset();
    this.debugger.reset();
    this.scripting.reset();
    this.runtime.reset();
  }
}

class MockTabsAPI {
  constructor() {
    this.tabs = new Map();
    this.nextTabId = 1;
    this.listeners = { onUpdated: [] };
  }

  async create(options) {
    const tab = {
      id: this.nextTabId++,
      url: options.url,
      active: options.active ?? false,
      status: 'loading'
    };
    this.tabs.set(tab.id, tab);

    // Simulate page load
    setTimeout(() => {
      tab.status = 'complete';
      this.listeners.onUpdated.forEach(listener => {
        listener(tab.id, { status: 'complete' }, tab);
      });
    }, 100);

    return tab;
  }

  async remove(tabId) {
    this.tabs.delete(tabId);
  }

  async get(tabId) {
    return this.tabs.get(tabId);
  }

  get onUpdated() {
    return {
      addListener: (callback) => {
        this.listeners.onUpdated.push(callback);
      },
      removeListener: (callback) => {
        const index = this.listeners.onUpdated.indexOf(callback);
        if (index > -1) {
          this.listeners.onUpdated.splice(index, 1);
        }
      }
    };
  }

  reset() {
    this.tabs.clear();
    this.nextTabId = 1;
    this.listeners.onUpdated = [];
  }
}

class MockDebuggerAPI {
  constructor() {
    this.attachedTabs = new Set();
    this.eventListeners = [];
    this.commandResults = new Map();
  }

  async attach(target, version) {
    this.attachedTabs.add(target.tabId);
  }

  async detach(target) {
    this.attachedTabs.delete(target.tabId);
  }

  async sendCommand(target, method, params) {
    const key = `${target.tabId}:${method}`;
    if (this.commandResults.has(key)) {
      return this.commandResults.get(key);
    }
    return {};
  }

  get onEvent() {
    return {
      addListener: (callback) => {
        this.eventListeners.push(callback);
      },
      removeListener: (callback) => {
        const index = this.eventListeners.indexOf(callback);
        if (index > -1) {
          this.eventListeners.splice(index, 1);
        }
      }
    };
  }

  // Test helper: simulate debugger event
  simulateEvent(tabId, method, params) {
    const source = { tabId };
    this.eventListeners.forEach(listener => {
      listener(source, method, params);
    });
  }

  // Test helper: set command result
  setCommandResult(tabId, method, result) {
    this.commandResults.set(`${tabId}:${method}`, result);
  }

  reset() {
    this.attachedTabs.clear();
    this.eventListeners = [];
    this.commandResults.clear();
  }
}

class MockScriptingAPI {
  constructor() {
    this.executedScripts = [];
  }

  async executeScript(options) {
    this.executedScripts.push(options);

    // Execute the function with provided args
    if (options.func) {
      try {
        const result = options.func(...(options.args || []));
        return [{ result }];
      } catch (error) {
        throw error;
      }
    }

    return [{ result: null }];
  }

  reset() {
    this.executedScripts = [];
  }
}

class MockRuntimeAPI {
  constructor() {
    this.messageListeners = [];
  }

  get onMessage() {
    return {
      addListener: (callback) => {
        this.messageListeners.push(callback);
      },
      removeListener: (callback) => {
        const index = this.messageListeners.indexOf(callback);
        if (index > -1) {
          this.messageListeners.splice(index, 1);
        }
      }
    };
  }

  // Test helper: simulate message
  simulateMessage(message, sender) {
    const responses = [];
    this.messageListeners.forEach(listener => {
      const sendResponse = (response) => responses.push(response);
      listener(message, sender, sendResponse);
    });
    return responses;
  }

  reset() {
    this.messageListeners = [];
  }
}

// Export singleton instance
export const mockChrome = new MockChromeAPI();

// Helper to setup chrome global for tests
export function setupChromeMock() {
  global.chrome = mockChrome;
  return mockChrome;
}

// Helper to cleanup chrome mock
export function cleanupChromeMock() {
  mockChrome.reset();
  delete global.chrome;
}
