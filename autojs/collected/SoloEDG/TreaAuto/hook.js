// A passive TRAE hook. Never echo context, approve tools or block a turn.
const net = require('node:net')
const { socketPath } = require('./bridge/paths')
function normalize(data) {
  const response = data.tool_response
  return {
    event: 'hook', sessionId: data.session_id, name: data.hook_event_name,
    type: data.notification_type, tool: data.tool_name,
    toolError: response ? Boolean(response.is_error || response.error || response.success === false) : undefined,
    text: data.hook_event_name === 'Stop' ? data.last_assistant_message : undefined
  }
}
if (require.main === module) {
  let raw = ''
  process.stdin.setEncoding('utf8').on('data', chunk => { raw += chunk }).on('end', () => {
    try {
      const data = JSON.parse(raw)
      const conn = net.createConnection(socketPath(data.cwd))
      conn.setTimeout(1000, () => conn.destroy())
      conn.on('error', () => conn.destroy())
      conn.once('connect', () => conn.end(JSON.stringify(normalize(data)) + '\n'))
    } catch { /* No active listener or incompatible event. */ }
  })
}
module.exports = { normalize }
