<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mProtocolAccounts.back') }}</button>
      <span class="m-top__title">{{ $t('nav.protocolAccounts') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Toolbar -->
      <div class="toolbar">
        <button class="btn btn--primary" :disabled="loading" @click="loadAccounts">
          {{ loading ? $t('common.loading') : $t('mProtocolAccounts.refreshList') }}
        </button>
        <button class="btn btn--outline" @click="openCreate">{{ $t('mProtocolAccounts.createBtn') }}</button>
      </div>

      <!-- Stats cards -->
      <div class="m-stats-row">
        <div class="m-stat-card">
          <div class="m-stat-val">{{ accountStats.total }}</div>
          <div class="m-stat-lbl">{{ $t('mProtocolAccounts.statTotal') }}</div>
        </div>
        <div class="m-stat-card clickable" :class="{ 'is-selected': filterView === 'loggedin' }" @click="setView('loggedin')">
          <div class="m-stat-val" style="color:#16a34a">{{ accountStats.loggedIn }}</div>
          <div class="m-stat-lbl">{{ $t('mProtocolAccounts.statLoggedIn') }}</div>
        </div>
        <div class="m-stat-card clickable" :class="{ 'is-selected': filterView === 'notloggedin' }" @click="setView('notloggedin')">
          <div class="m-stat-val" style="color:#dc2626">{{ accountStats.notLoggedIn }}</div>
          <div class="m-stat-lbl">{{ $t('mProtocolAccounts.statNotLoggedIn') }}</div>
        </div>
        <div class="m-stat-card clickable" :class="{ 'is-selected': filterView === 'fulluser' }" @click="setView('fulluser')">
          <div class="m-stat-val" style="color:#7c3aed">{{ accountStats.fullUser }}</div>
          <div class="m-stat-lbl">Full User</div>
        </div>
        <div class="m-stat-card clickable" :class="{ 'is-selected': filterView === 'basicuser' }" @click="setView('basicuser')">
          <div class="m-stat-val" style="color:#d97706">{{ accountStats.basicUser }}</div>
          <div class="m-stat-lbl">Basic User</div>
        </div>
        <div class="m-stat-card clickable" :class="{ 'is-selected': filterView === 'mismatch' }" @click="setView('mismatch')">
          <div class="m-stat-val" style="color:#dc2626">{{ statMismatch }}</div>
          <div class="m-stat-lbl">{{ $t('mProtocolAccounts.statMismatch') }}</div>
        </div>
        <div class="m-stat-card">
          <div class="m-stat-val" style="color:#16a34a;font-size:14px;white-space:nowrap">₱{{ money(accountStats.totalBalance) }}</div>
          <div class="m-stat-lbl">{{ $t('mProtocolAccounts.statBalance') }}</div>
        </div>
      </div>

      <!-- Filters -->
      <section class="card">
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.channel') }}</label>
          <select class="inp" v-model="filterChannel" @change="loadAccounts">
            <option value="">{{ $t('common.all') }}</option>
            <option value="gpo">gpo</option>
            <option value="gcash">gcash</option>
            <option value="maya">maya</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('common.status') }}</label>
          <select class="inp" v-model="filterStatus" @change="loadAccounts">
            <option value="">{{ $t('common.all') }}</option>
            <option value="active">active</option>
            <option value="inactive">inactive</option>
            <option value="suspended">suspended</option>
          </select>
        </div>
        <div class="field" v-if="groups.length">
          <label class="lbl">{{ $t('mProtocolAccounts.group') }}</label>
          <select class="inp" v-model="filterGroup" @change="loadAccounts">
            <option value="">{{ $t('common.all') }}</option>
            <option v-for="g in groups" :key="g" :value="g">{{ g }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.cardVendor') }}</label>
          <select class="inp" v-model="filterCardVendor" @change="loadAccounts">
            <option value="">{{ $t('common.all') }}</option>
            <option v-for="p in providers" :key="p.id" :value="p.provider_name">{{ p.provider_name }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.searchLabel') }}</label>
          <input class="inp" v-model="keyword" :placeholder="$t('mProtocolAccounts.searchPlaceholder')" />
        </div>
      </section>

      <!-- Create / Edit form -->
      <section class="card form-card" v-if="showForm">
        <h2 class="card__title">{{ editId ? $t('mProtocolAccounts.editTitle') : $t('mProtocolAccounts.createTitle') }}</h2>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fMobile') }} <span class="req" v-if="!editId">*</span></label>
          <input class="inp" v-model="form.mobile_no" :disabled="!!editId" placeholder="09xxxxxxxxx" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fChannel') }} <span class="req" v-if="!editId">*</span></label>
          <select class="inp" v-model="form.channel" :disabled="!!editId">
            <option value="gpo">gpo</option>
            <option value="gcash">gcash</option>
            <option value="maya">maya</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">MPIN <span class="req" v-if="!editId">*</span></label>
          <input class="inp" v-model="form.mpin" :placeholder="editId ? $t('mProtocolAccounts.phKeep') : $t('mProtocolAccounts.phSetMpin')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fGpoCode') }}</label>
          <input class="inp" v-model="form.gpo_code" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fGroup') }}</label>
          <input class="inp" v-model="form.group_name" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fRegion') }}</label>
          <input class="inp" v-model="form.region" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fCardVendor') }}</label>
          <select class="inp" v-model="form.card_vendor">
            <option value="">{{ $t('mProtocolAccounts.optNone') }}</option>
            <option v-for="p in providers" :key="p.id" :value="p.provider_name">{{ p.provider_name }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fDailyAmount') }}</label>
          <input class="inp" type="number" v-model="form.daily_amount_limit" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fDailyCount') }}</label>
          <input class="inp" type="number" v-model="form.daily_count_limit" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fOnlineHours') }}</label>
          <input class="inp" type="number" v-model="form.online_hours_limit" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fProxy') }}</label>
          <select class="inp" v-model="form.proxy_id">
            <option value="">{{ $t('mProtocolAccounts.optUnspecified') }}</option>
            <option v-for="p in selectableProxies" :key="p.id" :value="p.id">
              {{ p.label }} ({{ p.host }}:{{ p.port }}){{ p.last_check_ok ? ' ✓' : '' }}{{ String(p.id) === String(form.proxy_id) ? $t('protocolAccounts.proxyCurrent') : '' }}
            </option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fStatus') }}</label>
          <select class="inp" v-model="form.status">
            <option value="active">active</option>
            <option value="inactive">inactive</option>
            <option value="suspended">suspended</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mProtocolAccounts.fNotes') }}</label>
          <textarea class="inp inp--area" v-model="form.notes" rows="2"></textarea>
        </div>
        <p v-if="formError" class="err">{{ formError }}</p>
        <div class="form-actions">
          <button class="btn btn--primary" :disabled="saving" @click="submitForm">
            {{ saving ? $t('mProtocolAccounts.submitting') : $t('common.save') }}
          </button>
          <button class="btn btn--outline" @click="closeForm">{{ $t('common.cancel') }}</button>
        </div>
      </section>

      <!-- States -->
      <p v-if="error" class="err">{{ error }}</p>
      <p v-if="loading && !accounts.length" class="muted">{{ $t('common.loading') }}</p>
      <p v-if="!loading && !filteredAccounts.length && !error" class="muted">{{ $t('common.noData') }}</p>

      <!-- Account list -->
      <section class="card acc" v-for="a in filteredAccounts" :key="a.id">
        <div class="acc__head">
          <div>
            <div class="acc__mobile">{{ fmtMobile(a.mobile_no) }}</div>
            <div class="acc__sub">
              <span class="chip">{{ a.channel }}</span>
              <span class="chip" :class="statusClass(a.status)">{{ a.status }}</span>
            </div>
          </div>
        </div>

        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kGpoCode') }}</span><span class="kv__v">{{ a.gpo_code || '—' }}</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kCardVendor') }}</span><span class="kv__v">{{ a.card_vendor || '—' }}</span></div>
        <div class="kv"><span class="kv__k">MPIN</span><span class="kv__v">{{ a.has_mpin ? $t('mProtocolAccounts.kMpinSet') : $t('mProtocolAccounts.kMpinNotSet') }}</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kDailyAmount') }}</span><span class="kv__v">₱{{ money(a.daily_amount_limit) }}</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kDailyCount') }}</span><span class="kv__v">{{ a.daily_count_limit ?? '—' }}</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kOnlineHours') }}</span><span class="kv__v">{{ a.online_hours_limit ?? '—' }} h</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kGroupRegion') }}</span><span class="kv__v">{{ a.group_name || '—' }} / {{ a.region || '—' }}</span></div>
        <div class="kv">
          <span class="kv__k">{{ $t('mProtocolAccounts.kProxy') }}</span>
          <span class="kv__v">
            {{ a.proxy_label || a.proxy_id || '—' }}
            <span v-if="a.proxy_host">({{ a.proxy_host }}:{{ a.proxy_port }})</span>
            <span class="chip" :class="proxyClass(a.proxy_online)">{{ proxyText(a.proxy_online) }}</span>
          </span>
        </div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kSession') }}</span><span class="kv__v">{{ manila(a.gpo_session_at) }}</span></div>
        <div class="kv" v-if="a.notes"><span class="kv__k">{{ $t('common.notes') }}</span><span class="kv__v">{{ a.notes }}</span></div>

        <div class="kv" v-if="a.min_balance || a.max_balance"><span class="kv__k">{{ $t('protocolAccounts.colMinBalance') }} / {{ $t('protocolAccounts.colMaxBalance') }}</span><span class="kv__v">₱{{ money(a.min_balance || 0) }} / ₱{{ a.max_balance ? money(a.max_balance) : '—' }}</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kPlatformBalance') }}</span><span class="kv__v">₱{{ money(a.platform_balance) }}</span></div>
        <div class="kv"><span class="kv__k">{{ $t('mProtocolAccounts.kAvailBalance') }}</span><span class="kv__v">₱{{ money(availableBalance(a)) }}</span></div>
        <div class="kv" v-if="realBalanceOf(a) !== null"><span class="kv__k">{{ $t('mProtocolAccounts.kRealBalance') }}</span><span class="kv__v" :style="{ color: balanceColor(a), fontWeight: '700' }">₱{{ money(a.last_real_balance) }}</span></div>
        <div class="err" v-if="balanceMismatch(a)" style="font-size:12px;margin:8px 0 0">{{ $t('mProtocolAccounts.mismatchLine', { platform: money(a.platform_balance), real: money(a.last_real_balance) }) }}</div>

        <!-- Balance -->
        <div class="balance" v-if="balances[a.id] !== undefined">
          {{ $t('mProtocolAccounts.balanceQueryLabel') }}<strong>₱{{ money(balances[a.id]) }}</strong>
        </div>

        <!-- OTP input -->
        <div class="otp" v-if="otpFor === a.id">
          <input class="inp" v-model="otpCode" :placeholder="$t('mProtocolAccounts.otpPlaceholder')" />
          <button class="btn btn--primary btn--sm" :disabled="busy" @click="doVerifyOtp(a)">{{ $t('mProtocolAccounts.otpSubmit') }}</button>
          <button class="btn btn--outline btn--sm" @click="otpFor = null">{{ $t('common.close') }}</button>
        </div>

        <!-- Transfer panel -->
        <div class="transfer" v-if="transferFor === a.id">
          <div class="field">
            <label class="lbl">{{ $t('mProtocolAccounts.tReceiverMobile') }}</label>
            <input class="inp" v-model="transfer.receiver_mobile" placeholder="09xxxxxxxxx" />
          </div>
          <div class="field">
            <label class="lbl">{{ $t('mProtocolAccounts.tAmount') }}</label>
            <input class="inp" type="number" v-model="transfer.amount" />
          </div>
          <div class="field">
            <label class="lbl">{{ $t('mProtocolAccounts.tReceiverName') }}</label>
            <input class="inp" v-model="transfer.receiver_name" />
          </div>
          <div class="field">
            <label class="lbl">{{ $t('common.notes') }}</label>
            <input class="inp" v-model="transfer.notes" />
          </div>
          <div class="form-actions">
            <button class="btn btn--danger btn--sm" :disabled="busy" @click="doTransfer(a)">{{ $t('mProtocolAccounts.tConfirm') }}</button>
            <button class="btn btn--outline btn--sm" @click="transferFor = null">{{ $t('common.cancel') }}</button>
          </div>
        </div>

        <!-- Orders -->
        <div class="orders" v-if="ordersFor === a.id && orders">
          <div class="orders__title">{{ $t('mProtocolAccounts.ordersTitle') }}</div>
          <pre class="orders__pre">{{ pretty(orders) }}</pre>
        </div>

        <!-- Actions -->
        <div class="acc__actions">
          <button class="btn btn--primary btn--sm" :disabled="busy" @click="doLogin(a)">{{ $t('mProtocolAccounts.aLogin') }}</button>
          <button class="btn btn--outline btn--sm" :disabled="busy" @click="otpFor = otpFor === a.id ? null : a.id; otpCode = ''">{{ $t('mProtocolAccounts.aOtp') }}</button>
          <button class="btn btn--outline btn--sm" :disabled="busy" @click="doBalance(a)">{{ $t('mProtocolAccounts.aBalance') }}</button>
          <button class="btn btn--outline btn--sm" :disabled="busy" @click="doSync(a)">{{ $t('mProtocolAccounts.aSync') }}</button>
          <button class="btn btn--outline btn--sm" :disabled="busy" @click="doOrders(a)">{{ $t('mProtocolAccounts.aOrders') }}</button>
          <button class="btn btn--outline btn--sm" :disabled="busy" @click="transferFor = transferFor === a.id ? null : a.id">{{ $t('mProtocolAccounts.aTransfer') }}</button>
          <button class="btn btn--outline btn--sm" @click="openEdit(a)">{{ $t('common.edit') }}</button>
          <button class="btn btn--danger btn--sm" :disabled="busy" @click="doLogout(a)">{{ $t('mProtocolAccounts.aLogout') }}</button>
          <button class="btn btn--danger btn--sm" :disabled="busy" @click="doClearSession(a)">{{ $t('mProtocolAccounts.aClearSession') }}</button>
          <button class="btn btn--danger btn--sm" :disabled="busy" @click="doDelete(a)">{{ $t('common.delete') }}</button>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const accounts = ref([]);
