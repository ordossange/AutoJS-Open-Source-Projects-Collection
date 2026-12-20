import { describe, it, expect } from 'vitest';
import { exportToGameConfig, exportToCanvasData, collectImageFiles } from '@/utils/dataExporter';
import { NodeType, DetectMethod, ActionType } from '@/constants';
import type { FlowNode, FlowEdge, EditorProject } from '@/types/editor';
import type { RetryCheckConfig, CheckConfig, GameAction } from '@/types';

function makeProject(overrides: Partial<EditorProject> = {}): EditorProject {
  return {
    id: 'test', name: '测试项目', displayName: '测试项目', desc: '',
    app: {}, notify: {}, vars: {},
    ...overrides,
  };
}

function makeStateNode(
  id: string,
  data: { name: string; desc?: string; isTerminal?: boolean; entryChecks?: RetryCheckConfig[]; refImages?: string[]; locked?: boolean },
): FlowNode {
  return {
    id, type: NodeType.State, position: { x: 0, y: 0 },
    data: {
      name: data.name, desc: data.desc ?? '', isTerminal: data.isTerminal ?? false,
      entryChecks: data.entryChecks ?? [{ method: DetectMethod.Nothing }],
      refImages: data.refImages ?? [], locked: data.locked,
    },
  } as FlowNode;
}

function makeTransitionNode(
  id: string,
  data: { name: string; checks?: CheckConfig[]; actions?: GameAction[]; priority?: number },
): FlowNode {
  return {
    id, type: NodeType.Transition, position: { x: 0, y: 0 },
    data: {
      name: data.name, checks: data.checks ?? [], actions: data.actions ?? [],
      priority: data.priority ?? 0,
    },
  } as FlowNode;
}

function makeEdge(id: string, source: string, target: string): FlowEdge {
  return { id, source, target } as FlowEdge;
}

