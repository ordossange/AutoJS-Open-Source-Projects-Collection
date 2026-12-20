import { describe, it, expect, beforeEach } from 'vitest';
import { useProjectStore } from '@/stores/projectStore';

function getState() {
  return useProjectStore.getState();
}

function resetStore() {
  useProjectStore.setState({
    project: {
      id: 'default',
      name: '新项目',
      displayName: '新项目',
      desc: '',
      app: {},
      notify: {},
      vars: {},
    },
  });
}

describe('projectStore', () => {
  beforeEach(() => {
    resetStore();
  });

  // ── Default state ──

  describe('初始状态', () => {
    it('有正确的默认值', () => {
      const { project } = getState();
      expect(project.id).toBe('default');
      expect(project.name).toBe('新项目');
      expect(project.desc).toBe('');
      expect(project.app).toEqual({});
      expect(project.notify).toEqual({});
      expect(project.vars).toEqual({});
    });
  });

  // ── updateProject ──

  describe('updateProject', () => {
    it('合并部分字段到 project', () => {
      getState().updateProject({ name: '我的项目', desc: '测试描述' });

      const { project } = getState();
      expect(project.name).toBe('我的项目');
      expect(project.desc).toBe('测试描述');
      expect(project.id).toBe('default'); // 未改变
    });

    it('不会丢失未传入的字段', () => {
      getState().updateProject({ name: '改名' });

      const { project } = getState();
      expect(project.name).toBe('改名');
      expect(project.desc).toBe('');
      expect(project.vars).toEqual({});
    });
  });

  // ── updateApp ──

  describe('updateApp', () => {
    it('合并部分字段到 app 配置', () => {
      getState().updateApp({ packageName: 'com.example.app' });

      expect(getState().project.app.packageName).toBe('com.example.app');
    });

    it('多次 update 合并而非覆盖', () => {
      getState().updateApp({ name: 'TestApp' });
      getState().updateApp({ packageName: 'com.test' });

      const { app } = getState().project;
      expect(app.name).toBe('TestApp');
      expect(app.packageName).toBe('com.test');
    });
  });

  // ── updateNotify ──

  describe('updateNotify', () => {
    it('合并部分字段到 notify 配置', () => {
      getState().updateNotify({ local: { enabled: true, sound: true } });

      expect(getState().project.notify.local).toEqual({ enabled: true, sound: true });
    });

    it('不同 notify 渠道独立更新', () => {
      getState().updateNotify({ local: { enabled: true } });
      getState().updateNotify({ pushplus: { enabled: true, token: 'abc' } });

      const { notify } = getState().project;
      expect(notify.local).toEqual({ enabled: true });
      expect(notify.pushplus).toEqual({ enabled: true, token: 'abc' });
    });
  });

  // ── setVar / removeVar ──

  describe('setVar / removeVar', () => {
    it('setVar 创建新变量', () => {
      getState().setVar('count', 0);
      expect(getState().project.vars.count).toBe(0);
    });

    it('setVar 更新已有变量', () => {
      getState().setVar('count', 0);
      getState().setVar('count', 5);
      expect(getState().project.vars.count).toBe(5);
    });

    it('removeVar 删除变量', () => {
      getState().setVar('count', 10);
      getState().setVar('total', 20);
      getState().removeVar('count');

      const { vars } = getState().project;
      expect(vars).toEqual({ total: 20 });
    });

    it('removeVar 删除不存在的 key 不报错', () => {
      expect(() => getState().removeVar('nonexistent')).not.toThrow();
      expect(getState().project.vars).toEqual({});
    });

    it('支持多个变量共存', () => {
      getState().setVar('a', 1);
      getState().setVar('b', 2);
      getState().setVar('c', 3);

      expect(getState().project.vars).toEqual({ a: 1, b: 2, c: 3 });
    });
  });

  // ── loadProject ──

  describe('loadProject', () => {
    it('完整替换 project 对象', () => {
      const full = {
        id: 'proj-1',
        name: '加载的项目',
        displayName: '加载的项目',
        desc: '从API加载',
        app: { packageName: 'com.loaded' },
        notify: { local: { enabled: true } },
        vars: { score: 100 },
      };

      getState().loadProject(full);

      const { project } = getState();
      expect(project).toEqual(full);
    });

    it('覆盖之前所有数据', () => {
      getState().setVar('old', 1);
      getState().updateApp({ name: 'old' });

      getState().loadProject({
        id: 'new',
        name: '新项目',
        displayName: '新项目',
        desc: '',
        app: {},
        notify: {},
        vars: {},
      });

      expect(getState().project.vars).toEqual({});
      expect(getState().project.app).toEqual({});
    });
  });
});
