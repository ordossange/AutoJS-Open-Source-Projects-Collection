<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mGatewayOrders.back') }}</button>
      <span class="m-top__title">{{ $t('mGatewayOrders.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Stats -->
      <div class="card">
        <div class="sec-title">{{ $t('mGatewayOrders.statsTitle') }}</div>
        <div v-if="statsError" class="err">{{ statsError }}</div>
        <div class="stats">
          <div class="stat">
            <div class="stat__num money">{{ money(stats.today_amount) }}</div>
            <div class="stat__lbl">{{ $t('mGatewayOrders.todayAmount') }}</div>
          </div>
          <div class="stat">
            <div class="stat__num">{{ stats.today_count ?? 0 }}</div>
            <div class="stat__lbl">{{ $t('mGatewayOrders.todayCount') }}</div>
          </div>
          <div class="stat">
            <div class="stat__num">{{ stats.pending ?? 0 }}</div>
            <div class="stat__lbl">{{ $t('mGatewayOrders.statusPending') }}</div>
          </div>
          <div class="stat">
            <div class="stat__num">{{ stats.processing ?? 0 }}</div>
            <div class="stat__lbl">{{ $t('mGatewayOrders.statusProcessing') }}</div>
          </div>
          <div class="stat">
            <div class="stat__num danger">{{ stats.failed ?? 0 }}</div>
            <div class="stat__lbl">{{ $t('common.failed') }}</div>
          </div>
        </div>
      </div>

      <!-- Test/Live tabs -->
      <div class="card">
        <div class="tabs">
          <button class="tab" :class="{ 'tab--on': isTest === '0' }" @click="setMode('0')">{{ $t('mGatewayOrders.tabLive') }}</button>
          <button class="tab" :class="{ 'tab--on': isTest === '1' }" @click="setMode('1')">{{ $t('mGatewayOrders.tabTest') }}</button>
        </div>
      </div>

      <!-- Filters -->
      <div class="card">
        <div class="filters">
          <input
            class="fld"
            v-model="keyword"
            :placeholder="$t('mGatewayOrders.searchPlaceholder')"
            @keyup.enter="resetAndLoad"
          />
          <div class="filters__row">
            <select class="fld" v-model="statusFilter" @change="resetAndLoad">
              <option value="">{{ $t('common.allStatus') }}</option>
              <option v-for="s in STATUS_OPTS" :key="s" :value="s">{{ statusLabel(s) }}</option>
            </select>
            <select class="fld" v-model="merchantId" @change="resetAndLoad">
              <option value="">{{ $t('mGatewayOrders.allMerchants') }}</option>
              <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
            </select>
          </div>
          <div class="filters__row">
            <button class="btn btn--primary" @click="resetAndLoad">{{ $t('common.search') }}</button>
            <button class="btn btn--secondary" @click="clearFilters">{{ $t('common.reset') }}</button>
          </div>
        </div>
      </div>

      <div v-if="error" class="err">{{ error }}</div>

      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="!loading && list.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <!-- List -->
      <div v-for="o in list" :key="o.id" class="card item" @click="openDetail(o.id)">
        <div class="item__top">
          <span class="item__no">{{ o.order_no }}</span>
          <span class="chip" :class="statusChip(o.status)">{{ statusLabel(o.status) }}</span>
        </div>
        <div class="item__row"><span class="lbl">{{ $t('mGatewayOrders.merchant') }}</span><span class="val">{{ o.merchant_name || '-' }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('mGatewayOrders.merchantOrderNo') }}</span><span class="val">{{ o.merchant_order_no || '-' }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('common.amount') }}</span><span class="val money">{{ money(o.amount) }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('mGatewayOrders.paymentMethod') }}</span><span class="val">{{ o.payment_method || '-' }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('mGatewayOrders.channel') }}</span><span class="val">{{ o.provider_code || '-' }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('mGatewayOrders.created') }}</span><span class="val">{{ o.created_at || '-' }}</span></div>
      </div>

      <button
        v-if="list.length > 0 && list.length < total"
        class="btn btn--secondary block"
        :disabled="loading"
        @click="loadMore"
      >{{ loading ? $t('common.loading') : $t('mGatewayOrders.loadMore') }}</button>
    </div>

    <!-- Detail drawer -->
    <div v-if="detailOpen" class="overlay" @click.self="closeDetail">
      <div class="sheet">
        <div class="sheet__head">
          <span class="sheet__title">{{ $t('mGatewayOrders.detailTitle') }}</span>
          <button class="sheet__close" @click="closeDetail">×</button>
        </div>
        <div class="sheet__body">
          <div v-if="detailLoading" class="muted center">{{ $t('common.loading') }}</div>
          <div v-else-if="detailError" class="err">{{ detailError }}</div>
          <template v-else-if="detail">
            <div class="card">
              <div class="item__top">
                <span class="item__no">{{ detail.order_no }}</span>
                <span class="chip" :class="statusChip(detail.status)">{{ statusLabel(detail.status) }}</span>
              </div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.merchant') }}</span><span class="val">{{ detail.merchant_name || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.merchantOrderNo') }}</span><span class="val">{{ detail.merchant_order_no || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('common.amount') }}</span><span class="val money">{{ money(detail.amount) }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.fee') }}</span><span class="val">{{ money(detail.fee_amount) }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.netAmount') }}</span><span class="val money">{{ money(detail.net_amount) }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.paymentMethod') }}</span><span class="val">{{ detail.payment_method || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.channel') }}</span><span class="val">{{ detail.provider_code || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.providerOrderNo') }}</span><span class="val break">{{ detail.provider_order_id || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.payer') }}</span><span class="val">{{ detail.payer_name || '-' }}</span></div>
              <div class="kv">
                <span class="lbl">{{ $t('mGatewayOrders.callbackStatus') }}</span>
                <span class="val"><span class="chip" :class="cbChip(detail.callback_status)">{{ cbLabel(detail.callback_status) }}</span></span>
              </div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.notifyUrl') }}</span><span class="val break">{{ detail.notify_url || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.payUrl') }}</span><span class="val break">{{ detail.pay_url || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.created') }}</span><span class="val">{{ detail.created_at || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mGatewayOrders.completed') }}</span><span class="val">{{ detail.completed_at || '-' }}</span></div>
            </div>

            <!-- Admin actions -->
            <div class="card">
              <div class="sec-title">{{ $t('mGatewayOrders.adminActions') }}</div>
              <button class="btn btn--secondary block" :disabled="acting" @click="doResendCallback">
                {{ acting ? $t('mGatewayOrders.processing') : $t('mGatewayOrders.resendCallback') }}
              </button>
              <div v-if="actMsg" class="ok-line">{{ actMsg }}</div>
              <div v-if="actErr" class="err">{{ actErr }}</div>
            </div>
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

