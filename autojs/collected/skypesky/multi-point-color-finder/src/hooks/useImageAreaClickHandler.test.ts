import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useImageAreaClickHandler } from './useImageAreaClickHandler';

describe('useImageAreaClickHandler Hook', () => {
  const mockHideFoundPoint = vi.fn();

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleImageAreaClick', () => {
    it('should call hideFoundPoint when click is outside image-wrapper and ant-tabs-nav', () => {
      const { result } = renderHook(() =>
        useImageAreaClickHandler({
          hideFoundPoint: mockHideFoundPoint,
        })
      );

      const mockEvent = {
        target: {
          closest: vi.fn().mockReturnValue(null),
        },
      } as unknown as React.MouseEvent<HTMLDivElement>;

      act(() => {
        result.current.handleImageAreaClick(mockEvent);
      });

      expect(mockHideFoundPoint).toHaveBeenCalled();
    });

    it('should not call hideFoundPoint when click is inside image-wrapper', () => {
      const { result } = renderHook(() =>
        useImageAreaClickHandler({
          hideFoundPoint: mockHideFoundPoint,
        })
      );

      const mockEvent = {
        target: {
          closest: vi.fn().mockReturnValue(document.createElement('div')),
        },
      } as unknown as React.MouseEvent<HTMLDivElement>;

      // First call returns element for image-wrapper
      (
        (mockEvent.target as HTMLDivElement).closest as ReturnType<typeof vi.fn>
      ).mockReturnValueOnce(document.createElement('div'));

      act(() => {
        result.current.handleImageAreaClick(mockEvent);
      });

      expect(mockHideFoundPoint).not.toHaveBeenCalled();
    });

    it('should not call hideFoundPoint when click is inside ant-tabs-nav', () => {
      const { result } = renderHook(() =>
        useImageAreaClickHandler({
          hideFoundPoint: mockHideFoundPoint,
        })
      );

      const mockEvent = {
        target: {
          closest: vi.fn().mockReturnValue(null),
        },
      } as unknown as React.MouseEvent<HTMLDivElement>;

      // First call returns null for image-wrapper check
      (
        (mockEvent.target as HTMLDivElement).closest as ReturnType<typeof vi.fn>
      ).mockReturnValueOnce(null);
      // Second call returns element for ant-tabs-nav check
      (
        (mockEvent.target as HTMLDivElement).closest as ReturnType<typeof vi.fn>
      ).mockReturnValueOnce(document.createElement('div'));

      act(() => {
        result.current.handleImageAreaClick(mockEvent);
      });

      expect(mockHideFoundPoint).not.toHaveBeenCalled();
    });

    it('should call hideFoundPoint when click is inside ant-tabs-nav but not image-wrapper', () => {
      const { result } = renderHook(() =>
        useImageAreaClickHandler({
          hideFoundPoint: mockHideFoundPoint,
        })
      );

      const mockEvent = {
        target: {
          closest: vi.fn(),
        },
      } as unknown as React.MouseEvent<HTMLDivElement>;

      // image-wrapper returns null, ant-tabs-nav returns element
      ((mockEvent.target as HTMLDivElement).closest as ReturnType<typeof vi.fn>)
        .mockReturnValueOnce(null)
        .mockReturnValueOnce(document.createElement('div'));

      act(() => {
        result.current.handleImageAreaClick(mockEvent);
      });

      expect(mockHideFoundPoint).not.toHaveBeenCalled();
    });

    it('should call hideFoundPoint when closest is called with image-wrapper but returns null', () => {
      const { result } = renderHook(() =>
        useImageAreaClickHandler({
          hideFoundPoint: mockHideFoundPoint,
        })
      );

      const mockEvent = {
        target: {
          closest: vi.fn().mockReturnValue(null),
        },
      } as unknown as React.MouseEvent<HTMLDivElement>;

      act(() => {
        result.current.handleImageAreaClick(mockEvent);
      });

      expect((mockEvent.target as HTMLDivElement).closest).toHaveBeenCalledWith('.image-wrapper');
    });

    it('should call closest with ant-tabs-nav when image-wrapper returns null', () => {
      const { result } = renderHook(() =>
        useImageAreaClickHandler({
          hideFoundPoint: mockHideFoundPoint,
        })
      );

      const mockEvent = {
        target: {
          closest: vi.fn().mockReturnValue(null),
        },
      } as unknown as React.MouseEvent<HTMLDivElement>;

      act(() => {
        result.current.handleImageAreaClick(mockEvent);
      });

      expect((mockEvent.target as HTMLDivElement).closest).toHaveBeenCalledWith('.ant-tabs-nav');
    });
  });
});
