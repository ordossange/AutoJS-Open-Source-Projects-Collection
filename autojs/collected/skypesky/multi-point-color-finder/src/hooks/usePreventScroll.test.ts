import { describe, it, expect, vi, beforeEach, afterEach } from 'vitest';
import { renderHook } from '@testing-library/react';
import { usePreventScroll } from './usePreventScroll';

/* eslint-disable @typescript-eslint/no-explicit-any */

describe('usePreventScroll Hook', () => {
  let addEventListenerSpy: ReturnType<typeof vi.spyOn>;
  let removeEventListenerSpy: ReturnType<typeof vi.spyOn>;

  beforeEach(() => {
    addEventListenerSpy = vi.fn();
    removeEventListenerSpy = vi.fn();
  });

  afterEach(() => {
    vi.restoreAllMocks();
  });

  it('should add scroll event listener to element', () => {
    const scrollRef = {
      current: {
        addEventListener: addEventListenerSpy,
        removeEventListener: removeEventListenerSpy,
        scrollTop: 0,
        scrollLeft: 0,
      },
    };

    renderHook(() => usePreventScroll(scrollRef as any));

    expect(addEventListenerSpy).toHaveBeenCalledWith('scroll', expect.any(Function), {
      passive: false,
    });
  });

  it('should remove scroll event listener on cleanup', () => {
    const scrollRef = {
      current: {
        addEventListener: addEventListenerSpy,
        removeEventListener: removeEventListenerSpy,
        scrollTop: 0,
        scrollLeft: 0,
      },
    };

    const { unmount } = renderHook(() => usePreventScroll(scrollRef as any));
    unmount();

    expect(removeEventListenerSpy).toHaveBeenCalledWith('scroll', expect.any(Function));
  });

  it('should not add event listener when ref.current is null', () => {
    const scrollRef = { current: null };

    renderHook(() => usePreventScroll(scrollRef as any));

    expect(addEventListenerSpy).not.toHaveBeenCalled();
  });

  it('should prevent negative scrollTop by resetting to 0', () => {
    const element = {
      addEventListener: addEventListenerSpy,
      removeEventListener: removeEventListenerSpy,
      scrollTop: -10,
      scrollLeft: 0,
    };

    const scrollRef = { current: element as any };

    let scrollHandler: ((e: Event) => void) | null = null;
    addEventListenerSpy.mockImplementation((event: string, handler: any) => {
      if (event === 'scroll') scrollHandler = handler;
    });

    renderHook(() => usePreventScroll(scrollRef as any));

    expect(scrollHandler).not.toBeNull();
    scrollHandler!({} as Event);

    expect(element.scrollTop).toBe(0);
  });

  it('should prevent negative scrollLeft by resetting to 0', () => {
    const element = {
      addEventListener: addEventListenerSpy,
      removeEventListener: removeEventListenerSpy,
      scrollTop: 0,
      scrollLeft: -5,
    };

    const scrollRef = { current: element as any };

    let scrollHandler: ((e: Event) => void) | null = null;
    addEventListenerSpy.mockImplementation((event: string, handler: any) => {
      if (event === 'scroll') scrollHandler = handler;
    });

    renderHook(() => usePreventScroll(scrollRef as any));

    expect(scrollHandler).not.toBeNull();
    scrollHandler!({} as Event);

    expect(element.scrollLeft).toBe(0);
  });

  it('should not modify positive scroll values', () => {
    const element = {
      addEventListener: addEventListenerSpy,
      removeEventListener: removeEventListenerSpy,
      scrollTop: 100,
      scrollLeft: 50,
    };

    const scrollRef = { current: element as any };

    let scrollHandler: ((e: Event) => void) | null = null;
    addEventListenerSpy.mockImplementation((event: string, handler: any) => {
      if (event === 'scroll') scrollHandler = handler;
    });

    renderHook(() => usePreventScroll(scrollRef as any));

    scrollHandler!({} as Event);

    expect(element.scrollTop).toBe(100);
    expect(element.scrollLeft).toBe(50);
  });
});
