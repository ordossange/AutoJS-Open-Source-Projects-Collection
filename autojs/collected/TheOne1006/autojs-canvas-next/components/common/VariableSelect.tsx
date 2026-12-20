'use client';

import { useProjectStore } from '@/stores/projectStore';

const defaultSelectCls =
  'w-full bg-slate-800 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none';

interface VariableSelectProps {
  value: string;
  onChange: (value: string) => void;
  className?: string;
  disabled?: boolean;
}

export default function VariableSelect({
  value,
  onChange,
  className = defaultSelectCls,
  disabled = false,
}: VariableSelectProps) {
  const vars = useProjectStore((s) => s.project.vars);
  const varNames = Object.keys(vars);
  const noVars = varNames.length === 0;

  return (
    <select
      value={value}
      onChange={(e) => onChange(e.target.value)}
      className={className}
      disabled={disabled || noVars}
      data-testid="select-variable"
    >
      <option value="" disabled>
        {noVars ? '请先在项目设置中添加变量' : '选择变量...'}
      </option>
      {varNames.map((name) => (
        <option key={name} value={name}>
          {name}
        </option>
      ))}
    </select>
  );
}
