import { describe, it, expect, beforeEach } from 'vitest';
import { useEditorStore } from '@/stores/editorStore';
import { NodeType, DetectMethod, ActionType } from '@/constants';
import type { StateNode, TransitionNode } from '@/types/editor';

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

/** Get a state node's data from store, with proper typing */
function stateData(nodeId: string) {
  return (getState().nodes.find(n => n.id === nodeId && n.type === NodeType.State) as StateNode | undefined)!.data;
}

/** Get a transition node's data from store, with proper typing */
function transData(nodeId: string) {
  return (getState().nodes.find(n => n.id === nodeId && n.type === NodeType.Transition) as TransitionNode | undefined)!.data;
}

describe('editorStore', () => {
  beforeEach(() => {
    resetStore();
  });

  // ── Dirty tracking ──

  describe('dirty tracking', () => {
    it('markDirty sets isDirty to true', () => {
      expect(getState().isDirty).toBe(false);
      getState().markDirty();
      expect(getState().isDirty).toBe(true);
    });

    it('markClean sets isDirty to false', () => {
      getState().markDirty();
      getState().markClean();
      expect(getState().isDirty).toBe(false);
    });
  });

  // ── Node operations ──

  describe('addNode', () => {
    it('creates a state node and marks dirty', () => {
      getState().addNode({ x: 100, y: 200 });
      const { nodes, isDirty } = getState();

      expect(nodes).toHaveLength(1);
      expect(nodes[0].type).toBe(NodeType.State);
      expect(nodes[0].position).toEqual({ x: 100, y: 200 });
      const data = stateData(nodes[0].id);
      expect(data.name).toBe('STATE_1');
      expect(isDirty).toBe(true);
    });
  });

  describe('addTransitionNode', () => {
    it('creates a transition node with incremented name', () => {
      getState().addTransitionNode({ x: 50, y: 50 });
      const { nodes } = getState();

      expect(nodes).toHaveLength(1);
      expect(nodes[0].type).toBe(NodeType.Transition);
      const data = transData(nodes[0].id);
      expect(data.name).toBe('T_1');
      expect(data.priority).toBe(0);
    });
  });

  describe('updateNodeData', () => {
    it('merges partial data into existing state node', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().updateNodeData(nodeId, { name: 'UPDATED', isTerminal: true });

      const data = stateData(nodeId);
      expect(data.name).toBe('UPDATED');
      expect(data.isTerminal).toBe(true);
      expect(data.desc).toBe(''); // preserved
    });
  });

  describe('updateTransitionNodeData', () => {
    it('merges partial data into existing transition node', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().updateTransitionNodeData(nodeId, { name: 'T_UPDATED', priority: 10 });

      const data = transData(nodeId);
      expect(data.name).toBe('T_UPDATED');
      expect(data.priority).toBe(10);
    });
  });

  describe('updateGroupNodeData', () => {
    it('merges partial data into existing group node', () => {
      useEditorStore.setState({
        nodes: [{
          id: 'g1', type: NodeType.Group, position: { x: 0, y: 0 },
          data: { name: '分组', desc: '' },
        } as any],
      });

      getState().updateGroupNodeData('g1', { name: '新分组名' });

      expect((getState().nodes[0] as any).data.name).toBe('新分组名');
    });
  });

  describe('deleteNode', () => {
    it('deletes node and its associated edges', () => {
      getState().addNode({ x: 0, y: 0 });
      getState().addTransitionNode({ x: 100, y: 0 });
      const stateId = getState().nodes[0].id;
      const transId = getState().nodes[1].id;

      getState().onConnect({ source: stateId, target: transId } as any);

      getState().deleteNode(stateId);

      expect(getState().nodes).toHaveLength(0);
      expect(getState().edges).toHaveLength(0);
    });

    it('clears selectedNodeId if deleted node was selected', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().selectNode(nodeId);
      expect(getState().selectedNodeId).toBe(nodeId);

      getState().deleteNode(nodeId);
      expect(getState().selectedNodeId).toBeNull();
    });
  });

  // ── Edge operations ──

  describe('onConnect', () => {
    it('creates an edge and marks dirty', () => {
      getState().addNode({ x: 0, y: 0 });
      getState().addTransitionNode({ x: 100, y: 0 });

      const nodes = getState().nodes;
      getState().onConnect({ source: nodes[0].id, target: nodes[1].id } as any);

      expect(getState().edges).toHaveLength(1);
      expect(getState().edges[0].source).toBe(nodes[0].id);
      expect(getState().edges[0].target).toBe(nodes[1].id);
    });
  });

  describe('deleteEdge', () => {
    it('removes edge and clears selection', () => {
      getState().addNode({ x: 0, y: 0 });
      getState().addTransitionNode({ x: 100, y: 0 });
      const nodes = getState().nodes;

      getState().onConnect({ source: nodes[0].id, target: nodes[1].id } as any);
      const edgeId = getState().edges[0].id;

      getState().selectEdge(edgeId);
      getState().deleteEdge(edgeId);

      expect(getState().edges).toHaveLength(0);
      expect(getState().selectedEdgeId).toBeNull();
    });
  });

  // ── Selection ──

  describe('selectNode', () => {
    it('sets selectedNodeId and clears selectedEdgeId', () => {
      getState().selectNode('node-1');
      expect(getState().selectedNodeId).toBe('node-1');
      expect(getState().selectedEdgeId).toBeNull();

      getState().selectNode(null);
      expect(getState().selectedNodeId).toBeNull();
    });
  });

  describe('selectEdge', () => {
    it('sets selectedEdgeId and clears selectedNodeId', () => {
      getState().selectEdge('edge-1');
      expect(getState().selectedEdgeId).toBe('edge-1');
      expect(getState().selectedNodeId).toBeNull();
    });
  });

  // ── Bulk operations ──

  describe('setNodes / setEdges / clearAll', () => {
    it('setNodes replaces all nodes and marks dirty', () => {
      const nodes = [{ id: 'n1', type: NodeType.State, position: { x: 0, y: 0 }, data: { name: 'A' } }] as any[];
      getState().setNodes(nodes);

      expect(getState().nodes).toEqual(nodes);
      expect(getState().isDirty).toBe(true);
    });

    it('setEdges replaces all edges and marks dirty', () => {
      const edges = [{ id: 'e1', source: 'a', target: 'b' }] as any[];
      getState().setEdges(edges);

      expect(getState().edges).toEqual(edges);
    });

    it('clearAll resets everything and marks dirty', () => {
      getState().addNode({ x: 0, y: 0 });
      getState().selectNode('x');

      getState().clearAll();

      expect(getState().nodes).toHaveLength(0);
      expect(getState().edges).toHaveLength(0);
      expect(getState().selectedNodeId).toBeNull();
      expect(getState().selectedEdgeId).toBeNull();
      expect(getState().isDirty).toBe(true);
    });
  });

  // ── Entry Check CRUD ──

  describe('addEntryCheck', () => {
    it('appends a check to state node entryChecks', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().addEntryCheck(nodeId, { method: DetectMethod.Ocr, region: [0, 0, 100, 50], expects: ['GO'] });

      const checks = stateData(nodeId).entryChecks;
      expect(checks).toHaveLength(2); // default Nothing + added Ocr
      expect(checks[1].method).toBe('ocr');
    });
  });

  describe('updateEntryCheck', () => {
    it('replaces check at given index', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().updateEntryCheck(nodeId, 0, { method: DetectMethod.Image, region: [0, 0, 200, 100], template: 'templates/x.png' });

      expect(stateData(nodeId).entryChecks[0].method).toBe('image');
    });
  });

  describe('removeEntryCheck', () => {
    it('removes check and inserts default Nothing when last removed', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().removeEntryCheck(nodeId, 0);

      const checks = stateData(nodeId).entryChecks;
      expect(checks).toHaveLength(1);
      expect(checks[0].method).toBe('nothing');
    });
  });

  // ── Transition Check CRUD ──

  describe('addTransitionCheck', () => {
    it('appends a detect config to transition checks', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().addTransitionCheck(nodeId, { method: DetectMethod.Color, targets: ['#FF0000'], grid: { cols: 3, rows: 3 } });

      expect(transData(nodeId).checks).toHaveLength(2); // default Nothing + added Color
    });
  });

  describe('updateTransitionCheck', () => {
    it('replaces detect config at given index', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().updateTransitionCheck(nodeId, 0, { method: DetectMethod.CheckPackage, packageName: 'com.test' });

      expect(transData(nodeId).checks[0].method).toBe('checkPackage');
    });
  });

  describe('removeTransitionCheck', () => {
    it('removes check and inserts default Nothing when last removed', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().removeTransitionCheck(nodeId, 0);

      const checks = transData(nodeId).checks;
      expect(checks).toHaveLength(1);
      expect(checks[0].method).toBe('nothing');
    });
  });

  // ── Action CRUD ──

  describe('addAction', () => {
    it('appends an action to transition node', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().addAction(nodeId, { type: ActionType.Click, x: 100, y: 200 });

      const actions = transData(nodeId).actions;
      expect(actions).toHaveLength(1);
      expect(actions[0].type).toBe('click');
    });
  });

  describe('updateAction', () => {
    it('replaces action at given index', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().addAction(nodeId, { type: ActionType.Click, x: 100, y: 200 });
      getState().updateAction(nodeId, 0, { type: ActionType.Wait, ms: 2000 });

      expect(transData(nodeId).actions[0].type).toBe('wait');
    });
  });

  describe('removeAction', () => {
    it('removes action from transition node', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().addAction(nodeId, { type: ActionType.Click, x: 100, y: 200 });
      getState().addAction(nodeId, { type: ActionType.Wait, ms: 1000 });
      expect(transData(nodeId).actions).toHaveLength(2);

      getState().removeAction(nodeId, 0);
      expect(transData(nodeId).actions).toHaveLength(1);
      expect(transData(nodeId).actions[0].type).toBe('wait');
    });
  });

  describe('moveEntryCheck', () => {
    it('swaps two entry checks', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addEntryCheck(nodeId, { method: DetectMethod.Ocr, region: [0,0,100,100], expects: [] });
      getState().addEntryCheck(nodeId, { method: DetectMethod.Color, targets: ['#FF0000'], grid: { cols: 3, rows: 3 } });
      // Now: [nothing, ocr, color]

      getState().moveEntryCheck(nodeId, 0, 1);
      // Now: [ocr, nothing, color]
      expect(stateData(nodeId).entryChecks[0].method).toBe('ocr');
      expect(stateData(nodeId).entryChecks[1].method).toBe('nothing');
    });

    it('no-ops when fromIndex === toIndex', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addEntryCheck(nodeId, { method: DetectMethod.Ocr, region: [0,0,100,100], expects: [] });

      const before = JSON.stringify(stateData(nodeId).entryChecks);
      getState().moveEntryCheck(nodeId, 0, 0);
      expect(JSON.stringify(stateData(nodeId).entryChecks)).toBe(before);
    });

    it('no-ops on invalid index', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      const before = JSON.stringify(stateData(nodeId).entryChecks);
      getState().moveEntryCheck(nodeId, -1, 0);
      getState().moveEntryCheck(nodeId, 0, 99);
      expect(JSON.stringify(stateData(nodeId).entryChecks)).toBe(before);
    });

    it('marks dirty', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addEntryCheck(nodeId, { method: DetectMethod.Ocr, region: [0,0,100,100], expects: [] });
      getState().addEntryCheck(nodeId, { method: DetectMethod.Color, targets: ['#FF0000'], grid: { cols: 3, rows: 3 } });
      getState().markClean();

      getState().moveEntryCheck(nodeId, 0, 1);
      expect(getState().isDirty).toBe(true);
    });
  });

  describe('moveTransitionCheck', () => {
    it('swaps two transition checks', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addTransitionCheck(nodeId, { method: DetectMethod.Ocr, region: [0,0,100,100], expects: [] });
      getState().addTransitionCheck(nodeId, { method: DetectMethod.Color, targets: ['#FF0000'], grid: { cols: 3, rows: 3 } });
      // Now: [nothing, ocr, color]

      getState().moveTransitionCheck(nodeId, 0, 1);
      expect(transData(nodeId).checks[0].method).toBe('ocr');
      expect(transData(nodeId).checks[1].method).toBe('nothing');
    });

    it('no-ops when fromIndex === toIndex', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      const before = JSON.stringify(transData(nodeId).checks);
      getState().moveTransitionCheck(nodeId, 0, 0);
      expect(JSON.stringify(transData(nodeId).checks)).toBe(before);
    });

    it('no-ops on invalid index', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      const before = JSON.stringify(transData(nodeId).checks);
      getState().moveTransitionCheck(nodeId, -1, 0);
      getState().moveTransitionCheck(nodeId, 0, 99);
      expect(JSON.stringify(transData(nodeId).checks)).toBe(before);
    });

    it('marks dirty', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addTransitionCheck(nodeId, { method: DetectMethod.Ocr, region: [0,0,100,100], expects: [] });
      getState().markClean();

      getState().moveTransitionCheck(nodeId, 0, 1);
      expect(getState().isDirty).toBe(true);
    });
  });

  describe('moveAction', () => {
    it('swaps two actions', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addAction(nodeId, { type: ActionType.Click, x: 100, y: 200 });
      getState().addAction(nodeId, { type: ActionType.Wait, ms: 1000 });
      // Now: [click, wait]

      getState().moveAction(nodeId, 0, 1);
      expect(transData(nodeId).actions[0].type).toBe('wait');
      expect(transData(nodeId).actions[1].type).toBe('click');
    });

    it('no-ops when fromIndex === toIndex', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addAction(nodeId, { type: ActionType.Click, x: 100, y: 200 });

      const before = JSON.stringify(transData(nodeId).actions);
      getState().moveAction(nodeId, 0, 0);
      expect(JSON.stringify(transData(nodeId).actions)).toBe(before);
    });

    it('no-ops on invalid index', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      const before = JSON.stringify(transData(nodeId).actions);
      getState().moveAction(nodeId, -1, 0);
      getState().moveAction(nodeId, 0, 99);
      expect(JSON.stringify(transData(nodeId).actions)).toBe(before);
    });

    it('marks dirty', () => {
      getState().addTransitionNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      getState().addAction(nodeId, { type: ActionType.Click, x: 100, y: 200 });
      getState().addAction(nodeId, { type: ActionType.Wait, ms: 1000 });
      getState().markClean();

      getState().moveAction(nodeId, 0, 1);
      expect(getState().isDirty).toBe(true);
    });
  });

  // ── Ref Image CRUD ──

  describe('addRefImage / removeRefImage', () => {
    it('adds and removes ref image filenames', () => {
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;

      getState().addRefImage(nodeId, 'refImages/screenshot1.png');
      getState().addRefImage(nodeId, 'refImages/screenshot2.png');
      expect(stateData(nodeId).refImages).toEqual(['refImages/screenshot1.png', 'refImages/screenshot2.png']);

      getState().removeRefImage(nodeId, 'refImages/screenshot1.png');
      expect(stateData(nodeId).refImages).toEqual(['refImages/screenshot2.png']);
    });
  });

  // ── Group operations ──

  describe('groupNodes', () => {
    it('groups nodes and sets parentId on children', () => {
      useEditorStore.setState({
        nodes: [
          { id: 'n1', type: NodeType.State, position: { x: 100, y: 100 }, measured: { width: 200, height: 120 }, data: { name: 'A' } } as any,
          { id: 'n2', type: NodeType.State, position: { x: 400, y: 100 }, measured: { width: 200, height: 120 }, data: { name: 'B' } } as any,
        ],
      });

      getState().groupNodes(['n1', 'n2']);

      const nodes = getState().nodes;
      const group = nodes.find(n => n.type === NodeType.Group);
      expect(group).toBeTruthy();
      expect(group!.position.x).toBeLessThan(100);
      expect(group!.position.y).toBeLessThan(100);

      const children = nodes.filter(n => n.parentId === group!.id);
      expect(children).toHaveLength(2);
      children.forEach(c => expect(c.extent).toBe('parent'));
    });

    it('does nothing with fewer than 2 nodes', () => {
      useEditorStore.setState({
        nodes: [{ id: 'n1', type: NodeType.State, position: { x: 0, y: 0 }, data: { name: 'A' } } as any],
      });

      getState().groupNodes(['n1']);
      expect(getState().nodes.find(n => n.type === NodeType.Group)).toBeUndefined();
    });
  });

  describe('ungroupNodes', () => {
    it('removes group and frees children with absolute positions', () => {
      useEditorStore.setState({
        nodes: [
          { id: 'g1', type: NodeType.Group, position: { x: 50, y: 50 }, data: { name: 'G' } } as any,
          { id: 'n1', type: NodeType.State, position: { x: 10, y: 10 }, parentId: 'g1', extent: 'parent', data: { name: 'A' } } as any,
          { id: 'n2', type: NodeType.State, position: { x: 20, y: 20 }, parentId: 'g1', extent: 'parent', data: { name: 'B' } } as any,
        ],
      });

      getState().ungroupNodes('g1');

      const nodes = getState().nodes;
      expect(nodes.find(n => n.id === 'g1')).toBeUndefined();

      const n1 = nodes.find(n => n.id === 'n1')!;
      expect(n1.parentId).toBeUndefined();
      expect(n1.position).toEqual({ x: 60, y: 60 });
    });
  });

  // ── Lock operations ──

  describe('lockNodes / unlockNodes', () => {
    it('locks nodes and disables interactions', () => {
      useEditorStore.setState({
        nodes: [{ id: 'n1', type: NodeType.State, position: { x: 0, y: 0 }, data: { name: 'A' } } as any],
      });

      getState().lockNodes(['n1']);

      const node = getState().nodes[0] as StateNode;
      expect(node.draggable).toBe(false);
      expect(node.selectable).toBe(false);
      expect(node.deletable).toBe(false);
      expect(node.data.locked).toBe(true);
    });

    it('unlocks nodes and restores interactions', () => {
      useEditorStore.setState({
        nodes: [{ id: 'n1', type: NodeType.State, position: { x: 0, y: 0 }, draggable: false, selectable: false, deletable: false, data: { name: 'A', locked: true } } as any],
      });

      getState().unlockNodes(['n1']);

      const node = getState().nodes[0] as StateNode;
      expect(node.draggable).toBe(true);
      expect(node.selectable).toBe(true);
      expect(node.deletable).toBe(true);
      expect(node.data.locked).toBe(false);
    });

    it('does not lock group nodes', () => {
      useEditorStore.setState({
        nodes: [{ id: 'g1', type: NodeType.Group, position: { x: 0, y: 0 }, data: { name: 'G' } } as any],
      });

      getState().lockNodes(['g1']);

      expect((getState().nodes[0] as any).data.locked).toBeUndefined();
    });
  });

  // ── React Flow change handlers ──

  describe('onNodesChange', () => {
    it('select change does not mark dirty', () => {
      useEditorStore.setState({ isDirty: false });
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      useEditorStore.setState({ isDirty: false });

      getState().onNodesChange([{ type: 'select', id: nodeId, selected: true } as any]);

      expect(getState().isDirty).toBe(false);
    });

    it('non-select change marks dirty', () => {
      useEditorStore.setState({ isDirty: false });
      getState().addNode({ x: 0, y: 0 });
      const nodeId = getState().nodes[0].id;
      useEditorStore.setState({ isDirty: false });

      getState().onNodesChange([{ type: 'position', id: nodeId, position: { x: 100, y: 200 } } as any]);

      expect(getState().isDirty).toBe(true);
    });
  });

  describe('onEdgesChange', () => {
    it('select change does not mark dirty', () => {
      useEditorStore.setState({
        edges: [{ id: 'e1', source: 'a', target: 'b' }] as any,
        isDirty: false,
      });

      getState().onEdgesChange([{ type: 'select', id: 'e1', selected: true } as any]);

      expect(getState().isDirty).toBe(false);
    });

    it('non-select change marks dirty', () => {
      useEditorStore.setState({
        edges: [{ id: 'e1', source: 'a', target: 'b' }] as any,
        isDirty: false,
      });

      getState().onEdgesChange([{ type: 'remove', id: 'e1' } as any]);

      expect(getState().isDirty).toBe(true);
    });
  });
});
