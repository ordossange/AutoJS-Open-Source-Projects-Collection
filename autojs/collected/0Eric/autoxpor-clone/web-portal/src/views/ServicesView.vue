<script setup>
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
const services = ['sourcing', 'inspection', 'docs', 'shipping', 'customization']
</script>

<template>
  <div class="container">
    <section class="section">
      <h1>{{ t('services.title') }}</h1>
      <p class="section-sub">{{ t('hero.subtitle') }}</p>
      <div class="services-grid" style="grid-template-columns:repeat(2,1fr);gap:20px;margin-top:24px">
        <div class="card" v-for="s in services" :key="s" style="padding:28px">
          <h2 style="margin-top:0">{{ t(`services.${s}`) }}</h2>
          <p class="text-muted">{{ t(`services.${s}D`) }}</p>
        </div>
      </div>
      <div style="margin-top:28px">
        <router-link :to="{ name: 'contact', query: { subject: 'quote' } }" class="btn btn-primary">
          {{ t('contact.title') }}
        </router-link>
      </div>
    </section>
  </div>
</template>
