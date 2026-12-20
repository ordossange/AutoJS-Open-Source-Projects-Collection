import { describe, it, expect } from 'vitest';
import { importFromGameConfig, importFromCanvasJson } from '@/utils/jsonImporter';
import { NodeType, DetectMethod, ActionType } from '@/constants';
import gameConfigFixture from '../../fixtures/gameConfig.sample.json';

describe('importFromGameConfig', () => {
  it('用例1: GameConfig 导入 — 正确创建节点和边', () => {
    const json = JSON.stringify(gameConfigFixture);
    const result = importFromGameConfig(json);

    expect(result.errors).toHaveLength(0);
    // 3 state nodes + 2 transition nodes = 5
    expect(result.nodes).toHaveLength(5);

    const stateNodes = result.nodes.filter(n => n.type === NodeType.State);
    const transNodes = result.nodes.filter(n => n.type === NodeType.Transition);

    expect(stateNodes).toHaveLength(3);
    expect(transNodes).toHaveLength(2);

    const stateNames = stateNodes.map(n => n.data.name);
    expect(stateNames).toContain('IDLE');
    expect(stateNames).toContain('RUNNING');
    expect(stateNames).toContain('ERROR');

    // Each transition produces 2 edges, 2 transitions = 4 edges
    expect(result.edges).toHaveLength(4);

    expect(result.project.name).toBe('测试自动化脚本');
    expect(result.project.vars).toEqual({ count: 0, level: 1 });
  });

  it('GameConfig 导入 — transition 内容正确', () => {
    const json = JSON.stringify(gameConfigFixture);
    const result = importFromGameConfig(json);

    const transNodes = result.nodes.filter(n => n.type === NodeType.Transition);

    const idleTrans = transNodes.find(n => n.data.name === '检测开始按钮');
    expect(idleTrans).toBeDefined();
    expect(idleTrans!.data.checks).toHaveLength(1);
    expect(idleTrans!.data.checks[0].method).toBe(DetectMethod.Ocr);
    expect(idleTrans!.data.actions).toHaveLength(1);
    expect(idleTrans!.data.actions[0].type).toBe(ActionType.Click);

    const errorTrans = transNodes.find(n => n.data.name === '超时结束');
    expect(errorTrans).toBeDefined();
    expect(errorTrans!.data.checks[0].method).toBe(DetectMethod.CheckPackage);
    expect(errorTrans!.data.actions[0].type).toBe(ActionType.Notify);
  });

  it('用例3: 无效 JSON 处理', () => {
    const result = importFromGameConfig('{invalid json}');
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('JSON 解析错误');
    expect(result.nodes).toHaveLength(0);
    expect(result.edges).toHaveLength(0);
  });

  it('用例4: 缺失 states 字段', () => {
    const json = JSON.stringify({ app: {}, notify: {}, vars: {} });
    const result = importFromGameConfig(json);
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少 states');
    expect(result.nodes).toHaveLength(0);
  });

  it('用例5: dead-reference — nextState 指向不存在的 state', () => {
    const config = {
      app: {}, notify: {}, vars: {},
      states: [{
        name: 'A', desc: '', checks: [],
        transitions: [{ name: '跳转', checks: [], actions: [], nextState: '不存在的状态' }],
      }],
    };
    const result = importFromGameConfig(JSON.stringify(config));
    expect(result.errors.length).toBeGreaterThan(0);
    expect(result.errors[0]).toContain('不存在的状态');
    const transNodes = result.nodes.filter(n => n.type === NodeType.Transition);
    expect(transNodes).toHaveLength(0);
  });

  it('transitionNodeId 每次调用重置', () => {
    const config = {
      app: {}, notify: {}, vars: {},
      states: [
        { name: 'S1', desc: '', checks: [], transitions: [{ name: 'T1', checks: [], actions: [], nextState: 'S2' }] },
        { name: 'S2', desc: '', checks: [], transitions: [] },
      ],
    };
    const json = JSON.stringify(config);
    const result1 = importFromGameConfig(json);
    const result2 = importFromGameConfig(json);
    const trans1 = result1.nodes.find(n => n.type === NodeType.Transition)!;
    const trans2 = result2.nodes.find(n => n.type === NodeType.Transition)!;
    expect(trans1.id).toBe(trans2.id);
  });

  it('entryChecks 包含无效配置时生成错误但继续处理', () => {
    const config = {
      app: {}, notify: {}, vars: {},
      states: [{
        name: 'S1', desc: '',
        checks: [{ invalid: true }],
        transitions: [],
      }],
    };
    const result = importFromGameConfig(JSON.stringify(config));
    expect(result.errors.length).toBeGreaterThan(0);
    expect(result.errors[0]).toContain('检查配置格式错误');
    // 节点仍然创建，只是 entryChecks 为空
    const stateNode = result.nodes.find(n => n.type === NodeType.State);
    expect(stateNode).toBeDefined();
  });

  it('transition checks 包含无效配置时生成错误', () => {
    const config = {
      app: {}, notify: {}, vars: {},
      states: [
        { name: 'A', desc: '', checks: [], transitions: [{
          name: 'T1',
          checks: [{ method: 'invalid_method' }],
          actions: [],
          nextState: 'B',
        }] },
        { name: 'B', desc: '', checks: [], transitions: [] },
      ],
    };
    const result = importFromGameConfig(JSON.stringify(config));
    expect(result.errors.length).toBeGreaterThan(0);
    expect(result.errors[0]).toContain('检测配置格式错误');
  });

  it('transition actions 包含无效配置时生成错误', () => {
    const config = {
      app: {}, notify: {}, vars: {},
      states: [
        { name: 'A', desc: '', checks: [], transitions: [{
          name: 'T1',
          checks: [],
          actions: [{ type: 'nonexistent_action' }],
          nextState: 'B',
        }] },
        { name: 'B', desc: '', checks: [], transitions: [] },
      ],
    };
    const result = importFromGameConfig(JSON.stringify(config));
    expect(result.errors.length).toBeGreaterThan(0);
    expect(result.errors[0]).toContain('操作配置格式错误');
  });
});

