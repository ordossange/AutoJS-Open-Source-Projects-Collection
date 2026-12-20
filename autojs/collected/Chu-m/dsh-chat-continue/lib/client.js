/**
 * Rate Limit Retry Plugin — Client 端代码
 * 
 * 用于 cordis_define 工具的 client 字段。
 * 功能：在 Settings 中显示配置页面，在右下角显示限流通知弹窗。
 */

function() {
  return {
    apply(ctx) {
      const slots = ctx.get('slots')
      if (slots === undefined) return
      const timer = ctx.get('timer')

      styles.insert(`
.rlr-overlay {
  position: fixed;
  bottom: 24px;
  right: 24px;
  z-index: 9999;
  pointer-events: auto;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
}
.rlr-card {
  background: #fff;
  border: 1px solid #e0e0e0;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.15);
  padding: 16px 20px;
  min-width: 300px;
  max-width: 420px;
  animation: rlr-slideUp 0.3s ease-out;
}
@keyframes rlr-slideUp {
  from { transform: translateY(20px); opacity: 0; }
  to { transform: translateY(0); opacity: 1; }
}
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
`)

      // 设置页面
      slots.inject('settings.section', () => slots.register(
        { name: 'settings.section', id: 'chat-continue', order: 50, label: '对话继续' },
        (props) => {
          var settings = React.useState({ mode: 'auto', interval: 5000, maxRetries: 10, retryableStatuses: [429], retryableCodes: ['rate_limit'], loading: true })
          var state = settings[0]
          var setState = settings[1]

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
            if (isNaN(val) || val < 1000) val = 1000
            if (val > 60000) val = 60000
            setState(function (prev) { return { mode: prev.mode, interval: val, maxRetries: prev.maxRetries, retryableStatuses: prev.retryableStatuses, retryableCodes: prev.retryableCodes, loading: false } })
            host.call('set-settings', { interval: val })
          }
          function handleMaxRetriesChange(e) {
            var val = parseInt(e.target.value, 10)
            if (isNaN(val) || val < 1) val = 1
            if (val > 100) val = 100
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

          if (state.loading) return React.createElement('div', { className: 'rlr-settings' }, React.createElement('p', null, '加载中...'))

          return React.createElement('div', { className: 'rlr-settings' },
            React.createElement('h2', null, '对话继续'),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-mode' }, '重试模式'),
              React.createElement('select', { id: 'rlr-mode', value: state.mode, onChange: handleModeChange },
                React.createElement('option', { value: 'auto' }, '自动重试'),
                React.createElement('option', { value: 'manual' }, '手动确认')
              ),
              React.createElement('div', { className: 'rlr-hint' },
                state.mode === 'auto' ? '遇到限流时自动等待后重试，无需人工干预' : '遇到限流时弹出通知，由您点击「重试」或「继续」'
              )
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-interval' }, '重试间隔（秒）'),
              React.createElement('input', { id: 'rlr-interval', type: 'number', min: 1, max: 60, value: state.interval / 1000, onChange: handleIntervalChange }),
              React.createElement('div', { className: 'rlr-hint' }, '每次重试之间的等待时间（1-60 秒）')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-max' }, '最大重试次数'),
              React.createElement('input', { id: 'rlr-max', type: 'number', min: 1, max: 100, value: state.maxRetries, onChange: handleMaxRetriesChange }),
              React.createElement('div', { className: 'rlr-hint' }, '超过此次数后停止重试，直接报错（1-100 次）')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-statuses' }, '重试 HTTP 状态码'),
              React.createElement('input', { id: 'rlr-statuses', type: 'text', value: state.retryableStatuses.join(', '), onChange: handleStatusesChange, placeholder: '429, 503' }),
              React.createElement('div', { className: 'rlr-hint' }, '逗号分隔，比如 429, 503，空则默认仅 429')
            ),
            React.createElement('div', { className: 'rlr-field' },
              React.createElement('label', { htmlFor: 'rlr-codes' }, '重试错误码'),
              React.createElement('input', { id: 'rlr-codes', type: 'text', value: state.retryableCodes.join(', '), onChange: handleCodesChange, placeholder: 'rate_limit, service_unavailable' }),
              React.createElement('div', { className: 'rlr-hint' }, '逗号分隔，比如 rate_limit, service_unavailable，空则默认仅 rate_limit')
            ),
            React.createElement('div', { style: { marginTop: 20, fontSize: 13, color: '#999' } },
              '当前状态：',
              React.createElement('span', { className: 'rlr-badge ' + (state.mode === 'auto' ? 'rlr-badge-auto' : 'rlr-badge-manual') },
                state.mode === 'auto' ? '自动重试' : '手动确认'
              )
            )
          )
        }
      ))

      // 浮动通知
      slots.inject('shell.overlay', () => slots.register(
        { name: 'shell.overlay', id: 'rate-limit-notification', order: 10 },
        function (props) {
          var pendings = React.useState([])
          var list = pendings[0]
          var setList = pendings[1]

          React.useEffect(function () {
            if (!timer) return
            var dispose = timer.interval(function () {
              host.call('get-pending').then(function (res) {
                setList(res.pendings || [])
              }).catch(function () { })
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
                React.createElement('div', { className: 'rlr-title' }, 'API 限流')
              ),
              React.createElement('div', { className: 'rlr-body' },
                React.createElement('div', null, '提供商: ' + item.provider),
                React.createElement('div', null, '已重试: ' + item.retries + ' 次'),
                item.message ? React.createElement('div', { style: { marginTop: 4, fontSize: 12, color: '#999', wordBreak: 'break-all' } }, item.message) : null
              ),
              React.createElement('div', { className: 'rlr-actions' },
                React.createElement('button', { className: 'rlr-btn rlr-btn-danger', onClick: handleContinue }, '放弃'),
                React.createElement('button', { className: 'rlr-btn rlr-btn-primary', onClick: handleRetry }, '重试')
              )
            )
          )
        }
      ))
    }
  }
}