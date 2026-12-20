import { readFile } from 'node:fs/promises';
import type { Page, TestInfo } from '@playwright/test';

import captureFixture from '../../../contracts/capture-v1.fixture.json';
import { expect, test, waitForAppReady } from './fixtures';

interface BackupFile {
  backupVersion: number;
  databaseVersion: number;
  captureProtocolVersion: number;
  data: {
    areas: unknown[];
    shops: unknown[];
    dishes: unknown[];
    ratings: unknown[];
    recommendationEvents: unknown[];
    reviewCaptures: unknown[];
    settings: unknown[];
  };
}

async function importSharedCapture(page: Page, expectedMessage: string): Promise<void> {
  await page.goto(`/#import=${captureFixture.captureCode}`, {
    waitUntil: 'domcontentloaded',
  });
  await waitForAppReady(page);
  await expect(page).toHaveURL(/\/captures$/);
  await expect(
    page.getByRole('status').filter({ hasText: expectedMessage }),
  ).toBeVisible();
  expect(await page.evaluate(() => window.location.hash)).toBe('');
}

async function downloadBackup(
  page: Page,
  testInfo: TestInfo,
  fileName: string,
): Promise<{ path: string; bundle: BackupFile }> {
  const downloadPromise = page.waitForEvent('download');
  await page.getByRole('button', { name: '导出备份' }).click();
  const download = await downloadPromise;
  expect(download.suggestedFilename()).toMatch(/^what-to-eat-backup-.*\.json$/);

  const path = testInfo.outputPath(fileName);
  await download.saveAs(path);
  const bundle = JSON.parse(await readFile(path, 'utf8')) as BackupFile;
  return { path, bundle };
}

