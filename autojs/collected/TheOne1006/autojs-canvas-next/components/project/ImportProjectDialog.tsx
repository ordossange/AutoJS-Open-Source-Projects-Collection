'use client';

import { useState, FormEvent, useRef } from 'react';
import Modal from '@/components/common/Modal';
import Button from '@/components/common/Button';

interface ImportProjectDialogProps {
  onClose: () => void;
  onImport: (file: File) => void;
}

export default function ImportProjectDialog({ onClose, onImport }: ImportProjectDialogProps) {
  const [file, setFile] = useState<File | null>(null);
  const inputRef = useRef<HTMLInputElement>(null);

  const handleSubmit = (e: FormEvent) => {
    e.preventDefault();
    if (!file) return;
    onImport(file);
  };

  return (
    <Modal title="Import Project" onClose={onClose}>
      <form onSubmit={handleSubmit} className="flex flex-col gap-4">
        <div
          className="border-2 border-dashed border-slate-600 rounded-xl p-8 text-center hover:border-slate-400 transition-colors cursor-pointer"
          onClick={() => inputRef.current?.click()}
        >
          <input
            ref={inputRef}
            type="file"
            accept=".zip"
            onChange={(e) => setFile(e.target.files?.[0] ?? null)}
            className="hidden"
          />
          {file ? (
            <p className="text-slate-200 text-sm">{file.name}</p>
          ) : (
            <p className="text-slate-400 text-sm">
              Click to select a <span className="text-slate-200">.zip</span> file
            </p>
          )}
        </div>
        <div className="flex justify-end gap-2 pt-2">
          <Button type="button" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" variant="success" disabled={!file}>
            Import
          </Button>
        </div>
      </form>
    </Modal>
  );
}
