<script setup>
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { login } from '../api'
import { useAuth } from '../stores/auth'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const auth = useAuth()

const form = ref({ email: '', password: '' })
const error = ref('')
const submitting = ref(false)

async function submit() {
  error.value = ''
  if (!form.value.email || !form.value.password) {
    error.value = t('auth.required')
    return
  }
  submitting.value = true
  try {
    const data = await login(form.value)
    auth.setTokens(data.accessToken, data.refreshToken)
    auth.setUser(data.user)
    const redirect = typeof route.query.redirect === 'string' ? route.query.redirect : '/'
    router.push(redirect)
  } catch (e) {
    error.value = e.message || t('common.error')
  } finally {
    submitting.value = false
  }
}
</script>

<template>
  <div class="container">
    <div class="auth-wrap">
      <div class="card auth-card">
        <h1 style="margin-top:0">{{ t('auth.loginTitle') }}</h1>
        <div v-if="error" class="alert alert-error">{{ error }}</div>
        <div class="field">
          <label>{{ t('auth.email') }}</label>
          <input v-model="form.email" type="email" class="input" autocomplete="email" />
        </div>
        <div class="field">
          <label>{{ t('auth.password') }}</label>
          <input v-model="form.password" type="password" class="input" autocomplete="current-password" />
        </div>
        <button class="btn btn-primary" style="width:100%" type="button" :disabled="submitting" @click="submit">
          {{ submitting ? t('common.loading') : t('auth.signIn') }}
        </button>
        <p class="text-muted" style="margin-top:14px">
          {{ t('auth.noAccount') }}
          <router-link :to="{ name: 'register' }" style="color:var(--accent-2);font-weight:600">{{ t('auth.toRegister') }}</router-link>
        </p>
        <p class="text-muted" style="font-size:13px">{{ t('auth.guestNote') }}</p>
      </div>
    </div>
  </div>
</template>
