const { setWorldConstructor } = require('@cucumber/cucumber');
const { chromium } = require('playwright');
const LoginPage = require('../pages/LoginPage');

class CustomWorld {
  constructor({ attach, log, link, parameters } = {}) {
    this.attach = attach;
    this.log = log;
    this.link = link;
    this.parameters = parameters;
  }

  async init() {
    this.browser = await chromium.launch({ headless: false });
    this.context = await this.browser.newContext();
    this.page = await this.context.newPage();

    this.loginPage = new LoginPage(this.page);
  }

  async close() {
    await this.browser.close();
  }
}

setWorldConstructor(CustomWorld);

module.exports = CustomWorld;
