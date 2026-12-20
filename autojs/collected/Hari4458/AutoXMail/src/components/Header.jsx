import React from 'react';
import { Mail, CheckCircle2, ShieldCheck, FileText, Send, BarChart2 } from 'lucide-react';

export default function Header({ currentStep, smtpConfig, onNavigate, onDisconnect }) {
  const steps = [
    { id: 'login', name: '1. SMTP Setup', icon: ShieldCheck },
    { id: 'compose', name: '2. Compose & Send', icon: FileText },
    { id: 'sending', name: '3. Progress', icon: Send },
    { id: 'report', name: '4. Summary Report', icon: BarChart2 },
  ];

  return (
    <header className="bg-white border-b border-slate-200 sticky top-0 z-40 shadow-xs">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex items-center justify-between h-16">
          
          {/* App Branding */}
          <div className="flex items-center space-x-3 cursor-pointer" onClick={() => onNavigate('login')}>
            <img src="/logo.png" alt="AutoXMail Logo" className="w-10 h-10 object-contain rounded-xl shadow-xs" />
            <div>
              <div className="flex items-center space-x-2">
                <span className="font-extrabold text-slate-900 text-lg tracking-tight">AutoXMail</span>
              </div>
              <p className="text-xs text-slate-500 hidden sm:block">Automated High-Performance Email Sender</p>
            </div>
          </div>

          {/* Step Progress Pills */}
          <div className="hidden md:flex items-center space-x-1 bg-slate-100 p-1 rounded-xl border border-slate-200">
            {steps.map((step) => {
              const Icon = step.icon;
              const isActive = currentStep === step.id;
              const isPast = (
                (currentStep === 'compose' && step.id === 'login') ||
                (currentStep === 'sending' && (step.id === 'login' || step.id === 'compose')) ||
                (currentStep === 'report' && step.id !== 'report')
              );

              return (
                <button
                  key={step.id}
                  onClick={() => {
                    if (step.id === 'login' || (step.id === 'compose' && smtpConfig?.verified)) {
                      onNavigate(step.id);
                    }
                  }}
                  disabled={!isPast && !isActive && step.id !== 'login'}
                  className={`flex items-center space-x-2 px-3 py-1.5 rounded-lg text-xs font-medium transition-all ${
                    isActive
                      ? 'bg-white text-indigo-600 shadow-xs font-semibold'
                      : isPast
                      ? 'text-slate-700 hover:text-indigo-600 hover:bg-white/60'
                      : 'text-slate-400 opacity-60 cursor-not-allowed'
                  }`}
                >
                  <Icon className={`w-3.5 h-3.5 ${isActive ? 'text-indigo-600' : isPast ? 'text-emerald-500' : ''}`} />
                  <span>{step.name}</span>
                </button>
              );
            })}
          </div>

          {/* Connection Status Badge */}
          <div className="flex items-center space-x-3">
            {smtpConfig?.verified ? (
              <div className="flex items-center space-x-2 bg-emerald-50 border border-emerald-200 text-emerald-700 text-xs px-3 py-1.5 rounded-lg">
                <CheckCircle2 className="w-4 h-4 text-emerald-600" />
                <span className="font-medium hidden sm:inline">{smtpConfig.email}</span>
                <span className="text-emerald-500 font-mono text-[10px]">({smtpConfig.provider || 'SMTP'})</span>
                {onDisconnect && (
                  <button
                    type="button"
                    onClick={onDisconnect}
                    className="ml-1.5 text-emerald-600 hover:text-red-600 hover:bg-emerald-100 p-0.5 rounded transition-colors font-bold text-xs"
                    title="Disconnect / Change Account"
                  >
                    ✕
                  </button>
                )}
              </div>
            ) : (
              <div className="flex items-center space-x-1.5 bg-amber-50 border border-amber-200 text-amber-700 text-xs px-3 py-1.5 rounded-lg font-medium">
                <div className="w-2 h-2 rounded-full bg-amber-500 animate-pulse"></div>
                <span>Not Connected</span>
              </div>
            )}
          </div>

        </div>
      </div>
    </header>
  );
}
