<template>
  <div class="stack">
    <!-- Toolbar -->
    <div class="panel table-toolbar" style="flex-wrap:wrap">
      <input v-model.trim="filters.keyword" :placeholder="$t('gatewayOrders.searchPlaceholder')" style="max-width:220px" @keyup.enter="reload" />
      <select v-model="filters.account_id" style="max-width:190px" @change="reload">
        <option value="">{{ $t('gatewayOrders.allAccounts') }}</option>
        <option v-for="a in accounts" :key="a.id" :value="a.id">{{ a.mobile_no }}{{ a.gpo_code ? ` (${a.gpo_code})` : '' }}</option>
      </select>
      <select v-model="filters.match" style="max-width:140px" @change="reload">
        <option value="">{{ $t('gatewayOrders.allMatch') }}</option>
        <option value="unmatched">{{ $t('gatewayOrders.unmatched') }}</option>
        <option value="matched">{{ $t('gatewayOrders.matched') }}</option>
        <option value="duplicate">{{ $t('gatewayOrders.suspectedDuplicate') }}</option>
      </select>
      <select v-model="filters.order_type" style="max-width:140px" @change="reload">
        <option value="">{{ $t('gatewayOrders.allTypes') }}</option>
        <option value="6">Pa-Cash Out</option>
        <option value="4">Pa-Cash In</option>
      </select>
      <select v-model="filters.status" style="max-width:140px" @change="reload">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option value="Completed">Completed</option>
        <option value="Pending">Pending</option>
        <option value="Failed">Failed</option>
      </select>
      <input type="date" v-model="filters.date_from" style="max-width:150px" @change="reload" />
      <span style="color:#94a3b8">~</span>
      <input type="date" v-model="filters.date_to" style="max-width:150px" @change="reload" />
      <button @click="reload">{{ $t('common.refresh') }}</button>
      <!-- 这张表是判断"钱到底出没出去"的依据,必须显示它多旧,否则有人会拿 40 分钟前的数字做资金判断 -->
      <span v-if="selectedAccount" class="sync-age" :style="staleStyle(selectedAccount.synced_age_minutes)">
        {{ $t('gatewayOrders.syncedAt') }}: {{ fmtTime(selectedAccount.last_synced_at) }}
        <template v-if="selectedAccount.synced_age_minutes != null">({{ ageLabel(selectedAccount.synced_age_minutes) }})</template>
      </span>
      <LoadingButton v-if="filters.account_id" :loading="syncing" @click="syncNow">{{ $t('gatewayOrders.syncNow') }}</LoadingButton>
      <div class="quick-date-actions">
        <button v-for="item in quickDateItems" :key="item.key" type="button" @click="applyQuickDate(item.key)">
          {{ item.label }}
        </button>
      </div>
      <LoadingButton class="export-btn" :loading="exporting" @click="exportCsv">{{ $t('gatewayOrders.exportCsv') }}</LoadingButton>
    </div>

    <!-- Summary -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-value">{{ summary.total }}</div>
        <div class="stat-label">{{ $t('gatewayOrders.orderCount') }}</div>
      </div>
      <div class="stat-card clickable" :style="filters.match==='unmatched' ? 'border-color:#dc2626' : ''" @click="setMatch('unmatched')">
        <div class="stat-value" style="color:#dc2626">{{ summary.unmatched }}</div>
        <div class="stat-label">{{ $t('gatewayOrders.unmatched') }}</div>
      </div>
      <div class="stat-card clickable" :style="filters.match==='duplicate' ? 'border-color:#b45309' : ''" @click="setMatch('duplicate')">
        <div class="stat-value" style="color:#b45309">{{ summary.duplicate }}</div>
        <div class="stat-label">{{ $t('gatewayOrders.suspectedDuplicate') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#0f766e;font-size:18px">₱{{ money(summary.sum_amount) }}</div>
        <div class="stat-label">{{ $t('gatewayOrders.sumAmount') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#64748b;font-size:18px">₱{{ money(summary.sum_fee) }}</div>
        <div class="stat-label">{{ $t('gatewayOrders.sumFee') }}</div>
      </div>
    </div>

    <!-- Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('gatewayOrders.account') }}</th><th>{{ $t('gatewayOrders.orderNo') }}</th><th>{{ $t('gatewayOrders.type') }}</th>
            <th style="text-align:right">{{ $t('common.amount') }}</th><th style="text-align:right">{{ $t('gatewayOrders.fee') }}</th>
            <th>{{ $t('common.status') }}</th><th>{{ $t('gatewayOrders.receiver') }}</th><th>{{ $t('gatewayOrders.match') }}</th><th>{{ $t('common.time') }}</th><th>{{ $t('gatewayOrders.syncedAt') }}</th><th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading"><td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td></tr>
          <tr v-else-if="!list.length"><td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('gatewayOrders.noOrders') }}</td></tr>
          <tr v-for="o in list" :key="o.id" class="row-click"
              :style="o.match_type==='unmatched' ? 'background:#fef2f2' : o.match_type==='duplicate' ? 'background:#fffbeb' : ''"
              @click="openDetail(o)">
            <td style="font-size:11px;font-family:monospace">
              <div>{{ o.account_mobile || '—' }}</div>
              <div style="color:#94a3b8">{{ o.account_code || '' }}</div>
            </td>
            <td style="font-family:monospace;font-size:12px">{{ o.order_no }}</td>
            <td><span :style="typeStyle(o.order_type)">{{ typeLabel(o.order_type) }}</span></td>
            <td style="text-align:right;font-family:monospace">{{ o.amount != null ? '₱' + money(o.amount) : '—' }}</td>
            <td style="text-align:right;font-family:monospace;color:#64748b">{{ o.fee != null ? '₱' + money(o.fee) : '—' }}</td>
            <td><span :style="statusStyle(o.status)">{{ o.status || '—' }}</span></td>
            <td style="font-size:11px"><div style="font-family:monospace">{{ o.receiver_no || '—' }}</div><div style="color:#94a3b8">{{ o.receiver_name || '' }}</div></td>
            <td style="font-size:11px">
              <template v-if="isCompleted(o)">
                <RouterLink v-if="o.match_type==='task' && o.task_id" :to="`/ops/task/${o.task_id}`" style="color:#16a34a;font-weight:600;text-decoration:underline">✓ {{ $t('gatewayOrders.payoutTask') }}</RouterLink>
                <span v-else-if="o.match_type==='task'" style="color:#16a34a">✓ {{ $t('gatewayOrders.payoutTask') }}</span>
                <span v-else-if="o.match_type==='manual'" style="color:#2563eb">✓ {{ $t('gatewayOrders.manualOrder') }}</span>
                <span v-else-if="o.match_type==='duplicate'" style="color:#b45309;font-weight:600">⚠ {{ $t('gatewayOrders.duplicateMatch') }}</span>
                <span v-else style="color:#dc2626;font-weight:600">⚠ {{ $t('gatewayOrders.unmatched') }}</span>
              </template>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <td style="font-size:11px;color:#64748b">{{ fmtTime(o.order_at) }}</td>
            <td style="font-size:11px;color:#94a3b8">{{ fmtTime(o.synced_at) }}</td>
            <td @click.stop>
              <div v-if="isCompleted(o)" style="display:flex;gap:6px;white-space:nowrap">
                <button v-if="o.match_type==='unmatched'" class="primary" style="font-size:12px;padding:3px 8px" @click="openAiMatch(o)">{{ $t('gatewayOrders.aiMatch') }}</button>
                <button v-if="o.match_type==='unmatched'" style="font-size:12px;padding:3px 8px" @click="openMatch(o)">{{ $t('gatewayOrders.manualMatch') }}</button>
                <button v-if="String(o.order_type) === '4'" style="font-size:12px;padding:3px 8px" @click="openReceipt(o)">{{ $t('gatewayOrders.receipt') }}</button>
              </div>
              <span v-else style="color:#cbd5e1">—</span>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Pagination -->
    <div class="panel">
      <Pagination :page="page" :page-size="pageSize" :total="summary.total"
                  @update:page="p => { page = p; load(); }" @update:page-size="onPageSize" />
    </div>

    <!-- Detail Modal -->
    <div v-if="detail" class="modal-overlay" @click.self="detail = null">
      <div class="modal" style="width:min(640px,96vw)">
        <h3>{{ $t('gatewayOrders.detailTitle') }} — {{ detail.order_no }}</h3>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px;font-size:13px;margin:12px 0">
          <div><span style="color:#64748b">{{ $t('gatewayOrders.account') }}</span><div>{{ detail.account_mobile }} {{ detail.account_code || '' }}</div></div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.type') }}</span><div>{{ typeLabel(detail.order_type) }}</div></div>
          <div><span style="color:#64748b">{{ $t('common.amount') }}</span><div>₱{{ money(detail.amount) }}（{{ $t('gatewayOrders.fee') }} ₱{{ money(detail.fee) }}）</div></div>
          <div><span style="color:#64748b">{{ $t('common.status') }}</span><div>{{ detail.status || '—' }}</div></div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.receiver') }}</span><div>{{ detail.receiver_no }} {{ detail.receiver_name || '' }}</div></div>
          <div><span style="color:#64748b">{{ $t('common.time') }}</span><div>{{ fmtTime(detail.order_at) }}</div></div>
          <div style="grid-column:1/-1">
            <span style="color:#64748b">{{ $t('gatewayOrders.match') }}</span>
            <div>
              <span v-if="detail.task_no" style="color:#16a34a">
                ✓ {{ $t('gatewayOrders.payoutTask') }}
                <RouterLink :to="`/ops/task/${detail.task_id}`" style="color:#0f766e;font-weight:600;text-decoration:underline">
                  {{ detail.task_no }}
                </RouterLink>
                <span v-if="detail.merchant_order_no" style="color:#94a3b8"> / {{ $t('gatewayOrders.merchantOrderShort') }} {{ detail.merchant_order_no }}</span>
              </span>
              <span v-else-if="detail.manual_id" style="color:#2563eb">✓ {{ $t('gatewayOrders.manualOrder') }} #{{ detail.manual_id }}</span>
              <span v-else style="color:#dc2626;font-weight:600">⚠ {{ $t('gatewayOrders.unmatched') }} — {{ $t('gatewayOrders.unmatchedHint') }}</span>
            </div>
          </div>
        </div>
        <div style="font-size:12px;color:#64748b;margin-bottom:4px">{{ $t('gatewayOrders.rawData') }}</div>
        <pre style="margin:0;padding:12px;background:#f8fafc;border:1px solid #e2e8f0;border-radius:6px;font-size:11px;white-space:pre-wrap;word-break:break-all;user-select:text;max-height:40vh;overflow:auto">{{ prettyRaw(detail.raw_json) }}</pre>
        <div class="modal-footer" style="padding:0;margin-top:12px">
          <button @click="detail = null">{{ $t('common.close') }}</button>
        </div>
      </div>
    </div>

    <!-- Receipt Modal -->
    <div v-if="receiptModal && receipt" class="modal-overlay" @click.self="receiptModal = false">
      <PayoutReceipt :receipt="receipt" @close="receiptModal = false" />
    </div>

    <!-- Manual Match Modal -->
    <div v-if="matchModal.show" class="modal-overlay" @click.self="matchModal.show = false">
      <div class="modal" style="width:min(420px,92vw)">
        <h3>{{ $t('gatewayOrders.manualMatch') }} — {{ matchModal.order?.order_no }}</h3>
        <p style="font-size:12px;color:#64748b;margin:8px 0 12px">{{ $t('gatewayOrders.manualMatchHint') }}</p>
        <label>{{ $t('gatewayOrders.platformOrderNo') }}
          <input v-model.trim="matchModal.value" :placeholder="$t('gatewayOrders.platformOrderPlaceholder')" @keyup.enter="submitMatch" />
        </label>
        <div class="modal-footer" style="padding:0;margin-top:14px">
          <button @click="matchModal.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="matchModal.saving" @click="submitMatch">{{ $t('gatewayOrders.match') }}</LoadingButton>
        </div>
      </div>
    </div>

    <!-- AI Match Modal -->
    <div v-if="aiMatch.show" class="modal-overlay" @click.self="aiMatch.show = false">
      <div class="modal" style="width:min(680px,94vw)">
        <h3>{{ $t('gatewayOrders.aiMatchTitle') }} — {{ aiMatch.order?.order_no }}</h3>
        <p style="font-size:12px;color:#64748b;margin:8px 0 12px">
          {{ $t('gatewayOrders.aiMatchHint') }}
          <span v-if="aiMatch.order">（{{ $t('gatewayOrders.aiMatchOrderInfo', { r: aiMatch.order.receiver_no || '—', a: aiMatch.order.amount }) }}）</span>
        </p>
        <div v-if="aiMatch.loading" style="text-align:center;padding:28px;color:#94a3b8">{{ $t('gatewayOrders.matching') }}</div>
        <div v-else-if="!aiMatch.candidates.length" style="text-align:center;padding:28px;color:#94a3b8">{{ $t('gatewayOrders.noCandidates') }}</div>
        <table v-else style="width:100%;font-size:13px">
          <thead>
            <tr><th>{{ $t('gatewayOrders.confidence') }}</th><th>{{ $t('gatewayOrders.type') }}</th><th>{{ $t('gatewayOrders.refNo') }}</th><th>{{ $t('gatewayOrders.payoutAccount') }}</th><th>{{ $t('common.amount') }}</th><th>{{ $t('common.time') }}</th><th>{{ $t('gatewayOrders.basis') }}</th><th></th></tr>
          </thead>
          <tbody>
            <tr v-for="c in aiMatch.candidates" :key="c.type + c.id">
              <td>
                <span class="status" :data-status="c.confidence==='high' ? 'success' : c.confidence==='medium' ? 'running' : 'manual'">
                  {{ c.confidence==='high' ? $t('gatewayOrders.high') : c.confidence==='medium' ? $t('gatewayOrders.medium') : $t('gatewayOrders.low') }} {{ c.score }}
                </span>
              </td>
              <td>{{ c.type==='task' ? $t('gatewayOrders.payout') : $t('gatewayOrders.deposit') }}</td>
              <td style="font-family:monospace;font-size:12px">{{ c.ref_no }}</td>
              <td style="font-family:monospace;font-size:12px">{{ c.receiver_no || '—' }}</td>
              <td>₱{{ c.amount }}</td>
              <td style="font-size:11px;color:#64748b;font-family:monospace">{{ (c.created_at || '').slice(0,16) }}</td>
              <td style="font-size:11px;color:#64748b">{{ (c.reasons || []).join('、') }}</td>
              <td>
                <LoadingButton class="primary" style="font-size:12px;padding:3px 8px" :loading="aiMatch.linkingKey === c.type + c.id" @click="confirmAiMatch(c)">{{ $t('gatewayOrders.link') }}</LoadingButton>
              </td>
            </tr>
          </tbody>
        </table>
        <div class="modal-footer" style="padding:0;margin-top:14px">
          <button @click="aiMatch.show = false">{{ $t('common.close') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../../api/admin.js';
import { useToast } from '../../../toast.js';
import LoadingButton from '../../../components/LoadingButton.vue';
import Pagination from '../../../components/Pagination.vue';
import PayoutReceipt from '../../../components/PayoutReceipt.vue';

const { t } = useI18n();
const { toast } = useToast();
const list    = ref([]);
const accounts = ref([]);
const detail  = ref(null);
const summary = reactive({ total: 0, unmatched: 0, duplicate: 0, sum_amount: 0, sum_fee: 0 });
const filters = reactive({ keyword: '', account_id: '', match: '', order_type: '', status: '', date_from: manilaDateString(), date_to: manilaDateString() });
const page    = ref(1);
const pageSize = ref(50);
const loading = ref(false);
const exporting = ref(false);
const syncing = ref(false);
// 当前筛选账号的快照新鲜度(来自 /admin/gpo-orders/accounts 的 MAX(synced_at))
const selectedAccount = computed(() => accounts.value.find((a) => String(a.id) === String(filters.account_id)) || null);
function ageLabel(min) {
  const m = Number(min);
  if (!Number.isFinite(m)) return '—';
  if (m < 1) return t('gatewayOrders.ageJustNow');
  if (m < 60) return t('gatewayOrders.ageMinutes', { n: m });
  return t('gatewayOrders.ageHours', { n: Math.floor(m / 60) });
}
// 超过 30 分钟标黄、超过 2 小时标红:提示"别拿这个数字直接下资金结论"
function staleStyle(min) {
  const m = Number(min);
  if (!Number.isFinite(m)) return 'color:#dc2626';
  if (m >= 120) return 'color:#dc2626;font-weight:600';
  if (m >= 30) return 'color:#b45309';
  return 'color:#64748b';
}
async function syncNow() {
  if (!filters.account_id) return;
  syncing.value = true;
  try {
    const r = await adminApi.syncAccountOrdersNow(filters.account_id);
    toast(t('gatewayOrders.syncDone', { n: r?.saved ?? 0 }), 'success');
    try { accounts.value = await adminApi.gpoOrderAccounts(); } catch {}
    await load();
  } catch (e) {
    toast(e.message || t('gatewayOrders.syncFailed'), 'error');
  } finally {
    syncing.value = false;
  }
}
const quickDateItems = [
  { key: 'today', label: t('gatewayOrders.today') },
  { key: 'yesterday', label: t('gatewayOrders.yesterday') },
  { key: 'this_week', label: t('gatewayOrders.thisWeek') },
  { key: 'last_week', label: t('gatewayOrders.lastWeek') },
  { key: 'last_30_days', label: t('gatewayOrders.last30Days') },
];

function money(v) { return Number(v || 0).toLocaleString('en-PH', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }
function fmtTime(v) {
  if (!v) return '—';
  return new Date(v).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' }).slice(0, 16);
}
function manilaDateString(date = new Date()) { return date.toLocaleDateString('sv-SE', { timeZone: 'Asia/Manila' }); }
function manilaDateAtNoon(date = new Date()) { return new Date(`${manilaDateString(date)}T12:00:00+08:00`); }
function shiftDays(date, days) { const next = new Date(date); next.setDate(next.getDate() + days); return next; }
function quickDateRange(key) {
  const today = manilaDateAtNoon();
  const day = today.getDay() || 7;
  let from = today;
  let to = today;
  if (key === 'yesterday') { from = shiftDays(today, -1); to = from; }
  else if (key === 'this_week') from = shiftDays(today, 1 - day);
  else if (key === 'last_week') { from = shiftDays(today, 1 - day - 7); to = shiftDays(from, 6); }
  else if (key === 'last_30_days') from = shiftDays(today, -29);
  return { date_from: manilaDateString(from), date_to: manilaDateString(to) };
}
function typeLabel(t) { return t === '6' ? 'Pa-Cash Out' : t === '4' ? 'Pa-Cash In' : (t || '—'); }
function typeStyle(t) {
  const c = t === '6' ? '#1d4ed8' : t === '4' ? '#7c3aed' : '#64748b';
  return `font-size:11px;background:${c}1a;color:${c};padding:2px 8px;border-radius:4px;font-weight:600`;
}
function statusStyle(s) {
  const v = String(s || '').toLowerCase();
  let c = '#64748b';
  if (['completed', 'success'].includes(v)) c = '#16a34a';
  else if (['failed', 'cancelled'].includes(v)) c = '#dc2626';
  else if (['pending', 'processing'].includes(v)) c = '#d97706';
  return `font-size:11px;background:${c}1a;color:${c};padding:2px 8px;border-radius:4px;font-weight:600`;
}
function prettyRaw(raw) {
  if (!raw) return '—';
  try { return JSON.stringify(JSON.parse(raw), null, 2); } catch { return raw; }
}

function queryParams(extra = {}) {
  const q = { ...extra };
  if (filters.keyword)    q.keyword = filters.keyword;
  if (filters.account_id) q.account_id = filters.account_id;
  if (filters.match)      q.match = filters.match;
  if (filters.order_type) q.order_type = filters.order_type;
  if (filters.status)     q.status = filters.status;
  if (filters.date_from)  q.date_from = filters.date_from;
  if (filters.date_to)    q.date_to = filters.date_to;
  return q;
}

async function load() {
  loading.value = true;
  try {
    const d = await adminApi.gpoOrders(queryParams({ page: page.value, page_size: pageSize.value }));
    list.value = d.list || [];
    summary.total = d.total || 0;
    summary.unmatched = d.unmatched || 0;
    summary.duplicate = d.duplicate || 0;
    summary.sum_amount = d.sum_amount || 0;
    summary.sum_fee = d.sum_fee || 0;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}
function reload() { page.value = 1; load(); }
function setMatch(v) { filters.match = filters.match === v ? '' : v; reload(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; load(); }
function openDetail(o) { detail.value = o; }
function applyQuickDate(key) { Object.assign(filters, quickDateRange(key)); reload(); }

function isCompleted(o) { return ['completed', 'success'].includes(String(o.status || '').toLowerCase()); }
// All order types show match status + receipt/match buttons when completed

// ── Receipt (回执单) ──────────────────────────────────────────────────────────
const receiptModal = ref(false);
const receipt = ref(null);
function openReceipt(o) {
  try { receipt.value = JSON.parse(o.raw_json || '{}'); receiptModal.value = true; }
  catch { toast(t('gatewayOrders.toastNoRawReceipt'), 'warning'); }
}

// ── AI match (智能匹配) ───────────────────────────────────────────────────────
const aiMatch = reactive({ show: false, loading: false, order: null, candidates: [], linkingKey: '' });
async function openAiMatch(o) {
  Object.assign(aiMatch, { show: true, loading: true, order: o, candidates: [], linkingKey: '' });
  try {
    const r = await adminApi.aiMatchGpoOrder(o.id);
    aiMatch.order = r.order || o;
    aiMatch.candidates = r.candidates || [];
  } catch (e) { toast(e.message, 'error'); aiMatch.show = false; }
  finally { aiMatch.loading = false; }
}
async function confirmAiMatch(c) {
  aiMatch.linkingKey = c.type + c.id;
  try {
    const r = await adminApi.aiMatchGpoOrderConfirm(aiMatch.order.id, { candidate_type: c.type, candidate_id: c.id });
    toast(t('gatewayOrders.toastLinked', { type: c.type === 'task' ? t('gatewayOrders.payoutTask') : t('gatewayOrders.depositOrder'), ref: r.ref_no }), 'success');
    aiMatch.show = false;
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { aiMatch.linkingKey = ''; }
}

// ── Manual match (手动匹配) ───────────────────────────────────────────────────
const matchModal = reactive({ show: false, order: null, value: '', saving: false });
function openMatch(o) { Object.assign(matchModal, { show: true, order: o, value: '', saving: false }); }
async function submitMatch() {
  if (!matchModal.value) { toast(t('gatewayOrders.toastEnterPlatformOrder'), 'warning'); return; }
  matchModal.saving = true;
  try {
    const r = await adminApi.matchGpoOrder(matchModal.order.id, { platform_order_no: matchModal.value });
    toast(t('gatewayOrders.toastLinkedTask', { n: r.task_no }), 'success');
    matchModal.show = false;
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { matchModal.saving = false; }
}

async function exportCsv() {
  exporting.value = true;
  try {
    const d = await adminApi.gpoOrders(queryParams({ all: 1 }));
    const rows = d.list || [];
    const head = [t('gatewayOrders.account'), t('gatewayOrders.csvGpoCode'), t('gatewayOrders.orderNo'), t('gatewayOrders.type'), t('common.amount'), t('gatewayOrders.fee'), t('common.status'), t('gatewayOrders.csvReceiverNo'), t('gatewayOrders.csvReceiverName'), t('gatewayOrders.match'), t('gatewayOrders.payoutTask'), t('gatewayOrders.manualOrder'), t('gatewayOrders.csvTimeManila')];
    const cell = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`;
    const matchTxt = (o) => o.match_type === 'task' ? t('gatewayOrders.payoutTask') : o.match_type === 'manual' ? t('gatewayOrders.manualOrder') : o.match_type === 'duplicate' ? t('gatewayOrders.duplicateMatch') : t('gatewayOrders.unmatched');
    const lines = [head.map(cell).join(',')];
    for (const o of rows) {
      lines.push([o.account_mobile, o.account_code, o.order_no, typeLabel(o.order_type),
        o.amount, o.fee, o.status, o.receiver_no, o.receiver_name, matchTxt(o),
        o.task_no || '', o.manual_id || '', fmtTime(o.order_at)].map(cell).join(','));
    }
    const blob = new Blob(['﻿' + lines.join('\n')], { type: 'text/csv;charset=utf-8' });
    const a = document.createElement('a');
    a.href = URL.createObjectURL(blob);
    a.download = `gpo-orders-${new Date().toISOString().slice(0, 10)}.csv`;
    a.click();
    URL.revokeObjectURL(a.href);
    toast(t('gatewayOrders.exportedN', { n: rows.length }), 'success');
  } catch (e) { toast(e.message, 'error'); }
  finally { exporting.value = false; }
}

onMounted(async () => {
  try { accounts.value = await adminApi.gpoOrderAccounts(); } catch {}
  load();
});
</script>

<style scoped>
.row-click { cursor: pointer; }
.row-click:hover td { background: rgba(37, 99, 235, 0.04); }
.quick-date-actions {
  display: flex;
  gap: 4px;
  flex-wrap: wrap;
}
.quick-date-actions button {
  padding: 5px 8px;
  font-size: 12px;
}
.export-btn {
  background:#16a34a;
  color:#fff;
  border-color:#16a34a;
}
.export-btn:hover { background:#15803d; border-color:#15803d; }
</style>
