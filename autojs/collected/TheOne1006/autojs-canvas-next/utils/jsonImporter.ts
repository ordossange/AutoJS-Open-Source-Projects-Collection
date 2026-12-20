import type { FlowNode, FlowEdge, EditorProject, CanvasExportData, StateNodeData, TransitionNodeData } from '@/types/editor';
import type { RetryCheckConfig, CheckConfig, GameAction } from '@/types';
import { validateCheckConfig, validateRetryCheckConfig, validateGameAction } from '@/utils/validation';
import { NodeType } from '@/constants';

export interface ImportResult {
  project: Partial<EditorProject>;
  nodes: FlowNode[];
  edges: FlowEdge[];
  errors: string[];
}

/** 如果文件名没有目录前缀，自动补上 */
function ensureDirPrefix(filename: string, prefix: string): string {
  if (!filename || filename.includes('/')) return filename;
  return `${prefix}/${filename}`;
}

/** 给 refImages 数组中的每个文件名补上 refImages/ 前缀 */
function prefixRefImages(refImages: string[]): string[] {
  return refImages.map((f) => ensureDirPrefix(f, 'refImages'));
}

/** 给 checks 中的 image template 补上 templates/ 前缀 */
function prefixCheckTemplates(checks: CheckConfig[]): CheckConfig[] {
  return checks.map((c) => {
    if (c.method === 'image' && c.template) {
      return { ...c, template: ensureDirPrefix(c.template, 'templates') };
    }
    return c;
  });
}

export function importFromGameConfig(json: string): ImportResult {
  const errors: string[] = [];
  let transitionNodeId = 0;

  let rawConfig: Record<string, any>;
  try {
    rawConfig = JSON.parse(json);
  } catch (e) {
    return { project: {}, nodes: [], edges: [], errors: [`JSON 解析错误: ${(e as Error).message}`] };
  }

  if (!rawConfig.states || !Array.isArray(rawConfig.states)) {
    return { project: {}, nodes: [], edges: [], errors: ['缺少 states 数组'] };
  }

  const project: Partial<EditorProject> = {
    name: (rawConfig.name as string) || (rawConfig.desc as string) || '',
    displayName: (rawConfig.displayName as string) || (rawConfig.name as string) || (rawConfig.desc as string) || '',
    desc: (rawConfig.desc as string) || '',
    app: (rawConfig.app as EditorProject['app']) || {},
    notify: (rawConfig.notify as EditorProject['notify']) || {},
    vars: (rawConfig.vars as Record<string, number>) || {},
  };

  const nameToId = new Map<string, string>();
  (rawConfig.states as any[]).forEach((state: any, i: number) => {
    nameToId.set(state.name, `imported-state-${i}`);
  });

  // Create state nodes
  const nodes: FlowNode[] = [];

  (rawConfig.states as any[]).forEach((state: any, i: number) => {
    const entryChecks: RetryCheckConfig[] = [];
    for (const c of (state.checks || []) as Record<string, any>[]) {
      const r = validateRetryCheckConfig(c);
      if (!r.valid) {
        errors.push(`状态 "${state.name}": ${r.error}`);
        continue;
      }
      entryChecks.push(r.data!);
    }

    nodes.push({
      id: `imported-state-${i}`,
      type: NodeType.State,
      position: { x: 0, y: 0 },
      data: {
        name: state.name,
        desc: state.desc || '',
        isTerminal: !!state.isTerminal,
        entryChecks: prefixCheckTemplates(entryChecks) as RetryCheckConfig[],
        refImages: prefixRefImages(state.refImages || []),
      },
    });
  });

  const edges: FlowEdge[] = [];
  let edgeId = 0;

  // For each state's transitions, create transition nodes + structural edges
  (rawConfig.states as any[]).forEach((state: any, stateIdx: number) => {
    const sourceId = `imported-state-${stateIdx}`;

    (state.transitions || []).forEach((transition: any, _transIdx: number) => {
      const targetId = nameToId.get(transition.nextState);
      if (!targetId) {
        errors.push(`状态 "${state.name}" 的转换 "${transition.name}" 指向不存在的状态 "${transition.nextState}"`);
        return;
      }

      const checks: CheckConfig[] = [];
      for (const c of (transition.checks || []) as Record<string, any>[]) {
        const r = validateCheckConfig(c);
        if (!r.valid) {
          errors.push(`转换 "${transition.name}": ${r.error}`);
          continue;
        }
        checks.push(r.data!);
      }

      // 给 transition checks 中的 image template 补前缀
      const prefixedChecks = prefixCheckTemplates(checks);

      const actions: GameAction[] = [];
      for (const a of (transition.actions || []) as Record<string, any>[]) {
        const r = validateGameAction(a);
        if (!r.valid) {
          errors.push(`转换 "${transition.name}": ${r.error}`);
          continue;
        }
        actions.push(r.data!);
      }

      const transNodeId = `imported-transition-${transitionNodeId++}`;
      nodes.push({
        id: transNodeId,
        type: NodeType.Transition,
        position: { x: 0, y: 0 },
        data: {
          name: transition.name || `T_${transitionNodeId}`,
          checks: prefixedChecks,
          actions,
          priority: transition.priority ?? _transIdx,
        },
      });

      // Edge: state → transition (structural, no data)
      edges.push({
        id: `imported-edge-${edgeId++}`,
        source: sourceId,
        target: transNodeId,
        type: NodeType.Transition,
      } as unknown as FlowEdge);

      // Edge: transition → target state (structural, no data)
      edges.push({
        id: `imported-edge-${edgeId++}`,
        source: transNodeId,
        target: targetId,
        type: NodeType.Transition,
      } as unknown as FlowEdge);
    });
  });

  return { project, nodes, edges, errors };
}

