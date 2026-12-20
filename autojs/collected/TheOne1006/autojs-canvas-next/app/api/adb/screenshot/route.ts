// app/api/adb/screenshot/route.ts
import { readProject } from '@/lib/projects';
import { getProjectScreenshotsDir, getProjectTemplatesDir, getProjectRefImagesDir } from '@/lib/storage';
import { captureScreenshot } from '@/lib/adb';
import { writeFile } from 'fs/promises';
import { join } from 'path';
import type { AdbScreenshotRequest } from '@/types/adb';

export const dynamic = 'force-dynamic';

export async function POST(request: Request) {
  try {
    const body = (await request.json()) as AdbScreenshotRequest;
    const { projectId, serial, type } = body;

    // 参数验证
    if (!projectId) {
      return Response.json({ error: 'projectId is required' }, { status: 400 });
    }
    if (!serial) {
      return Response.json({ error: 'serial is required' }, { status: 400 });
    }
    if (type !== 'screenshot' && type !== 'template' && type !== 'refImage') {
      return Response.json(
        { error: 'type must be "screenshot", "template", or "refImage"' },
        { status: 400 },
      );
    }

    // 验证项目存在
    const project = readProject(projectId);
    if (!project) {
      return Response.json({ error: 'Project not found' }, { status: 404 });
    }

    // 截图
    const buffer = await captureScreenshot(serial);

    // 确定目标目录
    const targetDir =
      type === 'screenshot'
        ? getProjectScreenshotsDir(projectId)
        : type === 'refImage'
          ? getProjectRefImagesDir(projectId)
          : getProjectTemplatesDir(projectId);

    // 生成文件名并保存
    const bareFilename = `adb-${Date.now()}.png`;
    const filePath = join(targetDir, bareFilename);
    await writeFile(filePath, buffer);

    // 返回带目录前缀的文件名（从项目根目录算起）
    const dirPrefix = type === 'screenshot' ? 'screenshots' : type === 'refImage' ? 'refImages' : 'templates';
    const filename = `${dirPrefix}/${bareFilename}`;

    return Response.json(
      { filename, type, path: `projects/${projectId}/${dirPrefix}/${bareFilename}` },
      { status: 201 },
    );
  } catch (error) {
    const message = error instanceof Error ? error.message : '截图失败';
    return Response.json({ error: message }, { status: 500 });
  }
}
