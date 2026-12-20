<script setup>
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
const router = useRouter()
</script>

<template>
  <div class="container">
    <div class="empty-state" style="padding:100px 20px">
      <h2>404</h2>
      <p>{{ t('vehicle.notFound') }}</p>
      <button class="btn btn-dark" type="button" @click="router.push('/')">{{ t('nav.home') }}</button>
    </div>
  </div>
</template>
