<template>
  <div class="stack">

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar" style="display:flex;gap:8px;align-items:center;flex-wrap:wrap">
      <button @click="search">{{ $t('common.refresh') }}</button>
      <select v-model="filters.status" style="max-width:160px" @change="search">
        <option value="">{{ $t('payoutTasks.allStatus') }}</option>
        <option value="pending,running">{{ $t('payoutTasks.processing') }}</option>
        <option value="success">{{ $t('common.success') }}</option>
        <option value="failed">{{ $t('common.failed') }}</option>
        <option value="manual">{{ $t('payoutTasks.manual') }}</option>
        <option value="cancelled">{{ $t('common.cancelled') }}</option>
      </select>
      <input v-model.trim="filters.keyword" :placeholder="$t('payoutTasks.merchantSearchPlaceholder')" style="max-width:220px" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('payoutTasks.taskNo') }}</th>
            <th>{{ $t('payoutTasks.merchantOrderNo') }}</th>
            <th>{{ $t('payoutTasks.accountNo') }}</th>
            <th>{{ $t('common.amount') }}</th>
            <th>{{ $t('payoutTasks.fee') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('payoutTasks.callback') }}</th>
            <th>{{ $t('payoutTasks.created') }}</th>
            <th>{{ $t('payoutTasks.finished') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="9" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('common.noData') }}</td>
          </tr>
          <tr v-for="t in list" :key="t.task_no" style="cursor:pointer" @click="openDetail(t.task_no)">
            <td><code style="font-size:12px">{{ t.task_no }}</code></td>
            <td style="font-size:12px;color:#64748b">{{ t.merchant_order_no || '—' }}</td>
            <td style="font-size:12px">{{ t.payout_account_no }}</td>
            <td style="font-weight:600">₱{{ money(t.amount) }}</td>
            <td style="font-size:12px;color:#64748b">₱{{ money(t.fee) }}</td>
            <td><StatusBadge :status="t.status" /></td>
            <td>
              <span v-if="t.notify_url" :style="{
                fontSize:'11px', padding:'2px 6px', borderRadius:'4px', fontWeight:600,
                background: t.callback_status==='success' ? '#dcfce7' : t.callback_status==='failed' ? '#fee2e2' : '#f1f5f9',
                color: t.callback_status==='success' ? '#16a34a' : t.callback_status==='failed' ? '#dc2626' : '#64748b'
              }">{{ cbLabel(t.callback_status) }}</span>
              <span v-else style="color:#94a3b8;font-size:11px">{{ $t('payoutTasks.noCallback') }}</span>
            </td>
            <td style="font-size:12px;color:#64748b">{{ fmtTime(t.created_at) }}</td>
            <td style="font-size:12px;color:#64748b">{{ fmtTime(t.finished_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Pagination -->
    <div class="panel">
      <div class="pagination">
        <span style="color:#64748b;font-size:13px">{{ $t('common.totalCount', { n: total }) }}</span>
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
    <div class="modal" style="width:min(580px,95vw);max-height:90vh;overflow-y:auto">
      <h3 style="display:flex;align-items:center;gap:12px;flex-wrap:wrap">
        <span>{{ $t('payoutTasks.taskNo') }}</span>
        <code style="font-size:13px;font-weight:400">{{ detail.task_no }}</code>
        <StatusBadge :status="detail.status" />
      </h3>

      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:14px;font-size:13px">
        <div>
          <span style="color:#64748b">{{ $t('common.amount') }}</span>
          <div style="font-size:18px;font-weight:700;color:#1e293b">₱{{ money(detail.amount) }}</div>
        </div>
        <div>
          <span style="color:#64748b">{{ $t('payoutTasks.fee') }}</span>
          <div style="color:#dc2626">-₱{{ money(detail.fee) }}</div>
        </div>
        <div><span style="color:#64748b">{{ $t('payoutTasks.merchantOrderNo') }}</span><div>{{ detail.merchant_order_no || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('payoutTasks.accountNo') }}</span><div style="font-family:monospace;font-size:12px">{{ detail.payout_account_no }}</div></div>
        <div><span style="color:#64748b">{{ $t('payoutTasks.accountName') }}</span><div>{{ detail.payout_account_name || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('payoutTasks.bank') }}</span><div>{{ detail.payout_bank_name || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('payoutTasks.created') }}</span><div>{{ fmtDate(detail.created_at) }}</div></div>
        <div><span style="color:#64748b">{{ $t('payoutTasks.finished') }}</span><div>{{ fmtDate(detail.finished_at) }}</div></div>
        <div v-if="detail.result_message" style="grid-column:1/-1">
          <span style="color:#64748b">{{ $t('payoutTasks.remarkFailReason') }}</span>
          <div style="font-size:12px;color:#dc2626;margin-top:2px">{{ detail.result_message }}</div>
        </div>
        <div v-if="detail.notify_url" style="grid-column:1/-1">
          <span style="color:#64748b">{{ $t('payoutTasks.callback') }}</span>
          <div style="display:flex;align-items:center;gap:8px;margin-top:4px">
            <StatusBadge :status="detail.callback_status" />
            <span style="font-size:12px;color:#64748b">({{ $t('payoutTasks.attempts') }}: {{ detail.callback_attempts }})</span>
          </div>
        </div>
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
import { merchantApi } from '../../api/merchant.js'
import { useToast } from '../../toast'
import StatusBadge from '../../components/StatusBadge.vue'

const { t } = useI18n()
const { toast } = useToast()
const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(20)
const filters = reactive({ status: '', keyword: '' })
const detail = ref(null)
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)))

function money(v) {
  return Number(v || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

function fmtTime(v) {
  if (!v) return '—'
  return new Date(v).toLocaleString(undefined, { month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit' })
}
function fmtDate(v) { return v ? new Date(v).toLocaleString() : '—' }

async function openDetail(taskNo) {
  try { detail.value = await merchantApi.getPayoutTask(taskNo) }
  catch (e) { toast(e.message, 'error') }
}

function cbLabel(s) {
  const map = { none: t('payoutTasks.cbNone'), pending: t('payoutTasks.cbPending'), success: t('payoutTasks.cbSuccess'), failed: t('payoutTasks.cbFailed') }
  return map[s] || s || '—'
}

function search() { page.value = 1; load() }
function go(p) { page.value = p; load() }

async function load() {
  try {
    const q = { page: page.value, page_size: pageSize.value }
    if (filters.status) q.status = filters.status
    if (filters.keyword) q.keyword = filters.keyword
    const data = await merchantApi.payoutTasks(q)
    list.value = data.list || []
    total.value = data.total || 0
  } catch (err) {
    toast(err.message, 'error')
  }
}

onMounted(load)
</script>
