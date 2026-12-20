<script setup>
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { formatAed, formatUsdApprox, formatMileage } from '../utils/format'

const props = defineProps({
  vehicle: { type: Object, required: true },
  isFavorite: { type: Boolean, default: false }
})
const emit = defineEmits(['toggle-favorite'])

const { t } = useI18n()
const router = useRouter()

const mainImage = (v) => (v.images && v.images.length ? v.images[0] : null)

function isSold(v) {
  return v.status === 'sold'
}
function isBooked(v) {
  return v.status === 'reserved'
}
</script>

<template>
  <article class="card vehicle-card">
    <div class="vehicle-media">
      <img
        :src="mainImage(vehicle) || 'https://picsum.photos/seed/car-placeholder/900/600'"
        :alt="`${vehicle.year} ${vehicle.make} ${vehicle.model}`"
        loading="lazy"
      />
      <span v-if="vehicle.isFeatured" class="chip chip-featured" style="position:absolute;top:10px;left:10px;z-index:3">
        ★ {{ t('featured.title') }}
      </span>
      <div v-if="isSold(vehicle)" class="sold-overlay"><span>{{ t('vehicle.sold') }}</span></div>
      <div v-else-if="isBooked(vehicle)" class="booked-overlay"><span>{{ t('vehicle.booked') }}</span></div>
    </div>
    <div class="vehicle-body">
      <div style="display:flex;justify-content:space-between;align-items:center">
        <div class="vehicle-title">{{ vehicle.year }} {{ vehicle.make }} {{ vehicle.model }}</div>
        <button
          type="button"
          class="favorite-btn"
          :title="t('vehicle.favoriteAdd')"
          @click="emit('toggle-favorite', vehicle)"
        >
          {{ isFavorite ? '❤️' : '🤍' }}
        </button>
      </div>
      <div class="vehicle-specs">
        <span>{{ formatMileage(vehicle.mileage) }}</span>
        <span>{{ vehicle.fuelType }}</span>
        <span>{{ vehicle.transmission }}</span>
      </div>
      <div class="vehicle-price">
        {{ formatAed(vehicle.priceAed) }}
        <small>{{ formatUsdApprox(vehicle.priceAed) }}</small>
      </div>
      <div class="vehicle-actions">
        <button class="btn btn-dark btn-sm" type="button" @click="router.push(`/vehicle/${vehicle.id}`)">
          {{ t('catalogue.viewDetails') }}
        </button>
      </div>
    </div>
  </article>
</template>
