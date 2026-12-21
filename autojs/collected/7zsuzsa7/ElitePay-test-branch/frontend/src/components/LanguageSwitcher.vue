<template>
  <div class="lang-switcher" :class="{ dark }">
    <button
      class="lang-btn"
      :class="{ active: locale === 'en-US' }"
      @click="setLocale('en-US')"
    >EN</button>
    <span class="lang-sep">|</span>
    <button
      class="lang-btn"
      :class="{ active: locale === 'zh-CN' }"
      @click="setLocale('zh-CN')"
    >中文</button>
  </div>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

defineProps({ dark: { type: Boolean, default: false } })

const { locale } = useI18n()

function setLocale(lang) {
  locale.value = lang
  localStorage.setItem('elitepay8_locale', lang)
}
</script>

<style scoped>
.lang-switcher {
  display: flex;
  align-items: center;
  gap: 4px;
  flex-wrap: nowrap;
}

/* Light (topbar) */
.lang-btn {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 12px;
  color: #64748b;
  padding: 2px 6px;
  border-radius: 3px;
  transition: color 0.15s;
  white-space: nowrap;
  line-height: 1;
  display: inline-flex;
  align-items: center;
  justify-content: center;
}
.lang-btn:hover { color: #1e293b; }
.lang-btn.active { color: #1e293b; font-weight: 600; }
.lang-sep { color: #cbd5e1; font-size: 11px; flex-shrink: 0; }

/* Dark (sidebar) */
.dark .lang-btn { color: #94a3b8; }
.dark .lang-btn:hover { color: #e2e8f0; }
.dark .lang-btn.active { color: #f8fafc; font-weight: 600; }
.dark .lang-sep { color: #475569; }
</style>
