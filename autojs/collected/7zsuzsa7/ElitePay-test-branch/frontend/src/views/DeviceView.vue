<template>
  <div class="stack">
    <!-- Tab bar -->
    <div class="panel tab-bar">
      <button v-for="t in TABS" :key="t.key" :class="{ active: tab === t.key }" @click="tab = t.key">
        {{ t.label }}
      </button>
    </div>

    <!-- ══ Cloud Phones ══ -->
    <section v-if="tab === 'cloud'" class="stack">
      <div class="panel provider-bar">
        <strong>Provider</strong>
        <span>{{ provider || '–' }}</span>
        <button style="margin-left:auto" @click="openCreateProfile">+ Create Profile</button>
      </div>

      <!-- Search toolbar -->
      <div class="panel table-toolbar" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
        <LoadingButton class="primary" :loading="loadingPhones" @click="loadPhones">Sync From GeeLark</LoadingButton>
        <input v-model.trim="phoneFilters.keyword" placeholder="Filter by keyword" style="max-width:200px" @keyup.enter="loadPhones" />
        <span v-if="phones.length" style="color:#64748b;font-size:13px">{{ phones.length }} phone(s)</span>
        <span v-if="loadError" style="color:#dc2626;font-size:13px;font-weight:600">Error: {{ loadError }}</span>
      </div>

      <!-- Batch toolbar (shows when selection is non-empty) -->
      <div v-if="selection.size > 0" class="panel" style="display:flex;flex-direction:column;gap:10px">
        <div style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
          <strong style="color:#0f172a">{{ selection.size }} selected</strong>
          <button @click="clearSelection">Clear</button>
          <span style="width:1px;height:20px;background:#e2e8f0;margin:0 4px"></span>
          <LoadingButton :loading="actioning" @click="batchOp('start')">Start</LoadingButton>
          <LoadingButton :loading="actioning" @click="batchOp('restart')">Restart</LoadingButton>
          <button class="danger" @click="batchConfirm('shutdown', 'Shutdown selected phones?', 'shutdown')">Shutdown</button>
          <LoadingButton :loading="actioning" @click="batchOp('adb/enable')">ADB On</LoadingButton>
          <LoadingButton :loading="actioning" @click="batchOp('adb/disable')">ADB Off</LoadingButton>
          <button @click="expandBatch('remark')">Remark…</button>
          <button @click="expandBatch('group')">Set Group…</button>
          <button @click="expandBatch('proxy')">Set Proxy…</button>
          <button class="danger" @click="batchConfirm('delete', 'Delete selected phones?', 'delete')">Delete</button>
        </div>
        <!-- Inline batch forms -->
        <div v-if="batchPanel === 'remark'" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
          <span style="font-size:12px;font-weight:700;color:#475569">Remark:</span>
          <input v-model.trim="batchParams.remark" placeholder="Remark text" style="width:220px" />
          <select v-model="batchParams.remarkType" style="width:110px">
            <option value="">Type (opt)</option>
            <option value="1">1</option>
            <option value="2">2</option>
          </select>
          <LoadingButton class="primary" :loading="actioning" @click="submitBatch('remark')">Apply</LoadingButton>
          <button @click="batchPanel = null">Cancel</button>
        </div>
        <div v-if="batchPanel === 'group'" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
          <span style="font-size:12px;font-weight:700;color:#475569">Group ID:</span>
          <input v-model.trim="batchParams.groupId" placeholder="Group ID" style="width:160px" />
          <LoadingButton class="primary" :loading="actioning" @click="submitBatch('group')">Apply</LoadingButton>
          <button @click="batchPanel = null">Cancel</button>
        </div>
        <div v-if="batchPanel === 'proxy'" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
          <span style="font-size:12px;font-weight:700;color:#475569">Proxy:</span>
          <input v-model.trim="batchParams.host" placeholder="Host" style="width:140px" />
          <input v-model.trim="batchParams.port" placeholder="Port" style="width:70px" />
          <input v-model.trim="batchParams.proxyUserName" placeholder="Username" style="width:110px" />
          <input v-model.trim="batchParams.proxyPassword" type="password" placeholder="Password" style="width:110px" />
          <LoadingButton class="primary" :loading="actioning" @click="submitBatch('proxy')">Apply</LoadingButton>
          <button @click="batchPanel = null">Cancel</button>
        </div>
      </div>

      <!-- Cloud Phones Table -->
      <div class="panel" style="overflow-x:auto">
        <table>
          <thead>
            <tr>
              <th style="width:36px">
                <input type="checkbox" :checked="allSelected" :indeterminate.prop="someSelected && !allSelected" @change="toggleAll" />
              </th>
              <th>ID</th><th>Name</th><th>Serial No</th><th>Status</th>
              <th>Group</th><th>Remark</th><th>Proxy</th><th>Country</th>
              <th>Phone</th><th>OS</th><th>Brand / Model</th>
              <th>Time Zone</th><th>Language</th><th>RPA</th><th>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="loadingPhones">
              <td colspan="16" style="text-align:center;color:#94a3b8;padding:32px">Syncing from GeeLark…</td>
            </tr>
            <tr v-else-if="loadError">
              <td colspan="16" style="text-align:center;padding:32px">
                <div style="color:#dc2626;font-weight:600;margin-bottom:6px">Failed to load cloud phones</div>
                <div style="color:#64748b;font-size:13px">{{ loadError }}</div>
              </td>
            </tr>
            <tr v-else-if="!phones.length">
              <td colspan="16" style="text-align:center;color:#94a3b8;padding:32px">No cloud phones found. Click "Sync From GeeLark" to load.</td>
            </tr>
            <tr v-for="phone in phones" :key="phone.id" :class="{ 'row-selected': selection.has(phone.id) }">
              <td><input type="checkbox" :checked="selection.has(phone.id)" @change="togglePhone(phone.id)" /></td>
              <td style="font-size:12px;color:#94a3b8">{{ phone.id }}</td>
              <td>{{ phone.serialName || '-' }}</td>
              <td>{{ phone.serialNo || '-' }}</td>
              <td><StatusBadge :status="phone.status" /></td>
              <td>{{ phone.group_name || '-' }}</td>
              <td>{{ phone.remark || '-' }}</td>
              <td>{{ maskProxy(phone.proxy || phone.proxyInfo) }}</td>
              <td>{{ phone.country || '-' }}</td>
              <td>{{ phone.phoneNumber || '-' }}</td>
              <td>{{ phone.osVersion || '-' }}</td>
              <td>{{ [phone.brand, phone.model].filter(Boolean).join(' / ') || '-' }}</td>
              <td>{{ phone.timeZone || '-' }}</td>
              <td>{{ phone.language || '-' }}</td>
              <td>{{ phone.rpaStatus || '-' }}</td>
              <td><ActionDropdown :groups="makeActions(phone)" /></td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- ADB Info panel -->
      <div v-if="adbInfo" class="panel detail-grid">
        <div><strong>ADB IP</strong><span>{{ adbInfo.ip || '-' }}</span></div>
        <div><strong>Port</strong><span>{{ adbInfo.port || '-' }}</span></div>
        <div><strong>Code</strong><span>{{ adbInfo.code || '-' }}</span></div>
        <div><strong>Password</strong><span>{{ adbInfo.password || '-' }}</span></div>
        <div class="wide"><strong>Connect</strong><span>{{ adbConnectCmd }}</span></div>
      </div>

      <img v-if="screenshotUrl" :src="screenshotUrl" alt="Screenshot" class="screenshot-img" />
      <JsonResultPanel :data="lastResult" />
    </section>

    <!-- ══ Payout Bindings ══ -->
    <section v-if="tab === 'bindings'" class="stack">
      <!-- Stats -->
      <div class="stat-cards">
        <div class="stat-card"><div class="stat-value">{{ stats.total }}</div><div class="stat-label">Total</div></div>
        <div class="stat-card"><div class="stat-value" style="color:#16a34a">{{ stats.active }}</div><div class="stat-label">Active</div></div>
        <div class="stat-card"><div class="stat-value" style="color:#64748b">{{ stats.disabled }}</div><div class="stat-label">Disabled</div></div>
        <div class="stat-card"><div class="stat-value" style="color:#d97706">{{ stats.maintenance }}</div><div class="stat-label">Maintenance</div></div>
        <div class="stat-card"><div class="stat-value" style="color:#dc2626">{{ stats.error }}</div><div class="stat-label">Error</div></div>
      </div>

      <!-- Toolbar + Filters -->
      <div class="panel table-toolbar" style="display:flex;gap:10px;align-items:center;flex-wrap:wrap">
        <LoadingButton class="primary" :loading="syncing" @click="syncBindings">Sync From GeeLark</LoadingButton>
        <button @click="loadBindings">Refresh</button>
        <input v-model.trim="bindingFilters.keyword" placeholder="Keyword" style="max-width:160px" @keyup.enter="applyFilters" />
        <select v-model="bindingFilters.status" style="max-width:130px">
          <option value="">All Status</option>
          <option value="active">Active</option>
          <option value="disabled">Disabled</option>
          <option value="maintenance">Maintenance</option>
          <option value="error">Error</option>
        </select>
        <input v-model.trim="bindingFilters.business_type" placeholder="Business Type" style="max-width:130px" />
        <button @click="applyFilters">Filter</button>
      </div>

      <!-- Bindings Table -->
      <div class="panel">
        <table>
          <thead>
            <tr>
              <th>Name</th><th>Provider</th><th>Business</th>
              <th>GPO Code</th>
              <th>Active</th><th>Status</th>
              <th>Remark</th><th>Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="!filteredBindings.length">
              <td colspan="8" style="text-align:center;color:#94a3b8;padding:32px">No bindings found.</td>
            </tr>
            <tr v-for="b in filteredBindings" :key="b.id">
              <td>{{ b.device_name || b.serial_no || '-' }}</td>
              <td>{{ b.provider || '-' }}</td>
              <td>{{ b.business_type || '-' }}</td>
              <td>{{ b.gpo_code || '-' }}</td>
              <td>
                <label class="toggle-switch">
                  <input type="checkbox" :checked="b.status === 'active'" @change="toggleBindingStatus(b)" />
                  <span class="toggle-slider"></span>
                </label>
              </td>
              <td><StatusBadge :status="b.status" /></td>
              <td>{{ b.remark || '-' }}</td>
              <td>
                <div class="row-actions">
                  <button @click="startEditBinding(b)">Edit</button>
                  <button class="danger" @click="deleteBinding(b)">Delete</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

    </section>

    <!-- ══ Groups ══ -->
    <section v-if="tab === 'groups'" class="stack">
      <div class="panel" style="display:flex;gap:10px;align-items:flex-end;flex-wrap:wrap">
        <label style="display:grid;gap:4px;font-size:12px;font-weight:700;color:#475569">
          Group Name
          <input v-model.trim="groupForm.groupName" style="width:180px" placeholder="Name" />
        </label>
        <label style="display:grid;gap:4px;font-size:12px;font-weight:700;color:#475569">
          Sort
          <input v-model.number="groupForm.sortNum" type="number" style="width:80px" />
        </label>
        <LoadingButton :loading="actioning" @click="loadGroups">Refresh</LoadingButton>
        <LoadingButton class="primary" :loading="actioning" @click="addGroup">Add Group</LoadingButton>
        <LoadingButton :loading="actioning" :disabled="!groupForm.editId" @click="editGroup">Update Selected</LoadingButton>
        <button class="danger" :disabled="!groupForm.editId" @click="deleteGroup">Delete Selected</button>
        <button v-if="groupForm.editId" @click="clearGroupForm">Clear</button>
      </div>
      <div class="panel">
        <table>
          <thead>
            <tr><th>Group ID</th><th>Name</th><th>Sort</th><th>Actions</th></tr>
          </thead>
          <tbody>
            <tr v-if="!groups.length">
              <td colspan="4" style="text-align:center;color:#94a3b8;padding:32px">Click Refresh to load groups.</td>
            </tr>
            <tr v-for="g in groups" :key="g.groupId || g.id" :class="{ 'row-selected': groupForm.editId === (g.groupId || g.id) }">
              <td>{{ g.groupId || g.id }}</td>
              <td>{{ g.groupName || g.name }}</td>
              <td>{{ g.sortNum ?? g.sort_num ?? '-' }}</td>
              <td>
                <div class="row-actions">
                  <button @click="selectGroup(g)">Edit</button>
                  <button class="danger" @click="deleteGroupItem(g)">Delete</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
        <JsonResultPanel :data="lastResult" style="margin-top:8px" />
      </div>
    </section>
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
        <input v-model.trim="appDialog.input" :placeholder="appDialog.action === 'install' ? 'appId' : 'com.example.app'" @keyup.enter="runAppAction" />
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

  <!-- ── Profile Edit Modal ── -->
  <div v-if="profileEditModal.open" class="modal-overlay" @click.self="profileEditModal.open = false">
    <div class="modal" style="max-width:680px">
      <h3>Edit Profile — {{ profileEditModal.id }}</h3>
      <div class="form-grid" style="margin-top:14px">
        <label>Name<input v-model.trim="profileEditModal.name" /></label>
        <label>Remark<input v-model.trim="profileEditModal.remark" /></label>
        <label>Group ID<input v-model.trim="profileEditModal.groupId" /></label>
        <label>Proxy Host<input v-model.trim="profileEditModal.host" /></label>
        <label>Proxy Port<input v-model.trim="profileEditModal.port" /></label>
        <label>Proxy Username<input v-model.trim="profileEditModal.proxyUserName" /></label>
        <label>Proxy Password<input v-model.trim="profileEditModal.proxyPassword" type="password" /></label>
        <label>IP Check Service<input v-model.trim="profileEditModal.ipCheckService" /></label>
        <label>UDP<select v-model="profileEditModal.udp"><option :value="true">true</option><option :value="false">false</option></select></label>
        <label>Timezone<input v-model.trim="profileEditModal.fp.timeZone" /></label>
        <label>TZ Offset<input v-model.trim="profileEditModal.fp.timeZoneOffset" /></label>
        <label>Language<input v-model.trim="profileEditModal.fp.localeLanguage" /></label>
        <label>Longitude<input v-model.trim="profileEditModal.fp.longitude" /></label>
        <label>Latitude<input v-model.trim="profileEditModal.fp.latitude" /></label>
        <label><span>IP → Position</span><input v-model="profileEditModal.fp.isIpCreatePosition" type="checkbox" /></label>
        <label><span>IP → Language</span><input v-model="profileEditModal.fp.isIpCreateLanguage" type="checkbox" /></label>
        <label><span>IP → Timezone</span><input v-model="profileEditModal.fp.isIpCreateTimeZone" type="checkbox" /></label>
      </div>
      <div class="modal-footer">
        <button @click="profileEditModal.open = false">Cancel</button>
        <LoadingButton class="primary" :loading="actioning" @click="submitProfileEdit">Update Profile</LoadingButton>
      </div>
      <JsonResultPanel :data="lastResult" style="margin-top:8px" />
    </div>
  </div>

  <!-- ── Create Profile Modal ── -->
  <div v-if="createModal.open" class="modal-overlay" @click.self="createModal.open = false">
    <div class="modal" style="max-width:680px">
      <h3>Create Profile</h3>
      <div class="form-grid" style="margin-top:14px">
        <label>Env Type<input v-model.trim="createModal.envType" /></label>
        <label>Compute Type<input v-model.trim="createModal.computeType" /></label>
        <label>Region ID<input v-model.trim="createModal.regionId" /></label>
        <label>Name<input v-model.trim="createModal.name" /></label>
        <label>Remark<input v-model.trim="createModal.remark" /></label>
        <label>Group ID<input v-model.trim="createModal.groupId" /></label>
        <label>Proxy Host<input v-model.trim="createModal.host" /></label>
        <label>Proxy Port<input v-model.trim="createModal.port" /></label>
        <label>Proxy Username<input v-model.trim="createModal.proxyUserName" /></label>
        <label>Proxy Password<input v-model.trim="createModal.proxyPassword" type="password" /></label>
        <label>IP Check Service<input v-model.trim="createModal.ipCheckService" /></label>
        <label>UDP<select v-model="createModal.udp"><option :value="true">true</option><option :value="false">false</option></select></label>
        <label>Timezone<input v-model.trim="createModal.fp.timeZone" /></label>
        <label>TZ Offset<input v-model.trim="createModal.fp.timeZoneOffset" /></label>
        <label>Language<input v-model.trim="createModal.fp.localeLanguage" /></label>
        <label>Longitude<input v-model.trim="createModal.fp.longitude" /></label>
        <label>Latitude<input v-model.trim="createModal.fp.latitude" /></label>
        <label><span>IP → Position</span><input v-model="createModal.fp.isIpCreatePosition" type="checkbox" /></label>
        <label><span>IP → Language</span><input v-model="createModal.fp.isIpCreateLanguage" type="checkbox" /></label>
        <label><span>IP → Timezone</span><input v-model="createModal.fp.isIpCreateTimeZone" type="checkbox" /></label>
      </div>
      <div class="modal-footer">
        <button @click="createModal.open = false">Cancel</button>
        <LoadingButton class="primary" :loading="actioning" @click="submitCreateProfile">Create Profile</LoadingButton>
      </div>
      <JsonResultPanel :data="lastResult" style="margin-top:8px" />
    </div>
  </div>

  <!-- ── Edit Binding Modal ── -->
  <div v-if="bindingEdit.id" class="modal-overlay" @click.self="bindingEdit.id = null">
    <div class="modal">
      <h3>Edit Binding — {{ bindingEdit.device_name || bindingEdit.id }}</h3>
      <form class="form-grid" style="margin-top:14px" @submit.prevent="saveBinding">
        <label>Device Name<input v-model.trim="bindingEdit.device_name" /></label>
        <label>Business Type<input v-model.trim="bindingEdit.business_type" /></label>
        <label>GPO Code<input v-model.trim="bindingEdit.gpo_code" placeholder="e.g. GPO-001" /></label>
        <label>Status
          <select v-model="bindingEdit.status">
            <option value="active">active</option>
            <option value="disabled">disabled</option>
            <option value="maintenance">maintenance</option>
            <option value="error">error</option>
          </select>
        </label>
        <label class="wide">Remark<input v-model.trim="bindingEdit.remark" /></label>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button type="button" @click="bindingEdit.id = null">Cancel</button>
          <LoadingButton class="primary" type="submit" :loading="savingBinding">Save</LoadingButton>
        </div>
      </form>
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

