import { useEffect, useRef, useCallback } from 'react';

/**
 * useLoupeUpdater Hook 的属性接口
 * 负责管理放大镜的更新逻辑，使用 requestAnimationFrame 实现平滑更新
 *
 * @property currentWidth - 当前图像宽度
 * @property currentHeight - 当前图像高度
 * @property loupeRefreshInterval - 放大镜刷新间隔（毫秒）
 * @property onUpdateLoupe - 放大镜位置更新回调
 * @property setHoverColor - 设置悬停颜色回调
 * @property pendingMousePosRef - 待处理的鼠标位置引用
 * @property rgbaDataRef - RGBA 像素数据引用
 * @property rgbaWidthRef - 图像宽度引用
 * @property rgbaHeightRef - 图像高度引用
 */
interface UseLoupeUpdaterProps {
  /** 当前图像宽度（像素） */
  currentWidth: number;
  /** 当前图像高度（像素） */
  currentHeight: number;
  /** 放大镜刷新间隔（毫秒），避免更新太频繁 */
  loupeRefreshInterval: number;
  /** 放大镜位置更新回调 */
  onUpdateLoupe: (x: number, y: number) => Promise<void>;
  /** 设置悬停颜色回调 */
  setHoverColor: (color: string) => void;
  /** 待处理的鼠标位置（用于节流） */
  pendingMousePosRef: React.MutableRefObject<{ x: number; y: number } | null>;
  /** RGBA 像素数据引用（用于直接读取颜色） */
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  /** 图像宽度引用 */
  rgbaWidthRef: React.MutableRefObject<number>;
  /** 图像高度引用 */
  rgbaHeightRef: React.MutableRefObject<number>;
}

export function useLoupeUpdater({
  currentWidth,
  currentHeight: _currentHeight,
  loupeRefreshInterval,
  onUpdateLoupe,
  setHoverColor,
  pendingMousePosRef,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
}: UseLoupeUpdaterProps) {
  const rafIdRef = useRef<number | null>(null);

  const updateColor = useCallback(
    async (pos: { x: number; y: number }) => {
      try {
        // 直接从 rgbaDataRef 读取像素颜色，而非调用 Rust 命令
        const data = rgbaDataRef.current;
        const width = rgbaWidthRef.current;
        const height = rgbaHeightRef.current;
        if (data && width > 0 && height > 0) {
          const { x, y } = pos;
          if (x >= 0 && x < width && y >= 0 && y < height) {
            const dataIndex = (y * width + x) * 4;
            const r = data[dataIndex];
            const g = data[dataIndex + 1];
            const b = data[dataIndex + 2];
            setHoverColor(`rgb(${r},${g},${b})`);
          }
        }
        await onUpdateLoupe(pos.x, pos.y);
      } catch {
        // 忽略错误
      }
    },
    [onUpdateLoupe, setHoverColor, rgbaDataRef, rgbaWidthRef, rgbaHeightRef]
  );

  useEffect(() => {
    if (currentWidth === 0) return;

    let lastUpdateTime = 0;
    const minInterval = loupeRefreshInterval;

    const loop = (timestamp: number) => {
      const pos = pendingMousePosRef.current;
      // 只有在有pending位置时才更新，避免不必要的 RAF 循环
      if (pos && timestamp - lastUpdateTime >= minInterval) {
        lastUpdateTime = timestamp;
        updateColor(pos);
      }
      rafIdRef.current = requestAnimationFrame(loop);
    };

    rafIdRef.current = requestAnimationFrame(loop);

    return () => {
      if (rafIdRef.current !== null) {
        cancelAnimationFrame(rafIdRef.current);
        rafIdRef.current = null;
      }
    };
  }, [currentWidth, updateColor, loupeRefreshInterval, pendingMousePosRef]);
}
