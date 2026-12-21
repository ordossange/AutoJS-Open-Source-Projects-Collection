<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mOrders.back') }}</button>
      <span class="m-top__title">{{ $t('mOrders.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <main class="m-body">
      <!-- 统计概览 -->
      <section class="card">
        <div class="card__head">
          <span class="card__title">{{ $t('mOrders.statsTitle') }}</span>
          <button class="link-btn" @click="loadStats">{{ $t('common.refresh') }}</button>
        </div>
        <p v-if="statsErr" class="err">{{ statsErr }}</p>
        <p v-if="statsLoading" class="muted">{{ $t('common.loading') }}</p>
        <div v-else class="stats">
          <div class="stat">
            <span class="stat__val">₱{{ money(stats.today_amount) }}</span>
            <span class="stat__lbl">{{ $t('mOrders.todayAmount') }}</span>
          </div>
          <div class="stat">
            <span class="stat__val">{{ stats.today_count ?? 0 }}</span>
            <span class="stat__lbl">{{ $t('mOrders.todayCount') }}</span>
          </div>
          <div class="stat">
            <span class="stat__val" style="color:#d98300">{{ stats.pending ?? 0 }}</span>
            <span class="stat__lbl">{{ $t('common.pending') }}</span>
          </div>
          <div class="stat">
            <span class="stat__val" style="color:#0f766e">{{ stats.processing ?? 0 }}</span>
            <span class="stat__lbl">{{ $t('mOrders.processing') }}</span>
          </div>
          <div class="stat">
            <span class="stat__val" style="color:#e64340">{{ stats.failed ?? 0 }}</span>
            <span class="stat__lbl">{{ $t('common.failed') }}</span>
          </div>
        </div>
      </section>

      <!-- 筛选 -->
      <section class="card">
        <div class="filters">
          <input
            v-model="kw"
            class="inp"
            :placeholder="$t('mOrders.searchPlaceholder')"
            @keyup.enter="applyFilters"
          />
          <select v-model="fStatus" class="inp" @change="applyFilters">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option v-for="s in statusOpts" :key="s" :value="s">{{ statusLabel(s) }}</option>
          </select>
          <select v-model="fMerchant" class="inp" @change="applyFilters">
            <option value="">{{ $t('mOrders.allMerchants') }}</option>
            <option v-for="m in merchantList" :key="m.id" :value="m.id">
              {{ m.merchant_name || m.name || ('#' + m.id) }}
            </option>
          </select>
          <select v-model.number="pageSize" class="inp" @change="applyFilters">
            <option :value="20">{{ $t('mOrders.perPage', { n: 20 }) }}</option>
            <option :value="50">{{ $t('mOrders.perPage', { n: 50 }) }}</option>
            <option :value="100">{{ $t('mOrders.perPage', { n: 100 }) }}</option>
          </select>
          <button class="btn btn--primary" @click="applyFilters">{{ $t('mOrders.query') }}</button>
        </div>
      </section>

      <!-- 列表 -->
      <p v-if="listErr" class="err">{{ listErr }}</p>
      <p v-if="listLoading && !orders.length" class="muted">{{ $t('common.loading') }}</p>
      <p v-else-if="!orders.length" class="muted">{{ $t('common.noData') }}</p>

      <section v-for="o in orders" :key="o.id" class="card order" @click="openDetail(o.id)">
        <div class="order__top">
          <span class="order__no">{{ o.order_no }}</span>
          <span class="chip" :class="chipClass(o.status)">{{ statusLabel(o.status) }}</span>
        </div>
        <div class="order__row">
          <span class="lbl">{{ $t('mOrders.merchant') }}</span><span class="val">{{ o.merchant_name || '-' }}</span>
        </div>
        <div class="order__row">
          <span class="lbl">{{ $t('common.amount') }}</span><span class="val val--money">₱{{ money(o.amount) }}</span>
        </div>
        <div class="order__row">
          <span class="lbl">{{ $t('mOrders.callback') }}</span>
          <span class="val"><span class="chip" :class="chipClass(o.callback_status)">{{ statusLabel(o.callback_status) }}</span></span>
        </div>
        <div class="order__row">
          <span class="lbl">{{ $t('mOrders.created') }}</span><span class="val">{{ fmt(o.created_at) }}</span>
        </div>
      </section>

      <button
        v-if="orders.length && orders.length < total"
        class="btn btn--outline btn--block"
        :disabled="listLoading"
        @click="loadMore"
      >
        {{ listLoading ? $t('common.loading') : $t('mOrders.loadMore', { n: orders.length, total }) }}
      </button>
    </main>

    <!-- 详情弹层 -->
    <div v-if="detailOpen" class="modal" @click.self="closeDetail">
      <div class="sheet">
        <div class="sheet__head">
          <span class="sheet__title">{{ $t('mOrders.detailTitle') }}</span>
          <button class="link-btn" @click="closeDetail">{{ $t('common.close') }}</button>
        </div>
        <div class="sheet__body">
          <p v-if="detailErr" class="err">{{ detailErr }}</p>
          <p v-if="detailLoading" class="muted">{{ $t('common.loading') }}</p>
          <template v-else-if="detail">
            <div class="d-row"><span class="lbl">{{ $t('mOrders.orderNo') }}</span><span class="val">{{ detail.order_no }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.merchantOrderNo') }}</span><span class="val">{{ detail.merchant_order_no || '-' }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.merchant') }}</span><span class="val">{{ detail.merchant_name || '-' }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.payoutAccountNo') }}</span><span class="val">{{ detail.payout_account_no || '-' }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.payoutAccountName') }}</span><span class="val">{{ detail.payout_account_name || '-' }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('common.amount') }}</span><span class="val val--money">₱{{ money(detail.amount) }} {{ detail.currency || 'PHP' }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.fee') }}</span><span class="val">₱{{ money(detail.fee_amount) }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.netAmount') }}</span><span class="val">₱{{ money(detail.net_amount) }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('common.status') }}</span><span class="val"><span class="chip" :class="chipClass(detail.status)">{{ statusLabel(detail.status) }}</span></span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.callbackStatus') }}</span><span class="val"><span class="chip" :class="chipClass(detail.callback_status)">{{ statusLabel(detail.callback_status) }}</span></span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.callbackAttempts') }}</span><span class="val">{{ detail.callback_attempts ?? 0 }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.taskId') }}</span><span class="val">{{ detail.task_id || '-' }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('common.createdAt') }}</span><span class="val">{{ fmt(detail.created_at) }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.completedAt') }}</span><span class="val">{{ fmt(detail.completed_at) }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.expireAt') }}</span><span class="val">{{ fmt(detail.expire_at) }}</span></div>
            <div class="d-row"><span class="lbl">{{ $t('mOrders.lastCallback') }}</span><span class="val">{{ fmt(detail.last_callback_at) }}</span></div>

            <h3 class="sub">{{ $t('mOrders.callbackLogs') }}</h3>
            <p v-if="!(detail.callback_logs && detail.callback_logs.length)" class="muted">{{ $t('common.noData') }}</p>
            <div v-for="log in (detail.callback_logs || [])" :key="log.id" class="log">
              <div class="log__top">
                <span class="chip" :class="log.success ? 'chip--ok' : 'chip--danger'">
                  {{ log.success ? $t('common.success') : $t('common.failed') }}
                </span>
                <span class="muted">HTTP {{ log.response_status ?? '-' }}</span>
                <span class="muted">{{ fmt(log.created_at) }}</span>
              </div>
              <p v-if="log.error_message" class="log__err">{{ log.error_message }}</p>
            </div>

            <p v-if="actionErr" class="err">{{ actionErr }}</p>
            <button
              class="btn btn--primary btn--block"
              :disabled="actionLoading"
              @click="resendCallback"
            >
              {{ actionLoading ? $t('mOrders.processingEllipsis') : $t('mOrders.resendCallback') }}
            </button>
          </template>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const statusOpts = ['pending', 'processing', 'success', 'failed', 'cancelled', 'expired'];
const statusMap = computed(() => ({
  pending: t('common.pending'), processing: t('mOrders.processing'), success: t('common.success'),
  failed: t('common.failed'), cancelled: t('common.cancelled'), expired: t('mOrders.expired')
}));
function statusLabel(s) { return statusMap.value[s] || s || '-'; }
function chipClass(s) {
  if (s === 'success') return 'chip--ok';
  if (s === 'failed' || s === 'cancelled' || s === 'expired') return 'chip--danger';
  if (s === 'pending' || s === 'processing') return 'chip--warn';
  return '';
}
function money(x) {
  if (x === null || x === undefined || x === '') return '0';
  return Number(x).toLocaleString();
}
function fmt(t) {
  if (!t) return '-';
  const d = new Date(t);
  if (isNaN(d.getTime())) return String(t);
  return d.toLocaleString();
}

// 统计
const stats = ref({});
const statsLoading = ref(false);
const statsErr = ref('');
async function loadStats() {
  statsLoading.value = true; statsErr.value = '';
  try { stats.value = await adminApi.orderStats({}) || {}; }
  catch (e) { statsErr.value = e.message || t('mOrders.loadFailed'); }
  finally { statsLoading.value = false; }
}

// 商户下拉
const merchantList = ref([]);
async function loadMerchants() {
  try {
    const r = await adminApi.merchants({ page_size: 100 });
    merchantList.value = r?.list || [];
  } catch { /* 下拉失败不阻塞 */ }
}

// 列表
const orders = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(20);
const kw = ref('');
const fStatus = ref('');
const fMerchant = ref('');
const listLoading = ref(false);
const listErr = ref('');

async function fetchList(reset) {
  if (reset) { page.value = 1; orders.value = []; total.value = 0; }
  listLoading.value = true; listErr.value = '';
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (fStatus.value) q.status = fStatus.value;
    if (fMerchant.value) q.merchant_id = fMerchant.value;
    if (kw.value.trim()) q.keyword = kw.value.trim();
    const r = await adminApi.orders(q);
    const list = r?.list || [];
    orders.value = reset ? list : orders.value.concat(list);
    total.value = r?.total ?? orders.value.length;
  } catch (e) {
    listErr.value = e.message || t('mOrders.loadFailed');
  } finally {
    listLoading.value = false;
  }
}
function applyFilters() { fetchList(true); }
function loadMore() { page.value += 1; fetchList(false); }

