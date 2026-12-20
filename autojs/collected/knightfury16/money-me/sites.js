// Sites where you turned MoneyMe on. Every page you open on those sites converts automatically.
//
// PRIVACY: MoneyMe only gets access to a site after you press Convert there AND approve Chrome's
// own permission prompt for that one site. Turning it off for the site gives the permission back.
// The list of sites is stored on this device only (chrome.storage.local).

const KEY = 'moneyme_sites';
const SCRIPT_ID = 'moneyme-auto';
const PATTERN_RE = /^https?:\/\/[a-z0-9.-]+\/\*$/i;

// "https://www.shop.com/some/page" -> "https://www.shop.com/*" (null for non-web pages)
export function sitePattern(url) {
  try {
    const u = new URL(url);
    if (u.protocol !== 'https:' && u.protocol !== 'http:') return null;
    const p = `${u.protocol}//${u.hostname}/*`;
    return PATTERN_RE.test(p) ? p : null;
  } catch {
    return null;
  }
}

export const siteName = (pattern) => pattern.replace(/^https?:\/\//, '').replace(/\/\*$/, '');

async function readSites() {
  const { [KEY]: list } = await chrome.storage.local.get(KEY);
  return Array.isArray(list) ? list.filter((p) => typeof p === 'string' && PATTERN_RE.test(p)) : [];
}

export async function isSiteOn(pattern) {
  if (!pattern) return false;
  const sites = await readSites();
  return sites.includes(pattern) && (await chrome.permissions.contains({ origins: [pattern] }));
}

export async function addSite(pattern) {
  const sites = await readSites();
  if (!sites.includes(pattern)) await chrome.storage.local.set({ [KEY]: [...sites, pattern] });
  await syncRegistration();
}

export async function removeSite(pattern) {
  const sites = await readSites();
  await chrome.storage.local.set({ [KEY]: sites.filter((p) => p !== pattern) });
  await chrome.permissions.remove({ origins: [pattern] }).catch(() => {}); // give the access back
  await syncRegistration();
}

// Make Chrome's registered content script match exactly the sites that are on and still permitted
// (you can also revoke a site in chrome://extensions; this keeps everything consistent).
export async function syncRegistration() {
  const sites = await readSites();
  const allowed = [];
  for (const p of sites) if (await chrome.permissions.contains({ origins: [p] })) allowed.push(p);
  if (allowed.length !== sites.length) await chrome.storage.local.set({ [KEY]: allowed });

  const existing = await chrome.scripting.getRegisteredContentScripts({ ids: [SCRIPT_ID] });
  if (!allowed.length) {
    if (existing.length) await chrome.scripting.unregisterContentScripts({ ids: [SCRIPT_ID] });
    return;
  }
  const def = {
    id: SCRIPT_ID,
    matches: allowed,
    js: ['content.js', 'auto.js'],
    runAt: 'document_idle',
    persistAcrossSessions: true,
  };
  if (existing.length) await chrome.scripting.updateContentScripts([def]);
  else await chrome.scripting.registerContentScripts([def]);
}
