import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useRightSiderHandlers } from './useRightSiderHandlers';

// Mock antd message
vi.mock('antd', () => ({
  message: {
    success: vi.fn(),
  },
}));

import { message } from 'antd';

describe('useRightSiderHandlers Hook', () => {
  const mockT = (key: string) => key;
  const mockWriteText = vi.fn();

  const createMockState = () => ({
    hoveredPoint: null as { x: number; y: number; index?: number } | null,
    showAllColorPoints: false,
    showManualInput: false,
    manualInputX: '',
    manualInputY: '',
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleHoverPoint', () => {
    it('should set hoveredPoint and showAllColorPoints to false when index is not -1', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleHoverPoint({ x: 100, y: 200, index: 0 });
      });

      expect(state.hoveredPoint).toEqual({ x: 100, y: 200, index: 0 });
      expect(state.showAllColorPoints).toBe(false);
    });

    it('should set hoveredPoint to null and showAllColorPoints to true when index is -1', () => {
      const state = createMockState();
      state.hoveredPoint = { x: 50, y: 60 };

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleHoverPoint({ x: 0, y: 0, index: -1 });
      });

      expect(state.hoveredPoint).toBeNull();
      expect(state.showAllColorPoints).toBe(true);
    });

    it('should handle null point', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleHoverPoint(null);
      });

      expect(state.hoveredPoint).toBeNull();
      expect(state.showAllColorPoints).toBe(false);
    });

    it('should reset hoveredPoint when switching from normal point to showAll', () => {
      const state = createMockState();
      state.hoveredPoint = { x: 100, y: 200 };

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleHoverPoint({ x: 0, y: 0, index: -1 });
      });

      expect(state.hoveredPoint).toBeNull();
      expect(state.showAllColorPoints).toBe(true);
    });
  });

  describe('handleCopyPoint', () => {
    it('should write formatted point to clipboard', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleCopyPoint(100, 200);
      });

      expect(mockWriteText).toHaveBeenCalledWith('100,200');
    });

    it('should show success message with point', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleCopyPoint(50, 150);
      });

      expect(message.success).toHaveBeenCalledWith('copied: 50,150');
    });
  });

  describe('handleCopyColor', () => {
    it('should write color to clipboard', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleCopyColor('#FF0000');
      });

      expect(mockWriteText).toHaveBeenCalledWith('#FF0000');
    });

    it('should show success message with color', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleCopyColor('#00FF00');
      });

      expect(message.success).toHaveBeenCalledWith('copied: #00FF00');
    });
  });

  describe('handleShowManualInputChange', () => {
    it('should set showManualInput to true', () => {
      const state = createMockState();
      state.showManualInput = false;

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleShowManualInputChange(true);
      });

      expect(state.showManualInput).toBe(true);
    });

    it('should set showManualInput to false', () => {
      const state = createMockState();
      state.showManualInput = true;

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleShowManualInputChange(false);
      });

      expect(state.showManualInput).toBe(false);
    });
  });

  describe('handleManualInputXChange', () => {
    it('should update manualInputX', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleManualInputXChange('100');
      });

      expect(state.manualInputX).toBe('100');
    });

    it('should update manualInputX with empty string', () => {
      const state = createMockState();
      state.manualInputX = '100';

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleManualInputXChange('');
      });

      expect(state.manualInputX).toBe('');
    });
  });

  describe('handleManualInputYChange', () => {
    it('should update manualInputY', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleManualInputYChange('200');
      });

      expect(state.manualInputY).toBe('200');
    });
  });

  describe('handleLoupeColorClick', () => {
    it('should write color to clipboard', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleLoupeColorClick('#ABCDEF');
      });

      expect(mockWriteText).toHaveBeenCalledWith('#ABCDEF');
    });

    it('should show success message with color', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRightSiderHandlers({
          state,
          t: mockT,
          writeText: mockWriteText,
        })
      );

      act(() => {
        result.current.handleLoupeColorClick('#123456');
      });

      expect(message.success).toHaveBeenCalledWith('copied: #123456');
    });
  });
});
