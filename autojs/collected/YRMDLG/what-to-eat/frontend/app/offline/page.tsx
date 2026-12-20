/* eslint-disable @next/next/no-html-link-for-pages -- 离线恢复必须整页导航，确保由 SW 的 HTML 缓存响应。 */

import { RefreshCw, WifiOff } from 'lucide-react';

export default function OfflinePage() {
  return (
    <div className="flex min-h-[70dvh] items-center justify-center px-4 py-12 sm:px-6">
      <section aria-labelledby="offline-title" className="w-full max-w-md text-center">
        <WifiOff aria-hidden="true" className="mx-auto h-8 w-8 text-muted" />
        <h1 id="offline-title" className="mt-4 text-xl font-bold">
          当前无法打开这个页面
        </h1>
        <p className="mt-2 text-sm leading-6 text-muted">
          网络不可用，并且这个页面尚未保存在本机。
        </p>
        <a
          href="/"
          className="mt-6 inline-flex min-h-11 items-center justify-center gap-2 rounded-control bg-action px-4 text-sm font-semibold text-on-action hover:bg-action-hover active:bg-action-active focus-visible:outline-none focus-visible:ring-[3px] focus-visible:ring-focus focus-visible:ring-offset-2 focus-visible:ring-offset-background"
        >
          <RefreshCw aria-hidden="true" className="h-4 w-4" />
          返回推荐
        </a>
      </section>
    </div>
  );
}
