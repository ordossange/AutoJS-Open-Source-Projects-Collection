<template>
  <div class="stack">
    <div class="panel table-toolbar log-toolbar">
      <button @click="load" :disabled="loading">{{ loading ? $t('common.loading') : $t('common.refresh') }}</button>
      <select v-model="filters.success" @change="search">
        <option value="">{{ $t('callbackLogs.allStatus') }}</option>
        <option value="true">{{ $t('callbackLogs.success') }}</option>
        <option value="false">{{ $t('callbackLogs.failed') }}</option>
      </select>
      <input v-model="filters.date_from" type="date" class="log-date" @change="search" />
      <input v-model="filters.date_to" type="date" class="log-date" @change="search" />
      <input v-model.trim="filters.order_no" :placeholder="$t('callbackLogs.searchPlaceholder')" class="log-search" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <div v-if="loading && !list.length" class="cb-empty">{{ $t('common.loading') }}</div>
      <table v-else class="cb-table">
        <thead>
          <tr>
            <th>{{ $t('callbackLogs.orderNo') }}</th>
            <th>{{ $t('callbackLogs.merchant') }}</th>
            <th>{{ $t('callbackLogs.notifyUrl') }}</th>
            <th>{{ $t('callbackLogs.responseStatus') }}</th>
            <th style="text-align:center">{{ $t('callbackLogs.success') }}</th>
            <th>{{ $t('callbackLogs.errorMessage') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length && !loading">
            <td colspan="8" class="cb-empty">{{ $t('callbackLogs.noData') }}</td>
          </tr>
          <tr v-for="row in list" :key="row.id" :class="!row.success ? 'cb-row-failed' : ''">
            <td class="cb-order">{{ row.order_no }}</td>
            <td class="cb-meta">{{ row.merchant_name || '—' }}</td>
            <td class="cb-url" :title="row.notify_url">{{ row.notify_url }}</td>
            <td class="cb-status" :class="row.response_status === 200 ? 'cb-ok' : 'cb-err'">{{ row.response_status || '—' }}</td>
            <td style="text-align:center">
              <span v-if="row.success" class="cb-badge cb-badge-ok">✓</span>
              <span v-else class="cb-badge cb-badge-fail">✗</span>
            </td>
            <td class="cb-error">{{ row.error_message || '—' }}</td>
            <td class="cb-date">{{ fmtDate(row.created_at) }}</td>
            <td>
              <button class="cb-retry-btn" :disabled="retrying === row.id" @click="retry(row)">
                <span v-if="retrying === row.id" class="spinner"></span>
                {{ $t('callbackLogs.retry') }}
              </button>
            </td>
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
const retrying = ref(null);
const filters  = ref({ success: '', order_no: '', date_from: '', date_to: '' });
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const p = n => String(n).padStart(2, '0');
  return `${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

async function load() {
  loading.value = true;
  try {
    const data = await adminApi.getCallbackLogs({ ...filters.value, page: page.value, page_size: pageSize.value });
    list.value  = data.list || [];
    total.value = data.total || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

async function retry(row) {
  retrying.value = row.id;
  try {
    const result = await adminApi.retryCallback(row.id);
    row.success         = result.success;
    row.response_status = result.response_status;
    row.error_message   = result.error || null;
    toast(result.success ? t('callbackLogs.retrySuccess') : t('callbackLogs.retryFailed'),
          result.success ? 'success' : 'error');
  } catch (e) { toast(e.message, 'error'); }
  finally { retrying.value = null; }
}

function search()      { page.value = 1; load(); }
function changePage(p) { page.value = p; load(); }
onMounted(load);
</script>

<style scoped>
.cb-table { width:100%; white-space:nowrap; }
.cb-table th, .cb-table td { vertical-align:middle; }
.cb-empty  { text-align:center; color:#94a3b8; padding:40px; font-size:13px; }
.cb-order  { font-size:12px; font-family:monospace; }
.cb-meta   { font-size:12px; color:#64748b; }
.cb-url    { font-size:11px; color:#64748b; max-width:200px; overflow:hidden; text-overflow:ellipsis; }
.cb-status { font-size:12px; font-weight:600; }
.cb-ok  { color:#16a34a; }
.cb-err { color:#dc2626; }
.cb-badge { display:inline-block; width:22px; height:22px; border-radius:50%; font-size:12px; font-weight:700; text-align:center; line-height:22px; }
.cb-badge-ok   { background:#dcfce7; color:#166534; }
.cb-badge-fail { background:#fee2e2; color:#991b1b; }
.cb-error { font-size:11px; color:#dc2626; max-width:160px; white-space:normal; }
.cb-date  { font-size:12px; color:#94a3b8; }
.cb-row-failed td { background:#fff7f7; }
.cb-retry-btn { height:26px; padding:0 10px; font-size:12px; display:inline-flex; align-items:center; gap:4px; }
</style>
