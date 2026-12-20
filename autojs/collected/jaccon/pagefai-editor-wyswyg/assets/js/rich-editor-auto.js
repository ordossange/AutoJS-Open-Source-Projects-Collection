// Rich Editor Auto-Initialization
// This script automatically converts elements with data-editor="true" into rich editors

(function() {
    'use strict';

    // Check if the script is already loaded
    if (window.RichEditorAutoInit) {
        return;
    }

    window.RichEditorAutoInit = true;

    // Editor template HTML
    const EDITOR_TEMPLATE = `
        <div class="rich-editor-embedded">
            <!-- Toolbar -->
            <div class="bg-light border-bottom">
                <div class="toolbar p-2">
                    <div class="btn-group me-2" role="group">
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="execCommand('bold')" title="Negrito (Ctrl+B)">
                            <i class="fas fa-bold"></i>
                        </button>
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="execCommand('italic')" title="Itálico (Ctrl+I)">
                            <i class="fas fa-italic"></i>
                        </button>
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="execCommand('underline')" title="Sublinhado (Ctrl+U)">
                            <i class="fas fa-underline"></i>
                        </button>
                    </div>
                    
                    <div class="btn-group me-2" role="group">
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="insertTable()" title="Inserir Tabela">
                            <i class="fas fa-table"></i>
                        </button>
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="insertImage()" title="Inserir Imagem">
                            <i class="fas fa-image"></i>
                        </button>
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="insertVideo()" title="Inserir Vídeo">
                            <i class="fas fa-video"></i>
                        </button>
                    </div>

                    <div class="btn-group me-2" role="group">
                        <select class="form-select form-select-sm" onchange="formatBlock(this.value)" style="width: auto;">
                            <option value="">Formato</option>
                            <option value="h1">Título 1</option>
                            <option value="h2">Título 2</option>
                            <option value="h3">Título 3</option>
                            <option value="p">Parágrafo</option>
                        </select>
                    </div>

                    <div class="btn-group" role="group">
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="execCommand('insertUnorderedList')" title="Lista">
                            <i class="fas fa-list-ul"></i>
                        </button>
                        <button type="button" class="btn btn-outline-secondary btn-sm" onclick="execCommand('insertOrderedList')" title="Lista Numerada">
                            <i class="fas fa-list-ol"></i>
                        </button>
                    </div>
                </div>
            </div>

            <!-- Editor Area -->
            <div class="editor-container">
                <div class="editor-content" contenteditable="true" spellcheck="false">
                    <p>Digite aqui seu conteúdo... Use "/" para comandos rápidos!</p>
                </div>
                
                <!-- Command Menu (Notion Style) -->
                <div class="command-menu d-none">
                    <div class="command-menu-header">
                        <small class="text-muted">Comandos disponíveis</small>
                    </div>
                    <div class="command-menu-items">
                        <div class="command-item" data-command="heading1">
                            <i class="fas fa-heading"></i>
                            <div>
                                <div>Título 1</div>
                                <small class="text-muted">Título principal</small>
                            </div>
                        </div>
                        <div class="command-item" data-command="heading2">
                            <i class="fas fa-heading"></i>
                            <div>
                                <div>Título 2</div>
                                <small class="text-muted">Subtítulo</small>
                            </div>
                        </div>
                        <div class="command-item" data-command="table">
                            <i class="fas fa-table"></i>
                            <div>
                                <div>Tabela</div>
                                <small class="text-muted">Inserir uma tabela</small>
                            </div>
                        </div>
                        <div class="command-item" data-command="image">
                            <i class="fas fa-image"></i>
                            <div>
                                <div>Imagem</div>
                                <small class="text-muted">Inserir uma imagem</small>
                            </div>
                        </div>
                        <div class="command-item" data-command="video">
                            <i class="fas fa-video"></i>
                            <div>
                                <div>Vídeo</div>
                                <small class="text-muted">YouTube ou Vimeo</small>
                            </div>
                        </div>
                        <div class="command-item" data-command="divider">
                            <i class="fas fa-minus"></i>
                            <div>
                                <div>Divisor</div>
                                <small class="text-muted">Linha horizontal</small>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    `;

    // Modals HTML
    const MODALS_HTML = `
        <!-- Modal para inserir imagem -->
        <div class="modal fade" id="imageModal" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title">Inserir Imagem</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <div class="mb-3">
                            <label for="imageUrl" class="form-label">URL da Imagem</label>
                            <input type="url" class="form-control" id="imageUrl" placeholder="https://exemplo.com/imagem.jpg" required>
                            <div class="form-text">Insira a URL completa da imagem (ex: https://exemplo.com/imagem.jpg)</div>
                        </div>
                        <div class="mb-3">
                            <label for="imageAlt" class="form-label">Texto Alternativo</label>
                            <input type="text" class="form-control" id="imageAlt" placeholder="Descrição da imagem">
                            <div class="form-text">Texto para acessibilidade e quando a imagem não carregar</div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                        <button type="button" class="btn btn-primary" onclick="insertImageFromModal()">Inserir</button>
                    </div>
                </div>
            </div>
        </div>

        <!-- Modal para inserir vídeo -->
        <div class="modal fade" id="videoModal" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title">Inserir Vídeo</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <div class="mb-3">
                            <label for="videoUrl" class="form-label">URL do Vídeo</label>
                            <input type="url" class="form-control" id="videoUrl" placeholder="https://youtube.com/watch?v=... ou https://vimeo.com/...">
                            <div class="form-text">Suportamos YouTube e Vimeo</div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                        <button type="button" class="btn btn-primary" onclick="insertVideoFromModal()">Inserir</button>
                    </div>
                </div>
            </div>
        </div>

        <!-- Modal para inserir tabela -->
        <div class="modal fade" id="tableModal" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title">Inserir Tabela</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <div class="row">
                            <div class="col-6">
                                <label for="tableRows" class="form-label">Linhas</label>
                                <input type="number" class="form-control" id="tableRows" value="3" min="1" max="20">
                            </div>
                            <div class="col-6">
                                <label for="tableCols" class="form-label">Colunas</label>
                                <input type="number" class="form-control" id="tableCols" value="3" min="1" max="10">
                            </div>
                        </div>
                        <div class="mt-3">
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" id="tableHeader" checked>
                                <label class="form-check-label" for="tableHeader">
                                    Incluir cabeçalho
                                </label>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                        <button type="button" class="btn btn-primary" onclick="insertTableFromModal()">Inserir</button>
                    </div>
                </div>
            </div>
        </div>
    `;

    // Store multiple editor instances
    window.richEditorInstances = [];
    let modalsAdded = false;

    // Function to load required dependencies
    function loadDependencies(callback) {
        const dependencies = [
            {
                type: 'css',
                url: 'https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css'
            },
            {
                type: 'css',
                url: 'https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'
            },
            {
                type: 'js',
                url: 'https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js'
            }
        ];

        let loadedCount = 0;
        const totalDeps = dependencies.length;

        dependencies.forEach(dep => {
            if (dep.type === 'css') {
                const link = document.createElement('link');
                link.rel = 'stylesheet';
                link.href = dep.url;
                link.onload = () => {
                    loadedCount++;
                    if (loadedCount === totalDeps) callback();
                };
                document.head.appendChild(link);
            } else if (dep.type === 'js') {
                const script = document.createElement('script');
                script.src = dep.url;
                script.onload = () => {
                    loadedCount++;
                    if (loadedCount === totalDeps) callback();
                };
                document.head.appendChild(script);
            }
        });
    }

    // Function to add CSS styles
    function addEditorStyles() {
        if (document.getElementById('rich-editor-styles')) return;

        const style = document.createElement('style');
        style.id = 'rich-editor-styles';
        style.textContent = `
            /* Auto-loaded Editor Styles - Border Radius no elemento principal */
            [data-editor="true"] {
                border-radius: 15px;
                overflow: hidden;
                box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
                background: white;
                margin: 20px 0;
                display: block;
                width: 100%;
            }
            
            /* Estilos para quando substitui textarea */
            [data-editor="true"].form-control {
                padding: 0;
                border: none;
                box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
            }
            
            .rich-editor-embedded .editor-container {
                position: relative;
                min-height: 400px;
                background: white;
                margin: 0;
            }

            .rich-editor-embedded .editor-content {
                min-height: 400px;
                padding: 20px;
                font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
                font-size: 16px;
                line-height: 1.6;
                background: white;
                border: none;
                outline: none;
            }

            .rich-editor-embedded .toolbar {
                background: white;
                border-bottom: 1px solid #e9ecef;
                box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
            }

            .rich-editor-embedded .toolbar .btn {
                border-radius: 4px;
                margin-right: 2px;
            }

            .rich-editor-embedded .toolbar .btn:hover {
                background-color: #f8f9fa;
                border-color: #dee2e6;
            }

            .rich-editor-embedded .toolbar .btn.active {
                background-color: #0d6efd;
                color: white;
                border-color: #0d6efd;
            }

            .rich-editor-embedded .command-menu {
                position: absolute;
                background: white;
                border: 1px solid #dee2e6;
                border-radius: 8px;
                box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
                min-width: 300px;
                max-height: 400px;
                overflow-y: auto;
                z-index: 1050;
            }

            .rich-editor-embedded .command-menu-header {
                padding: 8px 12px;
                border-bottom: 1px solid #e9ecef;
                background: #f8f9fa;
                border-radius: 8px 8px 0 0;
            }

            .rich-editor-embedded .command-menu-items {
                padding: 4px 0;
            }

            .rich-editor-embedded .command-item {
                display: flex;
                align-items: center;
                padding: 8px 12px;
                cursor: pointer;
                transition: background-color 0.2s;
            }

            .rich-editor-embedded .command-item:hover {
                background-color: #f8f9fa;
            }

            .rich-editor-embedded .command-item.selected {
                background-color: #e7f3ff;
            }

            .rich-editor-embedded .command-item i {
                width: 20px;
                margin-right: 12px;
                color: #6c757d;
            }

            .rich-editor-embedded .command-item > div {
                flex: 1;
            }

            .rich-editor-embedded .command-item small {
                display: block;
                font-size: 0.75rem;
            }
        `;
        document.head.appendChild(style);
    }

    // Function to initialize a single editor
    function initializeEditor(element) {
        // Store original content if it's a textarea
        let originalContent = '';
        let placeholder = 'Digite aqui seu conteúdo... Use "/" para comandos rápidos!';
        
        if (element.tagName.toLowerCase() === 'textarea') {
            originalContent = element.value || '';
            placeholder = element.placeholder || placeholder;
            
            // Create a new div to replace the textarea
            const newDiv = document.createElement('div');
            newDiv.setAttribute('data-editor', 'true');
            newDiv.setAttribute('data-editor-initialized', 'true');
            
            // Copy classes and styles from textarea
            if (element.className) {
                newDiv.className = element.className;
            }
            if (element.style.cssText) {
                newDiv.style.cssText = element.style.cssText;
            }
            
            // Replace textarea with div
            element.parentNode.replaceChild(newDiv, element);
            element = newDiv;
        }
        
        // Replace element content with editor HTML
        element.innerHTML = EDITOR_TEMPLATE;
        
        // Get the editor content div
        const editorContent = element.querySelector('.editor-content');
        const commandMenu = element.querySelector('.command-menu');
        
        // Set initial content
        if (originalContent) {
            editorContent.innerHTML = originalContent;
        } else {
            editorContent.innerHTML = `<p>${placeholder}</p>`;
        }
        
        // Create a simplified editor instance
        const editorInstance = {
            element: element,
            editor: editorContent,
            commandMenu: commandMenu,
            commandMenuVisible: false,
            selectedCommandIndex: 0,
            currentRange: null,
            commands: [
                { name: 'heading1', icon: 'fas fa-heading', title: 'Título 1', description: 'Título principal' },
                { name: 'heading2', icon: 'fas fa-heading', title: 'Título 2', description: 'Subtítulo' },
                { name: 'table', icon: 'fas fa-table', title: 'Tabela', description: 'Inserir uma tabela' },
                { name: 'image', icon: 'fas fa-image', title: 'Imagem', description: 'Inserir uma imagem' },
                { name: 'video', icon: 'fas fa-video', title: 'Vídeo', description: 'YouTube ou Vimeo' },
                { name: 'divider', icon: 'fas fa-minus', title: 'Divisor', description: 'Linha horizontal' }
            ]
        };

        // Store instance
        window.richEditorInstances.push(editorInstance);

        // Initialize editor functionality (simplified version)
        setupEditorEvents(editorInstance);
        
        return editorInstance;
    }

    // Simplified event setup
    function setupEditorEvents(instance) {
        const { editor, commandMenu } = instance;

        // Basic input handling for slash commands
        editor.addEventListener('input', (e) => {
            const selection = window.getSelection();
            if (selection.rangeCount > 0) {
                const range = selection.getRangeAt(0);
                const textNode = range.startContainer;
                
                if (textNode.nodeType === Node.TEXT_NODE) {
                    const text = textNode.textContent;
                    const cursorPos = range.startOffset;
                    
                    if (text[cursorPos - 1] === '/') {
                        instance.currentRange = range.cloneRange();
                        showCommandMenu(instance);
                    } else if (instance.commandMenuVisible && text[cursorPos - 1] !== '/') {
                        const beforeCursor = text.substring(0, cursorPos);
                        if (!beforeCursor.endsWith('/')) {
                            hideCommandMenu(instance);
                        }
                    }
                }
            }
        });

        // Command menu events
        const commandItems = commandMenu.querySelectorAll('.command-item');
        commandItems.forEach((item, index) => {
            item.addEventListener('click', () => {
                const command = item.dataset.command;
                executeCommand(instance, command);
                hideCommandMenu(instance);
            });
        });

        // Hide menu on outside click
        document.addEventListener('click', (e) => {
            if (!commandMenu.contains(e.target) && !editor.contains(e.target)) {
                hideCommandMenu(instance);
            }
        });
    }

    // Simplified command execution
    function executeCommand(instance, command) {
        removeSlashCommand(instance);

        switch (command) {
            case 'heading1':
                formatBlock(instance, 'h1');
                break;
            case 'heading2':
                formatBlock(instance, 'h2');
                break;
            case 'table':
                insertTable(instance);
                break;
            case 'image':
                insertImage(instance);
                break;
            case 'video':
                insertVideo(instance);
                break;
            case 'divider':
                insertHTML(instance, '<hr>');
                break;
        }
    }

    // Helper functions
    function showCommandMenu(instance) {
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            const rect = range.getBoundingClientRect();
            
            instance.commandMenu.style.left = `${rect.left}px`;
            instance.commandMenu.style.top = `${rect.bottom + window.scrollY + 5}px`;
            instance.commandMenu.classList.remove('d-none');
            instance.commandMenuVisible = true;
        }
    }

    function hideCommandMenu(instance) {
        instance.commandMenu.classList.add('d-none');
        instance.commandMenuVisible = false;
    }

    function removeSlashCommand(instance) {
        if (instance.currentRange) {
            const selection = window.getSelection();
            selection.removeAllRanges();
            selection.addRange(instance.currentRange);
            
            const range = instance.currentRange.cloneRange();
            try {
                range.setStart(range.startContainer, Math.max(0, range.startOffset - 1));
                range.deleteContents();
                selection.removeAllRanges();
                selection.addRange(range);
            } catch (e) {
                console.log('Error removing slash:', e);
            }
        }
    }

    function formatBlock(instance, tag) {
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            const element = document.createElement(tag);
            element.textContent = tag === 'h1' ? 'Título Principal' : 'Subtítulo';
            
            range.deleteContents();
            range.insertNode(element);
            range.selectNodeContents(element);
            range.collapse(false);
            selection.removeAllRanges();
            selection.addRange(range);
        }
    }

    function insertHTML(instance, html) {
        if (instance.currentRange) {
            const selection = window.getSelection();
            selection.removeAllRanges();
            selection.addRange(instance.currentRange);
        }
        
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            range.deleteContents();
            
            const div = document.createElement('div');
            div.innerHTML = html;
            
            while (div.firstChild) {
                range.insertNode(div.firstChild);
            }
        }
        
        instance.currentRange = null;
    }

    function insertTable(instance) {
        const tableHTML = `
            <table class="table table-bordered">
                <tbody>
                    <tr><th>Cabeçalho 1</th><th>Cabeçalho 2</th><th>Cabeçalho 3</th></tr>
                    <tr><td>Célula</td><td>Célula</td><td>Célula</td></tr>
                    <tr><td>Célula</td><td>Célula</td><td>Célula</td></tr>
                </tbody>
            </table>
        `;
        insertHTML(instance, tableHTML);
    }

    function insertImage(instance) {
        const url = prompt('URL da imagem:');
        if (url) {
            const imageHTML = `<img src="${url}" alt="Imagem" class="img-fluid">`;
            insertHTML(instance, imageHTML);
        }
    }

    function insertVideo(instance) {
        const url = prompt('URL do vídeo (YouTube ou Vimeo):');
        if (url) {
            const embedUrl = getVideoEmbedUrl(url);
            if (embedUrl) {
                const videoHTML = `
                    <div class="video-container" style="position: relative; width: 100%; padding-bottom: 56.25%; height: 0; margin: 1rem 0; border-radius: 8px; overflow: hidden;">
                        <iframe src="${embedUrl}" style="position: absolute; top: 0; left: 0; width: 100%; height: 100%; border: none;" allowfullscreen></iframe>
                    </div>
                `;
                insertHTML(instance, videoHTML);
            }
        }
    }

    function getVideoEmbedUrl(url) {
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

    // Main initialization function
    function initializeRichEditors() {
        // Add modals to body if not already added
        if (!modalsAdded) {
            document.body.insertAdjacentHTML('beforeend', MODALS_HTML);
            modalsAdded = true;
        }

        // Add editor styles
        addEditorStyles();

        // Find all elements with data-editor="true" (including textareas and divs)
        const editorElements = document.querySelectorAll('[data-editor="true"]');
        
        editorElements.forEach(element => {
            // Only initialize if not already initialized
            if (!element.dataset.editorInitialized) {
                initializeEditor(element);
                // Note: for textareas, the element reference changes, so we mark it in the initializeEditor function
                if (element.tagName.toLowerCase() !== 'textarea') {
                    element.dataset.editorInitialized = 'true';
                }
            }
        });
    }

    // Auto-initialize when DOM is ready
    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', () => {
            loadDependencies(initializeRichEditors);
        });
    } else {
        loadDependencies(initializeRichEditors);
    }

    // Expose initialization function globally
    window.initializeRichEditors = initializeRichEditors;
    
    // Utility functions for getting/setting editor content
    window.getEditorContent = function(editorElement) {
        if (typeof editorElement === 'string') {
            editorElement = document.querySelector(editorElement);
        }
        const contentDiv = editorElement.querySelector('.editor-content');
        return contentDiv ? contentDiv.innerHTML : '';
    };
    
    window.setEditorContent = function(editorElement, content) {
        if (typeof editorElement === 'string') {
            editorElement = document.querySelector(editorElement);
        }
        const contentDiv = editorElement.querySelector('.editor-content');
        if (contentDiv) {
            contentDiv.innerHTML = content;
        }
    };
    
    window.getEditorText = function(editorElement) {
        if (typeof editorElement === 'string') {
            editorElement = document.querySelector(editorElement);
        }
        const contentDiv = editorElement.querySelector('.editor-content');
        return contentDiv ? contentDiv.textContent : '';
    };

})();