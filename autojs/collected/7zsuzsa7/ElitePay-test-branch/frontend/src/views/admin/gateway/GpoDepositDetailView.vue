<template>
  <div class="stack">
    <!-- Header + actions -->
    <div class="panel detail-head">
      <div class="detail-head-l">
        <button class="back-btn" @click="goBack">← {{ $t('gpoDeposits.back') }}</button>
        <h3 style="margin:0">{{ $t('gpoDeposits.detailTitle') }}</h3>
        <span v-if="order" class="mono" style="color:#64748b;font-size:13px">{{ order.order_no }}</span>
      </div>
      <div v-if="order" class="detail-actions">
        <LoadingButton class="primary" :loading="acting==='success'"
                       :disabled="!canManualAct" @click="doManualSuccess">{{ $t('gpoDeposits.actionManualSuccess') }}</LoadingButton>
        <LoadingButton style="background:#dc2626;color:#fff;border-color:#dc2626" :loading="acting==='fail'"
                       :disabled="!canManualAct" @click="openFail">{{ $t('gpoDeposits.actionManualFail') }}</LoadingButton>
        <LoadingButton :loading="acting==='notify'" @click="doReNotify">{{ $t('gpoDeposits.actionReNotify') }}</LoadingButton>
        <LoadingButton v-if="canRedispatch" style="background:#0f766e;color:#fff;border-color:#0f766e" :loading="acting==='redispatch'" @click="doRedispatch">{{ $t('gpoDeposits.actionRedispatch') }}</LoadingButton>
      </div>
    </div>

    <div v-if="loading" class="panel" style="text-align:center;color:#94a3b8;padding:40px">{{ $t('gpoDeposits.loading') }}</div>
    <div v-else-if="!order" class="panel" style="text-align:center;color:#94a3b8;padding:40px">{{ $t('gpoDeposits.empty') }}</div>

    <div v-else class="panel detail-body">
      <!-- Basic info -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secBasic') }}</div>
        <div class="kv-grid">
          <div><span class="k">{{ $t('gpoDeposits.fieldOrderNo') }}</span><div class="mono">{{ order.order_no }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldMerchant') }}</span><div>{{ order.merchant_name || ('#' + order.merchant_id) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldMerchantOrderNo') }}</span><div class="mono">{{ order.merchant_order_no || '—' }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldCustomerMobile') }}</span><div class="mono">{{ order.customer_mobile || '—' }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldStatus') }}</span><div><span :style="statusStyle(order.status)">{{ statusLabel(order.status) }}</span></div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldNotifyStatus') }}</span><div><span :style="notifyStyle(order.notify_status)">{{ notifyLabel(order.notify_status) }}</span></div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldCreatedAt') }}</span><div>{{ fmtTime(order.created_at) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldPaidAt') }}</span><div>{{ fmtTime(order.paid_at) }}</div></div>
        </div>
      </section>

      <!-- Pay / Get -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secPayGet') }}</div>
        <div class="kv-grid">
          <div><span class="k">{{ $t('gpoDeposits.fieldAmount') }}</span><div class="mono">{{ money(order.amount) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldCustomerPayAmount') }}</span><div class="mono">{{ money(order.customer_pay_amount) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldCreditedAmount') }}</span><div class="mono" style="color:#16a34a">{{ money(order.credited_amount) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldFeeMode') }}</span><div><span :style="feeModeStyle(order.fee_mode)">{{ feeModeLabel(order.fee_mode) }}</span></div></div>
        </div>
      </section>

      <!-- Assigned protocol account + region -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secGpoAccount') }}</div>
        <div class="kv-grid">
          <div><span class="k">{{ $t('gpoDeposits.fieldGpoAccount') }}</span><div class="mono">{{ order.gpo_account_id ? '#' + order.gpo_account_id : '—' }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldGpoAccountMobile') }}</span><div class="mono">{{ order.gpo_account_mobile || '—' }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldRegion') }}</span><div>{{ order.region || order.region_key || '—' }}</div></div>
        </div>
      </section>

      <!-- Account history hits -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secAccountHits') }} <span class="sec-badge">{{ (attempts || []).length }}</span></div>
        <div v-if="!(attempts || []).length" class="sec-empty">{{ $t('gpoDeposits.noAttempts') }}</div>
        <div v-else style="overflow-x:auto">
          <table class="mini-table">
            <thead>
              <tr>
                <th>#</th><th>{{ $t('gpoDeposits.colGpoAccount') }}</th><th>{{ $t('gpoDeposits.colFeeMode') }}</th>
                <th>{{ $t('gpoDeposits.attCashout') }}</th><th>{{ $t('gpoDeposits.attPolicy') }}</th>
                <th>{{ $t('gpoDeposits.colStatus') }}</th><th>{{ $t('gpoDeposits.attFailure') }}</th><th>{{ $t('gpoDeposits.colCreatedAt') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(a, i) in attempts" :key="i">
                <td style="color:#94a3b8">{{ a.attempt_no || (i + 1) }}</td>
                <td class="mono">{{ a.account_mobile || a.gpo_account_mobile || (a.gpo_account_id ? '#' + a.gpo_account_id : '—') }}</td>
                <td><span :style="feeModeStyle(a.fee_mode)">{{ feeModeLabel(a.fee_mode) }}</span></td>
                <td class="mono">{{ a.cashout_amount != null ? money(a.cashout_amount) : '—' }}</td>
                <td style="font-size:11px;color:#64748b">
                  {{ a.allocation_policy || '—' }}
                  <span v-if="a.region_match != null" :style="a.region_match ? 'color:#16a34a' : 'color:#e6a23c'">· {{ a.region_match ? $t('gpoDeposits.attSameRegion') : $t('gpoDeposits.attCrossRegion') }}</span>
                </td>
                <td><span :style="statusStyle(a.status || a.result)">{{ a.status || a.result || '—' }}</span></td>
                <td :style="a.failure_reason ? 'color:#dc2626;font-size:11px;max-width:220px' : 'color:#94a3b8'">
                  <span v-if="a.failure_code" style="font-weight:700">[{{ a.failure_code }}]</span>
                  {{ a.failure_reason || '—' }}
                </td>
                <td style="color:#94a3b8;font-size:11px">{{ fmtTime(a.created_at) }}</td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>

      <!-- Linked manual order -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secManualOrder') }}</div>
        <div v-if="!manualOrder" class="sec-empty">{{ $t('gpoDeposits.noManualOrder') }}</div>
        <div v-else class="kv-grid">
          <div><span class="k">{{ $t('gpoDeposits.fieldOrderNo') }}</span><div class="mono">{{ manualOrder.order_no || ('#' + manualOrder.id) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldAmount') }}</span><div class="mono">{{ money(manualOrder.amount) }}</div></div>
          <div><span class="k">{{ $t('gpoDeposits.fieldStatus') }}</span><div>{{ manualOrder.status || '—' }}</div></div>
        </div>
      </section>

      <!-- SMS log — plain activity log (no per-message status: replies come from the real customer) -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secSms') }} <span class="sec-badge">{{ (sms || []).length }}</span></div>
        <div v-if="!(sms || []).length" class="sec-empty">{{ $t('gpoDeposits.noSms') }}</div>
        <div v-else class="log-list">
          <div v-for="(s, i) in sms" :key="i" class="log-item">
            <div style="color:#94a3b8;font-size:11px">
              {{ fmtTime(s.received_at || s.created_at) }}
              <span v-if="s.from_number || s.sender || s.from" class="mono"> · {{ s.from_number || s.sender || s.from }}</span>
            </div>
            <div style="font-size:12px;color:#334155;white-space:pre-wrap;word-break:break-word">{{ s.body || s.content || s.text }}</div>
          </div>
        </div>
      </section>

      <!-- GPO error -->
      <section v-if="order.gpo_error || order.error_code || order.error_msg" class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secGpoError') }}</div>
        <pre class="raw">{{ order.gpo_error || (order.error_code + ' ' + (order.error_msg || '')) }}</pre>
      </section>

      <!-- Merchant ledger -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secLedger') }} <span class="sec-badge">{{ (ledger || []).length }}</span></div>
        <div v-if="!(ledger || []).length" class="sec-empty">{{ $t('gpoDeposits.noLedger') }}</div>
        <div v-else style="overflow-x:auto">
          <table class="mini-table">
            <tbody>
              <tr v-for="(l, i) in ledger" :key="i">
                <td style="color:#64748b">{{ l.type || l.change_type || '' }}</td>
                <td class="mono" :style="Number(l.amount) < 0 ? 'color:#dc2626' : 'color:#16a34a'">{{ money(l.amount) }}</td>
                <td class="mono">{{ money(l.balance_after ?? l.balance) }}</td>
                <td style="color:#94a3b8;font-size:11px">{{ fmtTime(l.created_at) }}</td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>

      <!-- Review queue — gateway_deposit_issues for this order.
           一笔单为什么在等人看,答案就在这里;以前接口返回了但页面不显示。 -->
      <section v-if="(issues || []).length" class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secIssues') }} <span class="sec-badge">{{ issues.length }}</span></div>
        <div class="log-list">
          <div v-for="(iss, i) in issues" :key="i" class="log-item">
            <div style="color:#94a3b8;font-size:11px">
              {{ fmtTime(iss.created_at) }}
              <span class="mono" :style="iss.resolved_at ? 'color:#16a34a' : 'color:#b45309;font-weight:600'"> · {{ iss.code }}</span>
              <span v-if="iss.resolved_at"> · {{ $t('gpoDeposits.issueResolved') }} {{ fmtTime(iss.resolved_at) }}</span>
            </div>
            <div style="font-size:12px;color:#334155;word-break:break-word">{{ iss.detail }}</div>
            <div v-if="iss.resolution" style="color:#64748b;font-size:11px;word-break:break-word">{{ iss.resolution }}</div>
          </div>
        </div>
      </section>

      <!-- Callback logs -->
      <section class="sec">
        <div class="sec-title">{{ $t('gpoDeposits.secCallbacks') }} <span class="sec-badge">{{ (callbacks || []).length }}</span></div>
        <div v-if="!(callbacks || []).length" class="sec-empty">{{ $t('gpoDeposits.noCallbacks') }}</div>
        <div v-else class="log-list">
          <div v-for="(c, i) in callbacks" :key="i" class="log-item">
            <div style="color:#94a3b8;font-size:11px">{{ fmtTime(c.created_at) }} · <span :style="notifyStyle(c.status || (c.success ? 'success' : 'failed'))">{{ c.status || (c.success ? 'success' : 'failed') }}</span> <span v-if="c.http_status">HTTP {{ c.http_status }}</span></div>
            <div class="mono" style="font-size:11px;word-break:break-all">{{ c.url || '' }}</div>
            <div v-if="c.response" style="color:#64748b;font-size:11px;word-break:break-all">{{ String(c.response).slice(0, 300) }}</div>
          </div>
        </div>
      </section>
    </div>

    <!-- Manual-fail reason modal -->
    <div v-if="failModal.show" class="modal-overlay" @click.self="failModal.show = false">
      <div class="modal" style="width:min(420px,94vw)">
        <h3 style="margin:0 0 12px">{{ $t('gpoDeposits.actionManualFail') }}</h3>
        <label style="font-size:13px;color:#64748b">{{ $t('gpoDeposits.manualFailReason') }}
          <textarea v-model.trim="failModal.reason" rows="3" :placeholder="$t('gpoDeposits.manualFailPlaceholder')" style="width:100%;margin-top:4px"></textarea>
        </label>
        <div style="display:flex;justify-content:flex-end;gap:8px;margin-top:14px">
          <button @click="failModal.show = false">{{ $t('gpoDeposits.cancel') }}</button>
          <LoadingButton class="primary" style="background:#dc2626;border-color:#dc2626" :loading="acting==='fail'" @click="doManualFail">{{ $t('gpoDeposits.confirm') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRouter } from 'vue-router';
import { adminApi } from '../../../api/admin.js';
import { useToast } from '../../../toast.js';
import LoadingButton from '../../../components/LoadingButton.vue';

const props = defineProps({ id: { type: Number, required: true } });

const { t } = useI18n();
const { toast } = useToast();
const router = useRouter();

const loading = ref(false);
const acting = ref('');
const order = ref(null);
const attempts = ref([]);
const sms = ref([]);
const ledger = ref([]);
const callbacks = ref([]);
const issues = ref([]);
const manualOrder = ref(null);
const failModal = reactive({ show: false, reason: '' });

const canManualAct = computed(() => !['success'].includes(String(order.value?.status || '').toLowerCase()));
// 重新分配:非成功、且已知客户手机号(否则无法发起)才可用
const canRedispatch = computed(() => {
  const s = String(order.value?.status || '').toLowerCase();
  return s !== 'success' && !!order.value?.customer_mobile;
});

function goBack() {
  if (window.history.length > 1) router.back();
  else router.push('/gateway/gpo-deposits');
}

function money(v) { return '₱' + Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }
function fmtTime(v) { return v ? new Date(v).toLocaleString('sv-SE', { timeZone: 'Asia/Manila' }).slice(0, 16) : '—'; }

function statusLabel(s) {
  const v = String(s || '').toLowerCase();
  const map = { pending: 'statusPending', paid: 'statusPaid', success: 'statusSuccess', failed: 'statusFailed', expired: 'statusExpired', cancelled: 'statusCancelled' };
  return map[v] ? t('gpoDeposits.' + map[v]) : (s || '—');
}
function statusStyle(s) {
  const v = String(s || '').toLowerCase();
  let bg = '#f1f5f9', c = '#64748b';
  if (v === 'success') { bg = '#dcfce7'; c = '#16a34a'; }
  else if (['failed', 'cancelled', 'expired'].includes(v)) { bg = '#fee2e2'; c = '#dc2626'; }
  else if (['pending', 'paid', 'processing'].includes(v)) { bg = '#fef3c7'; c = '#b45309'; }
  return `font-size:12px;padding:2px 8px;border-radius:4px;font-weight:600;background:${bg};color:${c}`;
}
function notifyLabel(s) {
  const v = String(s || '').toLowerCase();
  const map = { pending: 'notifyPending', success: 'notifySuccess', failed: 'notifyFailed' };
  return map[v] ? t('gpoDeposits.' + map[v]) : (s || '—');
}
function notifyStyle(s) {
  const v = String(s || '').toLowerCase();
  let bg = '#fef3c7', c = '#b45309';
  if (v === 'success') { bg = '#dcfce7'; c = '#16a34a'; }
  else if (v === 'failed') { bg = '#fee2e2'; c = '#dc2626'; }
  return `font-size:12px;padding:2px 8px;border-radius:4px;font-weight:600;background:${bg};color:${c}`;
}
function feeModeLabel(m) {
  const v = String(m || '').toLowerCase();
  if (['internal', 'in', 'inner', '0'].includes(v)) return t('gpoDeposits.feeModeInternal');
  if (['external', 'out', 'outer', '1'].includes(v)) return t('gpoDeposits.feeModeExternal');
  return m || '—';
}
function feeModeStyle(m) {
  const v = String(m || '').toLowerCase();
  const external = ['external', 'out', 'outer', '1'].includes(v);
  const c = external ? '#7c3aed' : '#2563eb';
  return `font-size:11px;background:${c}1a;color:${c};padding:2px 8px;border-radius:4px;font-weight:600`;
}

async function load() {
  loading.value = true;
  try {
    const d = await adminApi.gpoDepositDetail(props.id);
    order.value = d.order || null;
    attempts.value = d.attempts || [];
    sms.value = d.sms || [];
    ledger.value = d.merchant_ledger || [];
    callbacks.value = d.callbacks || [];
    issues.value = d.issues || [];
    manualOrder.value = d.manual_order || (Array.isArray(d.manual_orders) ? d.manual_orders[0] : null) || null;
  } catch (e) { toast(e.message, 'error'); }
  finally { loading.value = false; }
}

async function doManualSuccess() {
  if (!confirm(t('gpoDeposits.confirmManualSuccess'))) return;
  acting.value = 'success';
  try {
    await adminApi.gpoDepositManualSuccess(props.id);
    toast(t('gpoDeposits.toastManualSuccess'), 'success');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
function openFail() { failModal.reason = ''; failModal.show = true; }
async function doManualFail() {
  if (!failModal.reason) { toast(t('gpoDeposits.reasonRequired'), 'warning'); return; }
  acting.value = 'fail';
  try {
    await adminApi.gpoDepositManualFail(props.id, { reason: failModal.reason });
    toast(t('gpoDeposits.toastManualFail'), 'success');
    failModal.show = false;
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
async function doReNotify() {
  acting.value = 'notify';
  try {
    await adminApi.gpoDepositReNotify(props.id);
    toast(t('gpoDeposits.toastReNotify'), 'success');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
async function doRedispatch() {
  if (!confirm(t('gpoDeposits.confirmRedispatch'))) return;
  acting.value = 'redispatch';
  try {
    const r = await adminApi.gpoDepositRedispatch(props.id);
    toast(t('gpoDeposits.toastRedispatch', { status: r?.status || 'waiting_sms' }), 'success');
    await load();
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}

onMounted(load);
</script>

<style scoped>
.detail-head { display:flex; align-items:center; justify-content:space-between; gap:12px; flex-wrap:wrap; padding:12px 16px; }
.detail-head-l { display:flex; align-items:center; gap:12px; flex-wrap:wrap; }
.back-btn { border:1px solid #e2e8f0; background:#fff; border-radius:6px; padding:5px 12px; font-size:13px; cursor:pointer; color:#475569; }
.back-btn:hover { background:#f1f5f9; }
.detail-actions { display:flex; gap:8px; flex-wrap:wrap; }
.detail-body { padding:6px 20px 18px; }
.sec { border-top:1px solid #e2e8f0; padding:12px 0; }
.sec:first-child { border-top:0; }
.sec-title { font-size:13px; font-weight:700; color:#0f172a; margin-bottom:8px; display:flex; align-items:center; gap:6px; }
.sec-badge { background:#e2e8f0; color:#475569; font-size:11px; padding:1px 6px; border-radius:10px; font-weight:600; }
.sec-empty { color:#94a3b8; font-size:12px; padding:4px 0; }
.kv-grid { display:grid; grid-template-columns:1fr 1fr; gap:8px; font-size:13px; }
.kv-grid .k { color:#64748b; font-size:12px; }
.mono { font-family: monospace; font-size:12px; }
.mini-table { width:100%; font-size:12px; border-collapse:collapse; }
.mini-table th { text-align:left; color:#64748b; font-weight:600; padding:4px 6px; border-bottom:1px solid #e2e8f0; white-space:nowrap; }
.mini-table td { padding:4px 6px; border-bottom:1px solid #f1f5f9; }
.log-list { display:flex; flex-direction:column; gap:8px; }
.log-item { background:#f8fafc; border:1px solid #e2e8f0; border-radius:6px; padding:8px 10px; font-size:12px; }
.raw { margin:0; padding:10px; background:#fef2f2; border:1px solid #fecaca; border-radius:6px; font-size:11px; white-space:pre-wrap; word-break:break-all; color:#b91c1c; }
</style>
