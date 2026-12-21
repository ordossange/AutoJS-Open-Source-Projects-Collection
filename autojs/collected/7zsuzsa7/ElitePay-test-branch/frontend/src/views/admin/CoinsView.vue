<template>
  <div class="stack">
    <!-- 顶部:标题 + 刷新 -->
    <div style="display:flex;align-items:center;gap:12px;flex-wrap:wrap">
      <strong style="font-size:15px">{{ $t('coins.title') }}</strong>
      <template v-if="configured === false">
        <span class="pill err">{{ $t('coins.notConfigured') }}</span>
        <span style="color:#94a3b8;font-size:12px">{{ $t('coins.notConfiguredHint') }}</span>
      </template>
      <span style="margin-left:auto"></span>
      <button v-if="tab === 'accounts'" style="color:#0f766e;border-color:#5eead4" @click="doScan" :disabled="scanning">{{ scanning ? $t('coins.scanning') : $t('coins.scanNew') }}</button>
      <button @click="refreshAll" :disabled="loading">{{ $t('common.refresh') }}</button>
    </div>

    <!-- 汇总卡片 -->
    <div v-if="configured !== false" class="stat-cards">
      <div class="stat-card">
        <div class="stat-value">{{ accounts.length }}</div>
        <div class="stat-label">{{ $t('coins.accountsCount') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" style="font-size:22px;color:#0f766e">₱{{ money(aggregateTotal) }}</div>
        <div class="stat-label">{{ $t('coins.totalBalance') }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-value" :style="{ color: onlineCount < accounts.length ? '#d97706' : '#16a34a' }">{{ onlineCount }}/{{ accounts.length }}</div>
        <div class="stat-label">{{ $t('coins.online') }}</div>
      </div>
    </div>

    <!-- Tab 导航 -->
    <div v-if="configured !== false" class="tabs">
      <button v-for="tb in tabs" :key="tb.k" class="tab" :class="{ on: tab === tb.k }" @click="tab = tb.k">{{ $t(tb.labelKey) }}</button>
    </div>

    <!-- ══ Tab 1: 账号总览 ══ -->
    <div v-if="configured !== false && tab === 'accounts'" class="panel" style="overflow-x:auto">
      <table>
        <thead>
          <tr>
            <th>{{ $t('coins.colAccount') }}</th>
            <th>{{ $t('coins.colSession') }}</th>
            <th style="text-align:right">{{ $t('coins.totalBalance') }}</th>
            <th style="text-align:right">{{ $t('coins.fiatBalance') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!accounts.length">
            <td colspan="5" style="text-align:center;color:#94a3b8;padding:28px">{{ loading ? $t('common.loading') : $t('coins.noAccounts') }}</td>
          </tr>
          <tr v-for="a in accounts" :key="a.id">
            <td><b>{{ a.label || a.id }}</b> <code style="font-size:11px;color:#94a3b8">{{ a.id }}</code></td>
            <td>
              <span v-if="!a.hasSession" class="pill err">{{ $t('coins.notLoggedIn') }}</span>
              <span v-else-if="!isOnline(a)" class="pill err" :title="a.balanceError || ''">{{ $t('coins.sessionExpired') }}</span>
              <span v-else class="pill ok">{{ $t('coins.sessionOk') }}</span>
              <span v-if="a.hasSession && a.msToExpiry != null" style="margin-left:6px;font-size:12px;color:#64748b">
                {{ $t('coins.expiresIn') }} {{ hoursLeft(a.msToExpiry) }}
              </span>
              <span v-if="a.needRelogin" class="pill warn" style="margin-left:6px">{{ $t('coins.needRelogin') }}</span>
            </td>
            <td style="text-align:right;font-weight:600">
              <template v-if="a.balance">₱ {{ money(a.balance.total) }}</template>
              <span v-else style="color:#e11d48;font-size:12px">{{ a.balanceError || '—' }}</span>
              <button style="font-size:11px;padding:2px 6px;margin-left:6px;font-weight:400" @click="queryBalance(a)" :disabled="a._querying">{{ a._querying ? $t('coins.balanceQuerying') : $t('coins.balanceQuery') }}</button>
            </td>
            <td style="text-align:right;color:#475569">{{ a.balance ? '₱ ' + money(a.balance.fiat) : '—' }}</td>
            <td style="white-space:nowrap">
              <button style="font-size:12px;padding:3px 8px;color:#0f766e;border-color:#5eead4" @click="doHarvest(a)" :disabled="harvestingId === a.id">{{ harvestingId === a.id ? $t('coins.harvesting') : $t('coins.harvest') }}</button>
              <button style="font-size:12px;padding:3px 8px;margin-left:6px;color:#b45309;border-color:#fcd34d" @click="doRelogin(a)" :disabled="reloginingId === a.id">{{ $t('coins.relogin') }}</button>
              <button style="font-size:12px;padding:3px 8px;margin-left:6px" @click="openCreds(a)">{{ $t('coins.setCreds') }}</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- ══ Tab 2: 交易明细(分页)══ -->
    <div v-else-if="configured !== false && tab === 'tx'" class="panel">
      <div style="display:flex;align-items:center;gap:10px;flex-wrap:wrap;margin-bottom:12px">
        <label style="font-size:12px;color:#64748b">{{ $t('coins.selectAccount') }}
          <select v-model="txAccountId" style="display:block;min-width:160px" @change="reloadTx">
            <option v-for="a in accounts" :key="a.id" :value="a.id">{{ a.label || a.id }} ({{ a.id }})</option>
          </select>
        </label>
        <div style="display:inline-flex;gap:6px;align-self:flex-end">
          <button :class="['pill', txMode==='received' ? 'ok' : '']" style="cursor:pointer;border:1px solid #e2e8f0" @click="setTxMode('received')">{{ $t('coins.receivedTitle') }}</button>
          <button :class="['pill', txMode==='sent' ? 'warn' : '']" style="cursor:pointer;border:1px solid #e2e8f0" @click="setTxMode('sent')">{{ $t('coins.sentTitle') }}</button>
        </div>
        <label style="font-size:12px;color:#64748b;align-self:flex-end">
          <select v-model.number="days" style="display:block;max-width:130px" @change="reloadTx">
            <option :value="7">{{ $t('coins.last7') }}</option>
            <option :value="30">{{ $t('coins.last30') }}</option>
            <option :value="90">{{ $t('coins.last90') }}</option>
          </select>
        </label>
        <span style="color:#64748b;font-size:12px;align-self:flex-end">{{ $t('coins.txTotal', { n: txList.length }) }}</span>
        <span style="margin-left:auto"></span>
        <button style="font-size:12px;align-self:flex-end" @click="reloadTx" :disabled="receivedLoading">{{ $t('common.refresh') }}</button>
      </div>

      <table style="width:100%">
        <thead>
          <tr>
            <th style="text-align:left">{{ $t('coins.colTime') }}</th>
            <th style="text-align:left">{{ $t('coins.colType') }}</th>
            <th style="text-align:right">{{ $t('coins.colAmount') }}</th>
            <th v-if="txMode==='sent'" style="text-align:right">{{ $t('coins.colFee') }}</th>
            <th style="text-align:right">{{ $t('coins.colBalanceAfter') }}</th>
            <th style="text-align:left">{{ $t('coins.colTxId') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!txList.length"><td :colspan="txMode==='sent' ? 6 : 5" style="text-align:center;color:#94a3b8;padding:20px">{{ receivedLoading ? $t('common.loading') : (txMode==='sent' ? $t('coins.noSent') : $t('coins.noReceived')) }}</td></tr>
          <tr v-for="t in pagedTx" :key="t.txId">
            <td>{{ fmtTime(t.time) }}</td>
            <td>{{ t.typeName || t.type }}</td>
            <td style="text-align:right;font-weight:600" :style="{ color: Number(t.amount) < 0 ? '#e11d48' : '#0f766e' }">{{ Number(t.amount) < 0 ? '-' : '+' }}₱{{ money(Math.abs(Number(t.amount))) }}</td>
            <td v-if="txMode==='sent'" style="text-align:right;color:#94a3b8">{{ feeOf(t) ? '₱' + money(feeOf(t)) : '—' }}</td>
            <td style="text-align:right;color:#64748b">₱{{ money(t.balanceAfter) }}</td>
            <td><code style="font-size:11px">{{ t.txId }}</code></td>
          </tr>
        </tbody>
      </table>

      <div class="pager" v-if="txList.length > txPageSize">
        <button :disabled="txPage<=1" @click="txPage--">{{ $t('common.prev') }}</button>
        <span>{{ $t('coins.pageInfo', { page: txPage, pages: txTotalPages, count: txList.length }) }}</span>
        <button :disabled="txPage>=txTotalPages" @click="txPage++">{{ $t('common.next') }}</button>
      </div>
    </div>


    <!-- ══ Tab 3: 转账(代付/提现,后台人工确认)══ -->
    <div v-else-if="configured !== false && tab === 'transfer'" class="panel">
      <div class="stack xfer-form" style="gap:14px;max-width:600px">
        <!-- Step 1: 出款 Coins 账号 -->
        <label style="font-size:12px;color:#64748b">{{ $t('coins.xferFromAccount') }}
          <select v-model="xfer.accountId" style="display:block;min-width:220px" @change="onXferAccountChange">
            <option value="">—</option>
            <option v-for="a in accounts" :key="a.id" :value="a.id">{{ a.label || a.id }} ({{ a.id }}){{ a.balance ? ' · ₱'+money(a.balance.total) : '' }}</option>
          </select>
        </label>
        <div v-if="xfer.avail != null" style="font-size:12px;color:#0f766e">{{ $t('coins.availForWithdraw') }}: ₱{{ money(xfer.avail) }}</div>

        <!-- Step 2: 本站 / 外部 -->
        <div>
          <div style="font-size:12px;color:#64748b;margin-bottom:6px">{{ $t('coins.xferDestType') }}</div>
          <div class="seg-group">
            <button type="button" :class="['seg', xfer.dest==='onsite' ? 'seg-on' : '']" @click="setDest('onsite')">{{ $t('coins.xferDestOnsite') }}</button>
            <button type="button" :class="['seg', xfer.dest==='external' ? 'seg-on' : '']" @click="setDest('external')">{{ $t('coins.xferDestExternal') }}</button>
          </div>
        </div>

        <!-- 本站:搜索选号(GCash 短信池)-->
        <div v-if="xfer.dest==='onsite'" class="search-dd" @keydown.esc="onsiteOpen=false">
          <label style="font-size:12px;color:#64748b">{{ $t('coins.xferOnsitePick') }}
            <input v-model="onsiteQuery" @focus="openOnsite" @input="searchOnsite" :placeholder="$t('coins.xferOnsitePh')" style="display:block;width:100%" />
          </label>
          <div v-if="onsiteOpen && onsiteResults.length" class="dd-pop">
            <div v-for="a in onsiteResults" :key="a.recipientAccountNumber"
                 :class="['dd-item', xfer.recipientAccountNumber===a.recipientAccountNumber ? 'dd-sel' : '']"
                 @click="pickOnsite(a)">
              <span><span v-if="a.type==='paymongo'" class="pill ok" style="margin-right:6px">PayMongo</span><b>{{ a.recipientAccountNumber }}</b>{{ a.recipientName ? ' · '+a.recipientName : '' }}</span>
              <span class="dd-meta">{{ a.balance!=null ? '₱'+money(a.balance) : '' }}{{ a.deviceName ? ' · '+a.deviceName : '' }}</span>
            </div>
          </div>
        </div>

        <!-- 外部:常用快捷 + 搜索渠道 -->
        <div v-else class="search-dd" @keydown.esc="chOpen=false">
          <div v-if="quickChannels.length" style="margin-bottom:8px">
            <div style="font-size:12px;color:#64748b;margin-bottom:6px">{{ $t('coins.xferQuick') }}</div>
            <div class="quick-chips">
              <button v-for="c in quickChannels" :key="'q-'+c.subject" type="button" :class="['chip', xfer.channelSubject===c.subject ? 'chip-on' : '']" @click="pickChannel(c)">{{ c.quickLabel }}</button>
            </div>
          </div>
          <label style="font-size:12px;color:#64748b">{{ $t('coins.xferChannel') }}
            <input v-model="xfer.channelQuery" @focus="openChannels" @input="filterChannels" :placeholder="$t('coins.xferChannelPh')" style="display:block;width:100%" />
          </label>
          <div v-if="chOpen && filteredChannels.length" class="dd-pop">
            <div v-for="c in filteredChannels" :key="c.subject"
                 :class="['dd-item', xfer.channelSubject===c.subject ? 'dd-sel' : '']"
                 @click="pickChannel(c)">
              <span>{{ c.name }} <span class="dd-sub">[{{ c.subject }}]</span></span>
              <span class="dd-meta">{{ (c.rails||[]).map(r=>r.channel).join('/') }}</span>
            </div>
          </div>
        </div>

        <!-- 已选目的地 -->
        <div v-if="xfer.channelSubject" class="picked">
          ✓ {{ xfer.pickedLabel }}<span v-if="xfer.dest==='external'"> · {{ $t('coins.xferFee') }} ₱{{ xfer.fee }}</span>
        </div>

        <!-- 到账通道:InstaPay 实时 / PESONET 次日(多 rail 才显示)-->
        <div v-if="xfer.rails.length > 1">
          <div style="font-size:12px;color:#64748b;margin-bottom:6px">{{ $t('coins.xferRail') }}</div>
          <div class="seg-group">
            <button v-for="r in xfer.rails" :key="r.channel" type="button"
                    :class="['seg','seg-sm', xfer.channelName===r.channel ? 'seg-on' : '']"
                    @click="selectRail(r.channel)">
              {{ railLabel(r.channel) }}<span class="seg-hint">{{ railHint(r) }}</span>
            </button>
          </div>
        </div>

        <div style="display:grid;grid-template-columns:1fr 1fr;gap:10px">
          <label style="font-size:12px;color:#64748b">{{ $t('coins.xferRecipientNo') }}
            <input v-model.trim="xfer.recipientAccountNumber" :readonly="xfer.dest==='onsite'" @input="checkAuth" style="display:block;width:100%" :style="xfer.dest==='onsite' ? 'background:#f1f5f9' : ''" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('coins.xferRecipientName') }}
            <input v-model.trim="xfer.recipientName" style="display:block;width:100%" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('coins.xferAmount') }}
            <input v-model="xfer.amount" type="number" min="1" style="display:block;width:100%" @input="checkAuth" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('coins.xferFee') }}
            <input v-model="xfer.fee" type="number" min="0" style="display:block;width:100%" />
          </label>
        </div>

        <div v-if="xfer.authType != null" :style="{fontSize:'12px', color: xfer.authType===0 ? '#16a34a' : '#b45309'}">
          {{ xfer.authType === 0 ? $t('coins.xferAuthOk') : $t('coins.xferAuthNeed') }}
        </div>
        <div v-if="xfer.error" style="color:#dc2626;font-size:13px">{{ xfer.error }}</div>
        <div v-if="xfer.result" style="color:#16a34a;font-size:13px">orderId: {{ xfer.result.orderId }} · {{ $t('coins.xferStatus') }}: {{ xfer.orderStatus || '…' }}</div>

        <button class="primary" :disabled="xfer.submitting || !xfer.accountId || !xfer.channelSubject || !xfer.recipientAccountNumber || !xfer.amount" @click="submitTransfer">
          {{ xfer.submitting ? $t('coins.xferSubmitting') : $t('coins.xferConfirm') }}
        </button>
        <p style="font-size:11px;color:#94a3b8">{{ $t('coins.xferWarn') }}</p>
      </div>
    </div>

    <!-- 设登录凭据 弹窗 -->
    <div v-if="credsFor" class="modal-mask" @click.self="credsFor = null">
      <div class="panel" style="max-width:440px;width:92%">
        <strong style="font-size:14px">{{ $t('coins.credsTitle') }}</strong>
        <p style="font-size:12px;color:#94a3b8;margin:6px 0 12px">{{ credsFor.label || credsFor.id }} · {{ $t('coins.credsHint') }}</p>
        <div class="stack" style="gap:10px">
          <label style="font-size:12px;color:#64748b">{{ $t('coins.credsPhone') }}
            <input v-model="creds.phone" style="display:block;width:100%" :placeholder="$t('coins.credPhonePlaceholder')" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('coins.credsMpin') }}
            <input v-model="creds.mpin" type="password" style="display:block;width:100%" autocomplete="off" />
          </label>
          <label style="font-size:12px;color:#64748b">{{ $t('coins.credsTotp') }}
            <input v-model="creds.totpSecret" type="password" style="display:block;width:100%" autocomplete="off" />
          </label>
        </div>
        <div style="display:flex;gap:8px;justify-content:flex-end;margin-top:14px">
          <button @click="credsFor = null">{{ $t('coins.cancel') }}</button>
          <button @click="saveCreds" :disabled="savingCreds">{{ $t('coins.save') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { adminApi } from '../../api/admin.js'
import { useToast } from '../../toast.js'

const { t } = useI18n()
const { toast } = useToast()

const tabs = [
  { k: 'accounts', labelKey: 'coins.tabAccounts' },
  { k: 'tx', labelKey: 'coins.tabTx' },
  { k: 'transfer', labelKey: 'coins.tabTransfer' },
]
const tab = ref('accounts')

const configured = ref(null)
const accounts = ref([])
const loading = ref(false)
const reloginingId = ref(null)
const harvestingId = ref(null)
const scanning = ref(false)

// 交易明细(单账号 + 分页)
const txAccountId = ref('')
const txAll = ref([])
const txMode = ref('received')
const receivedLoading = ref(false)
const days = ref(30)
const txPage = ref(1)
const txPageSize = 30
const txList = computed(() => txMode.value === 'sent'
  ? txAll.value.filter(t => Number(t.amount) < 0)
  : txAll.value.filter(t => Number(t.amount) >= 0))
const txTotalPages = computed(() => Math.max(1, Math.ceil(txList.value.length / txPageSize)))
const pagedTx = computed(() => txList.value.slice((txPage.value - 1) * txPageSize, txPage.value * txPageSize))

// 收款账号池 / 轮巡
const pool = ref([])
const autoCredit = ref(false)
const pollerStatus = ref(null)
const polling = ref(false)
const savingPool = ref(false)
const poolForm = ref({ coins_account_id: '', label: '', receiver_phone: '', receiver_name: '', daily_limit: '', monthly_limit: '' })
const fmtNum = (v) => Number(v || 0).toLocaleString('en-US', { maximumFractionDigits: 2 })
const overLimit = (p, span) => {
  const lim = span === 'day' ? p.daily_limit : p.monthly_limit
  const used = span === 'day' ? p.received_today : p.received_month
  return lim && Number(used) >= Number(lim)
}
// 设登录凭据
const credsFor = ref(null)
const creds = ref({ phone: '', mpin: '', totpSecret: '' })
const savingCreds = ref(false)

const aggregateTotal = computed(() => accounts.value.reduce((s, a) => s + (a.balance ? Number(a.balance.total) : 0), 0))
// 真实在线:优先用 coins-web 的 online(以查余额为准);无该字段时兜底用 cookie 判定
function isOnline(a) { return a.online != null ? a.online : (a.hasSession && !a.expired) }
const onlineCount = computed(() => accounts.value.filter(a => isOnline(a)).length)

// 手动查询某账号余额:真发一次请求,据结果刷新余额 + 真实在线状态
async function queryBalance(a) {
  a._querying = true
  try {
    a.balance = await adminApi.coinsBalance(a.id); a.balanceError = null; a.online = true
  } catch (e) {
    a.balance = null; a.balanceError = e.message; a.online = false
  } finally { a._querying = false }
}

function money(v) { return v == null ? '—' : Number(v).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 }) }
function fmtTime(t) { return t ? String(t).replace('T', ' ').slice(0, 19) : '—' }
function hoursLeft(ms) { return ms == null ? '—' : (ms <= 0 ? '0h' : (ms / 3600000).toFixed(1) + 'h') }
// Coins 出款(Cash Out)固定手续费 ₱5;changed 已含手续费(如 -50005 = ₱50000 + ₱5)。直接推算,不查接口。
const COINS_CASHOUT_FEE = 5
function feeOf(t) { return t.type === 'FIAT_WITHDRAWAL' ? COINS_CASHOUT_FEE : 0 }

