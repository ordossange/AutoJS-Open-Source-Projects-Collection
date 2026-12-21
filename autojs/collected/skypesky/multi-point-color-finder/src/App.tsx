import React, { useState, useRef } from 'react';
import { useReactive } from 'ahooks';
import { writeText } from '@tauri-apps/plugin-clipboard-manager';
import { useTranslation } from 'react-i18next';
import dayjs from 'dayjs';
import duration from 'dayjs/plugin/duration.js';
import relativeTime from 'dayjs/plugin/relativeTime';

// 配置 dayjs
dayjs.extend(duration);
dayjs.extend(relativeTime);

// 开发模式下启用 why-did-you-render
import whyDidYouRender from '@welldone-software/why-did-you-render';
if (import.meta.env.DEV) {
  whyDidYouRender(React, {
    logOnDifferentValues: true,
    collapseGroups: true,
  });
  console.warn('[why-did-you-render] 已启用，开始拖拽操作后请查看控制台输出');
}

import './App.css';
import './i18n';
import { useSettingsContext } from './contexts/SettingsContext';
import { ImageProvider } from './contexts/ImageContext';
import { ThemeProvider } from './components/ThemeProvider';
import AppShell from './components/AppShell';
import { useKeyboardShortcuts } from './hooks/useKeyboardShortcuts';
import { usePreventScroll } from './hooks/usePreventScroll';
import { useColorActions } from './hooks/useColorActions';
import { useCodeOperations } from './hooks/useCodeOperations';
import { useTabManagement } from './hooks/useTabManagement';
import { useLoupe } from './hooks/useLoupe';
import { useImageRotation } from './hooks/useImageRotation';
import { useClipboardImport } from './hooks/useClipboardImport';
import { useColorAtPoint } from './hooks/useColorAtPoint';
import { useLoupeUpdater } from './hooks/useLoupeUpdater';
import { useMarkersDrawing } from './hooks/useMarkersDrawing';
import { useManualInput } from './hooks/useManualInput';
import { useClearAll } from './hooks/useClearAll';
import { useDropImage } from './hooks/useDropImage';
import { useRectActions } from './hooks/useRectActions';
import { useScreenshot } from './hooks/useScreenshot';
import { useColorItemHandlers } from './hooks/useColorItemHandlers';
import { useImageHover } from './hooks/useImageHover';
import { useImportImage } from './hooks/useImportImage';
import { useSaveImage } from './hooks/useSaveImage';
import { useMouseDown } from './hooks/useMouseDown';
import { useMouseMove } from './hooks/useMouseMove';
import { useMouseUp } from './hooks/useMouseUp';
import { useStartResize } from './hooks/useStartResize';
import { useContextMenuItems } from './hooks/useContextMenuItems';
import { useResizeHandler } from './hooks/useResizeHandler';
import { useImageCanvasRenderer } from './hooks/useImageCanvasRenderer';
import { useColorListScroll } from './hooks/useColorListScroll';
import { useImageAreaClickHandler } from './hooks/useImageAreaClickHandler';
import { useLeftSiderHandlers } from './hooks/useLeftSiderHandlers';
import { useRightSiderHandlers } from './hooks/useRightSiderHandlers';
import { useDialogsHandlers } from './hooks/useDialogsHandlers';
import { useHeaderBarHandlers } from './hooks/useHeaderBarHandlers';
import { useLeftSiderResize } from './hooks/useLeftSiderResize';
import { useDragOverHandler } from './hooks/useDragOverHandler';
import { useSyncStateFromSettings } from './hooks/useSyncStateFromSettings';
import { RIGHT_SIDER_WIDTH, SCALE_OPTIONS, DEFAULT_LEFT_SIDER_WIDTH } from './utils/constants';
import { LoupePixel, ColorInfo, TabItem } from './types';
import { useDevices } from './contexts/DeviceContext';