/** 导入 Canvas 原始数据（保留布局位置） */
export function importFromCanvasJson(json: string): ImportResult {
  const errors: string[] = [];

  let raw: CanvasExportData;
  try {
    raw = JSON.parse(json);
  } catch (e) {
    return { project: {}, nodes: [], edges: [], errors: [`JSON 解析错误: ${(e as Error).message}`] };
  }

  if (raw.version !== 1) {
    return { project: {}, nodes: [], edges: [], errors: [`不支持的 canvas 版本: ${raw.version}`] };
  }

  if (!raw.nodes || !Array.isArray(raw.nodes)) {
    return { project: {}, nodes: [], edges: [], errors: ['缺少 nodes 数组'] };
  }

  if (!raw.edges || !Array.isArray(raw.edges)) {
    return { project: {}, nodes: [], edges: [], errors: ['缺少 edges 数组'] };
  }

  // 逐节点结构校验（基本字段检查）
  // checks/actions 的内容校验由 validateProjectData 统一处理
  for (const node of raw.nodes) {
    if (!node.id || typeof node.id !== 'string') {
      return { project: {}, nodes: [], edges: [], errors: ['节点缺少有效的 id 字段'] };
    }
    if (!node.type || !['state', 'transition', 'group'].includes(node.type)) {
      return { project: {}, nodes: [], edges: [], errors: [`节点 "${node.id}" 类型无效: ${node.type}`] };
    }
    if (!node.position || typeof node.position.x !== 'number' || typeof node.position.y !== 'number') {
      return { project: {}, nodes: [], edges: [], errors: [`节点 "${node.id}" 缺少有效的 position`] };
    }
    if (!node.data) {
      return { project: {}, nodes: [], edges: [], errors: [`节点 "${node.id}" 缺少 data 字段`] };
    }

    if (node.type === NodeType.State) {
      const data = node.data as StateNodeData;
      if (typeof data.name !== 'string') {
        return { project: {}, nodes: [], edges: [], errors: [`状态节点 "${node.id}" 缺少 name 字段`] };
      }
      if (!Array.isArray(data.entryChecks)) {
        return { project: {}, nodes: [], edges: [], errors: [`状态节点 "${data.name}" 的 entryChecks 不是数组`] };
      }
    } else if (node.type === NodeType.Transition) {
      const data = node.data as TransitionNodeData;
      if (typeof data.name !== 'string') {
        return { project: {}, nodes: [], edges: [], errors: [`转换节点 "${node.id}" 缺少 name 字段`] };
      }
      if (!Array.isArray(data.checks)) {
        return { project: {}, nodes: [], edges: [], errors: [`转换节点 "${data.name}" 的 checks 不是数组`] };
      }
      if (data.actions != null && !Array.isArray(data.actions)) {
        return { project: {}, nodes: [], edges: [], errors: [`转换节点 "${data.name}" 的 actions 不是数组`] };
      }
    }
  }

  // 给 node 数据中的图片路径补前缀
  const normalizedNodes = raw.nodes.map((node) => {
    if (node.type === NodeType.State) {
      const data = node.data as StateNodeData;
      return {
        ...node,
        data: {
          ...data,
          refImages: prefixRefImages(data.refImages || []),
          entryChecks: prefixCheckTemplates(data.entryChecks || []) as RetryCheckConfig[],
        },
      };
    }
    if (node.type === NodeType.Transition) {
      const data = node.data as TransitionNodeData;
      return {
        ...node,
        data: {
          ...data,
          checks: prefixCheckTemplates(data.checks || []),
        },
      };
    }
    return node;
  });

  return {
    project: raw.project || {},
    nodes: normalizedNodes as FlowNode[],
    edges: raw.edges as FlowEdge[],
    errors,
  };
}
