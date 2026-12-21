<template>
  <div class="stack">
    <div class="panel">
      <h2 style="margin:0 0 12px">{{ $t('nav.manualOrders') }}</h2>
      <div class="tabs">
        <button v-for="tab in typeTabs"
                :key="tab.value"
                :class="{ active: f.order_type === tab.value }"
                type="button"
                @click="switchType(tab.value)">
          {{ $t(tab.labelKey) }}
        </button>
      </div>
      <div style="display:flex;gap:8px;flex-wrap:wrap;align-items:center;margin-bottom:12px">
        <input v-model.trim="f.receiver" :placeholder="$t('manualTransfers.receiver')" style="max-width:200px" @keyup.enter="search" />
        <select v-model="f.account_id" style="max-width:190px" @change="search">
          <option value="">{{ $t('manualTransfers.allAccounts') }}</option>
          <option v-for="a in accounts" :key="a.id" :value="a.id">{{ a.mobile_no }}{{ a.gpo_code ? ` (${a.gpo_code})` : '' }}</option>
        </select>
        <select v-model="f.status" style="max-width:140px" @change="search">
          <option value="">{{ $t('manualTransfers.allStatus') }}</option>
          <option value="processing">{{ $t('manualTransfers.processing') }}</option>
          <option value="success">{{ $t('manualTransfers.success') }}</option>
          <option value="failed">{{ $t('manualTransfers.failed') }}</option>
        </select>
        <input type="date" v-model="f.date_from" style="max-width:150px" @change="search" />
        <span style="color:#94a3b8">~</span>
        <input type="date" v-model="f.date_to" style="max-width:150px" @change="search" />
        <button class="primary" @click="search">{{ $t('common.search') }}</button>
        <div class="quick-date-actions">
          <button v-for="item in quickDateItems" :key="item.key" type="button" @click="applyQuickDate(item.key)">
            {{ $t(item.labelKey) }}
          </button>
        </div>
        <LoadingButton class="export-btn" :loading="exporting" @click="exportCsv">{{ $t('manualTransfers.exportCsv') }}</LoadingButton>
        <span style="color:#94a3b8;font-size:13px">{{ $t('manualTransfers.total', { n: total }) }}</span>
      </div>
    </div>

    <div class="panel" style="overflow-x:auto">
      <table class="data-table">
        <thead>
          <tr>
            <th>{{ $t('manualTransfers.time') }}</th>
            <th>{{ $t('manualTransfers.type') }}</th>
            <th>{{ $t('manualTransfers.account') }}</th>
            <th>{{ $t('manualTransfers.receiver') }}</th>
            <th>{{ $t('manualTransfers.name') }}</th>
            <th style="text-align:right">{{ $t('manualTransfers.amount') }}</th>
            <th>{{ $t('manualTransfers.status') }}</th>
            <th>{{ $t('manualTransfers.orderNo') }}</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="row in list" :key="row.id">
            <td>{{ fmt(row.created_at) }}</td>
            <td><span :style="orderTypeStyle(row)">{{ orderTypeLabel(row) }}</span></td>
            <td>{{ row.account_mobile || row.account_name || '—' }}</td>
            <td class="mono">{{ row.receiver_no }}</td>
            <td>{{ row.receiver_name || '—' }}</td>
            <td style="text-align:right">{{ money(row.amount) }}</td>
            <td><span :style="statusStyle(row.status)">{{ row.status }}</span></td>
            <td class="mono">{{ row.order_no || '—' }}</td>
            <td>
              <button v-if="getType(row) === 'payout' && parseReceipt(row)" @click="openReceipt(row)">{{ $t('taskDetail.receipt') }}</button>
            </td>
          </tr>
          <tr v-if="!list.length"><td colspan="9" style="text-align:center;color:#94a3b8;padding:24px">{{ $t('manualTransfers.empty') }}</td></tr>
        </tbody>
      </table>
    </div>

    <div class="panel">
      <Pagination :page="page" :page-size="pageSize" :total="total"
                  @update:page="go" @update:page-size="onPageSize" />
    </div>

    <div v-if="receiptRow && receiptData" class="modal-overlay" @click.self="receiptRow = null">
      <PayoutReceipt :receipt="receiptData" @close="receiptRow = null" />
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { adminApi } from '../../../api/admin.js'
import { useToast } from '../../../toast.js'
import PayoutReceipt from '../../../components/PayoutReceipt.vue'
import Pagination from '../../../components/Pagination.vue'
import LoadingButton from '../../../components/LoadingButton.vue'

const { toast } = useToast()
const { t } = useI18n()
const list = ref([])
const accounts = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(50)
const f = reactive({ receiver: '', account_id: '', status: '', order_type: 'cashout', date_from: '', date_to: '' })
const receiptRow = ref(null)
const exporting = ref(false)
const typeTabs = [
  { value: 'cashout', labelKey: 'manualTransfers.typeCashout' },
  { value: 'payout', labelKey: 'manualTransfers.typePayout' },
  { value: 'fundin', labelKey: 'manualTransfers.typeFundin' },
]
const quickDateItems = [
  { key: 'today', labelKey: 'manualTransfers.quickToday' },
  { key: 'yesterday', labelKey: 'manualTransfers.quickYesterday' },
  { key: 'this_week', labelKey: 'manualTransfers.quickThisWeek' },
  { key: 'last_week', labelKey: 'manualTransfers.quickLastWeek' },
  { key: 'last_30_days', labelKey: 'manualTransfers.quickLast30Days' },
]

const receiptData = computed(() => receiptRow.value ? parseReceipt(receiptRow.value) : null)

