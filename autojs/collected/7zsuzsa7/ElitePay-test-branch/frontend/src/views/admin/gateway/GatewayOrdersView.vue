<template>
  <div class="stack">

    <!-- Tab bar removed — 代收/代付 are now separate 订单管理 menu items (?tab=).
         Test orders are folded into each list and flagged inline. -->

    <!-- ══════════════════════ 代收 ══════════════════════ -->
    <template v-if="tab === 'deposit'">
      <div class="stat-cards gateway-payout-stats">
        <div class="stat-card">
          <div class="stat-value" style="color:#16a34a">₱{{ Number(depositStats.today_amount || 0).toLocaleString('en-US', { minimumFractionDigits: 2 }) }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.todayAmount') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#16a34a">{{ depositStats.today_count ?? '—' }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.todayCount') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#d97706">{{ depositStats.pending ?? '—' }}</div>
          <div class="stat-label">{{ $t('common.pending') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#2563eb">{{ depositStats.processing ?? '—' }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.processing') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#dc2626">{{ depositStats.failed ?? '—' }}</div>
          <div class="stat-label">{{ $t('common.failed') }}</div>
        </div>
      </div>

      <div v-if="depositStats.range" class="range-summary">
        <span class="rs-label">{{ df.date_from || df.date_to ? $t('gatewayOrders.rangeSummary') : $t('gatewayOrders.allSummary') }}<template v-if="df.date_from || df.date_to">（{{ df.date_from || '…' }} ~ {{ df.date_to || '…' }}）</template>：</span>
        <span class="rs-item">{{ $t('gatewayOrders.rsSuccess') }} <b>{{ depositStats.range.success_count || 0 }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsAmount') }} <b style="color:#16a34a">₱{{ money(depositStats.range.success_amount) }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsFee') }} <b style="color:#e11d48">₱{{ money(depositStats.range.fee) }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsFailed') }} <b>{{ depositStats.range.failed_count || 0 }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsTotal') }} <b>{{ depositStats.range.count || 0 }}</b></span>
      </div>

      <div class="panel table-toolbar">
        <select v-model="df.merchant_id" style="max-width:180px" @change="dSearch">
          <option value="">{{ $t('gatewayOrders.allMerchants') }}</option>
          <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
        </select>
        <select v-model="df.status" style="max-width:140px" @change="dSearch">
          <option value="">{{ $t('common.allStatus') }}</option>
          <option value="pending">{{ $t('common.pending') }}</option>
          <option value="processing">{{ $t('gatewayOrders.processing') }}</option>
          <option value="success">{{ $t('common.success') }}</option>
          <option value="failed">{{ $t('common.failed') }}</option>
          <option value="expired">{{ $t('gatewayOrders.expired') }}</option>
          <option value="cancelled">{{ $t('common.cancelled') }}</option>
        </select>
        <select v-model="df.callback_status" style="max-width:140px" @change="dSearch">
          <option value="">{{ $t('gatewayOrders.allCallback') }}</option>
          <option value="pending">{{ $t('gatewayOrders.cbPending') }}</option>
          <option value="success">{{ $t('gatewayOrders.cbSuccess') }}</option>
          <option value="failed">{{ $t('gatewayOrders.cbFailed') }}</option>
        </select>
        <select v-model="df.is_test" style="max-width:130px" @change="dSearch">
          <option value="">{{ $t('gatewayOrders.allOrders') }}</option>
          <option value="0">{{ $t('gatewayOrders.realOrder') }}</option>
          <option value="1">{{ $t('gatewayOrders.testOrder') }}</option>
        </select>
        <input v-model.trim="df.keyword" :placeholder="$t('gatewayOrders.keywordPlaceholder')" style="max-width:220px" @keyup.enter="dSearch" />
        <input type="date" v-model="df.date_from" style="max-width:150px" @change="dSearch" />
        <span style="color:#94a3b8">~</span>
        <input type="date" v-model="df.date_to" style="max-width:150px" @change="dSearch" />
        <button @click="dSearch">{{ $t('common.refresh') }}</button>
        <div class="quick-date-actions">
          <button v-for="item in quickDateItems" :key="item.key" type="button" @click="applyDepositQuickDate(item.key)">
            {{ item.label }}
          </button>
        </div>
        <LoadingButton class="export-btn" :loading="dExporting" @click="exportDepositCsv">{{ $t('gatewayOrders.exportCsv') }}</LoadingButton>
      </div>

      <div class="panel" style="overflow-x:auto">
        <table>
          <thead>
            <tr>
              <th>{{ $t('gatewayOrders.orderNo') }}</th>
              <th>{{ $t('gatewayOrders.merchant') }}</th>
              <th>{{ $t('common.amount') }}</th>
              <th>{{ $t('gatewayOrders.fee') }}</th>
              <th>{{ $t('gatewayOrders.netAmount') }}</th>
              <th>{{ $t('gatewayOrders.paymentMethod') }}</th>
              <th>{{ $t('gatewayOrders.provider') }}</th>
              <th>{{ $t('common.status') }}</th>
              <th>{{ $t('gatewayOrders.callback') }}</th>
              <th>{{ $t('common.createdAt') }}</th>
              <th>{{ $t('gatewayOrders.completedAt') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="dLoading"><td colspan="12" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!dList.length"><td colspan="12" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.noData') }}</td></tr>
            <tr v-for="o in dList" :key="o.id">
              <td>
                <code style="font-size:11px">{{ o.order_no }}</code>
                <span v-if="isTest(o.order_no, o.merchant_order_no)" style="margin-left:4px;font-size:10px;background:#fef9c3;color:#b45309;padding:1px 5px;border-radius:3px">{{ $t('gatewayOrders.testBadge') }}</span>
                <div style="font-size:10px;color:#94a3b8">{{ o.merchant_order_no || '' }}</div>
              </td>
              <td style="font-size:12px">{{ o.merchant_name }}</td>
              <td style="font-weight:600;white-space:nowrap">₱{{ Number(o.amount).toFixed(2) }}</td>
              <td style="font-size:12px;color:#dc2626;white-space:nowrap">{{ Number(o.fee_amount) > 0 ? '₱' + Number(o.fee_amount).toFixed(2) : '—' }}</td>
              <td style="font-weight:600;white-space:nowrap;color:#16a34a">₱{{ Number(o.net_amount || o.amount).toFixed(2) }}</td>
              <td style="font-size:12px">{{ o.payment_method || '—' }}</td>
              <td style="font-size:12px">{{ o.provider_code || '—' }}</td>
              <td><span class="status" :data-status="o.status">{{ o.status }}</span></td>
              <td><span class="status" :data-status="o.callback_status">{{ o.callback_status || '—' }}</span></td>
              <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtDate(o.created_at) }}</td>
              <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtDate(o.completed_at) }}</td>
              <td>
                <div class="row-actions">
                  <button style="font-size:12px;padding:3px 8px" @click="openDepositDetail(o.id)">{{ $t('common.detail') }}</button>
                  <button v-if="o.status === 'success'" class="danger-btn" style="font-size:12px;padding:3px 8px" @click="openReverse('deposit', o)">{{ $t('gatewayOrders.depositReverse') }}</button>
                  <button v-if="['success','failed','expired'].includes(o.status) && o.notify_url" style="font-size:12px;padding:3px 8px" @click="resendDepositCallback(o)">{{ $t('gatewayOrders.resendCallback') }}</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
      <div class="panel">
        <Pagination :page="dPage" :page-size="pageSize" :total="dTotal"
                    @update:page="dGoPage" @update:page-size="onPageSize" />
      </div>
    </template>

    <!-- ══════════════════════ 代付 Tab ══════════════════════ -->
    <template v-if="tab === 'payout'">
      <div class="stat-cards gateway-payout-stats">
        <div class="stat-card">
          <div class="stat-value" style="color:#d97706">{{ payoutStats.pending ?? '—' }}</div>
          <div class="stat-label">{{ $t('common.pending') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#2563eb">{{ payoutStats.running ?? '—' }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.processing') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#7c3aed">{{ payoutStats.manual ?? '—' }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.manual') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#dc2626">{{ payoutStats.failed ?? '—' }}</div>
          <div class="stat-label">{{ $t('common.failed') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#16a34a">{{ payoutStats.today_count ?? '—' }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.todayCount') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value" style="color:#16a34a;font-size:18px">{{ payoutStats.today_amount != null ? Number(payoutStats.today_amount).toLocaleString() : '—' }}</div>
          <div class="stat-label">{{ $t('gatewayOrders.todayAmount') }}</div>
        </div>
      </div>

      <div v-if="payoutStats.range" class="range-summary">
        <span class="rs-label">{{ pf.date_from || pf.date_to ? $t('gatewayOrders.rangeSummary') : $t('gatewayOrders.allSummary') }}<template v-if="pf.date_from || pf.date_to">（{{ pf.date_from || '…' }} ~ {{ pf.date_to || '…' }}）</template>：</span>
        <span class="rs-item">{{ $t('gatewayOrders.rsSuccess') }} <b>{{ payoutStats.range.success_count || 0 }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsAmount') }} <b style="color:#16a34a">₱{{ money(payoutStats.range.success_amount) }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsFee') }} <b style="color:#e11d48">₱{{ money(payoutStats.range.fee) }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsFailed') }} <b>{{ payoutStats.range.failed_count || 0 }}</b></span>
        <span class="rs-item">{{ $t('gatewayOrders.rsTotal') }} <b>{{ payoutStats.range.count || 0 }}</b></span>
      </div>

      <div class="panel table-toolbar">
        <select v-model="pf.merchant_id" style="max-width:180px" @change="pSearch">
          <option value="">{{ $t('gatewayOrders.allMerchants') }}</option>
          <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
        </select>
        <select v-model="pf.status" style="max-width:140px" @change="pSearch">
          <option value="">{{ $t('common.allStatus') }}</option>
          <option value="pending">{{ $t('common.pending') }}</option>
          <option value="running">{{ $t('gatewayOrders.processing') }}</option>
          <option value="submitted">{{ $t('gatewayOrders.submitted') }}</option>
          <option value="manual">{{ $t('gatewayOrders.manual') }}</option>
          <option value="success">{{ $t('common.success') }}</option>
          <option value="failed">{{ $t('common.failed') }}</option>
          <option value="cancelled">{{ $t('common.cancelled') }}</option>
        </select>
        <select v-model="pf.callback_status" style="max-width:140px" @change="pSearch">
          <option value="">{{ $t('gatewayOrders.allCallback') }}</option>
          <option value="pending">{{ $t('gatewayOrders.cbPending') }}</option>
          <option value="success">{{ $t('gatewayOrders.cbSuccess') }}</option>
          <option value="failed">{{ $t('gatewayOrders.cbFailed') }}</option>
        </select>
        <select v-model="pf.provider_code" style="max-width:130px" @change="pSearch">
          <option value="">{{ $t('gatewayOrders.allProviders') }}</option>
          <option value="pgpay">PGPay</option>
          <option value="beidou">{{ $t('gatewayOrders.beidou') }}</option>
          <option value="galaxy">{{ $t('gatewayOrders.galaxy') }}</option>
          <option value="starpay">StarPay</option>
        </select>
        <select v-model="pf.is_test" style="max-width:130px" @change="pSearch">
          <option value="">{{ $t('gatewayOrders.allOrders') }}</option>
          <option value="0">{{ $t('gatewayOrders.realOrder') }}</option>
          <option value="1">{{ $t('gatewayOrders.testOrder') }}</option>
        </select>
        <input v-model.trim="pf.keyword" :placeholder="$t('gatewayOrders.keywordPlaceholder')" style="max-width:220px" @keyup.enter="pSearch" />
        <input v-model.trim="pf.payout_account_no" :placeholder="$t('gatewayOrders.payoutAccountPlaceholder')" style="max-width:180px" @keyup.enter="pSearch" />
        <input list="gpoAccountOptions" v-model.trim="gpoAccountInput" :placeholder="$t('gatewayOrders.gpoAccountPlaceholder')" style="max-width:200px" @change="onGpoAccountPick" @keyup.enter="onGpoAccountPick" />
        <datalist id="gpoAccountOptions">
          <option v-for="a in gpoAccounts" :key="a.id" :value="gpoAccountLabel(a)" />
        </datalist>
        <input type="date" v-model="pf.date_from" style="max-width:150px" @change="pSearch" />
        <span style="color:#94a3b8">~</span>
        <input type="date" v-model="pf.date_to" style="max-width:150px" @change="pSearch" />
        <button @click="pSearch">{{ $t('common.refresh') }}</button>
        <div class="quick-date-actions">
          <button v-for="item in quickDateItems" :key="item.key" type="button" @click="applyPayoutQuickDate(item.key)">
            {{ item.label }}
          </button>
        </div>
        <LoadingButton class="export-btn" :loading="pExporting" @click="exportPayoutCsv">{{ $t('gatewayOrders.exportCsv') }}</LoadingButton>
      </div>

      <div class="panel" style="overflow-x:auto">
        <table>
          <thead>
            <tr>
              <th>{{ $t('gatewayOrders.orderNo') }}</th>
              <th>{{ $t('gatewayOrders.merchant') }}</th>
              <th>{{ $t('common.amount') }}</th>
              <th>{{ $t('gatewayOrders.paymentMethod') }}</th>
              <th>{{ $t('gatewayOrders.payoutAccount') }}</th>
              <th>{{ $t('gatewayOrders.provider') }}</th>
              <th>{{ $t('common.status') }}</th>
              <th>{{ $t('gatewayOrders.callback') }}</th>
              <th>{{ $t('gatewayOrders.providerOrderNo') }}</th>
              <th>{{ $t('common.createdAt') }}</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="pLoading"><td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.loading') }}</td></tr>
            <tr v-else-if="!pList.length"><td colspan="11" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.noData') }}</td></tr>
            <tr v-for="task in pList" :key="task.id">
              <td>
                <code style="font-size:11px">{{ task.task_no }}</code>
                <span v-if="isTest(task.task_no, task.merchant_order_no)" style="margin-left:4px;font-size:10px;background:#fef9c3;color:#b45309;padding:1px 5px;border-radius:3px">{{ $t('gatewayOrders.testBadge') }}</span>
                <div style="font-size:10px;color:#94a3b8">{{ task.merchant_order_no || '' }}</div>
              </td>
              <td style="font-size:12px">
                <div>{{ task.merchant_name }}</div>
                <div style="color:#94a3b8;font-size:11px">{{ task.merchant_code }}</div>
              </td>
              <td style="font-weight:600;white-space:nowrap">
                {{ task.currency }} {{ Number(task.amount).toLocaleString() }}
                <div v-if="Number(task.fee) > 0" style="font-size:10px;color:#94a3b8;font-weight:400">{{ $t('gatewayOrders.fee') }} {{ task.currency }} {{ Number(task.fee).toFixed(2) }}</div>
              </td>
              <td style="font-size:12px">{{ task.payment_method || '—' }}</td>
              <td style="font-size:12px">
                <div style="font-family:monospace">{{ task.payout_account_no || '—' }}</div>
                <div style="color:#64748b;font-size:11px">{{ task.payout_account_name || '' }}</div>
              </td>
              <td style="font-size:12px">{{ task.provider_code || '—' }}</td>
              <td>
                <span class="status" :data-status="task.status">{{ payoutStatusLabel(task.status) }}</span>
              </td>
              <td><span class="status" :data-status="task.callback_status">{{ task.callback_status || '—' }}</span></td>
              <td style="font-size:11px;font-family:monospace;max-width:120px;word-break:break-all">{{ task.provider_order_id || '—' }}</td>
              <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtDate(task.created_at) }}</td>
              <td>
                <div class="row-actions">
                  <button style="font-size:12px;padding:3px 8px" @click="openPayoutDetail(task.id)">{{ $t('common.detail') }}</button>
                  <button v-if="task.status === 'success' && task.provider_code === 'gpo'" style="font-size:12px;padding:3px 8px" @click="showPayoutReceipt(task)">{{ $t('gatewayOrders.receipt') }}</button>
                  <button v-if="['pending','running','manual'].includes(task.status)" class="success-btn" style="font-size:12px;padding:3px 8px" @click="openRemark(task, 'complete')">{{ $t('gatewayOrders.forceSuccess') }}</button>
                  <button v-if="['pending','running','manual'].includes(task.status)" class="danger-btn" style="font-size:12px;padding:3px 8px" @click="openRemark(task, 'cancel')">{{ $t('gatewayOrders.forceCancel') }}</button>
                  <button v-if="['pending','manual'].includes(task.status)" class="primary" style="font-size:12px;padding:3px 8px" @click="openExecute(task)">{{ $t('gatewayOrders.execute') }}</button>
                  <button v-if="task.status === 'success'" class="danger-btn" style="font-size:12px;padding:3px 8px" @click="openReverse('payout', task)">{{ $t('gatewayOrders.payoutReverse') }}</button>
                  <button v-if="['success','failed','cancelled'].includes(task.status) && task.notify_url" style="font-size:12px;padding:3px 8px" @click="retryPayoutCallback(task)">{{ $t('gatewayOrders.retryCallback') }}</button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
      <div class="panel">
        <Pagination :page="pPage" :page-size="pageSize" :total="pTotal"
                    @update:page="pGoPage" @update:page-size="onPageSize" />
      </div>
    </template>

    <!-- ══════════════════════ 测试 Tab ══════════════════════ -->
    <template v-if="tab === 'test'">
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:16px;align-items:start">

        <!-- 代收测试 -->
        <div class="panel" style="overflow-x:auto">
          <div style="font-weight:600;font-size:14px;padding:8px 0 10px;border-bottom:1px solid #e2e8f0;margin-bottom:10px">
            {{ $t('gatewayOrders.depositTestTitle') }}
            <button style="float:right;font-size:12px;padding:3px 8px" @click="loadTestDeposit">{{ $t('common.refresh') }}</button>
          </div>
          <table>
            <thead>
              <tr>
                <th>{{ $t('gatewayOrders.orderNo') }}</th>
                <th>{{ $t('common.amount') }}</th>
                <th>{{ $t('gatewayOrders.paymentMethod') }}</th>
                <th>{{ $t('gatewayOrders.channel') }}</th>
                <th>{{ $t('common.status') }}</th>
                <th>{{ $t('common.createdAt') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="!tdList.length"><td colspan="6" style="text-align:center;color:#94a3b8;padding:20px">{{ $t('gatewayOrders.noTestDeposit') }}</td></tr>
              <tr v-for="o in tdList" :key="o.id">
                <td><code style="font-size:10px">{{ o.order_no }}</code></td>
                <td style="font-weight:600">₱{{ Number(o.amount).toFixed(2) }}</td>
                <td style="font-size:12px">{{ o.payment_method || '—' }}</td>
                <td style="font-size:12px">{{ o.provider_code || '—' }}</td>
                <td><span class="status" :data-status="o.status">{{ o.status }}</span></td>
                <td style="font-size:11px;color:#64748b">{{ fmtDate(o.created_at) }}</td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- 代付测试 -->
        <div class="panel" style="overflow-x:auto">
          <div style="font-weight:600;font-size:14px;padding:8px 0 10px;border-bottom:1px solid #e2e8f0;margin-bottom:10px">
            {{ $t('gatewayOrders.payoutTestTitle') }}
            <button style="float:right;font-size:12px;padding:3px 8px" @click="loadTestPayout">{{ $t('common.refresh') }}</button>
          </div>
          <table>
            <thead>
              <tr>
                <th>{{ $t('gatewayOrders.orderNo') }}</th>
                <th>{{ $t('common.amount') }}</th>
                <th>{{ $t('gatewayOrders.payoutAccount') }}</th>
                <th>{{ $t('gatewayOrders.channel') }}</th>
                <th>{{ $t('common.status') }}</th>
                <th>{{ $t('common.createdAt') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-if="!tpList.length"><td colspan="6" style="text-align:center;color:#94a3b8;padding:20px">{{ $t('gatewayOrders.noTestPayout') }}</td></tr>
              <tr v-for="t in tpList" :key="t.id">
                <td><code style="font-size:10px">{{ t.task_no }}</code></td>
                <td style="font-weight:600">₱{{ Number(t.amount).toLocaleString() }}</td>
                <td style="font-size:11px;font-family:monospace">{{ t.payout_account_no || '—' }}</td>
                <td style="font-size:12px">{{ t.provider_code || '—' }}</td>
                <td><span class="status" :data-status="t.status">{{ payoutStatusLabel(t.status) }}</span></td>
                <td style="font-size:11px;color:#64748b">{{ fmtDate(t.created_at) }}</td>
              </tr>
            </tbody>
          </table>
        </div>

      </div>
    </template>

  </div>

  <!-- ── 代收详情 Modal ──────────────────────────────────────────────────────── -->
  <div v-if="depositDetail" class="modal-overlay" @click.self="depositDetail = null">
    <div class="modal" style="width:min(680px,96vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('gatewayOrders.depositDetailTitle') }} <span style="font-size:13px;color:#64748b;font-weight:400">{{ depositDetail.order_no }}</span></h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;font-size:13px;margin-bottom:16px">
        <div><span style="color:#64748b">{{ $t('gatewayOrders.platformOrderNo') }}：</span><code>{{ depositDetail.order_no }}</code></div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.merchantOrderNo') }}：</span><code>{{ depositDetail.merchant_order_no || '—' }}</code></div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.merchant') }}：</span>{{ depositDetail.merchant_name }}</div>
        <div><span style="color:#64748b">{{ $t('common.status') }}：</span><span class="status" :data-status="depositDetail.status">{{ depositDetail.status }}</span></div>
        <div><span style="color:#64748b">{{ $t('common.amount') }}：</span><strong>₱{{ Number(depositDetail.amount).toFixed(2) }}</strong></div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.fee') }}：</span>₱{{ Number(depositDetail.fee_amount || 0).toFixed(2) }}</div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.received') }}：</span>₱{{ Number(depositDetail.net_amount || 0).toFixed(2) }}</div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.paymentMethod') }}：</span>{{ depositDetail.payment_method || '—' }}</div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.provider') }}：</span>{{ depositDetail.provider_code || '—' }}</div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.providerOrderNo') }}：</span><code style="font-size:11px">{{ depositDetail.provider_order_id || '—' }}</code></div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.payer') }}：</span>{{ depositDetail.payer_name || '—' }}</div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.callbackStatus') }}：</span><span class="status" :data-status="depositDetail.callback_status">{{ depositDetail.callback_status || '—' }}</span></div>
        <div><span style="color:#64748b">{{ $t('common.createdAt') }}：</span>{{ fmtDate(depositDetail.created_at) }}</div>
        <div><span style="color:#64748b">{{ $t('gatewayOrders.completedAt') }}：</span>{{ fmtDate(depositDetail.completed_at) }}</div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('gatewayOrders.payUrl') }}：</span><a v-if="depositDetail.pay_url" :href="depositDetail.pay_url" target="_blank" style="font-size:11px;word-break:break-all">{{ depositDetail.pay_url }}</a><span v-else>—</span></div>
      </div>
      <div class="modal-footer">
        <button @click="depositDetail = null">{{ $t('common.close') }}</button>
        <button v-if="depositDetail.status === 'success'" class="danger-btn" @click="openReverse('deposit', depositDetail)">{{ $t('gatewayOrders.reverseToFailed') }}</button>
        <button v-if="['success','failed','expired'].includes(depositDetail.status) && depositDetail.notify_url" @click="resendDepositCallback(depositDetail)">{{ $t('gatewayOrders.resendCallback') }}</button>
      </div>
    </div>
  </div>

  <!-- ── 代付详情 Modal ──────────────────────────────────────────────────────── -->
  <div v-if="payoutDetailModal.show" class="modal-overlay" @click.self="payoutDetailModal.show = false">
    <div class="modal" style="width:min(820px,96vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('gatewayOrders.payoutDetailTitle') }} <span style="font-size:14px;color:#64748b;font-weight:400">{{ payoutDetailModal.task?.task_no }}</span></h3>
      <div v-if="payoutDetailModal.loading" style="text-align:center;padding:32px;color:#94a3b8">{{ $t('common.loading') }}</div>
      <template v-else-if="payoutDetailModal.task">
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;font-size:13px;margin-bottom:16px">
          <div><span style="color:#64748b">{{ $t('gatewayOrders.orderNo') }}：</span><code>{{ payoutDetailModal.task.task_no }}</code></div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.merchantOrderNo') }}：</span><code>{{ payoutDetailModal.task.merchant_order_no || '—' }}</code></div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.merchant') }}：</span>{{ payoutDetailModal.task.merchant_name }}</div>
          <div><span style="color:#64748b">{{ $t('common.status') }}：</span><span class="status" :data-status="payoutDetailModal.task.status">{{ payoutStatusLabel(payoutDetailModal.task.status) }}</span></div>
          <div><span style="color:#64748b">{{ $t('common.amount') }}：</span><strong>{{ payoutDetailModal.task.currency }} {{ Number(payoutDetailModal.task.amount || 0).toLocaleString() }}</strong></div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.paymentMethod') }}：</span>{{ payoutDetailModal.task.payment_method || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.payoutAccount') }}：</span><code>{{ payoutDetailModal.task.payout_account_no || '—' }}</code></div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.payoutName') }}：</span>{{ payoutDetailModal.task.payout_account_name || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.provider') }}：</span>{{ payoutDetailModal.task.provider_code || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('gatewayOrders.providerOrderNo') }}：</span><code style="font-size:11px;word-break:break-all">{{ payoutDetailModal.task.provider_order_id || '—' }}</code></div>
          <div><span style="color:#64748b">{{ $t('common.remark') }}：</span>{{ payoutDetailModal.task.remark || '—' }}</div>
          <div><span style="color:#64748b">{{ $t('common.createdAt') }}：</span>{{ fmtDate(payoutDetailModal.task.created_at) }}</div>
        </div>
        <h4 style="margin:0 0 8px;font-size:14px">{{ $t('gatewayOrders.operationLog') }}</h4>
        <table style="font-size:12px">
          <thead><tr><th>{{ $t('gatewayOrders.logAction') }}</th><th>{{ $t('gatewayOrders.logMessage') }}</th><th>{{ $t('gatewayOrders.logActor') }}</th><th>{{ $t('common.time') }}</th></tr></thead>
          <tbody>
            <tr v-if="!payoutDetailModal.task.task_logs?.length"><td colspan="4" style="text-align:center;color:#94a3b8;padding:16px">{{ $t('gatewayOrders.noLog') }}</td></tr>
            <tr v-for="log in payoutDetailModal.task.task_logs" :key="log.id">
              <td><code>{{ log.action }}</code></td>
              <td style="max-width:260px;white-space:normal;word-break:break-all">{{ log.message || '—' }}</td>
              <td style="white-space:nowrap">{{ log.actor_type || '—' }}{{ log.actor_id ? ' #' + log.actor_id : '' }}</td>
              <td style="white-space:nowrap;color:#64748b">{{ fmtDate(log.created_at) }}</td>
            </tr>
          </tbody>
        </table>
        <div class="modal-footer" style="margin-top:16px">
          <button @click="payoutDetailModal.show = false">{{ $t('common.close') }}</button>
          <button v-if="payoutDetailModal.task.provider_code === 'gpo' && payoutDetailModal.task.gpo_receipt_json" @click="showPayoutReceipt(payoutDetailModal.task)">{{ $t('gatewayOrders.receipt') }}</button>
          <button v-if="payoutDetailModal.task.status === 'success'" class="danger-btn" @click="openReverse('payout', payoutDetailModal.task)">{{ $t('gatewayOrders.payoutReverseToFailed') }}</button>
          <button v-if="['pending','running','manual'].includes(payoutDetailModal.task.status)" class="success-btn" @click="openRemarkFromDetail('complete')">{{ $t('gatewayOrders.forceSuccess') }}</button>
          <button v-if="['pending','running','manual'].includes(payoutDetailModal.task.status)" class="danger-btn" @click="openRemarkFromDetail('cancel')">{{ $t('gatewayOrders.forceCancel') }}</button>
          <button v-if="['pending','manual'].includes(payoutDetailModal.task.status)" class="primary" @click="openExecuteFromDetail">{{ $t('gatewayOrders.execute') }}</button>
          <button v-if="['success','failed','cancelled'].includes(payoutDetailModal.task.status) && payoutDetailModal.task.notify_url" @click="retryPayoutCallbackFromDetail(payoutDetailModal.task)">{{ $t('gatewayOrders.resendCallback') }}</button>
        </div>
      </template>
    </div>
  </div>

  <!-- ── 备注/操作确认 Modal ─────────────────────────────────────────────────── -->
  <div v-if="remarkModal.show" class="modal-overlay" @click.self="remarkModal.show = false">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ remarkModal.title }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('gatewayOrders.orderNo') }}：<strong>{{ remarkModal.task?.task_no }}</strong></div>
        <div>{{ $t('common.amount') }}：<strong>{{ remarkModal.task?.currency }} {{ Number(remarkModal.task?.amount || 0).toLocaleString() }}</strong></div>
        <div>{{ $t('common.status') }}：<span class="status" :data-status="remarkModal.task?.status">{{ payoutStatusLabel(remarkModal.task?.status) }}</span></div>
      </div>
      <label>{{ $t('gatewayOrders.remarkOptional') }}
        <textarea v-model="remarkModal.remark" rows="3" :placeholder="$t('gatewayOrders.remarkPlaceholder')" style="width:100%;box-sizing:border-box;resize:vertical"></textarea>
      </label>
      <div v-if="remarkModal.error" style="color:#dc2626;font-size:13px;margin-top:6px">{{ remarkModal.error }}</div>
      <div class="modal-footer" style="padding:0;margin-top:12px">
        <button :disabled="remarkModal.saving" @click="remarkModal.show = false">{{ $t('common.cancel') }}</button>
        <button class="primary" :disabled="remarkModal.saving" @click="submitRemark">{{ remarkModal.saving ? $t('gatewayOrders.processingEllipsis') : $t('common.confirm') }}</button>
      </div>
    </div>
  </div>

  <!-- ── 渠道执行 Modal ──────────────────────────────────────────────────────── -->
  <div v-if="execModal.show" class="modal-overlay" @click.self="execModal.show = false">
    <div class="modal" style="width:min(480px,92vw)">
      <h3>{{ $t('gatewayOrders.execute') }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('gatewayOrders.orderNo') }}：<strong>{{ execModal.task?.task_no }}</strong></div>
        <div>{{ $t('common.amount') }}：<strong>{{ execModal.task?.currency }} {{ Number(execModal.task?.amount || 0).toLocaleString() }}</strong></div>
        <div>{{ $t('gatewayOrders.payoutAccount') }}：<code>{{ execModal.task?.payout_account_no }}</code></div>
      </div>
      <div style="display:grid;gap:12px">
        <label>{{ $t('gatewayOrders.selectProvider') }}
          <select v-model="execModal.provider" @change="execModal.credential_id = ''">
            <option value="">{{ $t('gatewayOrders.selectProviderOption') }}</option>
            <option value="pgpay">PGPay</option>
            <option value="beidou">{{ $t('gatewayOrders.providerBeidouFull') }}</option>
            <option value="galaxy">{{ $t('gatewayOrders.providerGalaxyFull') }}</option>
          </select>
        </label>
        <label v-if="execModal.provider">{{ $t('gatewayOrders.selectCredential') }}
          <select v-model="execModal.credential_id">
            <option value="">{{ $t('gatewayOrders.selectCredentialOption') }}</option>
            <option v-for="c in filteredCredentials" :key="c.id" :value="c.id">{{ c.label }} ({{ c.provider_name }})</option>
          </select>
        </label>
        <div v-if="filteredCredentials.length === 0 && execModal.provider" style="font-size:12px;color:#dc2626">{{ $t('gatewayOrders.noCredential') }}</div>
        <div v-if="execModal.error" style="color:#dc2626;font-size:13px">{{ execModal.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button :disabled="execModal.saving" @click="execModal.show = false">{{ $t('common.cancel') }}</button>
          <button class="primary" :disabled="execModal.saving || !execModal.provider || !execModal.credential_id" @click="submitExecute">{{ execModal.saving ? $t('gatewayOrders.executingEllipsis') : $t('gatewayOrders.executeAction') }}</button>
        </div>
      </div>
    </div>
  </div>

  <!-- 代付回执单 -->
  <div v-if="payoutReceiptModal && payoutReceipt" class="modal-overlay" @click.self="payoutReceiptModal = false">
      <PayoutReceipt :receipt="payoutReceipt" @close="payoutReceiptModal = false" />
    </div>

    <!-- 回冲 / 冲正（成功→失败 + 调整商户余额） -->
    <div v-if="reverseModal.show" class="modal-overlay" style="z-index:600" @click.self="reverseModal.show = false">
      <div class="modal" style="width:min(460px,92vw)">
        <h3>{{ reverseModal.kind === 'payout' ? $t('gatewayOrders.payoutReverseTitle') : $t('gatewayOrders.depositReverseTitle') }}</h3>
        <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 12px;display:grid;gap:4px">
          <div>{{ $t('gatewayOrders.orderNo') }}：<strong>{{ reverseModal.row?.task_no || reverseModal.row?.order_no }}</strong></div>
          <div v-if="reverseModal.kind === 'payout'" style="color:#dc2626">{{ $t('gatewayOrders.payoutReverseNotePre') }}<b>{{ $t('gatewayOrders.payoutReverseNoteBold') }}</b>{{ $t('gatewayOrders.payoutReverseNotePost') }}</div>
          <div v-else style="color:#dc2626">{{ $t('gatewayOrders.depositReverseNotePre') }}<b>{{ $t('gatewayOrders.depositReverseNoteBold') }}</b>{{ $t('gatewayOrders.depositReverseNotePost') }}</div>
        </div>
        <label style="display:block;font-size:13px;color:#475569;margin-bottom:6px">{{ $t('gatewayOrders.reverseRemarkLabel') }}</label>
        <textarea v-model="reverseModal.remark" rows="3" :placeholder="$t('gatewayOrders.reasonPlaceholder')" style="width:100%;box-sizing:border-box;resize:vertical"></textarea>
        <div v-if="reverseModal.error" style="color:#dc2626;font-size:13px;margin-top:6px">{{ reverseModal.error }}</div>
        <div class="modal-footer" style="margin-top:14px">
          <button :disabled="reverseModal.saving" @click="reverseModal.show = false">{{ $t('common.cancel') }}</button>
          <button class="danger-btn" :disabled="reverseModal.saving" @click="submitReverse">{{ reverseModal.saving ? $t('gatewayOrders.processingEllipsis') : (reverseModal.kind === 'payout' ? $t('gatewayOrders.confirmPayoutReverse') : $t('gatewayOrders.confirmDepositReverse')) }}</button>
        </div>
      </div>
    </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, watch } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute } from 'vue-router';
