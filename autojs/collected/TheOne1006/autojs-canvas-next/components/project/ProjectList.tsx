'use client';

import { useState, useEffect, useCallback } from 'react';
import { useRouter } from 'next/navigation';
import type { ProjectIndexEntry } from '@/types/project';
import Button from '@/components/common/Button';
import ProjectCard from '@/components/project/ProjectCard';
import CreateProjectDialog from '@/components/project/CreateProjectDialog';
import ImportProjectDialog from '@/components/project/ImportProjectDialog';

export default function ProjectList() {
  const router = useRouter();
  const [projects, setProjects] = useState<ProjectIndexEntry[]>([]);
  const [loading, setLoading] = useState(true);
  const [showCreate, setShowCreate] = useState(false);
  const [showImport, setShowImport] = useState(false);

  const fetchProjects = useCallback(async () => {
    setLoading(true);
    try {
      const res = await fetch('/api/projects');
      if (res.ok) {
        const data = await res.json();
        setProjects(Array.isArray(data) ? data : data.projects ?? []);
      }
    } catch {
      // silently handle
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    fetchProjects();
  }, [fetchProjects]);

  const handleCreate = async (name: string, displayName: string, desc: string) => {
    try {
      const res = await fetch('/api/projects', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ name, displayName, desc }),
      });
      if (res.ok) {
        setShowCreate(false);
        await fetchProjects();
      }
    } catch {
      // silently handle
    }
  };

  const handleDelete = async (id: string) => {
    try {
      const res = await fetch(`/api/projects/${id}`, { method: 'DELETE' });
      if (res.ok) {
        await fetchProjects();
      }
    } catch {
      // silently handle
    }
  };

  const handleImport = async (file: File) => {
    try {
      const formData = new FormData();
      formData.append('file', file);
      const res = await fetch('/api/projects/import', {
        method: 'POST',
        body: formData,
      });
      if (res.ok) {
        setShowImport(false);
        await fetchProjects();
      }
    } catch {
      // silently handle
    }
  };

  const handleOpen = (id: string) => {
    router.push(`/projects/${id}`);
  };

  return (
    <div className="min-h-screen bg-slate-950 text-slate-200">
      <div className="max-w-5xl mx-auto px-6 py-10">
        {/* Header */}
        <div className="flex items-center justify-between mb-8">
          <h1 className="text-2xl font-bold text-slate-100">Projects</h1>
          <div className="flex gap-3">
            <Button onClick={() => setShowImport(true)}>Import</Button>
            <Button variant="success" onClick={() => setShowCreate(true)} data-testid="btn-new-project">
              New Project
            </Button>
          </div>
        </div>

        {/* Content */}
        {loading ? (
          <div className="text-center text-slate-500 py-20">Loading...</div>
        ) : projects.length === 0 ? (
          <div className="text-center text-slate-500 py-20" data-testid="empty-state">
            <p className="text-lg mb-2">No projects yet</p>
            <p className="text-sm">
              Create a new project or import an existing one to get started.
            </p>
          </div>
        ) : (
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4" data-testid="project-grid">
            {projects.map((project) => (
              <ProjectCard
                key={project.id}
                project={project}
                onOpen={handleOpen}
                onDelete={handleDelete}
              />
            ))}
          </div>
        )}
      </div>

      {/* Dialogs */}
      {showCreate && (
        <CreateProjectDialog
          onClose={() => setShowCreate(false)}
          onCreate={handleCreate}
        />
      )}
      {showImport && (
        <ImportProjectDialog
          onClose={() => setShowImport(false)}
          onImport={handleImport}
        />
      )}
    </div>
  );
}
