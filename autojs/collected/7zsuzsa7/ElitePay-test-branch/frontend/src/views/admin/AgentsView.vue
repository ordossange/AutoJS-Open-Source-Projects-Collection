<template>
  <div class="stack">

    <!-- ══ Page header ══ -->
    <div class="pg-header">
      <div>
        <h2 class="pg-title">{{ $t('agents.title') }}</h2>
        <p class="pg-desc">{{ $t('agents.desc') }}</p>
      </div>
    </div>

    <!-- ══ Stats cards ══ -->
    <div class="stat-row">
      <div class="stat-card">
        <div class="stat-icon stat-icon-purple">🤝</div>
        <div class="stat-body">
          <div class="stat-val">{{ total }}</div>
          <div class="stat-lbl">{{ $t('agents.title') }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon stat-icon-amber">💰</div>
        <div class="stat-body">
          <div class="stat-val stat-warn">{{ fmtMoney(totalUnsettled) }}</div>
          <div class="stat-lbl">{{ $t('agents.unsettledCommission') }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon stat-icon-green">✅</div>
        <div class="stat-body">
          <div class="stat-val stat-ok">{{ fmtMoney(totalSettledAll) }}</div>
          <div class="stat-lbl">{{ $t('agents.totalSettled') }}</div>
        </div>
      </div>
    </div>

    <!-- ══ Toolbar + Table ══ -->
    <div class="panel">
      <div class="toolbar">
        <div class="toolbar-left">
          <input v-model="keyword" class="t-input" :placeholder="$t('common.search')" @keyup.enter="doSearch" />
          <select v-model="filterStatus" class="t-select" @change="doSearch">
            <option value="">{{ $t('common.all') }}</option>
            <option value="active">{{ $t('status.active') }}</option>
            <option value="inactive">{{ $t('status.disabled') }}</option>
          </select>
          <button class="btn-default" @click="doSearch">{{ $t('common.search') }}</button>
          <button class="btn-ghost" @click="doReset">{{ $t('common.reset') }}</button>
        </div>
        <button class="btn-primary" @click="openCreate">{{ $t('agents.add') }}</button>
      </div>

      <div v-if="loadError" class="state-error">
        <span>{{ loadError }}</span>
        <button class="btn-ghost" @click="load">{{ $t('common.retry') }}</button>
      </div>
      <div v-else-if="loading" class="state-loading">{{ $t('common.loading') }}</div>

      <div v-else-if="!agents.length" class="state-empty">
        <div class="empty-icon">🤝</div>
        <div class="empty-msg">{{ $t('agents.noData') }}</div>
        <button class="btn-primary" @click="openCreate">{{ $t('agents.noDataCta') }}</button>
      </div>

      <template v-else>
        <table class="data-table">
          <thead>
            <tr>
              <th>{{ $t('agents.agentCode') }}</th>
              <th>{{ $t('agents.agentName') }}</th>
              <th>{{ $t('agents.contactPhone') }}</th>
              <th class="th-right">{{ $t('agents.defaultCostRate') }}</th>
              <th class="th-center">{{ $t('agents.merchantCount') }}</th>
              <th class="th-right">{{ $t('agents.unsettledCommission') }}</th>
              <th class="th-center">{{ $t('agents.pendingCount') }}</th>
              <th class="th-center">{{ $t('common.status') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="a in agents" :key="a.id">
              <td><code class="mono-sm">{{ a.agent_code }}</code></td>
              <td class="td-name">{{ a.agent_name }}</td>
              <td class="td-muted">{{ a.contact_phone || '—' }}</td>
              <td class="td-right td-rate">{{ fmtRate(a.default_cost_rate) }}</td>
              <td class="td-center">{{ a.merchant_count ?? 0 }}</td>
              <td class="td-right" :class="Number(a.unsettled_commission) > 0 ? 'td-warn' : 'td-muted'">
                {{ fmtMoney(a.unsettled_commission) }}
              </td>
              <td class="td-center">
                <span v-if="Number(a.pending_count) > 0" class="badge badge-amber">{{ a.pending_count }}</span>
                <span v-else class="td-muted">0</span>
              </td>
              <td class="td-center">
                <span :class="['badge', a.status === 'active' ? 'badge-green' : 'badge-gray']">
                  {{ a.status === 'active' ? $t('status.active') : $t('status.disabled') }}
                </span>
              </td>
              <td>
                <div class="action-btns">
                  <button class="btn-sm" @click="openEdit(a)">{{ $t('common.edit') }}</button>
                  <button class="btn-sm btn-sm-blue" @click="openMerchants(a)">{{ $t('agents.merchants') }}</button>
                  <button class="btn-sm" @click="openCommissions(a)">{{ $t('agents.commissions') }}</button>
                  <button v-if="Number(a.pending_count) > 0" class="btn-sm btn-sm-teal" @click="openSettle(a)">
                    {{ $t('agents.createSettlement') }}
                  </button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>

        <Pagination :page="page" :page-size="pageSize" :total="total"
                    @update:page="p => { page = p; load(); }" @update:page-size="onPageSize" />
      </template>
    </div>

    <!-- ══ Create/Edit modal ══ -->
    <Teleport to="body">
      <div v-if="showModal" class="overlay" @click.self="showModal = false">
        <div class="modal">
          <div class="modal-header">
            <h3>{{ editing ? $t('agents.edit') : $t('agents.add') }}</h3>
            <button class="modal-close" @click="showModal = false">✕</button>
          </div>
          <div class="modal-body">
            <div class="form-grid">
              <div class="form-field">
                <label>{{ $t('agents.agentCode') }}</label>
                <input v-model="form.agent_code" :disabled="!!editing" :class="{ disabled: !!editing }" />
              </div>
              <div class="form-field">
                <label>{{ $t('agents.agentName') }}</label>
                <input v-model="form.agent_name" />
              </div>
              <div class="form-field">
                <label>{{ $t('agents.contactName') }}</label>
                <input v-model="form.contact_name" />
              </div>
              <div class="form-field">
                <label>{{ $t('agents.contactPhone') }}</label>
                <input v-model="form.contact_phone" />
              </div>
              <div class="form-field">
                <label>{{ $t('agents.defaultCostRate') }} (%)</label>
                <input v-model="form.default_cost_rate" type="number" step="0.0001" min="0" max="100" />
              </div>
              <div class="form-field">
                <label>{{ $t('common.status') }}</label>
                <select v-model="form.status">
                  <option value="active">{{ $t('status.active') }}</option>
                  <option value="inactive">{{ $t('status.disabled') }}</option>
                </select>
              </div>
              <div class="form-field">
                <label>{{ $t('agents.settleMethod') }}</label>
                <select v-model="form.settle_method">
                  <option value="gcash">GCash</option>
                  <option value="bank">Bank Transfer</option>
                  <option value="usdt">USDT</option>
                </select>
              </div>
              <div class="form-field">
                <label>{{ $t('agents.settleAccountNo') }}</label>
                <input v-model="form.settle_account_no" />
              </div>
              <div class="form-field">
                <label>{{ $t('agents.settleAccountName') }}</label>
                <input v-model="form.settle_account_name" />
              </div>
              <div v-if="form.settle_method === 'bank'" class="form-field">
                <label>{{ $t('agents.settleBankName') }}</label>
                <input v-model="form.settle_bank_name" />
              </div>
              <div class="form-field form-full">
                <label>{{ $t('common.remark') }}</label>
                <input v-model="form.remark" />
              </div>
            </div>
          </div>
          <div class="modal-footer">
            <button class="btn-default" @click="showModal = false">{{ $t('common.cancel') }}</button>
            <button class="btn-primary" :disabled="saving" @click="save">
              {{ saving ? $t('common.saving') : $t('common.save') }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- ══ Merchants modal ══ -->
    <Teleport to="body">
      <div v-if="showMerchants" class="overlay" @click.self="showMerchants = false">
        <div class="modal modal-lg">
          <div class="modal-header">
            <h3>{{ selectedAgent?.agent_name }} — {{ $t('agents.merchants') }}</h3>
            <button class="modal-close" @click="showMerchants = false">✕</button>
          </div>
          <div class="modal-body">
            <!-- Add merchant bar -->
            <div class="add-merchant-bar">
              <select v-model="newMerchantId" class="t-select t-select-grow">
                <option value="">— {{ $t('agents.addMerchant') }} —</option>
                <option v-for="m in allMerchants" :key="m.id" :value="m.id">
                  {{ m.merchant_name }} <span v-if="m.merchant_code">({{ m.merchant_code }})</span>
                </option>
              </select>
              <div class="cost-rate-wrap">
                <input v-model="newCostRate" type="number" step="0.0001" min="0" max="100"
                  :placeholder="$t('agents.costRate') + ' %'" class="t-input t-input-sm" />
              </div>
              <button class="btn-primary" :disabled="!newMerchantId" @click="doAddMerchant">
                {{ $t('common.add') }}
              </button>
            </div>

            <table class="data-table">
              <thead>
                <tr>
                  <th>{{ $t('agents.merchantCode') }}</th>
                  <th>{{ $t('agents.merchantName') }}</th>
                  <th class="th-right">{{ $t('agents.merchantRate') }}</th>
                  <th class="th-right">{{ $t('agents.costRate') }}</th>
                  <th class="th-right">{{ $t('agents.spread') }}</th>
                  <th>{{ $t('common.actions') }}</th>
                </tr>
              </thead>
              <tbody>
                <tr v-if="!agentMerchants.length">
                  <td colspan="6" class="td-empty">{{ $t('common.noData') }}</td>
                </tr>
                <tr v-for="m in agentMerchants" :key="m.id">
                  <td><code class="mono-sm">{{ m.merchant_code }}</code></td>
                  <td class="td-name">{{ m.merchant_name }}</td>
                  <td class="td-right td-rate">{{ fmtRate(m.merchant_payout_rate) }}</td>
                  <td class="td-right td-rate">{{ fmtRate(m.payout_cost_rate) }}</td>
                  <td class="td-right" :class="(Number(m.merchant_payout_rate) - Number(m.payout_cost_rate)) > 0 ? 'td-ok' : 'td-warn'">
                    {{ fmtRate(Number(m.merchant_payout_rate) - Number(m.payout_cost_rate)) }}
                  </td>
                  <td>
                    <button class="btn-sm btn-sm-red" @click="doRemoveMerchant(m)">
                      {{ $t('agents.removeMerchant') }}
                    </button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
          <div class="modal-footer">
            <button class="btn-default" @click="showMerchants = false">{{ $t('common.close') }}</button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- ══ Commissions modal ══ -->
    <Teleport to="body">
      <div v-if="showCommissions" class="overlay" @click.self="showCommissions = false">
        <div class="modal modal-lg">
          <div class="modal-header">
            <h3>{{ selectedAgent?.agent_name }} — {{ $t('agents.commissions') }}</h3>
            <button class="modal-close" @click="showCommissions = false">✕</button>
          </div>
          <div class="modal-body">
            <table class="data-table">
              <thead>
                <tr>
                  <th>{{ $t('agents.taskNo') }}</th>
                  <th class="th-right">{{ $t('agents.transactionAmount') }}</th>
                  <th class="th-right">{{ $t('agents.merchantRate') }}</th>
                  <th class="th-right">{{ $t('agents.costRate') }}</th>
                  <th class="th-right">{{ $t('agents.commissionAmount') }}</th>
                  <th class="th-center">{{ $t('common.status') }}</th>
                  <th>{{ $t('common.createdAt') }}</th>
                </tr>
              </thead>
              <tbody>
                <tr v-if="!commissions.length">
                  <td colspan="7" class="td-empty">{{ $t('common.noData') }}</td>
                </tr>
                <tr v-for="c in commissions" :key="c.id">
                  <td><code class="mono-sm">{{ c.task_no || '—' }}</code></td>
                  <td class="td-right">{{ fmtMoney(c.transaction_amount) }}</td>
                  <td class="td-right td-rate">{{ fmtRate(c.merchant_rate) }}</td>
                  <td class="td-right td-rate">{{ fmtRate(c.agent_cost_rate) }}</td>
                  <td class="td-right td-ok">{{ fmtMoney(c.commission_amount) }}</td>
                  <td class="td-center">
                    <span :class="['badge', c.status === 'settled' ? 'badge-green' : 'badge-amber']">{{ c.status }}</span>
                  </td>
                  <td class="td-muted">{{ fmtDate(c.created_at) }}</td>
                </tr>
              </tbody>
            </table>
          </div>
          <div class="modal-footer">
            <button class="btn-default" @click="showCommissions = false">{{ $t('common.close') }}</button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- ══ Settlement preview modal ══ -->
    <Teleport to="body">
      <div v-if="showSettle" class="overlay" @click.self="showSettle = false">
        <div class="modal">
          <div class="modal-header">
            <h3>{{ $t('agents.createSettlement') }}</h3>
            <button class="modal-close" @click="showSettle = false">✕</button>
          </div>
          <div class="modal-body">
            <div class="settle-party">{{ settleTarget?.agent_name }}</div>
            <div v-if="settlePreview" class="settle-preview">
              <div class="settle-row">
                <span>{{ $t('settlements.pendingCommissions') }}</span>
                <strong>{{ settlePreview.commission_count }}</strong>
              </div>
              <div class="settle-row settle-total">
                <span>{{ $t('settlements.totalToSettle') }}</span>
                <strong class="td-ok">{{ fmtMoney(settlePreview.total_commission) }} PHP</strong>
              </div>
              <div class="settle-row">
                <span>{{ $t('agents.settleMethod') }}</span>
                <span>{{ settlePreview.settle_method || '—' }}</span>
              </div>
              <div class="settle-row">
                <span>{{ $t('agents.settleAccountNo') }}</span>
                <code class="mono-sm">{{ settlePreview.settle_account_no || '—' }}</code>
              </div>
            </div>
            <div v-else class="state-loading">{{ $t('common.loading') }}</div>
          </div>
          <div class="modal-footer">
            <button class="btn-default" @click="showSettle = false">{{ $t('common.cancel') }}</button>
            <button class="btn-primary" :disabled="settling || !settlePreview?.commission_count" @click="doSettle">
              {{ settling ? $t('common.saving') : $t('common.confirm') }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>

  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import Pagination from '../../components/Pagination.vue';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

const agents     = ref([]);
const total      = ref(0);
const page       = ref(1);
const pageSize   = ref(50);
const keyword    = ref('');
const filterStatus = ref('');
const loading    = ref(false);
const loadError  = ref('');

const totalUnsettled = computed(() => agents.value.reduce((s, a) => s + Number(a.unsettled_commission || 0), 0));
const totalSettledAll = computed(() => agents.value.reduce((s, a) => s + Number(a.total_settled || 0), 0));
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

const showModal  = ref(false);
const editing    = ref(null);
const saving     = ref(false);
const form       = ref({});

const showMerchants  = ref(false);
const selectedAgent  = ref(null);
const agentMerchants = ref([]);
const allMerchants   = ref([]);
const newMerchantId  = ref('');
const newCostRate    = ref(0);

const showCommissions = ref(false);
const commissions     = ref([]);

const showSettle    = ref(false);
const settleTarget  = ref(null);
const settlePreview = ref(null);
const settling      = ref(false);

function emptyForm() {
  return { agent_code: '', agent_name: '', contact_name: '', contact_phone: '',
           status: 'active', default_cost_rate: 0, settle_method: 'gcash',
           settle_account_no: '', settle_account_name: '', settle_bank_name: '', remark: '' };
}

function fmtMoney(v) { return Number(v || 0).toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }
function fmtRate(v)  { return (Number(v || 0) * 100).toFixed(4) + '%'; }
function fmtDate(v)  { if (!v) return '—'; return String(v).slice(0, 16).replace('T', ' '); }

async function load() {
  loading.value = true;
  loadError.value = '';
  try {
    const data = await adminApi.getAgents({ keyword: keyword.value, status: filterStatus.value, page: page.value, page_size: pageSize.value });
    agents.value = data.list || [];
    total.value  = data.total || 0;
  } catch (e) { loadError.value = e.message; }
  finally { loading.value = false; }
}

function doSearch() { page.value = 1; load(); }
function doReset()  { keyword.value = ''; filterStatus.value = ''; page.value = 1; load(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; load(); }

function openCreate() { editing.value = null; form.value = emptyForm(); showModal.value = true; }
function openEdit(a)  { editing.value = a; form.value = { ...a, default_cost_rate: Number(a.default_cost_rate || 0) * 100 }; showModal.value = true; }

async function save() {
  saving.value = true;
  try {
    const body = { ...form.value, default_cost_rate: Number(form.value.default_cost_rate || 0) / 100 };
    if (editing.value) {
      await adminApi.updateAgent(editing.value.id, body);
      toast(t('agents.updated'), 'success');
    } else {
      await adminApi.createAgent(body);
      toast(t('agents.created'), 'success');
    }
    showModal.value = false;
    load();
  } catch (e) { toast(e.message, 'error'); }
  saving.value = false;
}

async function openMerchants(a) {
  selectedAgent.value = a;
  agentMerchants.value = [];
  newMerchantId.value  = '';
  newCostRate.value    = 0;
  showMerchants.value  = true;
  if (!allMerchants.value.length) {
    try { allMerchants.value = (await adminApi.merchants({ page_size: 500 })).list || []; } catch {}
  }
  try {
    agentMerchants.value = (await adminApi.getAgentMerchants(a.id)).list || [];
  } catch (e) { toast(e.message, 'error'); }
}

async function doAddMerchant() {
  try {
    await adminApi.addAgentMerchant(selectedAgent.value.id, {
      merchant_id: newMerchantId.value,
      payout_cost_rate: Number(newCostRate.value) / 100
    });
    agentMerchants.value = (await adminApi.getAgentMerchants(selectedAgent.value.id)).list || [];
    newMerchantId.value = '';
    newCostRate.value   = 0;
    load();
  } catch (e) { toast(e.message, 'error'); }
}

async function doRemoveMerchant(m) {
  if (!confirm(t('agents.removeMerchantConfirm'))) return;
  try {
    await adminApi.removeAgentMerchant(selectedAgent.value.id, m.merchant_id);
    agentMerchants.value = agentMerchants.value.filter(x => x.merchant_id !== m.merchant_id);
    load();
  } catch (e) { toast(e.message, 'error'); }
}

async function openCommissions(a) {
  selectedAgent.value = a;
  commissions.value   = [];
  showCommissions.value = true;
  try {
    commissions.value = (await adminApi.getAgentCommissions(a.id, { page_size: 100 })).list || [];
  } catch (e) { toast(e.message, 'error'); }
}

async function openSettle(a) {
  settleTarget.value  = a;
  settlePreview.value = null;
  showSettle.value    = true;
  try {
    settlePreview.value = await adminApi.previewSettlement({ party_type: 'agent', party_id: a.id });
  } catch (e) { toast(e.message, 'error'); }
}

async function doSettle() {
  settling.value = true;
  try {
    await adminApi.createSettlement({ party_type: 'agent', party_id: settleTarget.value.id });
    toast(t('settlements.created'), 'success');
    showSettle.value = false;
    load();
  } catch (e) { toast(e.message, 'error'); }
  settling.value = false;
}

onMounted(load);
</script>

<style scoped>
.pg-header { margin-bottom: 4px; }
.pg-title  { font-size: 18px; font-weight: 700; color: #1e293b; margin: 0 0 4px; }
.pg-desc   { font-size: 13px; color: #64748b; margin: 0; }

.stat-row  { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; }
.stat-card { background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; padding: 16px 18px;
             display: flex; align-items: center; gap: 14px; }
.stat-icon { width: 42px; height: 42px; border-radius: 10px; display: flex; align-items: center;
             justify-content: center; font-size: 20px; flex-shrink: 0; }
.stat-icon-purple { background: #ede9fe; }
.stat-icon-amber  { background: #fef3c7; }
.stat-icon-green  { background: #dcfce7; }
.stat-body { min-width: 0; }
.stat-val  { font-size: 20px; font-weight: 700; color: #1e293b; line-height: 1.2; }
.stat-lbl  { font-size: 12px; color: #64748b; margin-top: 2px; }
.stat-ok   { color: #16a34a; }
.stat-warn { color: #d97706; }

.toolbar       { display: flex; justify-content: space-between; align-items: center; gap: 8px; margin-bottom: 14px; flex-wrap: wrap; }
.toolbar-left  { display: flex; gap: 8px; align-items: center; flex-wrap: wrap; }
.t-input    { height: 34px; padding: 0 10px; font-size: 13px; border: 1px solid #cbd5e1; border-radius: 5px; width: 200px; }
.t-input-sm { width: 130px; }
.t-select   { height: 34px; padding: 0 8px; font-size: 13px; border: 1px solid #cbd5e1; border-radius: 5px; }
.t-select-grow { flex: 1; min-width: 220px; }

.state-loading { text-align: center; color: #94a3b8; padding: 40px; font-size: 13px; }
.state-error   { display: flex; align-items: center; gap: 10px; background: #fef2f2; border: 1px solid #fca5a5;
                 border-radius: 6px; padding: 10px 14px; font-size: 13px; color: #dc2626; margin-bottom: 12px; }
.state-empty   { text-align: center; padding: 48px 24px; }
.empty-icon    { font-size: 40px; margin-bottom: 12px; }
.empty-msg     { font-size: 13px; color: #64748b; margin-bottom: 16px; max-width: 360px; margin-left: auto; margin-right: auto; }

.data-table { width: 100%; border-collapse: collapse; font-size: 13px; }
.data-table thead tr { background: #f8fafc; }
.data-table th { padding: 9px 12px; text-align: left; font-size: 11px; font-weight: 600;
                 color: #64748b; text-transform: uppercase; letter-spacing: .4px;
                 border-bottom: 1px solid #e2e8f0; white-space: nowrap; }
.data-table td { padding: 10px 12px; border-bottom: 1px solid #f1f5f9; vertical-align: middle; }
.data-table tbody tr:hover { background: #fafafa; }
.data-table tbody tr:last-child td { border-bottom: none; }

.th-right  { text-align: right; }
.th-center { text-align: center; }
.td-right  { text-align: right; font-family: monospace; }
.td-center { text-align: center; }
.td-name   { font-weight: 600; }
.td-muted  { color: #94a3b8; font-size: 12px; }
.td-rate   { color: #6366f1; }
.td-ok     { color: #16a34a; font-weight: 600; }
.td-warn   { color: #d97706; font-weight: 600; }
.td-empty  { text-align: center; color: #94a3b8; padding: 32px; }
.mono-sm   { font-family: monospace; font-size: 12px; color: #374151; }

.badge { display: inline-block; padding: 2px 9px; border-radius: 10px; font-size: 11px; font-weight: 600; }
.badge-green { background: #dcfce7; color: #166534; }
.badge-gray  { background: #f1f5f9; color: #64748b; }
.badge-amber { background: #fef3c7; color: #92400e; }

.action-btns { display: flex; gap: 6px; flex-wrap: wrap; }
.btn-sm { height: 26px; padding: 0 10px; font-size: 12px; border-radius: 4px; border: 1px solid #e2e8f0;
          background: #fff; color: #374151; cursor: pointer; white-space: nowrap; }
.btn-sm:hover      { background: #f1f5f9; }
.btn-sm-teal       { border-color: #99f6e4; color: #0f766e; }
.btn-sm-teal:hover { background: #f0fdfa; }
.btn-sm-blue       { border-color: #93c5fd; color: #2563eb; }
.btn-sm-blue:hover { background: #dbeafe; }
.btn-sm-red        { border-color: #fca5a5; color: #dc2626; }
.btn-sm-red:hover  { background: #fee2e2; }

.add-merchant-bar  { display: flex; gap: 8px; align-items: center; margin-bottom: 14px; flex-wrap: wrap; }
.cost-rate-wrap    { display: flex; align-items: center; gap: 4px; }

.pagination { display: flex; align-items: center; justify-content: center; gap: 10px; margin-top: 14px; font-size: 13px; }
.page-info  { color: #64748b; }

.btn-primary { height: 34px; padding: 0 16px; font-size: 13px; border-radius: 5px; border: none;
               background: #3b82f6; color: #fff; cursor: pointer; white-space: nowrap; }
.btn-primary:hover    { background: #2563eb; }
.btn-primary:disabled { opacity: .5; cursor: not-allowed; }
.btn-default { height: 34px; padding: 0 14px; font-size: 13px; border-radius: 5px;
               border: 1px solid #e2e8f0; background: #fff; color: #374151; cursor: pointer; }
.btn-default:hover { background: #f8fafc; }
.btn-ghost { height: 34px; padding: 0 12px; font-size: 13px; border-radius: 5px;
             border: 1px solid transparent; background: transparent; color: #64748b; cursor: pointer; }
.btn-ghost:hover { background: #f1f5f9; }

.overlay { position: fixed; inset: 0; background: rgba(15,23,42,.45); display: flex; align-items: center; justify-content: center; z-index: 300; padding: 16px; }
.modal   { background: #fff; border-radius: 12px; width: 100%; max-width: 560px; max-height: 90vh;
           display: flex; flex-direction: column; box-shadow: 0 20px 60px rgba(0,0,0,.2); }
.modal-lg { max-width: 820px; }
.modal-header { display: flex; align-items: center; justify-content: space-between; padding: 18px 24px; border-bottom: 1px solid #e2e8f0; }
.modal-header h3 { font-size: 15px; font-weight: 700; margin: 0; }
.modal-close { background: none; border: none; font-size: 16px; color: #94a3b8; cursor: pointer; padding: 0; }
.modal-close:hover { color: #475569; }
.modal-body   { padding: 20px 24px; overflow-y: auto; flex: 1; }
.modal-footer { display: flex; justify-content: flex-end; gap: 8px; padding: 14px 24px; border-top: 1px solid #f1f5f9; }

.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }
.form-field { display: flex; flex-direction: column; gap: 5px; }
.form-field label { font-size: 12px; font-weight: 600; color: #475569; }
.form-field input, .form-field select { height: 36px; padding: 0 10px; font-size: 13px;
  border: 1px solid #cbd5e1; border-radius: 6px; }
.form-field input:focus, .form-field select:focus { outline: none; border-color: #3b82f6; box-shadow: 0 0 0 2px rgba(59,130,246,.15); }
.form-field input.disabled { background: #f8fafc; color: #94a3b8; }
.form-full { grid-column: 1 / -1; }

.settle-party   { font-size: 15px; font-weight: 700; color: #1e293b; margin-bottom: 14px; }
.settle-preview { background: #f8fafc; border-radius: 8px; padding: 14px 16px; display: flex; flex-direction: column; gap: 10px; }
.settle-row     { display: flex; justify-content: space-between; align-items: center; font-size: 13px; }
.settle-total   { padding-top: 10px; border-top: 1px solid #e2e8f0; font-size: 14px; }
</style>