import { adminApi } from '../../../api/admin.js';
import { useToast } from '../../../toast.js';
import Pagination from '../../../components/Pagination.vue';
import LoadingButton from '../../../components/LoadingButton.vue';
import PayoutReceipt from '../../../components/PayoutReceipt.vue';

const route = useRoute();
const { t } = useI18n();
const { toast } = useToast();
const pageSize = ref(50);
function onPageSize(n) { pageSize.value = n; dPage.value = 1; pPage.value = 1; loadDeposit(); loadPayout(); }

const PAYOUT_STATUS_KEYS = { pending: 'common.pending', running: 'gatewayOrders.processing', submitted: 'gatewayOrders.submitted', manual: 'gatewayOrders.manual', success: 'common.success', failed: 'common.failed', cancelled: 'common.cancelled' };
function payoutStatusLabel(s) { return PAYOUT_STATUS_KEYS[s] ? t(PAYOUT_STATUS_KEYS[s]) : (s || ''); }
const quickDateItems = computed(() => [
  { key: 'today', label: t('payoutTasks.quickToday') },
  { key: 'yesterday', label: t('payoutTasks.quickYesterday') },
  { key: 'this_week', label: t('payoutTasks.quickThisWeek') },
  { key: 'last_week', label: t('payoutTasks.quickLastWeek') },
  { key: 'last_30_days', label: t('payoutTasks.quickLast30Days') },
]);

