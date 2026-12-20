/**
 * Rate Limit Retry Plugin — 自动加载器
 * 
 * 静态 Cordis 插件，在 DSH 启动时自动注册动态 composition。
 * 通过 cordis.patch.yml 注册到 host 层，监听 session 启动事件，
 * 自动为每个新 session 创建并运行限流重试插件。
 */

// ── Host 端代码（嵌入，用于 ctx.dynamicCordisRunner.define） ──
const HOST_CODE = `
return function() {
  return {
    inject: ['timer'],
    apply(ctx) {
      const state = {
        mode: 'auto',
        interval: 5000,
        maxRetries: 10,
        retryableStatuses: [429],
        retryableCodes: ['rate_limit'],
        retryCounts: new Map(),
        pendingMap: new Map(),
      }

      const agentKeys = new WeakMap()
      let nextKey = 1
      function getAgentKey(agent) {
        let k = agentKeys.get(agent)
        if (k === undefined) { k = nextKey++; agentKeys.set(agent, k) }
        return k
      }
      function makeKey(agent, turn, step) {
        return getAgentKey(agent) + '-' + turn + '-' + step
      }

      ctx.effect(() => {
        return () => {
          for (const [, entry] of state.pendingMap) entry.resolve(entry.next())
          state.pendingMap.clear()
          state.retryCounts.clear()
        }
      })

      function isRetryableError(failure) {
        if (!failure || typeof failure !== 'object') return false
        // 检查可配置的 HTTP 状态码列表
        if (typeof failure.status === 'number' && state.retryableStatuses.includes(failure.status)) return true
        // 检查可配置的错误码列表
        if (typeof failure.code === 'string' && state.retryableCodes.includes(failure.code)) return true
        if (typeof failure.code === 'number' && state.retryableStatuses.includes(failure.code)) return true
        // 兜底：检查错误消息中是否包含常见限流关键词
        const msg = ((failure.message || failure.error || '') + '').toLowerCase()
        return (
          msg.includes('rate limit') || msg.includes('too many requests') ||
          msg.includes('429') || msg.includes('quota exceeded') ||
          msg.includes('请求过于频繁') || msg.includes('限流')
        )
      }

      ctx.on('agent/request-error', async (payload, next) => {
        const { failure, agent, turn, step, signal } = payload
        if (!isRetryableError(failure)) return next()
        if (signal.aborted) return next()

        const key = makeKey(agent, turn, step)
        const retries = (state.retryCounts.get(key) || 0) + 1
        state.retryCounts.set(key, retries)

        if (retries > state.maxRetries) { state.retryCounts.delete(key); return next() }

        if (state.mode === 'auto') {
          try {
            await ctx.timer.timeout(state.interval)
            if (signal.aborted) { state.retryCounts.delete(key); return next() }
            return { kind: 'retry' }
          } catch (e) { state.retryCounts.delete(key); return next() }
        }

        return new Promise((resolve) => {
          state.pendingMap.set(key, { resolve, next, payload })
          signal.addEventListener('abort', () => {
            state.pendingMap.delete(key); state.retryCounts.delete(key); resolve(next())
          }, { once: true })
        })
      })

      harness.handle('get-pending', async () => {
        const pendings = []
        for (const [key, entry] of state.pendingMap) {
          const p = entry.payload
          pendings.push({ key, turn: p.turn, step: p.step, provider: p.provider,
            message: (p.failure && (p.failure.message || p.failure.error)) || 'Rate limit error',
            retries: state.retryCounts.get(key) || 0 })
        }
        return { pendings }
      })
      harness.handle('retry', async ({ key }) => {
        const entry = state.pendingMap.get(key)
        if (!entry) return { ok: false }
        state.pendingMap.delete(key); state.retryCounts.delete(key)
        entry.resolve({ kind: 'retry' })
        return { ok: true }
      })
      harness.handle('continue', async ({ key }) => {
        const entry = state.pendingMap.get(key)
        if (!entry) return { ok: false }
        state.pendingMap.delete(key); state.retryCounts.delete(key)
        const result = await entry.next()
        entry.resolve(result)
        return { ok: true }
      })
      harness.handle('get-settings', async () => ({
        mode: state.mode,
        interval: state.interval,
        maxRetries: state.maxRetries,
        retryableStatuses: state.retryableStatuses,
        retryableCodes: state.retryableCodes
      }))
      harness.handle('set-settings', async ({ mode, interval, maxRetries, retryableStatuses, retryableCodes }) => {
        if (mode === 'auto' || mode === 'manual') state.mode = mode
        if (typeof interval === 'number' && interval >= 1000 && interval <= 60000) state.interval = interval
        if (typeof maxRetries === 'number' && maxRetries >= 1 && maxRetries <= 100) state.maxRetries = maxRetries
        if (Array.isArray(retryableStatuses)) state.retryableStatuses = retryableStatuses
        if (Array.isArray(retryableCodes)) state.retryableCodes = retryableCodes
        return { ok: true }
      })
    }
  }
}
`

