<script setup>
import { useI18n } from 'vue-i18n'
const { t } = useI18n()
const steps = [
  ['s1t', 's1d'],
  ['s2t', 's2d'],
  ['s3t', 's3d'],
  ['s4t', 's4d'],
  ['s5t', 's5d'],
  ['s6t', 's6d']
]
</script>

<template>
  <div class="container">
    <section class="section">
      <h1>{{ t('nav.howItWorks') }}</h1>
      <p class="section-sub">{{ t('steps.title') }}</p>
      <div class="steps-grid" style="grid-template-columns:repeat(2,1fr);gap:18px;margin-top:24px">
        <div class="card" v-for="(s, i) in steps" :key="s[0]" style="padding:22px;display:flex;gap:16px;align-items:flex-start">
          <div class="step-num" style="margin:0">{{ i + 1 }}</div>
          <div>
            <h3 style="margin-top:0">{{ t(`steps.${s[0]}`) }}</h3>
            <p class="text-muted" style="margin:0">{{ t(`steps.${s[1]}`) }}</p>
          </div>
        </div>
      </div>
      <div style="margin-top:28px">
        <router-link :to="{ name: 'catalogue' }" class="btn btn-dark">{{ t('hero.ctaCatalogue') }}</router-link>
      </div>
    </section>
  </div>
</template>
