<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const loading = ref(false);
const error = ref('');
const bindings = ref([]);
const phonesMap = ref({});        // cloud_phone_id -> device status object
const groups = ref([]);           // {groupId, groupName}
const protocolAccounts = ref([]); // {id, mobile_no, gpo_code}

const keyword = ref('');
function fmtMobile(mobile) {
  if (!mobile) return '—';
  let str = String(mobile).trim().replace(/\s+/g, '');
  if (str.startsWith('+63')) str = str.slice(3);
  else if (str.startsWith('63') && str.length === 12) str = str.slice(2);
  else if (str.startsWith('0')) str = str.slice(1);
  return str;
}

const statusFilter = ref('');
const onlineFilter = ref('');

const busyId = ref(null);
const expandedId = ref(null);
const msg = ref('');
const rawDataText = ref('');
const rawDataId = ref(null);

// ---- edit form state ----
const editId = ref(null);
const showCreate = ref(false);
const form = ref({});

const STATUS_LABELS = computed(() => ({
  active: t('mDevices.statusActive'), disabled: t('mDevices.statusDisabled'),
  maintenance: t('mDevices.statusMaintenance'), error: t('mDevices.statusError'),
}));
const STATUS_OPTIONS = ['active', 'disabled', 'maintenance', 'error'];

function flash(t) { msg.value = t; setTimeout(() => { if (msg.value === t) msg.value = ''; }, 3500); }

function num(x) { return Number(x || 0).toLocaleString(); }

