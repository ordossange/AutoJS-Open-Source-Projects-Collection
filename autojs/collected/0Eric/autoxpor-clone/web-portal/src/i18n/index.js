import { createI18n } from 'vue-i18n'
import en from './en'
import ar from './ar'

const saved = localStorage.getItem('autoxpor_locale') || 'en'

const i18n = createI18n({
  legacy: false,
  globalInjection: true,
  locale: saved === 'ar' ? 'ar' : 'en',
  fallbackLocale: 'en',
  messages: { en, ar }
})

export default i18n
