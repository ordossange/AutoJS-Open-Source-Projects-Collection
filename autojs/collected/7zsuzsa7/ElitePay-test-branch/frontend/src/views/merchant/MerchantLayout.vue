<template>
  <div class="app-shell">
    <aside class="sidebar">
      <div class="brand">Elitepay</div>
      <div class="nav-group-label">{{ user?.merchantName }}</div>
      <RouterLink class="nav-link" to="/dashboard">{{ $t('nav.dashboard') }}</RouterLink>
      <RouterLink class="nav-link" to="/topups">{{ $t('nav.topups') }}</RouterLink>
      <RouterLink class="nav-link" to="/balance-logs">{{ $t('nav.merchantBalanceLogs') }}</RouterLink>
      <RouterLink class="nav-link" to="/payment-orders">{{ $t('nav.paymentOrders') }}</RouterLink>
      <RouterLink class="nav-link" to="/payout-tasks">{{ $t('nav.payoutTasks') }}</RouterLink>
      <RouterLink class="nav-link" to="/deposit-orders">{{ $t('nav.depositOrders') }}</RouterLink>
      <RouterLink v-if="canManageUsers" class="nav-link" to="/users">{{ $t('nav.personnel') }}</RouterLink>
      <RouterLink class="nav-link" to="/api-settings">{{ $t('nav.apiSettings') }}</RouterLink>
    </aside>

    <main class="content">
      <header class="topbar">
        <h1>{{ pageTitle }}</h1>
        <div class="topbar-right">
          <LanguageSwitcher />
          <ActionDropdown
            :trigger-label="userLabel"
            :groups="profileGroups"
          />
        </div>
      </header>

      <div class="content-body">
        <RouterView />
      </div>
    </main>
  </div>

  <div v-if="passwordModal.open" class="modal-backdrop" @click.self="closePasswordModal">
    <div class="modal" style="width:min(460px,92vw)">
      <h3>{{ $t('merchant.changePassword') }}</h3>
      <label>{{ $t('merchant.currentPassword') }}<input v-model="passwordModal.current_password" type="password" autocomplete="current-password" /></label>
      <label>{{ $t('merchant.newPassword') }}<input v-model="passwordModal.new_password" type="password" autocomplete="new-password" /></label>
      <label>{{ $t('merchant.confirmPassword') }}<input v-model="passwordModal.confirm_password" type="password" autocomplete="new-password" /></label>
      <div v-if="passwordModal.error" class="login-error">{{ passwordModal.error }}</div>
      <div class="modal-actions">
        <button @click="closePasswordModal">{{ $t('common.cancel') }}</button>
        <button class="primary" :disabled="passwordModal.loading" @click="submitPasswordChange">
          {{ passwordModal.loading ? $t('common.loading') : $t('common.save') }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRouter, useRoute } from 'vue-router';
import { merchantApi } from '../../api/merchant.js';
import LanguageSwitcher from '../../components/LanguageSwitcher.vue';
import ActionDropdown from '../../components/ActionDropdown.vue';
import { useToast } from '../../toast.js';

const router = useRouter();
const route = useRoute();
const { t, locale } = useI18n();
const { toast } = useToast();
const user = ref(loadUser());

const passwordModal = reactive({
  open: false,
  current_password: '',
  new_password: '',
  confirm_password: '',
  loading: false,
  error: '',
});

const canManageUsers = computed(() => user.value?.role === 'owner');
const pageTitle = computed(() => route.meta?.titleKey ? t(route.meta.titleKey) : route.meta?.title);
const roleLabel = computed(() => {
  void locale.value;
  return user.value?.role ? t(`merchant.role_${user.value.role}`) : '';
});
const userLabel = computed(() => `${user.value?.username || ''}${roleLabel.value ? ` · ${roleLabel.value}` : ''}`.trim() || t('merchant.account'));

const profileGroups = computed(() => {
  void locale.value;
  return [{
    label: t('merchant.account'),
    items: [
      { label: t('merchant.changePassword'), action: openPasswordModal },
      { label: t('nav.logout'), action: logout, danger: true },
    ],
  }];
});

function loadUser() {
  try {
    return JSON.parse(localStorage.getItem('gw_merchant_user') || 'null');
  } catch {
    return null;
  }
}

function persistUser(nextUser) {
  user.value = nextUser;
  localStorage.setItem('gw_merchant_user', JSON.stringify(nextUser));
}

async function refreshUser() {
  try {
    const me = await merchantApi.me();
    persistUser({
      ...me,
      merchantName: me.merchant_name || me.merchantName,
    });
  } catch {
    await logout();
  }
}

function openPasswordModal() {
  passwordModal.open = true;
  passwordModal.current_password = '';
  passwordModal.new_password = '';
  passwordModal.confirm_password = '';
  passwordModal.error = '';
}

function closePasswordModal() {
  passwordModal.open = false;
  passwordModal.error = '';
}

async function submitPasswordChange() {
  passwordModal.error = '';
  if (!passwordModal.current_password || !passwordModal.new_password) {
    passwordModal.error = t('merchant.passwordRequired');
    return;
  }
  if (passwordModal.new_password.length < 8) {
    passwordModal.error = t('merchant.passwordTooShort');
    return;
  }
  if (passwordModal.new_password !== passwordModal.confirm_password) {
    passwordModal.error = t('merchant.passwordMismatch');
    return;
  }
  passwordModal.loading = true;
  try {
    await merchantApi.changePassword({
      current_password: passwordModal.current_password,
      new_password: passwordModal.new_password,
    });
    toast(t('merchant.passwordChanged'), 'success');
    closePasswordModal();
    passwordModal.loading = false;
  } catch (e) {
    passwordModal.error = e.message;
    passwordModal.loading = false;
  }
}

async function logout() {
  try { await merchantApi.logout(); } catch {}
  localStorage.removeItem('gw_merchant_token');
  localStorage.removeItem('gw_merchant_user');
  router.push('/login');
}

onMounted(refreshUser);
</script>
