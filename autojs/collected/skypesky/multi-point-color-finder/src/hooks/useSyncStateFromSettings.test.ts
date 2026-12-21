import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useSyncStateFromSettings } from './useSyncStateFromSettings';
import { AppSettings } from '../types';
import { SCALE_OPTIONS } from '../utils/constants';

/* eslint-disable @typescript-eslint/no-explicit-any */

// Mock i18n
vi.mock('react-i18next', () => ({
  useTranslation: () => ({
    i18n: {
      changeLanguage: vi.fn(),
    },
  }),
}));

describe('useSyncStateFromSettings Hook', () => {
  const mockUpdateSetting = vi.fn();

  const createMockSettings = (): AppSettings => ({
    last_ip: null,
    last_port: null,
    last_selected_device_id: null,
    scale_index: 7,
    sim_index: 0,
    format_mode: 'AutoJs找色',
    loupe_refresh_interval: 200,
    language: 'zh',
    theme: 'light',
    shortcuts: {
      addLeftAnchor: 'A',
      addCenterAnchor: 'S',
      addRightAnchor: 'D',
      clearList: 'F1',
      zoomIn: '+',
      zoomOut: '-',
      screenshot: 'S',
      import: 'I',
      test: 'T',
      generate: 'G',
      copy: 'C',
      clear: 'D',
      settings: '',
      rotate: 'R',
      reset: '0',
    },
    show_welcome_on_launch: true,
    successful_connections: [],
  });

  const createMockState = () => ({
    scaleIndex: 7,
    scale: SCALE_OPTIONS[7],
    showWelcome: true as boolean,
  });

  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('initialization', () => {
    it('should sync scale_index from settings', async () => {
      const settings = createMockSettings();
      settings.scale_index = 5;
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      // Wait for effect to run
      await act(async () => {});

      expect(state.scaleIndex).toBe(5);
      expect(state.scale).toBe(SCALE_OPTIONS[5]);
    });

    it('should use default scale_index of 7 when not set', async () => {
      const settings = createMockSettings();
      settings.scale_index = undefined as any;
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(state.scaleIndex).toBe(7);
      expect(state.scale).toBe(SCALE_OPTIONS[7]);
    });

    it('should call updateSetting for sim_index', async () => {
      const settings = createMockSettings();
      settings.sim_index = 2;
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(mockUpdateSetting).toHaveBeenCalledWith('sim_index', 2);
    });

    it('should call updateSetting for format_mode', async () => {
      const settings = createMockSettings();
      settings.format_mode = 'AutoJs比色';
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(mockUpdateSetting).toHaveBeenCalledWith('format_mode', 'AutoJs比色');
    });

    it('should call updateSetting for loupe_refresh_interval', async () => {
      const settings = createMockSettings();
      settings.loupe_refresh_interval = 300;
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(mockUpdateSetting).toHaveBeenCalledWith('loupe_refresh_interval', 300);
    });

    it('should call updateSetting for theme', async () => {
      const settings = createMockSettings();
      settings.theme = 'dark';
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(mockUpdateSetting).toHaveBeenCalledWith('theme', 'dark');
    });

    it('should change language when settings.language is set', async () => {
      const settings = createMockSettings();
      settings.language = 'en';
      const state = createMockState();
      const settingsLoadedRef = { current: false };
      const changeLanguage = vi.fn();

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage },
        })
      );

      await act(async () => {});

      expect(changeLanguage).toHaveBeenCalledWith('en');
    });

    it('should not change language when settings.language is not set', async () => {
      const settings = createMockSettings();
      settings.language = undefined as any;
      const state = createMockState();
      const settingsLoadedRef = { current: false };
      const changeLanguage = vi.fn();

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage },
        })
      );

      await act(async () => {});

      expect(changeLanguage).not.toHaveBeenCalled();
    });

    it('should set showWelcome only on first load', async () => {
      const settings = createMockSettings();
      settings.show_welcome_on_launch = false;
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(state.showWelcome).toBe(false);
      expect(settingsLoadedRef.current).toBe(true);
    });

    it('should not update showWelcome on subsequent loads', async () => {
      const settings = createMockSettings();
      settings.show_welcome_on_launch = false;
      const state = createMockState();
      const settingsLoadedRef = { current: true }; // Already loaded

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      // showWelcome should remain unchanged (true)
      expect(state.showWelcome).toBe(true);
    });

    it('should use default values when settings properties are undefined', async () => {
      const settings = createMockSettings();
      settings.sim_index = undefined as any;
      settings.format_mode = undefined as any;
      settings.loupe_refresh_interval = undefined as any;
      settings.theme = undefined as any;
      const state = createMockState();
      const settingsLoadedRef = { current: false };

      renderHook(() =>
        useSyncStateFromSettings({
          settings,
          settingsLoading: false,
          settingsLoadedRef,
          state,
          updateSetting: mockUpdateSetting,
          i18n: { changeLanguage: vi.fn() },
        })
      );

      await act(async () => {});

      expect(mockUpdateSetting).toHaveBeenCalledWith('sim_index', 0);
      expect(mockUpdateSetting).toHaveBeenCalledWith('format_mode', 'AutoJs找色');
      expect(mockUpdateSetting).toHaveBeenCalledWith('loupe_refresh_interval', 200);
      expect(mockUpdateSetting).toHaveBeenCalledWith('theme', 'system');
    });
  });

  describe('scale_index changes', () => {
    it('should update state.scale when settings.scale_index changes', async () => {
      const settings = createMockSettings();
      const state = createMockState();
      const settingsLoadedRef = { current: true };

      const { rerender } = renderHook(
        ({ scaleIndex }: { scaleIndex: number }) => {
          useSyncStateFromSettings({
            settings: { ...settings, scale_index: scaleIndex },
            settingsLoading: false,
            settingsLoadedRef,
            state,
            updateSetting: mockUpdateSetting,
            i18n: { changeLanguage: vi.fn() },
          });
        },
        { initialProps: { scaleIndex: 7 } }
      );

      // Change scale_index
      rerender({ scaleIndex: 3 });

      expect(state.scaleIndex).toBe(3);
      expect(state.scale).toBe(SCALE_OPTIONS[3]);
    });
  });
});
