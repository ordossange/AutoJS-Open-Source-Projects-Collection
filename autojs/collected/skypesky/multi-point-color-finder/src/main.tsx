import React from 'react';
import ReactDOM from 'react-dom/client';
import { invoke } from '@tauri-apps/api/core';
import App from './App';
import logger from './utils/logger';
import { SettingsProvider } from './contexts/SettingsContext';
import { DeviceProvider } from './contexts/DeviceContext';

// 解析主题设置
function resolveTheme(themeSetting: string): 'light' | 'dark' {
  if (themeSetting === 'system') {
    return window.matchMedia?.('(prefers-color-scheme: dark)').matches ? 'dark' : 'light';
  }
  return themeSetting as 'light' | 'dark';
}

// 应用主题到 document
function applyTheme(theme: 'light' | 'dark') {
  document.documentElement.setAttribute('data-theme', theme);
}

// 等待 Tauri API 就绪
async function waitForTauriApi(timeout = 30000): Promise<boolean> {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    if (
      typeof window !== 'undefined' &&
      window.__TAURI__ &&
      // Tauri v2: invoke 可能直接在 __TAURI__ 上或通过 core 子对象暴露
      (typeof window.__TAURI__.invoke === 'function' ||
        (window.__TAURI__.core && typeof window.__TAURI__.core.invoke === 'function'))
    ) {
      return true;
    }
    // 等待 100ms 后重试
    await new Promise((resolve) => setTimeout(resolve, 100));
  }
  return false;
}

// 在渲染前预加载设置并应用主题
async function bootstrap() {
  // 等待 Tauri API 就绪（避免 invoke 调用失败）
  const tauriReady = await waitForTauriApi();
  if (!tauriReady) {
    logger.warn('Tauri API not ready, applying default theme');
    applyTheme('light');
  } else {
    try {
      // 发起请求获取设置
      const settings = await invoke<{ theme: string }>('load_settings');
      // 立即应用主题
      const resolvedTheme = resolveTheme(settings.theme);
      applyTheme(resolvedTheme);
    } catch (err) {
      logger.error('Failed to load settings for theme:', err);
      // 应用默认主题
      applyTheme('light');
    }
  }

  // 渲染应用
  ReactDOM.createRoot(document.getElementById('root') as HTMLElement).render(
    <React.StrictMode>
      <SettingsProvider>
        <DeviceProvider>
          <App />
        </DeviceProvider>
      </SettingsProvider>
    </React.StrictMode>
  );
}

bootstrap();
