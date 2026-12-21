<template>
  <div class="stack">

    <!-- ══ Toolbar ══ -->
    <div class="panel ss-toolbar">
      <div class="ss-toolbar-left">
        <button @click="load">{{ $t('common.refresh') }}</button>
        <select v-model="filters.group_name" @change="load">
          <option value="">{{ $t('systemSettings.allGroups') }}</option>
          <option v-for="g in groups" :key="g" :value="g">{{ g }}</option>
        </select>
      </div>
      <div class="ss-toolbar-right">
        <input
          v-model.trim="filters.keyword"
          :placeholder="$t('systemSettings.searchPlaceholder')"
          @keyup.enter="load"
        />
        <button @click="load">{{ $t('common.search') }}</button>
      </div>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table class="ss-table">
        <thead>
          <tr>
            <th class="col-group">{{ $t('systemSettings.group') }}</th>
            <th class="col-name">{{ $t('systemSettings.label') }}</th>
            <th class="col-value">{{ $t('systemSettings.settingValue') }}</th>
            <th class="col-desc">{{ $t('systemSettings.description') }}</th>
            <th class="col-updated">{{ $t('common.updatedAt') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="5" class="ss-empty">{{ $t('systemSettings.noData') }}</td>
          </tr>

          <tr v-for="row in list" :key="row.id" class="ss-row">

            <!-- Group -->
            <td class="col-group">
              <span class="ss-group-tag" :class="`ss-group-${row.group_name}`">
                {{ row.group_name || '—' }}
              </span>
            </td>

            <!-- Name + Key -->
            <td class="col-name">
              <div class="ss-name">{{ row.label || row.setting_key }}</div>
              <div class="ss-key">{{ row.setting_key }}</div>
            </td>

            <!-- Value editor -->
            <td class="col-value">

              <!-- Boolean -->
              <label v-if="row.value_type === 'boolean'" class="ss-bool">
                <span class="toggle-switch">
                  <input
                    type="checkbox"
                    :checked="isTruthy(row.setting_value)"
                    :disabled="saving === row.setting_key"
                    @change="saveBool(row, $event.target.checked)"
                  />
                  <span class="toggle-slider"></span>
                </span>
                <span class="ss-bool-label" :class="isTruthy(row.setting_value) ? 'ss-bool-on' : 'ss-bool-off'">
                  {{ isTruthy(row.setting_value) ? $t('common.on') : $t('common.off') }}
                </span>
                <span v-if="saving === row.setting_key" class="ss-saving-indicator">…</span>
              </label>

              <!-- Number / String -->
              <div v-else class="ss-inline-editor">
                <input
                  v-model="row._edit"
                  :type="row.value_type === 'number' ? 'number' : 'text'"
                  class="ss-value-input"
                  :class="{ 'ss-dirty': row._edit !== row.setting_value }"
                />
                <button
                  class="ss-save-btn"
                  :class="{ 'ss-saving': saving === row.setting_key }"
                  :disabled="saving === row.setting_key"
                  @click="saveRow(row)"
                >
                  <span v-if="saving === row.setting_key">
                    <span class="spinner"></span>{{ $t('systemSettings.saving') }}
                  </span>
                  <span v-else>{{ $t('common.save') }}</span>
                </button>
              </div>

            </td>

            <!-- Description -->
            <td class="col-desc">
              <span class="ss-desc">{{ row.description || '—' }}</span>
            </td>

            <!-- Updated At -->
            <td class="col-updated ss-date">{{ fmtDate(row.updated_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

const list = ref([]);
const saving = ref(null);
const filters = ref({ group_name: '', keyword: '' });

const groups = computed(() => {
  const seen = new Set(list.value.map((r) => r.group_name).filter(Boolean));
  return [...seen].sort();
});

function isTruthy(v) {
  return v === 'true' || v === '1';
}

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const mo = String(d.getMonth() + 1).padStart(2, '0');
  const dd = String(d.getDate()).padStart(2, '0');
  const hh = String(d.getHours()).padStart(2, '0');
  const mm = String(d.getMinutes()).padStart(2, '0');
  return `${mo}-${dd} ${hh}:${mm}`;
}

async function load() {
  try {
    const data = await adminApi.getSystemSettings(filters.value);
    list.value = (data.list || []).map((r) => ({ ...r, _edit: r.setting_value ?? '' }));
  } catch (e) {
    toast(e.message, 'error');
  }
}

async function saveRow(row) {
  saving.value = row.setting_key;
  try {
    const updated = await adminApi.updateSystemSetting(row.setting_key, { setting_value: row._edit });
    row.setting_value = updated.setting_value;
    row._edit = updated.setting_value ?? '';
    row.updated_at = updated.updated_at;
    toast(t('systemSettings.saved'), 'success');
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    saving.value = null;
  }
}

async function saveBool(row, checked) {
  saving.value = row.setting_key;
  const val = checked ? 'true' : 'false';
  try {
    const updated = await adminApi.updateSystemSetting(row.setting_key, { setting_value: val });
    row.setting_value = updated.setting_value;
    row._edit = updated.setting_value ?? '';
    row.updated_at = updated.updated_at;
    toast(t('systemSettings.saved'), 'success');
  } catch (e) {
    toast(e.message, 'error');
    await load();
  } finally {
    saving.value = null;
  }
}

onMounted(load);
</script>

<style scoped>
/* ── Toolbar ── */
.ss-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  flex-wrap: wrap;
}

.ss-toolbar-left,
.ss-toolbar-right {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.ss-toolbar select,
.ss-toolbar input {
  height: 34px;
  padding: 0 10px;
  font-size: 13px;
  width: auto;
}

.ss-toolbar select { min-width: 130px; max-width: 160px; }
.ss-toolbar input  { min-width: 180px; max-width: 240px; }
.ss-toolbar button { height: 34px; padding: 0 14px; font-size: 13px; white-space: nowrap; }

/* ── Table columns ── */
.ss-table { white-space: nowrap; }
.ss-table th, .ss-table td { vertical-align: middle; }

.col-group   { width: 100px; }
.col-name    { min-width: 200px; white-space: normal; }
.col-value   { min-width: 240px; }
.col-desc    { min-width: 180px; max-width: 280px; white-space: normal; }
.col-updated { width: 90px; white-space: nowrap; }

/* ── Group tags ── */
.ss-group-tag {
  display: inline-block;
  font-size: 11px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.04em;
  padding: 3px 8px;
  border-radius: 4px;
  background: #f1f5f9;
  color: #475569;
}

.ss-group-receiver  { background: #dbeafe; color: #1e40af; }
.ss-group-scheduler { background: #fef9c3; color: #854d0e; }
.ss-group-payout    { background: #dcfce7; color: #166534; }
.ss-group-usdt      { background: #fae8ff; color: #7e22ce; }

/* ── Name + Key ── */
.ss-name {
  font-size: 13px;
  font-weight: 600;
  color: #111827;
  line-height: 1.4;
}

.ss-key {
  font-size: 11px;
  font-family: ui-monospace, 'Cascadia Code', 'Source Code Pro', Menlo, monospace;
  color: #94a3b8;
  margin-top: 2px;
  letter-spacing: 0.01em;
}

/* ── Inline editor ── */
.ss-inline-editor {
  display: flex;
  align-items: center;
  gap: 6px;
}

.ss-value-input {
  width: 140px;
  height: 30px;
  padding: 0 8px;
  font-size: 13px;
  border-radius: 5px;
  border: 1px solid #cbd5e1;
  transition: border-color 0.15s;
}

.ss-value-input:focus {
  border-color: #2563eb;
  outline: none;
  box-shadow: 0 0 0 2px rgba(37, 99, 235, 0.12);
}

.ss-value-input.ss-dirty {
  border-color: #f59e0b;
  background: #fffbeb;
}

.ss-save-btn {
  height: 30px;
  padding: 0 12px;
  font-size: 12px;
  white-space: nowrap;
  flex-shrink: 0;
  display: inline-flex;
  align-items: center;
  gap: 4px;
}

/* ── Boolean toggle ── */
.ss-bool {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  user-select: none;
}

.ss-bool-label {
  font-size: 12px;
  font-weight: 600;
  min-width: 40px;
}

.ss-bool-on  { color: #16a34a; }
.ss-bool-off { color: #94a3b8; }

.ss-saving-indicator {
  font-size: 12px;
  color: #94a3b8;
  margin-left: 2px;
}

/* ── Description ── */
.ss-desc {
  display: block;
  font-size: 12px;
  color: #64748b;
  white-space: normal;
  word-break: break-word;
  line-height: 1.5;
}

/* ── Date ── */
.ss-date {
  font-size: 12px;
  color: #94a3b8;
  font-variant-numeric: tabular-nums;
}

/* ── Empty ── */
.ss-empty {
  text-align: center;
  color: #94a3b8;
  padding: 40px;
  font-size: 13px;
  white-space: normal;
}

/* ── Row hover ── */
.ss-row:hover td { background: #fafbfc; }

/* ── Mobile ── */
@media (max-width: 768px) {
  .ss-toolbar {
    flex-direction: column;
    align-items: stretch;
  }
  .ss-toolbar-left,
  .ss-toolbar-right {
    width: 100%;
  }
  .ss-toolbar select,
  .ss-toolbar input {
    flex: 1;
    max-width: 100%;
  }
  .ss-value-input {
    width: 110px;
  }
}
</style>
