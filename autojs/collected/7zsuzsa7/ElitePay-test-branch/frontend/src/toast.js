import { ref } from 'vue'

const toasts = ref([])
let seq = 0

const DEFAULT_DURATION = { success: 3500, info: 3500, warning: 10000, error: 10000 }

export function useToast() {
  function toast(message, type = 'success', duration) {
    const ms = duration ?? DEFAULT_DURATION[type] ?? 3500
    const id = ++seq
    const timer = setTimeout(() => dismiss(id), ms)
    toasts.value.push({ id, message, type, timer, duration: ms })
  }

  function dismiss(id) {
    const i = toasts.value.findIndex(t => t.id === id)
    if (i !== -1) {
      clearTimeout(toasts.value[i].timer)
      toasts.value.splice(i, 1)
    }
  }

  function pause(id) {
    const t = toasts.value.find(t => t.id === id)
    if (t) { clearTimeout(t.timer); t.timer = null }
  }

  function resume(id) {
    const t = toasts.value.find(t => t.id === id)
    if (t && !t.timer) t.timer = setTimeout(() => dismiss(id), t.duration)
  }

  return { toasts, toast, dismiss, pause, resume }
}
