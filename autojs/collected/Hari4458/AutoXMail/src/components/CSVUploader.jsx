import React, { useState } from 'react';
import Papa from 'papaparse';
import * as XLSX from 'xlsx';
import { Upload, FileSpreadsheet, AlertTriangle, CheckCircle2, X, Users } from 'lucide-react';

export default function CSVUploader({
  recipientsData,
  onDataParsed,
  emailColumn,
  onEmailColumnChange,
  onClear,
}) {
  const [dragOver, setDragOver] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');
  const [duplicateInfo, setDuplicateInfo] = useState(null);

  // Helper to parse file
  const handleFileChange = (file) => {
    if (!file) return;
    setErrorMsg('');
    setDuplicateInfo(null);

    const ext = file.name.split('.').pop().toLowerCase();
    const validExts = ['csv', 'xls', 'xlsx', 'ods', 'tsv'];

    if (!validExts.includes(ext)) {
      setErrorMsg('Invalid file format. Please upload a .csv, .xls, .xlsx, .ods, or .tsv file.');
      return;
    }

    if (ext === 'csv' || ext === 'tsv') {
      Papa.parse(file, {
        header: true,
        skipEmptyLines: true,
        complete: (results) => {
          processParsedRows(results.data, file.name);
        },
        error: (err) => {
          setErrorMsg(`Failed to parse CSV file: ${err.message}`);
        },
      });
    } else {
      const reader = new FileReader();
      reader.onload = (e) => {
        try {
          const data = new Uint8Array(e.target.result);
          const workbook = XLSX.read(data, { type: 'array' });
          const firstSheetName = workbook.SheetNames[0];
          const worksheet = workbook.Sheets[firstSheetName];
          const jsonRows = XLSX.utils.sheet_to_json(worksheet, { defval: '' });
          processParsedRows(jsonRows, file.name);
        } catch (err) {
          setErrorMsg(`Failed to parse Excel file: ${err.message}`);
        }
      };
      reader.readAsArrayBuffer(file);
    }
  };

  const processParsedRows = (rows, fileName) => {
    if (!rows || rows.length === 0) {
      setErrorMsg('Uploaded file is empty or has no readable rows.');
      return;
    }

    if (rows.length > 500) {
      setErrorMsg(`You can only send up to 500 emails at a time. Your file has ${rows.length} rows.`);
      return;
    }

    // Extract column headers
    const columns = Object.keys(rows[0]);

    // Auto-detect email column
    let detectedEmailCol = columns.find(c => 
      ['email', 'e-mail', 'mail', 'to', 'recipient'].includes(c.trim().toLowerCase())
    ) || columns[0];

    // Check duplicate emails
    const emailCounts = new Map();
    const duplicateRows = [];

    rows.forEach((row, idx) => {
      const emailVal = (row[detectedEmailCol] || '').toString().trim().toLowerCase();
      if (emailVal) {
        if (emailCounts.has(emailVal)) {
          duplicateRows.push(idx + 1);
        } else {
          emailCounts.set(emailVal, true);
        }
      }
    });

    if (duplicateRows.length > 0) {
      setDuplicateInfo({
        count: duplicateRows.length,
        rows: duplicateRows.join(', '),
      });
    }

    onDataParsed({
      fileName,
      rows,
      columns,
      totalCount: rows.length,
      detectedEmailCol,
    });
  };

  return (
    <div className="space-y-4">
      
      {/* Upload Box */}
      {!recipientsData ? (
        <div
          onDragOver={(e) => { e.preventDefault(); setDragOver(true); }}
          onDragLeave={() => setDragOver(false)}
          onDrop={(e) => {
            e.preventDefault();
            setDragOver(false);
            if (e.dataTransfer.files && e.dataTransfer.files[0]) {
              handleFileChange(e.dataTransfer.files[0]);
            }
          }}
          className={`border-2 border-dashed rounded-2xl p-8 text-center transition-all cursor-pointer ${
            dragOver
              ? 'border-indigo-500 bg-indigo-50/50'
              : 'border-slate-300 bg-slate-50/50 hover:border-indigo-400 hover:bg-slate-50'
          }`}
        >
          <input
            type="file"
            accept=".csv, .xls, .xlsx, .ods, .tsv"
            id="csv-file-input"
            className="hidden"
            onChange={(e) => {
              if (e.target.files && e.target.files[0]) {
                handleFileChange(e.target.files[0]);
              }
            }}
          />
          <label htmlFor="csv-file-input" className="cursor-pointer flex flex-col items-center">
            <div className="w-12 h-12 rounded-2xl bg-white border border-slate-200 shadow-xs flex items-center justify-center text-indigo-600 mb-3">
              <Upload className="w-6 h-6" />
            </div>
            <p className="text-sm font-bold text-slate-900">
              Click to upload or drag & drop recipient list
            </p>
            <p className="text-xs text-slate-500 mt-1">
              Supports CSV, XLS, XLSX, ODS, TSV (Max 500 rows)
            </p>
          </label>
        </div>
      ) : (
        /* Parsed Info Box */
        <div className="bg-white border border-slate-200 rounded-2xl p-5 shadow-xs">
          
          <div className="flex items-center justify-between pb-4 border-b border-slate-100">
            <div className="flex items-center space-x-3">
              <div className="w-10 h-10 rounded-xl bg-emerald-50 border border-emerald-200 flex items-center justify-center text-emerald-600">
                <FileSpreadsheet className="w-5 h-5" />
              </div>
              <div>
                <div className="text-sm font-bold text-slate-900">{recipientsData.fileName}</div>
                <div className="text-xs text-slate-500 flex items-center space-x-2 mt-0.5">
                  <span className="font-semibold text-emerald-700 bg-emerald-50 px-2 py-0.5 rounded-md border border-emerald-200">
                    {recipientsData.totalCount} Recipients
                  </span>
                  <span>• {recipientsData.columns.length} Columns detected</span>
                </div>
              </div>
            </div>

            <button
              onClick={onClear}
              className="text-xs font-semibold text-red-600 hover:bg-red-50 px-3 py-1.5 rounded-lg border border-red-200 transition-all flex items-center space-x-1"
            >
              <X className="w-3.5 h-3.5" />
              <span>Remove File</span>
            </button>
          </div>

          {/* Email Column Selector */}
          <div className="mt-4 pt-2 grid grid-cols-1 sm:grid-cols-2 gap-4 items-center">
            <div>
              <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-1">
                Select Email Column <span className="text-red-500">*</span>
              </label>
              <select
                value={emailColumn}
                onChange={(e) => onEmailColumnChange(e.target.value)}
                className="w-full bg-slate-50 border border-slate-300 rounded-xl px-3 py-2 text-xs font-semibold text-slate-900 focus:ring-2 focus:ring-indigo-500 outline-none"
              >
                {recipientsData.columns.map((col) => (
                  <option key={col} value={col}>
                    Column: {col}
                  </option>
                ))}
              </select>
            </div>

            {/* Quick Preview Header */}
            <div className="bg-slate-50 p-3 rounded-xl border border-slate-200">
              <div className="text-[11px] font-semibold text-slate-500 uppercase tracking-wider">Detected Variables:</div>
              <div className="flex flex-wrap gap-1 mt-1">
                {recipientsData.columns.map((col) => (
                  <span key={col} className="text-[10px] bg-white border border-slate-300 font-mono text-slate-700 px-1.5 py-0.5 rounded-md">
                    {`{{${col}}}`}
                  </span>
                ))}
              </div>
            </div>
          </div>

        </div>
      )}

      {/* Duplicate Emails Alert */}
      {duplicateInfo && (
        <div className="p-4 bg-amber-50 border border-amber-300 rounded-2xl flex items-start space-x-3 text-amber-800 text-xs">
          <AlertTriangle className="w-5 h-5 text-amber-600 shrink-0 mt-0.5" />
          <div>
            <span className="font-bold">Duplicate email IDs detected!</span> Found in rows: 
            <span className="font-mono bg-amber-100 px-1.5 py-0.5 rounded text-amber-900 mx-1">{duplicateInfo.rows}</span>.
            Please review or clean your file to avoid sending duplicate emails.
          </div>
        </div>
      )}

      {/* Parsing Error Message */}
      {errorMsg && (
        <div className="p-4 bg-red-50 border border-red-200 rounded-2xl flex items-center space-x-3 text-red-700 text-xs font-medium">
          <AlertTriangle className="w-4 h-4 text-red-500 shrink-0" />
          <span>{errorMsg}</span>
        </div>
      )}

    </div>
  );
}
