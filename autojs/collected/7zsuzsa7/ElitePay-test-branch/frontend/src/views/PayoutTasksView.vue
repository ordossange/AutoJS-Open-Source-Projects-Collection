<template>
  <div class="stack">

    <!-- ══ Stats ══ -->
    <div class="stat-cards payout-task-stats">
      <div class="stat-card clickable" @click="filterByStatus('pending')"><div class="stat-value">{{ stats.pending }}</div><div class="stat-label">{{ $t('payoutTasks.pending') }}</div></div>
      <div class="stat-card clickable" @click="filterByStatus('running')"><div class="stat-value" style="color:#2563eb">{{ stats.running }}</div><div class="stat-label">{{ $t('payoutTasks.running') }}</div></div>
      <div class="stat-card clickable" @click="filterByStatus('submitted')"><div class="stat-value" style="color:#0f766e">{{ stats.submitted }}</div><div class="stat-label">{{ $t('payoutTasks.submitted') }}</div></div>
      <div class="stat-card clickable" @click="filterByStatus('manual')"><div class="stat-value" style="color:#d97706">{{ stats.manual }}</div><div class="stat-label">{{ $t('payoutTasks.manual') }}</div></div>
      <div class="stat-card clickable" @click="filterByStatus('cancelled')"><div class="stat-value" style="color:#64748b">{{ stats.cancelled }}</div><div class="stat-label">{{ $t('common.cancelled') }}</div></div>
      <div class="stat-card clickable" @click="filterByStatus('success', true)"><div class="stat-value" style="color:#16a34a">{{ stats.today_success }}</div><div class="stat-label">{{ $t('payoutTasks.todaySuccess') }}</div></div>
      <div class="stat-card clickable" @click="filterByStatus('failed', true)"><div class="stat-value" style="color:#dc2626">{{ stats.today_failed }}</div><div class="stat-label">{{ $t('payoutTasks.todayFailed') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#7c3aed">₱{{ formatVolume(stats.today_volume) }}</div><div class="stat-label">{{ $t('payoutTasks.todayVolume') }}</div></div>
      <div class="stat-card" v-if="stats.callback_failed > 0" style="cursor:pointer" @click="filterCallbackFailed">
        <div class="stat-value" style="color:#dc2626">{{ stats.callback_failed }}</div>
        <div class="stat-label">{{ $t('payoutTasks.callbackFailed') }}</div>
      </div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
      <button class="primary" @click="openCreate">{{ $t('payoutTasks.createTask') }}</button>
      <button @click="search">{{ $t('common.refresh') }}</button>
      <select v-model="filters.status" style="max-width:160px" @change="search">
        <option value="pending,manual,running,submitted">{{ $t('payoutTasks.pendingAndManual') }}</option>
        <option value="">{{ $t('common.all') }}</option>
        <option value="pending">{{ $t('payoutTasks.pending') }}</option>
        <option value="running">{{ $t('payoutTasks.running') }}</option>
        <option value="submitted">{{ $t('payoutTasks.submitted') }}</option>
        <option value="manual">{{ $t('payoutTasks.manual') }}</option>
        <option value="success">{{ $t('common.success') }}</option>
        <option value="failed">{{ $t('common.failed') }}</option>
        <option value="cancelled">{{ $t('common.cancelled') }}</option>
      </select>
      <select v-model="filters.merchant_id" style="max-width:150px" @change="search">
        <option value="">{{ $t('payoutTasks.allMerchants') }}</option>
        <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
      </select>
      <input v-model.trim="filters.keyword" :placeholder="$t('payoutTasks.searchPlaceholder')" style="max-width:200px" @keyup.enter="search" />
      <input type="date" v-model="filters.date_from" style="max-width:150px" @change="search" />
      <span style="color:#94a3b8">~</span>
      <input type="date" v-model="filters.date_to" style="max-width:150px" @change="search" />
      <button @click="search">{{ $t('common.search') }}</button>
      <div class="quick-date-actions">
        <button v-for="item in quickDateItems" :key="item.key" type="button" @click="applyQuickDate(item.key)">
          {{ item.label }}
        </button>
      </div>
      <LoadingButton class="export-btn" :loading="exporting" @click="exportCsv">{{ $t('payoutTasks.exportCsv') }}</LoadingButton>
      <span style="font-size:12px;color:#94a3b8;margin-left:auto">
        <span v-if="autoRefreshOn" style="color:#16a34a">{{ $t('payoutTasks.autoRefreshOn') }}</span>
        <button style="font-size:11px;padding:2px 6px;margin-left:6px" @click="toggleAutoRefresh">
          {{ autoRefreshOn ? $t('payoutTasks.pauseRefresh') : $t('payoutTasks.startRefresh') }}
        </button>
      </span>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('payoutTasks.platformOrderNo') }}</th>
            <th>{{ $t('payoutTasks.merchant') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('payoutTasks.mode') }}</th>
            <th>{{ $t('payoutTasks.accountNo') }}</th>
            <th>{{ $t('payoutTasks.accountName') }}</th>
            <th>{{ $t('common.amount') }}</th>
            <th>{{ $t('payoutTasks.gpoAccount') }}</th>
            <th>{{ $t('payoutTasks.region') }}</th>
            <th>{{ $t('payoutTasks.created') }}</th>
            <th>{{ $t('payoutTasks.finished') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!tasks.length">
            <td colspan="12" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('payoutTasks.noTasksFound') }}</td>
          </tr>
          <tr v-for="task in tasks" :key="task.id">
            <td>
              <a href="#" style="font-size:12px;font-weight:600" @click.prevent="openDetail(task.id)">
                {{ task.task_no }}
              </a>
            </td>
            <td style="font-size:12px">
              <div style="color:#1e293b">{{ task.merchant_name || '—' }}</div>
              <div style="color:#94a3b8;font-size:11px">{{ task.merchant_order_no || '' }}</div>
            </td>
            <td>
              <StatusBadge :status="task.status" />
              <div
                v-if="failureReason(task) && ['manual','failed','cancelled'].includes(task.status)"
                class="reason-preview"
                :title="failureReason(task)"
              >
                {{ failureReason(task) }}
              </div>
            </td>
            <td>
              <span v-if="task.binding_is_protocol"
                    style="font-size:11px;background:#dcfce7;color:#16a34a;padding:2px 6px;border-radius:4px;font-weight:600">
                {{ $t('payoutTasks.protocol') }}
              </span>
              <span v-else-if="task.protocol_account_id"
                    style="font-size:11px;background:#dbeafe;color:#2563eb;padding:2px 6px;border-radius:4px">
                {{ $t('payoutTasks.protocol') }}
              </span>
              <span v-else style="color:#94a3b8;font-size:12px">—</span>
            </td>
            <td>{{ task.payout_account_no }}</td>
            <td style="font-size:12px">{{ task.payout_account_name || '—' }}</td>
            <td style="font-weight:600">₱{{ money(task.amount) }}</td>
            <td style="font-size:12px;color:#64748b">{{ task.preferred_gpo_code || task.device_code || '—' }}</td>
            <td style="font-size:12px">
              <span v-if="task.receiver_region" class="badge badge-info">{{ task.receiver_region }}</span>
              <span v-else style="color:#94a3b8">—</span>
            </td>
            <td style="font-size:12px;color:#64748b">{{ formatTime(task.created_at) }}</td>
            <td style="font-size:12px;color:#64748b">{{ formatTime(task.finished_at) }}</td>
            <td>
              <div class="row-actions">
                <button style="font-size:12px;padding:3px 8px" @click="openDetail(task.id)">{{ $t('common.detail') }}</button>
                <button
                  v-if="['manual','pending'].includes(task.status)"
                  class="primary"
                  style="font-size:12px;padding:3px 8px"
                  @click="doAction(task, 'success')"
                >{{ $t('payoutTasks.actionSuccess') }}</button>
                <button
                  v-if="['manual','failed'].includes(task.status)"
                  style="font-size:12px;padding:3px 8px"
                  @click="doAction(task, 'pending')"
                >{{ $t('payoutTasks.actionRetry') }}</button>
                <button
                  v-if="!['success','cancelled'].includes(task.status)"
                  class="danger"
                  style="font-size:12px;padding:3px 8px"
                  @click="doAction(task, 'cancelled')"
                >{{ $t('payoutTasks.actionCancel') }}</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Pagination -->
    <div class="panel">
      <div class="pagination">
        <span style="color:#64748b;font-size:13px">{{ $t('common.totalCount', { n: pagination.total }) }}</span>
        <select v-model.number="pagination.page_size" @change="search">
          <option v-for="n in [20, 50, 100, 200]" :key="n" :value="n">{{ n }} {{ $t('common.perPage') }}</option>
        </select>
        <button :disabled="pagination.page <= 1" @click="goPage(pagination.page - 1)">‹ {{ $t('common.prev') }}</button>
        <span style="font-size:13px">{{ pagination.page }} / {{ totalPages }}</span>
        <button :disabled="pagination.page >= totalPages" @click="goPage(pagination.page + 1)">{{ $t('common.next') }} ›</button>
      </div>
    </div>

  </div>

  <!-- ══ Create Task Modal ══ -->
  <div v-if="createOpen" class="modal-overlay" @click.self="createOpen = false">
    <div class="modal" style="width:min(560px,92vw)">
      <h3>{{ $t('payoutTasks.createTitle') }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">
        <label style="grid-column:1/-1">{{ $t('payoutTasks.merchant') }}
          <select v-model="form.merchant_id">
            <option value="">{{ $t('payoutTasks.merchantOptional') }}</option>
            <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
          </select>
        </label>
        <label style="grid-column:1/-1">{{ $t('payoutTasks.merchantOrderNoOptional') }}
          <input v-model.trim="form.merchant_order_no" :placeholder="$t('payoutTasks.optionalPlaceholder')" />
        </label>
        <label>{{ $t('payoutTasks.accountNoRequired') }}
          <input v-model.trim="form.payout_account_no" />
        </label>
        <label>{{ $t('payoutTasks.accountNameLabel') }}
          <input v-model.trim="form.payout_account_name" />
        </label>
        <label>{{ $t('payoutTasks.bankLabel') }}
          <input v-model.trim="form.payout_bank_name" />
        </label>
        <label>{{ $t('payoutTasks.amountRequired') }}
          <input v-model.number="form.amount" type="number" min="0.01" step="0.01" />
        </label>
        <label>{{ $t('payoutTasks.priority') }}
          <input v-model.number="form.priority" type="number" min="1" max="999" :placeholder="$t('payoutTasks.priorityPlaceholder')" />
        </label>
        <label style="grid-column:1/-1">{{ $t('payoutTasks.remarkLabel') }}
          <input v-model.trim="form.remark" />
        </label>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="createOpen = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="saving" @click="createTask">{{ $t('common.create') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ Task Detail Modal ══ -->
  <div v-if="detailTask" class="modal-overlay" @click.self="detailTask = null">
    <div class="modal" style="width:min(500px,92vw);padding:24px">
      <div style="display:flex;align-items:center;justify-content:space-between;margin-bottom:16px">
        <h3 style="margin:0;font-size:15px">{{ $t('payoutTasks.taskDetail') }} <span style="font-size:13px;color:#64748b;font-weight:400">{{ detailTask.task_no }}</span></h3>
        <button style="border:none;background:none;font-size:14px;color:#64748b;cursor:pointer;padding:4px 8px;border-radius:4px" @click="detailTask = null">✕</button>
      </div>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px 20px">
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.taskNo') }}</span><code style="font-size:12px;background:#f1f5f9;padding:2px 6px;border-radius:3px">{{ detailTask.task_no }}</code></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('common.status') }}</span><StatusBadge :status="detailTask.status" /></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.account') }}</span><code style="font-size:12px;background:#f1f5f9;padding:2px 6px;border-radius:3px">{{ detailTask.payout_account_no }}</code></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.accountNameLabel') }}</span>{{ detailTask.payout_account_name || '—' }}</div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.amountRequired') }}</span><strong>₱{{ money(detailTask.amount) }}</strong></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.fee') }}</span>₱{{ money(detailTask.fee) }}</div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.paymentMethod') }}</span>{{ detailTask.payment_method || '—' }}</div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.region') }}</span><span v-if="detailTask.receiver_region" class="badge badge-info">{{ detailTask.receiver_region }}</span><span v-else>—</span></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.gpoAccount') }}</span>{{ detailTask.preferred_gpo_code || detailTask.protocol_gpo_code || '—' }}</div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.merchant') }}</span>{{ detailTask.merchant_name || detailTask.merchant_id || '—' }}</div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.merchantOrder') }}</span><span style="font-size:12px;color:#64748b">{{ detailTask.merchant_order_no || '—' }}</span></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.priority') }}</span>{{ detailTask.priority ?? '—' }}</div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.createdAt') }}</span><span style="font-size:12px;color:#64748b">{{ formatTimeFull(detailTask.created_at) }}</span></div>
        <div><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.finishedAt') }}</span><span style="font-size:12px;color:#64748b">{{ formatTimeFull(detailTask.finished_at) }}</span></div>
        <div v-if="taskRemark(detailTask)" style="grid-column:1/-1"><span style="display:block;font-size:11px;color:#94a3b8;margin-bottom:2px">{{ $t('payoutTasks.remarkLabel') }}</span>{{ taskRemark(detailTask) }}</div>
      </div>
      <div v-if="failureReason(detailTask)" class="reason-box">
        <div class="reason-title">{{ $t('payoutTasks.failureReasonTitle') }}</div>
        <div class="reason-text">{{ failureReason(detailTask) }}</div>
      </div>
    </div>
  </div>

  <!-- 强制取消：填写取消原因（回调给商户） -->
  <div v-if="cancelModal.show" class="modal-overlay" @click.self="cancelModal.show = false">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ $t('payoutTasks.actionCancel') }} — {{ cancelModal.task?.task_no }}</h3>
      <label style="display:block;margin:12px 0 6px;font-size:13px;color:#475569">{{ $t('payoutTasks.cancelRemarkPrompt') }}</label>
      <textarea v-model="cancelModal.remark" rows="3" :placeholder="$t('payoutTasks.cancelRemarkPlaceholder')" style="width:100%;box-sizing:border-box;resize:vertical"></textarea>
      <div class="modal-footer" style="margin-top:16px">
        <button :disabled="cancelModal.saving" @click="cancelModal.show = false">{{ $t('common.cancel') }}</button>
        <button class="primary" :disabled="cancelModal.saving" @click="submitCancel">{{ cancelModal.saving ? $t('payoutTasks.processing') : $t('common.confirm') }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, onUnmounted } from 'vue'
