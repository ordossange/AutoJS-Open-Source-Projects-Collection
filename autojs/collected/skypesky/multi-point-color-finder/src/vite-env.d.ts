/// <reference types="vite/client" />

// Tauri v2 Window 扩展
interface TauriWindow {
  __TAURI__?: {
    invoke?: <T>(cmd: string, args?: Record<string, unknown>) => Promise<T>;
    core?: {
      invoke?: <T>(cmd: string, args?: Record<string, unknown>) => Promise<T>;
    };
  };
}

declare global {
  interface Window extends TauriWindow {}
}

export {};
