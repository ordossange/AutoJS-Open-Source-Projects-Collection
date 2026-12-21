<template>
  <div class="stack">

    <!-- ══ Stats ══ -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-value" style="color:#16a34a">{{ Number(stats.today_amount).toLocaleString('en-US', { minimumFractionDigits: 2 }) }}</div>
        <div class="stat-label">{{ $t('orders.todayAmount') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#16a34a">{{ stats.today_count }}</div>
        <div class="stat-label">{{ $t('orders.todayCount') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#d97706">{{ stats.pending }}</div>
        <div class="stat-label">{{ $t('orders.pending') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#1d4ed8">{{ stats.processing }}</div>
        <div class="stat-label">{{ $t('orders.processing') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="color:#dc2626">{{ stats.failed }}</div>
        <div class="stat-label">{{ $t('orders.failed') }}</div>
      </div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar">
      <button @click="load">{{ $t('common.refresh') }}</button>
      <select v-model="filters.status" style="max-width:140px" @change="search">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option v-for="s in STATUSES" :key="s" :value="s">{{ s }}</option>
      </select>
      <select v-model="filters.merchant_id" style="max-width:160px" @change="search">
        <option value="">{{ $t('orders.allMerchants') }}</option>
        <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name || m.name }}</option>
      </select>
      <input v-model.trim="filters.keyword" :placeholder="$t('orders.searchPlaceholder')" style="max-width:220px" @keyup.enter="search" />
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('orders.platformOrderNo') }}</th>
            <th>{{ $t('orders.merchantOrderNo') }}</th>
            <th>{{ $t('orders.merchant') }}</th>
            <th>{{ $t('orders.accountNo') }}</th>
            <th>{{ $t('orders.accountName') }}</th>
            <th>{{ $t('common.amount') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('orders.callback') }}</th>
            <th>{{ $t('orders.created') }}</th>
            <th>{{ $t('orders.completed') }}</th>
            <th>{{ $t('orders.receipt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="12" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('orders.noOrdersFound') }}</td>
          </tr>
          <tr v-for="o in list" :key="o.id">
            <td><code style="font-size:12px">{{ o.order_no }}</code></td>
            <td style="font-size:12px;color:#64748b">{{ o.merchant_order_no || '—' }}</td>
            <td style="font-size:13px">{{ o.merchant_name }}</td>
            <td style="font-size:12px">{{ o.payout_account_no || '—' }}</td>
            <td style="font-size:12px">{{ o.payout_account_name || '—' }}</td>
            <td style="font-weight:600">₱{{ Number(o.amount).toFixed(2) }}</td>
            <td><StatusBadge :status="o.status" /></td>
            <td><StatusBadge :status="o.callback_status" /></td>
            <td style="font-size:12px;color:#64748b">{{ fmtDate(o.created_at) }}</td>
            <td style="font-size:12px;color:#64748b">{{ fmtDate(o.completed_at) }}</td>
            <td>
              <button
                v-if="o.task_id"
                style="font-size:12px;padding:3px 8px"
                @click="openReceipt(o.task_id)"
              >{{ $t('orders.receipt') }}</button>
              <span v-else style="color:#94a3b8;font-size:12px">—</span>
            </td>
            <td>
              <button style="font-size:12px;padding:3px 8px" @click="openDetail(o.id)">{{ $t('common.detail') }}</button>
            </td>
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
        <button :disabled="page <= 1" @click="goPage(page - 1)">‹ {{ $t('common.prev') }}</button>
        <span style="font-size:13px">{{ page }} / {{ totalPages }}</span>
        <button :disabled="page >= totalPages" @click="goPage(page + 1)">{{ $t('common.next') }} ›</button>
      </div>
    </div>

  </div>

  <!-- ══ Receipt Modal ══ -->
  <div v-if="receiptOpen" class="modal-overlay" @click.self="receiptOpen = false">
    <div class="modal" style="width:min(560px,92vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('orders.receiptTitle') }}</h3>
      <div v-if="receiptLoading" style="text-align:center;padding:32px;color:#64748b">{{ $t('orders.loading') }}</div>
      <div v-else-if="!receiptImages.length" style="text-align:center;padding:32px;color:#94a3b8">{{ $t('orders.noScreenshots') }}</div>
      <div v-else style="display:flex;flex-direction:column;gap:12px;margin-top:12px">
        <div v-for="(img, i) in receiptImages" :key="i">
          <div style="font-size:11px;color:#94a3b8;margin-bottom:4px">{{ img.stage || 'Screenshot' }} · {{ fmtDate(img.created_at) }}</div>
          <img :src="img.path" style="width:100%;border-radius:6px;border:1px solid #e2e8f0" @click="openImageFull(img.path)" />
        </div>
      </div>
      <div class="modal-footer">
        <button @click="receiptOpen = false">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ Full Image Viewer ══ -->
  <div v-if="fullImage" class="modal-overlay" style="background:rgba(0,0,0,0.85)" @click="fullImage = null">
    <img :src="fullImage" style="max-width:95vw;max-height:95vh;object-fit:contain;border-radius:4px" />
  </div>

  <!-- ══ Detail Modal ══ -->
  <div v-if="detail" class="modal-overlay" @click.self="detail = null">
    <div class="modal" style="width:min(640px,92vw);max-height:90vh;overflow-y:auto">
      <h3>{{ $t('orders.detailTitle', { no: detail.order_no }) }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;margin-top:14px;font-size:13px">
        <div><span style="color:#64748b">{{ $t('orders.merchant') }}</span><div>{{ detail.merchant_name }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.merchantOrderNo') }}</span><div>{{ detail.merchant_order_no || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.accountNo') }}</span><div>{{ detail.payout_account_no || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.accountName') }}</span><div>{{ detail.payout_account_name || '—' }}</div></div>
        <div><span style="color:#64748b">{{ $t('common.amount') }}</span><div style="font-weight:600">₱{{ Number(detail.amount).toFixed(2) }} {{ detail.currency }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.fee') }}</span><div>₱{{ Number(detail.fee_amount).toFixed(2) }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.net') }}</span><div>₱{{ Number(detail.net_amount).toFixed(2) }}</div></div>
        <div><span style="color:#64748b">{{ $t('common.status') }}</span><div><StatusBadge :status="detail.status" /></div></div>
        <div><span style="color:#64748b">{{ $t('orders.callback') }}</span><div><StatusBadge :status="detail.callback_status" /></div></div>
        <div><span style="color:#64748b">{{ $t('orders.attempts') }}</span><div>{{ detail.callback_attempts }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.created') }}</span><div>{{ fmtDate(detail.created_at) }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.completed') }}</span><div>{{ fmtDate(detail.completed_at) }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.expire') }}</span><div>{{ fmtDate(detail.expire_at) }}</div></div>
        <div><span style="color:#64748b">{{ $t('orders.lastCallback') }}</span><div>{{ fmtDate(detail.last_callback_at) }}</div></div>
      </div>

      <template v-if="detail.callback_logs?.length">
        <div style="border-top:1px solid #e2e8f0;margin:16px 0 10px;font-weight:600;font-size:13px">
          {{ $t('orders.callbackLogs', { count: detail.callback_logs.length }) }}
        </div>
        <table style="font-size:12px">
          <thead>
            <tr>
              <th>{{ $t('common.status') }}</th>
              <th>Result</th>
              <th>{{ $t('orders.error') }}</th>
              <th>Time</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="c in detail.callback_logs" :key="c.id">
              <td>{{ c.response_status }}</td>
              <td :style="{ color: c.success ? '#16a34a' : '#dc2626' }">{{ c.success ? '✓ OK' : '✗ Fail' }}</td>
              <td style="color:#dc2626;max-width:200px;word-break:break-all">{{ c.error_message || '—' }}</td>
              <td>{{ fmtDate(c.created_at) }}</td>
            </tr>
          </tbody>
        </table>
      </template>
      <div v-else style="color:#94a3b8;font-size:13px;margin-top:12px">{{ $t('orders.noCallbackLogs') }}</div>

      <div class="modal-footer">
        <button v-if="detail.task_id" @click="openReceipt(detail.task_id); detail = null">{{ $t('orders.viewReceipt') }}</button>
        <button @click="detail = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import StatusBadge from '../../components/StatusBadge.vue'
import { adminApi, resolveFileUrl } from '../../api/admin.js'
import { api } from '../../api.js'

const STATUSES = ['pending', 'processing', 'success', 'failed', 'cancelled', 'expired']

const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(20)
const detail = ref(null)
const merchants = ref([])
const stats = reactive({ today_amount: 0, today_count: 0, pending: 0, processing: 0, failed: 0 })

const receiptOpen = ref(false)
const receiptLoading = ref(false)
const receiptImages = ref([])
const fullImage = ref(null)

const filters = reactive({ status: '', merchant_id: '', keyword: '' })
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)))

function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—' }

function search() {
  page.value = 1
  load()
}

function goPage(p) {
  page.value = p
  load()
}

async function load() {
  try {
    const q = { page: page.value, page_size: pageSize.value }
    if (filters.status) q.status = filters.status
    if (filters.merchant_id) q.merchant_id = filters.merchant_id
    if (filters.keyword) q.keyword = filters.keyword
    const data = await adminApi.orders(q)
    list.value = data.list
    total.value = data.total
  } catch (e) {
    console.error(e)
  }
}

async function loadStats() {
  try {
    const data = await adminApi.orderStats()
    Object.assign(stats, data)
  } catch { /* non-fatal */ }
}

async function loadMerchants() {
  try {
    const data = await adminApi.merchants({ page_size: 200 })
    merchants.value = data.list || []
  } catch { /* non-fatal */ }
}

async function openDetail(id) {
  detail.value = await adminApi.getOrder(id)
}

async function openReceipt(taskId) {
  receiptOpen.value = true
  receiptLoading.value = true
  receiptImages.value = []
  try {
    const data = await api(`/tasks/${taskId}`)
    const logs = data.logs || []
    receiptImages.value = logs
      .filter(l => l.action === 'screenshot_uploaded')
      .map(l => {
        let payload = {}
        try { payload = JSON.parse(l.payload_json || '{}') } catch {}
        return { path: resolveFileUrl(payload.path || ''), stage: payload.stage || '', created_at: l.created_at }
      })
      .filter(img => img.path)
  } catch { /* show empty */ }
  finally { receiptLoading.value = false }
}

function openImageFull(path) {
  fullImage.value = path
}

onMounted(() => Promise.all([load(), loadStats(), loadMerchants()]))
</script>
