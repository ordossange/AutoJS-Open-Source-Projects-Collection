'use client';

import { useState } from 'react';
import { useEditorStore } from '@/stores/editorStore';
import { useProjectStore } from '@/stores/projectStore';
import { NodeType, DetectMethod, ActionType } from '@/constants';
import type { TransitionNode, StateNode } from '@/types/editor';
import type { CheckConfig, GameAction } from '@/types';
import { checkSummary } from '@/utils/checkSummary';
import CheckEditor from './CheckEditor';
import ActionEditor from './ActionEditor';
import Modal from '@/components/common/Modal';
import Button from '@/components/common/Button';

const checkMethods = [
  { value: DetectMethod.Ocr, label: 'OCR text recognition' },
  { value: DetectMethod.OcrConsistent, label: 'OCR consistency check' },
  { value: DetectMethod.Image, label: 'Image template match' },
  { value: DetectMethod.Color, label: 'Color grid sampling' },
  { value: DetectMethod.If, label: 'Variable condition' },
  { value: DetectMethod.Nothing, label: 'Always pass' },
  { value: DetectMethod.CheckPackage, label: 'App check' },
];

const actionTypes = [
  { value: ActionType.Click, label: 'Click' },
  { value: ActionType.Swipe, label: 'Swipe' },
  { value: ActionType.Wait, label: 'Wait' },
  { value: ActionType.Screenshot, label: 'Screenshot' },
  { value: ActionType.IncWith, label: 'Variable +' },
  { value: ActionType.SetWith, label: 'Variable =' },
  { value: ActionType.DecWith, label: 'Variable -' },
  { value: ActionType.LaunchApp, label: 'Launch app' },
  { value: ActionType.Notify, label: 'Notify' },
];

/**
 * Creates a default CheckConfig for the given detection method.
 *
 * @param method - The detection method identifier (e.g. 'ocr', 'image', 'color').
 * @returns A CheckConfig with sensible defaults for the given method.
 */
