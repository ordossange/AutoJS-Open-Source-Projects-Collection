import { useCallback } from 'react';
import { message } from 'antd';
import { ColorInfo } from '../types';
import { rgbToHex } from '../utils/color';
import logger from '../utils/logger';

/**
 * useColorAtPoint Hook 的属性接口
 * 负责在指定坐标添加颜色点，自动获取该位置的像素颜色
 *
 * @property state - 应用状态对象
 * @property rgbaDataRef - RGBA 像素数据引用（用于直接读取颜色）
 * @property rgbaWidthRef - 图像宽度引用
 * @property rgbaHeightRef - 图像高度引用
 * @property t - i18n 翻译函数
 * @property setMessageInfo - 设置消息提示回调
 */
interface UseColorAtPointProps {
  /** 应用状态对象 */
  state: {
    /** 颜色信息列表 */
    colorInfos: ColorInfo[];
    /** 当前图像宽度 */
    currentWidth: number;
    /** 当前图像高度 */
    currentHeight: number;
    /** 选中的颜色索引 */
    selectedColorIndex: number;
  };
  /** RGBA 像素数据引用（用于直接读取颜色） */
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  /** 图像宽度引用 */
  rgbaWidthRef: React.MutableRefObject<number>;
  /** 图像高度引用 */
  rgbaHeightRef: React.MutableRefObject<number>;
  /** i18n 翻译函数 */
  t: (key: string) => string;
  /** 设置消息提示 */
  setMessageInfo: (msg: string) => void;
}

export function useColorAtPoint({
  state,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
  t,
  setMessageInfo,
}: UseColorAtPointProps) {
  const addColorAtPoint = useCallback(
    async (x: number, y: number, anchor?: string) => {
      try {
        // 直接从 rgbaDataRef 读取像素颜色，而非调用 Rust 命令
        const data = rgbaDataRef.current;
        const width = rgbaWidthRef.current;
        const height = rgbaHeightRef.current;
        let color = '#000000';
        if (data && width > 0 && height > 0) {
          if (x >= 0 && x < width && y >= 0 && y < height) {
            const dataIndex = (y * width + x) * 4;
            const r = data[dataIndex];
            const g = data[dataIndex + 1];
            const b = data[dataIndex + 2];
            color = rgbToHex(r, g, b);
          }
        }

        let finalAnchor: string;
        if (anchor) {
          finalAnchor = state.colorInfos.length === 0 ? 'None' : anchor;
        } else {
          finalAnchor =
            x > state.currentWidth * 0.75
              ? 'Right'
              : x > state.currentWidth * 0.25
                ? 'Center'
                : 'Left';
        }
        const newColorInfo: ColorInfo = {
          index: state.colorInfos.length,
          anchor: finalAnchor,
          x,
          y,
          color,
          isChecked: true,
        };
        const newColors = [...state.colorInfos, newColorInfo];
        state.colorInfos = newColors;
        state.selectedColorIndex = newColors.length - 1;
        setMessageInfo(`${t('clickToAddColor')}: (${x}, ${y}) ${color} [${finalAnchor}]`);
      } catch (err) {
        logger.error(err);
        message.error(`${t('error')}: ${err}`);
      }
    },
    [
      state.colorInfos,
      state.currentWidth,
      t,
      setMessageInfo,
      rgbaDataRef,
      rgbaWidthRef,
      rgbaHeightRef,
    ]
  );

  return {
    addColorAtPoint,
  };
}
