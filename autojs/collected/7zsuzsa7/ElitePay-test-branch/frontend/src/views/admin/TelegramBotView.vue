<template>
  <div class="tg-page">

    <!-- ══ Status cards ══ -->
    <div class="tg-cards">
      <div class="tg-card">
        <div class="tg-card-value" :class="status?.enabled ? 'tg-val-ok' : 'tg-val-off'">
          {{ status?.enabled ? $t('telegramBot.connected') : $t('telegramBot.notConfigured') }}
        </div>
        <div class="tg-card-label">{{ $t('telegramBot.botStatus') }}</div>
      </div>
      <div class="tg-card">
        <div class="tg-card-value">{{ status?.me?.username ? '@' + status.me.username : '—' }}</div>
        <div class="tg-card-label">{{ $t('telegramBot.botUsername') }}</div>
      </div>
      <div class="tg-card">
        <div class="tg-card-value">{{ status?.activeBindings ?? '—' }}</div>
        <div class="tg-card-label">{{ $t('telegramBot.activeBindings') }}</div>
      </div>
      <div class="tg-card">
        <div class="tg-card-value tg-val-webhook">{{ status?.webhookInfo?.url ? '✓' : '—' }}</div>
        <div class="tg-card-label">{{ $t('telegramBot.webhookStatus') }}</div>
      </div>
    </div>

    <!-- ══ Tab 导航 ══ -->
    <div class="tg-tabs">
      <button v-for="tb in tabs" :key="tb.k" :class="['tg-tab', { on: tab === tb.k }]" @click="tab = tb.k">{{ tb.label }}</button>
    </div>

    <!-- ══════ 配置 ══════ -->
    <div v-show="tab === 'config'" class="tg-tab-pane">
    <!-- ══ Bot 配置(token + 启用)══ -->
    <div class="panel">
      <h3 class="tg-section-title">Bot 配置</h3>
      <div class="tg-config">
        <label class="tg-field">
          <span class="tg-field-label">Bot Token（BotFather 分配）</span>
          <input v-model.trim="botToken" type="password" autocomplete="off" placeholder="123456:ABC-DEF…" class="tg-input" />
        </label>
        <label class="tg-switch">
          <input type="checkbox" v-model="botEnabled" />
          <span>启用 Bot</span>
        </label>
        <button class="tg-btn tg-btn-primary" @click="saveConfig" :disabled="savingConfig">保存配置</button>
      </div>
      <p class="tg-hint">保存并启用后，再到下方 Webhook 设置公网地址即可连接。</p>
    </div>

    <!-- ══ Webhook config ══ -->
    <div class="panel">
      <h3 class="tg-section-title">Webhook</h3>
      <div v-if="status?.webhookInfo?.url" class="tg-webhook-current">
        <span class="tg-webhook-url">{{ status.webhookInfo.url }}</span>
        <button class="tg-btn tg-btn-danger" @click="doDeleteWebhook">{{ $t('telegramBot.deleteWebhook') }}</button>
      </div>
      <div class="tg-webhook-form">
        <input v-model.trim="webhookUrl" placeholder="https://your-domain.com/api/telegram/webhook" class="tg-input" />
        <button class="tg-btn" @click="doSetWebhook" :disabled="!webhookUrl">{{ $t('telegramBot.setWebhook') }}</button>
      </div>
      <p class="tg-hint">地址填网关公网域名 + <code>/api/telegram/webhook</code>（已按当前站点预填）。Telegram 只接受 HTTPS 且可公网访问的地址。</p>
      <div v-if="status?.webhookInfo" class="tg-webhook-info">
        <span v-if="status.webhookInfo.pending_update_count != null">Pending updates: {{ status.webhookInfo.pending_update_count }}</span>
        <span v-if="status.webhookInfo.last_error_message" class="tg-webhook-error">Error: {{ status.webhookInfo.last_error_message }}</span>
      </div>
    </div>

    </div>

    <!-- ══════ 工具 ══════ -->
    <div v-show="tab === 'tools'" class="tg-tab-pane">
    <!-- ══ Supported commands ══ -->
    <div class="panel">
      <h3 class="tg-section-title">{{ $t('telegramBot.commands') }}</h3>
      <div class="tg-commands">
        <div class="tg-command">绑定管理群 绑定码 / admin bind CODE</div>
        <div class="tg-command">日报 / report / 管理日报 / admin report</div>
        <div class="tg-command">余额 / balance</div>
        <div class="tg-command">代收 订单号 / payin orderNo</div>
        <div class="tg-command">代付 订单号 / payout orderNo</div>
        <div class="tg-command">{{ $t('telegramBot.commandBalance') }}</div>
        <div class="tg-command">{{ $t('telegramBot.commandOrders') }}</div>
        <div class="tg-command">{{ $t('telegramBot.commandQuery') }}</div>
        <div class="tg-command">{{ $t('telegramBot.commandUnbind') }}</div>
      </div>
    </div>

    <!-- ══ Daily reports ══ -->
    <div class="panel">
      <h3 class="tg-section-title">{{ $t('telegramBot.reports') }}</h3>
      <div class="tg-test-form">
        <input v-model.trim="reportDate" placeholder="YYYY-MM-DD" class="tg-input-sm" />
        <input v-model.trim="reportMerchantId" placeholder="Merchant ID" class="tg-input-sm" />
        <button class="tg-btn" @click="sendAdminReport">{{ $t('telegramBot.sendAdminReport') }}</button>
        <button class="tg-btn" @click="sendMerchantReport" :disabled="!reportMerchantId">{{ $t('telegramBot.sendMerchantReport') }}</button>
      </div>
    </div>

    <!-- ══ Test message ══ -->
    <div class="panel">
      <h3 class="tg-section-title">{{ $t('telegramBot.sendTest') }}</h3>
      <div class="tg-test-form">
        <input v-model.trim="testChatId" :placeholder="$t('telegramBot.testChatId')" class="tg-input-sm" />
        <input v-model.trim="testMessage" :placeholder="$t('telegramBot.testMessage')" class="tg-input" />
        <button class="tg-btn" @click="doSendTest" :disabled="!testChatId">{{ $t('telegramBot.sendTest') }}</button>
      </div>
    </div>

    </div>

    <!-- ══════ 群绑定 ══════ -->
    <div v-show="tab === 'binding'" class="tg-tab-pane">
    <!-- ══ Generate admin bind code ══ -->
    <div class="panel">
      <h3 class="tg-section-title">{{ $t('telegramBot.generateAdminCode') }}</h3>
      <div class="tg-bind-form">
        <button class="tg-btn" @click="doGenerateAdminCode">{{ $t('telegramBot.generateAdminCode') }}</button>
      </div>
      <div v-if="generatedAdminCode" class="tg-code-result">
        <span class="tg-code">{{ generatedAdminCode }}</span>
        <span class="tg-code-hint">{{ $t('telegramBot.bindCodeExpiry') }} · {{ $t('telegramBot.adminBindCodeHint') }}</span>
      </div>
    </div>

    <!-- ══ Generate merchant bind code ══ -->
    <div class="panel">
      <h3 class="tg-section-title">{{ $t('telegramBot.generateMerchantCode') }}</h3>
      <div class="tg-bind-form">
        <select v-model="bindMerchantId" class="tg-select">
          <option value="">选择未配置的商户…</option>
          <option v-for="m in unconfiguredMerchants" :key="m.id" :value="m.id">
            {{ m.merchant_name }}（{{ m.merchant_code }}）
          </option>
        </select>
        <button class="tg-btn" @click="doGenerateCode" :disabled="!bindMerchantId">{{ $t('telegramBot.generateMerchantCode') }}</button>
        <span v-if="!unconfiguredMerchants.length" class="tg-hint" style="margin:0">所有商户均已绑定</span>
      </div>
      <div v-if="generatedCode" class="tg-code-result">
        <span class="tg-code">{{ generatedCode }}</span>
        <span class="tg-code-hint">{{ $t('telegramBot.bindCodeExpiry') }} · {{ $t('telegramBot.bindCodeHint') }}</span>
      </div>
    </div>

    <!-- ══ Admin groups ══ -->
    <div class="panel">
      <div class="tg-bindings-header">
        <h3 class="tg-section-title" style="margin:0">{{ $t('telegramBot.adminGroups') }}</h3>
        <button @click="loadAdminChats">{{ $t('common.refresh') }}</button>
      </div>
      <table class="tg-table">
        <thead>
          <tr>
            <th>{{ $t('telegramBot.chatId') }}</th>
            <th>{{ $t('telegramBot.chatTitle') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('telegramBot.boundAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!adminChats.length"><td colspan="5" class="tg-empty">{{ $t('telegramBot.noData') }}</td></tr>
          <tr v-for="c in adminChats" :key="c.id">
            <td class="tg-chat-id">{{ c.chat_id }}</td>
            <td>{{ c.chat_title || '—' }}</td>
            <td>{{ c.status }}</td>
            <td class="tg-date">{{ fmtDate(c.bound_at) }}</td>
            <td><button class="tg-btn tg-btn-sm" @click="toggleAdminChat(c)">{{ c.status === 'active' ? 'Disable' : 'Enable' }}</button></td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- ══ Bindings list ══ -->
    <div class="panel">
      <div class="tg-bindings-header">
        <h3 class="tg-section-title" style="margin:0">{{ $t('telegramBot.bindings') }}</h3>
        <button @click="loadBindings">{{ $t('common.refresh') }}</button>
      </div>
      <table class="tg-table">
        <thead>
          <tr>
            <th>{{ $t('telegramBot.merchant') }}</th>
            <th>{{ $t('telegramBot.chatId') }}</th>
            <th>{{ $t('telegramBot.chatUsername') }}</th>
            <th>{{ $t('telegramBot.boundAt') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!bindings.length"><td colspan="5" class="tg-empty">{{ $t('telegramBot.noData') }}</td></tr>
          <tr v-for="b in bindings" :key="b.id">
            <td>
              <div class="tg-merchant-name">{{ b.merchant_name }}</div>
              <div class="tg-merchant-code">{{ b.merchant_code }}</div>
            </td>
            <td class="tg-chat-id">{{ b.chat_id }}</td>
            <td class="tg-username">{{ b.chat_username ? '@' + b.chat_username : '—' }}</td>
            <td class="tg-date">{{ fmtDate(b.bound_at) }}</td>
            <td><button class="tg-btn tg-btn-danger tg-btn-sm" @click="doUnbind(b)">{{ $t('telegramBot.unbind') }}</button></td>
          </tr>
        </tbody>
      </table>
    </div>

    </div>

    <!-- ══════ 日志 ══════ -->
    <div v-show="tab === 'logs'" class="tg-tab-pane">
    <!-- ══ Notification logs ══ -->
    <div class="panel">
      <div class="tg-bindings-header">
        <h3 class="tg-section-title" style="margin:0">{{ $t('telegramBot.logs') }}</h3>
        <button @click="loadLogs">{{ $t('common.refresh') }}</button>
      </div>
      <table class="tg-table">
        <thead>
          <tr>
            <th>{{ $t('telegramBot.eventType') }}</th>
            <th>{{ $t('telegramBot.merchant') }}</th>
            <th>{{ $t('telegramBot.chatId') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('telegramBot.boundAt') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!logs.length"><td colspan="5" class="tg-empty">{{ $t('telegramBot.noData') }}</td></tr>
          <tr v-for="l in logs" :key="l.id">
            <td>{{ l.event_type }}</td>
            <td>{{ l.merchant_name || l.merchant_id || '—' }}</td>
            <td class="tg-chat-id">{{ l.chat_id }}</td>
            <td :class="l.success ? 'tg-val-ok' : 'tg-val-off'">{{ l.success ? 'success' : 'failed' }}</td>
            <td class="tg-date">{{ fmtDate(l.created_at) }}</td>
          </tr>
        </tbody>
      </table>
    </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { useToast } from '../../toast.js';

const { t } = useI18n();
const { toast } = useToast();

const tabs = [
  { k: 'config',  label: '配置' },
  { k: 'binding', label: '群绑定' },
  { k: 'tools',   label: '工具' },
  { k: 'logs',    label: '日志' },
];
const tab = ref('config');

const status        = ref(null);
const bindings      = ref([]);
const adminChats    = ref([]);
const logs          = ref([]);
const merchants     = ref([]);
const webhookUrl    = ref('');
const testChatId    = ref('');
const testMessage   = ref('PayGPO Bot test');
const bindMerchantId = ref('');
const generatedCode = ref('');
const generatedAdminCode = ref('');
const reportDate = ref('');
const reportMerchantId = ref('');
// Bot 配置
const botToken     = ref('');
const botEnabled   = ref(false);
const savingConfig = ref(false);

// 未配置商户 = 无 active 绑定的商户(按 merchant_code 去重)
const unconfiguredMerchants = computed(() => {
  const bound = new Set(bindings.value.map(b => b.merchant_code));
  return merchants.value.filter(m => !bound.has(m.merchant_code));
});

function fmtDate(v) {
  if (!v) return '—';
  const d = new Date(v);
  const p = n => String(n).padStart(2, '0');
  return `${d.getFullYear()}-${p(d.getMonth()+1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}

async function loadStatus() {
  try { status.value = await adminApi.getTelegramStatus(); } catch (e) { toast(e.message, 'error'); }
}
async function loadBindings() {
  try { bindings.value = (await adminApi.getTelegramBindings({ status: 'active', page_size: 100 })).list || []; }
  catch (e) { toast(e.message, 'error'); }
}
async function loadAdminChats() {
  try { adminChats.value = (await adminApi.getTelegramAdminChats()).list || []; }
  catch (e) { toast(e.message, 'error'); }
}
async function loadLogs() {
  try { logs.value = (await adminApi.getTelegramLogs({ page_size: 30 })).list || []; }
  catch (e) { toast(e.message, 'error'); }
}
async function loadMerchants() {
  try { merchants.value = (await adminApi.merchants({ page_size: 500 })).list || []; }
  catch (e) { /* 静默 */ }
}
async function loadConfig() {
  try {
    const rows = await adminApi.getSystemSettings({ group_name: 'telegram' });
    const list = Array.isArray(rows) ? rows : (rows.list || []);
    const get = (k) => list.find(r => r.setting_key === k)?.setting_value;
    botToken.value = get('TELEGRAM_BOT_TOKEN') || '';
    botEnabled.value = String(get('TELEGRAM_BOT_ENABLED')).toLowerCase() === 'true';
  } catch (e) { /* 静默 */ }
}
async function saveConfig() {
  savingConfig.value = true;
  try {
    await adminApi.updateSystemSetting('TELEGRAM_BOT_TOKEN', { setting_value: botToken.value });
    await adminApi.updateSystemSetting('TELEGRAM_BOT_ENABLED', { setting_value: botEnabled.value ? 'true' : 'false' });
    toast('配置已保存', 'success');
    await loadStatus();
  } catch (e) { toast(e.message, 'error'); }
  finally { savingConfig.value = false; }
}

async function doSetWebhook() {
  try { await adminApi.setTelegramWebhook({ webhook_url: webhookUrl.value }); toast(t('telegramBot.webhookSet'), 'success'); loadStatus(); }
  catch (e) { toast(e.message, 'error'); }
}
async function doDeleteWebhook() {
  try { await adminApi.deleteTelegramWebhook(); toast(t('telegramBot.webhookDeleted'), 'success'); loadStatus(); }
  catch (e) { toast(e.message, 'error'); }
}
async function doSendTest() {
  try { await adminApi.sendTelegramTest({ chat_id: testChatId.value, message: testMessage.value }); toast(t('telegramBot.testSent'), 'success'); }
  catch (e) { toast(e.message, 'error'); }
}
async function doGenerateCode() {
  try { generatedCode.value = (await adminApi.generateBindCode(bindMerchantId.value)).code; }
  catch (e) { toast(e.message, 'error'); }
}
async function doGenerateAdminCode() {
  try { generatedAdminCode.value = (await adminApi.generateTelegramAdminBindCode()).code; }
  catch (e) { toast(e.message, 'error'); }
}
async function sendAdminReport() {
  try { await adminApi.sendTelegramAdminReport({ date: reportDate.value || null }); toast(t('telegramBot.reportSent'), 'success'); loadLogs(); }
  catch (e) { toast(e.message, 'error'); }
}
async function sendMerchantReport() {
  try { await adminApi.sendTelegramMerchantReport({ merchant_id: reportMerchantId.value, date: reportDate.value || null }); toast(t('telegramBot.reportSent'), 'success'); loadLogs(); }
  catch (e) { toast(e.message, 'error'); }
}
async function toggleAdminChat(c) {
  try { await adminApi.updateTelegramAdminChat(c.id, { status: c.status === 'active' ? 'inactive' : 'active' }); loadAdminChats(); }
  catch (e) { toast(e.message, 'error'); }
}
async function doUnbind(b) {
  if (!confirm(t('telegramBot.unbindConfirm'))) return;
  try { await adminApi.deleteTelegramBinding(b.id); toast(t('telegramBot.unbound'), 'success'); loadBindings(); }
  catch (e) { toast(e.message, 'error'); }
}

onMounted(() => {
  webhookUrl.value = window.location.origin + '/api/telegram/webhook';
  loadStatus(); loadBindings(); loadAdminChats(); loadLogs(); loadMerchants(); loadConfig();
});
</script>

<style scoped>
/* ── 整页自适应:单一滚动条,面板随内容展开,不再各自内滚 ── */
.tg-page { max-height: 100%; overflow-y: auto; display: flex; flex-direction: column; gap: 14px; padding-bottom: 8px; }
.tg-page .panel { overflow: visible; }
.tg-page .panel:has(table) { flex: 0 0 auto; overflow-x: auto; }

/* ── Cards ── */
.tg-cards { display:grid; grid-template-columns:repeat(4,1fr); gap:12px; }
@media (max-width:768px) { .tg-cards { grid-template-columns:repeat(2,1fr); } }
.tg-card { background:#fff; border:1px solid #e2e8f0; border-radius:8px; padding:16px 20px; text-align:center; }
.tg-card-value { font-size:20px; font-weight:700; color:#1e293b; line-height:1.2; }
.tg-card-label { font-size:12px; color:#64748b; margin-top:4px; }
.tg-val-ok  { color:#16a34a; }
.tg-val-off { color:#94a3b8; }
.tg-val-webhook { color:#2563eb; }

/* ── Tabs ── */
.tg-tabs { display:flex; gap:6px; flex-wrap:wrap; border-bottom:1px solid #e2e8f0; padding-bottom:2px; }
.tg-tab { height:34px; padding:0 16px; font-size:13px; border:none; background:transparent; color:#64748b; border-bottom:2px solid transparent; border-radius:0; cursor:pointer; }
.tg-tab.on { color:#2563eb; border-bottom-color:#2563eb; font-weight:600; }
.tg-tab-pane { display:flex; flex-direction:column; gap:14px; }

/* ── Section ── */
.tg-section-title { margin:0 0 14px; font-size:14px; font-weight:600; }
.tg-hint { margin:10px 0 0; font-size:12px; color:#94a3b8; }
.tg-hint code { background:#f1f5f9; padding:1px 5px; border-radius:4px; font-size:12px; }

/* ── Bot config ── */
.tg-config { display:flex; gap:12px; align-items:flex-end; flex-wrap:wrap; }
.tg-field { display:flex; flex-direction:column; gap:4px; flex:1; min-width:260px; }
.tg-field-label { font-size:12px; color:#64748b; }
.tg-switch { display:inline-flex; align-items:center; gap:6px; font-size:13px; cursor:pointer; height:34px; }

/* ── Webhook / forms ── */
.tg-webhook-current { display:flex; align-items:center; gap:8px; margin-bottom:10px; }
.tg-webhook-url { font-size:12px; font-family:monospace; color:#64748b; flex:1; overflow:hidden; text-overflow:ellipsis; }
.tg-webhook-form { display:flex; gap:8px; }
.tg-webhook-info { margin-top:8px; font-size:12px; color:#64748b; display:flex; gap:16px; }
.tg-webhook-error { color:#dc2626; }

/* ── Commands ── */
.tg-commands { display:flex; flex-direction:column; gap:6px; }
.tg-command { font-size:13px; font-family:monospace; color:#374151; padding:4px 8px; background:#f8fafc; border-radius:4px; }

/* ── Test / bind form ── */
.tg-test-form, .tg-bind-form { display:flex; gap:8px; flex-wrap:wrap; align-items:center; }
.tg-input    { height:34px; padding:0 10px; font-size:13px; border:1px solid #cbd5e1; border-radius:5px; flex:1; min-width:200px; }
.tg-input-sm { height:34px; padding:0 10px; font-size:13px; border:1px solid #cbd5e1; border-radius:5px; width:130px; }
.tg-select   { height:34px; padding:0 10px; font-size:13px; border:1px solid #cbd5e1; border-radius:5px; min-width:240px; }

/* ── Bind code result ── */
.tg-code-result { margin-top:12px; display:flex; align-items:center; gap:12px; padding:10px 14px; background:#f0fdf4; border:1px solid #86efac; border-radius:6px; flex-wrap:wrap; }
.tg-code { font-size:22px; font-weight:700; font-family:monospace; letter-spacing:0.1em; color:#166534; }
.tg-code-hint { font-size:12px; color:#64748b; }

/* ── Buttons ── */
.tg-btn { height:34px; padding:0 14px; font-size:13px; white-space:nowrap; border-radius:5px; }
.tg-btn-primary { background:#2563eb; color:#fff; border-color:#2563eb; }
.tg-btn-danger { border-color:#fca5a5; color:#dc2626; }
.tg-btn-danger:hover { background:#fee2e2; }
.tg-btn-sm { height:26px; padding:0 10px; font-size:12px; }

/* ── Tables:自适应宽度、内容换行,不横向溢出 ── */
.tg-bindings-header { display:flex; align-items:center; justify-content:space-between; margin-bottom:14px; }
.tg-table { width:100%; white-space:normal; table-layout:auto; }
.tg-table th, .tg-table td { vertical-align:middle; }
.tg-empty   { text-align:center; color:#94a3b8; padding:32px; font-size:13px; }
.tg-merchant-name { font-size:13px; font-weight:600; }
.tg-merchant-code { font-size:11px; color:#94a3b8; }
.tg-chat-id  { font-size:12px; font-family:monospace; color:#374151; word-break:break-all; }
.tg-username { font-size:12px; color:#64748b; }
.tg-date     { font-size:12px; color:#94a3b8; }
</style>
