import { useCallback } from 'react';
import { invoke } from '@tauri-apps/api/core';
import { message } from 'antd';
import { ColorInfo } from '../types';
import logger from '../utils/logger';

/**
 * 已连接的 ADB 设备信息
 * 注意：此接口与 types/index.ts 中的 ConnectedDevice 相同
 * 本模块独立定义以避免循环依赖
 *
 * @property id - 设备唯一标识，格式为 "ip:port"
 * @property ip - 设备 IP 地址
 * @property port - ADB 连接端口
 * @property label - 显示标签
 * @property connected - 是否已连接
 */
interface ConnectedDevice {
  /** 设备唯一标识 */
  id: string;
  /** 设备 IP 地址 */
  ip: string;
  /** ADB 连接端口 */
  port: string;
  /** 显示标签 */
  label: string;
  /** 是否已连接 */
  connected: boolean;
}

/**
 * 标签页项目接口
 * 注意：此接口与 types/index.ts 中的 TabItem 相同
 * 本模块独立定义以避免循环依赖
 *
 * @property id - 标签页唯一标识
 * @property header - 标签页标题
 * @property image - 图像数据
 * @property width - 图像宽度
 * @property height - 图像高度
 * @property colorInfos - 颜色信息列表
 * @property selectRect - 选择区域
 * @property rectText - 区域文本描述
 * @property generatedCode - 生成的代码
 */
interface TabItem {
  /** 标签页唯一标识 */
  id: number;
  /** 标签页标题 */
  header: string;
  /** 图像数据（URL 或 OffscreenCanvas） */
  image: string | OffscreenCanvas | null;
  /** 图像宽度 */
  width: number;
  /** 图像高度 */
  height: number;
  /** 颜色信息列表 */
  colorInfos: ColorInfo[];
  /** 选择区域 */
  selectRect: {
    x: number;
    y: number;
    w: number;
    h: number;
  } | null;
  /** 区域文本描述 */
  rectText: string;
  /** 生成的代码 */
  generatedCode: string;
}

/**
 * useScreenshot Hook 的属性接口
 * 定义截图功能所需的所有状态和回调
 *
 * @property selectedDeviceId - 当前选中的设备 ID
 * @property connectedDevices - 已连接设备列表
 * @property state - 应用状态对象（包含标签页、图像、颜色等信息）
 * @property currentImageRef - 当前图像的 Ref引用
 * @property rgbaDataRef - RGBA 像素数据的 Ref引用
 * @property rgbaWidthRef - 图像宽度的 Ref引用
 * @property rgbaHeightRef - 图像高度的 Ref引用
 * @property panOffsetRef - 平移偏移量的 Ref引用
 * @property imageWrapperRef - 图像容器元素的 Ref引用
 * @property scale - 当前缩放比例
 * @property t - i18n 翻译函数
 * @property setMessageInfo - 设置消息提示的函数
 * @property setConnectStatus - 设置连接状态的函数
 * @property setDisplayRotation - 设置显示旋转角度的函数
 */
interface UseScreenshotProps {
  /** 当前选中的设备 ID（格式 "ip:port"） */
  selectedDeviceId: string | null;
  /** 已连接设备列表 */
  connectedDevices: ConnectedDevice[];
  /** 应用状态对象 */
  state: {
    /** 当前活动标签页索引 */
    activeTabIndex: number;
    /** 所有标签页列表 */
    tabs: TabItem[];
    /** 标签页 ID 计数器（用于生成唯一 ID） */
    tabIdCounter: number;
    /** 设备屏幕截图图像 */
    screenImage: string | OffscreenCanvas | null;
    /** 屏幕截图宽度 */
    screenWidth: number;
    /** 屏幕截图高度 */
    screenHeight: number;
    /** 当前显示的图像 */
    currentImage: string | OffscreenCanvas | null;
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 颜色信息列表 */
    colorInfos: ColorInfo[];
    /** 选中的颜色索引 */
    selectedColorIndex: number;
    /** 生成的代码 */
    generatedCode: string;
    /** 选择区域 */
    selectRect: { x: number; y: number; w: number; h: number } | null;
    /** 区域文本描述 */
    rectText: string;
    /** 测试结果 */
    testResult: string;
    /** 找到的点坐标 */
    foundPoint: { x: number; y: number } | null;
    /** 平移偏移量 */
    panOffset: { x: number; y: number };
    /** 是否正在加载 */
    isLoading: boolean;
    /** 加载提示消息 */
    loadingMessage: string;
  };
  /** 当前图像的 Ref */
  currentImageRef: React.MutableRefObject<string | OffscreenCanvas | null>;
  /** RGBA 像素数据的 Ref */
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  /** 图像宽度的 Ref */
  rgbaWidthRef: React.MutableRefObject<number>;
  /** 图像高度的 Ref */
  rgbaHeightRef: React.MutableRefObject<number>;
  /** 平移偏移量的 Ref */
  panOffsetRef: React.MutableRefObject<{ x: number; y: number }>;
  /** 图像容器元素的 Ref */
  imageWrapperRef: React.RefObject<HTMLDivElement | null>;
  /** 当前缩放比例 */
  scale: number;
  /** i18n 翻译函数 */
  t: (key: string) => string;
  /** 设置消息提示 */
  setMessageInfo: (msg: string) => void;
  /** 设置连接状态 */
  setConnectStatus: (status: string) => void;
  /** 设置显示旋转角度 */
  setDisplayRotation: (rotation: number) => void;
}

