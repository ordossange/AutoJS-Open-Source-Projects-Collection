import { describe, it, expect, vi, beforeEach, afterEach } from 'vitest';
import { mkdtempSync, rmSync, writeFileSync } from 'fs';
import { tmpdir } from 'os';
import { join } from 'path';
import type { ProjectData } from '@/types/project';
import { NodeType, DetectMethod, ActionType } from '@/constants';

// ── Mock storage to use temp directory ───────────────────────────────────

let tempDir: string;

vi.mock('@/lib/storage', () => ({
  getProjectsDir: () => tempDir,
  getProjectDir: (id: string) => join(tempDir, id),
  getProjectJsonPath: (id: string) => join(tempDir, id, 'config.json'),
  getIndexPath: () => join(tempDir, '.autojs-index.json'),
  getProjectScreenshotsDir: (id: string) => {
    const dir = join(tempDir, id, 'screenshots');
    return dir;
  },
  getProjectTemplatesDir: (id: string) => {
    const dir = join(tempDir, id, 'templates');
    return dir;
  },
  getProjectRefImagesDir: (id: string) => {
    const dir = join(tempDir, id, 'refImages');
    return dir;
  },
}));

// Import AFTER mock setup so module uses mocked storage
const {
  createProject,
  readProject,
  saveProject,
  deleteProject,
  renameProject,
  listProjects,
  rebuildIndex,
} = await import('@/lib/projects');

// ── Tests ────────────────────────────────────────────────────────────────

