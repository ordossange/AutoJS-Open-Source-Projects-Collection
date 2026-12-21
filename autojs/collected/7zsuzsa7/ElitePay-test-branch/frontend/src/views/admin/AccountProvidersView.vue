<template>
  <div class="stack">

    <!-- ══ Page header ══ -->
    <div class="pg-header">
      <div>
        <h2 class="pg-title">{{ $t('accountProviders.title') }}</h2>
        <p class="pg-desc">{{ $t('accountProviders.desc') }}</p>
      </div>
    </div>

    <!-- ══ Stats cards ══ -->
    <div class="stat-row">
      <div class="stat-card">
        <div class="stat-icon stat-icon-blue">🏦</div>
        <div class="stat-body">
          <div class="stat-val">{{ total }}</div>
          <div class="stat-lbl">{{ $t('accountProviders.title') }}</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon stat-icon-amber">💰</div>
        <div class="stat-body">
          <div class="stat-val stat-warn">{{ fmtMoney(totalUnsettled) }}</div>
          <div class="stat-lbl">{{ $t('accountProviders.unsettledCommission') }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon stat-icon-green">✅</div>
        <div class="stat-body">
          <div class="stat-val stat-ok">{{ fmtMoney(totalSettledAll) }}</div>
          <div class="stat-lbl">{{ $t('accountProviders.totalSettled') }}</div>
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
        <button class="btn-primary" @click="openCreate">{{ $t('accountProviders.add') }}</button>
      </div>

      <!-- Error state -->
      <div v-if="loadError" class="state-error">
        <span>{{ loadError }}</span>
        <button class="btn-ghost" @click="load">{{ $t('common.retry') }}</button>
      </div>

      <!-- Loading -->
      <div v-else-if="loading" class="state-loading">{{ $t('common.loading') }}</div>

      <!-- Empty state -->
      <div v-else-if="!providers.length" class="state-empty">
        <div class="empty-icon">🏦</div>
        <div class="empty-msg">{{ $t('accountProviders.noData') }}</div>
        <button class="btn-primary" @click="openCreate">{{ $t('accountProviders.noDataCta') }}</button>
      </div>

      <!-- Table -->
      <template v-else>
        <table class="data-table">
          <thead>
            <tr>
              <th>{{ $t('accountProviders.providerCode') }}</th>
              <th>{{ $t('accountProviders.providerName') }}</th>
              <th>{{ $t('accountProviders.contactPhone') }}</th>
              <th class="th-right">{{ $t('accountProviders.commissionRate') }}</th>
              <th class="th-center">{{ $t('accountProviders.deviceCount') }}</th>
              <th class="th-right">{{ $t('accountProviders.unsettledCommission') }}</th>
              <th class="th-center">{{ $t('accountProviders.pendingCount') }}</th>
              <th class="th-center">{{ $t('common.status') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="p in providers" :key="p.id">
              <td><code class="mono-sm">{{ p.provider_code }}</code></td>
              <td class="td-name">{{ p.provider_name }}</td>
              <td class="td-muted">{{ p.contact_phone || '—' }}</td>
              <td class="td-right td-rate">{{ fmtRate(p.commission_rate) }}</td>
              <td class="td-center">{{ p.device_count ?? 0 }}</td>
              <td class="td-right" :class="Number(p.unsettled_commission) > 0 ? 'td-warn' : 'td-muted'">
                {{ fmtMoney(p.unsettled_commission) }}
              </td>
              <td class="td-center">
                <span v-if="Number(p.pending_count) > 0" class="badge badge-amber">{{ p.pending_count }}</span>
                <span v-else class="td-muted">0</span>
              </td>
              <td class="td-center">
                <span :class="['badge', p.status === 'active' ? 'badge-green' : 'badge-gray']">
                  {{ p.status === 'active' ? $t('status.active') : $t('status.disabled') }}
                </span>
              </td>
              <td>
                <div class="action-btns">
                  <button class="btn-sm" @click="openEdit(p)">{{ $t('common.edit') }}</button>
                  <button class="btn-sm btn-sm-blue" @click="openDevices(p)">{{ $t('accountProviders.viewDevices') }}</button>
                  <button class="btn-sm" @click="openCommissions(p)">{{ $t('accountProviders.commissions') }}</button>
                  <button v-if="Number(p.pending_count) > 0" class="btn-sm btn-sm-teal" @click="openSettle(p)">
                    {{ $t('accountProviders.createSettlement') }}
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

    <!-- ══ Create / Edit modal ══ -->
    <Teleport to="body">
      <div v-if="showModal" class="overlay" @click.self="showModal = false">
        <div class="modal">
          <div class="modal-header">
            <h3>{{ editing ? $t('accountProviders.edit') : $t('accountProviders.add') }}</h3>
            <button class="modal-close" @click="showModal = false">✕</button>
          </div>
          <div class="modal-body">
            <div class="form-grid">
              <div class="form-field">
                <label>{{ $t('accountProviders.providerCode') }}</label>
                <input v-model="form.provider_code" :disabled="!!editing" :class="{ disabled: !!editing }" />
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.providerName') }}</label>
                <input v-model="form.provider_name" />
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.contactName') }}</label>
                <input v-model="form.contact_name" />
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.contactPhone') }}</label>
                <input v-model="form.contact_phone" />
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.commissionRate') }} (%)</label>
                <input v-model="form.commission_rate" type="number" step="0.0001" min="0" max="100" />
              </div>
              <div class="form-field">
                <label>{{ $t('common.status') }}</label>
                <select v-model="form.status">
                  <option value="active">{{ $t('status.active') }}</option>
                  <option value="inactive">{{ $t('status.disabled') }}</option>
                </select>
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.settleMethod') }}</label>
                <select v-model="form.settle_method">
                  <option value="gcash">GCash</option>
                  <option value="bank">Bank Transfer</option>
                  <option value="usdt">USDT</option>
                </select>
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.settleAccountNo') }}</label>
                <input v-model="form.settle_account_no" />
              </div>
              <div class="form-field">
                <label>{{ $t('accountProviders.settleAccountName') }}</label>
                <input v-model="form.settle_account_name" />
              </div>
              <div v-if="form.settle_method === 'bank'" class="form-field">
                <label>{{ $t('accountProviders.settleBankName') }}</label>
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

    <!-- ══ Commissions modal ══ -->
    <Teleport to="body">
      <div v-if="showCommissions" class="overlay" @click.self="showCommissions = false">
        <div class="modal modal-lg">
          <div class="modal-header">
            <h3>{{ selectedProvider?.provider_name }} — {{ $t('accountProviders.commissions') }}</h3>
            <button class="modal-close" @click="showCommissions = false">✕</button>
          </div>
          <div class="modal-body">
            <table class="data-table">
              <thead>
                <tr>
                  <th>{{ $t('accountProviders.taskNo') }}</th>
                  <th>{{ $t('accountProviders.deviceCode') }}</th>
                  <th class="th-right">{{ $t('accountProviders.payoutAmount') }}</th>
                  <th class="th-right">{{ $t('accountProviders.commissionRate') }}</th>
                  <th class="th-right">{{ $t('accountProviders.commissionAmount') }}</th>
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
                  <td class="td-muted">{{ c.device_code || c.device_name || '—' }}</td>
                  <td class="td-right">{{ fmtMoney(c.payout_amount) }}</td>
                  <td class="td-right td-rate">{{ fmtRate(c.commission_rate) }}</td>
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

    <!-- ══ GPO Devices modal ══ -->
    <Teleport to="body">
      <div v-if="showDevices" class="overlay" @click.self="showDevices = false">
        <div class="modal modal-lg">
          <div class="modal-header">
            <h3>{{ selectedProvider?.provider_name }} — {{ $t('accountProviders.devicesTitle') }}</h3>
            <button class="modal-close" @click="showDevices = false">✕</button>
          </div>
          <div class="modal-body">
            <!-- Add device bar -->
            <div class="add-device-bar">
              <input v-model="newDeviceCode" class="t-input" :placeholder="$t('accountProviders.deviceCode')"
                     @keyup.enter="doAddDevice" />
              <button class="btn-primary" :disabled="addingDevice || !newDeviceCode.trim()" @click="doAddDevice">
                {{ addingDevice ? $t('common.saving') : $t('accountProviders.addDevice') }}
              </button>
            </div>

            <div v-if="devicesLoading" class="state-loading">{{ $t('common.loading') }}</div>
            <template v-else>
              <div v-if="!providerDevices.length" style="text-align:center;color:#94a3b8;padding:32px;font-size:13px">
                {{ $t('accountProviders.noDevices') }}
              </div>
              <table v-else class="data-table">
                <thead>
                  <tr>
                    <th>{{ $t('accountProviders.deviceCode') }}</th>
                    <th>{{ $t('accountProviders.deviceName') }}</th>
                    <th>{{ $t('accountProviders.gcashAccount') }}</th>
                    <th class="th-center">{{ $t('common.status') }}</th>
                    <th>{{ $t('common.actions') }}</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="d in providerDevices" :key="d.id">
                    <td><code class="mono-sm">{{ d.device_code }}</code></td>
                    <td>{{ d.device_name || '—' }}</td>
                    <td><code v-if="d.gpo_login_mobile" class="mono-sm">{{ d.gpo_login_mobile }}</code><span v-else class="td-muted">—</span></td>
                    <td class="td-center">
                      <span :class="['badge', d.status === 'idle' || d.status === 'running' ? 'badge-green' : 'badge-gray']">
                        {{ d.status || '—' }}
                      </span>
                    </td>
                    <td>
                      <button class="btn-sm btn-sm-red" @click="doRemoveDevice(d)">
                        {{ $t('accountProviders.removeDevice') }}
                      </button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </template>
          </div>
          <div class="modal-footer">
            <button class="btn-default" @click="showDevices = false">{{ $t('common.close') }}</button>
          </div>
        </div>
      </div>
    </Teleport>

    <!-- ══ Settlement preview modal ══ -->
    <Teleport to="body">
      <div v-if="showSettle" class="overlay" @click.self="showSettle = false">
        <div class="modal">
          <div class="modal-header">
            <h3>{{ $t('accountProviders.createSettlement') }}</h3>
            <button class="modal-close" @click="showSettle = false">✕</button>
          </div>
          <div class="modal-body">
            <div class="settle-party">{{ settleTarget?.provider_name }}</div>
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
                <span>{{ $t('accountProviders.settleMethod') }}</span>
                <span>{{ settlePreview.settle_method || '—' }}</span>
              </div>
              <div class="settle-row">
                <span>{{ $t('accountProviders.settleAccountNo') }}</span>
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
import { useToast } from '../../toast.js';
import Pagination from '../../components/Pagination.vue';

const { t } = useI18n();
const { toast } = useToast();

const providers  = ref([]);
const total      = ref(0);
const page       = ref(1);
const pageSize   = ref(50);
const keyword    = ref('');
const filterStatus = ref('');
const loading    = ref(false);
const loadError  = ref('');

const totalUnsettled = computed(() => providers.value.reduce((s, p) => s + Number(p.unsettled_commission || 0), 0));
const totalSettledAll = computed(() => providers.value.reduce((s, p) => s + Number(p.total_settled || 0), 0));
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

const showModal  = ref(false);
const editing    = ref(null);
const saving     = ref(false);
const form       = ref({});

const showCommissions  = ref(false);
const selectedProvider = ref(null);
const commissions      = ref([]);

const showDevices    = ref(false);
const providerDevices = ref([]);
const devicesLoading = ref(false);
const newDeviceCode  = ref('');
const addingDevice   = ref(false);

const showSettle  = ref(false);
const settleTarget = ref(null);
const settlePreview = ref(null);
const settling    = ref(false);

function emptyForm() {
  return { provider_code: '', provider_name: '', contact_name: '', contact_phone: '',
           status: 'active', commission_rate: 0, settle_method: 'gcash',
           settle_account_no: '', settle_account_name: '', settle_bank_name: '', remark: '' };
}

function fmtMoney(v) {
  return Number(v || 0).toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}
function fmtRate(v) { return (Number(v || 0) * 100).toFixed(4) + '%'; }
function fmtDate(v) { if (!v) return '—'; return String(v).slice(0, 16).replace('T', ' '); }

async function load() {
  loading.value = true;
  loadError.value = '';
  try {
    const data = await adminApi.getProviders({ keyword: keyword.value, status: filterStatus.value, page: page.value, page_size: pageSize.value });
    providers.value = data.list || [];
    total.value = data.total || 0;
  } catch (e) {
    loadError.value = e.message;
  } finally {
    loading.value = false;
  }
}

function doSearch() { page.value = 1; load(); }
function doReset()  { keyword.value = ''; filterStatus.value = ''; page.value = 1; load(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; load(); }

function openCreate() { editing.value = null; form.value = emptyForm(); showModal.value = true; }
function openEdit(p)  { editing.value = p; form.value = { ...p, commission_rate: Number(p.commission_rate || 0) * 100 }; showModal.value = true; }

async function save() {
  saving.value = true;
  try {
    const body = { ...form.value, commission_rate: Number(form.value.commission_rate || 0) / 100 };
    if (editing.value) {
      await adminApi.updateProvider(editing.value.id, body);
      toast(t('accountProviders.updated'), 'success');
    } else {
      await adminApi.createProvider(body);
      toast(t('accountProviders.created'), 'success');
    }
    showModal.value = false;
    load();
  } catch (e) { toast(e.message, 'error'); }
  saving.value = false;
}

async function openDevices(p) {
  selectedProvider.value = p;
  providerDevices.value  = [];
  newDeviceCode.value    = '';
  devicesLoading.value   = true;
  showDevices.value      = true;
  try {
    const data = await adminApi.getProviderDevices(p.id);
    providerDevices.value = data.list || [];
  } catch (e) { toast(e.message, 'error'); }
  devicesLoading.value = false;
}

async function doAddDevice() {
  const code = newDeviceCode.value.trim();
  if (!code) return;
  addingDevice.value = true;
  try {
    await adminApi.addProviderDevice(selectedProvider.value.id, { device_code: code });
    newDeviceCode.value = '';
    const data = await adminApi.getProviderDevices(selectedProvider.value.id);
    providerDevices.value = data.list || [];
    load();
  } catch (e) { toast(e.message, 'error'); }
  addingDevice.value = false;
}

async function doRemoveDevice(d) {
  if (!confirm(t('accountProviders.removeDeviceConfirm'))) return;
  try {
    await adminApi.removeProviderDevice(selectedProvider.value.id, d.id);
    providerDevices.value = providerDevices.value.filter(x => x.id !== d.id);
    load();
  } catch (e) { toast(e.message, 'error'); }
}

async function openCommissions(p) {
  selectedProvider.value = p;
  commissions.value = [];
  showCommissions.value = true;
  try {
    const data = await adminApi.getProviderCommissions(p.id, { page_size: 100 });
    commissions.value = data.list || [];
  } catch (e) { toast(e.message, 'error'); }
}

async function openSettle(p) {
  settleTarget.value = p;
  settlePreview.value = null;
  showSettle.value = true;
  try {
    settlePreview.value = await adminApi.previewSettlement({ party_type: 'account_provider', party_id: p.id });
  } catch (e) { toast(e.message, 'error'); }
}

async function doSettle() {
  settling.value = true;
  try {
    await adminApi.createSettlement({ party_type: 'account_provider', party_id: settleTarget.value.id });
    toast(t('settlements.created'), 'success');
    showSettle.value = false;
    load();
  } catch (e) { toast(e.message, 'error'); }
  settling.value = false;
}

onMounted(load);
</script>

<style scoped>
/* ── Page header ── */
.pg-header { margin-bottom: 4px; }
.pg-title  { font-size: 18px; font-weight: 700; color: #1e293b; margin: 0 0 4px; }
.pg-desc   { font-size: 13px; color: #64748b; margin: 0; }

/* ── Stat cards ── */
.stat-row  { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; }
.stat-card { background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; padding: 16px 18px;
             display: flex; align-items: center; gap: 14px; }
.stat-icon { width: 42px; height: 42px; border-radius: 10px; display: flex; align-items: center;
             justify-content: center; font-size: 20px; flex-shrink: 0; }
.stat-icon-blue  { background: #dbeafe; }
.stat-icon-amber { background: #fef3c7; }
.stat-icon-green { background: #dcfce7; }
.stat-body { min-width: 0; }
.stat-val  { font-size: 20px; font-weight: 700; color: #1e293b; line-height: 1.2; }
.stat-lbl  { font-size: 12px; color: #64748b; margin-top: 2px; }
.stat-ok   { color: #16a34a; }
.stat-warn { color: #d97706; }

/* ── Toolbar ── */
.toolbar       { display: flex; justify-content: space-between; align-items: center; gap: 8px;
                 margin-bottom: 14px; flex-wrap: wrap; }
.toolbar-left  { display: flex; gap: 8px; align-items: center; flex-wrap: wrap; }
.t-input  { height: 34px; padding: 0 10px; font-size: 13px; border: 1px solid #cbd5e1;
            border-radius: 5px; width: 200px; }
.t-select { height: 34px; padding: 0 8px; font-size: 13px; border: 1px solid #cbd5e1; border-radius: 5px; }

/* ── States ── */
.state-loading { text-align: center; color: #94a3b8; padding: 40px; font-size: 13px; }
.state-error   { display: flex; align-items: center; gap: 10px; background: #fef2f2;
                 border: 1px solid #fca5a5; border-radius: 6px; padding: 10px 14px;
                 font-size: 13px; color: #dc2626; margin-bottom: 12px; }
.state-empty   { text-align: center; padding: 48px 24px; }
.empty-icon    { font-size: 40px; margin-bottom: 12px; }
.empty-msg     { font-size: 13px; color: #64748b; margin-bottom: 16px; max-width: 360px; margin-left: auto; margin-right: auto; }

/* ── Table ── */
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

/* ── Badges ── */
.badge { display: inline-block; padding: 2px 9px; border-radius: 10px; font-size: 11px; font-weight: 600; }
.badge-green { background: #dcfce7; color: #166534; }
.badge-gray  { background: #f1f5f9; color: #64748b; }
.badge-amber { background: #fef3c7; color: #92400e; }
.badge-red   { background: #fee2e2; color: #991b1b; }

/* ── Action buttons ── */
.action-btns { display: flex; gap: 6px; flex-wrap: wrap; }
.btn-sm { height: 26px; padding: 0 10px; font-size: 12px; border-radius: 4px; border: 1px solid #e2e8f0;
          background: #fff; color: #374151; cursor: pointer; white-space: nowrap; }
.btn-sm:hover { background: #f1f5f9; }
.btn-sm-teal { border-color: #99f6e4; color: #0f766e; }
.btn-sm-teal:hover { background: #f0fdfa; }
.btn-sm-blue { border-color: #93c5fd; color: #2563eb; }
.btn-sm-blue:hover { background: #dbeafe; }
.btn-sm-red { border-color: #fca5a5; color: #dc2626; }
.btn-sm-red:hover { background: #fef2f2; }

/* ── Add device bar ── */
.add-device-bar { display: flex; gap: 8px; margin-bottom: 16px; }
.add-device-bar .t-input { flex: 1; }

/* ── Pagination ── */
.pagination { display: flex; align-items: center; justify-content: center; gap: 10px;
              margin-top: 14px; font-size: 13px; }
.page-info  { color: #64748b; }

/* ── Buttons ── */
.btn-primary { height: 34px; padding: 0 16px; font-size: 13px; border-radius: 5px; border: none;
               background: #3b82f6; color: #fff; cursor: pointer; white-space: nowrap; }
.btn-primary:hover { background: #2563eb; }
.btn-primary:disabled { opacity: .5; cursor: not-allowed; }
.btn-default { height: 34px; padding: 0 14px; font-size: 13px; border-radius: 5px;
               border: 1px solid #e2e8f0; background: #fff; color: #374151; cursor: pointer; }
.btn-default:hover { background: #f8fafc; }
.btn-ghost { height: 34px; padding: 0 12px; font-size: 13px; border-radius: 5px;
             border: 1px solid transparent; background: transparent; color: #64748b; cursor: pointer; }
.btn-ghost:hover { background: #f1f5f9; }

/* ── Modal ── */
.overlay { position: fixed; inset: 0; background: rgba(15,23,42,.45); display: flex;
           align-items: center; justify-content: center; z-index: 300; padding: 16px; }
.modal { background: #fff; border-radius: 12px; width: 100%; max-width: 560px;
         max-height: 90vh; display: flex; flex-direction: column; box-shadow: 0 20px 60px rgba(0,0,0,.2); }
.modal-lg { max-width: 780px; }
.modal-header { display: flex; align-items: center; justify-content: space-between;
                padding: 18px 24px; border-bottom: 1px solid #e2e8f0; }
.modal-header h3 { font-size: 15px; font-weight: 700; margin: 0; }
.modal-close { background: none; border: none; font-size: 16px; color: #94a3b8; cursor: pointer;
               padding: 0; line-height: 1; }
.modal-close:hover { color: #475569; }
.modal-body { padding: 20px 24px; overflow-y: auto; flex: 1; }
.modal-footer { display: flex; justify-content: flex-end; gap: 8px;
                padding: 14px 24px; border-top: 1px solid #f1f5f9; }

/* ── Form grid ── */
.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 14px; }
.form-field { display: flex; flex-direction: column; gap: 5px; }
.form-field label { font-size: 12px; font-weight: 600; color: #475569; }
.form-field input, .form-field select { height: 36px; padding: 0 10px; font-size: 13px;
  border: 1px solid #cbd5e1; border-radius: 6px; background: #fff; }
.form-field input:focus, .form-field select:focus { outline: none; border-color: #3b82f6;
  box-shadow: 0 0 0 2px rgba(59,130,246,.15); }
.form-field input.disabled { background: #f8fafc; color: #94a3b8; }
.form-full { grid-column: 1 / -1; }

/* ── Settlement preview ── */
.settle-party   { font-size: 15px; font-weight: 700; color: #1e293b; margin-bottom: 14px; }
.settle-preview { background: #f8fafc; border-radius: 8px; padding: 14px 16px; display: flex;
                  flex-direction: column; gap: 10px; }
.settle-row { display: flex; justify-content: space-between; align-items: center; font-size: 13px; }
.settle-total { padding-top: 10px; border-top: 1px solid #e2e8f0; font-size: 14px; }
</style>
