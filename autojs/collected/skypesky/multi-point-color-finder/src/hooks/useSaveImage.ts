import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { save } from '@tauri-apps/plugin-dialog';
import { message } from 'antd';
import { ColorInfo } from '../types';
import logger from '../utils/logger';

interface TabItem {
  id: number;
  header: string;
  image: string | OffscreenCanvas | null;
  width: number;
  height: number;
  colorInfos: ColorInfo[];
  selectRect: {
    x: number;
    y: number;
    w: number;
    h: number;
  } | null;
  rectText: string;
  generatedCode: string;
}

interface UseSaveImageProps {
  state: {
    tabs: TabItem[];
    activeTabIndex: number;
  };
  t: (key: string) => string;
  setMessageInfo: (msg: string) => void;
}

export function useSaveImage({ state, t, setMessageInfo }: UseSaveImageProps) {
  const saveImage = useCallback(async () => {
    const currentTab = state.tabs[state.activeTabIndex];
    const imageToSave = currentTab?.image;
    if (!imageToSave) {
      message.warning(t('noScreenshot'));
      return;
    }
    try {
      const selected = await save({
        filters: [{ name: 'Images', extensions: ['png'] }],
        defaultPath: 'screenshot.png',
      });

      if (selected) {
        // 从 OffscreenCanvas 或 string 转换为二进制数据
        let bytes: Uint8Array;
        if (imageToSave instanceof OffscreenCanvas) {
          const blob = await imageToSave.convertToBlob({ type: 'image/png' });
          const arrayBuffer = await blob.arrayBuffer();
          bytes = new Uint8Array(arrayBuffer);
        } else {
          // string (Data URL)
          const response = await fetch(imageToSave);
          const blob = await response.blob();
          const arrayBuffer = await blob.arrayBuffer();
          bytes = new Uint8Array(arrayBuffer);
        }

        await invoke('save_image_file', { path: selected, imageData: bytes });
        setMessageInfo(`${t('saveSuccess')}: ${selected}`);
        message.success(t('saveSuccess'));
      }
    } catch (err) {
      logger.error(err);
      setMessageInfo(`${t('saveFailed')}: ${err}`);
      message.error(`${t('saveFailed')}: ${err}`);
    }
  }, [state.tabs, state.activeTabIndex, t, setMessageInfo]);

  return {
    saveImage,
  };
}
