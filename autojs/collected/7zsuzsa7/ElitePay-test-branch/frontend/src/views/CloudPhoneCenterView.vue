<template>
  <div class="stack">
    <!-- Provider bar -->
    <div class="panel provider-bar">
      <strong>Provider</strong>
      <span>{{ provider || '–' }}</span>
    </div>

    <!-- Toolbar -->
    <div class="panel table-toolbar" style="flex-wrap:wrap">
      <input v-model.trim="filters.keyword" placeholder="Name / Serial / ID" style="max-width:180px" @keyup.enter="applyFilters" />
      <input v-model.trim="filters.group_name" placeholder="Group" style="max-width:130px" @keyup.enter="applyFilters" />
      <input v-model.trim="filters.serial_no" placeholder="Serial No" style="max-width:130px" @keyup.enter="applyFilters" />
      <select v-model="filters.status" style="max-width:130px">
        <option value="">All Status</option>
        <option value="running">Running</option>
        <option value="idle">Idle</option>
        <option value="offline">Offline</option>
        <option value="starting">Starting</option>
        <option value="error">Error</option>
      </select>
      <LoadingButton :loading="loadingDevices" @click="applyFilters">Search</LoadingButton>
      <button @click="resetFilters">Reset</button>
      <span v-if="filteredPhones.length !== phones.length" style="color:#64748b;font-size:13px">
        {{ filteredPhones.length }} / {{ phones.length }}
      </span>

      <template v-if="selectedPhoneIds.length">
        <span style="color:#64748b;font-size:13px;padding:0 4px">{{ selectedPhoneIds.length }} selected</span>
        <button @click="openBatchModal('remark')">Set Remark</button>
        <button @click="openBatchModal('group')">Set Group</button>
        <button @click="openBatchModal('proxy')">Set Proxy</button>
        <LoadingButton :loading="actioning" @click="batchEnableAdb">Enable ADB</LoadingButton>
        <LoadingButton :loading="actioning" @click="batchDisableAdb">Disable ADB</LoadingButton>
        <button class="danger" @click="batchDelete">Delete</button>
      </template>
    </div>

    <!-- Devices Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th style="width:36px">
              <input type="checkbox" :checked="allSelected" :indeterminate.prop="someSelected" @change="toggleSelectAll" />
            </th>
            <th>ID</th>
            <th>Name</th>
            <th>Serial No</th>
            <th>Status</th>
            <th>Group</th>
            <th>Remark</th>
            <th>OS</th>
            <th>Brand / Model</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!filteredPhones.length">
            <td colspan="10" style="text-align:center;color:#94a3b8;padding:32px">No cloud phones found.</td>
          </tr>
          <tr v-for="phone in filteredPhones" :key="phoneId(phone)" :class="{ selected: selectedPhoneIds.includes(phoneId(phone)) }">
            <td>
              <input type="checkbox" :checked="selectedPhoneIds.includes(phoneId(phone))" @change="toggleSelect(phone)" />
            </td>
            <td>{{ phoneId(phone) }}</td>
            <td>{{ phone.serialName || '-' }}</td>
            <td>{{ phone.serialNo || '-' }}</td>
            <td><StatusBadge :status="phone.status" /></td>
            <td>{{ phone.group_name || '-' }}</td>
            <td>{{ phone.remark || '-' }}</td>
            <td>{{ phone.osVersion || '-' }}</td>
            <td>{{ [phone.brand, phone.model].filter(Boolean).join(' / ') || '-' }}</td>
            <td>
              <div class="row-actions">
                <button @click="openProfileEdit(phone)">Edit</button>
                <ActionDropdown :groups="makeActions(phone)" />
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- ADB Info -->
    <div v-if="adbInfo" class="panel detail-grid">
      <div><strong>ADB IP</strong><span>{{ adbInfo.ip || '-' }}</span></div>
      <div><strong>Port</strong><span>{{ adbInfo.port || '-' }}</span></div>
      <div><strong>Code</strong><span>{{ adbInfo.code || '-' }}</span></div>
      <div><strong>Password</strong><span>{{ adbInfo.password || '-' }}</span></div>
      <div class="wide"><strong>Connect</strong><span>{{ adbConnectCmd }}</span></div>
    </div>

    <!-- Screenshot -->
    <div v-if="screenshotUrl">
      <img :src="screenshotUrl" alt="Screenshot" class="screenshot-img" />
    </div>

    <JsonResultPanel :data="lastResult" />
  </div>

  <!-- ── Profile Edit Modal ── -->
  <div v-if="profileEditOpen" class="modal-overlay" @click.self="profileEditOpen = false">
    <div class="modal" style="width:min(720px,92vw);max-height:90vh;overflow-y:auto">
      <h3>Edit Profile — {{ profileEdit.name || profileEdit.id }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">
        <label>Name<input v-model.trim="profileEdit.name" /></label>
        <label>Remark<input v-model.trim="profileEdit.remark" /></label>
        <label>Group ID<input v-model.trim="profileEdit.groupId" /></label>
        <label>IP Check Service<input v-model.trim="profileEdit.ipCheckService" /></label>
        <label>Proxy Host<input v-model.trim="profileEdit.host" /></label>
        <label>Proxy Port<input v-model.trim="profileEdit.port" /></label>
        <label>Proxy Username<input v-model.trim="profileEdit.proxyUserName" /></label>
        <label>Proxy Password<input v-model.trim="profileEdit.proxyPassword" type="password" /></label>
        <label>Timezone<input v-model.trim="profileEdit.fp.timeZone" /></label>
        <label>Language<input v-model.trim="profileEdit.fp.localeLanguage" /></label>
        <label style="flex-direction:row;align-items:center;gap:8px;grid-column:span 1">
          <input v-model="profileEdit.fp.isIpCreatePosition" type="checkbox" style="width:auto" />
          <span>IP → Position</span>
        </label>
        <label style="flex-direction:row;align-items:center;gap:8px">
          <input v-model="profileEdit.fp.isIpCreateLanguage" type="checkbox" style="width:auto" />
          <span>IP → Language</span>
        </label>
        <label style="flex-direction:row;align-items:center;gap:8px">
          <input v-model="profileEdit.fp.isIpCreateTimeZone" type="checkbox" style="width:auto" />
          <span>IP → Timezone</span>
        </label>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="profileEditOpen = false">Cancel</button>
          <LoadingButton class="primary" :loading="actioning" @click="submitProfileEdit">Save</LoadingButton>
        </div>
      </div>
      <JsonResultPanel :data="lastResult" style="margin-top:8px" />
    </div>
  </div>

  <!-- ── Batch Modal ── -->
  <div v-if="batchModal.open" class="modal-overlay" @click.self="batchModal.open = false">
    <div class="modal">
      <h3>{{ batchModalTitle }} — {{ selectedPhoneIds.length }} phones</h3>
      <div class="form-grid" style="margin-top:14px">
        <template v-if="batchModal.type === 'remark'">
          <label>Remark<input v-model.trim="batchModal.remark" /></label>
          <label>Remark Type<input v-model.trim="batchModal.remarkType" /></label>
        </template>
        <template v-if="batchModal.type === 'group'">
          <label class="wide">Group ID<input v-model.trim="batchModal.groupId" /></label>
        </template>
        <template v-if="batchModal.type === 'proxy'">
          <label>Proxy Host<input v-model.trim="batchModal.host" /></label>
          <label>Proxy Port<input v-model.trim="batchModal.port" /></label>
          <label>Proxy Username<input v-model.trim="batchModal.proxyUserName" /></label>
          <label>Proxy Password<input v-model.trim="batchModal.proxyPassword" type="password" /></label>
        </template>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="batchModal.open = false">Cancel</button>
          <LoadingButton class="primary" :loading="actioning" @click="submitBatch">Apply</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ── ADB Command Modal ── -->
  <div v-if="adbDialog.open" class="modal-overlay" @click.self="adbDialog.open = false">
    <div class="modal">
      <h3>ADB Command</h3>
      <div style="margin-bottom:12px;color:#64748b;font-size:13px">Phone: {{ adbDialog.phoneId }}</div>
      <label style="display:grid;gap:6px;font-size:12px;font-weight:700;color:#475569;margin-bottom:12px">
        Command
        <input v-model.trim="adbDialog.command" placeholder="e.g. shell ls /sdcard" @keyup.enter="runAdb" />
      </label>
      <div class="modal-footer">
        <button @click="adbDialog.open = false">Cancel</button>
        <LoadingButton class="primary" :loading="adbDialog.loading" @click="runAdb">Run</LoadingButton>
      </div>
      <div v-if="adbDialog.result" class="adb-result">
        <pre>{{ JSON.stringify(adbDialog.result, null, 2) }}</pre>
      </div>
    </div>
  </div>

  <!-- ── App Action Modal ── -->
  <div v-if="appDialog.open" class="modal-overlay" @click.self="appDialog.open = false">
    <div class="modal">
      <h3>{{ appDialogTitle }}</h3>
      <div style="margin-bottom:12px;color:#64748b;font-size:13px">Phone: {{ appDialog.phoneId }}</div>
      <label style="display:grid;gap:6px;font-size:12px;font-weight:700;color:#475569;margin-bottom:12px">
        {{ appDialog.action === 'install' ? 'App ID' : 'Package Name' }}
        <input v-model.trim="appDialog.input" :placeholder="appDialog.action === 'install' ? 'com.example.app or appId' : 'com.example.app'" @keyup.enter="runAppAction" />
      </label>
      <div class="modal-footer">
        <button @click="appDialog.open = false">Cancel</button>
        <LoadingButton :class="['uninstall','clear'].includes(appDialog.action) ? 'danger' : 'primary'" :loading="appDialog.loading" @click="runAppAction">
          {{ appDialogTitle }}
        </LoadingButton>
      </div>
      <div v-if="appDialog.result" class="adb-result">
        <pre>{{ JSON.stringify(appDialog.result, null, 2) }}</pre>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { api } from '../api'
import { useToast } from '../toast'
import StatusBadge from '../components/StatusBadge.vue'
import LoadingButton from '../components/LoadingButton.vue'
import ActionDropdown from '../components/ActionDropdown.vue'
import JsonResultPanel from '../components/JsonResultPanel.vue'

const { toast } = useToast()

const provider = ref('')
const phones = ref([])
const loadingDevices = ref(false)
const actioning = ref(false)
const lastResult = ref(null)
const screenshotUrl = ref('')
const adbInfo = ref(null)

const filters = reactive({ keyword: '', group_name: '', serial_no: '', status: '' })
const activeFilters = reactive({ keyword: '', group_name: '', serial_no: '', status: '' })

const filteredPhones = computed(() => phones.value.filter(p => {
  const kw = activeFilters.keyword.toLowerCase()
  if (kw && !`${p.id} ${p.serialName} ${p.serialNo}`.toLowerCase().includes(kw)) return false
  if (activeFilters.serial_no && !(p.serialNo || '').toLowerCase().includes(activeFilters.serial_no.toLowerCase())) return false
  if (activeFilters.group_name && !(p.group_name || '').toLowerCase().includes(activeFilters.group_name.toLowerCase())) return false
  if (activeFilters.status && p.status !== activeFilters.status) return false
  return true
}))

function applyFilters() {
  Object.assign(activeFilters, { keyword: filters.keyword, group_name: filters.group_name, serial_no: filters.serial_no, status: filters.status })
  loadDevices()
}

function resetFilters() {
  Object.assign(filters, { keyword: '', group_name: '', serial_no: '', status: '' })
  Object.assign(activeFilters, { keyword: '', group_name: '', serial_no: '', status: '' })
  loadDevices()
}

// ── Selection ─────────────────────────────────────────────────────────────────
const selectedPhoneIds = ref([])

const allSelected = computed(() =>
  filteredPhones.value.length > 0 && filteredPhones.value.every(p => selectedPhoneIds.value.includes(phoneId(p)))
)
const someSelected = computed(() =>
  filteredPhones.value.some(p => selectedPhoneIds.value.includes(phoneId(p))) && !allSelected.value
)

function toggleSelect(phone) {
  const id = phoneId(phone)
  const idx = selectedPhoneIds.value.indexOf(id)
  if (idx === -1) selectedPhoneIds.value.push(id)
  else selectedPhoneIds.value.splice(idx, 1)
}

function toggleSelectAll() {
  if (allSelected.value) {
    const visibleIds = filteredPhones.value.map(p => phoneId(p))
    selectedPhoneIds.value = selectedPhoneIds.value.filter(id => !visibleIds.includes(id))
  } else {
    const toAdd = filteredPhones.value.map(p => phoneId(p)).filter(id => id && !selectedPhoneIds.value.includes(id))
    selectedPhoneIds.value.push(...toAdd)
  }
}

// ── Profile Edit Modal ────────────────────────────────────────────────────────
const profileEditOpen = ref(false)

const fingerprintDefaults = () => ({
  isIpCreatePosition: false, isIpCreateLanguage: false, isIpCreateTimeZone: false,
  timeZone: '', timeZoneOffset: '', localeLanguage: '', longitude: '', latitude: ''
})

const profileEdit = reactive({
  id: '', name: '', remark: '', groupId: '', host: '', port: '', proxyUserName: '',
  proxyPassword: '', ipCheckService: '', udp: false, fp: fingerprintDefaults()
})

// ── Batch Modal ───────────────────────────────────────────────────────────────
const batchModal = reactive({
  open: false, type: '',
  remark: '', remarkType: '', groupId: '',
  host: '', port: '', proxyUserName: '', proxyPassword: ''
})

const batchModalTitle = computed(() => ({
  remark: 'Set Remark', group: 'Set Group', proxy: 'Set Proxy'
})[batchModal.type] || 'Batch')

function openBatchModal(type) {
  batchModal.type = type
  batchModal.remark = ''; batchModal.remarkType = ''; batchModal.groupId = ''
  batchModal.host = ''; batchModal.port = ''; batchModal.proxyUserName = ''; batchModal.proxyPassword = ''
  batchModal.open = true
}

// ── ADB / App Modals ──────────────────────────────────────────────────────────
const adbDialog = reactive({ open: false, phoneId: '', command: '', loading: false, result: null })
const appDialog = reactive({ open: false, phoneId: '', phoneRef: null, action: '', input: '', loading: false, result: null })

const appDialogTitle = computed(() => {
  const labels = { launch: 'Launch App', close: 'Close App', install: 'Install App', uninstall: 'Uninstall App', clear: 'Clear App Data' }
  return labels[appDialog.action] || 'App Action'
})

const adbConnectCmd = computed(() => {
  if (!adbInfo.value?.ip || !adbInfo.value?.port) return '-'
  return `adb connect ${adbInfo.value.ip}:${adbInfo.value.port}`
})

// ── Helpers ───────────────────────────────────────────────────────────────────
function phoneId(phone) {
  return phone?.id || phone?.device_id || phone?.deviceId || phone?.uuid || phone?.serial || ''
}

function setResult(data) {
  lastResult.value = data
  const r = data?.result || data
  screenshotUrl.value = r?.url || r?.screenshot_url || r?.image_url || r?.data?.url || ''
}

function findAdbFields(v) {
  if (!v || typeof v !== 'object') return null
  const ip = v.ip || v.host || v.adbIp
  const port = v.port || v.adbPort
  const code = v.code || v.authCode
  const password = v.password || v.adbPassword
  if (ip || port) return { ip, port, code, password }
  for (const child of Object.values(v)) {
    const found = findAdbFields(child)
    if (found) return found
  }
  return null
}

function normalizeList(data) {
  if (Array.isArray(data)) return data
  if (!data) return []
  const inner = data.list ?? data.items ?? data.devices ?? data.data ?? data.records
  if (Array.isArray(inner)) return inner
  if (inner && typeof inner === 'object') return normalizeList(inner)
  return []
}

const GEELARK_STATUS = { 0: 'offline', 1: 'running', 2: 'idle', 3: 'starting', 4: 'error' }

function normalizePhone(raw) {
  const eq  = raw.equipmentInfo || raw.equipment || {}
  const fp  = raw.cloudPhonesFingerPrint || raw.fingerPrint || raw.fingerprint || {}
  const grp = raw.group || {}
  const rawStatus = raw.status ?? ''
  const status = GEELARK_STATUS[rawStatus] ?? String(rawStatus)
  return {
    ...raw,
    id: String(raw.id || raw.phoneId || raw.deviceId || ''),
    serialName: raw.serialName || raw.name || raw.device_name || '',
    serialNo: raw.serialNo || raw.serial_no || '',
    status,
    group_name: raw.groupName || raw.group_name || grp.groupName || grp.name || '',
    remark: raw.remark || '',
    osVersion: raw.osVersion || raw.os_version || eq.osVersion || '',
    brand: raw.brand || eq.brand || eq.deviceBrand || '',
    model: raw.model || eq.model || eq.deviceModel || '',
    timeZone: fp.timeZone || fp.timezone || raw.timeZone || raw.time_zone || '',
    language: fp.localeLanguage || fp.language || raw.language || raw.localeLanguage || '',
    rpaStatus: raw.rpaStatus || ''
  }
}

function makeActions(phone) {
  const id = phoneId(phone)
  return [
    {
      label: 'Power',
      items: [
        { label: 'Start',    action: () => doAction('start', id, phone) },
        { label: 'Running',  action: () => doAction('running', id) },
        { label: 'Suspend',  action: () => doAction('suspend', id) },
        { label: 'Restart',  action: () => doAction('restart', id, phone) },
        { label: 'Shutdown', danger: true, action: () => confirmAction('Shutdown this cloud phone?', () => doAction('shutdown', id, phone)) }
      ]
    },
    {
      label: 'ADB',
      items: [
        { label: 'Enable ADB',  action: () => doAction('adb/enable', id) },
        { label: 'Get ADB',     action: () => doGetAdb(id) },
        { label: 'Disable ADB', action: () => doAction('adb/disable', id) },
        { label: 'ADB Command', action: () => openAdbDialog(phone) }
      ]
    },
    {
      label: 'Apps',
      items: [
        { label: 'Installed Apps', action: () => doAction('installed-apps', id) },
        { label: 'Launch App',     action: () => openAppDialog(phone, 'launch') },
        { label: 'Close App',      action: () => openAppDialog(phone, 'close') },
        { label: 'Install App',    action: () => openAppDialog(phone, 'install') },
        { label: 'Uninstall App',  danger: true, action: () => openAppDialog(phone, 'uninstall') },
        { label: 'Clear App Data', danger: true, action: () => openAppDialog(phone, 'clear') }
      ]
    },
    {
      label: 'More',
      items: [
        { label: 'Detail',           action: () => loadDetail(phone) },
        { label: 'Root On',          action: () => doRoot(id, true) },
        { label: 'Root Off',         action: () => doRoot(id, false) },
        { label: 'Screenshot',       action: () => doAction('screenshot', id) },
        { label: 'Recover Profile',  danger: true, action: () => confirmAction('Recover this profile? This may reset data.', () => doAction('recover', id)) }
      ]
    }
  ]
}

function confirmAction(msg, fn) {
  if (confirm(msg + '\n\nThis is a dangerous operation. Continue?')) fn()
}

// ── Device Actions ────────────────────────────────────────────────────────────
async function doAction(endpoint, id, phoneRef) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/${endpoint}`, {
      method: 'POST', body: JSON.stringify({})
    })
    setResult(data)
    toast(`${endpoint} OK`, 'success')
    if (phoneRef) await loadDevices()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function doRoot(id, enable) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/root`, {
      method: 'POST', body: JSON.stringify({ enable })
    })
    setResult(data)
    toast(`Root ${enable ? 'enabled' : 'disabled'}`, 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function doGetAdb(id) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/adb/get`, {
      method: 'POST', body: JSON.stringify({})
    })
    setResult(data)
    adbInfo.value = findAdbFields(data?.result || data)
    toast('ADB info loaded', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function loadDetail(phone) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(phoneId(phone))}`)
    setResult(data)
    toast('Detail loaded', 'info')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

