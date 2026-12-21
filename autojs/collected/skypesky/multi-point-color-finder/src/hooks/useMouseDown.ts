import { useCallback } from 'react';

/**
 * useMouseDown Hook 的属性接口
 * 处理鼠标按下事件，用于开始区域选择或标记颜色点
 *
 * @property state - 应用状态对象
 * @property imageCanvasRef - 图像画布元素的 Ref
 * @property scale - 当前缩放比例
 */
interface UseMouseDownProps {
  /** 应用状态对象 */
  state: {
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 拖拽起始点坐标 */
    startPoint: { x: number; y: number };
    /** 是否处于区域选择模式 */
    selectionMode: boolean;
    /** 是否正在拖拽选择 */
    isSelecting: boolean;
    /** 当前选择的矩形区域 */
    selectRect: { x: number; y: number; w: number; h: number } | null;
  };
  /** 图像画布元素的 Ref */
  imageCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  /** 当前缩放比例 */
  scale: number;
}

export function useMouseDown({ state, imageCanvasRef, scale }: UseMouseDownProps) {
  const handleMouseDown = useCallback(
    (e: React.MouseEvent<HTMLDivElement>) => {
      if (!imageCanvasRef.current || state.currentWidth === 0) return;
      if (e.button !== 0) return;

      const rect = imageCanvasRef.current.getBoundingClientRect();
      const x = Math.floor((e.clientX - rect.left) / scale);
      const y = Math.floor((e.clientY - rect.top) / scale);

      if (x < 0 || y < 0 || x >= state.currentWidth || y >= state.currentHeight) return;

      state.startPoint = { x, y };

      if (state.selectionMode) {
        state.isSelecting = true;
        state.selectRect = null;
      }
    },
    [scale, state, imageCanvasRef]
  );

  return {
    handleMouseDown,
  };
}