function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—'; }
function isTest(...nos) { return nos.some(n => String(n || '').toUpperCase().startsWith('TEST')); }
function manilaDateString(date = new Date()) {
  return date.toLocaleDateString('sv-SE', { timeZone: 'Asia/Manila' });
}
function manilaDateAtNoon(date = new Date()) {
  return new Date(`${manilaDateString(date)}T12:00:00+08:00`);
}
function shiftDays(date, days) {
  const next = new Date(date);
  next.setDate(next.getDate() + days);
  return next;
}
function quickDateRange(key) {
  const today = manilaDateAtNoon();
  const day = today.getDay() || 7;
  let from = today;
  let to = today;
  if (key === 'yesterday') {
    from = shiftDays(today, -1);
    to = from;
  } else if (key === 'this_week') {
    from = shiftDays(today, 1 - day);
  } else if (key === 'last_week') {
    from = shiftDays(today, 1 - day - 7);
    to = shiftDays(from, 6);
  } else if (key === 'last_30_days') {
    from = shiftDays(today, -29);
  }
  return { date_from: manilaDateString(from), date_to: manilaDateString(to) };
}

// ── Tab ───────────────────────────────────────────────────────────────────────
const tab = ref('deposit');
function switchTab(t) {
  tab.value = t;
  if (t === 'deposit' && !dList.value.length) { loadDeposit(); loadDepositStats(); }
  if (t === 'payout'  && !pList.value.length) { loadPayout();  loadPayoutStats(); }
  if (t === 'test') { loadTestDeposit(); loadTestPayout(); }
}

