import { reactive } from 'vue'

/**
 * Lightweight locale store (no pinia dependency for the portal).
 * Persists language choice; Arabic toggles RTL via <html dir>.
 */
const KEY = 'autoxpor_locale'

const state = reactive({
  locale: localStorage.getItem(KEY) || 'en'
})

export function useLocale() {
  return {
    state,
    set(locale) {
      if (locale !== 'en' && locale !== 'ar') locale = 'en'
      state.locale = locale
      localStorage.setItem(KEY, locale)
    },
    toggle() {
      this.set(state.locale === 'en' ? 'ar' : 'en')
    },
    init() {
      this.set(state.locale)
    }
  }
}
