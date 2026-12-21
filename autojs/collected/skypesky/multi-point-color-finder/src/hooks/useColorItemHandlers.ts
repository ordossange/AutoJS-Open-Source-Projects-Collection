import { useCallback } from 'react';

interface UseColorItemHandlersProps {
  state: {
    selectedColorIndex: number;
    contextMenu: { x: number; y: number; colorIndex: number } | null;
  };
}

export function useColorItemHandlers({ state }: UseColorItemHandlersProps) {
  const handleColorItemClick = useCallback(
    (index: number) => {
      state.selectedColorIndex = index;
    },
    [state]
  );

  const handleColorItemContextMenu = useCallback(
    (e: React.MouseEvent, index: number) => {
      e.preventDefault();
      state.contextMenu = { x: e.clientX, y: e.clientY, colorIndex: index };
    },
    [state]
  );

  return {
    handleColorItemClick,
    handleColorItemContextMenu,
  };
}