/**
 * 从文件路径加载图像并创建 OffscreenCanvas
 * 使用异步 fetch 避免阻塞主线程
 */
async function loadImageFromBase64(
  base64Data: string
): Promise<{ canvas: OffscreenCanvas; width: number; height: number }> {
  // 使用 fetch 异步解码 base64，避免阻塞主线程
  const response = await fetch(`data:image/png;base64,${base64Data}`);
  const blob = await response.blob();

  // 使用 createImageBitmap 从 blob 创建图像
  const imageBitmap = await createImageBitmap(blob);

  // 创建 OffscreenCanvas 并绘制图像
  const canvas = new OffscreenCanvas(imageBitmap.width, imageBitmap.height);
  const ctx = canvas.getContext('2d');
  if (!ctx) {
    throw new Error('无法获取 2d context');
  }
  ctx.drawImage(imageBitmap, 0, 0);

  return { canvas, width: imageBitmap.width, height: imageBitmap.height };
}

export function useScreenshot({
  selectedDeviceId,
  connectedDevices,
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
  setDisplayRotation,
}: UseScreenshotProps) {
  const screenshot = useCallback(async () => {
    if (!selectedDeviceId) {
      message.warning(t('pleaseConnectFirst'));
      return;
    }
    state.isLoading = true;
    state.loadingMessage = t('screenshotting') + '...';
    setMessageInfo(t('screenshotting') + '...');
    try {
      // 直接使用 selectedDeviceId，不需要再查找 index
      // 调用 Rust 命令获取截图（返回 base64），设置 10 秒超时
      const timeoutPromise = new Promise<never>((_, reject) => {
        setTimeout(() => reject(new Error('截图超时 (5秒)')), 5000);
      });
      const screenshotPromise = invoke<string>('adb_screenshot', {
        deviceId: selectedDeviceId,
      });
      const base64Data = await Promise.race([screenshotPromise, timeoutPromise]);

      // 从 base64 加载图像
      const {
        canvas: offscreenCanvas,
        width: w,
        height: h,
      } = await loadImageFromBase64(base64Data);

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

      // 从 OffscreenCanvas 提取 RGBA 数据用于高效渲染
      const ctx = offscreenCanvas.getContext('2d');
      if (ctx) {
        const imageData = ctx.getImageData(0, 0, w, h);
        rgbaDataRef.current = new Uint8Array(imageData.data);
        rgbaWidthRef.current = w;
        rgbaHeightRef.current = h;
      }

      // 重置显示旋转
      setDisplayRotation(0);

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
      setMessageInfo(`${t('screenshotSuccess')}: ${w}x${h}`);
      message.success(`${t('screenshotSuccess')}: ${w}x${h}`);
    } catch (err) {
      logger.error(err);
      setMessageInfo(`${t('screenshotFailed')}: ${err}`);
      message.error(`${t('screenshotFailed')}: ${err}`);
    } finally {
      state.isLoading = false;
      state.loadingMessage = '';
    }
  }, [
    selectedDeviceId,
    connectedDevices,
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
    setDisplayRotation,
  ]);

  return {
    screenshot,
  };
}
