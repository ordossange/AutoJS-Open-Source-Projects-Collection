<template>
  <div class="stack">
    <!-- 数据概览 -->
    <div v-if="stats" class="dep-stats">
      <div class="dep-stat"><div class="dep-stat-v">{{ stats.today.total }}<span class="dep-stat-sub"> / {{ stats.all.total }}</span></div><div class="dep-stat-l">{{ $t('gpoDeposits.statToday') }} / {{ $t('gpoDeposits.statAll') }}</div></div>
      <div class="dep-stat"><div class="dep-stat-v" style="color:#16a34a">{{ stats.today.success }}</div><div class="dep-stat-l">{{ $t('gpoDeposits.statSuccessToday') }}</div></div>
      <div class="dep-stat"><div class="dep-stat-v" :style="stats.today.pending ? 'color:#b45309' : ''">{{ stats.today.pending }}</div><div class="dep-stat-l">{{ $t('gpoDeposits.statPending') }}</div></div>
      <div class="dep-stat" :class="{ 'dep-stat-click': hasFailures }" :title="hasFailures ? $t('gpoDeposits.failInsights') : ''" @click="hasFailures && (failInsights = true)">
        <div class="dep-stat-v" :style="stats.today.failed ? 'color:#dc2626' : ''">{{ stats.today.failed }}</div>
        <div class="dep-stat-l">{{ $t('gpoDeposits.statFailedToday') }}<span v-if="hasFailures" class="dep-stat-more">📊</span></div>
      </div>
      <div class="dep-stat"><div class="dep-stat-v">{{ stats.today.success_rate == null ? '—' : stats.today.success_rate + '%' }}</div><div class="dep-stat-l">{{ $t('gpoDeposits.statSuccessRate') }}</div></div>
      <div class="dep-stat"><div class="dep-stat-v" style="color:#0f766e">{{ money(stats.today.settle_sum) }}</div><div class="dep-stat-l">{{ $t('gpoDeposits.statSettleToday') }}</div></div>
    </div>

    <!-- Toolbar -->
    <div class="panel table-toolbar" style="flex-wrap:wrap">
      <input v-model.trim="filters.order_no" :placeholder="$t('gpoDeposits.searchOrderNo')" style="max-width:180px" @keyup.enter="reload" />
      <input v-model.trim="filters.merchant_order_no" :placeholder="$t('gpoDeposits.searchMerchantOrderNo')" style="max-width:180px" @keyup.enter="reload" />
      <input v-model.trim="filters.customer_mobile" :placeholder="$t('gpoDeposits.searchMobile')" style="max-width:160px" @keyup.enter="reload" />
      <select v-model="filters.merchant_id" style="max-width:180px" @change="reload">
        <option value="">{{ $t('gpoDeposits.allMerchants') }}</option>
        <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name || m.name }}</option>
      </select>
      <select v-model="filters.status" style="max-width:140px" @change="reload">
        <option value="">{{ $t('gpoDeposits.allStatus') }}</option>
        <option value="pending">{{ $t('gpoDeposits.statusPending') }}</option>
        <option value="paid">{{ $t('gpoDeposits.statusPaid') }}</option>
        <option value="success">{{ $t('gpoDeposits.statusSuccess') }}</option>
        <option value="failed">{{ $t('gpoDeposits.statusFailed') }}</option>
        <option value="expired">{{ $t('gpoDeposits.statusExpired') }}</option>
        <option value="cancelled">{{ $t('gpoDeposits.statusCancelled') }}</option>
      </select>
      <select v-model="filters.environment" style="max-width:110px" @change="reload">
        <option value="">{{ $t('common.envAll') }}</option>
        <option value="live">{{ $t('common.envLive') }}</option>
        <option value="sandbox">{{ $t('common.envSandbox') }}</option>
      </select>
      <input type="date" v-model="filters.date_from" style="max-width:150px" @change="reload" />
      <span style="color:#94a3b8">~</span>
      <input type="date" v-model="filters.date_to" style="max-width:150px" @change="reload" />
      <button class="primary" @click="reload">{{ $t('common.search') }}</button>
      <div class="quick-date-actions">
        <button v-for="item in quickDateItems" :key="item.key" type="button" @click="applyQuickDate(item.key)">
          {{ $t(item.labelKey) }}
        </button>
      </div>
      <LoadingButton class="export-btn" :loading="exporting" @click="exportCsv">{{ $t('gpoDeposits.exportCsv') }}</LoadingButton>
      <span style="color:#94a3b8;font-size:13px">{{ $t('gpoDeposits.total', { n: total }) }}</span>
    </div>

    <!-- Table -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('gpoDeposits.colOrderNo') }}</th>
            <th>{{ $t('gpoDeposits.colMerchant') }}</th>
            <th>{{ $t('gpoDeposits.colMerchantOrderNo') }}</th>
            <th>{{ $t('gpoDeposits.colCustomerMobile') }}</th>
            <th style="text-align:right">{{ $t('gpoDeposits.colAmount') }}</th>
            <th style="text-align:right">{{ $t('gpoDeposits.colCustomerPayAmount') }}</th>
            <th style="text-align:right">{{ $t('gpoDeposits.colCreditedAmount') }}</th>
            <th>{{ $t('gpoDeposits.colFeeMode') }}</th>
            <th>{{ $t('gpoDeposits.colGpoAccount') }}</th>
            <th>{{ $t('gpoDeposits.colStatus') }}</th>
            <th>{{ $t('gpoDeposits.colNotifyStatus') }}</th>
            <th>{{ $t('gpoDeposits.colCreatedAt') }}</th>
            <th>{{ $t('gpoDeposits.colPaidAt') }}</th>
            <th style="min-width:150px">{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="loading"><td colspan="14" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('gpoDeposits.loading') }}</td></tr>
          <tr v-else-if="!list.length"><td colspan="14" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('gpoDeposits.empty') }}</td></tr>
          <tr v-for="o in list" :key="o.id" class="row-click" @click="openDetail(o)">
            <td class="copyable" style="font-family:monospace;font-size:12px" :title="$t('gpoDeposits.clickCopy')" @click.stop="copy(o.order_no)">{{ o.order_no }}<span v-if="o.environment === 'sandbox'" class="env-tag-sandbox">{{ $t('common.envSandbox') }}</span></td>
            <td style="font-size:13px">{{ o.merchant_name || ('#' + o.merchant_id) }}</td>
            <td :class="{ copyable: o.merchant_order_no }" style="font-family:monospace;font-size:12px" :title="o.merchant_order_no ? $t('gpoDeposits.clickCopy') : ''" @click.stop="o.merchant_order_no ? copy(o.merchant_order_no) : openDetail(o)">{{ o.merchant_order_no || '—' }}</td>
            <td class="mono" :class="{ copyable: o.customer_mobile }" :title="o.customer_mobile ? $t('gpoDeposits.clickCopy') : ''" @click.stop="o.customer_mobile ? copy(o.customer_mobile) : openDetail(o)">{{ o.customer_mobile || '—' }}</td>
            <td style="text-align:right;font-family:monospace">{{ money(o.amount) }}</td>
            <td style="text-align:right;font-family:monospace">{{ money(o.customer_pay_amount) }}</td>
            <td style="text-align:right;font-family:monospace;color:#16a34a">{{ money(o.credited_amount) }}</td>
            <td><span :style="feeModeStyle(o.fee_mode)">{{ feeModeLabel(o.fee_mode) }}</span></td>
            <td style="font-size:11px;font-family:monospace">{{ o.gpo_account_mobile || (o.gpo_account_id ? '#' + o.gpo_account_id : '—') }}</td>
            <td>
              <span :style="statusStyle(o.status)">{{ statusLabel(o.status) }}</span>
              <div v-if="o.failure_reason && ['failed','expired','cancelled'].includes(String(o.status || '').toLowerCase())"
                   class="reason-preview" :title="(o.failure_code ? '[' + o.failure_code + '] ' : '') + o.failure_reason">
                <span v-if="o.failure_code" style="font-weight:700">[{{ o.failure_code }}]</span> {{ o.failure_reason }}
              </div>
            </td>
            <td><span :style="notifyStyle(o.notify_status)">{{ notifyLabel(o.notify_status) }}</span></td>
            <td style="font-size:11px;color:#64748b">{{ fmtTime(o.created_at) }}</td>
            <td style="font-size:11px;color:#64748b">{{ fmtTime(o.paid_at) }}</td>
            <td @click.stop>
              <div class="row-actions">
                <button @click="openDetail(o)">{{ $t('common.detail') }}</button>
                <!-- 沙盒单:只提供模拟按钮(手动上分/重派会动真实资金,后端也已挡) -->
                <template v-if="o.environment === 'sandbox'">
                  <button v-if="canActOn(o)" class="success-btn" :disabled="!!acting" @click="doSandboxSimulate(o, 'success')">{{ $t('common.simulateSuccess') }}</button>
                  <button v-if="canActOn(o)" class="danger-btn" :disabled="!!acting" @click="doSandboxSimulate(o, 'failed')">{{ $t('common.simulateFail') }}</button>
                </template>
                <template v-else>
                <button v-if="canActOn(o)" class="success-btn" :disabled="!!acting" @click="doManualSuccess(o)">{{ $t('gpoDeposits.actionManualSuccess') }}</button>
                <button v-if="canActOn(o)" class="danger-btn" :disabled="!!acting" @click="openFail(o)">{{ $t('gpoDeposits.actionManualFail') }}</button>
                <button v-if="canRedispatchOn(o)" class="teal-btn" :disabled="!!acting" @click="doRedispatch(o)">{{ $t('gpoDeposits.actionRedispatch') }}</button>
                </template>
                <button v-if="['success','failed'].includes(String(o.status || '').toLowerCase())" :disabled="!!acting" @click="doReNotify(o)">{{ $t('gpoDeposits.actionReNotify') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Pagination -->
    <div class="panel">
      <Pagination :page="page" :page-size="pageSize" :total="total"
                  @update:page="p => { page = p; load(); }" @update:page-size="onPageSize" />
    </div>

    <!-- 详情弹框(居中 modal) -->
    <div v-if="drawer.show" class="modal-overlay" @click.self="closeDrawer">
      <div class="drawer">
        <div class="drawer-head">
          <h3 style="margin:0">{{ $t('gpoDeposits.detailTitle') }} <span v-if="drawer.order" class="mono copyable" style="font-size:13px;color:#64748b;font-weight:400" :title="$t('gpoDeposits.clickCopy')" @click="copy(drawer.order.order_no)">{{ drawer.order.order_no }}</span></h3>
          <div style="display:flex;align-items:center;gap:10px">
            <span v-if="drawer.order" :style="statusStyle(drawer.order.status)">{{ statusLabel(drawer.order.status) }}</span>
            <button @click="closeDrawer">✕</button>
          </div>
        </div>

        <div v-if="drawer.loading" style="text-align:center;color:#94a3b8;padding:40px">{{ $t('gpoDeposits.loading') }}</div>
        <template v-else-if="drawer.order">
          <!-- Basic info -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secBasic') }}</div>
            <div class="kv-grid">
              <div><span class="k">{{ $t('gpoDeposits.fieldMerchant') }}</span><div>{{ drawer.order.merchant_name || ('#' + drawer.order.merchant_id) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldMerchantOrderNo') }}</span><div class="mono" :class="{ copyable: drawer.order.merchant_order_no }" :title="drawer.order.merchant_order_no ? $t('gpoDeposits.clickCopy') : ''" @click="drawer.order.merchant_order_no && copy(drawer.order.merchant_order_no)">{{ drawer.order.merchant_order_no || '—' }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldCustomerMobile') }}</span><div class="mono" :class="{ copyable: drawer.order.customer_mobile }" :title="drawer.order.customer_mobile ? $t('gpoDeposits.clickCopy') : ''" @click="drawer.order.customer_mobile && copy(drawer.order.customer_mobile)">{{ drawer.order.customer_mobile || '—' }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldNotifyStatus') }}</span><div><span :style="notifyStyle(drawer.order.notify_status)">{{ notifyLabel(drawer.order.notify_status) }}</span></div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldCreatedAt') }}</span><div>{{ fmtTime(drawer.order.created_at) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldPaidAt') }}</span><div>{{ fmtTime(drawer.order.paid_at) }}</div></div>
            </div>
          </section>

          <!-- Pay / Get -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secPayGet') }}</div>
            <div class="kv-grid">
              <div><span class="k">{{ $t('gpoDeposits.fieldAmount') }}</span><div class="mono">{{ money(drawer.order.amount) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldCustomerPayAmount') }}</span><div class="mono">{{ money(drawer.order.customer_pay_amount) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldCreditedAmount') }}</span><div class="mono" style="color:#16a34a">{{ money(drawer.order.credited_amount) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldFeeMode') }}</span><div><span :style="feeModeStyle(drawer.order.fee_mode)">{{ feeModeLabel(drawer.order.fee_mode) }}</span></div></div>
            </div>
          </section>

          <!-- Assigned protocol account + region -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secGpoAccount') }}</div>
            <div class="kv-grid">
              <div><span class="k">{{ $t('gpoDeposits.fieldGpoAccount') }}</span><div class="mono">{{ drawer.order.gpo_account_id ? '#' + drawer.order.gpo_account_id : '—' }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldGpoAccountMobile') }}</span><div class="mono">{{ drawer.order.gpo_account_mobile || '—' }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldRegion') }}</span><div>{{ drawer.order.region || drawer.order.region_key || '—' }}</div></div>
            </div>
          </section>

          <!-- Account history hits -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secAccountHits') }} <span class="sec-badge">{{ (drawer.attempts || []).length }}</span></div>
            <div v-if="!(drawer.attempts || []).length" class="sec-empty">{{ $t('gpoDeposits.noAttempts') }}</div>
            <table v-else class="mini-table">
              <thead>
                <tr>
                  <th>#</th><th>{{ $t('gpoDeposits.colGpoAccount') }}</th><th>{{ $t('gpoDeposits.colFeeMode') }}</th>
                  <th>{{ $t('gpoDeposits.attCashout') }}</th><th>{{ $t('gpoDeposits.attPolicy') }}</th>
                  <th>{{ $t('gpoDeposits.colStatus') }}</th><th>{{ $t('gpoDeposits.attFailure') }}</th><th>{{ $t('gpoDeposits.colCreatedAt') }}</th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(a, i) in drawer.attempts" :key="i">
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
          </section>

          <!-- Linked manual order -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secManualOrder') }}</div>
            <div v-if="!drawer.manualOrder" class="sec-empty">{{ $t('gpoDeposits.noManualOrder') }}</div>
            <div v-else class="kv-grid">
              <div><span class="k">{{ $t('gpoDeposits.fieldOrderNo') }}</span><div class="mono">{{ drawer.manualOrder.order_no || ('#' + drawer.manualOrder.id) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldAmount') }}</span><div class="mono">{{ money(drawer.manualOrder.amount) }}</div></div>
              <div><span class="k">{{ $t('gpoDeposits.fieldStatus') }}</span><div>{{ drawer.manualOrder.status || '—' }}</div></div>
            </div>
          </section>

          <!-- SMS records -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secSms') }} <span class="sec-badge">{{ (drawer.sms || []).length }}</span></div>
            <div v-if="!(drawer.sms || []).length" class="sec-empty">{{ $t('gpoDeposits.noSms') }}</div>
            <div v-else class="sms-timeline">
              <div v-for="(s, i) in drawer.sms" :key="i" class="sms-item" :class="'sms-' + (s.msg_type || 'other')">
                <div class="sms-meta">
                  <span style="color:#94a3b8;font-size:11px">{{ fmtTime(s.received_at || s.created_at) }}</span>
                  <span class="mono" style="font-size:11px">{{ s.from_number || s.sender || s.from || '—' }}</span>
                  <span v-if="s.msg_type" class="sms-badge" :class="'b-' + s.msg_type">{{ s.msg_type }}</span>
                  <span v-if="s.parsed_amount != null" class="sms-amt">₱{{ Number(s.parsed_amount).toLocaleString() }}</span>
                  <span v-if="s.parsed_ref" class="mono" style="font-size:11px;color:#64748b">ref {{ s.parsed_ref }}</span>
                  <span v-if="s.reply_status" class="sms-reply" :class="'r-' + s.reply_status">{{ s.reply_status }}</span>
                </div>
                <div class="sms-body">{{ s.body || s.content || s.text }}</div>
              </div>
            </div>
          </section>

          <!-- GPO error -->
          <section v-if="drawer.order.gpo_error || drawer.order.error_code || drawer.order.error_msg" class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secGpoError') }}</div>
            <pre class="raw">{{ drawer.order.gpo_error || (drawer.order.error_code + ' ' + (drawer.order.error_msg || '')) }}</pre>
          </section>

          <!-- Merchant ledger -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secLedger') }} <span class="sec-badge">{{ (drawer.ledger || []).length }}</span></div>
            <div v-if="!(drawer.ledger || []).length" class="sec-empty">{{ $t('gpoDeposits.noLedger') }}</div>
            <table v-else class="mini-table">
              <tbody>
                <tr v-for="(l, i) in drawer.ledger" :key="i">
                  <td style="color:#64748b">{{ l.type || l.change_type || '' }}</td>
                  <td class="mono" :style="Number(l.amount) < 0 ? 'color:#dc2626' : 'color:#16a34a'">{{ money(l.amount) }}</td>
                  <td class="mono">{{ money(l.balance_after ?? l.balance) }}</td>
                  <td style="color:#94a3b8;font-size:11px">{{ fmtTime(l.created_at) }}</td>
                </tr>
              </tbody>
            </table>
          </section>

          <!-- Callback logs -->
          <section class="sec">
            <div class="sec-title">{{ $t('gpoDeposits.secCallbacks') }} <span class="sec-badge">{{ (drawer.callbacks || []).length }}</span></div>
            <div v-if="!(drawer.callbacks || []).length" class="sec-empty">{{ $t('gpoDeposits.noCallbacks') }}</div>
            <div v-else class="log-list">
              <div v-for="(c, i) in drawer.callbacks" :key="i" class="log-item">
                <div style="color:#94a3b8;font-size:11px">{{ fmtTime(c.created_at) }} · <span :style="notifyStyle(c.status || (c.success ? 'success' : 'failed'))">{{ c.status || (c.success ? 'success' : 'failed') }}</span> <span v-if="c.http_status">HTTP {{ c.http_status }}</span></div>
                <div class="mono" style="font-size:11px;word-break:break-all">{{ c.url || '' }}</div>
                <div v-if="c.response" style="color:#64748b;font-size:11px;word-break:break-all">{{ String(c.response).slice(0, 300) }}</div>
              </div>
            </div>
          </section>
        </template>
      </div>
    </div>

    <!-- 失败分析弹框(点"今日失败"统计卡打开) -->
    <div v-if="failInsights" class="modal-overlay" @click.self="failInsights = false">
      <div class="modal" style="width:min(640px,94vw);max-height:80vh;overflow-y:auto">
        <h3 style="color:#dc2626">{{ $t('gpoDeposits.failInsights') }}</h3>
        <div class="dep-fail-grid">
          <div>
            <div class="dep-fail-h">{{ $t('gpoDeposits.failByCode') }}</div>
            <div v-for="f in stats.failures.by_code" :key="f.code" class="dep-fail-row">
              <span class="mono">{{ f.code }}</span><b>{{ f.count }}</b>
            </div>
          </div>
          <div>
            <div class="dep-fail-h">{{ $t('gpoDeposits.failByAccount') }}</div>
            <div v-for="f in stats.failures.by_account" :key="f.account_id" class="dep-fail-row">
              <span class="mono">{{ f.mobile || ('#' + f.account_id) }}{{ f.gpo_code ? ' (' + f.gpo_code + ')' : '' }}</span><b>{{ f.count }}</b>
            </div>
          </div>
        </div>
        <div class="modal-footer" style="padding:0;margin-top:14px">
          <button @click="failInsights = false">{{ $t('gpoDeposits.cancel') }}</button>
        </div>
      </div>
    </div>

    <!-- Manual fail modal -->
    <div v-if="failModal.show" class="modal-overlay" @click.self="failModal.show = false">
      <div class="modal" style="width:min(420px,92vw)">
        <h3>{{ $t('gpoDeposits.manualFailTitle') }}</h3>
        <label style="display:block;margin-top:10px">{{ $t('gpoDeposits.manualFailReason') }}
          <textarea v-model.trim="failModal.reason" rows="3" :placeholder="$t('gpoDeposits.manualFailPlaceholder')" style="width:100%;margin-top:4px"></textarea>
        </label>
        <div class="modal-footer" style="padding:0;margin-top:14px">
          <button @click="failModal.show = false">{{ $t('gpoDeposits.cancel') }}</button>
          <LoadingButton class="primary" style="background:#dc2626;border-color:#dc2626" :loading="acting==='fail'" @click="doManualFail">{{ $t('gpoDeposits.confirm') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../../api/admin.js';
import { copyText as copyToClipboard } from '../../../utils/clipboard.js';
import { useToast } from '../../../toast.js';
import LoadingButton from '../../../components/LoadingButton.vue';
import Pagination from '../../../components/Pagination.vue';

const { t } = useI18n();
const { toast } = useToast();

const list = ref([]);
const merchants = ref([]);
const total = ref(0);
const page = ref(1);
const pageSize = ref(50);
const loading = ref(false);
const exporting = ref(false);
const acting = ref('');
const filters = reactive({ order_no: '', merchant_order_no: '', customer_mobile: '', merchant_id: '', status: '', environment: '', date_from: '', date_to: '' });

const quickDateItems = [
  { key: 'today', labelKey: 'gpoDeposits.quickToday' },
  { key: 'yesterday', labelKey: 'gpoDeposits.quickYesterday' },
  { key: 'this_week', labelKey: 'gpoDeposits.quickThisWeek' },
  { key: 'last_week', labelKey: 'gpoDeposits.quickLastWeek' },
  { key: 'last_30_days', labelKey: 'gpoDeposits.quickLast30Days' },
];

const drawer = reactive({ show: false, loading: false, order: null, attempts: [], logs: [], sms: [], ledger: [], callbacks: [], manualOrder: null });
const failModal = reactive({ show: false, reason: '', order: null });

const stats = ref(null);
const hasFailures = computed(() => (stats.value?.failures?.by_code?.length || 0) > 0);
const failInsights = ref(false);   // 失败分析弹框(入口在"今日失败"统计卡)

// 操作在列表"操作"列按行进行(与 GPO 代付任务页同一模式),详情弹框只做展示
function canActOn(o) { return String(o?.status || '').toLowerCase() !== 'success'; }
// 重新分配:非成功、且已知客户手机号(否则无法发起)才可用
function canRedispatchOn(o) { return canActOn(o) && !!o?.customer_mobile; }

async function copy(text) {
  if (!text) return;
  if (await copyToClipboard(text)) toast(t('gpoDeposits.copied'), 'success');
  else toast(t('gpoDeposits.copyFailed'), 'warning');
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

// Manila quick-date helpers
function manilaDateString(date = new Date()) { return date.toLocaleDateString('sv-SE', { timeZone: 'Asia/Manila' }); }
function manilaDateAtNoon(date = new Date()) { return new Date(`${manilaDateString(date)}T12:00:00+08:00`); }
function shiftDays(date, days) { const next = new Date(date); next.setDate(next.getDate() + days); return next; }
function quickDateRange(key) {
  const today = manilaDateAtNoon();
  const day = today.getDay() || 7;
  let from = today, to = today;
  if (key === 'yesterday') { from = shiftDays(today, -1); to = from; }
  else if (key === 'this_week') from = shiftDays(today, 1 - day);
  else if (key === 'last_week') { from = shiftDays(today, 1 - day - 7); to = shiftDays(from, 6); }
  else if (key === 'last_30_days') from = shiftDays(today, -29);
  return { date_from: manilaDateString(from), date_to: manilaDateString(to) };
}
function applyQuickDate(key) { Object.assign(filters, quickDateRange(key)); reload(); }

function queryParams(extra = {}) {
  const q = { ...extra };
  if (filters.order_no) q.order_no = filters.order_no;
  if (filters.merchant_order_no) q.merchant_order_no = filters.merchant_order_no;
  if (filters.customer_mobile) q.customer_mobile = filters.customer_mobile;
  if (filters.merchant_id) q.merchant_id = filters.merchant_id;
  if (filters.status) q.status = filters.status;
  if (filters.environment) q.environment = filters.environment;
  if (filters.date_from) q.date_from = filters.date_from;
  if (filters.date_to) q.date_to = filters.date_to;
  return q;
}

async function load(silent = false) {
  if (!silent) loading.value = true;
  try {
    const d = await adminApi.gpoDeposits(queryParams({ page: page.value, page_size: pageSize.value }));
    list.value = d.list || [];
    total.value = d.total || 0;
  } catch (e) { if (!silent) toast(e.message, 'error'); }
  finally { loading.value = false; }
}
function reload() { page.value = 1; load(); }
function onPageSize(n) { pageSize.value = n; page.value = 1; load(); }

async function openDetail(o) {
  Object.assign(drawer, { show: true, loading: true, order: o, attempts: [], logs: [], sms: [], ledger: [], callbacks: [], manualOrder: null });
  try {
    const d = await adminApi.gpoDepositDetail(o.id);
    drawer.order = d.order || o;
    drawer.attempts = d.attempts || [];
    drawer.logs = d.logs || [];
    drawer.sms = d.sms || [];
    drawer.ledger = d.merchant_ledger || [];
    drawer.callbacks = d.callbacks || [];
    drawer.manualOrder = d.manual_order || (Array.isArray(d.manual_orders) ? d.manual_orders[0] : null) || null;
  } catch (e) { toast(e.message, 'error'); }
  finally { drawer.loading = false; }
}
function closeDrawer() { drawer.show = false; }

// 操作后刷新:列表必刷;详情弹框恰好开着同一单时同步刷新
async function refreshAfterAction(o) {
  if (drawer.show && drawer.order && drawer.order.id === o.id) await openDetail(o);
  await load();
}
async function doManualSuccess(o) {
  if (!confirm(t('gpoDeposits.confirmManualSuccess'))) return;
  acting.value = 'success';
  try {
    await adminApi.gpoDepositManualSuccess(o.id);
    toast(t('gpoDeposits.toastManualSuccess'), 'success');
    await refreshAfterAction(o);
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
function openFail(o) { failModal.order = o; failModal.reason = ''; failModal.show = true; }
async function doManualFail() {
  if (!failModal.reason) { toast(t('gpoDeposits.reasonRequired'), 'warning'); return; }
  acting.value = 'fail';
  try {
    await adminApi.gpoDepositManualFail(failModal.order.id, { reason: failModal.reason });
    toast(t('gpoDeposits.toastManualFail'), 'success');
    failModal.show = false;
    await refreshAfterAction(failModal.order);
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
async function doReNotify(o) {
  acting.value = 'notify';
  try {
    await adminApi.gpoDepositReNotify(o.id);
    toast(t('gpoDeposits.toastReNotify'), 'success');
    await refreshAfterAction(o);
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
async function doSandboxSimulate(o, result) {
  if (!confirm(t('gpoDeposits.sandboxSimConfirm', { no: o.order_no, result: result === 'success' ? t('common.success') : t('common.failed') }))) return;
  acting.value = 'sandbox';
  try { await adminApi.gpoDepositSandboxSimulate(o.id, result); toast(t('gpoDeposits.sandboxSimDone'), 'success'); await refreshAfterAction(o); await loadStats(); }
  catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}

async function doRedispatch(o) {
  if (!confirm(t('gpoDeposits.confirmRedispatch'))) return;
  acting.value = 'redispatch';
  try {
    let r;
    try {
      r = await adminApi.gpoDepositRedispatch(o.id);
    } catch (e) {
      // 上一笔出款仍在确认窗内被后端拦下 → 说明风险,运营再确认才强制重发
      if (!/确认窗口|CONFIRM_WINDOW/.test(e.message || '')) throw e;
      if (!confirm(`${e.message}\n\n${t('gpoDeposits.confirmForceRedispatch')}`)) return;
      r = await adminApi.gpoDepositRedispatch(o.id, { force: true });
    }
    toast(t('gpoDeposits.toastRedispatch', { status: r?.status || 'waiting_sms' }), 'success');
    await refreshAfterAction(o); await loadStats();
  } catch (e) { toast(e.message, 'error'); }
  finally { acting.value = ''; }
}
async function loadStats() {
  try { stats.value = await adminApi.gpoDepositStats(); } catch { /* non-fatal */ }
}

async function exportCsv() {
  exporting.value = true;
  try {
    const d = await adminApi.gpoDeposits(queryParams({ all: 1 }));
    const rows = d.list || [];
    const cell = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`;
    const head = [t('gpoDeposits.colOrderNo'), t('gpoDeposits.colMerchant'), t('gpoDeposits.colMerchantOrderNo'), t('gpoDeposits.colCustomerMobile'), t('gpoDeposits.colAmount'), t('gpoDeposits.colCustomerPayAmount'), t('gpoDeposits.colCreditedAmount'), t('gpoDeposits.colFeeMode'), t('gpoDeposits.colGpoAccount'), t('gpoDeposits.colStatus'), t('gpoDeposits.colNotifyStatus'), t('gpoDeposits.colCreatedAt'), t('gpoDeposits.colPaidAt')];
    const lines = [head.map(cell).join(',')];
    for (const o of rows) {
      lines.push([o.order_no, o.merchant_name, o.merchant_order_no, o.customer_mobile, o.amount, o.customer_pay_amount, o.credited_amount, feeModeLabel(o.fee_mode), o.gpo_account_mobile || o.gpo_account_id, statusLabel(o.status), notifyLabel(o.notify_status), fmtTime(o.created_at), fmtTime(o.paid_at)].map(cell).join(','));
    }
    const blob = new Blob(['﻿' + lines.join('\n')], { type: 'text/csv;charset=utf-8' });
    const a = document.createElement('a');
    a.href = URL.createObjectURL(blob);
    a.download = `gpo-deposits-${new Date().toISOString().slice(0, 10)}.csv`;
    a.click();
    URL.revokeObjectURL(a.href);
    toast(t('gpoDeposits.exported', { n: rows.length }), 'success');
  } catch (e) { toast(e.message, 'error'); }
  finally { exporting.value = false; }
}

// 15s 静默轮询:代收单状态是活的(待支付→已支付→成功)。页面在后台、有弹窗开着、
// 或正在输入筛选时跳过这一轮,避免打断操作(与 GCash内充页同一套逻辑)。
let pollTimer = null;
function pollTick() {
  if (document.hidden) return;
  const ae = document.activeElement;
  if (ae && ['INPUT', 'SELECT', 'TEXTAREA'].includes(ae.tagName)) return;
  if (drawer.show || failModal.show || failInsights.value) return;
  load(true);
  loadStats();
}

onMounted(async () => {
  try { merchants.value = (await adminApi.merchants({ page_size: 200 })).list || []; } catch { /* non-fatal */ }
  load();
  loadStats();
  pollTimer = setInterval(pollTick, 15000);
});
onUnmounted(() => { if (pollTimer) clearInterval(pollTimer); });
</script>

<style scoped>
.dep-stats { display: grid; grid-template-columns: repeat(6, 1fr); gap: 10px; }
@media (max-width: 900px) { .dep-stats { grid-template-columns: repeat(3, 1fr); } }
.dep-stat { background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; padding: 12px 14px; }
.dep-stat-v { font-size: 22px; font-weight: 800; color: #0f172a; line-height: 1.1; }
.dep-stat-sub { font-size: 13px; font-weight: 600; color: #94a3b8; }
.dep-stat-l { margin-top: 4px; font-size: 12px; color: #64748b; }
.dep-stat-click { cursor: pointer; transition: transform .12s ease, box-shadow .12s ease, border-color .12s ease; }
.dep-stat-click:hover { transform: translateY(-2px); box-shadow: 0 4px 12px rgba(220,38,38,.12); border-color: #fecaca; }
.dep-stat-more { margin-left: 5px; font-size: 11px; opacity: .75; }
.dep-fail-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 20px; margin-top: 12px; }
@media (max-width: 700px) { .dep-fail-grid { grid-template-columns: 1fr; } }
.dep-fail-h { font-size: 12px; color: #64748b; font-weight: 700; margin-bottom: 6px; }
.dep-fail-row { display: flex; justify-content: space-between; font-size: 12px; padding: 3px 0; border-bottom: 1px dashed #eef2f6; }
.sms-timeline { display: flex; flex-direction: column; gap: 8px; }
.sms-item { border-left: 3px solid #e2e8f0; padding: 4px 0 4px 10px; }
.sms-item.sms-topup { border-left-color: #16a34a; }
.sms-item.sms-balance { border-left-color: #2563eb; }
.sms-meta { display: flex; flex-wrap: wrap; gap: 6px 10px; align-items: center; margin-bottom: 2px; }
.sms-body { white-space: pre-wrap; word-break: break-word; font-size: 12px; color: #334155; }
.sms-badge { font-size: 10px; font-weight: 700; padding: 1px 6px; border-radius: 8px; background: #f1f5f9; color: #475569; }
.sms-badge.b-topup { background: #dcfce7; color: #15803d; }
.sms-badge.b-balance { background: #dbeafe; color: #1d4ed8; }
.sms-amt { font-size: 12px; font-weight: 700; color: #0f766e; }
.sms-reply { font-size: 10px; font-weight: 700; padding: 1px 6px; border-radius: 8px; }
.sms-reply.r-replied, .sms-reply.r-sent, .sms-reply.r-success { background: #dcfce7; color: #15803d; }
.sms-reply.r-pending { background: #fef3c7; color: #b45309; }
.sms-reply.r-failed { background: #fee2e2; color: #b91c1c; }
.row-click { cursor: pointer; }
.row-click:hover td { background: rgba(37, 99, 235, 0.04); }
.mono { font-family: monospace; font-size: 12px; }
.copyable { cursor: copy; }
.copyable:hover { color: #2563eb; text-decoration: underline dotted; }
.reason-preview { margin-top: 4px; max-width: 220px; color: #b45309; font-size: 11px; line-height: 1.35; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; }
.quick-date-actions { display: flex; gap: 4px; flex-wrap: wrap; }
.quick-date-actions button { padding: 5px 8px; font-size: 12px; }
.export-btn { background:#16a34a; color:#fff; border-color:#16a34a; }
.export-btn:hover { background:#15803d; border-color:#15803d; }

/* 详情用居中弹框(非侧边抽屉):更宽,表格类区块看得全 */
.drawer {
  width: min(860px, 96vw);
  max-height: 88vh;
  background: #fff;
  overflow-y: auto;
  padding: 18px 22px;
  border-radius: 12px;
  box-shadow: 0 12px 40px rgba(0,0,0,0.18);
}
.drawer-head { display:flex; align-items:center; justify-content:space-between; margin-bottom:12px; }
.drawer-head button { border:0; background:transparent; font-size:18px; cursor:pointer; color:#94a3b8; }
.sec { border-top:1px solid #e2e8f0; padding:12px 0; }
.sec-title { font-size:13px; font-weight:700; color:#0f172a; margin-bottom:8px; display:flex; align-items:center; gap:6px; }
.sec-badge { background:#e2e8f0; color:#475569; font-size:11px; padding:1px 6px; border-radius:10px; font-weight:600; }
.sec-empty { color:#94a3b8; font-size:12px; padding:4px 0; }
.kv-grid { display:grid; grid-template-columns:repeat(3, 1fr); gap:8px 14px; font-size:13px; }
/* 操作列小按钮(与 GPO 代付任务页同款) */
.row-actions button { white-space: nowrap; }
.env-tag-sandbox { display:inline-block; margin-left:4px; padding:1px 6px; border-radius:8px; font-size:10px; font-weight:700; background:#fef3c7; color:#92400e; vertical-align:middle; }
.success-btn { background:#16a34a; color:#fff; border:none; border-radius:4px; cursor:pointer; }
.success-btn:hover:not(:disabled) { background:#15803d; }
.danger-btn { background:#dc2626; color:#fff; border:none; border-radius:4px; cursor:pointer; }
.danger-btn:hover:not(:disabled) { background:#b91c1c; }
.teal-btn { background:#0f766e; color:#fff; border:none; border-radius:4px; cursor:pointer; }
.teal-btn:hover:not(:disabled) { background:#115e59; }
.row-actions button:disabled { opacity:.55; cursor:not-allowed; }
.kv-grid .k { color:#64748b; font-size:12px; }
.mini-table { width:100%; font-size:12px; border-collapse:collapse; }
.mini-table td { padding:4px 6px; border-bottom:1px solid #f1f5f9; }
.log-list { display:flex; flex-direction:column; gap:8px; }
.log-item { background:#f8fafc; border:1px solid #e2e8f0; border-radius:6px; padding:8px 10px; font-size:12px; }
.raw { margin:0; padding:10px; background:#fef2f2; border:1px solid #fecaca; border-radius:6px; font-size:11px; white-space:pre-wrap; word-break:break-all; color:#b91c1c; }
</style>