async function loadAccounts() {
  loading.value = true
  try {
    const r = await adminApi.coinsAccounts()
    configured.value = r.configured
    accounts.value = r.accounts || []
    if (!txAccountId.value && accounts.value.length) txAccountId.value = accounts.value[0].id
  } catch (e) { toast(e.message, 'error') }
  finally { loading.value = false }
}
async function refreshAll() { await loadAccounts() }

async function doRelogin(a) {
  reloginingId.value = a.id
  try { await adminApi.coinsRelogin(a.id); toast(t('coins.reloginOk'), 'success'); await loadAccounts() }
  catch (e) { toast(e.message, 'error') }
  finally { reloginingId.value = null }
}
// 通知本地电脑(Mac)拉取该账号会话上传;约 1 分钟内完成后刷新即可看到会话更新
async function doHarvest(a) {
  harvestingId.value = a.id
  try { await adminApi.coinsHarvest(a.id); toast(t('coins.harvestQueued'), 'success') }
  catch (e) { toast(e.message, 'error') }
  finally { harvestingId.value = null }
}
// 扫描新账号:通知本地电脑发现比特里新登录的 Coins 窗口,自动建账号+同步(约1-2分钟)
async function doScan() {
  scanning.value = true
  try { await adminApi.coinsScan(); toast(t('coins.scanQueued'), 'success') }
  catch (e) { toast(e.message, 'error') }
  finally { scanning.value = false }
}

