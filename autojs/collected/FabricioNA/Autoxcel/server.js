// Servidor local sem dependências: serve os arquivos de /public.
const http = require('http');
const fs = require('fs');
const path = require('path');

const PORT = Number(process.env.PORT) || 5173;
const HOST = '127.0.0.1';
const PUBLIC_DIR = path.join(__dirname, 'public');

const MIME = {
  '.html': 'text/html; charset=utf-8',
  '.js': 'text/javascript; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.ico': 'image/x-icon',
};

function serveStatic(reqUrl, res) {
  let rel = decodeURIComponent(reqUrl.pathname);
  if (rel === '/') rel = '/index.html';
  const file = path.normalize(path.join(PUBLIC_DIR, rel));
  if (!file.startsWith(PUBLIC_DIR + path.sep)) {
    res.writeHead(403);
    return res.end('Forbidden');
  }
  fs.readFile(file, (err, data) => {
    if (err) {
      res.writeHead(404);
      return res.end('Not found');
    }
    res.writeHead(200, {
      'Content-Type': MIME[path.extname(file)] || 'application/octet-stream',
      'Cache-Control': 'no-cache',
    });
    res.end(data);
  });
}

const server = http.createServer((req, res) => {
  const reqUrl = new URL(req.url, `http://${req.headers.host}`);
  if (req.method !== 'GET') {
    res.writeHead(405);
    return res.end();
  }
  if (reqUrl.pathname === '/ping') {
    lastPing = Date.now();
    res.writeHead(204);
    return res.end();
  }
  serveStatic(reqUrl, res);
});

// Em segundo plano (sem console): o processo se reinicia oculto e encerra sozinho quando a página deixa de enviar /ping.
const BACKGROUND = process.argv.includes('--oculto');
const CHILD = process.argv.includes('--filho');
let lastPing = Date.now();

if (BACKGROUND && !CHILD) {
  const { spawn } = require('child_process');
  spawn(process.execPath, [__filename, '--filho'], { detached: true, stdio: 'ignore', windowsHide: true }).unref();
  process.exit(0);
}

server.on('error', (err) => {
  if (err.code === 'EADDRINUSE') {
    if (!CHILD) console.log(`Já há um servidor em http://localhost:${PORT}`);
    return process.exit(0); // já está rodando: basta abrir o navegador
  }
  throw err;
});

server.listen(PORT, HOST, () => {
  if (!CHILD) console.log(`Visualizador de planilhas em http://localhost:${PORT}`);
});

if (CHILD) {
  // navegadores reduzem os timers de abas em segundo plano (~1/min), por isso a tolerância longa
  setInterval(() => {
    if (Date.now() - lastPing > 180000) process.exit(0);
  }, 15000).unref();
}
