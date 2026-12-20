import { expect, test as base, type Page } from '@playwright/test';

interface AppFixtures {
  appPage: Page;
}

export async function waitForAppReady(page: Page): Promise<void> {
  await expect(page.locator('#main-content')).toBeVisible({ timeout: 15_000 });
  await expect(page.getByText('正在读取本地数据...')).toBeHidden();
}

export async function openApp(page: Page, path = '/'): Promise<void> {
  await page.goto(path, { waitUntil: 'domcontentloaded' });
  await waitForAppReady(page);
}

export async function waitForServiceWorkerControl(page: Page): Promise<void> {
  const supported = await page.evaluate(() => 'serviceWorker' in navigator);
  if (!supported) throw new Error('当前浏览器不支持 Service Worker');

  await page.waitForFunction(async () => {
    const registration = await navigator.serviceWorker.getRegistration();
    return registration?.active?.state === 'activated';
  }, undefined, { timeout: 30_000 });

  const controlled = await page.evaluate(() => navigator.serviceWorker.controller !== null);
  if (!controlled) {
    await page.reload({ waitUntil: 'domcontentloaded' });
    await waitForAppReady(page);
  }

  await page.waitForFunction(
    () => navigator.serviceWorker.controller !== null,
    undefined,
    { timeout: 15_000 },
  );
}

export const test = base.extend<AppFixtures>({
  appPage: async ({ page }, provide) => {
    await openApp(page);
    await provide(page);
  },
});

export { expect };
