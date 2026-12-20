import { describe, it, expect, beforeEach } from 'vitest';
import { useEditorStore } from '@/stores/editorStore';
import { exportToGameConfig, exportToCanvasData } from '@/utils/dataExporter';
import { importFromGameConfig, importFromCanvasJson } from '@/utils/jsonImporter';
import { NodeType, DetectMethod, ActionType } from '@/constants';
import type { CheckConfig } from '@/types';

// ── Store reset helper ───────────────────────────────────────────────────

function resetStore() {
  useEditorStore.setState({
    nodes: [],
    edges: [],
    selectedNodeId: null,
    selectedEdgeId: null,
    isDirty: false,
  });
}

function getState() {
  return useEditorStore.getState();
}

// ── Tests ────────────────────────────────────────────────────────────────

describe('Store 与导出/导入协同测试', () => {
  beforeEach(() => {
    resetStore();
  });

  // ── T20: Store → export → import → Store roundtrip ──

  it('Store 操作构建的图经导出→导入后数据一致', () => {
    const { addNode, addTransitionNode, onConnect, updateNodeData } = getState();

    // Add IDLE state
    addNode({ x: 0, y: 0 });
    const idleNode = useEditorStore.getState().nodes[0];

    // Update IDLE name
    updateNodeData(idleNode.id, { name: 'IDLE' });

    // Add RUNNING state
    addNode({ x: 400, y: 0 });
    const runningNode = useEditorStore.getState().nodes.find(n => n.id !== idleNode.id)!;
    updateNodeData(runningNode.id, { name: 'RUNNING', entryChecks: [{ method: DetectMethod.Image, region: [0, 0, 200, 100], template: 'templates/run.png' }] });

    // Add transition
    addTransitionNode({ x: 200, y: 0 });
    const transNode = useEditorStore.getState().nodes.find(n => n.type === NodeType.Transition)!;

    // Connect: IDLE → T → RUNNING
    onConnect({ source: idleNode.id, target: transNode.id } as any);
    onConnect({ source: transNode.id, target: runningNode.id } as any);

    // Export
    const project = { id: 'store-test', name: 'Store测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const { nodes, edges } = useEditorStore.getState();
    const gameConfig = exportToGameConfig(project, nodes, edges);
    const json = JSON.stringify(gameConfig);

    // Import
    const result = importFromGameConfig(json);
    expect(result.errors).toHaveLength(0);

    // Verify imported data
    const importedStates = result.nodes.filter(n => n.type === NodeType.State);
    expect(importedStates).toHaveLength(2);
    const importedNames = importedStates.map(n => n.data.name);
    expect(importedNames).toContain('IDLE');
    expect(importedNames).toContain('RUNNING');

    const importedTrans = result.nodes.filter(n => n.type === NodeType.Transition);
    expect(importedTrans).toHaveLength(1);

    expect(result.edges).toHaveLength(2);

    // Write back to store
    const { setNodes, setEdges } = useEditorStore.getState();
    setNodes(result.nodes);
    setEdges(result.edges);

    // Verify store now has the imported data
    const finalState = useEditorStore.getState();
    const finalStateNodes = finalState.nodes.filter(n => n.type === NodeType.State);
    expect(finalStateNodes).toHaveLength(2);
  });

  // ── T21: Store CRUD → export integrity ──

  it('Store 增删改操作后导出 GameConfig 数据正确', () => {
    const { addNode, addTransitionNode, onConnect, updateNodeData, updateTransitionNodeData } = getState();

    // Build: IDLE → T → RUNNING
    addNode({ x: 0, y: 0 });
    addNode({ x: 400, y: 0 });
    addTransitionNode({ x: 200, y: 0 });

    const nodes = useEditorStore.getState().nodes;
    const stateNodes = nodes.filter(n => n.type === NodeType.State);
    const transNode = nodes.find(n => n.type === NodeType.Transition)!;

    // Update names
    updateNodeData(stateNodes[0].id, { name: 'IDLE' });
    updateNodeData(stateNodes[1].id, { name: 'RUNNING' });
    updateTransitionNodeData(transNode.id, { name: '开始运行', priority: 5 });

    // Connect
    onConnect({ source: stateNodes[0].id, target: transNode.id } as any);
    onConnect({ source: transNode.id, target: stateNodes[1].id } as any);

    // Export
    const project = { id: 'p1', name: 'CRUD测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const { nodes: currentNodes, edges: currentEdges } = useEditorStore.getState();
    const config = exportToGameConfig(project, currentNodes, currentEdges);

    // Verify
    expect(config.states).toHaveLength(2);
    const idleState = config.states.find(s => s.name === 'IDLE')!;
    expect(idleState).toBeTruthy();
    expect(idleState.transitions).toHaveLength(1);
    expect(idleState.transitions[0].name).toBe('开始运行');
    expect(idleState.transitions[0].nextState).toBe('RUNNING');
  });

  // ── T22: Store group → CanvasJson roundtrip ──

  it('Store 分组后导出 CanvasJson 再导入，分组关系恢复', () => {
    const { addNode, groupNodes } = getState();

    // Add 2 state nodes
    addNode({ x: 100, y: 100 });
    addNode({ x: 200, y: 200 });

    const nodes = useEditorStore.getState().nodes;
    const stateIds = nodes.map(n => n.id);

    // Set measured to allow grouping to calculate bounds
    useEditorStore.setState({
      nodes: nodes.map((n) => ({
        ...n,
        measured: { width: 200, height: 120 },
      })),
    });

    // Group them
    groupNodes(stateIds);

    const groupedNodes = useEditorStore.getState().nodes;
    const groupNode = groupedNodes.find(n => n.type === NodeType.Group);
    expect(groupNode).toBeTruthy();

    // Verify children have parentId
    const children = groupedNodes.filter(n => n.parentId === groupNode!.id);
    expect(children).toHaveLength(2);

    // Export CanvasJson
    const project = { id: 'group-test', name: '分组测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const { nodes: exportNodes, edges: exportEdges } = useEditorStore.getState();
    const canvasData = exportToCanvasData(project, exportNodes, exportEdges);
    const json = JSON.stringify(canvasData);

    // Import
    const result = importFromCanvasJson(json);
    expect(result.errors).toHaveLength(0);

    // Verify group node exists in imported data
    const importedGroup = result.nodes.find(n => n.type === NodeType.Group);
    expect(importedGroup).toBeTruthy();

    // Verify children have parentId pointing to group
    const importedChildren = result.nodes.filter(n => n.parentId === importedGroup!.id);
    expect(importedChildren).toHaveLength(2);
  });

  // ── T23: Store lock → export filtering ──

  it('锁定节点后导出 GameConfig 不含 locked，CanvasJson 保留 locked', () => {
    const { addNode, lockNodes } = getState();

    addNode({ x: 0, y: 0 });
    const nodeId = useEditorStore.getState().nodes[0].id;

    // Lock the node
    lockNodes([nodeId]);

    const lockedNode = useEditorStore.getState().nodes[0];
    expect(lockedNode.data.locked).toBe(true);

    const project = { id: 'lock-test', name: '锁定测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const { nodes, edges } = useEditorStore.getState();

    // GameConfig: no locked field
    const gameConfig = exportToGameConfig(project, nodes, edges);
    const gcJson = JSON.stringify(gameConfig);
    expect(gcJson).not.toContain('locked');

    // CanvasJson: locked preserved
    const canvasData = exportToCanvasData(project, nodes, edges);
    const cjJson = JSON.stringify(canvasData);
    expect(cjJson).toContain('locked');
  });

  // ── T24: Store entryChecks CRUD → export ──

  it('Store entryChecks 增删改后导出 checks 正确', () => {
    const { addNode, addEntryCheck, updateEntryCheck } = getState();

    addNode({ x: 0, y: 0 });
    const nodeId = useEditorStore.getState().nodes[0].id;

    // Add OCR entry check
    addEntryCheck(nodeId, { method: DetectMethod.Ocr, region: [10, 20, 100, 30], expects: ['START'] });

    // Update first check to Image
    updateEntryCheck(nodeId, 0, { method: DetectMethod.Image, region: [0, 0, 200, 100], template: 'templates/test.png' });

    // Export
    const project = { id: 'check-test', name: '检查测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const { nodes, edges } = useEditorStore.getState();
    const config = exportToGameConfig(project, nodes, edges);

    // Verify
    expect(config.states).toHaveLength(1);
    const state = config.states[0];
    expect(state.checks).toHaveLength(2); // original Nothing + added one (but we updated index 0)
    // After update, first check should be Image
    expect(state.checks[0].method).toBe('image');
  });

  // ── T25: Store transition checks/actions CRUD → export ──

  it('Store transition checks/actions 增删改后导出数据正确', () => {
    const { addNode, addTransitionNode, onConnect, addTransitionCheck, addAction, removeAction } = getState();

    // Build graph
    addNode({ x: 0, y: 0 });
    addNode({ x: 400, y: 0 });
    addTransitionNode({ x: 200, y: 0 });

    const nodes = useEditorStore.getState().nodes;
    const stateNodes = nodes.filter(n => n.type === NodeType.State);
    const transNode = nodes.find(n => n.type === NodeType.Transition)!;

    // Connect
    onConnect({ source: stateNodes[0].id, target: transNode.id } as any);
    onConnect({ source: transNode.id, target: stateNodes[1].id } as any);

    // Add transition check
    addTransitionCheck(transNode.id, { method: DetectMethod.Ocr, region: [0, 0, 100, 50], expects: ['GO'] });

    // Add actions
    addAction(transNode.id, { type: ActionType.Click, x: 50, y: 25 });
    addAction(transNode.id, { type: ActionType.Wait, ms: 1000 });

    // Remove one action
    removeAction(transNode.id, 1); // remove Wait

    // Export
    const project = { id: 'trans-test', name: '过渡测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const { nodes: currentNodes, edges: currentEdges } = useEditorStore.getState();
    const config = exportToGameConfig(project, currentNodes, currentEdges);

    // Find the state that has the transition
    const stateWithTrans = config.states.find(s => s.transitions.length > 0);
    expect(stateWithTrans).toBeTruthy();

    const trans = stateWithTrans!.transitions[0];
    // checks: original Nothing + added Ocr
    expect(trans.checks.length).toBeGreaterThanOrEqual(1);
    const hasOcr = trans.checks.some((c: CheckConfig) => c.method === 'ocr');
    expect(hasOcr).toBe(true);

    // actions: only Click remains (Wait was removed)
    expect(trans.actions ?? []).toHaveLength(1);
    expect((trans.actions ?? [])[0].type).toBe('click');
  });

  // ── T26: Store delete node → orphan cleanup ──

  it('删除 State 节点后孤立 Transition 和 Edge 被清理，导出无残留', () => {
    const { addNode, addTransitionNode, onConnect, deleteNode } = getState();

    // Build: IDLE → T1 → RUNNING
    addNode({ x: 0, y: 0 });
    addNode({ x: 400, y: 0 });
    addTransitionNode({ x: 200, y: 0 });

    const nodes = useEditorStore.getState().nodes;
    const stateNodes = nodes.filter(n => n.type === NodeType.State);
    const transNode = nodes.find(n => n.type === NodeType.Transition)!;

    onConnect({ source: stateNodes[0].id, target: transNode.id } as any);
    onConnect({ source: transNode.id, target: stateNodes[1].id } as any);

    // Verify setup
    expect(useEditorStore.getState().nodes).toHaveLength(3);
    expect(useEditorStore.getState().edges).toHaveLength(2);

    // Delete first state (source of the chain)
    deleteNode(stateNodes[0].id);

    // Verify: transition orphan should be cleaned up
    const afterDelete = useEditorStore.getState();
    // State deleted, its outgoing transition becomes orphan and should be removed
    const remainingStates = afterDelete.nodes.filter(n => n.type === NodeType.State);
    expect(remainingStates).toHaveLength(1);

    // No orphan transitions without incoming edge
    const remainingTrans = afterDelete.nodes.filter(n => n.type === NodeType.Transition);
    for (const t of remainingTrans) {
      const hasIncoming = afterDelete.edges.some(e => e.target === t.id);
      expect(hasIncoming).toBe(true);
    }

    // Export should be clean
    const project = { id: 'del-test', name: '删除测试', desc: '', app: {}, notify: {}, vars: {} } as any;
    const config = exportToGameConfig(project, afterDelete.nodes, afterDelete.edges);
    expect(config.states).toHaveLength(1);
  });
});
