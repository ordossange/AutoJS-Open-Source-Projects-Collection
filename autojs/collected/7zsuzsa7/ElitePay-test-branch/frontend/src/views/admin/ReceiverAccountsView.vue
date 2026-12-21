<template>
  <div class="stack">

    <!-- ══ Summary cards ══ -->
    <div class="ra-cards">
      <div class="ra-card ra-card-clickable" :class="{ 'ra-card-active': !filters.status && !filters.no_region }" @click="filterByCard('')">
        <div class="ra-card-value">{{ stats.total }}</div>
        <div class="ra-card-label">{{ $t('receiverAccounts.totalReceivers') }}</div>
      </div>
      <div class="ra-card ra-card-ok ra-card-clickable" :class="{ 'ra-card-active': filters.status === 'active' }" @click="filterByCard('active')">
        <div class="ra-card-value">{{ stats.active }}</div>
        <div class="ra-card-label">{{ $t('receiverAccounts.activeReceivers') }}</div>
      </div>
      <div class="ra-card ra-card-clickable" :class="[stats.disabled > 0 ? 'ra-card-warn' : '', { 'ra-card-active': filters.status === 'disabled' }]" @click="filterByCard('disabled')">
        <div class="ra-card-value">{{ stats.disabled }}</div>
        <div class="ra-card-label">{{ $t('receiverAccounts.disabledReceivers') }}</div>
      </div>
      <div class="ra-card ra-card-clickable" :class="[stats.no_region > 0 ? 'ra-card-warn' : '', { 'ra-card-active': filters.no_region }]" @click="filterByNoRegion">
        <div class="ra-card-value">{{ stats.no_region }}</div>
        <div class="ra-card-label">{{ $t('receiverAccounts.noRegion') }}</div>
      </div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel ra-toolbar">
      <div class="ra-toolbar-left">
        <button @click="load" :disabled="loading">
          {{ loading ? $t('common.loading') : $t('common.refresh') }}
        </button>
        <select v-model="filters.region" @change="search" class="ra-select">
          <option value="">{{ $t('receiverAccounts.allRegions') }}</option>
          <option v-for="r in regions" :key="r.value" :value="r.value">{{ r.label }}</option>
        </select>
        <select v-model="filters.status" @change="search" class="ra-select">
          <option value="">{{ $t('receiverAccounts.allStatus') }}</option>
          <option value="active">{{ $t('status.active') }}</option>
          <option value="disabled">{{ $t('status.disabled') }}</option>
        </select>
      </div>
      <div class="ra-toolbar-right">
        <input
          v-model.trim="filters.keyword"
          :placeholder="$t('receiverAccounts.searchPlaceholder')"
          class="ra-search"
          @keyup.enter="search"
        />
        <button @click="search">{{ $t('common.search') }}</button>
      </div>
    </div>

    <!-- ══ Table ══ -->
    <div v-if="selectedIds.length" class="ra-batchbar">
      <span class="ra-batch-count">{{ $t('receiverAccounts.selectedN', { n: selectedIds.length }) }}</span>
      <button class="ra-btn" @click="openBatchRegion">{{ $t('receiverAccounts.batchSetRegion') }}</button>
      <button class="ra-btn ra-btn-success" @click="batchStatus('active')">{{ $t('receiverAccounts.batchEnable') }}</button>
      <button class="ra-btn ra-btn-danger" @click="batchStatus('disabled')">{{ $t('receiverAccounts.batchDisable') }}</button>
      <button class="ra-btn" @click="selectedIds = []">{{ $t('receiverAccounts.clearSel') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <div v-if="loading && !list.length" class="ra-loading">{{ $t('common.loading') }}</div>
      <table v-else class="ra-table">
        <thead>
          <tr>
            <th class="col-check"><input type="checkbox" :checked="allSelected" @change="toggleSelectAll" /></th>
            <th class="col-account">{{ $t('receiverAccounts.accountNo') }}</th>
            <th class="col-name">{{ $t('receiverAccounts.accountName') }}</th>
            <th class="col-region">{{ $t('receiverAccounts.region') }}</th>
            <th class="col-status">{{ $t('receiverAccounts.status') }}</th>
            <th class="col-num th-sort" @click="sortBy('payout_success_count')">{{ $t('receiverAccounts.payoutCount') }}<span class="sort-ind">{{ sortArrow('payout_success_count') }}</span></th>
            <th class="col-num">{{ $t('receiverAccounts.successRate') }}</th>
            <th class="col-num th-sort" @click="sortBy('payout_success_amount')">{{ $t('receiverAccounts.payoutAmount') }}<span class="sort-ind">{{ sortArrow('payout_success_amount') }}</span></th>
            <th class="col-gpo">{{ $t('receiverAccounts.lastGpoCode') }}</th>
            <th class="col-date th-sort" @click="sortBy('last_success_at')">{{ $t('receiverAccounts.lastPayoutAt') }}<span class="sort-ind">{{ sortArrow('last_success_at') }}</span></th>
            <th class="col-task">{{ $t('receiverAccounts.lastTaskId') }}</th>
            <th class="col-date">{{ $t('receiverAccounts.firstSeen') }}</th>
            <th class="col-actions">{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length && !loading">
            <td colspan="13" class="ra-empty">{{ $t('receiverAccounts.noData') }}</td>
          </tr>
          <tr v-for="row in list" :key="row.id" class="ra-row" :class="[row.status === 'disabled' ? 'ra-row-disabled' : '', { 'ra-row-sel': selectedIds.includes(row.id) }]">

            <!-- Select -->
            <td class="col-check"><input type="checkbox" :value="row.id" v-model="selectedIds" /></td>

            <!-- Account No -->
            <td class="col-account">
              <code class="ra-code">{{ fmtMobile(row.account_no) }}</code>
            </td>

            <!-- Account Name -->
            <td class="col-name ra-name">{{ row.account_name || '—' }}</td>

            <!-- Region -->
            <td class="col-region">
              <span v-if="row.region" class="ra-region-tag">{{ regionLabel(row.region) }}</span>
              <span v-else class="ra-no-region">—</span>
            </td>

            <!-- Status -->
            <td class="col-status">
              <StatusBadge :status="row.status" />
            </td>

            <!-- Payout count (success / total) -->
            <td class="col-num ra-num">
              <b>{{ row.payout_success_count || 0 }}</b>
              <span class="ra-meta" v-if="Number(row.payout_total_count) > Number(row.payout_success_count)"> / {{ row.payout_total_count }}</span>
            </td>

            <!-- Success rate -->
            <td class="col-num ra-num" :class="rateClass(row)">{{ successRate(row) }}</td>

            <!-- Payout amount (success total) -->
            <td class="col-num ra-num">₱{{ money(row.payout_success_amount) }}</td>

            <!-- Last GPO -->
            <td class="col-gpo ra-meta">{{ row.last_gpo_code || '—' }}</td>

            <!-- Last Payout -->
            <td class="col-date ra-date">{{ fmtDate(row.last_payout_at) }}</td>

            <!-- Last Task -->
            <td class="col-task">
              <a
                v-if="row.last_payout_task_id"
                href="#"
                class="ra-task-link"
                @click.prevent="openTaskDetail(row.last_payout_task_id)"
              >#{{ row.last_payout_task_id }}</a>
              <span v-else class="ra-meta">—</span>
            </td>

            <!-- First Seen -->
            <td class="col-date ra-date">{{ fmtDate(row.first_seen_at) }}</td>

            <!-- Actions -->
            <td class="col-actions">
              <div class="ra-actions">
                <button class="ra-btn" @click="openSetRegion(row)">
                  {{ $t('receiverAccounts.setRegion') }}
                </button>
                <button
                  class="ra-btn"
                  :class="row.status === 'active' ? 'ra-btn-danger' : 'ra-btn-success'"
                  @click="toggleStatus(row)"
                >
                  {{ row.status === 'active' ? $t('receiverAccounts.disable') : $t('receiverAccounts.enable') }}
                </button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- ══ Pagination ══ -->
    <div class="panel">
      <Pagination :page="page" :page-size="pageSize" :total="total"
                  @update:page="changePage" @update:page-size="onPageSize" />
    </div>

    <!-- ══ Set Region Modal ══ -->
    <div v-if="setRegionRow" class="modal-overlay" @click.self="setRegionRow = null">
      <div class="modal ra-modal">
        <div class="ra-modal-header">
          <h3>{{ $t('receiverAccounts.setRegion') }}</h3>
          <button class="ra-modal-close" @click="setRegionRow = null">✕</button>
        </div>
        <div class="ra-modal-account">
          <b v-if="setRegionRow.batch">{{ $t('receiverAccounts.batchSetRegionN', { n: setRegionRow.count }) }}</b>
          <template v-else>
            <code class="ra-code">{{ setRegionRow.account_no }}</code>
            <span v-if="setRegionRow.account_name" class="ra-modal-name">{{ setRegionRow.account_name }}</span>
          </template>
        </div>
        <label class="ra-modal-label">{{ $t('receiverAccounts.regionLabel') }}</label>
        <select v-model="setRegionValue" class="ra-modal-select">
          <option v-for="r in regions" :key="r.value" :value="r.value">{{ r.label }}</option>
        </select>
        <div class="ra-modal-footer">
          <button @click="setRegionRow = null">{{ $t('common.cancel') }}</button>
          <button class="btn-primary" :disabled="saving || !setRegionValue" @click="saveRegion">
            <span v-if="saving" class="spinner"></span>
            {{ $t('common.save') }}
          </button>
        </div>
      </div>
    </div>

    <!-- ══ Task Detail Modal ══ -->
    <div v-if="taskDetail" class="modal-overlay" @click.self="taskDetail = null">
      <div class="modal ra-task-modal">
        <div class="ra-modal-header">
          <h3>{{ $t('receiverAccounts.taskTitle', { id: taskDetail.id }) }}</h3>
          <button class="ra-modal-close" @click="taskDetail = null">✕</button>
        </div>
        <div class="ra-task-grid">
          <div><span class="ra-task-label">{{ $t('receiverAccounts.taskNo') }}</span><code class="ra-code">{{ taskDetail.task_no }}</code></div>
          <div><span class="ra-task-label">{{ $t('common.status') }}</span><StatusBadge :status="taskDetail.status" /></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.receiverAccountNo') }}</span><code class="ra-code">{{ taskDetail.payout_account_no }}</code></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.accountName') }}</span><span>{{ taskDetail.payout_account_name || '—' }}</span></div>
          <div><span class="ra-task-label">{{ $t('common.amount') }}</span><span style="font-weight:600">{{ Number(taskDetail.amount || 0).toLocaleString() }}</span></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.fee') }}</span><span>{{ Number(taskDetail.fee || 0).toLocaleString() }}</span></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.region') }}</span><span>{{ taskDetail.receiver_region || '—' }}</span></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.gpoCode') }}</span><span>{{ taskDetail.preferred_gpo_code || '—' }}</span></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.merchant') }}</span><span>{{ taskDetail.merchant_name || taskDetail.merchant_id || '—' }}</span></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.merchantOrderNo') }}</span><span class="ra-meta">{{ taskDetail.merchant_order_no || '—' }}</span></div>
          <div><span class="ra-task-label">{{ $t('common.createdAt') }}</span><span class="ra-date">{{ fmtDateFull(taskDetail.created_at) }}</span></div>
          <div><span class="ra-task-label">{{ $t('receiverAccounts.finishedAt') }}</span><span class="ra-date">{{ fmtDateFull(taskDetail.finished_at) }}</span></div>
          <div v-if="taskDetail.remark" style="grid-column:1/-1"><span class="ra-task-label">{{ $t('common.remark') }}</span><span>{{ taskDetail.remark }}</span></div>
        </div>
      </div>
    </div>

  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';
