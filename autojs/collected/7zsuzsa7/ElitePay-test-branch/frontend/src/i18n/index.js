import { createI18n } from 'vue-i18n'
import en from './en-US.js'
import zh from './zh-CN.js'

const saved = localStorage.getItem('elitepay8_locale') || localStorage.getItem('paygpo_locale') || 'en-US'

export const i18n = createI18n({
  legacy: false,
  locale: saved,
  fallbackLocale: 'en-US',
  messages: { 'en-US': en, 'zh-CN': zh }
})
