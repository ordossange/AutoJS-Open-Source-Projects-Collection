// Take a bot screenshot and dump the most common colors so we know what the bot actually sees.
const { chromium } = require('playwright');
const sharp = require('sharp');
const CDP_PORT = process.env.KINTARA_PORT || '9222';

(async () => {
  const browser = await chromium.connectOverCDP(`http://localhost:${CDP_PORT}`);
  const page = browser.contexts()[0].pages().find(p => p.url().includes('kintara.gg/play'));
  if (!page) { console.error('No /play tab'); process.exit(1); }

  const shot = await page.screenshot({ type: 'png' });
  await sharp(shot).toFile('./shots/raw.png');
  const { data, info } = await sharp(shot).raw().toBuffer({ resolveWithObject: true });

  const palette = new Map();
  const QUANT = 8;
  // Only count pixels in the gameplay region.
  const W = info.width, H = info.height;
  const yTop = 60, yBot = Math.floor(H * 0.70);
  const miniXStart = W - 200, miniYEnd = 200;
  for (let y = yTop; y < yBot; y++) {
    for (let x = 0; x < W; x++) {
      if (x >= miniXStart && y < miniYEnd) continue;
      const i = (y * W + x) * info.channels;
      const r = Math.round(data[i] / QUANT) * QUANT;
      const g = Math.round(data[i + 1] / QUANT) * QUANT;
      const b = Math.round(data[i + 2] / QUANT) * QUANT;
      // Filter to greenish only (G > R and G > B by some margin).
      if (g <= r || g <= b || g - Math.max(r, b) < 15) continue;
      const key = `${r},${g},${b}`;
      palette.set(key, (palette.get(key) || 0) + 1);
    }
  }
  const sorted = [...palette.entries()].sort((a, b) => b[1] - a[1]).slice(0, 30);
  console.log('Top 30 greenish colors in gameplay area (count, RGB):');
  for (const [k, c] of sorted) console.log(`  ${c.toString().padStart(7)}  RGB(${k})`);
  console.log('\nFull screenshot saved to shots/raw.png');
  process.exit(0);
})();
