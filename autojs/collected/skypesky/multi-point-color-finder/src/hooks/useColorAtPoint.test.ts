import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useColorAtPoint } from './useColorAtPoint';
import { ColorInfo } from '../types';

// Mock antd message
vi.mock('antd', () => ({
  message: {
    error: vi.fn(),
  },
}));

// Mock logger
vi.mock('../utils/logger', () => ({
  default: {
    error: vi.fn(),
  },
}));

describe('useColorAtPoint Hook', () => {
  const mockT = (key: string) => key;
  const mockSetMessageInfo = vi.fn();

  const createMockState = () => ({
    colorInfos: [] as ColorInfo[],
    currentWidth: 1920,
    currentHeight: 1080,
    selectedColorIndex: -1,
  });

  const createMockRefs = () => ({
    rgbaDataRef: { current: null as Uint8Array | null },
    rgbaWidthRef: { current: 0 },
    rgbaHeightRef: { current: 0 },
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('addColorAtPoint', () => {
    it('should add color at specified point', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      expect(state.colorInfos).toHaveLength(1);
      expect(state.colorInfos[0].x).toBe(100);
      expect(state.colorInfos[0].y).toBe(200);
    });

    it('should set index based on current colorInfos length', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      expect(state.colorInfos[0].index).toBe(0);

      await act(async () => {
        await result.current.addColorAtPoint(110, 210);
      });

      expect(state.colorInfos[1].index).toBe(1);
    });

    it('should set isChecked to true by default', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      expect(state.colorInfos[0].isChecked).toBe(true);
    });

    it('should set anchor to None when colorInfos is empty and anchor param is provided', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      // When anchor is explicitly provided, it should use "None" for first color
      await act(async () => {
        await result.current.addColorAtPoint(100, 200, 'None');
      });

      expect(state.colorInfos[0].anchor).toBe('None');
    });

    it('should use provided anchor when colorInfos is not empty', async () => {
      const state = createMockState();
      state.colorInfos = [
        { index: 0, anchor: 'None', x: 50, y: 50, color: '#FF0000', isChecked: true },
      ];
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200, 'Center');
      });

      expect(state.colorInfos[1].anchor).toBe('Center');
    });

    it('should auto-detect anchor based on x position - Left', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      // x = 100, width = 1920, 100/1920 = 0.052 < 0.25 => Left
      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      expect(state.colorInfos[0].anchor).toBe('Left');
    });

    it('should auto-detect anchor based on x position - Center', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      // x = 960, width = 1920, 960/1920 = 0.5, 0.25 < 0.5 <= 0.75 => Center
      await act(async () => {
        await result.current.addColorAtPoint(960, 200);
      });

      expect(state.colorInfos[0].anchor).toBe('Center');
    });

    it('should auto-detect anchor based on x position - Right', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      // x = 1500, width = 1920, 1500/1920 = 0.78 > 0.75 => Right
      await act(async () => {
        await result.current.addColorAtPoint(1500, 200);
      });

      expect(state.colorInfos[0].anchor).toBe('Right');
    });

    it('should read color from rgbaData when available', async () => {
      const state = createMockState();
      const refs = createMockRefs();
      // Mock RGBA data: white pixel at (100, 200)
      const mockRgbaData = new Uint8Array(1920 * 1080 * 4);
      const index = (200 * 1920 + 100) * 4;
      mockRgbaData[index] = 255; // R
      mockRgbaData[index + 1] = 255; // G
      mockRgbaData[index + 2] = 255; // B
      mockRgbaData[index + 3] = 255; // A
      refs.rgbaDataRef.current = mockRgbaData;
      refs.rgbaWidthRef.current = 1920;
      refs.rgbaHeightRef.current = 1080;

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      expect(state.colorInfos[0].color).toBe('#FFFFFF');
    });

    it('should default to #000000 when rgbaData is not available', async () => {
      const state = createMockState();
      const refs = createMockRefs();
      // refs are initialized with null/0

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      expect(state.colorInfos[0].color).toBe('#000000');
    });

    it('should set selectedColorIndex to last added color', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });
      expect(state.selectedColorIndex).toBe(0);

      await act(async () => {
        await result.current.addColorAtPoint(110, 210);
      });
      expect(state.selectedColorIndex).toBe(1);
    });

    it('should call setMessageInfo with color info', async () => {
      const state = createMockState();
      const refs = createMockRefs();

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.addColorAtPoint(100, 200);
      });

      // x=100 results in Left anchor (100/1920 = 0.052 < 0.25)
      expect(mockSetMessageInfo).toHaveBeenCalledWith('clickToAddColor: (100, 200) #000000 [Left]');
    });

    it('should not add color out of bounds (negative coordinates)', async () => {
      const state = createMockState();
      const refs = createMockRefs();
      refs.rgbaDataRef.current = new Uint8Array(1920 * 1080 * 4);
      refs.rgbaWidthRef.current = 1920;
      refs.rgbaHeightRef.current = 1080;

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      // x = -10 is out of bounds
      await act(async () => {
        await result.current.addColorAtPoint(-10, 200);
      });

      // Should use default color #000000 when coordinates are invalid
      expect(state.colorInfos[0].color).toBe('#000000');
    });

    it('should handle color at boundary x = width', async () => {
      const state = createMockState();
      const refs = createMockRefs();
      refs.rgbaDataRef.current = new Uint8Array(1920 * 1080 * 4);
      refs.rgbaWidthRef.current = 1920;
      refs.rgbaHeightRef.current = 1080;

      const { result } = renderHook(() =>
        useColorAtPoint({
          state,
          rgbaDataRef: refs.rgbaDataRef,
          rgbaWidthRef: refs.rgbaWidthRef,
          rgbaHeightRef: refs.rgbaHeightRef,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      // x = 1920 is exactly at width boundary, should be out of bounds
      await act(async () => {
        await result.current.addColorAtPoint(1920, 200);
      });

      // Coordinates at exactly width/height are out of bounds
      expect(state.colorInfos[0].color).toBe('#000000');
    });
  });
});
