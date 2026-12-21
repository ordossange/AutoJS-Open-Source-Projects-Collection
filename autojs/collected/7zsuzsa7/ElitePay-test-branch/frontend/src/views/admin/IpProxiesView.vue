<template>
  <div class="stack">

    <!-- Toolbar -->
    <div class="panel table-toolbar">
      <button class="primary" @click="openCreate">{{ $t('ipProxies.addBtn') }}</button>
      <button @click="openBulk">{{ $t('ipProxies.bulkImportBtn') }}</button>
      <button @click="openIpdeep">{{ $t('ipProxies.ipdeepBtn') }}</button>
      <button @click="openB2proxy">{{ $t('ipProxies.b2proxyBtn') }}</button>
      <input v-model.trim="filterKeyword" :placeholder="$t('ipProxies.searchPlaceholder')" style="max-width:200px" />
      <select v-model="filterStatus" style="max-width:140px" @change="load">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option value="active">{{ $t('common.active') }}</option>
        <option value="inactive">{{ $t('common.disabled') }}</option>
      </select>
      <select v-model="filterBinding" style="max-width:140px">
        <option value="">{{ $t('ipProxies.filterAllBinding') }}</option>
        <option value="bound">{{ $t('ipProxies.bound') }}</option>
        <option value="unbound">{{ $t('ipProxies.unbound') }}</option>
      </select>
      <select v-model="filterOnline" style="max-width:140px">
        <option value="">{{ $t('ipProxies.filterAllOnline') }}</option>
        <option value="online">{{ $t('ipProxies.statOnline') }}</option>
        <option value="offline">{{ $t('ipProxies.statOffline') }}</option>
      </select>
      <select v-model="filterProvider" style="max-width:150px">
        <option value="">{{ $t('ipProxies.filterAllProvider') }}</option>
        <option value="ipdeep">IPDeep</option>
        <option value="ipfoxy">IPFoxy</option>
        <option value="b2proxy">B2Proxy</option>
        <option value="manual">{{ $t('ipProxies.providerManual') }}</option>
      </select>
      <select v-model="filterType" style="max-width:130px">
        <option value="">{{ $t('ipProxies.filterAllType') }}</option>
        <option value="http">HTTP</option>
        <option value="https">HTTPS</option>
        <option value="socks5">SOCKS5</option>
      </select>
      <select v-if="countryOptions.length" v-model="filterCountry" style="max-width:130px">
        <option value="">{{ $t('ipProxies.filterAllCountry') }}</option>
        <option v-for="c in countryOptions" :key="c" :value="c">{{ c }}</option>
      </select>
      <button @click="load">{{ $t('common.refresh') }}</button>
      <div class="auto-rotate-switch" :class="{ active: autoRotate }" @click="autoRotate = !autoRotate">
        <span class="switch-track">
          <span class="switch-thumb"></span>
        </span>
        <span class="switch-label">{{ $t('ipProxies.autoRotateLabel') }}</span>
      </div>
      <button @click="testAll" :disabled="testing">
        {{ testing ? $t('ipProxies.testingProgress', testProgress) : $t('ipProxies.testAll', { n: testableProxies.length }) }}
      </button>
      <LoadingButton :loading="deduping" @click="dedupeRotate">
        {{ $t('ipProxies.dedupeRotate', { n: duplicateExitIps.size }) }}
      </LoadingButton>
    </div>

    <!-- Stats bar -->
    <div class="stat-cards">
      <div class="stat-card clickable" @click="setOnlineFilter('online')">
        <div class="stat-value" style="color:#16a34a">{{ proxies.filter(p=>p.last_check_ok===1).length }}</div>
        <div class="stat-label">{{ $t('ipProxies.statOnline') }}</div>
      </div>
      <div class="stat-card clickable" @click="setOnlineFilter('offline')">
        <div class="stat-value" style="color:#dc2626">{{ proxies.filter(p=>p.last_check_ok!==1).length }}</div>
        <div class="stat-label">{{ $t('ipProxies.statOffline') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value">{{ proxies.filter(p=>p.status==='active').length }}</div>
        <div class="stat-label">{{ $t('ipProxies.statActive') }}</div>
      </div>
      <div class="stat-card clickable" @click="setBindingFilter('bound')">
        <div class="stat-value" style="color:#0ea5e9">{{ proxies.filter(p=>p.is_used && p.status==='active').length }}</div>
        <div class="stat-label">{{ $t('ipProxies.statInUse') }}</div>
      </div>
      <div class="stat-card clickable" @click="setBindingFilter('unbound')">
        <div class="stat-value" style="color:#7c3aed">{{ proxies.filter(p=>!p.is_used && p.status==='active').length }}</div>
        <div class="stat-label">{{ $t('ipProxies.statAvailable') }}</div>
      </div>
      <div class="stat-card clickable" :style="filterDuplicate ? 'outline:2px solid #dc2626;outline-offset:-2px' : ''" @click="toggleDuplicateFilter">
        <div class="stat-value" :style="duplicateProxyCount ? 'color:#dc2626' : 'color:#94a3b8'">{{ duplicateProxyCount }}</div>
        <div class="stat-label">{{ $t('ipProxies.statDuplicate') }}</div>
      </div>
    </div>

    <!-- Bulk action bar (shown when items selected) -->
    <div v-if="selected.size > 0" class="panel" style="display:flex;align-items:center;gap:12px;padding:10px 16px;background:#eff6ff;border-color:#bfdbfe">
      <span style="font-size:13px;font-weight:600;color:#1d4ed8">{{ $t('ipProxies.selectedN', { n: selected.size }) }}</span>
      <button @click="openBulkEdit" style="font-size:12px">{{ $t('ipProxies.bulkEdit') }}</button>
      <button class="primary" @click="openBulkMigrate" style="font-size:12px">{{ $t('ipProxies.bulkMigrate') }}</button>
      <LoadingButton class="danger" style="font-size:12px" :loading="bulkDeleting" @click="bulkDelete">{{ $t('ipProxies.bulkDelete') }}</LoadingButton>
      <button style="font-size:12px;color:#64748b" @click="selected = new Set()">{{ $t('ipProxies.clearSelection') }}</button>
    </div>

    <!-- Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th style="width:36px;padding:8px 12px">
              <input type="checkbox" :checked="allSelected" :indeterminate="someSelected" @change="toggleAll" />
            </th>
            <th>{{ $t('ipProxies.colLabel') }}</th>
            <th>{{ $t('ipProxies.colProvider') }}</th>
            <th>{{ $t('ipProxies.colAddress') }}</th>
            <th>{{ $t('ipProxies.colPort') }}</th>
            <th>{{ $t('ipProxies.colType') }}</th>
            <th>{{ $t('ipProxies.colExitIp') }}</th>
            <th>{{ $t('ipProxies.colRegion') }}</th>
            <th>{{ $t('ipProxies.colAuth') }}</th>
            <th>{{ $t('ipProxies.colBinding') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('ipProxies.colLastCheck') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading">
            <td colspan="13" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td>
          </tr>
          <tr v-else-if="!proxies.length">
            <td colspan="13" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('ipProxies.noData') }}</td>
          </tr>
          <tr v-else-if="!filtered.length">
            <td colspan="13" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('ipProxies.noMatch') }}</td>
          </tr>
          <tr v-for="p in paged" :key="p.id" :style="selected.has(p.id) ? 'background:#eff6ff' : ''">
            <td style="padding:8px 12px">
              <input type="checkbox" :checked="selected.has(p.id)" @change="toggleOne(p.id)" />
            </td>
            <td style="font-size:12px;font-weight:600">{{ p.label || '—' }}</td>
            <td>
              <span :style="providerBadgeStyle(p)">{{ providerLabel(p) }}</span>
            </td>
            <td style="font-family:monospace;font-size:12px">{{ p.host }}</td>
            <td style="font-family:monospace;font-size:12px">{{ p.port }}</td>
            <td>
              <span style="font-size:11px;background:#f1f5f9;padding:2px 7px;border-radius:4px;font-weight:600;color:#475569">
                {{ (p.proxy_type || 'http').toUpperCase() }}
              </span>
            </td>
            <td style="font-family:monospace;font-size:12px">
              <template v-if="p.exit_ip">
                <span :style="duplicateExitIps.has(p.exit_ip)
                        ? 'color:#dc2626;font-weight:700'
                        : (isStaleCheck(p) ? 'color:#94a3b8' : 'color:#0f172a')"
                      :title="duplicateExitIps.has(p.exit_ip)
                        ? $t('ipProxies.exitIpDuplicate')
                        : $t('ipProxies.exitIpMeasuredAt', { at: fmtManila(p.last_checked_at) })">
                  {{ p.exit_ip }}
                </span>
              </template>
              <span v-else style="color:#cbd5e1">—</span>
            </td>
            <td style="font-size:12px;color:#64748b">
              <template v-if="p.geo_city || p.geo_region || p.geo_country">
                <span :title="[p.exit_ip, p.geo_region, p.geo_country].filter(Boolean).join(' · ')" style="font-weight:600;color:#0f172a">
                  {{ p.geo_city || p.geo_region || p.geo_country }}
                </span>
                <span v-if="p.geo_country && (p.geo_city || p.geo_region)" style="color:#94a3b8"> · {{ p.geo_country }}</span>
              </template>
              <template v-else>{{ p.region || '—' }}</template>
            </td>
            <td style="font-size:12px;color:#64748b">{{ p.username || '—' }}</td>
            <td>
              <span v-if="p.is_used" style="font-size:11px;background:#fef3c7;color:#92400e;padding:2px 8px;border-radius:4px;font-weight:600">{{ p.bound_account || $t('ipProxies.bound') }}</span>
              <span v-else style="font-size:11px;background:#d1fae5;color:#065f46;padding:2px 8px;border-radius:4px;font-weight:600">{{ $t('ipProxies.unbound') }}</span>
            </td>
            <td>
              <div style="display:flex;align-items:center;gap:8px">
                <span class="status" :data-status="p.status === 'active' ? 'active' : 'disabled'">{{ p.status === 'active' ? $t('common.active') : $t('common.disabled') }}</span>
                <span v-if="p.last_check_ok === 1"  style="font-size:11px;color:#16a34a">● Online</span>
                <span v-else-if="p.last_check_ok === 0" style="font-size:11px;color:#dc2626">● Offline</span>
                <span v-else style="font-size:11px;color:#dc2626">● Offline</span>
              </div>
            </td>
            <td style="font-size:12px;color:#64748b;font-family:monospace">
              {{ fmtManila(p.last_checked_at) }}
            </td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:3px 8px" @click="openEdit(p)">{{ $t('common.edit') }}</button>
                <LoadingButton style="font-size:12px;padding:3px 8px" :loading="testingId === p.id" @click="testOne(p)">{{ $t('ipProxies.testBtn') }}</LoadingButton>
                <LoadingButton v-if="isDynamicProxy(p)" style="font-size:12px;padding:3px 8px" :loading="rotatingId === p.id" @click="rotateOne(p)">{{ $t('ipProxies.rotateBtn') }}</LoadingButton>
                <button class="danger" style="font-size:12px;padding:3px 8px" @click="remove(p)">{{ $t('common.delete') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="panel">
      <Pagination v-model:page="page" v-model:page-size="pageSize" :total="filtered.length" />
    </div>
  </div>

  <!-- Bulk Import Modal -->
  <div v-if="bulk.show" class="modal-overlay" @click.self="bulk.show = false">
    <div class="modal" style="width:min(600px,94vw)">
      <h3>{{ $t('ipProxies.bulkImportTitle') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <div style="font-size:12px;color:#64748b;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;padding:10px;white-space:pre-line">{{ $t('ipProxies.bulkImportHint') }}</div>
        <textarea v-model="bulk.raw" rows="10"
          :placeholder="$t('ipProxies.bulkImportPlaceholder')"
          style="font-family:monospace;font-size:12px;resize:vertical" />
        <div style="font-size:12px;color:#475569">
          {{ $t('ipProxies.bulkImportPreview', { valid: bulkPreview.valid, invalid: bulkPreview.invalid }) }}
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('ipProxies.bulkImportDefaultType') }}
            <select v-model="bulk.proxy_type">
              <option value="http">HTTP</option>
              <option value="https">HTTPS</option>
              <option value="socks5">SOCKS5</option>
            </select>
          </label>
          <label>{{ $t('ipProxies.bulkImportDefaultRegion') }}
            <input v-model.trim="bulk.region" placeholder="PH / SG / US" style="font-family:monospace" />
          </label>
        </div>
        <div v-if="bulk.error" style="color:#dc2626;font-size:13px">{{ bulk.error }}</div>
        <div v-if="bulk.result" style="color:#16a34a;font-size:13px">{{ bulk.result }}</div>
        <div v-if="bulk.errors?.length" style="background:#fef2f2;border:1px solid #fecaca;border-radius:6px;padding:8px;font-size:11px;font-family:monospace;max-height:120px;overflow-y:auto">
          <div v-for="(e, i) in bulk.errors" :key="i" style="color:#dc2626">{{ e }}</div>
        </div>
        <div class="modal-footer" style="padding:0">
          <button @click="bulk.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="bulkSaving" @click="submitBulk">{{ $t('common.confirm') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Dynamic Provider Generate Modal -->
  <div v-if="ipfoxy.show" class="modal-overlay" @click.self="ipfoxy.show = false">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ $t('ipProxies.' + ipfoxy.provider + 'Title') }}</h3>
      <p style="font-size:12px;color:#64748b;margin:8px 0 14px;white-space:pre-line">{{ $t('ipProxies.' + ipfoxy.provider + 'Hint') }}</p>
      <div style="display:grid;gap:10px">
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('ipProxies.ipfoxyCountry') }}
            <select v-model="ipfoxy.cc" @change="onIpfoxyCountryChange">
              <option v-for="c in ipfoxyCountryOptions" :key="c.code" :value="c.code">{{ c.name }} ({{ c.code }})</option>
            </select>
          </label>
          <label>{{ $t('ipProxies.ipfoxyCount') }} <span style="color:#dc2626">*</span>
            <input v-model.number="ipfoxy.count" type="number" min="1" max="200" style="font-family:monospace" />
          </label>
          <label>{{ $t('ipProxies.ipfoxyState') }}
            <select v-if="ipfoxyStateOptions.length" v-model="ipfoxy.state" @change="ipfoxy.city = ''">
              <option value="">{{ $t('ipProxies.ipfoxyOptional') }}</option>
              <option v-for="st in ipfoxyStateOptions" :key="st" :value="st">{{ st }}</option>
            </select>
            <input v-else v-model.trim="ipfoxy.state" placeholder="Manila" />
          </label>
          <label>{{ $t('ipProxies.ipfoxyCity') }}
            <select v-if="ipfoxyCityOptions.length" v-model="ipfoxy.city">
              <option value="">{{ $t('ipProxies.ipfoxyOptional') }}</option>
              <option v-for="ct in ipfoxyCityOptions" :key="ct" :value="ct">{{ ct }}</option>
            </select>
            <input v-else v-model.trim="ipfoxy.city" placeholder="Quezon City" />
          </label>
        </div>
        <div v-if="ipfoxy.error" style="color:#dc2626;font-size:13px">{{ ipfoxy.error }}</div>
        <div v-if="ipfoxy.result" style="color:#16a34a;font-size:13px">{{ ipfoxy.result }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="ipfoxy.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="ipfoxy.saving" @click="submitIpfoxy">{{ $t('ipProxies.ipfoxyGenerate') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Bulk Migrate Modal — rewrite selected rows onto another vendor's gateway -->
  <div v-if="migrateForm.show" class="modal-overlay" @click.self="migrateForm.show = false">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ $t('ipProxies.bulkMigrateTitle', { n: selected.size }) }}</h3>
      <p style="font-size:12px;color:#64748b;margin:8px 0 14px;white-space:pre-line">{{ $t('ipProxies.bulkMigrateHint') }}</p>
      <div style="display:grid;gap:10px">
        <label>{{ $t('ipProxies.migrateTarget') }}
          <select v-model="migrateForm.provider">
            <option value="ipdeep">IPDeep</option>
            <option value="b2proxy">B2Proxy</option>
          </select>
        </label>
        <div style="display:grid;grid-template-columns:1fr 1fr 1fr;gap:10px">
          <label>{{ $t('ipProxies.ipfoxyCountry') }}
            <input v-model.trim="migrateForm.cc" placeholder="PH" />
          </label>
          <label>{{ $t('ipProxies.ipfoxyState') }}
            <input v-model.trim="migrateForm.state" :placeholder="$t('ipProxies.ipfoxyOptional')" />
          </label>
          <label>{{ $t('ipProxies.ipfoxyCity') }}
            <input v-model.trim="migrateForm.city" :placeholder="$t('ipProxies.ipfoxyOptional')" />
          </label>
        </div>
        <label style="display:flex;align-items:center;gap:8px;font-size:13px;color:#334155">
          <input type="checkbox" v-model="migrateForm.verify" />
          {{ $t('ipProxies.migrateVerify') }}
        </label>
        <div v-if="migrateForm.error" style="color:#dc2626;font-size:13px">{{ migrateForm.error }}</div>
        <div v-if="migrateForm.results.length" style="max-height:240px;overflow:auto;border:1px solid #e2e8f0;border-radius:6px">
          <table style="width:100%;font-size:12px">
            <tbody>
              <tr v-for="r in migrateForm.results" :key="r.id" style="border-bottom:1px solid #f1f5f9">
                <td style="padding:5px 8px;font-weight:600">{{ r.label || `#${r.id}` }}</td>
                <td style="padding:5px 8px;color:#64748b">{{ r.bound_account || $t('ipProxies.unbound') }}</td>
                <td style="padding:5px 8px" :style="r.ok ? 'color:#16a34a' : 'color:#dc2626'">
                  {{ r.ok ? (r.exit_ip || $t('ipProxies.migrateOkUnverified')) : r.error }}
                </td>
              </tr>
            </tbody>
          </table>
        </div>
        <div class="modal-footer" style="padding:0">
          <button @click="migrateForm.show = false">{{ $t('common.close') }}</button>
          <LoadingButton class="primary" :loading="migrating" @click="submitBulkMigrate">{{ $t('ipProxies.migrateStart') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Bulk Edit Modal -->
  <div v-if="bulkEditForm.show" class="modal-overlay" @click.self="bulkEditForm.show = false">
    <div class="modal" style="width:min(420px,92vw)">
      <h3>{{ $t('ipProxies.bulkEditTitle', { n: selected.size }) }}</h3>
      <p style="font-size:12px;color:#64748b;margin:8px 0 14px">{{ $t('ipProxies.bulkEditHint') }}</p>
      <div style="display:grid;gap:12px">
        <label>{{ $t('ipProxies.colType') }}
          <select v-model="bulkEditForm.proxy_type">
            <option value="">{{ $t('ipProxies.noChange') }}</option>
            <option value="http">HTTP</option>
            <option value="https">HTTPS</option>
            <option value="socks5">SOCKS5</option>
          </select>
        </label>
        <label>{{ $t('ipProxies.colRegion') }}
          <input v-model.trim="bulkEditForm.region" :placeholder="$t('ipProxies.bulkRegionPlaceholder')" />
        </label>
        <label>{{ $t('common.status') }}
          <select v-model="bulkEditForm.status">
            <option value="">{{ $t('ipProxies.noChange') }}</option>
            <option value="active">{{ $t('common.active') }}</option>
            <option value="inactive">{{ $t('common.disabled') }}</option>
          </select>
        </label>
        <div class="modal-footer" style="padding:0">
          <button @click="bulkEditForm.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="bulkEditing" @click="submitBulkEdit">{{ $t('common.save') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Create / Edit Modal -->
  <div v-if="form.show" class="modal-overlay" @click.self="form.show = false">
    <div class="modal" style="width:min(520px,92vw)">
      <h3>{{ form.id ? $t('ipProxies.modalEdit') : $t('ipProxies.modalCreate') }}</h3>
      <div style="display:grid;gap:10px;margin-top:14px">
        <label>{{ $t('ipProxies.colLabel') }}
          <input v-model.trim="form.label" :placeholder="$t('ipProxies.labelPlaceholder')" />
        </label>
        <div style="display:grid;grid-template-columns:1fr 100px 100px;gap:10px">
          <label>{{ $t('ipProxies.fieldHost') }} <span style="color:#dc2626">*</span>
            <input v-model.trim="form.host" style="font-family:monospace" placeholder="1.2.3.4 or host.example.com" />
          </label>
          <label>{{ $t('ipProxies.fieldPort') }} <span style="color:#dc2626">*</span>
            <input v-model="form.port" type="number" style="font-family:monospace" />
          </label>
          <label>{{ $t('ipProxies.colType') }}
            <select v-model="form.proxy_type">
              <option value="http">HTTP</option>
              <option value="https">HTTPS</option>
              <option value="socks5">SOCKS5</option>
            </select>
          </label>
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('ipProxies.fieldUsername') }}
            <input v-model.trim="form.username" style="font-family:monospace" />
          </label>
          <label>{{ $t('ipProxies.fieldPassword') }}
            <span v-if="form.id" style="font-size:11px;color:#94a3b8;font-weight:400"> — {{ $t('ipProxies.pwdWriteOnly') }}</span>
            <input v-model="form.password" type="password" autocomplete="new-password" style="font-family:monospace" />
          </label>
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('ipProxies.colRegion') }}
            <input v-model.trim="form.region" placeholder="PH / SG / US" style="font-family:monospace" />
          </label>
          <label>{{ $t('common.status') }}
            <select v-model="form.status">
              <option value="active">{{ $t('common.active') }}</option>
              <option value="inactive">{{ $t('common.disabled') }}</option>
            </select>
          </label>
        </div>
        <label>{{ $t('common.notes') }}
          <textarea v-model="form.notes" rows="2" />
        </label>
        <div v-if="form.error" style="color:#dc2626;font-size:13px">{{ form.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="form.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="save">
            {{ form.id ? $t('common.save') : $t('common.create') }}
          </LoadingButton>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted, onBeforeUnmount } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import LoadingButton from '../../components/LoadingButton.vue';
import Pagination from '../../components/Pagination.vue';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();
const proxies      = ref([]);
const loading      = ref(false);
const saving       = ref(false);
const testing      = ref(false);
const testingId    = ref(null);
const filterStatus = ref('');
const filterBinding = ref('');
const filterOnline  = ref('');
const filterType    = ref('');
const filterProvider = ref('');
const filterCountry = ref('');
const filterKeyword = ref('');
const filterDuplicate = ref(false);
const testProgress  = ref({ done: 0, total: 0 });
const selected     = ref(new Set());
const autoRotate       = ref(localStorage.getItem('auto_rotate_abnormal_ip') === 'true');
const autoRotateTimer  = ref(null);
const lastRotatedAt    = ref({});

// Vendor of a row. Falls back to the username shape for rows created before the
// provider column existed (IPFoxy uses -sessid-, IPDeep uses -res-country-).
function providerOf(p) {
  if (p?.provider) return p.provider;
  if (/-res-country-/.test(p?.username || '')) return 'ipdeep';
  if (/-sessid-/.test(p?.username || '')) return 'ipfoxy';
  return 'manual';
}
function providerLabel(p) {
  const v = providerOf(p);
  return v === 'manual' ? t('ipProxies.providerManual') : v === 'ipdeep' ? 'IPDeep' : v === 'b2proxy' ? 'B2Proxy' : 'IPFoxy';
}
function providerBadgeStyle(p) {
  const v = providerOf(p);
  const c = v === 'ipdeep' ? ['#ecfdf5', '#047857']
          : v === 'ipfoxy' ? ['#eff6ff', '#1d4ed8']
          : v === 'b2proxy' ? ['#fef3c7', '#b45309']
          : ['#f1f5f9', '#64748b'];
  return `font-size:11px;background:${c[0]};color:${c[1]};padding:2px 8px;border-radius:4px;font-weight:600`;
}

// Two proxies answering from one address means the accounts behind them share
// an exit — the correlation the per-account binding exists to avoid. Worth
// flagging even though the reading may be old.
const duplicateExitIps = computed(() => {
  const seen = new Map();
  for (const p of proxies.value) {
    if (!p.exit_ip) continue;
    seen.set(p.exit_ip, (seen.get(p.exit_ip) || 0) + 1);
  }
  return new Set([...seen].filter(([, n]) => n > 1).map(([ip]) => ip));
});

// Routine probing is off, so an exit IP is only as fresh as the last time
// something touched the proxy. Past the sticky window it is history, not state.
function isStaleCheck(p) {
  if (!p.last_checked_at) return true;
  return Date.now() - new Date(p.last_checked_at).getTime() > 10 * 60 * 1000;
}

// Distinct detected countries present in the data, for the region filter.
const countryOptions = computed(() =>
  [...new Set(proxies.value.map(p => p.geo_country).filter(Boolean))].sort()
);

// Client-side filters layered on top of the server status filter.
const filtered = computed(() => {
  const kw = filterKeyword.value.toLowerCase();
  return proxies.value.filter(p => {
    if (filterBinding.value === 'bound'   && !p.is_used) return false;
    if (filterBinding.value === 'unbound' &&  p.is_used) return false;
    if (filterOnline.value === 'online'   && p.last_check_ok !== 1) return false;
    if (filterOnline.value === 'offline'  && p.last_check_ok === 1) return false;
    if (filterDuplicate.value && !(p.exit_ip && duplicateExitIps.value.has(p.exit_ip))) return false;
    if (filterProvider.value && providerOf(p) !== filterProvider.value) return false;
    if (filterType.value && (p.proxy_type || 'http') !== filterType.value) return false;
    if (filterCountry.value && p.geo_country !== filterCountry.value) return false;
    if (kw && !`${p.label || ''} ${p.host || ''} ${p.port || ''} ${p.exit_ip || ''} ${p.region || ''} ${p.geo_country || ''}`.toLowerCase().includes(kw)) return false;
    return true;
  });
});

function setOnlineFilter(v)  { filterOnline.value  = filterOnline.value  === v ? '' : v; }
function setBindingFilter(v) { filterBinding.value = filterBinding.value === v ? '' : v; }
function toggleDuplicateFilter() { filterDuplicate.value = !filterDuplicate.value; }

// 有重复出口 IP 的代理条数(参与去重轮换的行数)
const duplicateProxyCount = computed(() =>
  proxies.value.filter(p => p.exit_ip && duplicateExitIps.value.has(p.exit_ip)).length
);
const bulkDeleting = ref(false);
const bulkEditing  = ref(false);

// ── Pagination (client-side over the filtered list) ────────────────────────────
const page = ref(1);
const pageSize = ref(50);
const paged = computed(() => {
  const start = (page.value - 1) * pageSize.value;
  return filtered.value.slice(start, start + pageSize.value);
});
watch([filterBinding, filterOnline, filterType, filterProvider, filterCountry, filterKeyword, pageSize], () => { page.value = 1; });

// ── Selection (current page) ───────────────────────────────────────────────────
const allSelected  = computed(() => paged.value.length > 0 && paged.value.every(p => selected.value.has(p.id)))
const someSelected = computed(() => !allSelected.value && paged.value.some(p => selected.value.has(p.id)))

function toggleOne(id) {
  const s = new Set(selected.value)
  s.has(id) ? s.delete(id) : s.add(id)
  selected.value = s
}
function toggleAll() {
  if (allSelected.value) { selected.value = new Set(); return }
  selected.value = new Set(paged.value.map(p => p.id))
}

// ── Bulk edit form ────────────────────────────────────────────────────────────
const bulkEditForm = ref({ show: false, proxy_type: '', region: '', status: '' })

function openBulkEdit() {
  Object.assign(bulkEditForm.value, { show: true, proxy_type: '', region: '', status: '' })
}

async function submitBulkEdit() {
  const body = {}
  if (bulkEditForm.value.proxy_type) body.proxy_type = bulkEditForm.value.proxy_type
  if (bulkEditForm.value.region !== '') body.region = bulkEditForm.value.region || null
  if (bulkEditForm.value.status) body.status = bulkEditForm.value.status
  if (!Object.keys(body).length) { toast(t('ipProxies.bulkEditPickField'), 'warning'); return }
  bulkEditing.value = true
  try {
    const r = await adminApi.bulkEditIpProxies([...selected.value], body)
    toast(t('ipProxies.bulkEditDone', { n: r.updated }), 'success')
    bulkEditForm.value.show = false
    selected.value = new Set()
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { bulkEditing.value = false }
}

// ── Bulk migrate to another proxy vendor ──────────────────────────────────────
const migrating = ref(false)
const migrateForm = ref({ show: false, provider: 'ipdeep', cc: 'PH', state: '', city: '', verify: true, error: '', results: [] })

function openBulkMigrate() {
  migrateForm.value = { show: true, provider: 'ipdeep', cc: 'PH', state: '', city: '', verify: true, error: '', results: [] }
}

async function submitBulkMigrate() {
  const ids = [...selected.value]
  if (!ids.length) return
  const f = migrateForm.value
  if (!confirm(t('ipProxies.bulkMigrateConfirm', { n: ids.length, provider: f.provider }))) return
  migrating.value = true
  f.error = ''
  f.results = []
  try {
    const r = await adminApi.bulkMigrateIpProxies(ids, {
      provider: f.provider,
      cc: f.cc || 'PH',
      state: f.state || '',
      city: f.city || '',
      verify: f.verify,
    })
    f.results = r.results || []
    toast(t('ipProxies.bulkMigrateDone', { s: r.succeeded, total: r.total }), r.failed ? 'warning' : 'success')
    await load()
  } catch (e) { f.error = e.message }
  finally { migrating.value = false }
}

async function bulkDelete() {
  if (!confirm(t('ipProxies.bulkDeleteConfirm', { n: selected.value.size }))) return
  bulkDeleting.value = true
  try {
    const r = await adminApi.bulkDeleteIpProxies([...selected.value])
    toast(t('ipProxies.bulkDeleteDone', { n: r.deleted }), 'success')
    selected.value = new Set()
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { bulkDeleting.value = false }
}

// ── Forms ─────────────────────────────────────────────────────────────────────
const form = ref({
  show: false, id: null,
  label: '', host: '', port: '', proxy_type: 'http',
  username: '', password: '', region: '',
  status: 'active', notes: '', error: '',
});

const bulk = ref({ show: false, raw: '', proxy_type: 'socks5', region: '', error: '', result: '', errors: [] });
const bulkSaving = ref(false);

function parseProxyLine(line) {
  line = (line || '').trim();
  if (!line || line.startsWith('#')) return null;
  line = line.replace(/^(https?|socks[45]):\/\//i, '');
  let host, port, username, password;
  if (line.includes('@')) {
    const atIdx = line.lastIndexOf('@');
    const before = line.slice(0, atIdx);
    const after  = line.slice(atIdx + 1);
    const afterColon = after.lastIndexOf(':');
    const afterPort  = afterColon >= 0 ? parseInt(after.slice(afterColon + 1), 10) : NaN;
    if (Number.isFinite(afterPort) && afterPort > 0 && afterPort <= 65535) {
      host = after.slice(0, afterColon); port = afterPort;
      const c = before.indexOf(':');
      username = c >= 0 ? before.slice(0, c) : before;
      password = c >= 0 ? before.slice(c + 1) : null;
    } else {
      const beforeColon = before.lastIndexOf(':');
      if (beforeColon < 0) return null;
      host = before.slice(0, beforeColon); port = parseInt(before.slice(beforeColon + 1), 10);
      const c = after.indexOf(':');
      username = c >= 0 ? after.slice(0, c) : after;
      password = c >= 0 ? after.slice(c + 1) : null;
    }
  } else {
    const parts = line.split(':');
    if (parts.length < 2) return null;
    host = parts[0]; port = parseInt(parts[1], 10);
    username = parts[2] || null;
    password = parts.length > 3 ? parts.slice(3).join(':') : null;
  }
  if (!host || !Number.isFinite(port) || port < 1 || port > 65535) return null;
  return { host: host.trim(), port, username: username?.trim() || null, password: password || null };
}

const bulkPreview = computed(() => {
  const lines = bulk.value.raw.split('\n').filter(l => l.trim());
  let valid = 0, invalid = 0;
  for (const l of lines) { parseProxyLine(l) ? valid++ : invalid++; }
  return { valid, invalid };
});

function openBulk() {
  Object.assign(bulk.value, { show: true, raw: '', proxy_type: 'socks5', region: '', error: '', result: '', errors: [] });
}

async function submitBulk() {
  bulk.value.error = ''; bulk.value.result = ''; bulk.value.errors = [];
  const lines = bulk.value.raw.split('\n').map(l => l.trim()).filter(Boolean);
  if (!lines.length) { bulk.value.error = t('ipProxies.bulkImportEmpty'); return; }
  bulkSaving.value = true;
  try {
    const r = await adminApi.bulkImportIpProxies({ lines, proxy_type: bulk.value.proxy_type, region: bulk.value.region || null });
    bulk.value.result = t('ipProxies.bulkImportResult', { imported: r.imported, failed: r.failed });
    bulk.value.errors = r.errors || [];
    if (r.imported > 0) await load();
    if (!r.failed) bulk.value.show = false;
  } catch (e) { bulk.value.error = e.message; }
  finally { bulkSaving.value = false; }
}

async function load() {
  loading.value = true;
  page.value = 1;
  selected.value = new Set();
  const q = {};
  if (filterStatus.value) q.status = filterStatus.value;
  try { proxies.value = await adminApi.getIpProxies(q); }
  catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

function openCreate() {
  Object.assign(form.value, { show: true, id: null, label: '', host: '', port: '', proxy_type: 'socks5', username: '', password: '', region: '', status: 'active', notes: '', error: '' });
}
function openEdit(p) {
  Object.assign(form.value, { show: true, id: p.id, label: p.label, host: p.host, port: p.port, proxy_type: p.proxy_type, username: p.username || '', password: '', region: p.region || '', status: p.status, notes: p.notes || '', error: '' });
}

async function save() {
  form.value.error = '';
  if (!form.value.host || !form.value.port) { form.value.error = t('ipProxies.requiredFields'); return; }
  saving.value = true;
  try {
    const body = { label: form.value.label, host: form.value.host, port: Number(form.value.port), proxy_type: form.value.proxy_type, username: form.value.username || null, region: form.value.region || null, status: form.value.status, notes: form.value.notes || null };
    if (form.value.password) body.password = form.value.password;
    if (form.value.id) { await adminApi.updateIpProxy(form.value.id, body); toast(t('ipProxies.updated'), 'success'); }
    else { await adminApi.createIpProxy(body); toast(t('ipProxies.created'), 'success'); }
    form.value.show = false;
    await load();
  } catch (e) { form.value.error = e.message; }
  finally { saving.value = false; }
}

async function testOne(p) {
  testingId.value = p.id;
  try {
    const r = await adminApi.testIpProxy(p.id);
    toast(r.ok ? t('ipProxies.testPass') : t('ipProxies.testFail'), r.ok ? 'success' : 'error');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { testingId.value = null; }
}

// ── Generate modal (shared: IPDeep / B2Proxy) ────────────────────────────────
// The state ref keeps its historical `ipfoxy` name; IPFoxy itself is retired.
const IPFOXY_COUNTRIES = [
  { code: 'PH', name: 'Philippines' }, { code: 'SG', name: 'Singapore' }, { code: 'HK', name: 'Hong Kong' },
  { code: 'TW', name: 'Taiwan' }, { code: 'MY', name: 'Malaysia' }, { code: 'TH', name: 'Thailand' },
  { code: 'VN', name: 'Vietnam' }, { code: 'ID', name: 'Indonesia' }, { code: 'JP', name: 'Japan' },
  { code: 'KR', name: 'Korea' }, { code: 'IN', name: 'India' }, { code: 'US', name: 'United States' },
  { code: 'CA', name: 'Canada' }, { code: 'GB', name: 'United Kingdom' }, { code: 'AU', name: 'Australia' },
  { code: 'DE', name: 'Germany' }, { code: 'FR', name: 'France' }, { code: 'BR', name: 'Brazil' },
  { code: 'AE', name: 'United Arab Emirates' }, { code: 'TR', name: 'Turkey' },
];
const ipfoxyRegions = ref([]);
const ipfoxy = ref({
  show: false, provider: 'ipdeep', cc: 'PH', state: '', city: '', count: 5,
  saving: false, error: '', result: '', regionsLoading: false, regionsError: '',
});
const ipfoxyCountryOptions = computed(() => {
  if (!ipfoxyRegions.value.length) return IPFOXY_COUNTRIES;
  const seen = new Map();
  for (const r of ipfoxyRegions.value) {
    if (r.country_code && !seen.has(r.country_code)) {
      seen.set(r.country_code, { code: r.country_code, name: r.country || r.country_code });
    }
  }
  return [...seen.values()];
});
const ipfoxyStateOptions = computed(() => {
  if (!ipfoxyRegions.value.length) return [];
  const set = new Set();
  for (const r of ipfoxyRegions.value) {
    if (r.country_code === ipfoxy.value.cc && r.state_code) set.add(r.state_code);
  }
  return [...set].sort();
});
const ipfoxyCityOptions = computed(() => {
  if (!ipfoxyRegions.value.length || !ipfoxy.value.state) return [];
  const set = new Set();
  for (const r of ipfoxyRegions.value) {
    if (r.country_code === ipfoxy.value.cc && r.state_code === ipfoxy.value.state && r.city_code) set.add(r.city_code);
  }
  return [...set].sort();
});
function onIpfoxyCountryChange() {
  ipfoxy.value.state = '';
  ipfoxy.value.city = '';
}
function openIpdeep() {
  ipfoxy.value = {
    show: true, provider: 'ipdeep', cc: 'PH', state: '', city: '', count: 5,
    saving: false, error: '', result: '', regionsLoading: false, regionsError: '',
  };
}
function openB2proxy() {
  ipfoxy.value = {
    show: true, provider: 'b2proxy', cc: 'PH', state: '', city: '', count: 5,
    saving: false, error: '', result: '', regionsLoading: false, regionsError: '',
  };
}
async function submitIpfoxy() {
  const f = ipfoxy.value;
  f.error = ''; f.result = '';
  if (!f.count || f.count < 1) { f.error = t('ipProxies.ipfoxyCountRequired'); return; }
  f.saving = true;
  try {
    const payload = { count: f.count, cc: f.cc || 'PH', state: f.state || '', city: f.city || '' };
    const r = f.provider === 'ipdeep'  ? await adminApi.ipdeepGenerate(payload)
            : await adminApi.b2proxyGenerate(payload);
    f.result = t('ipProxies.' + f.provider + 'Created', { n: r.created });
    await load();
  } catch (e) { f.error = e.message; }
  finally { f.saving = false; }
}

// Rotates proxies that answer from an address another proxy already holds.
// Manual on purpose: finding duplicates needs current exit IPs, and those cost a
// probe each — run it right after a batch test, while the readings are fresh.
const deduping = ref(false);
async function dedupeRotate() {
  deduping.value = true;
  try {
    const r = await adminApi.dedupeRotateIpProxies({ minutes: 30, max: 10 });
    if (!r.duplicate_rows) {
      toast(t('ipProxies.dedupeNone'), 'success');
      return;
    }
    const stuck = r.results.filter(x => !x.ok).length;
    toast(t('ipProxies.dedupeDone', {
      resolved: r.resolved,
      attempted: r.attempted,
      groups: r.duplicate_groups,
      skipped: r.skipped,
    }), stuck ? 'warning' : 'success');
    if (stuck) console.warn('[dedupe] unresolved:', r.results.filter(x => !x.ok));
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { deduping.value = false; }
}

const rotatingId = ref(null);
async function rotateOne(p) {
  rotatingId.value = p.id;
  try {
    const r = await adminApi.rotateIpProxy(p.id);
    toast(r.ok ? t('ipProxies.rotated', { ip: r.exit_ip || '—' }) : t('ipProxies.rotateFail'), r.ok ? 'success' : 'warning');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { rotatingId.value = null; }
}

// Scoped to what is on screen: every probe spends metered proxy traffic, so
// "test all" must not quietly sweep the entire pool when the operator only
// wants to check the rows they filtered down to.
const testableProxies = computed(() => filtered.value.filter(p => p.status === 'active'));

async function testAll() {
  const active = testableProxies.value;
  if (!active.length) return;
  testing.value = true;
  testProgress.value = { done: 0, total: active.length };
  let pass = 0, fail = 0;
  const CONCURRENCY = 8;
  let cursor = 0;
  async function worker() {
    while (cursor < active.length) {
      const p = active[cursor++];
      try { const r = await adminApi.testIpProxy(p.id); r.ok ? pass++ : fail++; }
      catch { fail++; }
      testProgress.value = { done: pass + fail, total: active.length };
    }
  }
  try {
    await Promise.all(Array.from({ length: Math.min(CONCURRENCY, active.length) }, worker));
    toast(t('ipProxies.testAllDone', { pass, fail }), 'success');
    await load();
  } finally {
    testing.value = false;
  }
}

async function remove(p) {
  if (!confirm(t('ipProxies.deleteConfirm', { label: p.label }))) return;
  try { await adminApi.deleteIpProxy(p.id); toast(t('ipProxies.deleted'), 'success'); await load(); }
  catch (e) { toast(e.message, 'error'); }
}

// Always render the last-check time in Manila time (Asia/Manila), regardless of
// the viewer's browser timezone. 'sv-SE' yields a YYYY-MM-DD HH:mm:ss format.
function fmtManila(v) {
  if (!v) return '—';
  return new Date(v).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' }).slice(0, 16);
}

async function checkAndAutoRotate() {
  if (!autoRotate.value) return;
  // Bound + known-broken only. Untested (null) is the normal resting state now
  // that routine probing is off, and every rotation costs two probes' worth of
  // metered traffic — sweeping the untested pool would burn it continuously
  // while this page sits open. Unbound rows are proven when they get bound.
  const targets = proxies.value.filter(p =>
    p.status === 'active' &&
    p.is_used &&
    isDynamicProxy(p) &&
    p.last_check_ok === 0
  );
  const now = Date.now();
  const rotateIds = targets
    .map(p => p.id)
    .filter(id => {
      const last = lastRotatedAt.value[id] || 0;
      return now - last > 5 * 60 * 1000;
    });
  if (rotateIds.length > 0) {
    rotateIds.forEach(id => {
      lastRotatedAt.value[id] = now;
    });
    try {
      await adminApi.batchRotateIpProxy(rotateIds);
      toast(t('ipProxies.autoRotatedN', { n: rotateIds.length }), 'success');
      await load();
    } catch (e) {
      console.error('[autoRotate] Batch rotate proxies failed:', e.message);
    }
  }
}

function isDynamicProxy(p) {
  return /-(sessid|session)-/.test(p?.username || '');
}

watch(autoRotate, (enabled) => {
  localStorage.setItem('auto_rotate_abnormal_ip', String(enabled));
  if (enabled) {
    if (!autoRotateTimer.value) {
      checkAndAutoRotate();
      autoRotateTimer.value = setInterval(async () => {
        await load();
        await checkAndAutoRotate();
      }, 15000);
    }
  } else {
    if (autoRotateTimer.value) {
      clearInterval(autoRotateTimer.value);
      autoRotateTimer.value = null;
    }
  }
});

onBeforeUnmount(() => {
  if (autoRotateTimer.value) {
    clearInterval(autoRotateTimer.value);
  }
});

onMounted(async () => {
  await load();
  if (autoRotate.value) {
    checkAndAutoRotate();
    autoRotateTimer.value = setInterval(async () => {
      await load();
      await checkAndAutoRotate();
    }, 15000);
  }
});
</script>

<style scoped>
.auto-rotate-switch {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  padding: 6px 14px;
  border-radius: 9999px;
  height: 32px;
  cursor: pointer;
  user-select: none;
  transition: all 0.2s ease;
  box-shadow: 0 1px 2px rgba(0,0,0,0.05);
  flex-shrink: 0;
  min-width: max-content;
}

.auto-rotate-switch:hover {
  border-color: #cbd5e1;
  background: #f1f5f9;
}

.auto-rotate-switch.active {
  background: #f0fdf4;
  border-color: #bbf7d0;
}

.auto-rotate-switch.active:hover {
  background: #dcfce7;
  border-color: #86efac;
}

.switch-track {
  width: 32px;
  height: 18px;
  background: #cbd5e1;
  border-radius: 9999px;
  position: relative;
  transition: background-color 0.2s ease;
}

.auto-rotate-switch.active .switch-track {
  background: #22c55e;
}

.switch-thumb {
  width: 14px;
  height: 14px;
  background: white;
  border-radius: 50%;
  position: absolute;
  top: 2px;
  left: 2px;
  transition: transform 0.2s cubic-bezier(0.4, 0, 0.2, 1);
  box-shadow: 0 1px 3px rgba(0,0,0,0.15);
}

.auto-rotate-switch.active .switch-thumb {
  transform: translateX(14px);
}

.switch-label {
  font-size: 12px;
  font-weight: 600;
  color: #475569;
  white-space: nowrap;
}

.auto-rotate-switch.active .switch-label {
  color: #15803d;
}
</style>
