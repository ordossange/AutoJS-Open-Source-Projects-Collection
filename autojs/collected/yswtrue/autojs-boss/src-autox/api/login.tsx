
import { API_BASE_URL } from '../const'
// eslint-disable-next-line perfectionist/sort-imports, ts/no-require-imports
const axios = require('axios')

export async function login(username: string, password: string) {
  try {
    console.log(`Logging in with username: ${username}, password: ${'*'.repeat(password.length)}`)
    const response = await axios.post(`${API_BASE_URL}/api/v1/login`, {
      username,
      password,
    }, { headers: { 'Content-Type': 'application/json' } })
    console.log('Login response:', response.statusText)
    return response.data
  }
  catch (error) {
    console.error('Login failed:', error)
    return {
      ok: false,
      msg: '登录失败，请检查网络或稍后重试',
    }
  }
}
