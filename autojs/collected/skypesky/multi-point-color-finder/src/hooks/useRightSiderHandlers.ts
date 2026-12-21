import { useCallback } from 'react';
import { message } from 'antd';

interface UseRightSiderHandlersProps {
  state: {
    hoveredPoint: { x: number; y: number; index?: number } | null;
    showAllColorPoints: boolean;
    showManualInput: boolean;
    manualInputX: string;
    manualInputY: string;
  };
  t: (key: string) => string;
  writeText: (text: string) => void;
}

export function useRightSiderHandlers({ state, t, writeText }: UseRightSiderHandlersProps) {
  const handleHoverPoint = useCallback(
    (point: { x: number; y: number; index?: number } | null) => {
      // index === -1 表示悬停在"显示所有点"的 Tag 上，只设置 showAllColorPoints
      if (point?.index === -1) {
        state.hoveredPoint = null;
        state.showAllColorPoints = true;
      } else {
        state.hoveredPoint = point;
        state.showAllColorPoints = false;
      }
    },
    [state]
  );

  const handleCopyPoint = useCallback(
    (x: number, y: number) => {
      writeText(`${x},${y}`);
      message.success(`${t('copied')}: ${x},${y}`);
    },
    [writeText, t]
  );

  const handleCopyColor = useCallback(
    (color: string) => {
      writeText(color);
      message.success(`${t('copied')}: ${color}`);
    },
    [writeText, t]
  );

  const handleShowManualInputChange = useCallback(
    (show: boolean) => {
      state.showManualInput = show;
    },
    [state]
  );

  const handleManualInputXChange = useCallback(
    (value: string) => {
      state.manualInputX = value;
    },
    [state]
  );

  const handleManualInputYChange = useCallback(
    (value: string) => {
      state.manualInputY = value;
    },
    [state]
  );

  const handleLoupeColorClick = useCallback(
    (color: string) => {
      writeText(color);
      message.success(`${t('copied')}: ${color}`);
    },
    [writeText, t]
  );

  return {
    handleHoverPoint,
    handleCopyPoint,
    handleCopyColor,
    handleShowManualInputChange,
    handleManualInputXChange,
    handleManualInputYChange,
    handleLoupeColorClick,
  };
}