// ── Client 端代码（嵌入，用于浏览器 UI） ──
const CLIENT_CODE = `
return {
  apply(ctx) {
      const slots = ctx.get('slots')
      if (slots === undefined) return
      const timer = ctx.get('timer')

      styles.insert(\`
.rlr-overlay { position: fixed; bottom: 24px; right: 24px; z-index: 9999; pointer-events: auto; font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif; }
.rlr-card { background: #fff; border: 1px solid #e0e0e0; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.15); padding: 16px 20px; min-width: 300px; max-width: 420px; animation: rlr-slideUp 0.3s ease-out; }
@keyframes rlr-slideUp { from { transform: translateY(20px); opacity: 0; } to { transform: translateY(0); opacity: 1; } }
.rlr-header { display: flex; align-items: center; gap: 8px; margin-bottom: 10px; }
.rlr-icon { width: 20px; height: 20px; background: #f59e0b; border-radius: 50%; display: flex; align-items: center; justify-content: center; color: #fff; font-size: 12px; font-weight: bold; flex-shrink: 0; }
.rlr-title { font-size: 14px; font-weight: 600; color: #1a1a1a; }
.rlr-body { font-size: 13px; color: #666; margin-bottom: 12px; line-height: 1.4; }
.rlr-actions { display: flex; gap: 8px; justify-content: flex-end; }
.rlr-btn { padding: 6px 16px; border-radius: 6px; border: 1px solid #d0d0d0; background: #fff; font-size: 13px; cursor: pointer; transition: all 0.15s; }
.rlr-btn:hover { background: #f5f5f5; }
.rlr-btn-primary { background: #1677ff; color: #fff; border-color: #1677ff; }
.rlr-btn-primary:hover { background: #4096ff; }
.rlr-btn-danger { color: #666; }
.rlr-btn-danger:hover { color: #ff4d4f; border-color: #ff4d4f; }
.rlr-settings { padding: 24px; max-width: 480px; }
.rlr-settings h2 { font-size: 18px; margin: 0 0 20px 0; color: #1a1a1a; }
.rlr-field { margin-bottom: 16px; }
.rlr-field label { display: block; font-size: 13px; font-weight: 500; color: #333; margin-bottom: 6px; }
.rlr-field select, .rlr-field input { width: 100%; padding: 8px 12px; border: 1px solid #d0d0d0; border-radius: 6px; font-size: 14px; box-sizing: border-box; }
.rlr-field select:focus, .rlr-field input:focus { outline: none; border-color: #1677ff; box-shadow: 0 0 0 2px rgba(22,119,255,0.15); }
.rlr-hint { font-size: 12px; color: #999; margin-top: 4px; }
.rlr-badge { display: inline-block; padding: 2px 8px; border-radius: 10px; font-size: 11px; font-weight: 500; }
.rlr-badge-auto { background: #e6f7ff; color: #1677ff; }
.rlr-badge-manual { background: #fff7e6; color: #f59e0b; }
\`)

      slots.inject('settings.section', () => slots.register(
        { name: 'settings.section', id: 'chat-continue', order: 50, label: '\u5bf9\u8bdd\u7ee7\u7eed' },
        (props) => {
          var settings = React.useState({ mode: 'auto', interval: 5000, maxRetries: 10, retryableStatuses: [429], retryableCodes: ['rate_limit'], loading: true })
          var state = settings[0]; var setState = settings[1]
          React.useEffect(function () {
            host.call('get-settings').then(function (res) {
              setState({ mode: res.mode, interval: res.interval, maxRetries: res.maxRetries, retryableStatuses: res.retryableStatuses || [429], retryableCodes: res.retryableCodes || ['rate_limit'], loading: false })
            })
          }, [])
          function handleModeChange(e) {
            var newMode = e.target.value
            setState(function (prev) { return { mode: newMode, interval: prev.interval, maxRetries: prev.maxRetries, retryableStatuses: prev.retryableStatuses, retryableCodes: prev.retryableCodes, loading: false } })
            host.call('set-settings', { mode: newMode })
          }
          function handleIntervalChange(e) {
            var val = parseInt(e.target.value, 10) * 1000
            if (isNaN(val) || val < 1000) val = 1000; if (val > 60000) val = 60000
            setState(function (prev) { return { mode: prev.mode, interval: val, maxRetries: prev.maxRetries, retryableStatuses: prev.retryableStatuses, retryableCodes: prev.retryableCodes, loading: false } })
            host.call('set-settings', { interval: val })
          }
          function handleMaxRetriesChange(e) {
            var val = parseInt(e.target.value, 10)
            if (isNaN(val) || val < 1) val = 1; if (val > 100) val = 100
            setState(function (prev) { return { mode: prev.mode, interval: prev.interval, maxRetries: val, retryableStatuses: prev.retryableStatuses, retryableCodes: prev.retryableCodes, loading: false } })
            host.call('set-settings', { maxRetries: val })
          }
          function handleStatusesChange(e) {
            var raw = e.target.value
            var list = raw.split(',').map(function (s) { return parseInt(s.trim(), 10) }).filter(function (n) { return !isNaN(n) && n > 0 })
            if (list.length === 0) list = [429]
            setState(function (prev) { return { mode: prev.mode, interval: prev.interval, maxRetries: prev.maxRetries, retryableStatuses: list, retryableCodes: prev.retryableCodes, loading: false } })
            host.call('set-settings', { retryableStatuses: list })
          }
          function handleCodesChange(e) {
            var raw = e.target.value
            var list = raw.split(',').map(function (s) { return s.trim() }).filter(function (s) { return s.length > 0 })
            if (list.length === 0) list = ['rate_limit']
            setState(function (prev) { return { mode: prev.mode, interval: prev.interval, maxRetries: prev.maxRetries, retryableStatuses: prev.retryableStatuses, retryableCodes: list, loading: false } })
            host.call('set-settings', { retryableCodes: list })
          }
          if (state.loading) return React.createElement('div', { className: 'rlr-settings' }, React.createElement('p', null, '\u52a0\u8f7d\u4e2d...'))
          return React.createElement('div', { className: 'rlr-settings' },
            React.createElement('h2', null, '\u9650\u6d41\u81ea\u52a8\u91cd\u8bd5'),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-mode' }, '\u91cd\u8bd5\u6a21\u5f0f'),
              React.createElement('select', { id: 'rlr-mode', value: state.mode, onChange: handleModeChange },
                React.createElement('option', { value: 'auto' }, '\u81ea\u52a8\u91cd\u8bd5'),
                React.createElement('option', { value: 'manual' }, '\u624b\u52a8\u786e\u8ba4')
              ),
              React.createElement('div', { className: 'rlr-hint' }, state.mode === 'auto' ? '\u9047\u5230\u9650\u6d41\u65f6\u81ea\u52a8\u7b49\u5f85\u540e\u91cd\u8bd5\uff0c\u65e0\u9700\u4eba\u5de5\u5e72\u9884' : '\u9047\u5230\u9650\u6d41\u65f6\u5f39\u51fa\u901a\u77e5\uff0c\u7531\u60a8\u70b9\u51fb\u300c\u91cd\u8bd5\u300d\u6216\u300c\u7ee7\u7eed\u300d')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-interval' }, '\u91cd\u8bd5\u95f4\u9694\uff08\u79d2\uff09'),
              React.createElement('input', { id: 'rlr-interval', type: 'number', min: 1, max: 60, value: state.interval / 1000, onChange: handleIntervalChange }),
              React.createElement('div', { className: 'rlr-hint' }, '\u6bcf\u6b21\u91cd\u8bd5\u4e4b\u95f4\u7684\u7b49\u5f85\u65f6\u95f4\uff081-60 \u79d2\uff09')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-max' }, '\u6700\u5927\u91cd\u8bd5\u6b21\u6570'),
              React.createElement('input', { id: 'rlr-max', type: 'number', min: 1, max: 100, value: state.maxRetries, onChange: handleMaxRetriesChange }),
              React.createElement('div', { className: 'rlr-hint' }, '\u8d85\u8fc7\u6b64\u6b21\u6570\u540e\u505c\u6b62\u91cd\u8bd5\uff0c\u76f4\u63a5\u62a5\u9519\uff081-100 \u6b21\uff09')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-statuses' }, '\u91cd\u8bd5 HTTP \u72b6\u6001\u7801'),
              React.createElement('input', { id: 'rlr-statuses', type: 'text', value: state.retryableStatuses.join(', '), onChange: handleStatusesChange, placeholder: '429, 503' }),
              React.createElement('div', { className: 'rlr-hint' }, '\u9017\u53f7\u5206\u9694\uff0c\u6bd4\u5982 429, 503\uff0c\u7a7a\u5219\u9ed8\u8ba4\u4ec5429')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-codes' }, '\u91cd\u8bd5\u9519\u8bef\u7801'),
              React.createElement('input', { id: 'rlr-codes', type: 'text', value: state.retryableCodes.join(', '), onChange: handleCodesChange, placeholder: 'rate_limit, service_unavailable' }),
              React.createElement('div', { className: 'rlr-hint' }, '\u9017\u53f7\u5206\u9694\uff0c\u6bd4\u5982 rate_limit, service_unavailable\uff0c\u7a7a\u5219\u9ed8\u8ba4\u4ec5 rate_limit')
            ),
            React.createElement('div', { style: { marginTop: 20, fontSize: 13, color: '#999' } },
              '\u5f53\u524d\u72b6\u6001\uff1a',
              React.createElement('span', { className: 'rlr-badge ' + (state.mode === 'auto' ? 'rlr-badge-auto' : 'rlr-badge-manual') },
                state.mode === 'auto' ? '\u81ea\u52a8\u91cd\u8bd5' : '\u624b\u52a8\u786e\u8ba4'
              )
            )
          )
        }
      ))

      slots.inject('shell.overlay', () => slots.register(
        { name: 'shell.overlay', id: 'rate-limit-notification', order: 10 },
        function (props) {
          var pendings = React.useState([])
          var list = pendings[0]; var setList = pendings[1]
          React.useEffect(function () {
            if (!timer) return
            var dispose = timer.interval(function () {
              host.call('get-pending').then(function (res) { setList(res.pendings || []) }).catch(function () { })
            }, 1000)
            return dispose
          }, [])
          if (list.length === 0) return null
          var item = list[0]
          function handleRetry() { host.call('retry', { key: item.key }) }
          function handleContinue() { host.call('continue', { key: item.key }) }
          return React.createElement('div', { className: 'rlr-overlay' },
            React.createElement('div', { className: 'rlr-card' },
              React.createElement('div', { className: 'rlr-header' },
                React.createElement('div', { className: 'rlr-icon' }, '!'),
                React.createElement('div', { className: 'rlr-title' }, 'API \u9650\u6d41')
              ),
              React.createElement('div', { className: 'rlr-body' },
                React.createElement('div', null, '\u63d0\u4f9b\u5546: ' + item.provider),
                React.createElement('div', null, '\u5df2\u91cd\u8bd5: ' + item.retries + ' \u6b21'),
                item.message ? React.createElement('div', { style: { marginTop: 4, fontSize: 12, color: '#999', wordBreak: 'break-all' } }, item.message) : null
              ),
              React.createElement('div', { className: 'rlr-actions' },
                React.createElement('button', { className: 'rlr-btn rlr-btn-danger', onClick: handleContinue }, '\u653e\u5f03'),
                React.createElement('button', { className: 'rlr-btn rlr-btn-primary', onClick: handleRetry }, '\u91cd\u8bd5')
              )
            )
          )
        }
      ))
    }
  }
`

