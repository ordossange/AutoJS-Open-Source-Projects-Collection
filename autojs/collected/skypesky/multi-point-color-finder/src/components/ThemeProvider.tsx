import React, { useState, useEffect } from 'react';
import { ConfigProvider } from 'antd';
import { invoke } from '@tauri-apps/api/core';
import { lightTheme, darkTheme } from '../theme';

type ThemeMode = 'system' | 'light' | 'dark';

function resolveTheme(themeSetting: ThemeMode): 'light' | 'dark' {
  if (themeSetting === 'system') {
    return window.matchMedia?.('(prefers-color-scheme: dark)').matches ? 'dark' : 'light';
  }
  return themeSetting;
}

interface ThemeProviderProps {
  children: React.ReactNode;
  themeSetting: ThemeMode;
  isLoading: boolean;
}

export const ThemeProvider: React.FC<ThemeProviderProps> = ({ children, themeSetting }) => {
  const [resolvedTheme, setResolvedTheme] = useState<'light' | 'dark'>(() =>
    resolveTheme(themeSetting)
  );

  // 主题变更时更新
  useEffect(() => {
    const resolved = resolveTheme(themeSetting);
    setResolvedTheme(resolved);
    document.documentElement.setAttribute('data-theme', resolved);

    // 更新 macOS 窗口标题栏背景色
    const themeConfig = resolved === 'dark' ? darkTheme : lightTheme;
    if (themeConfig.windowBgColor) {
      const [r, g, b, a] = themeConfig.windowBgColor;
      invoke('set_window_bg_color', { r, g, b, a }).catch(console.error);
    }

    // 强制重新应用样式
    setTimeout(() => {
      document.body.style.display = 'none';
      document.body.offsetHeight; // 触发重排
      document.body.style.display = '';
    }, 100);
  }, [themeSetting]);

  // 监听系统主题变化（仅 system 模式）
  useEffect(() => {
    if (themeSetting !== 'system') return;

    const mediaQuery = window.matchMedia('(prefers-color-scheme: dark)');
    const handler = (e: MediaQueryListEvent) => {
      const newTheme = e.matches ? 'dark' : 'light';
      setResolvedTheme(newTheme);
      document.documentElement.setAttribute('data-theme', newTheme);

      // 更新 macOS 窗口标题栏背景色
      const themeConfig = newTheme === 'dark' ? darkTheme : lightTheme;
      if (themeConfig.windowBgColor) {
        const [r, g, b, a] = themeConfig.windowBgColor;
        invoke('set_window_bg_color', { r, g, b, a }).catch(console.error);
      }
    };

    mediaQuery.addEventListener('change', handler);
    return () => mediaQuery.removeEventListener('change', handler);
  }, [themeSetting]);

  const antdThemeConfig = resolvedTheme === 'dark' ? darkTheme : lightTheme;

  return <ConfigProvider theme={antdThemeConfig}>{children}</ConfigProvider>;
};
