// Rich Editor - Embed Script (similar ao CKEditor)
// Este script carrega automaticamente CSS, JS e inicializa editores
// Uso: <script src="rich-editor-embed.js"></script>

(function() {
    'use strict';

    // Evitar carregamento duplo
    if (window.RichEditorEmbedLoaded) return;
    window.RichEditorEmbedLoaded = true;

    // Configurações
    const CONFIG = {
        autoLoad: true,
        cssUrls: [
            'https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css',
            'https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'
        ],
        jsUrls: [
            'https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js'
        ]
    };

    // CSS Inline do Editor
    const EDITOR_CSS = `
        /* Rich Editor Embedded Styles */
        [data-editor="true"] {
            border-radius: 15px !important;
            overflow: hidden !important;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1) !important;
            background: white !important;
            display: block !important;
            width: 100% !important;
            border: none !important;
            padding: 0 !important;
            margin: 20px 0 !important;
        }

        .rich-editor-container {
            position: relative;
            min-height: 400px;
            background: white;
        }

        .rich-editor-toolbar {
            background: white;
            border-bottom: 1px solid #e9ecef;
            padding: 10px 15px;
            position: sticky;
            top: 0;
            z-index: 1000;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
        }

        .rich-editor-content {
            min-height: 400px;
            padding: 20px;
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
            font-size: 16px;
            line-height: 1.6;
            background: white;
            border: none;
            outline: none;
        }

        .rich-editor-content:focus {
            outline: none;
        }

        .rich-editor-toolbar .btn {
            border-radius: 4px;
            margin-right: 2px;
            border: 1px solid #dee2e6;
            background: white;
            padding: 6px 10px;
            font-size: 14px;
        }

        .rich-editor-toolbar .btn:hover {
            background-color: #f8f9fa;
            border-color: #dee2e6;
        }

        .rich-editor-toolbar .btn.active {
            background-color: #0d6efd;
            color: white;
            border-color: #0d6efd;
        }

        .rich-editor-command-menu {
            position: fixed !important;
            background: white;
            border: 1px solid #dee2e6;
            border-radius: 8px;
            box-shadow: 0 8px 32px rgba(0, 0, 0, 0.25);
            min-width: 300px;
            max-height: 400px;
            overflow-y: auto;
            z-index: 999999 !important;
            display: none;
            pointer-events: auto;
        }

        .rich-editor-command-menu.show {
            display: block;
        }

        .rich-editor-command-header {
            padding: 8px 12px;
            border-bottom: 1px solid #e9ecef;
            background: #f8f9fa;
            border-radius: 8px 8px 0 0;
            font-size: 12px;
            color: #6c757d;
        }

        .rich-editor-command-items {
            padding: 4px 0;
        }

        .rich-editor-command-item {
            display: flex;
            align-items: center;
            padding: 8px 12px;
            cursor: pointer;
            transition: background-color 0.2s;
        }

        .rich-editor-command-item:hover,
        .rich-editor-command-item.selected {
            background-color: #e3f2fd;
            border-left: 3px solid #2196f3;
        }

        .rich-editor-command-item i {
            width: 20px;
            margin-right: 12px;
            color: #6c757d;
        }

        .rich-editor-command-item .command-text {
            flex: 1;
        }

        .rich-editor-command-item .command-desc {
            display: block;
            font-size: 12px;
            color: #6c757d;
        }

        /* Responsivo */
        @media (max-width: 768px) {
            .rich-editor-toolbar {
                padding: 8px 12px;
            }
            
            .rich-editor-toolbar .btn {
                padding: 4px 8px;
                margin-right: 1px;
            }
            
            .rich-editor-content {
                padding: 15px;
                font-size: 14px;
            }
            
            .rich-editor-command-menu {
                min-width: 280px;
            }
        }
    `;

    // HTML Template do Editor
    const EDITOR_TEMPLATE = `
        <div class="rich-editor-container">
            <div class="rich-editor-toolbar">
                <button type="button" class="btn" data-command="bold" title="Negrito (Ctrl+B)">
                    <i class="fas fa-bold"></i>
                </button>
                <button type="button" class="btn" data-command="italic" title="Itálico (Ctrl+I)">
                    <i class="fas fa-italic"></i>
                </button>
                <button type="button" class="btn" data-command="underline" title="Sublinhado (Ctrl+U)">
                    <i class="fas fa-underline"></i>
                </button>
                
                <span style="margin: 0 8px;">|</span>
                
                <button type="button" class="btn" data-command="h1" title="Título 1">
                    <i class="fas fa-heading"></i> H1
                </button>
                <button type="button" class="btn" data-command="h2" title="Título 2">
                    <i class="fas fa-heading"></i> H2
                </button>
                
                <span style="margin: 0 8px;">|</span>
                
                <button type="button" class="btn" data-command="table" title="Inserir Tabela">
                    <i class="fas fa-table"></i>
                </button>
                <button type="button" class="btn" data-command="image" title="Inserir Imagem">
                    <i class="fas fa-image"></i>
                </button>
                <button type="button" class="btn" data-command="video" title="Inserir Vídeo">
                    <i class="fas fa-video"></i>
                </button>
                <button type="button" class="btn" data-command="code" title="Bloco de Código">
                    <i class="fas fa-code"></i>
                </button>
                
                <span style="margin: 0 8px;">|</span>
                
                <button type="button" class="btn" data-command="ul" title="Lista">
                    <i class="fas fa-list-ul"></i>
                </button>
                <button type="button" class="btn" data-command="ol" title="Lista Numerada">
                    <i class="fas fa-list-ol"></i>
                </button>
            </div>
            
            <div class="rich-editor-content" contenteditable="true" spellcheck="false"></div>
            
            <div class="rich-editor-command-menu">
                <div class="rich-editor-command-header">
                    Comandos disponíveis
                </div>
                <div class="rich-editor-command-items">
                    <div class="rich-editor-command-item" data-command="h1">
                        <i class="fas fa-heading"></i>
                        <div class="command-text">
                            Título 1
                            <small class="command-desc">Título principal</small>
                        </div>
                    </div>
                    <div class="rich-editor-command-item" data-command="h2">
                        <i class="fas fa-heading"></i>
                        <div class="command-text">
                            Título 2
                            <small class="command-desc">Subtítulo</small>
                        </div>
                    </div>
                    <div class="rich-editor-command-item" data-command="table">
                        <i class="fas fa-table"></i>
                        <div class="command-text">
                            Tabela
                            <small class="command-desc">Inserir uma tabela</small>
                        </div>
                    </div>
                    <div class="rich-editor-command-item" data-command="image">
                        <i class="fas fa-image"></i>
                        <div class="command-text">
                            Imagem
                            <small class="command-desc">Inserir uma imagem</small>
                        </div>
                    </div>
                    <div class="rich-editor-command-item" data-command="video">
                        <i class="fas fa-video"></i>
                        <div class="command-text">
                            Vídeo
                            <small class="command-desc">YouTube ou Vimeo</small>
                        </div>
                    </div>
                    <div class="rich-editor-command-item" data-command="code">
                        <i class="fas fa-code"></i>
                        <div class="command-text">
                            Bloco de Código
                            <small class="command-desc">Código fonte com destaque</small>
                        </div>
                    </div>
                    <div class="rich-editor-command-item" data-command="divider">
                        <i class="fas fa-minus"></i>
                        <div class="command-text">
                            Divisor
                            <small class="command-desc">Linha horizontal</small>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    `;

    // Classe do Editor
    class RichEditor {
        constructor(element) {
            this.originalElement = element;
            this.element = null;
            this.content = null;
            this.commandMenu = null;
            this.currentRange = null;
            this.commandVisible = false;
            this.selectedCommand = 0;
            this.lastSelection = null;
            
            this.init();
        }

        saveSelection() {
            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                this.lastSelection = selection.getRangeAt(0).cloneRange();
            }
        }

        init() {
            this.createEditor();
            this.setupEvents();
            this.loadInitialContent();
        }

        createEditor() {
            // Criar container
            const container = document.createElement('div');
            container.setAttribute('data-editor', 'true');
            
            // Copiar classes e estilos
            if (this.originalElement.className) {
                container.className = this.originalElement.className;
            }
            if (this.originalElement.style.cssText) {
                container.style.cssText = this.originalElement.style.cssText;
            }
            
            // Adicionar template
            container.innerHTML = EDITOR_TEMPLATE;
            
            // Substituir elemento original
            this.originalElement.parentNode.replaceChild(container, this.originalElement);
            
            // Armazenar referências
            this.element = container;
            this.content = container.querySelector('.rich-editor-content');
            this.commandMenu = container.querySelector('.rich-editor-command-menu');
        }

        loadInitialContent() {
            // Configurar conteúdo inicial
            let initialContent = '';
            let placeholder = '';
            
            if (this.originalElement.tagName === 'TEXTAREA') {
                initialContent = this.originalElement.value.trim();
                placeholder = this.originalElement.getAttribute('placeholder') || '';
            } else {
                initialContent = this.originalElement.innerHTML.trim();
                placeholder = this.originalElement.getAttribute('placeholder') || '';
            }
            
            if (initialContent) {
                this.content.innerHTML = initialContent;
            } else if (placeholder) {
                this.content.innerHTML = `<p style="color: #6c757d;">${placeholder}</p>`;
            } else {
                this.content.innerHTML = '<p><br></p>';
            }
            
            // Limpar placeholder quando começar a digitar
            this.content.addEventListener('focus', () => {
                if (this.content.innerHTML.includes('color: #6c757d;')) {
                    this.content.innerHTML = '<p><br></p>';
                    // Posicionar cursor
                    const range = document.createRange();
                    const selection = window.getSelection();
                    range.selectNodeContents(this.content.firstChild);
                    range.collapse(true);
                    selection.removeAllRanges();
                    selection.addRange(range);
                }
            });
        }

        setupEvents() {
            // Eventos da toolbar - versão simplificada
            const toolbar = this.element.querySelector('.rich-editor-toolbar');
            console.log('🔧 Configurando eventos para toolbar:', toolbar);
            
            if (!toolbar) {
                console.error('❌ Toolbar não encontrada!');
                return;
            }
            
            // Usar delegação de eventos
            toolbar.addEventListener('click', (e) => {
                console.log('🖱️ Clique detectado:', e.target, e.target.tagName);
                
                // Buscar o botão em diferentes níveis
                let btn = e.target;
                let attempts = 0;
                while (btn && !btn.dataset.command && attempts < 5) {
                    btn = btn.parentElement;
                    attempts++;
                }
                
                if (btn && btn.dataset.command) {
                    console.log('🎯 Comando encontrado:', btn.dataset.command);
                    e.preventDefault();
                    e.stopPropagation();
                    
                    // Focar no editor
                    this.content.focus();
                    
                    // Executar comando
                    this.executeCommand(btn.dataset.command);
                } else {
                    console.log('❌ Comando não encontrado após busca');
                }
            }, true); // Use capture phase

            // Eventos do conteúdo
            this.content.addEventListener('input', this.handleInput.bind(this));
            this.content.addEventListener('keydown', this.handleKeydown.bind(this));
            this.content.addEventListener('keyup', this.handleKeyup.bind(this));
            this.content.addEventListener('paste', this.handlePaste.bind(this));
            
            // Salvar seleção quando perder o foco
            this.content.addEventListener('blur', () => {
                const selection = window.getSelection();
                if (selection.rangeCount > 0) {
                    this.lastSelection = selection.getRangeAt(0).cloneRange();
                }
            });

            // Eventos do menu de comandos
            const commandItems = this.commandMenu.querySelectorAll('.rich-editor-command-item');
            commandItems.forEach((item, index) => {
                item.addEventListener('click', () => {
                    this.executeCommand(item.dataset.command);
                    this.hideCommandMenu();
                });
            });

            // Fechar menu ao clicar fora
            document.addEventListener('click', (e) => {
                if (!this.element.contains(e.target)) {
                    this.hideCommandMenu();
                }
            });

            // Atalhos de teclado
            this.content.addEventListener('keydown', (e) => {
                if (e.ctrlKey || e.metaKey) {
                    switch (e.key.toLowerCase()) {
                        case 'b':
                            e.preventDefault();
                            this.executeCommand('bold');
                            break;
                        case 'i':
                            e.preventDefault();
                            this.executeCommand('italic');
                            break;
                        case 'u':
                            e.preventDefault();
                            this.executeCommand('underline');
                            break;
                    }
                }
            });
        }

        handleInput(e) {
            // Salvar a seleção atual
            this.saveSelection();
            
            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                const range = selection.getRangeAt(0);
                const textNode = range.startContainer;
                
                if (textNode && textNode.nodeType === Node.TEXT_NODE) {
                    const text = textNode.textContent || '';
                    const cursorPos = range.startOffset;
                    
                    // Debug
                    console.log('Input detectado:', text, 'cursor:', cursorPos, 'último char:', text[cursorPos - 1]);
                    
                    // Verificar se digitou "/" 
                    if (text[cursorPos - 1] === '/') {
                        const prevChar = text[cursorPos - 2];
                        // Mostrar menu se está no início ou após espaço/quebra de linha
                        if (!prevChar || prevChar === ' ' || prevChar === '\n' || prevChar === '\u00A0') {
                            console.log('Slash command detectado! Mostrando menu...');
                            this.currentRange = range.cloneRange();
                            setTimeout(() => this.showCommandMenu(), 10);
                        }
                    } else if (this.commandVisible) {
                        // Verificar se ainda está editando após o slash
                        const beforeCursor = text.substring(0, cursorPos);
                        const lastSlashIndex = beforeCursor.lastIndexOf('/');
                        
                        if (lastSlashIndex === -1 || cursorPos - lastSlashIndex > 10) {
                            this.hideCommandMenu();
                        }
                    }
                }
            }

            this.updateToolbarState();
        }

        handleKeyup(e) {
            // Detectar "/" também no keyup para maior compatibilidade
            if (e.key === '/' || e.key === 'Slash') {
                setTimeout(() => {
                    const selection = window.getSelection();
                    if (selection.rangeCount > 0) {
                        const range = selection.getRangeAt(0);
                        const textNode = range.startContainer;
                        
                        if (textNode && textNode.nodeType === Node.TEXT_NODE) {
                            const text = textNode.textContent || '';
                            const cursorPos = range.startOffset;
                            
                            if (text[cursorPos - 1] === '/') {
                                const prevChar = text[cursorPos - 2];
                                if (!prevChar || prevChar === ' ' || prevChar === '\n' || prevChar === '\u00A0') {
                                    console.log('Slash detectado no keyup!');
                                    this.currentRange = range.cloneRange();
                                    this.showCommandMenu();
                                }
                            }
                        }
                    }
                }, 10);
            }
        }

        handleKeydown(e) {
            if (this.commandVisible) {
                const items = this.commandMenu.querySelectorAll('.rich-editor-command-item');
                
                switch (e.key) {
                    case 'ArrowDown':
                        e.preventDefault();
                        this.selectedCommand = Math.min(this.selectedCommand + 1, items.length - 1);
                        this.updateCommandSelection();
                        break;
                    case 'ArrowUp':
                        e.preventDefault();
                        this.selectedCommand = Math.max(this.selectedCommand - 1, 0);
                        this.updateCommandSelection();
                        break;
                    case 'Enter':
                        e.preventDefault();
                        const selectedItem = items[this.selectedCommand];
                        if (selectedItem) {
                            this.executeCommand(selectedItem.dataset.command);
                            this.hideCommandMenu();
                        }
                        break;
                    case 'Escape':
                        e.preventDefault();
                        this.hideCommandMenu();
                        break;
                }
            }
        }

        handlePaste(e) {
            const text = (e.clipboardData || window.clipboardData).getData('text/plain');
            
            if (this.isVideoUrl(text)) {
                e.preventDefault();
                this.insertVideo(text);
            } else if (this.isImageUrl(text)) {
                e.preventDefault();
                this.insertImage(text);
            }
        }

        showCommandMenu() {
            if (!this.commandMenu) {
                console.error('Menu de comandos não encontrado!');
                return;
            }

            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                const range = selection.getRangeAt(0);
                const rect = range.getBoundingClientRect();
                
                console.log('Mostrando menu de comandos...', { rect });
                
                // Posicionar o menu usando coordenadas fixas da viewport
                this.commandMenu.style.left = `${Math.max(10, rect.left)}px`;
                this.commandMenu.style.top = `${rect.bottom + 5}px`;
                this.commandMenu.style.position = 'fixed';
                this.commandMenu.style.zIndex = '999999';
                
                this.commandMenu.classList.add('show');
                this.commandVisible = true;
                this.selectedCommand = 0;
                this.updateCommandSelection();
                
                console.log('Menu exibido:', this.commandMenu.classList.contains('show'));
            }
        }

        hideCommandMenu() {
            this.commandMenu.classList.remove('show');
            this.commandVisible = false;
        }

        updateCommandSelection() {
            const items = this.commandMenu.querySelectorAll('.rich-editor-command-item');
            items.forEach((item, index) => {
                if (index === this.selectedCommand) {
                    item.classList.add('selected');
                } else {
                    item.classList.remove('selected');
                }
            });
        }

        executeCommand(command) {
            console.log('⚡ executeCommand chamada com:', command);
            
            // Garantir que o foco está no contenteditable
            this.content.focus();
            
            this.removeSlashCommand();

            switch (command) {
                case 'bold':
                    document.execCommand('bold', false, null);
                    break;
                case 'italic':
                    document.execCommand('italic', false, null);
                    break;
                case 'underline':
                    document.execCommand('underline', false, null);
                    break;
                case 'h1':
                    this.formatHeading('h1');
                    break;
                case 'h2':
                    this.formatHeading('h2');
                    break;
                case 'ul':
                    document.execCommand('insertUnorderedList', false, null);
                    break;
                case 'ol':
                    document.execCommand('insertOrderedList', false, null);
                    break;
                case 'table':
                    this.insertTable();
                    break;
                case 'image':
                    this.insertImagePrompt();
                    break;
                case 'video':
                    this.insertVideoPrompt();
                    break;
                case 'code':
                    this.insertCodeBlock();
                    break;
                case 'divider':
                    this.insertHTML('<hr>');
                    break;
            }

            this.updateToolbarState();
        }

        removeSlashCommand() {
            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                const range = selection.getRangeAt(0);
                const textNode = range.startContainer;
                
                if (textNode && textNode.nodeType === Node.TEXT_NODE) {
                    const text = textNode.textContent || '';
                    const cursorPos = range.startOffset;
                    
                    // Procurar o último "/" antes do cursor
                    const beforeCursor = text.substring(0, cursorPos);
                    const lastSlashIndex = beforeCursor.lastIndexOf('/');
                    
                    if (lastSlashIndex !== -1) {
                        // Remover tudo desde o "/" até o cursor
                        const newRange = document.createRange();
                        newRange.setStart(textNode, lastSlashIndex);
                        newRange.setEnd(textNode, cursorPos);
                        newRange.deleteContents();
                        
                        // Posicionar cursor no local do "/"
                        const finalRange = document.createRange();
                        finalRange.setStart(textNode, lastSlashIndex);
                        finalRange.collapse(true);
                        
                        selection.removeAllRanges();
                        selection.addRange(finalRange);
                    }
                }
            }
        }

        formatHeading(tag) {
            const headingHTML = `<${tag}>${tag === 'h1' ? 'Título Principal' : 'Subtítulo'}</${tag}>`;
            this.insertHTML(headingHTML);
        }

        insertTable() {
            const tableHTML = `
                <table style="width: 100%; border-collapse: collapse; margin: 1rem 0;">
                    <tbody>
                        <tr>
                            <th style="border: 1px solid #dee2e6; padding: 8px 12px; background: #f8f9fa;">Cabeçalho 1</th>
                            <th style="border: 1px solid #dee2e6; padding: 8px 12px; background: #f8f9fa;">Cabeçalho 2</th>
                            <th style="border: 1px solid #dee2e6; padding: 8px 12px; background: #f8f9fa;">Cabeçalho 3</th>
                        </tr>
                        <tr>
                            <td style="border: 1px solid #dee2e6; padding: 8px 12px;">Célula</td>
                            <td style="border: 1px solid #dee2e6; padding: 8px 12px;">Célula</td>
                            <td style="border: 1px solid #dee2e6; padding: 8px 12px;">Célula</td>
                        </tr>
                        <tr>
                            <td style="border: 1px solid #dee2e6; padding: 8px 12px;">Célula</td>
                            <td style="border: 1px solid #dee2e6; padding: 8px 12px;">Célula</td>
                            <td style="border: 1px solid #dee2e6; padding: 8px 12px;">Célula</td>
                        </tr>
                    </tbody>
                </table>
            `;
            this.insertHTML(tableHTML);
        }

        insertImagePrompt() {
            console.log('🖼️ insertImagePrompt chamada');
            const url = prompt('URL da imagem:');
            console.log('URL inserida:', url);
            if (url) {
                if (this.isValidUrl(url)) {
                    console.log('URL válida, inserindo imagem...');
                    this.insertImage(url);
                } else {
                    console.log('URL inválida:', url);
                    alert('URL inválida. Por favor, insira uma URL válida.');
                }
            } else {
                console.log('Prompt cancelado ou vazio');
            }
        }

        insertVideoPrompt() {
            console.log('🎥 insertVideoPrompt chamada');
            const url = prompt('URL do vídeo (YouTube ou Vimeo):');
            console.log('URL do vídeo:', url);
            if (url) {
                console.log('Inserindo vídeo...');
                this.insertVideo(url);
            } else {
                console.log('Prompt de vídeo cancelado');
            }
        }

        insertImage(url) {
            const imageHTML = `<img src="${url}" alt="Imagem" style="max-width: 100%; height: auto; border-radius: 4px; margin: 1rem 0;">`;
            this.insertHTML(imageHTML);
        }

        insertVideo(url) {
            const embedUrl = this.getVideoEmbedUrl(url);
            if (embedUrl) {
                const videoHTML = `
                    <div style="position: relative; width: 100%; padding-bottom: 56.25%; height: 0; margin: 1rem 0; border-radius: 8px; overflow: hidden;">
                        <iframe src="${embedUrl}" style="position: absolute; top: 0; left: 0; width: 100%; height: 100%; border: none;" allowfullscreen></iframe>
                    </div>
                `;
                this.insertHTML(videoHTML);
            }
        }

        insertCodeBlock() {
            console.log('💻 insertCodeBlock chamada');
            const codeHTML = `
                <div style="background: #1e1e1e; border-radius: 8px; margin: 1rem 0; padding: 0; overflow: hidden; border: 1px solid #333;">
                    <div style="background: #2d2d2d; padding: 8px 16px; font-size: 12px; color: #888; border-bottom: 1px solid #333;">
                        Código
                    </div>
                    <pre style="margin: 0; padding: 16px; background: #1e1e1e; color: #f8f8f2; font-family: 'Courier New', Consolas, monospace; font-size: 14px; line-height: 1.4; overflow-x: auto; white-space: pre-wrap;"><code contenteditable="true" style="outline: none; background: transparent; color: inherit;">// Digite seu código aqui
console.log('Hello, World!');</code></pre>
                </div>
            `;
            console.log('Inserindo HTML do código...');
            this.insertHTML(codeHTML);
            
            // Focar no código após inserir
            setTimeout(() => {
                const codeElement = this.content.querySelector('pre code:last-child');
                if (codeElement) {
                    console.log('Focando no elemento de código...');
                    codeElement.focus();
                    // Selecionar o texto placeholder
                    const selection = window.getSelection();
                    const range = document.createRange();
                    range.selectNodeContents(codeElement);
                    selection.removeAllRanges();
                    selection.addRange(range);
                } else {
                    console.log('❌ Elemento de código não encontrado');
                }
            }, 100);
        }

        insertHTML(html) {
            // Garantir que o foco está no editor
            this.content.focus();
            
            const selection = window.getSelection();
            let range;
            
            if (selection.rangeCount > 0) {
                range = selection.getRangeAt(0);
            } else {
                // Se não há seleção, criar uma no final do conteúdo
                range = document.createRange();
                range.selectNodeContents(this.content);
                range.collapse(false);
            }
            
            // Limpar conteúdo selecionado
            range.deleteContents();
            
            // Criar elemento temporário para parsear HTML
            const div = document.createElement('div');
            div.innerHTML = html;
            
            // Inserir cada elemento
            const fragment = document.createDocumentFragment();
            while (div.firstChild) {
                fragment.appendChild(div.firstChild);
            }
            
            range.insertNode(fragment);
            
            // Posicionar cursor após o conteúdo inserido
            range.collapse(false);
            selection.removeAllRanges();
            selection.addRange(range);
            
            this.currentRange = null;
        }

        updateToolbarState() {
            const toolbar = this.element.querySelector('.rich-editor-toolbar');
            const buttons = toolbar.querySelectorAll('[data-command]');
            
            buttons.forEach(btn => {
                const command = btn.dataset.command;
                if (['bold', 'italic', 'underline'].includes(command)) {
                    if (document.queryCommandState(command)) {
                        btn.classList.add('active');
                    } else {
                        btn.classList.remove('active');
                    }
                }
            });
        }

        isVideoUrl(url) {
            return /(?:youtube\.com|youtu\.be|vimeo\.com)/.test(url);
        }

        isImageUrl(url) {
            return /\.(jpg|jpeg|png|gif|webp)$/i.test(url);
        }

        isValidUrl(string) {
            try {
                new URL(string);
                return true;
            } catch (_) {
                return false;
            }
        }

        getVideoEmbedUrl(url) {
            // YouTube
            const youtubeRegex = /(?:youtube\.com\/watch\?v=|youtu\.be\/)([^&\n?#]+)/;
            const youtubeMatch = url.match(youtubeRegex);
            if (youtubeMatch) {
                return `https://www.youtube.com/embed/${youtubeMatch[1]}`;
            }

            // Vimeo
            const vimeoRegex = /vimeo\.com\/(\d+)/;
            const vimeoMatch = url.match(vimeoRegex);
            if (vimeoMatch) {
                return `https://player.vimeo.com/video/${vimeoMatch[1]}`;
            }

            return null;
        }

        // API Pública
        getContent() {
            return this.content.innerHTML;
        }

        setContent(html) {
            this.content.innerHTML = html;
        }

        getText() {
            return this.content.textContent;
        }
    }

    // Funções de carregamento
    function loadCSS(url) {
        return new Promise((resolve) => {
            const link = document.createElement('link');
            link.rel = 'stylesheet';
            link.href = url;
            link.onload = resolve;
            link.onerror = resolve; // Continue mesmo se falhar
            document.head.appendChild(link);
        });
    }

    function loadJS(url) {
        return new Promise((resolve) => {
            const script = document.createElement('script');
            script.src = url;
            script.onload = resolve;
            script.onerror = resolve; // Continue mesmo se falhar
            document.head.appendChild(script);
        });
    }

    function addInlineCSS() {
        const style = document.createElement('style');
        style.textContent = EDITOR_CSS;
        document.head.appendChild(style);
    }

    async function loadDependencies() {
        // Carregar CSS
        await Promise.all(CONFIG.cssUrls.map(loadCSS));
        
        // Carregar JS
        await Promise.all(CONFIG.jsUrls.map(loadJS));
        
        // Adicionar CSS inline
        addInlineCSS();
    }

    function initializeEditors() {
        const elements = document.querySelectorAll('textarea[data-editor="true"], [data-editor="true"]');
        const editors = [];
        
        elements.forEach(el => {
            if (!el.dataset.editorInitialized) {
                const editor = new RichEditor(el);
                editors.push(editor);
                el.dataset.editorInitialized = 'true';
            }
        });
        
        return editors;
    }

    // Função principal de inicialização
    async function init() {
        if (CONFIG.autoLoad) {
            await loadDependencies();
        }
        
        const editors = initializeEditors();
        
        // Expor API global
        window.RichEditor = {
            editors: editors,
            create: (element) => new RichEditor(element),
            getContent: (selector) => {
                const el = typeof selector === 'string' ? document.querySelector(selector) : selector;
                const editor = editors.find(e => e.element === el || e.originalElement === el);
                return editor ? editor.getContent() : '';
            },
            setContent: (selector, content) => {
                const el = typeof selector === 'string' ? document.querySelector(selector) : selector;
                const editor = editors.find(e => e.element === el || e.originalElement === el);
                if (editor) editor.setContent(content);
            },
            getText: (selector) => {
                const el = typeof selector === 'string' ? document.querySelector(selector) : selector;
                const editor = editors.find(e => e.element === el || e.originalElement === el);
                return editor ? editor.getText() : '';
            }
        };
        
        // Trigger evento personalizado
        document.dispatchEvent(new CustomEvent('richEditorReady', { detail: { editors } }));
    }

    // Auto-inicializar quando DOM estiver pronto
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', init);
    } else {
        init();
    }

})();