import { create } from 'zustand';

export type BootstrapStatus = 'idle' | 'loading' | 'ready' | 'error';

export type AppDialog =
  | 'area-editor'
  | 'shop-editor'
  | 'capture-link'
  | 'backup-restore'
  | 'clear-data';

export interface DialogState {
  type: AppDialog;
  entityId: string | null;
}

/** 应用全局状态 */
interface AppState {
  // ---- 本地应用启动 ----
  bootstrapStatus: BootstrapStatus;
  bootstrapError: string | null;
  setBootstrapState: (status: BootstrapStatus, error?: string | null) => void;

  // ---- 新版临时 UI 状态 ----
  excludedShopIds: Set<string>;
  excludeShop: (id: string) => void;
  clearExcludedShops: () => void;
  activeDialog: DialogState | null;
  openDialog: (type: AppDialog, entityId?: string | null) => void;
  closeDialog: () => void;

  // ---- 推荐 ----
  /** 当前选中的分类筛选（空=全部） */
  selectedCategory: string;
  setSelectedCategory: (cat: string) => void;
}

export const useAppStore = create<AppState>((set, get) => ({
  // ---- 本地应用启动 ----
  bootstrapStatus: 'idle',
  bootstrapError: null,
  setBootstrapState: (status, error = null) =>
    set({ bootstrapStatus: status, bootstrapError: error }),

  // ---- 新版临时 UI 状态 ----
  excludedShopIds: new Set(),
  excludeShop: (id) => {
    const next = new Set(get().excludedShopIds);
    next.add(id);
    set({ excludedShopIds: next });
  },
  clearExcludedShops: () => set({ excludedShopIds: new Set() }),
  activeDialog: null,
  openDialog: (type, entityId = null) => set({ activeDialog: { type, entityId } }),
  closeDialog: () => set({ activeDialog: null }),

  // ---- 推荐 ----
  selectedCategory: '',
  setSelectedCategory: (cat) => set({ selectedCategory: cat, excludedShopIds: new Set() }),
}));
