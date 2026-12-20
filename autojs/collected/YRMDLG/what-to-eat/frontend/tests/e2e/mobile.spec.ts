import AxeBuilder from '@axe-core/playwright';
import type { Page } from '@playwright/test';

import captureFixture from '../../../contracts/capture-v1.fixture.json';
import { expect, openApp, test, waitForAppReady } from './fixtures';

const viewports = [
  { label: '320px', width: 320, height: 720 },
  { label: '390px', width: 390, height: 844 },
  { label: '768px', width: 768, height: 1_024 },
  { label: '桌面', width: 1_280, height: 900 },
] as const;

interface RouteCheck {
  path: string;
  heading: string;
  readyText?: string | RegExp;
}

async function preparePopulatedState(page: Page): Promise<string> {
  await openApp(page);
  const navigation = page.getByRole('navigation', { name: '主要导航' });
  await navigation.getByRole('link', { name: '设置', exact: true }).click();
  await page.getByRole('button', { name: '添加区域' }).click();

  const dialog = page.getByRole('dialog', { name: '添加区域' });
  await dialog.getByLabel('区域名称').fill('移动端区域');
  await dialog.getByLabel('地址').fill('移动端测试地址');
  await dialog.getByRole('button', { name: '保存', exact: true }).click();
  await expect(dialog).toBeHidden();

  await page.goto(`/#import=${captureFixture.captureCode}`, {
    waitUntil: 'domcontentloaded',
  });
  await waitForAppReady(page);
  await expect(page).toHaveURL(/\/captures$/);
  const detailHref = await page
    .getByRole('link', { name: '查看老乡鸡万达店' })
    .getAttribute('href');
  expect(detailHref).toMatch(/^\/shops\/detail\?id=/);

  await navigation.getByRole('link', { name: '推荐', exact: true }).click();
  await expect(page.getByRole('heading', { name: '老乡鸡万达店', level: 2 })).toBeVisible();
  await page.getByRole('button', { name: '就吃这个' }).click();
  await expect(page.getByRole('status').filter({ hasText: '已记入选择记录' })).toBeVisible();

  return detailHref!;
}

async function assertNoHorizontalOverflow(page: Page): Promise<void> {
  const widths = await page.evaluate(() => ({
    htmlClient: document.documentElement.clientWidth,
    htmlScroll: document.documentElement.scrollWidth,
    bodyClient: document.body.clientWidth,
    bodyScroll: document.body.scrollWidth,
  }));

  expect(widths.htmlScroll, 'documentElement 存在横向滚动').toBe(widths.htmlClient);
  expect(widths.bodyScroll, 'body 存在横向滚动').toBe(widths.bodyClient);
}

async function assertTouchTargets(page: Page): Promise<void> {
  const tooSmall = await page.locator('a, button, input, select, textarea, summary').evaluateAll((elements) =>
    elements.flatMap((element) => {
      const htmlElement = element as HTMLElement;
      const style = getComputedStyle(htmlElement);
      const ownRect = htmlElement.getBoundingClientRect();
      const keyboardOnlySkipLink = htmlElement.matches('a[href="#main-content"]');
      const visuallyHidden =
        style.display === 'none' ||
        style.visibility === 'hidden' ||
        style.clip !== 'auto' ||
        style.clipPath !== 'none';
      if (keyboardOnlySkipLink || visuallyHidden || ownRect.width === 0 || ownRect.height === 0) return [];

      let targetRect = ownRect;
      if (htmlElement instanceof HTMLInputElement && ['checkbox', 'radio'].includes(htmlElement.type)) {
        const label = htmlElement.closest('label') ??
          (htmlElement.id ? document.querySelector<HTMLLabelElement>(`label[for="${CSS.escape(htmlElement.id)}"]`) : null);
        if (label) targetRect = label.getBoundingClientRect();
      }
      if (targetRect.width >= 43.5 && targetRect.height >= 43.5) return [];

      const name =
        htmlElement.getAttribute('aria-label') ??
        htmlElement.getAttribute('title') ??
        htmlElement.textContent?.trim().replace(/\s+/g, ' ').slice(0, 60) ??
        htmlElement.tagName.toLowerCase();
      return [`${htmlElement.tagName.toLowerCase()} “${name}” ${Math.round(targetRect.width)}x${Math.round(targetRect.height)}`];
    }),
  );

  expect(tooSmall, '发现小于 44x44 的可见触控目标').toEqual([]);
}

