<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="onBack">{{ $t('mAgents.back') }}</button>
      <span class="m-top__title">{{ $t('mAgents.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <!-- ============ LIST VIEW ============ -->
    <div class="m-body" v-if="!detailId">
      <!-- Filters -->
      <div class="card">
        <div class="filters">
          <input
            class="inp"
            v-model="keyword"
            :placeholder="$t('mAgents.searchPlaceholder')"
            @keyup.enter="reload"
          />
          <select class="inp" v-model="statusFilter" @change="reload">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option value="active">{{ $t('mAgents.statusActive') }}</option>
            <option value="inactive">{{ $t('mAgents.statusInactive') }}</option>
          </select>
        </div>
        <button class="btn btn--primary btn--block" @click="openCreate">{{ $t('mAgents.createBtn') }}</button>
      </div>

      <!-- Create form -->
      <div class="card" v-if="formOpen">
        <div class="form-title">{{ $t('mAgents.formCreateTitle') }}</div>

        <label class="lab">{{ $t('mAgents.agentCode') }}</label>
        <input class="inp" v-model="form.agent_code" :placeholder="$t('mAgents.phCode')" />

        <label class="lab">{{ $t('mAgents.agentName') }}</label>
        <input class="inp" v-model="form.agent_name" :placeholder="$t('mAgents.phName')" />

        <label class="lab">{{ $t('mAgents.contactName') }}</label>
        <input class="inp" v-model="form.contact_name" :placeholder="$t('mAgents.phContactName')" />

        <label class="lab">{{ $t('mAgents.contactPhone') }}</label>
        <input class="inp" v-model="form.contact_phone" :placeholder="$t('mAgents.phContactPhone')" />

        <label class="lab">{{ $t('mAgents.defaultCostRatePct') }}</label>
        <input class="inp" v-model="form.default_cost_rate_pct" type="number" step="0.01" :placeholder="$t('mAgents.phRate')" />

        <label class="lab">{{ $t('common.status') }}</label>
        <select class="inp" v-model="form.status">
          <option value="active">{{ $t('mAgents.optActive') }}</option>
          <option value="inactive">{{ $t('mAgents.optInactive') }}</option>
        </select>

        <label class="lab">{{ $t('mAgents.settleMethod') }}</label>
        <select class="inp" v-model="form.settle_method">
          <option value="gcash">GCash</option>
          <option value="bank">{{ $t('mAgents.optBank') }}</option>
          <option value="usdt">USDT</option>
        </select>

        <label class="lab">{{ $t('mAgents.settleAccountNo') }}</label>
        <input class="inp" v-model="form.settle_account_no" :placeholder="$t('mAgents.phSettleAccountNo')" />

        <label class="lab">{{ $t('mAgents.settleAccountName') }}</label>
        <input class="inp" v-model="form.settle_account_name" :placeholder="$t('mAgents.phAccountName')" />

        <label class="lab">{{ $t('mAgents.settleBankName') }}</label>
        <input class="inp" v-model="form.settle_bank_name" :placeholder="$t('mAgents.phBankName')" />

        <label class="lab">{{ $t('mAgents.remarkOptional') }}</label>
        <textarea class="inp inp--area" v-model="form.remark" rows="3" :placeholder="$t('mAgents.phRemark')"></textarea>

        <div v-if="formError" class="err">{{ formError }}</div>

        <div class="form-actions">
          <button class="btn btn--ghost" @click="closeForm" :disabled="saving">{{ $t('common.cancel') }}</button>
          <button class="btn btn--primary" @click="saveCreate" :disabled="saving">
            {{ saving ? $t('common.saving') : $t('common.save') }}
          </button>
        </div>
      </div>

      <!-- States -->
      <div v-if="loading && !list.length" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err">{{ error }}</div>
      <div v-else-if="!list.length" class="muted center">{{ $t('common.noData') }}</div>

      <!-- List -->
      <div v-else>
        <div class="card item" v-for="a in list" :key="a.id" @click="openDetail(a.id)">
          <div class="item__head">
            <div>
              <div class="item__name">{{ a.agent_name }}</div>
              <div class="item__code">{{ a.agent_code }}</div>
            </div>
            <span class="chip" :class="statusClass(a.status)">{{ statusLabel(a.status) }}</span>
          </div>

          <div class="item__meta">
            <span>{{ $t('mAgents.phone') }}{{ a.contact_phone || '-' }}</span>
            <span>{{ $t('mAgents.costRate') }}{{ pct(a.default_cost_rate) }}</span>
          </div>
          <div class="item__meta">
            <span>{{ $t('mAgents.merchantCount') }}{{ a.merchant_count ?? 0 }}</span>
            <span>{{ $t('mAgents.pendingCount') }}{{ a.pending_count ?? 0 }}</span>
          </div>
          <div class="item__meta">
            <span>{{ $t('mAgents.unsettledCommission') }}₱{{ money(a.unsettled_commission) }}</span>
            <span>{{ $t('mAgents.settledColon') }}₱{{ money(a.total_settled) }}</span>
          </div>
        </div>

        <button
          v-if="list.length < total"
          class="btn btn--ghost btn--block"
          @click="loadMore"
          :disabled="loading"
        >
          {{ loading ? $t('common.loading') : $t('mAgents.loadMore') }}
        </button>
      </div>
    </div>

    <!-- ============ DETAIL VIEW ============ -->
    <div class="m-body" v-else>
      <button class="btn btn--ghost btn--sm back-link" @click="closeDetail">{{ $t('mAgents.backList') }}</button>

      <div v-if="detailLoading" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="detailError" class="err">{{ detailError }}</div>

      <template v-else-if="detail">
        <!-- Agent info / edit -->
        <div class="card">
          <div class="item__head">
            <div>
              <div class="item__name">{{ detail.agent_name }}</div>
              <div class="item__code">{{ detail.agent_code }}</div>
            </div>
            <span class="chip" :class="statusClass(detail.status)">{{ statusLabel(detail.status) }}</span>
          </div>
          <div class="kv"><span>{{ $t('mAgents.contactName') }}</span><b>{{ detail.contact_name || '-' }}</b></div>
          <div class="kv"><span>{{ $t('mAgents.contactPhone') }}</span><b>{{ detail.contact_phone || '-' }}</b></div>
          <div class="kv"><span>{{ $t('mAgents.defaultCostRate') }}</span><b>{{ pct(detail.default_cost_rate) }}</b></div>
          <div class="kv"><span>{{ $t('mAgents.settleMethod') }}</span><b>{{ settleLabel(detail.settle_method) }}</b></div>
          <div class="kv"><span>{{ $t('mAgents.settleAccountNo') }}</span><b>{{ detail.settle_account_no || '-' }}</b></div>
          <div class="kv"><span>{{ $t('mAgents.settleAccountName') }}</span><b>{{ detail.settle_account_name || '-' }}</b></div>
          <div class="kv"><span>{{ $t('mAgents.settleBank') }}</span><b>{{ detail.settle_bank_name || '-' }}</b></div>
          <div class="kv" v-if="detail.remark"><span>{{ $t('common.notes') }}</span><b>{{ detail.remark }}</b></div>
          <div class="form-actions">
            <button class="btn btn--ghost" @click="openEdit">{{ $t('common.edit') }}</button>
            <button class="btn btn--primary" @click="doPreviewSettlement">{{ $t('mAgents.settleBtn') }}</button>
          </div>
        </div>

        <!-- Edit form -->
        <div class="card" v-if="editOpen">
          <div class="form-title">{{ $t('mAgents.editTitle') }}</div>

          <label class="lab">{{ $t('mAgents.agentName') }}</label>
          <input class="inp" v-model="eform.agent_name" />

          <label class="lab">{{ $t('mAgents.contactName') }}</label>
          <input class="inp" v-model="eform.contact_name" />

          <label class="lab">{{ $t('mAgents.contactPhone') }}</label>
          <input class="inp" v-model="eform.contact_phone" />

          <label class="lab">{{ $t('mAgents.defaultCostRatePct') }}</label>
          <input class="inp" v-model="eform.default_cost_rate_pct" type="number" step="0.01" />

          <label class="lab">{{ $t('common.status') }}</label>
          <select class="inp" v-model="eform.status">
            <option value="active">{{ $t('mAgents.optActive') }}</option>
            <option value="inactive">{{ $t('mAgents.optInactive') }}</option>
          </select>

          <label class="lab">{{ $t('mAgents.settleMethod') }}</label>
          <select class="inp" v-model="eform.settle_method">
            <option value="gcash">GCash</option>
            <option value="bank">{{ $t('mAgents.optBank') }}</option>
            <option value="usdt">USDT</option>
          </select>

          <label class="lab">{{ $t('mAgents.settleAccountNo') }}</label>
          <input class="inp" v-model="eform.settle_account_no" />

          <label class="lab">{{ $t('mAgents.settleAccountName') }}</label>
          <input class="inp" v-model="eform.settle_account_name" />

          <label class="lab">{{ $t('mAgents.settleBankName') }}</label>
          <input class="inp" v-model="eform.settle_bank_name" />

          <label class="lab">{{ $t('common.notes') }}</label>
          <textarea class="inp inp--area" v-model="eform.remark" rows="3"></textarea>

          <div v-if="editError" class="err">{{ editError }}</div>

          <div class="form-actions">
            <button class="btn btn--ghost" @click="editOpen = false" :disabled="editSaving">{{ $t('common.cancel') }}</button>
            <button class="btn btn--primary" @click="saveEdit" :disabled="editSaving">
              {{ editSaving ? $t('common.saving') : $t('common.save') }}
            </button>
          </div>
        </div>

        <!-- Assigned merchants -->
        <div class="card">
          <div class="form-title">{{ $t('mAgents.boundMerchants') }}</div>

          <div v-if="merLoading" class="muted center">{{ $t('common.loading') }}</div>
          <div v-else-if="merError" class="err">{{ merError }}</div>
          <div v-else-if="!agentMerchants.length" class="muted center">{{ $t('mAgents.noBoundMerchants') }}</div>
          <div v-else>
            <div class="subitem" v-for="m in agentMerchants" :key="m.id">
              <div>
                <div class="subitem__name">{{ m.merchant_name }}</div>
                <div class="item__code">{{ m.merchant_code }}</div>
                <div class="subitem__rates">
                  {{ $t('mAgents.merchantRatesLine', { payoutRate: pct(m.merchant_payout_rate), cost: pct(m.payout_cost_rate) }) }}
                </div>
              </div>
              <button class="btn btn--danger btn--sm" @click="removeMerchant(m)">{{ $t('mAgents.removeBtn') }}</button>
            </div>
          </div>

          <div class="add-box">
            <label class="lab">{{ $t('mAgents.addMerchant') }}</label>
            <select class="inp" v-model="addMerchantId">
              <option value="">{{ $t('mAgents.selectMerchant') }}</option>
              <option v-for="m in allMerchants" :key="m.id" :value="m.id">
                {{ m.merchant_name }} ({{ m.merchant_code }})
              </option>
            </select>
            <label class="lab">{{ $t('mAgents.costRatePct') }}</label>
            <input class="inp" v-model="addCostRatePct" type="number" step="0.01" :placeholder="$t('mAgents.phRate2')" />
            <div v-if="addError" class="err">{{ addError }}</div>
            <button class="btn btn--primary btn--block" @click="addMerchant" :disabled="adding">
              {{ adding ? $t('mAgents.addingText') : $t('mAgents.addMerchantBtn') }}
            </button>
          </div>
        </div>

        <!-- Commissions -->
        <div class="card">
          <div class="form-title">{{ $t('mAgents.commissionsTitle') }}</div>
          <div v-if="comLoading" class="muted center">{{ $t('common.loading') }}</div>
          <div v-else-if="comError" class="err">{{ comError }}</div>
          <div v-else-if="!commissions.length" class="muted center">{{ $t('common.noData') }}</div>
          <div v-else>
            <div class="subitem" v-for="c in commissions" :key="c.id">
              <div>
                <div class="subitem__name">{{ c.task_no }}</div>
                <div class="subitem__rates">
                  {{ $t('mAgents.commissionLine', { amount: money(c.transaction_amount), rate: pct(c.merchant_rate), cost: pct(c.agent_cost_rate) }) }}
                </div>
                <div class="item__code">{{ fmtDate(c.created_at) }}</div>
              </div>
              <div class="subitem__right">
                <div class="subitem__amt">₱{{ money(c.commission_amount) }}</div>
                <span class="chip" :class="comStatusClass(c.status)">{{ comStatusLabel(c.status) }}</span>
              </div>
            </div>
          </div>
        </div>
      </template>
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

/* ---------- list ---------- */
const loading = ref(false);
const error = ref('');
const list = ref([]);
const total = ref(0);
const page = ref(1);
const keyword = ref('');
const statusFilter = ref('');

/* ---------- create form ---------- */
const formOpen = ref(false);
const saving = ref(false);
const formError = ref('');
const form = reactive({
  agent_code: '',
  agent_name: '',
  contact_name: '',
  contact_phone: '',
  default_cost_rate_pct: '',
  status: 'active',
  settle_method: 'bank',
  settle_account_no: '',
  settle_account_name: '',
  settle_bank_name: '',
  remark: '',
});

/* ---------- detail ---------- */
const detailId = ref(null);
const detail = ref(null);
const detailLoading = ref(false);
const detailError = ref('');

/* edit */
const editOpen = ref(false);
const editSaving = ref(false);
const editError = ref('');
const eform = reactive({
  agent_name: '',
  contact_name: '',
  contact_phone: '',
  default_cost_rate_pct: '',
  status: 'active',
  settle_method: 'bank',
  settle_account_no: '',
  settle_account_name: '',
  settle_bank_name: '',
  remark: '',
});

/* merchants */
const merLoading = ref(false);
const merError = ref('');
const agentMerchants = ref([]);
const allMerchants = ref([]);
const addMerchantId = ref('');
const addCostRatePct = ref('');
const addError = ref('');
const adding = ref(false);

/* commissions */
const comLoading = ref(false);
const comError = ref('');
const commissions = ref([]);

/* ---------- helpers ---------- */
function money(x) {
  const n = Number(x);
  if (!isFinite(n)) return '0.00';
  return n.toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}
function pct(rate) {
  const n = Number(rate);
  if (!isFinite(n)) return '-';
  return (n * 100).toLocaleString(undefined, { maximumFractionDigits: 4 }) + '%';
}
function pctToRate(v) {
  const n = Number(v);
  if (!isFinite(n)) return 0;
  return n / 100;
}
function fmtDate(s) {
  if (!s) return '';
  const d = new Date(s);
  return isNaN(d.getTime()) ? String(s) : d.toLocaleString();
}
function statusLabel(s) {
  return { active: t('mAgents.statusActive'), inactive: t('mAgents.statusInactive') }[s] || s || '-';
}
function statusClass(s) {
  if (s === 'active') return 'chip--ok';
  if (s === 'inactive') return 'chip--danger';
  return '';
}
function settleLabel(m) {
  return { gcash: 'GCash', bank: t('mAgents.methodBank'), usdt: 'USDT' }[m] || m || '-';
}
function comStatusLabel(s) {
  return { settled: t('mAgents.comSettled'), unsettled: t('mAgents.comUnsettled') }[s] || s || '-';
}
function comStatusClass(s) {
  if (s === 'settled') return 'chip--ok';
  if (s === 'unsettled') return 'chip--warn';
  return '';
}

function onBack() {
  if (detailId.value) {
    closeDetail();
  } else {
    router.push('/m/home');
  }
}

/* ---------- list load ---------- */
async function fetchList(append = false) {
  loading.value = true;
  error.value = '';
  try {
    const args = { page: page.value, page_size: PAGE_SIZE };
    if (keyword.value.trim()) args.keyword = keyword.value.trim();
    if (statusFilter.value) args.status = statusFilter.value;
    const data = await adminApi.getAgents(args);
    const items = data?.list || [];
    total.value = data?.total ?? items.length;
    list.value = append ? list.value.concat(items) : items;
  } catch (e) {
    error.value = e?.message || t('mAgents.loadFailed');
  } finally {
    loading.value = false;
  }
}
function reload() {
  page.value = 1;
  fetchList(false);
}
function loadMore() {
  page.value += 1;
  fetchList(true);
}

/* ---------- create ---------- */
function openCreate() {
  Object.assign(form, {
    agent_code: '',
    agent_name: '',
    contact_name: '',
    contact_phone: '',
    default_cost_rate_pct: '',
    status: 'active',
    settle_method: 'bank',
    settle_account_no: '',
    settle_account_name: '',
    settle_bank_name: '',
    remark: '',
  });
  formError.value = '';
  formOpen.value = true;
}
function closeForm() {
  formOpen.value = false;
  formError.value = '';
}
async function saveCreate() {
  formError.value = '';
  if (!form.agent_code.trim()) { formError.value = t('mAgents.errCode'); return; }
  if (!form.agent_name.trim()) { formError.value = t('mAgents.errName'); return; }
  saving.value = true;
  try {
    await adminApi.createAgent({
      agent_code: form.agent_code.trim(),
      agent_name: form.agent_name.trim(),
      contact_name: form.contact_name.trim(),
      contact_phone: form.contact_phone.trim(),
      default_cost_rate: pctToRate(form.default_cost_rate_pct),
      status: form.status,
      settle_method: form.settle_method,
      settle_account_no: form.settle_account_no.trim(),
      settle_account_name: form.settle_account_name.trim(),
      settle_bank_name: form.settle_bank_name.trim(),
      remark: form.remark.trim(),
    });
    closeForm();
    reload();
  } catch (e) {
    formError.value = e?.message || t('mAgents.createFailed');
  } finally {
    saving.value = false;
  }
}

/* ---------- detail ---------- */
async function openDetail(id) {
  detailId.value = id;
  editOpen.value = false;
  await loadDetail();
  loadAgentMerchants();
  loadAllMerchants();
  loadCommissions();
}
function closeDetail() {
  detailId.value = null;
  detail.value = null;
}
async function loadDetail() {
  detailLoading.value = true;
  detailError.value = '';
  try {
    detail.value = await adminApi.getAgent(detailId.value);
  } catch (e) {
    detailError.value = e?.message || t('mAgents.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}

/* ---------- edit ---------- */
function openEdit() {
  const d = detail.value || {};
  Object.assign(eform, {
    agent_name: d.agent_name || '',
    contact_name: d.contact_name || '',
    contact_phone: d.contact_phone || '',
    default_cost_rate_pct: d.default_cost_rate != null ? Number(d.default_cost_rate) * 100 : '',
    status: d.status || 'active',
    settle_method: d.settle_method || 'bank',
    settle_account_no: d.settle_account_no || '',
    settle_account_name: d.settle_account_name || '',
    settle_bank_name: d.settle_bank_name || '',
    remark: d.remark || '',
  });
  editError.value = '';
  editOpen.value = true;
}
async function saveEdit() {
  editError.value = '';
  if (!eform.agent_name.trim()) { editError.value = t('mAgents.errName'); return; }
  editSaving.value = true;
  try {
    await adminApi.updateAgent(detailId.value, {
      agent_name: eform.agent_name.trim(),
      contact_name: eform.contact_name.trim(),
      contact_phone: eform.contact_phone.trim(),
      default_cost_rate: pctToRate(eform.default_cost_rate_pct),
      status: eform.status,
      settle_method: eform.settle_method,
      settle_account_no: eform.settle_account_no.trim(),
      settle_account_name: eform.settle_account_name.trim(),
      settle_bank_name: eform.settle_bank_name.trim(),
      remark: eform.remark.trim(),
    });
    editOpen.value = false;
    await loadDetail();
  } catch (e) {
    editError.value = e?.message || t('mAgents.saveFailed');
  } finally {
    editSaving.value = false;
  }
}

/* ---------- merchants ---------- */
async function loadAgentMerchants() {
  merLoading.value = true;
  merError.value = '';
  try {
    const data = await adminApi.getAgentMerchants(detailId.value);
    agentMerchants.value = data?.list || [];
  } catch (e) {
    merError.value = e?.message || t('mAgents.loadFailed');
  } finally {
    merLoading.value = false;
  }
}
async function loadAllMerchants() {
  try {
    const data = await adminApi.merchants({ page_size: 200 });
    allMerchants.value = data?.list || [];
  } catch (e) {
    allMerchants.value = [];
  }
}
async function addMerchant() {
  addError.value = '';
  if (!addMerchantId.value) { addError.value = t('mAgents.errSelectMerchant'); return; }
  adding.value = true;
  try {
    await adminApi.addAgentMerchant(detailId.value, {
      merchant_id: addMerchantId.value,
      payout_cost_rate: pctToRate(addCostRatePct.value),
    });
    addMerchantId.value = '';
    addCostRatePct.value = '';
    await loadAgentMerchants();
  } catch (e) {
    addError.value = e?.message || t('mAgents.addFailed');
  } finally {
    adding.value = false;
  }
}
async function removeMerchant(m) {
  if (!window.confirm(t('mAgents.confirmRemove', { name: m.merchant_name }))) return;
  try {
    await adminApi.removeAgentMerchant(detailId.value, m.merchant_id);
    await loadAgentMerchants();
  } catch (e) {
    alert(e?.message || t('mAgents.removeFailed'));
  }
}

/* ---------- commissions ---------- */
async function loadCommissions() {
  comLoading.value = true;
  comError.value = '';
  try {
    const data = await adminApi.getAgentCommissions(detailId.value, { page_size: 50 });
    commissions.value = data?.list || [];
  } catch (e) {
    comError.value = e?.message || t('mAgents.loadFailed');
  } finally {
    comLoading.value = false;
  }
}

/* ---------- settlement ---------- */
async function doPreviewSettlement() {
  try {
    const p = await adminApi.previewSettlement({ party_type: 'agent', party_id: detailId.value });
    const count = p?.commission_count ?? 0;
    const amt = money(p?.total_commission);
    const method = settleLabel(p?.settle_method);
    const acct = p?.settle_account_no || '-';
    if (!count) {
      alert(t('mAgents.noSettlable'));
      return;
    }
    const ok = window.confirm(
      t('mAgents.settlePreview', { count, amount: amt, method, acct })
    );
    if (!ok) return;
    await adminApi.createSettlement({ party_type: 'agent', party_id: detailId.value });
    alert(t('mAgents.settleCreated'));
    await loadDetail();
    await loadCommissions();
  } catch (e) {
    alert(e?.message || t('mAgents.settleFailed'));
  }
}

onMounted(reload);
</script>

<style scoped>
.m-page {
  background: #f4f7f6;
  min-height: 100dvh;
  display: flex;
  flex-direction: column;
}
.m-top {
  display: flex;
  align-items: center;
  height: 50px;
  background: #0f766e;
  color: #fff;
  padding: 0 8px;
}
.m-top__back {
  background: none;
  border: none;
  color: #fff;
  font-size: 16px;
  padding: 6px 8px;
}
.m-top__title {
  flex: 1;
  text-align: center;
  font-size: 17px;
  font-weight: 600;
}
.m-top__spacer {
  width: 56px;
}
.m-body {
  flex: 1;
  padding: 14px;
  overflow-y: auto;
}

.card {
  background: #fff;
  border-radius: 14px;
  padding: 14px;
  margin-bottom: 12px;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06);
}

.filters {
  display: flex;
  gap: 8px;
  margin-bottom: 10px;
}
.filters .inp {
  flex: 1;
}

.inp {
  width: 100%;
  height: 44px;
  border: 1px solid #d8dce6;
  border-radius: 10px;
  padding: 0 12px;
  font-size: 16px;
  box-sizing: border-box;
  background: #fff;
  color: #134e4a;
}
.inp:focus {
  outline: none;
  border-color: #0f766e;
}
.inp:disabled {
  background: #f1f3f5;
  color: #8a93a6;
}
.inp--area {
  height: auto;
  padding: 10px 12px;
  resize: vertical;
}

.lab {
  display: block;
  font-size: 13px;
  color: #5a6478;
  margin: 10px 0 4px;
}

.form-title {
  font-size: 16px;
  font-weight: 600;
  color: #134e4a;
  margin-bottom: 6px;
}
.form-actions {
  display: flex;
  gap: 10px;
  margin-top: 14px;
}
.form-actions .btn {
  flex: 1;
}

.btn {
  height: 44px;
  border-radius: 10px;
  font-size: 15px;
  border: 1px solid transparent;
  padding: 0 14px;
}
.btn--block {
  width: 100%;
}
.btn--sm {
  height: 36px;
  font-size: 13px;
  padding: 0 12px;
}
.btn--primary {
  background: #0f766e;
  color: #fff;
}
.btn--ghost {
  background: #fff;
  color: #5a6478;
  border: 1px solid #d8dce6;
}
.btn--danger {
  background: #e64340;
  color: #fff;
}
.btn:disabled {
  opacity: 0.6;
}
.back-link {
  margin-bottom: 12px;
}

.item__head {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}
.item__name {
  font-size: 16px;
  font-weight: 600;
  color: #134e4a;
}
.item__code {
  font-size: 12px;
  color: #8a93a6;
  margin-top: 2px;
}
.item__meta {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-top: 8px;
  font-size: 13px;
  color: #5a6478;
}

.kv {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-top: 8px;
  font-size: 13px;
  color: #5a6478;
}
.kv b {
  color: #134e4a;
  font-weight: 600;
  text-align: right;
  word-break: break-all;
}

.subitem {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 10px;
  padding: 10px 0;
  border-top: 1px solid #eef1f4;
}
.subitem:first-of-type {
  border-top: none;
}
.subitem__name {
  font-size: 14px;
  font-weight: 600;
  color: #134e4a;
}
.subitem__rates {
  font-size: 12px;
  color: #5a6478;
  margin-top: 2px;
}
.subitem__right {
  text-align: right;
  white-space: nowrap;
}
.subitem__amt {
  font-size: 14px;
  font-weight: 600;
  color: #0e8a63;
  margin-bottom: 4px;
}
.add-box {
  margin-top: 12px;
  padding-top: 12px;
  border-top: 1px dashed #d8dce6;
}
.add-box .btn {
  margin-top: 10px;
}

.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
}
.chip--ok {
  background: #e6f7f0;
  color: #0e8a63;
}
.chip--danger {
  background: #fdeaea;
  color: #e64340;
}
.chip--warn {
  background: #fff4e5;
  color: #d98300;
}

.muted {
  color: #8a93a6;
  font-size: 14px;
}
.center {
  text-align: center;
  padding: 24px 0;
}
.err {
  color: #e64340;
  font-size: 14px;
  margin: 8px 0;
}
</style>