import { RouterLink, useRoute } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { api } from '../api'
import { adminApi } from '../api/admin.js'
import { useToast } from '../toast'
import StatusBadge from '../components/StatusBadge.vue'
import LoadingButton from '../components/LoadingButton.vue'

const { t } = useI18n()
const { toast } = useToast()

const tasks = ref([])
const merchants = ref([])
const saving = ref(false)
const createOpen = ref(false)
const detailTask = ref(null)

const filters = reactive({ status: 'pending,manual,running,submitted', keyword: '', merchant_id: '', callback_status: '', date_from: '', date_to: '' })
const exporting = ref(false)
const pagination = reactive({ page: 1, page_size: 20, total: 0 })
const totalPages = computed(() => Math.max(1, Math.ceil(pagination.total / pagination.page_size)))

const stats = reactive({ pending: 0, running: 0, submitted: 0, manual: 0, cancelled: 0, today_success: 0, today_failed: 0, today_volume: 0, callback_failed: 0 })
const quickDateItems = computed(() => [
  { key: 'today', label: t('payoutTasks.quickToday') },
  { key: 'yesterday', label: t('payoutTasks.quickYesterday') },
  { key: 'this_week', label: t('payoutTasks.quickThisWeek') },
  { key: 'last_week', label: t('payoutTasks.quickLastWeek') },
  { key: 'last_30_days', label: t('payoutTasks.quickLast30Days') },
])

