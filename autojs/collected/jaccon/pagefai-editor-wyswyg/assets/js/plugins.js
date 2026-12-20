// Plugin System for Rich Editor
class EditorPlugin {
    constructor(name, editor) {
        this.name = name;
        this.editor = editor;
        this.enabled = true;
    }

    install() {
        // Override in child classes
    }

    uninstall() {
        // Override in child classes
    }

    enable() {
        this.enabled = true;
    }

    disable() {
        this.enabled = false;
    }
}

// Plugin Manager
class PluginManager {
    constructor(editor) {
        this.editor = editor;
        this.plugins = new Map();
    }

    register(plugin) {
        if (plugin instanceof EditorPlugin) {
            this.plugins.set(plugin.name, plugin);
            plugin.install();
            return true;
        }
        return false;
    }

    unregister(pluginName) {
        const plugin = this.plugins.get(pluginName);
        if (plugin) {
            plugin.uninstall();
            this.plugins.delete(pluginName);
            return true;
        }
        return false;
    }

    getPlugin(name) {
        return this.plugins.get(name);
    }

    getAllPlugins() {
        return Array.from(this.plugins.values());
    }
}

// Example Plugins

// 1. Code Block Plugin
class CodeBlockPlugin extends EditorPlugin {
    constructor(editor) {
        super('codeblock', editor);
    }

    install() {
        // Initialize commands array if it doesn't exist
        if (!this.editor.commands) {
            this.editor.commands = [];
        }
        
        // Add command to the command menu
        this.editor.commands.push({
            name: 'codeblock',
            icon: 'fas fa-code',
            title: 'Bloco de Código',
            description: 'Inserir código formatado'
        });

        // Add toolbar button
        this.addToolbarButton();
    }

    addToolbarButton() {
        const toolbar = document.querySelector('.toolbar');
        const buttonGroup = document.createElement('div');
        buttonGroup.className = 'btn-group me-2';
        buttonGroup.innerHTML = `
            <button type="button" class="btn btn-outline-secondary btn-sm" onclick="insertCodeBlock()" title="Bloco de Código">
                <i class="fas fa-code"></i>
            </button>
        `;
        toolbar.appendChild(buttonGroup);

        // Add global function
        window.insertCodeBlock = () => {
            const codeHTML = `
                <pre><code contenteditable="true">// Digite seu código aqui
console.log("Hello World!");</code></pre>
            `;
            this.editor.insertHTML(codeHTML);
        };
    }

    uninstall() {
        // Remove command and toolbar button
        const index = this.editor.commands.findIndex(cmd => cmd.name === 'codeblock');
        if (index > -1) {
            this.editor.commands.splice(index, 1);
        }
    }
}

// 2. Quote Plugin
class QuotePlugin extends EditorPlugin {
    constructor(editor) {
        super('quote', editor);
    }

    install() {
        // Initialize commands array if it doesn't exist
        if (!this.editor.commands) {
            this.editor.commands = [];
        }
        
        this.editor.commands.push({
            name: 'quote',
            icon: 'fas fa-quote-left',
            title: 'Citação',
            description: 'Inserir uma citação'
        });

        this.addToolbarButton();
    }

    addToolbarButton() {
        const toolbar = document.querySelector('.toolbar');
        const buttonGroup = document.createElement('div');
        buttonGroup.className = 'btn-group me-2';
        buttonGroup.innerHTML = `
            <button type="button" class="btn btn-outline-secondary btn-sm" onclick="insertQuote()" title="Citação">
                <i class="fas fa-quote-left"></i>
            </button>
        `;
        toolbar.appendChild(buttonGroup);

        window.insertQuote = () => {
            const quoteHTML = `
                <blockquote class="blockquote">
                    <p>Digite sua citação aqui...</p>
                    <footer class="blockquote-footer">Autor da citação</footer>
                </blockquote>
            `;
            this.editor.insertHTML(quoteHTML);
        };
    }
}

