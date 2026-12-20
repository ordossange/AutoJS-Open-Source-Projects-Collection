import { test, expect } from '@playwright/test';
import {
  createProjectViaAPI,
  deleteProjectViaAPI,
  navigateToEditor,
  addNodeFromPanel,
} from './fixtures/test-helpers';

/**
 * Select nodes on the React Flow canvas using rubber-band (box) selection.
 * Shift+drag on the pane creates a selection rectangle.
 */
async function selectNodesByBox(
  page: import('@playwright/test').Page,
  x1: number,
  y1: number,
  x2: number,
  y2: number,
) {
  await page.keyboard.down('Shift');
  await page.mouse.move(x1, y1);
  await page.mouse.down();
  await page.mouse.move(x2, y2, { steps: 10 });
  await page.mouse.up();
  await page.keyboard.up('Shift');
}

test.describe('键盘快捷键', () => {
  let projectId: string;
  const createdIds: string[] = [];

  test.beforeEach(async ({ request }) => {
    const ts = Date.now();
    const project = await createProjectViaAPI(request, `shortcut_test_${ts}`, `快捷键测试_${ts}`);
    projectId = project.id;
    createdIds.push(projectId);
  });

  test.afterEach(async ({ request }) => {
    for (const id of createdIds) {
      await deleteProjectViaAPI(request, id);
    }
    createdIds.length = 0;
  });

  test('G 键分组选中节点', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Count default nodes (IDLE + ERROR) before adding
    const defaultCount = await page.getByTestId('state-node').count();

    // Add 2 state nodes at different positions
    await addNodeFromPanel(page, 'state', 200, 200);
    await addNodeFromPanel(page, 'state', 400, 200);

    // Wait for both new nodes to render
    await expect(page.getByTestId('state-node')).toHaveCount(defaultCount + 2);

    // Get bounding boxes of the two newly added nodes
    const nodeA = page.getByTestId('state-node').nth(defaultCount);
    const nodeB = page.getByTestId('state-node').nth(defaultCount + 1);
    const boxA = await nodeA.boundingBox();
    const boxB = await nodeB.boundingBox();
    if (!boxA || !boxB) throw new Error('Nodes not found');

    // Use rubber-band selection to select both new nodes
    const x1 = Math.min(boxA.x, boxB.x) - 10;
    const y1 = Math.min(boxA.y, boxB.y) - 10;
    const x2 = Math.max(boxA.x + boxA.width, boxB.x + boxB.width) + 10;
    const y2 = Math.max(boxA.y + boxA.height, boxB.y + boxB.height) + 10;

    await selectNodesByBox(page, x1, y1, x2, y2);

    // Press G to group
    await page.keyboard.press('g');

    // Verify a group node appears on canvas
    await expect(page.getByTestId('group-node').first()).toBeVisible({ timeout: 10000 });
  });

  test('Alt+G 取消分组', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Count default nodes (IDLE + ERROR) before adding
    const defaultCount = await page.getByTestId('state-node').count();

    // Add 2 state nodes
    await addNodeFromPanel(page, 'state', 200, 200);
    await addNodeFromPanel(page, 'state', 400, 200);

    await expect(page.getByTestId('state-node')).toHaveCount(defaultCount + 2);

    // Select and group the new nodes
    const nodeA = page.getByTestId('state-node').nth(defaultCount);
    const nodeB = page.getByTestId('state-node').nth(defaultCount + 1);
    const boxA = await nodeA.boundingBox();
    const boxB = await nodeB.boundingBox();
    if (!boxA || !boxB) throw new Error('Nodes not found');

    const x1 = Math.min(boxA.x, boxB.x) - 10;
    const y1 = Math.min(boxA.y, boxB.y) - 10;
    const x2 = Math.max(boxA.x + boxA.width, boxB.x + boxB.width) + 10;
    const y2 = Math.max(boxA.y + boxA.height, boxB.y + boxB.height) + 10;

    await selectNodesByBox(page, x1, y1, x2, y2);
    await page.keyboard.press('g');

    // Verify group exists
    await expect(page.getByTestId('group-node').first()).toBeVisible({ timeout: 10000 });

    // Click the group to select it
    const groupNode = page.getByTestId('group-node').first();
    const groupBox = await groupNode.boundingBox();
    if (!groupBox) throw new Error('Group not found');

    // Click on the group border area (dashed border area)
    await page.mouse.click(groupBox.x + 5, groupBox.y + 5);

    // Press Alt+G to ungroup
    await page.keyboard.press('Alt+g');

    // Verify group is gone
    await expect(page.getByTestId('group-node')).toHaveCount(0);

    // Verify child nodes still exist (default nodes + ungrouped nodes)
    await expect(page.getByTestId('state-node')).toHaveCount(defaultCount + 2);
  });

  test('L 键锁定选中节点', async ({ page }) => {
    await navigateToEditor(page, projectId);

    // Add a state node
    await addNodeFromPanel(page, 'state', 300, 200);
    await expect(page.getByTestId('state-node').first()).toBeVisible();

    // Click to select
    await page.getByTestId('state-node').last().click();

    // Press L to lock
    await page.keyboard.press('l');

    // Verify lock indicator (🔒 emoji) appears on the node
    const node = page.getByTestId('state-node').last();
    await expect(node).toContainText('🔒');
  });
});
