# Pagefai WYSWYG
Um editor de texto rico desenvolvido em HTML/JavaScript com Bootstrap, que oferece funcionalidades similares ao CKEditor e comandos estilo Notion. **Agora com inicialização automática via atributo `data-editor="true"`!**

![Pagefai Editor Demo](assets/images/example.png)
*Interface do Pagefai Editor com todas as funcionalidades ativas*
---

## ✨ **Novidades v3.0 - Embed Style**

### 🎯 **Integração Estilo CKEditor**
```html
<!-- HTML extremamente limpo - igual ao CKEditor -->
<script src="js/rich-editor-embed.js"></script>
<textarea data-editor="true"></textarea>
```

### 📋 **Exemplo Completo Mínimo**
```html
<!DOCTYPE html>
<html>
<head>
    <script src="js/rich-editor-embed.js"></script>
</head>
<body>
    <textarea data-editor="true"></textarea>
</body>
</html>
```

### 🎨 **Novo Layout**
- Design branco e limpo
- Border radius 15px
- Sombras suaves
- Visual moderno e profissional

## 🚀 Funcionalidades

### Formatação Básica
- **Negrito** (Ctrl+B)
- **Itálico** (Ctrl+I)
- **Sublinhado** (Ctrl+U)
- Títulos (H1, H2, H3)
- Listas ordenadas e não ordenadas

### Recursos Avançados
- **Tabelas** com cabeçalhos personalizáveis
- **Imagens** (URL ou upload de arquivo)
- **Vídeos** (YouTube e Vimeo com detecção automática)
- **Comandos rápidos** estilo Notion (digite "/")

### Sistema de Plugins
- **Blocos de código** com syntax highlighting
- **Citações** estilizadas
- **Emojis** com picker visual
- **Import/Export Markdown**

## 📁 Estrutura do Projeto

```
editor/
├── minimal.html            # Exemplo mínimo (3 linhas!)
├── embed-example.html      # Demonstração completa
├── simple-form.html        # Exemplo com formulário
├── index.html              # Interface completa 
├── styles/
│   └── editor.css          # Estilos (standalone)
└── js/
    ├── rich-editor-embed.js # ⭐ EMBED STYLE (Recomendado)
    ├── rich-editor-auto.js  # Auto-inicialização
    ├── editor.js            # Lógica standalone
    └── plugins.js           # Sistema plugins
```

## 🎯 **Três Formas de Usar**

### 1. **🥇 Embed Style - CKEditor-like (RECOMENDADO)**
HTML extremamente limpo, carrega tudo automaticamente:

```html
<!DOCTYPE html>
<html>
<head>
    <!-- Apenas 1 linha no head -->
    <script src="js/rich-editor-embed.js"></script>
</head>
<body>
    <!-- Apenas a textarea -->
    <textarea data-editor="true"></textarea>
</body>
</html>
```

### 2. **Integração Auto (Alternativa)**
```html
<script src="js/rich-editor-auto.js"></script>
<div data-editor="true"></div>
```

### 3. **Interface Completa (Standalone)**
Use `index.html` para aplicação completa.

## 🛠 Como Usar

## ⚡ Como Usar

### 🚀 **Instalação Ultra-Rápida (3 segundos)**

**1. Copie o arquivo:** `js/rich-editor-embed.js`
**2. HTML mínimo (3 linhas):**
```html
<script src="js/rich-editor-embed.js"></script>
<textarea data-editor="true"></textarea>
```
**3. Pronto! 🎉** Automaticamente carrega Bootstrap + Font Awesome + Editor

### 🎮 **API de Controle**
```javascript
// Pegar conteúdo HTML de qualquer editor
const html = RichEditor.getContent('meu-editor-id');

// Definir conteúdo
RichEditor.setContent('meu-editor-id', '<p>Novo conteúdo</p>');

// Escutar quando editor carrega
document.addEventListener('richEditorReady', (e) => {
    console.log('Editor pronto:', e.detail.editorId);
});
```

### 🎨 **Personalização**
- **Plugins**: Modifique `plugins.js` para novos comandos
- **Estilo**: Edite `editor.css` para customizar aparência  
- **Bootstrap**: Sistema carrega Bootstrap 5.3 automaticamente

