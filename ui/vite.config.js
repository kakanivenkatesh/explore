import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// One origin for the browser (localhost:5173):
//   /api -> backend     (:8080)  certifications, modules, chapters
//   /mcp -> mcp-server  (:8001)  JSON-RPC tools (used by the "MCP tools" tab)
export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      '/api': { target: process.env.API_URL || 'http://localhost:8080', changeOrigin: true },
      '/mcp': { target: process.env.MCP_URL || 'http://localhost:8001', changeOrigin: true },
    },
  },
})
