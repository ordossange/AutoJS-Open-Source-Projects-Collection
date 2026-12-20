import { existsSync, mkdirSync } from 'fs';
import { join } from 'path';


export function getProjectsDir(): string {
  const dir = join(process.cwd(), process.env.AUTOJS_PROJECTS_DIR || 'data/dev');
  // 相对路径 → 相对于 cwd；绝对路径直接使用
  if (!existsSync(dir)) {
    mkdirSync(dir, { recursive: true });
  }
  return dir;
}

export function getProjectDir(projectId: string): string {
  return join(getProjectsDir(), projectId);
}

export function getProjectJsonPath(projectId: string): string {
  return join(getProjectDir(projectId), 'config.json');
}

export function getIndexPath(): string {
  return join(getProjectsDir(), '.autojs-index.json');
}

export function getProjectScreenshotsDir(projectId: string): string {
  const dir = join(getProjectDir(projectId), 'screenshots');
  if (!existsSync(dir)) {
    mkdirSync(dir, { recursive: true });
  }
  return dir;
}

export function getProjectTemplatesDir(projectId: string): string {
  const dir = join(getProjectDir(projectId), 'templates');
  if (!existsSync(dir)) {
    mkdirSync(dir, { recursive: true });
  }
  return dir;
}

export function getProjectRefImagesDir(projectId: string): string {
  const dir = join(getProjectDir(projectId), 'refImages');
  if (!existsSync(dir)) {
    mkdirSync(dir, { recursive: true });
  }
  return dir;
}
