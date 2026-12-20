import { readProject } from '@/lib/projects';
import { getProjectRefImagesDir, getProjectTemplatesDir } from '@/lib/storage';
import { collectImageFiles, exportToGameConfig, exportToCanvasData } from '@/utils/dataExporter';
// @ts-expect-error - archiver v8 has different module structure
import { ZipArchive } from 'archiver';
import { PassThrough } from 'stream';
import { existsSync, readFileSync } from 'fs';
import { join, resolve } from 'path';

export const dynamic = 'force-dynamic';

/** 根据带目录前缀的路径解析磁盘文件路径 */
function resolveImagePath(projectId: string, imagePath: string): string | null {
  const refImagesDir = getProjectRefImagesDir(projectId);
  const templatesDir = getProjectTemplatesDir(projectId);

  const dirMap: Record<string, string> = {
    refImages: refImagesDir,
    templates: templatesDir,
  };

  const slashIndex = imagePath.indexOf('/');
  if (slashIndex === -1) return null;

  const prefix = imagePath.slice(0, slashIndex);
  const bareFilename = imagePath.slice(slashIndex + 1);
  const dir = dirMap[prefix];
  if (!dir) return null;

  const fullPath = resolve(dir, bareFilename);
  if (!fullPath.startsWith(dir)) return null;
  return existsSync(fullPath) ? fullPath : null;
}

export async function GET(
  request: Request,
  { params }: { params: Promise<{ id: string }> },
) {
  try {
    const { id } = await params;
    const { searchParams } = new URL(request.url);
    const excludeRefImages = searchParams.get('excludeRefImages') === 'true';

    const project = readProject(id);

    if (!project) {
      return Response.json({ error: 'Project not found' }, { status: 404 });
    }

    const nodes = (project.nodes || []) as import('@/types/editor').FlowNode[];
    const edges = (project.edges || []) as import('@/types/editor').FlowEdge[];

    const refImagesDir = getProjectRefImagesDir(id);
    const templatesDir = getProjectTemplatesDir(id);

    // 收集所有引用的图片文件名（根据 excludeRefImages 决定是否包含 refImages）
    const imageFiles = collectImageFiles(nodes, { excludeRefImages });

    // 构建 GameConfig（使用共享纯函数）
    const configJson = exportToGameConfig(project, nodes, edges, { excludeRefImages });
    // 服务端额外过滤：只保留实际存在于磁盘的文件
    if (configJson.refImages) {
      configJson.refImages = configJson.refImages.filter((f) => {
        const resolved = resolveImagePath(id, f);
        return resolved !== null;
      });
    }

    // 构建 Canvas 数据（使用共享纯函数）
    const canvasJson = exportToCanvasData(project, nodes, edges);

    // 创建 ZIP
    const passThrough = new PassThrough();
    const chunks: Buffer[] = [];
    passThrough.on('data', (chunk: Buffer) => chunks.push(chunk));

    const archive = new ZipArchive({ zlib: { level: 9 } });
    archive.on('error', (err: Error) => { throw err; });
    archive.pipe(passThrough);

    const rawName = project.name || project.id || 'config';
    // name is validated to be ASCII-only ([a-zA-Z0-9_]), safe for Content-Disposition
    const safeFilename = rawName.replace(/[^a-zA-Z0-9_-]/g, '_');

    archive.append(JSON.stringify(configJson, null, 2), { name: 'config.json' });
    archive.append(JSON.stringify(canvasJson, null, 2), { name: 'config.canvas.json' });

    // 添加所有引用的图片到 ZIP（文件名已带目录前缀，直接使用）
    for (const imagePath of imageFiles) {
      const filePath = resolveImagePath(id, imagePath);
      if (filePath) {
        archive.append(readFileSync(filePath), { name: imagePath });
      }
    }

    const zipBuffer = await new Promise<Buffer>((resolve, reject) => {
      passThrough.on('end', () => resolve(Buffer.concat(chunks)));
      passThrough.on('error', reject);
      archive.finalize().catch(reject);
    });

    return new Response(new Uint8Array(zipBuffer), {
      status: 200,
      headers: {
        'Content-Type': 'application/zip',
        'Content-Disposition': `attachment; filename="${safeFilename}.zip"`,
      },
    });
  } catch (error) {
    console.error('Export error:', error);
    return Response.json({ error: error instanceof Error ? error.message : 'Export failed' }, { status: 500 });
  }
}
