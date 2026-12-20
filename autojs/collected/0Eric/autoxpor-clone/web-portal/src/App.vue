<script setup>
import { watchEffect } from 'vue'
import { useI18n } from 'vue-i18n'
import { useLocale } from './stores/locale'

const { locale } = useI18n()
const localeStore = useLocale()

// Keep <html lang/dir> in sync with the current locale (AR => rtl).
watchEffect(() => {
  const l = locale.value
  document.documentElement.setAttribute('lang', l)
  document.documentElement.setAttribute('dir', l === 'ar' ? 'rtl' : 'ltr')
})

localeStore.init()
</script>

<template>
  <router-view />
</template>
