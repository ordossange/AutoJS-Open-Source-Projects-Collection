/// <reference lib="webworker" />

import {
  CacheFirst,
  CacheableResponsePlugin,
  ExpirationPlugin,
  NetworkFirst,
  Serwist,
} from 'serwist';
import type {
  PrecacheEntry,
  RouteHandlerCallbackOptions,
  RuntimeCaching,
  SerwistGlobalConfig,
} from 'serwist';

declare global {
  interface WorkerGlobalScope extends SerwistGlobalConfig {
    __SW_MANIFEST: Array<PrecacheEntry | string>;
  }
}

declare const self: ServiceWorkerGlobalScope;

const CACHE_PREFIX = 'what-to-eat';

function getPrecacheUrl(entry: PrecacheEntry | string): string {
  return typeof entry === 'string' ? entry : entry.url;
}

function hashPrecacheEntries(entries: Array<PrecacheEntry | string>): string {
  let hash = 2_166_136_261;
  for (const character of entries.map(getPrecacheUrl).sort().join('|')) {
    hash ^= character.charCodeAt(0);
    hash = Math.imul(hash, 16_777_619);
  }
  return (hash >>> 0).toString(36);
}

function getBuildCacheVersion(entries: Array<PrecacheEntry | string>): string {
  for (const entry of entries) {
    const match = getPrecacheUrl(entry).match(
      /^\/_next\/static\/([^/]+)\/_buildManifest\.js$/,
    );
    if (match) return match[1];
  }
  return hashPrecacheEntries(entries);
}

const precacheEntries = self.__SW_MANIFEST;
const PRECACHE_PATHS = new Set(
  precacheEntries.map((entry) =>
    new URL(getPrecacheUrl(entry), self.location.origin).pathname,
  ),
);
const BUILD_CACHE_VERSION = getBuildCacheVersion(precacheEntries);
const NAVIGATION_CACHE = `${CACHE_PREFIX}-navigation-${BUILD_CACHE_VERSION}`;
const RSC_CACHE = `${CACHE_PREFIX}-rsc-${BUILD_CACHE_VERSION}`;
const NAVIGATION_TIMEOUT_MS = 3_000;
const CORE_ROUTE_PATHS = [
  '/',
  '/shops',
  '/shops/add',
  '/shops/detail',
  '/captures',
  '/history',
  '/settings',
  '/offline',
] as const;
const LEGACY_CACHE_NAMES = new Set([
  'wte-v1',
  'google-fonts-webfonts',
  'google-fonts-stylesheets',
  'static-font-assets',
  'static-image-assets',
  'next-static-js-assets',
  'next-image',
  'static-audio-assets',
  'static-video-assets',
  'static-js-assets',
  'static-style-assets',
  'next-data',
  'static-data-assets',
  'apis',
  'pages-rsc-prefetch',
  'pages-rsc',
  'pages',
  'others',
  'cross-origin',
]);

function navigationCacheRequest(url: URL): Request {
  return new Request(new URL(url.pathname, self.location.origin), {
    credentials: 'same-origin',
  });
}

async function fetchNavigation(request: Request): Promise<Response> {
  const controller = new AbortController();
  const timeoutId = self.setTimeout(() => controller.abort(), NAVIGATION_TIMEOUT_MS);

  try {
    return await fetch(request, { signal: controller.signal });
  } finally {
    self.clearTimeout(timeoutId);
  }
}

async function offlineFallback(cache: Cache): Promise<Response> {
  const cached = await cache.match(
    navigationCacheRequest(new URL('/offline', self.location.origin)),
  );
  if (cached) return cached;

  return new Response(
    '<!doctype html><html lang="zh-CN"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>当前离线</title><body><main><h1>当前无法打开这个页面</h1><p>网络不可用，请恢复网络后重试。</p></main></body></html>',
    {
      status: 503,
      headers: { 'Content-Type': 'text/html; charset=utf-8' },
    },
  );
}

