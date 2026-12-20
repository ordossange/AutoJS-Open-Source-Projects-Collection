'use client';

import { useState } from 'react';
import { useReactFlow } from '@xyflow/react';
import { useEditorStore } from '@/stores/editorStore';
import { NodeType, DetectMethod, ActionType } from '@/constants';

const nodeItems = [
  { method: NodeType.State, label: 'State 状态', color: 'text-sky-400', icon: '⬜' },
  { method: NodeType.Transition, label: 'Transition 转换', color: 'text-violet-400', icon: '◇' },
];

const detectMethods = [
  { method: DetectMethod.Ocr, label: 'OCR 文字识别', color: 'text-violet-400' },
  { method: DetectMethod.OcrConsistent, label: 'OCR 一致性检测', color: 'text-violet-400' },
  { method: DetectMethod.Image, label: '图片模板匹配', color: 'text-violet-400' },
  { method: DetectMethod.Color, label: '颜色网格采样', color: 'text-violet-400' },
  { method: DetectMethod.If, label: '变量条件判断', color: 'text-violet-400' },
  { method: DetectMethod.Nothing, label: '总是通过', color: 'text-violet-400' },
  { method: DetectMethod.CheckPackage, label: '应用检查', color: 'text-violet-400' },
];

const actionTypes = [
  { method: ActionType.Click, label: '点击', color: 'text-emerald-400' },
  { method: ActionType.Swipe, label: '滑动', color: 'text-emerald-400' },
  { method: ActionType.Wait, label: '等待', color: 'text-emerald-400' },
  { method: ActionType.Screenshot, label: '截图', color: 'text-emerald-400' },
  { method: ActionType.IncWith, label: '变量 +', color: 'text-emerald-400' },
  { method: ActionType.SetWith, label: '变量 =', color: 'text-emerald-400' },
  { method: ActionType.DecWith, label: '变量 -', color: 'text-emerald-400' },
  { method: ActionType.LaunchApp, label: '启动应用', color: 'text-emerald-400' },
  { method: ActionType.Notify, label: '通知', color: 'text-emerald-400' },
];

/** 手风琴折叠组件 */
function AccordionSection({
  title,
  defaultOpen = false,
  children,
}: {
  title: string;
  defaultOpen?: boolean;
  children: React.ReactNode;
}) {
  const [isOpen, setIsOpen] = useState(defaultOpen);

  return (
    <div className="mb-2">
      <button
        onClick={() => setIsOpen(!isOpen)}
        className="flex w-full items-center justify-between rounded px-2 py-1.5 text-[10px] uppercase text-slate-500 hover:bg-slate-800/50 transition-colors"
      >
        <span>{title}</span>
        <span className={`text-[8px] transition-transform ${isOpen ? 'rotate-180' : ''}`}>
          ▼
        </span>
      </button>
      {isOpen && <div className="mt-1">{children}</div>}
    </div>
  );
}

export default function NodePanel() {
  const { getNodes } = useReactFlow();
  const { groupNodes, ungroupNodes, lockNodes, unlockNodes } = useEditorStore();

  const onDragStart = (event: React.DragEvent, nodeType: string) => {
    event.dataTransfer.setData('application/reactflow', nodeType);
    event.dataTransfer.effectAllowed = 'move';
  };

  const handleGroup = () => {
    const selectedNodes = getNodes().filter((n) => n.selected);
    if (selectedNodes.length >= 2) {
      groupNodes(selectedNodes.map((n) => n.id));
    }
  };

  const handleUngroup = () => {
    const selectedGroup = getNodes().find((n) => n.selected && n.type === NodeType.Group);
    if (selectedGroup) {
      ungroupNodes(selectedGroup.id);
    }
  };

  const handleLock = () => {
    const selectedNodes = getNodes().filter((n) => n.selected);
    if (selectedNodes.length > 0) {
      lockNodes(selectedNodes.map((n) => n.id));
    }
  };

  const handleUnlock = () => {
    const selectedNodes = getNodes().filter((n) => n.selected);
    if (selectedNodes.length > 0) {
      unlockNodes(selectedNodes.map((n) => n.id));
    }
  };

  return (
    <div className="h-full overflow-y-auto p-3" data-testid="node-panel">
      <div className="mb-3 text-[10px] uppercase text-slate-400">
        {'节点面板'}
      </div>

      {/* State nodes - draggable */}
      <div className="mb-4">
        <div className="mb-1.5 text-[10px] uppercase text-slate-500">
          State {'节点'}
        </div>
        {nodeItems.map((item) => (
          <div
            key={item.method}
            draggable
            onDragStart={(e) => onDragStart(e, item.method)}
            className={`mb-1 flex cursor-grab items-center gap-2 rounded-md bg-slate-700 px-3 py-2 text-xs ${item.color}`}
            data-testid={item.method === NodeType.State ? 'draggable-state' : 'draggable-transition'}
          >
            <span>{item.icon}</span>
            <span>{item.label}</span>
          </div>
        ))}
      </div>

      {/* Quick actions */}
      <AccordionSection title="快捷操作" defaultOpen={true}>
        <div className="space-y-1">
          <button
            onClick={handleGroup}
            className="w-full flex items-center justify-between rounded bg-slate-800/80 px-2 py-1.5 text-[10px] text-slate-300 hover:bg-slate-700/80 transition-colors"
            data-testid="btn-group"
          >
            <span>组合选中节点</span>
            <span className="rounded bg-slate-700 px-1.5 py-0.5 text-[9px] text-amber-400 font-mono">G</span>
          </button>
          <button
            onClick={handleUngroup}
            className="w-full flex items-center justify-between rounded bg-slate-800/80 px-2 py-1.5 text-[10px] text-slate-300 hover:bg-slate-700/80 transition-colors"
          >
            <span>取消组合</span>
            <span className="rounded bg-slate-700 px-1.5 py-0.5 text-[9px] text-amber-400 font-mono">Alt+G</span>
          </button>
          <button
            onClick={handleLock}
            className="w-full flex items-center justify-between rounded bg-slate-800/80 px-2 py-1.5 text-[10px] text-slate-300 hover:bg-slate-700/80 transition-colors"
            data-testid="btn-lock"
          >
            <span>锁定选中节点</span>
            <span className="rounded bg-slate-700 px-1.5 py-0.5 text-[9px] text-amber-400 font-mono">L</span>
          </button>
          <button
            onClick={handleUnlock}
            className="w-full flex items-center justify-between rounded bg-slate-800/80 px-2 py-1.5 text-[10px] text-slate-300 hover:bg-slate-700/80 transition-colors"
          >
            <span>解锁选中节点</span>
            <span className="rounded bg-slate-700 px-1.5 py-0.5 text-[9px] text-amber-400 font-mono">Shift+L</span>
          </button>
        </div>
      </AccordionSection>

      {/* Detection methods - accordion */}
      <AccordionSection title="检测方法（在属性面板中添加）">
        {detectMethods.map((item) => (
          <div
            key={item.method}
            className={`mb-0.5 rounded bg-slate-800/80 px-2 py-1 text-[10px] ${item.color}`}
          >
            {item.label}
          </div>
        ))}
      </AccordionSection>

      {/* Action types - accordion */}
      <AccordionSection title="动作类型（在属性面板中添加）">
        {actionTypes.map((item) => (
          <div
            key={item.method}
            className={`mb-0.5 rounded bg-slate-800/80 px-2 py-1 text-[10px] ${item.color}`}
          >
            {item.label}
          </div>
        ))}
      </AccordionSection>
    </div>
  );
}
