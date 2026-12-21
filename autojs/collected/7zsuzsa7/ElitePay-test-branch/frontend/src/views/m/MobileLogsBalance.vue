<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(20);
const loading = ref(false);
const error = ref('');

const filters = ref({
  keyword: '',
  change_type: '',
  merchant_id: '',
  date_from: '',
  date_to: '',
});

const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));
const hasMore = computed(() => page.value < totalPages.value);

const CHANGE_TYPES = computed(() => [
  { value: '', label: t('mLogsBalance.typeAll') },
  { value: 'topup', label: t('mLogsBalance.typeTopup') },
  { value: 'payout', label: t('mLogsBalance.typePayout') },
  { value: 'fee', label: t('mLogsBalance.typeFee') },
  { value: 'adjustment', label: t('mLogsBalance.typeAdjustment') },
  { value: 'freeze', label: t('mLogsBalance.typeFreeze') },
  { value: 'unfreeze', label: t('mLogsBalance.typeUnfreeze') },
]);

function typeLabel(type) {
  const f = CHANGE_TYPES.value.find(c => c.value === type);
  return f ? f.label : (type || '-');
}

function typeStyle(t) {
  switch (t) {
    case 'topup': return { bg: '#e6f7f0', color: '#0e8a63' };
    case 'unfreeze': return { bg: '#e6f7f0', color: '#0e8a63' };
    case 'payout': return { bg: '#fdeaea', color: '#e64340' };
    case 'fee': return { bg: '#fff4e5', color: '#d98300' };
    case 'adjustment': return { bg: '#eef0fb', color: '#4f46e5' };
    case 'freeze': return { bg: '#eef1f4', color: '#5a6478' };
    default: return { bg: '#e6f3f1', color: '#0f766e' };
  }
}

