<template>
  <div class="stack">

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
      <select v-model="filters.status" style="max-width:150px" @change="search">
        <option value="">{{ $t('merchantDeposit.allStatus') }}</option>
        <option v-for="s in STATUSES" :key="s" :value="s">{{ statusLabel(s) }}</option>
      </select>
      <input v-model.trim="filters.keyword" :placeholder="$t('merchantDeposit.searchPlaceholder')" style="max-width:210px" @keyup.enter="search" />
      <input v-model="filters.date_from" type="date" style="max-width:150px" @change="search" />
      <span style="color:#94a3b8">~</span>
      <input v-model="filters.date_to" type="date" style="max-width:150px" @change="search" />
      <button @click="search">{{ $t('common.search') }}</button>
      <button @click="exportCsv" :disabled="exporting" style="margin-left:auto">{{ $t('merchantDeposit.exportCsv') }}</button>
      <button @click="search">{{ $t('common.refresh') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('merchantDeposit.merchantOrderNo') }}</th>
            <th>{{ $t('merchantDeposit.orderNo') }}</th>
            <th style="text-align:right">{{ $t('merchantDeposit.amount') }}</th>
            <th style="text-align:right">{{ $t('merchantDeposit.customerPay') }}</th>
            <th style="text-align:right">{{ $t('merchantDeposit.credited') }}</th>
            <th style="text-align:right">{{ $t('merchantDeposit.merchantFee') }}</th>
            <th style="text-align:right">{{ $t('merchantDeposit.settleAmount') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('merchantDeposit.notify') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th>{{ $t('merchantDeposit.paidAt') }}</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="12" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.noData') }}</td>
          </tr>
          <tr v-for="o in list" :key="o.id" style="cursor:pointer" @click="openDetail(o.id)">
            <td style="font-size:12px;color:#64748b">{{ o.merchant_order_no || '—' }}</td>
            <td><code style="font-size:11px">{{ o.order_no }}</code></td>
            <td style="text-align:right;font-weight:600">₱{{ money(o.amount) }}</td>
            <td style="text-align:right;font-size:12px;color:#64748b">₱{{ money(o.customer_pay_amount) }}</td>
            <td style="text-align:right;font-size:12px">₱{{ money(o.credited_amount) }}</td>
            <td style="text-align:right;font-size:12px;color:#dc2626">₱{{ money(o.merchant_fee) }}</td>
            <td style="text-align:right;font-size:12px;color:#16a34a;font-weight:600">₱{{ money(o.settle_amount) }}</td>
            <td><StatusBadge :status="o.status" /></td>
            <td>
              <span :style="cbStyle(o.notify_status)" style="font-size:11px;padding:1px 6px;border-radius:4px">
                {{ notifyLabel(o.notify_status) }}
              </span>
            </td>
            <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtTime(o.created_at) }}</td>
            <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtTime(o.paid_at) }}</td>
            <td><button style="font-size:12px;padding:2px 8px" @click.stop="openDetail(o.id)">{{ $t('common.detail') }}</button></td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Pagination -->
    <div class="panel">
      <div class="pagination">
        <span style="color:#64748b;font-size:13px">{{ $t('common.total') }}: {{ total }}</span>
        <select v-model.number="pageSize" @change="search">
          <option v-for="n in [20, 50, 100, 200]" :key="n" :value="n">{{ n }} {{ $t('common.perPage') }}</option>
        </select>
        <button :disabled="page <= 1" @click="go(page - 1)">‹ {{ $t('common.prev') }}</button>
        <span style="font-size:13px">{{ page }} / {{ totalPages }}</span>
        <button :disabled="page >= totalPages" @click="go(page + 1)">{{ $t('common.next') }} ›</button>
      </div>
    </div>

  </div>

  <!-- ══ Detail Modal ══ -->
  <div v-if="detail" class="modal-overlay" @click.self="detail = null">
    <div class="modal" style="width:min(660px,95vw);max-height:90vh;overflow-y:auto">
      <h3 style="display:flex;align-items:center;gap:12px;flex-wrap:wrap">
        <span>{{ $t('merchantDeposit.orderNo') }}</span>
        <code style="font-size:13px;font-weight:400">{{ detail.order.order_no }}</code>
        <StatusBadge :status="detail.order.status" />
      </h3>

      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:14px;font-size:13px">
        <div><span style="color:#64748b">{{ $t('merchantDeposit.merchantOrderNo') }}</span><div>{{ detail.order.merchant_order_no || '—' }}</div></div>
        <div>
          <span style="color:#64748b">{{ $t('merchantDeposit.amount') }}</span>
          <div style="font-size:18px;font-weight:700;color:#1e293b">₱{{ money(detail.order.amount) }}</div>
        </div>
        <div><span style="color:#64748b">{{ $t('merchantDeposit.customerMobile') }}</span><div>{{ detail.order.customer_mobile || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('merchantDeposit.customerName') }}</span><div>{{ detail.order.customer_name || '—' }}</div></div>
      </div>

      <!-- 金额口径明细 -->
      <div style="margin-top:16px;border:1px solid #e2e8f0;border-radius:8px;overflow:hidden">
        <div style="background:#f8fafc;padding:8px 12px;font-weight:600;font-size:13px">{{ $t('merchantDeposit.breakdown') }}</div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;padding:12px;font-size:13px">
          <div><span style="color:#64748b">{{ $t('merchantDeposit.customerPay') }}</span><div>₱{{ money(detail.order.customer_pay_amount) }}</div></div>
          <div>
            <span style="color:#64748b">{{ $t('merchantDeposit.creditedEq') }}</span>
            <div style="font-weight:600">₱{{ money(detail.order.credited_amount) }}</div>
          </div>
          <div><span style="color:#64748b">{{ $t('merchantDeposit.merchantFee') }}</span><div style="color:#dc2626">-₱{{ money(detail.order.merchant_fee) }}</div></div>
          <div>
            <span style="color:#64748b">{{ $t('merchantDeposit.settleEq') }}</span>
            <div style="font-size:16px;font-weight:700;color:#16a34a">+₱{{ money(detail.order.settle_amount) }}</div>
          </div>
        </div>
      </div>

      <!-- 入账账变 -->
      <div v-if="detail.ledger" style="margin-top:12px;font-size:13px;background:#f0fdf4;border:1px solid #bbf7d0;border-radius:8px;padding:10px 12px">
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span style="color:#166534;font-weight:600">{{ $t('merchantDeposit.ledgerCredited') }}</span>
          <span style="font-weight:700;color:#16a34a">+₱{{ money(detail.ledger.amount) }}</span>
        </div>
        <div style="color:#64748b;font-size:12px;margin-top:4px">
          {{ $t('merchantDeposit.balanceAfter') }}: ₱{{ money(detail.ledger.balance_after) }}
          <span style="margin-left:8px">{{ fmtDate(detail.ledger.created_at) }}</span>
        </div>
      </div>

      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:16px;font-size:13px">
        <div>
          <span style="color:#64748b">{{ $t('merchantDeposit.notify') }}</span>
          <div style="display:flex;align-items:center;gap:8px;margin-top:2px">
            <span :style="cbStyle(detail.order.notify_status)" style="font-size:11px;padding:1px 6px;border-radius:4px">{{ notifyLabel(detail.order.notify_status) }}</span>
            <span style="font-size:12px;color:#64748b">({{ $t('payoutTasks.attempts') }}: {{ detail.order.notify_count }})</span>
          </div>
        </div>
        <div><span style="color:#64748b">{{ $t('common.status') }}</span><div style="margin-top:2px"><StatusBadge :status="detail.order.status" /></div></div>
        <div><span style="color:#64748b">{{ $t('common.createdAt') }}</span><div>{{ fmtDate(detail.order.created_at) }}</div></div>
        <div><span style="color:#64748b">{{ $t('merchantDeposit.paidAt') }}</span><div>{{ fmtDate(detail.order.paid_at) }}</div></div>
      </div>

      <div class="modal-footer">
        <button @click="detail = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useToast } from '../../toast'
