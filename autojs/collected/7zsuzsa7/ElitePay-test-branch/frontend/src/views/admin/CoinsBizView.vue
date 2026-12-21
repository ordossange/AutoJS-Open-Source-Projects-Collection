<template>
  <div class="stack">
    <div style="display:flex;align-items:center;gap:12px;flex-wrap:wrap">
      <strong style="font-size:15px">{{ $t('coinsBiz.title') }}</strong>

      <template v-if="configured === false">
        <span class="pill err">{{ $t('coinsBiz.notConfigured') }}</span>
        <span style="color:#94a3b8;font-size:12px">{{ $t('coinsBiz.notConfiguredHint') }}</span>
      </template>
      <template v-else-if="configured">
        <span :class="['pill', reachable ? 'ok' : 'err']">
          {{ reachable ? $t('coinsBiz.reachable') : $t('coinsBiz.unreachable') }}
        </span>
        <span :class="['pill', runtime.auto_credit ? 'err' : 'ok']">
          {{ $t('coinsBiz.autoCreditLabel') }}:
          {{ runtime.auto_credit ? $t('coinsBiz.autoCreditOn') : $t('coinsBiz.autoCreditOff') }}
        </span>
        <RouterLink to="/topup-pool" style="font-size:12px">{{ $t('coinsBiz.goTopupPool') }}</RouterLink>
      </template>

      <span style="margin-left:auto"></span>
      <button @click="refreshAll" :disabled="loading">{{ $t('common.refresh') }}</button>
    </div>

    <div v-if="err" class="panel" style="color:#dc2626;font-size:13px">{{ err }}</div>
    <div v-if="configured !== false && overview.error" class="panel" style="color:#dc2626;font-size:13px">
      {{ overview.error }}
    </div>

    <div v-if="configured !== false" class="stat-cards">
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px;color:#0f766e">₱{{ money(phpFree) }}</div>
        <div class="stat-label">{{ $t('coinsBiz.phpAvailable') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px">₱{{ money(daily.cash_in_remaining) }}</div>
        <div class="stat-label">
          {{ $t('coinsBiz.dailyRemaining') }} · {{ $t('coinsBiz.ofLimit', { limit: money(daily.cash_in_limit) }) }}
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px" :style="{ color: ratePaused ? '#dc2626' : (rateWarn ? '#d97706' : '') }">
          {{ rate.used ?? 0 }} / {{ rate.limit ?? 0 }}
        </div>
        <div class="stat-label">
          {{ $t('coinsBiz.rateUsage') }}
          <span v-if="ratePaused" style="color:#dc2626">
            · {{ $t('coinsBiz.ratePaused', { time: fmtTime(rate.paused_until) }) }}
            <span v-if="rate.pause_reason">({{ rate.pause_reason }})</span>
          </span>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px" :style="{ color: runtime.issues_open > 0 ? '#d97706' : '#16a34a' }">
          {{ runtime.issues_open ?? 0 }}
        </div>
        <div class="stat-label">{{ $t('coinsBiz.issuesOpen') }}</div>
      </div>
    </div>

    <div v-if="configured !== false" class="panel">
      <b style="font-size:13px">{{ $t('coinsBiz.sectionAccount') }}</b>
      <div class="kv">
        <span>{{ $t('coinsBiz.accountType') }}</span><span>{{ account.account_type || '—' }}</span>
        <span>{{ $t('coinsBiz.token') }}</span><span>{{ account.token || '—' }}</span>
        <span>{{ $t('coinsBiz.canDeposit') }}</span><span>{{ yn(account.can_deposit) }}</span>
        <span>{{ $t('coinsBiz.canWithdraw') }}</span><span>{{ yn(account.can_withdraw) }}</span>
        <span>{{ $t('coinsBiz.canTrade') }}</span><span>{{ yn(account.can_trade) }}</span>
      </div>
      <table style="margin-top:10px">
        <thead>
          <tr>
            <th>{{ $t('coinsBiz.colAsset') }}</th>
            <th style="text-align:right">{{ $t('coinsBiz.colFree') }}</th>
            <th style="text-align:right">{{ $t('coinsBiz.colLocked') }}</th>
            <th style="text-align:right">{{ $t('coinsBiz.colTotal') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!balances.length">
            <td colspan="4" style="text-align:center;color:#94a3b8;padding:20px">
              {{ loading ? $t('common.loading') : $t('coinsBiz.noBalances') }}
            </td>
          </tr>
          <tr v-for="b in balances" :key="b.asset">
            <td><b>{{ b.asset }}</b></td>
            <td style="text-align:right">{{ money(b.free) }}</td>
            <td style="text-align:right">{{ money(b.locked) }}</td>
            <td style="text-align:right">{{ money(b.total) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="configured !== false" class="panel">
      <b style="font-size:13px">{{ $t('coinsBiz.sectionLimits') }}</b>
      <table style="margin-top:10px">
        <thead>
          <tr>
            <th>{{ $t('coinsBiz.colPeriod') }}</th>
            <th style="text-align:right">{{ $t('coinsBiz.cashIn') }}</th>
            <th style="text-align:right">{{ $t('coinsBiz.cashOut') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="row in limitRows" :key="row.key">
            <td>{{ $t(row.labelKey) }}</td>
            <td style="text-align:right">{{ money(row.v.cash_in_remaining) }} / {{ money(row.v.cash_in_limit) }}</td>
            <td style="text-align:right">{{ money(row.v.cash_out_remaining) }} / {{ money(row.v.cash_out_limit) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="configured !== false" class="panel">
      <b style="font-size:13px">{{ $t('coinsBiz.sectionRuntime') }}</b>
      <div class="kv">
        <span>{{ $t('coinsBiz.apiBase') }}</span><span><code>{{ overview.api_base || '—' }}</code></span>
        <span>{{ $t('coinsBiz.recvWindow') }}</span><span>{{ overview.recv_window ?? '—' }} ms</span>
        <span>{{ $t('coinsBiz.clockDrift') }}</span>
        <span :style="{ color: driftBad ? '#dc2626' : '' }">
          <template v-if="overview.drift_ms == null">—</template>
          <template v-else>
            {{ overview.drift_ms >= 0
                ? $t('coinsBiz.driftFast', { ms: Math.abs(overview.drift_ms) })
                : $t('coinsBiz.driftSlow', { ms: Math.abs(overview.drift_ms) }) }}
          </template>
          <b v-if="driftBad"> · {{ $t('coinsBiz.clockDriftWarn') }}</b>
        </span>
        <span>{{ $t('coinsBiz.pendingOrders') }}</span><span>{{ runtime.pending ?? 0 }}</span>
        <span>{{ $t('coinsBiz.autoCreditLabel') }}</span>
        <span>
          <span :class="['pill', runtime.auto_credit ? 'err' : 'ok']" style="font-size:11px">
            {{ runtime.auto_credit ? $t('coinsBiz.autoCreditOn') : $t('coinsBiz.autoCreditOff') }}
          </span>
          <RouterLink to="/topup-pool" style="margin-left:8px;font-size:12px">{{ $t('coinsBiz.goTopupPool') }}</RouterLink>
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { adminApi } from '../../api/admin.js'

const { t } = useI18n()
const loading = ref(false)
const err = ref('')
const overview = ref({})
const runtime = ref({})

const configured = computed(() => overview.value.configured)
const reachable = computed(() => !!overview.value.reachable)
const account = computed(() => overview.value.account || {})
const balances = computed(() => account.value.balances || [])
const daily = computed(() => account.value.limits?.daily || {})
const rate = computed(() => runtime.value.rate || {})

// Rate budget: amber at 80% used; red whenever upstream 429/418 has paused our calls
const rateWarn = computed(() => {
  const { used, limit } = rate.value
  return limit > 0 && Number(used) >= Number(limit) * 0.8
})
const ratePaused = computed(() => !!rate.value.paused_until)

// Drift beyond half the signature window starts causing random 401s
// (same threshold as scripts/check-coins-biz.js)
const driftBad = computed(() => {
  const d = overview.value.drift_ms
  const w = overview.value.recv_window
  return d != null && w > 0 && Math.abs(Number(d)) > Number(w) / 2
})

const limitRows = computed(() => {
  const l = account.value.limits || {}
  return [
    { key: 'daily', labelKey: 'coinsBiz.periodDaily', v: l.daily || {} },
    { key: 'monthly', labelKey: 'coinsBiz.periodMonthly', v: l.monthly || {} },
    { key: 'annually', labelKey: 'coinsBiz.periodAnnually', v: l.annually || {} },
  ]
})

const phpFree = computed(() => balances.value.find((b) => b.asset === 'PHP')?.free ?? 0)

function money(v) { return v == null ? '—' : Number(v).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }
function yn(v) { return v ? '✓' : '✗' }
function fmtTime(v) { return v ? new Date(v).toLocaleString() : '—' }

async function refreshAll() {
  loading.value = true
  err.value = ''
  try {
    const [o, r] = await Promise.all([
      adminApi.coinsBizOverview(),
      adminApi.coinsBizRuntime().catch(() => ({})),
    ])
    overview.value = o || {}
    runtime.value = r || {}
  } catch (e) {
    err.value = e?.message || t('coinsBiz.loadFailed')
  } finally {
    loading.value = false
  }
}

onMounted(refreshAll)
</script>

<style scoped>
.kv { display:grid; grid-template-columns:auto 1fr; gap:6px 16px; font-size:13px; margin-top:8px; }
.kv > span:nth-child(odd) { color:#94a3b8; }
</style>
