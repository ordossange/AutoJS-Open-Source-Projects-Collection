import React from 'react';
import { AlertCircle, X } from 'lucide-react';

export default function MismatchModal({ csvRows, pdfPages, onClose }) {
  return (
    <div className="fixed inset-0 bg-slate-900/60 backdrop-blur-xs z-50 flex items-center justify-center p-4">
      <div className="bg-white rounded-2xl border border-red-200 shadow-2xl max-w-md w-full p-6 animate-in fade-in zoom-in-95 duration-200">
        
        <div className="flex items-center space-x-3 text-red-600 mb-4">
          <div className="w-10 h-10 rounded-xl bg-red-50 border border-red-200 flex items-center justify-center">
            <AlertCircle className="w-6 h-6" />
          </div>
          <div>
            <h3 className="text-base font-bold text-slate-900">Data Mismatch Detected</h3>
            <p className="text-xs text-red-600 font-semibold">Bulk sending blocked until count matches</p>
          </div>
        </div>

        <div className="bg-red-50/70 border border-red-200 rounded-xl p-4 text-xs text-slate-700 space-y-2 mb-6">
          <p>
            Your uploaded CSV file has <strong className="text-red-700 text-sm">{csvRows}</strong> rows (recipients), but your PDF file has <strong className="text-red-700 text-sm">{pdfPages}</strong> pages.
          </p>
          <p className="text-slate-500 italic">
            Each page in the multi-page PDF is mapped sequentially to each recipient (Page 1 → Recipient 1, Page 2 → Recipient 2). Please upload matching files before proceeding.
          </p>
        </div>

        <div className="flex justify-end space-x-3">
          <button
            onClick={onClose}
            className="w-full bg-slate-900 hover:bg-slate-800 text-white font-bold py-2.5 px-4 rounded-xl text-xs transition-all"
          >
            Go Back & Fix
          </button>
        </div>

      </div>
    </div>
  );
}
