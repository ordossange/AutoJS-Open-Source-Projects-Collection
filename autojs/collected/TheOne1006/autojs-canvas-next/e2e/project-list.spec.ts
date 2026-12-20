import { test, expect } from '@playwright/test';
import { createProjectViaAPI, deleteProjectViaAPI } from './fixtures/test-helpers';

test.describe('项目列表页', () => {
  const createdProjectIds: string[] = [];

  test.afterEach(async ({ request }) => {
    for (const id of createdProjectIds) {
      await deleteProjectViaAPI(request, id);
    }
    createdProjectIds.length = 0;
  });

  test('首页加载显示项目列表', async ({ page, request }) => {
    const project = await createProjectViaAPI(request, 'display_list_test', '显示列表测试');
    createdProjectIds.push(project.id);

    await page.goto('/');

    // Verify project card appears
    const card = page.getByTestId('project-card').filter({ hasText: '显示列表测试' });
    await expect(card).toBeVisible();
  });

  test('创建新项目', async ({ page }) => {
    const uniqueName = `new_e2e_${Date.now()}`;
    const uniqueDisplayName = `新建E2E项目_${Date.now()}`;
    await page.goto('/');

    // Click new project button
    await page.getByTestId('btn-new-project').click();

    // Verify dialog appears
    await expect(page.getByTestId('input-project-name')).toBeVisible();

    // Fill in project name and display name
    await page.getByTestId('input-project-name').fill(uniqueName);
    await page.getByTestId('input-display-name').fill(uniqueDisplayName);

    // Click create
    await page.getByTestId('btn-create-submit').click();

    // Verify new project card shows displayName
    const card = page.getByTestId('project-card').filter({ hasText: uniqueDisplayName });
    await expect(card).toBeVisible();
  });

  test('name 输入中文时自动过滤', async ({ page }) => {
    await page.goto('/');

    await page.getByTestId('btn-new-project').click();
    await expect(page.getByTestId('input-project-name')).toBeVisible();

    // fill 触发 onChange，中文字符被过滤
    await page.getByTestId('input-project-name').fill('组队试炼');
    await expect(page.getByTestId('input-project-name')).toHaveValue('');

    // 混合输入：英文保留，中文过滤
    await page.getByTestId('input-project-name').fill('test_组队试炼_123');
    await expect(page.getByTestId('input-project-name')).toHaveValue('test__123');

    // 验证提交按钮禁用（name 为空时）
    await page.getByTestId('input-project-name').fill('');
    await expect(page.getByTestId('btn-create-submit')).toBeDisabled();
  });

  test('name 为空时提交按钮禁用', async ({ page }) => {
    await page.goto('/');

    await page.getByTestId('btn-new-project').click();
    await expect(page.getByTestId('input-project-name')).toBeVisible();

    // Submit button should be disabled when empty
    await expect(page.getByTestId('btn-create-submit')).toBeDisabled();

    // Fill name only, displayName empty -> still disabled
    await page.getByTestId('input-project-name').fill('test_project');
    await expect(page.getByTestId('btn-create-submit')).toBeDisabled();

    // Fill displayName -> now enabled
    await page.getByTestId('input-display-name').fill('测试项目');
    await expect(page.getByTestId('btn-create-submit')).toBeEnabled();
  });

  test('点击项目卡片进入编辑器', async ({ page, request }) => {
    const ts = Date.now();
    const project = await createProjectViaAPI(request, `editor_test_${ts}`, `编辑器测试_${ts}`);
    createdProjectIds.push(project.id);

    await page.goto('/');

    // Click on the first matching project card (card shows displayName)
    const card = page.getByTestId('project-card').filter({ hasText: project.displayName }).first();
    await card.click();

    // Verify navigation to editor
    await expect(page).toHaveURL(/\/projects\/[\w-]+/);

    // Verify canvas loads
    await expect(page.getByTestId('flow-canvas')).toBeVisible();

    // Verify toolbar is present
    await expect(page.getByTestId('toolbar')).toBeVisible();
  });

  test('编辑器返回首页', async ({ page, request }) => {
    const project = await createProjectViaAPI(request, 'back_test', '返回测试');
    createdProjectIds.push(project.id);

    // Navigate to editor directly
    await page.goto(`/projects/${project.id}`);
    await expect(page.getByTestId('flow-canvas')).toBeVisible();

    // Click back button
    await page.getByTestId('btn-back').click();

    // Verify we're back on the home page
    await expect(page).toHaveURL('/');
    await expect(page.getByTestId('project-grid')).toBeVisible();
  });

  test('删除项目', async ({ page, request }) => {
    const ts2 = Date.now();
    const project = await createProjectViaAPI(request, `delete_test_${ts2}`, `删除测试_${ts2}`);

    await page.goto('/');

    // Verify project exists (card shows displayName)
    const card = page.getByTestId('project-card').filter({ hasText: project.displayName }).first();
    await expect(card).toBeVisible();

    // Hover over the project card to reveal delete button
    await card.hover();

    // Click delete button
    await card.getByTestId('btn-delete-project').click();

    // Verify project is gone
    await expect(card).not.toBeVisible();
  });
});