// ── 交易明细 ──────────────────────────────────────────────
function viewTx(a) { txAccountId.value = a.id; txMode.value = 'received'; tab.value = 'tx'; reloadTx() }
function setTxMode(mode) { txMode.value = mode; txPage.value = 1 }
async function reloadTx() {
  if (!txAccountId.value) return
  receivedLoading.value = true
  txPage.value = 1
  try {
    txAll.value = await adminApi.coinsTransactions(txAccountId.value, { days: days.value, bizSubject: '' }) || []
  } catch (e) { toast(e.message, 'error') }
  finally { receivedLoading.value = false }
}

// ── 收款账号池 ──────────────────────────────────────────────
async function loadPool() {
  try {
    const r = await adminApi.coinsPool()
    autoCredit.value = !!r.auto_credit
    pool.value = r.pool || []
  } catch (e) { /* 未配置时静默 */ }
  try { pollerStatus.value = await adminApi.coinsPollerStatus() } catch {}
}
function editPool(p) {
  poolForm.value = {
    coins_account_id: p.coins_account_id, label: p.label || '',
    receiver_phone: p.receiver_phone || '', receiver_name: p.receiver_name || '',
    daily_limit: p.daily_limit ?? '', monthly_limit: p.monthly_limit ?? '',
  }
}
async function savePool() {
  savingPool.value = true
  try {
    const f = poolForm.value
    await adminApi.coinsPoolUpsert({
      ...f, enabled: 1,
      daily_limit: f.daily_limit === '' || Number(f.daily_limit) <= 0 ? null : Number(f.daily_limit),
      monthly_limit: f.monthly_limit === '' || Number(f.monthly_limit) <= 0 ? null : Number(f.monthly_limit),
    })
    toast(t('coins.poolSaved'), 'success')
    poolForm.value = { coins_account_id: '', label: '', receiver_phone: '', receiver_name: '', daily_limit: '', monthly_limit: '' }
    await loadPool()
  } catch (e) { toast(e.message, 'error') }
  finally { savingPool.value = false }
}
async function togglePool(p) {
  try { await adminApi.coinsPoolEnabled(p.coins_account_id, !p.enabled); await loadPool() }
  catch (e) { toast(e.message, 'error') }
}
async function toggleAutoCredit() {
  const turningOn = !autoCredit.value
  if (turningOn && !confirm(t('coins.autoConfirm'))) return
  try {
    const r = await adminApi.coinsAutoCredit(turningOn)
    autoCredit.value = !!r.auto_credit
    toast(autoCredit.value ? t('coins.autoNowOn') : t('coins.autoNowOff'), 'success')
  } catch (e) { toast(e.message, 'error') }
}
async function pollNow() {
  polling.value = true
  try {
    const s = await adminApi.coinsPollNow()
    toast(`${t('coins.polled')}: ${s.matched || 0} matched / ${s.credited || 0} credited`, 'success')
    await loadPool()
  } catch (e) { toast(e.message, 'error') }
  finally { polling.value = false }
}