// ── Shared ────────────────────────────────────────────────────────────────────
const merchants   = ref([]);
const credentials = ref([]);

async function loadMerchants() {
  try { const d = await adminApi.merchants({ page_size: 200 }); merchants.value = d.list || []; } catch {}
}
async function loadCredentials() {
  try { const d = await adminApi.getGatewayCredentials(); credentials.value = Array.isArray(d) ? d : (d?.list || []); } catch {}
}

// 出款账号（GPO 协议账号）快速搜索并选择
const gpoAccounts = ref([]);
const gpoAccountInput = ref('');
function gpoAccountLabel(a) {
  const code = a.gpo_code || '';
  const mob  = a.mobile_no || '';
  return code && mob ? `${code} / ${mob}` : (code || mob || String(a.id));
}
async function loadGpoAccounts() {
  try { const d = await adminApi.getProtocolAccounts({ page_size: 500 }); gpoAccounts.value = d.list || d.rows || (Array.isArray(d) ? d : []); } catch {}
}
function onGpoAccountPick() {
  const v = gpoAccountInput.value.trim();
  if (!v) { pf.protocol_account_id = ''; pSearch(); return; }
  const match = gpoAccounts.value.find(a => gpoAccountLabel(a) === v)
             || gpoAccounts.value.find(a => String(a.gpo_code) === v || String(a.mobile_no) === v);
  pf.protocol_account_id = match ? match.id : '';
  pSearch();
}

