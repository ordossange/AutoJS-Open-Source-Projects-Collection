import CloneDeep from 'lodash.clonedeep'
import { AutojsWebRuntime } from '../src-runtime/runtime-autojs'
import { login } from './api/login'
import { clearLogBuffer, getLogBuffer, initLogForwarder } from './utils/log-forwarder'
import { SQLiteUtil } from './utils/sqlite-util'
// import { JianGuoYunUtil } from './utils/jian-guo-yun-util'
// import { SQLiteUtil } from './utils/sqlite-util'
// import { get_date_now, get_date_now_2 } from './utils/util'

// autojs-todo-web-ip 与 autojs-todo-web-type 是标志位，
// 无需修改，编译时会根据环境替换为 正确的地址 和 类型
const g_web_url = 'autojs-todo-web-url'
const g_web_type: any = 'autojs-todo-web-type'
const sqlite = new SQLiteUtil('sqlite.db')

// 如果 原生 ui 中没有用到 webview 就不需要这个类了
const web_runtime = new AutojsWebRuntime()
web_runtime.init_web_view_ui(g_web_url, g_web_type)

// 打开 aj 自带的日志界面
web_runtime.on('show_log_window', () => {
  app.startActivity('console')
})

// 打开 aj 自带的设置界面1
web_runtime.on('show_settings_window', () => {
  app.startActivity('settings')
})

// 初始化日志转发（包装 console 并把日志推给 Web）
initLogForwarder(web_runtime, { bufferLimit: 1000, flushIntervalMs: 300, chunkSize: 100 })

// 提供给 Web 的接口
web_runtime.on('get_log_buffer', () => {
  return getLogBuffer()
})

web_runtime.on('clear_log_buffer', () => {
  return clearLogBuffer()
})

web_runtime.on('login', async (data: { username: string, password: string }) => {
  const { username, password } = data
  const result = await login(username, password)
  console.log('login', result)
  if (result.ok) {
  }
  return result
})