// ── 设登录凭据 ──────────────────────────────────────────────
function openCreds(a) { credsFor.value = a; creds.value = { phone: '', mpin: '', totpSecret: '' } }
async function saveCreds() {
  savingCreds.value = true
  try {
    const body = {}
    for (const k of ['phone', 'mpin', 'totpSecret']) if (creds.value[k]) body[k] = creds.value[k].trim()
    await adminApi.coinsSetLogin(credsFor.value.id, body)
    toast(t('coins.credsSaved'), 'success')
    credsFor.value = null
  } catch (e) { toast(e.message, 'error') }
  finally { savingCreds.value = false }
}

// ── Coins 转账(代付,后台人工确认)──────────────────────────────────────────
// dest: onsite=本站账号(GCash短信池,以后加银行卡) / external=外部账号(渠道搜索)
const xfer = ref({ dest: 'onsite', accountId: '', channelQuery: '', channelSubject: '', channelName: '', pickedLabel: '', rails: [], recipientAccountNumber: '', recipientName: '', amount: '', fee: '0', avail: null, authType: null, submitting: false, error: '', result: null, orderStatus: '' })

// 到账通道:INSTAPAY=实时(跨行常用) / PESONET(SWIFTPAY_PESONET)=次日
function railLabel(ch) {
  const c = String(ch || '').toUpperCase()
  if (c.includes('INSTA')) return t('coins.railInstapay')
  if (c.includes('PESO')) return t('coins.railPesonet')
  return ch
}
function railHint(r) { return r && r.max != null ? '≤₱' + money(r.max) : '' }
function defaultRail(rails) {
  const insta = (rails || []).find(r => String(r.channel).toUpperCase().includes('INSTA'))
  return (insta || (rails || [])[0])?.channel || 'INSTAPAY'
}
// 手续费:Coins 同行免 / PESONET 次日免 / InstaPay 跨行实时 ₱5
function computeFee(subject, channelName) {
  if (subject === 'coins') return '0'
  if (String(channelName || '').toUpperCase().includes('PESO')) return '0'
  return '5'
}
function selectRail(ch) {
  xfer.value.channelName = ch
  xfer.value.fee = computeFee(xfer.value.channelSubject, ch)
  checkAuth()
}
const allChannels = ref([])
const filteredChannels = ref([])
// 常用银行/钱包快捷按钮:按 Coins 渠道表里实际存在的匹配,匹配不到就不显示
const QUICK_CHANNELS = [
  ['GCash', /^gcash$|g-?xchange/i], ['Maya', /^maya$|paymaya/i], ['PayMongo', /paymongo/i],
  ['BPI', /^bpi\b|bank of the philippine islands/i], ['BDO', /^bdo\b|banco de oro/i], ['UnionBank', /^union ?bank/i],
  ['Metrobank', /^metrobank/i], ['Landbank', /^land ?bank/i], ['RCBC', /^rcbc/i], ['Security Bank', /^security bank/i],
  ['PNB', /^pnb\b|philippine national bank/i], ['China Bank', /^china ?bank/i], ['EastWest', /^east ?west/i],
  ['GoTyme', /gotyme/i], ['SeaBank', /seabank/i], ['CIMB', /^cimb/i],
]
// 同一家可能有多条(BDO / BDO Network Bank、China Bank / China Bank Savings…):取名字最短的那条,通常就是主行
const quickChannels = computed(() => QUICK_CHANNELS.map(([label, re]) => {
  const hits = allChannels.value.filter(x => re.test(String(x.name || '')) || re.test(String(x.subject || '')))
  if (!hits.length) return null
  const c = hits.slice().sort((a, b) => String(a.name || '').length - String(b.name || '').length)[0]
  return { ...c, quickLabel: label }
}).filter(Boolean))
const chOpen = ref(false)
// 本站账号(GCash 短信池)
const onsiteQuery = ref('')
const onsiteResults = ref([])
const onsiteOpen = ref(false)

