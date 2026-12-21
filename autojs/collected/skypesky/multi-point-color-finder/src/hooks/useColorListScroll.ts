import { useEffect } from 'react';

interface UseColorListScrollProps {
  colorListRef: React.RefObject<HTMLDivElement | null>;
  colorInfosLength: number;
}

export function useColorListScroll({ colorListRef, colorInfosLength }: UseColorListScrollProps) {
  useEffect(() => {
    if (colorListRef.current && colorInfosLength > 0) {
      colorListRef.current.scrollTop = colorListRef.current.scrollHeight;
    }
  }, [colorInfosLength, colorListRef]);
}
