<template>
  <div class="stack">

    <!-- ══ Summary cards ══ -->
    <div class="sc-cards">
      <div class="sc-card">
        <div class="sc-card-value" :class="runningCount > 0 ? 'sc-val-ok' : 'sc-val-warn'">{{ runningCount }}</div>
        <div class="sc-card-label">{{ $t('schedulerStatus.runningSchedulers') }}</div>
      </div>
      <div class="sc-card">
        <div class="sc-card-value">{{ uptimeDisplay }}</div>
        <div class="sc-card-label">{{ $t('schedulerStatus.backendUptime') }}</div>
      </div>
      <div class="sc-card">
        <div class="sc-card-value sc-val-env">{{ data?.backend?.node_env ?? '—' }}</div>
        <div class="sc-card-label">{{ $t('schedulerStatus.environment') }}</div>
      </div>
      <div class="sc-card">
        <div class="sc-card-value">{{ data?.backend?.port ?? '—' }}</div>
        <div class="sc-card-label">{{ $t('schedulerStatus.apiPort') }}</div>
      </div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel sc-toolbar">
      <button @click="load" :disabled="loading" class="sc-refresh-btn">
        <span v-if="loading">{{ $t('common.loading') }}</span>
        <span v-else>{{ $t('common.refresh') }}</span>
      </button>
      <span v-if="lastRefreshed" class="sc-refreshed">
        {{ $t('schedulerStatus.lastRefreshed') }}: {{ lastRefreshed }}
      </span>
    </div>

    <!-- ══ Error ══ -->
    <div v-if="error" class="panel sc-error">
      <span>{{ $t('schedulerStatus.loadError') }}: {{ error }}</span>
      <button @click="load">{{ $t('schedulerStatus.retry') }}</button>
    </div>

    <div v-if="loading && !data" class="panel sc-loading">{{ $t('common.loading') }}</div>

    <template v-if="!loading && data">

      <!-- ══ Scheduler cards ══ -->
      <div class="sc-scheduler-grid">

        <!-- releaseHeldTasks -->
        <div class="panel sc-scheduler-card">
          <div class="sc-sched-header">
            <div>
              <div class="sc-sched-name">{{ $t('schedulerStatus.releaseHeldTasks') }}</div>
              <div class="sc-sched-key">{{ $t('schedulerStatus.releaseHeldTasksKey') }}</div>
            </div>
            <span class="sc-badge" :class="data.releaseHeldTasks.status === 'running' ? 'sc-badge-running' : 'sc-badge-stopped'">
              {{ data.releaseHeldTasks.status === 'running' ? $t('schedulerStatus.running') : $t('schedulerStatus.stopped') }}
            </span>
          </div>
          <table class="sc-info-table">
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.intervalSeconds') }}</td>
              <td>{{ data.releaseHeldTasks.interval_seconds }}s</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.startedAt') }}</td>
              <td class="sc-date">{{ fmtDate(data.releaseHeldTasks.started_at) }}</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.lastRunAt') }}</td>
              <td class="sc-date">{{ fmtDate(data.releaseHeldTasks.last_run_at) }}</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.lastError') }}</td>
              <td :class="data.releaseHeldTasks.last_error ? 'sc-error-text' : 'sc-none-text'">
                {{ data.releaseHeldTasks.last_error || $t('schedulerStatus.noError') }}
              </td>
            </tr>
          </table>
        </div>

        <!-- geelarkWorker -->
        <div v-if="data.geelarkWorker" class="panel sc-scheduler-card">
          <div class="sc-sched-header">
            <div>
              <div class="sc-sched-name">GPO Payout Worker</div>
              <div class="sc-sched-key">geelarkWorker</div>
            </div>
            <span class="sc-badge" :class="data.geelarkWorker.running ? (data.geelarkWorker.busy ? 'sc-badge-busy' : 'sc-badge-running') : 'sc-badge-stopped'">
              {{ data.geelarkWorker.running ? (data.geelarkWorker.busy ? $t('schedulerStatus.busy') : $t('schedulerStatus.running')) : $t('schedulerStatus.stopped') }}
            </span>
          </div>
          <table class="sc-info-table">
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.pollInterval') }}</td>
              <td>{{ data.geelarkWorker.poll_interval_seconds }}s</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.startedAt') }}</td>
              <td class="sc-date">{{ fmtDate(data.geelarkWorker.started_at) }}</td>
            </tr>
          </table>
        </div>

        <!-- callbackRetry -->
        <div v-if="data.callbackRetry" class="panel sc-scheduler-card">
          <div class="sc-sched-header">
            <div>
              <div class="sc-sched-name">{{ $t('schedulerStatus.callbackRetryName') }}</div>
              <div class="sc-sched-key">callbackRetry</div>
            </div>
            <span class="sc-badge" :class="data.callbackRetry.started_at ? 'sc-badge-running' : 'sc-badge-stopped'">
              {{ data.callbackRetry.started_at ? $t('schedulerStatus.running') : $t('schedulerStatus.stopped') }}
            </span>
          </div>
          <table class="sc-info-table">
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.pollInterval') }}</td>
              <td>{{ data.callbackRetry.interval_seconds }}s</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.maxRetries') }}</td>
              <td>{{ data.callbackRetry.max_attempts }} {{ $t('schedulerStatus.times') }}</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.startedAt') }}</td>
              <td class="sc-date">{{ fmtDate(data.callbackRetry.started_at) }}</td>
            </tr>
          </table>
        </div>

        <!-- usdtMonitor -->
        <div class="panel sc-scheduler-card">
          <div class="sc-sched-header">
            <div>
              <div class="sc-sched-name">{{ $t('schedulerStatus.usdtMonitor') }}</div>
              <div class="sc-sched-key">{{ $t('schedulerStatus.usdtMonitorKey') }}</div>
            </div>
            <span class="sc-badge" :class="data.usdtMonitor.enabled ? 'sc-badge-running' : 'sc-badge-disabled'">
              {{ data.usdtMonitor.enabled ? $t('schedulerStatus.running') : $t('schedulerStatus.disabled') }}
            </span>
          </div>
          <table class="sc-info-table">
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.intervalMs') }}</td>
              <td>{{ data.usdtMonitor.interval_ms?.toLocaleString() ?? '—' }} ms</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.startedAt') }}</td>
              <td class="sc-date">{{ fmtDate(data.usdtMonitor.started_at) }}</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.lastRunAt') }}</td>
              <td class="sc-date">{{ fmtDate(data.usdtMonitor.last_run_at) }}</td>
            </tr>
            <tr>
              <td class="sc-info-label">{{ $t('schedulerStatus.lastError') }}</td>
              <td :class="data.usdtMonitor.last_error ? 'sc-error-text' : 'sc-none-text'">
                {{ data.usdtMonitor.last_error || $t('schedulerStatus.noError') }}
              </td>
            </tr>
          </table>
        </div>

      </div>

      <!-- ══ Backend Process card ══ -->
      <div class="panel sc-backend-card">
        <div class="sc-sched-header">
          <div>
            <div class="sc-sched-name">{{ $t('schedulerStatus.backend') }}</div>
          </div>
          <span class="sc-badge sc-badge-running">{{ $t('schedulerStatus.backendStatus') }}</span>
        </div>
        <div class="sc-backend-grid">
          <div class="sc-backend-row">
            <span class="sc-info-label">{{ $t('schedulerStatus.uptimeSeconds') }}</span>
            <span class="sc-backend-val">{{ fmtUptime(data.backend.uptime_seconds) }}</span>
          </div>
          <div class="sc-backend-row">
            <span class="sc-info-label">{{ $t('schedulerStatus.startedAt') }}</span>
            <span class="sc-backend-val sc-date">{{ fmtDate(data.backend.started_at) }}</span>
          </div>
          <div class="sc-backend-row">
            <span class="sc-info-label">{{ $t('schedulerStatus.nodeEnv') }}</span>
            <span class="sc-backend-val"><code class="sc-code">{{ data.backend.node_env }}</code></span>
          </div>
          <div class="sc-backend-row">
            <span class="sc-info-label">{{ $t('schedulerStatus.port') }}</span>
            <span class="sc-backend-val"><code class="sc-code">{{ data.backend.port }}</code></span>
          </div>
          <div class="sc-backend-row">
            <span class="sc-info-label">{{ $t('schedulerStatus.nodeVersion') }}</span>
            <span class="sc-backend-val"><code class="sc-code">{{ data.backend.node_version ?? '—' }}</code></span>
          </div>
        </div>
      </div>

    </template>

  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const { t } = useI18n();

