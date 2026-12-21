<template>
  <div class="reports-page">
    <div class="rp-toolbar">
      <h2 class="rp-title">{{ $t('reports.title') }}</h2>
      <div class="rp-tabs">
        <button :class="{ on: granularity === 'day' }" @click="setGran('day')">{{ $t('reports.daily') }}</button>
        <button :class="{ on: granularity === 'month' }" @click="setGran('month')">{{ $t('reports.monthly') }}</button>
      </div>
      <label class="rp-range">{{ $t('reports.from') }}<input type="date" v-model="from" @change="load" /></label>
      <label class="rp-range">{{ $t('reports.to') }}<input type="date" v-model="to" @change="load" /></label>
      <button class="rp-btn" @click="clearRange">{{ $t('reports.defaultRange') }}</button>
      <button class="rp-btn" :disabled="loading" @click="load">{{ $t('common.refresh') }}</button>
      <span class="rp-hint">{{ $t('reports.byCompletedHint') }}</span>
    </div>

    <div class="panel" style="overflow-x:auto">
      <table class="rp-table">
        <thead>
          <tr class="rp-grouprow">
            <th rowspan="2">{{ granularity === 'month' ? $t('reports.month') : $t('reports.day') }}</th>
            <th colspan="3" class="rp-g-deposit">{{ $t('reports.deposit') }}</th>
            <th colspan="3" class="rp-g-payout">{{ $t('reports.payout') }}</th>
            <th colspan="4" class="rp-g-topup">{{ $t('reports.topup') }}</th>
          </tr>
          <tr>
            <th>{{ $t('reports.count') }}</th><th>{{ $t('reports.amount') }}</th><th>{{ $t('reports.fee') }}</th>
            <th>{{ $t('reports.count') }}</th><th>{{ $t('reports.amount') }}</th><th>{{ $t('reports.fee') }}</th>
            <th>{{ $t('reports.count') }}</th><th>{{ $t('reports.received') }}</th><th>{{ $t('reports.fee') }}</th><th>{{ $t('reports.credited') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading"><td colspan="11" class="rp-empty">{{ $t('common.loading') }}</td></tr>
          <tr v-else-if="!rows.length"><td colspan="11" class="rp-empty">{{ $t('reports.noData') }}</td></tr>
          <tr v-else v-for="r in rows" :key="r.bucket">
            <td class="rp-bucket">{{ r.bucket }}</td>
            <td>{{ r.deposit.cnt || '—' }}</td><td>₱{{ money(r.deposit.amount) }}</td><td class="rp-fee">₱{{ money(r.deposit.fee) }}</td>
            <td>{{ r.payout.cnt || '—' }}</td><td>₱{{ money(r.payout.amount) }}</td><td class="rp-fee">₱{{ money(r.payout.fee) }}</td>
            <td>{{ r.topup.cnt || '—' }}</td><td>₱{{ money(r.topup.received) }}</td><td class="rp-fee">₱{{ money(r.topup.fee) }}</td><td>₱{{ money(r.topup.credit) }}</td>
          </tr>
        </tbody>
        <tfoot v-if="rows.length">
          <tr class="rp-total">
            <td>{{ $t('reports.total') }}</td>
            <td>{{ totals.deposit.cnt }}</td><td>₱{{ money(totals.deposit.amount) }}</td><td class="rp-fee">₱{{ money(totals.deposit.fee) }}</td>
            <td>{{ totals.payout.cnt }}</td><td>₱{{ money(totals.payout.amount) }}</td><td class="rp-fee">₱{{ money(totals.payout.fee) }}</td>
            <td>{{ totals.topup.cnt }}</td><td>₱{{ money(totals.topup.received) }}</td><td class="rp-fee">₱{{ money(totals.topup.fee) }}</td><td>₱{{ money(totals.topup.credit) }}</td>
          </tr>
        </tfoot>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

const granularity = ref('day');
const from = ref('');
const to = ref('');
const loading = ref(false);
const rows = ref([]);
const totals = reactive({
  deposit: { cnt: 0, amount: 0, fee: 0 },
  payout:  { cnt: 0, amount: 0, fee: 0 },
  topup:   { cnt: 0, received: 0, fee: 0, credit: 0 },
});

function money(v) { return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }
function setGran(g) { if (granularity.value === g) return; granularity.value = g; load(); }
function clearRange() { from.value = ''; to.value = ''; load(); }

async function load() {
  loading.value = true;
  try {
    const q = { granularity: granularity.value };
    if (from.value) q.from = from.value;
    if (to.value) q.to = to.value;
    const data = await adminApi.reportSummary(q);
    rows.value = data.rows || [];
    Object.assign(totals, data.totals || {});
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

onMounted(load);
</script>

<style scoped>
.reports-page { padding: 16px; }
.rp-toolbar { display: flex; flex-wrap: wrap; align-items: center; gap: 12px; margin-bottom: 14px; }
.rp-title { font-size: 18px; font-weight: 700; margin: 0 8px 0 0; }
.rp-tabs { display: inline-flex; border: 1px solid #e2e8f0; border-radius: 8px; overflow: hidden; }
.rp-tabs button { padding: 6px 16px; border: none; background: #fff; cursor: pointer; font-size: 13px; }
.rp-tabs button.on { background: #14b8a6; color: #fff; font-weight: 600; }
.rp-range { display: inline-flex; align-items: center; gap: 6px; font-size: 13px; color: #475569; }
.rp-range input { padding: 4px 8px; border: 1px solid #e2e8f0; border-radius: 6px; }
.rp-btn { padding: 6px 12px; border: 1px solid #cbd5e1; border-radius: 8px; background: #fff; cursor: pointer; font-size: 13px; }
.rp-hint { font-size: 12px; color: #94a3b8; }
.panel { background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; padding: 8px; }
.rp-table { width: 100%; border-collapse: collapse; white-space: nowrap; font-size: 13px; }
.rp-table th, .rp-table td { padding: 8px 12px; text-align: right; border-bottom: 1px solid #f1f5f9; }
.rp-table thead th { background: #f8fafc; color: #475569; font-weight: 600; }
.rp-grouprow th { text-align: center; }
.rp-g-deposit { color: #2563eb; } .rp-g-payout { color: #7c3aed; } .rp-g-topup { color: #0f766e; }
.rp-bucket { text-align: left; font-weight: 600; font-family: monospace; }
.rp-fee { color: #e11d48; }
.rp-total td { background: #f8fafc; font-weight: 700; border-top: 2px solid #e2e8f0; }
.rp-total td:first-child { text-align: left; }
.rp-empty { text-align: center; color: #94a3b8; padding: 28px; }
</style>
