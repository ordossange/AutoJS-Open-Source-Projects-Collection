import { readProject, saveProject, deleteProject } from '@/lib/projects';
import type { ProjectData } from '@/types/project';
import { validatePutBody, validateProjectData } from '@/utils/validation';

export const dynamic = 'force-dynamic';

/**
 * 获取单个项目详情
 *
 * @param _request - 请求对象（未使用）
 * @param params - 路径参数，包含项目 id
 * @returns 项目数据 JSON，或 404 错误
 */
export async function GET(
  _request: Request,
  { params }: { params: Promise<{ id: string }> },
) {
  const { id } = await params;
  const project = readProject(id);

  if (!project) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  return Response.json(project);
}

/**
 * 更新项目数据
 *
 * 合并请求体与现有项目数据，校验 OCR 检查项后保存。
 * 校验规则：每个 OCR 检查的 expects 和 regex 不能同时为空，且 regex 必须是合法正则。
 *
 * @param request - 请求对象，Body 为 Partial<ProjectData>
 * @param params - 路径参数，包含项目 id
 * @returns 更新后的项目数据 JSON，404（项目不存在）或 400（OCR 校验失败）
 */
export async function PUT(
  request: Request,
  { params }: { params: Promise<{ id: string }> },
) {
  const { id } = await params;
  const existing = readProject(id);

  if (!existing) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  let body: Partial<ProjectData>;
  try {
    body = await request.json();
  } catch {
    return Response.json({ error: '请求体不是合法的 JSON' }, { status: 400 });
  }

  // 校验请求体：拒绝 nodes/edges 为 null，允许 undefined 或合法数组
  const putResult = validatePutBody(body);
  if (!putResult.valid) {
    return Response.json({ error: putResult.error }, { status: 400 });
  }

  // 只合并已知字段，拒绝任意字段
  const merged: ProjectData = {
    ...existing,
    ...(body.nodes !== undefined && { nodes: body.nodes }),
    ...(body.edges !== undefined && { edges: body.edges }),
    ...(body.name !== undefined && { name: body.name }),
    ...(body.displayName !== undefined && { displayName: body.displayName }),
    ...(body.desc !== undefined && { desc: body.desc }),
    ...(body.app !== undefined && { app: body.app }),
    ...(body.notify !== undefined && { notify: body.notify }),
    ...(body.vars !== undefined && { vars: body.vars }),
    id,
  };

  // 校验项目数据（类型校验 + 业务规则）
  const projectResult = validateProjectData(merged);
  if (!projectResult.valid) {
    return Response.json({ error: projectResult.error }, { status: 400 });
  }

  const updated = saveProject(merged);
  return Response.json(updated);
}

/**
 * 删除指定项目
 *
 * 同时删除项目目录及索引中的记录。
 *
 * @param _request - 请求对象（未使用）
 * @param params - 路径参数，包含项目 id
 * @returns { success: true } 或 404 错误
 */
export async function DELETE(
  _request: Request,
  { params }: { params: Promise<{ id: string }> },
) {
  const { id } = await params;
  const deleted = deleteProject(id);

  if (!deleted) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  return Response.json({ success: true });
}
