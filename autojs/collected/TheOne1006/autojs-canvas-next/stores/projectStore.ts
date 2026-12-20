import { create } from 'zustand';
import type { EditorProject } from '@/types/editor';
import type { NotifyConfig } from '@/types/config';
import { useEditorStore } from './editorStore';

/**
 * Project metadata store for the current automation project.
 *
 * @description Holds the {@link EditorProject} object (id, name, app config,
 * notify config, variables). Used by the toolbar for save/load, by project
 * settings panel for editing app/notify/vars, and by the export route to
 * serialize the config.
 */

interface ProjectState {
  /** The currently loaded project metadata. */
  project: EditorProject;

  /**
   * Merges partial data into the top-level project fields.
   *
   * @param data - Partial project fields to update (e.g. `name`, `desc`).
   */
  updateProject: (data: Partial<EditorProject>) => void;

  /**
   * Merges partial data into the project's `app` config.
   *
   * @param data - Partial app config fields (e.g. `packageName`).
   */
  updateApp: (data: Partial<EditorProject['app']>) => void;

  /**
   * Merges partial data into the project's `notify` config.
   *
   * @param data - Partial notify config fields.
   */
  updateNotify: (data: Partial<NotifyConfig>) => void;

  /**
   * Sets (or creates) a numeric variable by key.
   *
   * @param key - The variable name.
   * @param value - The numeric value.
   */
  setVar: (key: string, value: number) => void;

  /**
   * Removes a variable by key.
   *
   * @param key - The variable name to remove.
   */
  removeVar: (key: string) => void;

  /**
   * Replaces the entire project object (used when loading from API).
   *
   * @param data - The full project data to load.
   */
  loadProject: (data: EditorProject) => void;
}

export const useProjectStore = create<ProjectState>((set, get) => ({
  project: {
    id: 'default',
    name: 'new_project',
    displayName: '新项目',
    desc: '',
    app: {},
    notify: {},
    vars: {},
  },

  updateProject: (data) => {
    set({ project: { ...get().project, ...data } });
    useEditorStore.getState().markDirty();
  },

  updateApp: (data) => {
    const p = get().project;
    set({ project: { ...p, app: { ...p.app, ...data } } });
    useEditorStore.getState().markDirty();
  },

  updateNotify: (data) => {
    const p = get().project;
    set({ project: { ...p, notify: { ...p.notify, ...data } } });
    useEditorStore.getState().markDirty();
  },

  setVar: (key, value) => {
    const p = get().project;
    set({ project: { ...p, vars: { ...p.vars, [key]: value } } });
    useEditorStore.getState().markDirty();
  },

  removeVar: (key) => {
    const p = get().project;
    const { [key]: _, ...rest } = p.vars;
    set({ project: { ...p, vars: rest } });
    useEditorStore.getState().markDirty();
  },

  loadProject: (data) => {
    set({ project: data });
  },
}));
