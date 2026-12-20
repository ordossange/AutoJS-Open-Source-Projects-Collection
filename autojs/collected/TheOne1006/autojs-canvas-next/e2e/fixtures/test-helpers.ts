import { type Page, type APIRequestContext, expect, request as playwrightRequest } from '@playwright/test';

/**
 * Create a project via API (fast setup for tests).
 * Returns the project data including id.
 */
export async function createProjectViaAPI(
  request: APIRequestContext,
  name: string,
  displayName?: string,
  desc = '',
) {
  const response = await request.post('/api/projects', {
    data: { name, displayName: displayName || name, desc },
  });
  expect(response.ok()).toBeTruthy();
  return response.json();
}

/**
 * Delete a project via API (cleanup after tests).
 */
export async function deleteProjectViaAPI(
  request: APIRequestContext,
  projectId: string,
) {
  await request.delete(`/api/projects/${projectId}`);
}

/**
 * Navigate to the editor page for a project and wait for it to fully load.
 * Waits for the API response and the canvas to render.
 */
export async function navigateToEditor(page: Page, projectId: string) {
  const responsePromise = page.waitForResponse(`**/api/projects/${projectId}`);
  await page.goto(`/projects/${projectId}`);
  const response = await responsePromise;
  expect(response.ok()).toBeTruthy();

  // Wait for canvas to render
  await expect(page.getByTestId('flow-canvas')).toBeVisible();
}

/**
 * Simulate dragging a node from the sidebar panel onto the canvas.
 * Uses low-level mouse events because React Flow uses d3-drag internally,
 * which requires incremental mouse movement (steps) to detect the gesture.
 *
 * @param nodeType - 'state' or 'transition'
 * @param canvasX - Target X position relative to the canvas element
 * @param canvasY - Target Y position relative to the canvas element
 */
export async function addNodeFromPanel(
  page: Page,
  nodeType: 'state' | 'transition',
  canvasX: number,
  canvasY: number,
) {
  const dragSource = page.getByTestId(`draggable-${nodeType}`);
  const canvas = page.getByTestId('flow-canvas');
  const canvasBox = await canvas.boundingBox();
  if (!canvasBox) throw new Error('Canvas not found');

  const targetX = canvasBox.x + canvasX;
  const targetY = canvasBox.y + canvasY;

  // Hover over the drag source first
  await dragSource.hover();

  // Simulate drag: down on source → move to canvas target → up
  await page.mouse.down();
  await page.mouse.move(targetX, targetY, { steps: 15 });
  await page.mouse.up();
}

/**
 * Wait for the React Flow canvas to be ready (visible and rendered).
 */
export async function waitForCanvasReady(page: Page) {
  await expect(page.getByTestId('flow-canvas')).toBeVisible();
}

/**
 * Delete ALL projects via API. Used in beforeAll to ensure clean slate.
 */
export async function cleanupAllProjects(request: APIRequestContext): Promise<void> {
  const response = await request.get('/api/projects');
  const projects = await response.json();
  for (const project of projects) {
    await request.delete(`/api/projects/${project.id}`);
  }
}

/**
 * Create a short-lived API request context for use in test.beforeAll.
 * Playwright's `request` fixture is test-scoped and not available in beforeAll,
 * so we create one manually. Must call .dispose() after use.
 */
export async function createCleanupContext(): Promise<APIRequestContext> {
  return playwrightRequest.newContext({
    baseURL: 'http://localhost:3000',
  });
}
