import { test, expect, type Locator, type Page } from '@playwright/test';
import { createProjectViaAPI, deleteProjectViaAPI, navigateToEditor, addNodeFromPanel } from './fixtures/test-helpers';

/**
 * Helper: get the transition node ID from the exposed store.
 */
async function getTransitionNodeId(page: Page): Promise<string> {
  return page.evaluate(() => {
    const store = (window as any).__editorStore;
    const state = store.getState();
    const node = state.nodes.find((n: any) => n.type === 'transition');
    return node?.id ?? '';
  });
}

/**
 * Helper: get the IDLE state node ID from the exposed store.
 */
async function getStateNodeId(page: Page): Promise<string> {
  return page.evaluate(() => {
    const store = (window as any).__editorStore;
    const state = store.getState();
    const node = state.nodes.find((n: any) => n.type === 'state');
    return node?.id ?? '';
  });
}

/**
 * Helper: call moveTransitionCheck via the store.
 */
async function moveCheck(page: Page, nodeId: string, from: number, to: number) {
  await page.evaluate(({ nodeId, from, to }) => {
    const store = (window as any).__editorStore;
    store.getState().moveTransitionCheck(nodeId, from, to);
  }, { nodeId, from, to });
}

/**
 * Helper: call moveAction via the store.
 */
async function moveAction(page: Page, nodeId: string, from: number, to: number) {
  await page.evaluate(({ nodeId, from, to }) => {
    const store = (window as any).__editorStore;
    store.getState().moveAction(nodeId, from, to);
  }, { nodeId, from, to });
}

/**
 * Helper: call moveEntryCheck via the store.
 */
async function moveEntryCheck(page: Page, nodeId: string, from: number, to: number) {
  await page.evaluate(({ nodeId, from, to }) => {
    const store = (window as any).__editorStore;
    store.getState().moveEntryCheck(nodeId, from, to);
  }, { nodeId, from, to });
}

/**
 * Helper: get the check/action summary texts from the property panel, in order.
 */
async function getCheckSummaries(panel: Locator): Promise<string[]> {
  return panel.locator('span.text-slate-400').allTextContents();
}

