// GGDS > Security (GGDS Switch), on the website packages/wordpress/test/security-tests.mjs sets up: an "admin"
// account, an administrator who has not logged in for months, a plugin update waiting, and no two-step
// verification. That script runs it in steps, and checks the website itself between them:
// @look: what the check lists, its software record, and that the screen is accessible, at desktop and phone widths
// @fix:  "Fix what can be fixed safely" turns off XML-RPC and the file editor and hides usernames, with an undo
// @undo: "Recent changes" undoes them
import { readFileSync } from 'node:fs';
import AxeBuilder from '@axe-core/playwright';
import { expect, test, type Page } from '@playwright/test';

test.describe.configure({ mode: 'serial', timeout: 120_000 });

async function open(page: Page) {
  // Logged in with a request, not by typing: WordPress's login page moves the focus as it loads, which races typing.
  const base = process.env.WP_URL ?? 'http://localhost:8089';
  await page.context().addCookies([{ name: 'wordpress_test_cookie', value: 'WP Cookie check', url: base }]);
  const res = await page.request.post(`${base}/wp-login.php`, { form: { log: 'admin', pwd: 'admin-password-not-secret', 'wp-submit': 'Log In', testcookie: '1', redirect_to: `${base}/wp-admin/` } });
  expect(res.ok()).toBe(true);
  await page.goto('/wp-admin/admin.php?page=ggds-security');
  await expect(page.getByRole('heading', { level: 1, name: 'Security' })).toBeVisible();
}

/** The row for a check, by its name. */
const row = (page: Page, title: string) => page.locator('.ggds-security__table tbody tr').filter({ has: page.locator('th', { hasText: title }) });

test('the check lists each item with its result in words, what to do and its Volume III clause @look', async ({ page }) => {
  await open(page);
  await expect(page.locator('#adminmenu li.toplevel_page_ggds-switch .wp-submenu a')).toHaveText(['Switch to GGDS', 'Tidy up content', 'Security']);
  await expect(page.locator('.ggds-security__summary')).toHaveText(/^\d+ to fix, \d+ to check, \d+ passed\.$/);

  const twoStep = row(page, 'Two-step verification for administrators');
  await expect(twoStep.locator('.ggds-security__status')).toHaveText('Fail');
  await expect(twoStep).toContainText('Administrators must use two-step verification (Volume III B2.1, F2.4). Install the Two Factor plugin from WordPress.org and turn it on for every administrator');
  await expect(twoStep.locator('.ggds-security__clause')).toContainText('F2.4');

  await expect(row(page, 'Accounts with a default name').locator('.ggds-security__status')).toHaveText('Fail');
  await expect(row(page, 'Accounts with a default name').locator('li')).toHaveText(['admin']);
  await expect(row(page, 'Administrators who have not logged in').locator('li')).toHaveText([/^kofi \(Kofi Mensah\): has not logged in since/]);
  await expect(row(page, 'Updates for plugins and themes')).toContainText(/Hello Dolly .*update to 9\.9/);
  await expect(row(page, 'Plugins and themes not in use')).toContainText('Akismet');
  await expect(row(page, 'XML-RPC').locator('.ggds-security__status')).toHaveText('Warning');
  await expect(row(page, 'File editor in the dashboard').locator('.ggds-security__status')).toHaveText('Fail');
  await expect(row(page, 'Finding usernames').locator('.ggds-security__status')).toHaveText('Warning');

  // One button, which says what it will do, and that nothing is deactivated or deleted.
  await expect(page.getByRole('button', { name: 'Fix what can be fixed safely' })).toBeVisible();
  await expect(page.locator('.wrap')).toContainText('Turn off XML-RPC');
  await expect(page.locator('.wrap')).toContainText('never deactivates or deletes plugins, themes or accounts');

  // The software record: a CSV file for a spreadsheet.
  const [download] = await Promise.all([page.waitForEvent('download'), page.getByRole('link', { name: 'Export software record' }).click()]);
  expect(download.suggestedFilename()).toMatch(/^software-record-localhost-\d{4}-\d{2}-\d{2}\.csv$/);
  const csv = readFileSync(await download.path(), 'utf8');
  expect(csv.split('\n')[0]).toBe('Component,Type,Version,"In use","Update available"');
  expect(csv).toMatch(/^WordPress,core,/m);
  expect(csv).toMatch(/^"?GGDS Switch"?,plugin,[\d.]+,yes,/m);

  // The screen is accessible, and nothing runs off a phone's screen.
  const { violations } = await new AxeBuilder({ page }).include('.ggds-security').withTags(['wcag2a', 'wcag2aa', 'wcag21a', 'wcag21aa', 'wcag22aa']).analyze();
  expect(violations.map((v) => `${v.id}: ${v.nodes.map((n) => n.target.join(' ')).join(', ')}`)).toEqual([]);
  expect(await page.evaluate(() => document.querySelector('.ggds-security')!.scrollWidth - document.querySelector('.ggds-security')!.clientWidth)).toBeLessThanOrEqual(0);
});