const groups = ref([]);
const proxies = ref([]);
// uq_protocol_proxy: one proxy, one account. Offering a taken proxy would only
// fail on save, so list the free ones plus this account's own.
const selectableProxies = computed(() =>
  proxies.value.filter(p => !p.is_used || String(p.id) === String(form.proxy_id))
);
const balances = reactive({});
const loading = ref(false);
const busy = ref(false);
const error = ref('');

const filterChannel = ref('');
const filterStatus = ref('');
const filterGroup = ref('');
const filterCardVendor = ref('');
const keyword = ref('');
const providers = ref([]);

const showForm = ref(false);
const editId = ref(null);
const saving = ref(false);
const formError = ref('');
const form = reactive({
  mobile_no: '', channel: 'gpo', mpin: '', gpo_code: '', group_name: '',
  region: '', daily_amount_limit: '', daily_count_limit: '', online_hours_limit: '',
  proxy_id: '', status: 'active', card_vendor: '', notes: '',
});

const otpFor = ref(null);
const otpCode = ref('');
const transferFor = ref(null);
const transfer = reactive({ receiver_mobile: '', amount: '', receiver_name: '', notes: '' });
const ordersFor = ref(null);
const orders = ref(null);

const filterView = ref(''); // '' | 'loggedin' | 'notloggedin' | 'fulluser' | 'basicuser' | 'mismatch'
function setView(v) {
  filterView.value = filterView.value === v ? '' : v;
}

