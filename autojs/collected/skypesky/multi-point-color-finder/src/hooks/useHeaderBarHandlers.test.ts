import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook, act } from '@testing-library/react';
import { useHeaderBarHandlers } from './useHeaderBarHandlers';

describe('useHeaderBarHandlers Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('handleShowWelcome', () => {
    it('should set showWelcomeManually to true', () => {
      const state = {
        showWelcomeManually: false,
        showSettings: false,
      };

      const { result } = renderHook(() =>
        useHeaderBarHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleShowWelcome();
      });

      expect(state.showWelcomeManually).toBe(true);
    });
  });

  describe('handleShowSettings', () => {
    it('should set showSettings to true', () => {
      const state = {
        showWelcomeManually: false,
        showSettings: false,
      };

      const { result } = renderHook(() =>
        useHeaderBarHandlers({
          state,
        })
      );

      act(() => {
        result.current.handleShowSettings();
      });

      expect(state.showSettings).toBe(true);
    });
  });

  it('should handle both handlers independently', () => {
    const state = {
      showWelcomeManually: false,
      showSettings: false,
    };

    const { result } = renderHook(() =>
      useHeaderBarHandlers({
        state,
      })
    );

    act(() => {
      result.current.handleShowSettings();
    });
    expect(state.showSettings).toBe(true);
    expect(state.showWelcomeManually).toBe(false);

    act(() => {
      result.current.handleShowWelcome();
    });
    expect(state.showWelcomeManually).toBe(true);
    expect(state.showSettings).toBe(true); // should remain true
  });
});