// Auto-refresh
const autoRefreshOn = ref(true)
let autoRefreshTimer = null

function toggleAutoRefresh() {
  autoRefreshOn.value = !autoRefreshOn.value
  if (autoRefreshOn.value) startAutoRefresh()
  else stopAutoRefresh()
}

function startAutoRefresh() {
  stopAutoRefresh()
  autoRefreshTimer = setInterval(refresh, 15_000)
}

function stopAutoRefresh() {
  if (autoRefreshTimer) { clearInterval(autoRefreshTimer); autoRefreshTimer = null }
}

const formDefault = () => ({
  merchant_id: '', merchant_order_no: '',
  payout_account_no: '', payout_account_name: '',
  payout_bank_name: '', amount: null, priority: 100, remark: ''
})
const form = reactive(formDefault())

function filterCallbackFailed() {
  filters.status = ''
  filters.callback_status = 'failed'
  search()
}

function filterByStatus(s, todayOnly = false) {
  filters.status = s
  filters.callback_status = ''
  if (todayOnly) {
    const today = manilaDateString()
    filters.date_from = today
    filters.date_to = today
  } else {
    filters.date_from = ''; filters.date_to = ''
  }
  search()
}

function manilaDateString(date = new Date()) {
  return date.toLocaleDateString('sv-SE', { timeZone: 'Asia/Manila' })
}