function balanceCategory(a) {
  if (a?.last_real_balance == null) return 'unknown';
  const real = Number(a.last_real_balance);
  const min = a.min_balance != null && a.min_balance !== '' ? Number(a.min_balance) : null;
  const max = a.max_balance != null && a.max_balance !== '' ? Number(a.max_balance) : null;
  if (min != null && min > 0 && real < min) return 'low';
  if (max != null && max > 0 && real > max) return 'over_max';
  return 'normal';
}

function balanceColor(a) {
  const cat = balanceCategory(a);
  if (cat === 'low') return '#dc2626'; // 红色
  if (cat === 'over_max') return '#7c3aed'; // 紫色
  if (cat === 'normal') return '#2563eb'; // 蓝色
  return '#64748b';
}

function realBalanceOf(a) {
  return a.last_real_balance != null ? Number(a.last_real_balance) : null;
}
function balanceMismatch(a) {
  const real = realBalanceOf(a);
  if (real == null || a.platform_balance == null) return false;
  return Math.abs(real - Number(a.platform_balance)) > 0.009;
}

const accountStats = computed(() => {
  const active = accounts.value.filter(a => a.status === 'active');
  return {
    total: accounts.value.length,
    active: active.length,
    loggedIn: active.filter(a => a.gpo_session_at).length,
    notLoggedIn: active.filter(a => !a.gpo_session_at).length,
    fullUser: active.filter(a => a.account_level === 'Full User').length,
    basicUser: active.filter(a => a.account_level === 'Basic User').length,
    totalBalance: active.reduce((s, a) => s + Number(a.platform_balance || 0), 0),
  };
});
const statMismatch = computed(() => {
  return accounts.value.filter(a => a.status === 'active' && balanceMismatch(a)).length;
});

