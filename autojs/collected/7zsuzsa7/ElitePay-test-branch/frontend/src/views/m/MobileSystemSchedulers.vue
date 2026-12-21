<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mSchedulers.back') }}</button>
      <span class="m-top__title">{{ $t('mSchedulers.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <div class="toolbar">
        <button class="btn btn--primary" :disabled="loading" @click="load">
          {{ loading ? $t('common.loading') : $t('common.refresh') }}
        </button>
        <span v-if="lastRefresh" class="refresh">{{ $t('mSchedulers.lastRefresh', { time: fmtTime(lastRefresh) }) }}</span>
      </div>

      <p v-if="error" class="err">{{ error }}</p>
      <p v-if="loading && !data" class="muted">{{ $t('common.loading') }}</p>

      <template v-if="data">
        <!-- Backend process -->
        <section class="card" v-if="data.backend">
          <div class="card__head">
            <h2 class="card__title">{{ $t('mSchedulers.backendProcess') }}</h2>
            <span class="chip chip--ok">{{ $t('mSchedulers.running') }}</span>
          </div>
          <div class="rows">
            <div class="row"><span class="lbl">{{ $t('mSchedulers.nodeEnv') }}</span><span class="val">{{ data.backend.node_env || '—' }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.port') }}</span><span class="val">{{ data.backend.port ?? '—' }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.nodeVersion') }}</span><span class="val">{{ data.backend.node_version || '—' }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.uptime') }}</span><span class="val">{{ fmtUptime(data.backend.uptime_seconds) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.startedAt') }}</span><span class="val">{{ fmtTime(data.backend.started_at) }}</span></div>
          </div>
        </section>

        <!-- releaseHeldTasks -->
        <section class="card" v-if="data.releaseHeldTasks">
          <div class="card__head">
            <h2 class="card__title">{{ $t('mSchedulers.releaseHeldTasks') }}</h2>
            <span class="chip" :class="data.releaseHeldTasks.status === 'running' ? 'chip--ok' : 'chip--danger'">
              {{ data.releaseHeldTasks.status === 'running' ? $t('mSchedulers.running') : $t('mSchedulers.stopped') }}
            </span>
          </div>
          <div class="rows">
            <div class="row"><span class="lbl">{{ $t('mSchedulers.interval') }}</span><span class="val">{{ fmtInterval(data.releaseHeldTasks.interval_seconds) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.startedAt') }}</span><span class="val">{{ fmtTime(data.releaseHeldTasks.started_at) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.lastRun') }}</span><span class="val">{{ fmtTime(data.releaseHeldTasks.last_run_at) }}</span></div>
            <div class="row" v-if="data.releaseHeldTasks.last_error">
              <span class="lbl">{{ $t('mSchedulers.lastError') }}</span><span class="val val--err">{{ data.releaseHeldTasks.last_error }}</span>
            </div>
          </div>
        </section>

        <!-- geelarkWorker -->
        <section class="card" v-if="data.geelarkWorker">
          <div class="card__head">
            <h2 class="card__title">{{ $t('mSchedulers.geelarkWorker') }}</h2>
            <span class="chip" :class="data.geelarkWorker.running ? 'chip--ok' : 'chip--danger'">
              {{ data.geelarkWorker.running ? $t('mSchedulers.running') : $t('mSchedulers.stopped') }}
            </span>
          </div>
          <div class="rows">
            <div class="row">
              <span class="lbl">{{ $t('mSchedulers.busyState') }}</span>
              <span class="val">
                <span class="chip" :class="data.geelarkWorker.busy ? 'chip--warn' : 'chip'">
                  {{ data.geelarkWorker.busy ? $t('mSchedulers.processing') : $t('mSchedulers.idle') }}
                </span>
              </span>
            </div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.pollInterval') }}</span><span class="val">{{ fmtInterval(data.geelarkWorker.poll_interval_seconds) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.startedAt') }}</span><span class="val">{{ fmtTime(data.geelarkWorker.started_at) }}</span></div>
          </div>
        </section>

        <!-- callbackRetry -->
        <section class="card" v-if="data.callbackRetry">
          <div class="card__head">
            <h2 class="card__title">{{ $t('mSchedulers.callbackRetry') }}</h2>
            <span class="chip" :class="data.callbackRetry.started_at ? 'chip--ok' : 'chip--danger'">
              {{ data.callbackRetry.started_at ? $t('mSchedulers.running') : $t('mSchedulers.stopped') }}
            </span>
          </div>
          <div class="rows">
            <div class="row"><span class="lbl">{{ $t('mSchedulers.interval') }}</span><span class="val">{{ fmtInterval(data.callbackRetry.interval_seconds) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.maxAttempts') }}</span><span class="val">{{ data.callbackRetry.max_attempts ?? '—' }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.startedAt') }}</span><span class="val">{{ fmtTime(data.callbackRetry.started_at) }}</span></div>
          </div>
        </section>

        <!-- usdtMonitor -->
        <section class="card" v-if="data.usdtMonitor">
          <div class="card__head">
            <h2 class="card__title">{{ $t('mSchedulers.usdtMonitor') }}</h2>
            <span class="chip" :class="data.usdtMonitor.enabled ? 'chip--ok' : 'chip--danger'">
              {{ data.usdtMonitor.enabled ? $t('mSchedulers.enabled') : $t('mSchedulers.disabled') }}
            </span>
          </div>
          <div class="rows">
            <div class="row"><span class="lbl">{{ $t('mSchedulers.interval') }}</span><span class="val">{{ fmtIntervalMs(data.usdtMonitor.interval_ms) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.startedAt') }}</span><span class="val">{{ fmtTime(data.usdtMonitor.started_at) }}</span></div>
            <div class="row"><span class="lbl">{{ $t('mSchedulers.lastRun') }}</span><span class="val">{{ fmtTime(data.usdtMonitor.last_run_at) }}</span></div>
            <div class="row" v-if="data.usdtMonitor.last_error">
              <span class="lbl">{{ $t('mSchedulers.lastError') }}</span><span class="val val--err">{{ data.usdtMonitor.last_error }}</span>
            </div>
          </div>
        </section>
      </template>

      <p v-if="!loading && !data && !error" class="muted">{{ $t('common.noData') }}</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const data = ref(null);
const loading = ref(false);
const error = ref('');
const lastRefresh = ref(null);

function fmtTime(t) {
  if (!t) return '—';
  const d = new Date(t);
  if (isNaN(d.getTime())) return '—';
  return d.toLocaleString();
}

function fmtUptime(secs) {
  const s = Number(secs);
  if (!Number.isFinite(s) || s < 0) return '—';
  const d = Math.floor(s / 86400);
  const h = Math.floor((s % 86400) / 3600);
  const m = Math.floor((s % 3600) / 60);
  const sec = Math.floor(s % 60);
  if (d > 0) return `${d}d ${h}h`;
  if (h > 0) return `${h}h ${m}m`;
  if (m > 0) return `${m}m ${sec}s`;
  return `${sec}s`;
}

function fmtInterval(secs) {
  const s = Number(secs);
  if (!Number.isFinite(s) || s <= 0) return '—';
  return `${s}s`;
}

function fmtIntervalMs(ms) {
  const n = Number(ms);
  if (!Number.isFinite(n) || n <= 0) return '—';
  return n >= 1000 ? `${(n / 1000).toLocaleString()}s` : `${n}ms`;
}

async function load() {
  loading.value = true;
  error.value = '';
  try {
    data.value = await adminApi.getSchedulerStatus();
    lastRefresh.value = new Date();
  } catch (e) {
    error.value = e.message || t('mSchedulers.loadFailed');
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

<style scoped>
.m-page {
  background: #f4f7f6;
  min-height: 100dvh;
  display: flex;
  flex-direction: column;
}
.m-top {
  display: flex;
  align-items: center;
  background: #0f766e;
  color: #fff;
  height: 48px;
  padding: 0 8px;
}
.m-top__back {
  background: none;
  border: none;
  color: #fff;
  font-size: 16px;
  padding: 6px 10px;
}
.m-top__title {
  flex: 1;
  text-align: center;
  font-size: 17px;
  font-weight: 600;
}
.m-top__spacer {
  width: 56px;
}
.m-body {
  flex: 1;
  padding: 14px;
  overflow-y: auto;
}
.toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}
.refresh {
  font-size: 12px;
  color: #8a93a6;
}
.card {
  background: #fff;
  border-radius: 14px;
  padding: 14px;
  margin-bottom: 12px;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06);
}
.card__head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
}
.card__title {
  margin: 0;
  font-size: 15px;
  font-weight: 600;
  color: #134e4a;
}
.rows {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.row {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  font-size: 13px;
}
.lbl {
  color: #5a6478;
  flex-shrink: 0;
}
.val {
  color: #134e4a;
  font-weight: 600;
  text-align: right;
  word-break: break-word;
}
.val--err {
  color: #e64340;
  font-weight: 500;
}
.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
  font-weight: 600;
}
.chip--ok {
  background: #e6f7f0;
  color: #0e8a63;
}
.chip--danger {
  background: #fdeaea;
  color: #e64340;
}
.chip--warn {
  background: #fff4e5;
  color: #d98300;
}
.muted {
  color: #8a93a6;
  font-size: 14px;
  text-align: center;
  margin: 24px 0;
}
.err {
  color: #e64340;
  font-size: 13px;
  margin: 0 0 12px;
}
</style>
