import { useCallback } from 'react';
import { ColorInfo } from '../types';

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

interface UseTabManagementProps {
  state: {
    tabs: TabItem[];
    activeTabIndex: number;
    colorInfos: ColorInfo[];
    selectedColorIndex: number;
    selectRect: { x: number; y: number; w: number; h: number } | null;
    rectText: string;
    generatedCode: string;
    screenImage: string | OffscreenCanvas | null;
    screenWidth: number;
    screenHeight: number;
    currentImage: string | OffscreenCanvas | null;
    currentWidth: number;
    currentHeight: number;
    testResult: string;
    foundPoint: { x: number; y: number } | null;
    panOffset: { x: number; y: number };
    selectionMode: boolean;
  };
  currentImageRef: React.MutableRefObject<string | OffscreenCanvas | null>;
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  rgbaWidthRef: React.MutableRefObject<number>;
  rgbaHeightRef: React.MutableRefObject<number>;
  setDisplayRotation: (rotation: number) => void;
}

export function useTabManagement({
  state,
  currentImageRef,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
  setDisplayRotation,
}: UseTabManagementProps) {
  // 关闭 Tab
  const closeTab = useCallback(
    (index: number) => {
      // 如果关闭的是当前活跃 Tab，先保存数据
      if (index === state.activeTabIndex && state.tabs[index]) {
        const currentTab = state.tabs[index];
        currentTab.colorInfos = [...state.colorInfos];
        currentTab.selectRect = state.selectRect;
        currentTab.rectText = state.rectText;
        currentTab.generatedCode = state.generatedCode;
      }

      // 获取要关闭的 Tab 的引用，用于后续清理
      const tabToClose = state.tabs[index];

      const newTabs = state.tabs.filter((_, i) => i !== index);
      state.tabs = newTabs;

      if (index === state.activeTabIndex) {
        if (newTabs.length > 0) {
          const newIndex = Math.min(index, newTabs.length - 1);
          const tab = newTabs[newIndex];
          // 保存 image 引用
          const targetImage = tab.image;
          state.activeTabIndex = newIndex;
          state.screenImage = targetImage;
          state.screenWidth = tab.width;
          state.screenHeight = tab.height;
          state.currentImage = targetImage;
          currentImageRef.current = targetImage;
          state.currentWidth = tab.width;
          state.currentHeight = tab.height;
          state.colorInfos = tab.colorInfos ? [...tab.colorInfos] : [];
          state.selectedColorIndex = -1;
          state.generatedCode = tab.generatedCode || '';
          state.selectRect = tab.selectRect || null;
          state.rectText = tab.rectText || '';
          state.testResult = '';
          state.foundPoint = null;
          state.panOffset = { x: 0, y: 0 };
          state.selectionMode = false;

          // 恢复 RGBA 数据
          if (targetImage instanceof OffscreenCanvas) {
            const ctx = targetImage.getContext('2d');
            if (ctx) {
              const imageData = ctx.getImageData(0, 0, tab.width, tab.height);
              rgbaDataRef.current = new Uint8Array(imageData.data);
              rgbaWidthRef.current = tab.width;
              rgbaHeightRef.current = tab.height;
            }
          }
        } else {
          state.activeTabIndex = -1;
          state.screenImage = null;
          state.screenWidth = 0;
          state.screenHeight = 0;
          state.currentImage = null;
          currentImageRef.current = null;
          state.currentWidth = 0;
          state.currentHeight = 0;
          rgbaDataRef.current = null;
          rgbaWidthRef.current = 0;
          rgbaHeightRef.current = 0;
        }
      } else if (index < state.activeTabIndex) {
        state.activeTabIndex = state.activeTabIndex - 1;
      }

      // 清理已关闭 Tab 的 OffscreenCanvas 引用，释放内存
      if (tabToClose) {
        tabToClose.image = null;
      }
    },
    [state, currentImageRef, rgbaDataRef, rgbaWidthRef, rgbaHeightRef]
  );

  // 切换 Tab
  const switchTab = useCallback(
    async (index: number) => {
      const tab = state.tabs[index];
      if (!tab) return;

      // 先保存当前 Tab 的数据
      if (state.activeTabIndex >= 0 && state.tabs[state.activeTabIndex]) {
        const currentTab = state.tabs[state.activeTabIndex];
        currentTab.colorInfos = [...state.colorInfos];
        currentTab.selectRect = state.selectRect;
        currentTab.rectText = state.rectText;
        currentTab.generatedCode = state.generatedCode;
      }

      state.activeTabIndex = index;

      // 保存目标 Tab 的 image 引用（避免后续修改影响）
      const targetImage = tab.image;
      state.screenImage = targetImage;
      state.screenWidth = tab.width;
      state.screenHeight = tab.height;
      state.currentImage = targetImage;
      currentImageRef.current = targetImage;
      state.currentWidth = tab.width;
      state.currentHeight = tab.height;

      // 恢复目标 Tab 保存的数据
      state.colorInfos = tab.colorInfos ? [...tab.colorInfos] : [];
      state.selectedColorIndex = -1;
      state.generatedCode = tab.generatedCode || '';
      state.selectRect = tab.selectRect || null;
      state.rectText = tab.rectText || '';
      state.testResult = '';
      state.foundPoint = null;
      state.panOffset = { x: 0, y: 0 };
      state.selectionMode = false;

      // 从 OffscreenCanvas 提取 RGBA 数据用于高效渲染
      if (targetImage instanceof OffscreenCanvas) {
        const ctx = targetImage.getContext('2d');
        if (ctx) {
          const imageData = ctx.getImageData(0, 0, tab.width, tab.height);
          rgbaDataRef.current = new Uint8Array(imageData.data);
          rgbaWidthRef.current = tab.width;
          rgbaHeightRef.current = tab.height;
        }
      }
      setDisplayRotation(0);
    },
    [state, currentImageRef, rgbaDataRef, rgbaWidthRef, rgbaHeightRef, setDisplayRotation]
  );

  return {
    closeTab,
    switchTab,
  };
}