import StatusBadge from '../../components/StatusBadge.vue'
import { merchantApi } from '../../api/merchant.js'

const { t } = useI18n()
const { toast } = useToast()
const STATUSES = ['created', 'reviewing', 'waiting_sms', 'processing', 'success', 'failed', 'expired', 'cancelled', 'manual']
const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(20)
const exporting = ref(false)
const filters = reactive({ status: '', keyword: '', date_from: '', date_to: '' })
const detail = ref(null)
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)))

function money(v) { return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }
function fmtTime(v) { return v ? new Date(v).toLocaleString(undefined, { month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit' }) : '—' }
function fmtDate(v) { return v ? new Date(v).toLocaleString() : '—' }

function statusLabel(s) { const k = `status.${s}`; return t(k) !== k ? t(k) : s }
function notifyLabel(s) {
  const map = { none: t('merchantDeposit.notifyNone'), pending: t('merchantDeposit.notifyPending'), success: t('merchantDeposit.notifySuccess'), failed: t('merchantDeposit.notifyFailed') }
  return map[s] || s || '—'
}
function cbStyle(s) {
  if (s === 'success') return { background: '#dcfce7', color: '#16a34a' }
  if (s === 'failed') return { background: '#fee2e2', color: '#dc2626' }
  if (s === 'pending') return { background: '#fef3c7', color: '#b45309' }
  return { background: '#f1f5f9', color: '#64748b' }
}

function baseQuery() {
  const q = {}
  if (filters.status) q.status = filters.status
  if (filters.keyword) q.keyword = filters.keyword
  if (filters.date_from) q.date_from = filters.date_from
  if (filters.date_to) q.date_to = filters.date_to
  return q
}

function search() { page.value = 1; load() }
function go(p) { page.value = p; load() }

async function load() {
  try {
    const q = { ...baseQuery(), page: page.value, page_size: pageSize.value }
    const data = await merchantApi.depositOrders(q)
    list.value = data.list || []
    total.value = data.total || 0
  } catch (e) { toast(e.message, 'error') }
}

async function openDetail(id) {
  try { detail.value = await merchantApi.depositOrderDetail(id) }
  catch (e) { toast(e.message, 'error') }
}

async function exportCsv() {
  exporting.value = true
  try {
    const data = await merchantApi.depositOrders({ ...baseQuery(), all: 1 })
    const rows = data.list || []
    const headers = ['merchant_order_no', 'order_no', 'amount', 'customer_pay_amount', 'credited_amount', 'merchant_fee', 'settle_amount', 'status', 'notify_status', 'created_at', 'paid_at']
    const esc = (v) => `"${String(v ?? '').replace(/"/g, '""')}"`
    const csv = [headers.join(','), ...rows.map(r => headers.map(h => esc(r[h])).join(','))].join('\n')
    const blob = new Blob(['﻿' + csv], { type: 'text/csv;charset=utf-8' })
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `deposit-orders-${new Date().toISOString().slice(0, 10)}.csv`
    a.click()
    URL.revokeObjectURL(url)
  } catch (e) { toast(e.message, 'error') }
  finally { exporting.value = false }
}

onMounted(load)
</script>
