<template>
  <div class="stack">

    <!-- ══ Stats ══ -->
    <div class="stat-cards">
      <div class="stat-card"><div class="stat-value">{{ stats.total }}</div><div class="stat-label">{{ $t('devices.total') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#16a34a">{{ stats.active }}</div><div class="stat-label">{{ $t('devices.active') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#1d4ed8">{{ stats.running }}</div><div class="stat-label">{{ $t('devices.running') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#64748b">{{ stats.disabled }}</div><div class="stat-label">{{ $t('devices.disabled') }}</div></div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar" style="flex-wrap:wrap">
      <LoadingButton class="primary" :loading="syncing" @click="syncBindings">{{ $t('devices.syncFromGeeLark') }}</LoadingButton>
      <button @click="loadAll">{{ $t('common.refresh') }}</button>
      <input v-model.trim="filters.keyword" :placeholder="$t('devices.searchPlaceholder')" style="max-width:200px" @keyup.enter="applyFilters" />
      <select v-model="filters.device_status" style="max-width:130px">
        <option value="">{{ $t('devices.allDevice') }}</option>
        <option value="running">{{ $t('devices.running') }}</option>
        <option value="starting">{{ $t('devices.starting') }}</option>
        <option value="offline">{{ $t('devices.offline') }}</option>
        <option value="expired">{{ $t('devices.expired') }}</option>
      </select>
      <button @click="applyFilters">{{ $t('common.filter') }}</button>
      <button @click="resetFilters">{{ $t('common.reset') }}</button>
      <span v-if="filtered.length !== bindings.length" style="color:#64748b;font-size:13px">
        {{ filtered.length }} / {{ bindings.length }}
      </span>

      <template v-if="selectedIds.length">
        <span style="color:#64748b;font-size:13px;padding:0 4px">{{ $t('devices.selected', { n: selectedIds.length }) }}</span>
        <button @click="openBatchModal('remark')">{{ $t('devices.setRemark') }}</button>
        <button @click="openBatchModal('group')">{{ $t('devices.setGroup') }}</button>
        <button @click="openBatchModal('proxy')">{{ $t('devices.setProxy') }}</button>
        <LoadingButton :loading="actioning" @click="batchEnableAdb">{{ $t('devices.enableAdb') }}</LoadingButton>
        <LoadingButton :loading="actioning" @click="batchDisableAdb">{{ $t('devices.disableAdb') }}</LoadingButton>
        <button class="danger" @click="batchDelete">{{ $t('common.delete') }}</button>
      </template>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th style="width:36px">
              <input type="checkbox" :checked="allSelected" :indeterminate.prop="someSelected" @change="toggleSelectAll" />
            </th>
            <th class="th-sort" @click="sortBy('serial_no')">{{ $t('devices.serialNo') }}<span class="sort-ind">{{ sortArrow('serial_no') }}</span></th>
            <th class="th-sort" @click="sortBy('gpo_account_mobile')">{{ $t('devices.protocolAccount') }}<span class="sort-ind">{{ sortArrow('gpo_account_mobile') }}</span></th>
            <th class="th-sort" @click="sortBy('dispatch_mode')">{{ $t('devices.mode') }}<span class="sort-ind">{{ sortArrow('dispatch_mode') }}</span></th>
            <th>{{ $t('devices.gpoParams') }}</th>
            <th class="th-sort" @click="sortBy('group_name')">{{ $t('devices.group') }}<span class="sort-ind">{{ sortArrow('group_name') }}</span></th>
            <th>{{ $t('devices.deviceStatus') }}</th>
            <th>{{ $t('common.actions') }}</th>
            <th>{{ $t('common.remark') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!filtered.length">
            <td colspan="8" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('devices.noDevicesFound') }}</td>
          </tr>
          <tr v-for="b in pagedBindings" :key="b.id" :class="{ selected: selectedIds.includes(b.id) }">
            <td><input type="checkbox" :checked="selectedIds.includes(b.id)" @change="toggleSelect(b)" /></td>
            <td style="font-family:monospace;font-size:12px;font-weight:600">{{ b.serial_no || '—' }}</td>
            <td style="font-size:12px">
              <template v-if="b.gpo_account_mobile">
                <div style="font-family:monospace;font-weight:600">{{ simToMobile(b.gpo_account_mobile) }}</div>
                <div v-if="b.gpo_code" style="font-family:monospace;color:#64748b;font-size:11px">{{ b.gpo_code }}</div>
              </template>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <td>
              <template v-if="b.gpo_device_id">
                <span style="font-size:12px;background:#f3e8ff;color:#6b21a8;padding:4px 10px;border-radius:6px;font-weight:600">
                  {{ $t('devices.protocolMode') }}
                </span>
              </template>
              <span v-else-if="b.cloud_phone_id"
                    style="font-size:11px;background:#dbeafe;color:#2563eb;padding:2px 6px;border-radius:4px">
                GeeLark
              </span>
              <span v-else style="color:#94a3b8;font-size:12px">—</span>
            </td>
            <td style="font-size:11px;min-width:120px">
              <template v-if="b.gpo_device_id">
                <div style="color:#16a34a;font-weight:600;margin-bottom:2px">✓ {{ $t('devices.paramsSet') }}</div>
                <div style="font-family:monospace;color:#334155" :title="b.gpo_device_id">{{ b.gpo_device_id.slice(0,10) }}…</div>
                <div v-if="b.gpo_lat" style="color:#64748b">{{ b.gpo_lat }}, {{ b.gpo_lng }}</div>
                <div v-if="b.gpo_app_version" style="color:#64748b">v{{ b.gpo_app_version }}</div>
                <div v-if="!b.gpo_lat || !b.gpo_app_version" style="color:#f59e0b">
                  {{ [!b.gpo_lat && 'GPS', !b.gpo_app_version && 'version'].filter(Boolean).join('/') }} {{ $t('devices.missing') }}
                </div>
              </template>
              <div v-else style="color:#dc2626">{{ $t('devices.notSet') }}</div>
            </td>
            <td>{{ b.group_name || '—' }}</td>
            <td><StatusBadge :status="deviceStatus(b)" /></td>
            <td>
              <div class="row-actions">
                <button @click="openDetail(b)">{{ $t('common.detail') }}</button>
                <button @click="startEdit(b)">{{ $t('common.edit') }}</button>
                <LoadingButton v-if="b.cloud_phone_id" :loading="syncingParamId === b.id" @click="syncParamsForRow(b)" style="font-size:12px">{{ $t('devices.syncParams') }}</LoadingButton>
                <LoadingButton v-if="b.sim_phone && !b.protocol_account_id" :loading="generatingAccountId === b.id" class="primary" @click="generateProtocolAccount(b)" style="font-size:12px">{{ $t('devices.generateProtocolAccount') }}</LoadingButton>
                <span v-if="b.sim_phone && b.protocol_account_id" style="font-size:11px;color:#16a34a">✓ {{ $t('devices.linked') }}</span>
                <ActionDropdown :groups="makeDeviceActions(b)" />
                <button class="danger" @click="deleteBinding(b)">{{ $t('common.delete') }}</button>
              </div>
            </td>
            <td>{{ b.remark || '—' }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="panel">
      <Pagination v-model:page="page" v-model:page-size="pageSize" :total="sortedFiltered.length" />
    </div>

  </div>

  <!-- ══ Detail Modal ══ -->
  <div v-if="detailItem" class="modal-overlay" @click.self="detailItem = null">
    <div class="modal" style="width:min(680px,92vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('devices.detailTitle', { code: detailItem.gpo_account_mobile || detailItem.cloud_phone_id }) }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:14px;font-size:13px">
        <div><span style="color:#64748b">{{ $t('devices.cloudPhoneId') }}</span><div>{{ detailItem.cloud_phone_id || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.serialNo') }}</span><div>{{ detailItem.serial_no || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.provider') }}</span><div>{{ detailItem.provider || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.business') }}</span><div>{{ detailItem.business_type || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.os') }}</span><div>{{ detailItem.os_version || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.brandModel') }}</span><div>{{ [detailItem.device_brand, detailItem.device_model].filter(Boolean).join(' / ') || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.proxy') }}</span><div style="font-family:monospace;font-size:12px">{{ detailItem.proxy_host || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.countryTz') }}</span><div>{{ [detailItem.country_name, detailItem.time_zone].filter(Boolean).join(' / ') || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.gpoAccount') }}</span><div>
          <span v-if="detailItem.gpo_account_mobile">{{ detailItem.gpo_account_mobile }}</span>
          <span v-else-if="simToMobile(detailItem.sim_phone)">{{ simToMobile(detailItem.sim_phone) }}<span style="color:#94a3b8;font-size:11px;margin-left:4px">{{ $t('devices.derivedFromSim') }}</span></span>
          <span v-else>—</span>
        </div></div>
        <div><span style="color:#64748b">{{ $t('devices.simPhone') }}</span><div>{{ detailItem.sim_phone || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('devices.deviceStatus') }}</span><div><StatusBadge :status="deviceStatus(detailItem)" /></div></div>
        <div><span style="color:#64748b">{{ $t('devices.lastSync') }}</span><div>{{ fmtTime(detailItem.last_sync_at) }}</div></div>
        <!-- Protocol fields -->
        <template v-if="detailItem.gpo_device_id">
          <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;margin:4px 0"></div>
          <div style="grid-column:1/-1;font-size:11px;font-weight:600;color:#16a34a;text-transform:uppercase">{{ $t('devices.gpoProtocolMode') }}</div>
          <div style="grid-column:1/-1"><span style="color:#64748b">Device ID</span><div style="font-family:monospace;font-size:12px">{{ detailItem.gpo_device_id }}</div></div>
          <div><span style="color:#64748b">{{ $t('devices.coordinates') }}</span><div>{{ detailItem.gpo_lat }}, {{ detailItem.gpo_lng }}</div></div>
          <div><span style="color:#64748b">App Version</span><div>{{ detailItem.gpo_app_version || '—' }}</div></div>
          <div><span style="color:#64748b">{{ $t('devices.sessionTime') }}</span><div>{{ detailItem.gpo_session_at ? fmtTime(detailItem.gpo_session_at) : $t('devices.notLoggedIn') }}</div></div>
        </template>
      </div>
      <!-- GeeLark raw data diagnostic -->
      <div style="margin-top:14px;border-top:1px solid #e2e8f0;padding-top:12px">
        <div style="display:flex;align-items:center;gap:10px;margin-bottom:8px">
          <span style="font-size:12px;color:#64748b;font-weight:600">{{ $t('devices.geelarkRawData') }}</span>
          <LoadingButton style="font-size:12px;padding:3px 10px" :loading="fetchingAppId" @click="fetchRawGeelarkData">{{ $t('devices.read') }}</LoadingButton>
        </div>
        <pre v-if="appIdResult" style="font-size:11px;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;padding:10px;white-space:pre-wrap;word-break:break-all;user-select:text;max-height:300px;overflow-y:auto">{{ appIdResult }}</pre>
      </div>
      <div class="modal-footer">
        <button @click="detailItem = null; appIdResult = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ Edit Binding Modal ══ -->
  <div v-if="editForm.id" class="modal-overlay" @click.self="editForm.id = null">
    <div class="modal" style="width:min(600px,92vw)">
      <h3>{{ $t('devices.editBindingTitle', { code: editForm.gpo_account_mobile || editForm.id }) }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">
        <!-- GPO Protocol fields -->
        <div style="grid-column:1/-1;border-top:1px solid #e2e8f0;margin:4px 0;padding-top:8px">
          <div style="font-size:11px;font-weight:600;color:#64748b;text-transform:uppercase;margin-bottom:8px">
            {{ $t('devices.gpoProtocolParams') }}
            <span v-if="editForm.gpo_device_id" style="background:#dcfce7;color:#16a34a;padding:1px 6px;border-radius:4px;margin-left:4px">{{ $t('common.enabled') }}</span>
            <span v-else style="color:#94a3b8;font-weight:400;margin-left:4px">{{ $t('devices.leaveEmptyForGeelark') }}</span>
          </div>
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px">
            <div style="grid-column:1/-1;display:flex;flex-direction:column;gap:4px">
              <span style="font-size:12px;font-weight:600;color:#374151">Device ID (gpo_device_id)</span>
              <div style="display:flex;gap:8px;align-items:center">
                <input v-model.trim="editForm.gpo_device_id" placeholder="e.g. abc123def456" style="flex:1;margin:0" />
                <LoadingButton :loading="fetchingAndroidId" @click="fetchAndroidId" style="white-space:nowrap;font-size:12px">
                  {{ $t('devices.getAndroidId') }}
                </LoadingButton>
              </div>
              <span v-if="androidIdMsg" :style="`font-size:11px;${androidIdMsg.startsWith('✓') ? 'color:#16a34a' : 'color:#dc2626'}`">{{ androidIdMsg }}</span>
            </div>
            <label>{{ $t('devices.latitude') }}<input v-model.trim="editForm.gpo_lat" placeholder="e.g. 14.5995" /></label>
            <label>{{ $t('devices.longitude') }}<input v-model.trim="editForm.gpo_lng" placeholder="e.g. 120.9842" /></label>
            <label style="grid-column:1/-1">App Version<input v-model.trim="editForm.gpo_app_version" placeholder="e.g. 1.2.3" /></label>
            <div style="grid-column:1/-1;display:flex;align-items:center;gap:10px;flex-wrap:wrap">
              <LoadingButton :loading="syncingParams" @click="syncDeviceParams(editForm.id)">
                🔄 {{ $t('devices.syncFromGeelark') }}
              </LoadingButton>
              <span v-if="syncResult" style="font-size:12px;color:#16a34a">{{ syncResult }}</span>
              <span v-if="syncError"  style="font-size:12px;color:#dc2626">{{ syncError }}</span>
            </div>
          </div>
        </div>

        <label style="grid-column:1/-1">{{ $t('devices.remarkLabel') }}<input v-model.trim="editForm.remark" /></label>

        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="editForm.id = null">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="savingEdit" @click="saveBinding">{{ $t('common.save') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ Profile Edit Modal (GeeLark) ══ -->
  <div v-if="profileEditOpen" class="modal-overlay" @click.self="profileEditOpen = false">
    <div class="modal" style="width:min(720px,92vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('devices.editGeeLarkTitle', { name: profileEdit.name || profileEdit.id }) }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">
        <label>{{ $t('devices.nameLabel') }}<input v-model.trim="profileEdit.name" /></label>
        <label>{{ $t('common.remark') }}<input v-model.trim="profileEdit.remark" /></label>
        <label>{{ $t('devices.groupId') }}<input v-model.trim="profileEdit.groupId" /></label>
        <label>{{ $t('devices.ipCheckService') }}<input v-model.trim="profileEdit.ipCheckService" /></label>
        <label>{{ $t('devices.proxyHost') }}<input v-model.trim="profileEdit.host" /></label>
        <label>{{ $t('devices.proxyPort') }}<input v-model.trim="profileEdit.port" /></label>
        <label>{{ $t('devices.proxyUsername') }}<input v-model.trim="profileEdit.proxyUserName" /></label>
        <label>{{ $t('devices.proxyPassword') }}<input v-model.trim="profileEdit.proxyPassword" type="password" /></label>
        <label>{{ $t('devices.timezone') }}<input v-model.trim="profileEdit.fp.timeZone" /></label>
        <label>{{ $t('devices.language') }}<input v-model.trim="profileEdit.fp.localeLanguage" /></label>
        <label style="flex-direction:row;align-items:center;gap:8px">
          <input v-model="profileEdit.fp.isIpCreatePosition" type="checkbox" style="width:auto" /><span>{{ $t('devices.ipPosition') }}</span>
        </label>
        <label style="flex-direction:row;align-items:center;gap:8px">
          <input v-model="profileEdit.fp.isIpCreateLanguage" type="checkbox" style="width:auto" /><span>{{ $t('devices.ipLanguage') }}</span>
        </label>
        <label style="flex-direction:row;align-items:center;gap:8px">
          <input v-model="profileEdit.fp.isIpCreateTimeZone" type="checkbox" style="width:auto" /><span>{{ $t('devices.ipTimezone') }}</span>
        </label>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="profileEditOpen = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="actioning" @click="submitProfileEdit">{{ $t('common.save') }}</LoadingButton>
        </div>
      </div>
      <JsonResultPanel :data="lastResult" style="margin-top:8px" />
    </div>
  </div>

  <!-- ══ Batch Modal ══ -->
  <div v-if="batchModal.open" class="modal-overlay" @click.self="batchModal.open = false">
    <div class="modal">
      <h3>{{ batchModalTitle }} — {{ selectedIds.length }} {{ $t('devices.device') }}</h3>
      <div class="form-grid" style="margin-top:14px">
        <template v-if="batchModal.type === 'remark'">
          <label>{{ $t('common.remark') }}<input v-model.trim="batchModal.remark" /></label>
          <label>{{ $t('devices.remarkType') }}<input v-model.trim="batchModal.remarkType" /></label>
        </template>
        <template v-if="batchModal.type === 'group'">
          <label class="wide">{{ $t('devices.groupLabel') }}
            <select v-model="batchModal.groupId">
              <option value="">{{ $t('devices.noneGroup') }}</option>
              <option v-for="g in groups" :key="g.groupId || g.id" :value="String(g.groupId || g.id)">
                {{ g.groupName || g.name }}
              </option>
            </select>
          </label>
        </template>
        <template v-if="batchModal.type === 'proxy'">
          <label>{{ $t('devices.proxyHost') }}<input v-model.trim="batchModal.host" /></label>
          <label>{{ $t('devices.proxyPort') }}<input v-model.trim="batchModal.port" /></label>
          <label>{{ $t('devices.proxyUsername') }}<input v-model.trim="batchModal.proxyUserName" /></label>
          <label>{{ $t('devices.proxyPassword') }}<input v-model.trim="batchModal.proxyPassword" type="password" /></label>
        </template>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="batchModal.open = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="actioning" @click="submitBatch">{{ $t('common.apply') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ ADB Modal ══ -->
  <div v-if="adbDialog.open" class="modal-overlay" @click.self="adbDialog.open = false">
    <div class="modal">
      <h3>{{ $t('devices.adbTitle', { id: adbDialog.phoneId }) }}</h3>
      <label style="display:grid;gap:6px;font-size:12px;font-weight:700;color:#475569;margin-bottom:12px">
        {{ $t('devices.command') }}
        <input v-model.trim="adbDialog.command" :placeholder="$t('devices.adbPlaceholder')" @keyup.enter="runAdb" />
      </label>
      <div class="modal-footer">
        <button @click="adbDialog.open = false">{{ $t('common.cancel') }}</button>
        <LoadingButton class="primary" :loading="adbDialog.loading" @click="runAdb">{{ $t('common.run') }}</LoadingButton>
      </div>
      <div v-if="adbDialog.result" class="adb-result"><pre>{{ JSON.stringify(adbDialog.result, null, 2) }}</pre></div>
    </div>
  </div>

  <!-- ══ App Modal ══ -->
  <div v-if="appDialog.open" class="modal-overlay" @click.self="appDialog.open = false">
    <div class="modal">
      <h3>{{ appDialogTitle }}</h3>
      <div style="margin-bottom:12px;color:#64748b;font-size:13px">{{ $t('devices.phoneLabel') }} {{ appDialog.phoneId }}</div>
      <label style="display:grid;gap:6px;font-size:12px;font-weight:700;color:#475569;margin-bottom:12px">
        {{ appDialog.action === 'install' ? $t('devices.appIdLabel') : $t('devices.packageNameLabel') }}
        <input v-model.trim="appDialog.input" @keyup.enter="runAppAction" />
      </label>
      <div class="modal-footer">
        <button @click="appDialog.open = false">{{ $t('common.cancel') }}</button>
        <LoadingButton :class="['uninstall','clear'].includes(appDialog.action) ? 'danger' : 'primary'" :loading="appDialog.loading" @click="runAppAction">{{ appDialogTitle }}</LoadingButton>
      </div>
      <div v-if="appDialog.result" class="adb-result"><pre>{{ JSON.stringify(appDialog.result, null, 2) }}</pre></div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, watch, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { api } from '../api'
import { useToast } from '../toast'
import StatusBadge from '../components/StatusBadge.vue'
import LoadingButton from '../components/LoadingButton.vue'
import Pagination from '../components/Pagination.vue'
import ActionDropdown from '../components/ActionDropdown.vue'
import JsonResultPanel from '../components/JsonResultPanel.vue'

const { t } = useI18n()
const { toast } = useToast()

function simToMobile(sim) {
  if (!sim) return null
  let s = sim.trim().replace(/\s+/g, '')
  if (s.startsWith('+63')) s = s.slice(3)
  else if (s.startsWith('63') && s.length === 12) s = s.slice(2)
  else if (s.startsWith('0')) s = s.slice(1)
  return s
}

function fmtTime(v) {
  if (!v) return '—'
  const d = new Date(v)
  if (isNaN(d)) return v
  return d.toLocaleString('zh-CN', { year:'numeric', month:'2-digit', day:'2-digit', hour:'2-digit', minute:'2-digit', second:'2-digit', hour12:false })
}

// ── Data ──────────────────────────────────────────────────────────────────────
const bindings = ref([])
const phonesMap = ref({})   // cloud_phone_id → normalised GeeLark phone
const syncing = ref(false)
const savingEdit = ref(false)
const actioning = ref(false)
const lastResult = ref(null)
const groups = ref([])
const protocolAccounts = ref([])

// ── Filters ───────────────────────────────────────────────────────────────────
const filters = reactive({ keyword: '', device_status: '' })
const activeFilters = reactive({ keyword: '', device_status: '' })

const filtered = computed(() => bindings.value.filter(b => {
  const kw = activeFilters.keyword.toLowerCase()
  if (kw && !`${b.gpo_account_mobile || ''} ${b.gpo_code || ''} ${b.sim_phone || ''} ${b.group_name || ''} ${b.cloud_phone_id || ''}`.toLowerCase().includes(kw)) return false
  if (activeFilters.device_status && deviceStatus(b) !== activeFilters.device_status) return false
  return true
}))

// ── Client-side sorting ─────────────────────────────────────────────────────────
const sortKey = ref('')
const sortDir = ref('asc')
function sortBy(key) {
  if (sortKey.value === key) sortDir.value = sortDir.value === 'asc' ? 'desc' : 'asc'
  else { sortKey.value = key; sortDir.value = 'asc' }
}
function sortArrow(key) {
  if (sortKey.value !== key) return ''
  return sortDir.value === 'asc' ? ' ▲' : ' ▼'
}
function cmpVal(x, y) {
  if (x == null && y == null) return 0
  if (x == null) return -1
  if (y == null) return 1
  if (typeof x === 'number' && typeof y === 'number') return x - y
  return String(x).localeCompare(String(y), undefined, { numeric: true })
}
const sortedFiltered = computed(() => {
  if (!sortKey.value) return filtered.value
  const k = sortKey.value, dir = sortDir.value === 'asc' ? 1 : -1
  return [...filtered.value].sort((a, b) => cmpVal(a[k], b[k]) * dir)
})

// ── Pagination (client-side over the filtered+sorted list) ──────────────────────
const page = ref(1)
const pageSize = ref(50)
const pagedBindings = computed(() => {
  const start = (page.value - 1) * pageSize.value
  return sortedFiltered.value.slice(start, start + pageSize.value)
})
watch([activeFilters, sortKey, sortDir, pageSize], () => { page.value = 1 }, { deep: true })

function applyFilters() { Object.assign(activeFilters, filters) }
function resetFilters() {
  Object.assign(filters, { keyword: '', device_status: '' })
  Object.assign(activeFilters, { keyword: '', device_status: '' })
}

// ── Stats ─────────────────────────────────────────────────────────────────────
const stats = computed(() => ({
  total: bindings.value.length,
  active: bindings.value.filter(b => b.status === 'active').length,
  running: bindings.value.filter(b => deviceStatus(b) === 'running').length,
  disabled: bindings.value.filter(b => b.status === 'disabled').length
}))

// ── Selection ─────────────────────────────────────────────────────────────────
const selectedIds = ref([])

const allSelected = computed(() =>
  pagedBindings.value.length > 0 && pagedBindings.value.every(b => selectedIds.value.includes(b.id))
)
const someSelected = computed(() =>
  pagedBindings.value.some(b => selectedIds.value.includes(b.id)) && !allSelected.value
)

function toggleSelect(b) {
  const idx = selectedIds.value.indexOf(b.id)
  if (idx === -1) selectedIds.value.push(b.id)
  else selectedIds.value.splice(idx, 1)
}

function toggleSelectAll() {
  if (allSelected.value) {
    const visible = pagedBindings.value.map(b => b.id)
    selectedIds.value = selectedIds.value.filter(id => !visible.includes(id))
  } else {
    const toAdd = pagedBindings.value.map(b => b.id).filter(id => !selectedIds.value.includes(id))
    selectedIds.value.push(...toAdd)
  }
}

// ── Helpers ───────────────────────────────────────────────────────────────────
// GeeLark status codes (per /phone/status): 0 Started, 1 Starting, 2 Shut down, 3 Expired.
const GEELARK_STATUS = { 0: 'running', 1: 'starting', 2: 'offline', 3: 'expired' }

function deviceStatus(b) {
  const phone = phonesMap.value[b.cloud_phone_id]
  if (!phone) return 'offline'
  return GEELARK_STATUS[phone.status] ?? String(phone.status)
}

// ── Detail Modal ──────────────────────────────────────────────────────────────
const detailItem = ref(null)
function openDetail(b) { detailItem.value = b; appIdResult.value = null }

async function fetchGpoAppId() {
  if (!detailItem.value?.id) return
  fetchingAppId.value = true
  appIdResult.value = null
  try {
    const data = await api(`/cloud-phone-bindings/${detailItem.value.id}/fetch-gpo-app-id`, { method: 'POST', body: '{}' })
    appIdResult.value = JSON.stringify(data, null, 2)
  } catch (e) {
    appIdResult.value = t('devices.error') + ': ' + e.message
  } finally {
    fetchingAppId.value = false
  }
}

async function fetchRawGeelarkData() {
  if (!detailItem.value?.id) return
  fetchingAppId.value = true
  appIdResult.value = null
  try {
    const data = await api(`/cloud-phone-bindings/${detailItem.value.id}/raw-geelark-data`, { method: 'POST', body: '{}' })
    appIdResult.value = JSON.stringify(data, null, 2)
  } catch (e) {
    appIdResult.value = t('devices.error') + ': ' + e.message
  } finally {
    fetchingAppId.value = false
  }
}

// ── Edit Binding Modal ────────────────────────────────────────────────────────
const editForm = reactive({
  id: null, protocol_account_id: null, gpo_account_mobile: '',
  group_id: '', status: 'active', remark: '',
  gpo_device_id: '', gpo_lat: '', gpo_lng: '', gpo_app_version: ''
})

const syncingParams     = ref(false)
const syncResult        = ref('')
const syncError         = ref('')
const fetchingAndroidId = ref(false)
const fetchingAppId    = ref(false)
const appIdResult      = ref(null)
const androidIdMsg      = ref('')
const syncingParamId     = ref(null)
const generatingAccountId = ref(null)

// Generate or link protocol account from device SIM phone
async function generateProtocolAccount(b) {
  generatingAccountId.value = b.id
  try {
    const data = await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/generate-protocol-account`, {
      method: 'POST', body: JSON.stringify({})
    })
    const msg = data.created
      ? t('devices.protocolAccountCreated', { mobile: data.mobile_no })
      : t('devices.protocolAccountLinked', { mobile: data.mobile_no })
    const gpoMsg = data.gpo_sync
      ? t('devices.gpoSyncInfo', { region: data.gpo_sync.region || '—', mpin: data.gpo_sync.has_mpin ? '✓' : '—' })
      : ''
    toast(msg + gpoMsg, 'success')
    await loadBindings()
  } catch (e) {
    toast(t('devices.generateFailed', { msg: e.message }), 'error')
  } finally {
    generatingAccountId.value = null
  }
}

// Quick sync from table row — updates binding in-place without opening edit modal
async function syncParamsForRow(b) {
  syncingParamId.value = b.id
  try {
    const data = await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/sync-device-params`, {
      method: 'POST', body: JSON.stringify({})
    })
    const s = data?.synced || {}
    // Patch the binding in the list directly so the table updates immediately
    const idx = bindings.value.findIndex(x => x.id === b.id)
    if (idx !== -1) {
      const metaKeys = ['gpo_device_id','gpo_lat','gpo_lng','gpo_app_version',
                        'sim_phone','country_name','time_zone','device_brand','device_model',
                        'os_version','language','proxy_host','proxy_port','proxy_username']
      for (const k of metaKeys) { if (s[k] != null) bindings.value[idx][k] = s[k] }
    }
    const gpoGot = [s.gpo_device_id && 'DeviceID', s.gpo_lat && 'GPS', s.gpo_app_version && 'Version'].filter(Boolean)
    const metaGot = [s.sim_phone && 'SIM', s.device_brand && t('devices.metaDevice'), s.proxy_host && 'Proxy'].filter(Boolean)
    const allGot = [...gpoGot, ...metaGot]
    const rawProxy = data?.raw_proxy
    const proxyStr = rawProxy ? t('devices.proxyRawData', { data: JSON.stringify(rawProxy) }) : 'proxy: null'
    if (allGot.length) {
      const extra = s.imei ? t('devices.imeiSuffix', { imei: s.imei }) : ''
      const proxyNote = !s.proxy_host ? ` | ${proxyStr}` : ''
      toast(t('devices.syncSuccess', { items: allGot.join('、') }) + extra + proxyNote, gpoGot.length ? 'success' : 'info')
    } else {
      const keys = data?.raw_detail_keys?.join(', ') || '(empty)'
      const eqInfo = data?.raw_equipment_info
      const eqKeys = eqInfo && Object.keys(eqInfo).length ? t('devices.equipmentInfoFields', { fields: Object.keys(eqInfo).join(', ') }) : ''
      toast(`${t('devices.noParamsFetched', { keys })}${eqKeys ? ' | ' + eqKeys : ''} | ${proxyStr}`, 'warning')
    }
  } catch (e) {
    toast(t('devices.syncFailed', { msg: e.message }), 'error')
  } finally {
    syncingParamId.value = null
  }
}

async function syncDeviceParams(bindingId) {
  syncResult.value = ''
  syncError.value  = ''
  syncingParams.value = true
  try {
    const data = await api(`/cloud-phone-bindings/${encodeURIComponent(bindingId)}/sync-device-params`, {
      method: 'POST', body: JSON.stringify({})
    })
    const s = data?.synced || {}
    // Update the form fields with synced values
    if (s.gpo_device_id && !s.gpo_device_id.startsWith('(')) editForm.gpo_device_id = s.gpo_device_id
    if (s.gpo_lat       && !s.gpo_lat.startsWith('('))       editForm.gpo_lat        = s.gpo_lat
    if (s.gpo_lng       && !s.gpo_lng.startsWith('('))       editForm.gpo_lng        = s.gpo_lng
    if (s.gpo_app_version && !s.gpo_app_version.startsWith('(')) editForm.gpo_app_version = s.gpo_app_version
    syncResult.value = `✓ Synced — deviceId: ${s.gpo_device_id}, lat: ${s.gpo_lat}, lng: ${s.gpo_lng}, version: ${s.gpo_app_version}`
  } catch (e) {
    syncError.value = e.message
  } finally {
    syncingParams.value = false
  }
}

async function fetchAndroidId() {
  fetchingAndroidId.value = true
  androidIdMsg.value = ''
  try {
    const data = await api(`/cloud-phone-bindings/${encodeURIComponent(editForm.id)}/fetch-android-id`, {
      method: 'POST', body: JSON.stringify({ save: true })
    })
    if (data?.android_id) {
      editForm.gpo_device_id = data.android_id
      const labels = { 'adb-command': t('devices.androidIdSourceAdbCommand'), 'adb-tcp': t('devices.androidIdSourceAdbTcp'), 'derived': t('devices.androidIdSourceDerived') }
      androidIdMsg.value = t('devices.androidIdOk', { label: labels[data.source] || data.source, id: data.android_id })
    } else {
      androidIdMsg.value = `✗ ${data?.error || t('devices.fetchFailed')}`
    }
  } catch (e) {
    androidIdMsg.value = `✗ ${e.message}`
  } finally {
    fetchingAndroidId.value = false
  }
}

function startEdit(b) {
  androidIdMsg.value = ''
  Object.assign(editForm, {
    id: b.id,
    protocol_account_id: b.protocol_account_id || null,
    gpo_account_mobile: b.gpo_account_mobile || '',
    group_id: b.group_id ? String(b.group_id) : '',
    status: b.status || 'active',
    remark: b.remark || '',
    gpo_device_id:   b.gpo_device_id   || '',
    gpo_lat:         b.gpo_lat         || '',
    gpo_lng:         b.gpo_lng         || '',
    gpo_app_version: b.gpo_app_version || ''
  })
}

async function saveBinding() {
  savingEdit.value = true
  try {
    const { id, gpo_account_mobile: _disp, ...payload } = editForm
    // Find the original binding to detect group_id change
    const original = bindings.value.find(b => b.id === id)
    await api(`/cloud-phone-bindings/${encodeURIComponent(id)}`, { method: 'POST', body: JSON.stringify(payload) })

    // Sync group change to GeeLark if group_id changed and device has a cloud_phone_id
    if (original?.cloud_phone_id && payload.group_id && String(payload.group_id) !== String(original.group_id || '')) {
      try {
        await api('/cloud-phone/batch/group', {
          method: 'POST',
          body: JSON.stringify({ phoneIds: [original.cloud_phone_id], groupId: payload.group_id })
        })
      } catch (err) { toast(t('devices.geelarkSyncFailed', { msg: err.message }), 'warning') }
    }

    toast(t('devices.bindingSaved'), 'success')
    editForm.id = null
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
  finally { savingEdit.value = false }
}

async function switchDispatch(b, mode) {
  // 协议模式必须有关联的协议账号才能派单，未关联则拦截。
  if (mode === 'protocol' && !b.protocol_account_id) {
    toast(t('devices.needProtocolAccount'), 'warning')
    return
  }
  try {
    const r = await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/dispatch-mode`, { method: 'POST', body: JSON.stringify({ mode }) })
    b.dispatch_mode = mode
    if (r?.logout === 'deferred') toast(t('devices.logoutDeferred'), 'info')
  } catch (err) { toast(err.message, 'error') }
}

async function deleteBinding(b) {
  if (!confirm(t('devices.deleteConfirm', { code: b.gpo_account_mobile || b.gpo_code || b.cloud_phone_id }))) return
  try {
    await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/delete`, { method: 'POST', body: JSON.stringify({}) })
    toast(t('devices.deleted'), 'success')
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
}

// ── Profile Edit Modal (GeeLark) ──────────────────────────────────────────────
const profileEditOpen = ref(false)
const fingerprintDefaults = () => ({
  isIpCreatePosition: false, isIpCreateLanguage: false, isIpCreateTimeZone: false,
  timeZone: '', timeZoneOffset: '', localeLanguage: '', longitude: '', latitude: ''
})
const profileEdit = reactive({
  id: '', name: '', remark: '', groupId: '', host: '', port: '', proxyUserName: '',
  proxyPassword: '', ipCheckService: '', udp: false, fp: fingerprintDefaults()
})

function openProfileEdit(b) {
  profileEdit.id = b.cloud_phone_id
  profileEdit.name = b.device_name || ''
  profileEdit.remark = ''
  profileEdit.groupId = ''
  profileEdit.host = b.proxy_host || ''; profileEdit.port = b.proxy_port ? String(b.proxy_port) : ''
  profileEdit.proxyUserName = b.proxy_username || ''; profileEdit.proxyPassword = ''
  profileEdit.ipCheckService = ''; profileEdit.udp = false
  Object.assign(profileEdit.fp, fingerprintDefaults())
  lastResult.value = null
  profileEditOpen.value = true
}

async function submitProfileEdit() {
  if (!profileEdit.id) { toast('No phone ID', 'warning'); return }
  actioning.value = true
  try {
    const { id, fp, ...rest } = profileEdit
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/profile`, {
      method: 'POST', body: JSON.stringify({ ...rest, cloudPhonesFingerPrint: fp })
    })
    lastResult.value = data
    toast(t('devices.profileUpdated'), 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

// ── Device Actions ────────────────────────────────────────────────────────────
const adbDialog = reactive({ open: false, phoneId: '', command: '', loading: false, result: null })
const appDialog = reactive({ open: false, phoneId: '', action: '', input: '', loading: false, result: null })
const appDialogTitle = computed(() => ({
  launch: 'Launch App', close: 'Close App', install: 'Install App',
  uninstall: 'Uninstall App', clear: 'Clear App Data'
})[appDialog.action] || 'App Action')

function makeDeviceActions(b) {
  const groups = []

  // Protocol actions (always shown if gpo_device_id is set)
  if (b.gpo_device_id) {
    groups.push({
      label: 'Protocol',
      items: [
        {
          label: 'Clear GPO Session',
          action: async () => {
            try {
              await api(`/cloud-phone-bindings/${encodeURIComponent(b.id)}/gpo-session/clear`, { method: 'POST', body: '{}' })
              toast('GPO session cleared — next protocol run will re-login', 'success')
            } catch (err) { toast(err.message, 'error') }
          }
        }
      ]
    })
  }

  const id = b.cloud_phone_id
  if (!id) return groups
  groups.push(...[
    {
      label: 'Device',
      items: [
        { label: 'Start',    action: () => doDeviceAction('start', id, true) },
        { label: 'Restart',  action: () => doDeviceAction('restart', id, true) },
        { label: 'Shutdown', danger: true, action: () => { if (confirm('Shutdown this phone?')) doDeviceAction('shutdown', id, true) } },
        { label: 'Screenshot', action: () => doDeviceAction('screenshot', id) }
      ]
    },
    {
      label: 'ADB',
      items: [
        { label: 'Enable ADB',  action: () => doDeviceAction('adb/enable', id) },
        { label: 'Get ADB',     action: () => doGetAdb(id) },
        { label: 'Disable ADB', action: () => doDeviceAction('adb/disable', id) },
        { label: 'ADB Command', action: () => { adbDialog.open = true; adbDialog.phoneId = id; adbDialog.command = ''; adbDialog.result = null } }
      ]
    },
    {
      label: 'Apps',
      items: [
        { label: 'Launch App',    action: () => openAppDialog(id, 'launch') },
        { label: 'Close App',     action: () => openAppDialog(id, 'close') },
        { label: 'Install App',   action: () => openAppDialog(id, 'install') },
        { label: 'Uninstall App', danger: true, action: () => openAppDialog(id, 'uninstall') },
        { label: 'Clear Data',    danger: true, action: () => openAppDialog(id, 'clear') }
      ]
    },
    {
      label: 'Profile',
      items: [
        { label: 'Edit Profile', action: () => openProfileEdit(b) }
      ]
    }
  ])
  return groups
}

async function doDeviceAction(endpoint, id, reload = false) {
  actioning.value = true
  try {
    await api(`/cloud-phone/devices/${encodeURIComponent(id)}/${endpoint}`, { method: 'POST', body: JSON.stringify({}) })
    toast(`${endpoint} OK`, 'success')
    if (reload) await loadPhoneMap()
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

async function doGetAdb(id) {
  actioning.value = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(id)}/adb/get`, { method: 'POST', body: JSON.stringify({}) })
    toast(t('devices.adbInfoLoaded'), 'success')
    lastResult.value = data
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

function openAppDialog(id, action) {
  appDialog.open = true; appDialog.phoneId = id; appDialog.action = action
  appDialog.input = ''; appDialog.result = null
}

async function runAdb() {
  if (!adbDialog.command.trim()) { toast(t('devices.enterCommand'), 'warning'); return }
  adbDialog.loading = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(adbDialog.phoneId)}/adb`, {
      method: 'POST', body: JSON.stringify({ command: adbDialog.command })
    })
    adbDialog.result = data?.result || data
    toast(t('devices.adbOk'), 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { adbDialog.loading = false }
}

async function runAppAction() {
  if (!appDialog.input.trim()) { toast(t('devices.inputRequired'), 'warning'); return }
  if (['uninstall', 'clear'].includes(appDialog.action)) {
    if (!confirm(`${appDialogTitle.value} "${appDialog.input}"?\n\nCannot be undone.`)) return
  }
  const pkg = appDialog.input.trim()
  const eps = { launch: ['apps/launch', 'packageName'], close: ['apps/close', 'packageName'], install: ['apps/install', 'appId'], uninstall: ['apps/uninstall', 'packageName'], clear: ['apps/clear-data', 'packageName'] }
  const ep = eps[appDialog.action]
  if (!ep) return
  appDialog.loading = true
  try {
    const data = await api(`/cloud-phone/devices/${encodeURIComponent(appDialog.phoneId)}/${ep[0]}`, {
      method: 'POST', body: JSON.stringify({ [ep[1]]: pkg })
    })
    appDialog.result = data?.result || data
    toast(`${appDialogTitle.value} OK`, 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { appDialog.loading = false }
}

// ── Batch ─────────────────────────────────────────────────────────────────────
const batchModal = reactive({ open: false, type: '', remark: '', remarkType: '', groupId: '', host: '', port: '', proxyUserName: '', proxyPassword: '' })
const batchModalTitle = computed(() => ({
  remark: t('devices.setRemark'),
  group: t('devices.setGroup'),
  proxy: t('devices.setProxy')
})[batchModal.type] || 'Batch')

function openBatchModal(type) {
  Object.assign(batchModal, { type, open: true, remark: '', remarkType: '', groupId: '', host: '', port: '', proxyUserName: '', proxyPassword: '' })
}

function selectedCloudPhoneIds() {
  return bindings.value.filter(b => selectedIds.value.includes(b.id)).map(b => b.cloud_phone_id).filter(Boolean)
}

async function submitBatch() {
  actioning.value = true
  try {
    const ids = selectedCloudPhoneIds()
    if (!ids.length) { toast(t('common.noPhoneSelected'), 'warning'); return }
    let data
    if (batchModal.type === 'remark') {
      data = await api('/cloud-phone/batch/remark', { method: 'POST', body: JSON.stringify({ phoneIds: ids, remark: batchModal.remark, remarkType: batchModal.remarkType }) })
    } else if (batchModal.type === 'group') {
      data = await api('/cloud-phone/batch/group', { method: 'POST', body: JSON.stringify({ phoneIds: ids, groupId: batchModal.groupId }) })
    } else if (batchModal.type === 'proxy') {
      const { remark, remarkType, groupId, open, type, ...proxyPayload } = batchModal
      data = await api('/cloud-phone/batch/proxy', { method: 'POST', body: JSON.stringify({ phoneIds: ids, ...proxyPayload }) })
    }
    toast(t('devices.batchApplied', { type: batchModalTitle.value }), 'success')
    batchModal.open = false
    lastResult.value = data
    await loadAll()
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

async function batchEnableAdb() {
  actioning.value = true
  try {
    await api('/cloud-phone/devices/adb/enable', { method: 'POST', body: JSON.stringify({ ids: selectedCloudPhoneIds() }) })
    toast(t('devices.batchAdbEnabled'), 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

async function batchDisableAdb() {
  actioning.value = true
  try {
    await api('/cloud-phone/devices/adb/disable', { method: 'POST', body: JSON.stringify({ ids: selectedCloudPhoneIds() }) })
    toast(t('devices.batchAdbDisabled'), 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

async function batchDelete() {
  if (!confirm(t('devices.batchDeleteConfirm', { n: selectedIds.value.length }))) return
  actioning.value = true
  try {
    for (const id of selectedIds.value) {
      await api(`/cloud-phone-bindings/${encodeURIComponent(id)}/delete`, { method: 'POST', body: JSON.stringify({}) })
    }
    toast(t('devices.deleted'), 'success')
    selectedIds.value = []
    await loadBindings()
  } catch (err) { toast(err.message, 'error') }
  finally { actioning.value = false }
}

// ── Sync ──────────────────────────────────────────────────────────────────────
async function syncBindings() {
  syncing.value = true
  try {
    const data = await api('/cloud-phone-bindings/sync-from-provider', { method: 'POST', body: JSON.stringify({ page: 1, pageSize: 100 }) })
    toast(t('devices.synced', { n: data.synced, total: data.total, provider: data.provider }), 'success')
    await loadAll()
  } catch (err) { toast(err.message, 'error') }
  finally { syncing.value = false }
}

// ── Load ──────────────────────────────────────────────────────────────────────
async function loadBindings() {
  try {
    const data = await api('/cloud-phone-bindings')
    bindings.value = data.list || []
  } catch (err) { toast(err.message, 'error') }
}

async function loadPhoneMap() {
  try {
    const data = await api('/cloud-phone/devices')
    const raw = data.result
    if (raw && typeof raw === 'object' && 'code' in raw && raw.code !== 0) return
    const list = normalizeList(raw)
    const map = {}
    for (const p of list) map[String(p.id || p.phoneId || p.deviceId || '')] = p
    phonesMap.value = map
  } catch { /* non-fatal — device status shows offline */ }
}

function normalizeList(data) {
  if (Array.isArray(data)) return data
  if (!data) return []
  const inner = data.list ?? data.items ?? data.devices ?? data.data ?? data.records
  if (Array.isArray(inner)) return inner
  if (inner && typeof inner === 'object') return normalizeList(inner)
  return []
}

async function loadProtocolAccounts() {
  try {
    const data = await api('/admin/protocol-accounts?status=active&channel=gpo')
    protocolAccounts.value = Array.isArray(data) ? data : []
  } catch { protocolAccounts.value = [] }
}

async function loadGroups() {
  try {
    const data = await api('/cloud-phone/groups')
    const r = data?.result
    if (!r) return
    if (typeof r === 'object' && 'code' in r && r.code !== 0) {
      console.warn('[loadGroups] GeeLark group list error:', r.code, r.msg || r.message)
      return
    }
    const inner = r.data ?? r
    groups.value = Array.isArray(inner)
      ? inner
      : Array.isArray(inner?.list) ? inner.list
      : Array.isArray(inner?.groupList) ? inner.groupList
      : Array.isArray(inner?.groups) ? inner.groups
      : []
  } catch (err) {
    // Group loading is non-critical — log silently and leave groups empty
    console.warn('[loadGroups] Could not load GeeLark groups:', err.message)
  }
}

async function loadAll() {
  await Promise.all([loadBindings(), loadPhoneMap()])
}

onMounted(() => Promise.all([loadAll(), loadGroups(), loadProtocolAccounts()]))
defineExpose({ refresh: loadAll })
</script>

<style>
.th-sort { cursor: pointer; user-select: none; white-space: nowrap; }
.th-sort:hover { color: #2563eb; }
.sort-ind { color: #2563eb; font-size: 11px; }
.dispatch-toggle {
  display: inline-flex; align-items: center; gap: 6px;
  cursor: pointer; user-select: none;
}
.dispatch-track {
  position: relative; width: 42px; height: 24px;
  background: #cbd5e1; border-radius: 12px;
  transition: background 0.2s; flex-shrink: 0;
}
.dispatch-track.protocol { background: #7c3aed; }
.dispatch-thumb {
  position: absolute; top: 3px; left: 3px;
  width: 18px; height: 18px; background: #fff;
  border-radius: 50%; box-shadow: 0 1px 3px rgba(0,0,0,.25);
  transition: transform 0.2s;
}
.dispatch-track.protocol .dispatch-thumb { transform: translateX(18px); }
.dispatch-label { font-size: 11px; font-weight: 600; white-space: nowrap; }
</style>
