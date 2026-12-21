import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useStartResize } from './useStartResize';

describe('useStartResize Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('startResize', () => {
    it('should call setResizing with "left"', () => {
      const setResizing = vi.fn();

      const { result } = renderHook(() =>
        useStartResize({
          setResizing,
        })
      );

      act(() => {
        result.current.startResize(
          {
            preventDefault: vi.fn(),
            stopPropagation: vi.fn(),
          } as unknown as React.MouseEvent,
          'left'
        );
      });

      expect(setResizing).toHaveBeenCalledWith('left');
    });

    it('should call preventDefault on event', () => {
      const setResizing = vi.fn();
      const preventDefault = vi.fn();
      const stopPropagation = vi.fn();

      const { result } = renderHook(() =>
        useStartResize({
          setResizing,
        })
      );

      act(() => {
        result.current.startResize(
          {
            preventDefault,
            stopPropagation,
          } as unknown as React.MouseEvent,
          'left'
        );
      });

      expect(preventDefault).toHaveBeenCalled();
      expect(stopPropagation).toHaveBeenCalled();
    });

    it('should call setResizing when side is provided', () => {
      const setResizing = vi.fn();

      const { result } = renderHook(() =>
        useStartResize({
          setResizing,
        })
      );

      act(() => {
        result.current.startResize(
          {
            preventDefault: vi.fn(),
            stopPropagation: vi.fn(),
          } as unknown as React.MouseEvent,
          'left'
        );
      });

      expect(setResizing).toHaveBeenCalledWith('left');
    });
  });
});
