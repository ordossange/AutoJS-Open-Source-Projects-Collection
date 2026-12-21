import { useCallback } from 'react';

/**
 * useMouseUp Hook 的属性接口
 * 处理鼠标释放事件，用于完成区域选择或添加颜色点
 *
 * @property state - 应用状态对象
 * @property imageCanvasRef - 图像画布元素的 Ref
 * @property scale - 当前缩放比例
 * @property addColorAtPoint - 在指定坐标添加颜色点
 */
interface UseMouseUpProps {
  /** 应用状态对象 */
  state: {
    /** 是否正在拖拽选择 */
    isSelecting: boolean;
    /** 是否处于区域选择模式 */
    selectionMode: boolean;
    /** 拖拽起始点坐标 */
    startPoint: { x: number; y: number };
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 当前选择的矩形区域 */
    selectRect: { x: number; y: number; w: number; h: number } | null;
    /** 区域文本描述（格式 "[x1,y1,x2,y2]"） */
    rectText: string;
  };
  /** 图像画布元素的 Ref */
  imageCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  /** 当前缩放比例 */
  scale: number;
  /** 在指定坐标添加颜色点 */
  addColorAtPoint: (x: number, y: number) => Promise<void>;
}

export function useMouseUp({ state, imageCanvasRef, scale, addColorAtPoint }: UseMouseUpProps) {
  const handleMouseUp = useCallback(
    async (e: React.MouseEvent<HTMLDivElement>) => {
      if (!imageCanvasRef.current) return;

      if (state.isSelecting) {
        const rect = imageCanvasRef.current.getBoundingClientRect();
        const endX = Math.floor((e.clientX - rect.left) / scale);
        const endY = Math.floor((e.clientY - rect.top) / scale);

        const x = Math.min(state.startPoint.x, endX);
        const y = Math.min(state.startPoint.y, endY);
        const w = Math.abs(endX - state.startPoint.x);
        const h = Math.abs(endY - state.startPoint.y);

        if (w > 5 && h > 5) {
          state.selectRect = { x, y, w, h };
          state.rectText = `[${x},${y},${Math.min(x + w, state.currentWidth - 1)},${Math.min(y + h, state.currentHeight - 1)}]`;
        } else {
          state.selectRect = null;
          state.rectText = '';
          await addColorAtPoint(x, y);
        }

        state.isSelecting = false;
        state.selectionMode = false;
      }
    },
    [scale, state, imageCanvasRef, addColorAtPoint]
  );

  return {
    handleMouseUp,
  };
}
