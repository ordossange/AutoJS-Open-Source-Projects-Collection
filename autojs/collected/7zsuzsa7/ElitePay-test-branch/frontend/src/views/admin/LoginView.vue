<template>
  <div class="login-page">
    <div class="login-card">
      <div class="login-brand">Elitepay</div>
      <div class="login-sub">{{ $t('login.adminPortal') }}</div>
      <div style="display:flex;justify-content:center;margin-bottom:12px">
        <LanguageSwitcher />
      </div>
      <div v-if="cfg.loading" style="text-align:center;color:#94a3b8;padding:18px 0">…</div>
      <div v-else-if="!cfg.password_login" style="text-align:center;padding:14px 0 6px">
        <div style="font-size:14px;font-weight:600;color:#64748b">{{ $t('login.ssoOnly') }}</div>
        <a v-if="cfg.sso_entry_url" :href="cfg.sso_entry_url" style="display:inline-block;margin-top:14px;padding:10px 18px;border-radius:8px;text-decoration:none;background:#4f46e5;color:#fff;font-weight:600">{{ $t('login.goSso') }}</a>
      </div>
      <form v-else @submit.prevent="submit">
        <label>{{ $t('login.username') }}</label>
        <input v-model="form.username" type="text" autocomplete="username" required />
        <label>{{ $t('login.password') }}</label>
        <input v-model="form.password" type="password" autocomplete="current-password" required />
        <div v-if="error" class="login-error">{{ error }}</div>
        <button class="primary" :disabled="loading" type="submit">
          {{ loading ? $t('login.loggingIn') : $t('login.login') }}
        </button>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { adminApi } from '../../api/admin.js';
import LanguageSwitcher from '../../components/LanguageSwitcher.vue';

const router = useRouter();
const form   = ref({ username: '', password: '' });
const loading = ref(false);
const error   = ref('');
// 登录方式由后端决定:ADMIN_PASSWORD_LOGIN=0 时只留 SSO 入口。取不到配置时按可用密码登录处理(兼容旧后端)。
const cfg = ref({ loading: true, password_login: true, sso_entry_url: '' });
onMounted(async () => {
  try { const c = await adminApi.authConfig(); cfg.value = { loading: false, password_login: c.password_login !== false, sso_entry_url: c.sso_entry_url || '' }; }
  catch { cfg.value = { loading: false, password_login: true, sso_entry_url: '' }; }
});

async function submit() {
  loading.value = true; error.value = '';
  try {
    const data = await adminApi.login(form.value);
    localStorage.setItem('gw_admin_token', data.token);
    localStorage.setItem('gw_admin_user',  JSON.stringify(data.user));
    router.push('/dashboard');
  } catch (e) {
    error.value = e.message;
  } finally {
    loading.value = false;
  }
}
</script>
