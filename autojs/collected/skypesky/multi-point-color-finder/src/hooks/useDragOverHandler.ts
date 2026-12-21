import { useCallback } from 'react';

export function useDragOverHandler() {
  const handleDragOver = useCallback((e: React.DragEvent) => {
    e.preventDefault();
  }, []);

  return {
    handleDragOver,
  };
}
