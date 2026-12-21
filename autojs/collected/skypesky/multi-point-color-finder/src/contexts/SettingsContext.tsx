import React, { createContext, useContext, useState, useEffect, useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { message } from 'antd';
import { AppSettings, DEFAULT_SETTINGS, ShortcutConfig, DEFAULT_SHORTCUTS } from '../types';
import logger from '../utils/logger';

// 有效的 format_mode 值列表
const VALID_FORMAT_MODES = ['AutoJs找色', 'AutoJs比色', '大漠找色', '锚点找色', '锚点比色'];

/**
 * 设置项键名类型
 */
export type SettingsKey = keyof AppSettings;

/**
 * 设置变化回调类型
 */
export type SettingsUpdateCallback = <K extends SettingsKey>(key: K, value: AppSettings[K]) => void;

/**
 * 快捷键更新回调类型
 */
export type ShortcutUpdateCallback = (key: keyof ShortcutConfig, value: string) => void;

/**
 * SettingsContext 值接口
 */
export interface SettingsContextValue {
  // 状态
  settings: AppSettings;
  isLoading: boolean;
  // 操作
  updateSetting: SettingsUpdateCallback;
  updateShortcut: ShortcutUpdateCallback;
  saveSettings: (newSettings: AppSettings) => Promise<void>;
  restoreDefaultShortcuts: () => void;
  restoreAllDefaults: () => void;
  loadSettings: () => Promise<void>;
}

const SettingsContext = createContext<SettingsContextValue | null>(null);

// 防抖保存的定时器引用
let pendingSaveRef: ReturnType<typeof setTimeout> | null = null;

/**
 * 加载设置
 */
async function loadSettingsFromBackend(): Promise<AppSettings> {
  const loadedSettings = await invoke<AppSettings>('load_settings');
  logger.info('load_settings 返回的 successful_connections:', loadedSettings.successful_connections);
  // Ensure shortcuts are always present
  const mergedSettings: AppSettings = {
    ...DEFAULT_SETTINGS,
    ...loadedSettings,
    last_ip: loadedSettings.last_ip ?? DEFAULT_SETTINGS.last_ip,
    last_port: loadedSettings.last_port ?? DEFAULT_SETTINGS.last_port,
    last_selected_device_id:
      loadedSettings.last_selected_device_id ?? DEFAULT_SETTINGS.last_selected_device_id,
    scale_index: loadedSettings.scale_index ?? DEFAULT_SETTINGS.scale_index,
    sim_index: loadedSettings.sim_index ?? DEFAULT_SETTINGS.sim_index,
    format_mode: VALID_FORMAT_MODES.includes(loadedSettings.format_mode)
      ? loadedSettings.format_mode
      : DEFAULT_SETTINGS.format_mode,
    loupe_refresh_interval:
      loadedSettings.loupe_refresh_interval ?? DEFAULT_SETTINGS.loupe_refresh_interval,
    language: loadedSettings.language ?? DEFAULT_SETTINGS.language,
    theme: loadedSettings.theme ?? DEFAULT_SETTINGS.theme,
    show_welcome_on_launch:
      loadedSettings.show_welcome_on_launch ?? DEFAULT_SETTINGS.show_welcome_on_launch,
    shortcuts: {
      ...DEFAULT_SHORTCUTS,
      ...(loadedSettings.shortcuts || {}),
    },
    successful_connections: loadedSettings.successful_connections ?? DEFAULT_SETTINGS.successful_connections,
  };
  return mergedSettings;
}

/**
 * 保存设置到后端
 */
async function saveSettingsToBackend(newSettings: AppSettings): Promise<void> {
  logger.info('saveSettingsToBackend 被调用, successful_connections:', newSettings.successful_connections);
  await invoke('save_settings', { newSettings });
  logger.info('save_settings invoke 完成, newSettings.successful_connections:', newSettings.successful_connections);
}

/**
 * SettingsProvider 组件
 * 提供全局设置状态和操作方法
 */
export const SettingsProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [settings, setSettings] = useState<AppSettings>(DEFAULT_SETTINGS);
  const [isLoading, setIsLoading] = useState(true);

  // Load settings from backend
  const loadSettings = useCallback(async () => {
    try {
      const loadedSettings = await loadSettingsFromBackend();
      setSettings(loadedSettings);
    } catch (err) {
      logger.error('Failed to load settings:', err);
      setSettings(DEFAULT_SETTINGS);
    } finally {
      setIsLoading(false);
    }
  }, []);

  // 统一的保存函数，带防抖
  const debouncedSave = useCallback((newSettings: AppSettings) => {
    // 清除待处理的保存
    if (pendingSaveRef) {
      clearTimeout(pendingSaveRef);
    }
    // 300ms 防抖
    pendingSaveRef = setTimeout(() => {
      logger.info('debouncedSave 触发, newSettings.successful_connections:', newSettings.successful_connections);
      saveSettingsToBackend(newSettings).catch((err) => {
        logger.error('保存设置失败:', err);
        message.error(`保存设置失败: ${err}`);
      });
      pendingSaveRef = null;
    }, 300);
  }, []);

  // Save settings to backend
  const saveSettings = useCallback(async (newSettings: AppSettings) => {
    // 清除待处理的保存
    if (pendingSaveRef) {
      clearTimeout(pendingSaveRef);
      pendingSaveRef = null;
    }
    try {
      await saveSettingsToBackend(newSettings);
      setSettings(newSettings);
    } catch (err) {
      logger.error('Failed to save settings:', err);
      message.error(`保存设置失败: ${err}`);
    }
  }, []);

  // Update a single setting
  const updateSetting = useCallback(
    <K extends SettingsKey>(key: K, value: AppSettings[K]) => {
      setSettings((prev) => {
        const newSettings = { ...prev, [key]: value };
        // 使用防抖保存
        debouncedSave(newSettings);
        return newSettings;
      });
    },
    [debouncedSave]
  );

  // Update shortcuts
  const updateShortcut = useCallback(
    (key: keyof ShortcutConfig, value: string) => {
      setSettings((prev) => {
        const newSettings = {
          ...prev,
          shortcuts: {
            ...prev.shortcuts,
            [key]: value,
          },
        };
        // 使用防抖保存
        debouncedSave(newSettings);
        return newSettings;
      });
    },
    [debouncedSave]
  );

  // Restore default shortcuts
  const restoreDefaultShortcuts = useCallback(() => {
    setSettings((prev) => {
      const newSettings = {
        ...prev,
        shortcuts: DEFAULT_SHORTCUTS,
      };
      // 使用防抖保存
      debouncedSave(newSettings);
      return newSettings;
    });
  }, [debouncedSave]);

  // Restore all default settings
  const restoreAllDefaults = useCallback(() => {
    setSettings(DEFAULT_SETTINGS);
    debouncedSave(DEFAULT_SETTINGS);
  }, [debouncedSave]);

  // Load settings on mount
  useEffect(() => {
    loadSettings();
  }, [loadSettings]);

  // 组件卸载时：如果有待保存的防抖请求，不要清除它
  // 防抖回调会使用正确的 newSettings 值（捕获在闭包中）
  // 不要在这里调用 saveSettingsToBackend，因为 settings 状态可能还没更新
  useEffect(() => {
    return () => {
      // 不清除 pendingSaveRef，让防抖回调自然触发
      // 防抖回调会在 300ms 后使用正确的 newSettings 值保存
    };
  }, [settings]);

  const value: SettingsContextValue = {
    settings,
    isLoading,
    updateSetting,
    updateShortcut,
    saveSettings,
    restoreDefaultShortcuts,
    restoreAllDefaults,
    loadSettings,
  };

  return <SettingsContext.Provider value={value}>{children}</SettingsContext.Provider>;
};

/**
 * 使用 SettingsContext 的 hook
 * 如果在 SettingsProvider 外使用会抛出错误
 */
export function useSettingsContext(): SettingsContextValue {
  const context = useContext(SettingsContext);
  if (!context) {
    throw new Error('useSettingsContext must be used within a SettingsProvider');
  }
  return context;
}