test.describe('排序功能', () => {
  let projectId: string;
  const createdIds: string[] = [];

  test.beforeEach(async ({ request }) => {
    const ts = Date.now();
    const project = await createProjectViaAPI(request, `reorder_test_${ts}`, `排序测试_${ts}`);
    projectId = project.id;
    createdIds.push(projectId);
  });

  test.afterEach(async ({ request }) => {
    for (const id of createdIds) {
      await deleteProjectViaAPI(request, id);
    }
    createdIds.length = 0;
  });

  test('Transition checks 排序', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node
    await addNodeFromPanel(page, 'transition', 300, 200);
    await expect(page.getByTestId('transition-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    const panel = page.getByTestId('transition-properties');
    const transitionNodeId = await getTransitionNodeId(page);

    // Default placeholder has 0 checks. Add 3 checks.
    await page.getByTestId('btn-add-check').click();
    await page.getByTestId('btn-add-check').click();
    await page.getByTestId('btn-add-check').click();

    // Make checks visually distinct: provide complete check objects
    await page.evaluate(({ nodeId }) => {
      const store = (window as any).__editorStore;
      store.getState().updateTransitionCheck(nodeId, 0, { method: 'ocr', region: [0, 0, 100, 100], expects: ['hello'] });
      store.getState().updateTransitionCheck(nodeId, 1, { method: 'image', template: 'template_a' });
      store.getState().updateTransitionCheck(nodeId, 2, { method: 'color', targets: [{ x: 0, y: 0, color: '#fff' }], grid: {} });
    }, { nodeId: transitionNodeId });

    // Wait for React to render
    await page.waitForTimeout(500);

    // Verify initial order (summaries start with method name like "ocr [...]", "image ...", "color ...")
    const summaries = await getCheckSummaries(panel);
    const checkSummaries = summaries.filter(s => s.startsWith('ocr') || s.startsWith('image') || s.startsWith('color'));
    expect(checkSummaries).toHaveLength(3);
    expect(checkSummaries[0]).toMatch(/^ocr/);
    expect(checkSummaries[1]).toMatch(/^image/);
    expect(checkSummaries[2]).toMatch(/^color/);

    // Move check at index 0 (ocr) down to index 1
    await moveCheck(page, transitionNodeId, 0, 1);
    await page.waitForTimeout(500);

    // Verify new order: image, ocr, color
    const newSummaries = await getCheckSummaries(panel);
    const newCheckSummaries = newSummaries.filter(s => s.startsWith('ocr') || s.startsWith('image') || s.startsWith('color'));
    expect(newCheckSummaries).toHaveLength(3);
    expect(newCheckSummaries[0]).toMatch(/^image/);
    expect(newCheckSummaries[1]).toMatch(/^ocr/);
    expect(newCheckSummaries[2]).toMatch(/^color/);
  });

  test('Transition actions 排序', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node
    await addNodeFromPanel(page, 'transition', 300, 200);
    await expect(page.getByTestId('transition-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    const panel = page.getByTestId('transition-properties');
    const transitionNodeId = await getTransitionNodeId(page);

    // Default has 0 actions. Add 2 actions.
    await page.getByTestId('btn-add-action').click();
    await page.getByTestId('btn-add-action').click();

    // Make actions visually distinct: wait 100ms vs wait 200ms
    await page.evaluate(({ nodeId }) => {
      const store = (window as any).__editorStore;
      store.getState().updateAction(nodeId, 0, { type: 'wait', ms: 100 });
      store.getState().updateAction(nodeId, 1, { type: 'wait', ms: 200 });
    }, { nodeId: transitionNodeId });

    // Wait for React to render
    await page.waitForTimeout(500);

    // Verify initial order
    const summaries = await getCheckSummaries(panel);
    const actionSummaries = summaries.filter(s => s.startsWith('wait'));
    expect(actionSummaries).toEqual(['wait 100ms', 'wait 200ms']);

    // Move action at index 1 (wait 200ms) up to index 0
    await moveAction(page, transitionNodeId, 1, 0);
    await page.waitForTimeout(500);

    // Verify new order: wait 200ms, wait 100ms
    const newSummaries = await getCheckSummaries(panel);
    const newActionSummaries = newSummaries.filter(s => s.startsWith('wait'));
    expect(newActionSummaries).toEqual(['wait 200ms', 'wait 100ms']);
  });

  test('State entry checks 排序', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Default state IDLE has 1 entry check. Click to select it.
    await page.getByTestId('state-node').first().click();
    await expect(page.getByTestId('state-properties')).toBeVisible();

    const panel = page.getByTestId('state-properties');
    const stateNodeId = await getStateNodeId(page);

    // IDLE already has 1 entry check. Add 2 more for a total of 3.
    await page.getByTestId('btn-add-entry-check').click();
    await page.getByTestId('btn-add-entry-check').click();

    // Make entry checks visually distinct: provide complete check objects
    await page.evaluate(({ nodeId }) => {
      const store = (window as any).__editorStore;
      store.getState().updateEntryCheck(nodeId, 0, { method: 'ocr', region: [0, 0, 100, 100], expects: ['hello'] });
      store.getState().updateEntryCheck(nodeId, 1, { method: 'image', template: 'template_a' });
      store.getState().updateEntryCheck(nodeId, 2, { method: 'color', targets: [{ x: 0, y: 0, color: '#fff' }], grid: {} });
    }, { nodeId: stateNodeId });

    // Wait for React to render
    await page.waitForTimeout(500);

    // Verify initial order
    const summaries = await getCheckSummaries(panel);
    const checkSummaries = summaries.filter(s => s.startsWith('ocr') || s.startsWith('image') || s.startsWith('color'));
    expect(checkSummaries).toHaveLength(3);
    expect(checkSummaries[0]).toMatch(/^ocr/);
    expect(checkSummaries[1]).toMatch(/^image/);
    expect(checkSummaries[2]).toMatch(/^color/);

    // Move entry check at index 0 (ocr) down to index 1
    await moveEntryCheck(page, stateNodeId, 0, 1);
    await page.waitForTimeout(500);

    // Verify new order: image, ocr, color
    const newSummaries = await getCheckSummaries(panel);
    const newCheckSummaries = newSummaries.filter(s => s.startsWith('ocr') || s.startsWith('image') || s.startsWith('color'));
    expect(newCheckSummaries).toHaveLength(3);
    expect(newCheckSummaries[0]).toMatch(/^image/);
    expect(newCheckSummaries[1]).toMatch(/^ocr/);
    expect(newCheckSummaries[2]).toMatch(/^color/);
  });

  test('边界禁用状态', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node and select it
    await addNodeFromPanel(page, 'transition', 300, 200);
    await expect(page.getByTestId('transition-node').first()).toBeVisible();
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    const panel = page.getByTestId('transition-properties');

    // Add 3 checks
    await page.getByTestId('btn-add-check').click();
    await page.getByTestId('btn-add-check').click();
    await page.getByTestId('btn-add-check').click();

    // Verify #1, #2, #3 exist
    await expect(panel.locator('span:has-text("#1 ")')).toBeVisible();
    await expect(panel.locator('span:has-text("#2 ")')).toBeVisible();
    await expect(panel.locator('span:has-text("#3 ")')).toBeVisible();

    // Find rows by their #N position text
    const row1 = panel.locator('span:has-text("#1 ")').first().locator('xpath=../..');
    const row2 = panel.locator('span:has-text("#2 ")').first().locator('xpath=../..');
    const row3 = panel.locator('span:has-text("#3 ")').first().locator('xpath=../..');

    // First row: up button disabled, down button enabled
    await expect(row1.locator('button:has-text("▲")')).toBeDisabled();
    await expect(row1.locator('button:has-text("▼")')).toBeEnabled();

    // Middle row: both buttons enabled
    await expect(row2.locator('button:has-text("▲")')).toBeEnabled();
    await expect(row2.locator('button:has-text("▼")')).toBeEnabled();

    // Last row: up enabled, down disabled
    await expect(row3.locator('button:has-text("▲")')).toBeEnabled();
    await expect(row3.locator('button:has-text("▼")')).toBeDisabled();
  });

  test('排序后保存并重新加载', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node
    await addNodeFromPanel(page, 'transition', 300, 200);
    await expect(page.getByTestId('transition-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    const panel = page.getByTestId('transition-properties');
    const transitionNodeId = await getTransitionNodeId(page);

    // Default has 0 actions. Add 2 actions.
    await page.getByTestId('btn-add-action').click();
    await page.getByTestId('btn-add-action').click();

    // Make actions visually distinct
    await page.evaluate(({ nodeId }) => {
      const store = (window as any).__editorStore;
      store.getState().updateAction(nodeId, 0, { type: 'wait', ms: 100 });
      store.getState().updateAction(nodeId, 1, { type: 'wait', ms: 200 });
    }, { nodeId: transitionNodeId });

    // Wait for React to render
    await page.waitForTimeout(500);

    // Verify initial order
    const summaries = await getCheckSummaries(panel);
    const actionSummaries = summaries.filter(s => s.startsWith('wait'));
    expect(actionSummaries).toEqual(['wait 100ms', 'wait 200ms']);

    // Move action at index 0 (wait 100ms) down to index 1
    await moveAction(page, transitionNodeId, 0, 1);
    await page.waitForTimeout(500);

    // Verify reorder took effect
    const reorderedSummaries = await getCheckSummaries(panel);
    const reorderedActionSummaries = reorderedSummaries.filter(s => s.startsWith('wait'));
    expect(reorderedActionSummaries).toEqual(['wait 200ms', 'wait 100ms']);

    // Save the project - click the save button directly
    await page.getByTestId('btn-save').click();

    // Wait for save to complete
    await expect(page.getByTestId('save-status')).toContainText('已保存', { timeout: 10000 });

    // Reload the page
    await page.reload();
    await expect(page.getByTestId('flow-canvas')).toBeVisible();

    // Select the transition node again
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    // Verify action order is preserved after reload
    const reloadedPanel = page.getByTestId('transition-properties');
    const reloadedSummaries = await getCheckSummaries(reloadedPanel);
    const reloadedActionSummaries = reloadedSummaries.filter(s => s.startsWith('wait'));
    expect(reloadedActionSummaries).toEqual(['wait 200ms', 'wait 100ms']);
  });
});
