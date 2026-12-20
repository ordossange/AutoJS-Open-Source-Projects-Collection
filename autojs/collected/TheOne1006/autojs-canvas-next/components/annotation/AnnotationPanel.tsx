'use client';

import AnnotationTools from './AnnotationTools';
import ScreenshotCanvas from './ScreenshotCanvas';
import AnnotationList from './AnnotationList';
import { useAnnotationStore } from '@/stores/annotationStore';

interface AnnotationPanelProps {
  projectId: string;
  onClose: () => void;
}

export default function AnnotationPanel({ projectId, onClose }: AnnotationPanelProps) {
  const { addScreenshot } = useAnnotationStore();

  const handleUpload = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (!file) return;

    const reader = new FileReader();
    reader.onload = (ev) => {
      const img = new Image();
      img.onload = () => {
        addScreenshot({
          id: `ss-${Date.now()}`,
          name: file.name,
          dataUrl: ev.target?.result as string,
          width: img.width,
          height: img.height,
          annotations: [],
        });
      };
      img.src = ev.target?.result as string;
    };
    reader.readAsDataURL(file);
  };

  return (
    <div className="fixed inset-0 bg-slate-900/90 z-50 flex flex-col">
      <div className="flex items-center justify-between px-4 py-2 bg-slate-800 border-b border-slate-700">
        <AnnotationTools />
        <div className="flex gap-2">
          <label className="bg-slate-700 border border-slate-600 rounded px-3 py-1.5 text-slate-200 cursor-pointer text-[11px]">
            上传截图
            <input type="file" accept="image/*" onChange={handleUpload} className="hidden" />
          </label>
          <button
            onClick={onClose}
            className="bg-slate-700 border border-slate-600 rounded px-3 py-1.5 text-slate-200 cursor-pointer text-[11px]"
          >
            关闭
          </button>
        </div>
      </div>

      <div className="flex-1 flex overflow-hidden">
        <div className="flex-1 flex items-center justify-center">
          <ScreenshotCanvas />
        </div>
        <AnnotationList />
      </div>
    </div>
  );
}
