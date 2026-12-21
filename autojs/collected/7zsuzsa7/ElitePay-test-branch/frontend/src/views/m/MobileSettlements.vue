<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mSettlements.back') }}</button>
      <span class="m-top__title">{{ $t('mSettlements.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Overview totals -->
      <div class="card overview">
        <div class="ov-item">
          <div class="ov-label">{{ $t('mSettlements.pendingAmount') }}</div>
          <div class="ov-amt pending">₱ {{ money(totals.pending) }}</div>
        </div>
        <div class="ov-item">
          <div class="ov-label">{{ $t('mSettlements.paidAmount') }}</div>
          <div class="ov-amt paid">₱ {{ money(totals.paid) }}</div>
        </div>
      </div>

      <!-- Filters + actions -->
      <div class="card">
        <div class="filters">
          <select v-model="filterPartyType" class="ipt" @change="reload">
            <option value="">{{ $t('mSettlements.allPartyTypes') }}</option>
            <option value="account_provider">{{ $t('mSettlements.partyAccountProvider') }}</option>
            <option value="agent">{{ $t('mSettlements.partyAgent') }}</option>
          </select>
          <select v-model="filterStatus" class="ipt" @change="reload">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option value="pending">{{ $t('mSettlements.statusPending') }}</option>
            <option value="paid">{{ $t('mSettlements.statusPaid') }}</option>
          </select>
        </div>
        <div class="btn-row">
          <button class="btn btn-outline" @click="togglePreview">{{ showPreview ? $t('mSettlements.collapsePreview') : $t('mSettlements.settlePreview') }}</button>
          <button class="btn btn-primary" @click="toggleCreate">{{ showCreate ? $t('mSettlements.cancelCreate') : $t('mSettlements.newSettlement') }}</button>
        </div>
      </div>

      <!-- Preview panel -->
      <div v-if="showPreview" class="card">
        <div class="panel-title">{{ $t('mSettlements.settlePreview') }}</div>
        <div class="form-grid">
          <label class="fld">
            <span class="lbl">{{ $t('mSettlements.partyType') }}</span>
            <select v-model="previewForm.party_type" class="ipt">
              <option value="">{{ $t('common.all') }}</option>
              <option value="account_provider">{{ $t('mSettlements.partyAccountProvider') }}</option>
              <option value="agent">{{ $t('mSettlements.partyAgent') }}</option>
            </select>
          </label>
        </div>
        <button class="btn btn-primary full" :disabled="previewLoading" @click="doPreview">
          {{ previewLoading ? $t('common.loading') : $t('mSettlements.getPreview') }}
        </button>
        <div v-if="previewError" class="err">{{ previewError }}</div>
        <div v-if="previewResult" class="preview-box">
          <pre class="preview-json">{{ pretty(previewResult) }}</pre>
        </div>
      </div>

      <!-- Create panel -->
      <div v-if="showCreate" class="card">
        <div class="panel-title">{{ $t('mSettlements.createTitle') }}</div>
        <div class="form-grid">
          <label class="fld">
            <span class="lbl">{{ $t('mSettlements.partyType') }}</span>
            <select v-model="createForm.party_type" class="ipt">
              <option value="account_provider">{{ $t('mSettlements.partyAccountProvider') }}</option>
              <option value="agent">{{ $t('mSettlements.partyAgent') }}</option>
            </select>
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('mSettlements.partyNameId') }}</span>
            <input v-model="createForm.party_name" class="ipt" :placeholder="$t('mSettlements.phPartyName')" />
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('mSettlements.settleMethod') }}</span>
            <input v-model="createForm.settle_method" class="ipt" :placeholder="$t('mSettlements.phSettleMethod')" />
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('mSettlements.settleAccountNo') }}</span>
            <input v-model="createForm.settle_account_no" class="ipt" :placeholder="$t('mSettlements.phAccountNo')" />
          </label>
          <label class="fld">
            <span class="lbl">{{ $t('mSettlements.settleAccountName') }}</span>
            <input v-model="createForm.settle_account_name" class="ipt" :placeholder="$t('mSettlements.phAccountName')" />
          </label>
        </div>
        <button class="btn btn-primary full" :disabled="createLoading" @click="doCreate">
          {{ createLoading ? $t('mSettlements.creating') : $t('mSettlements.confirmCreate') }}
        </button>
        <div v-if="createError" class="err">{{ createError }}</div>
      </div>

      <!-- List -->
      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err">{{ error }}</div>
      <div v-else-if="list.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <div v-for="s in list" :key="s.id" class="card item">
        <div class="item-head">
          <div class="item-name">{{ s.party_name || ('#' + s.id) }}</div>
          <span class="chip" :class="statusClass(s.status)">{{ statusText(s.status) }}</span>
        </div>
        <div class="item-row">
          <span class="chip" :class="partyClass(s.party_type)">{{ partyText(s.party_type) }}</span>
          <span class="muted">{{ $t('mSettlements.commissionCount') }}{{ s.commission_count ?? '-' }}</span>
        </div>
        <div class="item-amt">{{ $t('mSettlements.settleAmount') }}<b>₱ {{ money(s.total_commission) }}</b></div>
        <div class="item-meta">
          <div v-if="s.settle_method">{{ $t('mSettlements.methodLabel') }}{{ s.settle_method }}</div>
          <div v-if="s.settle_account_no">{{ $t('mSettlements.accountNoLabel') }}{{ s.settle_account_no }}</div>
          <div v-if="s.settle_account_name">{{ $t('mSettlements.accountNameLabel') }}{{ s.settle_account_name }}</div>
          <div v-if="s.paid_at">{{ $t('mSettlements.paidAtLabel') }}{{ s.paid_at }}</div>
          <div v-if="s.gpo_expense_id">{{ $t('mSettlements.gpoExpenseIdLabel') }}{{ s.gpo_expense_id }}</div>
        </div>
        <div class="item-actions">
          <button v-if="s.status !== 'paid'" class="btn btn-primary sm" @click="openPay(s)">{{ $t('mSettlements.pay') }}</button>
          <button
            v-if="s.status === 'paid' && !s.gpo_expense_id"
            class="btn btn-outline sm"
            @click="doPushGpo(s)"
          >{{ $t('mSettlements.pushGpo') }}</button>
        </div>
      </div>

      <button
        v-if="list.length > 0 && list.length < total"
        class="btn btn-outline full"
        :disabled="loading"
        @click="loadMore"
      >{{ loading ? $t('common.loading') : $t('mSettlements.loadMore') }}</button>
    </div>

    <!-- Pay modal -->
    <div v-if="payTarget" class="modal-mask" @click.self="payTarget = null">
      <div class="modal">
        <div class="panel-title">{{ $t('mSettlements.confirmPay') }}</div>
        <div class="pay-info">
          <div>{{ $t('mSettlements.partyLabel') }}<b>{{ payTarget.party_name || ('#' + payTarget.id) }}</b></div>
          <div>{{ $t('mSettlements.amountLabel') }}<b>₱ {{ money(payTarget.total_commission) }}</b></div>
          <div v-if="payTarget.settle_method">{{ $t('mSettlements.methodLabel') }}{{ payTarget.settle_method }}</div>
          <div v-if="payTarget.settle_account_no">{{ $t('mSettlements.accountNoLabel') }}{{ payTarget.settle_account_no }}</div>
          <div v-if="payTarget.settle_account_name">{{ $t('mSettlements.accountNameLabel') }}{{ payTarget.settle_account_name }}</div>
        </div>
        <label class="chk">
          <input type="checkbox" v-model="payPushToGpo" />
          <span>{{ $t('mSettlements.pushToGpoAfter') }}</span>
        </label>
        <div v-if="payError" class="err">{{ payError }}</div>
        <div class="btn-row">
          <button class="btn btn-outline" :disabled="payLoading" @click="payTarget = null">{{ $t('common.cancel') }}</button>
          <button class="btn btn-primary" :disabled="payLoading" @click="doPay">
            {{ payLoading ? $t('mSettlements.processing') : $t('mSettlements.confirmPay') }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const PAGE_SIZE = 50;

const list = ref([]);
const total = ref(0);
const page = ref(1);
const loading = ref(false);
const error = ref('');
const totals = reactive({ pending: 0, paid: 0 });

const filterPartyType = ref('');
const filterStatus = ref('');

const money = (x) => Number(x || 0).toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
const pretty = (o) => { try { return JSON.stringify(o, null, 2); } catch { return String(o); } };

function statusText(s) { return s === 'paid' ? t('mSettlements.statusPaid') : s === 'pending' ? t('mSettlements.statusPending') : (s || '-'); }
function statusClass(s) { return s === 'paid' ? 'chip-ok' : s === 'pending' ? 'chip-warn' : ''; }
function partyText(pt) { return pt === 'account_provider' ? t('mSettlements.partyAccountProvider') : pt === 'agent' ? t('mSettlements.partyAgent') : (pt || '-'); }
function partyClass(pt) { return pt === 'account_provider' ? 'chip-blue' : pt === 'agent' ? 'chip-purple' : ''; }

async function fetchPage(reset) {
  loading.value = true;
  error.value = '';
  try {
    const q = { page: page.value, page_size: PAGE_SIZE };
    if (filterPartyType.value) q.party_type = filterPartyType.value;
    if (filterStatus.value) q.status = filterStatus.value;
    const res = await adminApi.getSettlements(q);
    const items = res?.list || [];
    if (reset) list.value = items;
    else list.value = list.value.concat(items);
    total.value = Number(res?.total || 0);
    totals.pending = Number(res?.total_pending_amount || 0);
    totals.paid = Number(res?.total_paid_amount || 0);
  } catch (e) {
    error.value = e?.message || t('mSettlements.loadFailed');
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

/* Preview */
const showPreview = ref(false);
const previewForm = reactive({ party_type: '' });
const previewResult = ref(null);
const previewLoading = ref(false);
const previewError = ref('');

function togglePreview() {
  showPreview.value = !showPreview.value;
  if (showPreview.value) showCreate.value = false;
}

async function doPreview() {
  previewLoading.value = true;
  previewError.value = '';
  previewResult.value = null;
  try {
    const q = {};
    if (previewForm.party_type) q.party_type = previewForm.party_type;
    previewResult.value = await adminApi.previewSettlement(q);
  } catch (e) {
    previewError.value = e?.message || t('mSettlements.previewFailed');
  } finally {
    previewLoading.value = false;
  }
}

/* Create */
const showCreate = ref(false);
const createForm = reactive({
  party_type: 'account_provider',
  party_name: '',
  settle_method: '',
  settle_account_no: '',
  settle_account_name: '',
});
const createLoading = ref(false);
const createError = ref('');

function toggleCreate() {
  showCreate.value = !showCreate.value;
  if (showCreate.value) showPreview.value = false;
}

async function doCreate() {
  createLoading.value = true;
  createError.value = '';
  try {
    const body = { party_type: createForm.party_type };
    if (createForm.party_name) body.party_name = createForm.party_name;
    if (createForm.settle_method) body.settle_method = createForm.settle_method;
    if (createForm.settle_account_no) body.settle_account_no = createForm.settle_account_no;
    if (createForm.settle_account_name) body.settle_account_name = createForm.settle_account_name;
    await adminApi.createSettlement(body);
    showCreate.value = false;
    createForm.party_name = '';
    createForm.settle_method = '';
    createForm.settle_account_no = '';
    createForm.settle_account_name = '';
    reload();
  } catch (e) {
    createError.value = e?.message || t('mSettlements.createFailed');
  } finally {
    createLoading.value = false;
  }
}

/* Pay */
const payTarget = ref(null);
const payPushToGpo = ref(false);
const payLoading = ref(false);
const payError = ref('');

function openPay(s) {
  payTarget.value = s;
  payPushToGpo.value = false;
  payError.value = '';
}

async function doPay() {
  if (!payTarget.value) return;
  payLoading.value = true;
  payError.value = '';
  try {
    const res = await adminApi.paySettlement(payTarget.value.id, { push_to_gpo: payPushToGpo.value });
    if (res && res.gpo_error) {
      alert(t('mSettlements.payOkPushFailed', { e: res.gpo_error }));
    }
    payTarget.value = null;
    reload();
  } catch (e) {
    payError.value = e?.message || t('mSettlements.payFailed');
  } finally {
    payLoading.value = false;
  }
}

/* Push to GPO */
async function doPushGpo(s) {
  if (!window.confirm(t('mSettlements.confirmPushGpo', { name: s.party_name || ('#' + s.id) }))) return;
  try {
    await adminApi.pushSettlementToGpo(s.id);
    reload();
  } catch (e) {
    alert(e?.message || t('mSettlements.pushFailed'));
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

.overview { display: flex; gap: 12px; }
.ov-item { flex: 1; }
.ov-label { font-size: 12px; color: #8a93a6; margin-bottom: 4px; }
.ov-amt { font-size: 18px; font-weight: 700; }
.ov-amt.pending { color: #d98300; }
.ov-amt.paid { color: #0e8a63; }

.filters { display: flex; gap: 10px; margin-bottom: 10px; }
.filters .ipt { flex: 1; }

.btn-row { display: flex; gap: 10px; }
.btn-row .btn { flex: 1; }

.ipt {
  width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px;
  padding: 0 12px; font-size: 16px; background: #fff; box-sizing: border-box; color: #134e4a;
}
.ipt:focus { outline: none; border-color: #0f766e; }

.panel-title { font-size: 15px; font-weight: 600; color: #134e4a; margin-bottom: 12px; }
.form-grid { display: flex; flex-direction: column; gap: 12px; margin-bottom: 12px; }
.fld { display: flex; flex-direction: column; gap: 6px; }
.lbl { font-size: 13px; color: #5a6478; }

.btn { height: 44px; border-radius: 10px; font-size: 15px; border: 1px solid transparent; cursor: pointer; }
.btn.full { width: 100%; }
.btn.sm { height: 36px; padding: 0 16px; font-size: 14px; }
.btn-primary { background: #0f766e; color: #fff; }
.btn-primary:disabled { opacity: .6; }
.btn-outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn-danger { background: #e64340; color: #fff; }

.item-head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.item-name { font-size: 16px; font-weight: 600; color: #134e4a; }
.item-row { display: flex; align-items: center; gap: 10px; margin-bottom: 8px; }
.item-amt { font-size: 14px; color: #134e4a; margin-bottom: 8px; }
.item-amt b { font-size: 16px; }
.item-meta { font-size: 13px; color: #8a93a6; display: flex; flex-direction: column; gap: 3px; margin-bottom: 10px; }
.item-actions { display: flex; gap: 10px; }

.chip {
  display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e;
  font-size: 12px; padding: 2px 8px;
}
.chip-ok { background: #e6f7f0; color: #0e8a63; }
.chip-warn { background: #fff4e5; color: #d98300; }
.chip-blue { background: #e6f0fb; color: #2563c4; }
.chip-purple { background: #f0e9fb; color: #7c4dd6; }

.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 20px 0; }
.err { color: #e64340; font-size: 13px; margin-top: 10px; }

.preview-box { margin-top: 12px; }
.preview-json {
  background: #f4f7f6; border-radius: 10px; padding: 12px; font-size: 12px;
  color: #134e4a; white-space: pre-wrap; word-break: break-all; max-height: 320px; overflow: auto;
}

.modal-mask {
  position: fixed; inset: 0; background: rgba(0,0,0,.4); display: flex;
  align-items: center; justify-content: center; padding: 20px; z-index: 50;
}
.modal { background: #fff; border-radius: 14px; padding: 18px; width: 100%; max-width: 360px; }
.pay-info { font-size: 14px; color: #134e4a; display: flex; flex-direction: column; gap: 6px; margin-bottom: 14px; }
.chk { display: flex; align-items: center; gap: 8px; font-size: 14px; color: #5a6478; margin-bottom: 14px; }
.chk input { width: 18px; height: 18px; }
</style>
