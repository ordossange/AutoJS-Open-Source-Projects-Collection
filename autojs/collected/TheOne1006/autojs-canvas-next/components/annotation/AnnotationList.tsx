'use client';

import { useAnnotationStore } from '@/stores/annotationStore';
import { AnnotationType } from '@/constants';

export default function AnnotationList() {
  const { screenshots, activeScreenshotId, setActiveScreenshot, removeScreenshot } = useAnnotationStore();
  const active = screenshots.find((s) => s.id === activeScreenshotId);

  return (
    <div className="w-[180px] p-3 overflow-y-auto">
      <div className="text-slate-400 text-[10px] uppercase mb-2">
        截图列表
      </div>
      {screenshots.map((ss) => (
        <div
          key={ss.id}
          onClick={() => setActiveScreenshot(ss.id)}
          className={`rounded-md p-2 mb-1.5 cursor-pointer border ${
            ss.id === activeScreenshotId
              ? 'bg-blue-950 border-sky-400'
              : 'bg-slate-800 border-slate-700'
          }`}
        >
          <div className="flex justify-between items-center">
            <span className="text-slate-200 text-[10px]">{ss.name}</span>
            <button
              onClick={(e) => { e.stopPropagation(); removeScreenshot(ss.id); }}
              className="bg-none border-none text-red-400 cursor-pointer text-[9px]"
            >
              ✕
            </button>
          </div>
          <div className="text-slate-500 text-[9px] mt-0.5">
            {ss.annotations.length} 标注
          </div>
        </div>
      ))}
      {active && (
        <>
          <div className="text-slate-400 text-[10px] uppercase mt-3 mb-1.5">
            标注列表
          </div>
          {active.annotations.map((ann) => (
            <div
              key={ann.id}
              className="bg-slate-800 rounded p-1.5 mb-1 text-[10px]"
            >
              <span
                className={
                  ann.type === AnnotationType.Region
                    ? 'text-violet-400'
                    : ann.type === AnnotationType.Click
                      ? 'text-emerald-400'
                      : 'text-amber-400'
                }
              >
                {ann.type === AnnotationType.Region ? '▭' : ann.type === AnnotationType.Click ? '⊙' : '↗'} {ann.type}
              </span>
              <span className="text-slate-500 ml-1.5">
                {ann.type === AnnotationType.Region && `[${ann.x},${ann.y},${ann.w},${ann.h}]`}
                {ann.type === AnnotationType.Click && `(${ann.x},${ann.y})`}
                {ann.type === AnnotationType.Swipe && `(${ann.fromX},${ann.fromY})→(${ann.toX},${ann.toY})`}
              </span>
            </div>
          ))}
        </>
      )}
    </div>
  );
}