// 回冲 / 冲正（成功→失败 + 调整商户余额）
const reverseModal = reactive({ show: false, kind: 'payout', row: null, remark: '', saving: false, error: '' });
function openReverse(kind, row) {
  // Close any open detail modal so two full-screen overlays don't stack
  // (which made the reverse dialog appear unclickable).
  payoutDetailModal.show = false;
  depositDetail.value = null;
  Object.assign(reverseModal, { show: true, kind, row, remark: '', saving: false, error: '' });
}
async function submitReverse() {
  reverseModal.saving = true; reverseModal.error = '';
  try {
    const body = { remark: reverseModal.remark };
    if (reverseModal.kind === 'payout') {
      await adminApi.reversePayoutTask(reverseModal.row.id, body);
      toast(t('gatewayOrders.toastReversed'), 'success');
    } else {
      await adminApi.reverseDepositOrder(reverseModal.row.id, body);
      toast(t('gatewayOrders.toastDepositReversed'), 'success');
    }
    reverseModal.show = false;
    payoutDetailModal.show = false;
    depositDetail.value = null;
    await Promise.all([loadPayout(), loadDeposit(), loadPayoutStats(), loadDepositStats()]);
  } catch (e) {
    reverseModal.error = e.message;
  } finally {
    reverseModal.saving = false;
  }
}

