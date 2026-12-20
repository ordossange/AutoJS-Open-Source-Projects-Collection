import { test, expect } from '@playwright/test';
import { createProjectViaAPI, deleteProjectViaAPI, navigateToEditor, addNodeFromPanel } from './fixtures/test-helpers';

test.describe('编辑器画布节点操作', () => {
  let projectId: string;
  const createdIds: string[] = [];

  test.beforeEach(async ({ request }) => {
    const ts = Date.now();
    const project = await createProjectViaAPI(request, `canvas_test_${ts}`, `画布测试_${ts}`);
    projectId = project.id;
    createdIds.push(projectId);
  });

  test.afterEach(async ({ request }) => {
    for (const id of createdIds) {
      await deleteProjectViaAPI(request, id);
    }
    createdIds.length = 0;
  });

  test('拖拽 State 节点到画布', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Record initial count (default projects have IDLE + ERROR state nodes)
    const initialCount = await page.getByTestId('state-node').count();

    await addNodeFromPanel(page, 'state', 300, 200);

    // Verify exactly one new state node was added
    await expect(page.getByTestId('state-node')).toHaveCount(initialCount + 1);
  });

  test('拖拽 Transition 节点到画布', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Record initial count (default projects have 1 ERROR self-loop transition)
    const initialCount = await page.getByTestId('transition-node').count();

    await addNodeFromPanel(page, 'transition', 400, 200);

    // Verify exactly one new transition node was added
    await expect(page.getByTestId('transition-node')).toHaveCount(initialCount + 1);
  });

  test('点击节点选中显示属性面板', async ({ page }) => {
    await navigateToEditor(page, projectId);

    const initialCount = await page.getByTestId('state-node').count();

    // Add a state node
    await addNodeFromPanel(page, 'state', 300, 200);
    await expect(page.getByTestId('state-node')).toHaveCount(initialCount + 1);

    // Click on the newly added node (last in DOM order)
    await page.getByTestId('state-node').last().click();

    // Verify property panel shows state properties
    await expect(page.getByTestId('state-properties')).toBeVisible();
  });

  test('连接两个节点创建边', async ({ page }) => {
    await navigateToEditor(page, projectId);

    const initialEdgeCount = await page.locator('.react-flow__edge-path').count();
    const initialStateCount = await page.getByTestId('state-node').count();
    const initialTransCount = await page.getByTestId('transition-node').count();

    // Add a state node and a transition node
    await addNodeFromPanel(page, 'state', 200, 200);
    await addNodeFromPanel(page, 'transition', 400, 200);

    // Wait for both new nodes to render
    await expect(page.getByTestId('state-node')).toHaveCount(initialStateCount + 1);
    await expect(page.getByTestId('transition-node')).toHaveCount(initialTransCount + 1);

    // Use the newly added nodes (last in DOM order)
    const stateNode = page.getByTestId('state-node').last();
    const transNode = page.getByTestId('transition-node').last();

    const stateBox = await stateNode.boundingBox();
    const transBox = await transNode.boundingBox();
    if (!stateBox || !transBox) throw new Error('Nodes not found');

    // Start from right edge of state node
    const startX = stateBox.x + stateBox.width;
    const startY = stateBox.y + stateBox.height / 2;

    // Move to left edge of transition node
    const endX = transBox.x;
    const endY = transBox.y + transBox.height / 2;

    await page.mouse.move(startX, startY);
    await page.mouse.down();
    await page.mouse.move(endX, endY, { steps: 15 });
    await page.mouse.up();

    // Verify a new edge was created
    await expect(page.locator('.react-flow__edge-path')).toHaveCount(initialEdgeCount + 1);
  });

  test('Delete 键删除节点', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // New projects start with 2 default state nodes (IDLE + ERROR)
    const initialCount = await page.getByTestId('state-node').count();

    await addNodeFromPanel(page, 'state', 300, 200);
    await expect(page.getByTestId('state-node').first()).toBeVisible();

    // Verify the new node was added
    await expect(page.getByTestId('state-node')).toHaveCount(initialCount + 1);

    // Click to select the newly added node (last one)
    await page.getByTestId('state-node').last().click();

    // Press Delete key
    await page.keyboard.press('Delete');

    // Verify one node was removed
    await expect(page.getByTestId('state-node')).toHaveCount(initialCount);
  });

  test('保存操作', async ({ page }) => {
    await navigateToEditor(page, projectId);

    const initialCount = await page.getByTestId('state-node').count();

    // Add a node to make the document dirty
    await addNodeFromPanel(page, 'state', 300, 200);
    await expect(page.getByTestId('state-node')).toHaveCount(initialCount + 1);

    // Click save button
    await page.getByTestId('btn-save').click();

    // Verify save status changes
    await expect(page.getByTestId('save-status')).toContainText('已保存');
  });
});
