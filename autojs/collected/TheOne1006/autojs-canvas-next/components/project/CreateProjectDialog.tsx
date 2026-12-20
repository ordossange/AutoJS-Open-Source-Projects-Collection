'use client';

import { useState, FormEvent } from 'react';
import Modal from '@/components/common/Modal';
import Button from '@/components/common/Button';

interface CreateProjectDialogProps {
  onClose: () => void;
  onCreate: (name: string, displayName: string, desc: string) => void;
}

export default function CreateProjectDialog({ onClose, onCreate }: CreateProjectDialogProps) {
  const [name, setName] = useState('');
  const [displayName, setDisplayName] = useState('');
  const [desc, setDesc] = useState('');

  const nameError = name.trim() && !/^[a-zA-Z0-9_]+$/.test(name)
    ? 'Only letters, numbers and underscores allowed'
    : null;

  const handleSubmit = (e: FormEvent) => {
    e.preventDefault();
    if (!name.trim() || !displayName.trim()) return;
    onCreate(name.trim(), displayName.trim(), desc.trim());
  };

  return (
    <div data-testid="dialog-create-project">
    <Modal title="Create Project" onClose={onClose}>
      <form onSubmit={handleSubmit} className="flex flex-col gap-4">
        <label className="flex flex-col gap-1.5">
          <span className="text-slate-300 text-sm">
            Name <span className="text-red-400">*</span>
          </span>
          <input
            type="text"
            value={name}
            onChange={(e) => {
              // 只允许字母、数字、下划线（同步过滤，用户不会看到非法字符）
              const filtered = e.target.value.replace(/[^a-zA-Z0-9_]/g, '');
              setName(filtered);
            }}
            placeholder="Project name (英文标识)"
            autoFocus
            className="bg-slate-900 border border-slate-600 rounded-lg px-3 py-2 text-slate-200 placeholder:text-slate-500 focus:outline-none focus:border-slate-400 transition-colors"
            data-testid="input-project-name"
          />
          {nameError && (
            <span className="text-red-400 text-xs">{nameError}</span>
          )}
        </label>
        <label className="flex flex-col gap-1.5">
          <span className="text-slate-300 text-sm">
            Display Name <span className="text-red-400">*</span>
          </span>
          <input
            type="text"
            value={displayName}
            onChange={(e) => setDisplayName(e.target.value)}
            placeholder="中文展示名，如 组队试炼"
            className="bg-slate-900 border border-slate-600 rounded-lg px-3 py-2 text-slate-200 placeholder:text-slate-500 focus:outline-none focus:border-slate-400 transition-colors"
            data-testid="input-display-name"
          />
        </label>
        <label className="flex flex-col gap-1.5">
          <span className="text-slate-300 text-sm">Description</span>
          <textarea
            value={desc}
            onChange={(e) => setDesc(e.target.value)}
            placeholder="Optional description"
            rows={3}
            className="bg-slate-900 border border-slate-600 rounded-lg px-3 py-2 text-slate-200 placeholder:text-slate-500 focus:outline-none focus:border-slate-400 transition-colors resize-none"
          />
        </label>
        <div className="flex justify-end gap-2 pt-2">
          <Button type="button" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" variant="success" disabled={!name.trim() || !displayName.trim() || !!nameError} data-testid="btn-create-submit">
            Create
          </Button>
        </div>
      </form>
    </Modal>
    </div>
  );
}