async function findInteractiveOverlaps(page: Page): Promise<string[]> {
  return page.locator('a, button, input, select, textarea, summary').evaluateAll((elements) => {
    const candidates = elements
      .map((element) => {
        const node = element as HTMLElement;
        const style = getComputedStyle(node);
        const layer = node.closest('nav[aria-label="主要导航"]')
          ? 'bottom-navigation'
          : node.closest('#main-content')
            ? 'main-content'
            : 'overlay';
        return { node, style, rect: node.getBoundingClientRect(), layer };
      })
      .filter(({ style, rect }) =>
        style.display !== 'none' &&
        style.visibility !== 'hidden' &&
        style.clip === 'auto' &&
        style.clipPath === 'none' &&
        rect.width > 0 &&
        rect.height > 0 &&
        rect.bottom > 0 &&
        rect.right > 0 &&
        rect.top < window.innerHeight &&
        rect.left < window.innerWidth,
      );
    const overlaps: string[] = [];

    for (let leftIndex = 0; leftIndex < candidates.length; leftIndex += 1) {
      for (let rightIndex = leftIndex + 1; rightIndex < candidates.length; rightIndex += 1) {
        const left = candidates[leftIndex];
        const right = candidates[rightIndex];
        if (left.node.contains(right.node) || right.node.contains(left.node)) continue;
        if (left.layer !== right.layer) continue;
        const overlapWidth = Math.min(left.rect.right, right.rect.right) - Math.max(left.rect.left, right.rect.left);
        const overlapHeight = Math.min(left.rect.bottom, right.rect.bottom) - Math.max(left.rect.top, right.rect.top);
        if (overlapWidth <= 1 || overlapHeight <= 1) continue;

        const label = (node: HTMLElement) =>
          node.getAttribute('aria-label') ?? node.textContent?.trim().replace(/\s+/g, ' ').slice(0, 30) ?? node.tagName;
        overlaps.push(`${label(left.node)} <> ${label(right.node)}`);
      }
    }
    return overlaps;
  });
}

async function assertMainContentClearsBottomNavigation(page: Page): Promise<void> {
  const overlap = await page.evaluate(() => {
    const navigation = document.querySelector<HTMLElement>('nav[aria-label="主要导航"]');
    const main = document.querySelector<HTMLElement>('#main-content');
    if (!navigation || !main) return null;

    const navigationRect = navigation.getBoundingClientRect();
    const targets = [...main.querySelectorAll<HTMLElement>('a, button, input, select, textarea, summary')]
      .map((node) => ({ node, style: getComputedStyle(node), rect: node.getBoundingClientRect() }))
      .filter(({ style, rect }) =>
        style.display !== 'none' &&
        style.visibility !== 'hidden' &&
        style.clip === 'auto' &&
        style.clipPath === 'none' &&
        rect.width > 0 &&
        rect.height > 0 &&
        rect.bottom > 0 &&
        rect.top < window.innerHeight,
      )
      .sort((left, right) => right.rect.bottom - left.rect.bottom);
    const lastTarget = targets[0];
    if (!lastTarget || lastTarget.rect.bottom <= navigationRect.top + 1) return null;

    const name =
      lastTarget.node.getAttribute('aria-label') ??
      lastTarget.node.textContent?.trim().replace(/\s+/g, ' ').slice(0, 40) ??
      lastTarget.node.tagName;
    return `${name} 底部 ${Math.round(lastTarget.rect.bottom)}px，导航顶部 ${Math.round(navigationRect.top)}px`;
  });

  expect(overlap, '滚动到底后主内容控件被固定底栏遮挡').toBeNull();
}

async function assertNoInteractiveOverlaps(page: Page): Promise<void> {
  await page.evaluate(() => window.scrollTo(0, 0));
  expect(await findInteractiveOverlaps(page), '页面顶部存在交互元素重叠').toEqual([]);
  await page.evaluate(() => window.scrollTo(0, document.documentElement.scrollHeight));
  expect(await findInteractiveOverlaps(page), '页面底部存在交互元素重叠').toEqual([]);
  await assertMainContentClearsBottomNavigation(page);
  await page.evaluate(() => window.scrollTo(0, 0));
}