function openProfileEdit(phone) {
  profileEdit.id = phoneId(phone)
  profileEdit.name = phone.serialName || phone.name || ''
  profileEdit.remark = phone.remark || ''
  profileEdit.groupId = ''
  profileEdit.host = ''; profileEdit.port = ''; profileEdit.proxyUserName = ''; profileEdit.proxyPassword = ''
  profileEdit.ipCheckService = ''; profileEdit.udp = false
  Object.assign(profileEdit.fp, fingerprintDefaults())
  lastResult.value = null
  profileEditOpen.value = true
}

async function submitProfileEdit() {
  if (!profileEdit.id) { toast('Phone ID is required', 'warning'); return }
  actioning.value = true
  try {
    const { id, fp, ...rest } = profileEdit
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/profile`, {
      method: 'POST', body: JSON.stringify({ ...rest, cloudPhonesFingerPrint: fp })
    })
    setResult(data)
    toast('Profile updated', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

function openAdbDialog(phone) {
  adbDialog.open = true
  adbDialog.phoneId = phoneId(phone)
  adbDialog.command = ''
  adbDialog.result = null
}

async function runAdb() {
  if (!adbDialog.command.trim()) { toast('Enter a command', 'warning'); return }
  adbDialog.loading = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(adbDialog.phoneId)}/adb`, {
      method: 'POST', body: JSON.stringify({ command: adbDialog.command })
    })
    adbDialog.result = data?.result || data
    toast('ADB command executed', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    adbDialog.loading = false
  }
}

