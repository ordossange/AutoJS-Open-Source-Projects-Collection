const http = require('http');
const fs = require('fs');
const path = require('path');
const { exec } = require('child_process');

const PORT = 8000;

const mimeTypes = {
  '.html': 'text/html; charset=utf-8',
  '.js': 'text/javascript',
  '.css': 'text/css',
  '.json': 'application/json',
  '.png': 'image/png',
  '.jpg': 'image/jpeg',
  '.jpeg': 'image/jpeg',
  '.gif': 'image/gif',
  '.svg': 'image/svg+xml',
  '.ico': 'image/x-icon'
};

const server = http.createServer((req, res) => {
  let filePath = path.join(__dirname, req.url === '/' ? 'index.html' : req.url);
  filePath = filePath.split('?')[0]; // Remove query strings

  const extname = String(path.extname(filePath)).toLowerCase();
  const contentType = mimeTypes[extname] || 'application/octet-stream';

  fs.readFile(filePath, (error, content) => {
    if (error) {
      if (error.code === 'ENOENT') {
        res.writeHead(404, { 'Content-Type': 'text/html; charset=utf-8' });
        res.end('<h1>404 - Arquivo não encontrado</h1>', 'utf-8');
      } else {
        res.writeHead(500);
        res.end(`Erro: ${error.code}`, 'utf-8');
      }
    } else {
      res.writeHead(200, { 'Content-Type': contentType });
      res.end(content, 'utf-8');
    }
  });
});

server.listen(PORT, 'localhost', () => {
  console.log('');
  console.log('════════════════════════════════════════');
  console.log('🚀 SERVIDOR INICIADO COM SUCESSO!');
  console.log('════════════════════════════════════════');
  console.log(`📍 URL: http://localhost:${PORT}`);
  console.log(`📁 Diretório: ${__dirname}`);
  console.log('════════════════════════════════════════');
  console.log('');
  
  // Abre o navegador automaticamente após 1 segundo
  setTimeout(() => {
    const url = `http://localhost:${PORT}`;
    console.log(`🌐 Abrindo navegador em: ${url}`);
    
    // Windows
    exec(`start ${url}`, (error) => {
      if (error) {
        console.log('⚠️  Não foi possível abrir o navegador automaticamente.');
        console.log(`   Acesse manualmente: ${url}`);
      }
    });
  }, 1000);
});

server.on('error', (error) => {
  if (error.code === 'EADDRINUSE') {
    console.error(`❌ ERRO: Porta ${PORT} já está em uso!`);
    console.error('   Feche outros servidores ou altere a porta.');
  } else {
    console.error(`❌ ERRO: ${error.message}`);
  }
  process.exit(1);
});

// Mantém o processo vivo
process.on('SIGINT', () => {
  console.log('\n\n⏹️  Servidor parado.');
  process.exit(0);
});

