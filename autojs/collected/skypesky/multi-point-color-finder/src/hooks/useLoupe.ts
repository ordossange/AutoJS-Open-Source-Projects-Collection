import { useCallback } from 'react';
import { LoupePixel } from '../types';
import { rgbToHex } from '../utils/color';
import logger from '../utils/logger';

/**
 * useLoupe Hook 的属性接口
 * 负责计算放大镜显示的像素网格（以鼠标位置为中心的 25x15 像素区域）
 *
 * @property state - 应用状态对象
 * @property rgbaDataRef - RGBA 像素数据引用（用于读取颜色）
 * @property rgbaWidthRef - 图像宽度引用
 * @property rgbaHeightRef - 图像高度引用
 */
interface UseLoupeProps {
  /** 应用状态对象 */
  state: {
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 放大镜像素网格（二维数组，25列 x 15行） */
    loupePixels: LoupePixel[][];
  };
  /** RGBA 像素数据引用 */
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  /** 图像宽度引用 */
  rgbaWidthRef: React.MutableRefObject<number>;
  /** 图像高度引用 */
  rgbaHeightRef: React.MutableRefObject<number>;
}

export function useLoupe({ state, rgbaDataRef, rgbaWidthRef, rgbaHeightRef }: UseLoupeProps) {
  const GRID_COLS = 25;
  const GRID_ROWS = 15;
  const OFFSET_X = Math.floor(GRID_COLS / 2);
  const OFFSET_Y = Math.floor(GRID_ROWS / 2);

  const updateLoupe = useCallback(
    async (x: number, y: number) => {
      const width = rgbaWidthRef.current;
      const height = rgbaHeightRef.current;
      const data = rgbaDataRef.current;
      if (width === 0 || height === 0 || !data) return;

      try {
        // 计算区域范围（考虑边界 clamping）
        const x1 = Math.max(0, x - OFFSET_X);
        const y1 = Math.max(0, y - OFFSET_Y);
        const x2 = Math.min(width - 1, x + OFFSET_X);
        const y2 = Math.min(height - 1, y + OFFSET_Y);

        // 实际的区域宽度（可能小于 GRID_COLS 当靠近边缘时）
        const actualRegionWidth = x2 - x1 + 1;
        const actualRegionHeight = y2 - y1 + 1;

        const pixels: LoupePixel[][] = [];

        for (let py = 0; py < GRID_ROWS; py++) {
          const row: LoupePixel[] = [];
          for (let px = 0; px < GRID_COLS; px++) {
            // 计算这个 grid 位置对应的原始图像坐标
            const srcX = x1 + Math.floor((px / GRID_COLS) * actualRegionWidth);
            const srcY = y1 + Math.floor((py / GRID_ROWS) * actualRegionHeight);

            // 直接从 rgbaDataRef 读取像素数据
            const dataIndex = (srcY * width + srcX) * 4;
            if (dataIndex + 2 < data.length) {
              const r = data[dataIndex];
              const g = data[dataIndex + 1];
              const b = data[dataIndex + 2];
              row.push({
                color: rgbToHex(r, g, b),
              });
            } else {
              row.push({ color: '#000000' });
            }
          }
          pixels.push(row);
        }
        state.loupePixels = pixels;
      } catch (err) {
        logger.error('[Loupe] error:', err);
      }
    },
    [state, rgbaDataRef, rgbaWidthRef, rgbaHeightRef, OFFSET_X, OFFSET_Y]
  );

  return {
    updateLoupe,
  };
}
