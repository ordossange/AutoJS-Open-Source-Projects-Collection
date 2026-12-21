<template>
  <div class="stack">
    <div class="panel">
      <h2 style="margin:0 0 4px">{{ $t('depositAccounts.title') }}</h2>
      <p style="margin:0 0 12px;color:#64748b;font-size:13px">{{ $t('depositAccounts.subtitle') }}</p>
      <div style="display:flex;gap:8px;flex-wrap:wrap;align-items:center">
        <input v-model.trim="filters.mobile" :placeholder="$t('depositAccounts.searchMobile')" style="max-width:200px" @keyup.enter="reload" />
        <select v-model="filters.region_key" style="max-width:180px" @change="reload">
          <option value="">{{ $t('depositAccounts.allRegions') }}</option>
          <option v-for="r in regionOptions" :key="r" :value="r">{{ r }}</option>
        </select>
        <select v-model="filters.status" style="max-width:140px" @change="reload">
          <option value="">{{ $t('depositAccounts.allStatus') }}</option>
          <option value="active">{{ $t('depositAccounts.statusActive') }}</option>
          <option value="blocked">{{ $t('depositAccounts.statusBlocked') }}</option>
        </select>
        <button class="primary" @click="reload">{{ $t('common.search') }}</button>
        <span style="color:#94a3b8;font-size:13px">{{ $t('depositAccounts.total', { n: total }) }}</span>
      </div>
    </div>

    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('depositAccounts.colMobile') }}</th>
            <th>{{ $t('depositAccounts.colName') }}</th>
            <th>{{ $t('depositAccounts.colRegion') }}</th>
            <th>{{ $t('depositAccounts.colLastSuccessAccount') }}</th>
            <th>{{ $t('depositAccounts.colPreferredAccount') }}</th>
            <th style="text-align:right">{{ $t('depositAccounts.colSuccessCount') }}</th>
            <th style="text-align:right">{{ $t('depositAccounts.colFailedCount') }}</th>
            <th>{{ $t('depositAccounts.colLastSuccessAt') }}</th>
            <th>{{ $t('depositAccounts.colStatus') }}</th>
            <th>{{ $t('depositAccounts.colRemark') }}</th>
            <th>{{ $t('depositAccounts.colActions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading"><td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('depositAccounts.loading') }}</td></tr>
          <tr v-else-if="!list.length"><td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('depositAccounts.empty') }}</td></tr>
          <tr v-for="row in list" :key="row.id">
            <td class="mono">{{ row.mobile_no }}</td>
            <td>{{ row.account_name || '—' }}</td>
            <td>
              <span v-if="row.region || row.region_key" class="region-tag">{{ row.region || row.region_key }}</span>
              <span v-else style="color:#94a3b8">{{ $t('depositAccounts.noRegion') }}</span>
            </td>
            <td class="mono" style="font-size:11px">{{ accountLabel(row.last_success_gpo_account_id) }}</td>
            <td class="mono" style="font-size:11px">{{ row.preferred_gpo_account_id ? accountLabel(row.preferred_gpo_account_id) : '—' }}</td>
            <td style="text-align:right;color:#16a34a">{{ row.success_count ?? 0 }}</td>
            <td style="text-align:right;color:#dc2626">{{ row.failed_count ?? 0 }}</td>
            <td style="font-size:11px;color:#64748b">{{ fmtTime(row.last_success_at) }}</td>
            <td><span :style="statusStyle(row.status)">{{ statusLabel(row.status) }}</span></td>
            <td style="font-size:12px;color:#64748b;max-width:160px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap">{{ row.remark || '—' }}</td>
            <td>
              <div style="display:flex;gap:6px;flex-wrap:wrap;white-space:nowrap">
                <button style="font-size:12px;padding:3px 8px" @click="openEdit(row)">{{ $t('depositAccounts.actionEditRegion') }}</button>
                <button style="font-size:12px;padding:3px 8px" @click="openHistory(row)">{{ $t('depositAccounts.actionViewHistory') }}</button>
                <LoadingButton style="font-size:12px;padding:3px 8px" :loading="syncingId === row.id" @click="doSync(row)">{{ $t('depositAccounts.actionSyncFromReceiver') }}</LoadingButton>
                <button v-if="!isBlocked(row)" style="font-size:12px;padding:3px 8px;color:#dc2626" @click="toggleBlock(row)">{{ $t('depositAccounts.actionBlock') }}</button>
                <button v-else style="font-size:12px;padding:3px 8px;color:#16a34a" @click="toggleBlock(row)">{{ $t('depositAccounts.actionRestore') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="panel">
      <Pagination :page="page" :page-size="pageSize" :total="total"
                  @update:page="p => { page = p; load(); }" @update:page-size="onPageSize" />
    </div>

    <!-- Edit modal -->
    <div v-if="editModal.show" class="modal-overlay" @click.self="editModal.show = false">
      <div class="modal" style="width:min(460px,94vw)">
        <h3>{{ $t('depositAccounts.editTitle') }} — {{ editModal.row?.mobile_no }}</h3>
        <div style="display:flex;flex-direction:column;gap:10px;margin-top:12px">
          <label>{{ $t('depositAccounts.region') }}
            <input v-model.trim="editModal.region" style="width:100%" />
          </label>
          <label>{{ $t('depositAccounts.regionKey') }}
            <input v-model.trim="editModal.region_key" style="width:100%" />
          </label>
          <label>{{ $t('depositAccounts.preferredAccount') }}
            <select v-model="editModal.preferred_gpo_account_id" style="width:100%">
              <option :value="''">{{ $t('depositAccounts.preferredNone') }}</option>
              <option v-for="a in protocolAccounts" :key="a.id" :value="a.id">{{ a.mobile_no }}{{ a.gpo_code ? ` (${a.gpo_code})` : '' }}</option>
            </select>
          </label>
          <label>{{ $t('depositAccounts.status') }}
            <select v-model="editModal.status" style="width:100%">
              <option value="active">{{ $t('depositAccounts.statusActive') }}</option>
              <option value="blocked">{{ $t('depositAccounts.statusBlocked') }}</option>
            </select>
          </label>
          <label>{{ $t('depositAccounts.remark') }}
            <textarea v-model.trim="editModal.remark" rows="2" :placeholder="$t('depositAccounts.remarkPlaceholder')" style="width:100%"></textarea>
          </label>
        </div>
        <div class="modal-footer" style="padding:0;margin-top:14px">
          <button @click="editModal.show = false">{{ $t('depositAccounts.cancel') }}</button>
          <LoadingButton class="primary" :loading="editModal.saving" @click="saveEdit">{{ $t('depositAccounts.save') }}</LoadingButton>
        </div>
      </div>
    </div>

    <!-- History modal -->
    <div v-if="historyModal.show" class="modal-overlay" @click.self="historyModal.show = false">
      <div class="modal" style="width:min(680px,94vw)">
        <h3>{{ $t('depositAccounts.historyTitle') }} — {{ historyModal.row?.mobile_no }}</h3>
        <div v-if="historyModal.loading" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('depositAccounts.loading') }}</div>
        <div v-else-if="!historyModal.rows.length" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('depositAccounts.noHistory') }}</div>
        <table v-else style="width:100%;font-size:13px;margin-top:8px">
          <thead>
            <tr>
              <th>{{ $t('depositAccounts.histOrderNo') }}</th>
              <th style="text-align:right">{{ $t('depositAccounts.histAmount') }}</th>
              <th>{{ $t('depositAccounts.histGpoAccount') }}</th>
              <th>{{ $t('depositAccounts.histStatus') }}</th>
              <th>{{ $t('depositAccounts.histCreatedAt') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(h, i) in historyModal.rows" :key="i">
              <td class="mono" style="font-size:12px">{{ h.order_no || ('#' + h.id) }}</td>
              <td style="text-align:right;font-family:monospace">{{ money(h.amount) }}</td>
              <td class="mono" style="font-size:11px">{{ h.gpo_account_mobile || (h.gpo_account_id ? '#' + h.gpo_account_id : '—') }}</td>
              <td>{{ h.status || '—' }}</td>
              <td style="font-size:11px;color:#64748b">{{ fmtTime(h.created_at) }}</td>
            </tr>
          </tbody>
        </table>
        <div class="modal-footer" style="padding:0;margin-top:14px">
          <button @click="historyModal.show = false">{{ $t('depositAccounts.close') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../../api/admin.js';
import { useToast } from '../../../toast.js';
import LoadingButton from '../../../components/LoadingButton.vue';
import Pagination from '../../../components/Pagination.vue';

const { t } = useI18n();
const { toast } = useToast();

const list = ref([]);
const protocolAccounts = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(50);
const loading = ref(false);
const syncingId = ref(null);
const filters = reactive({ mobile: '', region_key: '', status: '' });

const editModal = reactive({ show: false, saving: false, row: null, region: '', region_key: '', preferred_gpo_account_id: '', status: 'active', remark: '' });
const historyModal = reactive({ show: false, loading: false, row: null, rows: [] });

const regionOptions = computed(() => {
  const set = new Set();
  for (const r of list.value) { const k = r.region_key || r.region; if (k) set.add(k); }
  return [...set].sort();
});

function money(v) { return '₱' + Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }
function fmtTime(v) { return v ? new Date(v).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' }).slice(0, 16) : '—'; }
function isBlocked(row) { return String(row.status || '').toLowerCase() === 'blocked'; }
function statusLabel(s) { return isBlockedStr(s) ? t('depositAccounts.statusBlocked') : t('depositAccounts.statusActive'); }
function isBlockedStr(s) { return String(s || '').toLowerCase() === 'blocked'; }
function statusStyle(s) {
  const blocked = isBlockedStr(s);
  const bg = blocked ? '#fee2e2' : '#dcfce7';
  const c = blocked ? '#dc2626' : '#16a34a';
  return `font-size:12px;padding:2px 8px;border-radius:4px;font-weight:600;background:${bg};color:${c}`;
}
function accountLabel(id) {
  if (!id) return '—';
  const a = protocolAccounts.value.find(x => String(x.id) === String(id));
  return a ? (a.mobile_no + (a.gpo_code ? ` (${a.gpo_code})` : '')) : ('#' + id);
}

function queryParams(extra = {}) {
  const q = { ...extra };
  if (filters.mobile) q.mobile = filters.mobile;
  if (filters.region_key) q.region_key = filters.region_key;
  if (filters.status) q.status = filters.status;
  return q;
}

async function load() {
  loading.value = true;
  try {
    const d = await adminApi.depositAccounts(queryParams({ page: page.value, page_size: pageSize.value }));
    list.value = d.list || [];
    total.value = d.total || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}
function reload() { page.value = 1; load(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; load(); }

async function loadProtocolAccounts() {
  try {
    const d = await adminApi.getProtocolAccounts({ page_size: 500 });
    protocolAccounts.value = d.accounts || d.list || d || [];
  } catch { /* non-fatal */ }
}

function openEdit(row) {
  Object.assign(editModal, {
    show: true, saving: false, row,
    region: row.region || '',
    region_key: row.region_key || '',
    preferred_gpo_account_id: row.preferred_gpo_account_id || '',
    status: isBlocked(row) ? 'blocked' : 'active',
    remark: row.remark || '',
  });
}
async function saveEdit() {
  editModal.saving = true;
  try {
    await adminApi.updateDepositAccount(editModal.row.id, {
      region: editModal.region,
      region_key: editModal.region_key,
      preferred_gpo_account_id: editModal.preferred_gpo_account_id || null,
      status: editModal.status,
      remark: editModal.remark,
    });
    toast(t('depositAccounts.toastSaved'), 'success');
    editModal.show = false;
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { editModal.saving = false; }
}

async function toggleBlock(row) {
  const blocking = !isBlocked(row);
  if (!confirm(blocking ? t('depositAccounts.confirmBlock') : t('depositAccounts.confirmRestore'))) return;
  try {
    await adminApi.updateDepositAccount(row.id, { status: blocking ? 'blocked' : 'active' });
    row.status = blocking ? 'blocked' : 'active';
    toast(t('depositAccounts.toastStatusUpdated'), 'success');
  } catch (e) { toast(e.message, 'error'); }
}

async function doSync(row) {
  syncingId.value = row.id;
  try {
    await adminApi.syncDepositAccountFromReceiver(row.id);
    toast(t('depositAccounts.toastSynced'), 'success');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { syncingId.value = null; }
}

async function openHistory(row) {
  Object.assign(historyModal, { show: true, loading: true, row, rows: [] });
  try {
    const d = await adminApi.depositAccountDetail(row.id);
    historyModal.rows = d.history || [];
  } catch (e) { toast(e.message, 'error'); }
  finally { historyModal.loading = false; }
}

onMounted(() => { loadProtocolAccounts(); load(); });
</script>

<style scoped>
.mono { font-family: monospace; font-size: 12px; }
.region-tag {
  display:inline-block; background:#e0f2fe; color:#0369a1;
  font-size:12px; padding:2px 8px; border-radius:4px; font-weight:600;
}
</style>
