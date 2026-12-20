'use client';

import { use, useEffect } from 'react';
import { ReactFlowProvider } from '@xyflow/react';
import { useEditorStore } from '@/stores/editorStore';
import { useProjectStore } from '@/stores/projectStore';
import Toolbar from '@/components/toolbar/Toolbar';
import NodePanel from '@/components/canvas/NodePanel';
import FlowCanvas from '@/components/canvas/FlowCanvas';
import PropertyPanel from '@/components/properties/PropertyPanel';

export default function EditorPage({ params }: { params: Promise<{ id: string }> }) {
  const { id } = use(params);

  const { markClean, setNodes, setEdges } = useEditorStore();
  const { project, loadProject } = useProjectStore();

  // Warn before leaving with unsaved changes
  useEffect(() => {
    const handleBeforeUnload = (e: BeforeUnloadEvent) => {
      if (useEditorStore.getState().isDirty) {
        e.preventDefault();
      }
    };
    window.addEventListener('beforeunload', handleBeforeUnload);
    return () => window.removeEventListener('beforeunload', handleBeforeUnload);
  }, []);

  // Load project data from API on mount
  useEffect(() => {
    const controller = new AbortController();
    fetch(`/api/projects/${id}`, { signal: controller.signal })
      .then((res) => res.json())
      .then((data) => {
        loadProject({
          id: data.id ?? id,
          name: data.name ?? '新项目',
          displayName: data.displayName ?? data.name ?? '新项目',
          desc: data.desc ?? '',
          app: data.app ?? {},
          notify: data.notify ?? {},
          vars: data.vars ?? {},
        });
        if (data.nodes) setNodes(data.nodes);
        if (data.edges) setEdges(data.edges);
        markClean();
      })
      .catch((err) => {
        if (err.name !== 'AbortError') console.error('Failed to load project:', err);
      });
    return () => controller.abort();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [id]);

  return (
    <ReactFlowProvider>
      <div className="flex h-screen flex-col bg-slate-900 text-slate-100">
        <Toolbar projectId={id} />
        <div className="flex flex-1 overflow-hidden">
          {/* Left sidebar — Node panel */}
          <div className="w-56 shrink-0 border-r border-slate-700 bg-slate-800">
            <NodePanel />
          </div>

          {/* Center — Canvas */}
          <div className="relative flex-1">
            <FlowCanvas />
          </div>

          {/* Right sidebar — Property panel */}
          <div className="w-80 shrink-0 border-l border-slate-700 bg-slate-800 overflow-y-auto">
            <PropertyPanel />
          </div>
        </div>
      </div>
    </ReactFlowProvider>
  );
}
