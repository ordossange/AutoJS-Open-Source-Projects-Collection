<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mIpProxies.back') }}</button>
      <span class="m-top__title">{{ $t('mIpProxies.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Summary -->
      <div class="card summary">
        <div class="summary__item">
          <div class="summary__num">{{ list.length }}</div>
          <div class="summary__label">{{ $t('mIpProxies.sumTotal') }}</div>
        </div>
        <div class="summary__item">
          <div class="summary__num ok">{{ activeCount }}</div>
          <div class="summary__label">{{ $t('mIpProxies.active') }}</div>
        </div>
        <div class="summary__item">
          <div class="summary__num warn">{{ onlineCount }}</div>
          <div class="summary__label">{{ $t('mIpProxies.online') }}</div>
        </div>
        <div class="summary__item">
          <div class="summary__num danger">{{ usedCount }}</div>
          <div class="summary__label">{{ $t('mIpProxies.bound') }}</div>
        </div>
      </div>

      <!-- Toolbar -->
      <div class="card">
        <div class="field">
          <input class="inp" v-model="keyword" :placeholder="$t('mIpProxies.searchPlaceholder')" />
        </div>
        <div class="row">
          <select class="inp" v-model="status" @change="fetchList">
            <option value="">{{ $t('common.allStatus') }}</option>
            <option value="active">{{ $t('mIpProxies.active') }}</option>
            <option value="inactive">{{ $t('mIpProxies.inactive') }}</option>
          </select>
          <button class="btn btn--outline" @click="fetchList">{{ $t('common.refresh') }}</button>
        </div>
        <div class="row">
          <button class="btn btn--primary" @click="openCreate">{{ $t('mIpProxies.createBtn') }}</button>
          <button class="btn btn--outline" @click="toggleImport">{{ $t('mIpProxies.bulkImport') }}</button>
        </div>
        <div class="row">
          <button class="btn btn--outline" @click="toggleSelectMode">{{ selectMode ? $t('mIpProxies.exitSelect') : $t('mIpProxies.selectMode') }}</button>
        </div>
      </div>

      <!-- Bulk import panel -->
      <div v-if="showImport" class="card">
        <div class="form__title">{{ $t('mIpProxies.bulkImport') }}</div>
        <div class="field">
          <label class="lbl">{{ $t('mIpProxies.importLinesLabel') }}</label>
          <textarea class="inp inp--area" v-model="importLines" rows="5" placeholder="1.2.3.4:8080&#10;5.6.7.8:1080:user:pass"></textarea>
        </div>
        <div class="row">
          <select class="inp" v-model="importType">
            <option value="http">http</option>
            <option value="https">https</option>
            <option value="socks5">socks5</option>
          </select>
          <input class="inp" v-model="importRegion" :placeholder="$t('mIpProxies.phRegionOptional')" />
        </div>
        <div class="row">
          <button class="btn btn--primary" :disabled="saving" @click="onBulkImport">{{ saving ? $t('mIpProxies.importing') : $t('mIpProxies.importBtn') }}</button>
          <button class="btn btn--outline" @click="toggleImport">{{ $t('common.cancel') }}</button>
        </div>
      </div>

      <!-- Bulk edit bar -->
      <div v-if="selectMode" class="card">
        <div class="form__title">{{ $t('mIpProxies.selectedN', { n: selectedIds.length }) }}</div>
        <div class="row">
          <select class="inp" v-model="bulkType">
            <option value="">{{ $t('mIpProxies.typeUnchanged') }}</option>
            <option value="http">http</option>
            <option value="https">https</option>
            <option value="socks5">socks5</option>
          </select>
          <select class="inp" v-model="bulkStatus">
            <option value="">{{ $t('mIpProxies.statusUnchanged') }}</option>
            <option value="active">{{ $t('mIpProxies.active') }}</option>
            <option value="inactive">{{ $t('mIpProxies.inactive') }}</option>
          </select>
        </div>
        <div class="field">
          <input class="inp" v-model="bulkRegion" :placeholder="$t('mIpProxies.phRegionUnchanged')" />
        </div>
        <div class="row">
          <button class="btn btn--primary" :disabled="!selectedIds.length || saving" @click="onBulkEdit">{{ $t('mIpProxies.bulkEdit') }}</button>
          <button class="btn btn--danger" :disabled="!selectedIds.length || saving" @click="onBulkDelete">{{ $t('mIpProxies.bulkDelete') }}</button>
        </div>
      </div>

      <!-- Create / Edit form -->
      <div v-if="showForm" class="card">
        <div class="form__title">{{ editing ? $t('mIpProxies.editTitle') : $t('mIpProxies.createTitle') }}</div>
        <div class="field">
          <label class="lbl">{{ $t('mIpProxies.fLabel') }}</label>
          <input class="inp" v-model="form.label" :placeholder="$t('mIpProxies.phLabel')" />
        </div>
        <div class="row">
          <input class="inp" v-model="form.host" :placeholder="$t('mIpProxies.phHost')" />
          <input class="inp" v-model="form.port" :placeholder="$t('mIpProxies.phPort')" inputmode="numeric" />
        </div>
        <div class="row">
          <select class="inp" v-model="form.proxy_type">
            <option value="http">http</option>
            <option value="https">https</option>
            <option value="socks5">socks5</option>
          </select>
          <select class="inp" v-model="form.status">
            <option value="active">{{ $t('mIpProxies.active') }}</option>
            <option value="inactive">{{ $t('mIpProxies.inactive') }}</option>
          </select>
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mIpProxies.fRegionOptional') }}</label>
          <input class="inp" v-model="form.region" :placeholder="$t('mIpProxies.phRegion')" />
        </div>
        <div class="row">
          <input class="inp" v-model="form.username" :placeholder="$t('mIpProxies.phUsername')" />
          <input class="inp" v-model="form.password" :placeholder="editing ? $t('mIpProxies.phPasswordEdit') : $t('mIpProxies.phPasswordNew')" />
        </div>
        <div class="field">
          <label class="lbl">{{ $t('mIpProxies.fNotesOptional') }}</label>
          <textarea class="inp inp--area" v-model="form.notes" rows="2" :placeholder="$t('mIpProxies.phNotes')"></textarea>
        </div>
        <div v-if="formError" class="errline">{{ formError }}</div>
        <div class="row">
          <button class="btn btn--primary" :disabled="saving" @click="onSave">{{ saving ? $t('common.saving') : $t('common.save') }}</button>
          <button class="btn btn--outline" @click="closeForm">{{ $t('common.cancel') }}</button>
        </div>
      </div>

      <!-- States -->
      <div v-if="loading && list.length === 0" class="muted center">{{ $t('common.loading') }}</div>
      <div v-if="error" class="errline">{{ error }}</div>
      <div v-if="!loading && !error && filtered.length === 0" class="muted center">{{ $t('common.noData') }}</div>

      <!-- List -->
      <div v-for="item in filtered" :key="item.id" class="card item" :class="{ sel: selectMode && selectedIds.includes(item.id) }">
        <div class="item__head" @click="selectMode && toggleSelect(item.id)">
          <label v-if="selectMode" class="chkwrap" @click.stop>
            <input type="checkbox" :checked="selectedIds.includes(item.id)" @change="toggleSelect(item.id)" />
          </label>
          <div class="item__title">{{ item.label || $t('mIpProxies.unnamed') }}</div>
          <span class="chip" :class="statusClass(item.status)">{{ statusLabel(item.status) }}</span>
        </div>
        <div class="item__addr">{{ item.host }}:{{ item.port }}</div>

        <div class="item__meta">
          <span class="chip">{{ item.proxy_type || '—' }}</span>
          <span class="chip" v-if="item.region">{{ item.region }}</span>
          <span class="chip" :class="healthClass(item.last_check_ok)">{{ healthLabel(item.last_check_ok) }}</span>
          <span class="chip" :class="item.is_used ? 'danger' : 'success'">{{ item.is_used ? $t('mIpProxies.bound') : $t('mIpProxies.idle') }}</span>
        </div>

        <div class="item__rows">
          <div class="kvrow"><span class="k">{{ $t('mIpProxies.lastCheck') }}</span><span class="v">{{ fmtDate(item.last_checked_at) }}</span></div>
        </div>

        <div class="item__actions">
          <button class="btn btn--outline sm" :disabled="testingId === item.id" @click="onTest(item)">{{ testingId === item.id ? $t('mIpProxies.testing') : $t('mIpProxies.testBtn') }}</button>
          <button class="btn btn--primary sm" @click="openEdit(item)">{{ $t('common.edit') }}</button>
          <button class="btn btn--danger sm" @click="onDelete(item)">{{ $t('common.delete') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';

const router = useRouter();
const { t } = useI18n();

const list = ref([]);
const loading = ref(false);
const error = ref('');
const saving = ref(false);
const testingId = ref(null);

const keyword = ref('');
const status = ref('');

const showForm = ref(false);
const editing = ref(null);
const formError = ref('');
const form = ref(blankForm());

const showImport = ref(false);
const importLines = ref('');
const importType = ref('http');
const importRegion = ref('');

const selectMode = ref(false);
const selectedIds = ref([]);
const bulkType = ref('');
const bulkStatus = ref('');
const bulkRegion = ref('');

const activeCount = computed(() => list.value.filter(i => i.status === 'active').length);
const onlineCount = computed(() => list.value.filter(i => i.last_check_ok === 1 || i.last_check_ok === true).length);
const usedCount = computed(() => list.value.filter(i => i.is_used).length);

const filtered = computed(() => {
  const kw = keyword.value.trim().toLowerCase();
  if (!kw) return list.value;
  return list.value.filter(i =>
    (i.label || '').toLowerCase().includes(kw) ||
    (i.host || '').toLowerCase().includes(kw) ||
    (i.region || '').toLowerCase().includes(kw)
  );
});

function blankForm() {
  return { label: '', host: '', port: '', proxy_type: 'http', status: 'active', region: '', username: '', password: '', notes: '' };
}

function statusLabel(s) {
  if (s === 'active') return t('mIpProxies.active');
  if (s === 'inactive') return t('mIpProxies.inactive');
  return s || t('mIpProxies.unknown');
}
function statusClass(s) {
  if (s === 'active') return 'success';
  if (s === 'inactive') return 'danger';
  return 'warn';
}
function healthLabel(v) {
  if (v === 1 || v === true) return t('mIpProxies.online');
  if (v === 0 || v === false) return t('mIpProxies.offline');
  return t('mIpProxies.untested');
}
function healthClass(v) {
  if (v === 1 || v === true) return 'success';
  if (v === 0 || v === false) return 'danger';
  return 'warn';
}
function fmtDate(s) {
  if (!s) return '—';
  const d = new Date(s);
  if (isNaN(d.getTime())) return '—';
  const pad = n => String(n).padStart(2, '0');
  return `${pad(d.getMonth() + 1)}-${pad(d.getDate())} ${pad(d.getHours())}:${pad(d.getMinutes())}`;
}

async function fetchList() {
  loading.value = true;
  error.value = '';
  try {
    const q = {};
    if (status.value) q.status = status.value;
    const res = await adminApi.getIpProxies(q);
    list.value = Array.isArray(res) ? res : (res?.list || []);
  } catch (e) {
    error.value = e?.message || t('mIpProxies.loadFailed');
  } finally {
    loading.value = false;
  }
}

function openCreate() {
  editing.value = null;
  formError.value = '';
  form.value = blankForm();
  showForm.value = true;
}
function openEdit(item) {
  editing.value = item;
  formError.value = '';
  form.value = {
    label: item.label || '',
    host: item.host || '',
    port: item.port != null ? String(item.port) : '',
    proxy_type: item.proxy_type || 'http',
    status: item.status || 'active',
    region: item.region || '',
    username: item.username || '',
    password: '',
    notes: item.notes || '',
  };
  showForm.value = true;
}
function closeForm() {
  showForm.value = false;
  editing.value = null;
}

function buildPayload() {
  const f = form.value;
  const payload = {
    label: f.label.trim(),
    host: f.host.trim(),
    port: f.port ? Number(f.port) : null,
    proxy_type: f.proxy_type,
    status: f.status,
    username: f.username.trim() || null,
    region: f.region.trim() || null,
    notes: f.notes.trim() || null,
  };
  if (f.password) payload.password = f.password;
  else if (!editing.value) payload.password = '';
  return payload;
}

async function onSave() {
  formError.value = '';
  if (!form.value.label.trim()) { formError.value = t('mIpProxies.errLabel'); return; }
  if (!form.value.host.trim()) { formError.value = t('mIpProxies.errHost'); return; }
  if (!form.value.port || isNaN(Number(form.value.port))) { formError.value = t('mIpProxies.errPort'); return; }
  saving.value = true;
  try {
    const payload = buildPayload();
    if (editing.value) await adminApi.updateIpProxy(editing.value.id, payload);
    else await adminApi.createIpProxy(payload);
    closeForm();
    await fetchList();
  } catch (e) {
    formError.value = e?.message || t('mIpProxies.saveFailed');
  } finally {
    saving.value = false;
  }
}

async function onTest(item) {
  testingId.value = item.id;
  try {
    const res = await adminApi.testIpProxy(item.id);
    alert(res?.ok ? t('mIpProxies.testOk') : t('mIpProxies.testFail'));
    await fetchList();
  } catch (e) {
    alert(e?.message || t('mIpProxies.testFailed'));
  } finally {
    testingId.value = null;
  }
}

async function onDelete(item) {
  if (!window.confirm(t('mIpProxies.confirmDelete', { label: item.label || item.host }))) return;
  try {
    await adminApi.deleteIpProxy(item.id);
    await fetchList();
  } catch (e) {
    alert(e?.message || t('mIpProxies.deleteFailed'));
  }
}

function toggleImport() {
  showImport.value = !showImport.value;
  if (showImport.value) { importLines.value = ''; importType.value = 'http'; importRegion.value = ''; }
}
async function onBulkImport() {
  const lines = importLines.value.split('\n').map(s => s.trim()).filter(Boolean);
  if (!lines.length) { alert(t('mIpProxies.errAtLeastOneLine')); return; }
  saving.value = true;
  try {
    const body = { lines, proxy_type: importType.value };
    body.region = importRegion.value.trim() || null;
    const res = await adminApi.bulkImportIpProxies(body);
    let msg = t('mIpProxies.importResult', { imported: res?.imported ?? 0, failed: res?.failed ?? 0 });
    if (res?.errors?.length) msg += '\n' + res.errors.join('\n');
    alert(msg);
    showImport.value = false;
    await fetchList();
  } catch (e) {
    alert(e?.message || t('mIpProxies.importFailed'));
  } finally {
    saving.value = false;
  }
}

function toggleSelectMode() {
  selectMode.value = !selectMode.value;
  selectedIds.value = [];
  bulkType.value = ''; bulkStatus.value = ''; bulkRegion.value = '';
}
function toggleSelect(id) {
  const i = selectedIds.value.indexOf(id);
  if (i === -1) selectedIds.value.push(id);
  else selectedIds.value.splice(i, 1);
}
async function onBulkEdit() {
  if (!selectedIds.value.length) return;
  const patch = {};
  if (bulkType.value) patch.proxy_type = bulkType.value;
  if (bulkStatus.value) patch.status = bulkStatus.value;
  if (bulkRegion.value.trim()) patch.region = bulkRegion.value.trim();
  if (!Object.keys(patch).length) { alert(t('mIpProxies.errSelectField')); return; }
  saving.value = true;
  try {
    const res = await adminApi.bulkEditIpProxies(selectedIds.value.slice(), patch);
    alert(t('mIpProxies.updatedN', { n: res?.updated ?? 0 }));
    toggleSelectMode();
    await fetchList();
  } catch (e) {
    alert(e?.message || t('mIpProxies.bulkEditFailed'));
  } finally {
    saving.value = false;
  }
}
async function onBulkDelete() {
  if (!selectedIds.value.length) return;
  if (!window.confirm(t('mIpProxies.confirmBulkDelete', { n: selectedIds.value.length }))) return;
  saving.value = true;
  try {
    const res = await adminApi.bulkDeleteIpProxies({ ids: selectedIds.value.slice() });
    alert(t('mIpProxies.deletedN', { n: res?.deleted ?? 0 }));
    toggleSelectMode();
    await fetchList();
  } catch (e) {
    alert(e?.message || t('mIpProxies.bulkDeleteFailed'));
  } finally {
    saving.value = false;
  }
}

onMounted(fetchList);
</script>

<style scoped>
.m-page { background: #f4f7f6; min-height: 100dvh; display: flex; flex-direction: column; }
.m-top { display: flex; align-items: center; background: #0f766e; color: #fff; height: 50px; padding: 0 8px; }
.m-top__back { background: none; border: none; color: #fff; font-size: 16px; padding: 6px 8px; }
.m-top__title { flex: 1; text-align: center; font-size: 17px; font-weight: 600; }
.m-top__spacer { width: 56px; }

.m-body { flex: 1; padding: 14px; overflow-y: auto; }

.card { background: #fff; border-radius: 14px; padding: 14px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06); }

.summary { display: flex; justify-content: space-between; text-align: center; }
.summary__item { flex: 1; }
.summary__num { font-size: 20px; font-weight: 700; color: #134e4a; }
.summary__num.ok { color: #0e8a63; }
.summary__num.danger { color: #e64340; }
.summary__num.warn { color: #d98300; }
.summary__label { font-size: 12px; color: #8a93a6; margin-top: 2px; }

.form__title { font-size: 15px; font-weight: 600; color: #134e4a; margin-bottom: 10px; }
.field { margin-bottom: 10px; }
.lbl { display: block; font-size: 13px; color: #5a6478; margin-bottom: 5px; }
.row { display: flex; gap: 10px; margin-bottom: 10px; }
.row:last-child { margin-bottom: 0; }
.row .inp, .row .btn { flex: 1; }
.inp { width: 100%; height: 44px; border: 1px solid #d8dce6; border-radius: 10px; padding: 0 12px; font-size: 16px; box-sizing: border-box; background: #fff; color: #134e4a; }
.inp--area { height: auto; padding: 10px 12px; resize: vertical; font-family: inherit; }
.inp:focus { outline: none; border-color: #0f766e; }

.btn { height: 44px; border-radius: 10px; font-size: 15px; border: 1px solid transparent; background: #fff; }
.btn--primary { background: #0f766e; color: #fff; }
.btn--outline { border-color: #0f766e; color: #0f766e; background: #fff; }
.btn--danger { background: #e64340; color: #fff; }
.btn:disabled { opacity: 0.6; }
.btn.sm { height: 36px; padding: 0 14px; font-size: 13px; flex: 1; }

.muted { color: #8a93a6; font-size: 14px; }
.center { text-align: center; padding: 16px 0; }
.errline { color: #e64340; font-size: 14px; padding: 10px 0; text-align: center; }

.item.sel { border: 1px solid #0f766e; }
.item__head { display: flex; align-items: center; gap: 8px; }
.chkwrap { display: flex; align-items: center; }
.chkwrap input { width: 18px; height: 18px; }
.item__title { flex: 1; font-size: 16px; font-weight: 600; color: #134e4a; }
.item__addr { font-size: 14px; color: #5a6478; margin-top: 2px; word-break: break-all; }
.item__meta { display: flex; flex-wrap: wrap; align-items: center; gap: 8px; margin-top: 8px; }
.item__rows { margin-top: 10px; }
.kvrow { display: flex; justify-content: space-between; font-size: 13px; padding: 3px 0; }
.kvrow .k { color: #8a93a6; }
.kvrow .v { color: #5a6478; word-break: break-all; text-align: right; }

.item__actions { display: flex; gap: 10px; margin-top: 12px; }

.chip { display: inline-block; border-radius: 999px; background: #e6f3f1; color: #0f766e; font-size: 12px; padding: 2px 8px; }
.chip.success { background: #e6f7f0; color: #0e8a63; }
.chip.danger { background: #fdeaea; color: #e64340; }
.chip.warn { background: #fff4e5; color: #d98300; }
</style>
