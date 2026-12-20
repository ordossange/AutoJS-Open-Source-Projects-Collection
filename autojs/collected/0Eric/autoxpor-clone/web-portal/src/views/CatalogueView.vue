<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { fetchVehicles, fetchBrands } from '../api'
import VehicleCard from '../components/VehicleCard.vue'
import { useFavorites } from '../composables/useFavorites'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const { isFavorite, toggle } = useFavorites()

const brands = ref([])
const models = ref([])
const vehicles = ref([])
const total = ref(0)
const page = ref(1)
const pageSize = 12
const loading = ref(false)

const filters = ref({
  make: '',
  model: '',
  fuelType: '',
  transmission: '',
  minYear: '',
  maxMileage: '',
  minPriceAed: '',
  maxPriceAed: '',
  featuredOnly: false,
  sortBy: 'newest'
})

function yearOptions() {
  const years = []
  for (let y = 2025; y >= 1980; y--) years.push(y)
  return years
}

function pickModelsFor(make) {
  if (!make) return []
  const brand = brands.value.find((b) => b.name === make || b.slug === make)
  return brand && brand.models ? brand.models : []
}

function syncFromRoute() {
  const q = route.query
  filters.value.make = q.make || ''
  filters.value.model = q.model || ''
  filters.value.fuelType = q.fuelType || ''
  filters.value.transmission = q.transmission || ''
  filters.value.minYear = q.minYear || ''
  filters.value.maxMileage = q.maxMileage || ''
  filters.value.minPriceAed = q.minPriceAed || ''
  filters.value.maxPriceAed = q.maxPriceAed || ''
  filters.value.featuredOnly = q.featuredOnly === 'true'
  filters.value.sortBy = q.sortBy || 'newest'
  models.value = pickModelsFor(filters.value.make)
  page.value = Number(q.page || 1)
}

async function loadVehicles() {
  loading.value = true
  // Convert AED (whole dirhams) to minor units (cents) for the backend.
  const priceFrom = filters.value.minPriceAed ? Math.round(Number(filters.value.minPriceAed) * 100) : undefined
  const priceTo = filters.value.maxPriceAed ? Math.round(Number(filters.value.maxPriceAed) * 100) : undefined
  const params = {
    pageNum: page.value,
    pageSize,
    make: filters.value.make || undefined,
    model: filters.value.model || undefined,
    fuelType: filters.value.fuelType || undefined,
    transmission: filters.value.transmission || undefined,
    minYear: filters.value.minYear || undefined,
    maxMileage: filters.value.maxMileage || undefined,
    minPriceAed: priceFrom,
    maxPriceAed: priceTo,
    featuredOnly: filters.value.featuredOnly || undefined,
    sortBy: filters.value.sortBy || undefined
  }
  try {
    const data = await fetchVehicles(params)
    vehicles.value = data.records || []
    total.value = data.total || 0
  } catch (e) {
    vehicles.value = []
    total.value = 0
  } finally {
    loading.value = false
  }
}

function applyFilters() {
  page.value = 1
  updateQueryAndLoad()
}

function resetFilters() {
  filters.value = {
    make: '', model: '', fuelType: '', transmission: '',
    minYear: '', maxMileage: '', minPriceAed: '', maxPriceAed: '',
    featuredOnly: false, sortBy: 'newest'
  }
  page.value = 1
  updateQueryAndLoad()
}

function changeSort() {
  page.value = 1
  updateQueryAndLoad()
}

function goPage(p) {
  if (p < 1) return
  page.value = p
  updateQueryAndLoad()
}

function updateQueryAndLoad() {
  const f = filters.value
  const query = {
    make: f.make || undefined,
    model: f.model || undefined,
    fuelType: f.fuelType || undefined,
    transmission: f.transmission || undefined,
    minYear: f.minYear || undefined,
    maxMileage: f.maxMileage || undefined,
    minPriceAed: f.minPriceAed || undefined,
    maxPriceAed: f.maxPriceAed || undefined,
    featuredOnly: f.featuredOnly ? 'true' : undefined,
    sortBy: f.sortBy || undefined,
    page: page.value > 1 ? String(page.value) : undefined
  }
  router.replace({ name: 'catalogue', query })
}

const totalPages = () => Math.max(1, Math.ceil(total.value / pageSize))

watch(() => route.query, syncFromRoute)

onMounted(async () => {
  syncFromRoute()
  try {
    const b = await fetchBrands(true)
    brands.value = b || []
  } catch (e) {
    brands.value = []
  }
  await loadVehicles()
})
</script>