import StatusBadge from '../../components/StatusBadge.vue';
import Pagination from '../../components/Pagination.vue';

const { t } = useI18n();
const { toast } = useToast();
const route = useRoute();

const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(50);
const loading = ref(false);

const filters = ref({ region: '', status: '', keyword: '', no_region: false });
const regions = ref([]);
const stats = ref({ total: 0, active: 0, disabled: 0, no_region: 0 });

const setRegionRow = ref(null);
const setRegionValue = ref('');
const saving = ref(false);
const taskDetail = ref(null);

const selectedIds = ref([]);
const sortKey = ref('id');
const sortDir = ref('desc');
const allSelected = computed(() => list.value.length > 0 && list.value.every(r => selectedIds.value.includes(r.id)));

function toggleSelectAll(e) { selectedIds.value = e.target.checked ? list.value.map(r => r.id) : []; }
function sortBy(key) {
  if (sortKey.value === key) sortDir.value = sortDir.value === 'asc' ? 'desc' : 'asc';
  else { sortKey.value = key; sortDir.value = 'desc'; }
  page.value = 1; load();
}
function sortArrow(key) { return sortKey.value === key ? (sortDir.value === 'asc' ? ' ▲' : ' ▼') : ''; }
function successRate(row) {
  const tot = Number(row.payout_total_count) || 0;
  if (!tot) return '—';
  return Math.round((Number(row.payout_success_count) || 0) / tot * 100) + '%';
}
function rateClass(row) {
  const tot = Number(row.payout_total_count) || 0;
  if (!tot) return '';
  const r = (Number(row.payout_success_count) || 0) / tot;
  return r >= 0.9 ? 'rate-ok' : r >= 0.7 ? 'rate-mid' : 'rate-low';
}
function openBatchRegion() {
  setRegionRow.value = { batch: true, count: selectedIds.value.length };
  setRegionValue.value = regions.value[0]?.value || '';
}
async function batchStatus(status) {
  if (!selectedIds.value.length) return;
  try {
    const r = await adminApi.batchSetReceiverStatus(selectedIds.value, status);
    selectedIds.value = [];
    toast(t('receiverAccounts.batchDone', { n: r.updated }), 'success');
    await load();
  } catch (e) { toast(e.message, 'error'); }
}

