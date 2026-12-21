<template>
  <div class="stack">
    <div class="panel table-toolbar log-toolbar">
      <button @click="load" :disabled="loading">{{ loading ? $t('common.loading') : $t('common.refresh') }}</button>
      <select v-model="filters.type" @change="search">
        <option v-for="f in typeOptions" :key="f.value" :value="f.value">{{ f.label }}</option>
      </select>
      <select v-model="filters.success" @change="search">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option value="true">{{ $t('loginLogs.success') }}</option>
        <option value="false">{{ $t('loginLogs.failed') }}</option>
      </select>
      <input v-model="filters.date_from" type="date" class="log-date" @change="search" />
      <input v-model="filters.date_to" type="date" class="log-date" @change="search" />
      <input v-model.trim="filters.keyword" :placeholder="$t('loginLogs.searchPlaceholder')" class="log-search" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <div v-if="loading && !list.length" class="ll-empty">{{ $t('common.loading') }}</div>
      <table v-else class="ll-table">
        <thead>
          <tr>
            <th>{{ $t('loginLogs.type') }}</th>
            <th>{{ $t('loginLogs.username') }}</th>
            <th>{{ $t('loginLogs.ip') }}</th>
            <th style="text-align:center">{{ $t('common.status') }}</th>
            <th>{{ $t('loginLogs.failReason') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length && !loading">
            <td colspan="6" class="ll-empty">{{ $t('loginLogs.noData') }}</td>
          </tr>
          <tr v-for="row in list" :key="`${row.type}-${row.id}`" :class="!row.success ? 'll-row-fail' : ''">
            <td><span class="ll-type-badge" :class="`ll-type-${row.type}`">{{ $t(`loginLogs.${row.type}Type`) }}</span></td>
            <td class="ll-username">{{ row.username }}</td>
            <td class="ll-ip">{{ row.ip || '—' }}</td>
            <td style="text-align:center">
              <span v-if="row.success" class="ll-ok">✓</span>
              <span v-else class="ll-fail">✗</span>
            </td>
            <td class="ll-reason">{{ row.fail_reason || '—' }}</td>
            <td class="ll-date">{{ fmtDate(row.created_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="total > 0" class="panel pagination">
      <span>{{ $t('common.total') }}: {{ total }}</span>
      <select v-model.number="pageSize" @change="search">
        <option v-for="n in [20, 50, 100, 200]" :key="n" :value="n">{{ n }} {{ $t('common.perPage') }}</option>
      </select>
      <button :disabled="page <= 1" @click="changePage(page - 1)">‹ {{ $t('common.prev') }}</button>
      <span>{{ page }} / {{ totalPages }}</span>
      <button :disabled="page >= totalPages" @click="changePage(page + 1)">{{ $t('common.next') }} ›</button>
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
const list    = ref([]);
const total   = ref(0);
const page    = ref(1);
const pageSize = ref(50);
const loading  = ref(false);
const filters  = ref({ type: '', success: '', keyword: '', date_from: '', date_to: '' });
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

const typeOptions = computed(() => [
  { value: '',         label: t('loginLogs.allTypes') },
  { value: 'admin',    label: t('loginLogs.adminType') },
  { value: 'merchant', label: t('loginLogs.merchantType') },
]);

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const p = n => String(n).padStart(2, '0');
  return `${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

async function load() {
  loading.value = true;
  try {
    const data = await adminApi.getLoginLogs({ ...filters.value, page: page.value, page_size: pageSize.value });
    list.value  = data.list || [];
    total.value = data.total || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

function search()      { page.value = 1; load(); }
function changePage(p) { page.value = p; load(); }
onMounted(load);
</script>

<style scoped>
.ll-table { width:100%; white-space:nowrap; }
.ll-table th, .ll-table td { vertical-align:middle; }
.ll-empty  { text-align:center; color:#94a3b8; padding:40px; font-size:13px; }
.ll-type-badge { display:inline-block; padding:2px 8px; border-radius:99px; font-size:11px; font-weight:600; }
.ll-type-admin    { background:#fae8ff; color:#7e22ce; }
.ll-type-merchant { background:#dbeafe; color:#1e40af; }
.ll-username { font-size:13px; font-weight:500; }
.ll-ip      { font-size:12px; color:#64748b; font-family:monospace; }
.ll-ok   { color:#16a34a; font-weight:700; }
.ll-fail { color:#dc2626; font-weight:700; }
.ll-reason { font-size:12px; color:#dc2626; max-width:200px; white-space:normal; }
.ll-date   { font-size:12px; color:#94a3b8; font-variant-numeric:tabular-nums; }
.ll-row-fail td { background:#fff7f7; }
</style>
