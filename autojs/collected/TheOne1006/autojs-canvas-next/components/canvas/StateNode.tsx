'use client';

import { memo } from 'react';
import { Handle, Position, type NodeProps } from '@xyflow/react';
import type { StateNode } from '@/types/editor';
import { DetectMethod } from '@/constants';

/**
 * Visual node component for state nodes on the flow canvas.
 *
 * @description Renders a rounded rectangle with a color-coded header (sky for
 * normal states, red for terminal states), optional description, entry check
 * summary, and connection handles on left and right sides.
 */
const StateNodeComponent = memo(({ data, selected }: NodeProps<StateNode>) => {
  const isTerminal = data.isTerminal;
  const isLocked = data.locked ?? false;

  return (
    <div
      className={`w-[200px] overflow-hidden rounded-[10px] border-2 transition-shadow ${
        isTerminal
          ? 'border-red-400 bg-[#3d1f1f]'
          : 'border-sky-400 bg-[#1e3a5f]'
      } ${selected ? (isTerminal ? 'ring-2 ring-red-400 ring-offset-2 ring-offset-slate-900 shadow-lg shadow-red-500/30' : 'ring-2 ring-sky-400 ring-offset-2 ring-offset-slate-900 shadow-lg shadow-sky-500/30') : ''} ${isLocked ? 'opacity-70' : ''}`}
      data-testid="state-node"
      data-node-name={data.name}
    >
      {/* Header */}
      <div
        className={`flex items-center justify-between px-3 py-2 ${
          isTerminal ? 'bg-[#7a1616]' : 'bg-[#164e7a]'
        }`}
      >
        <div className="flex items-center gap-1.5">
          {isLocked && <span className="text-[10px]">🔒</span>}
          <div
            className={`text-[13px] font-bold ${
              isTerminal ? 'text-red-400' : 'text-sky-400'
            }`}
          >
            {data.name || 'UNNAMED'}
          </div>
        </div>
        <div
          className={`rounded px-1.5 py-0.5 text-[9px] ${
            isTerminal
              ? 'bg-red-400/[0.13] text-red-400'
              : 'bg-sky-400/[0.13] text-sky-400'
          }`}
        >
          {isTerminal ? 'Terminal' : 'State'}
        </div>
      </div>

      {/* Body */}
      <div className="px-3 py-2">
        {data.desc && (
          <div className="mb-1.5 text-[10px] text-slate-400">{data.desc}</div>
        )}
        {data.entryChecks.length > 0 && (
          <div className="border-t border-[#1e3a5f] pt-1.5">
            <div className="mb-1 text-[9px] uppercase text-slate-500">
              Entry Checks ({data.entryChecks.length})
            </div>
            {data.entryChecks.slice(0, 2).map((check, i) => (
              <div
                key={i}
                className="mb-[3px] rounded bg-[#0f2a4a] px-1.5 py-[3px] text-[10px]"
              >
                <span className="text-violet-400">{check.method}</span>
                {check.method === DetectMethod.Ocr && (
                  <span className="ml-1 text-[9px] text-slate-500">
                    [{check.region.join(',')}]
                  </span>
                )}
              </div>
            ))}
            {data.entryChecks.length > 2 && (
              <div className="text-[9px] text-slate-600">
                +{data.entryChecks.length - 2} more...
              </div>
            )}
          </div>
        )}
      </div>

      {/* Handles */}
      <Handle
        type="target"
        position={Position.Left}
        className={`!h-2 !w-2 !border-2 !border-slate-900 ${
          isTerminal ? '!bg-red-400' : '!bg-sky-400'
        }`}
      />
      <Handle
        type="source"
        position={Position.Right}
        className={`!h-2 !w-2 !border-2 !border-slate-900 ${
          isTerminal ? '!bg-red-400' : '!bg-sky-400'
        }`}
      />
    </div>
  );
});

StateNodeComponent.displayName = 'StateNode';

export default StateNodeComponent;
