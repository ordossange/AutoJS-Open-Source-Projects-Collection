import { ref, watch } from 'vue'
import { useRouter } from 'vue-router'
import { useAuth } from '../stores/auth'
import { fetchMyFavoriteIds, addFavorite, removeFavorite } from '../api'

const ids = ref([])
const loadedForUser = ref('')

/**
 * Shared favorites state. Loads the current customer's favorite vehicle ids once
 * per login session; toggling requires authentication and talks to the API.
 */
export function useFavorites() {
  const auth = useAuth()
  const router = useRouter()

  async function ensureLoaded() {
    if (!auth.isLoggedIn()) {
      ids.value = []
      loadedForUser.value = ''
      return
    }
    const key = auth.state.user ? String(auth.state.user.id) : 'token-only'
    if (loadedForUser.value !== key) {
      try {
        ids.value = (await fetchMyFavoriteIds()) || []
        loadedForUser.value = key
      } catch (e) {
        ids.value = []
        loadedForUser.value = key
      }
    }
  }

  // Reload when the user becomes known (e.g. after /auth/me resolves).
  watch(
    () => (auth.state.user ? auth.state.user.id : null),
    () => {
      ensureLoaded()
    },
    { immediate: false }
  )

  // Fire-and-forget initial load (no-op when already loaded for this user).
  ensureLoaded()

  function isFavorite(vehicleId) {
    return ids.value.includes(vehicleId)
  }

  async function toggle(vehicle) {
    if (!auth.isLoggedIn()) {
      router.push({ name: 'login', query: { redirect: router.currentRoute.value.fullPath } })
      return
    }
    await ensureLoaded()
    const exists = isFavorite(vehicle.id)
    try {
      if (exists) {
        await removeFavorite(vehicle.id)
        ids.value = ids.value.filter((x) => x !== vehicle.id)
      } else {
        await addFavorite(vehicle.id)
        if (!isFavorite(vehicle.id)) ids.value.push(vehicle.id)
      }
    } catch (e) {
      // failures are surfaced by the request layer; keep UI consistent
    }
  }

  return { ids, isFavorite, toggle, ensureLoaded }
}
