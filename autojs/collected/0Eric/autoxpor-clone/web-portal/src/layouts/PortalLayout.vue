<script setup>
import { computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useAuth } from '../stores/auth'
import { useLocale } from '../stores/locale'

const { t, locale } = useI18n()
const route = useRoute()
const router = useRouter()
const auth = useAuth()
const localeStore = useLocale()

const links = computed(() => [
  { name: 'home', label: t('nav.home') },
  { name: 'catalogue', label: t('nav.catalogue') },
  { name: 'how-it-works', label: t('nav.howItWorks') },
  { name: 'services', label: t('nav.services') },
  { name: 'contact', label: t('nav.contact') }
])

const langLabel = computed(() => (locale.value === 'en' ? 'العربية' : 'English'))

function switchLang() {
  const next = locale.value === 'en' ? 'ar' : 'en'
  locale.value = next
  localeStore.set(next)
}

function logout() {
  auth.clear()
  router.push({ name: 'home' })
}

onMounted(async () => {
  if (auth.isLoggedIn() && !auth.state.user) {
    await auth.loadMe()
  }
})
</script>

<template>
  <header class="portal-header">
    <div class="container">
      <router-link :to="{ name: 'home' }" class="logo">
        Auto<b>Xpor</b>
      </router-link>
      <nav class="nav-links">
        <router-link v-for="link in links" :key="link.name" :to="{ name: link.name }">
          {{ link.label }}
        </router-link>
      </nav>
      <div class="header-actions">
        <button class="lang-btn" type="button" @click="switchLang">{{ langLabel }}</button>
        <template v-if="auth.isLoggedIn()">
          <router-link v-if="auth.state.user && auth.state.user.roles && auth.state.user.roles.includes('customer')"
                       :to="{ name: 'favorites' }" class="btn btn-sm btn-outline">
            {{ t('nav.myFavorites') }}
          </router-link>
          <button class="btn btn-sm btn-outline" type="button" @click="logout">{{ t('nav.logout') }}</button>
        </template>
        <template v-else>
          <router-link :to="{ name: 'login' }" class="btn btn-sm btn-outline">{{ t('nav.login') }}</router-link>
          <router-link :to="{ name: 'register' }" class="btn btn-sm btn-primary">{{ t('nav.register') }}</router-link>
        </template>
      </div>
    </div>
  </header>

  <main>
    <router-view />
  </main>

  <footer class="portal-footer">
    <div class="container">
      <div>
        <h4>AutoXpor</h4>
        <p>{{ t('footer.about') }}</p>
        <p>WhatsApp: +971 50 000 0000</p>
      </div>
      <div>
        <h4>{{ t('footer.navigation') }}</h4>
        <router-link :to="{ name: 'home' }">{{ t('nav.home') }}</router-link>
        <router-link :to="{ name: 'catalogue' }">{{ t('nav.catalogue') }}</router-link>
        <router-link :to="{ name: 'how-it-works' }">{{ t('nav.howItWorks') }}</router-link>
        <router-link :to="{ name: 'contact' }">{{ t('nav.contact') }}</router-link>
      </div>
      <div>
        <h4>{{ t('footer.servicesTitle') }}</h4>
        <router-link :to="{ name: 'services' }">{{ t('services.sourcing') }}</router-link>
        <router-link :to="{ name: 'services' }">{{ t('services.inspection') }}</router-link>
        <router-link :to="{ name: 'services' }">{{ t('services.shipping') }}</router-link>
      </div>
      <div>
        <h4>{{ t('footer.legal') }}</h4>
        <a href="#" @click.prevent>{{ t('footer.terms') }}</a>
        <a href="#" @click.prevent>{{ t('footer.privacy') }}</a>
      </div>
    </div>
    <div class="footer-bottom">
      © {{ new Date().getFullYear() }} AutoXpor. {{ t('footer.rights') }}
    </div>
  </footer>
</template>
