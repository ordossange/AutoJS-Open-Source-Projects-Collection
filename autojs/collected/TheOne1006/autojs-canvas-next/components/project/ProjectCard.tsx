'use client';

import type { ProjectIndexEntry } from '@/types/project';

interface ProjectCardProps {
  project: ProjectIndexEntry;
  onOpen: (id: string) => void;
  onDelete: (id: string) => void;
}

export default function ProjectCard({ project, onOpen, onDelete }: ProjectCardProps) {
  const formattedDate = new Date(project.updatedAt).toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
  });

  return (
    <div
      className="group bg-slate-900 border border-slate-700 rounded-xl p-5 cursor-pointer hover:border-slate-500 transition-colors flex flex-col gap-3"
      onClick={() => onOpen(project.id)}
      data-testid="project-card"
    >
      <div className="flex items-start justify-between gap-2">
        <div className="flex-1 min-w-0">
          <h3 className="text-slate-100 font-semibold text-base truncate">
            {project.displayName || project.name}
          </h3>
          <span className="text-slate-500 text-xs">{project.name}</span>
        </div>
        <button
          onClick={(e) => {
            e.stopPropagation();
            onDelete(project.id);
          }}
          className="text-slate-500 hover:text-red-400 transition-colors opacity-0 group-hover:opacity-100 shrink-0"
          aria-label="Delete project"
          data-testid="btn-delete-project"
        >
          <svg className="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"
            />
          </svg>
        </button>
      </div>
      {project.desc && (
        <p className="text-slate-400 text-sm line-clamp-2">{project.desc}</p>
      )}
      <span className="text-slate-500 text-xs mt-auto">{formattedDate}</span>
    </div>
  );
}
