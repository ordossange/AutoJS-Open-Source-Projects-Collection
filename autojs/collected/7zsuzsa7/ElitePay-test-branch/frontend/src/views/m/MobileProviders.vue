<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mProviders.back') }}</button>
      <span class="m-top__title">{{ $t('mProviders.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Filters -->
      <div class="card">
        <div class="filters">
          <input
            class="inp"
            v-model="keyword"
            :placeholder="$t('mProviders.searchPlaceholder')"
            @keyup.enter="reload"
          />
          <select class="inp" v-model="statusFilter" @change="reload">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option value="active">{{ $t('mProviders.statusActive') }}</option>
            <option value="inactive">{{ $t('mProviders.statusInactive') }}</option>
          </select>
        </div>
        <button class="btn btn--primary btn--block" @click="openCreate">{{ $t('mProviders.createProviderBtn') }}</button>
      </div>

      <!-- Create / Edit form -->
      <div class="card" v-if="formOpen">
        <div class="form-title">{{ editingId ? $t('mProviders.editProvider') : $t('mProviders.newProvider') }}</div>

        <label class="lab">{{ $t('mProviders.codeLabel') }}</label>
        <input class="inp" v-model="form.provider_code" :placeholder="$t('mProviders.codePlaceholder')" />

        <label class="lab">{{ $t('mProviders.nameLabel') }}</label>
        <input class="inp" v-model="form.provider_name" :placeholder="$t('mProviders.namePlaceholder')" />

        <label class="lab">{{ $t('mProviders.contactNameLabel') }}</label>
        <input class="inp" v-model="form.contact_name" :placeholder="$t('mProviders.contactNamePlaceholder')" />

        <label class="lab">{{ $t('mProviders.contactPhoneLabel') }}</label>
        <input class="inp" v-model="form.contact_phone" :placeholder="$t('mProviders.contactPhonePlaceholder')" />

        <label class="lab">{{ $t('mProviders.commissionRateLabel') }}</label>
        <input class="inp" v-model="form.commission_rate_pct" type="number" step="0.0001" :placeholder="$t('mProviders.commissionRatePlaceholder')" />

        <label class="lab">{{ $t('common.status') }}</label>
        <select class="inp" v-model="form.status">
          <option value="active">{{ $t('mProviders.statusActiveOption') }}</option>
          <option value="inactive">{{ $t('mProviders.statusInactiveOption') }}</option>
        </select>

        <label class="lab">{{ $t('mProviders.settleMethodLabel') }}</label>
        <select class="inp" v-model="form.settle_method">
          <option value="gcash">GCash</option>
          <option value="bank">{{ $t('mProviders.settleMethodBank') }}</option>
          <option value="usdt">USDT</option>
        </select>

        <label class="lab">{{ $t('mProviders.settleAccountNoLabel') }}</label>
        <input class="inp" v-model="form.settle_account_no" :placeholder="$t('mProviders.settleAccountNoPlaceholder')" />

        <label class="lab">{{ $t('mProviders.settleAccountNameLabel') }}</label>
        <input class="inp" v-model="form.settle_account_name" :placeholder="$t('mProviders.settleAccountNamePlaceholder')" />

        <label class="lab">{{ $t('mProviders.settleBankLabel') }}</label>
        <input class="inp" v-model="form.settle_bank_name" :placeholder="$t('mProviders.settleBankPlaceholder')" />

        <label class="lab">{{ $t('mProviders.remarkLabel') }}</label>
        <textarea class="inp inp--area" v-model="form.remark" rows="3" :placeholder="$t('mProviders.remarkPlaceholder')"></textarea>

        <div v-if="formError" class="err">{{ formError }}</div>

        <div class="form-actions">
          <button class="btn btn--ghost" @click="closeForm" :disabled="saving">{{ $t('common.cancel') }}</button>
          <button class="btn btn--primary" @click="save" :disabled="saving">
            {{ saving ? $t('common.saving') : $t('common.save') }}
          </button>
        </div>
      </div>

      <!-- States -->
      <div v-if="loading" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err">{{ error }}</div>
      <div v-else-if="!list.length" class="muted center">{{ $t('common.noData') }}</div>

      <!-- List -->
      <div v-else>
        <div class="card item" v-for="p in list" :key="p.id">
          <div class="item__head">
            <div>
              <div class="item__name">{{ p.provider_name }}</div>
              <div class="item__code">{{ p.provider_code }}</div>
            </div>
            <span class="chip" :class="statusClass(p.status)">{{ statusLabel(p.status) }}</span>
          </div>

          <div class="item__meta">
            <span>{{ $t('mProviders.phoneLabel') }}{{ p.contact_phone || '-' }}</span>
            <span>{{ $t('mProviders.rateLabel') }}{{ ratePct(p.commission_rate) }}%</span>
          </div>
          <div class="item__meta">
            <span>{{ $t('mProviders.deviceCountLabel') }}{{ p.device_count ?? 0 }}</span>
            <span>{{ $t('mProviders.pendingLabel') }}{{ p.pending_count ?? 0 }}</span>
          </div>
          <div class="item__meta">
            <span>{{ $t('mProviders.unsettledLabel') }}₱{{ money(p.unsettled_commission) }}</span>
            <span>{{ $t('mProviders.settledLabel') }}₱{{ money(p.total_settled) }}</span>
          </div>

          <div class="item__actions">
            <button class="btn btn--ghost btn--sm" @click="openEdit(p)">{{ $t('common.edit') }}</button>
            <button class="btn btn--ghost btn--sm" @click="openDetail(p)">
              {{ detailId === p.id ? $t('mProviders.collapse') : $t('common.detail') }}
            </button>
            <button class="btn btn--primary btn--sm" @click="doSettle(p)">{{ $t('mProviders.settle') }}</button>
          </div>

          <!-- Detail panel -->
          <div class="detail" v-if="detailId === p.id">
            <div v-if="detailLoading" class="muted center">{{ $t('common.loading') }}</div>
            <div v-else-if="detailError" class="err">{{ detailError }}</div>
            <template v-else>
              <!-- Devices -->
              <div class="sect-title">{{ $t('mProviders.devicesSection', { n: devices.length }) }}</div>
              <div class="add-device">
                <input class="inp" v-model="newDeviceCode" :placeholder="$t('mProviders.addDevicePlaceholder')" />
                <button class="btn btn--primary btn--sm" @click="addDevice(p)" :disabled="deviceBusy">{{ $t('mProviders.addBtn') }}</button>
              </div>
              <div v-if="deviceError" class="err">{{ deviceError }}</div>
              <div v-if="!devices.length" class="muted">{{ $t('mProviders.noDevices') }}</div>
              <div class="sub" v-for="d in devices" :key="d.id">
                <div>
                  <div class="sub__name">{{ d.device_name || d.device_code }}</div>
                  <div class="sub__sub">{{ d.device_code }} · {{ d.gpo_login_mobile || '-' }}</div>
                </div>
                <div class="sub__right">
                  <span class="chip" :class="devClass(d.status)">{{ devLabel(d.status) }}</span>
                  <button class="btn btn--danger btn--sm" @click="removeDevice(p, d)" :disabled="deviceBusy">{{ $t('mProviders.removeBtn') }}</button>
                </div>
              </div>

              <!-- Commissions -->
              <div class="sect-title">{{ $t('mProviders.commissionsSection', { n: commissions.length }) }}</div>
              <div v-if="!commissions.length" class="muted">{{ $t('mProviders.noCommissions') }}</div>
              <div class="sub" v-for="c in commissions" :key="c.id">
                <div>
                  <div class="sub__name">{{ c.task_no }}</div>
                  <div class="sub__sub">{{ c.device_name || c.device_code }} · {{ c.created_at }}</div>
                  <div class="sub__sub">{{ $t('mProviders.commissionLine', { payout: money(c.payout_amount), rate: ratePct(c.commission_rate), amount: money(c.commission_amount) }) }}</div>
                </div>
                <span class="chip" :class="commClass(c.status)">{{ commLabel(c.status) }}</span>
              </div>
            </template>
          </div>
        </div>

        <button v-if="hasMore" class="btn btn--ghost btn--block" @click="loadMore" :disabled="loadingMore">
          {{ loadingMore ? $t('common.loading') : $t('mProviders.loadMore') }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const PAGE_SIZE = 50;

const loading = ref(false);
const loadingMore = ref(false);
const error = ref('');
const list = ref([]);
const page = ref(1);
const total = ref(0);

const keyword = ref('');
const statusFilter = ref('');

const formOpen = ref(false);
const editingId = ref(null);
const saving = ref(false);
const formError = ref('');
const blankForm = () => ({
  provider_code: '',
  provider_name: '',
  contact_name: '',
  contact_phone: '',
  commission_rate_pct: '',
  status: 'active',
  settle_method: 'gcash',
  settle_account_no: '',
  settle_account_name: '',
  settle_bank_name: '',
  remark: '',
});
const form = ref(blankForm());

// detail state
const detailId = ref(null);
const detailLoading = ref(false);
const detailError = ref('');
const devices = ref([]);
const commissions = ref([]);
const newDeviceCode = ref('');
const deviceBusy = ref(false);
const deviceError = ref('');

function money(x) {
  return Number(x || 0).toLocaleString(undefined, { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}
function ratePct(r) {
  return (Number(r || 0) * 100).toFixed(4).replace(/\.?0+$/, '');
}
function statusLabel(s) {
  return { active: t('mProviders.statusActive'), inactive: t('mProviders.statusInactive') }[s] || s || '-';
}
function statusClass(s) {
  if (s === 'active') return 'chip--ok';
  if (s === 'inactive') return 'chip--danger';
  return '';
}
function devLabel(s) {
  return { idle: t('mProviders.devIdle'), running: t('mProviders.devRunning') }[s] || s || '-';
}
function devClass(s) {
  if (s === 'running') return 'chip--ok';
  if (s === 'idle') return 'chip--warn';
  return '';
}
function commLabel(s) {
  return { settled: t('mProviders.commSettled'), unsettled: t('mProviders.commUnsettled') }[s] || s || '-';
}
function commClass(s) {
  if (s === 'settled') return 'chip--ok';
  if (s === 'unsettled') return 'chip--warn';
  return '';
}

const hasMore = () => list.value.length < total.value;

async function fetchPage(p) {
  const data = await adminApi.getProviders({
    keyword: keyword.value.trim() || undefined,
    status: statusFilter.value || undefined,
    page: p,
    page_size: PAGE_SIZE,
  });
  return {
    items: Array.isArray(data?.list) ? data.list : [],
    total: Number(data?.total || 0),
  };
}

async function reload() {
  loading.value = true;
  error.value = '';
  detailId.value = null;
  page.value = 1;
  try {
    const res = await fetchPage(1);
    list.value = res.items;
    total.value = res.total;
  } catch (e) {
    error.value = e?.message || t('mProviders.loadFailed');
  } finally {
    loading.value = false;
  }
}

async function loadMore() {
  if (loadingMore.value) return;
  loadingMore.value = true;
  try {
    const next = page.value + 1;
    const res = await fetchPage(next);
    list.value = list.value.concat(res.items);
    total.value = res.total;
    page.value = next;
  } catch (e) {
    error.value = e?.message || t('mProviders.loadFailed');
  } finally {
    loadingMore.value = false;
  }
}

function openCreate() {
  editingId.value = null;
  form.value = blankForm();
  formError.value = '';
  formOpen.value = true;
}

function openEdit(p) {
  editingId.value = p.id;
  form.value = {
    provider_code: p.provider_code || '',
    provider_name: p.provider_name || '',
    contact_name: p.contact_name || '',
    contact_phone: p.contact_phone || '',
    commission_rate_pct: p.commission_rate != null ? String(Number(p.commission_rate) * 100) : '',
    status: p.status || 'active',
    settle_method: p.settle_method || 'gcash',
    settle_account_no: p.settle_account_no || '',
    settle_account_name: p.settle_account_name || '',
    settle_bank_name: p.settle_bank_name || '',
    remark: p.remark || '',
  };
  formError.value = '';
  formOpen.value = true;
}

function closeForm() {
  formOpen.value = false;
  formError.value = '';
}

async function save() {
  formError.value = '';
  if (!form.value.provider_code.trim()) {
    formError.value = t('mProviders.errCode');
    return;
  }
  if (!form.value.provider_name.trim()) {
    formError.value = t('mProviders.errName');
    return;
  }
  const rate = Number(form.value.commission_rate_pct);
  if (form.value.commission_rate_pct !== '' && (isNaN(rate) || rate < 0)) {
    formError.value = t('mProviders.errRate');
    return;
  }

  const body = {
    provider_code: form.value.provider_code.trim(),
    provider_name: form.value.provider_name.trim(),
    contact_name: form.value.contact_name.trim(),
    contact_phone: form.value.contact_phone.trim(),
    commission_rate: form.value.commission_rate_pct === '' ? 0 : rate / 100,
    status: form.value.status,
    settle_method: form.value.settle_method,
    settle_account_no: form.value.settle_account_no.trim(),
    settle_account_name: form.value.settle_account_name.trim(),
    settle_bank_name: form.value.settle_bank_name.trim(),
    remark: form.value.remark.trim(),
  };

  saving.value = true;
  try {
    if (editingId.value) {
      await adminApi.updateProvider(editingId.value, body);
    } else {
      await adminApi.createProvider(body);
    }
    closeForm();
    await reload();
  } catch (e) {
    formError.value = e?.message || t('mProviders.saveFailed');
  } finally {
    saving.value = false;
  }
}

async function openDetail(p) {
  if (detailId.value === p.id) {
    detailId.value = null;
    return;
  }
  detailId.value = p.id;
  newDeviceCode.value = '';
  deviceError.value = '';
  await loadDetail(p.id);
}

async function loadDetail(providerId) {
  detailLoading.value = true;
  detailError.value = '';
  devices.value = [];
  commissions.value = [];
  try {
    const [dev, comm] = await Promise.all([
      adminApi.getProviderDevices(providerId),
      adminApi.getProviderCommissions(providerId, { page_size: PAGE_SIZE }),
    ]);
    devices.value = Array.isArray(dev?.list) ? dev.list : [];
    commissions.value = Array.isArray(comm?.list) ? comm.list : [];
  } catch (e) {
    detailError.value = e?.message || t('mProviders.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}

async function addDevice(p) {
  deviceError.value = '';
  const code = newDeviceCode.value.trim();
  if (!code) {
    deviceError.value = t('mProviders.errDeviceCode');
    return;
  }
  deviceBusy.value = true;
  try {
    await adminApi.addProviderDevice(p.id, { device_code: code });
    newDeviceCode.value = '';
    await loadDetail(p.id);
    await reload();
    detailId.value = p.id;
    await loadDetail(p.id);
  } catch (e) {
    deviceError.value = e?.message || t('mProviders.addFailed');
  } finally {
    deviceBusy.value = false;
  }
}

async function removeDevice(p, d) {
  if (!window.confirm(t('mProviders.confirmRemoveDevice', { code: d.device_code }))) return;
  deviceError.value = '';
  deviceBusy.value = true;
  try {
    await adminApi.removeProviderDevice(p.id, d.id);
    await loadDetail(p.id);
  } catch (e) {
    deviceError.value = e?.message || t('mProviders.removeFailed');
  } finally {
    deviceBusy.value = false;
  }
}

async function doSettle(p) {
  let msg = t('mProviders.confirmSettle', { name: p.provider_name });
  try {
    const pv = await adminApi.previewSettlement({ party_type: 'account_provider', party_id: p.id });
    msg = t('mProviders.settlePreview', {
      count: pv?.commission_count ?? 0,
      total: money(pv?.total_commission),
      method: pv?.settle_method || '-',
      account: pv?.settle_account_no || '-',
    });
  } catch (e) {
    // fall back to plain confirm
  }
  if (!window.confirm(msg)) return;
  try {
    await adminApi.createSettlement({ party_type: 'account_provider', party_id: p.id });
    alert(t('mProviders.settleCreated'));
    await reload();
  } catch (e) {
    alert(e?.message || t('mProviders.settleFailed'));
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
  gap: 16px;
  margin-top: 8px;
  font-size: 13px;
  color: #5a6478;
}
.item__actions {
  margin-top: 10px;
  display: flex;
  gap: 8px;
  justify-content: flex-end;
}

.detail {
  margin-top: 12px;
  border-top: 1px solid #eef1f0;
  padding-top: 10px;
}
.sect-title {
  font-size: 14px;
  font-weight: 600;
  color: #134e4a;
  margin: 12px 0 6px;
}
.add-device {
  display: flex;
  gap: 8px;
  margin-bottom: 8px;
}
.add-device .inp {
  flex: 1;
}
.add-device .btn {
  white-space: nowrap;
}
.sub {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 8px;
  padding: 8px 10px;
  background: #f6f8f8;
  border-radius: 8px;
  margin-bottom: 6px;
}
.sub__name {
  font-size: 14px;
  color: #134e4a;
  font-weight: 500;
}
.sub__sub {
  font-size: 12px;
  color: #8a93a6;
  margin-top: 2px;
}
.sub__right {
  display: flex;
  align-items: center;
  gap: 8px;
}

.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
  white-space: nowrap;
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
