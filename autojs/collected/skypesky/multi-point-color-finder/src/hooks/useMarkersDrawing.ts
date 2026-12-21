import { useEffect } from 'react';
import { ColorInfo } from '../types';

interface UseMarkersDrawingProps {
  markersCanvasRef: React.RefObject<HTMLCanvasElement | null>;
  state: {
    currentWidth: number;
    currentHeight: number;
    showAllColorPoints: boolean;
    colorInfos: ColorInfo[];
    hoveredPoint: { x: number; y: number; index?: number } | null;
    foundPoint: { x: number; y: number } | null;
    foundPointVisible: boolean;
    selectRect: { x: number; y: number; w: number; h: number } | null;
  };
  settings: unknown;
  theme: string;
}

export function useMarkersDrawing({
  markersCanvasRef,
  state,

  settings: _settings,
  theme,
}: UseMarkersDrawingProps) {
  useEffect(() => {
    const canvas = markersCanvasRef.current;
    if (!canvas || !state.currentWidth || !state.currentHeight) return;

    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    // 只在尺寸变化时设置 canvas 尺寸
    if (canvas.width !== state.currentWidth || canvas.height !== state.currentHeight) {
      canvas.width = state.currentWidth;
      canvas.height = state.currentHeight;
    }

    ctx.clearRect(0, 0, canvas.width, canvas.height);

    // 绘制框选矩形
    if (state.selectRect && state.selectRect.w > 0 && state.selectRect.h > 0) {
      ctx.strokeStyle = '#1890ff';
      ctx.lineWidth = 2;
      ctx.setLineDash([]);
      ctx.strokeRect(
        state.selectRect.x,
        state.selectRect.y,
        state.selectRect.w,
        state.selectRect.h
      );
      // 半透明填充
      ctx.fillStyle = 'rgba(24, 144, 255, 0.1)';
      ctx.fillRect(state.selectRect.x, state.selectRect.y, state.selectRect.w, state.selectRect.h);
    }

    // 绘制所有颜色点标记 (放大一倍: 48x48)
    if (state.showAllColorPoints && state.colorInfos.length > 0) {
      state.colorInfos.forEach((c, i) => {
        const size = 48;
        const radius = size / 2;

        // 圆圈背景
        ctx.beginPath();
        ctx.arc(c.x, c.y, radius, 0, Math.PI * 2);
        ctx.fillStyle = '#4ade80';
        ctx.fill();
        ctx.strokeStyle = '#fff';
        ctx.lineWidth = 3;
        ctx.stroke();

        // 数字
        ctx.fillStyle = '#fff';
        ctx.font = 'bold 16px sans-serif';
        ctx.textAlign = 'center';
        ctx.textBaseline = 'middle';
        ctx.fillText(String(i + 1), c.x, c.y);
      });
    }

    // 绘制悬停坐标指示器
    if (state.hoveredPoint) {
      const size = 48;
      const radius = size / 2;

      ctx.beginPath();
      ctx.arc(state.hoveredPoint.x, state.hoveredPoint.y, radius, 0, Math.PI * 2);
      ctx.fillStyle = '#4ade80';
      ctx.fill();
      ctx.strokeStyle = '#fff';
      ctx.lineWidth = 3;
      ctx.stroke();

      const num = (state.hoveredPoint.index ?? 0) + 1;
      ctx.fillStyle = '#fff';
      ctx.font = 'bold 16px sans-serif';
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      ctx.fillText(String(num), state.hoveredPoint.x, state.hoveredPoint.y);
    }

    // 绘制找到的位置标记 (地图标点样式/水滴形状，底部尖端指向坐标)
    if (state.foundPoint && state.foundPointVisible) {
      const cx = state.foundPoint.x;
      const cy = state.foundPoint.y;

      ctx.save();

      const scaleFactor = 2.2;
      ctx.setTransform(
        scaleFactor,
        0,
        0,
        scaleFactor,
        cx - 11 * scaleFactor,
        cy - 30 * scaleFactor
      );

      // 水滴路径
      ctx.beginPath();
      ctx.moveTo(11, 0);
      ctx.bezierCurveTo(6.5, 0, 1, 5, 1, 10);
      ctx.bezierCurveTo(1, 18, 11, 28, 11, 30);
      ctx.bezierCurveTo(11, 28, 21, 18, 21, 10);
      ctx.bezierCurveTo(21, 5, 15.5, 0, 11, 0);
      ctx.closePath();
      ctx.fillStyle = '#4ade80';
      ctx.fill();
      ctx.strokeStyle = '#fff';
      ctx.lineWidth = 0.5 / scaleFactor;
      ctx.stroke();

      // 中心白色圆点
      ctx.beginPath();
      ctx.arc(11, 11, 3, 0, Math.PI * 2);
      ctx.fillStyle = '#fff';
      ctx.fill();

      ctx.restore();
    }
  }, [
    state.currentWidth,
    state.currentHeight,
    state.showAllColorPoints,
    state.colorInfos,
    state.hoveredPoint,
    state.foundPoint,
    state.foundPointVisible,
    state.selectRect,
    theme,
    markersCanvasRef,
  ]);
}
