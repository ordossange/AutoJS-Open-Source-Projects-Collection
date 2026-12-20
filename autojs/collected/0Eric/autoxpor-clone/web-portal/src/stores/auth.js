import { reactive } from 'vue'
import { fetchMe } from '../api'
import { readTokens, writeTokens, clearTokens } from '../api/request'

const { accessToken, refreshToken } = readTokens()

const state = reactive({
  accessToken,
  refreshToken,
  user: null
})

export function useAuth() {
  return {
    state,
    isLoggedIn() {
      return !!state.accessToken
    },
    setTokens(access, refresh) {
      state.accessToken = access
      state.refreshToken = refresh
      writeTokens(access, refresh)
    },
    setUser(user) {
      state.user = user
    },
    async loadMe() {
      if (!state.accessToken) return null
      try {
        const user = await fetchMe()
        state.user = user
        return user
      } catch (e) {
        return null
      }
    },
    async refreshUser() {
      await this.loadMe()
    },
    clear() {
      state.accessToken = ''
      state.refreshToken = ''
      state.user = null
      clearTokens()
    }
  }
}
