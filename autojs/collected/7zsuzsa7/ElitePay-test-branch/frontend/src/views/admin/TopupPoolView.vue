<template>
  <div>
    <div style="display:flex;align-items:center;justify-content:space-between;flex-wrap:wrap;gap:8px;margin-bottom:12px">
      <div>
        <h2 style="margin:0;font-size:18px">商户内充池</h2>
        <p style="margin:4px 0 0;font-size:12px;color:#94a3b8">各通道收款账号池 · 日/月收款限额 · 自动上分。通道无关,Coins/银行/USDT 统一管理。</p>
      </div>
      <button style="font-size:12px" @click="reloadAll" :disabled="loading">{{ $t('common.refresh') }}</button>
    </div>

    <!-- 通道 Tab -->
    <div class="tabs" style="display:flex;gap:6px;margin-bottom:12px;flex-wrap:wrap">
      <button v-for="c in channels" :key="c.code"
        :class="['pill', c.code === channel ? 'ok' : '']"
        style="cursor:pointer;border:1px solid #e2e8f0;padding:5px 12px"
        @click="switchChannel(c)">
        {{ c.label }}
        <span v-if="!c.available" style="font-size:10px;color:#f59e0b;margin-left:4px">即将开放</span>
      </button>
    </div>

    <!-- 未开放通道占位 -->
    <div v-if="!activeChannel || !activeChannel.available" class="panel" style="text-align:center;padding:36px;color:#94a3b8">
      <div style="font-size:32px;margin-bottom:8px">🚧</div>
      <div>{{ activeChannel ? activeChannel.label : '' }} 通道即将开放</div>
      <div style="font-size:12px;margin-top:6px">先以人工确认到账形态上线,自动入账随后接入(见内充通道设计)。</div>
    </div>

    <!-- 活跃通道:池管理 -->
    <template v-else>
      <div class="panel" style="margin-bottom:12px">
        <div style="display:flex;align-items:center;gap:12px;flex-wrap:nowrap;white-space:nowrap;overflow-x:auto">
          <label style="display:inline-flex;align-items:center;gap:6px;font-size:13px;cursor:pointer;flex-shrink:0">
            <input type="checkbox" :checked="autoCredit" @change="toggleAutoCredit($event.target.checked)" />
            <b>自动上分</b>
            <span :class="['pill', autoCredit ? 'err' : 'ok']" style="font-size:11px">{{ autoCredit ? '真动钱' : '观测' }}</span>
          </label>
          <span style="font-size:12px;color:#94a3b8;flex-shrink:0">轮巡 {{ pollerStatus ? (pollerStatus.intervalMs/1000)+'s' : '—' }}<span v-if="pollerStatus && pollerStatus.lastRunAt"> · 上次 {{ fmtTime(pollerStatus.lastRunAt) }}</span></span>
          <button style="font-size:12px;margin-left:auto;flex-shrink:0" @click="pollNow" :disabled="polling">手动轮巡</button>
        </div>
      </div>

      <div class="panel">
        <div style="display:flex;align-items:center;justify-content:space-between;margin-bottom:10px">
          <strong style="font-size:14px">{{ activeChannel.label }} 收款账号池</strong>
          <span style="display:flex;gap:8px">
            <button v-if="channel === 'PAYMONGO'" style="font-size:13px" @click="syncPaymongoWallet" :disabled="syncing" title="从 PayMongo 拉当前钱包账号写入池(户名默认 DBA PGPAYS,可编辑)">{{ syncing ? '同步中…' : '⟳ 从 PayMongo 同步钱包' }}</button>
            <button class="btn-primary" style="font-size:13px" @click="openAdd">+ 添加账号</button>
          </span>
        </div>
        <table style="width:100%">
          <thead>
            <tr>
              <th>账号</th>
              <th>收款信息</th>
              <th>状态</th>
              <th>占用</th>
              <th>收款限额(今日/本月)</th>
              <th>{{ $t('common.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-if="!pool.length"><td colspan="6" style="text-align:center;color:#94a3b8;padding:20px">暂无账号,点右上「+ 添加账号」</td></tr>
            <tr v-for="p in pool" :key="p.account_ref">
              <td><b>{{ p.label || p.account_ref }}</b> <code style="font-size:11px;color:#94a3b8">{{ p.account_ref }}</code></td>
              <td style="font-size:12px">
                <div v-if="p.receiver_phone">📱 {{ p.receiver_phone }}</div>
                <div v-if="p.receiver_bank">🏦 {{ p.receiver_bank }} {{ p.receiver_account || '' }}</div>
                <div v-if="p.receiver_name" style="color:#94a3b8">{{ p.receiver_name }}</div>
              </td>
              <td>
                <span v-if="!p.enabled" class="pill err">已停用</span>
                <span v-else-if="p.active_orders > 0" class="pill warn">占用中</span>
                <span v-else class="pill ok">空闲</span>
              </td>
              <td style="font-size:12px;color:#64748b">{{ p.active_orders > 0 ? p.active_orders + ' 单待付' : '—' }}</td>
              <td style="font-size:12px;white-space:nowrap">
                <div :style="{ color: overLimit(p, 'day') ? '#dc2626' : '#64748b' }">日 {{ fmtNum(p.received_today) }} / {{ p.daily_limit ? fmtNum(p.daily_limit) : '∞' }}</div>
                <div :style="{ color: overLimit(p, 'month') ? '#dc2626' : '#64748b' }">月 {{ fmtNum(p.received_month) }} / {{ p.monthly_limit ? fmtNum(p.monthly_limit) : '∞' }}</div>
              </td>
              <td style="white-space:nowrap">
                <button style="font-size:12px;padding:3px 8px" @click="editRow(p)">{{ $t('common.edit') }}</button>
                <button style="font-size:12px;padding:3px 8px;margin-left:6px" @click="toggleEnabled(p)">{{ p.enabled ? '停用' : '启用' }}</button>
              </td>
            </tr>
          </tbody>
        </table>

      </div>
    </template>

    <!-- 添加/编辑收款账号 弹框 -->
    <div v-if="showModal" class="modal-overlay" @click.self="closeModal">
      <div class="modal">
        <h3>{{ editing ? '编辑收款账号' : '添加收款账号' }} · {{ activeChannel?.label }}</h3>
        <div class="tp-form">
          <label class="tp-field">
            <span>账号引用{{ channel === 'COINS' ? '(coins 账号id)' : channel === 'USDT' ? '(收款地址)' : channel === 'PAYMONGO' ? '(PayMongo 钱包 id,用「同步钱包」自动填)' : '(银行账号)' }}</span>
            <select v-if="channel === 'COINS' && coinsAccounts.length" v-model="form.account_ref" :disabled="editing">
              <option value="" disabled>—</option>
              <option v-for="a in coinsAccounts" :key="a.id" :value="a.id">{{ a.label || a.id }} ({{ a.id }})</option>
            </select>
            <input v-else v-model="form.account_ref" :disabled="editing" placeholder="acc1 / 账号 / 地址" />
          </label>
          <label class="tp-field"><span>别名</span><input v-model="form.label" placeholder="#1" /></label>
          <label v-if="channel === 'COINS'" class="tp-field"><span>收款手机号</span><input v-model="form.receiver_phone" placeholder="09xx… / email" /></label>
          <template v-if="channel === 'BANK'">
            <label class="tp-field"><span>银行</span><input v-model="form.receiver_bank" placeholder="BPI / GCash…" /></label>
            <label class="tp-field"><span>收款账号</span><input v-model="form.receiver_account" /></label>
          </template>
          <template v-if="channel === 'PAYMONGO'">
            <label class="tp-field"><span>收款银行</span><input v-model="form.receiver_bank" placeholder="PayMongo" /></label>
            <label class="tp-field"><span>钱包收款账号(InstaPay/PESONet 转入此账号)</span><input v-model="form.receiver_account" placeholder="146120412799" /></label>
          </template>
          <label class="tp-field"><span>户名{{ channel === 'PAYMONGO' ? '(展示给商户的名字,默认 DBA PGPAYS;转账确认页显示的户名以 PayMongo 登记为准)' : '' }}</span><input v-model="form.receiver_name" :placeholder="channel === 'PAYMONGO' ? 'DBA PGPAYS' : ''" /></label>
          <div class="tp-row">
            <label class="tp-field"><span>日限额(空=不限)</span><input v-model="form.daily_limit" type="number" min="0" placeholder="∞" /></label>
            <label class="tp-field"><span>月限额(空=不限)</span><input v-model="form.monthly_limit" type="number" min="0" placeholder="∞" /></label>
          </div>
        </div>
        <div class="modal-footer">
          <button style="background:#f1f5f9" @click="closeModal">取消</button>
          <button class="btn-primary" @click="save" :disabled="!form.account_ref || saving">{{ saving ? '保存中…' : '保存' }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { adminApi } from '../../api/admin.js'
import { useToast } from '../../toast.js'

const { toast } = useToast()

const channels = ref([])
const channel = ref('COINS')
const activeChannel = computed(() => channels.value.find((c) => c.code === channel.value) || null)
const pool = ref([])
const autoCredit = ref(false)
const pollerStatus = ref(null)
const coinsAccounts = ref([])
const loading = ref(false)
const saving = ref(false)
const polling = ref(false)
const editing = ref(false)
const showModal = ref(false)
const blankForm = () => ({ account_ref: '', label: '', receiver_phone: '', receiver_bank: '', receiver_account: '', receiver_name: '', daily_limit: '', monthly_limit: '' })
const form = ref(blankForm())

const fmtNum = (v) => Number(v || 0).toLocaleString('en-US', { maximumFractionDigits: 2 })
const fmtTime = (t) => { try { return new Date(t).toLocaleTimeString() } catch { return '—' } }
const overLimit = (p, span) => {
  const lim = span === 'day' ? p.daily_limit : p.monthly_limit
  const used = span === 'day' ? p.received_today : p.received_month
  return lim && Number(used) >= Number(lim)
}

async function loadChannels() {
  try { channels.value = await adminApi.topupChannels() } catch (e) { channels.value = [{ code: 'COINS', label: 'Coins Personal', available: true }] }
}
async function loadPool() {
  if (!activeChannel.value || !activeChannel.value.available) { pool.value = []; return }
  loading.value = true
  try {
    const r = await adminApi.topupPool(channel.value)
    autoCredit.value = !!r.auto_credit
    pool.value = r.pool || []
  } catch (e) { toast(e.message, 'error') } finally { loading.value = false }
  try { pollerStatus.value = await adminApi.topupPollerStatus() } catch {}
  if (channel.value === 'COINS') { try { const r = await adminApi.coinsPool(); /* warm */ } catch {} }
}
async function loadCoinsAccounts() {
  try { const r = await adminApi.coinsAccounts(); coinsAccounts.value = (r && r.accounts) || [] } catch { coinsAccounts.value = [] }
}
async function reloadAll() { await loadChannels(); await loadPool() }

function switchChannel(c) { channel.value = c.code; resetForm(); loadPool() }

function openAdd() { resetForm(); showModal.value = true }
function editRow(p) {
  editing.value = true
  form.value = {
    account_ref: p.account_ref, label: p.label || '',
    receiver_phone: p.receiver_phone || '', receiver_bank: p.receiver_bank || '',
    receiver_account: p.receiver_account || '', receiver_name: p.receiver_name || '',
    daily_limit: p.daily_limit ?? '', monthly_limit: p.monthly_limit ?? '',
  }
  showModal.value = true
}
function resetForm() { editing.value = false; form.value = blankForm() }
function closeModal() { showModal.value = false; resetForm() }

async function save() {
  saving.value = true
  try {
    const f = form.value
    const norm = (v) => (v === '' || v == null || Number(v) <= 0 ? null : Number(v))
    await adminApi.topupPoolUpsert({
      channel: channel.value, account_ref: f.account_ref, label: f.label,
      receiver_phone: f.receiver_phone, receiver_bank: f.receiver_bank,
      receiver_account: f.receiver_account, receiver_name: f.receiver_name, enabled: 1,
      daily_limit: norm(f.daily_limit), monthly_limit: norm(f.monthly_limit),
    })
    toast('已保存', 'success')
    closeModal()
    await loadPool()
  } catch (e) { toast(e.message, 'error') } finally { saving.value = false }
}
async function toggleEnabled(p) {
  try { await adminApi.topupPoolEnabled(channel.value, p.account_ref, !p.enabled); await loadPool() }
  catch (e) { toast(e.message, 'error') }
}
async function toggleAutoCredit(on) {
  try { await adminApi.topupAutoCredit(channel.value, on); autoCredit.value = on; toast(on ? '已开启自动上分' : '已切回观测', 'success') }
  catch (e) { toast(e.message, 'error'); await loadPool() }
}
const syncing = ref(false)
async function syncPaymongoWallet() {
  syncing.value = true
  try { const r = await adminApi.topupPaymongoSyncWallet(); toast(`已同步钱包 ${r.receiver_account}(${r.wallet?.status || ''} · 可用 ₱${Number(r.wallet?.available || 0).toLocaleString()})`, 'success'); await loadPool() }
  catch (e) { toast(e.message, 'error') } finally { syncing.value = false }
}
async function pollNow() {
  polling.value = true
  try { const r = await adminApi.topupPollNow(); toast(`轮巡完成:匹配 ${r.matched||0} 上分 ${r.credited||0}`, 'success'); await loadPool() }
  catch (e) { toast(e.message, 'error') } finally { polling.value = false }
}

onMounted(async () => { await loadChannels(); await loadCoinsAccounts(); await loadPool() })
</script>

<style scoped>
.btn-primary { background:#2563eb; color:#fff; border-color:#2563eb; }
.btn-primary:disabled { opacity:.55; }
.tp-form { display:flex; flex-direction:column; gap:12px; }
.tp-field { display:flex; flex-direction:column; gap:4px; }
.tp-field > span { font-size:12px; color:#64748b; }
.tp-field input, .tp-field select { height:34px; padding:0 10px; font-size:13px; border:1px solid #cbd5e1; border-radius:5px; width:100%; box-sizing:border-box; }
.tp-row { display:flex; gap:12px; }
.tp-row .tp-field { flex:1; }
</style>
