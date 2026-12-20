const puppeteer = require('puppeteer');
const logger = require('../utils/logger');
const config = require('../config/config');

class BrowserService {
  constructor() {
    this.browser = null;
    this.page = null;
  }

  async initialize() {
    try {
      this.browser = await puppeteer.launch({
        headless: config.automation.headless,
        args: [
          '--no-sandbox',
          '--disable-setuid-sandbox',
          '--disable-dev-shm-usage',
          '--disable-accelerated-2d-canvas',
          '--no-first-run',
          '--no-zygote',
          '--single-process',
          '--disable-gpu'
        ]
      });

      this.page = await this.browser.newPage();
      await this.page.setViewport({ width: 1366, height: 768 });
      await this.page.setUserAgent('Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36');
      
      logger.info('Browser initialized successfully');
      return true;
    } catch (error) {
      logger.error('Failed to initialize browser:', error);
      return false;
    }
  }

  async navigateTo(url) {
    try {
      await this.page.goto(url, { waitUntil: 'networkidle0', timeout: config.automation.timeout });
      return true;
    } catch (error) {
      logger.error(`Failed to navigate to ${url}:`, error);
      return false;
    }
  }

  async waitForSelector(selector, timeout = 5000) {
    try {
      await this.page.waitForSelector(selector, { timeout });
      return true;
    } catch (error) {
      logger.warn(`Selector ${selector} not found within ${timeout}ms`);
      return false;
    }
  }

  async clickElement(selector) {
    try {
      await this.page.click(selector);
      await this.page.waitForTimeout(1000);
      return true;
    } catch (error) {
      logger.error(`Failed to click element ${selector}:`, error);
      return false;
    }
  }

  async typeText(selector, text) {
    try {
      await this.page.type(selector, text, { delay: 100 });
      return true;
    } catch (error) {
      logger.error(`Failed to type text in ${selector}:`, error);
      return false;
    }
  }

  async selectOption(selector, value) {
    try {
      await this.page.select(selector, value);
      return true;
    } catch (error) {
      logger.error(`Failed to select option ${value} in ${selector}:`, error);
      return false;
    }
  }

  async uploadFile(selector, filePath) {
    try {
      const input = await this.page.$(selector);
      await input.uploadFile(filePath);
      return true;
    } catch (error) {
      logger.error(`Failed to upload file to ${selector}:`, error);
      return false;
    }
  }

  async screenshot(filename) {
    try {
      await this.page.screenshot({ path: `screenshots/${filename}`, fullPage: true });
      return true;
    } catch (error) {
      logger.error(`Failed to take screenshot:`, error);
      return false;
    }
  }

  async close() {
    try {
      if (this.browser) {
        await this.browser.close();
        logger.info('Browser closed successfully');
      }
    } catch (error) {
      logger.error('Failed to close browser:', error);
    }
  }

  getPage() {
    return this.page;
  }
}

module.exports = BrowserService;
