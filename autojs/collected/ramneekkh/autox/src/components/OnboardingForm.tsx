import React, { useState, useEffect } from 'react';
import { OnboardingForm as FormType, cn } from '../lib/utils';
import { motion } from 'motion/react';
import { 
  CarFront, 
  Sparkles, 
  Coins, 
  Calendar, 
  User, 
  CreditCard, 
  Phone, 
  Briefcase, 
  TrendingUp, 
  Percent,
  ShieldAlert
} from 'lucide-react';

interface FormProps {
  data: FormType;
  onFormUpdate?: (newData: Partial<FormType>) => void;
}

export function OnboardingFormDisplay({ data, onFormUpdate }: FormProps) {
  // Use local states to smooth slider interactions if needed, synced with parent
  const [loanAmount, setLoanAmount] = useState<number>(data.requestedAmount || 20000);
  const [tenure, setTenure] = useState<number>(data.tenureMonths || 36);

  const maxLoan = data.maxLoanLimitThb || 50000;
  const valThb = data.estimatedValueThb || 60000;
  
  // Monthly interest rate depends on vehicle type: Motorcycle: 1.2%, Pickup: 0.99%, Car: 1.1%
  const getInterestRate = (): number => {
    if (data.vehicleType === 'motorcycle') return 1.2;
    if (data.vehicleType === 'pickup') return 0.99;
    return 1.1;
  };

  const rate = getInterestRate();

  // Calculate monthly payment in Thai Baht: (Principal / Tenure) + (Principal * InterestRate)
  // standard flat rate calculation for car pawn loans in Thailand
  const monthlyPayment = Math.round((loanAmount / tenure) + (loanAmount * (rate / 100)));

  useEffect(() => {
    if (data.requestedAmount && data.requestedAmount !== loanAmount) {
      setLoanAmount(data.requestedAmount);
    }
  }, [data.requestedAmount]);

  useEffect(() => {
    if (data.tenureMonths && data.tenureMonths !== tenure) {
      setTenure(data.tenureMonths);
    }
  }, [data.tenureMonths]);

  const handleAmountChange = (val: number) => {
    setLoanAmount(val);
    if (onFormUpdate) {
      onFormUpdate({ requestedAmount: val });
    }
  };

  const handleTenureChange = (val: number) => {
    setTenure(val);
    if (onFormUpdate) {
      onFormUpdate({ tenureMonths: val });
    }
  };

  const getVehiclePlaceholder = () => {
    if (data.vehicleType === 'pickup') return 'https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&w=800&q=80';
    if (data.vehicleType === 'motorcycle') return 'https://images.unsplash.com/photo-1568772585407-9361f9bf3a87?auto=format&fit=crop&w=800&q=80';
    return 'https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=800&q=80';
  };

  // Scan hot-spots dynamically drawn on vehicle
  const HOT_SPOTS = [
    { top: '25%', left: '45%', label: 'Engine Bay', status: 'Excellent', detail: 'Perfect compression' },
    { top: '60%', left: '25%', label: 'Front Alloy & Tires', status: '8.5/10', detail: '8mm tread remaining' },
    { top: '45%', left: '75%', label: 'Body & Paint', status: 'Clean', detail: 'Minor rear tail scuff' },
  ];

  return (
    <div className="flex flex-col gap-10 text-slate-900 text-left">
      
      {/* AI Authenticity Warning Banner */}
      {data.isAuthenticPhoto === false && (
        <div className="bg-rose-50 border border-rose-200 text-rose-850 p-5 rounded-3xl shadow-sm flex items-start gap-3.5 leading-relaxed">
          <ShieldAlert className="w-6 h-6 text-rose-600 shrink-0 mt-0.5" />
          <div>
            <h5 className="font-bold text-rose-900 text-base">AI Underwriting Alert: Authenticity Flag Raised!</h5>
            <p className="text-rose-700 mt-1 text-xs leading-relaxed">
              {data.fakeDetectionReason || 'Our Gemini vision inspection indicates this image may be stock, computer-generated, or not an authentic photograph of a physical vehicle. A manual branch audit will be required to confirm the final loan approval.'}
            </p>
          </div>
        </div>
      )}

      {/* Part 1: Vehicle Appraisal (Left) & Live Loan Builder (Right) */}
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-8 items-stretch">
        
        {/* Left Column: AI Image Assessment & Hotspots (5 cols) */}
        <div className="lg:col-span-5 flex flex-col bg-slate-50 border border-slate-200 rounded-[32px] overflow-hidden shadow-sm">
          <div className="h-56 relative overflow-hidden bg-slate-900 shrink-0">
            <img 
              src={data.imageUrl || getVehiclePlaceholder()} 
              alt="Vehicle Underwriting Scan" 
              className={cn("w-full h-full object-cover", data.isAuthenticPhoto === false ? "opacity-50 grayscale" : "opacity-80")}
            />
            {/* Overlay Glowing Tech grid */}
            <div className="absolute inset-0 bg-[radial-gradient(#f973160a_1px,transparent_1px)] bg-[size:16px_16px]" />
            
            {/* Hotspots mapping */}
            {data.isAuthenticPhoto !== false && HOT_SPOTS.map((spot, i) => (
              <div 
                key={i} 
                className="absolute group cursor-pointer" 
                style={{ top: spot.top, left: spot.left }}
              >
                <span className="flex h-4 w-4 relative">
                  <span className="animate-ping absolute inline-flex h-full w-full rounded-full bg-orange-400 opacity-75"></span>
                  <span className="relative inline-flex rounded-full h-4 w-4 bg-orange-500"></span>
                </span>
                
                {/* Tooltip */}
                <div className="absolute z-30 bottom-6 left-1/2 -translate-x-1/2 hidden group-hover:block w-40 bg-slate-900 text-white text-[10px] p-3 rounded-xl shadow-xl border border-slate-800 leading-relaxed">
                  <p className="font-bold text-orange-400">{spot.label}</p>
                  <p className="text-slate-300 font-semibold mt-0.5">{spot.status}</p>
                  <p className="text-slate-500 mt-0.5">{spot.detail}</p>
                </div>
              </div>
            ))}
            
            <div className="absolute top-4 right-4 px-3 py-1 bg-orange-500 text-white text-[10px] font-bold uppercase tracking-widest rounded-full flex items-center gap-1.5 shadow-md">
              <Sparkles className="w-3 h-3 animate-spin" />
              <span>{data.isAuthenticPhoto === false ? "AI Authenticity Flagged" : "AI Image Scan Complete"}</span>
            </div>
          </div>

          <div className="p-6 flex-1 flex flex-col justify-between">
            <div>
              <div className="flex items-center justify-between mb-4">
                <span className="text-xs font-bold text-orange-600 uppercase tracking-widest">Assessment Details</span>
                <div className={cn(
                  "flex items-center gap-1 border px-2.5 py-1 rounded-full",
                  data.isAuthenticPhoto === false 
                    ? "bg-rose-50 text-rose-700 border-rose-100"
                    : "bg-orange-50 text-orange-700 border-orange-100"
                )}>
                  <TrendingUp className="w-3.5 h-3.5" />
                  <span className="text-xs font-extrabold">{data.isAuthenticPhoto === false ? 0 : (data.conditionScore || 90)}% Condition</span>
                </div>
              </div>
              
              <h4 className="text-xl font-bold text-slate-800 mb-2 leading-tight">
                {data.year} {data.make} {data.model}
              </h4>
              
              <p className="text-slate-400 text-xs mb-3 font-semibold uppercase tracking-wider">Color: {data.color || 'Silver'}</p>
              
              {/* License Plate & Authenticity Badges */}
              <div className="flex flex-wrap items-center gap-2 mb-5">
                {data.licensePlate && data.licensePlate !== 'NOT_FOUND' && (
                  <div className="flex items-center gap-1.5 bg-amber-50 border border-amber-200 px-2.5 py-1 rounded-xl shadow-inner">
                    <span className="text-[8px] font-black text-amber-600 uppercase tracking-wider">Thai Plate</span>
                    <span className="text-xs font-extrabold text-slate-800 tracking-wide font-mono">{data.licensePlate}</span>
                  </div>
                )}

                {data.isAuthenticPhoto !== undefined && (
                  <div className={cn(
                    "flex items-center gap-1 px-2.5 py-1 rounded-xl border text-[9px] font-extrabold uppercase tracking-wider",
                    data.isAuthenticPhoto 
                      ? "bg-emerald-50 border-emerald-200 text-emerald-700"
                      : "bg-rose-50 border-rose-200 text-rose-700 animate-bounce"
                  )}>
                    <span>{data.isAuthenticPhoto ? "✓ Authentic Photo" : "✗ Non-Authentic Photo"}</span>
                  </div>
                )}
              </div>

              <div className="bg-white border border-slate-100 p-4 rounded-2xl shadow-inner mb-4">
                <p className="text-slate-600 italic text-sm leading-relaxed">
                  "{data.conditionSummary || 'Scanning body frame, tires, and engine components for damage. Vehicle structure is robust and original.'}"
                </p>
              </div>
            </div>

            <div className="bg-orange-50/50 border border-orange-100/60 p-4 rounded-2xl flex items-center gap-3.5">
              <Coins className="w-8 h-8 text-orange-500 shrink-0" />
              <div>
                <span className="text-[10px] font-bold text-slate-400 uppercase tracking-wider block">Thai Market Appraisal</span>
                <span className="text-lg font-extrabold text-slate-800">{(data.estimatedValueThb || 580000).toLocaleString()} THB</span>
              </div>
            </div>
          </div>
        </div>

        {/* Right Column: Interactive Loan Builder Sliders (7 cols) */}
        <div className="lg:col-span-7 flex flex-col bg-white border border-slate-200 rounded-[32px] p-8 shadow-sm justify-between">
          <div>
            <div className="flex justify-between items-center border-b border-slate-100 pb-5 mb-6">
              <div>
                <h3 className="text-2xl font-extrabold text-slate-800 tracking-tight">Loan Builder</h3>
                <p className="text-slate-400 text-xs mt-1">Adjust terms dynamically to suit your cashflow needs.</p>
              </div>
              <div className="text-right">
                <span className="text-[9px] font-bold text-orange-500 uppercase tracking-widest block">Max Approved Limit</span>
                <span className="text-xl font-extrabold text-orange-500">{maxLoan.toLocaleString()} Baht</span>
              </div>
            </div>

            {/* SLIDER 1: Loan Amount */}
            <div className="mb-8">
              <div className="flex justify-between items-baseline mb-2.5">
                <label className="text-xs font-bold text-slate-500 uppercase tracking-wider">Requested Cash Amount</label>
                <span className="text-2xl font-extrabold text-orange-500 font-mono">{loanAmount.toLocaleString()} <span className="text-sm font-bold">THB</span></span>
              </div>
              <input 
                type="range" 
                min={10000} 
                max={maxLoan}
                step={5000}
                value={loanAmount}
                onChange={(e) => handleAmountChange(Number(e.target.value))}
                className="w-full h-2.5 bg-slate-100 rounded-lg appearance-none cursor-pointer accent-orange-500"
              />
              <div className="flex justify-between text-[10px] text-slate-400 font-bold mt-2 font-mono">
                <span>10,000 THB</span>
                <span>{Math.round(maxLoan / 2).toLocaleString()} THB</span>
                <span>{maxLoan.toLocaleString()} THB</span>
              </div>
            </div>

            {/* SLIDER 2: Loan Tenure */}
            <div className="mb-8">
              <div className="flex justify-between items-baseline mb-2.5">
                <label className="text-xs font-bold text-slate-500 uppercase tracking-wider">Repayment Tenure</label>
                <span className="text-2xl font-extrabold text-slate-800 font-mono">{tenure} <span className="text-sm font-bold text-slate-500">Months</span></span>
              </div>
              <div className="grid grid-cols-5 gap-2">
                {[12, 24, 36, 48, 60].map((m) => (
                  <button
                    key={m}
                    type="button"
                    onClick={() => handleTenureChange(m)}
                    className={cn(
                      "py-3 rounded-xl border text-sm font-extrabold transition-all duration-300",
                      tenure === m 
                        ? "bg-orange-500 text-white border-orange-500 shadow-lg shadow-orange-500/20 scale-[1.05]" 
                        : "bg-slate-50 text-slate-600 border-slate-200 hover:bg-slate-100"
                    )}
                  >
                    {m} Mo
                  </button>
                ))}
              </div>
            </div>
          </div>

          {/* Live Calculation Summary Card */}
          <div className="bg-gradient-to-tr from-slate-900 to-slate-850 text-white p-6 rounded-3xl flex flex-col md:flex-row items-center justify-between gap-6 shadow-xl relative overflow-hidden border border-slate-800">
            <div className="absolute top-0 right-0 w-40 h-40 bg-orange-500/5 rounded-full blur-2xl pointer-events-none" />
            <div>
              <div className="flex items-center gap-2 text-orange-400 mb-1.5">
                <Percent className="w-4 h-4" />
                <span className="text-[10px] font-extrabold uppercase tracking-wider font-mono">Interest Rate: {rate}% Flat / month</span>
              </div>
              <p className="text-xs text-slate-400 leading-relaxed max-w-xs">
                Low interest title loan with no hidden fees. Approved dynamically by AutoX Underwriting engine.
              </p>
            </div>
            
            <div className="text-center md:text-right shrink-0 bg-slate-800/50 px-6 py-4 rounded-2xl border border-slate-800 w-full md:w-auto">
              <span className="text-[10px] font-bold text-slate-400 uppercase tracking-widest block mb-1">Estimated Installment</span>
              <span className="text-3xl font-black text-orange-400 font-mono">
                {monthlyPayment.toLocaleString()} <span className="text-xs font-bold text-slate-300">THB/mo</span>
              </span>
            </div>
          </div>

        </div>
      </div>

      {/* Part 2: Borrower Profile Form */}
      <div className="bg-slate-50 border border-slate-200 p-8 rounded-[32px] shadow-sm">
        <div className="flex items-center gap-3 mb-8 border-b border-slate-200/60 pb-4">
          <div className="w-8 h-8 bg-orange-100 rounded-lg flex items-center justify-center text-orange-500 shadow-sm">
            <User className="w-5 h-5" />
          </div>
          <h3 className="text-xl font-bold text-slate-800 tracking-tight">
            Borrower Profile & Identity
          </h3>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
          {/* Full Name */}
          <div className="relative">
            <label className="block text-[10px] font-bold text-slate-500 uppercase tracking-widest mb-2 ml-1 flex items-center gap-1">
              <User className="w-3.5 h-3.5" />
              Full Name
            </label>
            <input 
              type="text" 
              value={data.fullName || ''}
              onChange={(e) => onFormUpdate && onFormUpdate({ fullName: e.target.value })}
              placeholder="e.g. Somchai Jaidee (Thai ID matched)"
              className={cn(
                "w-full rounded-xl px-4 py-3.5 text-slate-800 font-medium border transition-all duration-300 focus:outline-none focus:ring-2 focus:ring-orange-500/20",
                data.fullName 
                  ? "bg-emerald-50/50 border-emerald-200" 
                  : "bg-white border-slate-200 focus:border-orange-500"
              )}
            />
            {data.fullName && (
              <div className="absolute right-4 top-[38px] text-emerald-500">
                <svg className="w-5 h-5" fill="currentColor" viewBox="0 0 20 20">
                  <path fillRule="evenodd" d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z" clipRule="evenodd" />
                </svg>
              </div>
            )}
          </div>

          {/* National ID */}
          <div className="relative">
            <label className="block text-[10px] font-bold text-slate-500 uppercase tracking-widest mb-2 ml-1 flex items-center gap-1">
              <CreditCard className="w-3.5 h-3.5" />
              Thai National ID (13 Digits)
            </label>
            <input 
              type="text" 
              maxLength={13}
              value={data.nationalId || ''}
              onChange={(e) => onFormUpdate && onFormUpdate({ nationalId: e.target.value.replace(/\D/g, '') })}
              placeholder="e.g. 1100200300401"
              className={cn(
                "w-full rounded-xl px-4 py-3.5 text-slate-800 font-medium border transition-all duration-300 focus:outline-none focus:ring-2 focus:ring-orange-500/20",
                data.nationalId && data.nationalId.length === 13
                  ? "bg-emerald-50/50 border-emerald-200" 
                  : "bg-white border-slate-200 focus:border-orange-500"
              )}
            />
            {data.nationalId && data.nationalId.length === 13 && (
              <div className="absolute right-4 top-[38px] text-emerald-500">
                <svg className="w-5 h-5" fill="currentColor" viewBox="0 0 20 20">
                  <path fillRule="evenodd" d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z" clipRule="evenodd" />
                </svg>
              </div>
            )}
          </div>

          {/* Phone Number */}
          <div className="relative">
            <label className="block text-[10px] font-bold text-slate-500 uppercase tracking-widest mb-2 ml-1 flex items-center gap-1">
              <Phone className="w-3.5 h-3.5" />
              Thai Mobile Number
            </label>
            <input 
              type="text" 
              value={data.phoneNumber || ''}
              onChange={(e) => onFormUpdate && onFormUpdate({ phoneNumber: e.target.value })}
              placeholder="e.g. 081-234-5678"
              className={cn(
                "w-full rounded-xl px-4 py-3.5 text-slate-800 font-medium border transition-all duration-300 focus:outline-none focus:ring-2 focus:ring-orange-500/20",
                data.phoneNumber 
                  ? "bg-emerald-50/50 border-emerald-200" 
                  : "bg-white border-slate-200 focus:border-orange-500"
              )}
            />
            {data.phoneNumber && (
              <div className="absolute right-4 top-[38px] text-emerald-500">
                <svg className="w-5 h-5" fill="currentColor" viewBox="0 0 20 20">
                  <path fillRule="evenodd" d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z" clipRule="evenodd" />
                </svg>
              </div>
            )}
          </div>

          {/* Occupation */}
          <div className="relative">
            <label className="block text-[10px] font-bold text-slate-500 uppercase tracking-widest mb-2 ml-1 flex items-center gap-1">
              <Briefcase className="w-3.5 h-3.5" />
              Occupation / Income Source
            </label>
            <select 
              value={data.occupation || ''}
              onChange={(e) => onFormUpdate && onFormUpdate({ occupation: e.target.value })}
              className={cn(
                "w-full rounded-xl px-4 py-3.5 text-slate-800 font-medium border transition-all duration-300 focus:outline-none focus:ring-2 focus:ring-orange-500/20 appearance-none bg-white",
                data.occupation 
                  ? "bg-emerald-50/50 border-emerald-200" 
                  : "bg-white border-slate-200 focus:border-orange-500"
              )}
            >
              <option value="" disabled>Select Occupation...</option>
              <option value="Rice / Fruit Farmer">🌾 Rice / Fruit Farmer</option>
              <option value="Street Food Vendor">🍜 Street Food Vendor / Small Merchant</option>
              <option value="Grab / Delivery Rider">🏍️ Grab / Delivery Rider</option>
              <option value="Motorcycle Taxi Rider">🛵 Motorcycle Taxi Rider</option>
              <option value="Factory Worker">🏭 Factory Worker</option>
              <option value="Private Company Employee">💼 Private Company Employee</option>
              <option value="Self-Employed / Freelancer">🛠️ Self-Employed / Freelancer</option>
            </select>
            <div className="pointer-events-none absolute inset-y-0 right-4 top-[30px] flex items-center px-2 text-slate-400">
              <svg className="fill-current h-4 w-4" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 20 20">
                <path d="M9.293 12.95l.707.707L15.657 8l-1.414-1.414L10 10.828 5.757 6.586 4.343 8z"/>
              </svg>
            </div>
            {data.occupation && (
              <div className="absolute right-10 top-[38px] text-emerald-500">
                <svg className="w-5 h-5" fill="currentColor" viewBox="0 0 20 20">
                  <path fillRule="evenodd" d="M16.707 5.293a1 1 0 010 1.414l-8 8a1 1 0 01-1.414 0l-4-4a1 1 0 011.414-1.414L8 12.586l7.293-7.293a1 1 0 011.414 0z" clipRule="evenodd" />
                </svg>
              </div>
            )}
          </div>
        </div>

        {/* Helper notice */}
        <div className="mt-6 flex gap-2 items-start bg-amber-50 text-amber-800 p-3.5 rounded-2xl border border-amber-100/80 text-xs">
          <ShieldAlert className="w-4.5 h-4.5 text-amber-600 shrink-0 mt-0.5" />
          <p className="leading-relaxed">
            <strong>No guarantor needed!</strong> You will keep your vehicle to drive. Simply complete these profile details, and bring your Blue Registration Book (for cars) or Green Book (for motorcycles) to any branch to finish the transaction.
          </p>
        </div>
      </div>

    </div>
  );
}
