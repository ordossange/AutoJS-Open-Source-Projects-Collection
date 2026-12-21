import { useCallback } from 'react';
import { ColorInfo } from '../types';

interface UseClearAllProps {
  state: {
    colorInfos: ColorInfo[];
    selectedColorIndex: number;
    generatedCode: string;
    selectRect: { x: number; y: number; w: number; h: number } | null;
    rectText: string;
    testResult: string;
    contextMenu: { x: number; y: number; colorIndex: number } | null;
    foundPoint: { x: number; y: number } | null;
    foundPointVisible: boolean;
  };
  t: (key: string) => string;
  setMessageInfo: (msg: string) => void;
}

export function useClearAll({ state, t, setMessageInfo }: UseClearAllProps) {
  const clearAll = useCallback(() => {
    state.colorInfos = [];
    state.selectedColorIndex = -1;
    state.generatedCode = '';
    state.selectRect = null;
    state.rectText = '';
    state.testResult = '';
    setMessageInfo(t('allCleared'));
    state.contextMenu = null;
    state.foundPoint = null;
    state.foundPointVisible = false;
  }, [state, t, setMessageInfo]);

  return {
    clearAll,
  };
}
