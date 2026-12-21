<template>
  <div class="stack">

    <!-- ══ Page header ══ -->
    <div class="pg-header">
      <div>
        <h2 class="pg-title">{{ $t('settlements.title') }}</h2>
        <p class="pg-desc">{{ $t('settlements.desc') }}</p>
      </div>
    </div>

    <!-- ══ Stats cards ══ -->
    <div class="stat-row">
      <div class="stat-card">
        <div class="stat-icon stat-icon-blue">📋</div>
        <div class="stat-body">
          <div class="stat-val">{{ total }}</div>
          <div class="stat-lbl">{{ $t('settlements.title') }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon stat-icon-amber">⏳</div>
        <div class="stat-body">
          <div class="stat-val stat-warn">{{ fmtMoney(pendingAmt) }}</div>
          <div class="stat-lbl">{{ $t('settlements.pending') }}</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon stat-icon-green">✅</div>
        <div class="stat-body">
          <div class="stat-val stat-ok">{{ fmtMoney(paidAmt) }}</div>
          <div class="stat-lbl">{{ $t('settlements.paid') }}</div>
        </div>
      </div>
    </div>

    <!-- ══ Toolbar + Table ══ -->
    <div class="panel">
      <div class="toolbar">
        <div class="toolbar-left">
          <select v-model="filterType" class="t-select" @change="doSearch">
            <option value="">{{ $t('settlements.allTypes') }}</option>
            <option value="account_provider">{{ $t('settlements.accountProvider') }}</option>
            <option value="agent">{{ $t('settlements.agent') }}</option>
          </select>
          <select v-model="filterStatus" class="t-select" @change="doSearch">
            <option value="">{{ $t('settlements.allStatuses') }}</option>
            <option value="pending">{{ $t('settlements.pending') }}</option>
            <option value="paid">{{ $t('settlements.paid') }}</option>
          </select>
          <button class="btn-ghost" @click="doReset">{{ $t('common.reset') }}</button>
        </div>
        <button class="btn-default" @click="load">{{ $t('common.refresh') }}</button>
      </div>

      <!-- Error state -->
      <div v-if="loadError" class="state-error">
        <span>{{ loadError }}</span>
        <button class="btn-ghost" @click="load">{{ $t('common.retry') }}</button>
      </div>

      <!-- Loading -->
      <div v-else-if="loading" class="state-loading">{{ $t('common.loading') }}</div>

      <!-- Empty state -->
      <div v-else-if="!settlements.length" class="state-empty">
        <div class="empty-icon">📋</div>
        <div class="empty-msg">{{ $t('settlements.noData') }}</div>
      </div>

      <!-- Table -->
      <template v-else>
        <table class="data-table">
          <thead>
            <tr>
              <th>{{ $t('settlements.settlementNo') }}</th>
              <th>{{ $t('settlements.type') }}</th>
              <th>{{ $t('settlements.partyName') }}</th>
              <th class="th-center">{{ $t('settlements.commissionCount') }}</th>
              <th class="th-right">{{ $t('settlements.totalCommission') }}</th>
              <th>{{ $t('settlements.settleMethod') }}</th>
              <th>{{ $t('settlements.settleAccountNo') }}</th>
              <th class="th-center">{{ $t('settlements.status') }}</th>
              <th>{{ $t('settlements.paidAt') }}</th>
              <th>{{ $t('settlements.gpoExpenseId') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="s in settlements" :key="s.id" :class="s.status === 'paid' ? 'row-paid' : ''">
              <td><code class="mono-sm">#{{ s.id }}</code></td>
              <td>
                <span :class="['badge', s.party_type === 'account_provider' ? 'badge-blue' : 'badge-purple']">
                  {{ s.party_type === 'account_provider' ? $t('settlements.accountProvider') : $t('settlements.agent') }}
                </span>
              </td>
              <td class="td-name">{{ s.party_name }}</td>
              <td class="td-center">{{ s.commission_count }}</td>
              <td class="td-right td-ok">{{ fmtMoney(s.total_commission) }}</td>
              <td class="td-muted">{{ s.settle_method || '—' }}</td>
              <td>
                <code v-if="s.settle_account_no" class="mono-sm">{{ s.settle_account_no }}</code>
                <span v-if="s.settle_account_name" class="td-acctname"><br />{{ s.settle_account_name }}</span>
                <span v-if="!s.settle_account_no" class="td-muted">—</span>
              </td>
              <td class="td-center">
                <span :class="['badge', s.status === 'paid' ? 'badge-green' : 'badge-amber']">
                  {{ s.status === 'paid' ? $t('settlements.paid') : $t('settlements.pending') }}
                </span>
              </td>
              <td class="td-muted">{{ fmtDate(s.paid_at) }}</td>
              <td>
                <code v-if="s.gpo_expense_id" class="mono-sm gpo-id">#{{ s.gpo_expense_id }}</code>
                <span v-else class="td-muted">—</span>
              </td>
              <td>
                <div class="action-btns">
                  <button v-if="s.status === 'pending'" class="btn-sm btn-sm-green" @click="openPay(s)">
                    {{ $t('settlements.markPaid') }}
                  </button>
                  <button v-if="s.status === 'paid' && !s.gpo_expense_id" class="btn-sm btn-sm-blue" @click="doPushGpo(s)">
                    {{ $t('settlements.pushToGpo') }}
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

    <!-- ══ Mark Paid modal ══ -->
    <Teleport to="body">
      <div v-if="showPay" class="overlay" @click.self="showPay = false">
        <div class="modal">
          <div class="modal-header">
            <h3>{{ $t('settlements.markPaid') }}</h3>
            <button class="modal-close" @click="showPay = false">✕</button>
          </div>
          <div class="modal-body">
            <div class="pay-info">
              <div class="pay-row">
                <span>{{ $t('settlements.partyName') }}</span>
                <strong>{{ payTarget?.party_name }}</strong>
              </div>
              <div class="pay-row">
                <span>{{ $t('settlements.totalCommission') }}</span>
                <strong class="td-ok">{{ fmtMoney(payTarget?.total_commission) }} PHP</strong>
              </div>
              <div class="pay-row">
                <span>{{ $t('settlements.settleAccountNo') }}</span>
                <code class="mono-sm">{{ payTarget?.settle_account_no || '—' }}</code>
              </div>
              <div class="pay-row">
                <span>{{ $t('settlements.settleAccountName') }}</span>
                <span>{{ payTarget?.settle_account_name || '—' }}</span>
              </div>
            </div>
            <label class="push-label">
              <input type="checkbox" v-model="pushToGpo" />
              {{ $t('settlements.pushToGpo') }}
              <small class="push-hint">({{ $t('settlements.pushToGpoConfirm') }})</small>
            </label>
          </div>
          <div class="modal-footer">
            <button class="btn-default" @click="showPay = false">{{ $t('common.cancel') }}</button>
            <button class="btn-primary" :disabled="paying" @click="doMarkPaid">
              {{ paying ? $t('common.saving') : $t('common.confirm') }}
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

const settlements  = ref([]);
const total        = ref(0);
const page         = ref(1);
const pageSize     = ref(50);
const filterType   = ref('');
const filterStatus = ref('');
const loading      = ref(false);
const loadError    = ref('');
const pendingAmt   = ref(0);
const paidAmt      = ref(0);

const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

const showPay   = ref(false);
const payTarget = ref(null);
const pushToGpo = ref(true);
const paying    = ref(false);

function fmtMoney(v) { return Number(v || 0).toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }
function fmtDate(v)  { if (!v) return '—'; return String(v).slice(0, 16).replace('T', ' '); }

async function load() {
  loading.value  = true;
  loadError.value = '';
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (filterType.value)   q.party_type = filterType.value;
    if (filterStatus.value) q.status     = filterStatus.value;
    const data = await adminApi.getSettlements(q);
    settlements.value = data.list || [];
    total.value = data.total || 0;
    pendingAmt.value = data.total_pending_amount || 0;
    paidAmt.value    = data.total_paid_amount    || 0;
  } catch (e) {
    loadError.value = e.message;
  } finally {
    loading.value = false;
  }
}

function doSearch() { page.value = 1; load(); }
function doReset()  { filterType.value = ''; filterStatus.value = ''; page.value = 1; load(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; load(); }

function openPay(s) {
  payTarget.value = s;
  pushToGpo.value = true;
  showPay.value   = true;
}

async function doMarkPaid() {
  paying.value = true;
  try {
    const result = await adminApi.paySettlement(payTarget.value.id, { push_to_gpo: pushToGpo.value });
    if (result.gpo_push && result.gpo_expense_id) {
      toast(t('settlements.pushSuccess', { id: result.gpo_expense_id }), 'success');
    } else if (pushToGpo.value && result.gpo_error) {
      toast(t('settlements.pushFailed', { error: result.gpo_error }), 'warning');
    } else {
      toast(t('settlements.paid_done'), 'success');
    }
    showPay.value = false;
    load();
  } catch (e) { toast(e.message, 'error'); }
  paying.value = false;
}

async function doPushGpo(s) {
  if (!confirm(t('settlements.pushToGpoConfirm'))) return;
  try {
    const result = await adminApi.pushSettlementToGpo(s.id);
    toast(t('settlements.pushSuccess', { id: result.gpo_expense_id }), 'success');
    load();
  } catch (e) { toast(t('settlements.pushFailed', { error: e.message }), 'error'); }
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
.toolbar      { display: flex; justify-content: space-between; align-items: center; gap: 8px;
                margin-bottom: 14px; flex-wrap: wrap; }
.toolbar-left { display: flex; gap: 8px; align-items: center; flex-wrap: wrap; }
.t-select { height: 34px; padding: 0 8px; font-size: 13px; border: 1px solid #cbd5e1; border-radius: 5px; }

/* ── States ── */
.state-loading { text-align: center; color: #94a3b8; padding: 40px; font-size: 13px; }
.state-error   { display: flex; align-items: center; gap: 10px; background: #fef2f2;
                 border: 1px solid #fca5a5; border-radius: 6px; padding: 10px 14px;
                 font-size: 13px; color: #dc2626; margin-bottom: 12px; }
.state-empty   { text-align: center; padding: 48px 24px; }
.empty-icon    { font-size: 40px; margin-bottom: 12px; }
.empty-msg     { font-size: 13px; color: #64748b; max-width: 400px; margin: 0 auto; }

/* ── Table ── */
.data-table { width: 100%; border-collapse: collapse; font-size: 13px; }
.data-table thead tr { background: #f8fafc; }
.data-table th { padding: 9px 12px; text-align: left; font-size: 11px; font-weight: 600;
                 color: #64748b; text-transform: uppercase; letter-spacing: .4px;
                 border-bottom: 1px solid #e2e8f0; white-space: nowrap; }
.data-table td { padding: 10px 12px; border-bottom: 1px solid #f1f5f9; vertical-align: middle; }
.data-table tbody tr:hover { background: #fafafa; }
.data-table tbody tr:last-child td { border-bottom: none; }
.row-paid { background: #f0fdf4; }

.th-right  { text-align: right; }
.th-center { text-align: center; }
.td-right  { text-align: right; font-family: monospace; }
.td-center { text-align: center; }
.td-name     { font-weight: 600; }
.td-muted    { color: #94a3b8; font-size: 12px; }
.td-ok       { color: #16a34a; font-weight: 600; }
.td-acctname { color: #94a3b8; font-size: 11px; }
.mono-sm  { font-family: monospace; font-size: 12px; color: #374151; }
.gpo-id   { color: #2563eb; }

/* ── Badges ── */
.badge { display: inline-block; padding: 2px 9px; border-radius: 10px; font-size: 11px; font-weight: 600; }
.badge-green  { background: #dcfce7; color: #166534; }
.badge-amber  { background: #fef3c7; color: #92400e; }
.badge-blue   { background: #dbeafe; color: #1d4ed8; }
.badge-purple { background: #ede9fe; color: #6d28d9; }

/* ── Action buttons ── */
.action-btns { display: flex; gap: 6px; flex-wrap: wrap; }
.btn-sm { height: 26px; padding: 0 10px; font-size: 12px; border-radius: 4px; border: 1px solid #e2e8f0;
          background: #fff; color: #374151; cursor: pointer; white-space: nowrap; }
.btn-sm:hover { background: #f1f5f9; }
.btn-sm-green { border-color: #86efac; color: #16a34a; }
.btn-sm-green:hover { background: #f0fdf4; }
.btn-sm-blue { border-color: #93c5fd; color: #2563eb; }
.btn-sm-blue:hover { background: #dbeafe; }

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
.modal { background: #fff; border-radius: 12px; width: 100%; max-width: 500px;
         max-height: 90vh; display: flex; flex-direction: column; box-shadow: 0 20px 60px rgba(0,0,0,.2); }
.modal-header { display: flex; align-items: center; justify-content: space-between;
                padding: 18px 24px; border-bottom: 1px solid #e2e8f0; }
.modal-header h3 { font-size: 15px; font-weight: 700; margin: 0; }
.modal-close { background: none; border: none; font-size: 16px; color: #94a3b8; cursor: pointer;
               padding: 0; line-height: 1; }
.modal-close:hover { color: #475569; }
.modal-body { padding: 20px 24px; overflow-y: auto; flex: 1; }
.modal-footer { display: flex; justify-content: flex-end; gap: 8px;
                padding: 14px 24px; border-top: 1px solid #f1f5f9; }

/* ── Pay info ── */
.pay-info { background: #f8fafc; border-radius: 8px; padding: 14px 16px; display: flex;
            flex-direction: column; gap: 10px; margin-bottom: 16px; }
.pay-row { display: flex; justify-content: space-between; align-items: center; font-size: 13px; }

/* ── Push GPO ── */
.push-label { display: flex; align-items: flex-start; gap: 8px; font-size: 13px; cursor: pointer; }
.push-label input { margin-top: 2px; }
.push-hint { color: #94a3b8; font-size: 11px; display: block; margin-top: 2px; }
</style>
