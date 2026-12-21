<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mLogsApi.back') }}</button>
      <span class="m-top__title">{{ $t('mLogsApi.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Filters -->
      <div class="card">
        <div class="form-grid">
          <label class="fld">
            <span class="lbl">{{ $t('mLogsApi.keyword') }}</span>
            <input v-model="filters.keyword" class="ipt" :placeholder="$t('mLogsApi.phKeyword')" @keyup.enter="reload" />
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('mLogsApi.merchantId') }}</span>
            <input v-model="filters.merchant_id" class="ipt" :placeholder="$t('mLogsApi.merchantId')" @keyup.enter="reload" />
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('mLogsApi.responseStatus') }}</span>
            <select v-model="filters.response_status" class="ipt">
              <option value="">{{ $t('common.all') }}</option>
              <option value="200">200</option>
              <option value="400">400</option>
              <option value="401">401</option>
              <option value="500">500</option>
            </select>
          </label>
          <div class="row2">
            <label class="fld">
              <span class="lbl">{{ $t('mLogsApi.dateFrom') }}</span>
              <input v-model="filters.date_from" class="ipt" type="date" />
            </label>
            <label class="fld">
              <span class="lbl">{{ $t('mLogsApi.dateTo') }}</span>
              <input v-model="filters.date_to" class="ipt" type="date" />
            </label>
          </div>
          <label class="fld">
            <span class="lbl">{{ $t('mLogsApi.pageSize') }}</span>
            <select v-model.number="pageSize" class="ipt" @change="reload">
              <option :value="20">20</option>
              <option :value="50">50</option>
              <option :value="100">100</option>
            </select>
          </label>
        </div>
        <div class="btn-row">
          <button class="btn btn-outline" @click="resetFilters">{{ $t('common.reset') }}</button>
          <button class="btn btn-primary" @click="reload">{{ $t('mLogsApi.query') }}</button>
        </div>
      </div>

      <!-- Summary -->
      <div v-if="total > 0" class="muted total-line">{{ $t('mLogsApi.summary', { total, page, totalPages }) }}</div>

      <!-- List states -->
      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err">{{ error }}</div>
      <div v-else-if="list.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <div v-for="log in list" :key="log.id" class="card item" @click="openDetail(log)">
        <div class="item-head">
          <div class="item-name">
            <span class="method" :class="methodClass(log.method)">{{ (log.method || '-').toUpperCase() }}</span>
            <span class="path">{{ log.path || '-' }}</span>
          </div>
          <span class="chip" :class="statusCodeClass(log.response_status)">{{ log.response_status ?? '-' }}</span>
        </div>
        <div class="item-row">
          <span v-if="log.merchant_name" class="chip">{{ log.merchant_name }}</span>
          <span v-if="log.latency_ms != null" class="chip">{{ Number(log.latency_ms).toLocaleString() }} ms</span>
          <span v-if="log.ip" class="chip">{{ log.ip }}</span>
        </div>
        <div class="item-meta">{{ $t('common.time') }}：{{ log.created_at || '-' }}</div>
      </div>

      <button
        v-if="list.length > 0 && list.length < total"
        class="btn btn-outline full"
        :disabled="loading"
        @click="loadMore"
      >{{ loading ? $t('common.loading') : $t('mLogsApi.loadMore') }}</button>
    </div>

    <!-- Detail drawer -->
    <div v-if="detailOpen" class="overlay" @click.self="closeDetail">
      <div class="sheet">
        <div class="sheet-head">
          <span class="sheet-title">{{ $t('mLogsApi.detailTitle') }}</span>
          <button class="sheet-close" @click="closeDetail">✕</button>
        </div>
        <div class="sheet-body">
          <div v-if="detailLoading" class="muted center">{{ $t('common.loading') }}</div>
          <div v-else-if="detailError" class="err">{{ detailError }}</div>
          <template v-else-if="detail">
            <div class="d-row">
              <span class="method" :class="methodClass(detail.method)">{{ (detail.method || '-').toUpperCase() }}</span>
              <span class="chip" :class="statusCodeClass(detail.response_status)">{{ detail.response_status ?? '-' }}</span>
            </div>
            <div class="d-path">{{ detail.path || '-' }}</div>
            <div class="d-meta"><span class="dl">{{ $t('mLogsApi.merchant') }}</span><span class="dv">{{ detail.merchant_name || '-' }}</span></div>
            <div class="d-meta"><span class="dl">{{ $t('mLogsApi.latency') }}</span><span class="dv">{{ detail.latency_ms != null ? Number(detail.latency_ms).toLocaleString() + ' ms' : '-' }}</span></div>
            <div class="d-meta"><span class="dl">IP</span><span class="dv">{{ detail.ip || '-' }}</span></div>
            <div class="d-meta"><span class="dl">{{ $t('common.time') }}</span><span class="dv">{{ detail.created_at || '-' }}</span></div>

            <div class="d-section">{{ $t('mLogsApi.requestBody') }}</div>
            <pre class="code">{{ pretty(detail.request_body) }}</pre>

            <div class="d-section">{{ $t('mLogsApi.responseBody') }}</div>
            <pre class="code">{{ pretty(detail.response_body) }}</pre>
          </template>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(50);
