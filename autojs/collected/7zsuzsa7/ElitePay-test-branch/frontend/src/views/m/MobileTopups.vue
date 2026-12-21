<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mTopups.back') }}</button>
      <span class="m-top__title">{{ $t('mTopups.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <main class="m-body">
      <!-- Toolbar -->
      <section class="card">
        <div class="row">
          <input class="inp" v-model="kw" :placeholder="$t('mTopups.searchPlaceholder')" @keyup.enter="reload" />
        </div>
        <div class="row gap">
          <select class="inp" v-model="statusFilter" @change="reload">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option v-for="s in STATUSES" :key="s" :value="s">{{ statusText(s) }}</option>
          </select>
          <button class="btn-primary sm" @click="reload">{{ $t('mTopups.query') }}</button>
        </div>
        <button class="btn-outline full" @click="toggleCreate">{{ showCreate ? $t('mTopups.collapse') : $t('mTopups.newTopup') }}</button>
      </section>

      <!-- Create form -->
      <section v-if="showCreate" class="card">
        <h3 class="form-title">{{ $t('mTopups.createTitle') }}</h3>
        <label class="lbl">{{ $t('mTopups.merchant') }}</label>
        <select class="inp mb" v-model="form.merchant_id">
          <option value="">{{ $t('mTopups.selectMerchant') }}</option>
          <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
        </select>
        <label class="lbl">{{ $t('common.amount') }}</label>
        <input class="inp mb" type="number" v-model="form.amount" :placeholder="$t('common.amount')" />
        <label class="lbl">{{ $t('mTopups.currency') }}</label>
        <select class="inp mb" v-model="form.currency">
          <option value="PHP">PHP (₱)</option>
          <option value="USDT">USDT</option>
        </select>
        <label class="lbl">{{ $t('common.notes') }}</label>
        <textarea class="inp mb" rows="2" v-model="form.remark" :placeholder="$t('common.notes')"></textarea>
        <p v-if="createErr" class="err">{{ createErr }}</p>
        <button class="btn-primary full" :disabled="creating" @click="doCreate">{{ creating ? $t('mTopups.submitting') : $t('common.create') }}</button>
      </section>

      <!-- List -->
      <p v-if="loading" class="muted">{{ $t('common.loading') }}</p>
      <p v-else-if="listErr" class="err">{{ listErr }}</p>
      <p v-else-if="!items.length" class="muted">{{ $t('common.noData') }}</p>

      <section v-for="t in items" :key="t.id" class="card item" @click="openDetail(t.id)">
        <div class="item-head">
          <span class="no">{{ t.topup_no }}</span>
          <span class="chip" :class="chipClass(t.status)">{{ statusText(t.status) }}</span>
        </div>
        <div class="item-row"><span class="k">{{ $t('mTopups.merchant') }}</span><span class="v">{{ t.merchant_name }}</span></div>
        <div class="item-row"><span class="k">{{ $t('mTopups.method') }}</span><span class="v">{{ t.payment_method || '-' }}</span></div>
        <div class="item-row"><span class="k">{{ $t('common.amount') }}</span><span class="v money">{{ money(t.amount) }}</span></div>
        <div class="item-row"><span class="k">{{ $t('common.time') }}</span><span class="v">{{ t.created_at }}</span></div>
      </section>

      <button v-if="!loading && items.length < total" class="btn-outline full" :disabled="loadingMore" @click="loadMore">
        {{ loadingMore ? $t('common.loading') : $t('mTopups.loadMore') }}
      </button>
    </main>

    <!-- Detail overlay -->
    <div v-if="detailOpen" class="overlay" @click.self="closeDetail">
      <div class="sheet">
        <div class="sheet-head">
          <span class="sheet-title">{{ $t('mTopups.detailTitle') }}</span>
          <button class="x" @click="closeDetail">✕</button>
        </div>
        <div class="sheet-body">
          <p v-if="detailLoading" class="muted">{{ $t('common.loading') }}</p>
          <p v-else-if="detailErr" class="err">{{ detailErr }}</p>
          <template v-else-if="detail">
            <div class="item-row"><span class="k">{{ $t('mTopups.no') }}</span><span class="v">{{ detail.topup_no }}</span></div>
            <div class="item-row"><span class="k">{{ $t('mTopups.merchant') }}</span><span class="v">{{ detail.merchant_name }}</span></div>
            <div class="item-row"><span class="k">{{ $t('common.status') }}</span><span class="v"><span class="chip" :class="chipClass(detail.status)">{{ statusText(detail.status) }}</span></span></div>
            <div class="item-row"><span class="k">{{ $t('common.amount') }}</span><span class="v money">{{ money(detail.amount) }}</span></div>
            <div class="item-row"><span class="k">{{ $t('mTopups.method') }}</span><span class="v">{{ detail.payment_method || '-' }}</span></div>
            <div class="item-row" v-if="detail.expire_at"><span class="k">{{ $t('mTopups.expire') }}</span><span class="v">{{ detail.expire_at }}</span></div>

            <template v-if="detail.payment_method && String(detail.payment_method).toUpperCase().includes('USDT')">
              <h4 class="sec">{{ $t('mTopups.usdtInfo') }}</h4>
              <div class="item-row"><span class="k">{{ $t('mTopups.usdtAmount') }}</span><span class="v">{{ detail.usdt_amount ?? '-' }}</span></div>
              <div class="item-row"><span class="k">{{ $t('mTopups.rate') }}</span><span class="v">{{ detail.usdt_rate ?? '-' }}</span></div>
              <div class="item-row"><span class="k">{{ $t('mTopups.txHash') }}</span><span class="v small">{{ detail.usdt_tx_hash || $t('mTopups.unconfirmed') }}</span></div>
            </template>

            <template v-if="detail.bank_items && detail.bank_items.length">
              <h4 class="sec">{{ $t('mTopups.allocatedCards', { n: detail.bank_items.length }) }}</h4>
              <div v-for="b in detail.bank_items" :key="b.id" class="bank-card">
                <div class="item-row"><span class="k">{{ $t('mTopups.bank') }}</span><span class="v">{{ b.bank_name }}</span></div>
                <div class="item-row"><span class="k">{{ $t('mTopups.accountName') }}</span><span class="v">{{ b.account_name }}</span></div>
                <div class="item-row"><span class="k">{{ $t('mTopups.accountNo') }}</span><span class="v">{{ b.account_no }}</span></div>
                <div class="item-row"><span class="k">{{ $t('mTopups.allocatedAmount') }}</span><span class="v money">{{ money(b.allocated_amount) }}</span></div>
                <div class="item-row"><span class="k">{{ $t('common.status') }}</span><span class="v"><span class="chip" :class="chipClass(b.status)">{{ statusText(b.status) }}</span></span></div>
                <a v-if="b.payment_proof_url" :href="resolveFileUrl(b.payment_proof_url)" target="_blank">
                  <img class="proof" :src="resolveFileUrl(b.payment_proof_url)" :alt="$t('mTopups.proof')" />
                </a>
              </div>
            </template>

            <template v-else-if="detail.assigned_bank_name">
              <h4 class="sec">{{ $t('mTopups.assignedBank') }}</h4>
              <div class="item-row"><span class="k">{{ $t('mTopups.bank') }}</span><span class="v">{{ detail.assigned_bank_name }}</span></div>
              <div class="item-row"><span class="k">{{ $t('mTopups.accountName') }}</span><span class="v">{{ detail.assigned_account_name }}</span></div>
              <div class="item-row"><span class="k">{{ $t('mTopups.accountNo') }}</span><span class="v">{{ detail.assigned_account_no }}</span></div>
              <div class="item-row"><span class="k">{{ $t('mTopups.receiverPhone') }}</span><span class="v">{{ detail.assigned_receiver_phone }}</span></div>
            </template>

            <!-- Legacy manual assign -->
            <template v-if="canManualAssign">
              <h4 class="sec">{{ $t('mTopups.manualAssign') }}</h4>
              <input class="inp mb" v-model="assign.assigned_bank_name" :placeholder="$t('mTopups.bankNamePh')" />
              <input class="inp mb" v-model="assign.assigned_account_name" :placeholder="$t('mTopups.accountName')" />
              <input class="inp mb" v-model="assign.assigned_account_no" :placeholder="$t('mTopups.accountNo')" />
              <input class="inp mb" v-model="assign.assigned_receiver_phone" :placeholder="$t('mTopups.receiverPhone')" />
              <button class="btn-outline full" :disabled="acting" @click="doAssign">{{ $t('mTopups.assignBank') }}</button>
            </template>

            <label class="lbl">{{ $t('mTopups.actionRemark') }}</label>
            <textarea class="inp mb" rows="2" v-model="actRemark" :placeholder="$t('mTopups.actionRemarkPh')"></textarea>
            <p v-if="actErr" class="err">{{ actErr }}</p>
            <div class="row gap">
              <button class="btn-primary half" :disabled="acting" @click="doConfirm">{{ $t('common.confirm') }}</button>
              <button class="btn-danger half" :disabled="acting" @click="doReject">{{ $t('common.reject') }}</button>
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
import { adminApi, resolveFileUrl } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const STATUSES = ['pending', 'waiting_payment', 'paid_submitted', 'partial', 'confirmed', 'success', 'cancelled', 'failed', 'expired'];
const STATUS_TEXT = computed(() => ({
  pending: t('common.pending'), waiting_payment: t('mTopups.statusWaitingPayment'), paid_submitted: t('mTopups.statusPaidSubmitted'), partial: t('mTopups.statusPartial'),
  confirmed: t('mTopups.statusConfirmed'), success: t('common.success'), cancelled: t('common.cancelled'), failed: t('common.failed'), expired: t('mTopups.statusExpired')
}));
function statusText(s) { return STATUS_TEXT.value[s] || s || '-'; }
function chipClass(s) {
  if (['success', 'confirmed'].includes(s)) return 'chip--ok';
  if (['failed', 'cancelled', 'expired'].includes(s)) return 'chip--bad';
  if (['pending', 'waiting_payment', 'paid_submitted', 'partial'].includes(s)) return 'chip--warn';
  return '';
}
function money(x) { return Number(x || 0).toLocaleString(); }

const PAGE_SIZE = 20;
const items = ref([]);
const total = ref(0);
const page = ref(1);
const loading = ref(false);
const loadingMore = ref(false);
const listErr = ref('');
const kw = ref('');
const statusFilter = ref('');

async function fetchList(reset) {
  listErr.value = '';
  if (reset) { loading.value = true; page.value = 1; }
  else loadingMore.value = true;
  try {
    const q = { page: page.value, page_size: PAGE_SIZE };
    if (statusFilter.value) q.status = statusFilter.value;
    const res = await adminApi.topups(q);
    let list = res.list || [];
    if (kw.value.trim()) {
      const k = kw.value.trim().toLowerCase();
      list = list.filter(t => String(t.topup_no || '').toLowerCase().includes(k) || String(t.merchant_name || '').toLowerCase().includes(k));
    }
    items.value = reset ? list : items.value.concat(list);
    total.value = res.total || items.value.length;
  } catch (e) {
    listErr.value = e.message || t('mTopups.loadFailed');
  } finally {
    loading.value = false;
    loadingMore.value = false;
  }
}
function reload() { fetchList(true); }
function loadMore() { page.value += 1; fetchList(false); }

// merchants for dropdown
const merchants = ref([]);
async function loadMerchants() {
  try { const res = await adminApi.merchants({ page_size: 100 }); merchants.value = res.list || []; } catch { /* ignore */ }
}

// create
const showCreate = ref(false);
const creating = ref(false);
const createErr = ref('');
const form = reactive({ merchant_id: '', amount: '', currency: 'PHP', remark: '' });
function toggleCreate() {
  showCreate.value = !showCreate.value;
  if (showCreate.value && !merchants.value.length) loadMerchants();
}
async function doCreate() {
  createErr.value = '';
  if (!form.merchant_id) { createErr.value = t('mTopups.selectMerchant'); return; }
  if (!form.amount || Number(form.amount) <= 0) { createErr.value = t('mTopups.invalidAmount'); return; }
  creating.value = true;
  try {
    await adminApi.createTopup({
      merchant_id: form.merchant_id,
      amount: Number(form.amount),
      currency: form.currency,
      remark: form.remark
    });
    showCreate.value = false;
    form.merchant_id = ''; form.amount = ''; form.currency = 'PHP'; form.remark = '';
    reload();
  } catch (e) {
    createErr.value = e.message || t('mTopups.createFailed');
  } finally {
    creating.value = false;
  }
}

// detail
const detailOpen = ref(false);
const detailLoading = ref(false);
const detailErr = ref('');
const detail = ref(null);
const currentId = ref(null);
const acting = ref(false);
const actErr = ref('');
const actRemark = ref('');
const assign = reactive({ assigned_bank_name: '', assigned_account_name: '', assigned_account_no: '', assigned_receiver_phone: '' });

const canManualAssign = computed(() => {
  const d = detail.value;
  if (!d) return false;
  return (!d.bank_items || !d.bank_items.length) && ['pending', 'waiting_payment'].includes(d.status);
});

async function openDetail(id) {
  currentId.value = id;
  detailOpen.value = true;
  detail.value = null;
  detailErr.value = '';
  actErr.value = '';
  actRemark.value = '';
  assign.assigned_bank_name = ''; assign.assigned_account_name = ''; assign.assigned_account_no = ''; assign.assigned_receiver_phone = '';
  detailLoading.value = true;
  try {
    detail.value = await adminApi.getTopup(id);
  } catch (e) {
    detailErr.value = e.message || t('mTopups.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}
function closeDetail() { detailOpen.value = false; }

async function refreshDetail() {
  try { detail.value = await adminApi.getTopup(currentId.value); } catch { /* ignore */ }
  reload();
}

async function doAssign() {
  actErr.value = '';
  if (!assign.assigned_bank_name || !assign.assigned_account_no) { actErr.value = t('mTopups.fillBankCard'); return; }
  acting.value = true;
  try {
    await adminApi.assignBank(currentId.value, { ...assign });
    await refreshDetail();
  } catch (e) {
    actErr.value = e.message || t('mTopups.assignFailed');
  } finally {
    acting.value = false;
  }
}
async function doConfirm() {
  actErr.value = '';
  if (!window.confirm(t('mTopups.confirmTopup'))) return;
  acting.value = true;
  try {
    await adminApi.confirmTopup(currentId.value, { remark: actRemark.value });
    await refreshDetail();
  } catch (e) {
    actErr.value = e.message || t('mTopups.confirmFailed');
  } finally {
    acting.value = false;
  }
}
async function doReject() {
  actErr.value = '';
  if (!window.confirm(t('mTopups.rejectConfirm'))) return;
  acting.value = true;
  try {
    await adminApi.rejectTopup(currentId.value, { remark: actRemark.value });
    await refreshDetail();
  } catch (e) {
    actErr.value = e.message || t('mTopups.rejectFailed');
  } finally {
    acting.value = false;
  }
}

onMounted(() => { reload(); });
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; padding: 0 12px; height: 50px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 48px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.row { display: flex; }
.row.gap { gap: 8px; margin-top: 8px; }
.full { width: 100%; margin-top: 8px; }
.half { flex: 1; }

.inp { width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; }
textarea.inp { height: auto; padding: 8px 12px; }
.inp:focus { outline: none; border-color: #0f766e; }
.mb { margin-bottom: 10px; }
.lbl { display: block; font-size: 13px; color: #5a6478; margin-bottom: 4px; }
.form-title { font-size: 15px; color: #134e4a; margin: 0 0 10px; }

.btn-primary { background: #0f766e; color: #fff; border: none; border-radius: 10px; height: 44px; font-size: 15px; }
.btn-primary.sm { height: 44px; padding: 0 16px; }
.btn-outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; border-radius: 10px; height: 44px; font-size: 15px; }
.btn-danger { background: #e64340; color: #fff; border: none; border-radius: 10px; height: 44px; font-size: 15px; }
button:disabled { opacity: .6; }

.muted { color: #8a93a6; text-align: center; padding: 16px 0; }
.err { color: #e64340; font-size: 13px; margin: 6px 0; }

.item { cursor: pointer; }
.item-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; }
.no { font-weight: 600; color: #134e4a; font-size: 14px; }
.item-row { display: flex; justify-content: space-between; font-size: 13px; padding: 3px 0; }
.item-row .k { color: #5a6478; }
.item-row .v { color: #134e4a; text-align: right; max-width: 65%; word-break: break-all; }
.item-row .v.small { font-size: 11px; }
.money { color: #0e8a63; font-weight: 600; }

.chip { border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--bad { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }

.overlay { position: fixed; inset: 0; background: rgba(0,0,0,.4); display: flex; align-items: flex-end; z-index: 50; }
.sheet { background: #f4f7f6; width: 100%; max-height: 88dvh; border-radius: 16px 16px 0 0; display: flex; flex-direction: column; }
.sheet-head { display: flex; justify-content: space-between; align-items: center; padding: 14px; border-bottom: 1px solid #e2e8e6; }
.sheet-title { font-weight: 600; color: #134e4a; }
.x { background: none; border: none; font-size: 18px; color: #8a93a6; }
.sheet-body { padding: 14px; overflow-y: auto; }
.sec { font-size: 14px; color: #134e4a; margin: 14px 0 6px; }
.bank-card { background: #fff; border-radius: 10px; padding: 10px; margin-bottom: 8px; }
.proof { width: 100%; border-radius: 8px; margin-top: 6px; }
</style>
