<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { register } from '../api'
import { useAuth } from '../stores/auth'

const { t } = useI18n()
const router = useRouter()
const auth = useAuth()

const form = ref({
  firstName: '',
  lastName: '',
  email: '',
  password: '',
  country: '',
  phone: ''
})
const error = ref('')
const submitting = ref(false)

async function submit() {
  error.value = ''
  if (!form.value.firstName || !form.value.email || !form.value.password) {
    error.value = t('auth.required')
    return
  }
  submitting.value = true
  try {
    const data = await register(form.value)
    auth.setTokens(data.accessToken, data.refreshToken)
    auth.setUser(data.user)
    router.push({ name: 'home' })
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
        <h1 style="margin-top:0">{{ t('auth.registerTitle') }}</h1>
        <div v-if="error" class="alert alert-error">{{ error }}</div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:14px">
          <div class="field">
            <label>{{ t('auth.firstName') }} *</label>
            <input v-model="form.firstName" class="input" />
          </div>
          <div class="field">
            <label>{{ t('auth.lastName') }}</label>
            <input v-model="form.lastName" class="input" />
          </div>
        </div>
        <div class="field">
          <label>{{ t('auth.email') }} *</label>
          <input v-model="form.email" type="email" class="input" autocomplete="email" />
        </div>
        <div class="field">
          <label>{{ t('auth.password') }} *</label>
          <input v-model="form.password" type="password" class="input" autocomplete="new-password" minlength="6" />
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:14px">
          <div class="field">
            <label>{{ t('auth.country') }}</label>
            <input v-model="form.country" class="input" />
          </div>
          <div class="field">
            <label>{{ t('auth.phone') }}</label>
            <input v-model="form.phone" class="input" />
          </div>
        </div>
        <button class="btn btn-primary" style="width:100%" type="button" :disabled="submitting" @click="submit">
          {{ submitting ? t('common.loading') : t('auth.signUp') }}
        </button>
        <p class="text-muted" style="margin-top:14px">
          {{ t('auth.hasAccount') }}
          <router-link :to="{ name: 'login' }" style="color:var(--accent-2);font-weight:600">{{ t('auth.toLogin') }}</router-link>
        </p>
      </div>
    </div>
  </div>
</template>
