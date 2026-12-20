'use client';
import { useState } from 'react';
import { Shield, CheckCircle, Star, Clock, MapPin, Car, Bike, ChevronRight } from 'lucide-react';
import { bookInspection } from '@/lib/api';
import toast from 'react-hot-toast';

const CITIES = ['Karachi','Lahore','Islamabad','Rawalpindi','Faisalabad','Multan','Peshawar','Quetta'];
const PACKAGES = [
  { id:'Basic', label:'Basic Check', price:2500, duration:'45 min', points:['Engine & fluids check','Exterior inspection','Tyre condition','Basic test drive'], color:'border-[#1a2540] hover:border-slate-500' },
  { id:'Standard', label:'Standard', price:4500, duration:'90 min', points:['Everything in Basic','Brake system check','Electrical check','Suspension inspection','Interior review'], color:'border-blue-500 bg-blue-600/5', badge:'Most Popular' },
  { id:'Comprehensive', label:'Comprehensive', price:7500, duration:'2.5 hrs', points:['Everything in Standard','OBD diagnostic scan','Underbody inspection','Full report with photos','Market value estimate'], color:'border-blue-500/50 hover:border-blue-500', badge:'Best Value' },
];

export default function InspectionsPage() {
  const [step, setStep] = useState(0);
  const [pkg, setPkg] = useState('Standard');
  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState(false);
  const [form, setForm] = useState({
    customerName:'', customerEmail:'', customerPhone:'',
    vehicleType:'Car', vehicleMake:'', vehicleModel:'', vehicleYear: new Date().getFullYear(),
    city:'', address:'', preferredDate:'', preferredTime:'', notes:'',
  });
  const upd = (k, v) => setForm(p => ({ ...p, [k]: v }));

  const handleSubmit = async () => {
    setLoading(true);
    try {
      await bookInspection({ ...form, inspectionType: pkg, vehicleYear: Number(form.vehicleYear) });
      setSuccess(true);
    } catch (err) {
      toast.error(err.response?.data?.message || 'Failed to book inspection');
    } finally {
      setLoading(false);
    }
  };

  if (success) return (
    <div className="min-h-screen bg-[#05080f] pt-20 flex items-center justify-center px-4">
      <div className="text-center max-w-md">
        <div className="w-20 h-20 rounded-full bg-green-600/20 border-2 border-green-500 flex items-center justify-center mx-auto mb-6">
          <CheckCircle className="w-10 h-10 text-green-500" />
        </div>
        <h2 className="text-2xl font-display font-bold text-white mb-3">Inspection Booked!</h2>
        <p className="text-slate-400 mb-2">Your inspection request has been received.</p>
        <p className="text-slate-500 text-sm mb-8">Our team will contact you within <span className="text-blue-400 font-semibold">2 hours</span> to confirm your appointment.</p>
        <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-5 text-left space-y-2 mb-8">
          {[['Package', pkg], ['Vehicle', `${form.vehicleYear} ${form.vehicleMake} ${form.vehicleModel}`], ['City', form.city], ['Date', form.preferredDate], ['Contact', form.customerPhone]].map(([k,v]) => v && (
            <div key={k} className="flex justify-between text-sm">
              <span className="text-slate-500">{k}</span>
              <span className="text-white font-medium">{v}</span>
            </div>
          ))}
        </div>
        <button onClick={() => { setSuccess(false); setStep(0); setForm({ customerName:'',customerEmail:'',customerPhone:'',vehicleType:'Car',vehicleMake:'',vehicleModel:'',vehicleYear:new Date().getFullYear(),city:'',address:'',preferredDate:'',preferredTime:'',notes:'' }); }}
          className="btn-primary">Book Another Inspection</button>
      </div>
    </div>
  );

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      {/* Hero */}
      <section className="relative bg-gradient-to-br from-slate-900 to-slate-950 border-b border-[#1a2540] py-14">
        <div className="absolute inset-0 bg-[radial-gradient(ellipse_at_top_right,_rgba(234,88,12,0.1)_0%,_transparent_50%)]" />
        <div className="relative max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
          <div className="inline-flex items-center gap-2 bg-blue-600/10 border border-blue-600/20 rounded-full px-4 py-2 text-blue-400 text-sm font-medium mb-6">
            <Shield className="w-4 h-4" /> Professional Vehicle Inspections
          </div>
          <h1 className="text-4xl md:text-5xl font-display font-bold text-white mb-4">Buy with Confidence</h1>
          <p className="text-slate-400 text-lg max-w-2xl mx-auto mb-10">Get any vehicle inspected by our certified engineers before you buy. Detailed reports, honest advice.</p>
          <div className="flex flex-wrap justify-center gap-6 text-sm">
            {[['500+', 'Inspections Done'], ['98%', 'Customer Satisfaction'], ['24hr', 'Report Delivery'], ['50+', 'Cities Covered']].map(([v, l]) => (
              <div key={l} className="text-center"><div className="text-2xl font-display font-bold text-blue-500">{v}</div><div className="text-slate-500">{l}</div></div>
            ))}
          </div>
        </div>
      </section>

      <div className="max-w-5xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        {/* Package Selection */}
        {step === 0 && (
          <div>
            <h2 className="text-2xl font-display font-bold text-white text-center mb-8">Choose Your Inspection Package</h2>
            <div className="grid grid-cols-1 md:grid-cols-3 gap-5 mb-8">
              {PACKAGES.map(p => (
                <button key={p.id} onClick={() => setPkg(p.id)}
                  className={`relative text-left rounded-2xl border-2 p-6 transition-all duration-200 ${pkg === p.id ? p.color + ' shadow-xl' : 'border-[#1a2540] hover:border-[#1a2540] bg-[#0b1120]/50'}`}>
                  {p.badge && <span className="absolute -top-3 right-4 badge bg-blue-600 text-white">{p.badge}</span>}
                  <div className={`w-5 h-5 rounded-full border-2 mb-4 flex items-center justify-center ${pkg === p.id ? 'border-blue-500 bg-blue-500' : 'border-slate-600'}`}>
                    {pkg === p.id && <div className="w-2 h-2 rounded-full bg-white" />}
                  </div>
                  <h3 className="text-white font-display font-bold text-xl mb-1">{p.label}</h3>
                  <div className="text-blue-500 font-bold text-2xl mb-1">PKR {p.price.toLocaleString()}</div>
                  <div className="flex items-center gap-1 text-slate-500 text-xs mb-4"><Clock className="w-3 h-3" />{p.duration}</div>
                  <ul className="space-y-1.5">
                    {p.points.map(pt => (
                      <li key={pt} className="flex items-start gap-2 text-sm text-slate-400">
                        <CheckCircle className="w-4 h-4 text-green-500 flex-shrink-0 mt-0.5" />{pt}
                      </li>
                    ))}
                  </ul>
                </button>
              ))}
            </div>
            <div className="text-center">
              <button onClick={() => setStep(1)} className="btn-primary px-10 py-3.5 text-base">
                Book {pkg} Inspection — PKR {PACKAGES.find(p=>p.id===pkg)?.price.toLocaleString()} <ChevronRight className="w-5 h-5" />
              </button>
            </div>
          </div>
        )}

        {/* Booking Form */}
        {step === 1 && (
          <div className="max-w-2xl mx-auto">
            <div className="flex items-center justify-between mb-6">
              <h2 className="text-2xl font-display font-bold text-white">Your Details</h2>
              <span className="badge bg-blue-600/20 text-blue-400 border border-blue-600/30">{pkg} Package</span>
            </div>
            <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-6 space-y-5">
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                {[['Full Name','customerName','text','Your name'],['Email','customerEmail','email','your@email.com'],['Phone','customerPhone','tel','0300-1234567']].map(([l,f,t,ph]) => (
                  <div key={f} className={f==='customerName' ? 'sm:col-span-2' : ''}>
                    <label className="text-slate-400 text-sm font-medium block mb-1.5">{l} <span className="text-blue-500">*</span></label>
                    <input type={t} required value={form[f]} onChange={e => upd(f, e.target.value)} placeholder={ph} className="input-field" />
                  </div>
                ))}
              </div>

              <div>
                <label className="text-slate-400 text-sm font-medium block mb-2">Vehicle Type <span className="text-blue-500">*</span></label>
                <div className="flex gap-3">
                  {['Car','Bike'].map(t => (
                    <button key={t} type="button" onClick={() => upd('vehicleType', t)}
                      className={`flex items-center gap-2 px-5 py-2.5 rounded-xl border-2 text-sm font-medium transition-all ${form.vehicleType===t ? 'border-blue-500 bg-blue-600/10 text-blue-400' : 'border-[#1a2540] text-slate-400 hover:border-[#1e3a5f]'}`}>
                      {t === 'Car' ? <Car className="w-4 h-4" /> : <Bike className="w-4 h-4" />} {t}
                    </button>
                  ))}
                </div>
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
                {[['Make','vehicleMake','text','e.g. Toyota'],['Model','vehicleModel','text','e.g. Corolla'],['Year','vehicleYear','number','2020']].map(([l,f,t,ph]) => (
                  <div key={f}>
                    <label className="text-slate-400 text-sm font-medium block mb-1.5">{l} <span className="text-blue-500">*</span></label>
                    <input type={t} required value={form[f]} onChange={e => upd(f, e.target.value)} placeholder={ph} className="input-field" />
                  </div>
                ))}
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-1.5">City <span className="text-blue-500">*</span></label>
                  <select required value={form.city} onChange={e => upd('city', e.target.value)} className="input-field">
                    <option value="">Select city</option>
                    {CITIES.map(c => <option key={c} value={c}>{c}</option>)}
                  </select>
                </div>
                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-1.5">Preferred Date <span className="text-blue-500">*</span></label>
                  <input type="date" required value={form.preferredDate} onChange={e => upd('preferredDate', e.target.value)}
                    min={new Date().toISOString().split('T')[0]} className="input-field" />
                </div>
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-1.5">Preferred Time</label>
                  <select value={form.preferredTime} onChange={e => upd('preferredTime', e.target.value)} className="input-field">
                    <option value="">Select time slot</option>
                    {['9:00 AM - 11:00 AM','11:00 AM - 1:00 PM','1:00 PM - 3:00 PM','3:00 PM - 5:00 PM'].map(t => <option key={t} value={t}>{t}</option>)}
                  </select>
                </div>
                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-1.5">Vehicle Address</label>
                  <input value={form.address} onChange={e => upd('address', e.target.value)} placeholder="Where is the vehicle?" className="input-field" />
                </div>
              </div>

              <div>
                <label className="text-slate-400 text-sm font-medium block mb-1.5">Additional Notes</label>
                <textarea rows={3} value={form.notes} onChange={e => upd('notes', e.target.value)}
                  placeholder="Any specific concerns or areas you'd like us to focus on..." className="input-field resize-none" />
              </div>

              <div className="flex gap-3 pt-2">
                <button onClick={() => setStep(0)} className="btn-secondary flex-1 justify-center">Back</button>
                <button onClick={handleSubmit} disabled={loading || !form.customerName || !form.customerPhone || !form.vehicleMake || !form.city || !form.preferredDate}
                  className="btn-primary flex-1 justify-center disabled:opacity-60">
                  {loading ? <span className="flex items-center gap-2"><div className="w-4 h-4 border-2 border-white/30 border-t-white rounded-full animate-spin" />Booking...</span> : '✅ Confirm Booking'}
                </button>
              </div>
            </div>
          </div>
        )}
      </div>

      {/* Why Inspect */}
      <section className="bg-[#0b1120]/50 border-t border-[#1a2540] py-14 px-4 sm:px-6 lg:px-8 mt-8">
        <div className="max-w-5xl mx-auto">
          <h2 className="text-2xl font-display font-bold text-white text-center mb-8">Why Get an Inspection?</h2>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            {[
              { icon: Shield, title: 'Avoid Costly Surprises', desc: 'Uncover hidden issues before they become expensive repairs. Save thousands on your purchase.' },
              { icon: Star, title: 'Negotiate Better', desc: "Use our detailed report to negotiate the right price. Don't pay more than a car is worth." },
              { icon: MapPin, title: 'Inspector Comes to You', desc: 'Our certified inspector visits the vehicle location — no need to transport the car.' },
            ].map(({ icon: Icon, title, desc }) => (
              <div key={title} className="text-center p-6">
                <div className="w-14 h-14 rounded-2xl bg-blue-600/10 border border-blue-600/20 flex items-center justify-center mx-auto mb-4">
                  <Icon className="w-7 h-7 text-blue-500" />
                </div>
                <h3 className="text-white font-display font-semibold text-lg mb-2">{title}</h3>
                <p className="text-slate-500 text-sm leading-relaxed">{desc}</p>
              </div>
            ))}
          </div>
        </div>
      </section>
    </div>
  );
}
