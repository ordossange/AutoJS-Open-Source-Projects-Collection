<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { fetchVehicle, fetchVehicles } from '../api'
import VehicleCard from '../components/VehicleCard.vue'
import { useFavorites } from '../composables/useFavorites'
import { formatAed, formatUsdApprox, formatMileage } from '../utils/format'

const { t, locale } = useI18n()
const route = useRoute()
const vehicle = ref(null)
const loading = ref(true)
const notFound = ref(false)
const activeImage = ref('')
const related = ref([])
const { isFavorite, toggle } = useFavorites()

const localizedDescription = computed(() => {
  if (!vehicle.value) return ''
  return locale.value === 'ar' && vehicle.value.descriptionAr
    ? vehicle.value.descriptionAr
    : vehicle.value.descriptionEn || vehicle.value.descriptionAr || ''
})

const specs = computed(() => {
  const v = vehicle.value
  if (!v) return []
  return [
    { label: t('vehicle.year'), value: v.year },
    { label: t('vehicle.mileage'), value: formatMileage(v.mileage) },
    { label: t('vehicle.fuelType'), value: v.fuelType },
    { label: t('vehicle.transmission'), value: v.transmission },
    { label: t('vehicle.engine'), value: v.engineCapacity || '—' },
    { label: t('vehicle.color'), value: v.color || '—' },
    { label: t('vehicle.interior'), value: v.interiorColor || '—' },
    { label: t('vehicle.doors'), value: v.doors || '—' },
    { label: t('vehicle.steering'), value: v.steeringSide || '—' },
    { label: t('vehicle.quantity'), value: v.quantity || 1 }
  ]
})

function statusChip(v) {
  if (!v) return ''
  if (v.status === 'sold') return 'chip-sold'
  if (v.status === 'reserved') return 'chip-booked'
  return 'chip-available'
}

function statusLabel(v) {
  if (!v) return ''
  if (v.status === 'sold') return t('vehicle.sold')
  if (v.status === 'reserved') return t('vehicle.booked')
  return t('vehicle.available')
}

function whatsappLink(v) {
  const msg = encodeURIComponent(`Hello AutoXpor, I'm interested in ${v.year} ${v.make} ${v.model} (${v.id}). Is it available?`)
  return `https://wa.me/971500000000?text=${msg}`
}

function requestQuote() {
  const v = vehicle.value
  return {
    name: 'contact',
    query: {
      subject: 'quote',
      vehicleId: v ? v.id : undefined,
      title: v ? `${v.year} ${v.make} ${v.model}` : undefined
    }
  }
}

const imagesOf = computed(() => (vehicle.value && vehicle.value.images && vehicle.value.images.length ? vehicle.value.images : []))

onMounted(async () => {
  const id = route.params.id
  try {
    const data = await fetchVehicle(id)
    vehicle.value = data
    activeImage.value = imagesOf.value[0] || ''
  } catch (e) {
    notFound.value = true
  } finally {
    loading.value = false
  }
  if (vehicle.value) {
    try {
      const rel = await fetchVehicles({ make: vehicle.value.make, pageNum: 1, pageSize: 4, sortBy: 'newest' })
      related.value = (rel.records || []).filter((x) => String(x.id) !== String(route.params.id)).slice(0, 3)
    } catch (e) {
      related.value = []
    }
  }
})
</script>

<template>
  <div class="container" style="padding-top:32px">
    <router-link :to="{ name: 'catalogue' }" class="text-muted" style="display:inline-block;margin-bottom:18px">
      ← {{ t('vehicle.back') }}
    </router-link>

    <div v-if="loading" class="spinner" />
    <div v-else-if="notFound || !vehicle" class="empty-state">
      <p>{{ t('vehicle.notFound') }}</p>
    </div>

    <template v-else>
      <div class="detail-layout">
        <!-- Gallery -->
        <div class="detail-gallery">
          <div class="vehicle-media" style="border-radius:var(--radius)">
            <img
              :src="activeImage || 'https://picsum.photos/seed/car-placeholder/900/600'"
              :alt="`${vehicle.year} ${vehicle.make} ${vehicle.model}`"
            />
            <div v-if="vehicle.status === 'sold'" class="sold-overlay"><span>{{ t('vehicle.sold') }}</span></div>
            <div v-else-if="vehicle.status === 'reserved'" class="booked-overlay"><span>{{ t('vehicle.booked') }}</span></div>
          </div>
          <div v-if="imagesOf.length > 1" class="gallery-thumbs">
            <img
              v-for="img in imagesOf"
              :key="img"
              :src="img"
              :class="{ active: img === activeImage }"
              @click="activeImage = img"
              :alt="`thumb ${vehicle.year} ${vehicle.make}`"
            />
          </div>
        </div>

        <!-- Summary + actions -->
        <div>
          <span class="chip" :class="statusChip(vehicle)">{{ statusLabel(vehicle) }}</span>
          <span v-if="vehicle.isFeatured" class="chip chip-featured" style="margin-inline-start:8px">★ {{ t('featured.title') }}</span>
          <h1 style="margin:10px 0 4px">{{ vehicle.year }} {{ vehicle.make }} {{ vehicle.model }}</h1>
          <p class="text-muted" style="margin:0 0 6px">{{ vehicle.fuelType }} · {{ vehicle.transmission }}</p>

          <div class="price-box">
            <div class="price-main">{{ formatAed(vehicle.priceAed) }}</div>
            <div class="text-muted">{{ formatUsdApprox(vehicle.priceAed) }} {{ t('vehicle.approxUsd') }}</div>
          </div>

          <div style="display:flex;gap:10px;flex-wrap:wrap">
            <button
              class="btn btn-primary"
              type="button"
              :disabled="vehicle.status === 'sold' || vehicle.status === 'reserved'"
              @click="$router.push(requestQuote())"
            >
              {{ t('vehicle.requestQuote') }}
            </button>
            <a :href="whatsappLink(vehicle)" target="_blank" rel="noopener" class="btn btn-outline">
              {{ t('vehicle.whatsapp') }}
            </a>
            <button class="btn btn-outline" type="button" @click="toggle(vehicle)">
              {{ isFavorite(vehicle.id) ? t('vehicle.favoriteRemove') : t('vehicle.favoriteAdd') }}
            </button>
          </div>
          <p v-if="vehicle.status === 'sold' || vehicle.status === 'reserved'" class="alert alert-info" style="margin-top:16px">
            {{ vehicle.status === 'sold' ? t('vehicle.sold') : t('vehicle.booked') }} — {{ t('catalogue.subtitle') }}
          </p>

          <h3 style="margin-top:26px">{{ t('vehicle.description') }}</h3>
          <p>{{ localizedDescription || t('common.error') }}</p>
        </div>
      </div>

      <!-- Specs -->
      <section style="margin-top:36px">
        <h2>{{ t('vehicle.specs') }}</h2>
        <div class="card" style="padding:6px 20px">
          <table class="spec-table">
            <tbody>
              <tr v-for="s in specs" :key="s.label">
                <td>{{ s.label }}</td>
                <td style="font-weight:600">{{ s.value }}</td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>

      <!-- Related -->
      <section v-if="related.length" style="margin-top:40px">
        <h2>{{ t('vehicle.related') }}</h2>
        <div class="vehicles-grid" style="grid-template-columns:repeat(3,1fr)">
          <VehicleCard
            v-for="v in related"
            :key="v.id"
            :vehicle="v"
            :is-favorite="isFavorite(v.id)"
            @toggle-favorite="toggle"
          />
        </div>
      </section>
    </template>
  </div>
</template>