const loading = ref(false);
const error = ref('');

const filters = reactive({
  keyword: '',
  merchant_id: '',
  response_status: '',
  date_from: '',
  date_to: '',
});

const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

// Detail state
const detailOpen = ref(false);
const detailLoading = ref(false);
const detailError = ref('');
const detail = ref(null);

function methodClass(m) {
  const v = (m || '').toUpperCase();
  if (v === 'GET') return 'm-get';
  if (v === 'POST') return 'm-post';
  if (v === 'PUT' || v === 'PATCH') return 'm-put';
  if (v === 'DELETE') return 'm-del';
  return '';
}

function statusCodeClass(code) {
  const n = Number(code);
  if (!code) return '';
  if (n >= 200 && n < 300) return 'chip-ok';
  if (n >= 400 && n < 500) return 'chip-warn';
  return 'chip-danger';
}

function pretty(body) {
  if (body == null || body === '') return t('mLogsApi.empty');
  if (typeof body === 'object') {
    try { return JSON.stringify(body, null, 2); } catch { return String(body); }
  }
  try {
    return JSON.stringify(JSON.parse(body), null, 2);
  } catch {
    return String(body);
  }
}

async function fetchPage(reset) {
  loading.value = true;
  error.value = '';
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (filters.keyword) q.keyword = filters.keyword.trim();
    if (filters.merchant_id) q.merchant_id = filters.merchant_id.trim();
    if (filters.response_status !== '') q.response_status = Number(filters.response_status);
    if (filters.date_from) q.date_from = filters.date_from;
    if (filters.date_to) q.date_to = filters.date_to;
    const res = await adminApi.getApiLogs(q);
    const items = res?.list || [];
    if (reset) list.value = items;
    else list.value = list.value.concat(items);
    total.value = Number(res?.total || 0);
  } catch (e) {
    error.value = e?.message || t('mLogsApi.loadFailed');
  } finally {
    loading.value = false;
  }
}

function reload() {
  page.value = 1;
  fetchPage(true);
}

function loadMore() {
  page.value += 1;
  fetchPage(false);
}

function resetFilters() {
  filters.keyword = '';
  filters.merchant_id = '';
  filters.response_status = '';
  filters.date_from = '';
  filters.date_to = '';
  reload();
}

