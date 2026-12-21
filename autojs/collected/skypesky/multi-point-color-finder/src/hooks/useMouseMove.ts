import { useCallback, useRef } from 'react';

/**
 * useMouseMove Hook 的属性接口
 * 处理鼠标移动事件，用于更新鼠标坐标和区域选择预览
 *
 * @property state - 应用状态对象
 * @property imageCanvasRef - 图像画布元素的 Ref
 * @property pendingMousePosRef - 待处理的鼠标位置（用于放大镜更新节流）
 * @property mouseMoveCountRef - 鼠标移动计数器（用于性能监控）
 * @property lastLogTimeRef - 上次日志时间（用于性能监控）
 * @property scale - 当前缩放比例
 * @property setMouseX - 设置鼠标 X 坐标状态
 * @property setMouseY - 设置鼠标 Y 坐标状态
 */
interface UseMouseMoveProps {
  /** 应用状态对象 */
  state: {
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 是否正在拖拽选择 */
    isSelecting: boolean;
    /** 拖拽起始点坐标 */
    startPoint: { x: number; y: number };
    /** 当前选择的矩形区域 */
    selectRect: { x: number; y: number; w: number; h: number } | null;
  };
  /** 图像画布元素的 Ref */
  imageCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  /** 待处理的鼠标位置（用于放大镜更新节流） */
  pendingMousePosRef: React.MutableRefObject<{ x: number; y: number } | null>;
  /** 鼠标移动计数器（用于性能监控） */
  mouseMoveCountRef: React.MutableRefObject<number>;
  /** 上次日志时间戳（用于性能监控） */
  lastLogTimeRef: React.MutableRefObject<number>;
  /** 当前缩放比例 */
  scale: number;
  /** 设置鼠标 X 坐标（状态，用于 UI 显示） */
  setMouseX: (x: number) => void;
  /** 设置鼠标 Y 坐标（状态，用于 UI 显示） */
  setMouseY: (y: number) => void;
}

export function useMouseMove({
  state,
  imageCanvasRef,
  pendingMousePosRef,
  mouseMoveCountRef,
  lastLogTimeRef,
  scale,
  setMouseX,
  setMouseY,
}: UseMouseMoveProps) {
  // 节流更新 refs - 避免每像素移动都触发 React re-render
  const lastMouseUpdateRef = useRef(0);
  const MOUSE_UPDATE_INTERVAL = 50; // 最多每 50ms 更新一次鼠标位置状态 (20fps)

  const handleMouseMove = useCallback(
    (e: React.MouseEvent<HTMLDivElement>) => {
      if (!imageCanvasRef.current || state.currentWidth === 0) return;

      const canvas = imageCanvasRef.current;
      const rect = canvas.getBoundingClientRect();
      const x = Math.floor((e.clientX - rect.left) / scale);
      const y = Math.floor((e.clientY - rect.top) / scale);

      if (x < 0 || y < 0 || x >= state.currentWidth || y >= state.currentHeight) return;

      const now = Date.now();

      mouseMoveCountRef.current++;
      if (mouseMoveCountRef.current % 100 === 0 || now - lastLogTimeRef.current > 1000) {
        lastLogTimeRef.current = now;
      }

      // 框选
      if (state.isSelecting) {
        const startX = Math.floor(state.startPoint.x * scale + rect.left);
        const startY = Math.floor(state.startPoint.y * scale + rect.top);
        const currentX = e.clientX;
        const currentY = e.clientY;

        const sx = Math.min(startX, currentX);
        const sy = Math.min(startY, currentY);
        const w = Math.abs(currentX - startX);
        const h = Math.abs(currentY - startY);

        if (w > 2 && h > 2) {
          state.selectRect = {
            x: Math.floor((sx - rect.left) / scale),
            y: Math.floor((sy - rect.top) / scale),
            w: Math.floor(w / scale),
            h: Math.floor(h / scale),
          };
        }
      }

      pendingMousePosRef.current = { x, y };

      // 节流：限制状态更新频率，避免频繁 re-render
      if (now - lastMouseUpdateRef.current >= MOUSE_UPDATE_INTERVAL) {
        lastMouseUpdateRef.current = now;
        setMouseX(x);
        setMouseY(y);
      }
    },
    [
      scale,
      state,
      imageCanvasRef,
      pendingMousePosRef,
      mouseMoveCountRef,
      lastLogTimeRef,
      setMouseX,
      setMouseY,
    ]
  );

  return {
    handleMouseMove,
  };
}
