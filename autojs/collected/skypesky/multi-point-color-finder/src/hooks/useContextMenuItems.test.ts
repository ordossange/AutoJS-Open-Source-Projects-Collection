import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useContextMenuItems } from './useContextMenuItems';

describe('useContextMenuItems Hook', () => {
  const mockT = (key: string) => key;
  const mockCopyRect = vi.fn();
  const mockClearRect = vi.fn();
  const mockResetColorAtPoint = vi.fn();
  const mockClearColors = vi.fn();
  const mockDeleteSelectedColor = vi.fn();
  const mockCopyPoint = vi.fn();
  const mockCopyColorValue = vi.fn();

  const createMockState = () => ({
    contextMenu: null as { x: number; y: number; colorIndex: number } | null,
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('contextMenuItems', () => {
    it('should return empty array when contextMenu is null', () => {
      const state = createMockState();
      state.contextMenu = null;

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      expect(result.current.contextMenuItems).toEqual([]);
    });

    it('should return copy and clear items when colorIndex is -2 (rect mode)', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: -2 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      expect(result.current.contextMenuItems).toHaveLength(2);
      expect(result.current.contextMenuItems[0].key).toBe('copy');
      expect(result.current.contextMenuItems[1].key).toBe('clear');
    });

    it('should return color items when colorIndex >= 0', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      expect(result.current.contextMenuItems).toHaveLength(5);
      expect(result.current.contextMenuItems[0].key).toBe('reset');
      expect(result.current.contextMenuItems[1].key).toBe('clearAll');
      expect(result.current.contextMenuItems[2].key).toBe('delete');
      expect(result.current.contextMenuItems[3].key).toBe('copyPoint');
      expect(result.current.contextMenuItems[4].key).toBe('copyColor');
    });

    it('should call copyRect when copy item is clicked', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: -2 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[0].onClick();
      });

      expect(mockCopyRect).toHaveBeenCalled();
    });

    it('should call clearRect when clear item is clicked', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: -2 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[1].onClick();
      });

      expect(mockClearRect).toHaveBeenCalled();
    });

    it('should call resetColorAtPoint with correct index', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 3 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[0].onClick();
      });

      expect(mockResetColorAtPoint).toHaveBeenCalledWith(3);
    });

    it('should call clearColors when clearAll item is clicked', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[1].onClick();
      });

      expect(mockClearColors).toHaveBeenCalled();
    });

    it('should call deleteSelectedColor when delete item is clicked', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[2].onClick();
      });

      expect(mockDeleteSelectedColor).toHaveBeenCalled();
    });

    it('should call copyPoint when copyPoint item is clicked', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[3].onClick();
      });

      expect(mockCopyPoint).toHaveBeenCalled();
    });

    it('should call copyColorValue when copyColor item is clicked', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.contextMenuItems[4].onClick();
      });

      expect(mockCopyColorValue).toHaveBeenCalled();
    });
  });

  describe('handleContextMenuOpenChange', () => {
    it('should set contextMenu to null when open becomes false', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.handleContextMenuOpenChange(false);
      });

      expect(state.contextMenu).toBeNull();
    });

    it('should not change contextMenu when open becomes true', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useContextMenuItems({
          state,
          t: mockT,
          copyRect: mockCopyRect,
          clearRect: mockClearRect,
          resetColorAtPoint: mockResetColorAtPoint,
          clearColors: mockClearColors,
          deleteSelectedColor: mockDeleteSelectedColor,
          copyPoint: mockCopyPoint,
          copyColorValue: mockCopyColorValue,
        })
      );

      act(() => {
        result.current.handleContextMenuOpenChange(true);
      });

      expect(state.contextMenu).toEqual({ x: 100, y: 200, colorIndex: 0 });
    });
  });
});
