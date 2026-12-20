import React from 'react';
import { X, Mail, Paperclip, Send } from 'lucide-react';

function clientSubstituteVariables(template, rowData = {}, boldVariables = false) {
  if (!template) return '';
  let result = template;
  result = result.replace(/\{\{\s*([^}]+)\s*\}\}/g, (match, colName) => {
    const trimmed = colName.trim();
    const actualKey = Object.keys(rowData).find(
      k => k.trim().toLowerCase() === trimmed.toLowerCase()
    );
    let val = actualKey !== undefined ? rowData[actualKey] : match;
    if (val === null || val === undefined) val = '';
    if (boldVariables && val !== match && val !== '') {
      return `<strong>${val}</strong>`;
    }
    return String(val);
  });
  return result;
}

export default function PreviewModal({
  fromEmail,
  toEmail,
  cc,
  bcc,
  subject,
  body,
  firstRowData,
  boldVariables,
  pdfFile,
  onClose,
  onConfirmSend,
}) {
  const renderedSubject = firstRowData ? clientSubstituteVariables(subject, firstRowData, false) : subject;
  const renderedBody = firstRowData ? clientSubstituteVariables(body, firstRowData, boldVariables) : body;

  return (
    <div className="fixed inset-0 bg-slate-900/60 backdrop-blur-xs z-50 flex items-center justify-center p-4">
      <div className="bg-white rounded-2xl border border-slate-200 shadow-2xl max-w-3xl w-full max-h-[90vh] flex flex-col overflow-hidden animate-in fade-in zoom-in-95 duration-200">
        
        {/* Modal Header */}
        <div className="p-5 border-b border-slate-200 bg-slate-50 flex items-center justify-between">
          <div className="flex items-center space-x-3">
            <div className="w-10 h-10 rounded-xl bg-indigo-600 text-white flex items-center justify-center shadow-xs">
              <Mail className="w-5 h-5" />
            </div>
            <div>
              <h2 className="text-base font-bold text-slate-900">Email Dispatch Preview</h2>
              <p className="text-xs text-slate-500">Previewing email rendered with first recipient's CSV row data</p>
            </div>
          </div>
          <button
            onClick={onClose}
            className="w-8 h-8 rounded-lg text-slate-400 hover:text-slate-600 hover:bg-slate-200 flex items-center justify-center transition-all"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        {/* Envelope Metadata */}
        <div className="p-5 bg-slate-100/70 border-b border-slate-200 text-xs space-y-2 font-mono">
          <div className="flex items-center">
            <span className="w-16 font-bold text-slate-500 uppercase tracking-wider font-sans">From:</span>
            <span className="text-slate-900 font-semibold">{fromEmail}</span>
          </div>
          <div className="flex items-center">
            <span className="w-16 font-bold text-slate-500 uppercase tracking-wider font-sans">To:</span>
            <span className="text-indigo-600 font-bold bg-indigo-50 px-2 py-0.5 rounded border border-indigo-200">
              {toEmail || 'recipient@domain.com'}
            </span>
          </div>
          {cc && (
            <div className="flex items-center">
              <span className="w-16 font-bold text-slate-500 uppercase tracking-wider font-sans">CC:</span>
              <span className="text-slate-700">{cc}</span>
            </div>
          )}
          {bcc && (
            <div className="flex items-center">
              <span className="w-16 font-bold text-slate-500 uppercase tracking-wider font-sans">BCC:</span>
              <span className="text-slate-700">{bcc}</span>
            </div>
          )}
          <div className="flex items-center pt-1 border-t border-slate-200/80">
            <span className="w-16 font-bold text-slate-500 uppercase tracking-wider font-sans">Subject:</span>
            <span className="text-slate-900 font-bold font-sans text-sm">{renderedSubject || '(No Subject)'}</span>
          </div>
        </div>

        {/* Rendered HTML Body */}
        <div className="p-6 overflow-y-auto flex-1 bg-white">
          <div
            className="prose prose-slate max-w-none text-sm text-slate-800 leading-relaxed"
            dangerouslySetInnerHTML={{ __html: renderedBody || '<p className="text-slate-400 italic">No email content composed.</p>' }}
          />

          {/* Attachment Preview Box */}
          {pdfFile && (
            <div className="mt-6 pt-4 border-t border-slate-200 flex items-center space-x-3 bg-slate-50 p-3 rounded-xl border border-slate-200">
              <Paperclip className="w-5 h-5 text-indigo-600 shrink-0" />
              <div>
                <div className="text-xs font-bold text-slate-900">{pdfFile.name}</div>
                <div className="text-[11px] text-slate-500">Page 1 attached for Recipient #1</div>
              </div>
            </div>
          )}
        </div>

        {/* Modal Footer */}
        <div className="p-4 border-t border-slate-200 bg-slate-50 flex items-center justify-between">
          <button
            onClick={onClose}
            className="px-4 py-2 bg-slate-200 hover:bg-slate-300 text-slate-700 text-xs font-bold rounded-xl transition-all"
          >
            Close & Edit
          </button>

          <button
            onClick={() => {
              onClose();
              onConfirmSend();
            }}
            className="px-5 py-2.5 bg-indigo-600 hover:bg-indigo-700 text-white font-bold text-xs rounded-xl shadow-md shadow-indigo-100 flex items-center space-x-2 transition-all"
          >
            <Send className="w-4 h-4" />
            <span>Confirm & Send Bulk Batch</span>
          </button>
        </div>

      </div>
    </div>
  );
}
