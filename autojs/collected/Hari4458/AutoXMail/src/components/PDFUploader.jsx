import React, { useState } from 'react';
import { FileCode, File, Upload, AlertCircle, CheckCircle2, X, Eye } from 'lucide-react';
import { API_BASE } from '../apiConfig';

export default function PDFUploader({
  pdfFile,
  pdfPageCount,
  csvRowsCount,
  onPdfUploaded,
  onRemovePdf,
}) {
  const [loading, setLoading] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');

  const handleFileChange = async (file) => {
    if (!file) return;
    setErrorMsg('');

    if (!file.name.toLowerCase().endsWith('.pdf')) {
      setErrorMsg('Invalid file format. Only PDF files are supported.');
      return;
    }

    setLoading(true);

    try {
      // Send file to server helper to inspect page count
      const formData = new FormData();
      formData.append('pdf_file', file);

      const response = await fetch(`${API_BASE}/api/inspect-pdf`, {
        method: 'POST',
        body: formData,
      });

      const contentType = response.headers.get('content-type');
      if (!contentType || !contentType.includes('application/json')) {
        throw new Error('Backend server unreachable or VITE_API_URL environment variable is missing in deployment.');
      }

      const data = await response.json();

      if (!data.success) {
        throw new Error(data.message || 'Failed to inspect PDF file.');
      }

      if (data.pageCount > 500) {
        throw new Error('PDF cannot have more than 500 pages for bulk sending.');
      }

      onPdfUploaded({
        file,
        fileName: file.name,
        pageCount: data.pageCount,
      });
    } catch (err) {
      setErrorMsg(err.message || 'Error processing PDF file.');
    } finally {
      setLoading(false);
    }
  };

  const isMismatch = pdfFile && csvRowsCount > 0 && pdfPageCount !== csvRowsCount;

  return (
    <div className="space-y-4">
      {!pdfFile ? (
        <div className="border border-slate-200 bg-white rounded-2xl p-6 shadow-xs">
          <div className="flex items-center justify-between mb-4">
            <div>
              <h3 className="text-xs font-bold uppercase tracking-wider text-slate-700 flex items-center space-x-2">
                <FileCode className="w-4 h-4 text-indigo-600" />
                <span>Certificate / Multi-Page PDF Attachment (Optional)</span>
              </h3>
              <p className="text-xs text-slate-500 mt-0.5">
                Upload a multi-page PDF. Each page will be extracted and attached to the corresponding CSV recipient.
              </p>
            </div>
          </div>

          <label htmlFor="pdf-file-input" className="cursor-pointer block border-2 border-dashed border-slate-300 hover:border-indigo-400 bg-slate-50 rounded-xl p-6 text-center transition-all">
            <input
              type="file"
              accept=".pdf"
              id="pdf-file-input"
              className="hidden"
              onChange={(e) => {
                if (e.target.files && e.target.files[0]) {
                  handleFileChange(e.target.files[0]);
                }
              }}
            />
            <Upload className="w-6 h-6 text-slate-400 mx-auto mb-2" />
            <span className="text-xs font-bold text-slate-800 block">Upload Multi-Page PDF</span>
            <span className="text-[11px] text-slate-500 block mt-0.5">Page 1 → Recipient 1, Page 2 → Recipient 2 (Max 500 pages)</span>
          </label>
        </div>
      ) : (
        <div className="border border-slate-200 bg-white rounded-2xl p-5 shadow-xs">
          <div className="flex items-center justify-between pb-4 border-b border-slate-100">
            <div className="flex items-center space-x-3">
              <div className="w-10 h-10 rounded-xl bg-indigo-50 border border-indigo-200 flex items-center justify-center text-indigo-600">
                <File className="w-5 h-5" />
              </div>
              <div>
                <div className="text-sm font-bold text-slate-900">{pdfFile.name}</div>
                <div className="text-xs text-slate-500 flex items-center space-x-2 mt-0.5">
                  <span className="font-semibold text-indigo-700 bg-indigo-50 px-2 py-0.5 rounded-md border border-indigo-200">
                    {pdfPageCount} PDF Pages Total
                  </span>
                  <span>• Per-recipient extraction enabled</span>
                </div>
              </div>
            </div>

            <button
              onClick={onRemovePdf}
              className="text-xs font-semibold text-red-600 hover:bg-red-50 px-3 py-1.5 rounded-lg border border-red-200 transition-all flex items-center space-x-1"
            >
              <X className="w-3.5 h-3.5" />
              <span>Remove PDF</span>
            </button>
          </div>

          {/* Page Grid Preview */}
          <div className="mt-4">
            <div className="text-[11px] font-bold text-slate-500 uppercase tracking-wider mb-2">
              Page Order Mapping Preview ({pdfPageCount} pages):
            </div>
            <div className="grid grid-cols-4 sm:grid-cols-6 md:grid-cols-10 gap-2 max-h-36 overflow-y-auto p-2 bg-slate-50 rounded-xl border border-slate-200">
              {Array.from({ length: Math.min(pdfPageCount, 500) }).map((_, idx) => (
                <div
                  key={idx}
                  className="bg-white border border-slate-300 rounded-lg p-2 text-center shadow-2xs hover:border-indigo-400"
                >
                  <File className="w-4 h-4 text-indigo-500 mx-auto" />
                  <span className="text-[10px] font-bold text-slate-700 block mt-1">P. {idx + 1}</span>
                  <span className="text-[8px] text-slate-400 block truncate">R.{idx + 1}</span>
                </div>
              ))}
            </div>
          </div>
        </div>
      )}

      {/* Mismatch Warning Alert */}
      {isMismatch && (
        <div className="p-4 bg-red-50 border border-red-300 rounded-2xl flex items-start space-x-3 text-red-800 text-xs">
          <AlertCircle className="w-5 h-5 text-red-600 shrink-0 mt-0.5" />
          <div>
            <span className="font-bold">Mismatch Detected!</span> CSV has <span className="underline font-semibold">{csvRowsCount}</span> rows but PDF has <span className="underline font-semibold">{pdfPageCount}</span> pages.
            Please ensure they match exactly so each recipient gets their correct page!
          </div>
        </div>
      )}

      {errorMsg && (
        <div className="p-4 bg-red-50 border border-red-200 rounded-2xl text-red-700 text-xs font-medium">
          {errorMsg}
        </div>
      )}
    </div>
  );
}
