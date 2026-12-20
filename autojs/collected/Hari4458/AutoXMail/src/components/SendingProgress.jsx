import React, { useEffect, useState } from 'react';
import { Send, CheckCircle2, XCircle, Clock, AlertTriangle, ShieldAlert, ArrowRight, Loader2 } from 'lucide-react';
import { API_BASE } from '../apiConfig';

export default function SendingProgress({ sessionId, onFinished }) {
  const [stats, setStats] = useState({
    total: 0,
    sent: 0,
    failed: 0,
    remaining: 0,
    isFinished: false,
    isCancelled: false,
    logs: [],
  });
  const [cancelling, setCancelling] = useState(false);

  useEffect(() => {
    if (!sessionId) return;

    // Connect to Server-Sent Events endpoint
    const eventSource = new EventSource(`${API_BASE}/api/send-progress/${sessionId}`);

    eventSource.onmessage = (event) => {
      try {
        const data = JSON.parse(event.data);
        setStats(data);

        if (data.isFinished || data.isCancelled) {
          eventSource.close();
        }
      } catch (err) {
        console.error('Error parsing SSE event:', err);
      }
    };

    eventSource.onerror = (err) => {
      console.error('SSE Error:', err);
      eventSource.close();
    };

    return () => {
      eventSource.close();
    };
  }, [sessionId]);

  const handleCancel = async () => {
    if (!confirm('Are you sure you want to cancel the bulk email job? Sent emails cannot be recalled.')) {
      return;
    }
    setCancelling(true);
    try {
      await fetch(`${API_BASE}/api/cancel-bulk`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ sessionId }),
      });
    } catch (err) {
      console.error('Failed to send cancel signal:', err);
    } finally {
      setCancelling(false);
    }
  };

  const pct = stats.total > 0 ? Math.round(((stats.sent + stats.failed) / stats.total) * 100) : 0;

  return (
    <div className="max-w-5xl mx-auto py-8 px-4 space-y-6">
      
      {/* Header & Status Card */}
      <div className="bg-white border border-slate-200 rounded-2xl p-6 shadow-xs">
        
        <div className="flex flex-wrap items-center justify-between gap-4 pb-6 border-b border-slate-100">
          <div className="flex items-center space-x-3">
            <div className={`w-12 h-12 rounded-2xl flex items-center justify-center text-white ${
              stats.isFinished ? 'bg-emerald-600' : stats.isCancelled ? 'bg-amber-600' : 'bg-indigo-600 animate-pulse'
            }`}>
              {stats.isFinished ? <CheckCircle2 className="w-6 h-6" /> : <Send className="w-6 h-6" />}
            </div>
            <div>
              <h1 className="text-xl font-bold text-slate-900">
                {stats.isFinished ? 'Dispatch Complete!' : stats.isCancelled ? 'Sending Job Cancelled' : 'Sending Bulk Emails...'}
              </h1>
              <p className="text-xs text-slate-500 mt-0.5">
                Session ID: <span className="font-mono text-slate-700 bg-slate-100 px-2 py-0.5 rounded">{sessionId}</span>
              </p>
            </div>
          </div>

          <div className="flex items-center space-x-3">
            {!stats.isFinished && !stats.isCancelled && (
              <button
                onClick={handleCancel}
                disabled={cancelling}
                className="px-4 py-2 bg-red-50 hover:bg-red-100 text-red-600 text-xs font-semibold rounded-xl border border-red-200 transition-all flex items-center space-x-1.5"
              >
                <XCircle className="w-4 h-4" />
                <span>{cancelling ? 'Cancelling...' : 'Cancel Sending'}</span>
              </button>
            )}

            {(stats.isFinished || stats.isCancelled) && (
              <button
                onClick={() => onFinished(stats)}
                className="px-5 py-2.5 bg-indigo-600 hover:bg-indigo-700 text-white text-xs font-bold rounded-xl shadow-md transition-all flex items-center space-x-2"
              >
                <span>View Detailed Report</span>
                <ArrowRight className="w-4 h-4" />
              </button>
            )}
          </div>
        </div>

        {/* Progress Bar */}
        <div className="mt-6">
          <div className="flex items-center justify-between text-xs font-bold text-slate-700 mb-2">
            <span>
              Sending emails... <span className="text-indigo-600 font-extrabold">{stats.sent + stats.failed}</span> of {stats.total}
            </span>
            <span className="font-mono bg-indigo-50 text-indigo-700 px-2.5 py-0.5 rounded-full border border-indigo-200">
              {pct}%
            </span>
          </div>

          <div className="w-full bg-slate-100 h-3.5 rounded-full overflow-hidden p-0.5 border border-slate-200">
            <div
              className={`h-full rounded-full transition-all duration-500 ${
                stats.isFinished ? 'bg-emerald-500' : stats.isCancelled ? 'bg-amber-500' : 'bg-indigo-600'
              }`}
              style={{ width: `${pct}%` }}
            />
          </div>
        </div>

        {/* Stats Cards Grid */}
        <div className="grid grid-cols-2 sm:grid-cols-4 gap-4 mt-6">
          <div className="bg-slate-50 border border-slate-200 rounded-xl p-4 text-center">
            <div className="text-2xl font-black text-slate-900">{stats.total}</div>
            <div className="text-[10px] font-bold uppercase tracking-wider text-slate-500 mt-1">Total Queued</div>
          </div>
          <div className="bg-emerald-50 border border-emerald-200 rounded-xl p-4 text-center">
            <div className="text-2xl font-black text-emerald-600">{stats.sent}</div>
            <div className="text-[10px] font-bold uppercase tracking-wider text-emerald-700 mt-1">Sent Successfully</div>
          </div>
          <div className="bg-red-50 border border-red-200 rounded-xl p-4 text-center">
            <div className="text-2xl font-black text-red-600">{stats.failed}</div>
            <div className="text-[10px] font-bold uppercase tracking-wider text-red-700 mt-1">Failed</div>
          </div>
          <div className="bg-amber-50 border border-amber-200 rounded-xl p-4 text-center">
            <div className="text-2xl font-black text-amber-600">{stats.remaining}</div>
            <div className="text-[10px] font-bold uppercase tracking-wider text-amber-700 mt-1">Remaining</div>
          </div>
        </div>

      </div>

      {/* Live Log Table */}
      <div className="bg-white border border-slate-200 rounded-2xl shadow-xs overflow-hidden">
        <div className="p-4 border-b border-slate-200 bg-slate-50 flex items-center justify-between">
          <h3 className="text-xs font-bold uppercase tracking-wider text-slate-700 flex items-center space-x-2">
            <Clock className="w-4 h-4 text-indigo-600" />
            <span>Live Dispatch Logs</span>
          </h3>
          <span className="text-[11px] text-slate-500">Auto-refreshing via SSE</span>
        </div>

        <div className="max-h-96 overflow-y-auto">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-100/70 border-b border-slate-200 text-slate-600 font-semibold sticky top-0">
              <tr>
                <th className="py-2.5 px-4">#</th>
                <th className="py-2.5 px-4">Recipient Email</th>
                <th className="py-2.5 px-4">Status</th>
                <th className="py-2.5 px-4">Timestamp</th>
                <th className="py-2.5 px-4">Error / Details</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-100">
              {stats.logs.map((log) => {
                const isSuccess = log.status === 'success';
                const isFailed = log.status === 'failed';
                const isSending = log.status === 'sending';

                return (
                  <tr key={log.index} className="hover:bg-slate-50">
                    <td className="py-2.5 px-4 font-mono text-slate-400">{log.index}</td>
                    <td className="py-2.5 px-4 font-medium text-slate-900">{log.email}</td>
                    <td className="py-2.5 px-4">
                      {isSuccess && (
                        <span className="inline-flex items-center space-x-1 bg-emerald-50 text-emerald-700 border border-emerald-200 px-2 py-0.5 rounded-full text-[11px] font-bold">
                          <CheckCircle2 className="w-3 h-3 text-emerald-600" />
                          <span>Sent</span>
                        </span>
                      )}
                      {isFailed && (
                        <span className="inline-flex items-center space-x-1 bg-red-50 text-red-700 border border-red-200 px-2 py-0.5 rounded-full text-[11px] font-bold">
                          <XCircle className="w-3 h-3 text-red-600" />
                          <span>Failed</span>
                        </span>
                      )}
                      {isSending && (
                        <span className="inline-flex items-center space-x-1 bg-indigo-50 text-indigo-700 border border-indigo-200 px-2 py-0.5 rounded-full text-[11px] font-bold">
                          <Loader2 className="w-3 h-3 animate-spin text-indigo-600" />
                          <span>Sending...</span>
                        </span>
                      )}
                    </td>
                    <td className="py-2.5 px-4 text-slate-500 font-mono text-[11px]">{log.timestamp}</td>
                    <td className="py-2.5 px-4 text-slate-500 font-mono text-[11px]">
                      {log.error ? (
                        <span className="text-red-600 font-sans font-medium">{log.error}</span>
                      ) : (
                        <span className="text-slate-400">-</span>
                      )}
                    </td>
                  </tr>
                );
              })}

              {stats.logs.length === 0 && (
                <tr>
                  <td colSpan={5} className="py-12 text-center text-slate-400 text-xs italic">
                    Initializing dispatch queue...
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>

    </div>
  );
}
