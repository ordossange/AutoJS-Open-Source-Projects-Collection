import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// Portal dev server: port 5174, proxies /api to the Spring Boot server on 8080.
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5174,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
