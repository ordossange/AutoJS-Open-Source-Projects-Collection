<template>
  <div class="login-page">
    <div class="login-card">
      <div class="login-brand">Elitepay</div>
      <div class="login-sub">{{ $t('sso.title') }}</div>

      <!-- Verifying -->
      <div v-if="state === 'verifying'" style="text-align:center;padding:24px 0;color:#64748b">
        <div style="font-size:28px;margin-bottom:12px">⏳</div>
        <div>{{ $t('sso.verifying') }}</div>
      </div>

      <!-- Error -->
      <div v-else-if="state === 'error'" style="text-align:center;padding:16px 0">
        <div style="font-size:28px;margin-bottom:12px">⚠️</div>
        <div class="login-error" style="margin-bottom:16px">{{ error }}</div>
        <a href="/login" style="color:#1d4ed8;font-size:14px">{{ $t('sso.backToLogin') }}</a>
      </div>

      <!-- No token -->
      <div v-else-if="state === 'no-token'" style="text-align:center;padding:16px 0">
        <div style="font-size:28px;margin-bottom:12px">⚠️</div>
        <div style="color:#64748b;margin-bottom:16px">{{ $t('sso.noToken') }}</div>
        <a href="/login" style="color:#1d4ed8;font-size:14px">{{ $t('sso.backToLogin') }}</a>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { adminApi } from '../../api/admin.js'

const router = useRouter()
const state = ref('verifying')  // 'verifying' | 'error' | 'no-token'
const error = ref('')

onMounted(async () => {
  const params = new URLSearchParams(window.location.search)
  const token = params.get('token')
  const isMobile = params.get('mobile') === '1'

  if (!token) {
    state.value = 'no-token'
    return
  }

  try {
    const data = await adminApi.ssoLogin(token)
    localStorage.setItem('gw_admin_token', data.token)
    localStorage.setItem('gw_admin_user', JSON.stringify(data.user))
    router.replace(isMobile ? '/m/home' : '/dashboard')
  } catch (e) {
    state.value = 'error'
    error.value = e.message
  }
})
</script>