function fmtMoney2(x) {
  const n = Number(x);
  if (!isFinite(n)) return '0.00';
  return n.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function fmtSigned(x) {
  const n = Number(x);
  if (!isFinite(n)) return '0.00';
  const sign = n > 0 ? '+' : (n < 0 ? '-' : '');
  return sign + Math.abs(n).toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

function amountColor(x) {
  const n = Number(x);
  if (n > 0) return '#0e8a63';
  if (n < 0) return '#e64340';
  return '#134e4a';
}

function fmtDate(iso) {
  if (!iso) return '-';
  const d = new Date(iso);
  if (isNaN(d.getTime())) return iso;
  const p = (v) => String(v).padStart(2, '0');
  return `${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

function buildQuery() {
  const q = { page: page.value, pageSize: pageSize.value };
  const f = filters.value;
  if (f.keyword) q.keyword = f.keyword.trim();
  if (f.change_type) q.change_type = f.change_type;
  if (f.merchant_id) q.merchant_id = f.merchant_id.trim();
  if (f.date_from) q.date_from = f.date_from;
  if (f.date_to) q.date_to = f.date_to;
  return q;
}

async function load(append = false) {
  loading.value = true;
  error.value = '';
  try {
    const res = await adminApi.getBalanceLogs(buildQuery());
    const rows = (res && res.list) || [];
    total.value = (res && Number(res.total)) || 0;
    if (append) {
      list.value = list.value.concat(rows);
    } else {
      list.value = rows;
    }
  } catch (e) {
    error.value = (e && e.message) || t('mLogsBalance.loadFailed');
    if (!append) list.value = [];
  } finally {
    loading.value = false;
  }
}

function applyFilters() {
  page.value = 1;
  load(false);
}

function resetFilters() {
  filters.value = { keyword: '', change_type: '', merchant_id: '', date_from: '', date_to: '' };
  page.value = 1;
  load(false);
}

function loadMore() {
  if (!hasMore.value || loading.value) return;
  page.value += 1;
  load(true);
}

function changePageSize(e) {
  pageSize.value = Number(e.target.value);
  page.value = 1;
  load(false);
}

onMounted(() => load(false));
</script>

<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mLogsBalance.back') }}</button>
      <span class="m-top__title">{{ $t('mLogsBalance.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Filters -->
      <div class="card">
        <div class="field">
          <label class="label">{{ $t('mLogsBalance.keyword') }}</label>
          <input v-model="filters.keyword" class="input" :placeholder="$t('mLogsBalance.phKeyword')" @keyup.enter="applyFilters" />
        </div>
        <div class="field">
          <label class="label">{{ $t('mLogsBalance.changeType') }}</label>
          <select v-model="filters.change_type" class="input">
            <option v-for="ct in CHANGE_TYPES" :key="ct.value" :value="ct.value">{{ ct.label }}</option>
          </select>
        </div>
        <div class="field">
          <label class="label">{{ $t('mLogsBalance.merchantId') }}</label>
          <input v-model="filters.merchant_id" class="input" :placeholder="$t('common.optional')" />
        </div>
        <div class="row2">
          <div class="field">
            <label class="label">{{ $t('mLogsBalance.dateFrom') }}</label>
            <input v-model="filters.date_from" type="date" class="input" />
          </div>
          <div class="field">
            <label class="label">{{ $t('mLogsBalance.dateTo') }}</label>
            <input v-model="filters.date_to" type="date" class="input" />
          </div>
        </div>
        <div class="field">
          <label class="label">{{ $t('mLogsBalance.pageSize') }}</label>
          <select :value="pageSize" class="input" @change="changePageSize">
            <option :value="20">20</option>
            <option :value="50">50</option>
            <option :value="100">100</option>
          </select>
        </div>
        <div class="btn-row">
          <button class="btn btn--primary" @click="applyFilters">{{ $t('mLogsBalance.query') }}</button>
          <button class="btn btn--outline" @click="resetFilters">{{ $t('common.reset') }}</button>
        </div>
      </div>

      <div v-if="error" class="err">{{ error }}</div>
      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="!loading && list.length === 0 && !error" class="muted center">{{ $t('common.noData') }}</div>

      <div class="meta" v-if="total > 0">{{ $t('mLogsBalance.summary', { total, page, totalPages }) }}</div>

      <div v-for="item in list" :key="item.id" class="card item">
        <div class="item__head">
          <div class="merchant">
            <div class="merchant__name">{{ item.merchant_name || '-' }}</div>
            <div class="merchant__code">{{ item.merchant_code || '' }}</div>
          </div>
          <span class="chip" :style="{ background: typeStyle(item.change_type).bg, color: typeStyle(item.change_type).color }">
            {{ typeLabel(item.change_type) }}
          </span>
        </div>

        <div class="amount" :style="{ color: amountColor(item.amount) }">{{ fmtSigned(item.amount) }}</div>

        <div class="kv">
          <span class="k">{{ $t('mLogsBalance.before') }}</span>
          <span class="v">{{ fmtMoney2(item.balance_before) }}</span>
        </div>
        <div class="kv">
          <span class="k">{{ $t('mLogsBalance.after') }}</span>
          <span class="v strong">{{ fmtMoney2(item.balance_after) }}</span>
        </div>
        <div class="kv" v-if="item.ref_no">
          <span class="k">{{ $t('mLogsBalance.refNo') }}</span>
          <span class="v mono">{{ item.ref_no }}</span>
        </div>
        <div class="kv" v-if="item.remark">
          <span class="k">{{ $t('common.notes') }}</span>
          <span class="v">{{ item.remark }}</span>
        </div>
        <div class="kv">
          <span class="k">{{ $t('common.time') }}</span>
          <span class="v">{{ fmtDate(item.created_at) }}</span>
        </div>
      </div>

      <div v-if="hasMore" class="more-wrap">
        <button class="btn btn--outline more" :disabled="loading" @click="loadMore">
          {{ loading ? $t('common.loading') : $t('mLogsBalance.loadMore') }}
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; height: 48px; background: #0f766e; color: #fff; padding: 0 8px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 10px; cursor: pointer; }
.m-top__title { flex: 1; text-align: center; font-size: 16px; font-weight: 600; }
.m-top__spacer { width: 56px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }

.field { margin-bottom: 10px; }
.row2 { display: flex; gap: 10px; }
.row2 .field { flex: 1; }
.label { display: block; font-size: 13px; color: #5a6478; margin-bottom: 6px; }
.input { width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; color: #134e4a; }
.input:focus { outline: none; border-color: #0f766e; }

.btn-row { display: flex; gap: 10px; margin-top: 4px; }
.btn { flex: 1; height: 44px; border-radius: 10px; font-size: 15px; cursor: pointer; border: 1px solid transparent; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn:disabled { opacity: .6; }

.err { color: #e64340; font-size: 14px; margin: 4px 0 12px; }
.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 18px 0; }
.meta { color: #8a93a6; font-size: 12px; margin-bottom: 10px; }

.item__head { display: flex; align-items: flex-start; justify-content: space-between; gap: 10px; margin-bottom: 8px; }
.merchant__name { font-size: 13px; font-weight: 700; color: #134e4a; }
.merchant__code { font-size: 11px; color: #8a93a6; margin-top: 2px; }
.chip { border-radius: 999px; font-size: 12px; padding: 2px 8px; white-space: nowrap; }

.amount { font-size: 22px; font-weight: 700; margin-bottom: 10px; }

.kv { display: flex; justify-content: space-between; gap: 12px; padding: 4px 0; font-size: 13px; border-top: 1px dashed #eef1f4; }
.kv:first-of-type { border-top: none; }
.k { color: #8a93a6; flex: 0 0 auto; }
.v { color: #134e4a; text-align: right; word-break: break-all; }
.v.strong { font-weight: 700; }
.v.mono { font-family: ui-monospace, SFMono-Regular, Menlo, monospace; }

.more-wrap { padding: 6px 0 18px; }
.more { width: 100%; }
</style>
