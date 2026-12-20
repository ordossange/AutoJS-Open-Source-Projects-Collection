import type { EditorProject, FlowNode, FlowEdge } from '@/types/editor';
import type { Annotation } from '@/types/annotation';

/** 单个项目条目（列表视图用） */
export interface ProjectIndexEntry {
  id: string;
  name: string;
  displayName: string;
  desc: string;
  createdAt: string;
  updatedAt: string;
}

/** 项目索引文件结构 */
export interface ProjectIndex {
  projects: ProjectIndexEntry[];
}

/** 项目完整数据（编辑器视图用） */
export interface ProjectData extends EditorProject {
  createdAt: string;
  updatedAt: string;
  nodes: FlowNode[];
  edges: FlowEdge[];
}

/** 标注数据文件结构 */
export interface AnnotationDataFile {
  screenshots: Array<{
    id: string;
    name: string;
    width: number;
    height: number;
    annotations: Annotation[];
  }>;
}
