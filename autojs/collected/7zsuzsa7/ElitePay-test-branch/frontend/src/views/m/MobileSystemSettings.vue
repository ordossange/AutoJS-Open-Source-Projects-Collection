<template>
  <div class="m-page">
    <header class="m-top">
      <button class="m-top__back" @click="router.push('/m/home')">{{ $t('mSystemSettings.back') }}</button>
      <span class="m-top__title">{{ $t('mSystemSettings.title') }}</span>
      <span class="m-top__spacer"></span>
    </header>

    <div class="m-body">
      <!-- Filters -->
      <div class="card">
        <div class="filters">
          <input
            class="inp"
            v-model="keyword"
            :placeholder="$t('mSystemSettings.phSearch')"
            @keyup.enter="reload"
          />
          <select class="inp" v-model="groupFilter" @change="reload">
            <option value="">{{ $t('mSystemSettings.allGroups') }}</option>
            <option v-for="g in groupOptions" :key="g" :value="g">{{ g }}</option>
          </select>
        </div>
        <button class="btn btn--primary btn--block" @click="reload">{{ $t('mSystemSettings.query') }}</button>
      </div>

      <div v-if="loading" class="muted-line">{{ $t('common.loading') }}</div>
      <div v-else-if="error" class="err-line">{{ error }}</div>
      <div v-else-if="!groups.length" class="muted-line">{{ $t('common.noData') }}</div>

      <!-- Groups -->
      <div v-else>
        <div class="card" v-for="grp in groups" :key="grp.name">
          <div class="grp-head" @click="toggleGroup(grp.name)">
            <span class="grp-title">{{ grp.name || $t('mSystemSettings.ungrouped') }}</span>
            <span class="grp-meta">
              <span class="chip">{{ $t('mSystemSettings.itemsCount', { n: grp.items.length }) }}</span>
              <span class="caret">{{ openGroups[grp.name] ? '▾' : '▸' }}</span>
            </span>
          </div>

          <div v-show="openGroups[grp.name]" class="grp-body">
            <div class="item" v-for="it in grp.items" :key="it.setting_key">
              <div class="item-top">
                <span class="item-label">{{ it.label || it.setting_key }}</span>
                <span class="chip chip--type">{{ it.value_type || 'string' }}</span>
              </div>
              <div class="item-key">{{ it.setting_key }}</div>
              <div class="item-desc" v-if="it.description">{{ it.description }}</div>

              <!-- Editing -->
              <div v-if="editingKey === it.setting_key" class="edit-box">
                <select
                  v-if="it.value_type === 'boolean'"
                  class="inp"
                  v-model="editValue"
                >
                  <option value="true">{{ $t('mSystemSettings.boolTrue') }}</option>
                  <option value="false">{{ $t('mSystemSettings.boolFalse') }}</option>
                </select>
                <input
                  v-else-if="it.value_type === 'number'"
                  class="inp"
                  type="number"
                  v-model="editValue"
                />
                <textarea
                  v-else
                  class="inp inp--area"
                  v-model="editValue"
                ></textarea>

                <div class="edit-actions">
                  <button class="btn btn--ghost" @click="cancelEdit" :disabled="saving">{{ $t('common.cancel') }}</button>
                  <button class="btn btn--primary" @click="save(it)" :disabled="saving">
                    {{ saving ? $t('common.saving') : $t('common.save') }}
                  </button>
                </div>
              </div>

              <!-- Display -->
              <div v-else class="view-box">
                <div class="item-val">
                  <span v-if="it.value_type === 'boolean'"
                        class="chip"
                        :class="it.setting_value === 'true' ? 'chip--ok' : 'chip--off'">
                    {{ it.setting_value === 'true' ? $t('mSystemSettings.onTrue') : $t('mSystemSettings.offFalse') }}
                  </span>
                  <span v-else class="val-text">{{ displayVal(it) }}</span>
                </div>
                <button class="btn btn--ghost btn--sm" @click="startEdit(it)">{{ $t('common.edit') }}</button>
              </div>

              <div class="item-time" v-if="it.updated_at">{{ $t('mSystemSettings.updatedAt', { time: fmtTime(it.updated_at) }) }}</div>
            </div>
          </div>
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

const loading = ref(false);
const saving = ref(false);
const error = ref('');
const items = ref([]);

const keyword = ref('');
const groupFilter = ref('');
const groupOptions = ref([]);

const openGroups = ref({});
const editingKey = ref('');
const editValue = ref('');

const groups = computed(() => {
  const map = new Map();
  for (const it of items.value) {
    const g = it.group_name || '';
    if (!map.has(g)) map.set(g, []);
    map.get(g).push(it);
  }
  return Array.from(map.entries()).map(([name, list]) => ({ name, items: list }));
});

function displayVal(it) {
  const v = it.setting_value;
  return (v === null || v === undefined || v === '') ? t('mSystemSettings.emptyVal') : v;
}