test('only a logged-in administrator, from the screen itself, can fix or export @look', async ({ page }) => {
  const base = process.env.WP_URL ?? 'http://localhost:8089';
  // Not logged in: WordPress has no such action for them.
  const res = await page.request.post(`${base}/wp-admin/admin-post.php`, { form: { action: 'ggds_security', do: 'fix' }, maxRedirects: 0 });
  expect(res.status()).toBe(400);
  const record = await page.request.get(`${base}/wp-admin/admin-post.php?action=ggds_security_software`, { maxRedirects: 0 });
  expect(record.status()).toBe(400);
  // Logged in, but without the form's nonce: refused.
  await open(page);
  const forged = await page.request.post(`${base}/wp-admin/admin-post.php`, { form: { action: 'ggds_security', do: 'fix' }, maxRedirects: 0 });
  expect(forged.status()).toBe(403);
  const noNonce = await page.request.get(`${base}/wp-admin/admin-post.php?action=ggds_security_software`, { maxRedirects: 0 });
  expect(noNonce.status()).toBe(403);
  // Nothing changed.
  await page.reload();
  await expect(page.getByRole('button', { name: 'Fix what can be fixed safely' })).toBeVisible();
  await expect(page.locator('.ggds-security__recent')).toHaveCount(0);
});

test('"Fix what can be fixed safely" makes the safe fixes, says what it did, and offers undo @fix', async ({ page }) => {
  await open(page);
  await page.getByRole('button', { name: 'Fix what can be fixed safely' }).click();
  const flash = page.locator('.ggds-security__flash');
  await expect(flash).toContainText('Done: XML-RPC is turned off, the file editor is turned off, and usernames are hidden.');
  await expect(flash.getByRole('button', { name: 'Undo' })).toBeVisible();
  for (const title of ['XML-RPC', 'File editor in the dashboard', 'Finding usernames']) {
    await expect(row(page, title).locator('.ggds-security__status')).toHaveText('Pass');
  }
  await expect(page.locator('.wrap')).toContainText('Nothing left that GGDS Switch can fix safely.');
  // What needs a person is still listed.
  await expect(row(page, 'Accounts with a default name').locator('.ggds-security__status')).toHaveText('Fail');
  await expect(page.locator('.ggds-security__recent tbody tr')).toHaveCount(1);
  // The file editor is gone from the dashboard.
  await page.goto('/wp-admin/theme-editor.php');
  await expect(page.locator('body')).toContainText(/not allowed/i);
});

test('"Recent changes" undoes the fixes @undo', async ({ page }) => {
  await open(page);
  const recent = page.locator('.ggds-security__recent tbody tr').first();
  await recent.getByRole('button', { name: 'Undo' }).click();
  await expect(page.locator('.ggds-security__flash')).toContainText('Undone: XML-RPC, the file editor, and the ways to find usernames are back as before.');
  await expect(row(page, 'XML-RPC').locator('.ggds-security__status')).toHaveText('Warning');
  await expect(row(page, 'File editor in the dashboard').locator('.ggds-security__status')).toHaveText('Fail');
  await expect(page.locator('.ggds-security__recent tbody tr').first()).toContainText(/Undone by admin/);
  await expect(page.getByRole('button', { name: 'Fix what can be fixed safely' })).toBeVisible();
});
