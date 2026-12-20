<template>
  <div class="popup">
    <header>
      <h1>AutoJS2</h1>
      <span class="version">v{{ version }}</span>
    </header>

    <!-- 连接状态 -->
    <section class="card">
      <div class="card-title-row">
        <span class="card-title">连接状态</span>
        <button class="btn-sm" @click="refreshStatus">刷新</button>
      </div>
      <div class="status-row">
        <span class="dot" :class="connected ? 'dot--on' : 'dot--off'"></span>
        <span>{{ connected ? '已连接' : '未连接' }}</span>
      </div>
      <div class="server-url">{{ wsUrl }}</div>
    </section>

    <!-- 节点信息 -->
    <section class="card">
      <div class="card-title">节点信息</div>
      <div v-if="profile" class="info-grid">
        <span class="label">名称</span><span class="val">{{ profile.node_name }}</span>
        <span class="label">ID</span><span class="val mono">{{ profile.node_id }}</span>
        <span class="label">类型</span><span class="val">{{ profile.node_type }}</span>
        <span class="label">Token</span><span class="val mono token">{{ profile.node_token || '（未设置）' }}</span>
      </div>
      <div v-else class="muted">加载中...</div>
    </section>

    <!-- WS 日志 -->
    <section class="card logs-card">
      <div class="card-title-row">
        <span class="card-title">WebSocket 日志</span>
        <button class="btn-sm" @click="clearLogs">清空</button>
      </div>
      <div class="logs" ref="logsEl">
        <div
          v-for="(entry, i) in logs"
          :key="i"
          class="log-entry"
          :class="entry.direction === 'sent' ? 'log--sent' : 'log--recv'"
        >
          <span class="log-dir">{{ entry.direction === 'sent' ? '↑' : '↓' }}</span>
          <span class="log-time">{{ formatTime(entry.timestamp) }}</span>
          <span class="log-body">{{ truncate(entry.raw) }}</span>
        </div>
        <div v-if="logs.length === 0" class="muted">暂无日志</div>
      </div>
    </section>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, nextTick } from 'vue';
import { browser } from 'wxt/browser';
import { APP_VERSION, WEBSOCKET_CONN_URL } from '../../consts';
import type { NodeProfile, WSLogEntry } from '../../types';

const version = APP_VERSION ?? '1.0.0';
const wsUrl = WEBSOCKET_CONN_URL;
const connected = ref(false);
const profile = ref<NodeProfile | null>(null);
const logs = ref<WSLogEntry[]>([]);
const logsEl = ref<HTMLDivElement | null>(null);

async function send(type: string, data?: any): Promise<any> {
  return browser.runtime.sendMessage({ type, data });
}

async function refreshStatus(): Promise<void> {
  const resp = await send('get_connection_status');
  connected.value = resp?.data?.connected ?? false;
}

async function loadProfile(): Promise<void> {
  const resp = await send('get_node_profile');
  profile.value = resp?.data ?? null;
}

async function loadLogs(): Promise<void> {
  const resp = await send('get_ws_logs');
  logs.value = resp?.data ?? [];
  await nextTick();
  if (logsEl.value) logsEl.value.scrollTop = logsEl.value.scrollHeight;
}

async function clearLogs(): Promise<void> {
  await send('clear_ws_logs');
  logs.value = [];
}

function formatTime(ts: number): string {
  return new Date(ts).toLocaleTimeString('zh-CN', { hour12: false });
}

function truncate(s: string, max = 160): string {
  return s.length > max ? s.slice(0, max) + '…' : s;
}

onMounted(async () => {
  await Promise.all([refreshStatus(), loadProfile(), loadLogs()]);
  setInterval(async () => {
    await refreshStatus();
    await loadLogs();
  }, 3000);
});
</script>

<style scoped>
* { box-sizing: border-box; margin: 0; padding: 0; }

.popup {
  width: 420px;
  font-family: 'Segoe UI', system-ui, sans-serif;
  font-size: 13px;
  background: #0f1117;
  color: #e2e8f0;
  padding: 14px;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

header {
  display: flex;
  align-items: baseline;
  gap: 8px;
}
h1 { font-size: 17px; font-weight: 700; color: #7dd3fc; letter-spacing: .5px; }
.version { font-size: 11px; color: #64748b; }

.card {
  background: #1e2433;
  border: 1px solid #2d3748;
  border-radius: 8px;
  padding: 10px 14px;
}

.card-title {
  font-size: 11px;
  font-weight: 600;
  color: #94a3b8;
  text-transform: uppercase;
  letter-spacing: .5px;
  margin-bottom: 7px;
}
.card-title-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 7px;
}

.status-row { display: flex; align-items: center; gap: 8px; margin-bottom: 5px; }
.dot { width: 8px; height: 8px; border-radius: 50%; flex-shrink: 0; }
.dot--on { background: #4ade80; box-shadow: 0 0 6px #4ade80; }
.dot--off { background: #ef4444; }

.server-url {
  font-size: 11px;
  font-family: monospace;
  color: #60a5fa;
  word-break: break-all;
  padding: 3px 6px;
  background: #151b28;
  border-radius: 4px;
  border: 1px solid #2d3748;
}

.info-grid { display: grid; grid-template-columns: 52px 1fr; gap: 5px 10px; align-items: start; }
.label { color: #64748b; font-size: 11px; padding-top: 1px; }
.val { color: #e2e8f0; word-break: break-all; }
.mono { font-family: monospace; font-size: 11px; }
.token { color: #fbbf24; }

.btn-sm {
  padding: 2px 10px;
  font-size: 11px;
  background: #2d3748;
  border: 1px solid #4a5568;
  border-radius: 4px;
  color: #cbd5e1;
  cursor: pointer;
  flex-shrink: 0;
}
.btn-sm:hover { background: #3d4f6b; }

.logs-card { display: flex; flex-direction: column; }
.logs {
  height: 260px;
  overflow-y: scroll;
  display: flex;
  flex-direction: column;
  gap: 3px;
  scrollbar-width: thin;
  scrollbar-color: #3d4f6b #151b28;
}
.logs::-webkit-scrollbar { width: 6px; }
.logs::-webkit-scrollbar-track { background: #151b28; border-radius: 3px; }
.logs::-webkit-scrollbar-thumb { background: #3d4f6b; border-radius: 3px; }
.logs::-webkit-scrollbar-thumb:hover { background: #4a6080; }

.log-entry {
  display: grid;
  grid-template-columns: 14px 62px 1fr;
  gap: 5px;
  font-size: 11px;
  line-height: 1.4;
  padding: 3px 0;
  border-bottom: 1px solid #1a2030;
}
.log--sent .log-dir { color: #60a5fa; }
.log--recv .log-dir { color: #34d399; }
.log-time { color: #475569; }
.log-body { word-break: break-all; color: #94a3b8; }

.muted { color: #475569; font-size: 11px; }
</style>
