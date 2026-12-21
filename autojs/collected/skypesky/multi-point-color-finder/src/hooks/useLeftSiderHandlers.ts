import { useCallback } from 'react';
import { AppSettings } from '../types';
import { SCALE_OPTIONS } from '../utils/constants';

interface UseLeftSiderHandlersProps {
  state: {
    selectionMode: boolean;
    scaleIndex: number;
    scale: number;
    contextMenu: { x: number; y: number; colorIndex: number } | null;
  };
  updateSetting: <K extends keyof AppSettings>(key: K, value: AppSettings[K]) => void;
}

export function useLeftSiderHandlers({ state, updateSetting }: UseLeftSiderHandlersProps) {
  const handleToggleSelectionMode = useCallback(() => {
    state.selectionMode = !state.selectionMode;
  }, [state]);

  const handleScaleChange = useCallback(
    (index: number) => {
      state.scaleIndex = index;
      state.scale = SCALE_OPTIONS[index];
      updateSetting('scale_index', index);
    },
    [state, updateSetting]
  );

  const handleFormatChange = useCallback(
    (value: string) => {
      updateSetting('format_mode', value);
    },
    [updateSetting]
  );

  const handleRectContextMenu = useCallback(
    (e: React.MouseEvent) => {
      e.preventDefault();
      state.contextMenu = {
        x: e.clientX,
        y: e.clientY,
        colorIndex: -2,
      };
    },
    [state]
  );

  const handleScaleIndexChange = useCallback(
    (index: number) => {
      state.scaleIndex = index;
      state.scale = SCALE_OPTIONS[index];
      updateSetting('scale_index', index);
    },
    [state, updateSetting]
  );

  return {
    handleToggleSelectionMode,
    handleScaleChange,
    handleFormatChange,
    handleRectContextMenu,
    handleScaleIndexChange,
  };
}
