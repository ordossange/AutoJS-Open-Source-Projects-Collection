import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useDragOverHandler } from './useDragOverHandler';

describe('useDragOverHandler Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleDragOver', () => {
    it('should call preventDefault on drag event', () => {
      const preventDefault = vi.fn();

      const { result } = renderHook(() => useDragOverHandler());

      act(() => {
        result.current.handleDragOver({
          preventDefault,
        } as unknown as React.DragEvent);
      });

      expect(preventDefault).toHaveBeenCalled();
    });

    it('should return handleDragOver function', () => {
      const { result } = renderHook(() => useDragOverHandler());

      expect(result.current.handleDragOver).toBeDefined();
      expect(typeof result.current.handleDragOver).toBe('function');
    });
  });
});
