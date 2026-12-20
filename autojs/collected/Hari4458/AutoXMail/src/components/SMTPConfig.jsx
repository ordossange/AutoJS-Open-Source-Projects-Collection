import React, { useState } from 'react';
import { ShieldCheck, Mail, Lock, Server, Key, ArrowRight, CheckCircle2, AlertCircle, HelpCircle, RefreshCw } from 'lucide-react';
import { API_BASE } from '../apiConfig';

const PROVIDER_PRESETS = {
  'Resend API (Render Free Tier Recommended)': { host: 'api.resend.com', port: 443, secure: true },
  'Zoho Mail': { host: 'smtp.zoho.com', port: 587, secure: false },
  'Gmail': { host: 'smtp.gmail.com', port: 587, secure: false },
  'Outlook': { host: 'smtp.office365.com', port: 587, secure: false },
  'Yahoo': { host: 'smtp.mail.yahoo.com', port: 465, secure: true },
  'SMTP': { host: '', port: 587, secure: false },
  'Custom': { host: '', port: 587, secure: false },
};

export default function SMTPConfig({ initialConfig, onConnectSuccess }) {
  const [provider, setProvider] = useState(initialConfig?.provider || 'Resend API (Render Free Tier Recommended)');
  const [host, setHost] = useState(initialConfig?.host || PROVIDER_PRESETS['Resend API (Render Free Tier Recommended)'].host);
  const [port, setPort] = useState(initialConfig?.port || PROVIDER_PRESETS['Resend API (Render Free Tier Recommended)'].port);
  const [secure, setSecure] = useState(initialConfig?.secure ?? PROVIDER_PRESETS['Resend API (Render Free Tier Recommended)'].secure);
  const [email, setEmail] = useState(initialConfig?.email || '');
  const [appPassword, setAppPassword] = useState(initialConfig?.appPassword || '');

  const [loading, setLoading] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');
  const [successMsg, setSuccessMsg] = useState('');

  const isResend = provider.toLowerCase().includes('resend');

  const handleProviderChange = (e) => {
    const selected = e.target.value;
    setProvider(selected);
    const preset = PROVIDER_PRESETS[selected];
    if (preset) {
      setHost(preset.host);
      setPort(preset.port);
      setSecure(preset.secure);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErrorMsg('');
    setSuccessMsg('');
    setLoading(true);

    const cleanEmail = email.trim();
    const cleanAppPassword = appPassword.trim();

    if (!cleanEmail || !cleanAppPassword) {
      setErrorMsg('Email address and App Password / API Key are required.');
      setLoading(false);
      return;
    }

    try {
      const response = await fetch(`${API_BASE}/api/verify-smtp`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          provider,
          host,
          port: Number(port),
          secure,
          email: cleanEmail,
          appPassword: cleanAppPassword,
        }),
      });

      const contentType = response.headers.get('content-type');
      if (!contentType || !contentType.includes('application/json')) {
        throw new Error('Backend server unreachable or VITE_API_URL environment variable is missing in deployment.');
      }

      const data = await response.json();

      if (!response.ok || !data.success) {
        throw new Error(data.message || 'SMTP Connection failed.');
      }

      setSuccessMsg(data.message || 'SMTP verified successfully! Redirecting to Compose...');

      // Use verified config from server if auto-fallback switched port/secure for cloud compatibility
      const verifiedConfig = data.smtpConfig || {
        provider,
        host,
        port: Number(port),
        secure,
        email: cleanEmail,
        appPassword: cleanAppPassword,
      };

      if (verifiedConfig.port !== Number(port)) setPort(verifiedConfig.port);
      if (verifiedConfig.secure !== secure) setSecure(verifiedConfig.secure);

      const smtpData = {
        ...verifiedConfig,
        email: cleanEmail,
        appPassword: cleanAppPassword,
        verified: true,
      };

      setTimeout(() => {
        onConnectSuccess(smtpData);
      }, 1000);
    } catch (err) {
      setErrorMsg(err.message || 'Failed to verify SMTP credentials.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-2xl mx-auto py-8 px-4">
      <div className="bg-white rounded-2xl border border-slate-200 shadow-sm p-8">
        
        {/* Header Title */}
        <div className="flex items-center space-x-3 mb-6 pb-6 border-b border-slate-100">
          <div className="w-12 h-12 rounded-xl bg-indigo-50 border border-indigo-100 flex items-center justify-center text-indigo-600">
            <ShieldCheck className="w-6 h-6" />
          </div>
          <div>
            <h1 className="text-xl font-bold text-slate-900">SMTP & Mail Server Setup</h1>
            <p className="text-sm text-slate-500">Configure your email provider to send high-deliverability bulk emails</p>
          </div>
        </div>

        {/* Error / Success Notifications */}
        {errorMsg && (
          <div className="mb-6 p-4 rounded-xl bg-red-50 border border-red-200 flex items-start space-x-3 text-red-700 text-sm whitespace-pre-line">
            <AlertCircle className="w-5 h-5 text-red-500 shrink-0 mt-0.5" />
            <div>
              <span className="font-semibold">Connection Failed:</span> {errorMsg}
            </div>
          </div>
        )}

        {successMsg && (
          <div className="mb-6 p-4 rounded-xl bg-emerald-50 border border-emerald-200 flex items-center space-x-3 text-emerald-700 text-sm">
            <CheckCircle2 className="w-5 h-5 text-emerald-600 shrink-0" />
            <span className="font-semibold">{successMsg}</span>
          </div>
        )}

        <form onSubmit={handleSubmit} className="space-y-5">
          
          {/* Provider Selector */}
          <div>
            <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-2">
              Mail Provider <span className="text-red-500">*</span>
            </label>
            <div className="relative">
              <select
                value={provider}
                onChange={handleProviderChange}
                className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-3 text-slate-900 text-sm font-medium focus:ring-2 focus:ring-indigo-500 focus:bg-white outline-none transition-all appearance-none"
              >
                <option value="Resend API (Render Free Tier Recommended)">Resend API (HTTPS Port 443 — Recommended for Render Free Tier)</option>
                <option value="Zoho Mail">Zoho Mail (smtp.zoho.com)</option>
                <option value="Gmail">Gmail (smtp.gmail.com)</option>
                <option value="Outlook">Outlook / Office 365 (smtp.office365.com)</option>
                <option value="Yahoo">Yahoo Mail (smtp.mail.yahoo.com)</option>
                <option value="SMTP">Standard SMTP Server</option>
                <option value="Custom">Custom Provider Setup</option>
              </select>
              <div className="absolute right-4 top-3.5 text-slate-400 pointer-events-none text-xs font-semibold">
                ▼
              </div>
            </div>
          </div>

          {/* Host & Port Row */}
          {!isResend && (
            <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
              <div className="sm:col-span-2">
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-2">
                  SMTP Host <span className="text-red-500">*</span>
                </label>
                <div className="relative">
                  <Server className="w-4 h-4 text-slate-400 absolute left-3.5 top-3.5" />
                  <input
                    type="text"
                    required
                    placeholder="e.g. smtp.zoho.com"
                    value={host}
                    onChange={(e) => setHost(e.target.value)}
                    className="w-full bg-slate-50 border border-slate-300 rounded-xl pl-10 pr-4 py-2.5 text-slate-900 text-sm font-medium focus:ring-2 focus:ring-indigo-500 focus:bg-white outline-none"
                  />
                </div>
              </div>

              <div>
                <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-2">
                  Port <span className="text-red-500">*</span>
                </label>
                <input
                  type="number"
                  required
                  placeholder="587"
                  value={port}
                  onChange={(e) => setPort(e.target.value)}
                  className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-2.5 text-slate-900 text-sm font-medium focus:ring-2 focus:ring-indigo-500 focus:bg-white outline-none"
                />
              </div>
            </div>
          )}

          {/* SSL/TLS Toggle */}
          {!isResend && (
            <div className="flex items-center justify-between p-3.5 bg-slate-50 rounded-xl border border-slate-200">
              <div className="flex items-center space-x-3">
                <Lock className="w-4 h-4 text-indigo-600" />
                <div>
                  <div className="text-xs font-bold text-slate-900">Use SSL/TLS Security</div>
                  <div className="text-[11px] text-slate-500">Port 465 (SSL) or Port 587 (TLS/STARTTLS)</div>
                </div>
              </div>
              <label className="relative inline-flex items-center cursor-pointer">
                <input
                  type="checkbox"
                  checked={secure}
                  onChange={(e) => setSecure(e.target.checked)}
                  className="sr-only peer"
                />
                <div className="w-11 h-6 bg-slate-300 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-slate-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-indigo-600"></div>
              </label>
            </div>
          )}

          {/* Email Address */}
          <div>
            <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-2">
              {isResend ? 'Sender Email Address' : 'Email Address'} <span className="text-red-500">*</span>
            </label>
            <div className="relative">
              <Mail className="w-4 h-4 text-slate-400 absolute left-3.5 top-3.5" />
              <input
                type="email"
                required
                placeholder={isResend ? "onboarding@resend.dev or your@domain.com" : "your@domain.com"}
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                className="w-full bg-slate-50 border border-slate-300 rounded-xl pl-10 pr-4 py-2.5 text-slate-900 text-sm font-medium focus:ring-2 focus:ring-indigo-500 focus:bg-white outline-none"
              />
            </div>
          </div>

          {/* App Password or API Key */}
          <div>
            <label className="block text-xs font-bold uppercase tracking-wider text-slate-700 mb-2">
              {isResend ? 'Resend API Key' : 'App Password'} <span className="text-red-500">*</span>
            </label>
            <div className="relative">
              <Key className="w-4 h-4 text-slate-400 absolute left-3.5 top-3.5" />
              <input
                type="password"
                required
                placeholder={isResend ? "re_123456789..." : "•••• •••• •••• ••••"}
                value={appPassword}
                onChange={(e) => setAppPassword(e.target.value)}
                className="w-full bg-slate-50 border border-slate-300 rounded-xl pl-10 pr-4 py-2.5 text-slate-900 text-sm font-medium focus:ring-2 focus:ring-indigo-500 focus:bg-white outline-none font-mono"
              />
            </div>
            <div className="flex items-center space-x-1.5 mt-2 text-slate-500 text-xs">
              <HelpCircle className="w-3.5 h-3.5 text-slate-400" />
              <span>
                {isResend
                  ? 'Get your free Resend API key at resend.com/api-keys (3,000 free emails/mo over HTTPS Port 443)'
                  : 'Use App Password generated from your mail provider settings (Zoho/Gmail/Outlook)'}
              </span>
            </div>
          </div>

          {/* Connect Button */}
          <div className="pt-4">
            <button
              type="submit"
              disabled={loading}
              className="w-full bg-indigo-600 hover:bg-indigo-700 active:bg-indigo-800 text-white font-semibold py-3.5 px-6 rounded-xl shadow-md shadow-indigo-100 flex items-center justify-center space-x-2 transition-all disabled:opacity-60"
            >
              {loading ? (
                <>
                  <RefreshCw className="w-4 h-4 animate-spin" />
                  <span>Verifying SMTP Connection...</span>
                </>
              ) : (
                <>
                  <span>Connect & Continue</span>
                  <ArrowRight className="w-4 h-4" />
                </>
              )}
            </button>
          </div>

        </form>

      </div>
    </div>
  );
}
