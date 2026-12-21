import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useLeftSiderResize } from './useLeftSiderResize';

describe('useLeftSiderResize Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleStartResize', () => {
    it('should call setResizing with "left"', () => {
      const setResizing = vi.fn();

      const { result } = renderHook(() =>
        useLeftSiderResize({
          setResizing,
        })
      );

      act(() => {
        result.current.handleStartResize({
          preventDefault: vi.fn(),
          stopPropagation: vi.fn(),
        } as unknown as React.MouseEvent);
      });

      expect(setResizing).toHaveBeenCalledWith('left');
    });

    it('should call preventDefault on event', () => {
      const setResizing = vi.fn();
      const preventDefault = vi.fn();
      const stopPropagation = vi.fn();

      const { result } = renderHook(() =>
        useLeftSiderResize({
          setResizing,
        })
      );

      act(() => {
        result.current.handleStartResize({
          preventDefault,
          stopPropagation,
        } as unknown as React.MouseEvent);
      });

      expect(preventDefault).toHaveBeenCalled();
      expect(stopPropagation).toHaveBeenCalled();
    });

    it('should call setResizing only once', () => {
      const setResizing = vi.fn();

      const { result } = renderHook(() =>
        useLeftSiderResize({
          setResizing,
        })
      );

      act(() => {
        result.current.handleStartResize({
          preventDefault: vi.fn(),
          stopPropagation: vi.fn(),
        } as unknown as React.MouseEvent);
      });

      expect(setResizing).toHaveBeenCalledTimes(1);
    });
  });
});
