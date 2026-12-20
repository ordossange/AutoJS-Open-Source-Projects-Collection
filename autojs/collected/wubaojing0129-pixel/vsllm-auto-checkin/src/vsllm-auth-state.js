import { mkdir, readFile, rename, writeFile } from 'node:fs/promises';
import path from 'node:path';

async function readAuthState(statePath) {
  try {
    return JSON.parse(await readFile(statePath, 'utf8'));
  } catch {
    return null;
  }
}

function parseOrigin(value) {
  try {
    const url = new URL(value);
    return /^https?:$/i.test(url.protocol) ? url.origin : '';
  } catch {
    return '';
  }
}

function getScopeOrigin(state, preferredPage = null) {
  const preferredOrigin = parseOrigin(preferredPage?.url?.());
  if (preferredOrigin) {
    return preferredOrigin;
  }

  return parseOrigin(state?.scopeOrigin)
    || parseOrigin(state?.sessionStorage?.[0]?.origin)
    || parseOrigin(state?.origins?.[0]?.origin);
}

function cookieMatchesOrigin(cookie, scopeOrigin) {
  const scope = parseOrigin(scopeOrigin);
  if (!scope) {
    return false;
  }

  const hostname = new URL(scope).hostname.toLowerCase();
  const domain = String(cookie?.domain || '').replace(/^\./, '').toLowerCase();
  return Boolean(domain && (hostname === domain || hostname.endsWith(`.${domain}`)));
}

function scopeAuthState(state, scopeOrigin) {
  return {
    ...state,
    scopeOrigin,
    cookies: Array.isArray(state?.cookies)
      ? state.cookies.filter((cookie) => cookieMatchesOrigin(cookie, scopeOrigin))
      : [],
    origins: Array.isArray(state?.origins)
      ? state.origins.filter((item) => parseOrigin(item?.origin) === scopeOrigin)
      : [],
    sessionStorage: Array.isArray(state?.sessionStorage)
      ? state.sessionStorage.filter((item) => parseOrigin(item?.origin) === scopeOrigin)
      : []
  };
}

export async function restoreAuthState(context, statePath) {
  const rawState = await readAuthState(statePath);
  const scopeOrigin = getScopeOrigin(rawState);
  if (!rawState || !scopeOrigin) {
    return false;
  }
  const state = scopeAuthState(rawState, scopeOrigin);

  if (Array.isArray(state.cookies) && state.cookies.length > 0) {
    await context.addCookies(state.cookies);
  }

  const origins = Array.isArray(state.origins) ? state.origins : [];
  const sessions = Array.isArray(state.sessionStorage) ? state.sessionStorage : [];
  if (origins.length > 0 || sessions.length > 0) {
    await context.addInitScript(({ savedOrigins, savedSessions }) => {
      const local = savedOrigins.find((item) => item.origin === window.location.origin);
      for (const entry of local?.localStorage || []) {
        window.localStorage.setItem(entry.name, entry.value);
      }

      const session = savedSessions.find((item) => item.origin === window.location.origin);
      for (const entry of session?.entries || []) {
        window.sessionStorage.setItem(entry.name, entry.value);
      }
    }, { savedOrigins: origins, savedSessions: sessions });
  }

  return true;
}

export async function getAuthContextStorageState(statePath) {
  const rawState = await readAuthState(statePath);
  const scopeOrigin = getScopeOrigin(rawState);
  if (!rawState || !scopeOrigin) {
    return null;
  }

  const state = scopeAuthState(rawState, scopeOrigin);
  return { cookies: state.cookies, origins: state.origins };
}

export async function saveAuthState(context, statePath, preferredPage = null) {
  const previous = await readAuthState(statePath);
  const scopeOrigin = getScopeOrigin(previous, preferredPage);
  if (!scopeOrigin) {
    throw new Error('无法确定登录会话所属站点，未保存浏览器会话。');
  }
  const state = scopeAuthState(await context.storageState({ indexedDB: true }), scopeOrigin);
  const pages = preferredPage
    ? [preferredPage]
    : context.pages().filter((page) => !page.isClosed());
  const sessionsByOrigin = new Map();

  for (const page of pages) {
    const session = await page.evaluate(() => ({
      origin: window.location.origin,
      entries: Array.from({ length: window.sessionStorage.length }, (_, index) => {
        const name = window.sessionStorage.key(index);
        return { name, value: window.sessionStorage.getItem(name) };
      }).filter((entry) => entry.name != null && entry.value != null)
    })).catch(() => null);

    if (parseOrigin(session?.origin) === scopeOrigin) {
      sessionsByOrigin.set(session.origin, session);
    }
  }

  state.sessionStorage = sessionsByOrigin.size > 0
    ? [...sessionsByOrigin.values()]
    : scopeAuthState(previous, scopeOrigin).sessionStorage;

  await mkdir(path.dirname(statePath), { recursive: true });
  const tempPath = `${statePath}.${process.pid}.tmp`;
  await writeFile(tempPath, JSON.stringify(state, null, 2), 'utf8');
  await rename(tempPath, statePath);
  return state;
}
