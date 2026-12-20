import type { NextConfig } from 'next';
import withSerwistInit from '@serwist/next';
import { createHash } from 'node:crypto';
import { readFileSync } from 'node:fs';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

const nextConfig: NextConfig = {};
const projectRoot = fileURLToPath(new URL('.', import.meta.url));

function publicPrecacheEntry(relativePath: string) {
  const contents = readFileSync(join(projectRoot, 'public', relativePath));
  return {
    url: `/${relativePath}`,
    revision: createHash('sha256').update(contents).digest('hex'),
  };
}

const withSerwist = withSerwistInit({
  swSrc: 'app/sw.ts',
  swDest: 'public/sw.js',
  disable: process.env.NODE_ENV !== 'production',
  register: false,
  cacheOnNavigation: false,
  reloadOnOnline: false,
  globPublicPatterns: [],
  additionalPrecacheEntries: [
    publicPrecacheEntry('manifest.json'),
    publicPrecacheEntry('icons/icon-192.png'),
    publicPrecacheEntry('icons/icon-512.png'),
  ],
});

export default withSerwist(nextConfig);
