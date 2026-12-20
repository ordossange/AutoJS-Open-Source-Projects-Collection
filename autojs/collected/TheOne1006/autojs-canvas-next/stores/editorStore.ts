import { create } from 'zustand';
import { produce } from 'immer';
import type { StateNode, TransitionNode, FlowNode, FlowEdge, StateNodeData, TransitionNodeData, GroupNodeData } from '@/types/editor';
import type { CheckConfig, RetryCheckConfig, GameAction } from '@/types';
import { applyNodeChanges, applyEdgeChanges, type NodeChange, type EdgeChange, type Connection } from '@xyflow/react';
import { NodeType, DetectMethod, ChangeType, GROUP_PADDING, GROUP_TITLE_HEIGHT, DEFAULT_NODE_DIMENSIONS } from '@/constants';

/**
 * Central Zustand store for the editor's flow graph state.
 *
 * @description Holds all nodes, edges, selection state, and dirty tracking.
 * All mutations set `isDirty: true` automatically so the toolbar can reflect
 * unsaved changes. Uses immer's produce() for ergonomic draft-based mutations
 * instead of verbose spread operators.
 */

// ── Helpers ──────────────────────────────────────────────────────────────

/** Finds a state node by ID in the draft. Returns undefined if not found. */
function findStateNode(draft: EditorState, nodeId: string): StateNode | undefined {
  return draft.nodes.find((n) => n.id === nodeId && n.type === NodeType.State) as StateNode | undefined;
}

/** Finds a transition node by ID in the draft. Returns undefined if not found. */
function findTransitionNode(draft: EditorState, nodeId: string): TransitionNode | undefined {
  return draft.nodes.find((n) => n.id === nodeId && n.type === NodeType.Transition) as TransitionNode | undefined;
}

// ── State Interface ──────────────────────────────────────────────────────

interface EditorState {
  nodes: FlowNode[];
  edges: FlowEdge[];
  selectedNodeId: string | null;
  selectedEdgeId: string | null;
  isDirty: boolean;

  markDirty: () => void;
  markClean: () => void;

  onNodesChange: (changes: NodeChange[]) => void;
  addNode: (position: { x: number; y: number }) => void;
  updateNodeData: (id: string, data: Partial<StateNodeData>) => void;
  deleteNode: (id: string) => void;

  addTransitionNode: (position: { x: number; y: number }) => void;
  updateTransitionNodeData: (id: string, data: Partial<TransitionNodeData>) => void;
  updateGroupNodeData: (id: string, data: Partial<GroupNodeData>) => void;

  onEdgesChange: (changes: EdgeChange[]) => void;
  onConnect: (connection: Connection) => void;
  deleteEdge: (id: string) => void;

  selectNode: (id: string | null) => void;
  selectEdge: (id: string | null) => void;

  setNodes: (nodes: FlowNode[]) => void;
  setEdges: (edges: FlowEdge[]) => void;
  clearAll: () => void;

  addEntryCheck: (nodeId: string, check: RetryCheckConfig) => void;
  updateEntryCheck: (nodeId: string, index: number, check: RetryCheckConfig) => void;
  removeEntryCheck: (nodeId: string, index: number) => void;
  moveEntryCheck: (nodeId: string, fromIndex: number, toIndex: number) => void;

  addTransitionCheck: (nodeId: string, check: CheckConfig) => void;
  updateTransitionCheck: (nodeId: string, index: number, check: CheckConfig) => void;
  removeTransitionCheck: (nodeId: string, index: number) => void;
  moveTransitionCheck: (nodeId: string, fromIndex: number, toIndex: number) => void;

  addAction: (nodeId: string, action: GameAction) => void;
  updateAction: (nodeId: string, index: number, action: GameAction) => void;
  removeAction: (nodeId: string, index: number) => void;
  moveAction: (nodeId: string, fromIndex: number, toIndex: number) => void;

  addRefImage: (nodeId: string, filename: string) => void;
  removeRefImage: (nodeId: string, filename: string) => void;

  groupNodes: (nodeIds: string[]) => void;
  ungroupNodes: (groupId: string) => void;

