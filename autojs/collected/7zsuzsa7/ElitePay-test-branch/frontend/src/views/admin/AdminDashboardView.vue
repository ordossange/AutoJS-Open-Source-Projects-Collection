<template>
  <div class="stack">

    <!-- ══ Emergency Site Switch ══ -->
    <div class="panel site-switch" :class="siteEnabled ? 'on' : 'off'">
      <div class="site-dot"></div>
      <div class="site-text">
        <div class="site-title">{{ $t('adminDashboard.siteSwitchTitle') }}</div>
        <div class="site-desc">
          {{ siteEnabled ? $t('adminDashboard.siteDescOn') : $t('adminDashboard.siteDescOff') }}
        </div>
      </div>
      <button
        :class="siteEnabled ? 'btn-danger' : 'btn-success'"
        class="site-btn"
        :disabled="siteToggling"
        @click="toggleSite"
      >
        {{ siteToggling ? $t('adminDashboard.siteToggling') : (siteEnabled ? $t('adminDashboard.siteCloseBtn') : $t('adminDashboard.siteOpenBtn')) }}
      </button>
    </div>

    <!-- ══ Load error banner ══ -->
    <div v-if="error" class="panel load-error">
      <span>{{ $t('adminDashboard.loadError') }}：{{ error }}</span>
      <button @click="load">{{ $t('adminDashboard.retry') }}</button>
    </div>

    <!-- ══ Payout Task Stats (GPO 代付) ══ -->
    <div>
      <div class="section-label">{{ $t('adminDashboard.payoutTasks') }}</div>
      <div class="stat-cards" :class="{ loading }" style="margin-top:8px">
        <RouterLink class="stat-card clickable" to="/ops/tasks?status=pending">
          <div class="stat-value">{{ d.tasks.pending }}</div>
          <div class="stat-label">{{ $t('adminDashboard.pending') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/tasks?status=running">
          <div class="stat-value v-blue">{{ d.tasks.running }}</div>
          <div class="stat-label">{{ $t('adminDashboard.running') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/tasks?status=manual">
          <div class="stat-value v-amber">{{ d.tasks.manual }}</div>
          <div class="stat-label">{{ $t('adminDashboard.manual') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/tasks?status=success">
          <div class="stat-value v-green">{{ d.tasks.today_success }}</div>
          <div class="stat-label">{{ $t('adminDashboard.todaySuccess') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/tasks?status=failed">
          <div class="stat-value v-red">{{ d.tasks.today_failed }}</div>
          <div class="stat-label">{{ $t('adminDashboard.todayFailed') }}</div>
        </RouterLink>
        <div class="stat-card">
          <div class="stat-value v-violet">₱{{ fmt(d.tasks.today_volume) }}</div>
          <div class="stat-label">{{ $t('adminDashboard.todayVolume') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value v-cyan">₱{{ fmt(d.tasks.total_volume) }}</div>
          <div class="stat-label">{{ $t('adminDashboard.totalVolume') }}</div>
        </div>
      </div>
    </div>

    <!-- ══ Pay-in Order Stats (代收) ══ -->
    <div>
      <div class="section-label">{{ $t('adminDashboard.payinSection') }}</div>
      <div class="stat-cards" :class="{ loading }" style="margin-top:8px">
        <RouterLink class="stat-card clickable" to="/gateway/orders?tab=deposit">
          <div class="stat-value">{{ d.payin.open }}</div>
          <div class="stat-label">{{ $t('adminDashboard.payinOpen') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/gateway/orders?tab=deposit">
          <div class="stat-value v-green">{{ d.payin.today_success }}</div>
          <div class="stat-label">{{ $t('adminDashboard.todaySuccess') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/gateway/orders?tab=deposit">
          <div class="stat-value v-red">{{ d.payin.today_failed }}</div>
          <div class="stat-label">{{ $t('adminDashboard.todayFailed') }}</div>
        </RouterLink>
        <div class="stat-card">
          <div class="stat-value v-violet">₱{{ fmt(d.payin.today_volume) }}</div>
          <div class="stat-label">{{ $t('adminDashboard.payinTodayVolume') }}</div>
        </div>
        <div class="stat-card">
          <div class="stat-value v-cyan">₱{{ fmt(d.payin.total_volume) }}</div>
          <div class="stat-label">{{ $t('adminDashboard.payinTotalVolume') }}</div>
        </div>
      </div>
    </div>

    <!-- ══ Binding Stats ══ -->
    <div>
      <div class="section-label">{{ $t('adminDashboard.gpoBindings') }}</div>
      <div class="stat-cards" :class="{ loading }" style="margin-top:8px">
        <RouterLink class="stat-card clickable" to="/ops/devices">
          <div class="stat-value">{{ d.bindings.total }}</div>
          <div class="stat-label">{{ $t('adminDashboard.totalBindings') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/devices">
          <div class="stat-value v-green">{{ d.bindings.active }}</div>
          <div class="stat-label">{{ $t('adminDashboard.activeBindings') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/protocol-accounts">
          <div class="stat-value v-green">{{ d.bindings.protocol_ready }}</div>
          <div class="stat-label">{{ $t('adminDashboard.protocolReady') }}</div>
        </RouterLink>
        <div class="stat-card">
          <div class="stat-value v-slate">{{ d.bindings.active - d.bindings.protocol_ready }}</div>
          <div class="stat-label">{{ $t('adminDashboard.geelarkMode') }}</div>
        </div>
      </div>
    </div>

    <!-- ══ Merchant Stats ══ -->
    <div>
      <div class="section-label">{{ $t('adminDashboard.merchantSection') }}</div>
      <div class="stat-cards" :class="{ loading }" style="margin-top:8px">
        <RouterLink class="stat-card clickable" to="/merchants">
          <div class="stat-value">{{ d.merchants.total }}</div>
          <div class="stat-label">{{ $t('adminDashboard.totalMerchants') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/merchants">
          <div class="stat-value v-green">{{ d.merchants.active }}</div>
          <div class="stat-label">{{ $t('adminDashboard.activeMerchants') }}</div>
        </RouterLink>
        <RouterLink class="stat-card clickable" to="/ops/protocol-accounts">
          <div class="stat-value v-cyan">₱{{ fmt(d.merchants.total_balance) }}</div>
          <div class="stat-label">{{ $t('adminDashboard.totalBalance') }}</div>
        </RouterLink>
      </div>
    </div>

    <!-- ══ Quick Links ══ -->
    <div class="panel quick-links">
      <RouterLink to="/ops/tasks"><button>{{ $t('nav.payoutTasks') }}</button></RouterLink>
      <RouterLink to="/ops/devices"><button>{{ $t('nav.devices') }}</button></RouterLink>
      <RouterLink to="/merchants"><button>{{ $t('nav.merchants') }}</button></RouterLink>
      <RouterLink to="/logs/balance"><button>{{ $t('nav.balanceLogs') }}</button></RouterLink>
      <RouterLink to="/settlements"><button>{{ $t('nav.settlements') }}</button></RouterLink>
      <RouterLink to="/system/regions"><button>{{ $t('nav.regionOverview') }}</button></RouterLink>
      <button @click="load">{{ $t('common.refresh') }}</button>
      <span class="updated-at">
        {{ loading ? $t('adminDashboard.loadingText') : $t('adminDashboard.updatedAt', { time: updatedAt }) }}
      </span>
    </div>

  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import { RouterLink } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { adminApi } from '../../api/admin.js'

const { t } = useI18n()

const updatedAt = ref('—')
const loading = ref(false)
const error = ref('')
const d = reactive({
  tasks:    { pending: 0, running: 0, manual: 0, today_success: 0, today_failed: 0, today_volume: 0, total_volume: 0 },
  payin:    { open: 0, today_success: 0, today_failed: 0, today_volume: 0, total_volume: 0 },
  bindings: { total: 0, active: 0, protocol_ready: 0 },
  merchants:{ total: 0, active: 0, total_balance: 0 },
})

// ── Site switch ────────────────────────────────────────────────────────────────
const siteEnabled = ref(true)
const siteToggling = ref(false)

async function loadSiteStatus() {
  try {
    const data = await adminApi.getSystemSettings({ keyword: 'site_enabled' })
    const row = data?.list?.find(r => r.setting_key === 'site_enabled')
    if (row) siteEnabled.value = row.setting_value !== '0'
  } catch {}
}

async function toggleSite() {
  const closing = siteEnabled.value
  const msg = closing
    ? t('adminDashboard.confirmClose')
    : t('adminDashboard.confirmOpen')
  if (!confirm(msg)) return
  siteToggling.value = true
  try {
    await adminApi.updateSystemSetting('site_enabled', { setting_value: closing ? '0' : '1' })
    siteEnabled.value = !closing
  } catch (e) {
    alert(e.message)
  } finally {
    siteToggling.value = false
  }
}

function fmt(v) {
  const n = Number(v || 0)
  if (n >= 1_000_000) return (n / 1_000_000).toFixed(2) + 'M'
  if (n >= 1_000) return (n / 1_000).toFixed(1) + 'K'
  return n.toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

async function load() {
  loading.value = true
  try {
    const data = await adminApi.getDashboard()
    Object.assign(d.tasks,     data.tasks     || {})
    Object.assign(d.payin,     data.payin     || {})
    Object.assign(d.bindings,  data.bindings  || {})
    Object.assign(d.merchants, data.merchants || {})
    updatedAt.value = new Date().toLocaleTimeString()
    error.value = ''
  } catch (e) {
    error.value = e?.message || t('adminDashboard.networkError')
  } finally {
    loading.value = false
  }
}

let timer = null
onMounted(() => {
  loadSiteStatus()
  load()
  timer = setInterval(load, 30_000)
})
onUnmounted(() => clearInterval(timer))
</script>

<style scoped>
.section-label {
  font-size: 12px;
  font-weight: 600;
  color: #64748b;
  text-transform: uppercase;
  letter-spacing: 0.05em;
}

/* ── Site switch ── */
.site-switch { display: flex; align-items: center; gap: 16px; padding: 14px 16px; border-left: 4px solid #16a34a; }
.site-switch.off { border-left-color: #dc2626; }
.site-dot { width: 12px; height: 12px; border-radius: 50%; background: #16a34a; flex-shrink: 0; }
.site-switch.off .site-dot { background: #dc2626; }
.site-text { flex: 1; }
.site-title { font-weight: 700; font-size: 15px; }
.site-desc { font-size: 12px; color: #64748b; margin-top: 2px; }
.site-btn { white-space: nowrap; font-weight: 700; padding: 8px 20px; border-radius: 6px; border: none; cursor: pointer; font-size: 14px; }
.btn-danger  { background: #dc2626; color: #fff; }
.btn-danger:hover  { background: #b91c1c; }
.btn-success { background: #16a34a; color: #fff; }
.btn-success:hover { background: #15803d; }

/* ── Load error ── */
.load-error { display: flex; align-items: center; gap: 12px; border-left: 4px solid #dc2626; color: #b91c1c; font-size: 13px; padding: 12px 16px; }
.load-error button { margin-left: auto; }

/* ── Clickable stat cards ── */
.stat-card.clickable { text-decoration: none; color: inherit; transition: border-color .15s, box-shadow .15s, transform .05s; }
.stat-card.clickable:hover { border-color: #c7d2fe; box-shadow: 0 1px 6px rgba(30,64,175,.12); }
.stat-card.clickable:active { transform: translateY(1px); }
.stat-cards.loading { opacity: .55; transition: opacity .2s; }

/* stat value colors (was inline) */
.v-blue { color: #2563eb; }
.v-amber { color: #d97706; }
.v-green { color: #16a34a; }
.v-red { color: #dc2626; }
.v-violet { color: #7c3aed; }
.v-cyan { color: #0891b2; }
.v-slate { color: #64748b; }

/* ── Quick links ── */
.quick-links { display: flex; gap: 8px; flex-wrap: wrap; }
.updated-at { font-size: 12px; color: #64748b; margin-left: auto; align-self: center; }
</style>