async function loadChannels() {
  try { const d = await adminApi.coinsChannels(''); allChannels.value = d.channels || []; filteredChannels.value = allChannels.value.slice(0, 60) } catch (e) { /* ignore */ }
}

// 切换 本站/外部:清空目的地选择,避免串号
function setDest(d) {
  const f = xfer.value
  if (f.dest === d) return
  f.dest = d
  f.channelSubject = ''; f.channelName = ''; f.pickedLabel = ''; f.rails = []
  f.recipientAccountNumber = ''; f.recipientName = ''; f.fee = '0'; f.authType = null
  onsiteOpen.value = false; chOpen.value = false; onsiteQuery.value = ''; f.channelQuery = ''
  if (d === 'onsite') loadOnsite('')
}

// ── 外部:渠道搜索下拉 ──
function openChannels() { chOpen.value = true; filterChannels() }
function filterChannels() {
  const q = xfer.value.channelQuery.trim().toLowerCase()
  const src = allChannels.value
  // 完全/前缀匹配优先,再包含匹配
  const scored = (!q ? src : src.filter(c => (c.name || '').toLowerCase().includes(q) || (c.subject || '').toLowerCase().includes(q))
    .sort((a, b) => rank(a, q) - rank(b, q)))
  filteredChannels.value = scored.slice(0, 80)
}
function rank(c, q) {
  const n = (c.name || '').toLowerCase(), s = (c.subject || '').toLowerCase()
  if (n === q || s === q) return 0
  if (n.startsWith(q) || s.startsWith(q)) return 1
  return 2
}
// 选中渠道:带出手续费(Coins 同行免费,跨行统一 ₱5),收起下拉
function pickChannel(c) {
  const f = xfer.value
  f.channelSubject = c.subject
  f.rails = c.rails || []
  f.channelName = defaultRail(f.rails)
  f.pickedLabel = `${c.name} [${c.subject}]`
  f.channelQuery = c.name
  f.fee = computeFee(f.channelSubject, f.channelName)
  chOpen.value = false
  checkAuth()
}

