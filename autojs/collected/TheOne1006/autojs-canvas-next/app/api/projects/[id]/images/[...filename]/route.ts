import { readProject } from '@/lib/projects';
import { getProjectScreenshotsDir, getProjectTemplatesDir, getProjectRefImagesDir } from '@/lib/storage';
import { existsSync, readFileSync, unlinkSync } from 'fs';
import { extname, resolve } from 'path';

export const dynamic = 'force-dynamic';

const MIME_TYPES: Record<string, string> = {
  '.png': 'image/png',
  '.jpg': 'image/jpeg',
  '.jpeg': 'image/jpeg',
  '.gif': 'image/gif',
  '.webp': 'image/webp',
  '.svg': 'image/svg+xml',
  '.bmp': 'image/bmp',
  '.ico': 'image/x-icon',
};

function getMimeType(filename: string): string {
  const ext = extname(filename).toLowerCase();
  return MIME_TYPES[ext] || 'application/octet-stream';
}

/** 目录前缀到目录获取函数的映射 */
const DIR_MAP: Record<string, (projectId: string) => string> = {
  screenshots: getProjectScreenshotsDir,
  templates: getProjectTemplatesDir,
  refImages: getProjectRefImagesDir,
};

function findImageFile(projectId: string, filename: string): string | null {
  // 防止路径遍历：拒绝包含 .. 的路径
  if (filename.includes('..')) {
    return null;
  }

  // 支持带目录前缀的路径（如 templates/back_btn.png）
  const slashIndex = filename.indexOf('/');
  if (slashIndex !== -1) {
    const prefix = filename.slice(0, slashIndex);
    const bareFilename = filename.slice(slashIndex + 1);

    // 前缀中不能再有斜杠，bareFilename 中也不能有 ..
    if (bareFilename.includes('/') || bareFilename.includes('..')) {
      return null;
    }

    const getDir = DIR_MAP[prefix];
    if (!getDir) return null;

    const dir = getDir(projectId);
    const resolved = resolve(dir, bareFilename);
    if (!resolved.startsWith(dir)) return null;
    return existsSync(resolved) ? resolved : null;
  }

  // 向后兼容：裸文件名搜索三个目录
  const screenshotsDir = getProjectScreenshotsDir(projectId);
  const templatesDir = getProjectTemplatesDir(projectId);
  const refImagesDir = getProjectRefImagesDir(projectId);

  const inScreenshots = resolve(screenshotsDir, filename);
  if (inScreenshots.startsWith(screenshotsDir) && existsSync(inScreenshots)) return inScreenshots;

  const inTemplates = resolve(templatesDir, filename);
  if (inTemplates.startsWith(templatesDir) && existsSync(inTemplates)) return inTemplates;

  const inRefImages = resolve(refImagesDir, filename);
  if (inRefImages.startsWith(refImagesDir) && existsSync(inRefImages)) return inRefImages;

  return null;
}

export async function GET(
  _request: Request,
  { params }: { params: Promise<{ id: string; filename: string[] }> },
) {
  const { id, filename: filenameParts } = await params;
  const filename = filenameParts.join('/');
  const project = readProject(id);

  if (!project) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  const filePath = findImageFile(id, filename);

  if (!filePath) {
    return Response.json({ error: 'Image not found' }, { status: 404 });
  }

  const buffer = readFileSync(filePath);

  return new Response(buffer, {
    status: 200,
    headers: {
      'Content-Type': getMimeType(filename),
      'Cache-Control': 'public, max-age=3600',
    },
  });
}

export async function DELETE(
  _request: Request,
  { params }: { params: Promise<{ id: string; filename: string[] }> },
) {
  const { id, filename: filenameParts } = await params;
  const filename = filenameParts.join('/');
  const project = readProject(id);

  if (!project) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  const filePath = findImageFile(id, filename);

  if (!filePath) {
    return Response.json({ error: 'Image not found' }, { status: 404 });
  }

  unlinkSync(filePath);

  return Response.json({ success: true });
}