// 详情
const detailOpen = ref(false);
const detail = ref(null);
const detailLoading = ref(false);
const detailErr = ref('');
const actionErr = ref('');
const actionLoading = ref(false);
let currentId = null;

async function openDetail(id) {
  currentId = id;
  detailOpen.value = true;
  detail.value = null;
  detailErr.value = ''; actionErr.value = '';
  detailLoading.value = true;
  try { detail.value = await adminApi.getOrder(id); }
  catch (e) { detailErr.value = e.message || t('mOrders.loadFailed'); }
  finally { detailLoading.value = false; }
}
function closeDetail() { detailOpen.value = false; }

async function resendCallback() {
  if (!currentId) return;
  if (!window.confirm(t('mOrders.confirmResend'))) return;
  actionLoading.value = true; actionErr.value = '';
  try {
    await adminApi.resendDepositCallback(currentId);
    alert(t('mOrders.resendStarted'));
    await openDetail(currentId);
    fetchList(true);
  } catch (e) {
    actionErr.value = e.message || t('mOrders.actionFailed');
  } finally {
    actionLoading.value = false;
  }
}

onMounted(() => {
  loadStats();
  loadMerchants();
  fetchList(true);
});
</script>

<style scoped>
.m-page { min-height: 100vh; min-height: 100dvh; display: flex; flex-direction: column; background: #f4f7f6; }
.m-top { display: flex; align-items: center; height: 50px; padding: 0 12px; background: #0f766e; color: #fff; }
.m-top__back { border: none; background: transparent; color: #fff; font-size: 15px; cursor: pointer; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 48px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.card__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 10px; }
.card__title { font-size: 15px; font-weight: 600; color: #134e4a; }
.link-btn { border: none; background: transparent; color: #0f766e; font-size: 13px; cursor: pointer; }

.stats { display: grid; grid-template-columns: repeat(2, 1fr); gap: 10px; }
.stat { display: flex; flex-direction: column; gap: 4px; padding: 10px; background: #f4f7f6; border-radius: 10px; }
.stat__val { font-size: 18px; font-weight: 700; color: #134e4a; }
.stat__lbl { font-size: 12px; color: #8a93a6; }

.filters { display: flex; flex-direction: column; gap: 10px; }
.inp { height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; background: #fff; box-sizing: border-box; width: 100%; }
.inp:focus { outline: none; border-color: #0f766e; }

.btn { height: 44px; border-radius: 10px; font-size: 15px; cursor: pointer; border: none; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn--block { width: 100%; }
.btn:disabled { opacity: .6; }

.order { cursor: pointer; }
.order__top { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; gap: 8px; }
.order__no { font-size: 14px; font-weight: 600; color: #134e4a; word-break: break-all; }
.order__row { display: flex; justify-content: space-between; gap: 12px; padding: 3px 0; }
.lbl { font-size: 13px; color: #5a6478; flex-shrink: 0; }
.val { font-size: 13px; color: #134e4a; text-align: right; word-break: break-all; }
.val--money { font-weight: 600; color: #0e8a63; }

.chip { display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--danger { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }

.muted { color: #8a93a6; font-size: 14px; text-align: center; padding: 10px 0; }
.err { color: #e64340; font-size: 13px; margin: 6px 0; }

.modal { position: fixed; inset: 0; background: rgba(0,0,0,.4); display: flex; align-items: flex-end; z-index: 50; }
.sheet { background: #f4f7f6; width: 100%; max-height: 88dvh; border-radius: 16px 16px 0 0; display: flex; flex-direction: column; }
.sheet__head { display: flex; align-items: center; justify-content: space-between; padding: 14px; border-bottom: 1px solid #e3e8ee; }
.sheet__title { font-size: 16px; font-weight: 600; color: #134e4a; }
.sheet__body { padding: 14px; overflow-y: auto; }
.d-row { display: flex; justify-content: space-between; gap: 12px; padding: 7px 0; border-bottom: 1px solid #eef1f4; }
.sub { font-size: 14px; font-weight: 600; color: #134e4a; margin: 16px 0 8px; }
.log { background: #fff; border-radius: 10px; padding: 10px; margin-bottom: 8px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.log__top { display: flex; align-items: center; gap: 10px; flex-wrap: wrap; }
.log__top .muted { padding: 0; font-size: 12px; }
.log__err { margin: 6px 0 0; font-size: 12px; color: #e64340; word-break: break-all; }
</style>
