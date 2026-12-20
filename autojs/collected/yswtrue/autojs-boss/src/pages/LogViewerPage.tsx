import * as F7 from 'framework7-react'
import { useEffect, useState } from 'react'
import { invokeFn } from '../utils/bridge'

export default function LogViewerPage() {
  const [logs, setLogs] = useState<string[]>([])
  const [autoScroll, setAutoScroll] = useState(true)

  useEffect(() => {
    // @ts-expect-error attach to window for Auto.js callback
    window.__appendLogsFromAJ = (items: string[]) => {
      setLogs((prev) => {
        const next = prev.concat(items)
        return next.slice(-1000)
      })
      return true
    }
  }, [])

  const fetchInitial = async () => {
    const initial = await invokeFn<string[]>('get_log_buffer')
    setLogs(initial || [])
  }

  useEffect(() => {
    fetchInitial()
  }, [])

  const clearLogs = async () => {
    await invokeFn('clear_log_buffer')
    setLogs([])
  }

  const openSystemConsole = () => invokeFn('show_log_window')
  const openSettings = () => invokeFn('show_settings_window')

  useEffect(() => {
    if (!autoScroll)
      return
    const el = document.getElementById('log-scroll')
    if (!el)
      return
    el.scrollTop = el.scrollHeight
  }, [logs, autoScroll])

  return (
    <F7.Page name="logs">
      <F7.Navbar title="日志查看器">
        <F7.Link slot="right" onClick={openSettings}>设置</F7.Link>
      </F7.Navbar>
      <F7.Block strong>
        <div style={{ display: 'flex', gap: 8 }}>
          <F7.Button small onClick={fetchInitial}>刷新</F7.Button>
          <F7.Button small onClick={clearLogs} color="red">清空</F7.Button>
          <F7.Button small onClick={openSystemConsole}>系统控制台</F7.Button>
          <F7.Button small onClick={() => setAutoScroll(v => !v)}>{autoScroll ? '自动滚动: 开' : '自动滚动: 关'}</F7.Button>
        </div>
      </F7.Block>
      <F7.Block strong style={{ height: '60vh', overflow: 'auto' }} id="log-scroll">
        <pre style={{ margin: 0, whiteSpace: 'pre-wrap' }}>{logs.join('\n')}</pre>
      </F7.Block>
    </F7.Page>
  )
}