### Comandos Básicos
1. **Formatação rápida**: Use os botões da toolbar ou atalhos do teclado
2. **Comandos Notion**: Digite "/" para abrir o menu de comandos
3. **Navegação no menu**: Use setas ↑↓ e Enter para selecionar

### **Funcionalidades Automáticas**
- ✅ **Carregamento de dependências**: Bootstrap e Font Awesome são carregados automaticamente
- ✅ **Múltiplos editores**: Suporte a vários editores na mesma página
- ✅ **Responsivo**: Funciona em desktop, tablet e mobile
- ✅ **Zero configuração**: Funciona imediatamente após incluir o script

### Inserindo Conteúdo

#### Tabelas
- Clique no botão de tabela ou use "/table"
- Defina número de linhas e colunas
- Opção de incluir cabeçalho

#### Imagens
- Clique no botão de imagem ou use "/image"
- Cole URL da imagem ou faça upload de arquivo
- Suporte a drag & drop (cole URLs de imagem automaticamente)

#### Vídeos
- Clique no botão de vídeo ou use "/video"
- Cole URL do YouTube ou Vimeo
- Detecção automática ao colar URLs de vídeo

### Atalhos de Teclado
- `Ctrl+B`: Negrito
- `Ctrl+I`: Itálico
- `Ctrl+U`: Sublinhado
- `Ctrl+S`: Salvar conteúdo
- `/`: Abrir menu de comandos
- `Escape`: Fechar menu de comandos

## 🔧 Sistema de Plugins

### Plugins Incluídos

1. **CodeBlockPlugin**: Blocos de código formatados
2. **QuotePlugin**: Citações estilizadas
3. **EmojiPlugin**: Seletor de emojis
4. **MarkdownPlugin**: Import/export de Markdown

### Criando Plugins Personalizados

```javascript
class MeuPlugin extends EditorPlugin {
    constructor(editor) {
        super('meuplugin', editor);
    }

    install() {
        // Adicionar funcionalidades
        this.editor.commands.push({
            name: 'meucomando',
            icon: 'fas fa-star',
            title: 'Meu Comando',
            description: 'Descrição do comando'
        });
        
        this.addToolbarButton();
    }

    addToolbarButton() {
        // Adicionar botão à toolbar
    }
}

// Registrar o plugin
richEditor.pluginManager.register(new MeuPlugin(richEditor));
```

## 📱 Responsividade

O editor é totalmente responsivo e funciona em:
- Desktop
- Tablets
- Smartphones

## 🌐 Compatibilidade

- **Navegadores**: Chrome, Firefox, Safari, Edge
- **Tecnologias**: HTML5, CSS3, JavaScript ES6+
- **Frameworks**: Bootstrap 5.3, Font Awesome 6.4

## 💾 Recursos de Persistência

- **Auto-save** no localStorage
- **Export HTML** completo
- **Export/Import Markdown** (via plugin)

## 🎨 Personalização

### Temas
Modifique o arquivo `styles/editor.css` para personalizar:
- Cores
- Tipografia
- Espaçamentos
- Animações

### Comandos Personalizados
Adicione novos comandos ao array `commands` no arquivo `editor.js`:

```javascript
this.commands.push({
    name: 'novocomando',
    icon: 'fas fa-icon',
    title: 'Novo Comando',
    description: 'Descrição do comando'
});
```

## 🚦 Exemplo de Uso

1. Abra o arquivo `index.html` no navegador
2. Digite "/" para ver os comandos disponíveis
3. Use as teclas de seta para navegar
4. Pressione Enter para executar um comando
5. Use Ctrl+S para salvar o conteúdo

## 📄 Detecção Automática

O editor detecta automaticamente:
- **URLs de vídeo** (YouTube/Vimeo) ao colar
- **URLs de imagem** ao colar
- **Formatação** ao digitar

## 🔮 Roadmap

- [ ] Suporte a mais provedores de vídeo
- [ ] Plugin de matemática (LaTeX)
- [ ] Colaboração em tempo real
- [ ] Temas personalizáveis
- [ ] API para integração externa
- [ ] Suporte a mais formatos de export

## 📞 Suporte

Para dúvidas ou sugestões:
1. Consulte a documentação
2. Verifique os exemplos de plugins
3. Analise o código fonte comentado

---

**Desenvolvido com ❤️ usando tecnologias web modernas**