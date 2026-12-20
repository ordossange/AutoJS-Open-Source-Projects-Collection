// e2e/variable-select.spec.ts
import { test, expect } from '@playwright/test';
import {
  createProjectViaAPI,
  deleteProjectViaAPI,
  navigateToEditor,
  addNodeFromPanel,
} from './fixtures/test-helpers';

test.describe('变量选择 UI', () => {
  let projectId: string;
  const createdIds: string[] = [];

  test.beforeEach(async ({ request }) => {
    const ts = Date.now();
    const project = await createProjectViaAPI(
      request,
      `var_test_${ts}`,
      `变量测试_${ts}`,
    );
    projectId = project.id;
    createdIds.push(projectId);
  });

  test.afterEach(async ({ request }) => {
    for (const id of createdIds) {
      await deleteProjectViaAPI(request, id);
    }
    createdIds.length = 0;
  });

  test('通过 inline 展开添加变量', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // ProjectSettings is the default panel when nothing is selected
    await expect(page.getByTestId('btn-add-variable')).toBeVisible();

    // Click add variable button
    await page.getByTestId('btn-add-variable').click();

    // Verify inline row appears
    await expect(page.getByTestId('add-variable-row')).toBeVisible();

    // Type variable name
    await page.getByTestId('input-variable-name').fill('count');

    // Confirm
    await page.getByTestId('btn-confirm-var').click();

    // Verify variable appears in list (the readonly input shows "count")
    await expect(
      page.getByTestId('property-panel').locator('input[value="count"]'),
    ).toBeVisible();
  });

  test('拒绝重复变量名', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // ProjectSettings is the default panel — add a variable first
    await page.getByTestId('btn-add-variable').click();
    await page.getByTestId('input-variable-name').fill('score');
    await page.getByTestId('btn-confirm-var').click();

    // Try to add duplicate
    await page.getByTestId('btn-add-variable').click();
    await page.getByTestId('input-variable-name').fill('score');

    // Verify error message appears
    await expect(page.getByTestId('var-error')).toContainText('已存在');

    // Verify confirm button is disabled
    await expect(page.getByTestId('btn-confirm-var')).toBeDisabled();
  });

  test('Action 变量下拉选择', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // ProjectSettings is the default panel — add a variable first
    await page.getByTestId('btn-add-variable').click();
    await page.getByTestId('input-variable-name').fill('count');
    await page.getByTestId('btn-confirm-var').click();

    // Add a transition node and select it (this hides ProjectSettings)
    await addNodeFromPanel(page, 'transition', 300, 200);
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    // Add an action
    await page.getByTestId('btn-add-action').click();

    // Click the action row to open edit modal
    await page.getByTestId('transition-properties')
      .locator('.bg-slate-900.border.border-slate-600.rounded-md')
      .last()
      .click();

    // Change action type to Variable +
    await page.locator('select').first().selectOption('incWith');

    // Verify VariableSelect dropdown appears
    await expect(page.getByTestId('select-variable')).toBeVisible();

    // Select a variable
    await page.getByTestId('select-variable').selectOption('count');

    // Verify the select has the correct value
    await expect(page.getByTestId('select-variable')).toHaveValue('count');
  });

  test('if 条件变量下拉选择', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // ProjectSettings is the default panel — add a variable first
    await page.getByTestId('btn-add-variable').click();
    await page.getByTestId('input-variable-name').fill('level');
    await page.getByTestId('btn-confirm-var').click();

    // Add a transition node and select it (this hides ProjectSettings)
    await addNodeFromPanel(page, 'transition', 300, 200);
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    // Add a check
    await page.getByTestId('btn-add-check').click();

    // Click the check row to open edit modal
    await page.getByTestId('transition-properties')
      .locator('.bg-slate-900.border.border-slate-600.rounded-md')
      .first()
      .click();

    // Change method to "if" (Variable condition)
    await page.locator('select').first().selectOption('if');

    // Verify VariableSelect dropdown appears
    await expect(page.getByTestId('select-variable')).toBeVisible();

    // Select a variable
    await page.getByTestId('select-variable').selectOption('level');

    // Verify the select has the correct value
    await expect(page.getByTestId('select-variable')).toHaveValue('level');
  });

  test('无变量时下拉框禁用', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a transition node, add action, switch to incWith
    await addNodeFromPanel(page, 'transition', 300, 200);
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    await page.getByTestId('btn-add-action').click();
    await page.getByTestId('transition-properties')
      .locator('.bg-slate-900.border.border-slate-600.rounded-md')
      .last()
      .click();

    await page.locator('select').first().selectOption('incWith');

    // VariableSelect should be disabled (no variables defined)
    await expect(page.getByTestId('select-variable')).toBeDisabled();
  });

  test('保存时阻止未定义变量引用', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // ProjectSettings is default — add a variable first
    await page.getByTestId('btn-add-variable').click();
    await page.getByTestId('input-variable-name').fill('temp');
    await page.getByTestId('btn-confirm-var').click();

    // Add transition with incWith action selecting 'temp'
    await addNodeFromPanel(page, 'transition', 300, 200);
    await page.getByTestId('transition-node').first().click();
    await expect(page.getByTestId('transition-properties')).toBeVisible();

    await page.getByTestId('btn-add-action').click();
    await page.getByTestId('transition-properties')
      .locator('.bg-slate-900.border.border-slate-600.rounded-md')
      .last()
      .click();
    await page.locator('select').first().selectOption('incWith');
    await page.getByTestId('select-variable').selectOption('temp');
    // Save in modal
    await page.getByRole('button', { name: '保存' }).last().click();

    // Deselect node — click canvas background to return to ProjectSettings
    await page.getByTestId('flow-canvas').click({ position: { x: 50, y: 50 } });
    await expect(page.getByTestId('btn-add-variable')).toBeVisible();

    // Remove the variable (click 'x' next to 'temp')
    await page.locator('input[value="temp"]').locator('..').locator('button').click();

    // Try to save
    await page.getByTestId('btn-save').click();

    // Verify error message appears
    await expect(page.getByTestId('save-status').locator('..')).toContainText(
      '未定义的变量引用',
    );
  });
});
