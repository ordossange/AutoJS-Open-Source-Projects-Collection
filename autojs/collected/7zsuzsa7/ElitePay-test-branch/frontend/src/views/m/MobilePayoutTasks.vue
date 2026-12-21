<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mPayoutTasks.back') }}</button>
      <span class="m-top__title">{{ $t('mPayoutTasks.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Filters -->
      <div class="card">
        <div class="filters">
          <input
            class="fld"
            v-model="keyword"
            :placeholder="$t('mPayoutTasks.searchPlaceholder')"
            @keyup.enter="resetAndLoad"
          />
          <div class="filters__row">
            <select class="fld" v-model="statusFilter" @change="resetAndLoad">
              <option value="">{{ $t('common.allStatus') }}</option>
              <option v-for="s in STATUS_OPTS" :key="s" :value="s">{{ statusLabel(s) }}</option>
            </select>
            <select class="fld" v-model="cbFilter" @change="resetAndLoad">
              <option value="">{{ $t('mPayoutTasks.allCallback') }}</option>
              <option v-for="c in CB_OPTS" :key="c" :value="c">{{ cbLabel(c) }}</option>
            </select>
          </div>
          <select class="fld" v-model="merchantId" @change="resetAndLoad">
            <option value="">{{ $t('mPayoutTasks.allMerchants') }}</option>
            <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
          </select>
          <div class="filters__row">
            <button class="btn btn--primary" @click="resetAndLoad">{{ $t('common.search') }}</button>
            <button class="btn btn--secondary" @click="clearFilters">{{ $t('common.reset') }}</button>
          </div>
        </div>
      </div>

      <div v-if="error" class="err">{{ error }}</div>

      <div v-if="loading && list.length === 0" class="muted center">{{ $t('mPayoutTasks.loading') }}</div>
      <div v-else-if="!loading && list.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <!-- List -->
      <div v-for="t in list" :key="t.id" class="card item" @click="openDetail(t.id)">
        <div class="item__top">
          <span class="item__no">{{ t.task_no }}</span>
          <span class="chip" :class="statusChip(t.status)">{{ statusLabel(t.status) }}</span>
        </div>
        <div class="item__row"><span class="lbl">{{ $t('mPayoutTasks.merchant') }}</span><span class="val">{{ t.merchant_name || '-' }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('mPayoutTasks.payoutAccountNo') }}</span><span class="val">{{ t.payout_account_no || '-' }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('common.amount') }}</span><span class="val money">{{ money(t.amount) }}</span></div>
        <div class="item__row"><span class="lbl">{{ $t('mPayoutTasks.created') }}</span><span class="val">{{ t.created_at || '-' }}</span></div>
      </div>

      <button
        v-if="list.length > 0 && list.length < total"
        class="btn btn--secondary block"
        :disabled="loading"
        @click="loadMore"
      >{{ loading ? $t('mPayoutTasks.loading') : $t('mPayoutTasks.loadMore') }}</button>
    </div>

    <!-- Detail drawer -->
    <div v-if="detailOpen" class="overlay" @click.self="closeDetail">
      <div class="sheet">
        <div class="sheet__head">
          <span class="sheet__title">{{ $t('mPayoutTasks.taskDetail') }}</span>
          <button class="sheet__close" @click="closeDetail">×</button>
        </div>
        <div class="sheet__body">
          <div v-if="detailLoading" class="muted center">{{ $t('mPayoutTasks.loading') }}</div>
          <div v-else-if="detailError" class="err">{{ detailError }}</div>
          <template v-else-if="detail">
            <div class="card">
              <div class="item__top">
                <span class="item__no">{{ detail.task_no }}</span>
                <span class="chip" :class="statusChip(detail.status)">{{ statusLabel(detail.status) }}</span>
              </div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.merchant') }}</span><span class="val">{{ detail.merchant_name || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.merchantOrderNo') }}</span><span class="val">{{ detail.merchant_order_no || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('common.amount') }}</span><span class="val money">{{ money(detail.amount) }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.fee') }}</span><span class="val">{{ money(detail.fee) }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.payoutAccountNo') }}</span><span class="val">{{ detail.payout_account_no || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.payoutAccountName') }}</span><span class="val">{{ detail.payout_account_name || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.payoutBankName') }}</span><span class="val">{{ detail.payout_bank_name || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.receiverRegion') }}</span><span class="val">{{ detail.receiver_region || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.protocolTask') }}</span><span class="val">{{ detail.binding_is_protocol ? $t('mPayoutTasks.yes') : $t('mPayoutTasks.no') }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.device') }}</span><span class="val">{{ detail.binding_device_name || detail.device_name || detail.device_code || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.preferredGpo') }}</span><span class="val">{{ detail.preferred_gpo_code || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.priority') }}</span><span class="val">{{ detail.priority ?? '-' }}</span></div>
              <div class="kv">
                <span class="lbl">{{ $t('mPayoutTasks.callbackStatus') }}</span>
                <span class="val"><span class="chip" :class="cbChip(detail.callback_status)">{{ cbLabel(detail.callback_status) }}</span> {{ $t('mPayoutTasks.attemptsCount', { n: detail.callback_attempts ?? 0 }) }}</span>
              </div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.notifyUrl') }}</span><span class="val break">{{ detail.notify_url || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.created') }}</span><span class="val">{{ detail.created_at || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.claimed') }}</span><span class="val">{{ detail.claimed_at || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.submitted') }}</span><span class="val">{{ detail.submitted_at || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.finished') }}</span><span class="val">{{ detail.finished_at || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('common.notes') }}</span><span class="val break">{{ detail.remark || '-' }}</span></div>
              <div class="kv"><span class="lbl">{{ $t('mPayoutTasks.resultMessage') }}</span><span class="val break">{{ detail.result_message || '-' }}</span></div>
            </div>

            <!-- Admin actions -->
            <div class="card">
              <div class="sec-title">{{ $t('mPayoutTasks.adminActions') }}</div>
              <div class="act-grid">
                <button class="btn btn--primary" :disabled="acting" @click="doForceComplete">{{ $t('mPayoutTasks.forceComplete') }}</button>
                <button class="btn btn--danger" :disabled="acting" @click="doForceCancel">{{ $t('mPayoutTasks.forceCancel') }}</button>
                <button class="btn btn--secondary" :disabled="acting" @click="doRequeue">{{ $t('mPayoutTasks.requeue') }}</button>
                <button class="btn btn--secondary" :disabled="acting" @click="doRetryCallback">{{ $t('mPayoutTasks.retryCallback') }}</button>
              </div>

              <div class="sec-title mt">{{ $t('mPayoutTasks.executePayout') }}</div>
              <button class="btn btn--secondary block" :disabled="acting" @click="doExecuteProtocol">{{ $t('mPayoutTasks.executeProtocol') }}</button>
              <div class="exec">
                <select class="fld" v-model="credId">
                  <option value="">{{ $t('mPayoutTasks.selectCredential') }}</option>
                  <option v-for="c in credentials" :key="c.id" :value="String(c.id)">
                    [{{ c.provider_code }}] {{ c.label }}
                  </option>
                </select>
                <div class="act-grid">
                  <button class="btn btn--secondary" :disabled="acting" @click="doExecuteBeidou">{{ $t('mPayoutTasks.executeBeidou') }}</button>
                  <button class="btn btn--secondary" :disabled="acting" @click="doExecuteGalaxy">{{ $t('mPayoutTasks.executeGalaxy') }}</button>
                  <button class="btn btn--secondary" :disabled="acting" @click="doExecutePgpay">{{ $t('mPayoutTasks.executePgpay') }}</button>
                </div>
              </div>
              <div v-if="actMsg" class="ok-line">{{ actMsg }}</div>
              <div v-if="actErr" class="err">{{ actErr }}</div>
            </div>

            <!-- Logs -->
            <div class="card">
              <div class="sec-title">{{ $t('mPayoutTasks.logs') }}</div>
              <div v-if="!logs.length" class="muted">{{ $t('common.noData') }}</div>
              <div v-for="lg in logs" :key="lg.id" class="log">
                <div class="log__head">
                  <span class="log__action">{{ lg.action || '-' }}</span>
                  <span class="log__time">{{ lg.created_at || '' }}</span>
                </div>
                <div class="log__msg">{{ lg.message || '' }}</div>
              </div>
            </div>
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

const STATUS_OPTS = ['pending', 'running', 'manual', 'success', 'failed', 'cancelled'];
const CB_OPTS = ['none', 'pending', 'success', 'failed'];

const STATUS_LABELS = computed(() => ({
  pending: t('common.pending'), running: t('mPayoutTasks.running'), manual: t('mPayoutTasks.manual'), success: t('common.success'), failed: t('common.failed'), cancelled: t('common.cancelled'),
}));
const CB_LABELS = computed(() => ({ none: t('mPayoutTasks.cbNone'), pending: t('mPayoutTasks.cbPending'), success: t('common.success'), failed: t('common.failed') }));

function statusLabel(s) { return STATUS_LABELS.value[s] || s || '-'; }
function cbLabel(c) { return CB_LABELS.value[c] || c || '-'; }

function statusChip(s) {
  if (s === 'success') return 'chip--ok';
  if (s === 'failed' || s === 'cancelled') return 'chip--danger';
  if (s === 'pending' || s === 'running' || s === 'manual') return 'chip--warn';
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

// List state
const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = 20;
const loading = ref(false);
const error = ref('');

const keyword = ref('');
const statusFilter = ref('');
const cbFilter = ref('');
const merchantId = ref('');
const merchants = ref([]);

async function loadList(reset = false) {
  if (loading.value) return;
  loading.value = true;
  error.value = '';
  try {
    const q = { page: page.value, page_size: pageSize };
    if (statusFilter.value) q.status = statusFilter.value;
    if (cbFilter.value) q.callback_status = cbFilter.value;
    if (keyword.value.trim()) q.keyword = keyword.value.trim();
    if (merchantId.value) q.merchant_id = merchantId.value;
    const res = await adminApi.tasks(q);
    const rows = res.list || [];
    list.value = reset ? rows : list.value.concat(rows);
    total.value = res.total || 0;
  } catch (e) {
    error.value = e.message || t('mPayoutTasks.loadFailed');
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
  cbFilter.value = '';
  merchantId.value = '';
  resetAndLoad();
}
function loadMore() {
  page.value += 1;
  loadList(false);
}

async function loadMerchants() {
  try {
    const res = await adminApi.merchants({ page_size: 200 });
    merchants.value = res.list || [];
  } catch (e) { /* non-fatal */ }
}

async function loadCredentials() {
  try {
    const res = await adminApi.getGatewayCredentials({});
    credentials.value = Array.isArray(res) ? res : (res.list || []);
  } catch (e) { /* non-fatal */ }
}

// Detail state
const detailOpen = ref(false);
const detailLoading = ref(false);
const detailError = ref('');
const detail = ref(null);
const logs = ref([]);
const credentials = ref([]);
const credId = ref('');
const acting = ref(false);
const actMsg = ref('');
const actErr = ref('');

async function openDetail(id) {
  detailOpen.value = true;
  detailLoading.value = true;
  detailError.value = '';
  detail.value = null;
  logs.value = [];
  actMsg.value = '';
  actErr.value = '';
  try {
    const res = await adminApi.getTask(id);
    detail.value = res.task || res;
    logs.value = res.logs || [];
  } catch (e) {
    detailError.value = e.message || t('mPayoutTasks.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}
function closeDetail() {
  detailOpen.value = false;
  detail.value = null;
}

async function runAction(fn, confirmMsg) {
  if (!detail.value) return;
  if (confirmMsg && !window.confirm(confirmMsg)) return;
  acting.value = true;
  actMsg.value = '';
  actErr.value = '';
  try {
    await fn(detail.value.id);
    actMsg.value = t('mPayoutTasks.actionSuccess');
    // refresh detail + list
    const id = detail.value.id;
    const res = await adminApi.getTask(id);
    detail.value = res.task || res;
    logs.value = res.logs || [];
    resetAndLoad();
  } catch (e) {
    actErr.value = e.message || t('mPayoutTasks.actionFailed');
  } finally {
    acting.value = false;
  }
}

function doForceComplete() {
  const remark = window.prompt(t('mPayoutTasks.remarkOptional')) || '';
  runAction((id) => adminApi.forceCompleteTask(id, { remark }), t('mPayoutTasks.confirmForceComplete'));
}
function doForceCancel() {
  const remark = window.prompt(t('mPayoutTasks.remarkOptional')) || '';
  runAction((id) => adminApi.forceCancelTask(id, { remark }), t('mPayoutTasks.confirmForceCancel'));
}
function doRequeue() {
  const remark = window.prompt(t('mPayoutTasks.remarkOptional')) || '';
  runAction((id) => adminApi.requeueTask(id, { remark }), t('mPayoutTasks.confirmRequeue'));
}
function doRetryCallback() {
  runAction((id) => adminApi.retryPayoutCallback(id), '');
}
function doExecuteProtocol() {
  runAction((id) => adminApi.executeProtocolTask(id), t('mPayoutTasks.confirmExecuteProtocol'));
}
function requireCred() {
  if (!credId.value) { actErr.value = t('mPayoutTasks.selectCredentialFirst'); return false; }
  return true;
}
function doExecuteBeidou() {
  actErr.value = '';
  if (!requireCred()) return;
  runAction((id) => adminApi.executeBeidouTask(id, { credential_id: credId.value }), t('mPayoutTasks.confirmExecuteBeidou'));
}
function doExecuteGalaxy() {
  actErr.value = '';
  if (!requireCred()) return;
  runAction((id) => adminApi.executeGalaxyTask(id, { credential_id: credId.value }), t('mPayoutTasks.confirmExecuteGalaxy'));
}
function doExecutePgpay() {
  actErr.value = '';
  if (!requireCred()) return;
  runAction((id) => adminApi.executePgpayTask(id, { credential_id: credId.value }), t('mPayoutTasks.confirmExecutePgpay'));
}

onMounted(() => {
  loadList(true);
  loadMerchants();
  loadCredentials();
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
.btn.block { width: 100%; display: block; margin: 0 0 12px; }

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

/* Overlay sheet */
.overlay { position: fixed; inset: 0; background: rgba(0,0,0,.4); z-index: 50; display: flex; align-items: flex-end; }
.sheet { background: #f4f7f6; width: 100%; max-height: 90dvh; border-radius: 16px 16px 0 0; display: flex; flex-direction: column; }
.sheet__head { display: flex; align-items: center; justify-content: space-between; padding: 14px; border-bottom: 1px solid #e3e8e6; }
.sheet__title { font-size: 16px; font-weight: 600; color: #134e4a; }
.sheet__close { background: none; border: none; font-size: 24px; color: #8a93a6; line-height: 1; }
.sheet__body { padding: 14px; overflow-y: auto; }

.kv { display: flex; justify-content: space-between; gap: 10px; padding: 4px 0; border-bottom: 1px dashed #eef1f0; }
.kv:last-child { border-bottom: none; }

.sec-title { font-size: 14px; font-weight: 600; color: #134e4a; margin-bottom: 10px; }
.sec-title.mt { margin-top: 16px; }
.act-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; }
.exec { margin-top: 10px; display: flex; flex-direction: column; gap: 10px; }

.log { padding: 8px 0; border-bottom: 1px dashed #eef1f0; }
.log:last-child { border-bottom: none; }
.log__head { display: flex; justify-content: space-between; gap: 10px; }
.log__action { font-size: 13px; font-weight: 600; color: #0f766e; }
.log__time { font-size: 12px; color: #8a93a6; }
.log__msg { font-size: 13px; color: #5a6478; margin-top: 2px; word-break: break-all; }
</style>
