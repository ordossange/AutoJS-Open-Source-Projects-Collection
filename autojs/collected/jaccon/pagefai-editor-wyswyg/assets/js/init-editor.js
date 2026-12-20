 const editor = document.getElementById('editor');
        const htmlView = document.getElementById('htmlView');
        const alignmentToolbar = document.getElementById('alignmentToolbar');
        let isHtmlMode = false;
        let currentRange = null;
        let commandMenu = null;
        let commandVisible = false;
        let selectedElement = null;
        let isResizing = false;
        
        // Inicialização
        document.addEventListener('DOMContentLoaded', function() {
            setupEditor();
            console.log('✅ Editor avançado carregado!');
        });
        
        function setupEditor() {
            // Eventos do editor
            editor.addEventListener('input', handleInput);
            editor.addEventListener('keydown', handleKeydown);
            editor.addEventListener('click', handleClick);
            editor.addEventListener('paste', handlePaste);
            
            // Criar menu de comandos
            createCommandMenu();
            
            // Setup de redimensionamento de mídia
            setupMediaResize();
            
            // Setup de blocos de código
            setupCodeBlocks();
        }
        
        // === FUNCIONALIDADES DE VIEW HTML ===
        function toggleHtmlView() {
            isHtmlMode = !isHtmlMode;
            const htmlViewBtn = document.getElementById('htmlViewBtn');
            
            if (isHtmlMode) {
                // Mostrar HTML
                htmlView.value = editor.innerHTML;
                editor.style.display = 'none';
                htmlView.style.display = 'block';
                htmlViewBtn.innerHTML = '<i class="fas fa-eye"></i> Visual';
                htmlViewBtn.classList.remove('btn-outline-primary');
                htmlViewBtn.classList.add('btn-primary');
            } else {
                // Mostrar Visual
                editor.innerHTML = htmlView.value;
                editor.style.display = 'block';
                htmlView.style.display = 'none';
                htmlViewBtn.innerHTML = '<i class="fas fa-code"></i> HTML';
                htmlViewBtn.classList.remove('btn-primary');
                htmlViewBtn.classList.add('btn-outline-primary');
                
                // Reconfigurar mídia redimensionável e blocos de código
                setupMediaResize();
                setupCodeBlocks();
            }
        }
        
        // === FUNCIONALIDADES DE ALINHAMENTO ===
        function alignText(alignment) {
            editor.focus();
            document.execCommand('justify' + alignment.charAt(0).toUpperCase() + alignment.slice(1), false, null);
        }
        
        function alignSelected(alignment) {
            if (selectedElement) {
                const alignmentMap = {
                    'left': 'flex-start',
                    'center': 'center', 
                    'right': 'flex-end'
                };
                
                // Para imagens e vídeos, usar container flex
                if (selectedElement.tagName === 'IMG' || selectedElement.tagName === 'IFRAME' || selectedElement.closest('.video-container')) {
                    const container = selectedElement.closest('.media-container') || selectedElement.parentElement;
                    container.style.display = 'flex';
                    container.style.justifyContent = alignmentMap[alignment];
                    container.style.width = '100%';
                } else {
                    // Para outros elementos, usar text-align
                    selectedElement.style.textAlign = alignment;
                }
                
                hideAlignmentToolbar();
            }
        }
        
        function showAlignmentToolbar(element, x, y) {
            selectedElement = element;
            alignmentToolbar.style.left = x + 'px';
            alignmentToolbar.style.top = (y - 40) + 'px';
            alignmentToolbar.classList.add('show');
        }
        
        function hideAlignmentToolbar() {
            alignmentToolbar.classList.remove('show');
            selectedElement = null;
        }
        
        // === BLOCOS DE CÓDIGO ===
        function setupCodeBlocks() {
            const codeBlocks = editor.querySelectorAll('.code-block code[contenteditable="true"]');
            
            codeBlocks.forEach(codeElement => {
                // Remover eventos existentes
                codeElement.removeEventListener('keydown', handleCodeKeydown);
                
                // Adicionar evento de navegação
                codeElement.addEventListener('keydown', handleCodeKeydown);
                
                // Adicionar evento de foco para destacar o bloco
                codeElement.addEventListener('focus', function() {
                    this.closest('.code-block').style.boxShadow = '0 0 0 2px rgba(0, 123, 255, 0.25)';
                });
                
                codeElement.addEventListener('blur', function() {
                    this.closest('.code-block').style.boxShadow = 'none';
                });
            });
        }
        
        function handleCodeKeydown(e) {
            const codeElement = e.target;
            const codeBlock = codeElement.closest('.code-block');
            
            // Se pressionar seta para baixo no final do código, sair do bloco
            if (e.key === 'ArrowDown') {
                const selection = window.getSelection();
                const range = selection.getRangeAt(0);
                const text = codeElement.textContent;
                const cursorPos = range.startOffset;
                
                // Se está no final do texto ou última linha
                if (cursorPos >= text.length - 1 || 
                    (text.substring(cursorPos).indexOf('\n') === -1 && cursorPos > text.lastIndexOf('\n'))) {
                    e.preventDefault();
                    
                    // Focar após o bloco de código
                    const nextElement = codeBlock.nextElementSibling;
                    if (nextElement) {
                        const newRange = document.createRange();
                        const selection = window.getSelection();
                        
                        newRange.setStart(nextElement, 0);
                        newRange.collapse(true);
                        selection.removeAllRanges();
                        selection.addRange(newRange);
                        
                        nextElement.focus();
                    }
                }
            }
            
            // Se pressionar seta para cima no início do código, sair do bloco
            if (e.key === 'ArrowUp') {
                const selection = window.getSelection();
                const range = selection.getRangeAt(0);
                const cursorPos = range.startOffset;
                
                // Se está no início do texto ou primeira linha
                if (cursorPos === 0 || codeElement.textContent.substring(0, cursorPos).indexOf('\n') === -1) {
                    e.preventDefault();
                    
                    // Focar antes do bloco de código
                    const prevElement = codeBlock.previousElementSibling;
                    if (prevElement) {
                        const newRange = document.createRange();
                        const selection = window.getSelection();
                        
                        if (prevElement.textContent) {
                            newRange.setStart(prevElement, prevElement.childNodes.length);
                        } else {
                            newRange.setStart(prevElement, 0);
                        }
                        newRange.collapse(true);
                        selection.removeAllRanges();
                        selection.addRange(newRange);
                        
                        editor.focus();
                    }
                }
            }
            
            // Tab para indentação
            if (e.key === 'Tab') {
                e.preventDefault();
                const selection = window.getSelection();
                const range = selection.getRangeAt(0);
                
                if (e.shiftKey) {
                    // Shift+Tab: remover indentação
                    const text = codeElement.textContent;
                    const beforeCursor = text.substring(0, range.startOffset);
                    const afterCursor = text.substring(range.endOffset);
                    
                    // Encontrar início da linha atual
                    const lineStart = beforeCursor.lastIndexOf('\n') + 1;
                    const currentLine = beforeCursor.substring(lineStart);
                    
                    if (currentLine.startsWith('    ')) {
                        const newText = beforeCursor.substring(0, lineStart) + currentLine.substring(4) + afterCursor;
                        codeElement.textContent = newText;
                        
                        // Reposicionar cursor
                        const newRange = document.createRange();
                        newRange.setStart(codeElement.firstChild, range.startOffset - 4);
                        newRange.collapse(true);
                        selection.removeAllRanges();
                        selection.addRange(newRange);
                    }
                } else {
                    // Tab: adicionar indentação
                    document.execCommand('insertText', false, '    ');
                }
            }
        }

        // === REDIMENSIONAMENTO DE MÍDIA ===
        function setupMediaResize() {
            const mediaElements = editor.querySelectorAll('img, iframe, .video-container');
            
            mediaElements.forEach(element => {
                makeResizable(element);
            });
        }
        
        function makeResizable(element) {
            // Envolver em container se necessário
            if (!element.parentElement.classList.contains('media-container')) {
                const container = document.createElement('div');
                container.className = 'media-container';
                container.style.display = 'inline-block';
                container.style.position = 'relative';
                element.parentElement.insertBefore(container, element);
                container.appendChild(element);
            }
            
            const container = element.parentElement;
            
            // Adicionar classe para hover
            container.classList.add('resizable-media');
            
            // Criar handles de redimensionamento
            const handles = document.createElement('div');
            handles.className = 'resize-handles';
            handles.innerHTML = `
                <div class="resize-handle nw" data-direction="nw"></div>
                <div class="resize-handle ne" data-direction="ne"></div>
                <div class="resize-handle sw" data-direction="sw"></div>
                <div class="resize-handle se" data-direction="se"></div>
            `;
            container.appendChild(handles);
            
            // Eventos de clique para seleção
            container.addEventListener('click', function(e) {
                e.stopPropagation();
                
                // Remover seleção anterior
                document.querySelectorAll('.resizable-media.selected').forEach(el => {
                    el.classList.remove('selected');
                });
                
                // Selecionar atual
                container.classList.add('selected');
                
                // Mostrar toolbar de alinhamento
                const rect = container.getBoundingClientRect();
                showAlignmentToolbar(container, rect.left + rect.width/2 - 50, rect.top);
                
                // Setup resize handles
                setupResizeHandles(container, element);
            });
        }
        
        function setupResizeHandles(container, element) {
            const handles = container.querySelectorAll('.resize-handle');
            
            handles.forEach(handle => {
                handle.addEventListener('mousedown', function(e) {
                    e.preventDefault();
                    e.stopPropagation();
                    
                    isResizing = true;
                    const direction = handle.dataset.direction;
                    const startX = e.clientX;
                    const startY = e.clientY;
                    const startWidth = element.offsetWidth;
                    const startHeight = element.offsetHeight;
                    const aspectRatio = startWidth / startHeight;
                    
                    function handleMouseMove(e) {
                        if (!isResizing) return;
                        
                        const deltaX = e.clientX - startX;
                        const deltaY = e.clientY - startY;
                        
                        let newWidth = startWidth;
                        let newHeight = startHeight;
                        
                        // Calcular nova dimensão baseada na direção
                        if (direction.includes('e')) newWidth = startWidth + deltaX;
                        if (direction.includes('w')) newWidth = startWidth - deltaX;
                        if (direction.includes('s')) newHeight = startHeight + deltaY;
                        if (direction.includes('n')) newHeight = startHeight - deltaY;
                        
                        // Manter proporção
                        if (e.shiftKey) {
                            if (Math.abs(deltaX) > Math.abs(deltaY)) {
                                newHeight = newWidth / aspectRatio;
                            } else {
                                newWidth = newHeight * aspectRatio;
                            }
                        }
                        
                        // Aplicar dimensões mínimas
                        newWidth = Math.max(50, newWidth);
                        newHeight = Math.max(30, newHeight);
                        
                        // Aplicar ao elemento
                        element.style.width = newWidth + 'px';
                        element.style.height = newHeight + 'px';
                        
                        // Para iframes (vídeos), manter proporção do container
                        if (element.tagName === 'IFRAME') {
                            element.parentElement.style.width = newWidth + 'px';
                            element.parentElement.style.height = newHeight + 'px';
                        }
                    }
                    
                    function handleMouseUp() {
                        isResizing = false;
                        document.removeEventListener('mousemove', handleMouseMove);
                        document.removeEventListener('mouseup', handleMouseUp);
                    }
                    
                    document.addEventListener('mousemove', handleMouseMove);
                    document.addEventListener('mouseup', handleMouseUp);
                });
            });
        }
        
        // === COMANDOS SLASH ===
        function createCommandMenu() {
            if (commandMenu) return;
            
            commandMenu = document.createElement('div');
            commandMenu.className = 'position-fixed bg-white border rounded shadow-lg';
            commandMenu.style.cssText = 'z-index: 999999; display: none; min-width: 300px; max-height: 400px; overflow-y: auto;';
            
            commandMenu.innerHTML = `
                <div class="p-2 bg-light border-bottom small text-muted">Comandos disponíveis</div>
                <div class="p-1">
                    <div class="p-2 cursor-pointer hover-bg-light" onclick="executeSlashCommand('h1')">
                        <i class="fas fa-heading me-2"></i> Título H1
                    </div>
                    <div class="p-2 cursor-pointer hover-bg-light" onclick="executeSlashCommand('h2')">
                        <i class="fas fa-heading me-2"></i> Título H2
                    </div>
                    <div class="p-2 cursor-pointer hover-bg-light" onclick="executeSlashCommand('table')">
                        <i class="fas fa-table me-2"></i> Tabela
                    </div>
                    <div class="p-2 cursor-pointer hover-bg-light" onclick="executeSlashCommand('image')">
                        <i class="fas fa-image me-2"></i> Imagem
                    </div>
                    <div class="p-2 cursor-pointer hover-bg-light" onclick="executeSlashCommand('video')">
                        <i class="fas fa-video me-2"></i> Vídeo
                    </div>
                    <div class="p-2 cursor-pointer hover-bg-light" onclick="executeSlashCommand('code')">
                        <i class="fas fa-code me-2"></i> Código
                    </div>
                </div>
            `;
            
            document.body.appendChild(commandMenu);
            
            // Adicionar estilos
            const style = document.createElement('style');
            style.textContent = '.cursor-pointer { cursor: pointer !important; } .hover-bg-light:hover { background-color: #f8f9fa !important; }';
            document.head.appendChild(style);
        }
        
        // === EVENTOS DO EDITOR ===
        function handleInput(e) {
            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                const range = selection.getRangeAt(0);
                const textNode = range.startContainer;
                
                if (textNode && textNode.nodeType === Node.TEXT_NODE) {
                    const text = textNode.textContent || '';
                    const cursorPos = range.startOffset;
                    
                    if (text[cursorPos - 1] === '/' && (!text[cursorPos - 2] || text[cursorPos - 2] === ' ' || text[cursorPos - 2] === '\n')) {
                        currentRange = range.cloneRange();
                        showCommandMenu();
                    } else if (commandVisible) {
                        hideCommandMenu();
                    }
                }
            }
        }
        
        function handleKeydown(e) {
            // Atalhos de teclado
            if (e.ctrlKey || e.metaKey) {
                switch (e.key.toLowerCase()) {
                    case 'b':
                        e.preventDefault();
                        execCommand('bold');
                        break;
                    case 'i':
                        e.preventDefault();
                        execCommand('italic');
                        break;
                    case 'u':
                        e.preventDefault();
                        execCommand('underline');
                        break;
                }
            }
            
            if (commandVisible && e.key === 'Escape') {
                hideCommandMenu();
            }
        }
        
        function handleClick(e) {
            // Esconder toolbar de alinhamento se clicar fora
            if (!e.target.closest('.resizable-media') && !e.target.closest('.alignment-toolbar')) {
                document.querySelectorAll('.resizable-media.selected').forEach(el => {
                    el.classList.remove('selected');
                });
                hideAlignmentToolbar();
            }
            
            // Esconder menu de comandos
            if (commandVisible) {
                hideCommandMenu();
            }
        }
        
        function handlePaste(e) {
            // Interceptar paste para tratar URLs de mídia
            const text = (e.clipboardData || window.clipboardData).getData('text/plain');
            
            if (isVideoUrl(text)) {
                e.preventDefault();
                insertVideoFromUrl(text);
            } else if (isImageUrl(text)) {
                e.preventDefault();
                insertImageFromUrl(text);
            }
        }
        
        // === FUNÇÕES DE COMANDO ===
        function execCommand(command) {
            editor.focus();
            document.execCommand(command, false, null);
        }
        
        function insertHeading(tag) {
            editor.focus();
            const html = `<${tag}>${tag === 'h1' ? 'Título Principal' : 'Subtítulo'}</${tag}>`;
            document.execCommand('insertHTML', false, html);
        }
        
        function insertTable() {
            editor.focus();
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
                    </tbody>
                </table>
            `;
            document.execCommand('insertHTML', false, tableHTML);
        }
        
        function insertImage() {
            const url = prompt('URL da imagem:');
            if (url) {
                insertImageFromUrl(url);
            }
        }
        
        function insertImageFromUrl(url) {
            editor.focus();
            const imageHTML = `
                <div class="media-container" style="display: inline-block; position: relative; margin: 1rem 0;">
                    <img src="${url}" alt="Imagem" style="max-width: 100%; height: auto; border-radius: 4px;" />
                </div>
            `;
            document.execCommand('insertHTML', false, imageHTML);
            
            // Setup resize para nova imagem
            setTimeout(() => {
                setupMediaResize();
            }, 100);
        }
        
        function insertVideo() {
            const url = prompt('URL do vídeo (YouTube ou Vimeo):');
            if (url) {
                insertVideoFromUrl(url);
            }
        }
        
        function insertVideoFromUrl(url) {
            editor.focus();
            let embedUrl = '';
            
            // YouTube
            const youtubeMatch = url.match(/(?:youtube\.com\/watch\?v=|youtu\.be\/)([^&\n?#]+)/);
            if (youtubeMatch) {
                embedUrl = `https://www.youtube.com/embed/${youtubeMatch[1]}`;
            }
            
            // Vimeo
            const vimeoMatch = url.match(/vimeo\.com\/(\d+)/);
            if (vimeoMatch) {
                embedUrl = `https://player.vimeo.com/video/${vimeoMatch[1]}`;
            }
            
            if (embedUrl) {
                const videoHTML = `
                    <div class="media-container video-container" style="position: relative; width: 560px; height: 315px; margin: 1rem 0; border-radius: 8px; overflow: hidden;">
                        <iframe src="${embedUrl}" style="width: 100%; height: 100%; border: none;" allowfullscreen></iframe>
                    </div>
                `;
                document.execCommand('insertHTML', false, videoHTML);
                
                // Setup resize para novo vídeo
                setTimeout(() => {
                    setupMediaResize();
                }, 100);
            }
        }
        
        function insertCode() {
            editor.focus();
            const codeHTML = `
                <div class="code-block" style="background: #1e1e1e; border-radius: 8px; margin: 1rem 0; padding: 0; overflow: hidden; border: 1px solid #333;" contenteditable="false">
                    <div style="background: #2d2d2d; padding: 8px 16px; font-size: 12px; color: #888; border-bottom: 1px solid #333;">
                        Código
                    </div>
                    <pre style="margin: 0; padding: 16px; background: #1e1e1e; color: #f8f8f2; font-family: 'Courier New', Consolas, monospace; font-size: 14px; line-height: 1.4; overflow-x: auto; white-space: pre-wrap;"><code contenteditable="true" style="outline: none; background: transparent; color: inherit;">// Digite seu código aqui
console.log('Hello, World!');</code></pre>
                </div>
                <div><br></div>
            `;
            document.execCommand('insertHTML', false, codeHTML);
            
            // Configurar eventos para o bloco de código
            setTimeout(() => {
                setupCodeBlocks();
            }, 100);
        }
        
        // === COMANDOS SLASH ===
        function showCommandMenu() {
            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                const range = selection.getRangeAt(0);
                const rect = range.getBoundingClientRect();
                
                commandMenu.style.left = rect.left + 'px';
                commandMenu.style.top = (rect.bottom + 5) + 'px';
                commandMenu.style.display = 'block';
                commandVisible = true;
            }
        }
        
        function hideCommandMenu() {
            if (commandMenu) {
                commandMenu.style.display = 'none';
                commandVisible = false;
            }
        }
        
        function removeSlashCommand() {
            if (currentRange) {
                const selection = window.getSelection();
                selection.removeAllRanges();
                selection.addRange(currentRange);
                
                const range = currentRange.cloneRange();
                range.setStart(range.startContainer, Math.max(0, range.startOffset - 1));
                range.deleteContents();
                selection.removeAllRanges();
                selection.addRange(range);
            }
        }
        
        function executeSlashCommand(command) {
            removeSlashCommand();
            hideCommandMenu();
            
            switch (command) {
                case 'h1':
                    insertHeading('h1');
                    break;
                case 'h2':
                    insertHeading('h2');
                    break;
                case 'table':
                    insertTable();
                    break;
                case 'image':
                    insertImage();
                    break;
                case 'video':
                    insertVideo();
                    break;
                case 'code':
                    insertCode();
                    break;
            }
        }
        
        // === UTILITÁRIOS ===
        function isVideoUrl(url) {
            return /(?:youtube\.com\/watch\?v=|youtu\.be\/|vimeo\.com\/)/.test(url);
        }
        
        function isImageUrl(url) {
            return /\.(jpg|jpeg|png|gif|webp)$/i.test(url);
        }
        
        // Fechar menus ao clicar fora
        document.addEventListener('click', function(e) {
            if (commandVisible && !commandMenu.contains(e.target)) {
                hideCommandMenu();
            }
        });
        
        console.log('🚀 Editor avançado com todas as funcionalidades carregado!');