function openAppDialog(phone, action) {
  appDialog.open = true
  appDialog.phoneId = phoneId(phone)
  appDialog.phoneRef = phone
  appDialog.action = action
  appDialog.input = ''
  appDialog.result = null
}

async function runAppAction() {
  if (!appDialog.input.trim()) { toast('Input required', 'warning'); return }
  if (['uninstall', 'clear'].includes(appDialog.action)) {
    if (!confirm(`${appDialogTitle.value} "${appDialog.input}" on phone ${appDialog.phoneId}?\n\nThis action cannot be undone.`)) return
  }
  const id = appDialog.phoneId
  const pkg = appDialog.input.trim()
  const endpoints = {
    launch:    { path: 'apps/launch',     body: { packageName: pkg } },
    close:     { path: 'apps/close',      body: { packageName: pkg } },
    install:   { path: 'apps/install',    body: { appId: pkg } },
    uninstall: { path: 'apps/uninstall',  body: { packageName: pkg } },
    clear:     { path: 'apps/clear-data', body: { packageName: pkg } }
  }
  const ep = endpoints[appDialog.action]
  if (!ep) return
  appDialog.loading = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/${ep.path}`, {
      method: 'POST', body: JSON.stringify(ep.body)
    })
    appDialog.result = data?.result || data
    toast(`${appDialogTitle.value} OK`, 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    appDialog.loading = false
  }
}

// ── Batch Actions ─────────────────────────────────────────────────────────────
async function submitBatch() {
  actioning.value = true
  try {
    const ids = selectedPhoneIds.value
    let data
    if (batchModal.type === 'remark') {
      data = await api('/cloud-phone/batch/remark', {
        method: 'POST', body: JSON.stringify({ phoneIds: ids, remark: batchModal.remark, remarkType: batchModal.remarkType })
      })
    } else if (batchModal.type === 'group') {
      data = await api('/cloud-phone/batch/group', {
        method: 'POST', body: JSON.stringify({ phoneIds: ids, groupId: batchModal.groupId })
      })
    } else if (batchModal.type === 'proxy') {
      const { remark, remarkType, groupId, ...proxyPayload } = batchModal
      data = await api('/cloud-phone/batch/proxy', {
        method: 'POST', body: JSON.stringify({ phoneIds: ids, ...proxyPayload })
      })
    }
    setResult(data)
    toast(`${batchModalTitle.value} applied to ${ids.length} phones`, 'success')
    batchModal.open = false
    await loadDevices()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function batchEnableAdb() {
  actioning.value = true
  try {
    const data = await api('/cloud-phone/devices/adb/enable', {
      method: 'POST', body: JSON.stringify({ ids: selectedPhoneIds.value })
    })
    setResult(data)
    toast('Batch ADB enabled', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function batchDisableAdb() {
  actioning.value = true
  try {
    const data = await api('/cloud-phone/devices/adb/disable', {
      method: 'POST', body: JSON.stringify({ ids: selectedPhoneIds.value })
    })
    setResult(data)
    toast('Batch ADB disabled', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function batchDelete() {
  if (!confirm(`Delete ${selectedPhoneIds.value.length} cloud phones?\n\nThis action cannot be undone.`)) return
  actioning.value = true
  try {
    const data = await api('/cloud-phone/devices/delete', {
      method: 'POST', body: JSON.stringify({ ids: selectedPhoneIds.value })
    })
    setResult(data)
    toast('Batch delete done', 'success')
    selectedPhoneIds.value = []
    await loadDevices()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

// ── Load ──────────────────────────────────────────────────────────────────────
async function loadDevices() {
  loadingDevices.value = true
  try {
    const data = await api('/cloud-phone/devices')
    provider.value = data.provider || provider.value
    const raw = data.result
    if (raw && typeof raw === 'object' && 'code' in raw && raw.code !== 0) {
      throw new Error(`GeeLark error ${raw.code}: ${raw.msg || raw.message || 'unknown'}`)
    }
    phones.value = normalizeList(raw).map(normalizePhone)
    selectedPhoneIds.value = selectedPhoneIds.value.filter(id => phones.value.some(p => phoneId(p) === id))
    toast(`Loaded ${phones.value.length} phones`, 'info')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    loadingDevices.value = false
  }
}

async function loadProvider() {
  try {
    const data = await api('/cloud-phone/provider')
    provider.value = data.provider || ''
  } catch { /* ignore */ }
}

async function refresh() {
  await loadProvider()
  await loadDevices()
}

onMounted(async () => {
  await loadProvider()
  await loadDevices()
})
defineExpose({ refresh })
</script>