// 代付回执单（与底层订单同一个 PayoutReceipt 组件，数据取自 task.gpo_receipt_json）
const payoutReceiptModal = ref(false);
const payoutReceipt = ref(null);
async function showPayoutReceipt(task) {
  // Prefer the MATCHED underlying order's raw_json (full receipt fields, same
  // source as 底层订单's 回执单); fall back to the task's gpo_receipt_json.
  let raw = null;
  try {
    const d = await adminApi.getGatewayPayoutTask(task.id);
    raw = d?.gpo_order_raw || d?.gpo_receipt_json;
  } catch {}
  let obj = raw;
  try {
    if (typeof obj === 'string') obj = JSON.parse(obj || 'null');
    if (typeof obj === 'string') obj = JSON.parse(obj); // tolerate double-encoded JSON
  } catch { obj = null; }
  // PayoutReceipt renders GPO order fields; require orderNo (same guard as TaskDetailView).
  if (!obj || !obj.orderNo) { toast(t('gatewayOrders.toastNoReceipt'), 'warning'); return; }
  payoutReceipt.value = obj;
  payoutReceiptModal.value = true;
}

// ── Deposit Tab ───────────────────────────────────────────────────────────────
const dList  = ref([]);
const dTotal = ref(0);
const dPage  = ref(1);
const dLoading = ref(false);
const dExporting = ref(false);
const depositStats  = reactive({ today_amount: 0, today_count: 0, pending: 0, processing: 0, failed: 0 });
const depositDetail = ref(null);
const df = reactive({ merchant_id: '', status: '', callback_status: '', is_test: '', keyword: '', date_from: '', date_to: '' });

async function loadDeposit() {
  dLoading.value = true;
  try {
    const q = { page: dPage.value, page_size: pageSize.value };  // include test orders (flagged inline)
    if (df.merchant_id) q.merchant_id = df.merchant_id;
    if (df.status)      q.status      = df.status;
    if (df.callback_status) q.callback_status = df.callback_status;
    if (df.is_test)     q.is_test     = df.is_test;
    if (df.keyword)     q.keyword     = df.keyword;
    if (df.date_from)   q.date_from   = df.date_from;
    if (df.date_to)     q.date_to     = df.date_to;
    const data = await adminApi.orders(q);
    dList.value  = data.list;
    dTotal.value = data.total;
  } catch (e) { toast(e.message, 'error'); }
  finally { dLoading.value = false; }
}
function money(v) { return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }); }

