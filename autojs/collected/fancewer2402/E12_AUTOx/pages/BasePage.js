class BasePage {
  constructor(page) {
    this.page = page;
  }

  async goto(url) {
    await this.page.goto(url, { waitUntil: 'domcontentloaded' });
  }

  async click(locator) {
    await locator.waitFor({ state: 'visible' });
    await locator.click();
  }

  async fill(locator, value) {
    await locator.waitFor({ state: 'visible' });
    await locator.fill(value);
  }

  async getText(locator) {
    await locator.waitFor({ state: 'visible' });
    return (await locator.textContent())?.trim();
  }

  async waitForVisible(locator) {
    await locator.waitFor({ state: 'visible' });
  }

  async waitForURLContains(text) {
    await this.page.waitForURL(`**${text}**`);
  }

  async isVisible(locator) {
    return await locator.isVisible();
  }
}

module.exports = BasePage;