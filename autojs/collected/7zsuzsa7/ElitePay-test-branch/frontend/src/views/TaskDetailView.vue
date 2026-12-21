<template>
  <div class="stack">
    <div v-if="!taskId" class="panel" style="text-align:center;color:#94a3b8;padding:40px">
      {{ $t('taskDetail.selectTask') }}
    </div>

    <template v-if="task">
      <!-- ══ Header: status + actions ══ -->
      <div class="panel" style="display:flex;align-items:center;gap:12px;flex-wrap:wrap">
        <div style="flex:1">
          <div style="font-size:18px;font-weight:700;margin-bottom:4px">{{ task.task_no }}</div>
          <div style="display:flex;align-items:center;gap:8px">
            <StatusBadge :status="task.status" />
            <span v-if="task.binding_is_protocol"
                  style="font-size:11px;background:#dcfce7;color:#16a34a;padding:2px 6px;border-radius:4px;font-weight:600">
              {{ $t('taskDetail.protocolMode') }}
            </span>
            <span v-else-if="task.protocol_account_id"
                  style="font-size:11px;background:#dbeafe;color:#2563eb;padding:2px 6px;border-radius:4px">
              {{ $t('taskDetail.protocolMode') }}
            </span>
          </div>
        </div>
        <div style="display:flex;gap:8px;flex-wrap:wrap">
          <LoadingButton
            v-if="['manual','pending','running'].includes(task.status)"
            class="primary"
            :loading="acting"
            @click="doAction('success')"
          >{{ $t('payoutTasks.actionSuccess') }}</LoadingButton>
          <LoadingButton
            v-if="['manual','failed'].includes(task.status)"
            :loading="acting"
            @click="doAction('pending')"
          >{{ $t('payoutTasks.actionRetry') }}</LoadingButton>
          <LoadingButton
            v-if="['pending','manual'].includes(task.status) && task.binding_is_protocol"
            class="primary"
            :loading="acting"
            @click="runProtocol"
          >{{ $t('taskDetail.runProtocol') }}</LoadingButton>
          <LoadingButton
            v-if="['pending','manual'].includes(task.status)"
            :loading="acting"
            @click="openBeidouModal"
            style="background:#7c3aed;color:#fff;border-color:#7c3aed"
          >{{ $t('taskDetail.beidouPayout') }}</LoadingButton>
          <LoadingButton
            v-if="['pending','manual'].includes(task.status)"
            :loading="acting"
            @click="openGalaxyModal"
            style="background:#0369a1;color:#fff;border-color:#0369a1"
          >{{ $t('taskDetail.galaxyPayout') }}</LoadingButton>
          <LoadingButton
            v-if="['pending','manual'].includes(task.status)"
            :loading="acting"
            @click="openPgpayModal"
            style="background:#0f766e;color:#fff;border-color:#0f766e"
          >{{ $t('taskDetail.pgpayPayout') }}</LoadingButton>
          <LoadingButton
            v-if="!['success','cancelled'].includes(task.status)"
            class="danger"
            :loading="acting"
            @click="doAction('cancelled')"
          >{{ $t('payoutTasks.actionCancel') }}</LoadingButton>
          <LoadingButton
            v-if="task.notify_url && ['success','failed','cancelled'].includes(task.status)"
            :loading="acting"
            @click="retryCallback"
          >{{ $t('taskDetail.resendCallback') }}</LoadingButton>
          <button
            v-if="task.status === 'success' && receipt"
            class="primary"
            @click="receiptModal = true"
          >{{ $t('taskDetail.receipt') }}</button>
          <button @click="refresh">{{ $t('common.refresh') }}</button>
        </div>
      </div>

      <!-- ══ Result message (highlighted if present) ══ -->
      <div v-if="task.result_message" class="panel"
           :style="{ borderLeft: `4px solid ${task.status === 'success' ? '#16a34a' : task.status === 'failed' ? '#dc2626' : '#d97706'}` }">
        <div style="font-size:12px;font-weight:600;color:#64748b;margin-bottom:4px;text-transform:uppercase">{{ $t('taskDetail.executionResult') }}</div>
        <div style="word-break:break-all">{{ task.result_message }}</div>
      </div>

      <!-- ══ Detail fields ══ -->
      <div class="panel detail-grid">
        <div><strong>{{ $t('payoutTasks.taskNo') }}</strong><span>{{ task.task_no }}</span></div>
        <div><strong>{{ $t('payoutTasks.merchant') }}</strong><span>{{ task.merchant_name || '—' }}</span></div>
        <div><strong>{{ $t('payoutTasks.merchantOrderNo') }}</strong><span>{{ task.merchant_order_no || '—' }}</span></div>
        <div><strong>{{ $t('common.amount') }}</strong><span style="font-weight:600;color:#16a34a">₱{{ money(task.amount) }}</span></div>
        <div><strong>{{ $t('payoutTasks.fee') }}</strong><span>₱{{ money(task.fee) }}</span></div>
        <div><strong>{{ $t('payoutTasks.accountNo') }}</strong><span>{{ task.payout_account_no }}</span></div>
        <div><strong>{{ $t('payoutTasks.accountName') }}</strong><span>{{ task.payout_account_name || '—' }}</span></div>
        <div><strong>{{ $t('taskDetail.bankChannel') }}</strong><span>{{ task.payout_bank_name || '—' }}</span></div>
        <div><strong>{{ $t('payoutTasks.region') }}</strong><span>{{ task.receiver_region || '—' }}</span></div>
        <div><strong>{{ $t('payoutTasks.gpoAccount') }}</strong><span>{{ task.preferred_gpo_code || '—' }}</span></div>
        <div><strong>{{ $t('taskDetail.binding') }}</strong><span>{{ task.protocol_gpo_code || task.protocol_account_id || '—' }}</span></div>
        <div><strong>{{ $t('taskDetail.device') }}</strong><span>{{ task.device_name || task.device_code || '—' }}</span></div>
        <div><strong>{{ $t('payoutTasks.priority') }}</strong><span>{{ task.priority }}</span></div>
        <div><strong>{{ $t('payoutTasks.created') }}</strong><span>{{ formatTime(task.created_at) }}</span></div>
        <div><strong>{{ $t('taskDetail.claimedAt') }}</strong><span>{{ formatTime(task.claimed_at) }}</span></div>
        <div><strong>{{ $t('taskDetail.submittedAt') }}</strong><span>{{ formatTime(task.submitted_at) }}</span></div>
        <div><strong>{{ $t('payoutTasks.finished') }}</strong><span>{{ formatTime(task.finished_at) }}</span></div>
        <div v-if="task.remark" style="grid-column:1/-1"><strong>{{ $t('common.remark') }}</strong><span>{{ task.remark }}</span></div>
        <div v-if="task.notify_url" style="grid-column:1/-1">
          <strong>{{ $t('taskDetail.callbackUrl') }}</strong>
          <span style="display:flex;align-items:center;gap:8px;flex-wrap:wrap">
            <code style="font-size:11px;word-break:break-all">{{ task.notify_url }}</code>
            <span :style="{
              fontSize:'11px', padding:'2px 8px', borderRadius:'4px', fontWeight:600,
              background: task.callback_status==='success' ? '#dcfce7' : task.callback_status==='failed' ? '#fee2e2' : task.callback_status==='pending' ? '#fef9c3' : '#f1f5f9',
              color: task.callback_status==='success' ? '#16a34a' : task.callback_status==='failed' ? '#dc2626' : task.callback_status==='pending' ? '#b45309' : '#64748b'
            }">{{ callbackStatusLabel(task.callback_status) }}</span>
            <span v-if="task.callback_attempts > 0" style="font-size:11px;color:#94a3b8">{{ $t('taskDetail.callbackAttempts', { n: task.callback_attempts }) }}</span>
          </span>
        </div>
      </div>

      <!-- ══ Task Logs ══ -->
      <div class="panel">
        <h2 style="margin-bottom:12px">{{ $t('taskDetail.executionLogs') }}</h2>
        <div v-if="!logs.length" style="color:#94a3b8;padding:8px 0">{{ $t('taskDetail.noLogs') }}</div>
        <div v-for="log in logs" :key="log.id" class="log-row"
             style="display:grid;grid-template-columns:140px 120px 1fr;gap:8px;padding:6px 0;border-bottom:1px solid #f1f5f9;font-size:13px">
          <span style="color:#64748b;font-size:12px">{{ formatTime(log.created_at) }}</span>
          <strong style="color:#1e293b">{{ log.action }}</strong>
          <span style="color:#475569;word-break:break-all">{{ log.message || '—' }}</span>
        </div>
      </div>
    </template>
  </div>

  <!-- Beidou 代付 Modal -->
  <div v-if="beidouModal.show" class="modal-overlay" @click.self="beidouModal.show = false">
    <div class="modal" style="width:min(420px,92vw)">
      <h3>{{ $t('taskDetail.beidouModalTitle') }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('payoutTasks.taskNo') }}: <strong>{{ task?.task_no }}</strong></div>
        <div>{{ $t('payoutTasks.accountNo') }}: <code>{{ task?.payout_account_no }}</code></div>
        <div>{{ $t('common.amount') }}: <strong style="color:#111827">₱{{ task?.amount }}</strong></div>
      </div>
      <div style="display:grid;gap:10px">
        <label>{{ $t('taskDetail.beidouSelectCred') }} <span style="color:#dc2626">*</span>
          <select v-model="beidouModal.credential_id">
            <option value="">{{ $t('gateway.selectProvider') }}</option>
            <option v-for="c in beidouCreds" :key="c.id" :value="c.id">
              {{ c.label }}{{ c.external_id ? ` (merchantId: ${c.external_id})` : '' }}
            </option>
          </select>
        </label>
        <div v-if="!beidouCreds.length" style="font-size:12px;color:#dc2626">{{ $t('taskDetail.beidouNoCreds') }}</div>
        <div v-if="beidouModal.error" style="color:#dc2626;font-size:13px">{{ beidouModal.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="beidouModal.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="beidouModal.saving" @click="runBeidou">{{ $t('common.submit') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- Galaxy 代付 Modal -->
  <div v-if="galaxyModal.show" class="modal-overlay" @click.self="galaxyModal.show = false">
    <div class="modal" style="width:min(420px,92vw)">
      <h3>{{ $t('taskDetail.galaxyModalTitle') }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('payoutTasks.taskNo') }}: <strong>{{ task?.task_no }}</strong></div>
        <div>{{ $t('payoutTasks.accountNo') }}: <code>{{ task?.payout_account_no }}</code></div>
        <div>{{ $t('common.amount') }}: <strong style="color:#111827">₱{{ task?.amount }}</strong></div>
      </div>
      <div style="display:grid;gap:10px">
        <label>{{ $t('taskDetail.galaxySelectCred') }} <span style="color:#dc2626">*</span>
          <select v-model="galaxyModal.credential_id">
            <option value="">{{ $t('gateway.selectProvider') }}</option>
            <option v-for="c in galaxyCreds" :key="c.id" :value="c.id">
              {{ c.label }}{{ c.external_id ? ` (merchant: ${c.external_id})` : '' }}
            </option>
          </select>
        </label>
        <div v-if="!galaxyCreds.length" style="font-size:12px;color:#dc2626">{{ $t('taskDetail.galaxyNoCreds') }}</div>
        <div v-if="galaxyModal.error" style="color:#dc2626;font-size:13px">{{ galaxyModal.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="galaxyModal.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="galaxyModal.saving" @click="runGalaxy">{{ $t('common.submit') }}</LoadingButton>
        </div>
      </div>
    </div>
  </div>

  <!-- PGPay 代付 Modal -->
  <div v-if="pgpayModal.show" class="modal-overlay" @click.self="pgpayModal.show = false">
    <div class="modal" style="width:min(420px,92vw)">
      <h3>{{ $t('taskDetail.pgpayModalTitle') }}</h3>
      <div style="background:#f8fafc;border-radius:6px;padding:10px 12px;font-size:13px;margin:10px 0 14px;display:grid;gap:4px">
        <div>{{ $t('payoutTasks.taskNo') }}: <strong>{{ task?.task_no }}</strong></div>
        <div>{{ $t('payoutTasks.accountNo') }}: <code>{{ task?.payout_account_no }}</code></div>
        <div>{{ $t('common.amount') }}: <strong style="color:#111827">₱{{ task?.amount }}</strong></div>
      </div>
      <div style="display:grid;gap:10px">
        <label>{{ $t('taskDetail.pgpaySelectCred') }} <span style="color:#dc2626">*</span>
          <select v-model="pgpayModal.credential_id">
            <option value="">{{ $t('gateway.selectProvider') }}</option>
            <option v-for="c in pgpayCreds" :key="c.id" :value="c.id">
              {{ c.label }}{{ c.external_id ? ` (${c.external_id})` : '' }}
            </option>
          </select>
        </label>
        <div v-if="!pgpayCreds.length" style="font-size:12px;color:#dc2626">{{ $t('taskDetail.pgpayNoCreds') }}</div>
        <div v-if="pgpayModal.error" style="color:#dc2626;font-size:13px">{{ pgpayModal.error }}</div>
        <div class="modal-footer" style="padding:0">
          <button @click="pgpayModal.show = false">{{ $t('common.cancel') }}</button>
          <LoadingButton class="primary" :loading="pgpayModal.saving" @click="runPgpay">{{ $t('common.submit') }}</LoadingButton>
        </div>
      </div>
    </div>

    <!-- ══ Receipt Modal ══ -->
    <div v-if="receiptModal && receipt" class="modal-overlay" @click.self="receiptModal = false">
      <PayoutReceipt :receipt="receipt" @close="receiptModal = false" />
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import PayoutReceipt from '../components/PayoutReceipt.vue'
import { api } from '../api'
import { adminApi } from '../api/admin.js'
import { useToast } from '../toast'
import StatusBadge from '../components/StatusBadge.vue'
import LoadingButton from '../components/LoadingButton.vue'

const props = defineProps({ taskId: Number })
const { t } = useI18n()
const { toast } = useToast()
const task = ref(null)
const logs = ref([])
const acting = ref(false)
const beidouCreds = ref([])
const beidouModal = ref({ show: false, saving: false, credential_id: '', error: '' })
const galaxyCreds = ref([])
const galaxyModal = ref({ show: false, saving: false, credential_id: '', error: '' })
const pgpayCreds = ref([])
const pgpayModal = ref({ show: false, saving: false, credential_id: '', error: '' })

// ── Receipt (GPO Pa-Cash In) ──
const receiptModal = ref(false)
const receipt = computed(() => {
  const raw = task.value?.gpo_receipt_json
  if (!raw) return null
  try { const r = typeof raw === 'string' ? JSON.parse(raw) : raw; return r?.orderNo ? r : null } catch { return null }
})

function formatTime(value) {
  if (!value) return '—'
  return new Date(value).toLocaleString(undefined, { month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit' })
}

function money(value) {
  return Number(value || 0).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

async function refresh() {
  if (!props.taskId) return
  try {
    const data = await api(`/tasks/${props.taskId}`)
    task.value = data.task
    logs.value = data.logs || []
  } catch (err) {
    toast(err.message, 'error')
  }
}

async function runProtocol() {
  if (!confirm(t('taskDetail.confirmRunProtocol', { no: task.value?.task_no }))) return
  acting.value = true
  try {
    const data = await adminApi.executeProtocolTask(props.taskId)
    toast(t('taskDetail.protocolDone', { status: data.status, message: data.message }), data.status === 'success' ? 'success' : 'error')
    await refresh()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    acting.value = false
  }
}

async function doAction(targetStatus) {
  const labels = {
    success: t('payoutTasks.actionSuccess'),
    pending: t('payoutTasks.actionRetry'),
    cancelled: t('payoutTasks.actionCancel')
  }
  if (!confirm(t('payoutTasks.confirmAction', { action: labels[targetStatus], no: task.value?.task_no }))) return
  acting.value = true
  try {
    if (targetStatus === 'success') {
      await adminApi.forceCompleteTask(props.taskId, { remark: t('payoutTasks.actionSuccess') })
    } else if (targetStatus === 'cancelled') {
      await adminApi.forceCancelTask(props.taskId, { remark: t('payoutTasks.actionCancel') })
    } else {
      await adminApi.requeueTask(props.taskId, { remark: t('payoutTasks.actionRetry') })
    }
    toast(t('payoutTasks.actionDone'), 'success')
    await refresh()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    acting.value = false
  }
}

function callbackStatusLabel(s) {
  return {
    none: t('payoutTasks.cbNone'),
    pending: t('payoutTasks.cbPending'),
    success: t('payoutTasks.cbSuccess'),
    failed: t('payoutTasks.cbFailed')
  }[s] || s || '—'
}

async function retryCallback() {
  acting.value = true
  try {
    await adminApi.retryPayoutCallback(props.taskId)
    toast(t('taskDetail.callbackResent'), 'success')
    await refresh()
  } catch (err) {
    toast(err.message, 'error')
  } finally {
    acting.value = false
  }
}

function openBeidouModal() {
  Object.assign(beidouModal.value, { show: true, saving: false, credential_id: '', error: '' })
}

async function runBeidou() {
  if (!beidouModal.value.credential_id) {
    beidouModal.value.error = t('taskDetail.selectCredRequired')
    return
  }
  beidouModal.value.saving = true
  beidouModal.value.error  = ''
  try {
    const data = await adminApi.executeBeidouTask(props.taskId, { credential_id: beidouModal.value.credential_id })
    toast(t('taskDetail.providerPayoutResult', { provider: t('taskDetail.beidouPayout'), msg: data.message || data.status }), data.status === 'running' ? 'success' : 'error')
    beidouModal.value.show = false
    await refresh()
  } catch (err) {
    beidouModal.value.error = err.message
  } finally {
    beidouModal.value.saving = false
  }
}

function openGalaxyModal() {
  Object.assign(galaxyModal.value, { show: true, saving: false, credential_id: '', error: '' })
}

async function runGalaxy() {
  if (!galaxyModal.value.credential_id) {
    galaxyModal.value.error = t('taskDetail.selectCredRequired')
    return
  }
  galaxyModal.value.saving = true
  galaxyModal.value.error  = ''
  try {
    const data = await adminApi.executeGalaxyTask(props.taskId, { credential_id: galaxyModal.value.credential_id })
    toast(t('taskDetail.providerPayoutResult', { provider: t('taskDetail.galaxyPayout'), msg: data.message || data.status }), data.status === 'running' ? 'success' : 'error')
    galaxyModal.value.show = false
    await refresh()
  } catch (err) {
    galaxyModal.value.error = err.message
  } finally {
    galaxyModal.value.saving = false
  }
}

function openPgpayModal() {
  Object.assign(pgpayModal.value, { show: true, saving: false, credential_id: '', error: '' })
}

async function runPgpay() {
  if (!pgpayModal.value.credential_id) {
    pgpayModal.value.error = t('taskDetail.selectCredRequired')
    return
  }
  pgpayModal.value.saving = true
  pgpayModal.value.error  = ''
  try {
    const data = await adminApi.executePgpayTask(props.taskId, { credential_id: pgpayModal.value.credential_id })
    toast(t('taskDetail.providerPayoutResult', { provider: t('taskDetail.pgpayPayout'), msg: data.message || data.status }), data.status === 'running' ? 'success' : 'error')
    pgpayModal.value.show = false
    await refresh()
  } catch (err) {
    pgpayModal.value.error = err.message
  } finally {
    pgpayModal.value.saving = false
  }
}

onMounted(async () => {
  try {
    const rows = await adminApi.getGatewayCredentials({})
    const all = Array.isArray(rows) ? rows : []
    beidouCreds.value = all.filter(c => c.provider_code === 'beidou')
    galaxyCreds.value = all.filter(c => c.provider_code === 'galaxy')
    pgpayCreds.value = all.filter(c => c.provider_code === 'pgpay')
  } catch (_) {}
})

watch(() => props.taskId, refresh, { immediate: true })
defineExpose({ refresh })
</script>
