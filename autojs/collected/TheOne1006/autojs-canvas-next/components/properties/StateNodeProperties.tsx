'use client';

import { useState, useEffect } from 'react';
import { useEditorStore } from '@/stores/editorStore';
import { useProjectStore } from '@/stores/projectStore';
import { NodeType, DetectMethod } from '@/constants';
import type { StateNode, TransitionNode } from '@/types/editor';
import type { RetryCheckConfig } from '@/types/checks';
import { checkSummary } from '@/utils/checkSummary';
import CheckEditor from './CheckEditor';
import Modal from '@/components/common/Modal';
import Button from '@/components/common/Button';
import AdbScreenshotDialog from '@/components/annotation/AdbScreenshotDialog';

const checkMethods = [
  { value: DetectMethod.Ocr, label: 'OCR text recognition' },
  { value: DetectMethod.OcrConsistent, label: 'OCR consistency check' },
  { value: DetectMethod.Image, label: 'Image template match' },
  { value: DetectMethod.Color, label: 'Color grid sampling' },
  { value: DetectMethod.If, label: 'Variable condition' },
  { value: DetectMethod.Nothing, label: 'Always pass' },
  { value: DetectMethod.CheckPackage, label: 'App check' },
];

/**
 * Creates a default RetryCheckConfig for the given detection method.
 *
 * @param method - The detection method identifier (e.g. 'ocr', 'image', 'color').
 * @returns A RetryCheckConfig with sensible defaults for the given method.
 */
function createDefaultCheck(method: string): RetryCheckConfig {
  switch (method) {
    case DetectMethod.Ocr:
      return { method: DetectMethod.Ocr, region: [0, 0, 100, 100], expects: [] };
    case DetectMethod.OcrConsistent:
      return { method: DetectMethod.OcrConsistent, region: [0, 0, 100, 100], expects: [], consistentInterval: 500, consistentCount: 3 };
    case DetectMethod.Image:
      return { method: DetectMethod.Image, template: '' };
    case DetectMethod.Color:
      return { method: DetectMethod.Color, targets: [], grid: {} };
    case DetectMethod.If:
      return { method: DetectMethod.If, condition: { var: '', op: '==', value: 0 } };
    case DetectMethod.CheckPackage:
      return { method: DetectMethod.CheckPackage, packageName: '' };
    default:
      return { method: DetectMethod.Nothing };
  }
}

/**
 * Property panel for editing the selected state node.
 *
 * @description Displays fields for the state's name, description, terminal flag,
 * and entry checks. Includes a modal for editing individual checks and lists
 * outgoing transitions for quick navigation.
 */
