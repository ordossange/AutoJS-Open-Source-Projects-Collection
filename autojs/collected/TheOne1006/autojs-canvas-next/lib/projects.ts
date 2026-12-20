import { existsSync, readFileSync, writeFileSync, mkdirSync, rmSync, readdirSync } from 'fs';
import { join } from 'path';
import { randomUUID } from 'crypto';
import type { ProjectIndex, ProjectIndexEntry, ProjectData } from '@/types/project';
import type { FlowNode, FlowEdge } from '@/types/editor';
import {
  getProjectsDir,
  getProjectDir,
  getProjectJsonPath,
  getIndexPath,
  getProjectScreenshotsDir,
  getProjectTemplatesDir,
} from '@/lib/storage';
import { NodeType, DetectMethod, ActionType } from '@/constants';

// -- Index operations --

export function readIndex(): ProjectIndex {
  const indexPath = getIndexPath();
  if (!existsSync(indexPath)) {
    return { projects: [] };
  }
  try {
    const raw = readFileSync(indexPath, 'utf-8');
    return JSON.parse(raw) as ProjectIndex;
  } catch {
    return { projects: [] };
  }
}

export function writeIndex(index: ProjectIndex): void {
  const indexPath = getIndexPath();
  writeFileSync(indexPath, JSON.stringify(index, null, 2), 'utf-8');
}

export function rebuildIndex(): ProjectIndex {
  const projectsDir = getProjectsDir();
  const entries: ProjectIndexEntry[] = [];

  const dirs = readdirSync(projectsDir, { withFileTypes: true });
  for (const dir of dirs) {
    if (!dir.isDirectory()) continue;
    const projectJsonPath = getProjectJsonPath(dir.name);
    if (!existsSync(projectJsonPath)) continue;
    try {
      const raw = readFileSync(projectJsonPath, 'utf-8');
      const data = JSON.parse(raw) as ProjectData;
      entries.push({
        id: data.id,
        name: data.name,
        displayName: data.displayName || data.name,
        desc: data.desc,
        createdAt: data.createdAt,
        updatedAt: data.updatedAt,
      });
    } catch {
      // skip corrupt projects
    }
  }

  const index: ProjectIndex = { projects: entries };
  writeIndex(index);
  return index;
}

// -- Project CRUD --

export function listProjects(): ProjectIndexEntry[] {
  return readIndex().projects;
}

/**
 * Creates the default IDLE and ERROR state nodes for a new project.
 *
 * @returns An object with default nodes and edges to populate a new project.
 */
function createDefaultNodes(): { nodes: FlowNode[]; edges: FlowEdge[] } {
  const idleId = randomUUID();
  const idleTransitionId = randomUUID();
  const errorId = randomUUID();
  const errorTransitionId = randomUUID();

  const nodes: FlowNode[] = [
    // IDLE state
    {
      id: idleId,
      type: NodeType.State,
      position: { x: 100, y: 200 },
      data: {
        name: 'IDLE',
        desc: '启动状态',
        isTerminal: false,
        entryChecks: [{ method: DetectMethod.Nothing }],
        refImages: [],
      },
    } as FlowNode,
    // IDLE's empty transition (unconnected placeholder)
    {
      id: idleTransitionId,
      type: NodeType.Transition,
      position: { x: 400, y: 200 },
      data: {
        name: '',
        priority: 0,
        checks: [],
        actions: [],
      },
    } as FlowNode,
    // ERROR state (locked, second row)
    {
      id: errorId,
      type: NodeType.State,
      position: { x: 100, y: 400 },
      draggable: false,
      selectable: false,
      deletable: false,
      data: {
        name: 'ERROR',
        desc: '异常状态',
        isTerminal: true,
        entryChecks: [{ method: DetectMethod.Nothing }],
        refImages: [],
        locked: true,
      },
    } as FlowNode,
    // ERROR's transition (self-loop with notify + screenshot, locked, second row)
    {
      id: errorTransitionId,
      type: NodeType.Transition,
      position: { x: 400, y: 400 },
      draggable: false,
      selectable: false,
      deletable: false,
      data: {
        name: '通知异常',
        priority: 0,
        checks: [{ method: DetectMethod.Nothing }],
        actions: [
          { type: ActionType.Notify, message: '脚本异常停止', remote: true },
          { type: ActionType.Screenshot },
        ],
        locked: true,
      },
    } as FlowNode,
  ];

  // ERROR self-loop edges: ERROR → transition → ERROR
  const edges: FlowEdge[] = [
    { id: `e-${errorId}-${errorTransitionId}`, source: errorId, target: errorTransitionId },
    { id: `e-${errorTransitionId}-${errorId}`, source: errorTransitionId, target: errorId },
  ];

  return { nodes, edges };
}

export function createProject(name: string, displayName: string, desc = ''): ProjectData {
  const id = randomUUID();
  const now = new Date().toISOString();

  const { nodes, edges } = createDefaultNodes();

  const project: ProjectData = {
    id,
    name,
    displayName,
    desc,
    app: {},
    notify: {},
    vars: {},
    createdAt: now,
    updatedAt: now,
    nodes,
    edges,
  };

  // Create project folder and subfolders
  const projectDir = getProjectDir(id);
  mkdirSync(projectDir, { recursive: true });
  getProjectScreenshotsDir(id);
  getProjectTemplatesDir(id);

  // Write config.json
  const jsonPath = getProjectJsonPath(id);
  writeFileSync(jsonPath, JSON.stringify(project, null, 2), 'utf-8');

  // Update index
  const index = readIndex();
  index.projects.push({
    id: project.id,
    name: project.name,
    displayName: project.displayName,
    desc: project.desc,
    createdAt: project.createdAt,
    updatedAt: project.updatedAt,
  });
  writeIndex(index);

  return project;
}

export function readProject(projectId: string): ProjectData | null {
  const jsonPath = getProjectJsonPath(projectId);
  if (!existsSync(jsonPath)) return null;
  try {
    const raw = readFileSync(jsonPath, 'utf-8');
    return JSON.parse(raw) as ProjectData;
  } catch {
    return null;
  }
}

export function saveProject(project: ProjectData): ProjectData {
  const now = new Date().toISOString();
  const updated = { ...project, updatedAt: now };

  const jsonPath = getProjectJsonPath(project.id);
  writeFileSync(jsonPath, JSON.stringify(updated, null, 2), 'utf-8');

  // Sync index
  const index = readIndex();
  const idx = index.projects.findIndex((p) => p.id === project.id);
  const entry: ProjectIndexEntry = {
    id: updated.id,
    name: updated.name,
    displayName: updated.displayName || updated.name,
    desc: updated.desc,
    createdAt: updated.createdAt,
    updatedAt: updated.updatedAt,
  };
  if (idx >= 0) {
    index.projects[idx] = entry;
  } else {
    index.projects.push(entry);
  }
  writeIndex(index);

  return updated;
}

export function deleteProject(projectId: string): boolean {
  const projectDir = getProjectDir(projectId);
  if (!existsSync(projectDir)) return false;

  rmSync(projectDir, { recursive: true, force: true });

  // Update index
  const index = readIndex();
  index.projects = index.projects.filter((p) => p.id !== projectId);
  writeIndex(index);

  return true;
}

export function renameProject(projectId: string, newName: string, newDisplayName?: string): ProjectData | null {
  const project = readProject(projectId);
  if (!project) return null;

  project.name = newName;
  if (newDisplayName !== undefined) {
    project.displayName = newDisplayName;
  }
  return saveProject(project);
}