async function assertKeyboardFocus(page: Page): Promise<void> {
  await page.evaluate(() => (document.activeElement as HTMLElement | null)?.blur());

  for (let index = 0; index < 3; index += 1) {
    await page.keyboard.press('Tab');
    await page.evaluate(
      () => new Promise<void>((resolve) => {
        requestAnimationFrame(() => requestAnimationFrame(() => resolve()));
      }),
    );
    const focus = await page.evaluate(() => {
      const element = document.activeElement as HTMLElement | null;
      if (!element || element === document.body) return null;
      const rect = element.getBoundingClientRect();
      const style = getComputedStyle(element);
      const topElement = document.elementFromPoint(
        Math.min(window.innerWidth - 1, Math.max(0, rect.left + rect.width / 2)),
        Math.min(window.innerHeight - 1, Math.max(0, rect.top + rect.height / 2)),
      );
      return {
        name: element.getAttribute('aria-label') ?? element.textContent?.trim().replace(/\s+/g, ' ').slice(0, 40) ?? element.tagName,
        width: rect.width,
        height: rect.height,
        outlineWidth: Number.parseFloat(style.outlineWidth),
        boxShadow: style.boxShadow,
        unobscured: topElement === element || element.contains(topElement),
      };
    });

    expect(focus, `第 ${index + 1} 次 Tab 没有进入可聚焦元素`).not.toBeNull();
    expect(focus?.width).toBeGreaterThan(0);
    expect(focus?.height).toBeGreaterThan(0);
    expect(
      (focus?.outlineWidth ?? 0) > 0 || focus?.boxShadow !== 'none',
      `${focus?.name} 没有可见焦点样式`,
    ).toBe(true);
    expect(focus?.unobscured, `${focus?.name} 的焦点被其他元素遮挡`).toBe(true);
  }
}

async function assertAccessible(page: Page): Promise<void> {
  const result = await new AxeBuilder({ page })
    .withTags(['wcag2a', 'wcag2aa', 'wcag21a', 'wcag21aa', 'wcag22aa'])
    .analyze();
  const violations = result.violations.map((violation) => ({
    id: violation.id,
    impact: violation.impact,
    targets: violation.nodes.map((node) => node.target.join(' ')),
  }));
  expect(violations, 'axe 检测到 WCAG A/AA 问题').toEqual([]);
}

for (const viewport of viewports) {
  test(`${viewport.label} 核心页面无溢出、遮挡并可通过键盘与 WCAG AA 检查`, async ({ page }) => {
    test.setTimeout(120_000);
    await page.setViewportSize({ width: viewport.width, height: viewport.height });
    const detailHref = await preparePopulatedState(page);
    const checks: RouteCheck[] = [
      { path: '/', heading: '今天吃什么', readyText: /当前筛选 1 家/ },
      { path: '/shops', heading: '店铺', readyText: '1 家' },
      { path: '/shops/add', heading: '添加店铺' },
      { path: detailHref, heading: '老乡鸡万达店' },
      { path: '/captures', heading: '采集', readyText: '1 次采集 · 0 条待处理' },
      { path: '/history', heading: '记录', readyText: '1 条行为记录' },
      { path: '/settings', heading: '设置', readyText: '1 个区域' },
      { path: '/offline', heading: '当前无法打开这个页面' },
    ];

    for (const check of checks) {
      await page.goto(check.path, { waitUntil: 'domcontentloaded' });
      await waitForAppReady(page);
      await expect(page).toHaveURL(new URL(check.path, page.url()).href);
      await expect(page.getByRole('heading', { name: check.heading, level: 1 })).toBeVisible();
      if (check.readyText !== undefined) {
        await expect(page.getByText(check.readyText, { exact: typeof check.readyText === 'string' })).toBeVisible();
      }

      await assertNoHorizontalOverflow(page);
      await assertTouchTargets(page);
      await assertNoInteractiveOverlaps(page);
      await assertKeyboardFocus(page);
      await assertAccessible(page);
    }
  });
}
