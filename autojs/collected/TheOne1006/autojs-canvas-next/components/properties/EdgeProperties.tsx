'use client';

import { useEditorStore } from '@/stores/editorStore';
import Button from '@/components/common/Button';

export default function EdgeProperties() {
  const { edges, nodes, selectedEdgeId, deleteEdge } = useEditorStore();

  const edge = edges.find((e) => e.id === selectedEdgeId);

  if (!edge) {
    return (
      <div className="p-4 text-slate-500 text-xs text-center mt-10">
        Click an edge on the canvas to edit properties
      </div>
    );
  }

  const sourceNode = nodes.find((n) => n.id === edge.source);
  const targetNode = nodes.find((n) => n.id === edge.target);

  return (
    <div className="p-3">
      {/* Header */}
      <div className="flex justify-between items-center mb-3">
        <div className="text-violet-400 font-bold text-[13px]">Edge Properties</div>
        <Button variant="danger" className="py-1 px-2 text-[10px]" onClick={() => deleteEdge(edge.id)}>
          Delete
        </Button>
      </div>

      {/* Connection info */}
      <div className="mb-3 bg-slate-900 rounded-md p-2">
        <div className="mb-1.5">
          <span className="text-slate-500 text-[10px]">From: </span>
          <span className="text-sky-400 text-[11px] font-bold">
            {sourceNode?.data.name || edge.source}
          </span>
          <span className="text-slate-500 text-[10px] ml-1">
            ({sourceNode?.type || 'unknown'})
          </span>
        </div>
        <div>
          <span className="text-slate-500 text-[10px]">To: </span>
          <span className="text-emerald-400 text-[11px] font-bold">
            {targetNode?.data.name || edge.target}
          </span>
          <span className="text-slate-500 text-[10px] ml-1">
            ({targetNode?.type || 'unknown'})
          </span>
        </div>
      </div>

      <div className="text-slate-600 text-[10px] italic py-2">
        This is a structural connection. Edit transition properties by selecting the transition node.
      </div>
    </div>
  );
}
