import { describe, it, expect, beforeEach } from 'vitest';
import { useUiStore } from '@/stores/uiStore';

function getState() {
  return useUiStore.getState();
}

function resetStore() {
  useUiStore.setState({
    isSaving: false,
    lastSavedAt: null,
    sidebarCollapsed: false,
  });
}

describe('uiStore', () => {
  beforeEach(() => {
    resetStore();
  });

  // ── 初始状态 ──

  describe('初始状态', () => {
    it('有正确的默认值', () => {
      const s = getState();
      expect(s.isSaving).toBe(false);
      expect(s.lastSavedAt).toBeNull();
      expect(s.sidebarCollapsed).toBe(false);
    });
  });

  // ── setSaving ──

  describe('setSaving', () => {
    it('设置保存中状态', () => {
      getState().setSaving(true);
      expect(getState().isSaving).toBe(true);
    });

    it('取消保存中状态', () => {
      getState().setSaving(true);
      getState().setSaving(false);
      expect(getState().isSaving).toBe(false);
    });
  });

  // ── setLastSavedAt ──

  describe('setLastSavedAt', () => {
    it('记录保存时间戳', () => {
      const now = new Date('2026-06-01T10:00:00Z');
      getState().setLastSavedAt(now);

      expect(getState().lastSavedAt).toEqual(now);
    });

    it('多次设置更新为最新时间', () => {
      const t1 = new Date('2026-06-01T10:00:00Z');
      const t2 = new Date('2026-06-01T11:00:00Z');

      getState().setLastSavedAt(t1);
      getState().setLastSavedAt(t2);

      expect(getState().lastSavedAt).toEqual(t2);
    });
  });

  // ── toggleSidebar ──

  describe('toggleSidebar', () => {
    it('切换侧边栏折叠状态', () => {
      expect(getState().sidebarCollapsed).toBe(false);

      getState().toggleSidebar();
      expect(getState().sidebarCollapsed).toBe(true);

      getState().toggleSidebar();
      expect(getState().sidebarCollapsed).toBe(false);
    });
  });
});