async function openDetail(log) {
  detailOpen.value = true;
  detailLoading.value = true;
  detailError.value = '';
  detail.value = null;
  try {
    detail.value = await adminApi.getApiLog(log.id);
  } catch (e) {
    detailError.value = e?.message || t('mLogsApi.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}

function closeDetail() {
  detailOpen.value = false;
  detail.value = null;
  detailError.value = '';
}

onMounted(() => fetchPage(true));
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; height: 48px; background: #0f766e; color: #fff; padding: 0 8px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 8px; }
.m-top__title { flex: 0 0 auto; font-size: 17px; font-weight: 600; }
.m-top__spacer { flex: 1; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.item { cursor: pointer; }

.form-grid { display: flex; flex-direction: column; gap: 12px; margin-bottom: 12px; }
.fld { display: flex; flex-direction: column; gap: 6px; flex: 1; }
.row2 { display: flex; gap: 10px; }
.lbl { font-size: 13px; color: #5a6478; }

.ipt {
  width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px;
  padding: 0 12px; font-size: 16px; background: #fff; box-sizing: border-box; color: #134e4a;
}
.ipt:focus { outline: none; border-color: #0f766e; }

.btn-row { display: flex; gap: 10px; }
.btn-row .btn { flex: 1; }

.btn { height: 44px; border-radius: 10px; font-size: 15px; border: 1px solid transparent; cursor: pointer; }
.btn.full { width: 100%; }
.btn-primary { background: #0f766e; color: #fff; }
.btn-primary:disabled { opacity: .6; }
.btn-outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn-outline:disabled { opacity: .6; }

.total-line { margin: 0 2px 10px; font-size: 13px; }

.item-head { display: flex; align-items: flex-start; justify-content: space-between; gap: 10px; margin-bottom: 8px; }
.item-name { font-size: 15px; font-weight: 600; color: #134e4a; display: flex; align-items: center; gap: 8px; flex: 1; min-width: 0; }
.item-name .path { word-break: break-all; }
.item-row { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; margin-bottom: 8px; }
.item-meta { font-size: 13px; color: #8a93a6; }

.method {
  display: inline-block; border-radius: 6px; font-size: 11px; font-weight: 700;
  padding: 2px 6px; background: #eef1f6; color: #5a6478; flex: 0 0 auto;
}
.method.m-get { background: #e6f7f0; color: #0e8a63; }
.method.m-post { background: #e6f3f1; color: #0f766e; }
.method.m-put { background: #fff4e5; color: #d98300; }
.method.m-del { background: #fdeaea; color: #e64340; }

.chip {
  display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e;
  font-size: 12px; padding: 2px 8px;
}
.chip-ok { background: #e6f7f0; color: #0e8a63; }
.chip-warn { background: #fff4e5; color: #d98300; }
.chip-danger { background: #fdeaea; color: #e64340; }

.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 20px 0; }
.err { color: #e64340; font-size: 13px; margin: 10px 0; text-align: center; }

/* Detail sheet */
.overlay { position: fixed; inset: 0; background: rgba(0,0,0,.4); display: flex; align-items: flex-end; z-index: 50; }
.sheet { background: #f4f7f6; width: 100%; max-height: 88dvh; border-radius: 16px 16px 0 0; display: flex; flex-direction: column; }
.sheet-head { display: flex; align-items: center; justify-content: space-between; padding: 14px 16px; border-bottom: 1px solid #e6eaef; }
.sheet-title { font-size: 16px; font-weight: 600; color: #134e4a; }
.sheet-close { background: none; border: none; font-size: 18px; color: #8a93a6; padding: 4px 8px; cursor: pointer; }
.sheet-body { padding: 14px 16px; overflow-y: auto; }

.d-row { display: flex; align-items: center; gap: 10px; margin-bottom: 8px; }
.d-path { font-size: 15px; font-weight: 600; color: #134e4a; word-break: break-all; margin-bottom: 12px; }
.d-meta { display: flex; gap: 8px; font-size: 14px; margin-bottom: 6px; }
.dl { color: #8a93a6; flex: 0 0 56px; }
.dv { color: #134e4a; word-break: break-all; }
.d-section { font-size: 13px; font-weight: 600; color: #5a6478; margin: 14px 0 6px; }
.code {
  background: #fff; border: 1px solid #e6eaef; border-radius: 10px; padding: 12px;
  font-size: 12px; line-height: 1.5; color: #134e4a; white-space: pre-wrap; word-break: break-all;
  margin: 0; font-family: ui-monospace, SFMono-Regular, Menlo, monospace;
}
</style>