// ── 本站:GCash 短信池搜索下拉 ──
function openOnsite() { onsiteOpen.value = true; if (!onsiteResults.value.length) loadOnsite(onsiteQuery.value) }
let _onsiteTimer
function searchOnsite() {
  onsiteOpen.value = true
  clearTimeout(_onsiteTimer)
  _onsiteTimer = setTimeout(() => loadOnsite(onsiteQuery.value), 300)
}
async function loadOnsite(q) {
  try { onsiteResults.value = await adminApi.coinsOnsiteAccounts(q || '') } catch (e) { onsiteResults.value = [] }
}
// 选中本站号:带出收款方 + 渠道(gcash/InstaPay),收起下拉
function pickOnsite(a) {
  const f = xfer.value
  f.channelSubject = a.channelSubject || 'gcash'
  const gc = allChannels.value.find(x => x.subject === f.channelSubject)
  f.rails = gc?.rails || []
  f.channelName = a.channelName || defaultRail(f.rails)
  f.recipientAccountNumber = a.recipientAccountNumber
  f.recipientName = a.recipientName || ''
  f.pickedLabel = a.label
  f.fee = computeFee(f.channelSubject, f.channelName)
  onsiteQuery.value = a.label
  onsiteOpen.value = false
  checkAuth()
}
async function onXferAccountChange() {
  xfer.value.avail = null; xfer.value.authType = null
  if (!xfer.value.accountId) return
  try { const d = await adminApi.coinsAvail(xfer.value.accountId); xfer.value.avail = d.avail ?? d.availFiat } catch (e) { /* ignore */ }
  checkAuth()
}
let _authTimer
function checkAuth() {
  clearTimeout(_authTimer)
  _authTimer = setTimeout(async () => {
    const f = xfer.value
    if (!f.accountId || !f.amount || !f.recipientAccountNumber) { f.authType = null; return }
    try { const d = await adminApi.coinsRequiredAuth(f.accountId, { amount: f.amount, bankNo: f.recipientAccountNumber, fee: f.fee || '0' }); f.authType = d?.need?.[0]?.[0]?.type } catch (e) { f.authType = null }
  }, 500)
}
async function submitTransfer() {
  const f = xfer.value
  const ch = allChannels.value.find(c => c.subject === f.channelSubject)
  const rail = (ch?.rails || []).find(r => r.channel === 'INSTAPAY') || (ch?.rails || [])[0]
  const channelName = f.channelName || rail?.channel || 'INSTAPAY'
  if (!confirm(t('coins.xferConfirmMsg', { acc: f.accountId, amt: f.amount, fee: f.fee || 0, to: (f.pickedLabel || ch?.name || f.channelSubject), no: f.recipientAccountNumber }))) return
  f.submitting = true; f.error = ''; f.result = null; f.orderStatus = ''
  try {
    const r = await adminApi.coinsTransfer({ accountId: f.accountId, channelName, channelSubject: f.channelSubject, recipientAccountNumber: f.recipientAccountNumber, recipientName: f.recipientName, amount: f.amount, fee: f.fee || '0' })
    f.result = r; toast(t('coins.xferSubmitted', { id: r.orderId || '' }), 'success')
    if (r.orderId) pollXferOrder(f.accountId, r.orderId)
  } catch (e) { f.error = e.message; toast(e.message, 'error') }
  finally { f.submitting = false }
}
async function pollXferOrder(accId, orderId) {
  for (let i = 0; i < 10; i += 1) {
    await new Promise(z => setTimeout(z, i === 0 ? 3000 : 5000))
    try { const d = await adminApi.coinsTransferOrder(accId, orderId); xfer.value.orderStatus = d?.status || ''; if (['SUCCEEDED', 'FAILED', 'CANCELLED'].includes(String(d?.status).toUpperCase())) return } catch (e) { /* ignore */ }
  }
}

