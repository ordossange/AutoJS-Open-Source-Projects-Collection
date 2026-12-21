<template>
  <div class="stack">

    <!-- ══ Stats ══ -->
    <div class="stat-cards">
      <div class="stat-card"><div class="stat-value">{{ stats.total }}</div><div class="stat-label">{{ $t('devices.total') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#16a34a">{{ stats.active }}</div><div class="stat-label">{{ $t('common.active') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#64748b">{{ stats.disabled }}</div><div class="stat-label">{{ $t('common.disabled') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#d97706">{{ stats.maintenance }}</div><div class="stat-label">{{ $t('devices.maintenance') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#dc2626">{{ stats.error }}</div><div class="stat-label">{{ $t('devices.error') }}</div></div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar" style="display:flex;gap:10px;align-items:center;flex-wrap:wrap">
      <LoadingButton class="primary" :loading="syncing" @click="syncBindings">{{ $t('devices.syncFromGeeLark') }}</LoadingButton>
      <button @click="loadBindings">{{ $t('common.refresh') }}</button>
      <input v-model.trim="filters.keyword" :placeholder="$t('devices.searchPlaceholder')" style="max-width:180px" @keyup.enter="applyFilters" />
      <select v-model="filters.status" style="max-width:140px">
        <option value="">{{ $t('devices.allBinding') }}</option>
        <option value="active">{{ $t('common.active') }}</option>
        <option value="disabled">{{ $t('common.disabled') }}</option>
        <option value="maintenance">{{ $t('devices.maintenance') }}</option>
        <option value="error">{{ $t('devices.error') }}</option>
      </select>
      <input v-model.trim="filters.group_name" :placeholder="$t('devices.group')" style="max-width:130px" />
      <button @click="applyFilters">{{ $t('common.filter') }}</button>
    </div>

    <!-- ══ Bindings Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('devices.device') }}</th>
            <th>{{ $t('devices.group') }}</th>
            <th>{{ $t('devices.gpoAccount') }}</th>
            <th>{{ $t('devices.protocol') }}</th>
            <th>{{ $t('devices.dispatch') }}</th>
            <th>{{ $t('devices.dailyTxCount') }}</th>
            <th>{{ $t('devices.dailyTxAmount') }}</th>
            <th>{{ $t('devices.dailyLimitHeader') }}</th>
            <th>{{ $t('devices.remainingLimitHeader') }}</th>
            <th>{{ $t('devices.txCountLimit') }}</th>
            <th>{{ $t('devices.onlineHours') }}</th>
            <th>{{ $t('devices.binding') }}</th>
            <th>{{ $t('common.remark') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!filtered.length">
            <td colspan="14" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('devices.noDevicesFound') }}</td>
          </tr>
          <tr v-for="b in filtered" :key="b.id">
            <td>{{ b.device_name || '-' }}</td>
            <td>{{ b.group_name || b.group_id || '-' }}</td>
            <td>{{ b.gpo_code || b.sim_phone || '-' }}</td>
            <td>
              <span v-if="b.gpo_device_id" style="color:#16a34a;font-weight:600" :title="`deviceId: ${b.gpo_device_id}`">{{ $t('devices.protocolReady') }}</span>
              <span v-else style="color:#94a3b8">{{ $t('devices.notConfiguredGeelark').split(' —')[0] }}</span>
            </td>
            <td>
              <span v-if="b.gpo_device_id" style="font-size:12px;background:#f3e8ff;color:#6b21a8;padding:4px 10px;border-radius:6px;font-weight:600">
                {{ $t('devices.protocolMode') }}
              </span>
              <span v-else style="color:#cbd5e1;font-size:11px">—</span>
            </td>
            <td>{{ b.today_count || 0 }}</td>
            <td>{{ b.today_amount ? Number(b.today_amount).toFixed(2) : '0.00' }}</td>
            <td>{{ b.daily_amount_limit != null ? Number(b.daily_amount_limit).toFixed(2) : '-' }}</td>
            <td>{{ remainingLimit(b) }}</td>
            <td>{{ b.daily_count_limit != null ? b.daily_count_limit : '-' }}</td>
            <td>{{ b.online_hours_limit != null ? b.online_hours_limit : '-' }}</td>
            <td>
              <div style="display:flex;align-items:center;gap:6px;white-space:nowrap">
                <label class="toggle-switch">
                  <input type="checkbox" :checked="b.status === 'active'" @change="toggleStatus(b)" />
                  <span class="toggle-slider"></span>
                </label>
              </div>
            </td>
            <td>{{ b.remark || '-' }}</td>
            <td>
              <div style="display:flex;gap:5px;align-items:center">
                <!-- 编辑 -->
                <button class="icon-btn" :title="$t('devices.editInfo')" @click="startEdit(b)">
                  <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"/><path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"/></svg>
                </button>
                <!-- 更多 -->
                <button class="icon-btn" :title="$t('devices.moreActions')" @click.stop="openMenu($event, b)">
                  <svg xmlns="http://www.w3.org/2000/svg" width="15" height="15" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="5" r="1"/><circle cx="12" cy="12" r="1"/><circle cx="12" cy="19" r="1"/></svg>
                </button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

  <!-- Global action dropdown (Teleport avoids overflow:auto clipping) -->
  <Teleport to="body">
    <template v-if="menuBinding">
      <div style="position:fixed;inset:0;z-index:9998" @click="closeMenu" @contextmenu.prevent="closeMenu" />
      <div class="dropdown-menu" :style="{ position:'fixed', top: menuPos.top+'px', right: menuPos.right+'px', zIndex:9999 }">
        <div class="dropdown-item" @click="generateProtocolAccount(menuBinding); closeMenu()">{{ $t('devices.generateProtocolAccount') }}</div>

        <div v-if="menuBinding.gpo_session_at" class="dropdown-item" @click="clearSessionForBinding(menuBinding); closeMenu()">{{ $t('devices.clearSession') }}</div>
        <div class="dropdown-sep"></div>
        <div class="dropdown-item danger" @click="deleteBinding(menuBinding); closeMenu()">{{ $t('devices.deleteDevice') }}</div>
      </div>
    </template>
  </Teleport>

    <!-- ══ Edit Modal ══ -->
    <div v-if="editForm.id" class="modal-overlay" @click.self="editForm.id = null">
      <div class="modal">
        <h3>{{ $t('devices.editBindingTitle', { code: editForm.device_name || editForm.id }) }}</h3>
        <form class="form-grid" style="margin-top:14px" @submit.prevent="saveBinding">
          <label>{{ $t('devices.nameLabel') }}<input v-model.trim="editForm.device_name" /></label>
          <label>{{ $t('devices.gpoCodeLabel') }}<input v-model.trim="editForm.gpo_code" placeholder="e.g. 2037" /></label>
          <label>{{ $t('devices.groupLabel') }}
            <select v-model="editForm.group_id">
              <option value="">{{ $t('devices.noneGroup') }}</option>
              <option v-for="g in groups" :key="g.groupId || g.id" :value="String(g.groupId || g.id)">
                {{ g.groupName || g.name }}
              </option>
            </select>
          </label>
          <label>{{ $t('devices.statusLabel') }}
            <select v-model="editForm.status">
              <option value="active">{{ $t('common.active') }}</option>
              <option value="disabled">{{ $t('common.disabled') }}</option>
              <option value="maintenance">{{ $t('devices.maintenance') }}</option>
              <option value="error">{{ $t('devices.error') }}</option>
            </select>
          </label>
          <label>{{ $t('devices.dailyAmountLimitLabel') }}<input v-model.number="editForm.daily_amount_limit" type="number" min="0" step="0.01" placeholder="e.g. 50000" /></label>
          <label>{{ $t('devices.dailyCountLimitLabel') }}<input v-model.number="editForm.daily_count_limit" type="number" min="0" step="1" placeholder="e.g. 100" /></label>
          <label>{{ $t('devices.onlineHoursLimitLabel') }}<input v-model.number="editForm.online_hours_limit" type="number" min="0" step="1" placeholder="e.g. 12" /></label>
          <label class="wide">{{ $t('devices.remarkLabel') }}<input v-model.trim="editForm.remark" /></label>



          <div class="wide" style="border-top:1px solid #e2e8f0;padding-top:12px;margin-top:4px">
            <div style="font-size:12px;font-weight:600;color:#64748b;margin-bottom:8px;text-transform:uppercase;letter-spacing:.05em">
              {{ $t('devices.gpoProtocolParams') }}
              <span v-if="editForm.gpo_device_id" style="color:#16a34a;font-weight:400;text-transform:none;margin-left:8px">{{ $t('devices.protocolReady') }}</span>
              <span v-else style="color:#f59e0b;font-weight:400;text-transform:none;margin-left:8px">{{ $t('devices.notConfiguredGeelark') }}</span>
            </div>
            <div class="form-grid" style="margin:0">
              <label>Device ID
                <input v-model.trim="editForm.gpo_device_id" placeholder="e.g. 03d88e4401691c1f" style="font-family:monospace" />
              </label>
              <label>Login Mobile
                <input v-model.trim="editForm.gpo_login_mobile" placeholder="GPO account mobile no." style="font-family:monospace" />
              </label>
              <label>App Version
                <input v-model.trim="editForm.gpo_app_version" placeholder="e.g. 1.0.2" />
              </label>
              <label>{{ $t('devices.latitude') }}
                <input v-model.trim="editForm.gpo_lat" placeholder="e.g. 14.5971" />
              </label>
              <label>{{ $t('devices.longitude') }}
                <input v-model.trim="editForm.gpo_lng" placeholder="e.g. 120.9798" />
              </label>
            </div>
            <div style="margin-top:8px;display:flex;align-items:center;gap:8px">
              <span style="font-size:12px;color:#64748b">
                Session:
                <span v-if="editForm.gpo_session_at" style="color:#16a34a">{{ $t('devices.sessionActive', { time: editForm.gpo_session_at }) }}</span>
                <span v-else style="color:#94a3b8">{{ $t('devices.noCache') }}</span>
              </span>
              <LoadingButton v-if="editForm.gpo_session_at" size="sm" :loading="clearingSession" @click.prevent="clearSession">{{ $t('devices.clearSession') }}</LoadingButton>
            </div>
          </div>

          <div class="modal-footer" style="grid-column:1/-1;padding:0">
            <button type="button" @click="editForm.id = null">{{ $t('common.cancel') }}</button>
            <LoadingButton class="primary" type="submit" :loading="savingEdit">{{ $t('common.save') }}</LoadingButton>
          </div>
        </form>
      </div>
    </div>

  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { api } from '../api'