// 3. Emoji Plugin
class EmojiPlugin extends EditorPlugin {
    constructor(editor) {
        super('emoji', editor);
        this.emojis = [
            '😀', '😃', '😄', '😁', '😅', '😂', '🤣', '😊', '😇', '🙂',
            '😉', '😌', '😍', '🥰', '😘', '😗', '😙', '😚', '😋', '😛',
            '👍', '👎', '👏', '🙌', '👌', '✌️', '🤞', '🤟', '🤘', '👈',
            '❤️', '🧡', '💛', '💚', '💙', '💜', '🖤', '🤍', '🤎', '💔'
        ];
    }

    install() {
        // Initialize commands array if it doesn't exist
        if (!this.editor.commands) {
            this.editor.commands = [];
        }
        
        this.editor.commands.push({
            name: 'emoji',
            icon: 'fas fa-smile',
            title: 'Emoji',
            description: 'Inserir emoji'
        });

        this.addToolbarButton();
        this.createEmojiPicker();
    }

    addToolbarButton() {
        const toolbar = document.querySelector('.toolbar');
        const buttonGroup = document.createElement('div');
        buttonGroup.className = 'btn-group me-2';
        buttonGroup.innerHTML = `
            <button type="button" class="btn btn-outline-secondary btn-sm" onclick="toggleEmojiPicker()" title="Emoji">
                <i class="fas fa-smile"></i>
            </button>
        `;
        toolbar.appendChild(buttonGroup);

        window.toggleEmojiPicker = () => {
            const picker = document.getElementById('emojiPicker');
            if (picker.classList.contains('d-none')) {
                picker.classList.remove('d-none');
            } else {
                picker.classList.add('d-none');
            }
        };
    }

    createEmojiPicker() {
        const picker = document.createElement('div');
        picker.id = 'emojiPicker';
        picker.className = 'emoji-picker d-none';
        picker.style.cssText = `
            position: fixed;
            background: white;
            border: 1px solid #dee2e6;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
            padding: 10px;
            max-width: 250px;
            z-index: 1050;
            display: grid;
            grid-template-columns: repeat(8, 1fr);
            gap: 5px;
            top: 100px;
            right: 20px;
        `;

        this.emojis.forEach(emoji => {
            const emojiBtn = document.createElement('button');
            emojiBtn.textContent = emoji;
            emojiBtn.className = 'btn btn-sm btn-outline-light';
            emojiBtn.style.cssText = 'font-size: 16px; padding: 5px;';
            emojiBtn.onclick = () => {
                this.editor.insertHTML(emoji);
                picker.classList.add('d-none');
            };
            picker.appendChild(emojiBtn);
        });

        document.body.appendChild(picker);

        // Close picker when clicking outside
        document.addEventListener('click', (e) => {
            if (!picker.contains(e.target) && !e.target.closest('[onclick="toggleEmojiPicker()"]')) {
                picker.classList.add('d-none');
            }
        });
    }
}

// 4. Markdown Import/Export Plugin
class MarkdownPlugin extends EditorPlugin {
    constructor(editor) {
        super('markdown', editor);
    }

    install() {
        this.addToolbarButtons();
    }

    addToolbarButtons() {
        const toolbar = document.querySelector('.toolbar');
        const buttonGroup = document.createElement('div');
        buttonGroup.className = 'btn-group me-2';
        buttonGroup.innerHTML = `
            <button type="button" class="btn btn-outline-secondary btn-sm" onclick="exportMarkdown()" title="Exportar Markdown">
                <i class="fab fa-markdown"></i>
            </button>
            <button type="button" class="btn btn-outline-secondary btn-sm" onclick="importMarkdown()" title="Importar Markdown">
                <i class="fas fa-file-import"></i>
            </button>
        `;
        toolbar.appendChild(buttonGroup);

        window.exportMarkdown = () => {
            const html = this.editor.editor.innerHTML;
            const markdown = this.htmlToMarkdown(html);
            
            const blob = new Blob([markdown], { type: 'text/markdown' });
            const url = URL.createObjectURL(blob);
            
            const a = document.createElement('a');
            a.href = url;
            a.download = 'content.md';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);
            URL.revokeObjectURL(url);
            
            this.editor.showNotification('Markdown exportado!', 'success');
        };

