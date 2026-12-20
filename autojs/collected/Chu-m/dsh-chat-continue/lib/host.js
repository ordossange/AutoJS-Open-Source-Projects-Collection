/**
 * Rate Limit Retry Plugin — Host 端代码
 * 
 * 用于 cordis_define 工具的 code 字段。
 * 功能：拦截 agent/request-error 事件，检测限流错误并自动重试或提示手动确认。
 */

function() {
  return {
    inject: ['timer'],
    apply(ctx) {
      // ── 状态 ──
      const state = {
        mode: 'auto',       // 'auto' | 'manual'
        interval: 5000,     // ms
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
        if (k === undefined) {
          k = nextKey++
          agentKeys.set(agent, k)
        }
        return k
      }

      function makeKey(agent, turn, step) {
        return getAgentKey(agent) + '-' + turn + '-' + step
      }

      ctx.effect(() => {
        return () => {
          for (const [, entry] of state.pendingMap) {
            entry.resolve(entry.next())
          }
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

        if (retries > state.maxRetries) {
          state.retryCounts.delete(key)
          return next()
        }

        if (state.mode === 'auto') {
          try {
            await ctx.timer.timeout(state.interval)
            if (signal.aborted) {
              state.retryCounts.delete(key)
              return next()
            }
            return { kind: 'retry' }
          } catch (e) {
            state.retryCounts.delete(key)
            return next()
          }
        }

        return new Promise((resolve) => {
          state.pendingMap.set(key, { resolve, next, payload })
          signal.addEventListener('abort', () => {
            state.pendingMap.delete(key)
            state.retryCounts.delete(key)
            resolve(next())
          }, { once: true })
        })
      })

      harness.handle('get-pending', async () => {
        const pendings = []
        for (const [key, entry] of state.pendingMap) {
          const p = entry.payload
          pendings.push({
            key,
            turn: p.turn,
            step: p.step,
            provider: p.provider,
            message: (p.failure && (p.failure.message || p.failure.error)) || 'Rate limit error',
            retries: state.retryCounts.get(key) || 0,
          })
        }
        return { pendings }
      })

      harness.handle('retry', async ({ key }) => {
        const entry = state.pendingMap.get(key)
        if (!entry) return { ok: false }
        state.pendingMap.delete(key)
        state.retryCounts.delete(key)
        entry.resolve({ kind: 'retry' })
        return { ok: true }
      })

      harness.handle('continue', async ({ key }) => {
        const entry = state.pendingMap.get(key)
        if (!entry) return { ok: false }
        state.pendingMap.delete(key)
        state.retryCounts.delete(key)
        const result = await entry.next()
        entry.resolve(result)
        return { ok: true }
      })

      harness.handle('get-settings', async () => {
        return {
          mode: state.mode,
          interval: state.interval,
          maxRetries: state.maxRetries,
          retryableStatuses: state.retryableStatuses,
          retryableCodes: state.retryableCodes,
        }
      })

      harness.handle('set-settings', async ({ mode, interval, maxRetries, retryableStatuses, retryableCodes }) => {
        if (mode === 'auto' || mode === 'manual') state.mode = mode
        if (typeof interval === 'number' && interval >= 1000 && interval <= 60000) {
          state.interval = interval
        }
        if (typeof maxRetries === 'number' && maxRetries >= 1 && maxRetries <= 100) {
          state.maxRetries = maxRetries
        }
        if (Array.isArray(retryableStatuses)) state.retryableStatuses = retryableStatuses
        if (Array.isArray(retryableCodes)) state.retryableCodes = retryableCodes
        return { ok: true }
      })
    }
  }
}