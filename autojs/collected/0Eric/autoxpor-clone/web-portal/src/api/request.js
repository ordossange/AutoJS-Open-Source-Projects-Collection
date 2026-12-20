import axios from 'axios'

const TOKEN_KEY = 'autoxpor_access_token'
const REFRESH_KEY = 'autoxpor_refresh_token'

export function readTokens() {
  return {
    accessToken: localStorage.getItem(TOKEN_KEY) || '',
    refreshToken: localStorage.getItem(REFRESH_KEY) || ''
  }
}

export function writeTokens(accessToken, refreshToken) {
  localStorage.setItem(TOKEN_KEY, accessToken)
  localStorage.setItem(REFRESH_KEY, refreshToken)
}

export function clearTokens() {
  localStorage.removeItem(TOKEN_KEY)
  localStorage.removeItem(REFRESH_KEY)
}

// Axios instance rooted at the API prefix. Vite proxies /api to the backend.
const request = axios.create({
  baseURL: '/api/v1',
  timeout: 15000
})

request.interceptors.request.use((config) => {
  const { accessToken } = readTokens()
  if (accessToken) {
    config.headers.Authorization = `Bearer ${accessToken}`
  }
  return config
})

let refreshing = null

// Unwrap { code, message, data }; auto-refresh once on 401.
request.interceptors.response.use(
  (response) => {
    const body = response.data
    if (body && typeof body.code !== 'undefined' && body.code !== 0) {
      const err = new Error(body.message || 'Request failed')
      err.code = body.code
      return Promise.reject(err)
    }
    return body && typeof body.code !== 'undefined' ? body.data : body
  },
  async (error) => {
    const original = error.config
    const status = error.response ? error.response.status : 0
    const { refreshToken } = readTokens()
    if (status === 401 && !original._retried && refreshToken) {
      original._retried = true
      try {
        refreshing = refreshing || axios.post('/api/v1/auth/refresh', { refreshToken })
        const res = await refreshing
        refreshing = null
        const data = res.data && res.data.data
        writeTokens(data.accessToken, data.refreshToken)
        original.headers.Authorization = `Bearer ${data.accessToken}`
        return request(original)
      } catch (e) {
        refreshing = null
        clearTokens()
        if (!window.location.pathname.startsWith('/login')) {
          window.location.href = `/login?redirect=${encodeURIComponent(window.location.pathname + window.location.search)}`
        }
        return Promise.reject(e)
      }
    }
    const message =
      (error.response && error.response.data && error.response.data.message) ||
      (status === 401 ? 'Please sign in' : 'Network error, please retry')
    return Promise.reject(new Error(message))
  }
)

export default request
