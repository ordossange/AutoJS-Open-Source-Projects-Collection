<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { fetchFeatured, fetchBrands } from '../api'
import VehicleCard from '../components/VehicleCard.vue'
import { useFavorites } from '../composables/useFavorites'

const { t } = useI18n()
const router = useRouter()
const featured = ref([])
const loading = ref(true)
const brands = ref([])
const { isFavorite, toggle } = useFavorites()

const search = ref({
  make: '',
  model: '',
  maxMileage: '',
  minYear: '',
  priceFrom: '',
  priceTo: ''
})

const years = [...Array(24)].map((_, i) => 2024 - i)
const mileageOptions = [30000, 50000, 80000, 120000, 150000, 200000]

function modelsFor(make) {
  if (!make) return []
  const brand = brands.value.find((b) => b.name === make || b.slug === make)
  return brand && brand.models ? brand.models : []
}

function goSearch() {
  router.push({
    name: 'catalogue',
    query: {
      make: search.value.make || undefined,
      model: search.value.model || undefined,
      maxMileage: search.value.maxMileage || undefined,
      minYear: search.value.minYear || undefined,
      minPriceAed: search.value.priceFrom || undefined,
      maxPriceAed: search.value.priceTo || undefined
    }
  })
}
function whatsappLink() {
  const msg = encodeURIComponent('Hello AutoXpor, I am interested in buying a car.')
  return `https://wa.me/971500000000?text=${msg}`
}

onMounted(async () => {
  try {
    const [f, b] = await Promise.all([fetchFeatured(8), fetchBrands(true)])
    featured.value = f || []
    brands.value = b || []
  } catch (e) {
    featured.value = []
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <div>
    <!-- Hero -->
    <section class="hero">
      <div class="container">
        <h1>{{ t('hero.title') }}</h1>
        <p class="hero-sub">{{ t('hero.subtitle') }}</p>
        <div class="hero-actions">
          <router-link :to="{ name: 'catalogue' }" class="btn btn-primary">{{ t('hero.ctaCatalogue') }}</router-link>
          <a :href="whatsappLink()" target="_blank" rel="noopener" class="btn btn-outline" style="background:#fff">
            {{ t('hero.ctaWhatsapp') }}
          </a>
        </div>

        <!-- Quick search -->
        <div class="quick-search">
          <h3 class="mt-0">{{ t('quickSearch.label') }}</h3>
          <div class="qs-grid">
            <div class="field">
              <label>{{ t('quickSearch.make') }}</label>
              <select v-model="search.make" class="select">
                <option value="">{{ t('quickSearch.allMakes') }}</option>
                <option v-for="b in brands" :key="b.id" :value="b.name">{{ b.name }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ t('quickSearch.model') }}</label>
              <select v-model="search.model" class="select" :disabled="!search.make">
                <option value="">{{ t('quickSearch.allModels') }}</option>
                <option v-for="m in modelsFor(search.make)" :key="m.id" :value="m.name">{{ m.name }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ t('quickSearch.maxMileage') }}</label>
              <select v-model="search.maxMileage" class="select">
                <option value="">—</option>
                <option v-for="km in mileageOptions" :key="km" :value="km">{{ km.toLocaleString() }} km</option>
              </select>
            </div>
            <div class="field">
              <label>{{ t('quickSearch.minYear') }}</label>
              <select v-model="search.minYear" class="select">
                <option value="">—</option>
                <option v-for="y in years" :key="y" :value="y">{{ y }}</option>
              </select>
            </div>
            <div class="field">
              <label>{{ t('quickSearch.priceFrom') }}</label>
              <input v-model="search.priceFrom" type="number" class="input" min="0" />
            </div>
            <div class="field">
              <label>{{ t('quickSearch.priceTo') }}</label>
              <input v-model="search.priceTo" type="number" class="input" min="0" />
            </div>
          </div>
          <button class="btn btn-dark" type="button" style="margin-top:6px" @click="goSearch">
            {{ t('quickSearch.search') }}
          </button>
        </div>

        <!-- Stats -->
        <div class="stats-row">
          <div class="stat"><b>2,500+</b><span>{{ t('stats.cars') }}</span></div>
          <div class="stat"><b>35+</b><span>{{ t('stats.countries') }}</span></div>
          <div class="stat"><b>1,800+</b><span>{{ t('stats.customers') }}</span></div>
        </div>
      </div>
    </section>

    <!-- Steps -->
    <section class="section">
      <div class="container">
        <h2 class="section-title" style="text-align:center">{{ t('steps.title') }}</h2>
        <div class="steps-grid" style="margin-top:28px">
          <div class="step-card" v-for="i in 6" :key="i">
            <div class="step-num">{{ i }}</div>
            <h3>{{ t(`steps.s${i}t`) }}</h3>
            <p>{{ t(`steps.s${i}d`) }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- Featured -->
    <section class="section" style="background:var(--bg-soft)">
      <div class="container">
        <h2 class="section-title">{{ t('featured.title') }}</h2>
        <p class="section-sub">
          <router-link :to="{ name: 'catalogue' }" class="btn btn-sm btn-outline">{{ t('featured.viewAll') }}</router-link>
        </p>
        <div v-if="loading" class="spinner" />
        <div v-else-if="featured.length" class="vehicles-grid">
          <VehicleCard
            v-for="v in featured"
            :key="v.id"
            :vehicle="v"
            :is-favorite="isFavorite(v.id)"
            @toggle-favorite="toggle"
          />
        </div>
        <p v-else class="empty-state">{{ t('featured.empty') }}</p>
      </div>
    </section>

    <!-- Services -->
    <section class="section">
      <div class="container">
        <h2 class="section-title" style="text-align:center">{{ t('services.title') }}</h2>
        <div class="services-grid" style="margin-top:24px">
          <div class="service-card" v-for="s in ['sourcing','inspection','docs','shipping','customization']" :key="s">
            <div class="service-icon">🚗</div>
            <h3>{{ t(`services.${s}`) }}</h3>
            <p>{{ t(`services.${s}D`) }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA -->
    <section class="section" style="background:var(--navy)">
      <div class="container" style="text-align:center;color:#fff">
        <h2 style="color:#fff">{{ t('cta.title') }}</h2>
        <p class="text-muted" style="color:#cbd5e1">{{ t('cta.subtitle') }}</p>
        <div style="display:flex;gap:12px;justify-content:center">
          <router-link :to="{ name: 'catalogue' }" class="btn btn-primary">{{ t('cta.browse') }}</router-link>
          <a :href="whatsappLink()" target="_blank" rel="noopener" class="btn btn-outline" style="background:#fff">{{ t('cta.whatsapp') }}</a>
        </div>
      </div>
    </section>
  </div>
</template>