const STATUS_OPTS = ['pending', 'processing', 'success', 'failed', 'expired', 'cancelled'];
const STATUS_LABELS = computed(() => ({
  pending: t('mGatewayOrders.statusPending'), processing: t('mGatewayOrders.statusProcessing'), success: t('common.success'),
  failed: t('common.failed'), expired: t('mGatewayOrders.statusExpired'), cancelled: t('common.cancelled'),
}));
const CB_LABELS = computed(() => ({ none: t('mGatewayOrders.cbNone'), pending: t('mGatewayOrders.cbPending'), success: t('common.success'), failed: t('common.failed') }));

function statusLabel(s) { return STATUS_LABELS.value[s] || s || '-'; }
function cbLabel(c) { return CB_LABELS.value[c] || c || '-'; }

function statusChip(s) {
  if (s === 'success') return 'chip--ok';
  if (s === 'failed' || s === 'cancelled' || s === 'expired') return 'chip--danger';
  if (s === 'pending' || s === 'processing') return 'chip--warn';
  return '';
}
function cbChip(c) {
  if (c === 'success') return 'chip--ok';
  if (c === 'failed') return 'chip--danger';
  if (c === 'pending') return 'chip--warn';
  return '';
}

function money(x) {
  if (x === null || x === undefined || x === '') return '₱0.00';
  return '₱' + Number(x).toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

// Mode (live/test)
const isTest = ref('0');

// Stats
const stats = reactive({});
const statsError = ref('');

// List state
const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = 20;
const loading = ref(false);
const error = ref('');

const keyword = ref('');
const statusFilter = ref('');
const merchantId = ref('');
const merchants = ref([]);

async function loadStats() {
  statsError.value = '';
  try {
    const res = await adminApi.orderStats({ is_test: isTest.value });
    Object.assign(stats, res || {});
  } catch (e) {
    statsError.value = e.message || t('mGatewayOrders.statsLoadFailed');
  }
}

async function loadList(reset = false) {
  if (loading.value) return;
  loading.value = true;
  error.value = '';
  try {
    const q = { page: page.value, page_size: pageSize, is_test: isTest.value };
    if (statusFilter.value) q.status = statusFilter.value;
    if (keyword.value.trim()) q.keyword = keyword.value.trim();
    if (merchantId.value) q.merchant_id = merchantId.value;
    const res = await adminApi.orders(q);
    const rows = res.list || [];
    list.value = reset ? rows : list.value.concat(rows);
    total.value = res.total || 0;
  } catch (e) {
    error.value = e.message || t('mGatewayOrders.loadFailed');
  } finally {
    loading.value = false;
  }
}

function resetAndLoad() {
  page.value = 1;
  list.value = [];
  loadList(true);
}
function clearFilters() {
  keyword.value = '';
  statusFilter.value = '';
  merchantId.value = '';
  resetAndLoad();
}
function loadMore() {
  page.value += 1;
  loadList(false);
}
function setMode(m) {
  if (isTest.value === m) return;
  isTest.value = m;
  loadStats();
  resetAndLoad();
}

async function loadMerchants() {
  try {
    const res = await adminApi.merchants({ page_size: 200 });
    merchants.value = res.list || [];
  } catch (e) { /* non-fatal */ }
}

// Detail state
const detailOpen = ref(false);
const detailLoading = ref(false);
const detailError = ref('');
const detail = ref(null);
const acting = ref(false);
const actMsg = ref('');
const actErr = ref('');

async function openDetail(id) {
  detailOpen.value = true;
  detailLoading.value = true;
  detailError.value = '';
  detail.value = null;
  actMsg.value = '';
  actErr.value = '';
  try {
    const res = await adminApi.getOrder(id);
    detail.value = res.order || res;
  } catch (e) {
    detailError.value = e.message || t('mGatewayOrders.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}
function closeDetail() {
  detailOpen.value = false;
  detail.value = null;
}

async function doResendCallback() {
  if (!detail.value) return;
  acting.value = true;
  actMsg.value = '';
  actErr.value = '';
  try {
    await adminApi.resendDepositCallback(detail.value.id);
    actMsg.value = t('mGatewayOrders.callbackResent');
    const res = await adminApi.getOrder(detail.value.id);
    detail.value = res.order || res;
    resetAndLoad();
  } catch (e) {
    actErr.value = e.message || t('mGatewayOrders.actionFailed');
  } finally {
    acting.value = false;
  }
}

onMounted(() => {
  loadStats();
  loadList(true);
  loadMerchants();
});
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; height: 50px; padding: 0 10px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 8px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 56px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }

.stats { display: grid; grid-template-columns: repeat(3, 1fr); gap: 10px; }
.stat { text-align: center; }
.stat__num { font-size: 16px; font-weight: 700; color: #134e4a; }
.stat__num.money { font-size: 15px; }
.stat__num.danger { color: #e64340; }
.stat__lbl { font-size: 12px; color: #8a93a6; margin-top: 2px; }

.tabs { display: flex; gap: 10px; }
.tab { flex: 1; height: 40px; border-radius: 10px; border: 1px solid #0f766e; background: #fff; color: #0f766e; font-size: 15px; }
.tab--on { background: #0f766e; color: #fff; }

.filters { display: flex; flex-direction: column; gap: 10px; }
.filters__row { display: flex; gap: 10px; }
.filters__row > * { flex: 1; }

.fld { width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; background: #fff; box-sizing: border-box; color: #134e4a; }
.fld:focus { outline: none; border-color: #0f766e; }

.btn { height: 44px; border-radius: 10px; font-size: 15px; border: 1px solid transparent; padding: 0 14px; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--secondary { background: #fff; color: #0f766e; border-color: #0f766e; }
.btn--danger { background: #e64340; color: #fff; }
.btn:disabled { opacity: .55; }
.btn.block { width: 100%; display: block; margin: 0; }

.item { cursor: pointer; }
.item__top { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; }
.item__no { font-size: 15px; font-weight: 600; color: #134e4a; word-break: break-all; }
.item__row { display: flex; justify-content: space-between; gap: 10px; padding: 3px 0; }
.lbl { color: #5a6478; font-size: 13px; flex-shrink: 0; }
.val { color: #134e4a; font-size: 13px; text-align: right; word-break: break-all; }
.val.money { font-weight: 600; }
.val.break { white-space: pre-wrap; }

.chip { border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; display: inline-block; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--danger { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }

.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 20px 0; }
.err { color: #e64340; font-size: 13px; margin: 8px 0; }
.ok-line { color: #0e8a63; font-size: 13px; margin-top: 8px; }

.overlay { position: fixed; inset: 0; background: rgba(0,0,0,.4); z-index: 50; display: flex; align-items: flex-end; }
.sheet { background: #f4f7f6; width: 100%; max-height: 90dvh; border-radius: 16px 16px 0 0; display: flex; flex-direction: column; }
.sheet__head { display: flex; align-items: center; justify-content: space-between; padding: 14px; border-bottom: 1px solid #e3e8e6; }
.sheet__title { font-size: 16px; font-weight: 600; color: #134e4a; }
.sheet__close { background: none; border: none; font-size: 24px; color: #8a93a6; line-height: 1; }
.sheet__body { padding: 14px; overflow-y: auto; }

.kv { display: flex; justify-content: space-between; gap: 10px; padding: 4px 0; border-bottom: 1px dashed #eef1f0; }
.kv:last-child { border-bottom: none; }

.sec-title { font-size: 14px; font-weight: 600; color: #134e4a; margin-bottom: 10px; }
</style>