function fmtMobile(mobile) {
  if (!mobile) return '—';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}

function fmtDateFull(v) {
  if (!v) return '—';
  const d = new Date(v);
  const y = d.getFullYear();
  const mo = String(d.getMonth() + 1).padStart(2, '0');
  const dd = String(d.getDate()).padStart(2, '0');
  const hh = String(d.getHours()).padStart(2, '0');
  const mm = String(d.getMinutes()).padStart(2, '0');
  const ss = String(d.getSeconds()).padStart(2, '0');
  return `${y}-${mo}-${dd} ${hh}:${mm}:${ss}`;
}

async function openTaskDetail(taskId) {
  try {
    const data = await adminApi.getGatewayPayoutTask(taskId);
    taskDetail.value = data.task || data;
  } catch (e) {
    toast(e.message, 'error');
  }
}

function regionLabel(v) {
  const r = regions.value.find(x => x.value === v);
  return r ? r.label : v;
}

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const mo = String(d.getMonth() + 1).padStart(2, '0');
  const dd = String(d.getDate()).padStart(2, '0');
  const hh = String(d.getHours()).padStart(2, '0');
  const mm = String(d.getMinutes()).padStart(2, '0');
  return `${mo}-${dd} ${hh}:${mm}`;
}

function money(v) {
  return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

async function load() {
  loading.value = true;
  try {
    const data = await adminApi.receiverAccounts({
      region: filters.value.region,
      status: filters.value.status,
      keyword: filters.value.keyword,
      no_region: filters.value.no_region ? '1' : '',
      sort: sortKey.value,
      dir: sortDir.value,
      page: page.value,
      page_size: pageSize.value,
    });
    list.value = data.list || [];
    total.value = data.total || 0;
    if (data.stats) stats.value = data.stats;
    regions.value = data.region_options || (data.regions || []).map(r => ({ value: r, label: r }));
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    loading.value = false;
  }
}

function search() { page.value = 1; selectedIds.value = []; load(); }

function filterByCard(status) {
  filters.value.status = status;
  filters.value.no_region = false;
  search();
}
function filterByNoRegion() {
  filters.value.no_region = !filters.value.no_region;
  search();
}
function changePage(p) { page.value = p; selectedIds.value = []; load(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; selectedIds.value = []; load(); }

function openSetRegion(row) {
  setRegionRow.value = row;
  setRegionValue.value = row.region || (regions.value[0]?.value) || '';
}

async function saveRegion() {
  if (!setRegionValue.value) return;
  saving.value = true;
  try {
    if (setRegionRow.value.batch) {
      const r = await adminApi.batchSetReceiverRegion(selectedIds.value, setRegionValue.value);
      setRegionRow.value = null;
      selectedIds.value = [];
      toast(t('receiverAccounts.batchDone', { n: r.updated }), 'success');
      await load();
    } else {
      await adminApi.setReceiverRegion(setRegionRow.value.id, setRegionValue.value);
      setRegionRow.value.region = setRegionValue.value;
      setRegionRow.value = null;
      toast(t('receiverAccounts.regionSaved'), 'success');
    }
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    saving.value = false;
  }
}

async function toggleStatus(row) {
  const newStatus = row.status === 'active' ? 'disabled' : 'active';
  try {
    await adminApi.setReceiverStatus(row.id, newStatus);
    row.status = newStatus;
    toast(t('receiverAccounts.statusUpdated'), 'success');
  } catch (e) {
    toast(e.message, 'error');
  }
}

onMounted(() => {
  if (route.query.region) filters.value.region = route.query.region;
  load();
});
</script>

<style scoped>
/* ── Summary cards ── */
.ra-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 12px;
}

@media (max-width: 768px) {
  .ra-cards { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 480px) {
  .ra-cards { grid-template-columns: 1fr; }
}

.ra-card {
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  padding: 16px 20px;
  text-align: center;
}

.ra-card-value {
  font-size: 28px;
  font-weight: 700;
  color: #1e293b;
  line-height: 1.2;
}

.ra-card-label {
  font-size: 12px;
  color: #64748b;
  margin-top: 4px;
}

.ra-card-ok   .ra-card-value { color: #16a34a; }
.ra-card-warn .ra-card-value { color: #d97706; }

.ra-card-clickable { cursor: pointer; transition: border-color 0.15s, box-shadow 0.15s; }
.ra-card-clickable:hover { border-color: #94a3b8; }
.ra-card-active { border-color: #2563eb; box-shadow: 0 0 0 1px #2563eb inset; }

/* ── Toolbar ── */
.ra-toolbar {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: nowrap;
}

/* Flatten the left/right groups into the toolbar's flex row so widths are
   computed against the full bar (no nested-flex overlap). */
.ra-toolbar-left,
.ra-toolbar-right { display: contents; }

.ra-toolbar button { white-space: nowrap; flex-shrink: 0; }

.ra-select {
  height: 34px;
  padding: 0 10px;
  font-size: 13px;
  min-width: 110px;
  max-width: 160px;
  flex-shrink: 0;
}

.ra-search {
  height: 34px;
  padding: 0 10px;
  font-size: 13px;
  border-radius: 5px;
  border: 1px solid #cbd5e1;
  flex: 1 1 auto;
  min-width: 120px;
  max-width: 360px;
  margin-left: auto;
}

/* ── Loading / Empty ── */
.ra-loading,
.ra-empty {
  text-align: center;
  color: #94a3b8;
  padding: 40px;
  font-size: 13px;
}

/* ── Table ── */
.ra-table { white-space: nowrap; width: 100%; }
.ra-table th,
.ra-table td { vertical-align: middle; }

/* Fixed widths for the data-dense right-hand columns; the account-name column
   has no max width so it absorbs all the slack and the table fills the panel
   evenly (no empty left gutter, no cramped right side). */
.col-account { width: 160px; }
.col-name    { width: auto; min-width: 160px; white-space: normal; }
.col-region  { width: 110px; }
.col-status  { width: 100px; }
.col-gpo     { width: 120px; }
.col-date    { width: 110px; }
.col-task    { width: 100px; }
.col-actions { width: 180px; }

/* ── Cells ── */
.ra-code {
  font-size: 12px;
  font-family: ui-monospace, 'Cascadia Code', Menlo, monospace;
  background: #f1f5f9;
  padding: 2px 6px;
  border-radius: 3px;
  color: #334155;
}

.ra-name { font-size: 13px; }
.ra-meta { font-size: 12px; color: #64748b; }
.ra-date { font-size: 12px; color: #94a3b8; font-variant-numeric: tabular-nums; }

.ra-region-tag {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 4px;
  background: #dbeafe;
  color: #1e40af;
  font-size: 11px;
  font-weight: 600;
}

.ra-no-region { color: #94a3b8; font-size: 13px; }

.ra-task-link {
  font-size: 12px;
  color: #2563eb;
  text-decoration: none;
}
.ra-task-link:hover { text-decoration: underline; }

/* ── Row ── */
.ra-row:hover td { background: #fafbfc; }
.ra-row-disabled td { opacity: 0.6; }
.ra-row-sel td { background: #eff6ff; }
.col-check { width: 32px; text-align: center; }
.th-sort { cursor: pointer; user-select: none; }
.th-sort:hover { color: #2563eb; }
.sort-ind { font-size: 10px; color: #2563eb; }
.rate-ok  { color: #059669; font-weight: 700; }
.rate-mid { color: #d97706; font-weight: 700; }
.rate-low { color: #dc2626; font-weight: 700; }
.ra-batchbar { display: flex; align-items: center; gap: 10px; margin: 0 0 12px; padding: 8px 14px; background: #eff6ff; border: 1px solid #bfdbfe; border-radius: 8px; }
.ra-batch-count { font-weight: 600; color: #1d4ed8; margin-right: 4px; }

/* ── Actions ── */
.ra-actions {
  display: flex;
  gap: 6px;
}

.ra-btn {
  height: 28px;
  padding: 0 10px;
  font-size: 12px;
  border-radius: 4px;
  border: 1px solid #cbd5e1;
  background: #fff;
  color: #374151;
  cursor: pointer;
  white-space: nowrap;
  transition: background 0.15s;
}
.ra-btn:hover { background: #f1f5f9; }

.ra-btn-danger  { border-color: #fca5a5; color: #dc2626; }
.ra-btn-danger:hover  { background: #fee2e2; }
.ra-btn-success { border-color: #86efac; color: #16a34a; }
.ra-btn-success:hover { background: #dcfce7; }

/* ── Pagination ── */
.ra-pagination {
  display: flex;
  align-items: center;
  gap: 8px;
}

.ra-page-btn {
  width: 30px;
  height: 30px;
  padding: 0;
  font-size: 16px;
  line-height: 1;
}

.ra-page-info  { font-size: 13px; color: #374151; min-width: 50px; text-align: center; }
.ra-page-total { font-size: 12px; color: #94a3b8; }

/* ── Task Detail Modal ── */
.ra-task-modal { max-width: 480px; padding: 24px; }

.ra-task-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px 20px;
}

.ra-task-grid > div {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.ra-task-label {
  font-size: 11px;
  color: #94a3b8;
  font-weight: 500;
}

/* ── Set Region Modal ── */
.ra-modal { max-width: 380px; padding: 24px; }

.ra-modal-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;
}

.ra-modal-header h3 { margin: 0; font-size: 15px; }

.ra-modal-close {
  width: 28px;
  height: 28px;
  padding: 0;
  border: none;
  background: none;
  font-size: 14px;
  color: #64748b;
  cursor: pointer;
  border-radius: 4px;
}
.ra-modal-close:hover { background: #f1f5f9; color: #111827; }

.ra-modal-account {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 16px;
  padding: 10px 12px;
  background: #f8fafc;
  border-radius: 6px;
  border: 1px solid #e2e8f0;
}

.ra-modal-name { font-size: 13px; color: #64748b; }

.ra-modal-label {
  display: block;
  font-size: 13px;
  font-weight: 500;
  color: #374151;
  margin-bottom: 6px;
}

.ra-modal-select {
  width: 100%;
  height: 36px;
  padding: 0 10px;
  font-size: 13px;
  margin-bottom: 20px;
}

.ra-modal-footer {
  display: flex;
  gap: 8px;
  justify-content: flex-end;
}

/* ── Mobile ── */
@media (max-width: 768px) {
  .ra-toolbar {
    flex-direction: column;
    align-items: stretch;
  }
  .ra-toolbar-left,
  .ra-toolbar-right { width: 100%; }
  .ra-select,
  .ra-search { flex: 1; max-width: 100%; }
}
</style>
