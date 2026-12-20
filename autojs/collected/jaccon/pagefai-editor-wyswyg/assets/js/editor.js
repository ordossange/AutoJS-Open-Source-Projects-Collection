// Editor Rico - JavaScript
class RichEditor {
    constructor() {
        this.editor = document.getElementById('editor');
        this.commandMenu = document.getElementById('commandMenu');
        this.currentRange = null;
        this.commandMenuVisible = false;
        this.selectedCommandIndex = 0;
        this.commands = [
            { name: 'heading1', icon: 'fas fa-heading', title: 'Título 1', description: 'Título principal' },
            { name: 'heading2', icon: 'fas fa-heading', title: 'Título 2', description: 'Subtítulo' },
            { name: 'table', icon: 'fas fa-table', title: 'Tabela', description: 'Inserir uma tabela' },
            { name: 'image', icon: 'fas fa-image', title: 'Imagem', description: 'Inserir uma imagem' },
            { name: 'video', icon: 'fas fa-video', title: 'Vídeo', description: 'YouTube ou Vimeo' },
            { name: 'divider', icon: 'fas fa-minus', title: 'Divisor', description: 'Linha horizontal' }
        ];
        
        this.init();
    }

    init() {
        this.setupEventListeners();
        this.setupKeyboardShortcuts();
        this.setupCommandMenu();
    }

    setupEventListeners() {
        // Editor events
        this.editor.addEventListener('input', this.handleInput.bind(this));
        this.editor.addEventListener('keydown', this.handleKeyDown.bind(this));
        this.editor.addEventListener('paste', this.handlePaste.bind(this));
        
        // Click outside to close command menu
        document.addEventListener('click', (e) => {
            if (!this.commandMenu.contains(e.target) && !this.editor.contains(e.target)) {
                this.hideCommandMenu();
            }
        });
    }

    setupKeyboardShortcuts() {
        this.editor.addEventListener('keydown', (e) => {
            // Basic formatting shortcuts
            if (e.ctrlKey || e.metaKey) {
                switch (e.key.toLowerCase()) {
                    case 'b':
                        e.preventDefault();
                        this.execCommand('bold');
                        break;
                    case 'i':
                        e.preventDefault();
                        this.execCommand('italic');
                        break;
                    case 'u':
                        e.preventDefault();
                        this.execCommand('underline');
                        break;
                    case 's':
                        e.preventDefault();
                        this.saveContent();
                        break;
                }
            }
        });
    }

    setupCommandMenu() {
        // Add click listeners to command items
        const commandItems = this.commandMenu.querySelectorAll('.command-item');
        commandItems.forEach((item, index) => {
            item.addEventListener('click', () => {
                const command = item.dataset.command;
                this.executeCommand(command);
                this.hideCommandMenu();
            });

            item.addEventListener('mouseenter', () => {
                this.selectedCommandIndex = index;
                this.updateCommandSelection();
            });
        });
    }

