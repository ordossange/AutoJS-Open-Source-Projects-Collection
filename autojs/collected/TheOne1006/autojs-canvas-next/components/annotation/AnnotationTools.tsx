'use client';

import { useAnnotationStore } from '@/stores/annotationStore';

const tools = [
  { id: 'select', label: '选择', icon: '🖱' },
  { id: 'region', label: '画框', icon: '▭' },
  { id: 'click', label: '标点', icon: '⊙' },
  { id: 'swipe', label: '画线', icon: '↗' },
] as const;

export default function AnnotationTools() {
  const { activeTool, setActiveTool } = useAnnotationStore();

  return (
    <div className="flex gap-1">
      {tools.map((tool) => (
        <button
          key={tool.id}
          onClick={() => setActiveTool(tool.id)}
          className={`rounded px-2.5 py-1.5 text-[11px] cursor-pointer border-none ${
            activeTool === tool.id
              ? 'bg-sky-400 text-slate-900 font-bold'
              : 'bg-slate-700 text-slate-400 font-normal'
          }`}
        >
          {tool.icon} {tool.label}
        </button>
      ))}
    </div>
  );
}