<template>
  <div class="container" style="padding-top:32px">
    <div class="page-head">
      <h1>{{ t('catalogue.title') }}</h1>
      <p class="text-muted">{{ t('catalogue.subtitle') }}</p>
    </div>

    <div class="catalogue-layout">
      <!-- Filters -->
      <aside class="card filter-card">
        <h3 style="margin-top:0">{{ t('catalogue.filters') }}</h3>
        <div class="field">
          <label>{{ t('catalogue.make') }}</label>
          <select v-model="filters.make" class="select" @change="models = pickModelsFor(filters.make); filters.model=''">
            <option value="">{{ t('catalogue.allMakes') }}</option>
            <option v-for="b in brands" :key="b.id" :value="b.name">{{ b.name }}</option>
          </select>
        </div>
        <div class="field">
          <label>{{ t('catalogue.model') }}</label>
          <select v-model="filters.model" class="select" :disabled="!filters.make">
            <option value="">{{ t('catalogue.allModels') }}</option>
            <option v-for="m in models" :key="m.id" :value="m.name">{{ m.name }}</option>
          </select>
        </div>
        <div class="field">
          <label>{{ t('catalogue.fuel') }}</label>
          <select v-model="filters.fuelType" class="select">
            <option value="">{{ t('catalogue.allFuel') }}</option>
            <option value="petrol">{{ t('catalogue.fuelPetrol') }}</option>
            <option value="diesel">{{ t('catalogue.fuelDiesel') }}</option>
            <option value="hybrid">{{ t('catalogue.fuelHybrid') }}</option>
            <option value="electric">{{ t('catalogue.fuelElectric') }}</option>
          </select>
        </div>
        <div class="field">
          <label>{{ t('catalogue.transmission') }}</label>
          <select v-model="filters.transmission" class="select">
            <option value="">{{ t('catalogue.allTrans') }}</option>
            <option value="automatic">{{ t('catalogue.transmissionAutomatic') }}</option>
            <option value="manual">{{ t('catalogue.transmissionManual') }}</option>
          </select>
        </div>
        <div class="field">
          <label>{{ t('catalogue.minYear') }}</label>
          <select v-model="filters.minYear" class="select">
            <option value="">—</option>
            <option v-for="y in yearOptions()" :key="y" :value="y">{{ y }}</option>
          </select>
        </div>
        <div class="field">
          <label>{{ t('catalogue.maxMileage') }}</label>
          <input v-model="filters.maxMileage" type="number" class="input" min="0" placeholder="120000" />
        </div>
        <div class="field">
          <label>{{ t('catalogue.priceFrom') }}</label>
          <input v-model="filters.minPriceAed" type="number" class="input" min="0" />
        </div>
        <div class="field">
          <label>{{ t('catalogue.priceTo') }}</label>
          <input v-model="filters.maxPriceAed" type="number" class="input" min="0" />
        </div>
        <label style="display:flex;gap:8px;align-items:center;margin-bottom:14px">
          <input v-model="filters.featuredOnly" type="checkbox" />
          {{ t('catalogue.featuredOnly') }}
        </label>
        <button class="btn btn-primary" style="width:100%" type="button" @click="applyFilters">
          {{ t('catalogue.apply') }}
        </button>
        <button class="btn btn-outline" style="width:100%;margin-top:8px" type="button" @click="resetFilters">
          {{ t('catalogue.reset') }}
        </button>
      </aside>

      <!-- Results -->
      <div>
        <div class="toolbar">
          <span class="text-muted">{{ t('catalogue.resultCount', { n: total }) }}</span>
          <div style="display:flex;align-items:center;gap:8px">
            <label>{{ t('catalogue.sort') }}</label>
            <select v-model="filters.sortBy" class="select" style="width:auto" @change="changeSort">
              <option value="newest">{{ t('catalogue.sortNewest') }}</option>
              <option value="price_asc">{{ t('catalogue.sortPriceAsc') }}</option>
              <option value="price_desc">{{ t('catalogue.sortPriceDesc') }}</option>
              <option value="mileage_asc">{{ t('catalogue.sortMileageAsc') }}</option>
              <option value="mileage_desc">{{ t('catalogue.sortMileageDesc') }}</option>
            </select>
          </div>
        </div>

        <div v-if="loading" class="spinner" />
        <div v-else-if="vehicles.length" class="vehicles-grid">
          <VehicleCard
            v-for="v in vehicles"
            :key="v.id"
            :vehicle="v"
            :is-favorite="isFavorite(v.id)"
            @toggle-favorite="toggle"
          />
        </div>
        <p v-else class="empty-state">{{ t('catalogue.empty') }}</p>

        <div v-if="totalPages() > 1" class="pagination">
          <button class="btn btn-sm btn-outline" type="button" :disabled="page <= 1" @click="goPage(page - 1)">‹</button>
          <span style="align-self:center">{{ page }} / {{ totalPages() }}</span>
          <button class="btn btn-sm btn-outline" type="button" :disabled="page >= totalPages()" @click="goPage(page + 1)">›</button>
        </div>
      </div>
    </div>
  </div>
</template>
