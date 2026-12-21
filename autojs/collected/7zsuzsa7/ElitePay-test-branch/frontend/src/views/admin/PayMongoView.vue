<template>
  <div class="stack">
    <!-- 顶部:标题 + 模式 + 刷新 -->
    <div style="display:flex;align-items:center;gap:12px;flex-wrap:wrap">
      <strong style="font-size:15px">{{ $t('paymongo.title') }}</strong>
      <template v-if="configured === false">
        <span class="pill err">{{ $t('paymongo.notConfigured') }}</span>
        <span style="color:#94a3b8;font-size:12px">{{ $t('paymongo.notConfiguredHint') }}</span>
      </template>
      <span v-else-if="configured" :class="['pill', livemode ? 'ok' : 'warn']">{{ livemode ? $t('paymongo.modeLive') : $t('paymongo.modeTest') }}</span>
      <span style="margin-left:auto"></span>
      <button @click="refreshAll" :disabled="loading">{{ $t('common.refresh') }}</button>
    </div>

    <!-- 汇总卡片 -->
    <div v-if="configured !== false" class="stat-cards">
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px;color:#0f766e">₱{{ money(walletAvailable) }}</div>
        <div class="stat-label">{{ $t('paymongo.walletAvailable') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px">₱{{ money(stats.today_amount) }}</div>
        <div class="stat-label">{{ $t('paymongo.todayOut', { n: stats.today_count || 0 }) }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px">₱{{ money(stats.month_amount) }}</div>
        <div class="stat-label">{{ $t('paymongo.monthOut') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" :style="{ color: Number(stats.pending_count) > 0 ? '#d97706' : '#16a34a' }">{{ stats.pending_count || 0 }}</div>
        <div class="stat-label">{{ $t('paymongo.pendingCount') }}</div>
      </div>
    </div>

    <!-- Tab 导航 -->
    <div v-if="configured !== false" class="tabs">
      <button v-for="tb in tabs" :key="tb.k" class="tab" :class="{ on: tab === tb.k }" @click="switchTab(tb.k)">{{ $t(tb.labelKey) }}</button>
    </div>

    <!-- ══ Tab 1: 钱包总览 ══ -->
    <div v-if="configured !== false && tab === 'wallets'" class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('paymongo.colWallet') }}</th>
            <th>{{ $t('paymongo.colStatus') }}</th>
            <th>{{ $t('paymongo.colSourceAccount') }}</th>
            <th style="text-align:right">{{ $t('paymongo.walletAvailable') }}</th>
            <th style="text-align:right">{{ $t('paymongo.walletPending') }}</th>
            <th style="text-align:right">{{ $t('paymongo.balanceCap') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!wallets.length">
            <td colspan="6" style="text-align:center;color:#94a3b8;padding:28px">{{ loading ? $t('common.loading') : $t('paymongo.noWallet') }}</td>
          </tr>
          <tr v-for="w in wallets" :key="w.id">
            <td><b>{{ w.is_default ? $t('paymongo.defaultWallet') : w.type || '—' }}</b> <code style="font-size:11px;color:#94a3b8">{{ w.id }}</code></td>
            <td><span :class="['pill', w.status === 'activated' ? 'ok' : 'err']">{{ w.status || '—' }}</span></td>
            <td><span v-if="w.source_account?.number">{{ w.source_account.number }} · {{ w.source_account.name }}</span><span v-else style="color:#94a3b8">—</span></td>
            <td style="text-align:right;color:#0f766e;font-weight:600">₱{{ money(w.available) }}</td>
            <td style="text-align:right;color:#64748b">₱{{ money(w.pending) }}</td>
            <td style="text-align:right;color:#64748b">{{ limitText(w.limits?.balance) }}</td>
          </tr>
        </tbody>
      </table>

      <!-- 交易额度(PayMongo 按钱包档位给的 inward/outward 日/月上限 + 已用量)-->
      <div v-for="w in wallets" :key="'lim-' + w.id" style="margin-top:12px">
        <div style="font-size:12px;color:#64748b;margin-bottom:6px">{{ $t('paymongo.limitsTitle') }} <code style="font-size:11px;color:#94a3b8">{{ w.id }}</code></div>
        <div class="limit-grid">
          <div v-for="row in limitRows(w)" :key="row.key" class="limit-card">
            <div class="limit-label">{{ row.label }}</div>
            <div class="limit-value"><b :style="{ color: row.pct >= 90 ? '#dc2626' : row.pct >= 70 ? '#d97706' : '#0f172a' }">₱{{ money(row.used) }}</b> <span style="color:#94a3b8">/ {{ row.limitText }}</span></div>
            <div class="limit-bar"><div class="limit-fill" :style="{ width: Math.min(100, row.pct) + '%', background: row.pct >= 90 ? '#dc2626' : row.pct >= 70 ? '#d97706' : '#0f766e' }"></div></div>
            <div style="font-size:11px;color:#64748b">{{ $t('paymongo.remaining') }}: {{ row.remainingText }}</div>
          </div>
        </div>
      </div>
      <!-- 充值 + 回调/Webhook 配置 -->
      <div class="cfg-grid">
        <!-- 钱包充值 -->
        <div class="cfg-card">
          <div class="cfg-title">{{ $t('paymongo.fundingTitle') }}</div>
          <p class="cfg-hint">{{ $t('paymongo.fundingHint') }}</p>
          <div v-if="defaultWallet?.source_account?.number" class="fund-acct">
            <div><span class="k">{{ $t('paymongo.fundBank') }}</span> PayMongo <code>{{ defaultWallet.source_account.bic }}</code></div>
            <div><span class="k">{{ $t('paymongo.fundAcctNo') }}</span> <b>{{ defaultWallet.source_account.number }}</b></div>
            <div><span class="k">{{ $t('paymongo.fundAcctName') }}</span> {{ defaultWallet.source_account.name }}</div>
          </div>
          <div style="display:flex;gap:8px;align-items:center;flex-wrap:wrap;margin-top:8px">
            <input v-model="qrAmount" type="number" min="1" step="0.01" :placeholder="$t('paymongo.qrAmountPh')" style="width:150px" />
            <button @click="loadQr" :disabled="qrLoading">{{ qrLoading ? $t('common.loading') : $t('paymongo.genQr') }}</button>
          </div>
          <div v-if="qr" style="margin-top:10px;text-align:center">
            <img v-if="qr.qr_image" :src="qrSrc(qr.qr_image)" alt="QR Ph" style="width:220px;height:220px;border:1px solid #e2e8f0;border-radius:8px;background:#fff" />
            <div style="font-size:12px;color:#64748b;margin-top:6px">
              {{ qr.amount ? $t('paymongo.qrDynamic', { amt: money(qr.amount) }) : $t('paymongo.qrStatic') }}
            </div>
            <details v-if="qr.qr_string" style="font-size:11px;color:#94a3b8;margin-top:4px"><summary>qr_string</summary><code style="word-break:break-all">{{ qr.qr_string }}</code></details>
          </div>
        </div>

        <!-- 回调 / Webhook -->
        <div class="cfg-card">
          <div class="cfg-title">{{ $t('paymongo.webhookTitle') }}</div>
          <p class="cfg-hint">{{ $t('paymongo.webhookHint') }}</p>
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.callbackUrl') }}
            <input v-model.trim="cfg.callback_url" placeholder="https://<域名>/api/internal/paymongo/callback" style="display:block;width:100%" />
          </label>
          <label style="font-size:12px;color:#64748b;margin-top:8px;display:block">{{ $t('paymongo.lowBalance') }}
            <input v-model="cfg.low_balance" type="number" min="0" step="1" style="display:block;width:100%" />
          </label>
          <div style="display:flex;gap:8px;flex-wrap:wrap;margin-top:10px">
            <button @click="saveCfg" :disabled="cfgSaving">{{ cfgSaving ? $t('common.loading') : $t('common.save') }}</button>
            <button class="primary" @click="registerWebhook" :disabled="cfgSaving || !cfg.callback_url">{{ settings.webhook_id ? $t('paymongo.updateWebhook') : $t('paymongo.registerWebhook') }}</button>
            <button @click="loadWebhooks" :disabled="hooksLoading">{{ $t('paymongo.listWebhooks') }}</button>
          </div>
          <div style="font-size:12px;color:#64748b;margin-top:8px">
            {{ $t('paymongo.webhookState') }}:
            <span v-if="settings.webhook_id"><code>{{ settings.webhook_id }}</code> · <span :class="['pill', settings.webhook_secret_set ? 'ok' : 'warn']">{{ settings.webhook_secret_set ? $t('paymongo.secretSet') : $t('paymongo.secretMissing') }}</span></span>
            <span v-else class="pill warn">{{ $t('paymongo.webhookNone') }}</span>
          </div>
          <div v-if="hooks.length" style="margin-top:8px">
            <div v-for="h in hooks" :key="h.id" style="font-size:12px;padding:6px 8px;border:1px solid #f1f5f9;border-radius:6px;margin-bottom:4px" :style="h.is_ours ? 'background:#f0fdfa' : ''">
              <span :class="['pill', h.status === 'enabled' ? 'ok' : 'err']">{{ h.status }}</span>
              <code style="margin-left:6px">{{ h.id }}</code>{{ h.is_ours ? ' ★' : '' }}
              <div style="color:#94a3b8;word-break:break-all">{{ h.url }} · {{ (h.events || []).join(', ') }}</div>
            </div>
          </div>
        </div>
      </div>

      <p style="font-size:12px;color:#94a3b8;margin:10px 0 0">
        {{ $t('paymongo.syncJob') }}: {{ syncStatus?.last_run_at ? fmtTime(syncStatus.last_run_at) : '—' }}
      </p>
    </div>

    <!-- ══ Tab 2: 出款(后台人工确认)══ -->
    <div v-else-if="configured !== false && tab === 'transfer'" class="panel">
      <div class="stack xfer-form" style="gap:14px;max-width:600px">
        <div style="font-size:12px;color:#0f766e">
          {{ $t('paymongo.walletAvailable') }}: ₱{{ money(walletAvailable) }}
          <span v-if="outwardRemaining != null" style="color:#64748b;margin-left:8px">· {{ $t('paymongo.remainingOutToday') }}: ₱{{ money(outwardRemaining) }}</span>
          <span v-if="!livemode" style="color:#b45309;margin-left:8px">{{ $t('paymongo.testHint') }}</span>
        </div>

        <!-- 本站 / 外部 -->
        <div>
          <div style="font-size:12px;color:#64748b;margin-bottom:6px">{{ $t('paymongo.xferDestType') }}</div>
          <div class="seg-group">
            <button type="button" :class="['seg', xfer.dest==='onsite' ? 'seg-on' : '']" @click="setDest('onsite')">{{ $t('paymongo.xferDestOnsite') }}</button>
            <button type="button" :class="['seg', xfer.dest==='external' ? 'seg-on' : '']" @click="setDest('external')">{{ $t('paymongo.xferDestExternal') }}</button>
          </div>
        </div>

        <!-- 本站:搜索选号(GCash 短信池)-->
        <div v-if="xfer.dest==='onsite'" class="search-dd" @keydown.esc="onsiteOpen=false">
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.xferOnsitePick') }}
            <input v-model="onsiteQuery" @focus="openOnsite" @input="searchOnsite" :placeholder="$t('paymongo.xferOnsitePh')" style="display:block;width:100%" />
          </label>
          <div v-if="onsiteOpen && onsiteResults.length" class="dd-pop">
            <div v-for="a in onsiteResults" :key="a.simNumber"
                 :class="['dd-item', xfer.gcashSimNumber===a.simNumber ? 'dd-sel' : '']"
                 @click="pickOnsite(a)">
              <span><b>{{ a.simNumber }}</b>{{ a.destName ? ' · '+a.destName : '' }}</span>
              <span class="dd-meta">{{ a.balance!=null ? '₱'+money(a.balance) : '' }}{{ a.deviceName ? ' · '+a.deviceName : '' }}</span>
            </div>
          </div>
        </div>

        <!-- 外部:搜索收款机构 -->
        <div v-else class="search-dd" @keydown.esc="instOpen=false">
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.xferInstitution') }}
            <input v-model="instQuery" @focus="openInst" @input="searchInst" :placeholder="$t('paymongo.xferInstitutionPh')" style="display:block;width:100%" />
          </label>
          <div v-if="instOpen && instResults.length" class="dd-pop">
            <div v-for="c in instResults" :key="c.bic"
                 :class="['dd-item', xfer.destBic===c.bic ? 'dd-sel' : '']"
                 @click="pickInst(c)">
              <span>{{ c.name }}<span v-if="c.alias" style="font-weight:600;color:#0f766e"> ({{ c.alias }})</span> <span class="dd-sub">[{{ c.bic }}]</span></span>
              <span class="dd-meta">{{ c.provider }}</span>
            </div>
          </div>
        </div>

        <!-- 已选目的地 -->
        <div v-if="xfer.destBic" class="picked">✓ {{ xfer.pickedLabel }}</div>

        <!-- 通道:InstaPay 实时 / PESONet -->
        <div>
          <div style="font-size:12px;color:#64748b;margin-bottom:6px">{{ $t('paymongo.xferRail') }}</div>
          <div class="seg-group">
            <button type="button" :class="['seg','seg-sm', xfer.provider==='instapay' ? 'seg-on' : '']" @click="selectRail('instapay')">
              InstaPay<span class="seg-hint">{{ $t('paymongo.railInstapayHint') }}</span>
            </button>
            <button type="button" :class="['seg','seg-sm', xfer.provider==='pesonet' ? 'seg-on' : '']" :disabled="xfer.dest==='onsite'" @click="selectRail('pesonet')">
              PESONet<span class="seg-hint">{{ $t('paymongo.railPesonetHint') }}</span>
            </button>
          </div>
        </div>

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.xferRecipientNo') }}
            <input v-model.trim="xfer.destNumber" :readonly="xfer.dest==='onsite'" style="display:block;width:100%" :style="xfer.dest==='onsite' ? 'background:#f1f5f9' : ''" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.xferRecipientName') }}
            <input v-model.trim="xfer.destName" style="display:block;width:100%" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.xferAmount') }}
            <input v-model="xfer.amount" type="number" min="1" step="0.01" style="display:block;width:100%" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('paymongo.xferDesc') }}
            <input v-model.trim="xfer.description" maxlength="120" style="display:block;width:100%" />
          </label>
        </div>

        <div v-if="xfer.provider==='instapay' && Number(xfer.amount) > 50000" style="color:#b45309;font-size:12px">{{ $t('paymongo.instapayLimit') }}</div>
        <div v-if="outwardRemaining != null && Number(xfer.amount) > outwardRemaining" style="color:#dc2626;font-size:12px">{{ $t('paymongo.exceedsDaily', { left: money(outwardRemaining) }) }}</div>
        <div v-if="xfer.error" style="color:#dc2626;font-size:13px">{{ xfer.error }}</div>
        <div v-if="xfer.result" style="font-size:13px" :style="{ color: statusColor(xfer.result.status) }">
          {{ xfer.result.reference_number }} · {{ xfer.result.transfer_id || '—' }} · {{ $t('paymongo.xferStatus') }}: {{ statusLabel(xfer.result.status) }}
          <span v-if="xfer.result.fee != null"> · {{ $t('paymongo.colFee') }} ₱{{ money(xfer.result.fee) }}</span>
          <span v-if="xfer.result.error_detail" style="color:#dc2626"> · {{ xfer.result.error_detail }}</span>
        </div>

        <button class="primary" :disabled="xfer.submitting || !xfer.destBic || !xfer.destNumber || !xfer.destName || !xfer.amount || !can('action.paymongo.transfer')" :title="can('action.paymongo.transfer') ? '' : $t('common.noPermission')" @click="submitTransfer">
          {{ xfer.submitting ? $t('paymongo.xferSubmitting') : $t('paymongo.xferConfirm') }}
        </button>
        <p v-if="!can('action.paymongo.transfer')" style="font-size:12px;color:#b45309;margin:0">🔒 {{ $t('common.noPermission') }}(action.paymongo.transfer)</p>
        <p style="font-size:11px;color:#94a3b8">{{ $t('paymongo.xferWarn') }}</p>
      </div>
    </div>

    <!-- ══ Tab 3: 出款记录 ══ -->
    <div v-else-if="configured !== false && tab === 'records'" class="panel" style="overflow-x:auto">
      <div style="display:flex;gap:8px;align-items:center;flex-wrap:wrap;margin-bottom:10px">
        <select v-model="recStatus" @change="recPage=1; loadRecords()">
          <option value="">{{ $t('paymongo.allStatus') }}</option>
          <option v-for="s in ['pending','succeeded','failed','error','created']" :key="s" :value="s">{{ statusLabel(s) }}</option>
        </select>
        <input v-model.trim="recQuery" :placeholder="$t('paymongo.recSearchPh')" style="min-width:220px" @keyup.enter="recPage=1; loadRecords()" />
        <button @click="recPage=1; loadRecords()">{{ $t('common.search') }}</button>
        <span style="margin-left:auto;font-size:12px;color:#64748b">{{ $t('paymongo.txTotal', { n: recTotal }) }}</span>
        <button @click="syncAll" :disabled="syncing">{{ syncing ? $t('paymongo.syncing') : $t('paymongo.syncPending') }}</button>
        <button @click="reconcile" :disabled="reconciling" :title="$t('paymongo.reconcileHint')">{{ reconciling ? $t('paymongo.syncing') : $t('paymongo.reconcile') }}</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>{{ $t('paymongo.colTime') }}</th>
            <th>{{ $t('paymongo.colRef') }}</th>
            <th>{{ $t('paymongo.colDest') }}</th>
            <th style="text-align:right">{{ $t('paymongo.colAmount') }}</th>
            <th style="text-align:right">{{ $t('paymongo.colFee') }}</th>
            <th>{{ $t('paymongo.colStatus') }}</th>
            <th>{{ $t('paymongo.colOperator') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!records.length">
            <td colspan="8" style="text-align:center;color:#94a3b8;padding:28px">{{ recLoading ? $t('common.loading') : $t('paymongo.noRecords') }}</td>
          </tr>
          <tr v-for="r in records" :key="r.id">
            <td style="white-space:nowrap;font-size:12px">{{ fmtTime(r.created_at) }}</td>
            <td>
              <div><code style="font-size:12px">{{ r.reference_number }}</code></div>
              <div style="font-size:11px;color:#94a3b8">{{ r.transfer_id || '—' }}<span v-if="r.provider_reference_number"> · {{ r.provider_reference_number }}</span></div>
            </td>
            <td>
              <div><b>{{ r.dest_number }}</b> · {{ r.dest_name }}</div>
              <div style="font-size:11px;color:#94a3b8">{{ r.dest_bank_name || r.dest_bic }} · {{ r.provider }} · {{ r.dest_type === 'onsite' ? $t('paymongo.xferDestOnsite') : $t('paymongo.xferDestExternal') }}</div>
            </td>
            <td style="text-align:right;font-weight:600">₱{{ money(r.amount) }}</td>
            <td style="text-align:right;color:#64748b">{{ r.fee == null ? '—' : '₱'+money(r.fee) }}</td>
            <td>
              <span :class="['pill', pillClass(r.status)]">{{ statusLabel(r.status) }}</span>
              <div v-if="r.error_detail" style="font-size:11px;color:#dc2626;max-width:260px">{{ r.error_code ? r.error_code+': ' : '' }}{{ r.error_detail }}</div>
            </td>
            <td style="font-size:12px;color:#64748b">{{ r.operator || '—' }}</td>
            <td>
              <button v-if="['created','pending'].includes(r.status)" style="font-size:12px" :disabled="syncingId===r.id" @click="syncOne(r)">{{ syncingId===r.id ? '…' : $t('paymongo.syncOne') }}</button>
            </td>
          </tr>
        </tbody>
      </table>
      <div class="pager">
        <button :disabled="recPage<=1" @click="recPage--; loadRecords()">{{ $t('common.prev') }}</button>
        <span>{{ $t('paymongo.pageInfo', { page: recPage, pages: recPages, count: recTotal }) }}</span>
        <button :disabled="recPage>=recPages" @click="recPage++; loadRecords()">{{ $t('common.next') }}</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'
import { useI18n } from 'vue-i18n'
import { adminApi } from '../../api/admin.js'
import { useToast } from '../../toast.js'
import { can } from '../../permissions.js'

const { t } = useI18n()
const { toast } = useToast()

const tabs = [
  { k: 'wallets', labelKey: 'paymongo.tabWallets' },
  { k: 'transfer', labelKey: 'paymongo.tabTransfer' },
  { k: 'records', labelKey: 'paymongo.tabRecords' },
]
const tab = ref('transfer')

const configured = ref(null)
const livemode = ref(false)
const settings = ref({ callback_url: '', webhook_id: '', webhook_secret_set: false, low_balance: 0 })
const cfg = ref({ callback_url: '', low_balance: 0 })
const cfgSaving = ref(false)
const hooks = ref([])
const hooksLoading = ref(false)
const qr = ref(null)
const qrAmount = ref('')
const qrLoading = ref(false)
const reconciling = ref(false)
const wallets = ref([])
const defaultWallet = computed(() => wallets.value.find(x => x.status === 'activated' && x.is_default) || wallets.value.find(x => x.status === 'activated') || wallets.value[0] || null)
const stats = ref({})
const syncStatus = ref(null)
const loading = ref(false)

const walletAvailable = computed(() => {
  const w = wallets.value.find(x => x.status === 'activated' && x.is_default) || wallets.value.find(x => x.status === 'activated') || wallets.value[0]
  return w?.available ?? null
})

function money(v) { return v == null ? '—' : Number(v).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }

// ── 钱包额度(PayMongo 以分计;"不限"时给的是 999999999999999999 之类的大数)──
const UNLIMITED_CENTS = 1e15
function isUnlimited(cents) { return cents == null || Number(cents) >= UNLIMITED_CENTS }
function limitText(cents) { return isUnlimited(cents) ? t('paymongo.unlimited') : '₱' + money(Number(cents) / 100) }
function limitRows(w) {
  const lim = w.limits?.transactions || {}
  const run = w.running_transaction || {}
  const rows = []
  for (const dir of ['inward', 'outward']) {
    for (const win of ['daily', 'monthly']) {
      const cap = lim[dir]?.[win]
      const used = Number(run[dir]?.[win] || 0) / 100
      const unlimited = isUnlimited(cap)
      const capPeso = unlimited ? null : Number(cap) / 100
      rows.push({
        key: dir + win,
        label: t('paymongo.' + dir) + ' · ' + t('paymongo.' + win),
        used,
        limitText: unlimited ? t('paymongo.unlimited') : '₱' + money(capPeso),
        pct: unlimited || !capPeso ? 0 : (used / capPeso) * 100,
        remainingText: unlimited ? t('paymongo.unlimited') : '₱' + money(Math.max(0, capPeso - used)),
      })
    }
  }
  return rows
}
// 默认钱包今日剩余可出款(₱);不限 → null
const outwardRemaining = computed(() => {
  const w = wallets.value.find(x => x.status === 'activated' && x.is_default) || wallets.value.find(x => x.status === 'activated') || wallets.value[0]
  const cap = w?.limits?.transactions?.outward?.daily
  if (!w || isUnlimited(cap)) return null
  return Math.max(0, (Number(cap) - Number(w.running_transaction?.outward?.daily || 0)) / 100)
})
function fmtTime(v) { if (!v) return '—'; const d = new Date(v); return isNaN(d) ? String(v) : d.toLocaleString('zh-CN', { hour12: false }) }
function statusLabel(s) { const k = 'paymongo.status_' + s; const r = t(k); return r === k ? s : r }
function pillClass(s) { return s === 'succeeded' ? 'ok' : (s === 'failed' || s === 'error') ? 'err' : 'warn' }
function statusColor(s) { return s === 'succeeded' ? '#16a34a' : (s === 'failed' || s === 'error') ? '#dc2626' : '#b45309' }

async function loadOverview() {
  loading.value = true
  try {
    const d = await adminApi.paymongoOverview()
    configured.value = !!d.configured
    livemode.value = !!d.livemode
    if (d.settings) { settings.value = d.settings; cfg.value = { callback_url: d.settings.callback_url || '', low_balance: d.settings.low_balance || 0 } }
    wallets.value = d.wallets || []
    stats.value = d.stats || {}
  } catch (e) { toast(e.message, 'error') }
  finally { loading.value = false }
  try { syncStatus.value = await adminApi.paymongoSyncStatus() } catch (e) { /* ignore */ }
}
async function refreshAll() { await loadOverview(); if (tab.value === 'records') loadRecords() }

// ── 配置 / Webhook / 充值 QR / 对账 ──
async function saveCfg() {
  cfgSaving.value = true
  try { settings.value = await adminApi.paymongoSettings({ callback_url: cfg.value.callback_url, low_balance: Number(cfg.value.low_balance) || 0 }); toast(t('paymongo.cfgSaved'), 'success') }
  catch (e) { toast(e.message, 'error') }
  finally { cfgSaving.value = false }
}
async function registerWebhook() {
  if (!confirm(t('paymongo.registerConfirm', { url: cfg.value.callback_url }))) return
  cfgSaving.value = true
  try {
    const h = await adminApi.paymongoRegisterWebhook({ callback_url: cfg.value.callback_url })
    toast(t('paymongo.registered', { id: h.id }), 'success')
    await loadOverview(); loadWebhooks()
  } catch (e) { toast(e.message, 'error') }
  finally { cfgSaving.value = false }
}
async function loadWebhooks() {
  hooksLoading.value = true
  try { const d = await adminApi.paymongoWebhooks(); hooks.value = d.webhooks || [] }
  catch (e) { toast(e.message, 'error') }
  finally { hooksLoading.value = false }
}
async function loadQr() {
  qrLoading.value = true; qr.value = null
  try { qr.value = await adminApi.paymongoFundingQr(qrAmount.value ? { amount: qrAmount.value } : {}) }
  catch (e) { toast(e.message, 'error') }
  finally { qrLoading.value = false }
}
function qrSrc(img) { return String(img).startsWith('data:') ? img : 'data:image/png;base64,' + img }
async function reconcile() {
  reconciling.value = true
  try { const s = await adminApi.paymongoReconcile({ limit: 100 }); toast(t('paymongo.reconcileDone', s), 'success'); loadRecords(); loadOverview() }
  catch (e) { toast(e.message, 'error') }
  finally { reconciling.value = false }
}
function switchTab(k) { tab.value = k; if (k === 'records') loadRecords() }

// ── 出款表单 ──
const xfer = ref({
  dest: 'onsite', provider: 'instapay',
  destNumber: '', destName: '', destBic: '', destBankName: '', gcashSimNumber: '', pickedLabel: '',
  amount: '', description: '', submitting: false, error: '', result: null,
})
function setDest(d) {
  const f = xfer.value
  f.dest = d; f.destNumber = ''; f.destName = ''; f.destBic = ''; f.destBankName = ''; f.gcashSimNumber = ''; f.pickedLabel = ''; f.error = ''; f.result = null
  f.provider = 'instapay'
  onsiteQuery.value = ''; instQuery.value = ''
}
function selectRail(p) { xfer.value.provider = p }

// 本站 GCash 号(短信池)
const onsiteQuery = ref('')
const onsiteOpen = ref(false)
const onsiteResults = ref([])
function openOnsite() { onsiteOpen.value = true; if (!onsiteResults.value.length) loadOnsite(onsiteQuery.value) }
let _onsiteTimer
function searchOnsite() { onsiteOpen.value = true; clearTimeout(_onsiteTimer); _onsiteTimer = setTimeout(() => loadOnsite(onsiteQuery.value), 300) }
async function loadOnsite(q) { try { onsiteResults.value = await adminApi.paymongoOnsiteAccounts(q || '') } catch (e) { onsiteResults.value = [] } }
function pickOnsite(a) {
  const f = xfer.value
  f.destNumber = a.destNumber; f.destName = a.destName || ''; f.destBic = a.destBic; f.destBankName = a.destBankName || 'GCash'
  f.gcashSimNumber = a.simNumber; f.pickedLabel = a.label; f.provider = 'instapay'
  onsiteQuery.value = a.label; onsiteOpen.value = false
}

// 外部机构
const instQuery = ref('')
const instOpen = ref(false)
const instResults = ref([])
function openInst() { instOpen.value = true; if (!instResults.value.length) loadInst(instQuery.value) }
let _instTimer
function searchInst() { instOpen.value = true; clearTimeout(_instTimer); _instTimer = setTimeout(() => loadInst(instQuery.value), 300) }
async function loadInst(q) { try { instResults.value = await adminApi.paymongoInstitutions({ provider: xfer.value.provider, q: q || '' }) } catch (e) { instResults.value = [] } }
function pickInst(c) {
  const f = xfer.value
  f.destBic = c.bic; f.destBankName = c.alias || c.name; f.pickedLabel = `${c.name}${c.alias ? ' (' + c.alias + ')' : ''} [${c.bic}]`; f.gcashSimNumber = ''
  instQuery.value = c.name; instOpen.value = false
}

async function submitTransfer() {
  const f = xfer.value
  const msg = t('paymongo.xferConfirmMsg', { amt: f.amount, to: f.pickedLabel || f.destBankName || f.destBic, no: f.destNumber, name: f.destName, rail: f.provider === 'instapay' ? 'InstaPay' : 'PESONet' })
  if (!confirm(msg)) return
  f.submitting = true; f.error = ''; f.result = null
  try {
    const r = await adminApi.paymongoTransfer({
      provider: f.provider, amount: f.amount, destType: f.dest,
      destNumber: f.destNumber, destName: f.destName, destBic: f.destBic, destBankName: f.destBankName,
      gcashSimNumber: f.dest === 'onsite' ? f.gcashSimNumber : undefined, description: f.description || undefined,
    })
    f.result = r
    toast(t('paymongo.xferSubmitted', { id: r.reference_number || '' }), r.status === 'failed' || r.status === 'error' ? 'error' : 'success')
    loadOverview()
    if (['created', 'pending'].includes(r.status)) pollResult(r.id)
  } catch (e) { f.error = e.message; toast(e.message, 'error') }
  finally { f.submitting = false }
}
let _pollStop = false
async function pollResult(id) {
  _pollStop = false
  for (let i = 0; i < 24 && !_pollStop; i += 1) {   // ~2 分钟;之后靠后台 30s 兜底同步 + 记录页手动查
    await new Promise(z => setTimeout(z, i === 0 ? 3000 : 5000))
    try {
      const d = await adminApi.paymongoTransferSync(id)
      if (xfer.value.result && xfer.value.result.id === id) xfer.value.result = d
      if (['succeeded', 'failed', 'error'].includes(d?.status)) { loadOverview(); return }
    } catch (e) { /* ignore */ }
  }
}

// ── 记录 ──
const records = ref([])
const recStatus = ref('')
const recQuery = ref('')
const recPage = ref(1)
const recTotal = ref(0)
const recLoading = ref(false)
const recPages = computed(() => Math.max(1, Math.ceil(recTotal.value / 30)))
const syncing = ref(false)
const syncingId = ref(null)
async function loadRecords() {
  recLoading.value = true
  try {
    const d = await adminApi.paymongoTransfers({ status: recStatus.value, q: recQuery.value, page: recPage.value, pageSize: 30 })
    records.value = d.rows || []; recTotal.value = d.total || 0
  } catch (e) { toast(e.message, 'error') }
  finally { recLoading.value = false }
}
async function syncOne(r) {
  syncingId.value = r.id
  try { const d = await adminApi.paymongoTransferSync(r.id); Object.assign(r, d); toast(`${d.reference_number}: ${statusLabel(d.status)}`, d.status === 'failed' || d.status === 'error' ? 'error' : 'success') }
  catch (e) { toast(e.message, 'error') }
  finally { syncingId.value = null }
}
async function syncAll() {
  syncing.value = true
  try { const s = await adminApi.paymongoSyncNow(); toast(t('paymongo.syncDone', { n: s.checked, t: s.terminal }), 'success'); loadRecords(); loadOverview() }
  catch (e) { toast(e.message, 'error') }
  finally { syncing.value = false }
}

onMounted(async () => { await loadOverview(); loadOnsite('') })
onBeforeUnmount(() => { _pollStop = true })
</script>

<style scoped>
.tabs { display: inline-flex; align-items: center; gap: 4px; border-bottom: 2px solid #e2e8f0; }
.tab { height: 36px; padding: 0 18px; font-size: 13px; font-weight: 500; color: #94a3b8; background: transparent; border: none; border-radius: 8px 8px 0 0; cursor: pointer; white-space: nowrap; margin-bottom: -2px; }
.tab:hover:not(.on) { color: #475569; background: #f1f5f9; }
.tab.on { background: #0f766e; color: #fff; font-weight: 700; border-radius: 8px; box-shadow: 0 2px 8px rgba(15,118,110,.28); }
.pager { display: flex; gap: 12px; align-items: center; justify-content: center; padding: 12px; font-size: 13px; }
.pill.warn { background: #fef3c7; color: #b45309; }

/* 充值 / Webhook 配置卡片 */
.cfg-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(320px, 1fr)); gap: 12px; margin-top: 14px; }
.cfg-card { border: 1px solid #e2e8f0; border-radius: 10px; padding: 12px 14px; background: #fff; }
.cfg-title { font-size: 13px; font-weight: 700; color: #0f172a; }
.cfg-hint { font-size: 12px; color: #94a3b8; margin: 4px 0 10px; }
.fund-acct { font-size: 13px; display: flex; flex-direction: column; gap: 4px; background: #f8fafc; border-radius: 8px; padding: 8px 10px; }
.fund-acct .k { color: #64748b; font-size: 12px; margin-right: 6px; }

/* 钱包额度卡片 */
.limit-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(210px, 1fr)); gap: 10px; }
.limit-card { border: 1px solid #e2e8f0; border-radius: 10px; padding: 10px 12px; background: #fff; display: flex; flex-direction: column; gap: 5px; }
.limit-label { font-size: 12px; color: #64748b; }
.limit-value { font-size: 14px; }
.limit-bar { height: 5px; background: #f1f5f9; border-radius: 3px; overflow: hidden; }
.limit-fill { height: 100%; border-radius: 3px; transition: width .2s; }

.seg-group { display: inline-flex; gap: 8px; }
.seg { height: 38px; padding: 0 22px; font-size: 14px; font-weight: 600; color: #475569; background: #f1f5f9; border: 1.5px solid #e2e8f0; border-radius: 10px; cursor: pointer; transition: all .12s; }
.seg:hover { border-color: #cbd5e1; }
.seg:disabled { opacity: .45; cursor: not-allowed; }
.seg-on { color: #fff; background: #0f766e; border-color: #0f766e; box-shadow: 0 2px 8px rgba(15,118,110,.3); }
.seg-sm { height: 34px; padding: 0 14px; font-size: 13px; display: inline-flex; align-items: center; gap: 6px; }
.seg-hint { font-size: 11px; opacity: .7; font-weight: 500; }

.search-dd { position: relative; }
.dd-pop { position: absolute; z-index: 30; left: 0; right: 0; margin-top: 4px; max-height: 260px; overflow-y: auto; background: #fff; border: 1px solid #e2e8f0; border-radius: 10px; box-shadow: 0 8px 24px rgba(15,23,42,.14); }
.dd-item { display: flex; justify-content: space-between; align-items: center; gap: 10px; padding: 9px 12px; font-size: 13px; cursor: pointer; border-bottom: 1px solid #f1f5f9; }
.dd-item:last-child { border-bottom: none; }
.dd-item:hover { background: #f0fdfa; }
.dd-item.dd-sel { background: #0f766e; color: #fff; }
.dd-item.dd-sel .dd-meta, .dd-item.dd-sel .dd-sub { color: #d1fae5; }
.dd-meta { font-size: 12px; color: #64748b; white-space: nowrap; }
.dd-sub { color: #94a3b8; }
.picked { font-size: 13px; font-weight: 600; color: #0f766e; background: #f0fdfa; border: 1px solid #99f6e4; border-radius: 8px; padding: 8px 12px; }
</style>
