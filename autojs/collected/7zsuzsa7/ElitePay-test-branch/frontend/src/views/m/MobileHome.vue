<template>
  <div class="m-page">
    <header class="m-top">
      <span class="m-top__title">
        <template v-if="activeTab === 'overview'">{{ $t('mHome.titleOverview') }}</template>
        <template v-else-if="activeTab === 'orders'">{{ $t('mHome.titleOrders') }}</template>
        <template v-else-if="activeTab === 'system'">{{ $t('mHome.titleSystem') }}</template>
        <template v-else-if="activeTab === 'merchant'">{{ $t('mHome.titleMerchant') }}</template>
        <template v-else-if="activeTab === 'my'">{{ $t('mHome.titleSettings') }}</template>
      </span>
    </header>

    <main class="m-body">
      <!-- 1. Overview Tab -->
      <div v-if="activeTab === 'overview'" class="tab-content">
        <section class="m-welcome">
          <p class="m-welcome__hello">{{ $t('mHome.hello', { name: displayName }) }}</p>
          <p class="m-welcome__role">{{ user.role || '-' }}</p>
        </section>

        <div class="toolbar">
          <button class="btn btn--primary" :disabled="loading" @click="loadAll">
            {{ loading ? $t('common.loading') : $t('mHome.refreshData') }}
          </button>
          <span v-if="siteEnabled !== null" class="site-state">
            {{ $t('mHome.siteStatus') }}
            <span class="chip" :class="siteEnabled ? 'chip--ok' : 'chip--danger'">
              {{ siteEnabled ? $t('mHome.siteOn') : $t('mHome.siteOff') }}
            </span>
          </span>
        </div>

        <p v-if="error" class="err">{{ error }}</p>
        <p v-if="loading && !data" class="muted">{{ $t('common.loading') }}</p>

        <template v-if="data">
          <!-- Site control -->
          <section class="card">
            <h2 class="card__title">{{ $t('mHome.siteToggleTitle') }}</h2>
            <p class="hint">{{ $t('mHome.siteToggleHint') }}</p>
            <button
              class="btn"
              :class="siteEnabled ? 'btn--danger' : 'btn--primary'"
              :disabled="toggling || siteEnabled === null"
              @click="toggleSite"
            >
              {{ toggling ? $t('mHome.processing') : (siteEnabled ? $t('mHome.closeSite') : $t('mHome.openSite')) }}
            </button>
          </section>

          <!-- Tasks -->
          <section class="card">
            <h2 class="card__title">{{ $t('mHome.tasksTitle') }}</h2>
            <div class="grid">
              <div class="kpi">
                <div class="kpi__label">{{ $t('common.pending') }}</div>
                <div class="kpi__val">{{ num(data.tasks.pending) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.running') }}</div>
                <div class="kpi__val">{{ num(data.tasks.running) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.manual') }}</div>
                <div class="kpi__val">{{ num(data.tasks.manual) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.todaySuccess') }}</div>
                <div class="kpi__val kpi__val--ok">{{ num(data.tasks.today_success) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.todayFailed') }}</div>
                <div class="kpi__val kpi__val--danger">{{ num(data.tasks.today_failed) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.todayVolume') }}</div>
                <div class="kpi__val">{{ money(data.tasks.today_volume) }}</div>
              </div>
              <div class="kpi kpi--wide">
                <div class="kpi__label">{{ $t('mHome.totalVolume') }}</div>
                <div class="kpi__val">{{ money(data.tasks.total_volume) }}</div>
              </div>
            </div>
          </section>

          <!-- Bindings -->
          <section class="card">
            <h2 class="card__title">{{ $t('mHome.bindingsTitle') }}</h2>
            <div class="grid">
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.total') }}</div>
                <div class="kpi__val">{{ num(data.bindings.total) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('common.active') }}</div>
                <div class="kpi__val kpi__val--ok">{{ num(data.bindings.active) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.protocolReady') }}</div>
                <div class="kpi__val">{{ num(data.bindings.protocol_ready) }}</div>
              </div>
            </div>
          </section>

          <!-- Merchants -->
          <section class="card">
            <h2 class="card__title">{{ $t('mHome.merchantsTitle') }}</h2>
            <div class="grid">
              <div class="kpi">
                <div class="kpi__label">{{ $t('mHome.total') }}</div>
                <div class="kpi__val">{{ num(data.merchants.total) }}</div>
              </div>
              <div class="kpi">
                <div class="kpi__label">{{ $t('common.active') }}</div>
                <div class="kpi__val kpi__val--ok">{{ num(data.merchants.active) }}</div>
              </div>
              <div class="kpi kpi--wide">
                <div class="kpi__label">{{ $t('mHome.totalBalance') }}</div>
                <div class="kpi__val">{{ money(data.merchants.total_balance) }}</div>
              </div>
            </div>
          </section>
        </template>
      </div>

      <!-- 2. Orders Tab -->
      <div v-else-if="activeTab === 'orders'" class="tab-content">
        <div class="menu-grid">
          <button class="menu-card" @click="router.push('/m/gateway/orders')">
            <span class="menu-card__icon">🧾</span>
            <span class="menu-card__title">{{ $t('mHome.cPayinTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cPayinDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/tasks')">
            <span class="menu-card__icon">💸</span>
            <span class="menu-card__title">{{ $t('mHome.cPayoutTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cPayoutDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/gateway/manual-transfers')">
            <span class="menu-card__icon">🔄</span>
            <span class="menu-card__title">{{ $t('mHome.cManualTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cManualDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/gateway/gpo-orders')">
            <span class="menu-card__icon">📦</span>
            <span class="menu-card__title">{{ $t('mHome.cGpoTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cGpoDesc') }}</span>
          </button>
        </div>
      </div>

      <!-- 3. System Tab -->
      <div v-else-if="activeTab === 'system'" class="tab-content">
        <div class="sub-tabbar">
          <button :class="{ active: activeSystemSubTab === 'ops' }" @click="activeSystemSubTab = 'ops'">{{ $t('mHome.subOps') }}</button>
          <button :class="{ active: activeSystemSubTab === 'gateway' }" @click="activeSystemSubTab = 'gateway'">{{ $t('mHome.subGateway') }}</button>
          <button :class="{ active: activeSystemSubTab === 'partner' }" @click="activeSystemSubTab = 'partner'">{{ $t('mHome.subPartner') }}</button>
        </div>

        <div class="menu-grid" v-if="activeSystemSubTab === 'ops'">
          <button class="menu-card" @click="router.push('/m/devices')">
            <span class="menu-card__icon">📟</span>
            <span class="menu-card__title">{{ $t('mHome.cDevicesTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cDevicesDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/ip-proxies')">
            <span class="menu-card__icon">🌐</span>
            <span class="menu-card__title">{{ $t('mHome.cProxiesTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cProxiesDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/protocol-accounts')">
            <span class="menu-card__icon">🔐</span>
            <span class="menu-card__title">{{ $t('nav.protocolAccounts') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cProtocolDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/receiver-accounts')">
            <span class="menu-card__icon">🏦</span>
            <span class="menu-card__title">{{ $t('nav.receiverAccounts') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cReceiverDesc') }}</span>
          </button>
          <button class="menu-card menu-card--wide" @click="router.push('/m/gcash-sms')">
            <span class="menu-card__icon">💬</span>
            <span class="menu-card__title">{{ $t('nav.gcashSms') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cGcashDesc') }}</span>
          </button>
        </div>

        <div class="menu-grid" v-else-if="activeSystemSubTab === 'gateway'">
          <button class="menu-card" @click="router.push('/m/gateway/channels')">
            <span class="menu-card__icon">🔌</span>
            <span class="menu-card__title">{{ $t('nav.gatewaySystem') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cChannelsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/gateway/routing')">
            <span class="menu-card__icon">🧭</span>
            <span class="menu-card__title">{{ $t('nav.gatewayRouting') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cRoutingDesc') }}</span>
          </button>
          <button class="menu-card menu-card--wide" @click="router.push('/m/gateway/test')">
            <span class="menu-card__icon">🧪</span>
            <span class="menu-card__title">{{ $t('mHome.cGwTestTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cGwTestDesc') }}</span>
          </button>
        </div>

        <div class="menu-grid" v-else-if="activeSystemSubTab === 'partner'">
          <button class="menu-card" @click="router.push('/m/providers')">
            <span class="menu-card__icon">🪪</span>
            <span class="menu-card__title">{{ $t('nav.accountProviders') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cProvidersDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/agents')">
            <span class="menu-card__icon">🤝</span>
            <span class="menu-card__title">{{ $t('nav.agents') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cAgentsDesc') }}</span>
          </button>
          <button class="menu-card menu-card--wide" @click="router.push('/m/settlements')">
            <span class="menu-card__icon">🧮</span>
            <span class="menu-card__title">{{ $t('mHome.cSettlementsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cSettlementsDesc') }}</span>
          </button>
        </div>
      </div>

      <!-- 4. Merchant & Logs Tab -->
      <div v-else-if="activeTab === 'merchant'" class="tab-content">
        <div class="sub-tabbar">
          <button :class="{ active: activeMerchantSubTab === 'merchant' }" @click="activeMerchantSubTab = 'merchant'">{{ $t('mHome.subMerchant') }}</button>
          <button :class="{ active: activeMerchantSubTab === 'logs' }" @click="activeMerchantSubTab = 'logs'">{{ $t('mHome.subLogs') }}</button>
        </div>

        <div class="menu-grid" v-if="activeMerchantSubTab === 'merchant'">
          <button class="menu-card" @click="router.push('/m/merchants')">
            <span class="menu-card__icon">🏬</span>
            <span class="menu-card__title">{{ $t('nav.merchants') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cMerchantsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/topups')">
            <span class="menu-card__icon">💰</span>
            <span class="menu-card__title">{{ $t('mHome.cTopupsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cTopupsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/logs/balance')">
            <span class="menu-card__icon">📒</span>
            <span class="menu-card__title">{{ $t('mHome.cBalanceLogsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cBalanceLogsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/api-docs')">
            <span class="menu-card__icon">📖</span>
            <span class="menu-card__title">{{ $t('nav.apiDocs') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cApiDocsDesc') }}</span>
          </button>
        </div>

        <div class="menu-grid" v-else-if="activeMerchantSubTab === 'logs'">
          <button class="menu-card" @click="router.push('/m/logs/callbacks')">
            <span class="menu-card__icon">📨</span>
            <span class="menu-card__title">{{ $t('mHome.cCallbackLogsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cCallbackLogsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/logs/tasks')">
            <span class="menu-card__icon">📋</span>
            <span class="menu-card__title">{{ $t('mHome.cTaskLogsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cTaskLogsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/logs/api')">
            <span class="menu-card__icon">🧷</span>
            <span class="menu-card__title">{{ $t('nav.apiLogs') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cApiLogsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/logs/login')">
            <span class="menu-card__icon">🔓</span>
            <span class="menu-card__title">{{ $t('nav.loginLogs') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cLoginLogsDesc') }}</span>
          </button>
        </div>
      </div>

      <!-- 5. Settings Tab -->
      <div v-else-if="activeTab === 'my'" class="tab-content">
        <div class="menu-grid">
          <button class="menu-card" @click="router.push('/m/system/settings')">
            <span class="menu-card__icon">⚙️</span>
            <span class="menu-card__title">{{ $t('mHome.cSysSettingsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cSysSettingsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/system/regions')">
            <span class="menu-card__icon">🗺️</span>
            <span class="menu-card__title">{{ $t('mHome.cRegionsTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cRegionsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/system/schedulers')">
            <span class="menu-card__icon">⏱️</span>
            <span class="menu-card__title">{{ $t('mHome.cSchedulersTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cSchedulersDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/system/telegram')">
            <span class="menu-card__icon">🤖</span>
            <span class="menu-card__title">{{ $t('mHome.cTelegramTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cTelegramDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/system/sessions')">
            <span class="menu-card__icon">🟢</span>
            <span class="menu-card__title">{{ $t('nav.onlineSessions') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cSessionsDesc') }}</span>
          </button>
          <button class="menu-card" @click="router.push('/m/manual')">
            <span class="menu-card__icon">📖</span>
            <span class="menu-card__title">{{ $t('mHome.cGuideTitle') }}</span>
            <span class="menu-card__desc">{{ $t('mHome.cGuideDesc') }}</span>
          </button>
        </div>

        <div style="margin-top: 24px; display: flex; flex-direction: column; gap: 10px; padding: 0 4px;">
          <button class="btn btn--primary" style="height: 44px; width: 100%;" @click="goBack">{{ $t('mHome.switchSystem') }}</button>
          <button class="btn btn--danger" style="height: 44px; width: 100%;" @click="logout">{{ $t('nav.logout') }}</button>
        </div>
      </div>
    </main>

    <!-- Bottom Tab Bar -->
    <nav class="m-tabbar">
      <button :class="{ 'is-active': activeTab === 'overview' }" type="button" @click="activeTab = 'overview'">
        <span class="m-tabbar__icon">📊</span>
        <span class="m-tabbar__text">{{ $t('mHome.tabOverview') }}</span>
      </button>
      <button :class="{ 'is-active': activeTab === 'orders' }" type="button" @click="activeTab = 'orders'">
        <span class="m-tabbar__icon">🧾</span>
        <span class="m-tabbar__text">{{ $t('mHome.tabOrders') }}</span>
      </button>
      <button :class="{ 'is-active': activeTab === 'system' }" type="button" @click="activeTab = 'system'">
        <span class="m-tabbar__icon">🔧</span>
        <span class="m-tabbar__text">{{ $t('mHome.tabSystem') }}</span>
      </button>
      <button :class="{ 'is-active': activeTab === 'merchant' }" type="button" @click="activeTab = 'merchant'">
        <span class="m-tabbar__icon">🏢</span>
        <span class="m-tabbar__text">{{ $t('mHome.tabMerchant') }}</span>
      </button>
      <button :class="{ 'is-active': activeTab === 'my' }" type="button" @click="activeTab = 'my'">
        <span class="m-tabbar__icon">⚙️</span>
        <span class="m-tabbar__text">{{ $t('mHome.tabSettings') }}</span>
      </button>
    </nav>
  </div>
</template>
<script setup>
import { ref, computed, onMounted, watch } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { isNativeApp, callNative } from '../../utils/nativeBridge';

const router = useRouter();
const { t } = useI18n();
const user = ref(readUser());

function readUser() {
  try { return JSON.parse(localStorage.getItem('gw_admin_user') || '{}'); } catch { return {}; }
}

const displayName = computed(() => user.value?.display_name || user.value?.username || t('mHome.defaultAdmin'));

// Navigation Tab state
const activeTab = ref(sessionStorage.getItem('m_active_tab') || 'overview');
const activeSystemSubTab = ref(sessionStorage.getItem('m_active_sys_sub_tab') || 'ops');
const activeMerchantSubTab = ref(sessionStorage.getItem('m_active_mer_sub_tab') || 'merchant');

watch(activeTab, (val) => {
  sessionStorage.setItem('m_active_tab', val);
});
watch(activeSystemSubTab, (val) => {
  sessionStorage.setItem('m_active_sys_sub_tab', val);
});
watch(activeMerchantSubTab, (val) => {
  sessionStorage.setItem('m_active_mer_sub_tab', val);
});

// Dashboard statistics state
const data = ref(null);
const siteEnabled = ref(null);
const loading = ref(false);
const toggling = ref(false);
const error = ref('');

function num(x) {
  return Number(x || 0).toLocaleString();
}
function money(x) {
  const n = Number(x || 0);
  const fmt = (v) => v.toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',');
  let out;
  if (Math.abs(n) >= 1_000_000) out = (n / 1_000_000).toFixed(2) + 'M';
  else if (Math.abs(n) >= 1_000) out = (n / 1_000).toFixed(2) + 'K';
  else out = fmt(n);
  return '₱' + out;
}

async function loadDashboard() {
  data.value = await adminApi.getDashboard();
}

async function loadSite() {
  try {
    const res = await adminApi.getSystemSettings({ keyword: 'site_enabled' });
    const item = (res.list || []).find((i) => i.setting_key === 'site_enabled');
    siteEnabled.value = item ? item.setting_value === '1' : null;
  } catch (_e) {
    siteEnabled.value = null;
  }
}

async function loadAll() {
  loading.value = true;
  error.value = '';
  try {
    await loadDashboard();
    await loadSite();
  } catch (e) {
    error.value = e.message || t('mHome.loadFailed');
  } finally {
    loading.value = false;
  }
}

async function toggleSite() {
  if (siteEnabled.value === null) return;
  const next = siteEnabled.value ? '0' : '1';
  const verb = siteEnabled.value ? t('mHome.verbClose') : t('mHome.verbOpen');
  if (!window.confirm(t('mHome.confirmToggle', { verb }))) return;
  toggling.value = true;
  error.value = '';
  try {
    await adminApi.updateSystemSetting('site_enabled', { setting_value: next });
    await loadSite();
  } catch (e) {
    error.value = e.message || t('mHome.actionFailed');
    alert(error.value);
  } finally {
    toggling.value = false;
  }
}

function goBack() {
  window.location.href = 'https://f.elitepay8.com/m/select';
}

function logout() {
  localStorage.removeItem('gw_admin_token');
  localStorage.removeItem('gw_admin_user');
  router.replace('/m/login');
}

onMounted(async () => {
  loadAll();

  // 原生 App 内注册推送
  if (isNativeApp()) {
    window.ElitePay = window.ElitePay || {};
    window.ElitePay._onDeviceToken = async (deviceToken) => {
      if (deviceToken) {
        console.log('取得原生网关 APNs Token:', deviceToken);
        try {
          // 调用网关后端绑定推送 Token 的接口
          await adminApi.bindPushToken({ deviceToken });
        } catch (err) {
          console.warn('绑定网关推送Token失败:', err);
        }
      }
    };

    // 申请推送授权
    const res = await callNative('requestPushToken');
    console.log('网关申请推送权限结果:', res.granted);
  }
});
</script>

<style scoped>
.m-page { height: 100vh; height: 100dvh; overflow: hidden; display: flex; flex-direction: column; background: #f4f7f6; }
.m-top {
  display: flex; align-items: center; justify-content: center; height: 50px; padding: 0 16px;
  background: #0f766e; color: #fff; flex-shrink: 0;
}
.m-top__title { font-size: 17px; font-weight: 600; }
.m-body { flex: 1; padding: 16px 14px; overflow-y: auto; }

.m-welcome { background: #fff; border-radius: 14px; padding: 16px; margin-bottom: 12px; box-shadow: 0 2px 8px rgba(15,118,110,.06); }
.m-welcome__hello { margin: 0; font-size: 18px; font-weight: 600; color: #134e4a; }
.m-welcome__role { margin: 6px 0 0; font-size: 13px; color: #8a93a6; }

/* Bottom Tabbar redesign */
.m-tabbar {
  display: flex;
  border-top: 1px solid #e3e7f0;
  background: #fff;
  padding: 6px 0;
  box-shadow: 0 -2px 10px rgba(0, 0, 0, 0.03);
  flex-shrink: 0;
}
.m-tabbar button {
  flex: 1;
  border: none;
  background: none;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 3px;
  padding: 4px 0;
  font-size: 10px;
  color: #8a93a6;
  cursor: pointer;
  transition: color 0.15s ease, transform 0.1s ease;
}
.m-tabbar button:active {
  transform: scale(0.95);
}
.m-tabbar__icon {
  font-size: 20px;
}
.m-tabbar button.is-active {
  color: #0f766e;
  font-weight: 600;
}

/* Sub Tab Bar (Segmented Controls) */
.sub-tabbar {
  display: flex;
  background: #e4ecea;
  padding: 4px;
  border-radius: 12px;
  margin-bottom: 16px;
}
.sub-tabbar button {
  flex: 1;
  border: none;
  background: none;
  padding: 8px 12px;
  font-size: 13px;
  font-weight: 600;
  color: #5a6478;
  border-radius: 9px;
  cursor: pointer;
  transition: background 0.15s, color 0.15s;
}
.sub-tabbar button.active {
  background: #fff;
  color: #0f766e;
  box-shadow: 0 2px 6px rgba(15, 118, 110, 0.08);
}

/* Card Menu Grid */
.menu-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}
.menu-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
  background: #fff;
  border: none;
  border-radius: 14px;
  padding: 16px 12px;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.05);
  cursor: pointer;
  transition: background 0.15s, transform 0.1s;
}
.menu-card:active {
  background: #f0f7f5;
  transform: scale(0.98);
}
.menu-card--wide {
  grid-column: 1 / -1;
}
.menu-card__icon {
  font-size: 28px;
  margin-bottom: 8px;
}
.menu-card__title {
  font-size: 14px;
  font-weight: 600;
  color: #134e4a;
  margin-bottom: 3px;
}
.menu-card__desc {
  font-size: 11px;
  color: #8a93a6;
  line-height: 1.3;
}

/* Dashboard Styles */
.toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
  flex-wrap: wrap;
}
.site-state {
  font-size: 13px;
  color: #5a6478;
}
.card {
  background: #fff;
  border-radius: 14px;
  padding: 14px;
  margin-bottom: 12px;
  box-shadow: 0 2px 8px rgba(15, 118, 110, 0.06);
}
.card__title {
  margin: 0 0 10px;
  font-size: 15px;
  font-weight: 600;
  color: #134e4a;
}
.hint {
  margin: 0 0 12px;
  font-size: 12px;
  color: #8a93a6;
}
.grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}
.kpi {
  background: #f4f7f6;
  border-radius: 10px;
  padding: 10px 12px;
}
.kpi--wide {
  grid-column: 1 / -1;
}
.kpi__label {
  font-size: 12px;
  color: #5a6478;
  margin-bottom: 4px;
}
.kpi__val {
  font-size: 20px;
  font-weight: 700;
  color: #134e4a;
}
.kpi__val--ok {
  color: #0e8a63;
}
.kpi__val--danger {
  color: #e64340;
}
.btn {
  height: 40px;
  padding: 0 16px;
  border-radius: 10px;
  border: 1px solid #d8dce6;
  background: #fff;
  color: #134e4a;
  font-size: 14px;
  font-weight: 600;
}
.btn:disabled {
  opacity: 0.6;
}
.btn--primary {
  background: #0f766e;
  border-color: #0f766e;
  color: #fff;
}
.btn--danger {
  background: #e64340;
  border-color: #e64340;
  color: #fff;
}
.chip {
  display: inline-block;
  border-radius: 999px;
  background: #e6f3f1;
  color: #0f766e;
  font-size: 12px;
  padding: 2px 8px;
}
.chip--ok {
  background: #e6f7f0;
  color: #0e8a63;
}
.chip--danger {
  background: #fdeaea;
  color: #e64340;
}
.muted {
  color: #8a93a6;
  font-size: 14px;
  text-align: center;
  margin: 24px 0;
}
.err {
  color: #e64340;
  font-size: 13px;
  margin: 0 0 12px;
}
</style>
