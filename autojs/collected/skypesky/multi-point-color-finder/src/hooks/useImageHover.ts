import { useCallback } from 'react';

interface UseImageHoverProps {
  state: {
    isSelecting: boolean;
    contextMenu: { x: number; y: number; colorIndex: number } | null;
  };
}

export function useImageHover({ state }: UseImageHoverProps) {
  const handleMouseEnter = useCallback(() => {}, []);

  const handleMouseLeave = useCallback(() => {
    state.isSelecting = false;
    state.contextMenu = null;
  }, [state]);

  return {
    handleMouseEnter,
    handleMouseLeave,
  };
}