function fmtDate(s) {
  if (!s) return '—';
  const d = new Date(s);
  if (isNaN(d.getTime())) return String(s);
  const p = (n) => String(n).padStart(2, '0');
  return `${d.getFullYear()}-${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

// flexible extraction of array from a result envelope
function extractArray(res) {
  if (!res) return [];
  if (Array.isArray(res)) return res;
  for (const k of ['list', 'items', 'devices', 'data', 'records', 'result']) {
    if (Array.isArray(res[k])) return res[k];
  }
  // result.result nesting
  if (res.result) return extractArray(res.result);
  return [];
}

function deviceKey(dev) {
  return String(dev.id ?? dev.deviceId ?? dev.serialNo ?? dev.serial_no ?? dev.envId ?? dev.cloudPhoneId ?? dev.cloud_phone_id ?? '');
}

function buildPhonesMap(res) {
  const arr = extractArray(res);
  const map = {};
  for (const dev of arr) {
    const k = deviceKey(dev);
    if (k) map[k] = dev;
  }
  return map;
}

function extractGroups(res) {
  if (!res) return [];
  const raw = res.data || res.groupList || res.groups || res.list || (Array.isArray(res) ? res : []);
  const arr = Array.isArray(raw) ? raw : [];
  return arr.map((g) => ({
    groupId: String(g.groupId ?? g.id ?? ''),
    groupName: g.groupName ?? g.name ?? String(g.groupId ?? g.id ?? ''),
  }));
}

// device status code -> meaning
function deviceStatusInfo(b) {
  const dev = phonesMap.value[String(b.cloud_phone_id)];
  if (!dev) return { online: false, label: t('mDevices.offline'), code: null, raw: null };
  const code = dev.status ?? dev.statusCode ?? dev.state ?? dev.code;
  const n = Number(code);
  let online = false, label = t('mDevices.statusUnknown');
  switch (n) {
    case 0: online = true; label = t('mDevices.statusRunning'); break;
    case 1: online = true; label = t('mDevices.statusStarting'); break;
    case 2: online = false; label = t('mDevices.offline'); break;
    case 3: online = false; label = t('mDevices.statusExpired'); break;
    default:
      if (code === undefined || code === null) { label = t('mDevices.statusUnknown'); }
      else { label = String(code); }
  }
  return { online, label, code: n, raw: dev };
}

const filtered = computed(() => {
  const kw = keyword.value.trim().toLowerCase();
  return bindings.value.filter((b) => {
    if (statusFilter.value && b.status !== statusFilter.value) return false;
    if (onlineFilter.value) {
      const on = deviceStatusInfo(b).online;
      if (onlineFilter.value === 'online' && !on) return false;
      if (onlineFilter.value === 'offline' && on) return false;
    }
    if (kw) {
      const hay = [
        b.gpo_account_mobile, b.gpo_code, b.device_name, b.cloud_phone_id,
        b.group_name, b.remark, b.serial_no, b.provider, b.sim_phone,
      ].map((x) => String(x ?? '').toLowerCase()).join(' ');
      if (!hay.includes(kw)) return false;
    }
    return true;
  });
});

const stats = computed(() => {
  let online = 0, offline = 0;
  for (const b of bindings.value) {
    if (deviceStatusInfo(b).online) online++; else offline++;
  }
  return { total: bindings.value.length, online, offline };
});

async function load() {
  loading.value = true;
  error.value = '';
  try {
    const [list, devices] = await Promise.all([
      adminApi.getCloudPhoneBindings(),
      adminApi.getCloudPhoneDevices().catch(() => null),
    ]);
    bindings.value = Array.isArray(list) ? list : extractArray(list);
    phonesMap.value = buildPhonesMap(devices);
  } catch (e) {
    error.value = e.message || t('mDevices.loadFailed');
  } finally {
    loading.value = false;
  }
}

async function loadAux() {
  try { groups.value = extractGroups(await adminApi.getCloudPhoneGroups()); } catch { /* ignore */ }
  try {
    const pa = await adminApi.getProtocolAccounts({ status: 'active', channel: 'gpo' });
    protocolAccounts.value = Array.isArray(pa) ? pa : extractArray(pa);
  } catch { /* ignore */ }
}

function statusChipClass(s) {
  if (s === 'active') return 'chip chip--ok';
  if (s === 'disabled' || s === 'error') return 'chip chip--danger';
  if (s === 'maintenance') return 'chip chip--warn';
  return 'chip';
}

function toggleExpand(b) {
  expandedId.value = expandedId.value === b.id ? null : b.id;
}

// ---- actions ----
async function run(fn, okMsg) {
  if (busyId.value) return;
  busyId.value = true;
  msg.value = '';
  try {
    await fn();
    if (okMsg) flash(okMsg);
    await load();
  } catch (e) {
    alert(e.message || t('mDevices.actionFailed'));
  } finally {
    busyId.value = false;
  }
}

function syncFromProvider() {
  run(() => adminApi.syncCloudPhoneFromProvider({ page: 1, pageSize: 100 }), t('mDevices.syncedFromProvider'));
}
function refreshDevices() { load(); }

function syncParams(b) { run(() => adminApi.syncCloudPhoneDeviceParams(b.id), t('mDevices.syncedParams')); }
function fetchAndroid(b) {
  run(async () => {
    const r = await adminApi.fetchCloudPhoneAndroidId(b.id);
    flash('Android ID: ' + (r?.android_id || r?.error || '—'));
  });
}
async function fetchRaw(b) {
  if (busyId.value) return;
  busyId.value = true;
  try {
    const r = await adminApi.fetchCloudPhoneRawData(b.id);
    rawDataId.value = b.id;
    rawDataText.value = JSON.stringify(r, null, 2);
  } catch (e) {
    alert(e.message || t('mDevices.rawFailed'));
  } finally {
    busyId.value = false;
  }
}
function genProtocol(b) {
  if (!window.confirm(t('mDevices.confirmGenProtocol'))) return;
  run(async () => {
    const r = await adminApi.generateCloudPhoneProtocol(b.id);
    flash(r?.created ? t('mDevices.genCreated', { m: r.mobile_no || '' }) : t('mDevices.genLinked', { m: r.mobile_no || '' }));
  });
}
function toggleStatus(b) {
  const next = b.status === 'active' ? 'disabled' : 'active';
  run(() => adminApi.updateCloudPhoneStatus(b.id, next), t('mDevices.statusUpdatedTo', { label: STATUS_LABELS.value[next] || next }));
}
function switchDispatch(b) {
  const next = b.dispatch_mode === 'protocol' ? 'cloud_phone' : 'protocol';
  if (!window.confirm(t('mDevices.confirmSwitchDispatch', { mode: next === 'protocol' ? t('mDevices.protocol') : t('mDevices.cloudPhone') }))) return;
  run(() => adminApi.switchCloudPhoneDispatchMode(b.id, next), t('mDevices.dispatchSwitched'));
}
function clearSession(b) {
  if (!window.confirm(t('mDevices.confirmClearSession'))) return;
  run(() => adminApi.clearCloudPhoneGpoSession(b.id), t('mDevices.sessionCleared'));
}
function removeBinding(b) {
  if (!window.confirm(t('mDevices.confirmDelete', { id: b.id, name: b.device_name || b.cloud_phone_id }))) return;
  run(() => adminApi.deleteCloudPhoneBinding(b.id), t('mDevices.bindingDeleted'));
}

// device control (destructive => confirm)
function deviceControl(b, action, label) {
  const id = b.cloud_phone_id;
  if (!id) { alert(t('mDevices.missingCloudId')); return; }
  if (!window.confirm(t('mDevices.confirmDeviceControl', { label }))) return;
  run(() => adminApi.controlGeelarkDevice(id, action), t('mDevices.cmdDispatched', { label }));
}
function adbManage(b, action, label) {
  const id = b.cloud_phone_id;
  if (!id) { alert(t('mDevices.missingCloudId')); return; }
  run(async () => {
    const r = await adminApi.manageGeelarkAdb(id, action);
    if (action === 'get') flash('ADB: ' + JSON.stringify(r));
    else flash(t('mDevices.actionSucceeded', { label }));
  });
}
function appManage(b, action, label) {
  const id = b.cloud_phone_id;
  if (!id) { alert(t('mDevices.missingCloudId')); return; }
  if (!window.confirm(t('mDevices.confirmAppControl', { label }))) return;
  run(() => adminApi.manageGeelarkApp(id, action, {}), t('mDevices.cmdDispatched', { label }));
}

// ---- edit form ----
function openEdit(b) {
  editId.value = b.id;
  showCreate.value = true;
  form.value = {
    protocol_account_id: b.protocol_account_id ?? '',
    group_id: b.group_id ?? '',
    status: b.status || 'active',
    remark: b.remark || '',
    gpo_device_id: b.gpo_device_id || '',
    gpo_lat: b.gpo_lat ?? '',
    gpo_lng: b.gpo_lng ?? '',
    gpo_app_version: b.gpo_app_version || '',
  };
  window.scrollTo({ top: 0, behavior: 'smooth' });
}
function cancelEdit() {
  showCreate.value = false;
  editId.value = null;
  form.value = {};
}
function submitEdit() {
  if (!editId.value) return;
  const b = { ...form.value };
  if (b.protocol_account_id === '') delete b.protocol_account_id;
  else b.protocol_account_id = Number(b.protocol_account_id);
  run(async () => {
    await adminApi.updateCloudPhoneBinding(editId.value, b);
    cancelEdit();
    flash(t('mDevices.bindingUpdated'));
  });
}

function protocolLabel(pa) {
  return `${pa.mobile_no || pa.id}${pa.gpo_code ? ' / ' + pa.gpo_code : ''}`;
}

onMounted(() => { load(); loadAux(); });
</script>

<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mDevices.back') }}</button>
      <span class="m-top__title">{{ $t('mDevices.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- stats + global actions -->
      <div class="card">
        <div class="stats">
          <div class="stat"><b>{{ num(stats.total) }}</b><span>{{ $t('mDevices.statTotal') }}</span></div>
          <div class="stat"><b class="ok">{{ num(stats.online) }}</b><span>{{ $t('mDevices.online') }}</span></div>
          <div class="stat"><b class="off">{{ num(stats.offline) }}</b><span>{{ $t('mDevices.offline') }}</span></div>
        </div>
        <div class="row-btns">
          <button class="btn btn--primary" :disabled="loading || busyId" @click="refreshDevices">{{ $t('common.refresh') }}</button>
          <button class="btn btn--outline" :disabled="busyId" @click="syncFromProvider">{{ $t('mDevices.syncFromProvider') }}</button>
        </div>
        <p v-if="msg" class="flash">{{ msg }}</p>
      </div>

      <!-- filters -->
      <div class="card">
        <input class="inp" v-model="keyword" :placeholder="$t('mDevices.searchPlaceholder')" />
        <div class="filter-row">
          <select class="inp" v-model="statusFilter">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option v-for="s in STATUS_OPTIONS" :key="s" :value="s">{{ STATUS_LABELS[s] }}</option>
          </select>
          <select class="inp" v-model="onlineFilter">
            <option value="">{{ $t('mDevices.onlineAll') }}</option>
            <option value="online">{{ $t('mDevices.online') }}</option>
            <option value="offline">{{ $t('mDevices.offline') }}</option>
          </select>
        </div>
      </div>

      <!-- edit panel -->
      <div v-if="showCreate" class="card form-card">
        <div class="form-head">{{ $t('mDevices.editBinding', { id: editId }) }}</div>
        <label class="lbl">{{ $t('mDevices.fProtocolAccount') }}</label>
        <select class="inp" v-model="form.protocol_account_id">
          <option value="">{{ $t('mDevices.optNoLink') }}</option>
          <option v-for="pa in protocolAccounts" :key="pa.id" :value="pa.id">{{ protocolLabel(pa) }}</option>
        </select>
        <label class="lbl">{{ $t('mDevices.fGroup') }}</label>
        <select class="inp" v-model="form.group_id">
          <option value="">{{ $t('mDevices.optNoGroup') }}</option>
          <option v-for="g in groups" :key="g.groupId" :value="g.groupId">{{ g.groupName }}</option>
        </select>
        <label class="lbl">{{ $t('common.status') }}</label>
        <select class="inp" v-model="form.status">
          <option v-for="s in STATUS_OPTIONS" :key="s" :value="s">{{ STATUS_LABELS[s] }}</option>
        </select>
        <label class="lbl">{{ $t('common.notes') }}</label>
        <textarea class="inp ta" v-model="form.remark" rows="2" :placeholder="$t('mDevices.phRemark')"></textarea>
        <label class="lbl">GPO Device ID</label>
        <input class="inp" v-model="form.gpo_device_id" placeholder="gpo_device_id" />
        <div class="filter-row">
          <div style="flex:1">
            <label class="lbl">{{ $t('mDevices.fLat') }}</label>
            <input class="inp" v-model="form.gpo_lat" placeholder="lat" />
          </div>
          <div style="flex:1">
            <label class="lbl">{{ $t('mDevices.fLng') }}</label>
            <input class="inp" v-model="form.gpo_lng" placeholder="lng" />
          </div>
        </div>
        <label class="lbl">{{ $t('mDevices.fAppVersion') }}</label>
        <input class="inp" v-model="form.gpo_app_version" placeholder="gpo_app_version" />
        <div class="row-btns">
          <button class="btn btn--primary" :disabled="busyId" @click="submitEdit">{{ $t('common.save') }}</button>
          <button class="btn btn--outline" @click="cancelEdit">{{ $t('common.cancel') }}</button>
        </div>
      </div>

      <!-- raw diagnostic modal-ish -->
      <div v-if="rawDataId" class="card">
        <div class="form-head">{{ $t('mDevices.rawTitle', { id: rawDataId }) }}
          <button class="btn-x" @click="rawDataId = null; rawDataText = ''">×</button>
        </div>
        <pre class="raw">{{ rawDataText }}</pre>
      </div>

      <!-- states -->
      <p v-if="loading" class="muted center">{{ $t('common.loading') }}</p>
      <p v-else-if="error" class="err">{{ error }}</p>
      <p v-else-if="!filtered.length" class="muted center">{{ $t('common.noData') }}</p>

      <!-- list -->
      <div v-for="b in filtered" :key="b.id" class="card item">
        <div class="item-head" @click="toggleExpand(b)">
          <div class="item-title">
            <span class="dot" :class="deviceStatusInfo(b).online ? 'dot--on' : 'dot--off'"></span>
            {{ b.device_name || b.cloud_phone_id || $t('mDevices.bindingNo', { id: b.id }) }}
          </div>
          <span :class="deviceStatusInfo(b).online ? 'chip chip--ok' : 'chip chip--danger'">
            {{ deviceStatusInfo(b).label }}
          </span>
        </div>

        <div class="kv"><span>{{ $t('mDevices.kMobile') }}</span><b>{{ fmtMobile(b.gpo_account_mobile) }}</b></div>
        <div class="kv"><span>{{ $t('mDevices.kGpoCode') }}</span><b>{{ b.gpo_code || '—' }}</b></div>
        <div class="kv"><span>{{ $t('mDevices.kCloudId') }}</span><b>{{ b.cloud_phone_id || '—' }}</b></div>
        <div class="kv"><span>{{ $t('mDevices.kGroup') }}</span><b>{{ b.group_name || '—' }}</b></div>
        <div class="kv"><span>{{ $t('mDevices.kBindingStatus') }}</span>
          <span :class="statusChipClass(b.status)">{{ STATUS_LABELS[b.status] || b.status || '—' }}</span>
        </div>
        <div class="kv"><span>{{ $t('mDevices.kDispatchMode') }}</span>
          <span class="chip" style="background:#f3e8ff;color:#6b21a8;font-weight:600">{{ $t('mDevices.protocol') }}</span>
        </div>
        <div class="kv"><span>{{ $t('mDevices.kLastSync') }}</span><b>{{ fmtDate(b.last_sync_at) }}</b></div>
        <div class="kv"><span>{{ $t('mDevices.kSession') }}</span><b>{{ fmtDate(b.gpo_session_at) }}</b></div>
        <div v-if="b.remark" class="kv"><span>{{ $t('common.notes') }}</span><b>{{ b.remark }}</b></div>

        <div v-if="expandedId === b.id" class="detail">
          <div class="kv"><span>{{ $t('mDevices.kVendorBrand') }}</span><b>{{ b.provider || '—' }} / {{ b.device_brand || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kModel') }}</span><b>{{ b.device_model || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kOs') }}</span><b>{{ b.os_version || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kSerial') }}</span><b>{{ b.serial_no || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kSimPhone') }}</span><b>{{ b.sim_phone || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kBusinessType') }}</span><b>{{ b.business_type || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kCountryTz') }}</span><b>{{ b.country_name || '—' }} / {{ b.time_zone || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kProxy') }}</span><b>{{ b.proxy_host ? (b.proxy_host + ':' + (b.proxy_port || '')) : '—' }}</b></div>
          <div class="kv"><span>GPO Device ID</span><b>{{ b.gpo_device_id || '—' }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kLocation') }}</span><b>{{ (b.gpo_lat ?? '—') + ', ' + (b.gpo_lng ?? '—') }}</b></div>
          <div class="kv"><span>{{ $t('mDevices.kAppVersion') }}</span><b>{{ b.gpo_app_version || '—' }}</b></div>

          <div class="actions">
            <button class="btn btn--outline sm" :disabled="busyId" @click="openEdit(b)">{{ $t('common.edit') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="toggleStatus(b)">
              {{ b.status === 'active' ? $t('mDevices.disable') : $t('mDevices.enable') }}
            </button>

            <button class="btn btn--outline sm" :disabled="busyId" @click="syncParams(b)">{{ $t('mDevices.actSyncParams') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="fetchAndroid(b)">Android ID</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="genProtocol(b)">{{ $t('mDevices.actGenProtocol') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="clearSession(b)">{{ $t('mDevices.actClearSession') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="fetchRaw(b)">{{ $t('mDevices.actRawData') }}</button>
          </div>

          <div class="actions">
            <button class="btn btn--outline sm" :disabled="busyId" @click="deviceControl(b, 'start', $t('mDevices.ctrlStart'))">{{ $t('mDevices.ctrlStart') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="deviceControl(b, 'restart', $t('mDevices.ctrlRestart'))">{{ $t('mDevices.ctrlRestart') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="deviceControl(b, 'shutdown', $t('mDevices.ctrlShutdown'))">{{ $t('mDevices.ctrlShutdown') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="adbManage(b, 'enable', $t('mDevices.adbEnableLabel'))">{{ $t('mDevices.actAdbEnable') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="adbManage(b, 'disable', $t('mDevices.adbDisableLabel'))">{{ $t('mDevices.actAdbDisable') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="adbManage(b, 'get', $t('mDevices.adbGetLabel'))">{{ $t('mDevices.actAdbInfo') }}</button>
            <button class="btn btn--outline sm" :disabled="busyId" @click="appManage(b, 'launch', $t('mDevices.appLaunch'))">{{ $t('mDevices.appLaunch') }}</button>
            <button class="btn btn--danger sm" :disabled="busyId" @click="removeBinding(b)">{{ $t('common.delete') }}</button>
          </div>
        </div>

        <button class="more" @click="toggleExpand(b)">
          {{ expandedId === b.id ? $t('mDevices.collapse') : $t('mDevices.expand') }}
        </button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { background: #0f766e; color: #fff; display: flex; align-items: center; height: 48px; padding: 0 8px; position: sticky; top: 0; z-index: 10; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 10px; }
.m-top__title { font-size: 16px; font-weight: 600; }
.m-top__spacer { flex: 1; }
.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }

.stats { display: flex; gap: 8px; margin-bottom: 10px; }
.stat { flex: 1; text-align: center; background: #f4f7f6; border-radius: 10px; padding: 8px 4px; }
.stat b { display: block; font-size: 20px; color: #134e4a; }
.stat b.ok { color: #0e8a63; }
.stat b.off { color: #e64340; }
.stat span { font-size: 12px; color: #8a93a6; }

.row-btns { display: flex; gap: 8px; }
.filter-row { display: flex; gap: 8px; margin-top: 8px; }

.inp { width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; color: #134e4a; }
.inp:focus { outline: none; border-color: #0f766e; }
.ta { height: auto; padding: 10px 12px; }

.lbl { display: block; font-size: 13px; color: #5a6478; margin: 10px 0 4px; }
.form-card .form-head, .form-head { font-size: 15px; font-weight: 600; color: #134e4a; margin-bottom: 4px; display: flex; justify-content: space-between; align-items: center; }
.btn-x { background: none; border: none; font-size: 22px; color: #8a93a6; line-height: 1; }

.btn { flex: 1; height: 44px; border-radius: 10px; font-size: 15px; border: 1px solid transparent; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--outline { background: #fff; color: #0f766e; border: 1px solid #0f766e; }
.btn--danger { background: #e64340; color: #fff; }
.btn:disabled { opacity: .5; }
.btn.sm { flex: 0 0 auto; height: 34px; padding: 0 12px; font-size: 13px; }

.flash { margin: 10px 0 0; color: #0e8a63; font-size: 13px; }
.err { color: #e64340; font-size: 14px; }
.muted { color: #8a93a6; }
.center { text-align: center; padding: 20px 0; }

.item-head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px; }
.item-title { font-size: 15px; font-weight: 600; color: #134e4a; display: flex; align-items: center; gap: 6px; }
.dot { width: 9px; height: 9px; border-radius: 50%; display: inline-block; }
.dot--on { background: #0e8a63; }
.dot--off { background: #c4ccd6; }

.kv { display: flex; justify-content: space-between; align-items: center; font-size: 13px; padding: 3px 0; gap: 10px; }
.kv span { color: #5a6478; flex: 0 0 auto; }
.kv b { color: #134e4a; font-weight: 500; text-align: right; word-break: break-all; }

.detail { margin-top: 8px; padding-top: 8px; border-top: 1px dashed #e2e7ee; }
.actions { display: flex; flex-wrap: wrap; gap: 6px; margin-top: 10px; }

.more { width: 100%; margin-top: 10px; background: #f4f7f6; border: none; border-radius: 8px; height: 34px; color: #0f766e; font-size: 13px; }

.chip { background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; border-radius: 999px; }
.chip--ok { background: #e6f7f0; color: #0e8a63; }
.chip--danger { background: #fdeaea; color: #e64340; }
.chip--warn { background: #fff4e5; color: #d98300; }

.raw { background: #0b1f1d; color: #c9f0e8; font-size: 11px; padding: 10px; border-radius: 8px; overflow-x: auto; max-height: 360px; white-space: pre-wrap; word-break: break-all; }
</style>
