import { readProject } from '@/lib/projects';
import { getProjectScreenshotsDir, getProjectTemplatesDir, getProjectRefImagesDir } from '@/lib/storage';
import { writeFileSync } from 'fs';
import { join } from 'path';

export const dynamic = 'force-dynamic';

export async function POST(
  request: Request,
  { params }: { params: Promise<{ id: string }> },
) {
  const { id } = await params;
  const project = readProject(id);

  if (!project) {
    return Response.json({ error: 'Project not found' }, { status: 404 });
  }

  const formData = await request.formData();
  const file = formData.get('file');
  const type = formData.get('type') as string | null;

  if (!file || !(file instanceof File)) {
    return Response.json({ error: 'file is required' }, { status: 400 });
  }

  if (type !== 'screenshot' && type !== 'template' && type !== 'refImage') {
    return Response.json(
      { error: 'type must be "screenshot", "template", or "refImage"' },
      { status: 400 },
    );
  }

  const arrayBuffer = await file.arrayBuffer();
  const buffer = Buffer.from(arrayBuffer);

  // Determine target directory
  const targetDir =
    type === 'screenshot'
      ? getProjectScreenshotsDir(id)
      : type === 'refImage'
        ? getProjectRefImagesDir(id)
        : getProjectTemplatesDir(id);

  // Use original filename or generate one
  const bareFilename = file.name || `${Date.now()}.png`;
  const filePath = join(targetDir, bareFilename);
  writeFileSync(filePath, buffer);

  // 返回带目录前缀的文件名（从项目根目录算起）
  const dirPrefix = type === 'screenshot' ? 'screenshots' : type === 'refImage' ? 'refImages' : 'templates';
  const filename = `${dirPrefix}/${bareFilename}`;

  return Response.json(
    { filename, type, path: `projects/${id}/${dirPrefix}/${bareFilename}` },
    { status: 201 },
  );
}
