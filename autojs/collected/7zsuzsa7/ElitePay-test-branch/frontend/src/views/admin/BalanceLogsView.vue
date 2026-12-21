<template>
  <div class="stack">
    <div class="panel table-toolbar log-toolbar">
      <button @click="load" :disabled="loading">{{ loading ? $t('common.loading') : $t('common.refresh') }}</button>
      <select v-model="filters.change_type" @change="search">
        <option value="">{{ $t('balanceLogs.allTypes') }}</option>
        <option v-for="t in changeTypes" :key="t" :value="t">{{ $t(`balanceLogs.types.${t}`) }}</option>
      </select>
      <select v-model="filters.merchant_id" class="log-merchant-select" @change="search">
        <option value="">{{ $t('balanceLogs.allMerchants') }}</option>
        <option v-for="m in merchants" :key="m.id" :value="m.id">
          {{ m.merchant_name }} / {{ m.merchant_code }}
        </option>
      </select>
      <input v-model="filters.date_from" type="date" class="log-date" @change="search" />
      <input v-model="filters.date_to" type="date" class="log-date" @change="search" />
      <input v-model.trim="filters.keyword" :placeholder="$t('balanceLogs.searchPlaceholder')" class="log-search" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <div v-if="loading && !list.length" class="bl-empty">{{ $t('common.loading') }}</div>
      <table v-else class="bl-table">
        <thead>
          <tr>
            <th>{{ $t('balanceLogs.merchant') }}</th>
            <th>{{ $t('balanceLogs.changeType') }}</th>
            <th style="text-align:right">{{ $t('balanceLogs.amount') }}</th>
            <th style="text-align:right">{{ $t('balanceLogs.balanceBefore') }}</th>
            <th style="text-align:right">{{ $t('balanceLogs.balanceAfter') }}</th>
            <th>{{ $t('balanceLogs.refNo') }}</th>
            <th>{{ $t('balanceLogs.remark') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length && !loading">
            <td colspan="8" class="bl-empty">{{ $t('balanceLogs.noData') }}</td>
          </tr>
          <tr v-for="row in list" :key="row.id">
            <td class="bl-merchant">
              <div class="bl-merchant-name">{{ row.merchant_name || '—' }}</div>
              <div class="bl-merchant-code">{{ row.merchant_code || '' }}</div>
            </td>
            <td><span class="bl-type-badge" :class="`bl-type-${row.change_type}`">{{ $t(`balanceLogs.types.${row.change_type}`) || row.change_type }}</span></td>
            <td class="bl-amount" :class="Number(row.amount) >= 0 ? 'bl-positive' : 'bl-negative'">
              {{ Number(row.amount) >= 0 ? '+' : '' }}{{ Number(row.amount).toFixed(2) }}
            </td>
            <td class="bl-num">{{ Number(row.balance_before).toFixed(2) }}</td>
            <td class="bl-num bl-after">{{ Number(row.balance_after).toFixed(2) }}</td>
            <td class="bl-ref">{{ row.ref_no || '—' }}</td>
            <td class="bl-remark">{{ row.remark || '—' }}</td>
            <td class="bl-date">{{ fmtDate(row.created_at) }}</td>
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
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';

const { toast } = useToast();
const list    = ref([]);
const total   = ref(0);
const page    = ref(1);
const pageSize = ref(50);
const loading = ref(false);
const merchants = ref([]);
const changeTypes = ['topup','payout','fee','adjustment','freeze','unfreeze'];
const filters = ref({ change_type: '', merchant_id: '', keyword: '', date_from: '', date_to: '' });
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)));

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const p = n => String(n).padStart(2, '0');
  return `${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

async function load() {
  loading.value = true;
  try {
    const data = await adminApi.getBalanceLogs({ ...filters.value, page: page.value, page_size: pageSize.value });
    list.value  = data.list || [];
    total.value = data.total || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

async function loadMerchants() {
  try {
    const data = await adminApi.merchants({ page: 1, page_size: 100 });
    merchants.value = data.list || [];
  } catch (e) { toast(e.message, 'error'); }
}

function search()       { page.value = 1; load(); }
function changePage(p)  { page.value = p; load(); }
onMounted(() => {
  loadMerchants();
  load();
});
</script>

<style scoped>
.bl-table { width:100%; white-space:nowrap; }
.bl-table th, .bl-table td { vertical-align:middle; }
.log-merchant-select { min-width:220px; }
.bl-empty { text-align:center; color:#94a3b8; padding:40px; font-size:13px; }
.bl-merchant-name { font-size:13px; font-weight:600; }
.bl-merchant-code { font-size:11px; color:#94a3b8; }
.bl-type-badge { display:inline-block; padding:2px 8px; border-radius:99px; font-size:11px; font-weight:600; }
.bl-type-topup      { background:#dcfce7; color:#166534; }
.bl-type-payout     { background:#fee2e2; color:#991b1b; }
.bl-type-fee        { background:#fef3c7; color:#92400e; }
.bl-type-adjustment { background:#e0e7ff; color:#3730a3; }
.bl-type-freeze     { background:#f1f5f9; color:#475569; }
.bl-type-unfreeze   { background:#f0fdf4; color:#166534; }
.bl-amount { font-weight:600; text-align:right; font-variant-numeric:tabular-nums; }
.bl-positive { color:#16a34a; }
.bl-negative { color:#dc2626; }
.bl-num    { text-align:right; font-size:12px; color:#64748b; font-variant-numeric:tabular-nums; }
.bl-after  { font-weight:600; color:#1e293b; }
.bl-ref    { font-size:12px; color:#64748b; max-width:140px; overflow:hidden; text-overflow:ellipsis; }
.bl-remark { font-size:12px; color:#94a3b8; max-width:160px; white-space:normal; }
.bl-date   { font-size:12px; color:#94a3b8; font-variant-numeric:tabular-nums; }
</style>
