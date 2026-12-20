'use client';

import { memo } from 'react';
import { getBezierPath, EdgeLabelRenderer, type EdgeProps } from '@xyflow/react';
import { useEditorStore } from '@/stores/editorStore';
import { NodeType } from '@/constants';

const FloatingTransitionEdge = memo(
  ({
    id,
    source,
    target,
    sourceX,
    sourceY,
    targetX,
    targetY,
    sourcePosition,
    targetPosition,
    selected,
  }: EdgeProps) => {
    const edges = useEditorStore((s) => s.edges);
    const nodes = useEditorStore((s) => s.nodes);

    // Find all edges from the same source
    const edgesFromSource = edges.filter((e) => e.source === source);
    const hasMultiple = edgesFromSource.length > 1;
    const edgeIndex = edgesFromSource.findIndex((e) => e.id === id);

    // Find target transition node to get priority
    const targetNode = nodes.find((n) => n.id === target);
    const priority: number =
      targetNode?.type === NodeType.Transition
        ? ((targetNode.data as Record<string, unknown>)?.priority as number) ?? edgeIndex
        : edgeIndex;

    const [edgePath] = getBezierPath({
      sourceX,
      sourceY,
      targetX,
      targetY,
      sourcePosition,
      targetPosition,
    });

    const midX = sourceX + (targetX - sourceX) * 0.3;
    const midY = sourceY + (targetY - sourceY) * 0.3;

    return (
      <>
        <path
          d={edgePath}
          stroke={selected ? '#64748b' : '#475569'}
          strokeWidth={selected ? 2 : 1}
          fill="none"
          className="react-flow__edge-path"
        />
        {hasMultiple && (
          <EdgeLabelRenderer>
            <div
              className="pointer-events-none absolute flex h-[18px] w-[18px] items-center justify-center rounded-full bg-amber-400 text-[10px] font-bold text-slate-900"
              style={{
                transform: `translate(-50%, -50%) translate(${midX}px, ${midY}px)`,
              }}
            >
              {priority + 1}
            </div>
          </EdgeLabelRenderer>
        )}
      </>
    );
  },
);

FloatingTransitionEdge.displayName = 'FloatingTransitionEdge';

export default FloatingTransitionEdge;
