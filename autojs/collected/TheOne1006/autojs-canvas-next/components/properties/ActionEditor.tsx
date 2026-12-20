'use client';

import InlineImageSelector from '@/components/canvas/InlineImageSelector';
import { ActionType } from '@/constants';
import type { GameAction } from '@/types';
import VariableSelect from '@/components/common/VariableSelect';

const inputCls =
  'w-full bg-slate-800 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none';

const labelCls = 'block text-slate-500 text-[9px] mb-0.5';

interface ActionEditorProps {
  action: GameAction;
  onChange: (action: GameAction) => void;
  projectId?: string;
  refImages?: string[];
}

export default function ActionEditor({ action, onChange, projectId, refImages = [] }: ActionEditorProps) {
  const isInteractiveClick = action.type === ActionType.Click;

  return (
    <div className="flex gap-4 min-h-[400px]">
      {/* Left panel: form fields */}
      <div className="w-[340px] shrink-0 overflow-y-auto">
        {action.type === ActionType.Click && (
          <div className="flex gap-1.5">
            <div className="flex-1">
              <label className={labelCls}>X</label>
              <input
                type="number"
                value={action.x}
                onChange={(e) => onChange({ ...action, x: Number(e.target.value) })}
                className={inputCls}
              />
            </div>
            <div className="flex-1">
              <label className={labelCls}>Y</label>
              <input
                type="number"
                value={action.y}
                onChange={(e) => onChange({ ...action, y: Number(e.target.value) })}
                className={inputCls}
              />
            </div>
          </div>
        )}

        {action.type === ActionType.Swipe && (
          <>
            <div className="flex gap-1.5 mb-1">
              <div className="flex-1">
                <label className={labelCls}>From X</label>
                <input
                  type="number"
                  value={action.from[0]}
                  onChange={(e) =>
                    onChange({ ...action, from: [Number(e.target.value), action.from[1]] })
                  }
                  className={inputCls}
                />
              </div>
              <div className="flex-1">
                <label className={labelCls}>From Y</label>
                <input
                  type="number"
                  value={action.from[1]}
                  onChange={(e) =>
                    onChange({ ...action, from: [action.from[0], Number(e.target.value)] })
                  }
                  className={inputCls}
                />
              </div>
            </div>
            <div className="flex gap-1.5">
              <div className="flex-1">
                <label className={labelCls}>To X</label>
                <input
                  type="number"
                  value={action.to[0]}
                  onChange={(e) =>
                    onChange({ ...action, to: [Number(e.target.value), action.to[1]] })
                  }
                  className={inputCls}
                />
              </div>
              <div className="flex-1">
                <label className={labelCls}>To Y</label>
                <input
                  type="number"
                  value={action.to[1]}
                  onChange={(e) =>
                    onChange({ ...action, to: [action.to[0], Number(e.target.value)] })
                  }
                  className={inputCls}
                />
              </div>
            </div>
            <div className="mt-1">
              <label className={labelCls}>Duration (ms)</label>
              <input
                type="number"
                value={action.duration ?? 300}
                onChange={(e) =>
                  onChange({ ...action, duration: Number(e.target.value) })
                }
                className={inputCls}
              />
            </div>
          </>
        )}

        {action.type === ActionType.Wait && (
          <div>
            <label className={labelCls}>Wait time (ms)</label>
            <input
              type="number"
              value={action.ms}
              onChange={(e) => onChange({ ...action, ms: Number(e.target.value) })}
              className={inputCls}
            />
          </div>
        )}

        {action.type === ActionType.Screenshot && (
          <div>
            <label className={labelCls}>Delay (ms)</label>
            <input
              type="number"
              value={action.delay ?? 0}
              onChange={(e) =>
                onChange({ ...action, delay: Number(e.target.value) })
              }
              className={inputCls}
            />
          </div>
        )}

        {(action.type === ActionType.IncWith ||
          action.type === ActionType.SetWith ||
          action.type === ActionType.DecWith) && (
          <div className="flex gap-1.5">
            <div className="flex-[2]">
              <label className={labelCls}>Variable</label>
              <VariableSelect
                value={action.var}
                onChange={(v) => onChange({ ...action, var: v })}
                className={inputCls}
              />
            </div>
            <div className="flex-1">
              <label className={labelCls}>Value</label>
              <input
                type="number"
                value={action.value ?? (action.type === ActionType.SetWith ? 0 : 1)}
                onChange={(e) =>
                  onChange({ ...action, value: Number(e.target.value) })
                }
                className={inputCls}
              />
            </div>
          </div>
        )}

        {action.type === ActionType.LaunchApp && (
          <div>
            <label className={labelCls}>Package name</label>
            <input
              value={action.packageName}
              onChange={(e) =>
                onChange({ ...action, packageName: e.target.value })
              }
              className={inputCls}
              placeholder="com.example.app"
            />
          </div>
        )}

        {action.type === ActionType.Notify && (
          <>
            <div className="mb-1">
              <label className={labelCls}>Message</label>
              <input
                value={action.message}
                onChange={(e) =>
                  onChange({ ...action, message: e.target.value })
                }
                className={inputCls}
              />
            </div>
            <label className="flex items-center gap-1.5 cursor-pointer">
              <input
                type="checkbox"
                checked={action.remote ?? false}
                onChange={(e) =>
                  onChange({ ...action, remote: e.target.checked })
                }
              />
              <span className="text-slate-400 text-[10px]">Remote push</span>
            </label>
          </>
        )}

        {/* Description field for all actions */}
        <div className="mt-1">
          <label className={labelCls}>Description</label>
          <input
            value={action.desc ?? ''}
            onChange={(e) => onChange({ ...action, desc: e.target.value })}
            className={inputCls}
            placeholder="Optional description"
          />
        </div>
      </div>

      {/* Right panel: image selector */}
      {projectId && refImages.length > 0 && (
        <div className="flex-1 min-w-0 border-l border-slate-700 pl-4">
          <InlineImageSelector
            projectId={projectId}
            refImages={refImages}
            mode="click"
            point={isInteractiveClick ? { x: action.x, y: action.y } : null}
            onPointChange={isInteractiveClick ? (p) => onChange({ ...action, x: p.x, y: p.y }) : undefined}
            readOnly={!isInteractiveClick}
          />
        </div>
      )}
    </div>
  );
}