describe('exportToGameConfig', () => {
  it('用例1: 空节点导出 — states 为空', () => {
    const project = makeProject({ name: 'empty_project', displayName: '空项目' });
    const result = exportToGameConfig(project, [], []);
    expect(result.states).toEqual([]);
    expect(result.refImages).toEqual([]);
    expect(result.name).toBe('empty_project');
    expect(result.displayName).toBe('空项目');
    expect(result.app).toEqual({});
    expect(result.notify).toEqual({});
    expect(result.vars).toEqual({});
  });

  it('用例2: 单状态导出 — entryChecks 映射为 checks', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE', desc: '初始', entryChecks: [{ method: DetectMethod.Nothing }] }),
    ];
    const result = exportToGameConfig(project, nodes, []);
    expect(result.states).toHaveLength(1);
    expect(result.states[0].name).toBe('IDLE');
    expect(result.states[0].desc).toBe('初始');
    expect(result.states[0].checks).toEqual([{ method: DetectMethod.Nothing }]);
    expect(result.states[0].transitions).toEqual([]);
    expect(result.states[0].isTerminal).toBeUndefined();
  });

  it('用例2b: ocrConsistent entryCheck 导出 — 保留 consistentInterval/consistentCount', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', {
        name: 'STABLE',
        desc: '稳定性校验',
        entryChecks: [{
          method: DetectMethod.OcrConsistent,
          region: [0, 0, 200, 100],
          expects: ['OK'],
          consistentInterval: 1000,
          consistentCount: 4,
        }],
      }),
    ];
    const result = exportToGameConfig(project, nodes, []);
    expect(result.states[0].checks).toEqual([{
      method: DetectMethod.OcrConsistent,
      region: [0, 0, 200, 100],
      expects: ['OK'],
      consistentInterval: 1000,
      consistentCount: 4,
    }]);
  });

  it('用例3: 状态+转换导出 — transition 归入源 state', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE' }),
      makeStateNode('s2', { name: 'RUNNING' }),
      makeTransitionNode('t1', {
        name: '开始',
        checks: [{ method: DetectMethod.Ocr, region: [0, 0, 100, 50], expects: ['GO'] }],
        actions: [{ type: ActionType.Click, x: 50, y: 25 }],
        priority: 1,
      }),
    ];
    const edges: FlowEdge[] = [makeEdge('e1', 's1', 't1'), makeEdge('e2', 't1', 's2')];
    const result = exportToGameConfig(project, nodes, edges);
    expect(result.states).toHaveLength(2);
    const idleState = result.states.find(s => s.name === 'IDLE')!;
    expect(idleState.transitions).toHaveLength(1);
    expect(idleState.transitions[0].name).toBe('开始');
    expect(idleState.transitions[0].nextState).toBe('RUNNING');
    expect(idleState.transitions[0].checks).toEqual([{ method: DetectMethod.Ocr, region: [0, 0, 100, 50], expects: ['GO'] }]);
    expect(idleState.transitions[0].actions).toEqual([{ type: ActionType.Click, x: 50, y: 25 }]);
  });

  it('用例3b: ocrConsistent 检测导出 — consistentInterval/consistentCount 保留', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE' }),
      makeStateNode('s2', { name: 'STABLE' }),
      makeTransitionNode('t1', {
        name: '稳定性检测',
        checks: [{
          method: DetectMethod.OcrConsistent,
          region: [10, 20, 100, 50],
          expects: ['稳定'],
          consistentInterval: 800,
          consistentCount: 5,
        }],
        actions: [{ type: ActionType.Click, x: 60, y: 35 }],
        priority: 0,
      }),
    ];
    const edges: FlowEdge[] = [makeEdge('e1', 's1', 't1'), makeEdge('e2', 't1', 's2')];
    const result = exportToGameConfig(project, nodes, edges);
    const idleState = result.states.find(s => s.name === 'IDLE')!;
    expect(idleState.transitions[0].checks).toEqual([{
      method: DetectMethod.OcrConsistent,
      region: [10, 20, 100, 50],
      expects: ['稳定'],
      consistentInterval: 800,
      consistentCount: 5,
    }]);
  });

  it('用例4: 多状态链式导出 — IDLE→A→B', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s-idle', { name: 'IDLE' }),
      makeStateNode('s-a', { name: 'A' }),
      makeStateNode('s-b', { name: 'B' }),
      makeTransitionNode('t1', { name: '到A', priority: 0 }),
      makeTransitionNode('t2', { name: '到B', priority: 0 }),
    ];
    const edges: FlowEdge[] = [
      makeEdge('e1', 's-idle', 't1'), makeEdge('e2', 't1', 's-a'),
      makeEdge('e3', 's-a', 't2'), makeEdge('e4', 't2', 's-b'),
    ];
    const result = exportToGameConfig(project, nodes, edges);
    expect(result.states).toHaveLength(3);
    const idleState = result.states.find(s => s.name === 'IDLE')!;
    const aState = result.states.find(s => s.name === 'A')!;
    expect(idleState.transitions).toHaveLength(1);
    expect(idleState.transitions[0].nextState).toBe('A');
    expect(aState.transitions).toHaveLength(1);
    expect(aState.transitions[0].nextState).toBe('B');
  });

  it('用例5: self-loop 处理 — 源和 target 相同时正常导出', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE' }),
      makeTransitionNode('t1', { name: '自循环' }),
    ];
    const edges: FlowEdge[] = [makeEdge('e1', 's1', 't1'), makeEdge('e2', 't1', 's1')];
    const result = exportToGameConfig(project, nodes, edges);
    expect(result.states).toHaveLength(1);
    expect(result.states[0].transitions).toHaveLength(1);
    expect(result.states[0].transitions[0].name).toBe('自循环');
    expect(result.states[0].transitions[0].nextState).toBe('IDLE');
  });

  it('用例6: nextState 映射 — 边 target 映射为 state name', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'STATE_A' }),
      makeStateNode('s2', { name: 'STATE_B' }),
      makeTransitionNode('t1', { name: '跳转' }),
    ];
    const edges: FlowEdge[] = [makeEdge('e1', 's1', 't1'), makeEdge('e2', 't1', 's2')];
    const result = exportToGameConfig(project, nodes, edges);
    const stateA = result.states.find(s => s.name === 'STATE_A')!;
    expect(stateA.transitions[0].nextState).toBe('STATE_B');
  });

  it('用例7: locked 字段不导出', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'LOCKED_STATE', locked: true }),
    ];
    const result = exportToGameConfig(project, nodes, []);
    const stateJson = JSON.stringify(result.states[0]);
    expect(stateJson).not.toContain('locked');
  });

  it('transitions 按 priority 升序排列', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'SOURCE' }),
      makeStateNode('s2', { name: 'TARGET_A' }),
      makeStateNode('s3', { name: 'TARGET_B' }),
      makeTransitionNode('t1', { name: '低优先级', priority: 5 }),
      makeTransitionNode('t2', { name: '高优先级', priority: 1 }),
    ];
    const edges: FlowEdge[] = [
      makeEdge('e1', 's1', 't1'), makeEdge('e2', 't1', 's2'),
      makeEdge('e3', 's1', 't2'), makeEdge('e4', 't2', 's3'),
    ];
    const result = exportToGameConfig(project, nodes, edges);
    const source = result.states.find(s => s.name === 'SOURCE')!;
    expect(source.transitions).toHaveLength(2);
    expect(source.transitions[0].name).toBe('高优先级');
    expect(source.transitions[1].name).toBe('低优先级');
  });

  it('excludeRefImages: true — config.json 不包含 refImages 字段', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE', refImages: ['refImages/state_ref.png'] }),
      makeTransitionNode('t1', {
        name: '检测',
        checks: [{ method: DetectMethod.Image, region: [0, 0, 100, 50], template: 'templates/check.png', threshold: 0.9 }],
      }),
    ];
    const edges: FlowEdge[] = [makeEdge('e1', 's1', 't1')];
    const result = exportToGameConfig(project, nodes, edges, { excludeRefImages: true });
    // refImages should not be present or be empty
    expect(result.refImages).toBeUndefined();
  });

  it('excludeRefImages: false（默认）— config.json 包含 refImages', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE', refImages: ['refImages/state_ref.png'] }),
    ];
    const result = exportToGameConfig(project, nodes, []);
    expect(result.refImages).toEqual(['refImages/state_ref.png']);
  });
});

