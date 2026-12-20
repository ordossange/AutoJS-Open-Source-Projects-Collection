# 🔧 SOLUÇÃO DEFINITIVA - Como Visualizar o Site

## ❌ PROBLEMA IDENTIFICADO
O servidor não inicia corretamente quando executado em background. A solução é executar **diretamente no terminal integrado do Cursor**.

---

## ✅ SOLUÇÃO (Escolha UMA opção):

### **OPÇÃO 1: Script Batch (Mais Fácil) ⭐ RECOMENDADO**

1. **Abra o terminal integrado do Cursor:**
   - Pressione: `Ctrl + `` (Ctrl + crase)
   - Ou: Menu → Terminal → New Terminal

2. **Execute o comando:**
   ```bash
   .\INICIAR-SERVIDOR.bat
   ```

3. **Você verá:**
   ```
   ========================================
      SERVIDOR NODE.JS - DEPORTES24
   ========================================
   [OK] Node.js encontrado
   [OK] Arquivos encontrados
   🚀 Servidor HTTP rodando!
   📍 Acesse: http://localhost:8000
   ```

4. **Abra o navegador em:** http://localhost:8000

---

### **OPÇÃO 2: NPM Start**

1. **Terminal integrado do Cursor** (`Ctrl + ``)

2. **Execute:**
   ```bash
   npm start
   ```

3. **Acesse:** http://localhost:8000

---

### **OPÇÃO 3: Node Direto**

1. **Terminal integrado do Cursor** (`Ctrl + ``)

2. **Execute:**
   ```bash
   node server.js
   ```

3. **Acesse:** http://localhost:8000

---

## 🛑 Para Parar o Servidor
Pressione `Ctrl + C` no terminal onde o servidor está rodando.

---

## ❓ Se Ainda Não Funcionar

1. **Verifique se Node.js está instalado:**
   ```bash
   node --version
   ```
   Deve mostrar: `v20.11.0` ou similar

2. **Verifique se os arquivos existem:**
   ```bash
   dir server.js
   dir index.html
   ```

3. **Verifique se a porta 8000 está livre:**
   ```bash
   netstat -ano | findstr :8000
   ```
   Se mostrar algo, feche o processo ou altere a porta no `server.js`

---

## 📝 IMPORTANTE
- O servidor **DEVE** rodar no terminal integrado do Cursor
- Você **DEVE** ver as mensagens do servidor no terminal
- Se não ver as mensagens, o servidor não está rodando

