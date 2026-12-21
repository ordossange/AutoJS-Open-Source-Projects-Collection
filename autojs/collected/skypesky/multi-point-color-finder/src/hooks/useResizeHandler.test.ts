import { describe, it, expect, vi, beforeEach, afterEach } from 'vitest';
import { renderHook } from '@testing-library/react';
import { useResizeHandler } from './useResizeHandler';

/* eslint-disable @typescript-eslint/no-explicit-any */

describe('useResizeHandler Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  afterEach(() => {
    vi.restoreAllMocks();
  });

  it('should not add event listeners when resizing is null', () => {
    const addEventListenerSpy = vi.spyOn(document, 'addEventListener');

    renderHook(() =>
      useResizeHandler({
        resizing: null,
        setResizing: vi.fn(),
        setLeftSiderWidth: vi.fn(),
      })
    );

    // Only selectionchange is called by React, not our handlers
    expect(addEventListenerSpy).toHaveBeenCalledTimes(1);
    expect(addEventListenerSpy).not.toHaveBeenCalledWith('mousemove', expect.any(Function));
  });

  it('should add mousemove and mouseup listeners when resizing is "left"', () => {
    const addEventListenerSpy = vi.spyOn(document, 'addEventListener');

    renderHook(() =>
      useResizeHandler({
        resizing: 'left',
        setResizing: vi.fn(),
        setLeftSiderWidth: vi.fn(),
      })
    );

    expect(addEventListenerSpy).toHaveBeenCalledWith('mousemove', expect.any(Function));
    expect(addEventListenerSpy).toHaveBeenCalledWith('mouseup', expect.any(Function));
  });

  it('should remove event listeners on cleanup', () => {
    const removeEventListenerSpy = vi.spyOn(document, 'removeEventListener');

    const { unmount } = renderHook(() =>
      useResizeHandler({
        resizing: 'left',
        setResizing: vi.fn(),
        setLeftSiderWidth: vi.fn(),
      })
    );

    unmount();

    expect(removeEventListenerSpy).toHaveBeenCalledWith('mousemove', expect.any(Function));
    expect(removeEventListenerSpy).toHaveBeenCalledWith('mouseup', expect.any(Function));
  });

  it('should update left sider width on mouse move when resizing left', () => {
    const setLeftSiderWidth = vi.fn();
    vi.spyOn(document, 'addEventListener').mockImplementation((event: string, handler: any) => {
      if (event === 'mousemove') {
        // Store handler for later
        (window as any).__mouseMoveHandler = handler;
      }
    });

    renderHook(() =>
      useResizeHandler({
        resizing: 'left',
        setResizing: vi.fn(),
        setLeftSiderWidth,
      })
    );

    const mouseMoveHandler = (window as any).__mouseMoveHandler;

    // Simulate mouse move at clientX = 350
    mouseMoveHandler({ clientX: 350 } as unknown as MouseEvent);

    expect(setLeftSiderWidth).toHaveBeenCalledWith(350);
  });

  it('should clamp width to minimum 280', () => {
    const setLeftSiderWidth = vi.fn();

    vi.spyOn(document, 'addEventListener').mockImplementation((event: string, handler: any) => {
      if (event === 'mousemove') {
        (window as any).__mouseMoveHandler = handler;
      }
    }) as any;

    renderHook(() =>
      useResizeHandler({
        resizing: 'left',
        setResizing: vi.fn(),
        setLeftSiderWidth,
      })
    );

    const mouseMoveHandler = (window as any).__mouseMoveHandler;
    mouseMoveHandler({ clientX: 100 } as unknown as MouseEvent);

    expect(setLeftSiderWidth).toHaveBeenCalledWith(280);
  });

  it('should clamp width to maximum 600', () => {
    const setLeftSiderWidth = vi.fn();

    vi.spyOn(document, 'addEventListener').mockImplementation((event: string, handler: any) => {
      if (event === 'mousemove') {
        (window as any).__mouseMoveHandler = handler;
      }
    }) as any;

    renderHook(() =>
      useResizeHandler({
        resizing: 'left',
        setResizing: vi.fn(),
        setLeftSiderWidth,
      })
    );

    const mouseMoveHandler = (window as any).__mouseMoveHandler;
    mouseMoveHandler({ clientX: 800 } as unknown as MouseEvent);

    expect(setLeftSiderWidth).toHaveBeenCalledWith(600);
  });

  it('should call setResizing(null) on mouseup', () => {
    const setResizing = vi.fn();

    vi.spyOn(document, 'addEventListener').mockImplementation((event: string, handler: any) => {
      if (event === 'mouseup') {
        (window as any).__mouseUpHandler = handler;
      }
    }) as any;

    renderHook(() =>
      useResizeHandler({
        resizing: 'left',
        setResizing,
        setLeftSiderWidth: vi.fn(),
      })
    );

    const mouseUpHandler = (window as any).__mouseUpHandler;
    mouseUpHandler({} as unknown as MouseEvent);

    expect(setResizing).toHaveBeenCalledWith(null);
  });

  it('should not call setLeftSiderWidth when resizing is not left', () => {
    const setLeftSiderWidth = vi.fn();

    vi.spyOn(document, 'addEventListener').mockImplementation((event: string, handler: any) => {
      if (event === 'mousemove') {
        (window as any).__mouseMoveHandler = handler;
      }
    }) as any;

    renderHook(() =>
      useResizeHandler({
        resizing: null, // resizing is not 'left'
        setResizing: vi.fn(),
        setLeftSiderWidth,
      })
    );

    const mouseMoveHandler = (window as any).__mouseMoveHandler;
    mouseMoveHandler({ clientX: 350 } as unknown as MouseEvent);

    // setLeftSiderWidth should not be called when resizing is not 'left'
    expect(setLeftSiderWidth).not.toHaveBeenCalled();
  });
});
