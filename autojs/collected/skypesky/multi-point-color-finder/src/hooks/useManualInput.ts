import { useCallback } from 'react';
import { message } from 'antd';
import { ColorInfo } from '../types';
import logger from '../utils/logger';

interface UseManualInputProps {
  state: {
    colorInfos: ColorInfo[];
    currentWidth: number;
    currentHeight: number;
    selectedColorIndex: number;
    showManualInput: boolean;
    manualInputX: string;
    manualInputY: string;
  };
  rgbaDataRef: React.MutableRefObject<Uint8Array | null>;
  rgbaWidthRef: React.MutableRefObject<number>;
  rgbaHeightRef: React.MutableRefObject<number>;
  t: (key: string) => string;
  setMessageInfo: (msg: string) => void;
}

export function useManualInput({
  state,
  rgbaDataRef,
  rgbaWidthRef,
  rgbaHeightRef,
  t,
  setMessageInfo,
}: UseManualInputProps) {
  const handleManualInputAdd = useCallback(async () => {
    const x = parseInt(state.manualInputX, 10);
    const y = parseInt(state.manualInputY, 10);

    if (isNaN(x) || isNaN(y)) {
      message.error(t('invalidCoordinates') || 'Invalid coordinates');
      return;
    }

    if (x < 0 || y < 0 || x >= state.currentWidth || y >= state.currentHeight) {
      message.error(t('coordinatesOutOfRange') || 'Coordinates out of image range');
      return;
    }

    try {
      // 直接从 rgbaDataRef 读取像素颜色，而非调用 Rust 命令
      const data = rgbaDataRef.current;
      const width = rgbaWidthRef.current;
      const height = rgbaHeightRef.current;
      let color = 'rgb(0,0,0)';
      if (data && width > 0 && height > 0) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
          const dataIndex = (y * width + x) * 4;
          const r = data[dataIndex];
          const g = data[dataIndex + 1];
          const b = data[dataIndex + 2];
          color = `rgb(${r},${g},${b})`;
        }
      }

      const finalAnchor =
        x > state.currentWidth * 0.75 ? 'Right' : x > state.currentWidth * 0.25 ? 'Center' : 'Left';
      const newColorInfo: ColorInfo = {
        index: state.colorInfos.length,
        anchor: state.colorInfos.length === 0 ? 'None' : finalAnchor,
        x,
        y,
        color,
        isChecked: true,
      };
      const newColors = [...state.colorInfos, newColorInfo];
      state.colorInfos = newColors;
      state.selectedColorIndex = newColors.length - 1;
      setMessageInfo(`${t('clickToAddColor')}: (${x}, ${y}) ${color} [${finalAnchor}]`);

      state.showManualInput = false;
      state.manualInputX = '';
      state.manualInputY = '';
    } catch (err) {
      logger.error(err);
      message.error(`${t('error')}: ${err}`);
    }
  }, [state, t, setMessageInfo, rgbaDataRef, rgbaWidthRef, rgbaHeightRef]);

  return {
    handleManualInputAdd,
  };
}
