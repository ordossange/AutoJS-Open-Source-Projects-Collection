<template>
  <teleport to="body">
    <div class="toast-container">
      <transition-group name="toast">
        <div
          v-for="t in toasts"
          :key="t.id"
          class="toast"
          :class="t.type"
          style="cursor:pointer;user-select:text"
          @click="onToastClick(t.id)"
          @mouseenter="pause(t.id)"
          @mouseleave="resume(t.id)"
        >
          {{ t.message }}
        </div>
      </transition-group>
    </div>
  </teleport>
</template>

<script setup>
import { useToast } from '../toast'
const { toasts, dismiss, pause, resume } = useToast()
function onToastClick(id) {
  if (window.getSelection()?.toString()) return
  dismiss(id)
}
</script>
