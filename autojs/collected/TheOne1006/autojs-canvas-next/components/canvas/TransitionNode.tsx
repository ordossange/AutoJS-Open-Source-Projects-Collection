'use client';

import { memo } from 'react';
import { Handle, Position, type NodeProps } from '@xyflow/react';
import type { TransitionNode } from '@/types/editor';
import { DetectMethod } from '@/constants';

/**
 * Visual node component for transition nodes on the flow canvas.
 *
 * @description Renders a rotated square (diamond-like shape) in violet, displaying
 * the transition name, a summary of active checks, and up to two action summaries.
 * Has connection handles on left and right sides.
 */
const TransitionNodeComponent = memo(({ data, selected }: NodeProps<TransitionNode>) => {
  if (!data) return null;

  const isLocked = data.locked ?? false;
  const checkSummary = data.checks
    .filter((c) => c.method !== DetectMethod.Nothing)
    .map((c) => c.method)
    .join(', ');

  const actionSummary = (data.actions || [])
    .slice(0, 2)
    .map((a) => a.type)
    .join(', ');

  return (
    <div className={`relative h-[120px] w-[120px] ${isLocked ? 'opacity-70' : ''}`} data-testid="transition-node" data-node-name={data.name}>
      {/* Diamond shape using rotated square */}
      <div
        className={`absolute inset-0 rounded-lg border-2 bg-[#2d1f3f] transition-shadow ${
          selected
            ? 'border-violet-400 ring-2 ring-violet-400 ring-offset-2 ring-offset-slate-900 shadow-lg shadow-violet-500/30'
            : 'border-violet-600'
        }`}
        style={{ transform: 'rotate(45deg)', transformOrigin: 'center' }}
      />
      {/* Content overlay (not rotated) */}
      <div className="pointer-events-none absolute inset-0 flex flex-col items-center justify-center p-4">
        {isLocked && <span className="text-[10px] mb-0.5">🔒</span>}
        <div className="text-center text-[11px] font-bold text-violet-400">
          {data.name || 'TRANSITION'}
        </div>
        {checkSummary && (
          <div className="mt-0.5 text-center text-[8px] text-slate-400">
            {checkSummary}
          </div>
        )}
        {actionSummary && (
          <div className="mt-px text-center text-[8px] text-emerald-400">
            {actionSummary}
          </div>
        )}
      </div>
      {/* Handles */}
      <Handle
        type="target"
        position={Position.Left}
        className="!h-2 !w-2 !border-2 !border-slate-900 !bg-violet-600"
      />
      <Handle
        type="source"
        position={Position.Right}
        className="!h-2 !w-2 !border-2 !border-slate-900 !bg-violet-600"
      />
    </div>
  );
});

TransitionNodeComponent.displayName = 'TransitionNode';

export default TransitionNodeComponent;
