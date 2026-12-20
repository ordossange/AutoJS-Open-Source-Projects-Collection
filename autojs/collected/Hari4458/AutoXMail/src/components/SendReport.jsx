import React from 'react';
import * as XLSX from 'xlsx';
import Papa from 'papaparse';
import { BarChart2, CheckCircle2, XCircle, Download, RotateCcw, Mail, FileSpreadsheet, ShieldCheck } from 'lucide-react';

export default function SendReport({ stats, logEmail, onSendAnotherBatch }) {
  const total = stats?.total || 0;
  const sent = stats?.sent || 0;
  const failed = stats?.failed || 0;
  const logs = stats?.logs || [];
  const failedLogs = logs.filter(l => l.status === 'failed');

  // Export full report to CSV
  const exportToCSV = (onlyFailed = false) => {
    const listToExport = onlyFailed ? failedLogs : logs;
    const exportData = listToExport.map((l, i) => ({
      Index: i + 1,
      RecipientEmail: l.email,
      Status: l.status,
      Timestamp: l.timestamp,
      ErrorMessage: l.error || 'N/A',
    }));

    const csv = Papa.unparse(exportData);
    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    link.href = URL.createObjectURL(blob);
    link.download = `AutoXMail_Report_${onlyFailed ? 'Failed' : 'Full'}_${Date.now()}.csv`;
    link.click();
  };

  // Export to Excel (XLSX)
  const exportToExcel = (onlyFailed = false) => {
    const listToExport = onlyFailed ? failedLogs : logs;
    const exportData = listToExport.map((l, i) => ({
      Index: i + 1,
      RecipientEmail: l.email,
      Status: l.status,
      Timestamp: l.timestamp,
      ErrorMessage: l.error || 'N/A',
    }));

    const worksheet = XLSX.utils.json_to_sheet(exportData);
    const workbook = XLSX.utils.book_new();
    XLSX.utils.book_append_sheet(workbook, worksheet, 'AutoXMail Report');
    XLSX.writeFile(workbook, `AutoXMail_Report_${onlyFailed ? 'Failed' : 'Full'}_${Date.now()}.xlsx`);
  };

  return (
    <div className="max-w-5xl mx-auto py-8 px-4 space-y-6">
      
      {/* Header Banner */}
      <div className="bg-white border border-slate-200 rounded-2xl p-8 shadow-xs">
        <div className="flex flex-wrap items-center justify-between gap-4 pb-6 border-b border-slate-100">
          <div className="flex items-center space-x-3">
            <div className="w-12 h-12 rounded-2xl bg-indigo-600 flex items-center justify-center text-white shadow-md shadow-indigo-100">
              <BarChart2 className="w-6 h-6" />
            </div>
            <div>
              <h1 className="text-xl font-bold text-slate-900">Bulk Email Sending Report</h1>
              <p className="text-xs text-slate-500 mt-0.5">Final summary and log breakdown for your campaign</p>
            </div>
          </div>

          <button
            onClick={onSendAnotherBatch}
            className="px-5 py-2.5 bg-indigo-600 hover:bg-indigo-700 text-white font-bold text-xs rounded-xl shadow-md shadow-indigo-100 flex items-center space-x-2 transition-all"
          >
            <RotateCcw className="w-4 h-4" />
            <span>Send Another Batch</span>
          </button>
        </div>

        {/* Summary Stat Cards */}
        <div className="grid grid-cols-1 sm:grid-cols-3 gap-4 mt-6">
          <div className="bg-slate-50 border border-slate-200 rounded-xl p-5 text-center">
            <div className="text-3xl font-black text-slate-900">{total}</div>
            <div className="text-xs font-bold uppercase tracking-wider text-slate-500 mt-1">Total Emails</div>
          </div>

          <div className="bg-emerald-50 border border-emerald-200 rounded-xl p-5 text-center">
            <div className="text-3xl font-black text-emerald-600">{sent}</div>
            <div className="text-xs font-bold uppercase tracking-wider text-emerald-700 mt-1">Successfully Sent</div>
          </div>

          <div className="bg-red-50 border border-red-200 rounded-xl p-5 text-center">
            <div className="text-3xl font-black text-red-600">{failed}</div>
            <div className="text-xs font-bold uppercase tracking-wider text-red-700 mt-1">Failed Deliveries</div>
          </div>
        </div>

        {/* Log Email Info Banner */}
        {logEmail && (
          <div className="mt-6 p-4 bg-indigo-50/70 border border-indigo-200 rounded-xl flex items-center space-x-3 text-indigo-900 text-xs font-medium">
            <Mail className="w-5 h-5 text-indigo-600 shrink-0" />
            <span>
              A detailed summary email report has been automatically sent to <strong>{logEmail}</strong>.
            </span>
          </div>
        )}
      </div>

      {/* Export Options & Actions */}
      <div className="bg-white border border-slate-200 rounded-2xl p-6 shadow-xs flex flex-wrap items-center justify-between gap-4">
        <div>
          <h3 className="text-xs font-bold uppercase tracking-wider text-slate-800">Export Campaign Data</h3>
          <p className="text-xs text-slate-500 mt-0.5">Download full log report or failed email list for record keeping</p>
        </div>

        <div className="flex flex-wrap items-center gap-2">
          <button
            onClick={() => exportToCSV(false)}
            className="px-3.5 py-2 bg-slate-100 hover:bg-slate-200 text-slate-700 text-xs font-semibold rounded-xl border border-slate-300 flex items-center space-x-1.5 transition-all"
          >
            <Download className="w-3.5 h-3.5 text-slate-600" />
            <span>Full CSV</span>
          </button>
          <button
            onClick={() => exportToExcel(false)}
            className="px-3.5 py-2 bg-emerald-50 hover:bg-emerald-100 text-emerald-700 text-xs font-semibold rounded-xl border border-emerald-300 flex items-center space-x-1.5 transition-all"
          >
            <FileSpreadsheet className="w-3.5 h-3.5 text-emerald-600" />
            <span>Full Excel</span>
          </button>
          {failed > 0 && (
            <button
              onClick={() => exportToCSV(true)}
              className="px-3.5 py-2 bg-red-50 hover:bg-red-100 text-red-700 text-xs font-semibold rounded-xl border border-red-300 flex items-center space-x-1.5 transition-all"
            >
              <Download className="w-3.5 h-3.5 text-red-600" />
              <span>Failed List CSV</span>
            </button>
          )}
        </div>
      </div>

      {/* Failed Emails Table */}
      {failedLogs.length > 0 && (
        <div className="bg-white border border-slate-200 rounded-2xl shadow-xs overflow-hidden">
          <div className="p-4 border-b border-slate-200 bg-red-50/50 flex items-center justify-between">
            <h3 className="text-xs font-bold uppercase tracking-wider text-red-700 flex items-center space-x-2">
              <XCircle className="w-4 h-4 text-red-600" />
              <span>Failed Deliveries Breakdown ({failedLogs.length})</span>
            </h3>
          </div>

          <div className="max-h-80 overflow-y-auto">
            <table className="w-full text-left text-xs">
              <thead className="bg-slate-100 border-b border-slate-200 text-slate-600 font-semibold sticky top-0">
                <tr>
                  <th className="py-2.5 px-4">#</th>
                  <th className="py-2.5 px-4">Recipient Email</th>
                  <th className="py-2.5 px-4">Reason / Error</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-100">
                {failedLogs.map((log, idx) => (
                  <tr key={idx} className="hover:bg-slate-50">
                    <td className="py-2.5 px-4 font-mono text-slate-400">{idx + 1}</td>
                    <td className="py-2.5 px-4 font-medium text-slate-900">{log.email}</td>
                    <td className="py-2.5 px-4 text-red-600 font-mono text-[11px]">{log.error || 'SMTP delivery rejected'}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

    </div>
  );
}
