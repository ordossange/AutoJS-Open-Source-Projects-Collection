import { createContext, useContext } from 'react';
import { ColorInfo, TabItem, LoupePixel } from '../types';

/**
 * ImageContextValue - 图像相关的完整状态接口
 * 直接对应 App.tsx 中的 state (useReactive)
 */
export interface ImageContextValue {
  // 图像相关
  screenImage: string | OffscreenCanvas | null;
  screenWidth: number;
  screenHeight: number;
  isRotating: boolean;
  currentImage: string | OffscreenCanvas | null;
  currentWidth: number;
  currentHeight: number;

  // 颜色相关
  colorInfos: ColorInfo[];
  selectedColorIndex: number;

  // 画布相关
  scaleIndex: number;
  isSelecting: boolean;
  startPoint: { x: number; y: number };
  selectRect: { x: number; y: number; w: number; h: number } | null;
  selectionMode: boolean;
  panOffset: { x: number; y: number };
  isPanning: boolean;
  panStart: { x: number; y: number };

  // 悬停相关
  hoveredPoint: { x: number; y: number; index?: number } | null;
  showAllColorPoints: boolean;

  // 文本相关
  rectText: string;
  testResult: string;
  generatedCode: string;

  // 找到的位置
  foundPoint: { x: number; y: number } | null;
  foundPointVisible: boolean;

  // UI 状态
  contextMenu: { x: number; y: number; colorIndex: number } | null;
  showSettings: boolean;
  showManualInput: boolean;
  showWelcome: boolean;
  showWelcomeManually: boolean;
  copySuccess: boolean;

  // Loading
  isLoading: boolean;
  isTestLoading: boolean;
  loadingMessage: string;

  // Tab
  tabs: TabItem[];
  activeTabIndex: number;
  tabIdCounter: number;

  // IP 输入
  showIpDialog: boolean;
  ipOctets: string[];
  portInput: string;

  // 放大镜
  loupePixels: LoupePixel[][];

  // 手动输入坐标
  manualInputX: string;
  manualInputY: string;

  // 缩放（计算值）
  scale: number;
}

const ImageContext = createContext<ImageContextValue | null>(null);

export const ImageProvider = ImageContext.Provider;

export function useImageContext(): ImageContextValue {
  const context = useContext(ImageContext);
  if (!context) {
    throw new Error('useImageContext must be used within an ImageProvider');
  }
  return context;
}