function manilaDateAtNoon(date = new Date()) {
  return new Date(`${manilaDateString(date)}T12:00:00+08:00`)
}

function shiftDays(date, days) {
  const next = new Date(date)
  next.setDate(next.getDate() + days)
  return next
}

function applyQuickDate(key) {
  const today = manilaDateAtNoon()
  const day = today.getDay() || 7
  let from = today
  let to = today

  if (key === 'yesterday') {
    from = shiftDays(today, -1)
    to = from
  } else if (key === 'this_week') {
    from = shiftDays(today, 1 - day)
  } else if (key === 'last_week') {
    from = shiftDays(today, 1 - day - 7)
    to = shiftDays(from, 6)
  } else if (key === 'last_30_days') {
    from = shiftDays(today, -29)
  }

  filters.date_from = manilaDateString(from)
  filters.date_to = manilaDateString(to)
  search()
}

function buildParams(extra = {}) {
  const p = new URLSearchParams()
  p.append('channel', 'gpo') // this page is the GPO channel ops view
  if (filters.status) p.append('status', filters.status)
  if (filters.keyword) p.append('keyword', filters.keyword)
  if (filters.merchant_id) p.append('merchant_id', filters.merchant_id)
  if (filters.callback_status) p.append('callback_status', filters.callback_status)
  if (filters.date_from) p.append('date_from', filters.date_from)
  if (filters.date_to) p.append('date_to', filters.date_to)
  for (const [k, v] of Object.entries(extra)) p.append(k, v)
  return p
}

