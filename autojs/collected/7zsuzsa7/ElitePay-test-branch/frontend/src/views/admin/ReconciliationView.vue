<template>
  <div class="recon-page">
    <div class="rc-toolbar">
      <h2 class="rc-title">{{ $t('recon.title') }}</h2>
      <select class="rc-select" v-model="direction" @change="resetLoad">
        <option value="">{{ $t('recon.allDirections') }}</option>
        <option value="upstream">{{ $t('recon.dirUpstream') }}</option>
        <option value="downstream">{{ $t('recon.dirDownstream') }}</option>
      </select>
      <label class="rc-range">{{ $t('recon.from') }}<input type="date" v-model="from" @change="resetLoad" /></label>
      <label class="rc-range">{{ $t('recon.to') }}<input type="date" v-model="to" @change="resetLoad" /></label>
      <button class="rc-btn" :disabled="loading" @click="load">{{ $t('common.refresh') }}</button>
      <span class="rc-spacer"></span>
      <label class="rc-range">{{ $t('recon.runDate') }}<input type="date" v-model="runDate" /></label>
      <button class="rc-btn rc-btn-primary" :disabled="running" @click="runNow">{{ running ? $t('recon.runningBtn') : $t('recon.runNow') }}</button>
    </div>

    <div class="panel" style="overflow-x:auto">
      <table class="rc-table">
        <thead>
          <tr>
            <th>{{ $t('recon.counterparty') }}</th>
            <th>{{ $t('recon.direction') }}</th>
            <th>{{ $t('recon.bizDate') }}</th>
            <th>{{ $t('recon.status') }}</th>
            <th>{{ $t('recon.diffCount') }}</th>
            <th>{{ $t('recon.finishedAt') }}</th>
            <th>{{ $t('recon.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading"><td colspan="7" class="rc-empty">{{ $t('common.loading') }}</td></tr>
          <tr v-else-if="!rows.length"><td colspan="7" class="rc-empty">{{ $t('recon.noData') }}</td></tr>
          <tr v-else v-for="r in rows" :key="r.id" class="rc-row" @click="openDetail(r)">
            <td>{{ counterpartyLabel(r.counterparty) }}</td>
            <td>{{ r.direction === 'upstream' ? $t('recon.dirUpstream') : $t('recon.dirDownstream') }}</td>
            <td class="rc-mono">{{ r.bizDate }}</td>
            <td>
              <span v-if="r.status === 'balanced'" class="rc-tag rc-tag-green">✅ {{ $t('recon.statusBalanced') }}</span>
              <span v-else-if="r.status === 'diff'" class="rc-tag rc-tag-orange">{{ $t('recon.statusDiff') }} {{ r.diffCount }}</span>
              <span v-else-if="r.status === 'error'" class="rc-tag rc-tag-red" :title="r.errorMessage || ''">{{ $t('recon.statusError') }}</span>
              <span v-else class="rc-tag rc-tag-blue"><span class="rc-spin"></span>{{ $t('recon.statusRunning') }}</span>
            </td>
            <td>{{ r.diffCount }}</td>
            <td class="rc-mono">{{ r.finishedAt || '—' }}</td>
            <td><button class="rc-btn rc-btn-sm" @click.stop="openDetail(r)">{{ $t('recon.detail') }}</button></td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="rc-pager" v-if="total > pageSize">
      <button class="rc-btn rc-btn-sm" :disabled="page <= 1 || loading" @click="page--; load()">‹</button>
      <span class="rc-pageinfo">{{ page }} / {{ Math.max(1, Math.ceil(total / pageSize)) }} · {{ $t('recon.total', { n: total }) }}</span>
      <button class="rc-btn rc-btn-sm" :disabled="page >= Math.ceil(total / pageSize) || loading" @click="page++; load()">›</button>
    </div>

    <!-- Diff detail dialog -->
    <div v-if="detailOpen" class="rc-overlay" @click.self="detailOpen = false">
      <div class="rc-dialog">
        <div class="rc-dialog-head">
          <h3 v-if="detailBatch">
            {{ counterpartyLabel(detailBatch.counterparty) }} · {{ detailBatch.bizDate }}
            <span v-if="detailBatch.status === 'balanced'" class="rc-tag rc-tag-green">✅ {{ $t('recon.statusBalanced') }}</span>
            <span v-else-if="detailBatch.status === 'diff'" class="rc-tag rc-tag-orange">{{ $t('recon.statusDiff') }} {{ detailBatch.diffCount }}</span>
            <span v-else-if="detailBatch.status === 'error'" class="rc-tag rc-tag-red" :title="detailBatch.errorMessage || ''">{{ $t('recon.statusError') }}</span>
            <span v-else class="rc-tag rc-tag-blue">{{ $t('recon.statusRunning') }}</span>
          </h3>
          <h3 v-else>{{ $t('common.loading') }}</h3>
          <button class="rc-close" @click="detailOpen = false">×</button>
        </div>
        <div v-if="detailBatch && detailBatch.status === 'error' && detailBatch.errorMessage" class="rc-err-msg">{{ detailBatch.errorMessage }}</div>
        <div class="rc-dialog-body" style="overflow-x:auto">
          <table class="rc-table">
            <thead>
              <tr>
                <th>{{ $t('recon.bizType') }}</th>
                <th>{{ $t('recon.diffType') }}</th>
                <th>{{ $t('recon.merchantOrderNo') }}</th>
                <th>{{ $t('recon.platformOrderNo') }}</th>
                <th>{{ $t('recon.localStatus') }}</th>
                <th>{{ $t('recon.remoteStatus') }}</th>
                <th>{{ $t('recon.localAmount') }}</th>
                <th>{{ $t('recon.remoteAmount') }}</th>
                <th>{{ $t('recon.localFee') }}</th>
                <th>{{ $t('recon.remoteFee') }}</th>
                <th>{{ $t('recon.actions') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="detailLoading"><td colspan="11" class="rc-empty">{{ $t('common.loading') }}</td></tr>
              <tr v-else-if="!diffs.length"><td colspan="11" class="rc-empty">{{ $t('recon.noDiffs') }}</td></tr>
              <tr v-else v-for="d in diffs" :key="d.id">
                <td>{{ d.bizType === 'payin' ? $t('recon.bizPayin') : $t('recon.bizPayout') }}</td>
                <td><span class="rc-tag rc-tag-orange">{{ diffTypeLabel(d.diffType) }}</span></td>
                <td class="rc-mono">{{ d.merchantOrderNo || '—' }}</td>
                <td class="rc-mono">{{ d.platformOrderNo || '—' }}</td>
                <td>{{ d.localStatus || '—' }}</td>
                <td>{{ d.remoteStatus || '—' }}</td>
                <td class="rc-num">{{ money(d.localAmount) }}</td>
                <td class="rc-num">{{ money(d.remoteAmount) }}</td>
                <td class="rc-num rc-fee">{{ money(d.localFee) }}</td>
                <td class="rc-num rc-fee">{{ money(d.remoteFee) }}</td>
                <td>
                  <span v-if="d.resolved" class="rc-tag rc-tag-green" :title="d.resolveNote || ''">{{ $t('recon.resolved') }}</span>
                  <button v-else class="rc-btn rc-btn-sm" :disabled="resolvingId === d.id" @click="resolveDiff(d)">{{ $t('recon.markResolved') }}</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

const direction = ref('');
const from = ref('');
const to = ref('');
const loading = ref(false);
const rows = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = 20;

// T-1 in Manila wall-clock (all recon biz dates are Manila-local).
function manilaYesterday() {
  const d = new Date(Date.now() - 24 * 3600 * 1000);
  return d.toLocaleDateString('en-CA', { timeZone: 'Asia/Manila' });
}
const runDate = ref(manilaYesterday());
const running = ref(false);

const detailOpen = ref(false);
const detailLoading = ref(false);
const detailBatch = ref(null);
const diffs = ref([]);
const resolvingId = ref(0);

function money(v) {
  if (v === null || v === undefined || v === '') return '—';
  return Number(v).toFixed(2);
}
function counterpartyLabel(cp) {
  if (cp === 'pgpay') return t('recon.upstreamPgpay');
  if (typeof cp === 'string' && cp.startsWith('merchant:')) return t('recon.merchantPrefix') + cp.slice('merchant:'.length);
  return cp || '—';
}
function diffTypeLabel(type) {
  const key = 'recon.diffTypes.' + type;
  const label = t(key);
  return label === key ? type : label;
}

function resetLoad() { page.value = 1; load(); }

async function load() {
  loading.value = true;
  try {
    const q = { page: page.value, pageSize };
    if (direction.value) q.direction = direction.value;
    if (from.value) q.from = from.value;
    if (to.value) q.to = to.value;
    const data = await adminApi.reconBatches(q);
    rows.value = data.list || [];
    total.value = Number(data.total || 0);
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

async function runNow() {
  if (!runDate.value) { toast(t('recon.runDateRequired'), 'error'); return; }
  if (!confirm(t('recon.runConfirm', { date: runDate.value }))) return;
  running.value = true;
  try {
    await adminApi.reconRun({ bizDate: runDate.value });
    toast(t('recon.runStarted'), 'success');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { running.value = false; }
}

async function openDetail(row) {
  detailOpen.value = true;
  detailLoading.value = true;
  detailBatch.value = row;
  diffs.value = [];
  try {
    const data = await adminApi.reconDiffs(row.id);
    detailBatch.value = data.batch || row;
    diffs.value = data.list || [];
  } catch (e) { toast(e.message, 'error'); }
  finally { detailLoading.value = false; }
}

async function resolveDiff(d) {
  const note = prompt(t('recon.resolveNotePrompt'));
  if (note === null) return;
  resolvingId.value = d.id;
  try {
    await adminApi.reconResolve(d.id, { note });
    d.resolved = 1;
    d.resolveNote = note;
    toast(t('recon.resolveSuccess'), 'success');
  } catch (e) { toast(e.message, 'error'); }
  finally { resolvingId.value = 0; }
}

onMounted(load);
</script>

<style scoped>
.recon-page { padding: 16px; }
.rc-toolbar { display: flex; flex-wrap: wrap; align-items: center; gap: 12px; margin-bottom: 14px; }
.rc-title { font-size: 18px; font-weight: 700; margin: 0 8px 0 0; }
.rc-spacer { flex: 1; }
.rc-select { padding: 5px 8px; border: 1px solid #e2e8f0; border-radius: 6px; font-size: 13px; background: #fff; }
.rc-range { display: inline-flex; align-items: center; gap: 6px; font-size: 13px; color: #475569; }
.rc-range input { padding: 4px 8px; border: 1px solid #e2e8f0; border-radius: 6px; }
.rc-btn { padding: 6px 12px; border: 1px solid #cbd5e1; border-radius: 8px; background: #fff; cursor: pointer; font-size: 13px; }
.rc-btn:disabled { opacity: 0.5; cursor: not-allowed; }
.rc-btn-primary { background: #14b8a6; border-color: #14b8a6; color: #fff; font-weight: 600; }
.rc-btn-sm { padding: 3px 10px; font-size: 12px; border-radius: 6px; }
.panel { background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; padding: 8px; }
.rc-table { width: 100%; border-collapse: collapse; white-space: nowrap; font-size: 13px; }
.rc-table th, .rc-table td { padding: 8px 12px; text-align: left; border-bottom: 1px solid #f1f5f9; }
.rc-table thead th { background: #f8fafc; color: #475569; font-weight: 600; }
.rc-row { cursor: pointer; }
.rc-row:hover td { background: #f8fafc; }
.rc-mono { font-family: monospace; }
.rc-num { text-align: right; font-family: monospace; }
.rc-fee { color: #e11d48; }
.rc-empty { text-align: center; color: #94a3b8; padding: 28px; }
.rc-tag { display: inline-flex; align-items: center; gap: 5px; padding: 2px 10px; border-radius: 999px; font-size: 12px; font-weight: 600; }
.rc-tag-green  { background: #ecfdf5; color: #059669; border: 1px solid #a7f3d0; }
.rc-tag-orange { background: #fff7ed; color: #ea580c; border: 1px solid #fed7aa; }
.rc-tag-red    { background: #fef2f2; color: #dc2626; border: 1px solid #fecaca; cursor: help; }
.rc-tag-blue   { background: #eff6ff; color: #2563eb; border: 1px solid #bfdbfe; }
.rc-spin { width: 10px; height: 10px; border: 2px solid #bfdbfe; border-top-color: #2563eb; border-radius: 50%; animation: rc-rotate 0.8s linear infinite; }
@keyframes rc-rotate { to { transform: rotate(360deg); } }
.rc-pager { display: flex; align-items: center; gap: 10px; justify-content: flex-end; margin-top: 10px; }
.rc-pageinfo { font-size: 13px; color: #64748b; }
.rc-overlay { position: fixed; inset: 0; background: rgba(15, 23, 42, 0.45); display: flex; align-items: center; justify-content: center; z-index: 60; padding: 24px; }
.rc-dialog { background: #fff; border-radius: 12px; width: min(1100px, 96vw); max-height: 86vh; display: flex; flex-direction: column; box-shadow: 0 20px 50px rgba(15, 23, 42, 0.25); }
.rc-dialog-head { display: flex; align-items: center; justify-content: space-between; padding: 14px 18px; border-bottom: 1px solid #e2e8f0; }
.rc-dialog-head h3 { margin: 0; font-size: 15px; display: flex; align-items: center; gap: 10px; }
.rc-close { border: none; background: none; font-size: 22px; line-height: 1; cursor: pointer; color: #94a3b8; }
.rc-close:hover { color: #ef4444; }
.rc-err-msg { margin: 10px 18px 0; padding: 8px 12px; background: #fef2f2; border: 1px solid #fecaca; color: #b91c1c; border-radius: 8px; font-size: 12px; white-space: pre-wrap; }
.rc-dialog-body { padding: 12px 18px 18px; overflow: auto; }
</style>