function fmtMobile(mobile) {
  if (!mobile) return '—';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}

const filteredAccounts = computed(() => {
  const kw = keyword.value.trim().toLowerCase();
  return accounts.value.filter(a => {
    if (filterView.value === 'loggedin' && !a.gpo_session_at) return false;
    if (filterView.value === 'notloggedin' && (a.gpo_session_at || a.status !== 'active')) return false;
    if (filterView.value === 'fulluser' && a.account_level !== 'Full User') return false;
    if (filterView.value === 'basicuser' && a.account_level !== 'Basic User') return false;
    if (filterView.value === 'mismatch' && !balanceMismatch(a)) return false;
    if (kw) {
      const matchMobile = String(a.mobile_no || '').toLowerCase().includes(kw);
      const matchGpo = String(a.gpo_code || '').toLowerCase().includes(kw);
      if (!matchMobile && !matchGpo) return false;
    }
    return true;
  });
});

function money(x) {
  if (x === null || x === undefined || x === '') return '0';
  return Number(x).toLocaleString();
}
function availableBalance(a) {
  if (a.available_balance !== null && a.available_balance !== undefined && a.available_balance !== '') return a.available_balance;
  // 可用余额 = 实际余额(last_real_balance) - 最低余额，下限 0（与后端一致；平台余额仅用于对账）
  return Math.max(0, Number(a.last_real_balance || 0) - Number(a.min_balance || 0));
}
function pretty(o) { try { return JSON.stringify(o, null, 2); } catch { return String(o); } }
function manila(utc) {
  if (!utc) return t('mProtocolAccounts.notLoggedIn');
  try {
    const d = new Date(utc);
    if (isNaN(d.getTime())) return String(utc);
    const m = new Date(d.getTime() + 8 * 3600 * 1000);
    const p = n => String(n).padStart(2, '0');
    return `${m.getUTCFullYear()}-${p(m.getUTCMonth() + 1)}-${p(m.getUTCDate())} ${p(m.getUTCHours())}:${p(m.getUTCMinutes())} (UTC+8)`;
  } catch { return String(utc); }
}
function statusClass(s) {
  if (s === 'active') return 'chip--ok';
  if (s === 'suspended') return 'chip--danger';
  return 'chip--warn';
}
function proxyText(v) {
  if (v === 1 || v === true) return t('mProtocolAccounts.pOnline');
  if (v === 0 || v === false) return t('mProtocolAccounts.pOffline');
  return t('mProtocolAccounts.pUntested');
}
function proxyClass(v) {
  if (v === 1 || v === true) return 'chip--ok';
  if (v === 0 || v === false) return 'chip--danger';
  return 'chip--warn';
}

