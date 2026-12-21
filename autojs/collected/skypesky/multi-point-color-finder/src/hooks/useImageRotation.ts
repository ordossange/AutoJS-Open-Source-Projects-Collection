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

interface UseImageRotationProps {
  state: {
    currentImage: string | OffscreenCanvas | null;
    activeTabIndex: number;
    tabs: TabItem[];
    colorInfos: ColorInfo[];
    selectRect: { x: number; y: number; w: number; h: number } | null;
    rectText: string;
    generatedCode: string;
    screenImage: string | OffscreenCanvas | null;
    screenWidth: number;
    screenHeight: number;
    currentWidth: number;
    currentHeight: number;
    isRotating: boolean;
  };
  currentImageRef: React.MutableRefObject<string | OffscreenCanvas | null>;
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  rgbaWidthRef: React.MutableRefObject<number>;
  rgbaHeightRef: React.MutableRefObject<number>;
  t: (key: string) => string;
  setMessageInfo: (msg: string) => void;
}

export function useImageRotation({
  state,
  currentImageRef,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
  t,
  setMessageInfo,
}: UseImageRotationProps) {
  // 从 RGBA 字节创建 OffscreenCanvas（用于高效存储和渲染）
  const createOffscreenCanvasFromRGBA = (
    rgba: Uint8Array,
    width: number,
    height: number
  ): OffscreenCanvas => {
    const canvas = new OffscreenCanvas(width, height);
    const ctx = canvas.getContext('2d');
    if (!ctx) throw new Error('Failed to get canvas context');
    const imageData = ctx.createImageData(width, height);
    imageData.data.set(rgba);
    ctx.putImageData(imageData, 0, 0);
    return canvas;
  };

  const rotateImage = useCallback(async () => {
    if (!state.currentImage) {
      message.warning(t('noScreenshot'));
      return;
    }

    state.isRotating = true;
    try {
      // 使用二进制旋转
      const result = await invoke<{
        rgba: number[];
        width: number;
        height: number;
      }>('rotate_screen_image');

      const rgba = new Uint8Array(result.rgba);
      const w = result.width;
      const h = result.height;

      // 保存 RGBA 数据用于高效渲染
      rgbaDataRef.current = rgba;
      rgbaWidthRef.current = w;
      rgbaHeightRef.current = h;

      // 从 RGBA 创建 OffscreenCanvas
      const offscreenCanvas = createOffscreenCanvasFromRGBA(rgba, w, h);

      // 更新 tabs 中的当前 tab
      if (state.activeTabIndex >= 0 && state.tabs[state.activeTabIndex]) {
        state.tabs[state.activeTabIndex] = {
          ...state.tabs[state.activeTabIndex],
          image: offscreenCanvas,
          width: w,
          height: h,
          colorInfos: state.colorInfos,
          selectRect: state.selectRect,
          rectText: state.rectText,
          generatedCode: state.generatedCode,
        };
      }

      state.screenImage = offscreenCanvas;
      state.currentImage = offscreenCanvas;
      currentImageRef.current = offscreenCanvas;
      state.screenWidth = w;
      state.screenHeight = h;
      state.currentWidth = w;
      state.currentHeight = h;

      setMessageInfo(`${t('rotateSuccess')}: ${w}x${h}`);
      message.success(t('rotateSuccess'));
    } catch (err) {
      logger.error(err);
      setMessageInfo(`${t('rotateFailed')}: ${err}`);
      message.error(`${t('rotateFailed')}: ${err}`);
    } finally {
      state.isRotating = false;
    }
  }, [state, t, setMessageInfo, currentImageRef, rgbaDataRef, rgbaWidthRef, rgbaHeightRef]);

  return {
    rotateImage,
  };
}