async function handleNavigation({
  request,
  url,
}: RouteHandlerCallbackOptions): Promise<Response> {
  const cache = await caches.open(NAVIGATION_CACHE);
  const cacheKey = navigationCacheRequest(url);

  try {
    const response = await fetchNavigation(request);
    if (response.ok) {
      try {
        await cache.put(cacheKey, response.clone());
      } catch (error) {
        console.warn('导航页面写入离线缓存失败', error);
      }
    }
    return response;
  } catch {
    return (await cache.match(cacheKey)) ?? offlineFallback(cache);
  }
}

async function precacheCoreRoutes(): Promise<void> {
  const cache = await caches.open(NAVIGATION_CACHE);

  await Promise.all(
    CORE_ROUTE_PATHS.map(async (pathname) => {
      const url = new URL(pathname, self.location.origin);
      const response = await fetch(
        new Request(url, { cache: 'reload', credentials: 'same-origin' }),
      );
      if (!response.ok) {
        throw new Error(`核心离线路由预热失败：${pathname}（${response.status}）`);
      }
      await cache.put(navigationCacheRequest(url), response);
    }),
  );
}

const runtimeCaching: RuntimeCaching[] = [
  {
    matcher: ({ request, sameOrigin, url }) =>
      sameOrigin &&
      request.method === 'GET' &&
      !PRECACHE_PATHS.has(url.pathname) &&
      (url.pathname.startsWith('/_next/static/') ||
        /\.(?:css|js|woff2?|png|svg|ico|webp)$/i.test(url.pathname)),
    method: 'GET',
    handler: new CacheFirst({
      cacheName: `${CACHE_PREFIX}-static-v1`,
      plugins: [
        new CacheableResponsePlugin({ statuses: [200] }),
        new ExpirationPlugin({ maxEntries: 128, maxAgeSeconds: 30 * 24 * 60 * 60 }),
      ],
    }),
  },
  {
    matcher: ({ request, sameOrigin }) =>
      sameOrigin && request.method === 'GET' && request.headers.get('RSC') === '1',
    method: 'GET',
    handler: new NetworkFirst({
      cacheName: RSC_CACHE,
      networkTimeoutSeconds: 3,
      plugins: [
        new CacheableResponsePlugin({ statuses: [200] }),
        new ExpirationPlugin({ maxEntries: 64, maxAgeSeconds: 7 * 24 * 60 * 60 }),
      ],
    }),
  },
  {
    matcher: ({ request, sameOrigin }) =>
      sameOrigin && request.method === 'GET' && request.mode === 'navigate',
    method: 'GET',
    handler: handleNavigation,
  },
];

function shouldDeleteCache(cacheName: string): boolean {
  const buildCachePrefixes = [
    `${CACHE_PREFIX}-navigation-`,
    `${CACHE_PREFIX}-rsc-`,
  ];
  if (buildCachePrefixes.some((prefix) => cacheName.startsWith(prefix))) {
    return cacheName !== NAVIGATION_CACHE && cacheName !== RSC_CACHE;
  }
  if (cacheName.startsWith(`${CACHE_PREFIX}-`)) return false;
  return (
    LEGACY_CACHE_NAMES.has(cacheName) ||
    cacheName.startsWith('workbox-')
  );
}

self.addEventListener('activate', (event) => {
  event.waitUntil(
    caches.keys().then((cacheNames) =>
      Promise.all(
        cacheNames.filter(shouldDeleteCache).map((cacheName) => caches.delete(cacheName)),
      ),
    ),
  );
});

self.addEventListener('install', (event) => {
  event.waitUntil(precacheCoreRoutes());
});

const serwist = new Serwist({
  cacheId: CACHE_PREFIX,
  precacheEntries,
  precacheOptions: { cleanupOutdatedCaches: true },
  skipWaiting: false,
  clientsClaim: true,
  navigationPreload: true,
  runtimeCaching,
});

serwist.addEventListeners();