async function loadAccounts() {
  loading.value = true;
  error.value = '';
  try {
    const args = {};
    if (filterChannel.value) args.channel = filterChannel.value;
    if (filterStatus.value) args.status = filterStatus.value;
    if (filterGroup.value) args.group_name = filterGroup.value;
    if (filterCardVendor.value) args.card_vendor = filterCardVendor.value;
    const res = await adminApi.getProtocolAccounts(args);
    accounts.value = res.accounts || [];
    groups.value = res.groups || [];
  } catch (e) {
    error.value = e.message || t('mProtocolAccounts.loadFailed');
  } finally {
    loading.value = false;
  }
}

async function loadProxies() {
  try {
    const res = await adminApi.getIpProxies({ status: 'active' });
    proxies.value = Array.isArray(res) ? res : (res.proxies || []);
  } catch { /* non-fatal */ }
}

function resetForm() {
  Object.assign(form, {
    mobile_no: '', channel: 'gpo', mpin: '', gpo_code: '', group_name: '',
    region: '', daily_amount_limit: '', daily_count_limit: '', online_hours_limit: '',
    proxy_id: '', status: 'active', card_vendor: '', notes: '',
  });
}
function openCreate() {
  editId.value = null;
  formError.value = '';
  resetForm();
  showForm.value = true;
}
function openEdit(a) {
  editId.value = a.id;
  formError.value = '';
  Object.assign(form, {
    mobile_no: a.mobile_no || '', channel: a.channel || 'gpo', mpin: '',
    gpo_code: a.gpo_code || '', group_name: a.group_name || '', region: a.region || '',
    daily_amount_limit: a.daily_amount_limit ?? '', daily_count_limit: a.daily_count_limit ?? '',
    online_hours_limit: a.online_hours_limit ?? '', proxy_id: a.proxy_id ?? '',
    status: a.status || 'active', card_vendor: a.card_vendor || '', notes: a.notes || '',
  });
  showForm.value = true;
}
function closeForm() { showForm.value = false; }

