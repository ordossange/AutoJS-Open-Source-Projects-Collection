const http = require('node:http')
const path = require('node:path')
const fs = require('node:fs')
const { home } = require('./bridge/paths')
const { Board, preview } = require('./board')

const assets = { '/': ['index.html','text/html'], '/app.js': ['app.js','text/javascript'], '/style.css': ['style.css','text/css'] }

function createServer(getBoard) {
  return http.createServer(async (req, res) => {
    const board = getBoard()
    res.setHeader('Cache-Control', 'no-store')
    res.setHeader('X-Content-Type-Options', 'nosniff')
    res.setHeader('Content-Security-Policy', "default-src 'self'; img-src 'self' data:; frame-ancestors 'none'; object-src 'none'; base-uri 'none'; form-action 'self'")
    function send(code, data) {
      res.writeHead(code, { 'Content-Type': 'application/json; charset=utf-8' })
      res.end(JSON.stringify(data))
    }
    try {
      const host = '127.0.0.1:' + req.socket.localPort
      if (req.headers.host !== host || (req.headers.origin && req.headers.origin !== 'http://' + host)) {
        return send(403, { error: '仅允许本机访问' })
      }
      const url = new URL(req.url, 'http://' + host)
      if (req.method === 'GET' && Object.hasOwn(assets, url.pathname)) {
        const [name, type] = assets[url.pathname]
        const body = fs.readFileSync(path.join(__dirname, 'web', name))
        res.writeHead(200, { 'Content-Type': type + '; charset=utf-8' })
        return res.end(body)
      }
      if (req.headers['x-trae-board'] !== '1') return send(403, { error: '无效请求' })
      if (req.method === 'GET' && url.pathname === '/api/state') {
        if (url.searchParams.get('v') === board.version) return send(200, null)
        return send(200, board.snapshot())
      }
      if (req.method !== 'POST' || req.headers['content-type'] !== 'application/json') return send(404, {})
      let raw = ''
      req.setEncoding('utf8')
      for await (const chunk of req) {
        raw += chunk
        if (raw.length > 5e6) return send(413, { error: '请求内容过长' })
      }
      const data = JSON.parse(raw)
      switch (url.pathname) {
        case '/api/preview': return send(200, preview(data))
        case '/api/dispatch': return send(200, { id: await board.dispatch(data) })
        case '/api/action': board.action(data); return send(200, board.snapshot())
        default: return send(404, {})
      }
    } catch (err) { send(400, { error: err.message }) }
  })
}

if (require.main === module) {
  const port = Number(process.env.PORT || 4327)
  // Acquire the port before loading persisted state.
  let board
  const server = createServer(() => board)
  server.listen(port, '127.0.0.1', () => {
    board = new Board(path.join(home, 'board'))
    console.log('TraeAuto  http://127.0.0.1:' + server.address().port)
  })
  for (const signal of ['SIGINT','SIGTERM']) process.once(signal, () => {
    board.paused = true
    for (const job of board.active.values()) job.child.kill('SIGTERM')
    server.close()
  })
}
module.exports = { createServer }
