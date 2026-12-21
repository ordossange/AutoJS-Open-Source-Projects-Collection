import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useColorItemHandlers } from './useColorItemHandlers';

describe('useColorItemHandlers Hook', () => {
  const createMockState = () => ({
    selectedColorIndex: -1,
    contextMenu: null as { x: number; y: number; colorIndex: number } | null,
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleColorItemClick', () => {
    it('should set selectedColorIndex', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemClick(0);
      });

      expect(state.selectedColorIndex).toBe(0);
    });

    it('should update selectedColorIndex to different value', () => {
      const state = createMockState();
      state.selectedColorIndex = 0;

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemClick(5);
      });

      expect(state.selectedColorIndex).toBe(5);
    });

    it('should allow selecting same index again', () => {
      const state = createMockState();
      state.selectedColorIndex = 3;

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemClick(3);
      });

      expect(state.selectedColorIndex).toBe(3);
    });
  });

  describe('handleColorItemContextMenu', () => {
    it('should set contextMenu with correct colorIndex', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemContextMenu(
          {
            preventDefault: vi.fn(),
            clientX: 100,
            clientY: 200,
          } as unknown as React.MouseEvent,
          3
        );
      });

      expect(state.contextMenu).toEqual({
        x: 100,
        y: 200,
        colorIndex: 3,
      });
    });

    it('should call preventDefault on event', () => {
      const state = createMockState();
      const preventDefault = vi.fn();

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemContextMenu(
          {
            preventDefault,
            clientX: 50,
            clientY: 75,
          } as unknown as React.MouseEvent,
          0
        );
      });

      expect(preventDefault).toHaveBeenCalled();
    });

    it('should set contextMenu for first item (index 0)', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemContextMenu(
          {
            preventDefault: vi.fn(),
            clientX: 10,
            clientY: 20,
          } as unknown as React.MouseEvent,
          0
        );
      });

      expect(state.contextMenu).toEqual({
        x: 10,
        y: 20,
        colorIndex: 0,
      });
    });

    it('should update existing contextMenu with new values', () => {
      const state = createMockState();
      state.contextMenu = { x: 50, y: 60, colorIndex: 2 };

      const { result } = renderHook(() =>
        useColorItemHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleColorItemContextMenu(
          {
            preventDefault: vi.fn(),
            clientX: 150,
            clientY: 250,
          } as unknown as React.MouseEvent,
          7
        );
      });

      expect(state.contextMenu).toEqual({
        x: 150,
        y: 250,
        colorIndex: 7,
      });
    });
  });
});
