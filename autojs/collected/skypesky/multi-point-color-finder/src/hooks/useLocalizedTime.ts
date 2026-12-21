import { useCallback } from 'react';
import dayjs from 'dayjs';
import duration from 'dayjs/plugin/duration.js';

dayjs.extend(duration);

interface UseLocalizedTimeProps {
  expiryTime?: number;
  language: string;
}

// 计算剩余时间的内部函数
function computeRemainingTime(expiryTime: number, language: string): string {
  if (!expiryTime) return '';

  const now = Math.floor(Date.now() / 1000);
  const remainingTime = expiryTime - now;

  if (remainingTime <= 0) {
    return language.startsWith('zh') ? '已过期' : 'Expired';
  }

  const isZh = language.startsWith('zh');
  const d = dayjs.duration(remainingTime, 'seconds');

  const days = Math.floor(d.asDays());
  const hours = d.hours();
  const minutes = d.minutes();

  const formatZh = (day: number, hr: number, min: number): string => {
    const parts: string[] = [];
    if (day > 0) parts.push(`${day}天`);
    if (hr > 0) parts.push(`${hr}小时`);
    if (min > 0) parts.push(`${min}分钟`);
    if (parts.length === 0) return '即将过期';
    return parts.join('');
  };

  const formatEn = (day: number, hr: number, min: number): string => {
    const parts: string[] = [];
    if (day > 0) parts.push(`${day} day${day > 1 ? 's' : ''}`);
    if (hr > 0) parts.push(`${hr} hour${hr > 1 ? 's' : ''}`);
    if (min > 0) parts.push(`${min} minute${min > 1 ? 's' : ''}`);
    if (parts.length === 0) return 'Expiring soon';
    return parts.join(' ');
  };

  if (days >= 365) {
    const years = Math.floor(days / 365);
    return isZh ? `${years}年` : `${years} year${years > 1 ? 's' : ''}`;
  } else if (days >= 30) {
    const months = Math.floor(days / 30);
    return isZh ? `${months}月` : `${months} month${months > 1 ? 's' : ''}`;
  } else {
    return isZh ? formatZh(days, hours, minutes) : formatEn(days, hours, minutes);
  }
}

// 返回一个函数，每次调用时根据当前时间动态计算剩余时间
export function useLocalizedTime({ expiryTime, language }: UseLocalizedTimeProps): () => string {
  return useCallback(() => {
    return computeRemainingTime(expiryTime ?? 0, language);
  }, [expiryTime, language]);
}