async function loadDepositStats() {
  try {
    const d = await adminApi.orderStats({ is_test: '0', date_from: df.date_from || '', date_to: df.date_to || '', merchant_id: df.merchant_id || '' });
    Object.assign(depositStats, d);
  } catch {}
}
function dSearch() { dPage.value = 1; loadDeposit(); loadDepositStats(); }
function dGoPage(p) { dPage.value = p; loadDeposit(); }
function applyDepositQuickDate(key) {
  Object.assign(df, quickDateRange(key));
  dSearch();
}
async function exportDepositCsv() {
  dExporting.value = true;
  try {
    const q = { all: 1 };
    if (df.merchant_id) q.merchant_id = df.merchant_id;
    if (df.status) q.status = df.status;
    if (df.callback_status) q.callback_status = df.callback_status;
    if (df.is_test) q.is_test = df.is_test;
    if (df.keyword) q.keyword = df.keyword;
    if (df.date_from) q.date_from = df.date_from;
    if (df.date_to) q.date_to = df.date_to;
    const data = await adminApi.orders(q);
    const rows = data.list || [];
    const cell = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`;
    const head = [t('gatewayOrders.orderNo'), t('gatewayOrders.merchant'), t('gatewayOrders.csvMerchantOrderNo'), t('common.amount'), t('gatewayOrders.fee'), t('gatewayOrders.netAmount'), t('gatewayOrders.paymentMethod'), t('gatewayOrders.provider'), t('common.status'), t('gatewayOrders.callback'), t('common.createdAt'), t('gatewayOrders.completedAt')];
    const lines = [head.map(cell).join(',')];
    for (const o of rows) {
      lines.push([o.order_no, o.merchant_name, o.merchant_order_no, o.amount, o.fee_amount, o.net_amount,
        o.payment_method, o.provider_code, o.status, o.callback_status, fmtDate(o.created_at), fmtDate(o.completed_at)].map(cell).join(','));
    }
    downloadCsv(lines, `deposit-orders-${new Date().toISOString().slice(0, 10)}.csv`);
    toast(t('gatewayOrders.exportedN', { n: rows.length }), 'success');
  } catch (e) { toast(e.message, 'error'); }
  finally { dExporting.value = false; }
}

async function openDepositDetail(id) {
  depositDetail.value = await adminApi.getOrder(id);
}

// ── Payout Tab ────────────────────────────────────────────────────────────────
const pList  = ref([]);
const pTotal = ref(0);
const pPage  = ref(1);
const pLoading = ref(false);
const pExporting = ref(false);
const payoutStats = ref({});
const pf = reactive({ merchant_id: '', status: '', callback_status: '', provider_code: '', is_test: '', keyword: '', payout_account_no: '', protocol_account_id: '', date_from: '', date_to: '' });

async function loadPayout() {
  pLoading.value = true;
  try {
    const q = { page: pPage.value, page_size: pageSize.value };  // include test orders (flagged inline)
    if (pf.merchant_id)   q.merchant_id   = pf.merchant_id;
    if (pf.status)        q.status        = pf.status;
    if (pf.callback_status) q.callback_status = pf.callback_status;
    if (pf.provider_code) q.provider_code = pf.provider_code;
    if (pf.is_test)       q.is_test       = pf.is_test;
    if (pf.keyword)       q.keyword       = pf.keyword;
    if (pf.payout_account_no) q.payout_account_no = pf.payout_account_no;
    if (pf.protocol_account_id) q.protocol_account_id = pf.protocol_account_id;
    if (pf.date_from)     q.date_from     = pf.date_from;
    if (pf.date_to)       q.date_to       = pf.date_to;
    const data = await adminApi.getGatewayPayoutTasks(q);
    pList.value  = data.list;
    pTotal.value = data.total;
  } catch (e) { toast(e.message, 'error'); }
  finally { pLoading.value = false; }
}
async function loadPayoutStats() {
  try {
    payoutStats.value = await adminApi.getGatewayPayoutStats({ is_test: '0', date_from: pf.date_from || '', date_to: pf.date_to || '', merchant_id: pf.merchant_id || '' });
  } catch {}
}
function pSearch() { pPage.value = 1; loadPayout(); loadPayoutStats(); }
function pGoPage(p) { pPage.value = p; loadPayout(); }
function applyPayoutQuickDate(key) {
  Object.assign(pf, quickDateRange(key));
  pSearch();
}
async function exportPayoutCsv() {
  pExporting.value = true;
  try {
    const q = { all: 1 };
    if (pf.merchant_id) q.merchant_id = pf.merchant_id;
    if (pf.status) q.status = pf.status;
    if (pf.callback_status) q.callback_status = pf.callback_status;
    if (pf.provider_code) q.provider_code = pf.provider_code;
    if (pf.is_test) q.is_test = pf.is_test;
    if (pf.keyword) q.keyword = pf.keyword;
    if (pf.payout_account_no) q.payout_account_no = pf.payout_account_no;
    if (pf.protocol_account_id) q.protocol_account_id = pf.protocol_account_id;
    if (pf.date_from) q.date_from = pf.date_from;
    if (pf.date_to) q.date_to = pf.date_to;
    const data = await adminApi.getGatewayPayoutTasks(q);
    const rows = data.list || [];
    const cell = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`;
    const head = [t('gatewayOrders.orderNo'), t('gatewayOrders.merchant'), t('gatewayOrders.csvMerchantCode'), t('gatewayOrders.csvMerchantOrderNo'), t('common.amount'), t('gatewayOrders.fee'), t('common.currency'), t('gatewayOrders.paymentMethod'), t('gatewayOrders.payoutAccount'), t('gatewayOrders.payoutName'), t('gatewayOrders.provider'), t('common.status'), t('gatewayOrders.callback'), t('gatewayOrders.providerOrderNo'), t('common.createdAt')];
    const lines = [head.map(cell).join(',')];
    for (const t of rows) {
      lines.push([t.task_no, t.merchant_name, t.merchant_code, t.merchant_order_no, t.amount, t.fee, t.currency,
        t.payment_method, t.payout_account_no, t.payout_account_name, t.provider_code, t.status, t.callback_status, t.provider_order_id, fmtDate(t.created_at)].map(cell).join(','));
    }
    downloadCsv(lines, `payout-orders-${new Date().toISOString().slice(0, 10)}.csv`);
    toast(t('gatewayOrders.exportedN', { n: rows.length }), 'success');
  } catch (e) { toast(e.message, 'error'); }
  finally { pExporting.value = false; }
}

function downloadCsv(lines, filename) {
  const blob = new Blob(['﻿' + lines.join('\n')], { type: 'text/csv;charset=utf-8' });
  const a = document.createElement('a');
  a.href = URL.createObjectURL(blob);
  a.download = filename;
  a.click();
  URL.revokeObjectURL(a.href);
}

// ── Test Tab ──────────────────────────────────────────────────────────────────
const tdList = ref([]);
const tpList = ref([]);

async function loadTestDeposit() {
  try { const d = await adminApi.orders({ is_test: '1', page_size: 50 }); tdList.value = d.list || []; } catch {}
}
async function loadTestPayout() {
  try { const d = await adminApi.getGatewayPayoutTasks({ is_test: '1', page_size: 50 }); tpList.value = d.list || []; } catch {}
}

