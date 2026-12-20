'use client';

import { useState, useRef, useCallback } from 'react';

interface TagInputProps {
  tags?: string[];
  onChange: (tags: string[]) => void;
  placeholder?: string;
}

export default function TagInput({ tags = [], onChange, placeholder }: TagInputProps) {
  const [inputValue, setInputValue] = useState('');
  const inputRef = useRef<HTMLInputElement>(null);

  const addTag = useCallback((tag: string) => {
    const trimmed = tag.trim();
    if (!trimmed) return;
    if (tags.includes(trimmed)) return;
    onChange([...tags, trimmed]);
    setInputValue('');
  }, [tags, onChange]);

  const removeTag = useCallback((index: number) => {
    onChange(tags.filter((_, i) => i !== index));
  }, [tags, onChange]);

  const commitPending = useCallback(() => {
    if (inputValue.trim()) {
      addTag(inputValue);
    }
  }, [inputValue, addTag]);

  const handleKeyDown = useCallback((e: React.KeyboardEvent<HTMLInputElement>) => {
    if (e.key === 'Enter' || e.key === ',') {
      e.preventDefault();
      addTag(inputValue);
    } else if (e.key === 'Backspace' && !inputValue && tags.length > 0) {
      removeTag(tags.length - 1);
    }
  }, [inputValue, tags, addTag, removeTag]);

  const handlePaste = useCallback((e: React.ClipboardEvent<HTMLInputElement>) => {
    e.preventDefault();
    const text = e.clipboardData.getData('text');
    const newTags = text
      .split(/[,;\n]+/)
      .map((s) => s.trim())
      .filter(Boolean);
    const unique = newTags.filter((t) => !tags.includes(t));
    if (unique.length > 0) {
      onChange([...tags, ...unique]);
    }
  }, [tags, onChange]);

  return (
    <div
      className="w-full bg-slate-800 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none flex flex-wrap gap-1 min-h-[26px] cursor-text"
      onClick={() => inputRef.current?.focus()}
    >
      {tags.map((tag, i) => (
        <span
          key={i}
          className="inline-flex items-center gap-0.5 bg-slate-700 border border-slate-500 rounded px-1.5 py-0.5 text-[10px]"
        >
          {tag}
          <button
            type="button"
            onClick={(e) => {
              e.stopPropagation();
              removeTag(i);
            }}
            className="text-slate-400 hover:text-red-400 ml-0.5"
          >
            ×
          </button>
        </span>
      ))}
      <input
        ref={inputRef}
        value={inputValue}
        onChange={(e) => setInputValue(e.target.value)}
        onKeyDown={handleKeyDown}
        onBlur={commitPending}
        onPaste={handlePaste}
        className="flex-1 min-w-[40px] bg-transparent outline-none text-[11px]"
        placeholder={tags.length === 0 ? placeholder : ''}
      />
    </div>
  );
}
