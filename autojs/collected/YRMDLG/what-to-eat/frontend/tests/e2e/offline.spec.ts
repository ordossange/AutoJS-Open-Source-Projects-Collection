import type { BrowserContext, Page } from '@playwright/test';

import captureFixture from '../../../contracts/capture-v1.fixture.json';
import {
  expect,
  openApp,
  test,
  waitForAppReady,
  waitForServiceWorkerControl,
} from './fixtures';

interface RouteCheck {
  path: string;
  heading: string;
}

function watchPageErrors(page: Page, errors: Set<string>): void {
  page.on('pageerror', (error) => errors.add(error.message));
}

async function createActiveArea(page: Page): Promise<void> {
  const navigation = page.getByRole('navigation', { name: '主要导航' });
  await navigation.getByRole('link', { name: '设置', exact: true }).click();
  await expect(page).toHaveURL(/\/settings$/);
  await page.getByRole('button', { name: '添加区域' }).click();

  const dialog = page.getByRole('dialog', { name: '添加区域' });
  await dialog.getByLabel('区域名称').fill('离线区域');
  await dialog.getByLabel('地址').fill('离线测试地址');
  await dialog.getByRole('button', { name: '保存', exact: true }).click();
  await expect(dialog).toBeHidden();
  await expect(page.getByText('1 个区域', { exact: true })).toBeVisible();
}

async function verifyColdOfflineRoute(
  context: BrowserContext,
  check: RouteCheck,
  appOrigin: string,
  pageErrors: Set<string>,
): Promise<void> {
  const page = await context.newPage();
  watchPageErrors(page, pageErrors);

  const response = await page.goto(check.path, { waitUntil: 'domcontentloaded' });
  expect(response, `${check.path} 冷启动没有导航响应`).not.toBeNull();
  expect(response?.fromServiceWorker(), `${check.path} 冷启动未由 Service Worker 响应`).toBe(true);
  await waitForAppReady(page);
  await expect(page).toHaveURL(new URL(check.path, appOrigin).href);
  await expect(page.getByRole('heading', { name: check.heading, level: 1 })).toBeVisible();

  const reloadResponse = await page.reload({ waitUntil: 'domcontentloaded' });
  expect(reloadResponse, `${check.path} 刷新没有导航响应`).not.toBeNull();
  expect(reloadResponse?.fromServiceWorker(), `${check.path} 刷新未由 Service Worker 响应`).toBe(true);
  await waitForAppReady(page);
  await expect(page.getByRole('heading', { name: check.heading, level: 1 })).toBeVisible();

  await page.close();
}

test('Service Worker 接管后可离线冷启动、导入和完成推荐闭环', async ({ context, page }) => {
  test.setTimeout(120_000);

  const configuredBaseUrl = test.info().project.use.baseURL;
  if (typeof configuredBaseUrl !== 'string') {
    throw new Error('离线测试需要 Playwright baseURL');
  }
  const appOrigin = new URL(configuredBaseUrl).origin;
  const forbiddenRequests = new Set<string>();
  const pageErrors = new Set<string>();

  context.on('request', (request) => {
    const url = new URL(request.url());
    if (
      /^https?:$/.test(url.protocol) &&
      (url.origin !== appOrigin || url.pathname.startsWith('/api/'))
    ) {
      const source = request.serviceWorker() ? 'service-worker' : 'page';
      forbiddenRequests.add(`${request.method()} ${url.href} [${source}]`);
    }
  });
  await context.route('**/*', async (route) => {
    const url = new URL(route.request().url());
    if (
      /^https?:$/.test(url.protocol) &&
      (url.origin !== appOrigin || url.pathname.startsWith('/api/'))
    ) {
      forbiddenRequests.add(`${route.request().method()} ${url.href} [blocked]`);
      await route.abort('blockedbyclient');
      return;
    }
    await route.continue();
  });

  watchPageErrors(page, pageErrors);
  await openApp(page);
  await waitForServiceWorkerControl(page);
  await createActiveArea(page);

  await context.setOffline(true);
  await page.close();

  const offlinePage = await context.newPage();
  watchPageErrors(offlinePage, pageErrors);
  const importResponse = await offlinePage.goto(
    `/#import=${captureFixture.captureCode}`,
    { waitUntil: 'domcontentloaded' },
  );
  expect(importResponse?.fromServiceWorker(), '离线采集入口未由 Service Worker 响应').toBe(true);
  await waitForAppReady(offlinePage);
  await expect(offlinePage).toHaveURL(/\/captures$/);
  await expect(
    offlinePage.getByRole('status').filter({ hasText: '已导入并创建店铺“老乡鸡万达店”' }),
  ).toBeVisible();
  await expect(offlinePage.getByText('1 次采集 · 0 条待处理', { exact: true })).toBeVisible();
  expect(await offlinePage.evaluate(() => window.location.hash)).toBe('');

  const detailHref = await offlinePage
    .getByRole('link', { name: '查看老乡鸡万达店' })
    .getAttribute('href');
  expect(detailHref).toMatch(/^\/shops\/detail\?id=/);

  const navigation = offlinePage.getByRole('navigation', { name: '主要导航' });
  await navigation.getByRole('link', { name: '推荐', exact: true }).click();
  await expect(offlinePage).toHaveURL(/\/$/);
  await expect(offlinePage.getByRole('heading', { name: '今天吃什么', level: 1 })).toBeVisible();
  await expect(offlinePage.getByRole('heading', { name: '老乡鸡万达店', level: 2 })).toBeVisible();
  await offlinePage.getByRole('button', { name: '就吃这个' }).click();
  await expect(offlinePage.getByRole('status').filter({ hasText: '已记入选择记录' })).toBeVisible();

  await navigation.getByRole('link', { name: '记录', exact: true }).click();
  await expect(offlinePage).toHaveURL(/\/history$/);
  await expect(offlinePage.getByText('1 条行为记录', { exact: true })).toBeVisible();
  await expect(offlinePage.getByRole('listitem').filter({ hasText: '老乡鸡万达店' })).toContainText('就吃这个');

  await offlinePage.getByRole('link', { name: '查看老乡鸡万达店' }).click();
  await expect(offlinePage).toHaveURL(/\/shops\/detail\?id=/);
  await expect(offlinePage.getByRole('heading', { name: '老乡鸡万达店', level: 1 })).toBeVisible();
  await offlinePage.close();

  const routeChecks: RouteCheck[] = [
    { path: '/', heading: '今天吃什么' },
    { path: '/shops', heading: '店铺' },
    { path: '/shops/add', heading: '添加店铺' },
    { path: detailHref!, heading: '老乡鸡万达店' },
    { path: '/captures', heading: '采集' },
    { path: '/history', heading: '记录' },
    { path: '/settings', heading: '设置' },
    { path: '/offline', heading: '当前无法打开这个页面' },
  ];

  for (const check of routeChecks) {
    await verifyColdOfflineRoute(context, check, appOrigin, pageErrors);
  }

  expect([...forbiddenRequests].sort(), '检测到运行时后端或外域请求').toEqual([]);
  expect([...pageErrors].sort(), '离线页面发生未捕获异常').toEqual([]);
});
