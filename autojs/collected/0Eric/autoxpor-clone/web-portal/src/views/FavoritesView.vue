<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { fetchMyFavorites } from '../api'
import { useAuth } from '../stores/auth'
import VehicleCard from '../components/VehicleCard.vue'

const { t } = useI18n()
const router = useRouter()
const auth = useAuth()
const vehicles = ref([])
const loading = ref(true)

onMounted(async () => {
  if (!auth.isLoggedIn()) {
    router.replace({ name: 'login', query: { redirect: '/favorites' } })
    return
  }
  try {
    vehicles.value = (await fetchMyFavorites()) || []
  } catch (e) {
    vehicles.value = []
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <div class="container" style="padding-top:32px">
    <div class="page-head">
      <h1>{{ t('nav.myFavorites') }}</h1>
    </div>
    <div v-if="loading" class="spinner" />
    <div v-else-if="vehicles.length" class="vehicles-grid">
      <VehicleCard v-for="v in vehicles" :key="v.id" :vehicle="v" :is-favorite="true" />
    </div>
    <p v-else class="empty-state">
      {{ t('catalogue.empty') }}
      <br />
      <router-link :to="{ name: 'catalogue' }" class="btn btn-dark btn-sm" style="margin-top:14px">
        {{ t('featured.viewAll') }}
      </router-link>
    </p>
  </div>
</template>
