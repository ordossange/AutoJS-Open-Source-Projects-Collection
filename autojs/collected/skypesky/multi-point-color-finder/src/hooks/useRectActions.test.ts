import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useRectActions } from './useRectActions';

// Mock clipboard plugin
vi.mock('@tauri-apps/plugin-clipboard-manager', () => ({
  writeText: vi.fn(),
}));

// Mock antd message
vi.mock('antd', () => ({
  message: {
    success: vi.fn(),
    info: vi.fn(),
    warning: vi.fn(),
    error: vi.fn(),
  },
}));

import { writeText } from '@tauri-apps/plugin-clipboard-manager';
import { message } from 'antd';

describe('useRectActions Hook', () => {
  const mockT = (key: string) => key;
  const mockSetMessageInfo = vi.fn();

  const createMockState = () => ({
    rectText: '',
    selectRect: null as { x: number; y: number; w: number; h: number } | null,
    contextMenu: null as { x: number; y: number; colorIndex: number } | null,
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('copyRect', () => {
    it('should copy rectText to clipboard', async () => {
      const state = createMockState();
      state.rectText = '100,200,300,400';
      (writeText as ReturnType<typeof vi.fn>).mockResolvedValue(undefined);

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.copyRect();
      });

      expect(writeText).toHaveBeenCalledWith('100,200,300,400');
    });

    it('should show success message after copying', async () => {
      const state = createMockState();
      state.rectText = 'rect text';
      (writeText as ReturnType<typeof vi.fn>).mockResolvedValue(undefined);

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.copyRect();
      });

      expect(message.success).toHaveBeenCalledWith('copied: rect text');
    });

    it('should set message info after copying', async () => {
      const state = createMockState();
      state.rectText = 'test rect';
      (writeText as ReturnType<typeof vi.fn>).mockResolvedValue(undefined);

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.copyRect();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('copied: test rect');
    });

    it('should close context menu after copying', async () => {
      const state = createMockState();
      state.rectText = 'test';
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };
      (writeText as ReturnType<typeof vi.fn>).mockResolvedValue(undefined);

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.copyRect();
      });

      expect(state.contextMenu).toBeNull();
    });

    it('should not call writeText when rectText is empty', async () => {
      const state = createMockState();
      state.rectText = '';

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.copyRect();
      });

      expect(writeText).not.toHaveBeenCalled();
    });
  });

  describe('clearRect', () => {
    it('should clear rectText', () => {
      const state = createMockState();
      state.rectText = 'some rect text';

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearRect();
      });

      expect(state.rectText).toBe('');
    });

    it('should clear selectRect', () => {
      const state = createMockState();
      state.selectRect = { x: 100, y: 200, w: 300, h: 400 };

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearRect();
      });

      expect(state.selectRect).toBeNull();
    });

    it('should set message info', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearRect();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('rectCleared');
    });

    it('should show info message', () => {
      const state = createMockState();

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearRect();
      });

      expect(message.info).toHaveBeenCalledWith('rectCleared');
    });

    it('should close context menu', () => {
      const state = createMockState();
      state.contextMenu = { x: 100, y: 200, colorIndex: 0 };

      const { result } = renderHook(() =>
        useRectActions({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      act(() => {
        result.current.clearRect();
      });

      expect(state.contextMenu).toBeNull();
    });
  });
});
