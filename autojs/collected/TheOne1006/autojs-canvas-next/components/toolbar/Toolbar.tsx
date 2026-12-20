'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import { useEditorStore } from '@/stores/editorStore';
import { useProjectStore } from '@/stores/projectStore';
import { useUiStore } from '@/stores/uiStore';
import { importFromGameConfig, importFromCanvasJson } from '@/utils/jsonImporter';
import { autoLayout } from '@/utils/layoutEngine';
import { NodeType, ActionType, DetectMethod } from '@/constants';
import Button from '@/components/common/Button';
import ExportMenu from '@/components/toolbar/ExportMenu';
import type { StateNode } from '@/types/editor';

interface ToolbarProps {
  projectId: string;
}

/**
 * Top toolbar for the editor, providing save, export, import, and layout actions.
 *
 * @description Renders a horizontal bar with project name, save status, and action
 * buttons. Handles validation before saving and delegates to utility functions for
 * export/import operations.
 *
 * @param projectId - The unique identifier of the currently loaded project.
 */
export default function Toolbar({ projectId }: ToolbarProps) {
  const router = useRouter();
  const { nodes, edges, isDirty, setNodes, setEdges, markDirty, markClean } = useEditorStore();
  const project = useProjectStore((s) => s.project);
  const loadProject = useProjectStore((s) => s.loadProject);
  const { isSaving, lastSavedAt, setSaving, setLastSavedAt } = useUiStore();
  const [saveError, setSaveError] = useState<string | null>(null);

  /**
   * Validates the current graph before saving.
   *
   * @returns An error message string if validation fails, or null if valid.
   */
  const validate = (): string | null => {
    // 0. Project name validation
    const projectName = useProjectStore.getState().project.name;
    if (!projectName.trim()) return 'Project name 不能为空';
    if (!/^[a-zA-Z0-9_]+$/.test(projectName)) return 'Project name 只允许英文、数字和下划线';

    // 1. Node name duplicate check
    const stateNodes = nodes.filter((n) => n.type === NodeType.State) as StateNode[];
    const nameCount = new Map<string, number>();
    for (const n of stateNodes) {
      const count = (nameCount.get(n.data.name) || 0) + 1;
      nameCount.set(n.data.name, count);
      if (count > 1) return `存在重复的状态节点名称: ${n.data.name}`;
    }

    // 2. Edge connection validity check
    const nodeMap = new Map(nodes.map((n) => [n.id, n]));
    for (const edge of edges) {
      if (!nodeMap.has(edge.source) || !nodeMap.has(edge.target)) {
        return '存在无效的连接（节点已被删除）';
      }
      const sourceNode = nodeMap.get(edge.source);
      const targetNode = nodeMap.get(edge.target);
      if (sourceNode?.type === targetNode?.type) {
        return '存在无效的连接（同类型节点不能直接连接）';
      }
    }

    // 3. Exactly one ERROR state required
    const errorStates = stateNodes.filter((n) => n.data.name === 'ERROR');
    if (errorStates.length === 0) return '必须存在一个 ERROR 状态节点';
    if (errorStates.length > 1) return '只能有一个 ERROR 状态节点';

    // 4. Variable reference validation
    const definedVars = Object.keys(
      useProjectStore.getState().project.vars,
    );
    const transitionNodes = nodes.filter(
      (n) => n.type === NodeType.Transition,
    );
    for (const tNode of transitionNodes) {
      const { checks, actions } = tNode.data as {
        checks: { method: string; condition?: { var: string } }[];
        actions: { type: string; var?: string }[];
      };
      for (const action of actions) {
        if (
          (action.type === ActionType.IncWith ||
            action.type === ActionType.SetWith ||
            action.type === ActionType.DecWith) &&
          action.var &&
          !definedVars.includes(action.var)
        ) {
          return `存在未定义的变量引用: ${action.var}`;
        }
      }
      for (const check of checks) {
        if (
          check.method === DetectMethod.If &&
          check.condition?.var &&
          !definedVars.includes(check.condition.var)
        ) {
          return `存在未定义的变量引用: ${check.condition.var}`;
        }
      }
    }

    return null;
  };

  /**
   * Saves the current project state to the server.
   *
   * @description Validates the graph, sends the current state via PUT, and marks
   * the store as clean only if no new edits happened during the async fetch.
   * If new edits occurred (the store reference changed), the dirty state is left
   * so the user can save again.
   */
  const handleSave = async () => {
    setSaveError(null);
    const error = validate();
    if (error) {
      setSaveError(error);
      return;
    }

    setSaving(true);
    try {
      const editorState = useEditorStore.getState();
      const projectState = useProjectStore.getState();
      const savedNodes = editorState.nodes;
      const savedEdges = editorState.edges;
      const res = await fetch(`/api/projects/${projectId}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          ...projectState.project,
          nodes: savedNodes,
          edges: savedEdges,
        }),
      });
      if (!res.ok) throw new Error(`Save failed: ${res.status}`);
      // Only mark clean if no new edits happened during the save.
      // Zustand store mutations create new array references, so if the store's
      // current nodes/edges still match what we captured, no edit occurred.
      const current = useEditorStore.getState();
      if (current.nodes === savedNodes && current.edges === savedEdges) {
        markClean();
      }
      setLastSavedAt(new Date());
    } catch (err) {
      console.error('Save error:', err);
      setSaveError('保存失败，请重试');
    } finally {
      setSaving(false);
    }
  };

  /**
   * Opens a file picker to import a JSON config and applies it to the editor.
   *
   * @description Supports two formats:
   * - *.canvas.json: Raw flow data with positions (imported directly)
   * - *.json: GameConfig business logic (auto-layout applied after import)
   */
  const handleImport = () => {
    const input = document.createElement('input');
    input.type = 'file';
    input.accept = '.json';
    input.onchange = async (e) => {
      const file = (e.target as HTMLInputElement).files?.[0];
      if (!file) return;
      const text = await file.text();

      // 检测是否为 canvas.json 格式
      let isCanvasFormat = false;
      if (file.name.endsWith('.canvas.json')) {
        isCanvasFormat = true;
      } else {
        try {
          const parsed = JSON.parse(text);
          isCanvasFormat = parsed.version === 1 && Array.isArray(parsed.nodes);
        } catch { /* not canvas format */ }
      }

      if (isCanvasFormat) {
        // Canvas 格式：直接导入，保留布局位置
        const result = importFromCanvasJson(text);
        if (result.errors.length > 0) {
          console.warn('Canvas import errors:', result.errors);
        }
        if (result.project.name) {
          loadProject({ ...project, ...result.project });
        }
        setNodes(result.nodes);
        setEdges(result.edges);
      } else {
        // GameConfig 格式：导入后自动布局
        const result = importFromGameConfig(text);
        if (result.errors.length > 0) {
          console.warn('Import errors:', result.errors);
        }
        if (result.project.name) {
          loadProject({ ...project, ...result.project });
        }
        const laidOut = autoLayout(result.nodes, result.edges);
        setNodes(laidOut);
        setEdges(result.edges);
      }
      markDirty();
    };
    input.click();
  };

  /** Applies dagre auto-layout to all nodes and marks the editor dirty. */
  const handleAutoLayout = () => {
    const laidOut = autoLayout(nodes, edges);
    setNodes(laidOut);
    markDirty();
  };

  const saveLabel = isSaving
    ? '保存中...'
    : isDirty
      ? '未保存'
      : lastSavedAt
        ? `已保存 ${lastSavedAt.toLocaleTimeString()}`
        : '';

  return (
    <div className="flex h-12 shrink-0 items-center justify-between border-b border-slate-700 bg-slate-800 px-4" data-testid="toolbar">
      <div className="flex items-center gap-3">
        <Button
          variant="default"
          className="px-2 py-1 text-sm"
          onClick={() => router.push('/')}
          data-testid="btn-back"
        >
          ← 返回
        </Button>
        <span className="text-sm font-semibold text-slate-200">AutoJS Flow Editor</span>
        <span className="text-xs text-slate-400">{project.displayName || project.name}</span>
      </div>

      <div className="flex items-center gap-2">
        {saveError && (
          <span className="text-xs text-red-400 max-w-[300px] truncate" title={saveError}>
            ⚠ {saveError}
          </span>
        )}

        {saveLabel && (
          <span
            className={`text-xs ${
              isSaving
                ? 'text-amber-400'
                : isDirty
                  ? 'text-red-400'
                  : 'text-emerald-400'
            }`}
            data-testid="save-status"
          >
            {saveLabel}
          </span>
        )}

        <Button className="px-2 py-1 text-xs" onClick={handleAutoLayout} data-testid="btn-auto-layout">
          自动布局
        </Button>
        <Button className="px-2 py-1 text-xs" onClick={handleImport}>
          导入 JSON
        </Button>
        <ExportMenu projectId={projectId} projectName={project.name || project.id || 'config'} />
        <Button
          variant="success"
          className="px-3 py-1 text-xs font-bold"
          onClick={handleSave}
          disabled={!isDirty || isSaving}
          data-testid="btn-save"
        >
          保存
        </Button>
      </div>
    </div>
  );
}