    handleInput(e) {
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            const textNode = range.startContainer;
            
            if (textNode.nodeType === Node.TEXT_NODE) {
                const text = textNode.textContent;
                const cursorPos = range.startOffset;
                
                // Check for "/" command trigger
                if (text[cursorPos - 1] === '/') {
                    this.currentRange = range.cloneRange();
                    this.showCommandMenu();
                } else if (this.commandMenuVisible && text[cursorPos - 1] !== '/') {
                    // Hide menu if user continues typing after /
                    const beforeCursor = text.substring(0, cursorPos);
                    if (!beforeCursor.endsWith('/')) {
                        this.hideCommandMenu();
                    }
                }
            }
        }
    }

    handleKeyDown(e) {
        if (this.commandMenuVisible) {
            switch (e.key) {
                case 'ArrowDown':
                    e.preventDefault();
                    this.selectedCommandIndex = Math.min(this.selectedCommandIndex + 1, this.commands.length - 1);
                    this.updateCommandSelection();
                    break;
                case 'ArrowUp':
                    e.preventDefault();
                    this.selectedCommandIndex = Math.max(this.selectedCommandIndex - 1, 0);
                    this.updateCommandSelection();
                    break;
                case 'Enter':
                    e.preventDefault();
                    const selectedCommand = this.commands[this.selectedCommandIndex];
                    this.executeCommand(selectedCommand.name);
                    this.hideCommandMenu();
                    break;
                case 'Escape':
                    e.preventDefault();
                    this.hideCommandMenu();
                    break;
            }
        }
    }

    handlePaste(e) {
        e.preventDefault();
        const text = (e.clipboardData || window.clipboardData).getData('text/plain');
        
        // Check if it's a YouTube or Vimeo URL
        if (this.isVideoUrl(text)) {
            this.insertVideo(text);
        } else if (this.isImageUrl(text)) {
            this.insertImageUrl(text);
        } else {
            // Insert as plain text
            document.execCommand('insertText', false, text);
        }
    }



    getCursorPosition() {
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            return range.startOffset;
        }
        return 0;
    }

    saveCurrentRange() {
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            this.currentRange = selection.getRangeAt(0).cloneRange();
        }
    }

    restoreRange() {
        if (this.currentRange) {
            const selection = window.getSelection();
            selection.removeAllRanges();
            selection.addRange(this.currentRange);
        }
    }

    showCommandMenu() {
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            this.currentRange = range.cloneRange();
            
            // Get position for menu
            const rect = range.getBoundingClientRect();
            const editorRect = this.editor.getBoundingClientRect();
            
            this.commandMenu.style.left = `${rect.left}px`;
            this.commandMenu.style.top = `${rect.bottom + window.scrollY + 5}px`;
            this.commandMenu.classList.remove('d-none');
            this.commandMenu.classList.add('show');
            this.commandMenuVisible = true;
            this.selectedCommandIndex = 0;
            this.updateCommandSelection();
        }
    }

    hideCommandMenu() {
        this.commandMenu.classList.add('d-none');
        this.commandMenu.classList.remove('show');
        this.commandMenuVisible = false;
    }

    updateCommandSelection() {
        const items = this.commandMenu.querySelectorAll('.command-item');
        items.forEach((item, index) => {
            if (index === this.selectedCommandIndex) {
                item.classList.add('selected');
            } else {
                item.classList.remove('selected');
            }
        });
    }

    executeCommand(command) {
        // Remove the "/" character
        this.removeSlashCommand();

        switch (command) {
            case 'heading1':
                this.formatBlock('h1');
                break;
            case 'heading2':
                this.formatBlock('h2');
                break;
            case 'table':
                this.showModal('tableModal');
                break;
            case 'image':
                this.showModal('imageModal');
                break;
            case 'video':
                this.showModal('videoModal');
                break;
            case 'divider':
                this.insertDivider();
                break;
        }
    }

    removeSlashCommand() {
        if (this.currentRange) {
            // Restore the saved range
            const selection = window.getSelection();
            selection.removeAllRanges();
            selection.addRange(this.currentRange);
            
            // Move back one character to select the "/"
            const range = this.currentRange.cloneRange();
            try {
                range.setStart(range.startContainer, Math.max(0, range.startOffset - 1));
                range.deleteContents();
                
                // Update cursor position
                selection.removeAllRanges();
                selection.addRange(range);
            } catch (e) {
                console.log('Error removing slash:', e);
            }
        }
    }

    execCommand(command, value = null) {
        document.execCommand(command, false, value);
        this.updateToolbarState();
    }

    formatBlock(tag) {
        // First restore the range where the command was triggered
        this.restoreRange();
        
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            const element = document.createElement(tag);
            
            // Get current text or use default
            const selectedText = selection.toString();
            element.textContent = selectedText || (tag === 'h1' ? 'Título Principal' : tag === 'h2' ? 'Subtítulo' : 'Título');
            
            // Replace selection with new element
            range.deleteContents();
            range.insertNode(element);
            
            // Position cursor at end of new element
            range.selectNodeContents(element);
            range.collapse(false);
            selection.removeAllRanges();
            selection.addRange(range);
        }
    }

    insertTable(rows = 3, cols = 3, hasHeader = true) {
        let tableHTML = '<table class="table table-bordered"><tbody>';
        
        for (let i = 0; i < rows; i++) {
            tableHTML += '<tr>';
            for (let j = 0; j < cols; j++) {
                if (i === 0 && hasHeader) {
                    tableHTML += '<th>Cabeçalho ' + (j + 1) + '</th>';
                } else {
                    tableHTML += '<td>Célula</td>';
                }
            }
            tableHTML += '</tr>';
        }
        
        tableHTML += '</tbody></table>';
        this.insertHTML(tableHTML);
    }

    insertImageUrl(url, alt = 'Imagem') {
        const imageHTML = `<img src="${url}" alt="${alt}" class="img-fluid">`;
        this.insertHTML(imageHTML);
    }

    insertVideo(url) {
        const embedUrl = this.getVideoEmbedUrl(url);
        if (embedUrl) {
            const videoHTML = `
                <div class="video-container">
                    <iframe src="${embedUrl}" allowfullscreen></iframe>
                </div>
            `;
            this.insertHTML(videoHTML);
        }
    }

    insertDivider() {
        this.insertHTML('<hr>');
    }

    insertHTML(html) {
        // Restore range if coming from command menu
        if (this.currentRange) {
            this.restoreRange();
        }
        
        const selection = window.getSelection();
        if (selection.rangeCount > 0) {
            const range = selection.getRangeAt(0);
            range.deleteContents();
            
            const div = document.createElement('div');
            div.innerHTML = html;
            
            let lastNode = null;
            while (div.firstChild) {
                lastNode = div.firstChild;
                range.insertNode(lastNode);
            }
            
            // Position cursor after inserted content
            if (lastNode) {
                range.setStartAfter(lastNode);
                range.collapse(true);
                selection.removeAllRanges();
                selection.addRange(range);
            }
        }
        
        // Clear the saved range
        this.currentRange = null;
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

    isVideoUrl(url) {
        return /(?:youtube\.com|youtu\.be|vimeo\.com)/.test(url);
    }

    isImageUrl(url) {
        return /\.(jpg|jpeg|png|gif|webp)$/i.test(url);
    }

    showModal(modalId) {
        const modal = new bootstrap.Modal(document.getElementById(modalId));
        modal.show();
    }

    hideModal(modalId) {
        const modal = bootstrap.Modal.getInstance(document.getElementById(modalId));
        if (modal) {
            modal.hide();
        }
    }

    updateToolbarState() {
        // Update toolbar button states based on current selection
        const commands = ['bold', 'italic', 'underline'];
        commands.forEach(command => {
            const button = document.querySelector(`[onclick="execCommand('${command}')"]`);
            if (button) {
                if (document.queryCommandState(command)) {
                    button.classList.add('active');
                } else {
                    button.classList.remove('active');
                }
            }
        });
    }

    saveContent() {
        const content = this.editor.innerHTML;
        localStorage.setItem('editorContent', content);
        
        // Show success message
        this.showNotification('Conteúdo salvo com sucesso!', 'success');
    }

    loadContent() {
        const content = localStorage.getItem('editorContent');
        if (content) {
            this.editor.innerHTML = content;
        }
    }

    exportHTML() {
        const content = this.editor.innerHTML;
        const blob = new Blob([content], { type: 'text/html' });
        const url = URL.createObjectURL(blob);
        
        const a = document.createElement('a');
        a.href = url;
        a.download = 'editor-content.html';
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
        URL.revokeObjectURL(url);
        
        this.showNotification('HTML exportado com sucesso!', 'success');
    }

    showNotification(message, type = 'info') {
        const notification = document.createElement('div');
        notification.className = `alert alert-${type} position-fixed`;
        notification.style.cssText = 'top: 20px; right: 20px; z-index: 9999; min-width: 250px;';
        notification.textContent = message;
        
        document.body.appendChild(notification);
        
        setTimeout(() => {
            notification.remove();
        }, 3000);
    }
}

