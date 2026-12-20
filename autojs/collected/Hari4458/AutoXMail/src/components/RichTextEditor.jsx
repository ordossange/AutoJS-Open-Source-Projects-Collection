import React, { useState, useRef, useEffect } from 'react';
import {
  Bold, Italic, Underline, Strikethrough, AlignLeft, AlignCenter, AlignRight, AlignJustify,
  List, ListOrdered, Link, Image, Table, Quote, Code, RotateCcw, RotateCw, Trash2,
  Tag, Eye, Edit3, Type, Palette, CheckSquare
} from 'lucide-react';

export default function RichTextEditor({
  value,
  onChange,
  availableColumns = [],
  firstRowData = null,
  boldVariables,
  onBoldVariablesChange,
}) {
  const [isPreview, setIsPreview] = useState(false);
  const [showVarDropdown, setShowVarDropdown] = useState(false);
  const editorRef = useRef(null);
  const lastHtmlRef = useRef(value || '');

  // Keep innerHTML in sync with `value` prop without causing cursor jumps when typing
  useEffect(() => {
    if (!isPreview && editorRef.current) {
      if (editorRef.current.innerHTML !== (value || '')) {
        editorRef.current.innerHTML = value || '';
      }
      lastHtmlRef.current = value || '';
    }
  }, [value, isPreview]);

  // Formatting execution
  const executeCommand = (command, val = null) => {
    if (editorRef.current && !editorRef.current.contains(document.activeElement)) {
      editorRef.current.focus();
    }
    document.execCommand(command, false, val);

    if (editorRef.current) {
      const html = editorRef.current.innerHTML;
      lastHtmlRef.current = html;
      onChange(html);
    }
  };

  // Insert quotation marks " " around selected text or at cursor
  const insertQuotes = () => {
    if (editorRef.current && !editorRef.current.contains(document.activeElement)) {
      editorRef.current.focus();
    }
    const selection = window.getSelection();
    const selectedText = selection ? selection.toString() : '';

    if (selectedText) {
      document.execCommand('insertHTML', false, `"${selectedText}"`);
    } else {
      document.execCommand('insertHTML', false, `""`);
    }

    if (editorRef.current) {
      const html = editorRef.current.innerHTML;
      lastHtmlRef.current = html;
      onChange(html);
    }
  };

  // Handle Link Insertion
  const handleLink = () => {
    const url = prompt('Enter link URL:');
    if (!url) return;
    const formattedUrl = url.startsWith('http://') || url.startsWith('https://') || url.startsWith('mailto:') ? url : `https://${url}`;

    if (editorRef.current && !editorRef.current.contains(document.activeElement)) {
      editorRef.current.focus();
    }

    const selection = window.getSelection();
    const selectedText = selection ? selection.toString() : '';

    if (selectedText) {
      executeCommand('createLink', formattedUrl);
    } else {
      document.execCommand('insertHTML', false, `<a href="${formattedUrl}" target="_blank" rel="noopener noreferrer">${formattedUrl}</a>`);
      if (editorRef.current) {
        const html = editorRef.current.innerHTML;
        lastHtmlRef.current = html;
        onChange(html);
      }
    }
  };

  // Insert Variable Tag as Highlighted Pill
  const insertVariableTag = (colName) => {
    const varTag = `{{${colName}}}`;
    const pillHtml = `<span class="var-pill" contenteditable="false" data-var="${colName}">${varTag}</span>&nbsp;`;

    if (editorRef.current && !editorRef.current.contains(document.activeElement)) {
      editorRef.current.focus();
    }
    document.execCommand('insertHTML', false, pillHtml);
    if (editorRef.current) {
      const html = editorRef.current.innerHTML;
      lastHtmlRef.current = html;
      onChange(html);
    }
    setShowVarDropdown(false);
  };

  // Render preview HTML substituted with first CSV row
  const getRenderedPreview = () => {
    if (!value) return '';
    let rendered = value;
    if (firstRowData) {
      rendered = rendered.replace(/\{\{\s*([^}]+)\s*\}\}/g, (match, col) => {
        const trimmed = col.trim();
        const actualKey = Object.keys(firstRowData).find(
          k => k.trim().toLowerCase() === trimmed.toLowerCase()
        );
        let val = actualKey !== undefined ? firstRowData[actualKey] : match;
        if (boldVariables && val !== match) {
          return `<strong>${val}</strong>`;
        }
        return val;
      });
    }
    return rendered;
  };

  return (
    <div className="bg-white border border-slate-200 rounded-2xl shadow-xs overflow-hidden">
      
      {/* Editor Header Bar */}
      <div className="p-3 border-b border-slate-200 bg-slate-50 flex items-center justify-between flex-wrap gap-2">
        
        <div className="flex items-center space-x-2">
          {/* Editor Mode Tabs */}
          <div className="bg-white border border-slate-200 p-1 rounded-xl flex items-center shadow-2xs">
            <button
              type="button"
              onClick={() => setIsPreview(false)}
              className={`px-3 py-1.5 rounded-lg text-xs font-semibold flex items-center space-x-1.5 transition-all ${
                !isPreview ? 'bg-indigo-600 text-white shadow-xs' : 'text-slate-600 hover:text-slate-900'
              }`}
            >
              <Edit3 className="w-3.5 h-3.5" />
              <span>Edit HTML</span>
            </button>
            <button
              type="button"
              onClick={() => setIsPreview(true)}
              className={`px-3 py-1.5 rounded-lg text-xs font-semibold flex items-center space-x-1.5 transition-all ${
                isPreview ? 'bg-indigo-600 text-white shadow-xs' : 'text-slate-600 hover:text-slate-900'
              }`}
            >
              <Eye className="w-3.5 h-3.5" />
              <span>Preview Mode</span>
            </button>
          </div>

          {/* Bold Variable Toggle */}
          <label className="flex items-center space-x-2 cursor-pointer bg-white px-3 py-1.5 rounded-xl border border-slate-200 text-xs font-medium text-slate-700 hover:border-indigo-300">
            <input
              type="checkbox"
              checked={boldVariables}
              onChange={(e) => onBoldVariablesChange(e.target.checked)}
              className="rounded border-slate-300 text-indigo-600 focus:ring-indigo-500 w-3.5 h-3.5"
            />
            <span>Bold Variables in Sent Email</span>
          </label>
        </div>

        {/* Map to CSV Column Dropdown Button */}
        <div className="relative">
          <button
            type="button"
            onClick={() => setShowVarDropdown(!showVarDropdown)}
            className="bg-indigo-50 hover:bg-indigo-100 text-indigo-700 font-semibold text-xs px-3.5 py-1.5 rounded-xl border border-indigo-200 flex items-center space-x-2 transition-all shadow-2xs"
          >
            <Tag className="w-3.5 h-3.5 text-indigo-600" />
            <span>Map to CSV Column</span>
            <span className="text-[10px]">▼</span>
          </button>

          {showVarDropdown && (
            <div className="absolute right-0 mt-2 w-64 bg-white border border-slate-200 rounded-xl shadow-xl z-30 p-2 max-h-60 overflow-y-auto">
              <div className="text-[10px] font-bold uppercase tracking-wider text-slate-400 px-2 py-1">
                Insert CSV Column Variable:
              </div>
              {availableColumns.length > 0 ? (
                availableColumns.map((col) => (
                  <button
                    key={col}
                    type="button"
                    onClick={() => insertVariableTag(col)}
                    className="w-full text-left px-3 py-2 text-xs font-mono text-indigo-600 hover:bg-indigo-50 rounded-lg flex items-center justify-between"
                  >
                    <span>{`{{${col}}}`}</span>
                    <span className="text-[10px] text-slate-400">Insert</span>
                  </button>
                ))
              ) : (
                <div className="text-xs text-slate-400 px-2 py-2 italic">
                  Upload a CSV file first to inspect column variables.
                </div>
              )}
            </div>
          )}
        </div>

      </div>

      {/* Formatting Toolbar (Only shown in Edit mode) */}
      {!isPreview && (
        <div className="p-2 bg-white border-b border-slate-200 flex flex-wrap items-center gap-1">
          
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('bold')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Bold"><Bold className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('italic')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Italic"><Italic className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('underline')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Underline"><Underline className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('strikeThrough')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Strikethrough"><Strikethrough className="w-4 h-4" /></button>

          <div className="h-4 w-[1px] bg-slate-200 mx-1" />

          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('justifyLeft')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Align Left"><AlignLeft className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('justifyCenter')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Align Center"><AlignCenter className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('justifyRight')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Align Right"><AlignRight className="w-4 h-4" /></button>

          <div className="h-4 w-[1px] bg-slate-200 mx-1" />

          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('insertUnorderedList')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Bullet List"><List className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('insertOrderedList')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Numbered List"><ListOrdered className="w-4 h-4" /></button>

          <div className="h-4 w-[1px] bg-slate-200 mx-1" />

          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={handleLink} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Insert Link"><Link className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={insertQuotes} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Add Quotes"><Quote className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('removeFormat')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-red-600 rounded-lg transition-colors" title="Clear Formatting"><Trash2 className="w-4 h-4" /></button>

          <div className="h-4 w-[1px] bg-slate-200 mx-1" />

          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('undo')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Undo"><RotateCcw className="w-4 h-4" /></button>
          <button type="button" onMouseDown={(e) => e.preventDefault()} onClick={() => executeCommand('redo')} className="p-1.5 text-slate-600 hover:bg-slate-100 hover:text-indigo-600 rounded-lg transition-colors" title="Redo"><RotateCw className="w-4 h-4" /></button>

        </div>
      )}

      {/* Editor Body */}
      {!isPreview ? (
        <div
          ref={editorRef}
          contentEditable
          suppressContentEditableWarning
          onInput={(e) => {
            const html = e.currentTarget.innerHTML;
            lastHtmlRef.current = html;
            onChange(html);
          }}
          className="rich-editor-content min-h-[220px] max-h-[400px] overflow-y-auto p-4 text-slate-800 text-sm focus:outline-none leading-relaxed"
        />
      ) : (
        /* Preview Body */
        <div className="p-6 bg-slate-50 min-h-[220px]">
          <div className="bg-white p-6 rounded-xl border border-slate-200 shadow-xs max-w-2xl mx-auto">
            <div className="text-xs font-semibold text-slate-400 uppercase tracking-wider mb-2 pb-2 border-b border-slate-100">
              Live Recipient Email Preview (First CSV Row):
            </div>
            <div
              className="rich-editor-content text-slate-800 text-sm leading-relaxed"
              dangerouslySetInnerHTML={{ __html: getRenderedPreview() }}
            />
          </div>
        </div>
      )}

    </div>
  );
}