function numOrUndef(v) {
  if (v === '' || v === null || v === undefined) return undefined;
  return Number(v);
}

async function submitForm() {
  formError.value = '';
  if (!editId.value) {
    if (!form.mobile_no || !form.channel || !form.mpin) {
      formError.value = t('mProtocolAccounts.errRequired');
      return;
    }
  }
  saving.value = true;
  try {
    if (editId.value) {
      const payload = {
        group_name: form.group_name || undefined,
        region: form.region || undefined,
        gpo_code: form.gpo_code || undefined,
        online_hours_limit: numOrUndef(form.online_hours_limit),
        daily_amount_limit: numOrUndef(form.daily_amount_limit),
        daily_count_limit: numOrUndef(form.daily_count_limit),
        status: form.status,
        notes: form.notes || undefined,
        proxy_id: form.proxy_id || undefined,
        card_vendor: form.card_vendor || undefined,
      };
      await adminApi.updateProtocolAccount(editId.value, payload);
      if (form.mpin) {
        await adminApi.updateProtocolAccount(editId.value, { mpin: form.mpin });
      }
    } else {
      const payload = {
        mobile_no: form.mobile_no,
        channel: form.channel,
        mpin: form.mpin,
        group_name: form.group_name || undefined,
        region: form.region || undefined,
        gpo_code: form.gpo_code || undefined,
        online_hours_limit: numOrUndef(form.online_hours_limit),
        daily_amount_limit: numOrUndef(form.daily_amount_limit),
        daily_count_limit: numOrUndef(form.daily_count_limit),
        status: form.status,
        notes: form.notes || undefined,
        proxy_id: form.proxy_id || undefined,
        card_vendor: form.card_vendor || undefined,
      };
      await adminApi.createProtocolAccount(payload);
    }
    showForm.value = false;
    await loadAccounts();
  } catch (e) {
    formError.value = e.message || t('mProtocolAccounts.saveFailed');
  } finally {
    saving.value = false;
  }
}

