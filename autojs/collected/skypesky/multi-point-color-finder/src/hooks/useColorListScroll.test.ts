import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook } from '@testing-library/react';
import { useColorListScroll } from './useColorListScroll';

/* eslint-disable @typescript-eslint/no-explicit-any */

describe('useColorListScroll Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  it('should scroll to bottom when colorInfosLength > 0', () => {
    const scrollTop = { value: 0 };
    const scrollHeight = { value: 500 };

    const colorListRef = {
      current: {
        scrollTop: scrollTop.value,
        scrollHeight: scrollHeight.value,
      },
    };

    renderHook(() =>
      useColorListScroll({
        colorListRef: colorListRef as any,
        colorInfosLength: 5,
      })
    );

    expect(colorListRef.current.scrollTop).toBe(scrollHeight.value);
  });

  it('should not scroll when colorInfosLength is 0', () => {
    const scrollTop = { value: 100 };

    const colorListRef = {
      current: {
        scrollTop: scrollTop.value,
        scrollHeight: 500,
      },
    };

    renderHook(() =>
      useColorListScroll({
        colorListRef: colorListRef as any,
        colorInfosLength: 0,
      })
    );

    expect(colorListRef.current.scrollTop).toBe(100);
  });

  it('should not scroll when colorListRef.current is null', () => {
    const colorListRef = { current: null };

    renderHook(() =>
      useColorListScroll({
        colorListRef: colorListRef as any,
        colorInfosLength: 5,
      })
    );

    // Should not throw
  });

  it('should scroll to bottom when colorInfosLength increases', () => {
    const scrollHeight = 300;

    const colorListRef = {
      current: {
        scrollTop: 0,
        scrollHeight,
      },
    };

    const { rerender } = renderHook(
      ({ length }: { length: number }) =>
        useColorListScroll({
          colorListRef: colorListRef as any,
          colorInfosLength: length,
        }),
      { initialProps: { length: 0 } }
    );

    rerender({ length: 3 });

    expect(colorListRef.current.scrollTop).toBe(scrollHeight);
  });
});
