'use client';

import { useState, useEffect } from 'react';
import type { RetryCheckConfig, CheckConfig } from '@/types/checks';
import { DetectMethod } from '@/constants';
import InlineImageSelector from '@/components/canvas/InlineImageSelector';
import TagInput from '@/components/common/TagInput';
import VariableSelect from '@/components/common/VariableSelect';

interface CheckEditorProps {
  check: RetryCheckConfig;
  onChange: (check: RetryCheckConfig) => void;
  showRetry?: boolean;
  projectId?: string;
  refImages?: string[];
}

const inputCls =
  'w-full bg-slate-800 border border-slate-600 rounded px-1.5 py-1 text-slate-200 text-[11px] outline-none';

const labelCls = 'block text-slate-500 text-[9px] mb-0.5';

/** Methods that support interactive region selection on the image */
const INTERACTIVE_REGION_METHODS: readonly string[] = [DetectMethod.Ocr, DetectMethod.OcrConsistent, DetectMethod.Image];

export default function CheckEditor({ check, onChange, showRetry = false, projectId, refImages = [] }: CheckEditorProps) {
  const updateDetect = (updates: Partial<CheckConfig>) => {
    onChange({ ...check, ...updates } as RetryCheckConfig);
  };

  const [regexError, setRegexError] = useState<string | null>(null);

  useEffect(() => { setRegexError(null); }, [check.method]);

  const isInteractiveRegion = INTERACTIVE_REGION_METHODS.includes(check.method);
  const hasRegion = check.method === DetectMethod.Ocr || check.method === DetectMethod.OcrConsistent || check.method === DetectMethod.Image;

  return (
    <div className="flex gap-4 min-h-[400px]">
      {/* Left panel: form fields */}
      <div className="w-[340px] shrink-0 overflow-y-auto">
        {/* Method-specific fields */}
        {check.method === DetectMethod.Ocr && (
          <>
            <div className="flex gap-1.5 mb-1">
              <div className="flex-1">
                <label className={labelCls}>Region [x, y, w, h]</label>
                <div className="flex gap-0.5">
                  {(['0', '1', '2', '3'] as const).map((idx) => (
                    <input
                      key={idx}
                      type="number"
                      value={check.region[Number(idx)]}
                      onChange={(e) => {
                        const region = [...check.region] as [number, number, number, number];
                        region[Number(idx)] = Number(e.target.value);
                        updateDetect({ region });
                      }}
                      className={`${inputCls} w-1/4 text-center px-0.5 py-0.5`}
                    />
                  ))}
                </div>
              </div>
            </div>
            <div className="mb-1">
              <label className={labelCls}>Expects</label>
              <TagInput
                tags={check.expects}
                onChange={(expects) => updateDetect({ expects })}
                placeholder="输入文本后回车添加"
              />
            </div>
            <div className="mb-1">
              <label className={labelCls}>正则匹配</label>
              <input
                type="text"
                value={check.regex ?? ''}
                placeholder="输入正则表达式，如：^\d+$"
                onChange={(e) => {
                  setRegexError(null);
                  const value = e.target.value;
                  updateDetect({ regex: value || undefined });
                }}
                onBlur={(e) => {
                  const val = e.target.value;
                  if (val && val.trim()) {
                    try {
                      new RegExp(val);
                    } catch {
                      setRegexError('无效的正则表达式');
                    }
                  }
                }}
                className={inputCls}
              />
              {regexError && (
                <div className="text-red-400 text-[9px] mt-0.5">{regexError}</div>
              )}
            </div>
          </>
        )}

        {check.method === DetectMethod.OcrConsistent && (
          <>
            <div className="flex gap-1.5 mb-1">
              <div className="flex-1">
                <label className={labelCls}>Region [x, y, w, h]</label>
                <div className="flex gap-0.5">
                  {(['0', '1', '2', '3'] as const).map((idx) => (
                    <input
                      key={idx}
                      type="number"
                      value={check.region[Number(idx)]}
                      onChange={(e) => {
                        const region = [...check.region] as [number, number, number, number];
                        region[Number(idx)] = Number(e.target.value);
                        updateDetect({ region });
                      }}
                      className={`${inputCls} w-1/4 text-center px-0.5 py-0.5`}
                    />
                  ))}
                </div>
              </div>
            </div>
            <div className="mb-1">
              <label className={labelCls}>Expects</label>
              <TagInput
                tags={check.expects}
                onChange={(expects) => updateDetect({ expects })}
                placeholder="输入文本后回车添加"
              />
            </div>
            <div className="mb-1">
              <label className={labelCls}>正则匹配</label>
              <input
                type="text"
                value={check.regex ?? ''}
                placeholder="输入正则表达式，如：^\d+$"
                onChange={(e) => {
                  setRegexError(null);
                  const value = e.target.value;
                  updateDetect({ regex: value || undefined });
                }}
                onBlur={(e) => {
                  const val = e.target.value;
                  if (val && val.trim()) {
                    try {
                      new RegExp(val);
                    } catch {
                      setRegexError('无效的正则表达式');
                    }
                  }
                }}
                className={inputCls}
              />
              {regexError && (
                <div className="text-red-400 text-[9px] mt-0.5">{regexError}</div>
              )}
            </div>
            <div className="flex gap-1.5 mb-1">
              <div className="flex-1">
                <label className={labelCls}>截图间隔 (ms)</label>
                <input
                  type="number"
                  min="0"
                  value={check.consistentInterval}
                  onChange={(e) => updateDetect({ consistentInterval: Number(e.target.value) })}
                  className={inputCls}
                  placeholder="500"
                />
              </div>
              <div className="flex-1">
                <label className={labelCls}>校验次数</label>
                <input
                  type="number"
                  min="2"
                  value={check.consistentCount}
                  onChange={(e) => updateDetect({ consistentCount: Math.max(2, Number(e.target.value)) })}
                  className={inputCls}
                  placeholder="3"
                />
              </div>
            </div>
          </>
        )}

        {check.method === DetectMethod.Image && (
          <>
            <div className="flex gap-1.5 mb-1">
              <div className="flex-1">
                <label className={labelCls}>Template filename</label>
                <input
                  value={check.template}
                  onChange={(e) => updateDetect({ template: e.target.value })}
                  className={inputCls}
                  placeholder="back_btn.png"
                />
              </div>
            </div>
            <div className="flex gap-1.5 mb-1">
              <div className="flex-1">
                <label className={labelCls}>Region [x, y, w, h]</label>
                <div className="flex gap-0.5">
                  {(['0', '1', '2', '3'] as const).map((idx) => (
                    <input
                      key={idx}
                      type="number"
                      value={check.region?.[Number(idx)] ?? 0}
                      onChange={(e) => {
                        const region = [...(check.region || [0, 0, 0, 0])] as [number, number, number, number];
                        region[Number(idx)] = Number(e.target.value);
                        updateDetect({ region });
                      }}
                      className={`${inputCls} w-1/4 text-center px-0.5 py-0.5`}
                    />
                  ))}
                </div>
              </div>
            </div>
            <div className="flex gap-1.5">
              <div className="flex-1">
                <label className={labelCls}>Threshold</label>
                <input
                  type="number"
                  step="0.05"
                  min="0"
                  max="1"
                  value={check.threshold ?? 0.8}
                  onChange={(e) => updateDetect({ threshold: Number(e.target.value) })}
                  className={inputCls}
                />
              </div>
            </div>

            {/* Template Image Upload */}
            <div className="mb-1">
              <label className={labelCls}>Template Image</label>
              {check.template ? (
                <div className="flex items-center gap-2">
                  <img
                    src={`/api/projects/${projectId}/images/${check.template}`}
                    alt={check.template}
                    className="w-16 h-16 object-cover rounded border border-slate-600"
                  />
                  <div className="flex-1 min-w-0">
                    <div className="text-slate-300 text-[10px] truncate">{check.template}</div>
                    <button
                      onClick={() => updateDetect({ template: '' })}
                      className="text-red-400 text-[9px] hover:text-red-300"
                    >
                      Remove
                    </button>
                  </div>
                </div>
              ) : (
                <label className="block">
                  <div className="bg-slate-900 border border-dashed border-slate-600 rounded px-2 py-1.5 text-center cursor-pointer hover:border-slate-400 transition-colors">
                    <span className="text-slate-400 text-[10px]">+ Upload Template</span>
                  </div>
                  <input
                    type="file"
                    accept="image/*"
                    className="hidden"
                    onChange={async (e) => {
                      const file = e.target.files?.[0];
                      if (!file || !projectId) return;
                      const formData = new FormData();
                      formData.append('file', file);
                      formData.append('type', 'template');
                      const res = await fetch(`/api/projects/${projectId}/images`, {
                        method: 'POST',
                        body: formData,
                      });
                      if (res.ok) {
                        const { filename } = await res.json();
                        updateDetect({ template: filename });
                      }
                      e.target.value = '';
                    }}
                  />
                </label>
              )}
            </div>
          </>
        )}

        {check.method === DetectMethod.Color && (
          <>
            <div className="mb-1">
              <label className={labelCls}>Targets (comma-separated)</label>
              <input
                value={check.targets.join(', ')}
                onChange={(e) =>
                  updateDetect({
                    targets: e.target.value
                      .split(',')
                      .map((s) => s.trim())
                      .filter(Boolean),
                  })
                }
                className={inputCls}
                placeholder="red, green, orange"
              />
            </div>
            <div className="mb-1">
              <label className={labelCls}>Grid config</label>
              <div className="grid grid-cols-2 gap-1">
                {(
                  ['startX', 'startY', 'gapX', 'gapY', 'cols', 'rows'] as const
                ).map((key) => (
                  <div key={key}>
                    <label className="text-slate-500 text-[8px] mb-0.5 block">{key}</label>
                    <input
                      type="number"
                      value={check.grid[key] ?? ''}
                      onChange={(e) =>
                        onChange({
                          ...check,
                          grid: { ...check.grid, [key]: Number(e.target.value) },
                        } as RetryCheckConfig)
                      }
                      className={`${inputCls} px-1 py-0.5`}
                    />
                  </div>
                ))}
              </div>
            </div>
          </>
        )}

        {check.method === DetectMethod.If && (
          <div className="flex gap-1.5">
            <div className="flex-[2]">
              <label className={labelCls}>Variable</label>
              <VariableSelect
                value={check.condition.var}
                onChange={(v) =>
                  onChange({
                    ...check,
                    condition: { ...check.condition, var: v },
                  } as RetryCheckConfig)
                }
                className={inputCls}
              />
            </div>
            <div className="flex-1">
              <label className={labelCls}>Operator</label>
              <select
                value={check.condition.op}
                onChange={(e) =>
                  onChange({
                    ...check,
                    condition: { ...check.condition, op: e.target.value as '==' | '!=' | '>' | '>=' | '<' | '<=' },
                  } as RetryCheckConfig)
                }
                className={`${inputCls} px-1 py-0.5`}
              >
                {['==', '!=', '>', '>=', '<', '<='].map((op) => (
                  <option key={op} value={op}>
                    {op}
                  </option>
                ))}
              </select>
            </div>
            <div className="flex-1">
              <label className={labelCls}>Value</label>
              <input
                type="number"
                value={check.condition.value}
                onChange={(e) =>
                  onChange({
                    ...check,
                    condition: { ...check.condition, value: Number(e.target.value) },
                  } as RetryCheckConfig)
                }
                className={inputCls}
              />
            </div>
          </div>
        )}

        {check.method === DetectMethod.CheckPackage && (
          <div>
            <label className={labelCls}>Package name</label>
            <input
              value={check.packageName}
              onChange={(e) =>
                onChange({ ...check, packageName: e.target.value } as RetryCheckConfig)
              }
              className={inputCls}
              placeholder="com.example.app"
            />
          </div>
        )}

        {check.method === DetectMethod.Nothing && (
          <div className="text-slate-600 text-[10px] italic">
            Always passes, no config needed
          </div>
        )}

        {/* Retry fields for entry checks */}
        {showRetry && (
          <div className="mt-1.5 pt-1.5 border-t border-slate-800">
            <div className="text-slate-500 text-[9px] uppercase mb-1">
              Retry parameters
            </div>
            <div className="flex gap-1">
              <div className="flex-1">
                <label className={labelCls}>Delay (ms)</label>
                <input
                  type="number"
                  value={check.delay ?? 1000}
                  onChange={(e) => onChange({ ...check, delay: Number(e.target.value) })}
                  className={`${inputCls} px-1 py-0.5`}
                />
              </div>
              <div className="flex-1">
                <label className={labelCls}>Retry interval (ms)</label>
                <input
                  type="number"
                  value={check.retryInterval ?? 2000}
                  onChange={(e) =>
                    onChange({ ...check, retryInterval: Number(e.target.value) })
                  }
                  className={`${inputCls} px-1 py-0.5`}
                />
              </div>
              <div className="flex-1">
                <label className={labelCls}>Max retries</label>
                <input
                  type="number"
                  value={check.maxRetry ?? 5}
                  onChange={(e) =>
                    onChange({ ...check, maxRetry: Number(e.target.value) })
                  }
                  className={`${inputCls} px-1 py-0.5`}
                />
              </div>
            </div>
          </div>
        )}
      </div>

      {/* Right panel: image selector */}
      {projectId && refImages.length > 0 && (
        <div className="flex-1 min-w-0 border-l border-slate-700 pl-4">
          <InlineImageSelector
            projectId={projectId}
            refImages={refImages}
            mode="region"
            region={hasRegion ? (check.region ?? null) : null}
            onRegionChange={hasRegion ? (r) => updateDetect({ region: r }) : undefined}
            readOnly={!isInteractiveRegion}
          />
        </div>
      )}
    </div>
  );
}
