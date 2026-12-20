import { z } from 'zod';
import { CheckConfigSchema, RetryCheckConfigSchema, GameActionSchema } from '@/types/schemas';
import type { CheckConfig, RetryCheckConfig, GameAction } from '@/types';
import type { ProjectData } from '@/types/project';
import type { FlowNode, StateNodeData, TransitionNodeData } from '@/types/editor';
import { NodeType } from '@/constants';

export interface ValidationResult {
  valid: boolean;
  error?: string;
}

/** 带 parsed data 的校验结果，data 为 Zod 裁剪后的安全值 */
export interface TypedValidationResult<T> extends ValidationResult {
  data?: T;
}

// ===== Zod 类型校验 =====

/** 校验单个检测配置（CheckConfig），返回 Zod 裁剪后的安全数据 */
export function validateCheckConfig(config: unknown): TypedValidationResult<CheckConfig> {
  const result = CheckConfigSchema.safeParse(config);
  if (result.success) return { valid: true, data: result.data };
  const issues = result.error.issues.map(i => i.message).join('; ');
  return { valid: false, error: `检测配置格式错误: ${issues}` };
}

/** 校验单个入场检查配置（RetryCheckConfig = CheckConfig + 重试参数），返回 Zod 裁剪后的安全数据 */
export function validateRetryCheckConfig(config: unknown): TypedValidationResult<RetryCheckConfig> {
  const result = RetryCheckConfigSchema.safeParse(config);
  if (result.success) return { valid: true, data: result.data };
  const issues = result.error.issues.map(i => i.message).join('; ');
  return { valid: false, error: `检查配置格式错误: ${issues}` };
}

/** 校验单个操作配置（GameAction），返回 Zod 裁剪后的安全数据 */
export function validateGameAction(action: unknown): TypedValidationResult<GameAction> {
  const result = GameActionSchema.safeParse(action);
  if (result.success) return { valid: true, data: result.data };
  const issues = result.error.issues.map(i => i.message).join('; ');
  return { valid: false, error: `操作配置格式错误: ${issues}` };
}

/** 项目 name 校验：只允许英文、数字、下划线，不能为空 */
export function validateProjectName(name: unknown): ValidationResult {
  if (typeof name !== 'string' || name.trim() === '') {
    return { valid: false, error: 'name 不能为空' };
  }
  if (!/^[a-zA-Z0-9_]+$/.test(name)) {
    return { valid: false, error: 'name 只允许英文、数字和下划线' };
  }
  return { valid: true };
}

/** displayName 校验：不能为空 */
export function validateDisplayName(displayName: unknown): ValidationResult {
  if (typeof displayName !== 'string' || displayName.trim() === '') {
    return { valid: false, error: 'displayName 不能为空' };
  }
  return { valid: true };
}

// ===== PUT 请求体校验 =====

const PutBodySchema = z.object({
  nodes: z.array(z.any()).optional(),
  edges: z.array(z.any()).optional(),
  name: z.string().optional(),
  displayName: z.string().optional(),
  desc: z.string().optional(),
  app: z.record(z.string(), z.unknown()).optional(),
  notify: z.record(z.string(), z.unknown()).optional(),
  vars: z.record(z.string(), z.number()).optional(),
});

/** 校验 PUT 请求体：拒绝 nodes/edges 为 null，允许 undefined 或合法数组 */
export function validatePutBody(body: unknown): ValidationResult {
  const result = PutBodySchema.safeParse(body);
  if (result.success) return { valid: true };
  const issues = result.error.issues.map(i => i.message).join('; ');
  return { valid: false, error: `请求体格式错误: ${issues}` };
}

// ===== 业务规则校验 =====

/** 校验 OCR 检查项：expects 和 regex 不能同时为空 */
function validateOcrChecks(nodes: FlowNode[]): string | null {
  for (const node of nodes) {
    if (!node.data) continue;

    const checks = node.type === NodeType.State
      ? (node.data as StateNodeData).entryChecks
      : node.type === NodeType.Transition
        ? (node.data as TransitionNodeData).checks
        : undefined;

    if (!checks || !Array.isArray(checks)) continue;

    for (const check of checks) {
      if (check.method !== 'ocr') continue;
      const hasExpects = check.expects !== undefined && check.expects.length > 0;
      const hasRegex = check.regex !== undefined && check.regex.trim() !== '';
      if (!hasExpects && !hasRegex) {
        const name = (node.data as { name?: string }).name ?? node.id;
        return `OCR 检查项 expects 和 regex 不能同时为空 (${name})`;
      }
      if (hasRegex) {
        try {
          new RegExp(check.regex as string);
        } catch {
          return `无效的正则表达式: ${check.regex}`;
        }
      }
    }
  }
  return null;
}

