import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { open } from '@tauri-apps/plugin-dialog';
import { message } from 'antd';
import { ColorInfo } from '../types';
import { createOffscreenCanvasFromRGBA } from '../utils/canvas';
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

interface UseImportImageProps {
  state: {
    activeTabIndex: number;
    tabs: TabItem[];
    tabIdCounter: number;
    screenImage: string | OffscreenCanvas | null;
    screenWidth: number;
    screenHeight: number;
    currentImage: string | OffscreenCanvas | null;
    currentWidth: number;
    currentHeight: number;
    colorInfos: ColorInfo[];
    selectedColorIndex: number;
    generatedCode: string;
    selectRect: { x: number; y: number; w: number; h: number } | null;
    rectText: string;
    testResult: string;
    foundPoint: { x: number; y: number } | null;
    panOffset: { x: number; y: number };
    isLoading: boolean;
    loadingMessage: string;
  };
  currentImageRef: React.MutableRefObject<string | OffscreenCanvas | null>;
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  rgbaWidthRef: React.MutableRefObject<number>;
  rgbaHeightRef: React.MutableRefObject<number>;
  panOffsetRef: React.MutableRefObject<{ x: number; y: number }>;
  imageWrapperRef: React.RefObject<HTMLDivElement | null>;
  scale: number;
  t: (key: string) => string;
  setMessageInfo: (msg: string) => void;
  setConnectStatus: (status: string) => void;
  setIsImporting: (loading: boolean) => void;
}

export function useImportImage({
  state,
  currentImageRef,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
  panOffsetRef,
  imageWrapperRef,
  scale,
  t,
  setMessageInfo,
  setConnectStatus,
  setIsImporting,
}: UseImportImageProps) {
  const importImage = useCallback(async () => {
    try {
      setIsImporting(true);
      state.loadingMessage = t('importSuccess') + '...';
      const selected = await open({
        multiple: false,
        filters: [
          {
            name: 'Images',
            extensions: ['png', 'jpg', 'jpeg', 'bmp', 'gif'],
          },
        ],
      });

      if (selected) {
        const filePath = selected as string;
        // 使用二进制加载图片
        const result = await invoke<{
          rgba: number[];
          width: number;
          height: number;
        }>('load_image_file', {
          path: filePath,
        });

        const rgba = new Uint8Array(result.rgba);
        const w = result.width;
        const h = result.height;

        // 保存 RGBA 数据用于高效渲染
        rgbaDataRef.current = rgba;
        rgbaWidthRef.current = w;
        rgbaHeightRef.current = h;

        // 从 RGBA 创建 OffscreenCanvas 用于高效存储和渲染
        const offscreenCanvas = createOffscreenCanvasFromRGBA(rgba, w, h);

        // 保存当前 Tab 的数据
        if (state.activeTabIndex >= 0 && state.tabs[state.activeTabIndex]) {
          state.tabs[state.activeTabIndex] = {
            ...state.tabs[state.activeTabIndex],
            colorInfos: [...state.colorInfos],
            selectRect: state.selectRect,
            rectText: state.rectText,
            generatedCode: state.generatedCode,
          };
        }

        const newId = state.tabIdCounter + 1;
        const now = new Date();
        const header = `${now.getHours().toString().padStart(2, '0')}-${now.getMinutes().toString().padStart(2, '0')}-${now.getSeconds().toString().padStart(2, '0')}`;

        const newTab: TabItem = {
          id: newId,
          header,
          image: offscreenCanvas,
          width: w,
          height: h,
          colorInfos: [],
          selectRect: null,
          rectText: '',
          generatedCode: '',
        };

        state.tabs = [...state.tabs, newTab];
        state.tabIdCounter = newId;
        state.activeTabIndex = state.tabs.length - 1;
        state.screenImage = offscreenCanvas;
        state.screenWidth = w;
        state.screenHeight = h;
        state.currentImage = offscreenCanvas;
        currentImageRef.current = offscreenCanvas;
        state.currentWidth = w;
        state.currentHeight = h;

        // 重置平移偏移，确保截图在画布左上角
        panOffsetRef.current = { x: 0, y: 0 };
        state.panOffset = { x: 0, y: 0 };
        if (imageWrapperRef.current) {
          imageWrapperRef.current.style.transform = `translate(0px, 0px) scale(${scale})`;
        }

        state.colorInfos = [];
        state.selectedColorIndex = -1;
        state.generatedCode = '';
        state.selectRect = null;
        state.rectText = '';
        state.testResult = '';
        state.foundPoint = null;

        setConnectStatus(t('connected'));
        setMessageInfo(`${t('importSuccess')}: ${w}x${h}`);
        message.success(`${t('importSuccess')}: ${w}x${h}`);
      }
    } catch (err) {
      logger.error(err);
      setMessageInfo(`${t('importFailed')}: ${err}`);
      message.error(`${t('importFailed')}: ${err}`);
    } finally {
      state.loadingMessage = '';
      setIsImporting(false);
    }
  }, [
    t,
    state,
    currentImageRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    panOffsetRef,
    imageWrapperRef,
    scale,
    setMessageInfo,
    setConnectStatus,
    setIsImporting,
  ]);

  return {
    importImage,
  };
}