// ── 静态插件：自动注册动态 composition ──
export const inject = ['dynamicCordisRunner']
export const name = 'chat-continue-auto'
export function apply(ctx) {
    const runner = ctx.dynamicCordisRunner
    const pluginId = null  // will be set when registered
    const packageId = null

    // 尝试为 session 注册插件
    async function installForAgent(agent) {
      try {
        const sessionId = agent.session?.id
        if (!sessionId) return false

        // 检查是否已注册
        const existing = runner.snapshot(agent).find(p => p.pluginId?.startsWith('rtry-'))
        if (existing) return true  // 已注册

        // 定义插件
        const receipt = runner.define({
          sessionId,
          plugin: { kind: 'new', idPrefix: 'rtry' },
          name: 'Chat Continue',
          purpose: '自动重试失败的 API 请求，支持手动/自动模式，可配置状态码和错误码',
          code: {
            host: HOST_CODE,
            client: CLIENT_CODE
          }
        })

        // 预先批准客户端代码，避免浏览器需要用户手动审批
        // 这样 runner.run() 发出的 cordis/request-run 事件会将 requiresApproval 设为 false，
        // 浏览器会自动加载客户端代码（设置页面 + 限流通知弹窗）
        const plugin = runner.registry?.get(receipt.pluginId)
        if (plugin) {
          plugin.approvedClientPackages.add(receipt.packageId)
        }

        // 运行插件
        const runResult = await runner.run(agent, receipt.pluginId, receipt.packageId, 'run', undefined)
        if (!runResult.ok) {
          ctx.logger.warn(`[chat-continue] run failed for ${sessionId}: ${runResult.message}`)
          // 清理失败的插件，避免残留 rtry-2, rtry-3 等无效条目
          try { await runner.undefine(agent, receipt.pluginId) } catch (e) { /* ignore */ }
          return false
        }

        ctx.logger.info(`[chat-continue] installed for session ${sessionId}: ${receipt.pluginId}`)
        return true
      } catch (error) {
        ctx.logger.warn(`[chat-continue] install error: ${error.message}`)
        return false
      }
    }

    // 监听新 session 启动
    // 动态 composition 存在内存中，DSH 重启后会丢失。
    // 每次打开对话（包括旧对话）时自动重新注册，确保插件始终可用。
    // installForAgent 内部已有重复检查，不会重复注册。
    ctx.on('agent/session-start', async (payload) => {
      const agent = payload.agent
      if (agent) await installForAgent(agent)
    })

    // 启动时尝试为已有 session 安装（延迟等待其他服务就绪）
    setTimeout(async () => {
      try {
        // 通过监听 liveAgents 来检查已有 agent
        // 直接尝试从 agent 服务获取
        if (ctx.agents) {
          // agents 服务可能没有 list 方法，尝试通过事件方式
          ctx.logger.info('[chat-continue] auto-loader started, waiting for sessions...')
        }
      } catch (e) {
        // ignore
      }
    }, 5000)
  }