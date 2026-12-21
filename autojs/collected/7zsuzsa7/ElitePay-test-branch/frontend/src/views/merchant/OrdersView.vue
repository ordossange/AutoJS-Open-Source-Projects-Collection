<template>
  <div class="stack">

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar">
      <select v-model="filters.status" style="max-width:160px" @change="search">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option v-for="s in STATUSES" :key="s" :value="s">{{ s }}</option>
      </select>
      <input v-model.trim="filters.keyword" :placeholder="$t('orders.searchPlaceholder')" style="max-width:210px" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
      <button @click="search" style="margin-left:auto">{{ $t('common.refresh') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('orders.orderNo') }}</th>
            <th>{{ $t('orders.merchantOrder') }}</th>
            <th>{{ $t('orders.method') }}</th>
            <th style="text-align:right">{{ $t('common.amount') }}</th>
            <th style="text-align:right">{{ $t('orders.fee') }}</th>
            <th style="text-align:right">{{ $t('orders.net') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('orders.callback') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="10" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.noData') }}</td>
          </tr>
          <tr v-for="o in list" :key="o.id" style="cursor:pointer" @click="openDetail(o.id)">
            <td><code style="font-size:11px">{{ o.order_no }}</code></td>
            <td style="font-size:12px;color:#64748b">{{ o.merchant_order_no || '—' }}</td>
            <td style="font-size:12px">{{ o.payment_method || '—' }}</td>
            <td style="text-align:right;font-weight:600">₱{{ money(o.amount) }}</td>
            <td style="text-align:right;font-size:12px;color:#64748b">₱{{ money(o.fee_amount) }}</td>
            <td style="text-align:right;font-size:12px;color:#16a34a">₱{{ money(o.net_amount) }}</td>
            <td><StatusBadge :status="o.status" /></td>
            <td>
              <span :style="cbStyle(o.callback_status)" style="font-size:11px;padding:1px 6px;border-radius:4px">
                {{ o.callback_status || '—' }}
              </span>
            </td>
            <td style="font-size:12px;color:#64748b;white-space:nowrap">{{ fmtTime(o.created_at) }}</td>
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
      <h3 style="display:flex;align-items:center;gap:12px">
        <span>{{ $t('orders.orderNo') }}</span>
        <code style="font-size:13px;font-weight:400">{{ detail.order_no }}</code>
        <StatusBadge :status="detail.status" />
      </h3>

      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:14px;font-size:13px">
        <div><span style="color:#64748b">{{ $t('orders.merchantOrder') }}</span><div>{{ detail.merchant_order_no || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.method') }}</span><div>{{ detail.payment_method || '—' }}</div></div>
        <div>
          <span style="color:#64748b">{{ $t('common.amount') }}</span>
          <div style="font-size:18px;font-weight:700;color:#1e293b">₱{{ money(detail.amount) }}</div>
        </div>
        <div>
          <span style="color:#64748b">{{ $t('orders.fee') }} / {{ $t('orders.net') }}</span>
          <div>
            <span style="color:#dc2626">-₱{{ money(detail.fee_amount) }}</span>
            <span style="margin:0 6px;color:#94a3b8">/</span>
            <span style="color:#16a34a;font-weight:600">₱{{ money(detail.net_amount) }}</span>
          </div>
        </div>
        <div><span style="color:#64748b">{{ $t('orders.payer') }}</span><div>{{ detail.payer_name || detail.payer_mobile || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.receipt') }}</span><div style="font-family:monospace;font-size:12px">{{ detail.receipt_no || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('common.createdAt') }}</span><div>{{ fmtDate(detail.created_at) }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.expire') }}</span><div>{{ fmtDate(detail.expire_at) }}</div></div>
        <div v-if="detail.completed_at" style="grid-column:1/-1">
          <span style="color:#64748b">{{ $t('orders.completedAt') }}</span><div>{{ fmtDate(detail.completed_at) }}</div>
        </div>
        <div style="grid-column:1/-1"><span style="color:#64748b">{{ $t('orders.notifyUrl') }}</span>
          <div style="font-size:12px;word-break:break-all;color:#3b82f6">{{ detail.notify_url || '—' }}</div>
        </div>
      </div>

      <div v-if="detail.callback_logs?.length" style="margin-top:16px">
        <div style="font-weight:600;font-size:13px;margin-bottom:8px">{{ $t('orders.callbackLogs', { count: detail.callback_logs.length }) }}</div>
        <table style="font-size:12px;width:100%;border-collapse:collapse">
          <thead>
            <tr style="background:#f8fafc">
              <th style="padding:5px 8px;text-align:left;border-bottom:1px solid #e2e8f0">HTTP</th>
              <th style="padding:5px 8px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('common.success') }}</th>
              <th style="padding:5px 8px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('orders.error') }}</th>
              <th style="padding:5px 8px;text-align:left;border-bottom:1px solid #e2e8f0">{{ $t('common.time') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="c in detail.callback_logs" :key="c.id" style="border-bottom:1px solid #f1f5f9">
              <td style="padding:5px 8px">{{ c.response_status }}</td>
              <td style="padding:5px 8px" :style="c.success ? {color:'#16a34a'} : {color:'#dc2626'}">{{ c.success ? '✓' : '✗' }}</td>
              <td style="padding:5px 8px;color:#64748b;font-size:11px">{{ c.error_message || '—' }}</td>
              <td style="padding:5px 8px;color:#64748b">{{ fmtTime(c.created_at) }}</td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="modal-footer">
        <button @click="detail = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useToast } from '../../toast'
import StatusBadge from '../../components/StatusBadge.vue'
import { merchantApi } from '../../api/merchant.js'

const { toast } = useToast()
const STATUSES = ['pending', 'processing', 'success', 'failed', 'cancelled', 'expired']
const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(20)
const filters = ref({ status: '', keyword: '' })
const detail = ref(null)
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)))

function money(v) { return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }
function fmtTime(v) { return v ? new Date(v).toLocaleString(undefined, { month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit' }) : '—' }
function fmtDate(v) { return v ? new Date(v).toLocaleString() : '—' }

function cbStyle(s) {
  if (s === 'success') return { background: '#dcfce7', color: '#16a34a' }
  if (s === 'failed') return { background: '#fee2e2', color: '#dc2626' }
  return { background: '#f1f5f9', color: '#64748b' }
}

function search() { page.value = 1; load() }
function go(p) { page.value = p; load() }

async function load() {
  try {
    const q = { page: page.value, page_size: pageSize.value }
    if (filters.value.status) q.status = filters.value.status
    if (filters.value.keyword) q.keyword = filters.value.keyword
    const data = await merchantApi.orders(q)
    list.value = data.list || []
    total.value = data.total || 0
  } catch (e) { toast(e.message, 'error') }
}

async function openDetail(id) {
  try { detail.value = await merchantApi.getOrder(id) }
  catch (e) { toast(e.message, 'error') }
}

onMounted(load)
</script>