async function doLogin(a) {
  busy.value = true;
  try {
    const res = await adminApi.loginProtocolAccount(a.id);
    if (res && res.needs_otp) {
      otpFor.value = a.id;
      otpCode.value = '';
      alert(t('mProtocolAccounts.otpNeeded'));
    } else {
      alert(t('mProtocolAccounts.loginOk'));
    }
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.loginFailed'));
  } finally {
    busy.value = false;
  }
}

async function doVerifyOtp(a) {
  if (!otpCode.value.trim()) { alert(t('mProtocolAccounts.otpEnter')); return; }
  busy.value = true;
  try {
    await adminApi.verifyProtocolOtp(a.id, otpCode.value.trim());
    alert(t('mProtocolAccounts.otpOk'));
    otpFor.value = null;
    otpCode.value = '';
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.otpFailed'));
  } finally {
    busy.value = false;
  }
}

async function doBalance(a) {
  busy.value = true;
  try {
    const res = await adminApi.getProtocolBalance(a.id);
    const amount = (res && typeof res === 'object') ? res.amount : res;
    balances[a.id] = amount;
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.balanceFailed'));
  } finally {
    busy.value = false;
  }
}

async function doSync(a) {
  busy.value = true;
  try {
    await adminApi.syncProtocolFromGpo(a.id);
    alert(t('mProtocolAccounts.syncOk'));
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.syncFailed'));
  } finally {
    busy.value = false;
  }
}

async function doOrders(a) {
  if (ordersFor.value === a.id) { ordersFor.value = null; orders.value = null; return; }
  busy.value = true;
  try {
    const res = await adminApi.getProtocolOrders(a.id);
    orders.value = res;
    ordersFor.value = a.id;
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.ordersFailed'));
  } finally {
    busy.value = false;
  }
}

async function doTransfer(a) {
  if (!transfer.receiver_mobile.trim() || !transfer.amount) {
    alert(t('mProtocolAccounts.transferRequired'));
    return;
  }
  if (!window.confirm(t('mProtocolAccounts.transferConfirm', { from: a.mobile_no, to: transfer.receiver_mobile, amount: transfer.amount }))) return;
  busy.value = true;
  try {
    const res = await adminApi.transferProtocol(a.id, {
      receiver_mobile: transfer.receiver_mobile.trim(),
      amount: Number(transfer.amount),
      receiver_name: transfer.receiver_name || undefined,
      notes: transfer.notes || undefined,
    });
    alert(t('mProtocolAccounts.transferResult') + pretty(res));
    transferFor.value = null;
    Object.assign(transfer, { receiver_mobile: '', amount: '', receiver_name: '', notes: '' });
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.transferFailed'));
  } finally {
    busy.value = false;
  }
}

async function doLogout(a) {
  if (!window.confirm(t('mProtocolAccounts.logoutConfirm', { mobile: a.mobile_no }))) return;
  busy.value = true;
  try {
    await adminApi.logoutProtocolAccount(a.id);
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.logoutFailed'));
  } finally {
    busy.value = false;
  }
}

async function doClearSession(a) {
  if (!window.confirm(t('mProtocolAccounts.clearConfirm', { mobile: a.mobile_no }))) return;
  busy.value = true;
  try {
    await adminApi.clearProtocolSession(a.id);
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.clearFailed'));
  } finally {
    busy.value = false;
  }
}

async function doDelete(a) {
  if (!window.confirm(t('mProtocolAccounts.deleteConfirm', { mobile: a.mobile_no }))) return;
  busy.value = true;
  try {
    await adminApi.deleteProtocolAccount(a.id);
    await loadAccounts();
  } catch (e) {
    alert(e.message || t('mProtocolAccounts.deleteFailed'));
  } finally {
    busy.value = false;
  }
}