function fmt(d) { return d ? new Date(d).toLocaleString() : '—' }
function money(v) { return 'PHP ' + Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }
function statusStyle(s) {
  const v = String(s || '').toLowerCase()
  const ok = v === 'success'
  const processing = v === 'processing' || v === 'pending'
  const bg = ok ? '#dcfce7' : processing ? '#fef3c7' : '#fee2e2'
  const color = ok ? '#16a34a' : processing ? '#b45309' : '#dc2626'
  return `font-size:12px;padding:2px 8px;border-radius:4px;font-weight:600;background:${bg};color:${color}`
}
function getType(row) {
  if (!row.gpo_receipt_json) return 'payout';
  try {
    const r = typeof row.gpo_receipt_json === 'string' ? JSON.parse(row.gpo_receipt_json) : row.gpo_receipt_json;
    if (r?._type === 'fundin') return 'fundin';
    if (r?._type === 'cashout' || r?.productName === 'GCASHOUT') return 'cashout';
  } catch {}
  return 'payout';
}
function orderTypeLabel(row) { return ({ cashout: t('manualTransfers.typeCashout'), fundin: t('manualTransfers.typeFundin'), payout: t('manualTransfers.typePayout') })[getType(row)]; }
function orderTypeStyle(row) { return ({ cashout: 'color:#16a34a;font-weight:600', fundin: 'color:#2563eb;font-weight:600', payout: 'color:#e6a23c;font-weight:600' })[getType(row)]; }
function parseReceipt(row) {
  const raw = row.gpo_receipt_json
  if (!raw) return null
  try { const r = typeof raw === 'string' ? JSON.parse(raw) : raw; return r?.orderNo ? r : null } catch { return null }
}
function openReceipt(row) { receiptRow.value = row }
function manilaDateString(date = new Date()) { return date.toLocaleDateString('sv-SE', { timeZone: 'Asia/Manila' }) }
function manilaDateAtNoon(date = new Date()) { return new Date(`${manilaDateString(date)}T12:00:00+08:00`) }
function shiftDays(date, days) { const next = new Date(date); next.setDate(next.getDate() + days); return next }
function quickDateRange(key) {
  const today = manilaDateAtNoon()
  const day = today.getDay() || 7
  let from = today
  let to = today
  if (key === 'yesterday') { from = shiftDays(today, -1); to = from }
  else if (key === 'this_week') from = shiftDays(today, 1 - day)
  else if (key === 'last_week') { from = shiftDays(today, 1 - day - 7); to = shiftDays(from, 6) }
  else if (key === 'last_30_days') from = shiftDays(today, -29)
  return { date_from: manilaDateString(from), date_to: manilaDateString(to) }
}
function applyQuickDate(key) { Object.assign(f, quickDateRange(key)); search() }
function switchType(type) {
  f.order_type = type
  page.value = 1
  load()
}
function queryParams(extra = {}) {
  const q = { ...extra }
  if (f.receiver) q.receiver = f.receiver
  if (f.account_id) q.account_id = f.account_id
  if (f.status) q.status = f.status
  if (f.order_type) q.order_type = f.order_type
  if (f.date_from) q.date_from = f.date_from
  if (f.date_to) q.date_to = f.date_to
  return q
}

async function load() {
  try {
    const d = await adminApi.manualTransfers(queryParams({ page: page.value, page_size: pageSize.value }))
    list.value = d.list || []
    total.value = d.total || 0
  } catch (err) { toast(err.message, 'error') }
}
async function loadAccounts() {
  try {
    const d = await adminApi.getProtocolAccounts({ page_size: 200 })
    accounts.value = d.accounts || d.list || d || []
  } catch {}
}
function search() { page.value = 1; load() }
function go(p) { page.value = p; load() }
function onPageSize(n) { pageSize.value = n; page.value = 1; load() }
async function exportCsv() {
  exporting.value = true
  try {
    const d = await adminApi.manualTransfers(queryParams({ all: 1 }))
    const rows = d.list || []
    const cell = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`
    const head = [t('manualTransfers.time'), t('manualTransfers.type'), t('manualTransfers.csvAccount'), t('manualTransfers.csvAccountCode'), t('manualTransfers.csvReceiverNo'), t('manualTransfers.name'), t('manualTransfers.amount'), t('manualTransfers.status'), t('manualTransfers.orderNo')]
    const lines = [head.map(cell).join(',')]
    for (const row of rows) {
      lines.push([fmt(row.created_at), orderTypeLabel(row), row.account_mobile, row.account_code, row.receiver_no, row.receiver_name, row.amount, row.status, row.order_no].map(cell).join(','))
    }
    const blob = new Blob(['﻿' + lines.join('\n')], { type: 'text/csv;charset=utf-8' })
    const a = document.createElement('a')
    a.href = URL.createObjectURL(blob)
    a.download = `manual-transfers-${f.order_type || 'all'}-${new Date().toISOString().slice(0, 10)}.csv`
    a.click()
    URL.revokeObjectURL(a.href)
    toast(t('manualTransfers.exported', { n: rows.length }), 'success')
  } catch (err) { toast(err.message, 'error') }
  finally { exporting.value = false }
}

onMounted(() => { loadAccounts(); load() })
</script>

<style scoped>
.tabs {
  display: flex;
  gap: 6px;
  margin-bottom: 12px;
  border-bottom: 1px solid #e2e8f0;
}
.tabs button {
  border: 0;
  background: transparent;
  padding: 8px 14px;
  border-bottom: 2px solid transparent;
  color: #64748b;
  font-weight: 600;
}
.tabs button.active {
  color: #0f766e;
  border-bottom-color: #0f766e;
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
.export-btn:hover { background:#15803d; border-color:#15803d; }
</style>
