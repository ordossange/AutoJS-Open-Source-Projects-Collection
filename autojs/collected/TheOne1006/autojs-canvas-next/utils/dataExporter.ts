import type { FlowNode, FlowEdge, TransitionNode, EditorProject, CanvasExportData } from '@/types/editor';
import type { GameConfig, StateConfig } from '@/types/config';
import { NodeType, DetectMethod } from '@/constants';

export interface CollectImageFilesOptions {
  excludeRefImages?: boolean;
}

/** 收集项目中所有引用的图片文件名（来自 state refImages + transition checks + state entryChecks） */
export function collectImageFiles(
  nodes: FlowNode[],
  options?: CollectImageFilesOptions,
): Set<string> {
  const imageFiles = new Set<string>();

  for (const node of nodes) {
    if (node.type === NodeType.State) {
      // State refImages — 跳过如果 excludeRefImages 为 true
      if (!options?.excludeRefImages) {
        for (const img of node.data.refImages || []) {
          imageFiles.add(img);
        }
      }
      // State entryChecks templates
      for (const check of node.data.entryChecks || []) {
        if (check.method === DetectMethod.Image && check.template) {
          imageFiles.add(check.template);
        }
      }
    }
    if (node.type === NodeType.Transition) {
      // Transition checks templates
      for (const check of node.data.checks || []) {
        if (check.method === DetectMethod.Image && check.template) {
          imageFiles.add(check.template);
        }
      }
    }
  }

  return imageFiles;
}

/** 导出为 GameConfig 格式（AutoJS 引擎使用的业务逻辑配置） */
export function exportToGameConfig(
  project: EditorProject,
  nodes: FlowNode[],
  edges: FlowEdge[],
  options?: CollectImageFilesOptions,
): GameConfig {
  const stateNodes = nodes.filter((n): n is FlowNode & { type: typeof NodeType.State } => n.type === NodeType.State);
  const allRefImages = collectImageFiles(nodes, options);

  const states: StateConfig[] = stateNodes.map((node) => {
    const outEdges = edges.filter((e) => e.source === node.id);

    const transitionEntries: { config: { name: string; checks: any[]; actions: any[]; nextState: string }; priority: number }[] = [];

    for (const edge of outEdges) {
      const targetNode = nodes.find((n) => n.id === edge.target);

      if (targetNode?.type === NodeType.Transition) {
        const transitionNode = targetNode as TransitionNode;
        const transOutEdge = edges.find((e) => e.source === transitionNode.id);
        if (!transOutEdge) continue;

        const targetState = stateNodes.find((s) => s.id === transOutEdge.target);
        if (!targetState) continue;

        transitionEntries.push({
          config: {
            name: transitionNode.data.name,
            checks: transitionNode.data.checks,
            actions: transitionNode.data.actions || [],
            nextState: targetState.data.name,
          },
          priority: transitionNode.data.priority,
        });
      }
    }

    transitionEntries.sort((a, b) => a.priority - b.priority);
    const transitions = transitionEntries.map((e) => e.config);

    return {
      name: node.data.name,
      desc: node.data.desc,
      checks: node.data.entryChecks,
      transitions,
      ...(node.data.isTerminal ? { isTerminal: true } : {}),
    };
  });

  return {
    name: project.name,
    displayName: project.displayName,
    desc: project.desc,
    app: project.app,
    notify: project.notify,
    vars: project.vars,
    states,
    // 只有在不排除 refImages 时才添加该字段
    ...(options?.excludeRefImages ? {} : { refImages: [...allRefImages] }),
  };
}

/** 导出 Canvas 原始数据（保留位置、尺寸等布局信息） */
export function exportToCanvasData(
  project: EditorProject,
  nodes: FlowNode[],
  edges: FlowEdge[],
): CanvasExportData {
  // 清理不需要的运行时字段
  const cleanNodes = nodes.map(({ measured, selected, dragging, ...node }) => node);

  return {
    version: 1,
    project,
    nodes: cleanNodes as FlowNode[],
    edges,
  };
}
