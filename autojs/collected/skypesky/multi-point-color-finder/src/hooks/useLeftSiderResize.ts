import { useCallback } from 'react';

interface UseLeftSiderResizeProps {
  setResizing: (side: 'left' | null) => void;
}

export function useLeftSiderResize({ setResizing }: UseLeftSiderResizeProps) {
  const handleStartResize = useCallback(
    (e: React.MouseEvent) => {
      e.preventDefault();
      e.stopPropagation();
      setResizing('left');
    },
    [setResizing]
  );

  return {
    handleStartResize,
  };
}
