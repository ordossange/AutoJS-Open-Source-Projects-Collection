const { chromium } = require('playwright');
const path = require('path');
const fs = require('fs');

(async () => {
  try {
    const userDataDir = path.join(__dirname, 'browser-data');

    const phantomBase = path.join(
      userDataDir, 'Default', 'Extensions', 'bfnaelmomeimhlpmgjnjophhpkkoljpa'
    );
    let phantomPath = null;
    if (fs.existsSync(phantomBase)) {
      const versions = fs.readdirSync(phantomBase).filter(v => !v.startsWith('.'));
      if (versions.length > 0) {
        phantomPath = path.join(phantomBase, versions[0]);
        console.log('Phantom found at:', phantomPath);
      }
    }
    if (!phantomPath) {
      console.error('Phantom not found in profile. Aborting.');
      process.exit(1);
    }

    const args = [
      '--disable-blink-features=AutomationControlled',
      `--disable-extensions-except=${phantomPath}`,
      `--load-extension=${phantomPath}`,
    ];

    console.log('Launching Chrome with Phantom enabled...');
    const context = await chromium.launchPersistentContext(userDataDir, {
      headless: false,
      channel: 'chrome',
      viewport: { width: 1280, height: 800 },
      args,
    });
    console.log('Chrome up.');

    const page = context.pages()[0] || await context.newPage();
    await page.goto('https://kintara.gg/play');

    console.log('');
    console.log(' === Unlock Phantom, reconnect to Kintara, then press Enter ===');
    console.log('');

    process.stdin.resume();
    await new Promise(resolve => process.stdin.once('data', resolve));

    console.log('Closing. Profile + extension state saved.');
    await context.close();
    process.exit(0);
  } catch (e) {
    console.error('FATAL:', e.message);
    console.error(e.stack);
    process.exit(1);
  }
})();
