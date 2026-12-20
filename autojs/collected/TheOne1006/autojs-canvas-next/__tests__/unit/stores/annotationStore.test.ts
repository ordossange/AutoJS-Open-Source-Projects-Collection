import { describe, it, expect, beforeEach } from 'vitest';
import { useAnnotationStore } from '@/stores/annotationStore';
import type { ScreenshotData, Annotation } from '@/types/annotation';

function getState() {
  return useAnnotationStore.getState();
}

function makeScreenshot(overrides?: Partial<ScreenshotData>): ScreenshotData {
  return {
    id: `ss-${Math.random().toString(36).slice(2, 8)}`,
    name: 'test.png',
    dataUrl: 'data:image/png;base64,',
    width: 1080,
    height: 1920,
    annotations: [],
    ...overrides,
  };
}

function resetStore() {
  useAnnotationStore.setState({
    screenshots: [],
    activeScreenshotId: null,
    activeTool: 'select',
    selectedAnnotationId: null,
  });
}

describe('annotationStore', () => {
  beforeEach(() => {
    resetStore();
  });

  // ── 初始状态 ──

  describe('初始状态', () => {
    it('有正确的默认值', () => {
      const s = getState();
      expect(s.screenshots).toEqual([]);
      expect(s.activeScreenshotId).toBeNull();
      expect(s.activeTool).toBe('select');
      expect(s.selectedAnnotationId).toBeNull();
    });
  });

  // ── Screenshot CRUD ──

  describe('addScreenshot', () => {
    it('添加截图并自动设为 active', () => {
      const ss = makeScreenshot();
      getState().addScreenshot(ss);

      const { screenshots, activeScreenshotId } = getState();
      expect(screenshots).toHaveLength(1);
      expect(screenshots[0].id).toBe(ss.id);
      expect(activeScreenshotId).toBe(ss.id);
    });

    it('多次添加，active 是最后一个', () => {
      const ss1 = makeScreenshot({ id: 'ss1' });
      const ss2 = makeScreenshot({ id: 'ss2' });

      getState().addScreenshot(ss1);
      getState().addScreenshot(ss2);

      expect(getState().screenshots).toHaveLength(2);
      expect(getState().activeScreenshotId).toBe('ss2');
    });
  });

  describe('removeScreenshot', () => {
    it('删除指定截图', () => {
      const ss = makeScreenshot({ id: 'ss1' });
      getState().addScreenshot(ss);
      getState().removeScreenshot('ss1');

      expect(getState().screenshots).toHaveLength(0);
    });

    it('删除 active 截图时回退到第一个', () => {
      const ss1 = makeScreenshot({ id: 'ss1' });
      const ss2 = makeScreenshot({ id: 'ss2' });
      const ss3 = makeScreenshot({ id: 'ss3' });

      getState().addScreenshot(ss1);
      getState().addScreenshot(ss2);
      getState().addScreenshot(ss3);

      // active is ss3, remove it
      getState().removeScreenshot('ss3');
      expect(getState().activeScreenshotId).toBe('ss1');
    });

    it('删除非 active 截图不影响 active', () => {
      const ss1 = makeScreenshot({ id: 'ss1' });
      const ss2 = makeScreenshot({ id: 'ss2' });

      getState().addScreenshot(ss1);
      getState().addScreenshot(ss2);
      getState().setActiveScreenshot('ss1');

      getState().removeScreenshot('ss2');
      expect(getState().activeScreenshotId).toBe('ss1');
    });

    it('删除最后一个截图时 active 变为 null', () => {
      const ss = makeScreenshot({ id: 'ss1' });
      getState().addScreenshot(ss);
      getState().removeScreenshot('ss1');

      expect(getState().activeScreenshotId).toBeNull();
    });
  });

  describe('setActiveScreenshot', () => {
    it('切换 active 截图', () => {
      const ss1 = makeScreenshot({ id: 'ss1' });
      const ss2 = makeScreenshot({ id: 'ss2' });
      getState().addScreenshot(ss1);
      getState().addScreenshot(ss2);

      getState().setActiveScreenshot('ss1');
      expect(getState().activeScreenshotId).toBe('ss1');

      getState().setActiveScreenshot(null);
      expect(getState().activeScreenshotId).toBeNull();
    });
  });

  // ── Tool / Selection ──

  describe('setActiveTool', () => {
    it('切换工具', () => {
      getState().setActiveTool('region');
      expect(getState().activeTool).toBe('region');

      getState().setActiveTool('click');
      expect(getState().activeTool).toBe('click');

      getState().setActiveTool('swipe');
      expect(getState().activeTool).toBe('swipe');
    });
  });

  describe('setSelectedAnnotation', () => {
    it('设置和清除选中标注', () => {
      getState().setSelectedAnnotation('ann-1');
      expect(getState().selectedAnnotationId).toBe('ann-1');

      getState().setSelectedAnnotation(null);
      expect(getState().selectedAnnotationId).toBeNull();
    });
  });

  // ── loadScreenshots ──

  describe('loadScreenshots', () => {
    it('替换整个截图列表并自动选中第一个', () => {
      const ss1 = makeScreenshot({ id: 'ss1' });
      const ss2 = makeScreenshot({ id: 'ss2' });

      getState().loadScreenshots([ss1, ss2]);

      expect(getState().screenshots).toHaveLength(2);
      expect(getState().activeScreenshotId).toBe('ss1');
    });

    it('加载空列表时 active 为 null', () => {
      getState().loadScreenshots([]);
      expect(getState().activeScreenshotId).toBeNull();
    });

    it('清除选中标注', () => {
      getState().setSelectedAnnotation('ann-1');
      getState().loadScreenshots([makeScreenshot()]);

      expect(getState().selectedAnnotationId).toBeNull();
    });

    it('覆盖之前的数据', () => {
      getState().addScreenshot(makeScreenshot({ id: 'old' }));
      getState().loadScreenshots([makeScreenshot({ id: 'new' })]);

      expect(getState().screenshots).toHaveLength(1);
      expect(getState().screenshots[0].id).toBe('new');
    });
  });

  // ── Annotation CRUD ──

  describe('addAnnotation', () => {
    it('向指定截图添加标注', () => {
      const ss = makeScreenshot({ id: 'ss1' });
      getState().addScreenshot(ss);

      const ann: Annotation = {
        id: 'ann-1',
        type: 'region',
        x: 10, y: 20, w: 100, h: 50,
      };

      getState().addAnnotation('ss1', ann);

      expect(getState().screenshots[0].annotations).toHaveLength(1);
      expect(getState().screenshots[0].annotations[0].id).toBe('ann-1');
    });

    it('不影响其他截图的标注', () => {
      const ss1 = makeScreenshot({ id: 'ss1' });
      const ss2 = makeScreenshot({ id: 'ss2' });
      getState().loadScreenshots([ss1, ss2]);

      getState().addAnnotation('ss1', {
        id: 'ann-1', type: 'click', x: 100, y: 200,
      });

      expect(getState().screenshots[0].annotations).toHaveLength(1);
      expect(getState().screenshots[1].annotations).toHaveLength(0);
    });
  });

  describe('updateAnnotation', () => {
    it('合并部分字段到已有标注', () => {
      const ss = makeScreenshot({ id: 'ss1', annotations: [
        { id: 'ann-1', type: 'region' as const, x: 0, y: 0, w: 100, h: 100 },
      ]});
      getState().addScreenshot(ss);

      getState().updateAnnotation('ss1', 'ann-1', { label: '测试区域', x: 50 });

      const ann = getState().screenshots[0].annotations[0];
      expect(ann).toEqual({
        id: 'ann-1', type: 'region', x: 50, y: 0, w: 100, h: 100, label: '测试区域',
      });
    });

    it('更新不存在的 annotationId 不报错（no-op）', () => {
      const ss = makeScreenshot({ id: 'ss1', annotations: [] });
      getState().addScreenshot(ss);

      expect(() =>
        getState().updateAnnotation('ss1', 'nonexistent', { label: 'x' })
      ).not.toThrow();
    });
  });

  describe('removeAnnotation', () => {
    it('从指定截图删除标注', () => {
      const ss = makeScreenshot({ id: 'ss1', annotations: [
        { id: 'ann-1', type: 'click' as const, x: 10, y: 20 },
        { id: 'ann-2', type: 'click' as const, x: 30, y: 40 },
      ]});
      getState().addScreenshot(ss);

      getState().removeAnnotation('ss1', 'ann-1');

      expect(getState().screenshots[0].annotations).toHaveLength(1);
      expect(getState().screenshots[0].annotations[0].id).toBe('ann-2');
    });

    it('不影响其他截图的标注', () => {
      const ann: Annotation = { id: 'ann-1', type: 'click', x: 10, y: 20 };
      const ss1 = makeScreenshot({ id: 'ss1', annotations: [ann] });
      const ss2 = makeScreenshot({ id: 'ss2', annotations: [{ ...ann, id: 'ann-2' }] });
      getState().loadScreenshots([ss1, ss2]);

      getState().removeAnnotation('ss1', 'ann-1');

      expect(getState().screenshots[0].annotations).toHaveLength(0);
      expect(getState().screenshots[1].annotations).toHaveLength(1);
    });
  });
});
