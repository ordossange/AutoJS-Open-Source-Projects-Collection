import axios from 'axios'

// Create axios instance with default config
const apiClient = axios.create({
  baseURL: process.env.NEXT_PUBLIC_API_URL || 'https://jsonplaceholder.typicode.com',
  timeout: 30000,
  headers: {
    'Content-Type': 'application/json',
  },
})

// Request interceptor - Add token to headers
apiClient.interceptors.request.use(
  (config) => {
    // Get token from localStorage (client-side only)
    if (typeof window !== 'undefined') {
      const authData = localStorage.getItem('autox-auth-user')
      if (authData) {
        try {
          const user = JSON.parse(authData)
          // If you have a token field, use it. Otherwise, you can use user.id or any identifier
          // For demo purposes, we'll set a Bearer token if available
          if (user.token) {
            config.headers.Authorization = `Bearer ${user.token}`
          }
        } catch {
          // Invalid auth data, ignore
        }
      }
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// Response interceptor - Handle errors globally
apiClient.interceptors.response.use(
  (response) => {
    return response
  },
  (error) => {
    // Handle specific error codes
    if (error.response) {
      switch (error.response.status) {
        case 401:
          // Unauthorized - clear auth and redirect to login
          if (typeof window !== 'undefined') {
            localStorage.removeItem('autox-auth-user')
            window.location.href = '/login'
          }
          break
        case 403:
          // Forbidden
          console.error('Access forbidden')
          break
        case 500:
          // Server error
          console.error('Server error')
          break
      }
    }
    return Promise.reject(error)
  }
)

export default apiClient
