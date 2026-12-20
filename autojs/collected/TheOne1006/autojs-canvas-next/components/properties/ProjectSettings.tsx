'use client';

import { useState, useRef, useEffect } from 'react';
import { useProjectStore } from '@/stores/projectStore';
import Button from '@/components/common/Button';

const inputCls =
  'w-full bg-slate-900 border border-slate-600 rounded px-2 py-1.5 text-slate-200 text-xs outline-none';

const subInputCls =
  'w-full bg-slate-800 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none';

const labelCls = 'block text-slate-500 text-[10px] uppercase mb-1';

export default function ProjectSettings() {
  const { project, updateProject, updateApp, setVar, removeVar } =
    useProjectStore();

  const [isAddingVar, setIsAddingVar] = useState(false);
  const [newVarName, setNewVarName] = useState('');
  const [varError, setVarError] = useState<string | null>(null);
  const inputRef = useRef<HTMLInputElement>(null);

  useEffect(() => {
    if (isAddingVar && inputRef.current) {
      inputRef.current.focus();
    }
  }, [isAddingVar]);

  const validateVarName = (name: string) => {
    if (!name.trim()) {
      setVarError('变量名不能为空');
      return false;
    }
    if (name in project.vars) {
      setVarError(`变量名 "${name}" 已存在`);
      return false;
    }
    setVarError(null);
    return true;
  };

  const handleVarNameChange = (name: string) => {
    setNewVarName(name);
    if (name.trim()) {
      validateVarName(name);
    } else {
      setVarError(null);
    }
  };

  const confirmAddVar = () => {
    if (validateVarName(newVarName)) {
      setVar(newVarName, 0);
      setNewVarName('');
      setVarError(null);
      setIsAddingVar(false);
    }
  };

  const cancelAddVar = () => {
    setIsAddingVar(false);
    setNewVarName('');
    setVarError(null);
  };

  const isConfirmDisabled = !newVarName.trim() || !!varError;

  return (
    <div className="p-3">
      <div className="text-amber-400 font-bold text-[13px] mb-3">
        Project Settings
      </div>

      {/* Display name */}
      <div className="mb-3">
        <label className={labelCls}>Display Name</label>
        <input
          value={project.displayName}
          onChange={(e) => updateProject({ displayName: e.target.value })}
          className={inputCls}
          placeholder="中文展示名，如 组队试炼"
        />
      </div>

      {/* Project name */}
      <div className="mb-3">
        <label className={labelCls}>Project name</label>
        <input
          value={project.name}
          onChange={(e) => {
            const filtered = e.target.value.replace(/[^a-zA-Z0-9_]/g, '');
            updateProject({ name: filtered });
          }}
          className={inputCls}
          placeholder="英文标识，如 zudui_shilian"
        />
      </div>

      {/* Description */}
      <div className="mb-3">
        <label className={labelCls}>Description</label>
        <input
          value={project.desc}
          onChange={(e) => updateProject({ desc: e.target.value })}
          className={inputCls}
        />
      </div>

      {/* App info */}
      <div className="mb-3">
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">
          App info
        </div>
        <div className="bg-slate-900 border border-slate-600 rounded-md p-2">
          <div className="mb-1.5">
            <label className="block text-slate-500 text-[9px] mb-0.5">
              App name
            </label>
            <input
              value={project.app.name || ''}
              onChange={(e) => updateApp({ name: e.target.value })}
              className={subInputCls}
            />
          </div>
          <div>
            <label className="block text-slate-500 text-[9px] mb-0.5">
              Package name
            </label>
            <input
              value={project.app.packageName || ''}
              onChange={(e) => updateApp({ packageName: e.target.value })}
              className={subInputCls}
            />
          </div>
        </div>
      </div>

      {/* Variables */}
      <div>
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">
          Runtime variables
        </div>
        {Object.entries(project.vars).map(([key, value]) => (
          <div key={key} className="flex gap-1.5 mb-1">
            <input
              value={key}
              readOnly
              className="flex-1 bg-slate-900 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none"
            />
            <input
              type="number"
              value={value}
              onChange={(e) => setVar(key, Number(e.target.value))}
              className="w-[60px] bg-slate-900 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none"
            />
            <button
              onClick={() => removeVar(key)}
              className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
            >
              x
            </button>
          </div>
        ))}
        {isAddingVar && (
          <div className="flex gap-1 mb-1" data-testid="add-variable-row">
            <input
              ref={inputRef}
              value={newVarName}
              onChange={(e) => handleVarNameChange(e.target.value)}
              onKeyDown={(e) => {
                if (e.key === 'Enter') confirmAddVar();
                if (e.key === 'Escape') cancelAddVar();
              }}
              className={`flex-1 bg-slate-900 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none ${
                varError
                  ? 'border-2 border-red-500'
                  : newVarName.trim()
                    ? 'border-2 border-emerald-500'
                    : 'border border-slate-600'
              }`}
              placeholder="变量名"
              data-testid="input-variable-name"
            />
            <button
              onClick={confirmAddVar}
              disabled={isConfirmDisabled}
              className="bg-emerald-600 text-white border-none rounded px-2 py-0.5 text-[10px] cursor-pointer disabled:opacity-40 disabled:cursor-not-allowed"
              data-testid="btn-confirm-var"
            >
              ✓
            </button>
            <button
              onClick={cancelAddVar}
              className="bg-red-600 text-white border-none rounded px-2 py-0.5 text-[10px] cursor-pointer"
              data-testid="btn-cancel-var"
            >
              ✕
            </button>
          </div>
        )}
        {varError && (
          <div className="text-red-400 text-[10px] mb-1" data-testid="var-error">
            {varError}
          </div>
        )}
        <Button
          variant="default"
          className="w-full py-1.5 text-[10px] mt-1 bg-amber-900/30 border-amber-600 text-amber-400 hover:bg-amber-900/50"
          onClick={() => setIsAddingVar(true)}
          data-testid="btn-add-variable"
        >
          + Add Variable
        </Button>
      </div>
    </div>
  );
}