import { useToast } from '../toast'
import LoadingButton from '../components/LoadingButton.vue'

// ── Dropdown menu ─────────────────────────────────────────────────────────────
const menuBinding = ref(null)
const menuPos = reactive({ top: 0, right: 0 })

function openMenu(event, b) {
  menuBinding.value = b
  const rect = event.currentTarget.getBoundingClientRect()
  menuPos.top   = rect.bottom + 4
  menuPos.right = window.innerWidth - rect.right
}
function closeMenu() { menuBinding.value = null }

const { t } = useI18n()
const { toast } = useToast()

// ── Bindings ──────────────────────────────────────────────────────────────────
const bindings = ref([])
const syncing = ref(false)
const savingEdit = ref(false)
const clearingSession = ref(false)
const filters = reactive({ keyword: '', status: '', group_name: '' })
const activeFilters = reactive({ keyword: '', status: '', group_name: '' })
const editForm = reactive({
  id: null, device_name: '', gpo_code: '', group_id: '', status: 'active',
  dispatch_mode: 'cloud_phone',
  daily_amount_limit: '', daily_count_limit: '', online_hours_limit: '', remark: '',
  gpo_device_id: '', gpo_login_mobile: '', gpo_lat: '', gpo_lng: '', gpo_app_version: '', gpo_session_at: null
})

