import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useClipboardImport } from '../hooks/useClipboardImport';
import { ColorInfo } from '../types';

// Mock Tauri APIs
vi.mock('@tauri-apps/api/core', () => ({
  invoke: vi.fn(),
}));

vi.mock('@tauri-apps/plugin-clipboard-manager', () => ({
  readText: vi.fn(),
}));

vi.mock('antd', () => ({
  message: {
    warning: vi.fn(),
    success: vi.fn(),
    error: vi.fn(),
  },
}));

import { invoke } from '@tauri-apps/api/core';
import { readText } from '@tauri-apps/plugin-clipboard-manager';
import { message } from 'antd';

describe('useClipboardImport Hook', () => {
  const mockT = (key: string) => key;
  const mockSetMessageInfo = vi.fn();

  const createMockState = () => ({
    colorInfos: [] as ColorInfo[],
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('importFromClipboard', () => {
    it('should handle empty clipboard', async () => {
      const state = createMockState();
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('');

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('clipboardEmpty');
      expect(message.warning).toHaveBeenCalledWith('clipboardEmpty');
    });

    it('should handle whitespace-only clipboard', async () => {
      const state = createMockState();
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('   \n\r\t  ');

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('clipboardEmpty');
      expect(message.warning).toHaveBeenCalledWith('clipboardEmpty');
    });

    it('should handle null clipboard', async () => {
      const state = createMockState();
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue(null);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('clipboardEmpty');
    });

    it('should import AutoJs find colors successfully', async () => {
      const state = createMockState();
      const mockColors = [
        { x: 100, y: 200, color: '#FF0000', anchor: 'None', is_checked: true },
        { x: 110, y: 210, color: '#00FF00', anchor: 'None', is_checked: true },
      ];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue(
        'autojs100/200/0xFF0000,0|0|0x00FF00'
      );
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(invoke).toHaveBeenCalledWith('import_color_infos', {
        text: 'autojs100/200/0xFF0000,0|0|0x00FF00',
      });
      expect(state.colorInfos).toHaveLength(2);
      expect(state.colorInfos[0]).toEqual({
        index: 0,
        anchor: 'None',
        x: 100,
        y: 200,
        color: '#FF0000',
        isChecked: true,
      });
      expect(mockSetMessageInfo).toHaveBeenCalledWith('Imported 2 colors');
      expect(message.success).toHaveBeenCalledWith('Imported 2 colors');
    });

    it('should import anchor find colors successfully', async () => {
      const state = createMockState();
      const mockColors = [
        { x: 834, y: 850, color: '#0dd989', anchor: 'Center', is_checked: true },
        { x: 686, y: 848, color: '#0dd989', anchor: 'Center', is_checked: true },
      ];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue(
        '[center|834|850|0dd989],[center|686|848|0dd989]'
      );
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos).toHaveLength(2);
      expect(state.colorInfos[0].anchor).toBe('Center');
    });

    it('should import DM find colors successfully', async () => {
      const state = createMockState();
      const mockColors = [{ x: 100, y: 200, color: '#FF0000', anchor: 'None', is_checked: true }];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('dm100/200/0xFF0000');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos).toHaveLength(1);
    });

    it('should import compare format colors successfully', async () => {
      const state = createMockState();
      const mockColors = [{ x: 100, y: 200, color: '#FF0000', anchor: null, is_checked: true }];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('100|200|FF0000');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos).toHaveLength(1);
    });

    it('should handle failed import - no colors returned', async () => {
      const state = createMockState();
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('some invalid text');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue([]);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith('parseFailed');
      expect(message.error).toHaveBeenCalledWith('parseFailed');
    });

    it('should handle invoke error', async () => {
      const state = createMockState();
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('some text');
      (invoke as ReturnType<typeof vi.fn>).mockRejectedValue(new Error('Invoke failed'));

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(mockSetMessageInfo).toHaveBeenCalledWith(expect.stringContaining('importFailed'));
      expect(message.error).toHaveBeenCalledWith(expect.stringContaining('importFailed'));
    });

    it('should preserve anchor value from backend', async () => {
      const state = createMockState();
      const mockColors = [
        { x: 100, y: 200, color: '#FF0000', anchor: 'Left', is_checked: true },
        { x: 300, y: 400, color: '#00FF00', anchor: 'Right', is_checked: true },
      ];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue(
        '[left|100|200|FF0000],[right|300|400|00FF00]'
      );
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos[0].anchor).toBe('Left');
      expect(state.colorInfos[1].anchor).toBe('Right');
    });

    it('should use None as default anchor when not provided', async () => {
      const state = createMockState();
      const mockColors = [{ x: 100, y: 200, color: '#FF0000', anchor: null, is_checked: true }];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('100|200|FF0000');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos[0].anchor).toBe('None');
    });

    it('should set correct index for each color', async () => {
      const state = createMockState();
      const mockColors = [
        { x: 100, y: 200, color: '#FF0000', anchor: 'None', is_checked: true },
        { x: 110, y: 210, color: '#00FF00', anchor: 'None', is_checked: true },
        { x: 120, y: 220, color: '#0000FF', anchor: 'None', is_checked: true },
      ];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('100|200|FF0000');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos[0].index).toBe(0);
      expect(state.colorInfos[1].index).toBe(1);
      expect(state.colorInfos[2].index).toBe(2);
    });

    it('should use is_checked from backend when provided', async () => {
      const state = createMockState();
      const mockColors = [{ x: 100, y: 200, color: '#FF0000', anchor: 'None', is_checked: false }];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('100|200|FF0000');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos[0].isChecked).toBe(false);
    });

    it('should default isChecked to true when is_checked is undefined', async () => {
      const state = createMockState();
      const mockColors = [
        { x: 100, y: 200, color: '#FF0000', anchor: 'None' }, // no is_checked
      ];
      (readText as ReturnType<typeof vi.fn>).mockResolvedValue('100|200|FF0000');
      (invoke as ReturnType<typeof vi.fn>).mockResolvedValue(mockColors);

      const { result } = renderHook(() =>
        useClipboardImport({
          state,
          t: mockT,
          setMessageInfo: mockSetMessageInfo,
        })
      );

      await act(async () => {
        await result.current.importFromClipboard();
      });

      expect(state.colorInfos[0].isChecked).toBe(true);
    });
  });
});
