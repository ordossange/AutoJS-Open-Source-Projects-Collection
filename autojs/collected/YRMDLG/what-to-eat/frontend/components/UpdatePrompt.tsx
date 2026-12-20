'use client';

import { RefreshCw, X } from 'lucide-react';

import Button from '@/components/ui/Button';

interface UpdatePromptProps {
  updating: boolean;
  onUpdate: () => void;
  onDismiss: () => void;
}

export default function UpdatePrompt({ updating, onUpdate, onDismiss }: UpdatePromptProps) {
  return (
    <div
      role="status"
      aria-live="polite"
      className="fixed inset-x-0 bottom-[calc(4.5rem+env(safe-area-inset-bottom))] z-50 border-y border-border bg-surface shadow-panel"
    >
      <div className="mx-auto flex min-h-14 w-full max-w-3xl items-center gap-3 px-4 py-2 sm:px-6">
        <p className="min-w-0 flex-1 text-sm font-semibold">有新版本可用</p>
        <Button size="sm" disabled={updating} onClick={onUpdate}>
          <RefreshCw aria-hidden="true" className={`h-4 w-4 ${updating ? 'animate-spin motion-reduce:animate-none' : ''}`} />
          {updating ? '正在更新' : '立即更新'}
        </Button>
        <Button
          variant="ghost"
          size="icon"
          disabled={updating}
          title="稍后更新"
          aria-label="稍后更新"
          onClick={onDismiss}
        >
          <X aria-hidden="true" className="h-5 w-5" />
        </Button>
      </div>
    </div>
  );
}
