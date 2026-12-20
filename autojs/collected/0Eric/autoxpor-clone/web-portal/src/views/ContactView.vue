<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { submitLead } from '../api'
import { useAuth } from '../stores/auth'

const { t } = useI18n()
const route = useRoute()
const auth = useAuth()

const form = ref({
  name: '',
  email: '',
  phone: '',
  subject: 'general',
  message: '',
  vehicleId: undefined
})
const submitting = ref(false)
const success = ref(false)
const error = ref('')

function subjectList() {
  return ['general', 'quote', 'complaint', 'partnership', 'other']
}

onMounted(() => {
  if (auth.state.user) {
    form.value.name = [auth.state.user.firstName, auth.state.user.lastName].filter(Boolean).join(' ')
    form.value.email = auth.state.user.email || ''
    form.value.phone = auth.state.user.phone || ''
  }
  if (route.query.subject) form.value.subject = String(route.query.subject)
  if (route.query.vehicleId) form.value.vehicleId = Number(route.query.vehicleId)
  if (route.query.title) {
    form.value.message = `I am interested in ${route.query.title}. Please share more details.`
  }
})

async function submit() {
  error.value = ''
  if (!form.value.name || !form.value.email || !form.value.message) {
    error.value = t('auth.required')
    return
  }
  submitting.value = true
  try {
    await submitLead({ ...form.value, source: 'form' })
    success.value = true
    form.value.message = ''
  } catch (e) {
    error.value = e.message || t('common.error')
  } finally {
    submitting.value = false
  }
}
</script>

<template>
  <div class="container" style="padding-top:40px">
    <div class="page-head">
      <h1>{{ t('contact.title') }}</h1>
      <p class="text-muted">{{ t('contact.subtitle') }}</p>
    </div>
    <div class="auth-wrap" style="max-width:640px">
      <div class="card auth-card">
        <div v-if="success" class="alert alert-success" style="margin-top:0">{{ t('contact.success') }}</div>
        <div v-if="error" class="alert alert-error">{{ error }}</div>

        <div class="field">
          <label>{{ t('contact.name') }} *</label>
          <input v-model="form.name" class="input" />
        </div>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:14px">
          <div class="field">
            <label>{{ t('contact.email') }} *</label>
            <input v-model="form.email" type="email" class="input" />
          </div>
          <div class="field">
            <label>{{ t('contact.phone') }}</label>
            <input v-model="form.phone" class="input" />
          </div>
        </div>
        <div class="field">
          <label>{{ t('contact.subject') }}</label>
          <select v-model="form.subject" class="select">
            <option v-for="s in subjectList()" :key="s" :value="s">{{ t(`contact.subject${s.charAt(0).toUpperCase()}${s.slice(1)}`) }}</option>
          </select>
        </div>
        <div class="field">
          <label>{{ t('contact.message') }} *</label>
          <textarea v-model="form.message" class="textarea" />
        </div>
        <button class="btn btn-primary" type="button" :disabled="submitting" @click="submit">
          {{ submitting ? t('common.loading') : t('contact.submit') }}
        </button>
      </div>
    </div>
  </div>
</template>
