<template>
  <div class="stack">
    <div class="panel table-toolbar log-toolbar">
      <button @click="load" :disabled="loading">{{ loading ? $t('common.loading') : $t('common.refresh') }}</button>
      <select v-model="filters.actor_type" @change="search">
        <option value="">{{ $t('taskLogs.allActors') }}</option>
        <option v-for="actor in actorTypes" :key="actor" :value="actor">{{ $t(`taskLogs.actors.${actor}`) }}</option>
      </select>
      <input v-model.trim="filters.task_id" :placeholder="$t('taskLogs.taskId')" class="log-input-sm" @keyup.enter="search" />
      <input v-model="filters.date_from" type="date" class="log-date" @change="search" />
      <input v-model="filters.date_to" type="date" class="log-date" @change="search" />
      <input v-model.trim="filters.action" :placeholder="$t('taskLogs.searchPlaceholder')" class="log-search" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <div v-if="loading && !list.length" class="tl-empty">{{ $t('common.loading') }}</div>
      <table v-else class="tl-table">
        <thead>
          <tr>
            <th>{{ $t('taskLogs.taskNo') }}</th>
            <th>{{ $t('taskLogs.action') }}</th>
            <th>{{ $t('taskLogs.actorType') }}</th>
            <th>{{ $t('taskLogs.message') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length && !loading">
            <td colspan="5" class="tl-empty">{{ $t('taskLogs.noData') }}</td>
          </tr>
          <tr v-for="row in list" :key="row.id">
            <td>
              <div class="tl-taskno">
                <a v-if="row.task_id" :href="`/ops/task/${row.task_id}`" target="_blank" class="tl-link">{{ row.task_no || `#${row.task_id}` }}</a>
                <span v-else class="tl-meta">—</span>
              </div>
              <div class="tl-account">{{ row.payout_account_no || '' }}</div>
            </td>
            <td><span class="tl-action-badge" :class="`tl-action-${categorize(row.action)}`">{{ actionLabel(row.action) }}</span></td>
            <td><span class="tl-actor" :class="`tl-actor-${row.actor_type}`">{{ actorLabel(row.actor_type) }}</span></td>
            <td class="tl-message">{{ row.message || '—' }}</td>
            <td class="tl-date">{{ fmtDate(row.created_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="total > 0" class="panel pagination">
      <span>{{ $t('common.total') }}: {{ total }}</span>
      <select v-model.number="pageSize" @change="search">
        <option v-for="n in [20, 50, 100, 200]" :key="n" :value="n">{{ n }} {{ $t('common.perPage') }}</option>
      </select>
      <button :disabled="page <= 1" @click="changePage(page - 1)">‹ {{ $t('common.prev') }}</button>
      <span>{{ page }} / {{ totalPages }}</span>
      <button :disabled="page >= totalPages" @click="changePage(page + 1)">{{ $t('common.next') }} ›</button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();
const list    = ref([]);
const total   = ref(0);
const page    = ref(1);
const pageSize = ref(50);
const loading  = ref(false);
const filters  = ref({ task_id: '', action: '', actor_type: '', date_from: '', date_to: '' });
const actorTypes = ['system', 'admin', 'device', 'merchant'];
const KNOWN_ACTIONS = ['claimed', 'created', 'device_released', 'requeue',
  'status_pending', 'status_running', 'status_success', 'status_failed', 'status_manual', 'status_cancelled'];
function actionLabel(action) {
  return KNOWN_ACTIONS.includes(action) ? t(`taskLogs.actions.${action}`) : (action || '—');
}
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const p = n => String(n).padStart(2, '0');
  return `${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

function categorize(action) {
  if (!action) return 'default';
  if (action.includes('success') || action.includes('complete')) return 'success';
  if (action.includes('fail') || action.includes('cancel') || action.includes('error')) return 'fail';
  if (action.includes('force')) return 'warn';
  return 'default';
}

function actorLabel(actor) {
  return actorTypes.includes(actor) ? t(`taskLogs.actors.${actor}`) : (actor || '—');
}

async function load() {
  loading.value = true;
  try {
    const data = await adminApi.getTaskLogs({ ...filters.value, page: page.value, page_size: pageSize.value });
    list.value  = data.list || [];
    total.value = data.total || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

function search()      { page.value = 1; load(); }
function changePage(p) { page.value = p; load(); }
onMounted(load);
</script>

<style scoped>
.tl-table { width:100%; white-space:nowrap; }
.tl-table th, .tl-table td { vertical-align:middle; }
.tl-empty   { text-align:center; color:#94a3b8; padding:40px; font-size:13px; }
.tl-taskno  { font-size:13px; font-weight:600; }
.tl-account { font-size:11px; color:#94a3b8; font-family:monospace; }
.tl-link    { color:#2563eb; text-decoration:none; font-size:12px; }
.tl-link:hover { text-decoration:underline; }
.tl-meta    { color:#94a3b8; }
.tl-action-badge { display:inline-block; padding:2px 8px; border-radius:4px; font-size:11px; font-family:monospace; }
.tl-action-success { background:#dcfce7; color:#166534; }
.tl-action-fail    { background:#fee2e2; color:#991b1b; }
.tl-action-warn    { background:#fef3c7; color:#92400e; }
.tl-action-default { background:#f1f5f9; color:#475569; }
.tl-actor   { display:inline-block; padding:1px 6px; border-radius:4px; font-size:11px; font-weight:600; }
.tl-actor-system  { background:#e0e7ff; color:#3730a3; }
.tl-actor-admin   { background:#fae8ff; color:#7e22ce; }
.tl-actor-device  { background:#dbeafe; color:#1e40af; }
.tl-actor-merchant { background:#dcfce7; color:#166534; }
.tl-message { font-size:12px; color:#64748b; max-width:240px; white-space:normal; }
.tl-date    { font-size:12px; color:#94a3b8; font-variant-numeric:tabular-nums; }
</style>