// ── Payout Detail Modal ───────────────────────────────────────────────────────
const payoutDetailModal = reactive({ show: false, loading: false, task: null });

async function loadPayoutDetail(id) {
  payoutDetailModal.loading = true;
  try { payoutDetailModal.task = await adminApi.getGatewayPayoutTask(id); }
  catch (e) { toast(e.message, 'error'); payoutDetailModal.show = false; }
  finally { payoutDetailModal.loading = false; }
}
async function openPayoutDetail(id) {
  payoutDetailModal.show = true; payoutDetailModal.task = null; payoutDetailModal.loading = true;
  await loadPayoutDetail(id);
}

// ── Remark Modal ──────────────────────────────────────────────────────────────
const remarkModal = reactive({
  show: false, saving: false, error: '', task: null, action: '', remark: '',
  get title() {
    if (this.action === 'complete') return t('gatewayOrders.forceSuccessConfirm');
    if (this.action === 'cancel')   return t('gatewayOrders.forceCancelConfirm');
    return t('gatewayOrders.operationConfirm');
  },
});

function openRemark(task, action) {
  Object.assign(remarkModal, { show: true, saving: false, error: '', task, action, remark: '' });
}
function openRemarkFromDetail(action) { openRemark(payoutDetailModal.task, action); }

async function submitRemark() {
  remarkModal.saving = true; remarkModal.error = '';
  try {
    const id = remarkModal.task.id;
    const body = { remark: remarkModal.remark };
    if (remarkModal.action === 'complete') { await adminApi.forceCompleteTask(id, body); toast(t('gatewayOrders.toastForceSuccess'), 'success'); }
    else if (remarkModal.action === 'cancel')  { await adminApi.forceCancelTask(id, body);   toast(t('gatewayOrders.toastForceCancelled'), 'success'); }
    remarkModal.show = false;
    if (payoutDetailModal.show && payoutDetailModal.task?.id === id) await loadPayoutDetail(id);
    await loadPayout(); await loadPayoutStats();
  } catch (e) { remarkModal.error = e.message; }
  finally { remarkModal.saving = false; }
}

// ── Execute Modal ─────────────────────────────────────────────────────────────
const execModal = reactive({ show: false, saving: false, error: '', task: null, provider: '', credential_id: '' });

const filteredCredentials = computed(() => {
  if (!execModal.provider) return [];
  return credentials.value.filter(c => c.provider_code === execModal.provider && c.status === 'active');
});

function openExecute(task) {
  Object.assign(execModal, { show: true, saving: false, error: '', task, provider: '', credential_id: '' });
}
function openExecuteFromDetail() { openExecute(payoutDetailModal.task); }

async function submitExecute() {
  if (!execModal.provider || !execModal.credential_id) return;
  execModal.saving = true; execModal.error = '';
  try {
    const id = execModal.task.id;
    const cid = execModal.credential_id;
    if (execModal.provider === 'beidou')      await adminApi.executeBeidouTask(id, { credential_id: cid });
    else if (execModal.provider === 'galaxy') await adminApi.executeGalaxyTask(id, { credential_id: cid });
    else if (execModal.provider === 'pgpay')  await adminApi.executePgpayTask(id, { credential_id: cid });
    toast(t('gatewayOrders.toastExecuteTriggered'), 'success');
    execModal.show = false;
    if (payoutDetailModal.show && payoutDetailModal.task?.id === id) await loadPayoutDetail(id);
    await loadPayout(); await loadPayoutStats();
  } catch (e) { execModal.error = e.message; }
  finally { execModal.saving = false; }
}

async function retryPayoutCallback(task) {
  try { await adminApi.retryPayoutCallback(task.id); toast(t('gatewayOrders.toastCallbackResent'), 'success'); await loadPayout(); }
  catch (e) { toast(e.message, 'error'); }
}

async function retryPayoutCallbackFromDetail(task) {
  try { await adminApi.retryPayoutCallback(task.id); toast(t('gatewayOrders.toastCallbackResent'), 'success'); await loadPayout(); }
  catch (e) { toast(e.message, 'error'); }
}

async function resendDepositCallback(order) {
  try { await adminApi.resendDepositCallback(order.id); toast(t('gatewayOrders.toastCallbackResent'), 'success'); await loadDeposit(); }
  catch (e) { toast(e.message, 'error'); }
}

// ── Init ──────────────────────────────────────────────────────────────────────
// Honor ?tab=deposit|payout|test from the 订单管理 menu links (and react to switching).
function applyQueryTab() {
  const q = route.query.tab;
  const target = (q === 'payout' || q === 'test') ? q : 'deposit';
  if (tab.value !== target) switchTab(target);
}
watch(() => route.query.tab, applyQueryTab);

onMounted(() => {
  loadMerchants();
  loadCredentials();
  loadGpoAccounts();
  loadDeposit();
  loadDepositStats();
  loadPayoutStats();
  applyQueryTab();
});
</script>

<style scoped>
.range-summary { display: flex; flex-wrap: wrap; align-items: center; gap: 14px; margin: 0 0 12px; padding: 9px 14px; background: #f0f9ff; border: 1px solid #bae6fd; border-radius: 8px; font-size: 13px; }
.range-summary .rs-label { font-weight: 600; color: #0369a1; }
.range-summary .rs-item { color: #475569; }
.range-summary .rs-item b { color: #0f172a; }
.tab-bar {
  display: flex;
  gap: 4px;
  border-bottom: 2px solid #e2e8f0;
  margin-bottom: 16px;
}
.tab-btn {
  padding: 8px 20px;
  border: none;
  background: none;
  cursor: pointer;
  font-size: 14px;
  color: #64748b;
  border-bottom: 2px solid transparent;
  margin-bottom: -2px;
  position: relative;
}
.tab-btn.active {
  color: #1d4ed8;
  border-bottom-color: #1d4ed8;
  font-weight: 600;
}
.tab-badge {
  display: inline-block;
  background: #ef4444;
  color: #fff;
  border-radius: 10px;
  font-size: 11px;
  padding: 1px 6px;
  margin-left: 6px;
  font-weight: 600;
}
.success-btn { background:#16a34a; color:#fff; border:none; border-radius:4px; cursor:pointer; }
.success-btn:hover { background:#15803d; }
.danger-btn  { background:#dc2626; color:#fff; border:none; border-radius:4px; cursor:pointer; }
.danger-btn:hover  { background:#b91c1c; }
.quick-date-actions {
  display: flex;
  gap: 4px;
  flex-wrap: wrap;
}
.quick-date-actions button {
  padding: 5px 8px;
  font-size: 12px;
}
.gateway-payout-stats {
  grid-template-columns: repeat(auto-fit, minmax(112px, 1fr));
  gap: 8px;
}
.gateway-payout-stats .stat-card {
  min-height: 56px;
  padding: 10px 8px;
}
.gateway-payout-stats .stat-value {
  font-size: 20px;
}
.gateway-payout-stats .stat-label {
  margin-top: 5px;
  letter-spacing: 0;
  text-transform: none;
}
.export-btn {
  background:#16a34a;
  color:#fff;
  border-color:#16a34a;
}
.export-btn:hover { background:#15803d; border-color:#15803d; }
</style>