describe('exportToCanvasData', () => {
  it('用例8: CanvasData 导出 — 保留 position，过滤 measured/selected/dragging', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      {
        id: 's1', type: NodeType.State, position: { x: 100, y: 200 },
        measured: { width: 200, height: 120 }, selected: true, dragging: false,
        data: { name: 'IDLE', desc: '', isTerminal: false, entryChecks: [], refImages: [] },
      } as FlowNode,
    ];
    const result = exportToCanvasData(project, nodes, []);
    expect(result.version).toBe(1);
    expect(result.project).toEqual(project);
    expect(result.nodes).toHaveLength(1);
    expect(result.nodes[0].position).toEqual({ x: 100, y: 200 });
    const nodeJson = JSON.stringify(result.nodes[0]);
    expect(nodeJson).not.toContain('measured');
    expect(nodeJson).not.toContain('selected');
    expect(nodeJson).not.toContain('dragging');
  });

  it('CanvasData 保留 locked 字段', () => {
    const project = makeProject();
    const nodes: FlowNode[] = [
      {
        id: 's1', type: NodeType.State, position: { x: 0, y: 0 },
        data: { name: 'LOCKED', desc: '', isTerminal: false, entryChecks: [], refImages: [], locked: true },
      } as FlowNode,
    ];
    const result = exportToCanvasData(project, nodes, []);
    const nodeJson = JSON.stringify(result.nodes[0]);
    expect(nodeJson).toContain('locked');
  });
});

describe('collectImageFiles', () => {
  it('收集 state refImages 和 transition image check 的 template', () => {
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE', refImages: ['refImages/state_ref.png'] }),
      makeTransitionNode('t1', {
        name: '检测',
        checks: [{ method: DetectMethod.Image, region: [0, 0, 100, 50], template: 'templates/check_template.png', threshold: 0.9 }],
      }),
    ];
    const edges: FlowEdge[] = [makeEdge('e1', 's1', 't1')];
    const result = exportToGameConfig(makeProject(), nodes, edges);
    expect(result.refImages).toContain('refImages/state_ref.png');
    expect(result.refImages).toContain('templates/check_template.png');
  });

  it('excludeRefImages: true — 不收集 refImages 但保留 templates', () => {
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE', refImages: ['refImages/state_ref.png'] }),
      makeStateNode('s2', { name: 'RUNNING', refImages: ['refImages/running.png'] }),
      makeTransitionNode('t1', {
        name: '检测',
        checks: [{ method: DetectMethod.Image, region: [0, 0, 100, 50], template: 'templates/check.png', threshold: 0.9 }],
      }),
    ];
    const result = collectImageFiles(nodes, { excludeRefImages: true });
    expect(result.has('refImages/state_ref.png')).toBe(false);
    expect(result.has('refImages/running.png')).toBe(false);
    expect(result.has('templates/check.png')).toBe(true);
  });

  it('excludeRefImages: false（默认）— 同时收集 refImages 和 templates', () => {
    const nodes: FlowNode[] = [
      makeStateNode('s1', { name: 'IDLE', refImages: ['refImages/state_ref.png'] }),
      makeTransitionNode('t1', {
        name: '检测',
        checks: [{ method: DetectMethod.Image, region: [0, 0, 100, 50], template: 'templates/check.png', threshold: 0.9 }],
      }),
    ];
    const result = collectImageFiles(nodes);
    expect(result.has('refImages/state_ref.png')).toBe(true);
    expect(result.has('templates/check.png')).toBe(true);
  });
});
