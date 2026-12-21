<template>
  <div class="stack">

    <!-- ══ Stats ══ -->
    <div class="stat-cards">
      <div class="stat-card"><div class="stat-value">{{ total }}</div><div class="stat-label">{{ $t('topups.total') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#d97706">{{ list.filter(t=>['pending','waiting_payment','paid_submitted'].includes(t.status)).length }}</div><div class="stat-label">{{ $t('topups.pending') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#6d28d9">{{ list.filter(t=>t.status==='partial').length }}</div><div class="stat-label">{{ $t('topups.partial') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#16a34a">{{ list.filter(t=>t.status==='confirmed'||t.status==='success').length }}</div><div class="stat-label">{{ $t('topups.success') }}</div></div>
      <div class="stat-card"><div class="stat-value" style="color:#dc2626">{{ list.filter(t=>['failed','cancelled','expired'].includes(t.status)).length }}</div><div class="stat-label">{{ $t('topups.failedCancelled') }}</div></div>
    </div>

    <!-- ══ Toolbar ══ -->
    <div class="panel table-toolbar">
      <button class="primary" @click="openCreate">{{ $t('topups.createTopup') }}</button>
      <button @click="load">{{ $t('common.refresh') }}</button>
      <select v-model="filters.status" style="max-width:160px" @change="search">
        <option value="">{{ $t('common.allStatus') }}</option>
        <option v-for="s in STATUSES" :key="s.value" :value="s.value">{{ s.label }}</option>
      </select>
      <select v-model="filters.merchant_id" style="max-width:160px" @change="search">
        <option value="">{{ $t('topups.allMerchants') }}</option>
        <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
      </select>
      <button @click="search">{{ $t('common.search') }}</button>
    </div>

    <!-- ══ Table ══ -->
    <div class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('topups.topupNo') }}</th>
            <th>{{ $t('topups.merchant') }}</th>
            <th>{{ $t('topups.paymentMethod') }}</th>
            <th>{{ $t('topups.colTopupAmount') }}</th>
            <th>{{ $t('topups.feeLabel') }}</th>
            <th>{{ $t('topups.colCredit') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('common.createdAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!list.length">
            <td colspan="9" style="text-align:center;color:#94a3b8;padding:32px">{{ $t('topups.noTopupsFound') }}</td>
          </tr>
          <tr v-for="t in list" :key="t.id">
            <td><code style="font-size:12px">{{ t.topup_no }}</code></td>
            <td style="font-size:13px">{{ t.merchant_name }}</td>
            <td>
              <span v-if="t.payment_method === 'USDT'" style="font-size:11px;background:#d1fae5;color:#065f46;padding:2px 6px;border-radius:4px;font-weight:600">USDT</span>
              <span v-else style="font-size:11px;background:#dbeafe;color:#1e40af;padding:2px 6px;border-radius:4px;font-weight:600">PHP</span>
            </td>
            <td style="font-weight:600">₱{{ Number(t.received_amount ?? t.amount ?? 0).toFixed(2) }}</td>
            <td style="color:#e11d48">{{ t.fee_amount != null ? '₱' + Number(t.fee_amount).toFixed(2) : '—' }}</td>
            <td style="font-weight:600;color:#0f766e">{{ t.credit_amount != null ? '₱' + Number(t.credit_amount).toFixed(2) : '—' }}</td>
            <td><StatusBadge :status="normalizeStatus(t.status)" /></td>
            <td style="font-size:12px;color:#64748b">{{ fmtDate(t.created_at) }}</td>
            <td style="white-space:nowrap">
              <button style="font-size:12px;padding:3px 8px" @click="openDetail(t)">{{ $t('common.actions') }}</button>
              <button style="font-size:12px;padding:3px 8px;margin-left:6px;color:#b45309;border-color:#fcd34d" @click="openCorrect(t)">{{ $t('topups.correct') }}</button>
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

  <!-- ══ Create Modal ══ -->
  <div v-if="showCreate" class="modal-overlay" @click.self="showCreate = false">
    <div class="modal" style="width:min(440px,92vw)">
      <h3>{{ $t('topups.createTitle') }}</h3>
      <div style="display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:14px">
        <label style="grid-column:1/-1">{{ $t('topups.merchant') }} <span style="color:#dc2626">*</span>
          <select v-model="newT.merchant_id">
            <option value="">{{ $t('topups.selectMerchant') }}</option>
            <option v-for="m in merchants" :key="m.id" :value="m.id">{{ m.merchant_name }}</option>
          </select>
        </label>
        <label>{{ $t('topups.receivedAmount') }} <span style="color:#dc2626">*</span><input v-model.number="newT.amount" type="number" step="0.01" min="0" /></label>
        <label>{{ $t('topups.paymentMethod') }}
          <select v-model="newT.payment_method">
            <option value="PHP">{{ $t('topups.currencyPHP') }}</option>
            <option value="COINS">Coins</option>
            <option value="PAYMONGO">PayMongo</option>
          </select>
        </label>
        <div v-if="newT.payment_method==='COINS'" style="grid-column:1/-1;padding:8px 12px;background:#fffbeb;border:1px solid #fde68a;border-radius:6px;font-size:12px;color:#92400e">
          {{ $t('topups.coinsAdminHint') }}
        </div>
        <div v-else-if="newT.payment_method==='PAYMONGO'" style="grid-column:1/-1;padding:8px 12px;background:#fffbeb;border:1px solid #fde68a;border-radius:6px;font-size:12px;color:#92400e">
          {{ $t('topups.paymongoAdminHint') }}
        </div>
        <div v-if="topupPreview" style="grid-column:1/-1;padding:8px 12px;background:#f0fdfa;border:1px solid #99f6e4;border-radius:6px;font-size:13px">
          {{ $t('topups.receivedAmount') }} <b>₱{{ topupPreview.amt.toFixed(2) }}</b>
          − {{ $t('topups.feeLabel') }} <b style="color:#e11d48">₱{{ topupPreview.fee.toFixed(2) }}</b> ({{ (topupPreview.rate*100).toFixed(2) }}%)
          = {{ $t('topups.creditLabel') }} <b style="color:#0f766e">₱{{ topupPreview.net.toFixed(2) }}</b>
        </div>
        <label>{{ $t('common.currency') }}<input v-model.trim="newT.currency" /></label>
        <label style="grid-column:1/-1">{{ $t('common.remark') }}<input v-model.trim="newT.remark" /></label>
        <div class="modal-footer" style="grid-column:1/-1;padding:0">
          <button @click="showCreate = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="creating" @click="doCreate">{{ $t('common.create') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- ══ Detail Modal ══ -->
  <div v-if="detail" class="modal-overlay" @click.self="detail = null">
    <div class="modal" style="width:min(820px,95vw)">
      <!-- Slim header -->
      <div style="display:flex;align-items:center;gap:12px;padding-bottom:12px;border-bottom:1px solid #e2e8f0;margin-bottom:14px;flex-wrap:wrap">
        <code style="font-size:13px;font-weight:600">{{ detail.topup_no }}</code>
        <span style="font-size:13px;color:#64748b">{{ detail.merchant_name }}</span>
        <span style="font-weight:700;color:#0f766e">₱{{ Number(detail.amount).toFixed(2) }}</span>
        <StatusBadge :status="normalizeStatus(detail.status)" />
        <span style="margin-left:auto;font-size:12px;color:#94a3b8">{{ $t('topups.expire') }}: {{ fmtDate(detail.expire_at) }}</span>
      </div>

      <!-- USDT topup info panel -->
      <template v-if="detail.payment_method === 'USDT'">
        <div style="background:#f0fdf4;border:1px solid #bbf7d0;border-radius:8px;padding:14px 16px;margin-bottom:14px">
          <div style="font-weight:600;font-size:13px;color:#15803d;margin-bottom:10px">{{ $t('topups.currencyUSDT') }}</div>
          <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px 16px;font-size:13px">
            <div><span style="color:#64748b">{{ $t('topups.usdtAmountLabel').replace(' *','') }}</span><br><strong>{{ Number(detail.usdt_amount).toFixed(6) }} USDT</strong></div>
            <div><span style="color:#64748b">{{ $t('topups.usdtRate') }}</span><br><strong>1 USDT = ₱{{ Number(detail.usdt_rate).toFixed(4) }}</strong></div>
            <div style="grid-column:1/-1">
              <span style="color:#64748b">{{ $t('topups.usdtTxHash') }}</span><br>
              <code v-if="detail.usdt_tx_hash" style="font-size:11px;word-break:break-all">{{ detail.usdt_tx_hash }}</code>
              <span v-else style="color:#d97706;font-size:12px">⏳ Waiting chain confirmation…</span>
            </div>
          </div>
        </div>
        <!-- Cancel pending USDT order -->
        <template v-if="!['success','failed','cancelled','expired'].includes(detail.status)">
          <div style="border-top:1px solid #e2e8f0;margin:14px 0 10px;font-weight:600;font-size:13px">{{ $t('topups.actionsSection') }}</div>
          <label>{{ $t('common.remark') }}<input v-model.trim="remark" :placeholder="$t('topups.cancelRemark')" /></label>
          <div style="margin-top:10px">
            <LoadingButton class="danger" :loading="rejecting" @click="doReject">{{ $t('topups.cancelTopup') }}</LoadingButton>
          </div>
        </template>
      </template>

      <!-- Multi-card bank items (GPO flow) -->
      <template v-if="Array.isArray(detail.bank_items) && detail.bank_items.length && detail.payment_method !== 'USDT'">
        <div style="font-weight:600;font-size:13px;margin-bottom:8px">{{ $t('topups.bankItems') }}</div>
        <div style="overflow-x:auto">
          <table style="width:100%;font-size:13px;border-collapse:collapse">
            <thead>
              <tr style="background:#f8fafc">
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">#</th>
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">{{ $t('topups.bank') }}</th>
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">{{ $t('topups.accountName') }}</th>
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">{{ $t('topups.accountNoLabel') }}</th>
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">{{ $t('common.amount') }}</th>
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">{{ $t('common.status') }}</th>
                <th style="padding:7px 10px;text-align:left;border:1px solid #e2e8f0">{{ $t('topups.receipt') }}</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(item, idx) in detail.bank_items" :key="item.id || idx">
                <td style="padding:7px 10px;border:1px solid #e2e8f0">{{ idx + 1 }}</td>
                <td style="padding:7px 10px;border:1px solid #e2e8f0">{{ item.bank_name }}</td>
                <td style="padding:7px 10px;border:1px solid #e2e8f0">{{ item.account_name || '—' }}</td>
                <td style="padding:7px 10px;border:1px solid #e2e8f0;font-family:monospace">{{ item.account_no }}</td>
                <td style="padding:7px 10px;border:1px solid #e2e8f0;font-weight:600">₱{{ Number(item.allocated_amount || 0).toFixed(2) }}</td>
                <td style="padding:7px 10px;border:1px solid #e2e8f0"><StatusBadge :status="item.status" /></td>
                <td style="padding:7px 10px;border:1px solid #e2e8f0">
                  <button v-if="item.payment_proof_url" class="receipt-link-btn" @click="openReceiptPreview(item.payment_proof_url)">{{ $t('topups.viewReceipt') }}</button>
                  <span v-else style="color:#94a3b8;font-size:12px">—</span>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </template>

      <!-- Legacy: manual assign bank (only when no GPO bank_items and not USDT) -->
      <template v-else-if="detail.payment_method !== 'USDT' && ['pending', 'waiting_payment'].includes(detail.status)">
        <div style="border-top:1px solid #e2e8f0;margin:14px 0 10px;font-weight:600;font-size:13px">{{ $t('topups.assignBank') }}</div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label>{{ $t('topups.bankName') }}<input v-model.trim="bank.assigned_bank_name" /></label>
          <label>{{ $t('topups.accountName') }}<input v-model.trim="bank.assigned_account_name" /></label>
          <label>{{ $t('topups.accountNoLabel') }}<input v-model.trim="bank.assigned_account_no" /></label>
          <label>{{ $t('topups.phone') }}<input v-model.trim="bank.assigned_receiver_phone" /></label>
          <div style="grid-column:1/-1">
            <LoadingButton class="primary" :loading="assigning" @click="doAssignBank">{{ $t('topups.assignBankBtn') }}</LoadingButton>
          </div>
        </div>
      </template>

      <!-- Confirm / Reject (PHP flow only — USDT is auto-confirmed on-chain) -->
      <template v-if="detail.payment_method !== 'USDT' && !['success','failed','cancelled','expired'].includes(detail.status)">
        <div style="border-top:1px solid #e2e8f0;margin:14px 0 10px;font-weight:600;font-size:13px">{{ $t('topups.actionsSection') }}</div>
        <label>{{ $t('common.remark') }}<input v-model.trim="remark" /></label>
        <div style="display:flex;gap:8px;margin-top:10px">
          <LoadingButton class="primary" :loading="confirming" @click="doConfirm">{{ $t('topups.confirmTopup') }}</LoadingButton>
          <LoadingButton class="danger" :loading="rejecting" @click="doReject">{{ $t('topups.rejectTopup') }}</LoadingButton>
        </div>
      </template>

      <div class="modal-footer">
        <button @click="detail = null">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- Receipt Preview Modal -->
  <div v-if="receiptPreview.open" class="modal-overlay" @click.self="receiptPreview.open = false">
    <div class="modal receipt-preview-modal">
      <div style="display:flex;align-items:center;justify-content:space-between;margin-bottom:12px">
        <span style="font-weight:600;font-size:14px">{{ $t('topups.viewReceipt') }}</span>
        <button @click="receiptPreview.open = false">{{ $t('common.close') }}</button>
      </div>
      <div class="receipt-preview-frame">
        <img v-if="receiptPreview.type === 'image'" :src="receiptPreview.url" alt="receipt" />
        <iframe v-else-if="receiptPreview.type === 'pdf'" :src="receiptPreview.url" title="receipt" />
        <div v-else style="min-height:60vh;display:grid;place-items:center;color:#64748b">
          <a :href="receiptPreview.url" target="_blank" rel="noreferrer">{{ $t('common.open') }}</a>
        </div>
      </div>
      <div class="modal-footer">
        <a :href="receiptPreview.url" target="_blank" rel="noreferrer">{{ $t('common.open') }}</a>
        <button @click="receiptPreview.open = false">{{ $t('common.close') }}</button>
      </div>
    </div>
  </div>

  <!-- ══ Correct Modal(临时更正工具) ══ -->
  <div v-if="correctForm.open" class="modal-overlay" @click.self="correctForm.open = false">
    <div class="modal" style="width:min(420px,92vw)">
      <h3>{{ $t('topups.correctTitle') }}</h3>
      <code style="font-size:12px;color:#64748b">{{ correctForm.topup_no }}</code>
      <div style="margin-top:6px;padding:8px 12px;background:#fffbeb;border:1px solid #fde68a;border-radius:6px;font-size:12px;color:#92400e">
        {{ $t('topups.correctHint') }}
      </div>
      <div style="display:grid;gap:12px;margin-top:14px">
        <label>{{ $t('topups.correctReceived') }}
          <input v-model.number="correctForm.received_amount" type="number" step="0.01" min="0" />
        </label>
        <label>{{ $t('topups.correctCredit') }}
          <input v-model.number="correctForm.credit_amount" type="number" step="0.01" min="0" />
        </label>
        <div style="padding:8px 12px;background:#f0fdfa;border:1px solid #99f6e4;border-radius:6px;font-size:13px">
          {{ $t('topups.correctFeePreview') }} =
          <b style="color:#e11d48">₱{{ correctFeePreview.toFixed(2) }}</b>
        </div>
        <div class="modal-footer" style="padding:0">
          <button @click="correctForm.open = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="correcting" @click="doCorrect">{{ $t('common.save') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import StatusBadge from '../../components/StatusBadge.vue'
import LoadingButton from '../../components/LoadingButton.vue'
import { adminApi, resolveFileUrl } from '../../api/admin.js'
import { useToast } from '../../toast.js'

const { t } = useI18n()
const { toast } = useToast()

const STATUS_KEYS = ['pending', 'waiting_payment', 'paid_submitted', 'partial', 'confirmed', 'cancelled', 'expired']
const STATUSES = computed(() => STATUS_KEYS.map(v => ({ value: v, label: t(`status.${v}`) })))

function normalizeStatus(s) {
  if (s === 'success') return 'confirmed'
  if (s === 'failed')  return 'cancelled'
  return s
}

const list = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(20)
const totalPages = computed(() => Math.max(1, Math.ceil(total.value / pageSize.value)))
const merchants = ref([])

const filters = reactive({ status: '', merchant_id: '' })
const showCreate = ref(false)
const creating = ref(false)
const confirming = ref(false)
const rejecting = ref(false)
const assigning = ref(false)

const newT = reactive({ merchant_id: '', amount: '', currency: 'PHP', remark: '', payment_method: 'PHP' })

// 内充预览:实收金额 - 手续费(商户内充费率) = 实际上分
const topupPreview = computed(() => {
  const amt = Number(newT.amount) || 0
  const m = merchants.value.find(x => Number(x.id) === Number(newT.merchant_id))
  if (!amt || !m) return null
  const rate = Number(m.topup_fee_rate) || 0
  const fee = Math.round(amt * rate * 100) / 100
  const net = Math.round((amt - fee) * 100) / 100
  return { amt, rate, fee, net }
})
const detail = ref(null)
const remark = ref('')
// 临时更正工具:只改内充金额/上分金额,不动余额
const correctForm = reactive({ open: false, id: null, topup_no: '', received_amount: 0, credit_amount: 0 })
const correcting = ref(false)
const correctFeePreview = computed(() => {
  const fee = (Number(correctForm.received_amount) || 0) - (Number(correctForm.credit_amount) || 0)
  return Math.round(fee * 100) / 100
})
const bank = reactive({ assigned_bank_name: '', assigned_account_name: '', assigned_account_no: '', assigned_receiver_phone: '' })
const receiptPreview = ref({ open: false, url: '', type: 'unknown' })

function fmtDate(d) { return d ? new Date(d).toLocaleString() : '—' }
function search() { page.value = 1; load() }
function goPage(p) { page.value = p; load() }

function openCreate() {
  Object.assign(newT, { merchant_id: '', amount: '', currency: 'PHP', remark: '', payment_method: 'PHP' })
  showCreate.value = true
}

async function load() {
  try {
    const q = { page: page.value, page_size: pageSize.value }
    if (filters.status) q.status = filters.status
    if (filters.merchant_id) q.merchant_id = filters.merchant_id
    const data = await adminApi.topups(q)
    list.value = data.list
    total.value = data.total
  } catch (e) { toast(e.message, 'error') }
}

async function loadMerchants() {
  try {
    const data = await adminApi.merchants({ page_size: 200 })
    merchants.value = data.list || []
  } catch { /* non-fatal */ }
}

async function doCreate() {
  if (!newT.merchant_id) return toast(t('topups.selectMerchantRequired'), 'warning')
  if (!newT.amount || newT.amount <= 0) return toast(t('topups.amountRequired'), 'warning')
  creating.value = true
  try {
    const data = await adminApi.createTopup(newT)
    if (data.payment_method === 'COINS' || data.payment_method === 'PAYMONGO') {
      if (data.assigned_account_no) toast(t('topups.coinsAssigned', { acc: data.assigned_account_no }), 'success')
      else toast(data.message || t('topups.createMsg', { no: data.topup_no }), 'warning')
    } else {
      toast(t('topups.createMsg', { no: data.topup_no }), 'success')
    }
    showCreate.value = false
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { creating.value = false }
}

async function openDetail(t) {
  try {
    detail.value = await adminApi.getTopup(t.id)
    remark.value = ''
    Object.assign(bank, {
      assigned_bank_name: t.assigned_bank_name || '',
      assigned_account_name: t.assigned_account_name || '',
      assigned_account_no: t.assigned_account_no || '',
      assigned_receiver_phone: t.assigned_receiver_phone || ''
    })
  } catch (e) { toast(e.message, 'error') }
}

function openCorrect(row) {
  const received = Number(row.received_amount ?? row.amount ?? 0)
  const credit = row.credit_amount != null ? Number(row.credit_amount) : received
  Object.assign(correctForm, {
    open: true,
    id: row.id,
    topup_no: row.topup_no,
    received_amount: Math.round(received * 100) / 100,
    credit_amount: Math.round(credit * 100) / 100,
  })
}

async function doCorrect() {
  const received = Number(correctForm.received_amount) || 0
  const credit = Number(correctForm.credit_amount) || 0
  if (credit > received) return toast(t('topups.correctInvalid'), 'warning')
  correcting.value = true
  try {
    await adminApi.correctTopup(correctForm.id, { received_amount: received, credit_amount: credit })
    toast(t('topups.correctSaved'), 'success')
    correctForm.open = false
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { correcting.value = false }
}

async function doAssignBank() {
  assigning.value = true
  try {
    await adminApi.assignBank(detail.value.id, bank)
    detail.value = await adminApi.getTopup(detail.value.id)
    toast(t('topups.bankAssigned'), 'success')
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { assigning.value = false }
}

async function doConfirm() {
  if (!confirm(t('topups.confirmMsg'))) return
  confirming.value = true
  try {
    await adminApi.confirmTopup(detail.value.id, { remark: remark.value })
    toast(t('topups.topupConfirmed'), 'success')
    detail.value = null
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { confirming.value = false }
}

async function doReject() {
  if (!confirm(t('topups.rejectTopup'))) return
  rejecting.value = true
  try {
    await adminApi.rejectTopup(detail.value.id, { remark: remark.value })
    toast(t('topups.topupRejected'), 'success')
    detail.value = null
    await load()
  } catch (e) { toast(e.message, 'error') }
  finally { rejecting.value = false }
}

function guessReceiptType(url) {
  const lower = String(url || '').toLowerCase()
  if (lower.match(/\.(png|jpe?g|gif|webp|bmp|svg)(\?|#|$)/)) return 'image'
  if (lower.match(/\.pdf(\?|#|$)/)) return 'pdf'
  return 'unknown'
}

function openReceiptPreview(path) {
  const url = resolveFileUrl(path)
  receiptPreview.value = { open: true, url, type: guessReceiptType(url) }
}

onMounted(() => Promise.all([load(), loadMerchants()]))
</script>

<style scoped>
.receipt-link-btn {
  border: 0;
  background: transparent;
  color: #3b82f6;
  text-decoration: underline;
  padding: 0;
  font-size: 12px;
  cursor: pointer;
}

.receipt-preview-modal {
  width: min(920px, 96vw);
  max-width: 920px;
}

.receipt-preview-frame {
  width: 100%;
  min-height: 60vh;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  overflow: hidden;
  background: #0f172a;
}

.receipt-preview-frame img,
.receipt-preview-frame iframe {
  display: block;
  width: 100%;
  height: 60vh;
  border: 0;
  background: #fff;
  object-fit: contain;
}
</style>
