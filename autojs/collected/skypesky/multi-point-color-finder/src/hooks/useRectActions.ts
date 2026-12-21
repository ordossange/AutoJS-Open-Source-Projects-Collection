import { useCallback } from 'react';
import { writeText } from '@tauri-apps/plugin-clipboard-manager';
import { message } from 'antd';

interface UseRectActionsProps {
  state: {
    rectText: string;
    selectRect: { x: number; y: number; w: number; h: number } | null;
    contextMenu: { x: number; y: number; colorIndex: number } | null;
  };
  t: (key: string) => string;
  setMessageInfo: (msg: string) => void;
}

export function useRectActions({ state, t, setMessageInfo }: UseRectActionsProps) {
  const copyRect = useCallback(async () => {
    if (state.rectText) {
      await writeText(state.rectText);
      setMessageInfo(`${t('copied')}: ${state.rectText}`);
      message.success(`${t('copied')}: ${state.rectText}`);
    }
    state.contextMenu = null;
  }, [state.rectText, state.contextMenu, t, setMessageInfo]);

  const clearRect = useCallback(() => {
    state.rectText = '';
    state.selectRect = null;
    setMessageInfo(t('rectCleared'));
    state.contextMenu = null;
    message.info(t('rectCleared'));
  }, [state, t, setMessageInfo]);

  return {
    copyRect,
    clearRect,
  };
}