  lockNodes: (nodeIds: string[]) => void;
  unlockNodes: (nodeIds: string[]) => void;
}

// ── Store ────────────────────────────────────────────────────────────────

export const useEditorStore = create<EditorState>((set) => ({
  nodes: [],
  edges: [],
  selectedNodeId: null,
  selectedEdgeId: null,
  isDirty: false,

  // ── Dirty Tracking ──────────────────────────────────────────────────

  /** Marks the editor state as having unsaved changes. */
  markDirty: () => set({ isDirty: true }),
  /** Marks the editor state as clean (all changes saved). */
  markClean: () => set({ isDirty: false }),

  // ── Node Operations ─────────────────────────────────────────────────

  /** Applies a batch of node changes (move, select, remove, etc.) from React Flow. */
  onNodesChange: (changes) => {
    set(produce((draft: EditorState) => {
      draft.nodes = applyNodeChanges(changes, draft.nodes) as FlowNode[];
      if (changes.some((c) => c.type !== ChangeType.Select)) {
        draft.isDirty = true;
      }
    }));
  },

  /**
   * Adds a new state node at the given canvas position.
   *
   * @param position - The x/y coordinates on the canvas.
   */
  addNode: (position) => {
    const id = crypto.randomUUID();
    set(produce((draft: EditorState) => {
      const count = draft.nodes.length;
      draft.nodes.push({
        id,
        type: NodeType.State,
        position,
        data: {
          name: `STATE_${count + 1}`,
          desc: '',
          isTerminal: false,
          entryChecks: [{ method: DetectMethod.Nothing }],
          refImages: [],
        },
      } as StateNode);
      draft.isDirty = true;
    }));
  },

  /**
   * Merges partial data into an existing state node.
   *
   * @param id - The node ID to update.
   * @param data - Partial state node data to merge.
   */
  updateNodeData: (id, data) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, id);
      if (node) Object.assign(node.data, data);
      draft.isDirty = true;
    }));
  },

  /**
   * Deletes a node and removes any orphaned transition nodes that lose
   * their incoming edge as a result.
   *
   * @param id - The node ID to delete.
   */
  deleteNode: (id) => {
    set(produce((draft: EditorState) => {
      draft.edges = draft.edges.filter((e) => e.source !== id && e.target !== id);
      const orphanIds = draft.nodes
        .filter((n) => n.type === NodeType.Transition)
        .filter((t) => !draft.edges.some((e) => e.target === t.id))
        .map((n) => n.id);
      draft.nodes = draft.nodes.filter((n) => n.id !== id && !orphanIds.includes(n.id));
      draft.edges = draft.edges.filter((e) => !orphanIds.includes(e.source));
      if (draft.selectedNodeId === id) draft.selectedNodeId = null;
      draft.isDirty = true;
    }));
  },

  /**
   * Adds a new transition node at the given canvas position.
   *
   * @param position - The x/y coordinates on the canvas.
   */
  addTransitionNode: (position) => {
    const id = crypto.randomUUID();
    set(produce((draft: EditorState) => {
      const count = draft.nodes.filter((n) => n.type === NodeType.Transition).length;
      draft.nodes.push({
        id,
        type: NodeType.Transition,
        position,
        data: {
          name: `T_${count + 1}`,
          checks: [{ method: DetectMethod.Nothing }],
          actions: [],
          priority: count,
        },
      } as TransitionNode);
      draft.isDirty = true;
    }));
  },

  /**
   * Merges partial data into an existing transition node.
   *
   * @param id - The node ID to update.
   * @param data - Partial transition node data to merge.
   */
  updateTransitionNodeData: (id, data) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, id);
      if (node) Object.assign(node.data, data);
      draft.isDirty = true;
    }));
  },

  /**
   * Merges partial data into an existing group node.
   *
   * @param id - The group node ID to update.
   * @param data - Partial group node data to merge (e.g. `name`).
   */
  updateGroupNodeData: (id, data) => {
    set(produce((draft: EditorState) => {
      const node = draft.nodes.find((n) => n.id === id && n.type === NodeType.Group);
      if (node) Object.assign(node.data, data);
      draft.isDirty = true;
    }));
  },

  // ── Edge Operations ─────────────────────────────────────────────────

  /** Applies a batch of edge changes (select, remove, etc.) from React Flow. */
  onEdgesChange: (changes) => {
    set(produce((draft: EditorState) => {
      draft.edges = applyEdgeChanges(changes, draft.edges) as FlowEdge[];
      if (changes.some((c) => c.type !== ChangeType.Select)) {
        draft.isDirty = true;
      }
    }));
  },

  /**
   * Creates a new edge from a React Flow connection.
   *
   * @param connection - The connection object with source and target IDs.
   */
  onConnect: (connection) => {
    set(produce((draft: EditorState) => {
      draft.edges.push({
        id: crypto.randomUUID(),
        source: connection.source || '',
        target: connection.target || '',
        type: NodeType.Transition,
      } as FlowEdge);
      draft.isDirty = true;
    }));
  },

  /**
   * Deletes an edge by ID and deselects it if it was selected.
   *
   * @param id - The edge ID to delete.
   */
  deleteEdge: (id) => {
    set(produce((draft: EditorState) => {
      draft.edges = draft.edges.filter((e) => e.id !== id);
      if (draft.selectedEdgeId === id) draft.selectedEdgeId = null;
      draft.isDirty = true;
    }));
  },

  // ── Selection ───────────────────────────────────────────────────────

  /** Selects a node (or deselects if null) and clears edge selection. */
  selectNode: (id) => set({ selectedNodeId: id, selectedEdgeId: null }),

  /** Selects an edge (or deselects if null) and clears node selection. */
  selectEdge: (id) => set({ selectedEdgeId: id, selectedNodeId: null }),

  // ── Bulk Operations ─────────────────────────────────────────────────

  /** Replaces all nodes and marks state as dirty. */
  setNodes: (nodes) => set({ nodes, isDirty: true }),
  /** Replaces all edges and marks state as dirty. */
  setEdges: (edges) => set({ edges, isDirty: true }),
  /** Clears all nodes, edges, and selection state. */
  clearAll: () => set({ nodes: [], edges: [], selectedNodeId: null, selectedEdgeId: null, isDirty: true }),

  // ── Entry Check CRUD ────────────────────────────────────────────────

  /**
   * Appends an entry check to a state node.
   *
   * @param nodeId - The state node ID.
   * @param check - The check config to add.
   */
  addEntryCheck: (nodeId, check) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, nodeId);
      if (!node) return;
      node.data.entryChecks.push(check);
      draft.isDirty = true;
    }));
  },

  /**
   * Replaces an entry check at the given index in a state node.
   *
   * @param nodeId - The state node ID.
   * @param index - The check index to replace.
   * @param check - The new check config.
   */
  updateEntryCheck: (nodeId, index, check) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, nodeId);
      if (!node) return;
      if (index < 0 || index >= node.data.entryChecks.length) return;
      node.data.entryChecks[index] = check;
      draft.isDirty = true;
    }));
  },

  /**
   * Removes an entry check from a state node. If the last check is removed,
   * a default 'nothing' check is inserted.
   *
   * @param nodeId - The state node ID.
   * @param index - The check index to remove.
   */
  removeEntryCheck: (nodeId, index) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, nodeId);
      if (!node) return;
      node.data.entryChecks.splice(index, 1);
      if (node.data.entryChecks.length === 0) {
        node.data.entryChecks.push({ method: DetectMethod.Nothing });
      }
      draft.isDirty = true;
    }));
  },

  /**
   * Swaps two entry checks at the given indices in a state node.
   *
   * @param nodeId - The state node ID.
   * @param fromIndex - The index of the check to move.
   * @param toIndex - The index to swap with.
   */
  moveEntryCheck: (nodeId, fromIndex, toIndex) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, nodeId);
      if (!node) return;
      const checks = node.data.entryChecks;
      if (fromIndex < 0 || fromIndex >= checks.length || toIndex < 0 || toIndex >= checks.length) return;
      if (fromIndex === toIndex) return;
      [checks[fromIndex], checks[toIndex]] = [checks[toIndex], checks[fromIndex]];
      draft.isDirty = true;
    }));
  },

  // ── Transition Check CRUD ───────────────────────────────────────────

  /**
   * Appends a detection check to a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param check - The detect config to add.
   */
  addTransitionCheck: (nodeId, check) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      node.data.checks.push(check);
      draft.isDirty = true;
    }));
  },

  /**
   * Replaces a detection check at the given index in a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param index - The check index to replace.
   * @param check - The new detect config.
   */
  updateTransitionCheck: (nodeId, index, check) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      if (index < 0 || index >= node.data.checks.length) return;
      node.data.checks[index] = check;
      draft.isDirty = true;
    }));
  },

  /**
   * Removes a detection check from a transition node. If the last check is
   * removed, a default 'nothing' check is inserted.
   *
   * @param nodeId - The transition node ID.
   * @param index - The check index to remove.
   */
  removeTransitionCheck: (nodeId, index) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      node.data.checks.splice(index, 1);
      if (node.data.checks.length === 0) {
        node.data.checks.push({ method: DetectMethod.Nothing });
      }
      draft.isDirty = true;
    }));
  },

  /**
   * Swaps two detection checks at the given indices in a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param fromIndex - The index of the check to move.
   * @param toIndex - The index to swap with.
   */
  moveTransitionCheck: (nodeId, fromIndex, toIndex) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      const checks = node.data.checks;
      if (fromIndex < 0 || fromIndex >= checks.length || toIndex < 0 || toIndex >= checks.length) return;
      if (fromIndex === toIndex) return;
      [checks[fromIndex], checks[toIndex]] = [checks[toIndex], checks[fromIndex]];
      draft.isDirty = true;
    }));
  },

  // ── Action CRUD ─────────────────────────────────────────────────────

  /**
   * Appends a game action to a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param action - The action to add.
   */
  addAction: (nodeId, action) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      node.data.actions.push(action);
      draft.isDirty = true;
    }));
  },

  /**
   * Replaces a game action at the given index in a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param index - The action index to replace.
   * @param action - The new action.
   */
  updateAction: (nodeId, index, action) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      if (index < 0 || index >= node.data.actions.length) return;
      node.data.actions[index] = action;
      draft.isDirty = true;
    }));
  },

  /**
   * Removes a game action from a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param index - The action index to remove.
   */
  removeAction: (nodeId, index) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      node.data.actions.splice(index, 1);
      draft.isDirty = true;
    }));
  },

  /**
   * Swaps two actions at the given indices in a transition node.
   *
   * @param nodeId - The transition node ID.
   * @param fromIndex - The index of the action to move.
   * @param toIndex - The index to swap with.
   */
  moveAction: (nodeId, fromIndex, toIndex) => {
    set(produce((draft: EditorState) => {
      const node = findTransitionNode(draft, nodeId);
      if (!node) return;
      const actions = node.data.actions;
      if (fromIndex < 0 || fromIndex >= actions.length || toIndex < 0 || toIndex >= actions.length) return;
      if (fromIndex === toIndex) return;
      [actions[fromIndex], actions[toIndex]] = [actions[toIndex], actions[fromIndex]];
      draft.isDirty = true;
    }));
  },

  // ── Ref Image CRUD ──────────────────────────────────────────────────

  /**
   * Adds a reference image filename to a state node's refImages list.
   *
   * @param nodeId - The state node ID.
   * @param filename - The uploaded image filename.
   */
  addRefImage: (nodeId, filename) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, nodeId);
      if (!node) return;
      node.data.refImages.push(filename);
      draft.isDirty = true;
    }));
  },

  /**
   * Removes a reference image filename from a state node's refImages list.
   *
   * @param nodeId - The state node ID.
   * @param filename - The image filename to remove.
   */
  removeRefImage: (nodeId, filename) => {
    set(produce((draft: EditorState) => {
      const node = findStateNode(draft, nodeId);
      if (!node) return;
      node.data.refImages = node.data.refImages.filter((f) => f !== filename);
      draft.isDirty = true;
    }));
  },

  // ── Group Operations ────────────────────────────────────────────────

  /**
   * Groups multiple nodes under a new group node.
   * Uses React Flow's native subflow feature (parentId + extent: 'parent').
   */
  groupNodes: (nodeIds) => {
    set(produce((draft: EditorState) => {
      const idSet = new Set(nodeIds);
      const nodesToGroup = draft.nodes.filter((n) => idSet.has(n.id));
      if (nodesToGroup.length < 2) return;

      let minX = Infinity, minY = Infinity, maxX = -Infinity, maxY = -Infinity;
      for (const node of nodesToGroup) {
        const defaults = DEFAULT_NODE_DIMENSIONS[node.type as keyof typeof DEFAULT_NODE_DIMENSIONS]
          ?? DEFAULT_NODE_DIMENSIONS[NodeType.State];
        const width = node.measured?.width ?? (node.style?.width as number | undefined) ?? defaults.width;
        const height = node.measured?.height ?? (node.style?.height as number | undefined) ?? defaults.height;
        minX = Math.min(minX, node.position.x);
        minY = Math.min(minY, node.position.y);
        maxX = Math.max(maxX, node.position.x + width);
        maxY = Math.max(maxY, node.position.y + height);
      }

      const groupId = `group-${crypto.randomUUID()}`;

      for (const n of draft.nodes) {
        if (idSet.has(n.id)) {
          n.parentId = groupId;
          n.extent = 'parent';
          n.position = {
            x: n.position.x - (minX - GROUP_PADDING),
            y: n.position.y - (minY - GROUP_PADDING - GROUP_TITLE_HEIGHT),
          };
        }
      }

      draft.nodes.unshift({
        id: groupId,
        type: NodeType.Group,
        position: { x: minX - GROUP_PADDING, y: minY - GROUP_PADDING - GROUP_TITLE_HEIGHT },
        data: { name: '分组', desc: '' } as GroupNodeData,
        style: {
          width: maxX - minX + GROUP_PADDING * 2,
          height: maxY - minY + GROUP_PADDING * 2 + GROUP_TITLE_HEIGHT,
          backgroundColor: 'transparent',
          border: 'none',
        },
      });
      draft.isDirty = true;
    }));
  },

  /**
   * Ungroups a group node, removing the group and freeing its children.
   *
   * @param groupId - The group node ID to dissolve.
   */
  ungroupNodes: (groupId) => {
    set(produce((draft: EditorState) => {
      const groupNode = draft.nodes.find((n) => n.id === groupId && n.type === NodeType.Group);
      if (!groupNode) return;

      for (const n of draft.nodes) {
        if (n.parentId === groupId) {
          n.position = {
            x: n.position.x + groupNode.position.x,
            y: n.position.y + groupNode.position.y,
          };
          delete (n as any).parentId;
          delete (n as any).extent;
        }
      }

      draft.nodes = draft.nodes.filter((n) => n.id !== groupId);
      draft.isDirty = true;
    }));
  },

  // ── Lock Operations ─────────────────────────────────────────────────

  /**
   * Locks multiple nodes, making them non-draggable, non-selectable,
   * and non-deletable.
   *
   * @param nodeIds - The node IDs to lock.
   */
  lockNodes: (nodeIds) => {
    set(produce((draft: EditorState) => {
      const idSet = new Set(nodeIds);
      for (const n of draft.nodes) {
        if (idSet.has(n.id) && n.type !== NodeType.Group) {
          n.draggable = false;
          n.selectable = false;
          n.deletable = false;
          n.data.locked = true;
        }
      }
      draft.isDirty = true;
    }));
  },

  /**
   * Unlocks multiple nodes, restoring their interactivity.
   *
   * @param nodeIds - The node IDs to unlock.
   */
  unlockNodes: (nodeIds) => {
    set(produce((draft: EditorState) => {
      const idSet = new Set(nodeIds);
      for (const n of draft.nodes) {
        if (idSet.has(n.id) && n.type !== NodeType.Group) {
          n.draggable = true;
          n.selectable = true;
          n.deletable = true;
          n.data.locked = false;
        }
      }
      draft.isDirty = true;
    }));
  },
}));

// Expose store for E2E testing
if (typeof window !== 'undefined') {
  (window as any).__editorStore = useEditorStore;
}
