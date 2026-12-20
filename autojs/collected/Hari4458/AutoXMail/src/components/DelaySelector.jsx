import React, { useState } from 'react';
import { Clock, Shield } from 'lucide-react';

const DELAY_OPTIONS = [
  { label: "2 Seconds", value: 2000 },
  { label: "5 Seconds", value: 5000 },
  { label: "15 Seconds", value: 15000 },
  { label: "30 Seconds", value: 30000 },
  { label: "1 Minute", value: 60000 },
  { label: "2 Minutes", value: 120000 },
  { label: "5 Minutes", value: 300000 },
  { label: "15 Minutes", value: 900000 },
  { label: "30 Minutes", value: 1800000 },
  { label: "1 Hour", value: 3600000 },
  { label: "2 Hours", value: 7200000 },
  { label: "5 Hours", value: 18000000 },
  { label: "15 Hours", value: 54000000 },
  { label: "24 Hours", value: 86400000 },
  { label: "Custom Time", value: "custom" },
];

export default function DelaySelector({ sendDelay, onDelayChange }) {
  const [selectedOption, setSelectedOption] = useState(
    typeof sendDelay === 'number' && DELAY_OPTIONS.some(o => o.value === sendDelay)
      ? sendDelay
      : 'custom'
  );
  const [customValue, setCustomValue] = useState(1);
  const [customUnit, setCustomUnit] = useState('Seconds');

  const handleSelectChange = (e) => {
    const val = e.target.value;
    if (val === 'custom') {
      setSelectedOption('custom');
      calculateCustomDelay(customValue, customUnit);
    } else {
      const numVal = Number(val);
      setSelectedOption(numVal);
      onDelayChange(numVal);
    }
  };

  const calculateCustomDelay = (val, unit) => {
    let multiplier = 1000;
    if (unit === 'Minutes') multiplier = 60 * 1000;
    if (unit === 'Hours') multiplier = 3600 * 1000;
    onDelayChange(val * multiplier);
  };

  const handleCustomValChange = (e) => {
    const v = Math.max(1, Number(e.target.value));
    setCustomValue(v);
    calculateCustomDelay(v, customUnit);
  };

  const handleCustomUnitChange = (e) => {
    const u = e.target.value;
    setCustomUnit(u);
    calculateCustomDelay(customValue, u);
  };

  return (
    <div className="bg-white border border-slate-200 rounded-2xl p-5 shadow-xs">
      <div className="flex items-center space-x-3 mb-4">
        <div className="w-10 h-10 rounded-xl bg-amber-50 border border-amber-200 flex items-center justify-center text-amber-600">
          <Clock className="w-5 h-5" />
        </div>
        <div>
          <h3 className="text-xs font-bold uppercase tracking-wider text-slate-800">
            Send Delay / Gap Between Emails <span className="text-red-500">*</span>
          </h3>
          <p className="text-xs text-slate-500 mt-0.5">
            Setting an interval between emails helps prevent spam filters and rate limiting.
          </p>
        </div>
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 items-center">
        <div>
          <select
            value={selectedOption}
            onChange={handleSelectChange}
            className="w-full bg-slate-50 border border-slate-300 rounded-xl px-4 py-3 text-xs font-semibold text-slate-900 focus:ring-2 focus:ring-indigo-500 outline-none"
          >
            {DELAY_OPTIONS.map((opt) => (
              <option key={opt.label} value={opt.value}>
                {opt.label}
              </option>
            ))}
          </select>
        </div>

        {/* Custom Input Fields */}
        {selectedOption === 'custom' && (
          <div className="flex items-center space-x-2 bg-slate-50 p-2 rounded-xl border border-slate-200">
            <input
              type="number"
              min="1"
              value={customValue}
              onChange={handleCustomValChange}
              className="w-20 bg-white border border-slate-300 rounded-lg px-3 py-1.5 text-xs font-bold text-slate-900 outline-none focus:ring-2 focus:ring-indigo-500"
            />
            <select
              value={customUnit}
              onChange={handleCustomUnitChange}
              className="bg-white border border-slate-300 rounded-lg px-3 py-1.5 text-xs font-bold text-slate-900 outline-none focus:ring-2 focus:ring-indigo-500"
            >
              <option value="Seconds">Seconds</option>
              <option value="Minutes">Minutes</option>
              <option value="Hours">Hours</option>
            </select>
          </div>
        )}
      </div>

      <div className="mt-3 flex items-center space-x-2 text-[11px] text-slate-500">
        <Shield className="w-3.5 h-3.5 text-emerald-500" />
        <span>Recommended gap for high volume: <strong>5 Seconds</strong> to <strong>15 Seconds</strong>.</span>
      </div>
    </div>
  );
}
