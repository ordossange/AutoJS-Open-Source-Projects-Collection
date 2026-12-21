import { useEffect, RefObject } from 'react';

export function usePreventScroll(scrollRef: RefObject<HTMLElement | null>) {
  useEffect(() => {
    const element = scrollRef.current;
    if (!element) return;

    const handleScroll = () => {
      if (element.scrollTop < 0) {
        element.scrollTop = 0;
      }
      if (element.scrollLeft < 0) {
        element.scrollLeft = 0;
      }
    };

    element.addEventListener('scroll', handleScroll, { passive: false });
    return () => {
      element.removeEventListener('scroll', handleScroll);
    };
  }, [scrollRef]);
}
