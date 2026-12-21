<template>
  <div class="login-page">
    <div class="login-card">
      <div class="login-brand">Elitepay</div>
      <div class="login-sub">{{ $t('login.merchantPortal') }}</div>
      <div style="display:flex;justify-content:center;margin-bottom:12px">
        <LanguageSwitcher />
      </div>

      <!-- ── Normal login ── -->
      <form v-if="step === 'login'" @submit.prevent="submitLogin">
        <label>{{ $t('login.username') }}</label>
        <input v-model="form.username" type="text" autocomplete="username" required />
        <label>{{ $t('login.password') }}</label>
        <input v-model="form.password" type="password" autocomplete="current-password" required />
        <div v-if="error" class="login-error">{{ error }}</div>
        <button class="primary" :disabled="loading" type="submit">
          {{ loading ? $t('login.loggingIn') : $t('login.login') }}
        </button>
      </form>

      <!-- ── TOTP verification ── -->
      <form v-else-if="step === 'totp'" @submit.prevent="submitTotp">
        <div style="text-align:center;margin-bottom:16px;color:#374151;font-size:14px">
          {{ $t('login.enterTotpCode') }}
        </div>
        <label>{{ $t('login.totpCode') }}</label>
        <input v-model="totpCode" type="text" inputmode="numeric" pattern="[0-9]{6}"
               maxlength="6" autocomplete="one-time-code" placeholder="000000"
               style="letter-spacing:6px;font-size:22px;text-align:center;font-family:monospace" required />
        <div v-if="error" class="login-error">{{ error }}</div>
        <button class="primary" :disabled="loading" type="submit">
          {{ loading ? $t('login.verifying') : $t('login.verify') }}
        </button>
        <button type="button" style="margin-top:8px;width:100%;background:none;color:#64748b;border:none;cursor:pointer;font-size:13px"
                @click="step='login';error='';totpCode=''">
          ← {{ $t('login.backToLogin') }}
        </button>
      </form>

    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { merchantApi } from '../../api/merchant.js';
import LanguageSwitcher from '../../components/LanguageSwitcher.vue';

const router  = useRouter();
const step    = ref('login');   // 'login' | 'totp'
const form    = ref({ username: '', password: '' });
const totpCode = ref('');
const preToken = ref('');
const loading  = ref(false);
const error    = ref('');

function saveSession(data) {
  localStorage.setItem('gw_merchant_token', data.token);
  localStorage.setItem('gw_merchant_user',  JSON.stringify(data.user));
  router.push('/dashboard');
}

async function submitLogin() {
  loading.value = true; error.value = '';
  try {
    const data = await merchantApi.login(form.value);

    if (data.require_2fa_setup) {
      // Owner first login — redirect to 2FA setup page
      router.push({ path: '/setup-2fa', query: { t: data.setup_token } });
      return;
    }
    if (data.require_totp) {
      preToken.value = data.pre_token;
      step.value = 'totp';
      return;
    }
    saveSession(data);
  } catch (e) {
    error.value = e.message;
  } finally {
    loading.value = false;
  }
}

async function submitTotp() {
  loading.value = true; error.value = '';
  try {
    const data = await merchantApi.login({ pre_token: preToken.value, totp_code: totpCode.value });
    saveSession(data);
  } catch (e) {
    error.value = e.message;
    totpCode.value = '';
  } finally {
    loading.value = false;
  }
}
</script>