const stats = computed(() => {
  const all = bindings.value
  return {
    total: all.length,
    active: all.filter(b => b.status === 'active').length,
    disabled: all.filter(b => b.status === 'disabled').length,
    maintenance: all.filter(b => b.status === 'maintenance').length,
    error: all.filter(b => b.status === 'error').length
  }
})

const filtered = computed(() => bindings.value.filter(b => {
  const kw = activeFilters.keyword.toLowerCase()
  if (kw && !`${b.serial_no} ${b.device_name} ${b.cloud_phone_id} ${b.sim_phone} ${b.gpo_code}`.toLowerCase().includes(kw)) return false
  if (activeFilters.status && b.status !== activeFilters.status) return false
  if (activeFilters.group_name && !(b.group_name || '').toLowerCase().includes(activeFilters.group_name.toLowerCase())) return false
  return true
}))

function applyFilters() { Object.assign(activeFilters, filters) }

function remainingLimit(b) {
  if (b.daily_amount_limit == null) return '-'
  const used = Number(b.today_amount || 0)
  const limit = Number(b.daily_amount_limit)
  return Math.max(0, limit - used).toFixed(2)
}

function startEdit(b) {
  Object.assign(editForm, {
    id: b.id,
    device_name: b.device_name || '',
    gpo_code: b.gpo_code || '',
    group_id: b.group_id ? String(b.group_id) : '',
    status: b.status || 'active',
    dispatch_mode: b.dispatch_mode || 'cloud_phone',
    daily_amount_limit: b.daily_amount_limit != null ? Number(b.daily_amount_limit) : '',
    daily_count_limit:  b.daily_count_limit  != null ? Number(b.daily_count_limit)  : '',
    online_hours_limit: b.online_hours_limit != null ? Number(b.online_hours_limit) : '',
    remark: b.remark || '',
    gpo_device_id:   b.gpo_device_id    || '',
    gpo_login_mobile: b.gpo_login_mobile || '',
    gpo_lat:         b.gpo_lat          || '',
    gpo_lng:         b.gpo_lng          || '',
    gpo_app_version: b.gpo_app_version  || '',
    gpo_session_at:  b.gpo_session_at   || null
  })
}

