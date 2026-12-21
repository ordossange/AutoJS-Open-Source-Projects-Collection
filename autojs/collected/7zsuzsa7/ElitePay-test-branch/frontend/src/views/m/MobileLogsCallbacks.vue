<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mLogsCallbacks.back') }}</button>
      <span class="m-top__title">{{ $t('mLogsCallbacks.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Filters -->
      <div class="card">
        <div class="form-grid">
          <label class="fld">
            <span class="lbl">{{ $t('mLogsCallbacks.orderNo') }}</span>
            <input v-model="filters.order_no" class="ipt" :placeholder="$t('mLogsCallbacks.orderNo')" @keyup.enter="reload" />
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('common.status') }}</span>
            <select v-model="filters.success" class="ipt">
              <option value="">{{ $t('common.all') }}</option>
              <option value="true">{{ $t('common.success') }}</option>
              <option value="false">{{ $t('common.failed') }}</option>
            </select>
          </label>
          <div class="row2">
            <label class="fld">
              <span class="lbl">{{ $t('mLogsCallbacks.dateFrom') }}</span>
              <input v-model="filters.date_from" class="ipt" type="date" />
            </label>
            <label class="fld">
              <span class="lbl">{{ $t('mLogsCallbacks.dateTo') }}</span>
              <input v-model="filters.date_to" class="ipt" type="date" />
            </label>
          </div>
          <label class="fld">
            <span class="lbl">{{ $t('mLogsCallbacks.pageSize') }}</span>
            <select v-model.number="pageSize" class="ipt" @change="reload">
              <option :value="20">20</option>
              <option :value="50">50</option>
              <option :value="100">100</option>
            </select>
          </label>
        </div>
        <div class="btn-row">
          <button class="btn btn-outline" @click="resetFilters">{{ $t('common.reset') }}</button>
          <button class="btn btn-primary" @click="reload">{{ $t('mLogsCallbacks.query') }}</button>
        </div>
      </div>

      <!-- Summary -->
      <div v-if="total > 0" class="muted total-line">{{ $t('mLogsCallbacks.summary', { total, page, totalPages }) }}</div>

      <!-- List states -->
      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err">{{ error }}</div>
      <div v-else-if="list.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <div v-for="log in list" :key="log.id" class="card item">
        <div class="item-head">
          <div class="item-name">{{ log.order_no || ('#' + log.id) }}</div>
          <span class="chip" :class="log.success ? 'chip-ok' : 'chip-danger'">{{ log.success ? $t('common.success') : $t('common.failed') }}</span>
        </div>
        <div class="item-row">
          <span v-if="log.merchant_name" class="chip">{{ log.merchant_name }}</span>
          <span class="chip" :class="statusCodeClass(log.response_status)">HTTP {{ log.response_status ?? '-' }}</span>
        </div>
        <div v-if="log.notify_url" class="item-meta">{{ $t('mLogsCallbacks.notifyUrl') }}<span class="break">{{ log.notify_url }}</span></div>
        <div v-if="log.error_message" class="item-err">{{ $t('mLogsCallbacks.errorLabel') }}{{ log.error_message }}</div>
        <div class="item-meta">{{ $t('common.time') }}：{{ log.created_at || '-' }}</div>
        <div class="item-actions">
          <button class="btn btn-outline sm" :disabled="retryingId === log.id" @click="doRetry(log)">
            {{ retryingId === log.id ? $t('mLogsCallbacks.retrying') : $t('mLogsCallbacks.retry') }}
          </button>
        </div>
      </div>

      <button
        v-if="list.length > 0 && list.length < total"
        class="btn btn-outline full"
        :disabled="loading"
        @click="loadMore"
      >{{ loading ? $t('common.loading') : $t('mLogsCallbacks.loadMore') }}</button>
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
const retryingId = ref(null);

const filters = reactive({
  success: '',
  order_no: '',
  date_from: '',
  date_to: '',
});

const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

function statusCodeClass(code) {
  const n = Number(code);
  return n === 200 ? 'chip-ok' : (code ? 'chip-danger' : '');
}

async function fetchPage(reset) {
  loading.value = true;
  error.value = '';
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (filters.success !== '') q.success = filters.success === 'true';
    if (filters.order_no) q.order_no = filters.order_no.trim();
    if (filters.date_from) q.date_from = filters.date_from;
    if (filters.date_to) q.date_to = filters.date_to;
    const res = await adminApi.getCallbackLogs(q);
    const items = res?.list || [];
    if (reset) list.value = items;
    else list.value = list.value.concat(items);
    total.value = Number(res?.total || 0);
  } catch (e) {
    error.value = e?.message || t('mLogsCallbacks.loadFailed');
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
  filters.success = '';
  filters.order_no = '';
  filters.date_from = '';
  filters.date_to = '';
  reload();
}

async function doRetry(log) {
  if (!window.confirm(t('mLogsCallbacks.retryConfirm', { no: log.order_no || ('#' + log.id) }))) return;
  retryingId.value = log.id;
  try {
    const res = await adminApi.retryCallback(log.id);
    if (res && res.success === false) {
      alert(t('mLogsCallbacks.retryFailedColon') + (res.error || ('HTTP ' + (res.response_status ?? '-'))));
    } else {
      alert(t('mLogsCallbacks.retrySuccess') + (res?.response_status ? t('mLogsCallbacks.retrySuccessHttp', { status: res.response_status }) : ''));
    }
    page.value = 1;
    await fetchPage(true);
  } catch (e) {
    alert(e?.message || t('mLogsCallbacks.retryFailed'));
  } finally {
    retryingId.value = null;
  }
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
.btn.sm { height: 36px; padding: 0 16px; font-size: 14px; }
.btn-primary { background: #0f766e; color: #fff; }
.btn-primary:disabled { opacity: .6; }
.btn-outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn-outline:disabled { opacity: .6; }

.total-line { margin: 0 2px 10px; font-size: 13px; }

.item-head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.item-name { font-size: 16px; font-weight: 600; color: #134e4a; word-break: break-all; }
.item-row { display: flex; align-items: center; gap: 10px; flex-wrap: wrap; margin-bottom: 8px; }
.item-meta { font-size: 13px; color: #8a93a6; margin-bottom: 6px; }
.item-meta .break { word-break: break-all; }
.item-err { font-size: 13px; color: #e64340; margin-bottom: 6px; word-break: break-all; }
.item-actions { display: flex; gap: 10px; margin-top: 6px; }

.chip {
  display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e;
  font-size: 12px; padding: 2px 8px;
}
.chip-ok { background: #e6f7f0; color: #0e8a63; }
.chip-danger { background: #fdeaea; color: #e64340; }

.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 20px 0; }
.err { color: #e64340; font-size: 13px; margin: 10px 0; text-align: center; }
</style>