// Global functions for toolbar and modals
function execCommand(command, value = null) {
    richEditor.execCommand(command, value);
}

function formatBlock(tag) {
    richEditor.formatBlock(tag);
}

function insertTable() {
    richEditor.showModal('tableModal');
}

function insertImage() {
    richEditor.showModal('imageModal');
}

function insertVideo() {
    richEditor.showModal('videoModal');
}

function insertTableFromModal() {
    const rows = parseInt(document.getElementById('tableRows').value);
    const cols = parseInt(document.getElementById('tableCols').value);
    const hasHeader = document.getElementById('tableHeader').checked;
    
    richEditor.insertTable(rows, cols, hasHeader);
    richEditor.hideModal('tableModal');
}

function insertImageFromModal() {
    const url = document.getElementById('imageUrl').value.trim();
    const alt = document.getElementById('imageAlt').value.trim() || 'Imagem';
    
    if (url && isValidUrl(url)) {
        richEditor.insertImageUrl(url, alt);
        richEditor.hideModal('imageModal');
        
        // Clear form
        document.getElementById('imageUrl').value = '';
        document.getElementById('imageAlt').value = '';
    } else {
        alert('Por favor, insira uma URL válida para a imagem.');
    }
}

function isValidUrl(string) {
    try {
        new URL(string);
        return true;
    } catch (_) {
        return false;
    }
}

function insertVideoFromModal() {
    const url = document.getElementById('videoUrl').value;
    
    if (url) {
        richEditor.insertVideo(url);
        richEditor.hideModal('videoModal');
        
        // Clear form
        document.getElementById('videoUrl').value = '';
    }
}

function saveContent() {
    richEditor.saveContent();
}

function exportHTML() {
    richEditor.exportHTML();
}

// Initialize editor when DOM is loaded
document.addEventListener('DOMContentLoaded', () => {
    window.richEditor = new RichEditor();
    
    // Load saved content
    richEditor.loadContent();
    
    // Update toolbar state on selection change
    document.addEventListener('selectionchange', () => {
        richEditor.updateToolbarState();
    });
});