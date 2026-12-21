import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { readText } from '@tauri-apps/plugin-clipboard-manager';
import { message } from 'antd';
import { ColorInfo } from '../types';
import logger from '../utils/logger';

/**
 * useClipboardImport Hook 的属性接口
 * 用于从剪贴板导入颜色信息
 *
 * @property state - 应用状态对象
 * @property state.colorInfos - 当前颜色信息列表（将被导入的数据替换）
 * @property t - i18n 翻译函数
 * @property setMessageInfo - 设置消息提示的函数
 */
interface UseClipboardImportProps {
  /** 应用状态对象 */
  state: {
    /** 当前颜色信息列表（导入后会被新数据替换） */
    colorInfos: ColorInfo[];
  };
  /** i18n 翻译函数 */
  t: (key: string) => string;
  /** 设置消息提示 */
  setMessageInfo: (msg: string) => void;
}

export function useClipboardImport({ state, t, setMessageInfo }: UseClipboardImportProps) {
  const importFromClipboard = useCallback(async () => {
    try {
      const text = await readText();
      if (!text || text.trim() === '') {
        setMessageInfo(t('clipboardEmpty') || 'Clipboard is empty');
        message.warning(t('clipboardEmpty'));
        return;
      }

      const importedColors = await invoke<Array<{x: number; y: number; color: string; anchor?: string; is_checked?: boolean}>>('import_color_infos', {
        text,
      });

      if (importedColors && importedColors.length > 0) {
        const newColors = importedColors.map((c, i) => ({
          index: i,
          anchor: c.anchor || 'None',
          x: c.x,
          y: c.y,
          color: c.color,
          isChecked: c.is_checked ?? true,
        }));
        state.colorInfos = newColors;
        setMessageInfo(`Imported ${newColors.length} colors`);
        message.success(`Imported ${newColors.length} colors`);
      } else {
        setMessageInfo(t('parseFailed') || 'Failed to parse clipboard content');
        message.error(t('parseFailed'));
      }
    } catch (err) {
      logger.error(err);
      setMessageInfo(`${t('importFailed')}: ${err}`);
      message.error(`${t('importFailed')}: ${err}`);
    }
  }, [state, t, setMessageInfo]);

  return {
    importFromClipboard,
  };
}
