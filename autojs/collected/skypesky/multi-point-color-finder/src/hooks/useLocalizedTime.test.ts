import { describe, it, expect, vi, beforeEach } from 'vitest';
import { renderHook } from '@testing-library/react';
import { useLocalizedTime } from './useLocalizedTime';

describe('useLocalizedTime Hook', () => {
  beforeEach(() => {
    vi.clearAllMocks();
  });

  describe('returned function', () => {
    it('should return empty string when expiryTime is undefined', () => {
      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: undefined,
          language: 'zh',
        })
      );

      expect(result.current()).toBe('');
    });

    it('should return expired message in Chinese when time is past', () => {
      const pastTime = Math.floor(Date.now() / 1000) - 100; // 100 seconds ago

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: pastTime,
          language: 'zh',
        })
      );

      expect(result.current()).toBe('已过期');
    });

    it('should return expired message in English when time is past', () => {
      const pastTime = Math.floor(Date.now() / 1000) - 100;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: pastTime,
          language: 'en',
        })
      );

      expect(result.current()).toBe('Expired');
    });

    it('should return years in Chinese for >= 365 days', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 365 * 24 * 60 * 60 + 1000; // ~1 year + small buffer

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh',
        })
      );

      expect(result.current()).toMatch(/年/);
    });

    it('should return years in English for >= 365 days', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 365 * 24 * 60 * 60 + 1000;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toMatch(/year/);
    });

    it('should return months in Chinese for >= 30 days', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 60 * 24 * 60 * 60; // ~2 months

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh',
        })
      );

      expect(result.current()).toMatch(/月/);
    });

    it('should return days and hours in Chinese', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 2 * 24 * 60 * 60 + 3 * 60 * 60; // 2 days + 3 hours

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh',
        })
      );

      expect(result.current()).toContain('天');
      expect(result.current()).toContain('小时');
    });

    it('should return days and hours in English', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 2 * 24 * 60 * 60 + 3 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toContain('days');
      expect(result.current()).toContain('hours');
    });

    it('should return expiring soon when time is very small', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 10; // 10 seconds

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toBe('Expiring soon');
    });

    it('should return 即将过期 in Chinese when time is very small', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 10;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh',
        })
      );

      expect(result.current()).toBe('即将过期');
    });

    it('should handle language starting with zh', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 24 * 60 * 60; // 1 day

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh-CN',
        })
      );

      expect(result.current()).toContain('天');
    });

    it('should handle language starting with en', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 24 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en-US',
        })
      );

      expect(result.current()).toContain('day');
    });

    it('should use singular for 1 day/hour/minute in English', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 1 * 24 * 60 * 60 + 1 * 60 * 60 + 1 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toContain('1 day');
      expect(result.current()).toContain('1 hour');
      expect(result.current()).toContain('1 minute');
    });

    it('should NOT include hours when hours is 0 in Chinese', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 2 * 24 * 60 * 60 + 30 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh',
        })
      );

      expect(result.current()).toContain('天');
      expect(result.current()).not.toContain('小时');
      expect(result.current()).toContain('分钟');
    });

    it('should NOT include hours when hours is 0 in English', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 2 * 24 * 60 * 60 + 30 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toContain('days');
      expect(result.current()).not.toContain('hours');
      expect(result.current()).toContain('minutes');
    });

    it('should NOT include minutes when minutes is 0 in Chinese', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 1 * 24 * 60 * 60 + 5 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'zh',
        })
      );

      expect(result.current()).toContain('天');
      expect(result.current()).toContain('小时');
      expect(result.current()).not.toContain('分钟');
    });

    it('should NOT include minutes when minutes is 0 in English', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 1 * 24 * 60 * 60 + 5 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toContain('day');
      expect(result.current()).toContain('hours');
      expect(result.current()).not.toContain('minutes');
    });

    it('should use plural hours in English when hours > 1', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 1 * 24 * 60 * 60 + 3 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toContain('hours');
    });

    it('should use plural minutes in English when minutes > 1', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 5 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toContain('minutes');
    });

    it('should NOT use plural for 1 year in English', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 365 * 24 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toBe('1 year');
    });

    it('should use plural years in English when years > 1', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 730 * 24 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toBe('2 years');
    });

    it('should NOT use plural for 1 month in English', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 30 * 24 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toBe('1 month');
    });

    it('should use plural months in English when months > 1', () => {
      const futureTime = Math.floor(Date.now() / 1000) + 60 * 24 * 60 * 60;

      const { result } = renderHook(() =>
        useLocalizedTime({
          expiryTime: futureTime,
          language: 'en',
        })
      );

      expect(result.current()).toBe('2 months');
    });
  });
});
