<template>
  <div v-if="data" class="json-result-panel">
    <button class="json-toggle" @click="open = !open">
      {{ open ? '▾' : '▸' }} Debug Result
    </button>
    <pre v-if="open">{{ formatted }}</pre>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const props = defineProps({ data: [Object, String] })
const open = ref(false)
const formatted = computed(() => {
  if (!props.data) return ''
  if (typeof props.data === 'string') return props.data
  return JSON.stringify(props.data, null, 2)
})
</script>
