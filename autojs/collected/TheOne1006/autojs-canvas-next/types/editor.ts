import type { Node, Edge } from '@xyflow/react';
import type { CheckConfig, RetryCheckConfig } from '@/types/checks';
import type { GameAction } from '@/types/actions';

export type DetectItem = CheckConfig;
export type ActionItem = GameAction;

export interface StateNodeData extends Record<string, unknown> {
  name: string;
  desc: string;
  isTerminal: boolean;
  entryChecks: RetryCheckConfig[];
  refImages: string[];  // 参考图文件名列表
  locked?: boolean;     // 锁定状态
}

export interface TransitionNodeData extends Record<string, unknown> {
  name: string;
  checks: CheckConfig[];
  actions: GameAction[];
  priority: number;
  locked?: boolean;     // 锁定状态
}

export interface GroupNodeData extends Record<string, unknown> {
  name: string;
  desc?: string;
}

export type StateNode = Node<StateNodeData, 'state'>;
export type TransitionNode = Node<TransitionNodeData, 'transition'>;
export type GroupNode = Node<GroupNodeData, 'group'>;
export type FlowNode = StateNode | TransitionNode | GroupNode;
export type FlowEdge = Edge<Record<string, never>>;

/** @deprecated Use FlowEdge instead */
export type TransitionEdge = FlowEdge;

export interface ViewportState {
  x: number;
  y: number;
  zoom: number;
}

export interface EditorProject {
  id: string;
  name: string;
  displayName: string;
  desc: string;
  app: { name?: string; packageName?: string };
  notify: {
    local?: { enabled?: boolean; sound?: boolean; vibrate?: boolean };
    pushplus?: { enabled?: boolean; token?: string; template?: string };
    webhook?: { enabled?: boolean; url?: string; method?: string };
  };
  vars: Record<string, number>;
}

/** Canvas 原始数据格式，保留完整布局信息 */
export interface CanvasExportData {
  version: 1;
  project: EditorProject;
  nodes: FlowNode[];
  edges: FlowEdge[];
}