function fmtTime(s) {
  const d = new Date(s);
  if (isNaN(d.getTime())) return s;
  const p = n => String(n).padStart(2, '0');
  return `${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

function toggleGroup(name) {
  openGroups.value[name] = !openGroups.value[name];
}

function startEdit(it) {
  editingKey.value = it.setting_key;
  editValue.value = it.setting_value ?? '';
}

function cancelEdit() {
  editingKey.value = '';
  editValue.value = '';
}

async function save(it) {
  if (!window.confirm(t('mSystemSettings.saveConfirm', { label: it.label || it.setting_key, value: editValue.value }))) return;
  saving.value = true;
  try {
    await adminApi.updateSystemSetting(it.setting_key, { setting_value: String(editValue.value) });
    cancelEdit();
    await reload();
  } catch (e) {
    alert(t('mSystemSettings.saveFailedPrefix') + (e?.message || e));
  } finally {
    saving.value = false;
  }
}

async function reload() {
  loading.value = true;
  error.value = '';
  try {
    const q = {};
    if (groupFilter.value) q.group_name = groupFilter.value;
    if (keyword.value.trim()) q.keyword = keyword.value.trim();
    const res = await adminApi.getSystemSettings(q);
    const list = res?.list || [];
    items.value = list;

    // Build group options from full set (only when no group filter active)
    if (!groupFilter.value) {
      const set = new Set();
      for (const it of list) if (it.group_name) set.add(it.group_name);
      groupOptions.value = Array.from(set);
    }

    // Default-open all groups
    for (const g of groups.value) {
      if (!(g.name in openGroups.value)) openGroups.value[g.name] = true;
    }
  } catch (e) {
    error.value = e?.message || String(e);
  } finally {
    loading.value = false;
  }
}

onMounted(reload);
</script>

<style scoped>
.m-page { background:#f4f7f6; min-height:100dvh; display:flex; flex-direction:column; }
.m-top { display:flex; align-items:center; height:48px; background:#0f766e; color:#fff; padding:0 8px; }
.m-top__back { background:transparent; border:none; color:#fff; font-size:16px; padding:6px 8px; }
.m-top__title { flex:1; text-align:center; font-size:17px; font-weight:600; }
.m-top__spacer { width:56px; }
.m-body { flex:1; padding:14px; overflow-y:auto; }

.card { background:#fff; border-radius:14px; padding:14px; margin-bottom:12px; box-shadow:0 2px 8px rgba(15,118,110,.06); }

.filters { display:flex; gap:8px; margin-bottom:10px; }
.filters .inp { flex:1; }

.inp {
  width:100%; height:44px; border:1px solid #d8dce6; border-radius:10px;
  padding:0 12px; font-size:16px; box-sizing:border-box; background:#fff; color:#134e4a;
}
.inp:focus { outline:none; border-color:#0f766e; }
.inp--area { height:auto; min-height:88px; padding:10px 12px; resize:vertical; }

.btn { height:44px; border:none; border-radius:10px; font-size:15px; padding:0 16px; }
.btn--block { width:100%; }
.btn--primary { background:#0f766e; color:#fff; }
.btn--ghost { background:#fff; color:#0f766e; border:1px solid #0f766e; }
.btn--sm { height:34px; padding:0 12px; font-size:14px; }
.btn:disabled { opacity:.6; }

.muted-line { color:#8a93a6; text-align:center; padding:20px; }
.err-line { color:#e64340; padding:12px; }

.grp-head { display:flex; align-items:center; justify-content:space-between; cursor:pointer; }
.grp-title { font-size:16px; font-weight:600; color:#134e4a; }
.grp-meta { display:flex; align-items:center; gap:8px; }
.caret { color:#8a93a6; font-size:14px; }

.grp-body { margin-top:10px; }
.item { border-top:1px solid #eef1f4; padding:12px 0; }
.item:first-child { border-top:none; }
.item-top { display:flex; align-items:center; justify-content:space-between; gap:8px; }
.item-label { font-size:15px; font-weight:600; color:#134e4a; }
.item-key { font-size:12px; color:#8a93a6; margin-top:2px; word-break:break-all; }
.item-desc { font-size:13px; color:#5a6478; margin-top:4px; }
.item-time { font-size:11px; color:#8a93a6; margin-top:6px; }

.view-box { display:flex; align-items:center; justify-content:space-between; gap:10px; margin-top:8px; }
.item-val { flex:1; min-width:0; }
.val-text { font-size:14px; color:#134e4a; word-break:break-all; }

.edit-box { margin-top:8px; }
.edit-actions { display:flex; gap:8px; margin-top:8px; }
.edit-actions .btn { flex:1; }

.chip { display:inline-block; border-radius:999px; background:#e6f3f1; color:#0f766e; font-size:12px; padding:2px 8px; }
.chip--type { background:#eef1f4; color:#5a6478; }
.chip--ok { background:#e6f7f0; color:#0e8a63; }
.chip--off { background:#fdeaea; color:#e64340; }
</style>
