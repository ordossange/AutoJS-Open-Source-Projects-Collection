import { describe, it, expect } from 'vitest';
import { exportToGameConfig, exportToCanvasData } from '@/utils/dataExporter';
import { importFromGameConfig, importFromCanvasJson } from '@/utils/jsonImporter';
import { NodeType, DetectMethod, ActionType } from '@/constants';
import type { FlowNode, FlowEdge, EditorProject } from '@/types/editor';
import type { RetryCheckConfig, CheckConfig, GameAction } from '@/types';

function makeProject(overrides: Partial<EditorProject> = {}): EditorProject {
  return {
    id: 'roundtrip-test', name: 'wangfu_test', displayName: '往返测试', desc: '往返测试描述',
    app: { name: 'TestApp', packageName: 'com.test' },
    notify: { local: { enabled: true, sound: false } },
    vars: { count: 0, max: 10 },
    ...overrides,
  };
}

function makeStateNode(
  id: string,
  data: { name: string; desc?: string; isTerminal?: boolean; entryChecks?: RetryCheckConfig[]; refImages?: string[] },
): FlowNode {
  return {
    id, type: NodeType.State, position: { x: 0, y: 0 },
    data: {
      name: data.name, desc: data.desc ?? '', isTerminal: data.isTerminal ?? false,
      entryChecks: data.entryChecks ?? [{ method: DetectMethod.Nothing }],
      refImages: data.refImages ?? [],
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

describe('GameConfig 往返测试', () => {
  it('导出 → 导入，数据完整还原', () => {
    const project = makeProject();
    const originalNodes: FlowNode[] = [
      makeStateNode('s-idle', { name: 'IDLE', desc: '初始', entryChecks: [{ method: DetectMethod.Nothing }] }),
      makeStateNode('s-running', {
        name: 'RUNNING', desc: '运行中',
        entryChecks: [{ method: DetectMethod.Image, region: [0, 0, 200, 100], template: 'templates/running.png', delay: 500, retryInterval: 1000, maxRetry: 3 }],
        refImages: ['refImages/running.png'],
      }),
      makeStateNode('s-error', { name: 'ERROR', desc: '错误', isTerminal: true, entryChecks: [] }),
      makeTransitionNode('t1', {
        name: '开始',
        checks: [{ method: DetectMethod.Ocr, region: [10, 20, 100, 30], expects: ['GO'] }],
        actions: [{ type: ActionType.Click, x: 60, y: 35 }],
        priority: 0,
      }),
      makeTransitionNode('t2', {
        name: '超时',
        checks: [{ method: DetectMethod.CheckPackage, packageName: 'com.test.app' }],
        actions: [{ type: ActionType.Notify, message: '超时了', remote: true }],
        priority: 1,
      }),
      makeTransitionNode('t3', {
        name: '稳定性',
        checks: [{
          method: DetectMethod.OcrConsistent,
          region: [5, 10, 80, 40],
          expects: ['稳定'],
          consistentInterval: 600,
          consistentCount: 3,
        }],
        actions: [{ type: ActionType.Wait, ms: 200 }],
        priority: 2,
      }),
    ];
    const originalEdges: FlowEdge[] = [
      makeEdge('e1', 's-idle', 't1'), makeEdge('e2', 't1', 's-running'),
      makeEdge('e3', 's-running', 't2'), makeEdge('e4', 't2', 's-error'),
      makeEdge('e5', 's-running', 't3'), makeEdge('e6', 't3', 's-idle'),
    ];

    // Export
    const gameConfig = exportToGameConfig(project, originalNodes, originalEdges);
    const json = JSON.stringify(gameConfig);

    // Import
    const result = importFromGameConfig(json);

    // No errors
    expect(result.errors).toHaveLength(0);

    // State count
    const stateNodes = result.nodes.filter(n => n.type === NodeType.State);
    expect(stateNodes).toHaveLength(3);

    // State names
    const names = stateNodes.map(n => n.data.name);
    expect(names).toContain('IDLE');
    expect(names).toContain('RUNNING');
    expect(names).toContain('ERROR');

    // ERROR is terminal
    const errorState = stateNodes.find(n => n.data.name === 'ERROR')!;
    expect(errorState.data.isTerminal).toBe(true);

    // IDLE entryChecks
    const idleState = stateNodes.find(n => n.data.name === 'IDLE')!;
    expect(idleState.data.entryChecks).toHaveLength(1);
    expect(idleState.data.entryChecks[0].method).toBe(DetectMethod.Nothing);

    // RUNNING entryChecks
    const runningState = stateNodes.find(n => n.data.name === 'RUNNING')!;
    expect(runningState.data.entryChecks).toHaveLength(1);
    expect(runningState.data.entryChecks[0].method).toBe(DetectMethod.Image);

    // Transition count
    const transNodes = result.nodes.filter(n => n.type === NodeType.Transition);
    expect(transNodes).toHaveLength(3);

    // ocrConsistent check roundtrip — consistentInterval/consistentCount preserved
    const stabilityTrans = transNodes.find(n => n.data.name === '稳定性')!;
    expect(stabilityTrans.data.checks).toHaveLength(1);
    expect(stabilityTrans.data.checks[0]).toEqual({
      method: DetectMethod.OcrConsistent,
      region: [5, 10, 80, 40],
      expects: ['稳定'],
      consistentInterval: 600,
      consistentCount: 3,
    });

    // Edge count
    expect(result.edges).toHaveLength(6);

    // Metadata
    expect(result.project.name).toBe('wangfu_test');
    expect(result.project.displayName).toBe('往返测试');
    expect(result.project.app).toEqual({ name: 'TestApp', packageName: 'com.test' });
    expect(result.project.vars).toEqual({ count: 0, max: 10 });

    // Edge connectivity: IDLE → transition → RUNNING
    const idleOutEdges = result.edges.filter(e => e.source === idleState.id);
    expect(idleOutEdges).toHaveLength(1);
    const transAfterIdle = result.nodes.find(n => n.id === idleOutEdges[0].target)!;
    expect(transAfterIdle.type).toBe(NodeType.Transition);
    const transToRunning = result.edges.find(e => e.source === transAfterIdle.id)!;
    expect(result.nodes.find(n => n.id === transToRunning.target)!.data.name).toBe('RUNNING');
  });

  it('excludeRefImages 导出 → 导入，refImages 被正确排除', () => {
    const project = makeProject();
    const originalNodes: FlowNode[] = [
      makeStateNode('s-idle', { name: 'IDLE', desc: '初始', entryChecks: [{ method: DetectMethod.Nothing }] }),
      makeStateNode('s-running', {
        name: 'RUNNING', desc: '运行中',
        entryChecks: [{ method: DetectMethod.Image, region: [0, 0, 200, 100], template: 'templates/running.png', delay: 500, retryInterval: 1000, maxRetry: 3 }],
        refImages: ['refImages/running.png'],
      }),
      makeStateNode('s-error', { name: 'ERROR', desc: '错误', isTerminal: true, entryChecks: [] }),
      makeTransitionNode('t1', {
        name: '开始',
        checks: [{ method: DetectMethod.Image, region: [0, 0, 100, 50], template: 'templates/start.png', threshold: 0.9 }],
        actions: [{ type: ActionType.Click, x: 60, y: 35 }],
        priority: 0,
      }),
    ];
    const originalEdges: FlowEdge[] = [
      makeEdge('e1', 's-idle', 't1'), makeEdge('e2', 't1', 's-running'),
      makeEdge('e3', 's-running', 's-error'),
    ];

    // Export with excludeRefImages
    const gameConfig = exportToGameConfig(project, originalNodes, originalEdges, { excludeRefImages: true });

    // refImages should not be present
    expect(gameConfig.refImages).toBeUndefined();

    // templates should still be in the config (they're part of checks, not refImages)
    const runningState = gameConfig.states.find(s => s.name === 'RUNNING')!;
    expect(runningState.checks[0]).toHaveProperty('template', 'templates/running.png');

    // Import should still work
    const json = JSON.stringify(gameConfig);
    const result = importFromGameConfig(json);
    expect(result.errors).toHaveLength(0);

    const stateNodes = result.nodes.filter(n => n.type === NodeType.State);
    expect(stateNodes).toHaveLength(3);
  });
});

describe('CanvasJson 往返测试', () => {
  it('导出 → 导入，布局和元数据完整还原', () => {
    const project = makeProject();
    const originalNodes: FlowNode[] = [
      {
        id: 's1', type: NodeType.State, position: { x: 100, y: 200 },
        measured: { width: 200, height: 120 }, selected: true, dragging: false,
        data: { name: 'IDLE', desc: '初始状态', isTerminal: false, entryChecks: [{ method: DetectMethod.Nothing }], refImages: [] },
      } as FlowNode,
      {
        id: 's2', type: NodeType.State, position: { x: 500, y: 200 },
        data: { name: 'ERROR', desc: '错误', isTerminal: true, entryChecks: [], refImages: [], locked: true },
      } as FlowNode,
    ];
    const originalEdges: FlowEdge[] = [makeEdge('e1', 's1', 's2')];

    // Export
    const canvasData = exportToCanvasData(project, originalNodes, originalEdges);
    const json = JSON.stringify(canvasData);

    // Import
    const result = importFromCanvasJson(json);

    // No errors
    expect(result.errors).toHaveLength(0);

    // Node count
    expect(result.nodes).toHaveLength(2);

    // Positions preserved
    const idleNode = result.nodes.find(n => n.data.name === 'IDLE')!;
    expect(idleNode.position).toEqual({ x: 100, y: 200 });
    const errorNode = result.nodes.find(n => n.data.name === 'ERROR')!;
    expect(errorNode.position).toEqual({ x: 500, y: 200 });

    // Runtime fields stripped
    const idleJson = JSON.stringify(idleNode);
    expect(idleJson).not.toContain('measured');
    expect(idleJson).not.toContain('selected');
    expect(idleJson).not.toContain('dragging');

    // locked preserved (Canvas format keeps all data)
    const errorJson = JSON.stringify(errorNode);
    expect(errorJson).toContain('locked');

    // Project metadata
    expect(result.project.id).toBe('roundtrip-test');
    expect(result.project.name).toBe('wangfu_test');
    expect(result.project.displayName).toBe('往返测试');

    // Edges preserved
    expect(result.edges).toHaveLength(1);
    expect(result.edges[0].source).toBe('s1');
    expect(result.edges[0].target).toBe('s2');
  });
});
