import dagre from 'dagre';
import type { FlowNode, FlowEdge } from '@/types/editor';
import { NodeType } from '@/constants';

const STATE_NODE_WIDTH = 200;
const STATE_NODE_HEIGHT = 120;
const TRANSITION_NODE_WIDTH = 140;
const TRANSITION_NODE_HEIGHT = 80;

function getNodeDimensions(node: FlowNode): { width: number; height: number } {
  if (node.type === NodeType.Transition) {
    return { width: TRANSITION_NODE_WIDTH, height: TRANSITION_NODE_HEIGHT };
  }
  return { width: STATE_NODE_WIDTH, height: STATE_NODE_HEIGHT };
}

export function autoLayout(nodes: FlowNode[], edges: FlowEdge[]): FlowNode[] {
  const g = new dagre.graphlib.Graph();
  g.setDefaultEdgeLabel(() => ({}));
  g.setGraph({ rankdir: 'LR', nodesep: 60, ranksep: 120 });

  nodes.forEach((node) => {
    const { width, height } = getNodeDimensions(node);
    g.setNode(node.id, { width, height });
  });

  edges.forEach((edge) => {
    g.setEdge(edge.source, edge.target);
  });

  dagre.layout(g);

  return nodes.map((node) => {
    const pos = g.node(node.id);
    const { width, height } = getNodeDimensions(node);
    return {
      ...node,
      position: {
        x: pos.x - width / 2,
        y: pos.y - height / 2,
      },
    };
  });
}
