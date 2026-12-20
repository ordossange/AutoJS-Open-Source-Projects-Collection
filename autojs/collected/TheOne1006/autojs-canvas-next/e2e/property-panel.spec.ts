import { test, expect } from '@playwright/test';
import { createProjectViaAPI, deleteProjectViaAPI, navigateToEditor, addNodeFromPanel } from './fixtures/test-helpers';

test.describe('属性面板编辑', () => {
  let projectId: string;
  const createdIds: string[] = [];

  test.beforeEach(async ({ request }) => {
    const ts = Date.now();
    const project = await createProjectViaAPI(request, `prop_test_${ts}`, `属性测试_${ts}`);
    projectId = project.id;
    createdIds.push(projectId);
  });

  test.afterEach(async ({ request }) => {
    for (const id of createdIds) {
      await deleteProjectViaAPI(request, id);
    }
    createdIds.length = 0;
  });

  test('修改 State 名称', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a state node
    await addNodeFromPanel(page, 'state', 300, 200);
    await expect(page.getByTestId('state-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('state-node').first().click();

    // Verify state properties panel is visible
    await expect(page.getByTestId('state-properties')).toBeVisible();

    // Clear and type new name
    const nameInput = page.getByTestId('input-state-name');
    await nameInput.clear();
    await nameInput.fill('RUNNING');

    // Verify canvas node text updates
    await expect(page.getByTestId('state-node').first()).toContainText('RUNNING');
  });

  test('切换 isTerminal', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a state node
    await addNodeFromPanel(page, 'state', 300, 200);
    await expect(page.getByTestId('state-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('state-node').first().click();
    await expect(page.getByTestId('state-properties')).toBeVisible();

    // Click terminal checkbox
    await page.getByTestId('checkbox-terminal').click();

    // Verify the node shows terminal state (contains "Terminal" text or red styling)
    const node = page.getByTestId('state-node').first();
    await expect(node).toContainText('Terminal');
  });

  test('添加检测条件', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node
    await addNodeFromPanel(page, 'transition', 300, 200);
    await expect(page.getByTestId('transition-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('transition-node').first().click();

    // Verify transition properties panel
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    // Click add check button — this immediately adds a default "nothing" check
    await page.getByTestId('btn-add-check').click();

    // Verify a check summary row appears in the list (shows "nothing" for default check)
    await expect(page.getByTestId('transition-properties').locator('text=nothing')).toBeVisible();
  });

  test('添加操作', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node
    await addNodeFromPanel(page, 'transition', 300, 200);
    await expect(page.getByTestId('transition-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    // Click add action button — this immediately adds a default "wait 1000ms" action
    await page.getByTestId('btn-add-action').click();

    // Verify an action summary row appears in the list (shows "wait 1000ms" for default action)
    await expect(page.getByTestId('transition-properties').locator('text=wait 1000ms')).toBeVisible();
  });
});