describe('importFromCanvasJson', () => {
  it('用例2: CanvasJson 导入 — 直接映射', () => {
    const canvasData = {
      version: 1,
      project: { id: 'p1', name: '测试', desc: '', app: {}, notify: {}, vars: {} },
      nodes: [{
        id: 's1', type: NodeType.State, position: { x: 100, y: 200 },
        data: { name: 'IDLE', desc: '', isTerminal: false, entryChecks: [], refImages: [] },
      }],
      edges: [{ id: 'e1', source: 's1', target: 's2' }],
    };
    const result = importFromCanvasJson(JSON.stringify(canvasData));
    expect(result.errors).toHaveLength(0);
    expect(result.nodes).toHaveLength(1);
    expect(result.nodes[0].id).toBe('s1');
    expect(result.nodes[0].position).toEqual({ x: 100, y: 200 });
    expect(result.edges).toHaveLength(1);
    expect(result.project.name).toBe('测试');
  });

  it('无效 JSON 处理', () => {
    const result = importFromCanvasJson('not json');
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('JSON 解析错误');
  });

  it('不支持的版本号', () => {
    const data = { version: 2, nodes: [], edges: [] };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('不支持的 canvas 版本');
  });

  it('缺失 nodes 数组', () => {
    const data = { version: 1, edges: [] };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少 nodes');
  });

  it('缺失 edges 数组', () => {
    const data = { version: 1, nodes: [] };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少 edges');
  });

  it('节点缺少 id 字段', () => {
    const data = {
      version: 1,
      nodes: [{ type: 'state', position: { x: 0, y: 0 }, data: { name: 'A' } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少有效的 id');
  });

  it('节点类型无效', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'unknown', position: { x: 0, y: 0 }, data: { name: 'A' } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('类型无效');
  });

  it('节点缺少有效的 position', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'state', position: null, data: { name: 'A' } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少有效的 position');
  });

  it('节点缺少 data 字段', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'state', position: { x: 0, y: 0 } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少 data 字段');
  });

  it('状态节点缺少 name 字段', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'state', position: { x: 0, y: 0 }, data: { desc: '', isTerminal: false, entryChecks: [] } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少 name 字段');
  });

  it('状态节点 entryChecks 不是数组', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'state', position: { x: 0, y: 0 }, data: { name: 'A', desc: '', isTerminal: false, entryChecks: 'not_array' } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('entryChecks 不是数组');
  });

  it('转换节点缺少 name 字段', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'transition', position: { x: 0, y: 0 }, data: { checks: [], actions: [] } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('缺少 name 字段');
  });

  it('转换节点 checks 不是数组', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'transition', position: { x: 0, y: 0 }, data: { name: 'T1', checks: 'not_array' } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('checks 不是数组');
  });

  it('转换节点 actions 不是数组', () => {
    const data = {
      version: 1,
      nodes: [{ id: 'n1', type: 'transition', position: { x: 0, y: 0 }, data: { name: 'T1', checks: [], actions: 'not_array' } }],
      edges: [],
    };
    const result = importFromCanvasJson(JSON.stringify(data));
    expect(result.errors).toHaveLength(1);
    expect(result.errors[0]).toContain('actions 不是数组');
  });
});
