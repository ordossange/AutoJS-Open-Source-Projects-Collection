import { defineConfig } from "vite";

const DEPLOY_BASE = "/tiktok_auto/";

export default defineConfig(({ command }) => ({
  // Keep dev server on "/" for local debugging; build output is served from "/tiktok_auto/".
  base: command === "build" ? DEPLOY_BASE : "/",
  server: {
    proxy: {
      "/api": {
        target: "http://localhost:8000",
        changeOrigin: true,
        ws: true,
        rewrite: (path) => path.replace(/^\/api/, ""),
      },
      "/tiktok_auto/api": {
        target: "http://localhost:8000",
        changeOrigin: true,
        ws: true,
        rewrite: (path) => path.replace(/^\/tiktok_auto\/api/, ""),
      },
    },
  },
}));