const TABS = [
  { key: 'cloud', label: 'Cloud Phones' },
  { key: 'bindings', label: 'Payout Bindings' },
  { key: 'groups', label: 'Groups' }
]

const tab = ref('cloud')

// ── Cloud Phones state ──
const provider = ref('')
const phones = ref([])
const groups = ref([])
const loadingPhones = ref(false)
const actioning = ref(false)
const lastResult = ref(null)
const screenshotUrl = ref('')
const adbInfo = ref(null)
const loadError = ref('')
const phoneFilters = reactive({ keyword: '' })

// Phone selection
const selection = ref(new Set())
const batchPanel = ref(null) // 'remark' | 'group' | 'proxy' | null
const batchParams = reactive({ remark: '', remarkType: '', groupId: '', host: '', port: '', proxyUserName: '', proxyPassword: '' })

const groupForm = reactive({ groupName: '', sortNum: 0, editId: null })

const adbDialog = reactive({ open: false, phoneId: '', command: '', loading: false, result: null })
const appDialog = reactive({ open: false, phoneId: '', action: '', input: '', loading: false, result: null })

const fpDefaults = () => ({
  isIpCreatePosition: false, isIpCreateLanguage: false, isIpCreateTimeZone: false,
  timeZone: '', timeZoneOffset: '', localeLanguage: '', longitude: '', latitude: ''
})
const profileEditModal = reactive({ open: false, id: '', name: '', remark: '', groupId: '', host: '', port: '', proxyUserName: '', proxyPassword: '', ipCheckService: '', udp: false, fp: fpDefaults() })
const createModal = reactive({ open: false, envType: '', computeType: '', regionId: '', name: '', remark: '', groupId: '', host: '', port: '', proxyUserName: '', proxyPassword: '', ipCheckService: '', udp: false, fp: fpDefaults() })

