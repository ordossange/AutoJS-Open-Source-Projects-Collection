'use client';

import { useCallback, useRef, useMemo, useEffect } from 'react';
import {
  ReactFlow,
  Background,
  Controls,
  MiniMap,
  useReactFlow,
  type Connection,
} from '@xyflow/react';
import '@xyflow/react/dist/style.css';
import { useEditorStore } from '@/stores/editorStore';
import { NodeType } from '@/constants';
import StateNodeComponent from './StateNode';
import TransitionNodeComponent from './TransitionNode';
import GroupNodeComponent from './GroupNode';
import FloatingTransitionEdge from './FloatingTransitionEdge';

export default function FlowCanvas() {
  const {
    nodes,
    edges,
    onNodesChange,
    onEdgesChange,
    onConnect,
    selectNode,
    selectEdge,
    addNode,
    addTransitionNode,
    groupNodes,
    ungroupNodes,
    lockNodes,
    unlockNodes,
  } = useEditorStore();
  const reactFlowWrapper = useRef<HTMLDivElement>(null);
  const { screenToFlowPosition, getNodes } = useReactFlow();

  const nodeTypes = useMemo(
    () => ({ [NodeType.State]: StateNodeComponent, [NodeType.Transition]: TransitionNodeComponent, [NodeType.Group]: GroupNodeComponent }),
    [],
  );
  const edgeTypes = useMemo(() => ({ [NodeType.Transition]: FloatingTransitionEdge }), []);

  const onNodeClick = useCallback(
    (_: React.MouseEvent, node: { id: string }) => {
      selectNode(node.id);
    },
    [selectNode],
  );

  const onEdgeClick = useCallback(
    (_: React.MouseEvent, edge: { id: string }) => {
      selectEdge(edge.id);
    },
    [selectEdge],
  );

  const onPaneClick = useCallback(() => {
    selectNode(null);
    selectEdge(null);
  }, [selectNode, selectEdge]);

  const onDragOver = useCallback((event: React.DragEvent) => {
    event.preventDefault();
    event.dataTransfer.dropEffect = 'move';
  }, []);

  const isValidConnection = useCallback(
    (connection: Connection | { source?: string | null; target?: string | null }) => {
      const sourceNode = nodes.find((n) => n.id === connection.source);
      const targetNode = nodes.find((n) => n.id === connection.target);
      if (!sourceNode || !targetNode) return false;
      // State -> Transition and Transition -> State are valid
      // State -> State and Transition -> Transition are invalid
      return sourceNode.type !== targetNode.type;
    },
    [nodes],
  );

  const onDrop = useCallback(
    (event: React.DragEvent) => {
      event.preventDefault();
      const type = event.dataTransfer.getData('application/reactflow');
      if (type !== NodeType.State && type !== NodeType.Transition) return;

      const position = screenToFlowPosition({
        x: event.clientX,
        y: event.clientY,
      });

      if (type === NodeType.State) {
        addNode({ x: position.x - 100, y: position.y - 50 });
      } else if (type === NodeType.Transition) {
        addTransitionNode({ x: position.x - 60, y: position.y - 60 });
      }
    },
    [addNode, addTransitionNode, screenToFlowPosition],
  );

  // Keyboard shortcuts handler
  useEffect(() => {
    const handleKeyDown = (e: KeyboardEvent) => {
      // Ignore if typing in an input
      if (e.target instanceof HTMLInputElement || e.target instanceof HTMLTextAreaElement) return;

      const isAlt = e.altKey;
      const isCtrl = e.ctrlKey || e.metaKey;

      // G: Group selected nodes (no modifier)
      if (e.key === 'g' && !isCtrl && !isAlt && !e.shiftKey) {
        e.preventDefault();
        const selectedNodes = getNodes().filter((n) => n.selected);
        if (selectedNodes.length >= 2) {
          groupNodes(selectedNodes.map((n) => n.id));
        }
        return;
      }

      // Alt+G: Ungroup selected group
      if (e.key === 'g' && isAlt && !isCtrl) {
        e.preventDefault();
        const selectedGroup = getNodes().find((n) => n.selected && n.type === NodeType.Group);
        if (selectedGroup) {
          ungroupNodes(selectedGroup.id);
        }
        return;
      }

      // L: Lock selected nodes
      if (e.key === 'l' && !isCtrl && !isAlt && !e.shiftKey) {
        e.preventDefault();
        const selectedNodes = getNodes().filter((n) => n.selected);
        if (selectedNodes.length > 0) {
          lockNodes(selectedNodes.map((n) => n.id));
        }
        return;
      }

      // Shift+L: Unlock selected nodes
      if (e.key === 'L' && e.shiftKey && !isCtrl && !isAlt) {
        e.preventDefault();
        const selectedNodes = getNodes().filter((n) => n.selected);
        if (selectedNodes.length > 0) {
          unlockNodes(selectedNodes.map((n) => n.id));
        }
        return;
      }
    };

    document.addEventListener('keydown', handleKeyDown);
    return () => document.removeEventListener('keydown', handleKeyDown);
  }, [getNodes, groupNodes, ungroupNodes, lockNodes, unlockNodes]);

  return (
    <div ref={reactFlowWrapper} className="absolute inset-0 h-full w-full" data-testid="flow-canvas">
      <ReactFlow
        nodes={nodes}
        edges={edges}
        onNodesChange={onNodesChange}
        onEdgesChange={onEdgesChange}
        onConnect={onConnect}
        isValidConnection={isValidConnection}
        onNodeClick={onNodeClick}
        onEdgeClick={onEdgeClick}
        onPaneClick={onPaneClick}
        onDragOver={onDragOver}
        onDrop={onDrop}
        nodeTypes={nodeTypes}
        edgeTypes={edgeTypes}
        deleteKeyCode="Delete"
        snapToGrid
        snapGrid={[16, 16]}
      >
        <Background color="#1e293b" gap={16} />
        <Controls />
        <MiniMap
          nodeColor={(node) =>
            (node.data as Record<string, unknown>)?.isTerminal ? '#f87171' : '#38bdf8'
          }
        />
      </ReactFlow>
    </div>
  );
}