export default function StateNodeProperties() {
  const {
    nodes,
    edges,
    selectedNodeId,
    updateNodeData,
    addEntryCheck,
    updateEntryCheck,
    removeEntryCheck,
    moveEntryCheck,
    deleteNode,
    selectNode,
    selectEdge,
    addRefImage,
    removeRefImage,
  } = useEditorStore();

  const [editingCheckIndex, setEditingCheckIndex] = useState<number | null>(null);
  const [editingCheckDraft, setEditingCheckDraft] = useState<RetryCheckConfig | null>(null);
  const [nameError, setNameError] = useState<string | null>(null);
  const [showAdbDialog, setShowAdbDialog] = useState(false);
  const project = useProjectStore((s) => s.project);

  // Reset modal state when switching to a different node
  useEffect(() => {
    setEditingCheckIndex(null);
    setEditingCheckDraft(null);
    setNameError(null);
  }, [selectedNodeId]);

  const node = nodes.find((n) => n.id === selectedNodeId) as StateNode | undefined;

  if (!node || node.type !== NodeType.State) {
    return (
      <div className="p-4 text-slate-500 text-xs text-center mt-10">
        Click a node on the canvas to edit properties
      </div>
    );
  }

  const { data } = node;
  const stateNodes = nodes.filter((n) => n.type === NodeType.State) as StateNode[];
  const isNameDuplicate = stateNodes.some(
    (n) => n.id !== node.id && n.data.name === data.name,
  );
  const outEdges = edges
    .filter((e) => e.source === node.id)
    .sort((a, b) => {
      const aTarget = nodes.find((n) => n.id === a.target);
      const bTarget = nodes.find((n) => n.id === b.target);
      const aPriority =
        aTarget?.type === NodeType.Transition
          ? (aTarget as TransitionNode).data.priority ?? 0
          : 0;
      const bPriority =
        bTarget?.type === NodeType.Transition
          ? (bTarget as TransitionNode).data.priority ?? 0
          : 0;
      return aPriority - bPriority;
    });

  return (
    <div className="p-3" data-testid="state-properties">
      {/* Header */}
      <div className="flex justify-between items-center mb-3">
        <div className="text-sky-400 font-bold text-[13px]">Node Properties</div>
        <Button variant="danger" className="py-1 px-2 text-[10px]" onClick={() => deleteNode(node.id)}>
          Delete
        </Button>
      </div>

      {/* Name */}
      <div className="mb-3">
        <label className="block text-slate-500 text-[10px] uppercase mb-1">
          State name
        </label>
        <input
          value={data.name}
          onChange={(e) => {
            const newName = e.target.value;
            updateNodeData(node.id, { name: newName });
            const duplicate = stateNodes.some(
              (n) => n.id !== node.id && n.data.name === newName,
            );
            setNameError(duplicate ? 'Name already exists' : null);
          }}
          className={`w-full bg-slate-900 border rounded px-2 py-1.5 text-slate-200 text-xs outline-none ${
            isNameDuplicate ? 'border-red-400' : 'border-slate-600'
          }`}
          data-testid="input-state-name"
        />
        {nameError && (
          <div className="text-red-400 text-[10px] mt-1">{nameError}</div>
        )}
      </div>

      {/* Description */}
      <div className="mb-3">
        <label className="block text-slate-500 text-[10px] uppercase mb-1">
          Description
        </label>
        <input
          value={data.desc}
          onChange={(e) => updateNodeData(node.id, { desc: e.target.value })}
          className="w-full bg-slate-900 border border-slate-600 rounded px-2 py-1.5 text-slate-200 text-xs outline-none"
        />
      </div>

      {/* isTerminal toggle */}
      <div className="mb-3">
        <label className="flex items-center gap-2 cursor-pointer">
          <input
            type="checkbox"
            checked={data.isTerminal}
            onChange={(e) =>
              updateNodeData(node.id, { isTerminal: e.target.checked })
            }
            data-testid="checkbox-terminal"
          />
          <span className="text-slate-400 text-[11px]">Terminal state</span>
        </label>
      </div>

      {/* Entry Checks */}
      <div className="mb-3">
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">
          Entry Checks (all must pass)
        </div>
        {(data.entryChecks || []).map((check, i) => (
          <div
            key={i}
            onClick={() => {
              setEditingCheckIndex(i);
              setEditingCheckDraft({ ...(data.entryChecks || [])[i] });
            }}
            className="bg-slate-900 border border-slate-600 rounded-md px-2 py-1.5 mb-1 cursor-pointer flex justify-between items-center"
          >
            <div className="flex-1 min-w-0">
              <span className="text-violet-400 text-[10px] font-bold">
                #{i + 1}{' '}
              </span>
              <span className="text-slate-400 text-[10px] overflow-hidden text-ellipsis whitespace-nowrap">
                {checkSummary(check)}
              </span>
            </div>
            <div className="flex items-center gap-0.5 shrink-0">
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  moveEntryCheck(node.id, i, i - 1);
                }}
                disabled={i === 0}
                className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
              >
                ▲
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  moveEntryCheck(node.id, i, i + 1);
                }}
                disabled={i === (data.entryChecks || []).length - 1}
                className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
              >
                ▼
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  removeEntryCheck(node.id, i);
                }}
                className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
              >
                x
              </button>
            </div>
          </div>
        ))}
        <button
          onClick={() => addEntryCheck(node.id, { method: DetectMethod.Nothing })}
          className="w-full bg-emerald-900/40 border border-emerald-500 rounded py-1 text-emerald-400 cursor-pointer text-[10px]"
          data-testid="btn-add-entry-check"
        >
          + Add Entry Check
        </button>
      </div>

      {/* Transitions list */}
      <div className="mb-3">
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">
          Transitions (outgoing)
        </div>
        {outEdges.length === 0 && (
          <div className="text-slate-600 text-[10px] italic py-1.5">
            No connections yet — drag from the right handle to create
          </div>
        )}
        {outEdges.map((edge, i) => {
          const targetNode = nodes.find((n) => n.id === edge.target);
          if (targetNode?.type === NodeType.Transition) {
            const transNode = targetNode as TransitionNode;
            const isFallback =
              transNode.data.checks?.length === 1 &&
              transNode.data.checks[0]?.method === DetectMethod.Nothing;
            const transOutEdge = edges.find((e) => e.source === transNode.id);
            const finalTarget = transOutEdge
              ? nodes.find((n) => n.id === transOutEdge.target)
              : null;
            return (
              <div
                key={edge.id}
                onClick={() => selectNode(transNode.id)}
                className={`rounded-md px-2 py-1.5 mb-1 cursor-pointer border-l-[3px] ${
                  isFallback
                    ? 'bg-slate-800 border-slate-600 border-l-slate-600'
                    : 'bg-slate-900 border-violet-500/25 border-l-violet-400'
                }`}
              >
                <div className="flex justify-between items-center">
                  <span
                    className={`text-[10px] font-bold ${
                      isFallback ? 'text-slate-500' : 'text-violet-400'
                    }`}
                  >
                    {transNode.data.name}
                  </span>
                  <span className="text-amber-400 text-[9px]">#{i + 1}</span>
                </div>
                <div className="text-slate-500 text-[9px] mt-0.5">
                  {'> '}
                  {finalTarget?.data.name || transOutEdge?.target || '?'}
                  {(transNode.data.actions || []).length > 0 &&
                    ` | ${(transNode.data.actions || []).length} actions`}
                </div>
              </div>
            );
          }
          // Legacy direct edge
          return (
            <div
              key={edge.id}
              onClick={() => selectEdge(edge.id)}
              className="bg-slate-800 border border-slate-600 rounded-md px-2 py-1.5 mb-1 cursor-pointer border-l-[3px] border-l-slate-600"
            >
              <div className="flex justify-between items-center">
                <span className="text-slate-500 text-[10px] font-bold">
                  (direct edge)
                </span>
              </div>
              <div className="text-slate-500 text-[9px] mt-0.5">
                {'> '}
                {targetNode?.data.name || edge.target}
              </div>
            </div>
          );
        })}
      </div>

      {/* Reference Images */}
      <div className="mb-3">
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">参考图 (refImages)</div>
        <div className="flex flex-wrap gap-1.5 mb-2">
          {(data.refImages || []).map((filename) => (
            <div key={filename} className="relative group">
              <img
                src={`/api/projects/${project.id}/images/${filename}`}
                alt={filename}
                className="w-16 h-16 object-cover rounded border border-slate-600 cursor-pointer hover:border-slate-400"
              />
              <button
                onClick={() => removeRefImage(node.id, filename)}
                className="absolute -top-1 -right-1 w-4 h-4 bg-red-600 rounded-full text-white text-[8px] flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity"
              >
                ✕
              </button>
            </div>
          ))}
        </div>
        <label className="block">
          <div className="bg-slate-900 border border-dashed border-slate-600 rounded px-3 py-2 text-center cursor-pointer hover:border-slate-400 transition-colors">
            <span className="text-slate-400 text-[10px]">+ 上传参考图</span>
          </div>
          <input
            type="file"
            accept="image/*"
            multiple
            className="hidden"
            onChange={async (e) => {
              const files = e.target.files;
              if (!files) return;
              for (const file of files) {
                const formData = new FormData();
                formData.append('file', file);
                formData.append('type', 'refImage');
                const res = await fetch(`/api/projects/${project.id}/images`, {
                  method: 'POST',
                  body: formData,
                });
                if (res.ok) {
                  const { filename } = await res.json();
                  addRefImage(node.id, filename);
                }
              }
              e.target.value = '';
            }}
          />
        </label>
        <button
          onClick={() => setShowAdbDialog(true)}
          className="w-full mt-1.5 bg-slate-900 border border-dashed border-slate-600 rounded px-3 py-2 text-center cursor-pointer hover:border-slate-400 transition-colors"
        >
          <span className="text-slate-400 text-[10px]">📱 ADB 截图</span>
        </button>
      </div>

      {/* ADB Screenshot Dialog */}
      {showAdbDialog && project && (
        <AdbScreenshotDialog
          projectId={project.id}
          targetType="refImage"
          onClose={() => setShowAdbDialog(false)}
          onConfirm={(_imageUrl, filename) => {
            // 截图已直接存入 refImages 目录，无需二次上传
            addRefImage(node.id, filename);
          }}
        />
      )}

      {/* Check editing modal */}
      {editingCheckIndex !== null && editingCheckDraft && (
        <Modal
          title={`Edit Entry Check #${editingCheckIndex + 1}`}
          onClose={() => { setEditingCheckIndex(null); setEditingCheckDraft(null); }}
          width={960}
        >
          <div className="mb-3">
            <label className="block text-slate-500 text-[10px] uppercase mb-1">
              Detection method
            </label>
            <select
              value={editingCheckDraft.method}
              onChange={(e) =>
                setEditingCheckDraft(createDefaultCheck(e.target.value))
              }
              className="w-full bg-slate-900 border border-slate-600 rounded px-2 py-2 text-violet-400 text-xs outline-none"
            >
              {checkMethods.map((m) => (
                <option key={m.value} value={m.value}>
                  {m.label}
                </option>
              ))}
            </select>
          </div>
          <CheckEditor
            check={editingCheckDraft}
            onChange={(updated) => setEditingCheckDraft(updated)}
            showRetry={true}
            projectId={project.id}
            refImages={data.refImages || []}
          />
          <div className="mt-4 flex justify-between">
            <Button variant="danger" onClick={() => {
              setEditingCheckIndex(null);
              setEditingCheckDraft(null);
            }}>
              取消
            </Button>
            <Button variant="success" onClick={() => {
              if (editingCheckDraft) {
                updateEntryCheck(node.id, editingCheckIndex, editingCheckDraft);
              }
              setEditingCheckIndex(null);
              setEditingCheckDraft(null);
            }}>
              保存
            </Button>
          </div>
        </Modal>
      )}
    </div>
  );
}
