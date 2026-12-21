<template>
  <div class="stack">
    <div class="panel table-toolbar log-toolbar">
      <button @click="load" :disabled="loading">{{ loading ? $t('common.loading') : $t('common.refresh') }}</button>
      <select v-model="filters.response_status" @change="search">
        <option value="">{{ $t('apiLogs.allStatus') }}</option>
        <option value="200">200</option>
        <option value="400">400</option>
        <option value="401">401</option>
        <option value="500">500</option>
      </select>
      <input v-model.trim="filters.merchant_id" :placeholder="$t('common.merchantId')" class="log-input-sm" @keyup.enter="search" />
      <input v-model="filters.date_from" type="date" class="log-date" @change="search" />
      <input v-model="filters.date_to" type="date" class="log-date" @change="search" />
      <input v-model.trim="filters.keyword" :placeholder="$t('apiLogs.searchPlaceholder')" class="log-search" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <div v-if="loading && !list.length" class="al-empty">{{ $t('common.loading') }}</div>
      <table v-else class="al-table">
        <thead>
          <tr>
            <th>{{ $t('apiLogs.merchant') }}</th>
            <th>{{ $t('apiLogs.method') }}</th>
            <th>{{ $t('apiLogs.path') }}</th>
            <th>{{ $t('apiLogs.responseStatus') }}</th>
            <th>{{ $t('apiLogs.latency') }}</th>
            <th>{{ $t('apiLogs.ip') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length && !loading">
            <td colspan="8" class="al-empty">{{ $t('apiLogs.noData') }}</td>
          </tr>
          <tr v-for="row in list" :key="row.id">
            <td class="al-merchant">{{ row.merchant_name || '—' }}</td>
            <td><span class="al-method" :class="`al-method-${row.method?.toLowerCase()}`">{{ row.method }}</span></td>
            <td class="al-path">{{ row.path }}</td>
            <td class="al-status" :class="row.response_status >= 400 ? 'al-err' : 'al-ok'">{{ row.response_status }}</td>
            <td class="al-latency">{{ row.latency_ms != null ? row.latency_ms + 'ms' : '—' }}</td>
            <td class="al-ip">{{ row.ip || '—' }}</td>
            <td class="al-date">{{ fmtDate(row.created_at) }}</td>
            <td>
              <button class="al-detail-btn" @click="openDetail(row)">{{ $t('apiLogs.viewDetail') }}</button>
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

    <!-- Detail Modal -->
    <div v-if="detailRow" class="modal-overlay" @click.self="detailRow = null">
      <div class="modal al-modal">
        <div class="al-modal-header">
          <span class="al-method" :class="`al-method-${detailRow.method?.toLowerCase()}`">{{ detailRow.method }}</span>
          <span class="al-modal-path">{{ detailRow.path }}</span>
          <button class="al-modal-close" @click="detailRow = null">✕</button>
        </div>
        <div class="al-modal-body">
          <div class="al-modal-section">
            <div class="al-modal-label">{{ $t('apiLogs.requestBody') }}</div>
            <pre class="al-pre">{{ prettyJson(detailRow.request_body) }}</pre>
          </div>
          <div class="al-modal-section">
            <div class="al-modal-label">{{ $t('apiLogs.responseBody') }}</div>
            <pre class="al-pre">{{ prettyJson(detailRow.response_body) }}</pre>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';

const { toast } = useToast();
const list      = ref([]);
const total     = ref(0);
const page      = ref(1);
const pageSize  = ref(50);
const loading   = ref(false);
const detailRow = ref(null);
const filters   = ref({ merchant_id: '', response_status: '', keyword: '', date_from: '', date_to: '' });
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const p = n => String(n).padStart(2, '0');
  return `${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

function prettyJson(v) {
  if (!v) return '—';
  try { return JSON.stringify(JSON.parse(v), null, 2); }
  catch { return v; }
}

async function openDetail(row) {
  try {
    detailRow.value = await adminApi.getApiLog(row.id);
  } catch { detailRow.value = row; }
}

async function load() {
  loading.value = true;
  try {
    const data = await adminApi.getApiLogs({ ...filters.value, page: page.value, page_size: pageSize.value });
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
.al-table { width:100%; white-space:nowrap; }
.al-table th, .al-table td { vertical-align:middle; }
.al-empty    { text-align:center; color:#94a3b8; padding:40px; font-size:13px; }
.al-merchant { font-size:12px; color:#374151; }
.al-method   { display:inline-block; padding:1px 6px; border-radius:3px; font-size:11px; font-weight:700; font-family:monospace; }
.al-method-post   { background:#dbeafe; color:#1e40af; }
.al-method-get    { background:#dcfce7; color:#166534; }
.al-method-delete { background:#fee2e2; color:#991b1b; }
.al-method-patch  { background:#fef3c7; color:#92400e; }
.al-path    { font-size:12px; font-family:monospace; color:#374151; max-width:200px; overflow:hidden; text-overflow:ellipsis; }
.al-status  { font-size:12px; font-weight:600; }
.al-ok  { color:#16a34a; }
.al-err { color:#dc2626; }
.al-latency { font-size:12px; color:#64748b; font-variant-numeric:tabular-nums; }
.al-ip      { font-size:12px; color:#94a3b8; font-family:monospace; }
.al-date    { font-size:12px; color:#94a3b8; font-variant-numeric:tabular-nums; }
.al-detail-btn { height:26px; padding:0 8px; font-size:12px; }
.al-modal { max-width:700px; width:90vw; padding:20px; max-height:80vh; overflow-y:auto; }
.al-modal-header { display:flex; align-items:center; gap:8px; margin-bottom:16px; }
.al-modal-path { font-family:monospace; font-size:13px; flex:1; overflow:hidden; text-overflow:ellipsis; }
.al-modal-close { margin-left:auto; background:none; border:none; font-size:16px; cursor:pointer; color:#64748b; }
.al-modal-section { margin-bottom:16px; }
.al-modal-label { font-size:12px; font-weight:600; color:#64748b; margin-bottom:6px; }
.al-pre { background:#f8fafc; border:1px solid #e2e8f0; border-radius:5px; padding:12px; font-size:11px; font-family:monospace; overflow-x:auto; white-space:pre-wrap; word-break:break-all; max-height:240px; overflow-y:auto; margin:0; }
</style>