async function exportCsv() {
  exporting.value = true
  try {
    const data = await api(`/tasks?${buildParams({ all: '1' })}`)
    const rows = data.list || []
    const mode = (t2) => t2.binding_is_protocol || t2.protocol_account_id ? t('payoutTasks.protocol') : '—'
    const cell = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`
    const head = [t('payoutTasks.platformOrderNo'), t('payoutTasks.merchant'), t('payoutTasks.merchantOrderNoOptional'),
      t('common.status'), t('payoutTasks.mode'), t('payoutTasks.accountNo'), t('payoutTasks.accountName'),
      t('common.amount'), t('payoutTasks.gpoAccount'), t('payoutTasks.region'), t('payoutTasks.created'), t('payoutTasks.finished')]
    const lines = [head.map(cell).join(',')]
    for (const t2 of rows) {
      lines.push([t2.task_no, t2.merchant_name, t2.merchant_order_no, t2.status, mode(t2),
        t2.payout_account_no, t2.payout_account_name, t2.amount,
        t2.preferred_gpo_code || t2.device_code, t2.receiver_region,
        formatTime(t2.created_at), formatTime(t2.finished_at)].map(cell).join(','))
    }
    const blob = new Blob(['﻿' + lines.join('\n')], { type: 'text/csv;charset=utf-8' })
    const a = document.createElement('a')
    a.href = URL.createObjectURL(blob)
    a.download = `payout-tasks-${new Date().toISOString().slice(0, 10)}.csv`
    a.click()
    URL.revokeObjectURL(a.href)
    toast(t('payoutTasks.exportedN', { n: rows.length }), 'success')
  } catch (e) { toast(e.message, 'error') }
  finally { exporting.value = false }
}

function openCreate() {
  Object.assign(form, formDefault())
  createOpen.value = true
}

function formatTime(v) {
  if (!v) return '—'
  // Always Manila time, regardless of the viewer's browser timezone. Precise to
  // the second (创建时间/完成时间 列到秒).
  return new Date(v).toLocaleString('sv-SE', { timeZone: 'Asia/Manila', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit' })
}

function money(v) {
  return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

function formatTimeFull(v) {
  if (!v) return '—'
  return new Date(v).toLocaleString('sv-SE', { timeZone: 'Asia/Manila', year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit' })
}

function failureReason(task) {
  return task?.failure_reason || ''
}

function taskRemark(task) {
  if (!task) return ''
  if (task.remark) return task.remark
  return task.status === 'success' ? (task.result_message || '') : ''
}

async function openDetail(taskId) {
  try {
    const data = await adminApi.getGatewayPayoutTask(taskId)
    detailTask.value = data.task || data
  } catch (e) {
    toast(e.message, 'error')
  }
}

function search() {
  pagination.page = 1
  refresh()
}

async function refresh() {
  try {
    const params = buildParams({ page: pagination.page, page_size: pagination.page_size })
    const data = await api(`/tasks?${params}`)
    tasks.value = data.list || []
    pagination.total = data.total || 0

    loadTodayStats()
  } catch (err) {
    toast(err.message, 'error')
  }
}

async function loadTodayStats() {
  try {
    const s = await api('/tasks/stats?channel=gpo')
    Object.assign(stats, s)
  } catch { /* non-fatal */ }
}

function formatVolume(v) {
  const n = Number(v || 0)
  if (n >= 1_000_000) return (n / 1_000_000).toFixed(1) + 'M'
  if (n >= 1_000) return (n / 1_000).toFixed(1) + 'K'
  return n.toFixed(0)
}

function goPage(p) {
  pagination.page = p
  refresh()
}

async function loadMerchants() {
  try {
    const data = await adminApi.merchants({ page_size: 200, status: 'active' })
    merchants.value = data.list || []
  } catch { /* non-fatal */ }
}

async function createTask() {
  if (!form.payout_account_no) return toast(t('payoutTasks.accountNoRequiredMsg'), 'warning')
  if (!form.amount || form.amount <= 0) return toast(t('payoutTasks.amountRequiredMsg'), 'warning')
  saving.value = true
  try {
    const data = await api('/tasks', { method: 'POST', body: JSON.stringify(form) })
    toast(t('payoutTasks.taskCreated', { no: data.task_no }), 'success')
    createOpen.value = false
    await refresh()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    saving.value = false
  }
}

async function doAction(task, targetStatus) {
  const labels = {
    success: t('payoutTasks.actionSuccess'),
    pending: t('payoutTasks.actionRetry'),
    cancelled: t('payoutTasks.actionCancel')
  }
  // Cancel opens a modal to collect a reason (sent to the merchant via the
  // payout callback's result_message). Other actions keep the simple confirm.
  if (targetStatus === 'cancelled') {
    Object.assign(cancelModal, { show: true, task, remark: '', saving: false })
    return
  }
  if (!confirm(t('payoutTasks.confirmAction', { action: labels[targetStatus], no: task.task_no }))) return
  try {
    if (targetStatus === 'success') {
      await adminApi.forceCompleteTask(task.id, { remark: t('payoutTasks.actionSuccess') })
    } else {
      await adminApi.requeueTask(task.id, { remark: t('payoutTasks.actionRetry') })
    }
    toast(t('payoutTasks.actionDone'), 'success')
    await refresh()
  } catch (err) {
    toast(err.message, 'error')
  }
}

const cancelModal = reactive({ show: false, task: null, remark: '', saving: false })
async function submitCancel() {
  if (!cancelModal.task) return
  cancelModal.saving = true
  try {
    await adminApi.forceCancelTask(cancelModal.task.id, { remark: cancelModal.remark.trim() || t('payoutTasks.actionCancel') })
    toast(t('payoutTasks.actionDone'), 'success')
    cancelModal.show = false
    await refresh()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    cancelModal.saving = false
  }
}

onMounted(() => {
  // Honor ?status= deep-link (e.g. from the Dashboard stat cards).
  const qs = useRoute().query.status
  if (typeof qs === 'string') filters.status = qs
  Promise.all([refresh(), loadMerchants()])
  startAutoRefresh()
})

onUnmounted(() => stopAutoRefresh())

defineExpose({ refresh })
</script>

<style scoped>
.payout-task-stats {
  grid-template-columns: repeat(auto-fit, minmax(112px, 1fr));
  gap: 8px;
}

.payout-task-stats .stat-card {
  min-height: 56px;
  padding: 10px 8px;
}

.payout-task-stats .stat-value {
  font-size: 20px;
}

.payout-task-stats .stat-label {
  margin-top: 5px;
  letter-spacing: 0;
  text-transform: none;
}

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

.reason-preview {
  margin-top: 4px;
  max-width: 240px;
  color: #b45309;
  font-size: 11px;
  line-height: 1.35;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.reason-box {
  margin-top: 16px;
  padding: 10px 12px;
  background: #fff7ed;
  border: 1px solid #fed7aa;
  border-radius: 6px;
}

.reason-title {
  color: #9a3412;
  font-size: 13px;
  font-weight: 700;
  margin-bottom: 6px;
}

.reason-text {
  color: #7c2d12;
  font-size: 12px;
  line-height: 1.55;
  white-space: pre-wrap;
  word-break: break-word;
}

.export-btn:hover {
  background:#15803d;
  border-color:#15803d;
}

</style>