const data = ref(null);
const loading = ref(false);
const error = ref('');
const lastRefreshed = ref('');

const runningCount = computed(() => {
  if (!data.value) return 0;
  let count = 0;
  if (data.value.releaseHeldTasks?.status === 'running') count++;
  if (data.value.callbackRetry?.started_at) count++;
  if (data.value.usdtMonitor?.enabled) count++;
  if (data.value.geelarkWorker?.running) count++;
  return count;
});

const uptimeDisplay = computed(() => {
  if (!data.value?.backend?.uptime_seconds) return '—';
  return fmtUptime(data.value.backend.uptime_seconds);
});

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const pad = (n) => String(n).padStart(2, '0');
  return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}:${pad(d.getSeconds())}`;
}

function fmtUptime(seconds) {
  const d = Math.floor(seconds / 86400);
  const h = Math.floor((seconds % 86400) / 3600);
  const m = Math.floor((seconds % 3600) / 60);
  const s = seconds % 60;
  if (d > 0) return `${d}d ${h}h`;
  if (h > 0) return `${h}h ${m}m`;
  if (m > 0) return `${m}m ${s}s`;
  return `${s}s`;
}

async function load() {
  loading.value = true;
  error.value = '';
  try {
    data.value = await adminApi.getSchedulerStatus();
    const now = new Date();
    const pad = (n) => String(n).padStart(2, '0');
    lastRefreshed.value = `${pad(now.getHours())}:${pad(now.getMinutes())}:${pad(now.getSeconds())}`;
  } catch (e) {
    error.value = e.message;
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

<style scoped>
/* ── Summary cards ── */
.sc-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 12px;
}

@media (max-width: 768px) {
  .sc-cards { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 480px) {
  .sc-cards { grid-template-columns: 1fr; }
}

.sc-card {
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  padding: 16px 20px;
  text-align: center;
}

.sc-card-value {
  font-size: 26px;
  font-weight: 700;
  color: #1e293b;
  line-height: 1.2;
}

.sc-card-label {
  font-size: 12px;
  color: #64748b;
  margin-top: 4px;
}

.sc-val-ok   { color: #16a34a; }
.sc-val-warn { color: #dc2626; }
.sc-val-env  { font-size: 16px; color: #7c3aed; }

/* ── Toolbar ── */
.sc-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
}

.sc-refresh-btn {
  height: 32px;
  padding: 0 16px;
  font-size: 13px;
}

.sc-refreshed {
  font-size: 12px;
  color: #94a3b8;
}

/* ── Error / Loading ── */
.sc-error {
  display: flex;
  align-items: center;
  gap: 12px;
  color: #dc2626;
  font-size: 13px;
}

.sc-loading {
  text-align: center;
  color: #94a3b8;
  padding: 40px;
  font-size: 13px;
}

/* ── Scheduler card grid ── */
.sc-scheduler-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
}

@media (max-width: 768px) {
  .sc-scheduler-grid { grid-template-columns: 1fr; }
}

.sc-scheduler-card { padding: 20px; }

.sc-sched-header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  margin-bottom: 16px;
  gap: 8px;
}

.sc-sched-name {
  font-size: 14px;
  font-weight: 600;
  color: #111827;
  line-height: 1.4;
}

.sc-sched-key {
  font-size: 11px;
  font-family: ui-monospace, 'Cascadia Code', Menlo, monospace;
  color: #94a3b8;
  margin-top: 2px;
}

/* ── Status badge ── */
.sc-badge {
  display: inline-block;
  padding: 3px 10px;
  border-radius: 99px;
  font-size: 11px;
  font-weight: 600;
  white-space: nowrap;
  flex-shrink: 0;
}

.sc-badge-running  { background: #dcfce7; color: #166534; }
.sc-badge-stopped  { background: #fee2e2; color: #991b1b; }
.sc-badge-disabled { background: #f1f5f9; color: #64748b; }
.sc-badge-busy     { background: #dbeafe; color: #1d4ed8; }

/* ── Info table ── */
.sc-info-table { width: 100%; border-collapse: collapse; }

.sc-info-label {
  font-size: 12px;
  color: #64748b;
  padding: 5px 20px 5px 0;
  white-space: nowrap;
  vertical-align: top;
  width: 110px;
}

.sc-date { font-size: 12px; color: #64748b; font-variant-numeric: tabular-nums; }
.sc-error-text { color: #dc2626; font-size: 12px; }
.sc-none-text  { color: #94a3b8; font-size: 12px; }

/* ── Backend card ── */
.sc-backend-card { padding: 20px; }

.sc-backend-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px 24px;
  margin-top: 4px;
}

@media (max-width: 768px) {
  .sc-backend-grid { grid-template-columns: repeat(2, 1fr); }
}

.sc-backend-row {
  display: flex;
  flex-direction: column;
  gap: 3px;
}

.sc-backend-val {
  font-size: 13px;
  font-weight: 600;
  color: #1e293b;
}

.sc-code {
  font-size: 12px;
  font-family: ui-monospace, 'Cascadia Code', Menlo, monospace;
  background: #f1f5f9;
  padding: 1px 6px;
  border-radius: 3px;
}
</style>