test('首次配置、采集、推荐、历史与备份形成完整闭环', async ({ appPage }, testInfo) => {
  const page = appPage;
  const browserErrors: string[] = [];
  page.on('console', (message) => {
    if (message.type() === 'error') browserErrors.push(message.text());
  });
  page.on('pageerror', (error) => browserErrors.push(error.message));

  const mainNavigation = page.getByRole('navigation', { name: '主要导航' });
  await expect(page.getByText('还没有可用的配送区域')).toBeVisible();

  await mainNavigation.getByRole('link', { name: '设置', exact: true }).click();
  await expect(page).toHaveURL(/\/settings$/);
  await expect(page.getByRole('heading', { name: '设置', level: 1 })).toBeVisible();
  await page.getByRole('button', { name: '添加区域' }).click();

  const areaDialog = page.getByRole('dialog', { name: '添加区域' });
  await areaDialog.getByLabel('区域名称').fill('家');
  await areaDialog.getByLabel('地址').fill('测试地址一号');
  await areaDialog.getByRole('button', { name: '保存', exact: true }).click();
  await expect(areaDialog).toBeHidden();
  await expect(page.getByText('1 个区域', { exact: true })).toBeVisible();
  await expect(page.getByText('当前', { exact: true })).toBeVisible();

  await importSharedCapture(page, '已导入并创建店铺“老乡鸡万达店”');
  await expect(page.getByText('1 次采集 · 0 条待处理', { exact: true })).toBeVisible();
  await expect(page.getByRole('heading', { name: '老乡鸡万达店', level: 2 })).toBeVisible();
  await expect(page.locator('span').filter({ hasText: /^已关联$/ })).toBeVisible();
  await expect(page.getByText('80 · 高', { exact: true })).toBeVisible();

  await page.getByText('线索与菜品', { exact: true }).click();
  await expect(page.getByText('站外联系或扫码引导', { exact: true })).toBeVisible();
  await expect(page.getByText('好评奖励诱导', { exact: true })).toBeVisible();
  await expect(page.getByText('加微信，五星好评返现', { exact: true })).toBeVisible();
  await expect(page.getByText('鸡汤 · 1', { exact: true })).toBeVisible();
  await expect(page.getByText('招牌炒饭 · 1', { exact: true })).toBeVisible();

  await importSharedCapture(page, '这次采集已导入过，本地记录没有增加');
  await importSharedCapture(page, '这次采集已导入过，本地记录没有增加');
  await expect(page.getByText('1 次采集 · 0 条待处理', { exact: true })).toBeVisible();

  await mainNavigation.getByRole('link', { name: '店铺', exact: true }).click();
  await expect(page).toHaveURL(/\/shops$/);
  await expect(page.getByText('1 家', { exact: true })).toBeVisible();
  await page.getByRole('link', { name: '添加店铺' }).click();
  await page.getByLabel('店铺名称').fill('小王水饺');
  await page.getByLabel('分类').selectOption({ label: '饺子' });
  await page.getByLabel('店铺地址').fill('测试地址二号');
  await expect(page.getByLabel('在推荐中启用')).toBeChecked();
  await page.getByRole('button', { name: '添加店铺' }).click();
  await expect(page).toHaveURL(/\/shops\/detail\?id=/);
  await expect(page.getByRole('heading', { name: '小王水饺', level: 1 })).toBeVisible();

  await mainNavigation.getByRole('link', { name: '采集', exact: true }).click();
  await expect(page).toHaveURL(/\/captures$/);
  await page.getByRole('link', { name: '查看老乡鸡万达店' }).click();
  await expect(page).toHaveURL(/\/shops\/detail\?id=/);
  const ratingRegion = page.getByRole('region', { name: '个人评分' });
  await ratingRegion.getByRole('button', { name: '喜欢' }).click();
  await ratingRegion.getByLabel('备注').fill('会再吃');
  await ratingRegion.getByRole('button', { name: '保存评分' }).click();
  await expect(ratingRegion.getByText('会再吃', { exact: true })).toBeVisible();

  await mainNavigation.getByRole('link', { name: '推荐', exact: true }).click();
  await expect(page).toHaveURL(/\/$/);
  await expect(page.getByRole('heading', { name: '今天吃什么', level: 1 })).toBeVisible();
  await expect(page.getByRole('heading', { name: '老乡鸡万达店', level: 2 })).toBeVisible();
  await expect(page.getByText('你曾标记为喜欢', { exact: true })).toBeVisible();
  await expect(page.getByText(/当前筛选 2 家/)).toBeVisible();
  const dishBlock = page.getByText('推荐菜', { exact: true }).locator('..');
  await expect(dishBlock.getByText(/^(鸡汤|招牌炒饭)$/)).toBeVisible();

  await mainNavigation.getByRole('link', { name: '记录', exact: true }).click();
  await expect(page).toHaveURL(/\/history$/);
  await expect(page.getByText('0 条行为记录', { exact: true })).toBeVisible();
  await mainNavigation.getByRole('link', { name: '推荐', exact: true }).click();
  await expect(page).toHaveURL(/\/$/);
  await expect(page.getByRole('heading', { name: '今天吃什么', level: 1 })).toBeVisible();
  await expect(page.getByRole('heading', { name: '老乡鸡万达店', level: 2 })).toBeVisible();

  await page.getByRole('button', { name: '换一个' }).click();
  await expect(page.getByRole('heading', { name: '小王水饺', level: 2 })).toBeVisible();
  await page.getByRole('button', { name: '就吃这个' }).click();
  await expect(page.getByRole('status').filter({ hasText: '已记入选择记录' })).toBeVisible();

  await mainNavigation.getByRole('link', { name: '记录', exact: true }).click();
  await expect(page).toHaveURL(/\/history$/);
  await expect(page.getByText('2 条行为记录', { exact: true })).toBeVisible();
  const skippedItem = page.getByRole('listitem').filter({ hasText: '老乡鸡万达店' });
  const acceptedItem = page.getByRole('listitem').filter({ hasText: '小王水饺' });
  await expect(skippedItem).toContainText('换一个');
  await expect(acceptedItem).toContainText('就吃这个');

  await page.getByRole('button', { name: '已采纳' }).click();
  await expect(page.getByText('1 条行为记录', { exact: true })).toBeVisible();
  await expect(page.getByRole('listitem').filter({ hasText: '小王水饺' })).toBeVisible();
  await page.getByRole('button', { name: '已跳过' }).click();
  await expect(page.getByText('1 条行为记录', { exact: true })).toBeVisible();
  await expect(page.getByRole('listitem').filter({ hasText: '老乡鸡万达店' })).toBeVisible();

  await mainNavigation.getByRole('link', { name: '设置', exact: true }).click();
  await expect(page).toHaveURL(/\/settings$/);
  const originalBackup = await downloadBackup(page, testInfo, 'before-clear.json');
  await expect(page.getByRole('status').filter({ hasText: '备份文件已生成' })).toBeVisible();
  expect(originalBackup.bundle).toMatchObject({
    backupVersion: 1,
    databaseVersion: 3,
    captureProtocolVersion: 1,
  });
  expect(originalBackup.bundle.data.areas).toHaveLength(1);
  expect(originalBackup.bundle.data.shops).toHaveLength(2);
  expect(originalBackup.bundle.data.dishes).toHaveLength(2);
  expect(originalBackup.bundle.data.ratings).toHaveLength(1);
  expect(originalBackup.bundle.data.recommendationEvents).toHaveLength(2);
  expect(originalBackup.bundle.data.reviewCaptures).toHaveLength(1);

  await page.getByRole('button', { name: '清空本地数据' }).click();
  const clearDialog = page.getByRole('dialog', { name: '清空本地数据' });
  await clearDialog.getByRole('button', { name: '确认清空' }).click();
  await expect(clearDialog).toBeHidden();
  await expect(page.getByRole('status').filter({ hasText: '本地业务数据已清空' })).toBeVisible();
  await expect(page.getByText('0 个区域', { exact: true })).toBeVisible();

  const chooserPromise = page.waitForEvent('filechooser');
  await page.getByRole('button', { name: '恢复备份' }).click();
  const chooser = await chooserPromise;
  await chooser.setFiles(originalBackup.path);

  const restoreDialog = page.getByRole('dialog', { name: '恢复本地备份' });
  await expect(restoreDialog.getByText('业务记录：9 条', { exact: true })).toBeVisible();
  await expect(restoreDialog.getByText('区域 1 个 · 店铺 2 家', { exact: true })).toBeVisible();
  await restoreDialog.getByRole('button', { name: '确认恢复' }).click();
  await expect(restoreDialog).toBeHidden();
  await expect(page.getByRole('status').filter({ hasText: '备份恢复完成' })).toBeVisible();
  await expect(page.getByText('1 个区域', { exact: true })).toBeVisible();

  const restoredBackup = await downloadBackup(page, testInfo, 'after-restore.json');
  expect(restoredBackup.bundle.data).toEqual(originalBackup.bundle.data);

  await mainNavigation.getByRole('link', { name: '店铺', exact: true }).click();
  await expect(page).toHaveURL(/\/shops$/);
  await expect(page.getByText('2 家', { exact: true })).toBeVisible();
  await mainNavigation.getByRole('link', { name: '采集', exact: true }).click();
  await expect(page).toHaveURL(/\/captures$/);
  await expect(page.getByText('1 次采集 · 0 条待处理', { exact: true })).toBeVisible();
  await mainNavigation.getByRole('link', { name: '记录', exact: true }).click();
  await expect(page).toHaveURL(/\/history$/);
  await expect(page.getByText('2 条行为记录', { exact: true })).toBeVisible();
  await expect(page.getByRole('listitem').filter({ hasText: '老乡鸡万达店' })).toContainText('换一个');
  await expect(page.getByRole('listitem').filter({ hasText: '小王水饺' })).toContainText('就吃这个');

  expect(browserErrors).toEqual([]);
});
