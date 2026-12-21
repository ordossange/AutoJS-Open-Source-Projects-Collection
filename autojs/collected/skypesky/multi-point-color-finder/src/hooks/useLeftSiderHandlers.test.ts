import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useLeftSiderHandlers } from './useLeftSiderHandlers';
import { SCALE_OPTIONS } from '../utils/constants';

describe('useLeftSiderHandlers Hook', () => {
  const mockUpdateSetting = vi.fn();

  const createMockState = () => ({
    selectionMode: false,
    scaleIndex: 7,
    scale: SCALE_OPTIONS[7],
    contextMenu: null as { x: number; y: number; colorIndex: number } | null,
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleToggleSelectionMode', () => {
    it('should toggle selectionMode from false to true', () => {
      const state = createMockState();
      state.selectionMode = false;

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleToggleSelectionMode();
      });

      expect(state.selectionMode).toBe(true);
    });

    it('should toggle selectionMode from true to false', () => {
      const state = createMockState();
      state.selectionMode = true;

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleToggleSelectionMode();
      });

      expect(state.selectionMode).toBe(false);
    });
  });

  describe('handleScaleChange', () => {
    it('should update scaleIndex and scale', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleChange(3);
      });

      expect(state.scaleIndex).toBe(3);
      expect(state.scale).toBe(SCALE_OPTIONS[3]);
    });

    it('should call updateSetting with scale_index', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleChange(5);
      });

      expect(mockUpdateSetting).toHaveBeenCalledWith('scale_index', 5);
    });

    it('should update to minimum scale (0.3)', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleChange(0);
      });

      expect(state.scaleIndex).toBe(0);
      expect(state.scale).toBe(0.3);
    });

    it('should update to maximum scale (2.0)', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleChange(12);
      });

      expect(state.scaleIndex).toBe(12);
      expect(state.scale).toBe(2.0);
    });
  });

  describe('handleFormatChange', () => {
    it('should call updateSetting with format_mode', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleFormatChange('AutoJs比色');
      });

      expect(mockUpdateSetting).toHaveBeenCalledWith('format_mode', 'AutoJs比色');
    });

    it('should update to anchor find color format', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleFormatChange('锚点找色');
      });

      expect(mockUpdateSetting).toHaveBeenCalledWith('format_mode', '锚点找色');
    });

    it('should update to anchor compare format', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleFormatChange('锚点比色');
      });

      expect(mockUpdateSetting).toHaveBeenCalledWith('format_mode', '锚点比色');
    });
  });

  describe('handleRectContextMenu', () => {
    it('should set contextMenu with colorIndex -2', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleRectContextMenu({
          preventDefault: vi.fn(),
          clientX: 100,
          clientY: 200,
        } as unknown as React.MouseEvent);
      });

      expect(state.contextMenu).toEqual({
        x: 100,
        y: 200,
        colorIndex: -2,
      });
    });

    it('should call preventDefault on event', () => {
      const state = createMockState();
      const preventDefault = vi.fn();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleRectContextMenu({
          preventDefault,
          clientX: 50,
          clientY: 75,
        } as unknown as React.MouseEvent);
      });

      expect(preventDefault).toHaveBeenCalled();
    });
  });

  describe('handleScaleIndexChange', () => {
    it('should update scaleIndex and scale', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleIndexChange(8);
      });

      expect(state.scaleIndex).toBe(8);
      expect(state.scale).toBe(SCALE_OPTIONS[8]);
    });

    it('should call updateSetting with scale_index', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleIndexChange(10);
      });

      expect(mockUpdateSetting).toHaveBeenCalledWith('scale_index', 10);
    });

    it('should handle scale index same as handleScaleChange', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useLeftSiderHandlers({
          state,
          updateSetting: mockUpdateSetting,
        })
      );

      act(() => {
        result.current.handleScaleIndexChange(6);
      });

      expect(state.scale).toBe(SCALE_OPTIONS[6]);
      expect(mockUpdateSetting).toHaveBeenCalledWith('scale_index', 6);
    });
  });
});