describe('项目生命周期测试', () => {
  beforeEach(() => {
    tempDir = mkdtempSync(join(tmpdir(), 'autojs-test-'));
  });

  afterEach(() => {
    rmSync(tempDir, { recursive: true, force: true });
  });

  // ── T13: create → read ──

  it('创建项目后可通过 readProject 读取', () => {
    const project = createProject('test_project', '测试项目', '测试描述');

    // Verify returned data
    expect(project.id).toBeTruthy();
    expect(project.name).toBe('test_project');
    expect(project.displayName).toBe('测试项目');
    expect(project.desc).toBe('测试描述');
    expect(project.createdAt).toBeTruthy();
    expect(project.updatedAt).toBeTruthy();

    // Read back
    const read = readProject(project.id);
    expect(read).not.toBeNull();
    expect(read!.id).toBe(project.id);
    expect(read!.name).toBe('test_project');
    expect(read!.displayName).toBe('测试项目');
    expect(read!.desc).toBe('测试描述');

    // Index updated
    const projects = listProjects();
    expect(projects).toHaveLength(1);
    expect(projects[0].id).toBe(project.id);
  });

  // ── T14: create → edit → save → read ──

  it('编辑项目后保存，读取数据与保存时一致', () => {
    const project = createProject('edit_test', '编辑测试');

    // Edit: add a new state node
    const edited: ProjectData = {
      ...project,
      name: '编辑后的项目',
      nodes: [
        ...project.nodes,
        {
          id: 'new-state-1',
          type: NodeType.State,
          position: { x: 600, y: 200 },
          data: {
            name: 'RUNNING',
            desc: '运行中',
            isTerminal: false,
            entryChecks: [{ method: DetectMethod.Ocr, region: [0, 0, 100, 50], expects: ['GO'] }],
            refImages: [],
          },
        } as any,
      ],
    };

    const saved = saveProject(edited);

    // Verify updatedAt is present (may equal original if test runs within same ms)
    expect(saved.updatedAt).toBeTruthy();
    expect(saved.name).toBe('编辑后的项目');
    expect(saved.nodes).toHaveLength(project.nodes.length + 1);

    // Read back
    const read = readProject(project.id)!;
    expect(read.name).toBe('编辑后的项目');
    expect(read.nodes).toHaveLength(project.nodes.length + 1);
    expect(read.nodes[read.nodes.length - 1].data.name).toBe('RUNNING');
  });

  // ── T15: create → delete ──

  it('删除项目后 readProject 返回 null，索引不含该项目', () => {
    const project = createProject('to_delete', '待删除');

    // Delete
    const deleted = deleteProject(project.id);
    expect(deleted).toBe(true);

    // Read returns null
    expect(readProject(project.id)).toBeNull();

    // Index is empty
    expect(listProjects()).toHaveLength(0);

    // Double delete returns false
    expect(deleteProject(project.id)).toBe(false);
  });

  // ── T16: multi-project → delete one ──

  it('多项目删除其中一个，其他不受影响', () => {
    const p1 = createProject('project_1', '项目1');
    const p2 = createProject('project_2', '项目2');
    const p3 = createProject('project_3', '项目3');

    // Verify 3 projects
    expect(listProjects()).toHaveLength(3);

    // Delete middle one
    deleteProject(p2.id);

    // Verify remaining
    const remaining = listProjects();
    expect(remaining).toHaveLength(2);
    const remainingIds = remaining.map(p => p.id);
    expect(remainingIds).toContain(p1.id);
    expect(remainingIds).toContain(p3.id);
    expect(remainingIds).not.toContain(p2.id);

    // Deleted project unreadable
    expect(readProject(p2.id)).toBeNull();

    // Other projects still readable
    expect(readProject(p1.id)!.name).toBe('project_1');
    expect(readProject(p3.id)!.name).toBe('project_3');
  });

  // ── T17: rename → read ──

  it('重命名项目后读取返回新名称', () => {
    const project = createProject('old_name', '旧名称');

    const renamed = renameProject(project.id, 'new_name');

    expect(renamed).not.toBeNull();
    expect(renamed!.name).toBe('new_name');

    // Read back
    const read = readProject(project.id)!;
    expect(read.name).toBe('new_name');

    // Index updated
    const idx = listProjects().find(p => p.id === project.id)!;
    expect(idx.name).toBe('new_name');
  });

  // ── T18: default nodes validation ──

  it('新建项目包含 IDLE（unlocked）和 ERROR（locked + self-loop）默认节点', () => {
    const project = createProject('default_nodes_test', '默认节点测试');

    // Find state nodes
    const stateNodes = project.nodes.filter(n => n.type === NodeType.State);
    const names = stateNodes.map(n => n.data.name);

    expect(names).toContain('IDLE');
    expect(names).toContain('ERROR');

    // IDLE: not terminal, not locked
    const idle = stateNodes.find(n => n.data.name === 'IDLE')!;
    expect(idle.data.isTerminal).toBe(false);
    expect(idle.data.locked).toBeFalsy();

    // ERROR: terminal, locked
    const error = stateNodes.find(n => n.data.name === 'ERROR')!;
    expect(error.data.isTerminal).toBe(true);
    expect(error.data.locked).toBe(true);
    expect(error.draggable).toBe(false);
    expect(error.selectable).toBe(false);
    expect(error.deletable).toBe(false);

    // ERROR self-loop edges
    const errorOutEdges = project.edges.filter(e => e.source === error.id);
    expect(errorOutEdges.length).toBeGreaterThanOrEqual(1);

    // ERROR's transition is locked with notify + screenshot actions
    const transNodes = project.nodes.filter(n => n.type === NodeType.Transition);
    const errorTransIds = errorOutEdges.map(e => e.target);
    const errorTrans = transNodes.find(t => errorTransIds.includes(t.id));
    expect(errorTrans).toBeTruthy();
    expect(errorTrans!.data.locked).toBe(true);
    expect(errorTrans!.draggable).toBe(false);
    expect(errorTrans!.selectable).toBe(false);
    expect(errorTrans!.deletable).toBe(false);
    expect(errorTrans!.data.actions).toHaveLength(2);
    expect(errorTrans!.data.actions[0].type).toBe(ActionType.Notify);
    expect(errorTrans!.data.actions[1].type).toBe(ActionType.Screenshot);

    // Self-loop: transition target is ERROR itself
    const transOutEdges = project.edges.filter(e => e.source === errorTrans!.id);
    expect(transOutEdges).toHaveLength(1);
    expect(transOutEdges[0].target).toBe(error.id);
  });

  // ── rebuildIndex ──

  it('rebuildIndex 扫描目录重建索引', () => {
    createProject('project_a', '项目A');
    createProject('project_b', '项目B');

    // Delete index file to simulate corruption
    const indexPath = join(tempDir, '.autojs-index.json');
    rmSync(indexPath, { force: true });

    // listProjects returns empty (no index)
    expect(listProjects()).toHaveLength(0);

    // rebuildIndex scans filesystem
    const rebuilt = rebuildIndex();
    expect(rebuilt.projects).toHaveLength(2);

    // Now listProjects works
    expect(listProjects()).toHaveLength(2);
  });

  // ── readProject with corrupt JSON ──

  it('readProject 对损坏的 JSON 返回 null', () => {
    const project = createProject('normal_project', '正常项目');
    // Overwrite config.json with invalid JSON
    writeFileSync(join(tempDir, project.id, 'config.json'), '{invalid json', 'utf-8');

    expect(readProject(project.id)).toBeNull();
  });

  // ── renameProject with non-existent project ──

  it('renameProject 对不存在的项目返回 null', () => {
    const result = renameProject('non-existent-id', 'new_name');
    expect(result).toBeNull();
  });

  // ── saveProject adds new entry to index if missing ──

  it('saveProject 对索引中不存在的项目会新增条目', () => {
    const project = createProject('索引测试', '索引测试');

    // Remove from index only
    listProjects();
    const indexPath = join(tempDir, '.autojs-index.json');
    writeFileSync(indexPath, JSON.stringify({ projects: [] }), 'utf-8');
    expect(listProjects()).toHaveLength(0);

    // saveProject should add it back to index
    saveProject(project);
    expect(listProjects()).toHaveLength(1);
    expect(listProjects()[0].id).toBe(project.id);
  });
});
