const fs = require('fs');
const path = require('path');
const { Before, After, AfterStep, setDefaultTimeout } = require('@cucumber/cucumber');

setDefaultTimeout(15 * 1000);

Before(async function () {
  await this.init();
});

After({ timeout: 30000 }, async function () {
  await this.close();
});

AfterStep(async function ({ result, pickle }) {
  if (result?.status !== 'FAILED' || !this.page || this.page.isClosed()) {
    return;
  }

  const screenshotDir = path.join(process.cwd(), 'test-results', 'screenshots');
  fs.mkdirSync(screenshotDir, { recursive: true });

  const fileName = `${sanitizeFileName(pickle.name)}-${Date.now()}.png`;
  const screenshotPath = path.join(screenshotDir, fileName);
  const screenshot = await this.page.screenshot({ path: screenshotPath, fullPage: true });

  if (this.attach) {
    await this.attach(screenshot, 'image/png');
  }
});

function sanitizeFileName(value) {
  return value.replace(/[^a-z0-9-_]+/gi, '-').replace(/^-+|-+$/g, '').toLowerCase();
}
