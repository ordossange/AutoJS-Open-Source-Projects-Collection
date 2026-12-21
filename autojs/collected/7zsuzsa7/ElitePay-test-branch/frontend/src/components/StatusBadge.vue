<template>
  <span class="status" :data-status="status">{{ label }}</span>
</template>

<script setup>
import { computed } from 'vue'
import { useI18n } from 'vue-i18n'

const props = defineProps({ status: String })
const { t, te } = useI18n()

const label = computed(() => {
  if (!props.status) return '—'
  const key = `status.${props.status}`
  return te(key) ? t(key) : props.status
})
</script>
