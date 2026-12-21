import { useCallback } from 'react';

interface UseStartResizeProps {
  setResizing: (side: 'left' | null) => void;
}

export function useStartResize({ setResizing }: UseStartResizeProps) {
  const startResize = useCallback(
    (e: React.MouseEvent, side: 'left') => {
      e.preventDefault();
      e.stopPropagation();
      setResizing(side);
    },
    [setResizing]
  );

  return {
    startResize,
  };
}
