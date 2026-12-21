<template>
  <div class="stack">

    <!-- ══ Balance + Summary Cards ══ -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.availableBalance') }}</div>
        <div class="stat-value" style="color:#16a34a">{{ fmtMoney(me?.available_balance) }} <span style="font-size:14px">{{ me?.currency }}</span></div>
      </div>
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.frozenBalance') }}</div>
        <div class="stat-value" style="color:#d97706">{{ fmtMoney(me?.frozen_balance) }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.ordersToday') }}</div>
        <div class="stat-value" style="color:#2563eb">{{ stats.ordersToday }}</div>
        <div style="font-size:12px;color:#94a3b8;margin-top:2px">{{ $t('dashboard.successRate') }}: {{ stats.depositSuccessRate }}%</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.pendingTopups') }}</div>
        <div class="stat-value" style="color:#7c3aed">{{ stats.pendingTopups }}</div>
      </div>
    </div>

    <!-- ══ Today Payout Stats ══ -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.payoutsToday') }}</div>
        <div class="stat-value">{{ stats.payoutsToday }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.payoutAmountToday') }}</div>
        <div class="stat-value" style="color:#1e40af">₱{{ fmtMoney(stats.payoutAmountToday) }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.payoutsSuccess') }}</div>
        <div class="stat-value" style="color:#16a34a">{{ stats.payoutsSuccess }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">{{ $t('dashboard.payoutsProcessing') }}</div>
        <div class="stat-value" style="color:#d97706">{{ stats.payoutsPending }}</div>
      </div>
    </div>

    <!-- ══ Recent Orders ══ -->
    <div class="panel">
      <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:12px">
        <h2 style="font-size:15px;font-weight:600">{{ $t('dashboard.recentOrders') }}</h2>
        <RouterLink to="/payment-orders" style="font-size:13px;color:#2563eb">{{ $t('common.viewAll') }} ›</RouterLink>
      </div>
      <div v-if="!recentOrders.length" style="color:#94a3b8;font-size:13px;padding:8px 0">{{ $t('dashboard.noOrders') }}</div>
      <table v-else style="width:100%;font-size:13px;border-collapse:collapse">
        <thead>
          <tr style="border-bottom:1px solid #e2e8f0">
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('dashboard.orderNo') }}</th>
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('dashboard.method') }}</th>
            <th style="text-align:right;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('common.amount') }}</th>
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('common.status') }}</th>
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('common.time') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="o in recentOrders" :key="o.id" style="border-bottom:1px solid #f1f5f9">
            <td style="padding:6px 8px;font-family:monospace;font-size:11px">{{ o.order_no }}</td>
            <td style="padding:6px 8px;font-size:12px">{{ o.payment_method || '—' }}</td>
            <td style="padding:6px 8px;text-align:right;font-weight:600">₱{{ fmtMoney(o.amount) }}</td>
            <td style="padding:6px 8px"><span :style="statusStyle(o.status)">{{ o.status }}</span></td>
            <td style="padding:6px 8px;color:#94a3b8;white-space:nowrap">{{ fmtTime(o.created_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- ══ Recent Payout Tasks ══ -->
    <div class="panel">
      <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:12px">
        <h2 style="font-size:15px;font-weight:600">{{ $t('nav.payoutTasks') }}</h2>
        <RouterLink to="/payout-tasks" style="font-size:13px;color:#2563eb">{{ $t('common.viewAll') }} ›</RouterLink>
      </div>
      <div v-if="!recentPayouts.length" style="color:#94a3b8;font-size:13px;padding:8px 0">{{ $t('common.noData') }}</div>
      <table v-else style="width:100%;font-size:13px;border-collapse:collapse">
        <thead>
          <tr style="border-bottom:1px solid #e2e8f0">
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('dashboard.taskNo') }}</th>
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('dashboard.account') }}</th>
            <th style="text-align:right;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('common.amount') }}</th>
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('common.status') }}</th>
            <th style="text-align:left;padding:6px 8px;color:#64748b;font-weight:500">{{ $t('common.time') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="p in recentPayouts" :key="p.task_no" style="border-bottom:1px solid #f1f5f9">
            <td style="padding:6px 8px;font-family:monospace;font-size:11px">{{ p.task_no }}</td>
            <td style="padding:6px 8px;font-size:12px">{{ p.payout_account_no }}</td>
            <td style="padding:6px 8px;text-align:right;font-weight:600">₱{{ fmtMoney(p.amount) }}</td>
            <td style="padding:6px 8px"><span :style="statusStyle(p.status)">{{ p.status }}</span></td>
            <td style="padding:6px 8px;color:#94a3b8;white-space:nowrap">{{ fmtTime(p.created_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- ══ Quick Links ══ -->
    <div class="panel" style="display:flex;gap:8px;flex-wrap:wrap">
      <RouterLink to="/topups"><button>{{ $t('dashboard.applyTopup') }}</button></RouterLink>
      <RouterLink to="/payment-orders"><button>{{ $t('nav.paymentOrders') }}</button></RouterLink>
      <RouterLink to="/payout-tasks"><button>{{ $t('nav.payoutTasks') }}</button></RouterLink>
      <RouterLink to="/api-settings"><button>{{ $t('nav.apiSettings') }}</button></RouterLink>
      <button @click="load" style="margin-left:auto">{{ $t('common.refresh') }}</button>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { RouterLink } from 'vue-router'
import { merchantApi } from '../../api/merchant.js'

const me = ref(null)
const recentOrders  = ref([])
const recentPayouts = ref([])
const stats = reactive({
  ordersToday: 0, depositSuccessRate: '0.0',
  pendingTopups: 0,
  payoutsToday: 0, payoutAmountToday: 0,
  payoutsSuccess: 0, payoutsPending: 0,
})

function fmtMoney(v) {
  return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

function fmtTime(v) {
  if (!v) return '—'
  return new Date(v).toLocaleString(undefined, { month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit' })
}

function statusStyle(status) {
  const colors = {
    success: 'color:#16a34a;font-weight:600',
    failed: 'color:#dc2626',
    pending: 'color:#d97706',
    processing: 'color:#2563eb',
    running: 'color:#2563eb',
    cancelled: 'color:#94a3b8',
    expired: 'color:#94a3b8',
  }
  return colors[status] || 'color:#475569'
}

async function load() {
  try {
    me.value = await merchantApi.me()

    const [topupsData, ordersData, payoutsData, allPayoutsData] = await Promise.all([
      merchantApi.topups({ status: 'pending', page_size: 1 }),
      merchantApi.orders({ page_size: 10 }),
      merchantApi.payoutTasks({ page_size: 10 }),
      merchantApi.payoutTasks({ page_size: 100 }),
    ])

    stats.pendingTopups = topupsData.total
    stats.ordersToday = ordersData.total

    recentOrders.value  = ordersData.list || []
    recentPayouts.value = payoutsData.list || []

    // Compute deposit success rate from recent orders
    const orders = ordersData.list || []
    const done = orders.filter(o => o.status === 'success' || o.status === 'failed' || o.status === 'expired')
    const ok   = orders.filter(o => o.status === 'success')
    stats.depositSuccessRate = done.length ? ((ok.length / done.length) * 100).toFixed(1) : '—'

    // Payout stats from all recent payouts
    const payouts = allPayoutsData.list || []
    stats.payoutsToday = allPayoutsData.total
    stats.payoutAmountToday = payouts.reduce((s, p) => s + Number(p.amount || 0), 0)
    stats.payoutsSuccess = payouts.filter(p => p.status === 'success').length
    stats.payoutsPending = payouts.filter(p => p.status === 'pending' || p.status === 'running').length
  } catch { /* non-fatal */ }
}

onMounted(load)
</script>
