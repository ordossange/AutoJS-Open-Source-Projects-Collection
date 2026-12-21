import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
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

interface UseDropImageProps {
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
}

export function useDropImage({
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
}: UseDropImageProps) {
  const handleDrop = useCallback(
    async (e: React.DragEvent) => {
      e.preventDefault();
      e.stopPropagation();

      const files = e.dataTransfer.files;
      if (files.length > 0) {
        const file = files[0];
        if (!file.type.startsWith('image/')) {
          setMessageInfo(t('dropImageHere'));
          message.warning(t('dropImageHere'));
          return;
        }

        state.isLoading = true;
        state.loadingMessage = t('loading') + '...';

        try {
          // 前端使用 Canvas 读取图片为 RGBA 数据
          const arrayBuffer = await file.arrayBuffer();
          const bitmap = await createImageBitmap(new Blob([arrayBuffer]));
          const w = bitmap.width;
          const h = bitmap.height;

          // 创建 OffscreenCanvas 并读取 RGBA 数据
          const offscreenCanvas = new OffscreenCanvas(w, h);
          const ctx = offscreenCanvas.getContext('2d');
          if (!ctx) throw new Error('Failed to get canvas context');
          ctx.drawImage(bitmap, 0, 0);
          const imageData = ctx.getImageData(0, 0, w, h);
          const rgba = imageData.data;

          // 保存 RGBA 数据用于高效渲染
          rgbaDataRef.current = new Uint8Array(rgba);
          rgbaWidthRef.current = w;
          rgbaHeightRef.current = h;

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

          // 异步发送图片到后端（不阻塞 UI）
          // 使用之前已经读取的 arrayBuffer
          const bytes = new Uint8Array(arrayBuffer);
          invoke('set_screen_image', { imageData: bytes }).catch((err) => {
            logger.error('Failed to set screen image:', err);
          });

          setConnectStatus(t('connected'));
          setMessageInfo(`${t('loadSuccess')}: ${w}x${h}`);
          message.success(`${t('loadSuccess')}: ${w}x${h}`);
        } catch (err) {
          logger.error(err);
          setMessageInfo(`${t('loadFailed')}: ${err}`);
          message.error(`${t('loadFailed')}: ${err}`);
        } finally {
          state.isLoading = false;
          state.loadingMessage = '';
        }
      }
    },
    [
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
    ]
  );

  return {
    handleDrop,
  };
}
