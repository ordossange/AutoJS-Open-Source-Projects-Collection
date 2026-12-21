<template>
  <div class="app-shell">
    <aside class="sidebar">
      <div class="brand">Elitepay</div>

      <RouterLink v-if="can('menu.dashboard')" class="nav-link" to="/dashboard" style="padding:8px 16px;display:block">📊 Dashboard</RouterLink>

      <div v-if="canAny(['menu.ops.devices','menu.ops.ip_proxies','menu.ops.protocol_accounts','menu.ops.tasks','menu.ops.receiver_accounts'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('ops')">
          <span class="nav-group-label">{{ $t('nav.operations') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('ops') }">›</span>
        </div>
        <div v-show="isGroupExpanded('ops')" class="group-children">
          <RouterLink v-if="can('menu.ops.devices')" class="nav-link sub-link" to="/ops/devices">{{ $t('nav.devices') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.ip_proxies')" class="nav-link sub-link" to="/ops/ip-proxies">{{ $t('nav.ipProxies') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.protocol_accounts')" class="nav-link sub-link" to="/ops/protocol-accounts">{{ $t('nav.protocolAccounts') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.tasks')" class="nav-link sub-link" to="/ops/tasks">{{ $t('nav.gpoPayoutTasks') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.tasks')" class="nav-link sub-link" to="/gateway/gpo-deposits">{{ $t('nav.gpoDeposits') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.receiver_accounts')" class="nav-link sub-link" to="/ops/receiver-accounts">{{ $t('nav.receiverAccounts') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.receiver_accounts')" class="nav-link sub-link" to="/gateway/deposit-accounts">{{ $t('nav.depositAccounts') }}</RouterLink>
        </div>
      </div>

      <!-- GPO 内充中心:资金来源(PayMongo / Coins)→ 本站 GCash 号 → 内充 GPO -->
      <div v-if="canAny(['menu.ops.paymongo','menu.ops.coins','menu.ops.gcash_sms'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('gpoTopup')">
          <span class="nav-group-label">{{ $t('nav.gpoTopupCenter') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('gpoTopup') }">›</span>
        </div>
        <div v-show="isGroupExpanded('gpoTopup')" class="group-children">
          <RouterLink v-if="can('menu.ops.paymongo')" class="nav-link sub-link" to="/ops/paymongo">{{ $t('nav.paymongo') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.coins')" class="nav-link sub-link" to="/ops/coins">{{ $t('nav.coins') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.coins')" class="nav-link sub-link" to="/ops/coins-biz">{{ $t('nav.coinsBiz') }}</RouterLink>
          <RouterLink v-if="can('menu.ops.gcash_sms')" class="nav-link sub-link" to="/ops/gcash-sms">{{ $t('nav.gcashSms') }}</RouterLink>
        </div>
      </div>

      <div v-if="canAny(['menu.gateway.channels','menu.gateway.routing','menu.gateway.test'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('gateway')">
          <span class="nav-group-label">{{ $t('nav.gatewaySystem') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('gateway') }">›</span>
        </div>
        <div v-show="isGroupExpanded('gateway')" class="group-children">
          <RouterLink v-if="can('menu.gateway.channels')" class="nav-link sub-link" to="/gateway/channels">{{ $t('nav.channels') }}</RouterLink>
          <RouterLink v-if="can('menu.gateway.routing')" class="nav-link sub-link" to="/gateway/routing">{{ $t('nav.gatewayRouting') }}</RouterLink>
          <RouterLink v-if="can('menu.gateway.test')" class="nav-link sub-link" to="/gateway/test">{{ $t('nav.gatewayTest') }}</RouterLink>
        </div>
      </div>

      <div v-if="canAny(['menu.merchant.merchants','menu.merchant.topups','menu.merchant.topup_pool','menu.merchant.balance_logs','menu.merchant.api_docs'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('merchant')">
          <span class="nav-group-label">{{ $t('nav.merchantSystem') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('merchant') }">›</span>
        </div>
        <div v-show="isGroupExpanded('merchant')" class="group-children">
          <RouterLink v-if="can('menu.merchant.merchants')" class="nav-link sub-link" to="/merchants">{{ $t('nav.merchants') }}</RouterLink>
          <RouterLink v-if="can('menu.merchant.topups')" class="nav-link sub-link" to="/topups">{{ $t('nav.topups') }}</RouterLink>
          <RouterLink v-if="can('menu.merchant.topup_pool')" class="nav-link sub-link" to="/topup-pool">{{ $t('nav.topupPool') }}</RouterLink>
          <RouterLink v-if="can('menu.merchant.balance_logs')" class="nav-link sub-link" to="/merchant-balance-logs">{{ $t('nav.merchantBalanceLogs') }}</RouterLink>
          <RouterLink v-if="can('menu.merchant.api_docs')" class="nav-link sub-link" to="/api-docs">{{ $t('nav.apiDocs') }}</RouterLink>
        </div>
      </div>

      <div v-if="canAny(['menu.orders.deposit','menu.orders.payout','menu.orders.manual','menu.orders.underlying','menu.orders.reconciliation'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('orders')">
          <span class="nav-group-label">{{ $t('nav.orderMgmt') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('orders') }">›</span>
        </div>
        <div v-show="isGroupExpanded('orders')" class="group-children">
          <RouterLink v-if="can('menu.orders.deposit')" class="nav-link sub-link" active-class="rl-active-off" :class="{ 'router-link-active': ordersTabActive('deposit') }" to="/gateway/orders?tab=deposit">{{ $t('nav.payinOrders') }}</RouterLink>
          <RouterLink v-if="can('menu.orders.payout')" class="nav-link sub-link" active-class="rl-active-off" :class="{ 'router-link-active': ordersTabActive('payout') }" to="/gateway/orders?tab=payout">{{ $t('nav.payoutOrders') }}</RouterLink>
          <RouterLink v-if="can('menu.orders.manual')" class="nav-link sub-link" to="/gateway/manual-transfers">{{ $t('nav.manualOrders') }}</RouterLink>
          <RouterLink v-if="can('menu.orders.underlying')" class="nav-link sub-link" to="/gateway/gpo-orders">{{ $t('nav.underlyingOrders') }}</RouterLink>
          <RouterLink v-if="canAny(['menu.orders.deposit','menu.orders.payout','menu.orders.underlying'])" class="nav-link sub-link" to="/reports">{{ $t('nav.reports') }}</RouterLink>
          <RouterLink v-if="can('menu.orders.reconciliation')" class="nav-link sub-link" to="/reconciliation">{{ $t('nav.reconciliation') }}</RouterLink>
        </div>
      </div>

      <div v-if="canAny(['menu.partner.providers','menu.partner.agents','menu.partner.settlements'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('partner')">
          <span class="nav-group-label">{{ $t('nav.partnerSystem') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('partner') }">›</span>
        </div>
        <div v-show="isGroupExpanded('partner')" class="group-children">
          <RouterLink v-if="can('menu.partner.providers')" class="nav-link sub-link" to="/providers">{{ $t('nav.accountProviders') }}</RouterLink>
          <RouterLink v-if="can('menu.partner.agents')" class="nav-link sub-link" to="/agents">{{ $t('nav.agents') }}</RouterLink>
          <RouterLink v-if="can('menu.partner.settlements')" class="nav-link sub-link" to="/settlements">{{ $t('nav.settlements') }}</RouterLink>
        </div>
      </div>

      <div v-if="canAny(['menu.system.settings','menu.system.regions','menu.system.schedulers','menu.system.telegram','menu.system.sessions','menu.system.permissions'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('system')">
          <span class="nav-group-label">{{ $t('nav.systemManagement') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('system') }">›</span>
        </div>
        <div v-show="isGroupExpanded('system')" class="group-children">
          <RouterLink v-if="can('menu.system.settings')" class="nav-link sub-link" to="/system/settings">{{ $t('nav.systemSettings') }}</RouterLink>
          <RouterLink v-if="can('menu.system.regions')" class="nav-link sub-link" to="/system/regions">{{ $t('nav.regionOverview') }}</RouterLink>
          <RouterLink v-if="can('menu.system.schedulers')" class="nav-link sub-link" to="/system/schedulers">{{ $t('nav.schedulerStatus') }}</RouterLink>
          <RouterLink v-if="can('menu.system.telegram')" class="nav-link sub-link" to="/system/telegram">{{ $t('nav.telegramBot') }}</RouterLink>
          <RouterLink v-if="can('menu.system.sessions')" class="nav-link sub-link" to="/system/sessions">{{ $t('nav.onlineSessions') }}</RouterLink>
          <RouterLink v-if="can('menu.system.permissions')" class="nav-link sub-link" to="/system/permissions">{{ $t('nav.permissions') }}</RouterLink>
        </div>
      </div>

      <div v-if="canAny(['menu.logs.callbacks','menu.logs.tasks','menu.logs.api','menu.logs.login'])" class="nav-group">
        <div class="nav-group-header" @click="toggleGroup('logs')">
          <span class="nav-group-label">{{ $t('nav.logs') }}</span>
          <span class="group-arrow" :class="{ expanded: isGroupExpanded('logs') }">›</span>
        </div>
        <div v-show="isGroupExpanded('logs')" class="group-children">
          <RouterLink v-if="can('menu.logs.callbacks')" class="nav-link sub-link" to="/logs/callbacks">{{ $t('nav.callbackLogs') }}</RouterLink>
          <RouterLink v-if="can('menu.logs.tasks')" class="nav-link sub-link" to="/logs/tasks">{{ $t('nav.taskLogs') }}</RouterLink>
          <RouterLink v-if="can('menu.logs.api')" class="nav-link sub-link" to="/logs/api">{{ $t('nav.apiLogs') }}</RouterLink>
          <RouterLink v-if="can('menu.logs.login')" class="nav-link sub-link" to="/logs/login">{{ $t('nav.loginLogs') }}</RouterLink>
        </div>
      </div>

      <RouterLink v-if="can('menu.manual')" class="nav-link" to="/manual" style="padding:8px 16px;display:block">📖 {{ $t('nav.adminManual') }}</RouterLink>
    </aside>
    <main class="content">
      <header class="topbar" style="justify-content: flex-end; padding: 12px 24px;">
        <div class="topbar-right">
          <button
            v-if="canSeeManual"
            class="manual-alert-toggle"
            :class="{ on: alertOn, alarm: alertOn && manualCount > 0 }"
            :title="alertOn ? $t('manualAlert.tipOn') : $t('manualAlert.tipOff')"
            @click="toggleAlert"
          >
            <span>{{ alertOn ? '🔔' : '🔕' }}</span>
            <span v-if="manualCount > 0" class="manual-alert-count">{{ manualCount }}</span>
            <span v-else class="manual-alert-label">{{ $t('manualAlert.label') }}</span>
          </button>
          <select
            v-if="canSeeManual && alertOn"
            class="manual-alert-dur"
            :title="$t('manualAlert.durationTitle')"
            :value="alertCycles"
            @change="setCycles($event.target.value)"
          >
            <option :value="1">{{ $t('manualAlert.durShort') }}</option>
            <option :value="3">{{ $t('manualAlert.durMedium') }}</option>
            <option :value="5">{{ $t('manualAlert.durLong') }}</option>
          </select>
          <span class="topbar-user">{{ user?.display_name || user?.username }}</span>
          <LanguageSwitcher />
          <button v-if="isLocalAdmin" class="nav-logout" @click="logout">{{ $t('nav.logout') }}</button>
        </div>
      </header>
      <nav class="page-tabs" aria-label="Opened pages">
        <RouterLink
          v-for="tab in pageTabs"
          :key="tab.fullPath"
          class="page-tab"
          :class="{ active: route.fullPath === tab.fullPath }"
          :to="tab.fullPath"
        >
          <span class="page-tab-title">{{ tabTitle(tab) }}</span>
          <span
            v-if="!tab.fixed"
            class="page-tab-close"
            :title="$t('common.close') || 'Close'"
            @click.prevent.stop="closeTab(tab)"
          >×</span>
        </RouterLink>
      </nav>
      <div class="content-body">
        <!-- Keep each opened tab's component alive (cached by fullPath) so
             switching between tabs restores state instead of remounting /
             re-fetching (which looked like a full page refresh). -->
        <RouterView v-slot="{ Component }">
          <keep-alive :max="16">
            <component :is="Component" :key="route.fullPath" />
          </keep-alive>
        </RouterView>
      </div>
    </main>
  </div>
</template>

<script setup>
import { computed, ref, watch, onMounted, onUnmounted } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import LanguageSwitcher from '../../components/LanguageSwitcher.vue';
import { alertManual, unlock, chime } from '../../utils/manualAlert.js';

const router = useRouter();
const route = useRoute();
const { t } = useI18n();
const TABS_KEY = 'gw_admin_page_tabs';
const HOME_TAB = { fullPath: '/dashboard', path: '/dashboard', title: 'Dashboard', titleKey: '', fixed: true };
const user = computed(() => {
  try { return JSON.parse(localStorage.getItem('gw_admin_user') || 'null'); } catch { return null; }
});
const permissions = computed(() => user.value?.permissions || []);
function can(code) {
  if (!user.value) return false;
  if (user.value.role === 'admin') return true;
  if (user.value.permissions === undefined) return true;
  return permissions.value.includes(code);
}
function canAny(codes) {
  return codes.some(can);
}

// ── Manual-handling alert ─────────────────────────────────────────────────────
// A task on 'manual' waits for a person. The count lives on the payout page, so
// it polls from the layout instead — an operator on any page gets told.
const ALERT_KEY = 'gw_manual_alert_sound';
const POLL_MS = Number(import.meta.env.VITE_MANUAL_ALERT_POLL_MS || 30_000);
// While the queue stays non-empty, remind rather than announce once and go
// quiet — the first chime is easy to miss, and the task is still sitting there.
const REPEAT_MS = 5 * 60_000;

const alertOn = ref(localStorage.getItem(ALERT_KEY) === '1');
// 提示音时长(旋律重复次数),每个操作员本地偏好。1=短 3=中 5=长。
const CYCLES_KEY = 'gw_manual_alert_cycles';
const alertCycles = ref(Number(localStorage.getItem(CYCLES_KEY)) || 3);
const manualCount = ref(0);
const canSeeManual = computed(() => can('menu.orders.payout'));
let pollTimer = null;
let lastCount = null;
let lastSpokeAt = 0;

function toggleAlert() {
  alertOn.value = !alertOn.value;
  localStorage.setItem(ALERT_KEY, alertOn.value ? '1' : '0');
  // Turning it on IS the gesture that lets the browser play audio later.
  if (alertOn.value) {
    unlock();
    lastSpokeAt = 0;
  }
}

// 改提示音时长:存本地,并当场试听一遍(change 是用户手势,音频可播)。
function setCycles(v) {
  alertCycles.value = Math.max(1, Number(v) || 3);
  localStorage.setItem(CYCLES_KEY, String(alertCycles.value));
  chime(0.25, alertCycles.value);
}

async function pollManual() {
  if (!canSeeManual.value) return;
  try {
    const s = await adminApi.getGatewayPayoutStats();
    const n = Number(s?.manual || 0);
    manualCount.value = n;

    // Alert on a newly stuck task, or periodically while any remain. Never on
    // the very first poll of a session — that would fire on every page load for
    // a backlog the operator already knows about.
    const grew = lastCount !== null && n > lastCount;
    const overdue = n > 0 && Date.now() - lastSpokeAt > REPEAT_MS;
    if (alertOn.value && n > 0 && (grew || (overdue && lastCount !== null))) {
      alertManual(t('manualAlert.spoken', { n }), undefined, alertCycles.value);
      lastSpokeAt = Date.now();
    }
    if (n === 0) lastSpokeAt = 0;
    lastCount = n;
  } catch { /* transient API failure — the next tick retries */ }
}

onMounted(() => {
  if (!canSeeManual.value) return;
  pollManual();
  pollTimer = setInterval(pollManual, POLL_MS);
});
onUnmounted(() => { if (pollTimer) clearInterval(pollTimer); });
function routeTitle(r) {
  // 代收/代付 share the /gateway/orders route; title follows the active ?tab=.
  if (r.path.startsWith('/gateway/orders')) {
    if (r.query?.tab === 'payout')  return t('nav.payoutOrdersTitle');
    if (r.query?.tab === 'deposit') return t('nav.payinOrdersTitle');
  }
  return r.meta?.titleKey ? t(r.meta.titleKey) : r.meta?.title;
}
const pageTitle = computed(() => routeTitle(route));

function loadTabs() {
  try {
    const saved = JSON.parse(localStorage.getItem(TABS_KEY) || '[]');
    const tabs = Array.isArray(saved) ? saved.filter(tab => tab?.fullPath && tab?.path) : [];
    return [HOME_TAB, ...tabs.filter(tab => tab.fullPath !== HOME_TAB.fullPath)].slice(0, 12);
  } catch {
    return [HOME_TAB];
  }
}

const pageTabs = ref(loadTabs());

function saveTabs() {
  const persisted = pageTabs.value.filter(tab => !tab.fixed).map(tab => ({
    fullPath: tab.fullPath,
    path: tab.path,
    title: tab.title,
    titleKey: tab.titleKey || '',
  }));
  localStorage.setItem(TABS_KEY, JSON.stringify(persisted));
}

function tabTitle(tab) {
  if (tab.path === '/gateway/orders') {
    const query = new URLSearchParams((tab.fullPath.split('?')[1] || ''));
    if (query.get('tab') === 'payout') return t('nav.payoutOrdersTitle');
    if (query.get('tab') === 'deposit') return t('nav.payinOrdersTitle');
  }
  return tab.titleKey ? t(tab.titleKey) : tab.title;
}

function addCurrentTab() {
  if (route.meta?.public || route.path === '/login' || route.path === '/sso-login') return;
  const idx = pageTabs.value.findIndex(tab => tab.fullPath === route.fullPath);
  const nextTab = {
    fullPath: route.fullPath,
    path: route.path,
    title: routeTitle(route) || route.meta?.title || route.path,
    titleKey: route.meta?.titleKey || '',
    fixed: route.fullPath === HOME_TAB.fullPath,
  };
  if (idx >= 0) {
    pageTabs.value[idx] = { ...pageTabs.value[idx], ...nextTab };
  } else {
    pageTabs.value.push(nextTab);
    if (pageTabs.value.length > 12) {
      pageTabs.value.splice(1, pageTabs.value.length - 12);
    }
  }
  saveTabs();
}

function closeTab(tab) {
  const idx = pageTabs.value.findIndex(item => item.fullPath === tab.fullPath);
  if (idx < 0 || pageTabs.value[idx].fixed) return;
  const wasActive = route.fullPath === tab.fullPath;
  pageTabs.value.splice(idx, 1);
  saveTabs();
  if (wasActive) {
    const next = pageTabs.value[idx] || pageTabs.value[idx - 1] || HOME_TAB;
    router.push(next.fullPath);
  }
}

watch(() => route.fullPath, addCurrentTab, { immediate: true });

// SSO users have gpo_user_id; only local emergency-admin accounts need logout
const isLocalAdmin = computed(() => !user.value?.gpo_user_id);

async function logout() {
  try { await adminApi.logout(); } catch {}
  localStorage.removeItem('gw_admin_token');
  localStorage.removeItem('gw_admin_user');
  router.push('/login');
}

// Collapsible nav groups
const NAV_KEY = 'gw_nav_expanded_groups';
const NAV_COLLAPSED_KEY = 'gw_nav_collapsed_groups';
function loadGroups() {
  try { return new Set(JSON.parse(localStorage.getItem(NAV_KEY) || '[]')); } catch { return new Set(); }
}
function loadCollapsedGroups() {
  try { return new Set(JSON.parse(localStorage.getItem(NAV_COLLAPSED_KEY) || '[]')); } catch { return new Set(); }
}
const expandedGroups = ref(loadGroups());
const collapsedGroups = ref(loadCollapsedGroups());

function toggleGroup(key) {
  if (isGroupExpanded(key)) {
    expandedGroups.value.delete(key);
    collapsedGroups.value.add(key);
  } else {
    expandedGroups.value.add(key);
    collapsedGroups.value.delete(key);
  }
  localStorage.setItem(NAV_KEY, JSON.stringify([...expandedGroups.value]));
  localStorage.setItem(NAV_COLLAPSED_KEY, JSON.stringify([...collapsedGroups.value]));
}

// 代收/代付 share the /gateway/orders path; highlight only the active ?tab=.
function ordersTabActive(tab) {
  if (!route.path.startsWith('/gateway/orders')) return false;
  return (route.query.tab || 'deposit') === tab;
}

function isGroupExpanded(key) {
  if (collapsedGroups.value.has(key)) return false;
  const p = route.path;
  // Order Management group owns these paths (pulled out of gateway/ops groups).
  const isOrderPath = ['/gateway/orders', '/gateway/manual-transfers', '/gateway/gpo-orders'].some(op => p.startsWith(op));
  if (key === 'orders')   return isOrderPath || expandedGroups.value.has(key);
  if (key === 'merchant') return (p.startsWith('/merchants') || p.startsWith('/topups') || p.startsWith('/merchant-balance-logs') || p.startsWith('/api-docs')) || expandedGroups.value.has(key);
  // GPO 内充中心 owns these /ops/ paths (pulled out of the ops group).
  const isGpoTopupPath = ['/ops/paymongo', '/ops/coins', '/ops/gcash-sms'].some(op => p.startsWith(op));
  if (key === 'gpoTopup') return isGpoTopupPath || expandedGroups.value.has(key);
  if (key === 'ops')      return (p.startsWith('/ops/') && !isOrderPath && !isGpoTopupPath) || expandedGroups.value.has(key);
  if (key === 'partner')  return (p.startsWith('/providers') || p.startsWith('/agents') || p.startsWith('/settlements')) || expandedGroups.value.has(key);
  if (key === 'gateway')  return (p.startsWith('/gateway/') && !isOrderPath) || expandedGroups.value.has(key);
  if (key === 'logs')     return p.startsWith('/logs/') || expandedGroups.value.has(key);
  if (key === 'system')   return p.startsWith('/system/') || expandedGroups.value.has(key);
  return expandedGroups.value.has(key);
}
</script>

<style scoped>
.manual-alert-dur {
  margin-left: 6px;
  padding: 4px 6px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background: #fff;
  font-size: 12px;
  cursor: pointer;
}
.manual-alert-toggle {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 4px 10px;
  border: 1px solid #e2e8f0;
  border-radius: 999px;
  background: #f8fafc;
  color: #64748b;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}
.manual-alert-toggle.on {
  border-color: #bfdbfe;
  background: #eff6ff;
  color: #1d4ed8;
}
/* Pending manual work is the one state worth pulling the eye; the pulse stops
   the moment the queue clears. */
.manual-alert-toggle.alarm {
  border-color: #fecaca;
  background: #fef2f2;
  color: #dc2626;
  animation: manual-alert-pulse 1.6s ease-in-out infinite;
}
.manual-alert-count {
  min-width: 18px;
  padding: 0 5px;
  border-radius: 9px;
  background: #dc2626;
  color: #fff;
  text-align: center;
}
@keyframes manual-alert-pulse {
  0%, 100% { box-shadow: 0 0 0 0 rgba(220, 38, 38, 0); }
  50%      { box-shadow: 0 0 0 4px rgba(220, 38, 38, 0.18); }
}
@media (prefers-reduced-motion: reduce) {
  .manual-alert-toggle.alarm { animation: none; }
}

.page-tabs {
  height: 38px !important;
  min-height: 38px !important;
  flex: 0 0 38px !important;
  flex-shrink: 0 !important;
  display: flex;
  align-items: flex-end;
  gap: 4px;
  padding: 0 16px;
  background: #f8fafc;
  border-bottom: 1px solid #e2e8f0;
  overflow-x: auto;
  overflow-y: hidden;
  -ms-overflow-style: none;
  scrollbar-width: none;
}
.page-tabs::-webkit-scrollbar {
  display: none;
}

.page-tab {
  height: 30px;
  min-width: 0;
  max-width: none;
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 0 9px 0 10px;
  border: 1px solid #e2e8f0;
  border-bottom-color: transparent;
  border-radius: 6px 6px 0 0;
  background: #eef2f7;
  color: #475569;
  text-decoration: none;
  font-size: 12px;
  white-space: nowrap;
  flex: 0 0 auto;
}

.page-tab.active {
  background: #fff;
  color: #0f172a;
  font-weight: 600;
}

.page-tab-title {
  overflow: hidden;
  text-overflow: ellipsis;
}

.page-tab-close {
  width: 16px;
  height: 16px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  color: #94a3b8;
  font-size: 14px;
  line-height: 1;
}

.page-tab-close:hover {
  background: #e2e8f0;
  color: #ef4444;
}
</style>