// ── Payout Bindings state ──
const bindings = ref([])
const syncing = ref(false)
const savingBinding = ref(false)
const bindingFilters = reactive({ keyword: '', status: '', business_type: '', group_name: '' })
const activeBindingFilters = reactive({ keyword: '', status: '', business_type: '', group_name: '' })
const bindingEdit = reactive({ id: null, device_name: '', business_type: 'gpo', gpo_code: '', status: 'active', remark: '' })

// ── Computed ──
const allSelected = computed(() => phones.value.length > 0 && phones.value.every(p => selection.value.has(p.id)))
const someSelected = computed(() => phones.value.some(p => selection.value.has(p.id)))

const appDialogTitle = computed(() => {
  return { launch: 'Launch App', close: 'Close App', install: 'Install App', uninstall: 'Uninstall App', clear: 'Clear App Data' }[appDialog.action] || 'App Action'
})

const adbConnectCmd = computed(() => {
  if (!adbInfo.value?.ip || !adbInfo.value?.port) return '-'
  return `adb connect ${adbInfo.value.ip}:${adbInfo.value.port}`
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

const filteredBindings = computed(() => {
  return bindings.value.filter(b => {
    const kw = activeBindingFilters.keyword.toLowerCase()
    if (kw && !`${b.serial_no} ${b.device_name} ${b.cloud_phone_id} ${b.sim_phone}`.toLowerCase().includes(kw)) return false
    if (activeBindingFilters.status && b.status !== activeBindingFilters.status) return false
    if (activeBindingFilters.business_type && b.business_type !== activeBindingFilters.business_type) return false
    if (activeBindingFilters.group_name && !(b.group_name || '').toLowerCase().includes(activeBindingFilters.group_name.toLowerCase())) return false
    return true
  })
})

// ── Helpers ──
function phoneId(phone) {
  return String(phone?.id || phone?.phoneId || phone?.deviceId || '')
}

function maskProxy(proxy) {
  if (!proxy) return '-'
  const p = typeof proxy === 'string' ? { host: proxy } : proxy
  const host = p.host || p.proxyHost || p.ip || ''
  const port = p.port || p.proxyPort || ''
  const user = p.proxyUserName || p.username || ''
  const hasPw = !!(p.proxyPassword || p.password)
  return [host, port, user, hasPw ? '***' : ''].filter(Boolean).join(':') || '-'
}

function setResult(data) {
  lastResult.value = data
  const r = data?.result || data
  screenshotUrl.value = r?.url || r?.screenshot_url || r?.data?.url || ''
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

// Specific normalizer for /cloud-phone/devices response.
// api() unwraps {ok,data} → returns data.data, so the input here is:
// { provider, result: { code, data: { total, page, pageSize, items: [...] } } }
function normalizeCloudPhonesResponse(res) {
  const list =
    res?.result?.data?.items ??   // GeeLark v1 primary path
    res?.result?.data?.list ??    // alt key
    res?.result?.items ??
    res?.result?.list ??
    res?.items ??
    res?.list ??
    []
  const total =
    res?.result?.data?.total ??
    res?.result?.total ??
    res?.total ??
    (Array.isArray(list) ? list.length : 0)
  return { list: Array.isArray(list) ? list : [], total }
}

function normalizeList(data) {
  if (Array.isArray(data)) return data
  if (!data) return []
  const inner = data.list ?? data.items ?? data.devices ?? data.data ?? data.records
  if (Array.isArray(inner)) return inner
  if (inner && typeof inner === 'object') return normalizeList(inner)
  return []
}

function normalizePhone(raw) {
  const eq = raw.equipmentInfo || {}
  const fp = raw.cloudPhonesFingerPrint || {}
  const grp = raw.group || {}
  return {
    ...raw,
    id: String(raw.id || raw.phoneId || raw.deviceId || ''),
    serialName: raw.serialName || raw.name || raw.device_name || '',
    serialNo: raw.serialNo || raw.serial_no || '',
    status: raw.status ?? '',
    group_name: raw.groupName || raw.group_name || grp.groupName || grp.name || '',
    remark: raw.remark || '',
    phoneNumber: eq.phoneNumber || raw.phoneNumber || raw.phone_number || '',
    osVersion: eq.osVersion || raw.osVersion || raw.os_version || '',
    brand: eq.deviceBrand || eq.brand || raw.brand || '',
    model: eq.deviceModel || eq.model || raw.model || '',
    timeZone: eq.timeZone || fp.timeZone || raw.timeZone || raw.time_zone || '',
    language: eq.language || fp.localeLanguage || raw.language || raw.localeLanguage || '',
    country: eq.countryName || raw.countryName || raw.country || raw.countryCode || '',
    rpaStatus: raw.rpaStatus || ''
  }
}

function normalizeGroups(result) {
  if (!result) return []
  if (Array.isArray(result)) return result
  const inner = result.data || result
  if (Array.isArray(inner)) return inner
  return inner?.list || inner?.groupList || inner?.groups || []
}

function applyFilters() {
  Object.assign(activeBindingFilters, bindingFilters)
}

// ── Phone selection ──
function togglePhone(id) {
  const s = new Set(selection.value)
  if (s.has(id)) s.delete(id)
  else s.add(id)
  selection.value = s
}

function toggleAll() {
  if (allSelected.value) {
    selection.value = new Set()
  } else {
    selection.value = new Set(phones.value.map(p => p.id))
  }
}

function clearSelection() {
  selection.value = new Set()
  batchPanel.value = null
}

function expandBatch(panel) {
  batchPanel.value = batchPanel.value === panel ? null : panel
}

function getSelectedIds() {
  return [...selection.value]
}

// ── Batch operations ──
async function batchOp(endpoint) {
  const ids = getSelectedIds()
  if (!ids.length) return
  actioning.value = true
  try {
    if (endpoint === 'adb/enable') {
      const data = await api('/cloud-phone/devices/adb/enable', { method: 'POST', body: JSON.stringify({ ids }) })
      setResult(data); toast('ADB enabled', 'success')
    } else if (endpoint === 'adb/disable') {
      const data = await api('/cloud-phone/devices/adb/disable', { method: 'POST', body: JSON.stringify({ ids }) })
      setResult(data); toast('ADB disabled', 'success')
    } else {
      // Per-phone operations run in parallel
      await Promise.allSettled(ids.map(id =>
        api(`/cloud-phone/devices/${encodeURIComponent(id)}/${endpoint}`, { method: 'POST', body: JSON.stringify({}) })
      ))
      toast(`${endpoint} sent to ${ids.length} phone(s)`, 'success')
      if (['start', 'restart', 'shutdown'].includes(endpoint)) await loadPhones()
    }
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function batchConfirm(label, msg, endpoint) {
  if (!confirm(`${msg}\n\nThis action cannot be undone.`)) return
  if (endpoint === 'delete') {
    actioning.value = true
    try {
      const data = await api('/cloud-phone/devices/delete', { method: 'POST', body: JSON.stringify({ ids: getSelectedIds() }) })
      setResult(data); toast('Batch delete done', 'success')
      clearSelection()
      await loadPhones()
    } catch (err) {
      toast(err.message, 'error')
    } finally {
      actioning.value = false
    }
  } else {
    await batchOp(endpoint)
  }
}

async function submitBatch(type) {
  const ids = getSelectedIds()
  if (!ids.length) return
  actioning.value = true
  try {
    if (type === 'remark') {
      const data = await api('/cloud-phone/batch/remark', { method: 'POST', body: JSON.stringify({ phoneIds: ids, remark: batchParams.remark, remarkType: batchParams.remarkType }) })
      setResult(data); toast('Batch remark updated', 'success')
    } else if (type === 'group') {
      const data = await api('/cloud-phone/batch/group', { method: 'POST', body: JSON.stringify({ phoneIds: ids, groupId: batchParams.groupId }) })
      setResult(data); toast('Batch group updated', 'success')
    } else if (type === 'proxy') {
      const { remark, remarkType, groupId, ...proxyPayload } = batchParams
      const data = await api('/cloud-phone/batch/proxy', { method: 'POST', body: JSON.stringify({ phoneIds: ids, ...proxyPayload }) })
      setResult(data); toast('Batch proxy updated', 'success')
    }
    batchPanel.value = null
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

// ── Action Dropdown ──
function makeActions(phone) {
  const id = phoneId(phone)
  return [
    {
      label: 'Power',
      items: [
        { label: 'Start', action: () => doAction('start', id, true) },
        { label: 'Running', action: () => doAction('running', id) },
        { label: 'Suspend', action: () => doAction('suspend', id) },
        { label: 'Restart', action: () => doAction('restart', id, true) },
        { label: 'Shutdown', danger: true, action: () => dangerAction('Shutdown this cloud phone?', () => doAction('shutdown', id, true)) }
      ]
    },
    {
      label: 'ADB',
      items: [
        { label: 'Enable ADB', action: () => doAction('adb/enable', id) },
        { label: 'Get ADB', action: () => doGetAdb(id) },
        { label: 'Disable ADB', action: () => doAction('adb/disable', id) },
        { label: 'ADB Command', action: () => openAdbDialog(phone) }
      ]
    },
    {
      label: 'Apps',
      items: [
        { label: 'Installed Apps', action: () => doAction('installed-apps', id) },
        { label: 'Launch App', action: () => openAppDialog(phone, 'launch') },
        { label: 'Close App', action: () => openAppDialog(phone, 'close') },
        { label: 'Install App', action: () => openAppDialog(phone, 'install') },
        { label: 'Uninstall App', danger: true, action: () => openAppDialog(phone, 'uninstall') },
        { label: 'Clear App Data', danger: true, action: () => openAppDialog(phone, 'clear') }
      ]
    },
    {
      label: 'Profile',
      items: [
        { label: 'Detail', action: () => loadDetail(id) },
        { label: 'Edit Profile', action: () => openProfileEdit(phone) },
        { label: 'Root On', action: () => doRoot(id, true) },
        { label: 'Root Off', action: () => doRoot(id, false) },
        { label: 'Screenshot', action: () => doAction('screenshot', id) },
        { label: 'Recover Profile', danger: true, action: () => dangerAction('Recover this profile? This may reset data.', () => doAction('recover', id)) }
      ]
    }
  ]
}

function dangerAction(msg, fn) {
  if (confirm(msg + '\n\nThis is a dangerous operation. Continue?')) fn()
}

// ── Cloud Phone API actions ──
async function doAction(endpoint, id, reload = false) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/${endpoint}`, { method: 'POST', body: JSON.stringify({}) })
    setResult(data)
    toast(`${endpoint} OK`, 'success')
    if (reload) await loadPhones()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function doRoot(id, enable) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/root`, { method: 'POST', body: JSON.stringify({ enable }) })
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
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/adb/get`, { method: 'POST', body: JSON.stringify({}) })
    setResult(data)
    adbInfo.value = findAdbFields(data?.result || data)
    toast('ADB info loaded', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function loadDetail(id) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}`)
    setResult(data)
    toast('Detail loaded', 'info')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

function openAdbDialog(phone) {
  Object.assign(adbDialog, { open: true, phoneId: phoneId(phone), command: '', result: null })
}

async function runAdb() {
  if (!adbDialog.command.trim()) { toast('Enter a command', 'warning'); return }
  adbDialog.loading = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(adbDialog.phoneId)}/adb`, { method: 'POST', body: JSON.stringify({ command: adbDialog.command }) })
    adbDialog.result = data?.result || data
    toast('ADB command executed', 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    adbDialog.loading = false
  }
}

function openAppDialog(phone, action) {
  Object.assign(appDialog, { open: true, phoneId: phoneId(phone), action, input: '', result: null })
}

async function runAppAction() {
  if (!appDialog.input.trim()) { toast('Input required', 'warning'); return }
  if (['uninstall', 'clear'].includes(appDialog.action)) {
    if (!confirm(`${appDialogTitle.value} "${appDialog.input}"?\n\nThis action cannot be undone.`)) return
  }
  const id = appDialog.phoneId
  const pkg = appDialog.input.trim()
  const ep = {
    launch: ['apps/launch', { packageName: pkg }],
    close: ['apps/close', { packageName: pkg }],
    install: ['apps/install', { appId: pkg }],
    uninstall: ['apps/uninstall', { packageName: pkg }],
    clear: ['apps/clear-data', { packageName: pkg }]
  }[appDialog.action]
  if (!ep) return
  appDialog.loading = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/${ep[0]}`, { method: 'POST', body: JSON.stringify(ep[1]) })
    appDialog.result = data?.result || data
    toast(`${appDialogTitle.value} OK`, 'success')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    appDialog.loading = false
  }
}

function openProfileEdit(phone) {
  Object.assign(profileEditModal, { open: true, id: phoneId(phone), name: phone.serialName || '', remark: phone.remark || '', groupId: phone.groupId || '', host: '', port: '', proxyUserName: '', proxyPassword: '', ipCheckService: '', udp: false, fp: fpDefaults() })
}

function openCreateProfile() {
  createModal.open = true
}

async function submitProfileEdit() {
  if (!profileEditModal.id) { toast('Phone ID required', 'warning'); return }
  actioning.value = true
  try {
    const { open, id, fp, ...rest } = profileEditModal
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/profile`, { method: 'POST', body: JSON.stringify({ ...rest, cloudPhonesFingerPrint: fp }) })
    setResult(data)
    toast('Profile updated', 'success')
    profileEditModal.open = false
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function submitCreateProfile() {
  actioning.value = true
  try {
    const { open, fp, ...rest } = createModal
    const data = await api('/cloud-phone/profiles', { method: 'POST', body: JSON.stringify({ ...rest, cloudPhonesFingerPrint: fp }) })
    setResult(data)
    toast('Profile created', 'success')
    createModal.open = false
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

// ── Cloud Phone load ──
async function loadProvider() {
  try {
    const data = await api('/cloud-phone/provider')
    provider.value = data.provider || ''
  } catch { /* ignore */ }
}

async function loadPhones() {
  loadingPhones.value = true
  loadError.value = ''
  try {
    const params = new URLSearchParams()
    if (phoneFilters.keyword) params.append('keyword', phoneFilters.keyword)
    const data = await api(`/cloud-phone/devices?${params}`)
    provider.value = data.provider || provider.value
    // Surface GeeLark-level errors (code != 0)
    const raw = data.result
    if (raw && typeof raw === 'object' && 'code' in raw && raw.code !== 0) {
      throw new Error(`GeeLark error ${raw.code}: ${raw.msg || raw.message || 'unknown error'}`)
    }
    const { list } = normalizeCloudPhonesResponse(data)
    phones.value = list.map(normalizePhone)
    toast(`Loaded ${phones.value.length} phone(s)`, 'info')
  } catch (err) {
    loadError.value = err.message
    toast(err.message, 'error')
  } finally {
    loadingPhones.value = false
  }
}

// ── Groups ──
async function loadGroups() {
  actioning.value = true
  try {
    const data = await api('/cloud-phone/groups')
    groups.value = normalizeGroups(data?.result)
    lastResult.value = data
    toast(`Loaded ${groups.value.length} groups`, 'info')
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

function selectGroup(g) {
  groupForm.editId = g.groupId || g.id
  groupForm.groupName = g.groupName || g.name || ''
  groupForm.sortNum = g.sortNum ?? g.sort_num ?? 0
}

function clearGroupForm() {
  groupForm.editId = null; groupForm.groupName = ''; groupForm.sortNum = 0
}

async function addGroup() {
  if (!groupForm.groupName.trim()) { toast('Group name required', 'warning'); return }
  actioning.value = true
  try {
    const data = await api('/cloud-phone/groups', { method: 'POST', body: JSON.stringify({ groupName: groupForm.groupName, sortNum: groupForm.sortNum }) })
    setResult(data); toast('Group added', 'success'); clearGroupForm(); await loadGroups()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function editGroup() {
  if (!groupForm.editId || !groupForm.groupName.trim()) { toast('Select a group and enter a name', 'warning'); return }
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/groups/${encodeURIComponent(groupForm.editId)}`, { method: 'POST', body: JSON.stringify({ groupName: groupForm.groupName, sortNum: groupForm.sortNum }) })
    setResult(data); toast('Group updated', 'success'); clearGroupForm(); await loadGroups()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

async function deleteGroupItem(g) { selectGroup(g); await deleteGroup() }

async function deleteGroup() {
  if (!groupForm.editId) { toast('Select a group first', 'warning'); return }
  if (!confirm(`Delete group "${groupForm.groupName || groupForm.editId}"?\n\nThis action cannot be undone.`)) return
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/groups/${encodeURIComponent(groupForm.editId)}/delete`, { method: 'POST', body: JSON.stringify({}) })
    setResult(data); toast('Group deleted', 'success'); clearGroupForm(); await loadGroups()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    actioning.value = false
  }
}

// ── Payout Bindings ──
function normalizeBindingStatus(s) {
  if (s === 0 || s === '0') return 'disabled'
  if (s === 1 || s === '1') return 'active'
  return s || 'active'
}

async function loadBindings() {
  try {
    const data = await api('/cloud-phone-bindings')
    bindings.value = (data.list || []).map(b => ({ ...b, status: normalizeBindingStatus(b.status) }))
  } catch (err) {
    toast(err.message, 'error')
  }
}

async function syncBindings() {
  syncing.value = true
  try {
    const data = await api('/cloud-phone-bindings/sync-from-provider', { method: 'POST', body: JSON.stringify({ page: 1, pageSize: 200 }) })
    toast(`Synced ${data.synced} of ${data.total} devices from ${data.provider}`, 'success')
    await loadBindings()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    syncing.value = false
  }
}

function startEditBinding(b) {
  Object.assign(bindingEdit, {
    id: b.id, device_name: b.device_name || '',
    business_type: b.business_type || 'gpo',
    gpo_code: b.gpo_code || '',
    status: b.status || 'active', remark: b.remark || ''
  })
}

async function saveBinding() {
  savingBinding.value = true
  try {
    const { id, ...payload } = bindingEdit
    await api(`/cloud-phone-bindings/${encodeURIComponent(id)}`, { method: 'POST', body: JSON.stringify(payload) })
    toast('Binding saved', 'success')
    bindingEdit.id = null
    await loadBindings()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    savingBinding.value = false
  }
}

async function toggleBindingStatus(b) {
  const status = b.status === 'disabled' ? 'active' : 'disabled'
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/status`, { method: 'POST', body: JSON.stringify({ status }) })
    toast(`Binding ${status}`, 'success')
    await loadBindings()
  } catch (err) {
    toast(err.message, 'error')
  }
}

async function deleteBinding(b) {
  if (!confirm(`Delete binding for ${b.device_name || b.cloud_phone_id}?\n\nThis action cannot be undone.`)) return
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/delete`, { method: 'POST', body: JSON.stringify({}) })
    toast('Binding deleted', 'success')
    await loadBindings()
  } catch (err) {
    toast(err.message, 'error')
  }
}


// ── Lifecycle ──
async function refresh() {
  if (tab.value === 'cloud') { await loadProvider(); await loadPhones() }
  if (tab.value === 'bindings') await loadBindings()
  if (tab.value === 'groups') await loadGroups()
}

onMounted(async () => {
  await loadProvider()
  await Promise.all([loadPhones(), loadBindings()])
})

defineExpose({ refresh })
</script>
