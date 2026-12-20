import type { Metadata, Viewport } from 'next';
import AppBootstrap from '@/components/AppBootstrap';
import BottomNav from '@/components/ui/BottomNav';
import SWRegister from '@/components/SWRegister';
import './globals.css';

const captureFragmentBootstrapScript = `
(() => {
  if (!window.location.hash.startsWith('#import=')) return;
  window.__WTE_CAPTURE_IMPORT_SNAPSHOT__ = window.location.href;
  window.history.replaceState(
    window.history.state,
    '',
    window.location.pathname + window.location.search,
  );
})();
`;

export const metadata: Metadata = {
  title: '今天吃什么',
  description: '离线外卖选择与评论可疑线索整理',
  manifest: '/manifest.json',
  appleWebApp: {
    capable: true,
    title: '今天吃什么',
    statusBarStyle: 'default',
  },
};

export const viewport: Viewport = {
  width: 'device-width',
  initialScale: 1,
  themeColor: '#167046',
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="zh-CN" className="h-full antialiased">
      <head>
        <link rel="apple-touch-icon" href="/icons/icon-192.png" />
        <script
          id="wte-capture-fragment-bootstrap"
          dangerouslySetInnerHTML={{ __html: captureFragmentBootstrapScript }}
        />
      </head>
      <body className="min-h-dvh bg-background text-foreground">
        <SWRegister />
        <AppBootstrap>
          <a
            href="#main-content"
            className="fixed left-3 top-3 z-[60] -translate-y-20 rounded-control bg-foreground px-3 py-2 text-sm font-semibold text-surface focus:translate-y-0"
          >
            跳到主要内容
          </a>
          <main
            id="main-content"
            className="mx-auto min-h-dvh w-full max-w-3xl pb-[calc(5rem+env(safe-area-inset-bottom))]"
          >
            {children}
          </main>
          <BottomNav />
        </AppBootstrap>
      </body>
    </html>
  );
}
