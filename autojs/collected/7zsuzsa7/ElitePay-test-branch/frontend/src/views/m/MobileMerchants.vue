<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mMerchants.back') }}</button>
      <span class="m-top__title">{{ $t('mMerchants.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- toolbar -->
      <div class="card">
        <div class="filters">
          <input class="inp" v-model="keyword" :placeholder="$t('mMerchants.searchPlaceholder')" @keyup.enter="reload" />
          <select class="inp" v-model="status" @change="reload">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option value="active">{{ $t('mMerchants.statusActive') }}</option>
            <option value="disabled">{{ $t('mMerchants.statusInactive') }}</option>
          </select>
        </div>
        <div class="filters">
          <select class="inp" v-model.number="pageSize" @change="reload">
            <option :value="20">{{ $t('mMerchants.perPage', { n: 20 }) }}</option>
            <option :value="50">{{ $t('mMerchants.perPage', { n: 50 }) }}</option>
            <option :value="100">{{ $t('mMerchants.perPage', { n: 100 }) }}</option>
          </select>
          <button class="btn btn-primary" @click="reload">{{ $t('common.search') }}</button>
        </div>
        <button class="btn btn-primary full" @click="toggleCreate">{{ showCreate ? $t('mMerchants.cancelCreate') : $t('mMerchants.newMerchant') }}</button>
      </div>

      <!-- create form -->
      <div class="card" v-if="showCreate">
        <div class="form-title">{{ $t('mMerchants.newMerchantTitle') }}</div>
        <label class="lbl">{{ $t('mMerchants.labelMerchantNameReq') }}</label>
        <input class="inp full" v-model="cForm.merchant_name" :placeholder="$t('mMerchants.merchantNamePlaceholder')" />
        <label class="lbl">{{ $t('mMerchants.labelCurrency') }}</label>
        <input class="inp full" v-model="cForm.currency" placeholder="CNY / USDT" />
        <label class="lbl">{{ $t('mMerchants.labelNotifyUrl') }}</label>
        <input class="inp full" v-model="cForm.notify_url" placeholder="https://..." />
        <div class="switch-row">
          <label class="chkline"><input type="checkbox" v-model="cForm.deposit_enabled" /> {{ $t('mMerchants.deposit') }}</label>
          <label class="chkline"><input type="checkbox" v-model="cForm.payout_enabled" /> {{ $t('mMerchants.payout') }}</label>
        </div>
        <div class="err" v-if="createErr">{{ createErr }}</div>
        <button class="btn btn-primary full" :disabled="creating" @click="doCreate">{{ creating ? $t('mMerchants.submitting') : $t('mMerchants.createMerchant') }}</button>
        <div class="ok-box" v-if="createdInfo">
          <div>{{ $t('mMerchants.createdCode') }} <b>{{ createdInfo.merchant_code }}</b></div>
          <div>API Key: <b>{{ createdInfo.api_key }}</b></div>
          <div>API Secret: <b>{{ createdInfo.api_secret }}</b></div>
          <div class="muted">{{ $t('mMerchants.secretSaveHint') }}</div>
        </div>
      </div>

      <div v-if="loading" class="muted center">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err">{{ error }}</div>
      <div v-else-if="!list.length" class="muted center">{{ $t('common.noData') }}</div>

      <!-- list -->
      <div class="card" v-for="m in list" :key="m.id">
        <div class="row-head" @click="toggleDetail(m)">
          <div>
            <div class="m-name">{{ m.merchant_name }}</div>
            <div class="m-code">{{ m.merchant_code }}</div>
          </div>
          <span class="chip" :class="statusClass(m.status)">{{ statusText(m.status) }}</span>
        </div>
        <div class="kv">
          <span>{{ $t('mMerchants.balance') }}</span><b class="money">{{ money(m.available_balance) }} {{ m.currency || '' }}</b>
        </div>
        <div class="kv">
          <span>{{ $t('mMerchants.service') }}</span>
          <span>
            <span class="chip" :class="m.deposit_enabled ? 'ok' : 'off'">{{ $t('mMerchants.deposit') }} {{ m.deposit_enabled ? $t('common.on') : $t('common.off') }}</span>
            <span class="chip" :class="m.payout_enabled ? 'ok' : 'off'">{{ $t('mMerchants.payout') }} {{ m.payout_enabled ? $t('common.on') : $t('common.off') }}</span>
          </span>
        </div>
        <div class="kv"><span>{{ $t('mMerchants.agent') }}</span><span>{{ m.agent_name || '-' }}</span></div>
        <div class="kv"><span>{{ $t('mMerchants.createdLabel') }}</span><span>{{ fmt(m.created_at) }}</span></div>

        <!-- list-level fee rate -->
        <div class="kv" v-if="feeByMerchant[m.id]">
          <span>{{ $t('mMerchants.feeRate') }}</span><span class="muted">{{ feeSummary(feeByMerchant[m.id]) }}</span>
        </div>

        <div class="actions">
          <button class="btn sm btn-sec" @click="toggleDetail(m)">{{ expanded === m.id ? $t('mMerchants.collapse') : $t('common.detail') }}</button>
          <button class="btn sm" :class="m.status === 'active' ? 'btn-danger' : 'btn-primary'" @click="doSetStatus(m)">
            {{ m.status === 'active' ? $t('mMerchants.disable') : $t('mMerchants.enable') }}
          </button>
          <button class="btn sm btn-sec" @click="doResetSecret(m)">{{ $t('mMerchants.resetSecret') }}</button>
        </div>

        <!-- detail -->
        <div v-if="expanded === m.id" class="detail">
          <div v-if="detailLoading" class="muted center">{{ $t('common.loading') }}</div>
          <div v-else-if="detailErr" class="err">{{ detailErr }}</div>
          <template v-else-if="detail">
            <div class="form-title">{{ $t('mMerchants.balanceInfo') }}</div>
            <div class="kv"><span>{{ $t('mMerchants.availableBalance') }}</span><b class="money">{{ money(detail.available_balance) }}</b></div>
            <div class="kv"><span>{{ $t('mMerchants.frozenBalance') }}</span><b class="money">{{ money(detail.frozen_balance) }}</b></div>
            <div class="kv"><span>{{ $t('mMerchants.labelCurrency') }}</span><span>{{ detail.currency || '-' }}</span></div>
            <div class="kv"><span>API Key</span><span class="brk">{{ detail.api_key || '-' }}</span></div>
            <div class="kv"><span>{{ $t('mMerchants.callback') }}</span><span class="brk">{{ detail.notify_url || '-' }}</span></div>
            <div class="kv"><span>{{ $t('mMerchants.usdtAddress') }}</span><span class="brk">{{ detail.usdt_address || '-' }}</span></div>
            <div class="kv"><span>{{ $t('mMerchants.tgGroup') }}</span><span class="brk">{{ detail.tg_group || '-' }}</span></div>
            <div class="kv"><span>{{ $t('mMerchants.ipWhitelist') }}</span><span class="brk">{{ detail.ip_whitelist || '-' }}</span></div>
            <div class="kv"><span>{{ $t('mMerchants.loginIpRestriction') }}</span><span>{{ detail.login_ip_restriction ? $t('mMerchants.enabledText') : $t('mMerchants.disabledText') }}</span></div>
            <div class="kv"><span>{{ $t('mMerchants.payoutLimit') }}</span><span>{{ money(detail.payout_min_limit) }} ~ {{ money(detail.payout_max_limit) }}</span></div>
            <div class="kv"><span>{{ $t('common.notes') }}</span><span class="brk">{{ detail.remark || '-' }}</span></div>

            <div class="form-title mt">{{ $t('mMerchants.editMerchant') }}</div>
            <button class="btn sm btn-sec full" @click="toggleEdit(detail)">{{ showEdit ? $t('mMerchants.cancelEdit') : $t('mMerchants.editInfo') }}</button>
            <div v-if="showEdit" class="edit-box">
              <label class="lbl">{{ $t('mMerchants.labelMerchantCode') }}</label>
              <input class="inp full" v-model="eForm.merchant_code" />
              <label class="lbl">{{ $t('mMerchants.labelMerchantName') }}</label>
              <input class="inp full" v-model="eForm.merchant_name" />
              <label class="lbl">{{ $t('mMerchants.labelNotifyUrl') }}</label>
              <input class="inp full" v-model="eForm.notify_url" />
              <label class="lbl">{{ $t('mMerchants.usdtAddress') }}</label>
              <input class="inp full" v-model="eForm.usdt_address" />
              <label class="lbl">{{ $t('mMerchants.tgGroup') }}</label>
              <input class="inp full" v-model="eForm.tg_group" />
              <label class="lbl">{{ $t('mMerchants.ipWhitelist') }}</label>
              <input class="inp full" v-model="eForm.ip_whitelist" />
              <label class="lbl">{{ $t('mMerchants.labelLoginIpWhitelist') }}</label>
              <input class="inp full" v-model="eForm.login_ip_whitelist" />
              <label class="lbl">{{ $t('common.notes') }}</label>
              <textarea class="inp full ta" v-model="eForm.remark"></textarea>
              <div class="filters">
                <div>
                  <label class="lbl">{{ $t('mMerchants.payoutMin') }}</label>
                  <input class="inp full" v-model="eForm.payout_min_limit" />
                </div>
                <div>
                  <label class="lbl">{{ $t('mMerchants.payoutMax') }}</label>
                  <input class="inp full" v-model="eForm.payout_max_limit" />
                </div>
              </div>
              <div class="switch-row">
                <label class="chkline"><input type="checkbox" v-model="eForm.deposit_enabled" /> {{ $t('mMerchants.deposit') }}</label>
                <label class="chkline"><input type="checkbox" v-model="eForm.payout_enabled" /> {{ $t('mMerchants.payout') }}</label>
                <label class="chkline"><input type="checkbox" v-model="eForm.login_ip_restriction" /> {{ $t('mMerchants.loginIpRestriction') }}</label>
              </div>
              <div class="err" v-if="editErr">{{ editErr }}</div>
              <button class="btn btn-primary full" :disabled="saving" @click="doUpdate">{{ saving ? $t('common.saving') : $t('common.save') }}</button>
            </div>

            <!-- users -->
            <div class="form-title mt">{{ $t('mMerchants.merchantUsers', { n: (detail.users || []).length }) }}</div>
            <div class="user-card" v-for="u in detail.users || []" :key="u.id">
              <div class="row-head">
                <div>
                  <b>{{ u.username }}</b>
                  <span class="chip">{{ u.role }}</span>
                  <span class="chip" :class="u.has_2fa ? 'ok' : 'off'">2FA {{ u.has_2fa ? $t('mMerchants.twoFaOn') : $t('mMerchants.twoFaOff') }}</span>
                </div>
                <span class="chip" :class="statusClass(u.status)">{{ statusText(u.status) }}</span>
              </div>
              <div class="kv"><span>{{ $t('mMerchants.lastLogin') }}</span><span>{{ u.last_login_at ? fmt(u.last_login_at) : $t('mMerchants.never') }}</span></div>
              <div class="actions">
                <button class="btn sm btn-sec" @click="doResetPwd(m, u)">{{ $t('mMerchants.resetPwd') }}</button>
                <button class="btn sm btn-sec" @click="doReset2fa(m, u)">{{ $t('mMerchants.reset2fa') }}</button>
              </div>
            </div>
            <button class="btn sm btn-sec full" @click="showCreateUser = !showCreateUser">{{ showCreateUser ? $t('common.cancel') : $t('mMerchants.newUser') }}</button>
            <div v-if="showCreateUser" class="edit-box">
              <label class="lbl">{{ $t('mMerchants.username') }}</label>
              <input class="inp full" v-model="uForm.username" />
              <label class="lbl">{{ $t('mMerchants.password') }}</label>
              <input class="inp full" v-model="uForm.password" type="password" />
              <label class="lbl">{{ $t('mMerchants.role') }}</label>
              <select class="inp full" v-model="uForm.role">
                <option value="owner">owner</option>
                <option value="staff">staff</option>
              </select>
              <div class="err" v-if="userErr">{{ userErr }}</div>
              <button class="btn btn-primary full" :disabled="userBusy" @click="doCreateUser(m)">{{ $t('mMerchants.createUser') }}</button>
            </div>

            <!-- fee rules -->
            <div class="form-title mt">{{ $t('mMerchants.feeRules') }}</div>
            <button class="btn sm btn-sec full" @click="loadFeeRules(m.id)">{{ feeRules ? $t('mMerchants.refreshFee') : $t('mMerchants.viewFee') }}</button>
            <div v-if="feeLoading" class="muted center">{{ $t('common.loading') }}</div>
            <div v-else-if="feeErr" class="err">{{ feeErr }}</div>
            <template v-else-if="feeRules">
              <div class="muted center" v-if="!feeRules.length">{{ $t('mMerchants.noFeeRules') }}</div>
              <div class="user-card" v-for="r in feeRules" :key="r.id">
                <div class="row-head">
                  <div><b>{{ r.channel_type }}</b> <span class="muted">{{ r.payment_method || $t('common.all') }}</span></div>
                  <span class="chip" :class="r.enabled ? 'ok' : 'off'">{{ r.enabled ? $t('mMerchants.statusActive') : $t('mMerchants.statusInactive') }}</span>
                </div>
                <div class="kv"><span>{{ $t('mMerchants.kvType') }}</span><span>{{ r.fee_type }}</span></div>
                <div class="kv"><span>{{ $t('mMerchants.kvPercent') }}</span><span>{{ (Number(r.percent_fee) * 100).toFixed(3) }}%</span></div>
                <div class="kv"><span>{{ $t('mMerchants.kvFixedFee') }}</span><span>{{ money(r.fixed_fee) }}</span></div>
                <div class="kv"><span>{{ $t('mMerchants.kvAmountRange') }}</span><span>{{ r.min_amount ?? '-' }} ~ {{ r.max_amount ?? '-' }}</span></div>
                <div class="kv"><span>{{ $t('mMerchants.kvFeeRange') }}</span><span>{{ r.min_fee ?? '-' }} ~ {{ r.max_fee ?? '-' }}</span></div>
                <div class="kv"><span>{{ $t('mMerchants.kvPriority') }}</span><span>{{ r.priority }}</span></div>
                <div class="kv" v-if="r.notes"><span>{{ $t('common.notes') }}</span><span class="brk">{{ r.notes }}</span></div>
                <div class="actions">
                  <button class="btn sm btn-sec" @click="editFeeRule(r)">{{ $t('common.edit') }}</button>
                  <button class="btn sm btn-danger" @click="doDeleteFee(r, m.id)">{{ $t('common.delete') }}</button>
                </div>
              </div>
              <button class="btn sm btn-sec full" @click="newFeeRule(m.id)">{{ showFeeForm ? $t('common.cancel') : $t('mMerchants.newFee') }}</button>
              <div v-if="showFeeForm" class="edit-box">
                <label class="lbl">{{ $t('mMerchants.labelChannelTypeReq') }}</label>
                <input class="inp full" v-model="fForm.channel_type" :placeholder="$t('mMerchants.egChannel')" />
                <label class="lbl">{{ $t('mMerchants.labelPaymentMethod') }}</label>
                <input class="inp full" v-model="fForm.payment_method" :placeholder="$t('mMerchants.emptyAll')" />
                <label class="lbl">{{ $t('mMerchants.labelFeeType') }}</label>
                <select class="inp full" v-model="fForm.fee_type">
                  <option value="percent">percent</option>
                  <option value="fixed">fixed</option>
                  <option value="mixed">mixed</option>
                </select>
                <div class="filters">
                  <div><label class="lbl">{{ $t('mMerchants.labelPercentDecimal') }}</label><input class="inp full" v-model="fForm.percent_fee" placeholder="0.001" /></div>
                  <div><label class="lbl">{{ $t('mMerchants.labelFixedFee') }}</label><input class="inp full" v-model="fForm.fixed_fee" /></div>
                </div>
                <div class="filters">
                  <div><label class="lbl">{{ $t('mMerchants.minAmount') }}</label><input class="inp full" v-model="fForm.min_amount" /></div>
                  <div><label class="lbl">{{ $t('mMerchants.maxAmount') }}</label><input class="inp full" v-model="fForm.max_amount" /></div>
                </div>
                <div class="filters">
                  <div><label class="lbl">{{ $t('mMerchants.minFee') }}</label><input class="inp full" v-model="fForm.min_fee" /></div>
                  <div><label class="lbl">{{ $t('mMerchants.maxFee') }}</label><input class="inp full" v-model="fForm.max_fee" /></div>
                </div>
                <label class="lbl">{{ $t('mMerchants.priority') }}</label>
                <input class="inp full" v-model="fForm.priority" />
                <label class="lbl">{{ $t('common.notes') }}</label>
                <input class="inp full" v-model="fForm.notes" />
                <label class="chkline"><input type="checkbox" v-model="fForm.enabled" /> {{ $t('mMerchants.enable') }}</label>
                <div class="err" v-if="feeFormErr">{{ feeFormErr }}</div>
                <button class="btn btn-primary full" :disabled="feeBusy" @click="doSaveFee(m.id)">{{ fForm.id ? $t('common.save') : $t('common.create') }}</button>
              </div>
            </template>
          </template>
        </div>
      </div>

      <button v-if="!loading && list.length && list.length < total" class="btn btn-sec full" :disabled="loadingMore" @click="loadMore">
        {{ loadingMore ? $t('common.loading') : $t('mMerchants.loadMore') }}
      </button>
      <div v-if="!loading && list.length" class="muted center small">{{ $t('common.totalCount', { n: total }) }}</div>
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

const list = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(20);
const keyword = ref('');
const status = ref('');
const loading = ref(false);
const loadingMore = ref(false);
const error = ref('');
const feeByMerchant = ref({});

const expanded = ref(null);
const detail = ref(null);
const detailLoading = ref(false);
const detailErr = ref('');

const showCreate = ref(false);
const creating = ref(false);
const createErr = ref('');
const createdInfo = ref(null);
const cForm = reactive({ merchant_name: '', currency: 'CNY', notify_url: '', deposit_enabled: true, payout_enabled: true });

const showEdit = ref(false);
const saving = ref(false);
const editErr = ref('');
const eForm = reactive({});

const showCreateUser = ref(false);
const userBusy = ref(false);
const userErr = ref('');
const uForm = reactive({ username: '', password: '', role: 'owner' });

const feeRules = ref(null);
const feeLoading = ref(false);
const feeErr = ref('');
const showFeeForm = ref(false);
const feeBusy = ref(false);
const feeFormErr = ref('');
const fForm = reactive({});

function money(x) { const n = Number(x); return isNaN(n) ? '0.00' : n.toFixed(2); }
function fmt(s) { if (!s) return '-'; return String(s).replace('T', ' ').slice(0, 19); }
function statusText(s) { return s === 'active' ? t('mMerchants.statusActive') : s === 'disabled' ? t('mMerchants.statusInactive') : (s || '-'); }
function statusClass(s) { return s === 'active' ? 'ok' : s === 'disabled' ? 'danger' : 'warn'; }
function feeSummary(rules) {
  if (!rules || !rules.length) return t('mMerchants.none');
  const r = rules[0];
  return `${(Number(r.percent_fee) * 100).toFixed(2)}% + ${money(r.fixed_fee)}` + (rules.length > 1 ? t('mMerchants.andMore', { n: rules.length }) : '');
}

async function loadAllFees() {
  try {
    const all = await adminApi.getMerchantFeeRules({});
    const map = {};
    (Array.isArray(all) ? all : []).forEach(r => {
      (map[r.merchant_id] = map[r.merchant_id] || []).push(r);
    });
    feeByMerchant.value = map;
  } catch (_) { /* non-fatal */ }
}

async function fetchList(reset) {
  if (reset) { loading.value = true; page.value = 1; } else { loadingMore.value = true; }
  error.value = '';
  try {
    const q = { page: page.value, page_size: pageSize.value };
    if (status.value) q.status = status.value;
    if (keyword.value) q.keyword = keyword.value;
    const res = await adminApi.merchants(q);
    const rows = res.list || [];
    if (reset) list.value = rows; else list.value = list.value.concat(rows);
    total.value = res.total || rows.length;
  } catch (e) {
    error.value = e.message || t('mMerchants.loadFailed');
  } finally {
    loading.value = false;
    loadingMore.value = false;
  }
}

function reload() { fetchList(true); loadAllFees(); }
function loadMore() { page.value += 1; fetchList(false); }

async function toggleDetail(m) {
  if (expanded.value === m.id) { expanded.value = null; return; }
  expanded.value = m.id;
  detail.value = null; detailErr.value = ''; detailLoading.value = true;
  showEdit.value = false; showCreateUser.value = false; feeRules.value = null; showFeeForm.value = false;
  try {
    detail.value = await adminApi.getMerchant(m.id);
  } catch (e) {
    detailErr.value = e.message || t('mMerchants.loadFailed');
  } finally {
    detailLoading.value = false;
  }
}

function toggleCreate() {
  showCreate.value = !showCreate.value;
  createErr.value = ''; createdInfo.value = null;
}

async function doCreate() {
  createErr.value = '';
  if (!cForm.merchant_name) { createErr.value = t('mMerchants.errNeedMerchantName'); return; }
  if (!window.confirm(t('mMerchants.confirmCreateMerchant', { name: cForm.merchant_name }))) return;
  creating.value = true;
  try {
    const res = await adminApi.createMerchant({
      merchant_name: cForm.merchant_name,
      currency: cForm.currency,
      notify_url: cForm.notify_url || null,
      deposit_enabled: cForm.deposit_enabled ? 1 : 0,
      payout_enabled: cForm.payout_enabled ? 1 : 0,
    });
    createdInfo.value = res;
    reload();
  } catch (e) {
    createErr.value = e.message || t('mMerchants.createFailed');
  } finally {
    creating.value = false;
  }
}

function toggleEdit(d) {
  showEdit.value = !showEdit.value;
  editErr.value = '';
  if (showEdit.value) {
    Object.assign(eForm, {
      merchant_code: d.merchant_code, merchant_name: d.merchant_name,
      notify_url: d.notify_url || '', remark: d.remark || '',
      ip_whitelist: d.ip_whitelist || '', usdt_address: d.usdt_address || '',
      tg_group: d.tg_group || '', login_ip_whitelist: d.login_ip_whitelist || '',
      payout_min_limit: d.payout_min_limit, payout_max_limit: d.payout_max_limit,
      deposit_enabled: !!d.deposit_enabled, payout_enabled: !!d.payout_enabled,
      login_ip_restriction: !!d.login_ip_restriction,
    });
  }
}

async function doUpdate() {
  editErr.value = '';
  if (!window.confirm(t('mMerchants.confirmSaveEdit'))) return;
  saving.value = true;
  try {
    await adminApi.updateMerchant(detail.value.id, {
      merchant_code: eForm.merchant_code,
      merchant_name: eForm.merchant_name,
      deposit_enabled: eForm.deposit_enabled ? 1 : 0,
      payout_enabled: eForm.payout_enabled ? 1 : 0,
      notify_url: eForm.notify_url || null,
      remark: eForm.remark || null,
      ip_whitelist: eForm.ip_whitelist || null,
      usdt_address: eForm.usdt_address || null,
      tg_group: eForm.tg_group || null,
      payout_min_limit: eForm.payout_min_limit,
      payout_max_limit: eForm.payout_max_limit,
      login_ip_restriction: eForm.login_ip_restriction ? 1 : 0,
      login_ip_whitelist: eForm.login_ip_whitelist || null,
    });
    showEdit.value = false;
    detail.value = await adminApi.getMerchant(detail.value.id);
    reload();
  } catch (e) {
    editErr.value = e.message || t('mMerchants.saveFailed');
  } finally {
    saving.value = false;
  }
}

async function doSetStatus(m) {
  const next = m.status === 'active' ? 'disabled' : 'active';
  if (!window.confirm(t('mMerchants.confirmSetStatus', { name: m.merchant_name, status: next === 'active' ? t('mMerchants.enable') : t('mMerchants.disable') }))) return;
  try {
    await adminApi.setStatus(m.id, next);
    reload();
  } catch (e) { alert(e.message || t('mMerchants.actionFailed')); }
}

async function doResetSecret(m) {
  if (!window.confirm(t('mMerchants.confirmResetSecret', { name: m.merchant_name }))) return;
  try {
    const res = await adminApi.resetApiSecret(m.id);
    alert(t('mMerchants.newApiSecret', { s: res.api_secret || t('mMerchants.resetDone') }));
  } catch (e) { alert(e.message || t('mMerchants.actionFailed')); }
}

async function doCreateUser(m) {
  userErr.value = '';
  if (!uForm.username || !uForm.password) { userErr.value = t('mMerchants.errNeedUserPwd'); return; }
  if (!window.confirm(t('mMerchants.confirmCreateUser', { name: uForm.username }))) return;
  userBusy.value = true;
  try {
    await adminApi.createUser(m.id, { username: uForm.username, password: uForm.password, role: uForm.role });
    uForm.username = ''; uForm.password = ''; uForm.role = 'owner';
    showCreateUser.value = false;
    detail.value = await adminApi.getMerchant(m.id);
  } catch (e) {
    userErr.value = e.message || t('mMerchants.createFailed');
  } finally {
    userBusy.value = false;
  }
}

async function doResetPwd(m, u) {
  const pw = window.prompt(t('mMerchants.promptNewPwd', { name: u.username }));
  if (!pw) return;
  try {
    await adminApi.resetPwd(m.id, u.id, pw);
    alert(t('mMerchants.pwdResetDone'));
  } catch (e) { alert(e.message || t('mMerchants.actionFailed')); }
}

async function doReset2fa(m, u) {
  if (!window.confirm(t('mMerchants.confirm2fa', { name: u.username }))) return;
  try {
    await adminApi.reset2fa(m.id, u.id);
    detail.value = await adminApi.getMerchant(m.id);
    alert(t('mMerchants.twoFaResetDone'));
  } catch (e) { alert(e.message || t('mMerchants.actionFailed')); }
}

async function loadFeeRules(mid) {
  feeLoading.value = true; feeErr.value = ''; showFeeForm.value = false;
  try {
    const res = await adminApi.getMerchantFeeRules({ merchant_id: mid });
    feeRules.value = Array.isArray(res) ? res : [];
  } catch (e) {
    feeErr.value = e.message || t('mMerchants.loadFailed');
  } finally {
    feeLoading.value = false;
  }
}

function newFeeRule(mid) {
  showFeeForm.value = !showFeeForm.value;
  feeFormErr.value = '';
  if (showFeeForm.value) {
    Object.keys(fForm).forEach(k => delete fForm[k]);
    Object.assign(fForm, {
      id: null, merchant_id: mid, channel_type: '', payment_method: '',
      fee_type: 'percent', percent_fee: '0', fixed_fee: '0',
      min_amount: '', max_amount: '', min_fee: '', max_fee: '',
      priority: '0', enabled: true, notes: '',
    });
  }
}

function editFeeRule(r) {
  showFeeForm.value = true;
  feeFormErr.value = '';
  Object.keys(fForm).forEach(k => delete fForm[k]);
  Object.assign(fForm, {
    id: r.id, merchant_id: r.merchant_id, channel_type: r.channel_type,
    payment_method: r.payment_method || '', fee_type: r.fee_type,
    percent_fee: r.percent_fee, fixed_fee: r.fixed_fee,
    min_amount: r.min_amount ?? '', max_amount: r.max_amount ?? '',
    min_fee: r.min_fee ?? '', max_fee: r.max_fee ?? '',
    priority: r.priority, enabled: !!r.enabled, notes: r.notes || '',
  });
}

function numOrNull(v) { return v === '' || v === null || v === undefined ? null : Number(v); }

async function doSaveFee(mid) {
  feeFormErr.value = '';
  if (!fForm.channel_type) { feeFormErr.value = t('mMerchants.errNeedChannelType'); return; }
  if (!window.confirm(fForm.id ? t('mMerchants.confirmSaveFee') : t('mMerchants.confirmCreateFee'))) return;
  feeBusy.value = true;
  const payload = {
    merchant_id: mid,
    channel_type: fForm.channel_type,
    payment_method: fForm.payment_method || null,
    min_amount: numOrNull(fForm.min_amount),
    max_amount: numOrNull(fForm.max_amount),
    fee_type: fForm.fee_type,
    percent_fee: Number(fForm.percent_fee) || 0,
    fixed_fee: Number(fForm.fixed_fee) || 0,
    min_fee: numOrNull(fForm.min_fee),
    max_fee: numOrNull(fForm.max_fee),
    priority: Number(fForm.priority) || 0,
    enabled: fForm.enabled,
    notes: fForm.notes || null,
  };
  try {
    if (fForm.id) await adminApi.updateMerchantFeeRule(fForm.id, payload);
    else await adminApi.createMerchantFeeRule(payload);
    showFeeForm.value = false;
    await loadFeeRules(mid);
    loadAllFees();
  } catch (e) {
    feeFormErr.value = e.message || t('mMerchants.saveFailed');
  } finally {
    feeBusy.value = false;
  }
}

async function doDeleteFee(r, mid) {
  if (!window.confirm(t('mMerchants.confirmDelFee'))) return;
  try {
    await adminApi.deleteMerchantFeeRule(r.id);
    await loadFeeRules(mid);
    loadAllFees();
  } catch (e) { alert(e.message || t('mMerchants.deleteFailed')); }
}

onMounted(reload);
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; height: 50px; padding: 0 10px; position: sticky; top: 0; z-index: 10; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 8px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 56px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }

.filters { display: flex; gap: 8px; margin-bottom: 10px; }
.filters > * { flex: 1; }
.inp { height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; color: #134e4a; }
.inp:focus { outline: none; border-color: #0f766e; }
.inp.full { width: 100%; display: block; margin-bottom: 8px; }
.ta { height: 70px; padding: 8px 12px; }
.lbl { display: block; font-size: 13px; color: #5a6478; margin: 6px 0 4px; }

.btn { height: 40px; border-radius: 10px; border: none; font-size: 15px; padding: 0 14px; background: #eef1f4; color: #134e4a; }
.btn-primary { background: #0f766e; color: #fff; }
.btn-sec { background: #fff; border: 1px solid #0f766e; color: #0f766e; }
.btn-danger { background: #e64340; color: #fff; }
.btn.full { width: 100%; display: block; margin-top: 8px; }
.btn.sm { height: 34px; font-size: 13px; padding: 0 12px; }
.btn:disabled { opacity: .6; }

.form-title { font-size: 15px; font-weight: 600; color: #134e4a; margin-bottom: 8px; }
.mt { margin-top: 14px; padding-top: 10px; border-top: 1px solid #eef1f4; }

.row-head { display: flex; justify-content: space-between; align-items: flex-start; }
.m-name { font-size: 16px; font-weight: 600; color: #134e4a; }
.m-code { font-size: 12px; color: #8a93a6; margin-top: 2px; }
.kv { display: flex; justify-content: space-between; align-items: center; font-size: 14px; margin-top: 8px; gap: 10px; }
.kv > span:first-child { color: #5a6478; flex-shrink: 0; }
.kv > span:last-child, .kv > b:last-child { text-align: right; }
.brk { word-break: break-all; }
.money { color: #134e4a; }

.chip { display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; margin-left: 4px; }
.chip.ok { background: #e6f7f0; color: #0e8a63; }
.chip.danger { background: #fdeaea; color: #e64340; }
.chip.warn { background: #fff4e5; color: #d98300; }
.chip.off { background: #eef1f4; color: #8a93a6; }

.actions { display: flex; gap: 8px; flex-wrap: wrap; margin-top: 12px; }
.switch-row { display: flex; gap: 16px; margin: 10px 0; flex-wrap: wrap; }
.chkline { font-size: 14px; color: #5a6478; display: flex; align-items: center; gap: 6px; }

.detail { margin-top: 12px; padding-top: 12px; border-top: 1px solid #eef1f4; }
.edit-box { margin-top: 10px; }
.user-card { background: #f7faf9; border-radius: 10px; padding: 10px; margin-top: 8px; }

.err { color: #e64340; font-size: 14px; margin: 8px 0; }
.muted { color: #8a93a6; }
.center { text-align: center; padding: 14px 0; }
.small { font-size: 12px; }
.ok-box { background: #e6f7f0; border-radius: 10px; padding: 10px; margin-top: 10px; font-size: 13px; word-break: break-all; line-height: 1.6; }
.ok-box .muted { color: #0e8a63; }
</style>
