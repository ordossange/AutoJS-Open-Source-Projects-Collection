<template>
  <div class="m-login">
    <div class="m-login__card">
      <div class="m-login__brand">
        <h1>ElitePay</h1>
        <p>{{ $t('mLogin.brandSub') }}</p>
      </div>

      <form class="m-login__form" @submit.prevent="handleLogin">
        <label class="m-field">
          <span>{{ $t('mLogin.username') }}</span>
          <input v-model.trim="username" type="text" autocomplete="username" :placeholder="$t('mLogin.phUsername')" />
        </label>
        <label class="m-field">
          <span>{{ $t('login.password') }}</span>
          <input v-model="password" type="password" autocomplete="current-password" :placeholder="$t('mLogin.phPassword')" />
        </label>
        <button class="m-login__submit" type="submit" :disabled="loading">
          {{ loading ? $t('login.loggingIn') : $t('mLogin.loginBtn') }}
        </button>

        <!-- 新增: 原生 Face ID 登录区 -->
        <div v-if="showBiometric" class="m-login__biometric" style="margin-top: 14px; text-align: center;">
          <button type="button" @click="handleBiometricLogin" style="background: none; border: none; color: #0f766e; font-size: 15px; cursor: pointer; display: inline-flex; align-items: center; gap: 6px;">
            <span>{{ $t('mLogin.faceIdLogin') }}</span>
          </button>
        </div>

        <p v-if="errorMsg" class="m-login__error">{{ errorMsg }}</p>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin.js';
import { isNativeApp, callNative } from '../../utils/nativeBridge';

const router = useRouter();
const { t } = useI18n();
const username = ref('');
const password = ref('');
const loading = ref(false);
const errorMsg = ref('');
const showBiometric = ref(false);

// 初始化检测 Face ID 可用性与状态
onMounted(async () => {
  if (isNativeApp()) {
    const status = await callNative('hasCredentials');
    if (status.biometricAvailable && status.hasCredentials && status.autoLoginEnabled) {
      showBiometric.value = true;
      handleBiometricLogin();
    }
  }
});

// 拉起 Face ID 登录
async function handleBiometricLogin() {
  loading.value = true;
  errorMsg.value = '';
  try {
    const res = await callNative('loadCredentials', { reason: t('mLogin.faceIdReason') });
    if (res.success && res.credentials?.token) {
      localStorage.setItem('gw_admin_token', res.credentials.token);
      if (res.credentials.userId) {
        localStorage.setItem('gw_admin_user', JSON.stringify({ id: res.credentials.userId }));
      }
      const redirect = router.currentRoute.value.query?.redirect;
      router.replace(typeof redirect === 'string' && redirect ? redirect : '/m/home');
    } else {
      if (res.error !== 'user_cancelled' && res.error !== 'not_in_app') {
        errorMsg.value = t('mLogin.faceIdFailed');
      }
    }
  } catch (err) {
    errorMsg.value = t('mLogin.faceIdError');
  } finally {
    loading.value = false;
  }
}

async function handleLogin() {
  errorMsg.value = '';
  if (!username.value || !password.value) {
    errorMsg.value = t('mLogin.enterCredentials');
    return;
  }
  loading.value = true;
  try {
    const data = await adminApi.login({ username: username.value, password: password.value });
    if (!data?.token) throw new Error(t('mLogin.loginFailed'));
    localStorage.setItem('gw_admin_token', data.token);
    localStorage.setItem('gw_admin_user', JSON.stringify(data.user || {}));

    // 原生 App 内提示开启 Face ID
    if (isNativeApp()) {
      const status = await callNative('hasCredentials');
      if (status.biometricAvailable && !status.hasCredentials) {
        window.ElitePay.call('showNativeAlert', {
          title: t('mLogin.enableFaceIdTitle'),
          message: t('mLogin.enableFaceIdMsg'),
          confirmText: t('mLogin.enableFaceIdConfirm'),
          cancelText: t('mLogin.enableFaceIdCancel')
        }, async (alertRes) => {
          if (alertRes.confirmed) {
            await callNative('saveCredentials', {
              credentials: {
                token: data.token,
                userId: data.user?.id || '',
                phone: data.user?.phone || ''
              }
            });
            await callNative('setAutoLogin', { enabled: true });
          }
        });
      }
    }

    const redirect = router.currentRoute.value.query?.redirect;
    router.replace(typeof redirect === 'string' && redirect ? redirect : '/m/home');
  } catch (error) {
    errorMsg.value = error?.message || t('mLogin.loginFailed');
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
.m-login {
  min-height: 100vh;
  min-height: 100dvh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
  box-sizing: border-box;
  background: linear-gradient(160deg, #0f766e 0%, #115e59 50%, #134e4a 100%);
}
.m-login__card {
  width: 100%;
  max-width: 420px;
  background: #fff;
  border-radius: 18px;
  padding: 32px 24px 28px;
  box-shadow: 0 18px 40px rgba(0, 0, 0, 0.25);
  box-sizing: border-box;
}
.m-login__brand { text-align: center; margin-bottom: 28px; }
.m-login__brand h1 { margin: 0; font-size: 28px; letter-spacing: 1px; color: #0f766e; }
.m-login__brand p { margin: 6px 0 0; color: #8a93a6; font-size: 14px; }
.m-login__form { display: flex; flex-direction: column; gap: 18px; }
.m-field { display: flex; flex-direction: column; gap: 8px; }
.m-field span { font-size: 13px; color: #5a6478; }
.m-field input {
  height: 48px; border: 1px solid #d8dce6; border-radius: 12px; padding: 0 14px;
  font-size: 16px; outline: none; transition: border-color 0.2s; -webkit-appearance: none; appearance: none;
}
.m-field input:focus { border-color: #0f766e; }
.m-login__submit {
  margin-top: 6px; height: 50px; border: none; border-radius: 12px; background: #0f766e;
  color: #fff; font-size: 17px; letter-spacing: 4px; cursor: pointer; transition: opacity 0.2s;
}
.m-login__submit:disabled { opacity: 0.6; cursor: not-allowed; }
.m-login__error { margin: 4px 0 0; color: #e64340; font-size: 13px; text-align: center; }
</style>