async function saveBinding() {
  savingEdit.value = true
  try {
    const { id, ...payload } = editForm
    await api(`/cloud-phone-bindings/${encodeURIComponent(id)}`, { method: 'POST', body: JSON.stringify(payload) })
    toast(t('devices.bindingSaved'), 'success')
    editForm.id = null
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
  finally { savingEdit.value = false }
}

async function clearSession() {
  clearingSession.value = true
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(editForm.id)}/gpo-session/clear`, { method: 'POST', body: JSON.stringify({}) })
    editForm.gpo_session_at = null
    toast(t('devices.clearSession'), 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { clearingSession.value = false }
}

async function clearSessionForBinding(b) {
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/gpo-session/clear`, { method: 'POST', body: JSON.stringify({}) })
    b.gpo_session_at = null
    toast(t('devices.sessionCleared'), 'success')
  } catch (err) { toast(err.message, 'error') }
}

async function generateProtocolAccount(b) {
  try {
    const data = await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/generate-protocol-account`, { method: 'POST', body: JSON.stringify({}) })
    toast(data.created ? t('devices.protocolAccountCreated', { mobile: data.mobile_no }) : t('devices.protocolAccountLinked', { mobile: data.mobile_no }), 'success')
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
}

async function toggleStatus(b) {
  const status = b.status === 'disabled' ? 'active' : 'disabled'
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/status`, { method: 'POST', body: JSON.stringify({ status }) })
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
}

async function switchDispatch(b, mode) {
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/dispatch-mode`, { method: 'POST', body: JSON.stringify({ mode }) })
    b.dispatch_mode = mode
  } catch (err) { toast(err.message, 'error') }
}

async function deleteBinding(b) {
  if (!confirm(t('devices.deleteConfirm', { code: b.device_name || b.cloud_phone_id }))) return
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/delete`, { method: 'POST', body: JSON.stringify({}) })
    toast(t('devices.deleted'), 'success')
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
}

async function syncBindings() {
  syncing.value = true
  try {
    const data = await api('/cloud-phone-bindings/sync-from-provider', { method: 'POST', body: JSON.stringify({ page: 1, pageSize: 200 }) })
    toast(t('devices.synced', { n: data.synced, total: data.total, provider: data.provider }), 'success')
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
  finally { syncing.value = false }
}

async function loadBindings() {
  try {
    const data = await api('/cloud-phone-bindings')
    bindings.value = data.list || []
  } catch (err) { toast(err.message, 'error') }
}

// ── Groups (for edit dropdown) ────────────────────────────────────────────────
const groups = ref([])

function normalizeGroups(result) {
  if (!result) return []
  if (Array.isArray(result)) return result
  const inner = result.data || result
  if (Array.isArray(inner)) return inner
  return inner?.list || inner?.groupList || inner?.groups || []
}

async function loadGroups() {
  try {
    const data = await api('/cloud-phone/groups')
    groups.value = normalizeGroups(data?.result)
  } catch { /* non-fatal: dropdown stays empty */ }
}

// ── Lifecycle ─────────────────────────────────────────────────────────────────
onMounted(() => Promise.all([loadBindings(), loadGroups()]))
defineExpose({ refresh: loadBindings })
</script>

<style>
.dispatch-toggle {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  user-select: none;
}
.dispatch-track {
  position: relative;
  width: 42px;
  height: 24px;
  background: #cbd5e1;
  border-radius: 12px;
  transition: background 0.2s;
  flex-shrink: 0;
}
.dispatch-track.protocol { background: #7c3aed; }
.dispatch-thumb {
  position: absolute;
  top: 3px;
  left: 3px;
  width: 18px;
  height: 18px;
  background: #fff;
  border-radius: 50%;
  box-shadow: 0 1px 3px rgba(0,0,0,.25);
  transition: transform 0.2s;
}
.dispatch-track.protocol .dispatch-thumb { transform: translateX(18px); }
.dispatch-label { font-size: 11px; font-weight: 600; white-space: nowrap; }

.icon-btn {
  display: inline-flex; align-items: center; justify-content: center;
  width: 28px; height: 28px;
  border: 1px solid #e2e8f0; border-radius: 6px;
  background: #f8fafc; color: #475569; cursor: pointer;
}
.icon-btn:hover:not(:disabled) { background: #e2e8f0; color: #1e293b; border-color: #cbd5e1; }
.icon-btn:disabled { opacity: .45; cursor: not-allowed; }

.dropdown-menu {
  min-width: 148px;
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  box-shadow: 0 6px 20px rgba(0,0,0,.12);
  padding: 4px 0;
  font-size: 13px;
}
.dropdown-item {
  padding: 8px 14px; cursor: pointer; color: #374151; white-space: nowrap;
}
.dropdown-item:hover { background: #f1f5f9; }
.dropdown-item.danger { color: #dc2626; }
.dropdown-item.danger:hover { background: #fef2f2; }
.dropdown-sep { height: 1px; background: #e2e8f0; margin: 4px 0; }
</style>
