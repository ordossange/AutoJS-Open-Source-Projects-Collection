import { useEffect } from 'react';

interface UseResizeHandlerProps {
  resizing: 'left' | null;
  setResizing: (side: 'left' | null) => void;
  setLeftSiderWidth: (width: number) => void;
}

export function useResizeHandler({
  resizing,
  setResizing,
  setLeftSiderWidth,
}: UseResizeHandlerProps) {
  useEffect(() => {
    if (!resizing) return;

    const handleMouseMove = (e: MouseEvent) => {
      if (resizing === 'left') {
        const newWidth = Math.min(600, Math.max(280, e.clientX));
        setLeftSiderWidth(newWidth);
      }
    };

    const handleMouseUp = () => {
      setResizing(null);
    };

    document.addEventListener('mousemove', handleMouseMove);
    document.addEventListener('mouseup', handleMouseUp);

    return () => {
      document.removeEventListener('mousemove', handleMouseMove);
      document.removeEventListener('mouseup', handleMouseUp);
    };
  }, [resizing, setResizing, setLeftSiderWidth]);
}
