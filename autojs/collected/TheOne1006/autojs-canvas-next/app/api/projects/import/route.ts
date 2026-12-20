import { rebuildIndex } from '@/lib/projects';
import { getProjectsDir, getProjectJsonPath } from '@/lib/storage';
import { mkdirSync, readFileSync, existsSync, writeFileSync, rmSync } from 'fs';
import { join, resolve, normalize } from 'path';
import { randomUUID } from 'crypto';
import unzipper from 'unzipper';
import { importFromCanvasJson, importFromGameConfig } from '@/utils/jsonImporter';
import { validateProjectData } from '@/utils/validation';
import type { ProjectData } from '@/types/project';
import type { ImportResult } from '@/utils/jsonImporter';

/** 从导入结果构建 ProjectData */
function buildProjectData(newId: string, result: ImportResult): ProjectData {
  return {
    id: newId,
    name: result.project.name || '',
    displayName: result.project.displayName || result.project.name || '',
    desc: result.project.desc || '',
    app: result.project.app || {},
    notify: result.project.notify || {},
    vars: result.project.vars || {},
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString(),
    nodes: result.nodes,
    edges: result.edges,
  };
}

export const dynamic = 'force-dynamic';

/** ZIP 文件大小上限 50MB */
const MAX_ZIP_SIZE = 50 * 1024 * 1024;
/** ZIP 条目数量上限 */
const MAX_ZIP_ENTRIES = 1000;

export async function POST(request: Request) {
  const formData = await request.formData();
  const file = formData.get('file');

  if (!file || !(file instanceof File)) {
    return Response.json({ error: 'zip file is required' }, { status: 400 });
  }

  // ZIP 文件大小检查
  if (file.size > MAX_ZIP_SIZE) {
    return Response.json({ error: 'ZIP 文件大小超过限制（最大 50MB）' }, { status: 400 });
  }

  const arrayBuffer = await file.arrayBuffer();
  const buffer = Buffer.from(arrayBuffer);

  // Generate a new project id and create directory
  const newId = randomUUID();
  const projectsDir = getProjectsDir();
  const projectDir = join(projectsDir, newId);
  mkdirSync(projectDir, { recursive: true });

  // 解压前验证 ZIP 条目路径，防止 Zip Slip 路径遍历攻击
  let directory: Awaited<ReturnType<typeof unzipper.Open.buffer>>;
  try {
    directory = await unzipper.Open.buffer(buffer);
  } catch {
    rmSync(projectDir, { recursive: true, force: true });
    return Response.json({ error: '无效的 ZIP 文件' }, { status: 400 });
  }

  // ZIP 条目数量检查
  if (directory.files.length > MAX_ZIP_ENTRIES) {
    rmSync(projectDir, { recursive: true, force: true });
    return Response.json({ error: `ZIP 文件包含过多条目（最大 ${MAX_ZIP_ENTRIES} 个）` }, { status: 400 });
  }

  const resolvedProjectDir = resolve(projectDir);

  for (const entry of directory.files) {
    const entryPath = entry.path;
    // 拒绝规范化后指向父目录的路径（防止 Zip Slip）
    const normalized = normalize(entryPath);
    if (normalized.startsWith('..') || normalized.includes('/..') || normalized.includes('\\..')) {
      rmSync(projectDir, { recursive: true, force: true });
      return Response.json({ error: 'ZIP 中包含无效的文件路径' }, { status: 400 });
    }
    // 解析后的路径必须在 projectDir 内
    const resolved = resolve(projectDir, entryPath);
    if (!resolved.startsWith(resolvedProjectDir + '/') && resolved !== resolvedProjectDir) {
      rmSync(projectDir, { recursive: true, force: true });
      return Response.json({ error: 'ZIP 中包含无效的文件路径' }, { status: 400 });
    }
  }

  // 路径验证通过，执行解压
  await directory.extract({ path: projectDir, concurrency: 5 });

  // 检测是否为新格式（config.canvas.json）
  const configCanvasPath = join(projectDir, 'config.canvas.json');
  const configPath = join(projectDir, 'config.json');

  let projectData: ProjectData;

  if (existsSync(configCanvasPath)) {
    // 新格式：读取 config.canvas.json 恢复项目数据（保留布局信息）
    const canvasJson = readFileSync(configCanvasPath, 'utf-8');
    const result = importFromCanvasJson(canvasJson);

    if (result.errors.length > 0) {
      rmSync(projectDir, { recursive: true, force: true });
      return Response.json({ error: result.errors.join(', ') }, { status: 400 });
    }

    projectData = buildProjectData(newId, result);
  } else if (existsSync(configPath)) {
    // 读取 config.json 并转换为 ProjectData
    const configJson = readFileSync(configPath, 'utf-8');
    const result = importFromGameConfig(configJson);

    if (result.errors.length > 0) {
      rmSync(projectDir, { recursive: true, force: true });
      return Response.json({ error: result.errors.join(', ') }, { status: 400 });
    }

    projectData = buildProjectData(newId, result);
  } else {
    rmSync(projectDir, { recursive: true, force: true });
    return Response.json({ error: 'ZIP 中未找到 config.json 或 config.canvas.json' }, { status: 400 });
  }

  // 校验项目数据（导入时跳过 ERROR 状态检查，ERROR 是编辑器级约束）
  const validation = validateProjectData(projectData, { skipErrorStateCheck: true });
  if (!validation.valid) {
    rmSync(projectDir, { recursive: true, force: true });
    return Response.json({ error: validation.error }, { status: 400 });
  }

  // 写入项目数据
  const jsonPath = getProjectJsonPath(newId);
  writeFileSync(jsonPath, JSON.stringify(projectData, null, 2), 'utf-8');

  // Rebuild the index to pick up the newly imported project
  const index = rebuildIndex();

  // Find the imported project entry
  const entry = index.projects.find((p) => p.id === newId);

  return Response.json(
    { id: newId, entry },
    { status: 201 },
  );
}