        window.importMarkdown = () => {
            const input = document.createElement('input');
            input.type = 'file';
            input.accept = '.md,.markdown';
            input.onchange = (e) => {
                const file = e.target.files[0];
                if (file) {
                    const reader = new FileReader();
                    reader.onload = (e) => {
                        const markdown = e.target.result;
                        const html = this.markdownToHtml(markdown);
                        this.editor.editor.innerHTML = html;
                        this.editor.showNotification('Markdown importado!', 'success');
                    };
                    reader.readAsText(file);
                }
            };
            input.click();
        };
    }

    htmlToMarkdown(html) {
        // Simple HTML to Markdown conversion
        let markdown = html;
        
        // Headers
        markdown = markdown.replace(/<h1[^>]*>(.*?)<\/h1>/gi, '# $1\n\n');
        markdown = markdown.replace(/<h2[^>]*>(.*?)<\/h2>/gi, '## $1\n\n');
        markdown = markdown.replace(/<h3[^>]*>(.*?)<\/h3>/gi, '### $1\n\n');
        
        // Bold and italic
        markdown = markdown.replace(/<strong[^>]*>(.*?)<\/strong>/gi, '**$1**');
        markdown = markdown.replace(/<b[^>]*>(.*?)<\/b>/gi, '**$1**');
        markdown = markdown.replace(/<em[^>]*>(.*?)<\/em>/gi, '*$1*');
        markdown = markdown.replace(/<i[^>]*>(.*?)<\/i>/gi, '*$1*');
        
        // Links
        markdown = markdown.replace(/<a[^>]*href="([^"]*)"[^>]*>(.*?)<\/a>/gi, '[$2]($1)');
        
        // Images
        markdown = markdown.replace(/<img[^>]*src="([^"]*)"[^>]*alt="([^"]*)"[^>]*>/gi, '![$2]($1)');
        
        // Paragraphs
        markdown = markdown.replace(/<p[^>]*>(.*?)<\/p>/gi, '$1\n\n');
        
        // Line breaks
        markdown = markdown.replace(/<br[^>]*>/gi, '\n');
        
        // Remove remaining HTML tags
        markdown = markdown.replace(/<[^>]*>/gi, '');
        
        // Clean up extra whitespace
        markdown = markdown.replace(/\n\s*\n\s*\n/g, '\n\n');
        
        return markdown.trim();
    }

    markdownToHtml(markdown) {
        // Simple Markdown to HTML conversion
        let html = markdown;
        
        // Headers
        html = html.replace(/^### (.*$)/gim, '<h3>$1</h3>');
        html = html.replace(/^## (.*$)/gim, '<h2>$1</h2>');
        html = html.replace(/^# (.*$)/gim, '<h1>$1</h1>');
        
        // Bold and italic
        html = html.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');
        html = html.replace(/\*(.*?)\*/g, '<em>$1</em>');
        
        // Links
        html = html.replace(/\[([^\]]+)\]\(([^)]+)\)/g, '<a href="$2">$1</a>');
        
        // Images
        html = html.replace(/!\[([^\]]*)\]\(([^)]+)\)/g, '<img src="$2" alt="$1" class="img-fluid">');
        
        // Paragraphs
        html = html.replace(/\n\n/g, '</p><p>');
        html = '<p>' + html + '</p>';
        
        // Clean up empty paragraphs
        html = html.replace(/<p><\/p>/g, '');
        
        return html;
    }
}

// Plugin Registration
document.addEventListener('DOMContentLoaded', () => {
    // Wait for richEditor to be initialized
    setTimeout(() => {
        if (window.richEditor) {
            // Initialize plugin manager
            richEditor.pluginManager = new PluginManager(richEditor);
            
            // Register plugins
            richEditor.pluginManager.register(new CodeBlockPlugin(richEditor));
            richEditor.pluginManager.register(new QuotePlugin(richEditor));
            richEditor.pluginManager.register(new EmojiPlugin(richEditor));
            richEditor.pluginManager.register(new MarkdownPlugin(richEditor));
            
            console.log('Plugins carregados:', richEditor.pluginManager.getAllPlugins().map(p => p.name));
        }
    }, 100);
});

// Export for module usage
if (typeof module !== 'undefined' && module.exports) {
    module.exports = {
        EditorPlugin,
        PluginManager,
        CodeBlockPlugin,
        QuotePlugin,
        EmojiPlugin,
        MarkdownPlugin
    };
}