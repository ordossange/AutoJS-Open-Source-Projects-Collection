<template>
  <div class="action-dropdown" ref="root">
    <button class="action-trigger" @click.stop="open = !open">
      {{ triggerLabel }} <span class="caret">▾</span>
    </button>
    <div v-if="open" class="dropdown-menu" @click.stop>
      <template v-for="group in groups" :key="group.label">
        <div v-if="group.label" class="dropdown-group-label">{{ group.label }}</div>
        <button
          v-for="item in group.items"
          :key="item.label"
          class="dropdown-item"
          :class="{ danger: item.danger }"
          @click="run(item)"
        >
          {{ item.label }}
        </button>
      </template>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'

defineProps({
  groups: { type: Array, default: () => [] },
  triggerLabel: { type: String, default: 'Actions' },
})

const open = ref(false)
const root = ref(null)

function run(item) {
  open.value = false
  item.action()
}

function onClickOutside(e) {
  if (root.value && !root.value.contains(e.target)) open.value = false
}

onMounted(() => document.addEventListener('click', onClickOutside))
onUnmounted(() => document.removeEventListener('click', onClickOutside))
</script>
