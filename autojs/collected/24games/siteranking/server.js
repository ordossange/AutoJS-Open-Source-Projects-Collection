const http = require('http');
const fs = require('fs');
const path = require('path');

const PORT = 8000;

const mimeTypes = {
  '.html': 'text/html',
  '.js': 'text/javascript',
  '.css': 'text/css',
  '.json': 'application/json',
  '.png': 'image/png',
  '.jpg': 'image/jpg',
  '.jpeg': 'image/jpeg',
  '.gif': 'image/gif',
  '.svg': 'image/svg+xml',
  '.wav': 'audio/wav',
  '.mp4': 'video/mp4',
  '.woff': 'application/font-woff',
  '.ttf': 'application/font-ttf',
  '.eot': 'application/vnd.ms-fontobject',
  '.otf': 'application/font-otf',
  '.wasm': 'application/wasm'
};

const server = http.createServer((req, res) => {
  console.log(`${new Date().toLocaleTimeString()} - ${req.method} ${req.url}`);

  let filePath = path.join(__dirname, req.url === '/' ? 'index.html' : req.url);
  
  // Remove query strings
  filePath = filePath.split('?')[0];

  const extname = String(path.extname(filePath)).toLowerCase();
  const contentType = mimeTypes[extname] || 'application/octet-stream';

  fs.readFile(filePath, (error, content) => {
    if (error) {
      if (error.code === 'ENOENT') {
        console.log(`❌ Arquivo não encontrado: ${filePath}`);
        res.writeHead(404, { 'Content-Type': 'text/html' });
        res.end('<h1>404 - Arquivo não encontrado</h1>', 'utf-8');
      } else {
        console.log(`❌ Erro ao ler arquivo: ${error.message}`);
        res.writeHead(500);
        res.end(`Erro do servidor: ${error.code}`, 'utf-8');
      }
    } else {
      res.writeHead(200, { 'Content-Type': contentType });
      res.end(content, 'utf-8');
      console.log(`✅ ${req.url} - 200 OK`);
    }
  });
});

server.on('error', (error) => {
  if (error.code === 'EADDRINUSE') {
    console.error(`❌ ERRO: Porta ${PORT} já está em uso!`);
    console.error(`   Tente fechar outros servidores ou altere a porta no server.js`);
  } else {
    console.error(`❌ ERRO no servidor: ${error.message}`);
  }
  process.exit(1);
});

server.listen(PORT, 'localhost', () => {
  console.log('');
  console.log('========================================');
  console.log('🚀 Servidor HTTP rodando!');
  console.log(`📍 Acesse: http://localhost:${PORT}`);
  console.log(`📁 Diretório: ${__dirname}`);
  console.log('⏹️  Pressione Ctrl+C para parar');
  console.log('========================================');
  console.log('');
});