function App() {
  const { t, i18n } = useTranslation();
  const {
    settings,
    isLoading: settingsLoading,
    updateSetting,
    loadSettings,
  } = useSettingsContext();

  // 响应式状态 - 整合所有需要的状态
  const state = useReactive({
    // 图像相关
    screenImage: null as string | OffscreenCanvas | null,
    screenWidth: 0,
    screenHeight: 0,
    isRotating: false,
    currentImage: null as string | OffscreenCanvas | null,
    currentWidth: 0,
    currentHeight: 0,

    // 颜色相关
    colorInfos: [] as ColorInfo[],
    selectedColorIndex: -1,

    // 画布相关
    scaleIndex: 7,
    isSelecting: false,
    startPoint: { x: 0, y: 0 },
    selectRect: null as { x: number; y: number; w: number; h: number } | null,
    selectionMode: false,
    panOffset: { x: 0, y: 0 },
    isPanning: false,
    panStart: { x: 0, y: 0 },

    // 悬停相关
    hoveredPoint: null as { x: number; y: number; index?: number } | null,
    showAllColorPoints: false,

    // 文本相关
    rectText: '',
    testResult: '',
    generatedCode: '',

    // 找到的位置
    foundPoint: null as { x: number; y: number } | null,
    foundPointVisible: false,

    // UI 状态
    contextMenu: null as { x: number; y: number; colorIndex: number } | null,
    showSettings: false,
    showManualInput: false,
    showWelcome: false,
    showWelcomeManually: false,
    copySuccess: false,

    // Loading
    isLoading: false,
    isTestLoading: false,
    loadingMessage: '',

    // Tab
    tabs: [] as TabItem[],
    activeTabIndex: -1,
    tabIdCounter: 0,

    // IP 输入 (保留给 useDeviceConnection 使用，后续应迁移到 DeviceContext)
    showIpDialog: false,
    ipOctets: ['', '', '', ''] as string[],
    portInput: '5555',

    // 放大镜
    loupePixels: [] as LoupePixel[][],

    // 手动输入坐标
    manualInputX: '',
    manualInputY: '',

    // 缩放（计算值）
    scale: SCALE_OPTIONS[7],
  });

  // 鼠标状态 - 独立管理（频繁更新，不需要响应式）
  const [mouseX, setMouseX] = useState(0);
  const [mouseY, setMouseY] = useState(0);
  const [hoverColor, setHoverColor] = useState('#000000');
  const [, setIsTestLoading] = useState(false);

  // Canvas 渲染相关 refs
  const imageCanvasRef = useRef<HTMLCanvasElement>(null);
  const imageWrapperRef = useRef<HTMLDivElement>(null);

  // RGBA 原始数据存储（用于高效渲染）
  const rgbaDataRef = useRef<Uint8Array | null>(null);
  const rgbaWidthRef = useRef<number>(0);
  const rgbaHeightRef = useRef<number>(0);

  // 显示旋转角度 (0, 90, 180, 270)
  const [displayRotation, setDisplayRotation] = useState(0);

  // 平移状态 refs（避免拖拽时触发 React re-render）
  const panOffsetRef = useRef({ x: 0, y: 0 });

  // 主题状态
  const [theme] = useState<'system' | 'light' | 'dark'>(settings.theme ?? 'system');

  // 精度 - 从设置初始化
  const [diySim] = useState(95);

  // 连接相关状态 — 从 DeviceContext 读取（统一状态源）
  const {
    selectedDeviceId,
    connectedDevices,
    setMessageInfo,
    setConnectStatus,
    isImporting,
    setIsImporting,
  } = useDevices();

  // 成功连接历史（已废弃，现在设备信息都存储在 connectedDevices 中）

  // 侧边栏宽度状态
  const [leftSiderWidth, setLeftSiderWidth] = useState(DEFAULT_LEFT_SIDER_WIDTH);

  // 侧边栏调整宽度状态
  const [resizing, setResizing] = useState<'left' | null>(null);

  // License 状态 (已移除 license 验证，始终视为已授权)
  const [isLicensed] = useState(true);

  // Refs
  const currentImageRef = useRef<string | OffscreenCanvas | null>(null);
  const colorListRef = useRef<HTMLDivElement>(null);
  const imageAreaRef = useRef<HTMLDivElement>(null);
  const settingsLoadedRef = useRef(false);
  const markersCanvasRef = useRef<HTMLCanvasElement>(null);

  // 颜色列表自动滚动 hook
  useColorListScroll({
    colorListRef,
    colorInfosLength: state.colorInfos.length,
  });

  // 图像 Canvas 渲染 hook
  useImageCanvasRenderer({
    currentImage: state.currentImage,
    currentWidth: state.currentWidth,
    currentHeight: state.currentHeight,
    imageCanvasRef,
    rgbaDataRef,
  });

  // 标记点 Canvas 绘制 hook
  useMarkersDrawing({
    markersCanvasRef,
    state,
    settings,
    theme,
  });

  // 防止滚动
  usePreventScroll(imageAreaRef);

  // 同步设置到状态
  useSyncStateFromSettings({
    settings,
    settingsLoading,
    settingsLoadedRef,
    state,
    updateSetting,
    i18n,
  });

  // 开始调整宽度 hook
  useStartResize({
    setResizing,
  });

  // 左侧面板调整宽度 hook
  const { handleStartResize } = useLeftSiderResize({
    setResizing,
  });

  // 调整宽度 hook
  useResizeHandler({
    resizing,
    setResizing,
    setLeftSiderWidth,
  });

  // 截图 hook
  const { screenshot } = useScreenshot({
    selectedDeviceId,
    connectedDevices,
    state,
    currentImageRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    panOffsetRef,
    imageWrapperRef,
    scale: state.scale,
    t,
    setMessageInfo,
    setConnectStatus,
    setDisplayRotation,
  });

  // 导入图片 hook
  const { importImage } = useImportImage({
    state,
    currentImageRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    panOffsetRef,
    imageWrapperRef,
    scale: state.scale,
    t,
    setMessageInfo,
    setConnectStatus,
    setIsImporting,
  });

  // 剪贴板图像粘贴 hook
  // 保存图片 hook
  const { saveImage } = useSaveImage({
    state,
    t,
    setMessageInfo,
  });

  // 图片旋转 hook
  const { rotateImage } = useImageRotation({
    state,
    currentImageRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    t,
    setMessageInfo,
  });

  // 放大镜 hook
  const { updateLoupe } = useLoupe({ state, rgbaDataRef, rgbaWidthRef, rgbaHeightRef });

  // 添加颜色点 hook
  const { addColorAtPoint } = useColorAtPoint({
    state,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    t,
    setMessageInfo,
  });

  // 性能追踪
  const mouseMoveCountRef = useRef(0);
  const lastLogTimeRef = useRef(Date.now());
  const pendingMousePosRef = useRef<{ x: number; y: number } | null>(null);

  // 鼠标移动 hook
  const { handleMouseMove } = useMouseMove({
    state,
    imageCanvasRef,
    pendingMousePosRef,
    mouseMoveCountRef,
    lastLogTimeRef,
    scale: state.scale,
    setMouseX,
    setMouseY,
  });

  // 颜色和放大镜更新 - 使用 requestAnimationFrame hook
  useLoupeUpdater({
    currentWidth: state.currentWidth,
    currentHeight: state.currentHeight,
    loupeRefreshInterval: settings.loupe_refresh_interval,
    onUpdateLoupe: updateLoupe,
    setHoverColor,
    pendingMousePosRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
  });

  // 鼠标按下 hook
  const { handleMouseDown } = useMouseDown({
    state,
    imageCanvasRef,
    scale: state.scale,
  });

  // 鼠标释放 hook
  const { handleMouseUp } = useMouseUp({
    state,
    imageCanvasRef,
    scale: state.scale,
    addColorAtPoint,
  });

  // 图像悬停 hook
  const { handleMouseEnter, handleMouseLeave } = useImageHover({
    state,
  });

  // Tab 管理 hook
  const { closeTab, switchTab } = useTabManagement({
    state,
    currentImageRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    setDisplayRotation,
  });

  // 颜色操作 hook
  const {
    deleteColor,
    clearColors,
    resetColorAtPoint,
    deleteSelectedColor,
    copyPoint,
    copyColorValue,
    toggleColorChecked,
    updateAnchor,
    getRect,
  } = useColorActions({
    state,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    setMessageInfo,
    t,
  });

  // 颜色项点击和右键菜单 hook
  const { handleColorItemClick, handleColorItemContextMenu } = useColorItemHandlers({
    state,
  });

  // 手动输入坐标添加颜色点 hook
  const { handleManualInputAdd } = useManualInput({
    state,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    t,
    setMessageInfo,
  });

  // 清空所有 hook
  const { clearAll } = useClearAll({
    state,
    t,
    setMessageInfo,
  });

  // 剪贴板导入 hook
  useClipboardImport({
    state,
    t,
    setMessageInfo,
  });

  // 代码操作 hook
  const { hideFoundPoint, generateCode, copyCode, testCode } = useCodeOperations({
    state,
    simIndex: settings.sim_index,
    diySim,
    formatMode: settings.format_mode,
    getRect,
    setMessageInfo,
    t,
    setIsTestLoading,
  });

  // 拖放图片 hook
  const { handleDrop } = useDropImage({
    state,
    currentImageRef,
    rgbaDataRef,
    rgbaWidthRef,
    rgbaHeightRef,
    panOffsetRef,
    imageWrapperRef,
    scale: state.scale,
    t,
    setMessageInfo,
    setConnectStatus,
  });

  // 拖拽悬停处理 hook
  const { handleDragOver } = useDragOverHandler();

  // 矩形操作 hook
  const { copyRect, clearRect } = useRectActions({
    state,
    t,
    setMessageInfo,
  });

  // 右键菜单项 hook
  const { contextMenuItems, handleContextMenuOpenChange } = useContextMenuItems({
    state,
    t,
    copyRect,
    clearRect,
    resetColorAtPoint,
    clearColors,
    deleteSelectedColor,
    copyPoint,
    copyColorValue,
  });

  // 图片区域点击处理 hook
  useImageAreaClickHandler({
    hideFoundPoint,
  });

  // 左侧面板处理程序 hook
  const { handleToggleSelectionMode, handleRectContextMenu, handleScaleIndexChange } =
    useLeftSiderHandlers({
      state,
      updateSetting,
    });

  // 右侧面板处理程序 hook
  const {
    handleHoverPoint,
    handleCopyPoint,
    handleCopyColor,
    handleShowManualInputChange,
    handleManualInputXChange,
    handleManualInputYChange,
    handleLoupeColorClick,
  } = useRightSiderHandlers({
    state,
    t,
    writeText,
  });

  // 键盘快捷键处理
  useKeyboardShortcuts({
    mouseX,
    mouseY,
    scaleIndex: state.scaleIndex,
    scaleOptions: SCALE_OPTIONS,
    shortcuts: settings.shortcuts,
    onAddColorAtPoint: addColorAtPoint,
    onScreenshot: screenshot,
    onImportImage: importImage,
    onTestCode: testCode,
    onGenerateCode: generateCode,
    onCopyCode: copyCode,
    onClearColors: clearColors,
    onClearAll: clearAll,
    onRotateImage: rotateImage,
    onScaleIndexChange: handleScaleIndexChange,
    onMessageChange: setMessageInfo,
  });

  // 对话框处理程序 hook
  const {
    handleWelcomeClose,
    handleWelcomeDontShowAgain,
    handleSettingsClose,
  } = useDialogsHandlers({
    state,
    updateSetting,
    loadSettings,
  });

  // 标题栏处理程序 hook
  const { handleShowWelcome, handleShowSettings } = useHeaderBarHandlers({
    state,
  });

  return (
    <ThemeProvider themeSetting={settings.theme ?? 'system'} isLoading={false}>
      <ImageProvider value={state}>
        <AppShell
            onDrop={handleDrop}
            onDragOver={handleDragOver}
            headerBar={{
              onShowWelcome: handleShowWelcome,
              onShowSettings: handleShowSettings,
            }}
            leftSider={{
              width: leftSiderWidth,
              isImporting: isImporting,
              onStartResize: handleStartResize,
              onScreenshot: screenshot,
              onImport: importImage,
              onSave: saveImage,
              onRotate: rotateImage,
              onToggleSelectionMode: handleToggleSelectionMode,
              onClearRect: clearRect,
              onTestCode: testCode,
              onGenerateCode: generateCode,
              onCopyCode: copyCode,
              onClearAll: clearAll,
              onRectContextMenu: handleRectContextMenu,
            }}
            mainContent={{
              onTabChange: switchTab,
              onTabClose: closeTab,
              imageAreaRef,
              imageWrapperRef,
              imageCanvasRef,
              markersCanvasRef,
              scale: state.scale,
              displayRotation,
              panOffsetX: panOffsetRef.current.x,
              panOffsetY: panOffsetRef.current.y,
              onMouseMove: handleMouseMove,
              onMouseDown: handleMouseDown,
              onMouseUp: handleMouseUp,
              onMouseEnter: handleMouseEnter,
              onMouseLeave: handleMouseLeave,
              panOffsetRef: panOffsetRef,
              onTap: async (x, y) => {
                // 点击添加颜色点
                const canvas = imageCanvasRef.current;
                if (!canvas) return;
                const rect = canvas.getBoundingClientRect();
                // rect 已经包含了 CSS transform 的影响，xy 是屏幕坐标
                // (x - rect.left) / scale 应该得到 canvas 坐标
                const imageX = Math.floor((x - rect.left) / state.scale);
                const imageY = Math.floor((y - rect.top) / state.scale);
                if (
                  imageX >= 0 &&
                  imageY >= 0 &&
                  imageX < state.currentWidth &&
                  imageY < state.currentHeight
                ) {
                  await addColorAtPoint(imageX, imageY);
                }
              },
            }}
            rightSider={{
              width: RIGHT_SIDER_WIDTH,
              mouseX,
              mouseY,
              hoverColor,
              onHoverPoint: handleHoverPoint,
              onColorItemClick: handleColorItemClick,
              onDeleteColor: deleteColor,
              onToggleColorChecked: toggleColorChecked,
              onUpdateAnchor: updateAnchor,
              onCopyPoint: handleCopyPoint,
              onCopyColor: handleCopyColor,
              onShowManualInputChange: handleShowManualInputChange,
              onManualInputXChange: handleManualInputXChange,
              onManualInputYChange: handleManualInputYChange,
              onManualInputAdd: handleManualInputAdd,
              onClearColors: clearColors,
              onContextMenu: handleColorItemContextMenu,
              onLoupeColorClick: handleLoupeColorClick,
            }}
            statusBar={{
              mouseX,
              mouseY,
              scale: state.scale,
            }}
            contextMenu={{
              items: contextMenuItems,
              onOpenChange: handleContextMenuOpenChange,
            }}
            dialogs={{
              onWelcomeClose: handleWelcomeClose,
              onWelcomeDontShowAgain: handleWelcomeDontShowAgain,
              onSettingsClose: handleSettingsClose,
            }}
        />
      </ImageProvider>
    </ThemeProvider>
  );
}

export default App;
