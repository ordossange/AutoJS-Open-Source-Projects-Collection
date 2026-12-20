'use client';

import { useState, useRef, useEffect } from 'react';

interface ExportMenuProps {
  projectId: string;
  projectName: string;
}

/**
 * Split Button dropdown for export options.
 * Main button triggers full export; dropdown arrow reveals config-only export.
 */
export default function ExportMenu({ projectId, projectName }: ExportMenuProps) {
  const [open, setOpen] = useState(false);
  const menuRef = useRef<HTMLDivElement>(null);

  // Close on outside click
  useEffect(() => {
    if (!open) return;
    const handleClick = (e: MouseEvent) => {
      if (menuRef.current && !menuRef.current.contains(e.target as Node)) {
        setOpen(false);
      }
    };
    document.addEventListener('mousedown', handleClick);
    return () => document.removeEventListener('mousedown', handleClick);
  }, [open]);

  // Close on Escape
  useEffect(() => {
    if (!open) return;
    const handleKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') setOpen(false);
    };
    document.addEventListener('keydown', handleKey);
    return () => document.removeEventListener('keydown', handleKey);
  }, [open]);

  const downloadZip = async (url: string) => {
    const res = await fetch(url);
    if (!res.ok) return;
    const blob = await res.blob();
    const objectUrl = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = objectUrl;
    a.download = `${projectName || 'config'}.zip`;
    a.click();
    URL.revokeObjectURL(objectUrl);
  };

  const handleFullExport = () => {
    setOpen(false);
    downloadZip(`/api/projects/${projectId}/export`);
  };

  const handleConfigExport = () => {
    setOpen(false);
    downloadZip(`/api/projects/${projectId}/export?excludeRefImages=true`);
  };

  return (
    <div className="relative inline-flex" ref={menuRef} data-testid="export-menu">
      {/* Main button — full export */}
      <button
        className="px-4 py-2 border rounded-l-lg transition-colors bg-slate-700 border-slate-500 text-slate-200 hover:bg-slate-600 text-xs"
        onClick={handleFullExport}
        data-testid="btn-export-full"
      >
        导出
      </button>
      {/* Dropdown toggle */}
      <button
        className="px-2 py-2 border border-l-0 rounded-r-lg transition-colors bg-slate-700 border-slate-500 text-slate-200 hover:bg-slate-600 text-xs"
        onClick={() => setOpen(!open)}
        aria-label="导出选项"
        data-testid="btn-export-toggle"
      >
        ▼
      </button>

      {/* Dropdown menu */}
      {open && (
        <div className="absolute right-0 top-full mt-1 z-50 w-56 rounded-lg border border-slate-600 bg-slate-800 shadow-xl">
          <button
            className="flex w-full items-start gap-3 px-3 py-2.5 text-left text-sm text-slate-200 hover:bg-slate-700 rounded-t-lg"
            onClick={handleFullExport}
            data-testid="export-option-full"
          >
            <span className="mt-0.5 text-base">📦</span>
            <div>
              <div className="font-medium">全量导出</div>
              <div className="text-xs text-slate-400">包含所有图片文件</div>
            </div>
          </button>
          <button
            className="flex w-full items-start gap-3 px-3 py-2.5 text-left text-sm text-slate-200 hover:bg-slate-700 rounded-b-lg"
            onClick={handleConfigExport}
            data-testid="export-option-config"
          >
            <span className="mt-0.5 text-base">📄</span>
            <div>
              <div className="font-medium">配置文件导出</div>
              <div className="text-xs text-slate-400">不含参考图，体积更小</div>
            </div>
          </button>
        </div>
      )}
    </div>
  );
}
