// WaitingInput can also mean "unknown session" or "not started yet".
function monitor(sessionId) {
  let started = false, last, idleSince, stopped, notified = false, attention = false
  return function ingest(data, now = Date.now()) {
    if (data.sessionId !== sessionId) return
    if (data.event === 'hook') {
      switch (data.name) {
        case 'UserPromptSubmit':
          started = true
          stopped = undefined
          notified = false
          attention = false
          idleSince = undefined
          break
        case 'PreToolUse':
        case 'PostToolUse':
          started = true
          attention = false
          stopped = undefined
          notified = false
          idleSince = undefined
          break
        case 'Stop':
          stopped = data.text || ''
          break
        case 'Notification':
          if (data.type === 'idle_prompt') notified = true
          else {
            attention = true
            return { event: 'needs_input', type: data.type }
          }
          break
        default: return
      }
      return { event: 'hook', name: data.name, type: data.type, tool: data.tool, toolError: data.toolError }
    }

    const { status, idle } = data
    if (status === 'Disabled' || status === 'Failed' || status === 'Error') {
      return { event: 'error', message: 'TRAE 状态为 ' + status }
    }
    if (status === 'WaitingInput' && idle === true) {
      idleSince ??= now
      if (now - idleSince >= 2000) {
        if (notified || stopped !== undefined) return { event: 'finished', text: stopped, notified }
        if (started && !attention) return { event: 'idle_unverified' }
      }
    } else {
      idleSince = undefined
      if (['Running', 'Pending', 'Sending', 'intentRecognizing', 'WorktreeStatusChecking'].includes(status)) started = true
    }
    const key = JSON.stringify([status, idle])
    if (key !== last) {
      last = key
      return { event: 'state', status, idle }
    }
  }
}

module.exports = { monitor }