onMounted(async () => { await loadAccounts(); loadChannels(); loadOnsite('') })
</script>

<style scoped>
.tabs { display: inline-flex; align-items: center; gap: 4px; border-bottom: 2px solid #e2e8f0; }
.tab { height: 36px; padding: 0 18px; font-size: 13px; font-weight: 500; color: #94a3b8; background: transparent; border: none; border-radius: 8px 8px 0 0; cursor: pointer; white-space: nowrap; margin-bottom: -2px; }
.tab:hover:not(.on) { color: #475569; background: #f1f5f9; }
.tab.on { background: #0f766e; color: #fff; font-weight: 700; border-radius: 8px; box-shadow: 0 2px 8px rgba(15,118,110,.28); }
.pager { display: flex; gap: 12px; align-items: center; justify-content: center; padding: 12px; font-size: 13px; }
.modal-mask { position: fixed; inset: 0; background: rgba(15,23,42,.45); display: flex; align-items: center; justify-content: center; z-index: 50; }

/* 转账:本站/外部 分段切换 */
.seg-group { display: inline-flex; gap: 8px; }
.seg { height: 38px; padding: 0 22px; font-size: 14px; font-weight: 600; color: #475569; background: #f1f5f9; border: 1.5px solid #e2e8f0; border-radius: 10px; cursor: pointer; transition: all .12s; }
.seg:hover { border-color: #cbd5e1; }
.seg-on { color: #fff; background: #0f766e; border-color: #0f766e; box-shadow: 0 2px 8px rgba(15,118,110,.3); }
.seg-sm { height: 34px; padding: 0 14px; font-size: 13px; display: inline-flex; align-items: center; gap: 6px; }
.seg-hint { font-size: 11px; opacity: .7; font-weight: 500; }

/* 转账:搜索下拉 */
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
.quick-chips { display: flex; flex-wrap: wrap; gap: 6px; }
.chip { height: 30px; padding: 0 12px; font-size: 12px; font-weight: 600; color: #475569; background: #f1f5f9; border: 1.5px solid #e2e8f0; border-radius: 999px; cursor: pointer; }
.chip:hover { border-color: #99f6e4; background: #f0fdfa; color: #0f766e; }
.chip-on { color: #fff; background: #0f766e; border-color: #0f766e; }
</style>