/** 校验状态名唯一性 */
function validateUniqueStateNames(nodes: FlowNode[]): string | null {
  const names = new Set<string>();
  for (const node of nodes) {
    if (node.type !== NodeType.State) continue;
    const name = (node.data as StateNodeData).name;
    if (!name) continue;
    if (names.has(name)) {
      return `状态名 "${name}" 重复`;
    }
    names.add(name);
  }
  return null;
}

/** 校验 ERROR 状态唯一性 */
function validateErrorState(nodes: FlowNode[]): string | null {
  let count = 0;
  for (const node of nodes) {
    if (node.type === NodeType.State && (node.data as StateNodeData).name === 'ERROR') {
      count++;
    }
  }
  if (count === 0) return '缺少 ERROR 状态节点';
  if (count > 1) return `ERROR 状态节点有 ${count} 个，应恰好 1 个`;
  return null;
}

/** 校验边引用完整性 */
function validateEdgeReferences(nodes: FlowNode[], edges: Array<{ source: string; target: string }>): string | null {
  const nodeIds = new Set(nodes.map(n => n.id));
  for (const edge of edges) {
    if (!nodeIds.has(edge.source)) {
      return `边引用了不存在的源节点: ${edge.source}`;
    }
    if (!nodeIds.has(edge.target)) {
      return `边引用了不存在的目标节点: ${edge.target}`;
    }
  }
  return null;
}

// ===== 统一入口 =====

/**
 * 项目数据完整校验（导入/保存统一入口）
 *
 * 校验顺序（快速失败）：
 * 1. Zod 类型校验（检测配置、检查配置、操作配置）
 * 2. 业务规则校验（OCR 规则、状态名唯一性、ERROR 状态唯一性、边引用完整性）
 */
export function validateProjectData(data: ProjectData, options?: { skipErrorStateCheck?: boolean }): ValidationResult {
  const nodes = data.nodes ?? [];
  const edges = data.edges ?? [];

  // 1. 类型校验：遍历所有节点的 checks/actions
  for (const node of nodes) {
    if (!node.data) {
      return { valid: false, error: `节点 "${node.id ?? '(未知)'}" 缺少 data 字段` };
    }

    if (node.type === NodeType.State) {
      const stateData = node.data as StateNodeData;
      if (!Array.isArray(stateData.entryChecks)) {
        return { valid: false, error: `状态节点 "${stateData.name}" 的 entryChecks 不是数组` };
      }
      for (const check of stateData.entryChecks) {
        const result = validateRetryCheckConfig(check);
        if (!result.valid) return result;
      }
    } else if (node.type === NodeType.Transition) {
      const transData = node.data as TransitionNodeData;
      if (!Array.isArray(transData.checks)) {
        return { valid: false, error: `转换节点 "${transData.name}" 的 checks 不是数组` };
      }
      if (transData.actions != null && !Array.isArray(transData.actions)) {
        return { valid: false, error: `转换节点 "${transData.name}" 的 actions 不是数组` };
      }
      for (const check of transData.checks) {
        const result = validateCheckConfig(check);
        if (!result.valid) return result;
      }
      for (const action of transData.actions ?? []) {
        const result = validateGameAction(action);
        if (!result.valid) return result;
      }
    }
  }

  // 2. 业务规则校验
  const ocrError = validateOcrChecks(nodes);
  if (ocrError) return { valid: false, error: ocrError };

  const nameError = validateUniqueStateNames(nodes);
  if (nameError) return { valid: false, error: nameError };

  if (!options?.skipErrorStateCheck) {
    const errorStateError = validateErrorState(nodes);
    if (errorStateError) return { valid: false, error: errorStateError };
  }

  const edgeError = validateEdgeReferences(nodes, edges);
  if (edgeError) return { valid: false, error: edgeError };

  return { valid: true };
}
