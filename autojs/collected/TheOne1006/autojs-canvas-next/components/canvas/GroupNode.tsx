'use client';

import { memo, useState, useCallback } from 'react';
import { type NodeProps } from '@xyflow/react';
import type { GroupNode } from '@/types/editor';
import { useEditorStore } from '@/stores/editorStore';

/**
 * Custom group node component with editable title positioned above the group.
 *
 * @description Renders a group container with a title bar above it that can be
 * edited by double-clicking. The title sits outside the group area to avoid
 * overlapping with child nodes.
 */
const GroupNodeComponent = memo(({ id, data, selected }: NodeProps<GroupNode>) => {
  const updateGroupNodeData = useEditorStore((s) => s.updateGroupNodeData);
  const [isEditing, setIsEditing] = useState(false);
  const [editName, setEditName] = useState(data.name || '分组');
  const [editDesc, setEditDesc] = useState(data.desc || '');

  const handleDoubleClick = useCallback((e: React.MouseEvent) => {
    e.stopPropagation();
    setIsEditing(true);
    setEditName(data.name || '分组');
    setEditDesc(data.desc || '');
  }, [data.name, data.desc]);

  const handleSave = useCallback(() => {
    updateGroupNodeData(id, { name: editName, desc: editDesc });
    setIsEditing(false);
  }, [id, editName, editDesc, updateGroupNodeData]);

  const handleKeyDown = useCallback(
    (e: React.KeyboardEvent) => {
      if (e.key === 'Enter') {
        handleSave();
      } else if (e.key === 'Escape') {
        setIsEditing(false);
      }
    },
    [handleSave],
  );

  return (
    <div className="h-full w-full relative" data-testid="group-node">
      {/* Title positioned above the group area */}
      <div
        className={`absolute -top-7 left-0 right-0 flex items-center gap-2 px-2 py-1 rounded-t-md cursor-pointer ${
          selected
            ? 'bg-indigo-600/40 border border-indigo-500/60 border-b-0'
            : 'bg-indigo-900/30 border border-indigo-500/30 border-b-0'
        }`}
        onDoubleClick={handleDoubleClick}
      >
        {isEditing ? (
          <div className="nodrag flex items-center gap-2 w-full">
            <input
              type="text"
              value={editName}
              onChange={(e) => setEditName(e.target.value)}
              onKeyDown={handleKeyDown}
              onBlur={handleSave}
              className="flex-1 bg-slate-800 border border-slate-600 rounded px-2 py-0.5 text-[11px] text-indigo-300 outline-none focus:border-indigo-500 min-w-0"
              autoFocus
              onClick={(e) => e.stopPropagation()}
            />
          </div>
        ) : (
          <>
            <span className="text-[11px] font-semibold text-indigo-400 truncate">
              {data.name || '分组'}
            </span>
            {data.desc && (
              <span className="text-[9px] text-slate-500 truncate">
                {data.desc}
              </span>
            )}
          </>
        )}
      </div>

      {/* Group border */}
      <div
        className={`h-full w-full rounded-lg border-2 border-dashed ${
          selected
            ? 'border-indigo-500/60 bg-indigo-500/5'
            : 'border-indigo-500/25 bg-indigo-500/3'
        }`}
      />
    </div>
  );
});

GroupNodeComponent.displayName = 'GroupNode';

export default GroupNodeComponent;
