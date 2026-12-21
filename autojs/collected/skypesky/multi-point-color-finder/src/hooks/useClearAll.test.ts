import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useClearAll } from './useClearAll';
import { ColorInfo } from '../types';

describe('useClearAll Hook', () => {
  const mockT = (key: string) => key;
  const mockSetMessageInfo = vi.fn();

  const createMockState = () => ({
    colorInfos: [] as ColorInfo[],
    selectedColorIndex: -1,
    generatedCode: '',
    selectRect: null as { x: number; y: number; w: number; h: number } | null,
    rectText: '',
    testResult: '',
    contextMenu: null as { x: number; y: number; colorIndex: number } | null,
    foundPoint: null as { x: number; y: number } | null,
    foundPointVisible: false,
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('clearAll', () => {
    it('should clear all color infos', () => {
      const state = createMockState();
      state.colorInfos = [
        { index: 0, anchor: 'None', x: 100, y: 200, color: '#FF0000', isChecked: true },
        { index: 1, anchor: 'None', x: 110, y: 210, color: '#00FF00', isChecked: true },
      ];

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.colorInfos).toEqual([]);
    });

    it('should reset selectedColorIndex to -1', () => {
      const state = createMockState();
      state.selectedColorIndex = 5;

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.selectedColorIndex).toBe(-1);
    });

    it('should clear generatedCode', () => {
      const state = createMockState();
      state.generatedCode = 'some generated code here';

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.generatedCode).toBe('');
    });

    it('should clear selectRect', () => {
      const state = createMockState();
      state.selectRect = { x: 100, y: 200, w: 300, h: 400 };

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.selectRect).toBeNull();
    });

    it('should clear rectText', () => {
      const state = createMockState();
      state.rectText = 'some rect text';

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.rectText).toBe('');
    });

    it('should clear testResult', () => {
      const state = createMockState();
      state.testResult = 'Match Success';

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.testResult).toBe('');
    });

    it('should clear contextMenu', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.contextMenu).toBeNull();
    });

    it('should clear foundPoint', () => {
      const state = createMockState();
      state.foundPoint = { x: 100, y: 200 };

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.foundPoint).toBeNull();
    });

    it('should set foundPointVisible to false', () => {
      const state = createMockState();
      state.foundPointVisible = true;

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.foundPointVisible).toBe(false);
    });

    it('should call setMessageInfo with allCleared', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('allCleared');
    });

    it('should clear all state even when some properties are already empty', () => {
      const state = createMockState();
      state.colorInfos = [
        { index: 0, anchor: 'None', x: 100, y: 200, color: '#FF0000', isChecked: true },
      ];
      state.generatedCode = 'code';
      state.foundPoint = { x: 50, y: 60 };

      const { result } = renderHook(() =>
        useClearAll({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearAll();
      });

      expect(state.colorInfos).toEqual([]);
      expect(state.selectedColorIndex).toBe(-1);
      expect(state.generatedCode).toBe('');
      expect(state.foundPoint).toBeNull();
      expect(state.foundPointVisible).toBe(false);
    });
  });
});