function createDefaultCheck(method: string): CheckConfig {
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
 * Creates a default GameAction for the given action method.
 *
 * @param actionMethod - The action type identifier (e.g. 'click', 'swipe', 'wait').
 * @returns A GameAction with sensible defaults for the given method.
 */
function createDefaultAction(actionMethod: string): GameAction {
  switch (actionMethod) {
    case ActionType.Click:
      return { type: ActionType.Click, x: 0, y: 0 };
    case ActionType.Swipe:
      return { type: ActionType.Swipe, from: [0, 0], to: [100, 100] };
    case ActionType.Wait:
      return { type: ActionType.Wait, ms: 1000 };
    case ActionType.Screenshot:
      return { type: ActionType.Screenshot };
    case ActionType.IncWith:
      return { type: ActionType.IncWith, var: '' };
    case ActionType.SetWith:
      return { type: ActionType.SetWith, var: '' };
    case ActionType.DecWith:
      return { type: ActionType.DecWith, var: '' };
    case ActionType.LaunchApp:
      return { type: ActionType.LaunchApp, packageName: '' };
    case ActionType.Notify:
      return { type: ActionType.Notify, message: '' };
    default:
      return { type: ActionType.Wait, ms: 1000 };
  }
}

/**
 * Generates a short human-readable summary for a GameAction.
 *
 * @param action - The action configuration to summarize.
 * @returns A concise string representation of the action.
 */
function actionSummary(action: GameAction): string {
  const t = action.type;
  if (t === ActionType.Click) return `click(${action.x}, ${action.y})`;
  if (t === ActionType.Swipe)
    return `swipe(${action.from.join(',')}) -> (${action.to.join(',')})`;
  if (t === ActionType.Wait) return `wait ${action.ms}ms`;
  if (t === ActionType.Screenshot) return 'screenshot';
  if (t === ActionType.IncWith) return `${action.var} += ${action.value ?? 1}`;
  if (t === ActionType.SetWith) return `${action.var} = ${action.value ?? 0}`;
  if (t === ActionType.DecWith) return `${action.var} -= ${action.value ?? 1}`;
  if (t === ActionType.LaunchApp) return `launch ${action.packageName || '...'}`;
  if (t === ActionType.Notify)
    return `notify: ${(action.message || '...').slice(0, 20)}`;
  return t;
}

/**
 * Property panel for editing the selected transition node.
 *
 * @description Displays fields for the transition's name, priority, checks, and
 * actions. Shows inherited reference images from the parent state node and
 * includes modals for editing individual checks and actions.
 */
export default function TransitionNodeProperties() {
  const {
    selectedNodeId,
    nodes,
    edges,
    updateTransitionNodeData,
    addTransitionCheck,
    updateTransitionCheck,
    removeTransitionCheck,
    moveTransitionCheck,
    addAction,
    updateAction,
    removeAction,
    moveAction,
    deleteNode,
  } = useEditorStore();

  const project = useProjectStore((s) => s.project);

  const [editingCheckIndex, setEditingCheckIndex] = useState<number | null>(null);
  const [editingActionIndex, setEditingActionIndex] = useState<number | null>(null);
  const [editingCheckDraft, setEditingCheckDraft] = useState<CheckConfig | null>(null);
  const [editingActionDraft, setEditingActionDraft] = useState<GameAction | null>(null);

  const node = nodes.find(
    (n) => n.id === selectedNodeId,
  ) as TransitionNode | undefined;
  if (!node || node.type !== NodeType.Transition) return null;

  const { data } = node;

  // Find the parent state node's refImages (incoming edge source)
  const incomingEdge = edges.find((e) => e.target === node.id);
  const parentNode = incomingEdge
    ? (nodes.find((n) => n.id === incomingEdge.source) as StateNode | undefined)
    : undefined;
  const parentRefImages = parentNode?.data.refImages ?? [];

  return (
    <div className="p-3" data-testid="transition-properties">
      {/* Header */}
      <div className="flex justify-between items-center mb-3">
        <div className="text-violet-400 font-bold text-[13px]">
          Transition Properties
        </div>
        <Button variant="danger" className="py-1 px-2 text-[10px]" onClick={() => deleteNode(node.id)}>
          Delete
        </Button>
      </div>

      {/* Name */}
      <div className="mb-3">
        <label className="block text-slate-500 text-[10px] uppercase mb-1">
          Name
        </label>
        <input
          value={data.name}
          onChange={(e) =>
            updateTransitionNodeData(node.id, { name: e.target.value })
          }
          className="w-full bg-slate-900 border border-slate-600 rounded px-2 py-1.5 text-slate-200 text-xs outline-none"
          data-testid="input-transition-name"
        />
      </div>

      {/* Priority */}
      <div className="mb-3">
        <label className="block text-slate-500 text-[10px] uppercase mb-1">
          Priority
        </label>
        <input
          type="number"
          value={data.priority}
          onChange={(e) =>
            updateTransitionNodeData(node.id, {
              priority: parseInt(e.target.value) || 0,
            })
          }
          className="w-full bg-slate-900 border border-slate-600 rounded px-2 py-1.5 text-slate-200 text-xs outline-none"
        />
      </div>

      {/* Inherited Ref Images Preview */}
      {parentRefImages.length > 0 && (
        <div className="mb-3">
          <div className="text-slate-500 text-[10px] uppercase mb-1.5">
            Inherited Ref Images
          </div>
          <div className="flex flex-wrap gap-1.5 mb-1">
            {parentRefImages.map((filename) => (
              <div key={filename}>
                <img
                  src={`/api/projects/${project.id}/images/${filename}`}
                  alt={filename}
                  className="w-12 h-12 object-cover rounded border border-slate-600"
                />
              </div>
            ))}
          </div>
          <div className="text-slate-600 text-[9px] italic">
            (from: {parentNode?.data.name ?? 'unknown'})
          </div>
        </div>
      )}

      {/* Checks */}
      <div className="mb-3">
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">
          Checks (all must pass)
        </div>
        {data.checks.map((check, i) => (
          <div
            key={i}
            onClick={() => {
              setEditingCheckIndex(i);
              setEditingCheckDraft({ ...data.checks[i] });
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
                  moveTransitionCheck(node.id, i, i - 1);
                }}
                disabled={i === 0}
                className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
              >
                ▲
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  moveTransitionCheck(node.id, i, i + 1);
                }}
                disabled={i === data.checks.length - 1}
                className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
              >
                ▼
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  removeTransitionCheck(node.id, i);
                }}
                className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
              >
                x
              </button>
            </div>
          </div>
        ))}
        <button
          onClick={() => addTransitionCheck(node.id, { method: DetectMethod.Nothing })}
          className="w-full bg-violet-900/30 border border-violet-500 rounded py-1 text-violet-400 cursor-pointer text-[10px]"
          data-testid="btn-add-check"
        >
          + Add Check
        </button>
      </div>

      {/* Actions */}
      <div className="mb-3">
        <div className="text-slate-500 text-[10px] uppercase mb-1.5">
          Actions (executed in order)
        </div>
        {(data.actions || []).map((action, i) => (
          <div
            key={i}
            onClick={() => {
              setEditingActionIndex(i);
              setEditingActionDraft({ ...(data.actions || [])[i] });
            }}
            className="bg-slate-900 border border-slate-600 rounded-md px-2 py-1.5 mb-1 cursor-pointer flex justify-between items-center"
          >
            <div className="flex-1 min-w-0">
              <span className="text-emerald-400 text-[10px] font-bold">
                #{i + 1}{' '}
              </span>
              <span className="text-slate-400 text-[10px] overflow-hidden text-ellipsis whitespace-nowrap">
                {actionSummary(action)}
              </span>
            </div>
            <div className="flex items-center gap-0.5 shrink-0">
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  moveAction(node.id, i, i - 1);
                }}
                disabled={i === 0}
                className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
              >
                ▲
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  moveAction(node.id, i, i + 1);
                }}
                disabled={i === (data.actions || []).length - 1}
                className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
              >
                ▼
              </button>
              <button
                onClick={(e) => {
                  e.stopPropagation();
                  removeAction(node.id, i);
                }}
                className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
              >
                x
              </button>
            </div>
          </div>
        ))}
        <button
          onClick={() => addAction(node.id, { type: ActionType.Wait, ms: 1000 })}
          className="w-full bg-emerald-900/40 border border-emerald-500 rounded py-1 text-emerald-400 cursor-pointer text-[10px]"
          data-testid="btn-add-action"
        >
          + Add Action
        </button>
      </div>

      {/* Check editing modal */}
      {editingCheckIndex !== null && editingCheckDraft && (
        <Modal
          title={`Edit Check #${editingCheckIndex + 1}`}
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
            showRetry={false}
            projectId={project.id}
            refImages={parentRefImages}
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
                updateTransitionCheck(node.id, editingCheckIndex, editingCheckDraft);
              }
              setEditingCheckIndex(null);
              setEditingCheckDraft(null);
            }}>
              保存
            </Button>
          </div>
        </Modal>
      )}

      {/* Action editing modal */}
      {editingActionIndex !== null && editingActionDraft && (
        <Modal
          title={`Edit Action #${editingActionIndex + 1}`}
          onClose={() => { setEditingActionIndex(null); setEditingActionDraft(null); }}
          width={960}
        >
          <div className="mb-3">
            <label className="block text-slate-500 text-[10px] uppercase mb-1">
              Action type
            </label>
            <select
              value={editingActionDraft.type}
              onChange={(e) =>
                setEditingActionDraft(createDefaultAction(e.target.value))
              }
              className="w-full bg-slate-900 border border-slate-600 rounded px-2 py-2 text-emerald-400 text-xs outline-none"
            >
              {actionTypes.map((t) => (
                <option key={t.value} value={t.value}>
                  {t.label}
                </option>
              ))}
            </select>
          </div>
          <ActionEditor
            action={editingActionDraft}
            onChange={(updated) => setEditingActionDraft(updated)}
            projectId={project.id}
            refImages={parentRefImages}
          />
          <div className="mt-4 flex justify-between">
            <Button variant="danger" onClick={() => {
              setEditingActionIndex(null);
              setEditingActionDraft(null);
            }}>
              取消
            </Button>
            <Button variant="success" onClick={() => {
              if (editingActionDraft) {
                updateAction(node.id, editingActionIndex, editingActionDraft);
              }
              setEditingActionIndex(null);
              setEditingActionDraft(null);
            }}>
              保存
            </Button>
          </div>
        </Modal>
      )}
    </div>
  );
}