async function loadProviders() {
  try {
    const res = await adminApi.getProviders({ page_size: 1000 });
    providers.value = res.list || [];
  } catch {}
}

onMounted(() => {
  loadAccounts();
  loadProxies();
  loadProviders();
});
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; height: 48px; padding: 0 8px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 10px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 56px; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.toolbar { display: flex; gap: 10px; margin-bottom: 12px; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.card__title { font-size: 15px; font-weight: 600; color: #134e4a; margin: 0 0 10px; }

.field { margin-bottom: 10px; }
.lbl { display: block; font-size: 13px; color: #5a6478; margin-bottom: 4px; }
.req { color: #e64340; }
.inp { width: 100%; box-sizing: border-box; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; background: #fff; }
.inp:focus { outline: none; border-color: #0f766e; }
.inp--area { height: auto; padding: 10px 12px; }
select.inp { appearance: none; }

.form-actions { display: flex; gap: 10px; margin-top: 6px; }

.btn { height: 40px; padding: 0 16px; border-radius: 10px; font-size: 14px; border: 1px solid transparent; background: #eef1f4; color: #134e4a; }
.btn--sm { height: 34px; padding: 0 12px; font-size: 13px; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--outline { background: #fff; border-color: #0f766e; color: #0f766e; }
.btn--danger { background: #e64340; color: #fff; }
.btn:disabled { opacity: .55; }

.acc__head { display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 8px; }
.acc__mobile { font-size: 16px; font-weight: 600; color: #134e4a; }
.acc__sub { margin-top: 6px; display: flex; gap: 6px; flex-wrap: wrap; }

.kv { display: flex; justify-content: space-between; gap: 12px; padding: 4px 0; font-size: 13px; border-bottom: 1px dashed #f0f2f5; }
.kv__k { color: #8a93a6; flex-shrink: 0; }
.kv__v { color: #134e4a; text-align: right; word-break: break-all; }

.balance { margin-top: 10px; font-size: 14px; color: #0e8a63; }

.otp, .transfer { margin-top: 10px; padding-top: 10px; border-top: 1px solid #f0f2f5; display: flex; flex-direction: column; gap: 8px; }
.otp { flex-direction: row; flex-wrap: wrap; align-items: center; }

.orders { margin-top: 10px; }
.orders__title { font-size: 13px; color: #5a6478; margin-bottom: 6px; }
.orders__pre { background: #f4f7f6; border-radius: 8px; padding: 10px; font-size: 12px; overflow-x: auto; max-height: 260px; margin: 0; }

.acc__actions { display: flex; flex-wrap: wrap; gap: 8px; margin-top: 12px; }

.chip { display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--danger { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }

.muted { color: #8a93a6; font-size: 14px; text-align: center; padding: 16px 0; }
.err { color: #e64340; font-size: 13px; margin: 8px 0; }

.m-stats-row {
  display: flex;
  gap: 10px;
  overflow-x: auto;
  padding-bottom: 8px;
  margin-bottom: 12px;
  -webkit-overflow-scrolling: touch;
}
.m-stats-row::-webkit-scrollbar {
  height: 4px;
}
.m-stats-row::-webkit-scrollbar-thumb {
  background: #cbd5e1;
  border-radius: 2px;
}
.m-stat-card {
  flex: 0 0 100px;
  background: #fff;
  border-radius: 12px;
  padding: 12px 10px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06);
  border: 2px solid transparent;
  box-sizing: border-box;
}
.m-stat-card.clickable {
  cursor: pointer;
}
.m-stat-card.clickable.is-selected {
  border-color: #0f766e;
  background: #e6f3f1;
}
.m-stat-val {
  font-size: 16px;
  font-weight: 700;
  color: #134e4a;
}
.m-stat-lbl {
  font-size: 11px;
  color: #8a93a6;
  margin-top: 4px;
}
</style>
