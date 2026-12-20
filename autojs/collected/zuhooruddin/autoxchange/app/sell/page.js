'use client';
import { useState } from 'react';
import { useRouter } from 'next/navigation';
import Link from 'next/link';
import { Car, Bike, Wrench, ChevronRight, Upload, Plus, X, CheckCircle } from 'lucide-react';
import { createCar, createBike, createPart } from '@/lib/api';
import { useAuthStore } from '@/lib/store';
import toast from 'react-hot-toast';

const CITIES = ['Karachi','Lahore','Islamabad','Rawalpindi','Faisalabad','Multan','Peshawar','Quetta','Sialkot','Hyderabad'];
const CAR_MAKES = ['Toyota','Honda','Suzuki','Hyundai','KIA','Mitsubishi','BMW','Mercedes-Benz','Audi','Nissan','Daihatsu','Changan'];
const BIKE_MAKES = ['Honda','Yamaha','Suzuki','United','Road Prince','Ravi','Super Power','Unique'];
const FUEL_TYPES = ['Petrol','Diesel','Hybrid','Electric','CNG','LPG'];
const TRANSMISSIONS = ['Automatic','Manual','CVT','Semi-Auto'];
const BODY_TYPES = ['Sedan','SUV','Hatchback','Coupe','Wagon','Pickup','Van','Minivan'];
const PART_CATS = ['Engine','Suspension','Brakes','Electrical','Body','Interior','Tyres & Wheels','Exhaust','Cooling','Transmission','Accessories','Other'];
const FEATURES_LIST = ['Power Steering','Air Conditioning','Central Locking','Power Windows','ABS Brakes','Airbags','Navigation/GPS','Reverse Camera','Sunroof','Leather Seats','Alloy Wheels','Fog Lights','Keyless Entry','Push Start','Heated Seats'];
const YEARS = Array.from({ length: 30 }, (_, i) => new Date().getFullYear() - i);

const steps = ['Select Type', 'Vehicle Details', 'Photos & Price', 'Review & Post'];

export default function SellPage() {
  const router = useRouter();
  const { user } = useAuthStore();
  const [step, setStep] = useState(0);
  const [type, setType] = useState('');
  const [loading, setLoading] = useState(false);
  const [imageUrls, setImageUrls] = useState(['']);
  const [selectedFeatures, setSelectedFeatures] = useState([]);
  const [form, setForm] = useState({
    title: '', make: '', model: '', year: '', price: '', mileage: '',
    fuelType: '', transmission: '', bodyType: '', color: '', engineCC: '',
    condition: 'Used', registeredCity: '', description: '',
    city: '', area: '', bikeType: 'Standard', category: 'Engine', brand: '',
  });

  const upd = (k, v) => setForm(p => ({ ...p, [k]: v }));

  const toggleFeature = (f) => setSelectedFeatures(p => p.includes(f) ? p.filter(x => x !== f) : [...p, f]);

  const handleAddImage = () => setImageUrls(p => [...p, '']);
  const handleImgChange = (i, v) => setImageUrls(p => { const n = [...p]; n[i] = v; return n; });
  const handleRemoveImg = (i) => setImageUrls(p => p.filter((_, idx) => idx !== i));

  const buildTitle = () => {
    if (type === 'parts') return form.title;
    return `${form.year} ${form.make} ${form.model} - ${form.condition}`.trim();
  };

  const handleSubmit = async () => {
    if (!user) return toast.error('Please sign in to post a listing');
    setLoading(true);
    try {
      const images = imageUrls.filter(u => u.trim());
      const payload = {
        ...form,
        title: buildTitle(),
        images,
        thumbnail: images[0] || '',
        features: selectedFeatures,
        year: Number(form.year),
        price: Number(form.price),
        mileage: Number(form.mileage) || 0,
        engineCC: Number(form.engineCC) || undefined,
        location: { city: form.city, area: form.area },
      };

      if (type === 'cars') await createCar(payload);
      else if (type === 'bikes') await createBike(payload);
      else await createPart(payload);

      toast.success('🎉 Listing posted successfully!');
      router.push(type === 'cars' ? '/cars' : type === 'bikes' ? '/bikes' : '/parts');
    } catch (err) {
      toast.error(err.response?.data?.message || 'Failed to post listing');
    } finally {
      setLoading(false);
    }
  };

  if (!user) return (
    <div className="min-h-screen bg-[#05080f] pt-24 flex items-center justify-center px-4">
      <div className="text-center max-w-md">
        <div className="w-16 h-16 rounded-2xl bg-blue-600/10 border border-blue-600/20 flex items-center justify-center mx-auto mb-6">
          <Car className="w-8 h-8 text-blue-500" />
        </div>
        <h2 className="text-white font-display font-bold text-2xl mb-3">Sign in to Post Ads</h2>
        <p className="text-slate-400 text-sm mb-6">Create a free account to list your car, bike, or auto parts on AutoXchange PK.</p>
        <div className="flex gap-3 justify-center">
          <Link href="/auth/login" className="btn-primary">Sign In</Link>
          <Link href="/auth/register" className="btn-secondary">Create Account</Link>
        </div>
      </div>
    </div>
  );

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      <div className="max-w-3xl mx-auto px-4 sm:px-6 py-10">
        {/* Header */}
        <div className="text-center mb-8">
          <h1 className="text-3xl font-display font-bold text-white mb-2">Post Your Ad</h1>
          <p className="text-slate-400 text-sm">Reach thousands of genuine buyers across Pakistan — free!</p>
        </div>

        {/* Progress Steps */}
        <div className="flex items-center justify-between mb-10 relative">
          <div className="absolute top-5 left-0 right-0 h-0.5 bg-[#111827] -z-0" />
          {steps.map((s, i) => (
            <div key={s} className="flex flex-col items-center gap-2 z-10">
              <div className={`w-10 h-10 rounded-full flex items-center justify-center text-sm font-bold border-2 transition-all ${
                i < step ? 'bg-blue-600 border-blue-600 text-white' :
                i === step ? 'bg-blue-600/20 border-blue-500 text-blue-400' :
                'bg-[#0b1120] border-[#1a2540] text-slate-600'
              }`}>
                {i < step ? <CheckCircle className="w-5 h-5" /> : i + 1}
              </div>
              <span className={`text-xs font-medium hidden sm:block ${i <= step ? 'text-blue-400' : 'text-slate-600'}`}>{s}</span>
            </div>
          ))}
        </div>

        <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-6 md:p-8">

          {/* Step 0: Select Type */}
          {step === 0 && (
            <div>
              <h2 className="text-white font-display font-bold text-xl mb-6">What are you selling?</h2>
              <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
                {[
                  { id: 'cars', label: 'Car', icon: Car, desc: 'Cars, trucks, SUVs, vans' },
                  { id: 'bikes', label: 'Bike', icon: Bike, desc: 'Motorcycles, scooters' },
                  { id: 'parts', label: 'Auto Part', icon: Wrench, desc: 'Parts & accessories' },
                ].map(({ id, label, icon: Icon, desc }) => (
                  <button key={id} onClick={() => setType(id)}
                    className={`p-6 rounded-2xl border-2 text-left transition-all duration-200 ${type === id ? 'border-blue-500 bg-blue-500/10' : 'border-[#1a2540] bg-[#111827]/50 hover:border-[#1e3a5f]'}`}>
                    <div className={`w-12 h-12 rounded-xl flex items-center justify-center mb-3 ${type === id ? 'bg-blue-600' : 'bg-slate-700'}`}>
                      <Icon className="w-6 h-6 text-white" />
                    </div>
                    <p className="text-white font-semibold">{label}</p>
                    <p className="text-slate-500 text-xs mt-1">{desc}</p>
                  </button>
                ))}
              </div>
              <div className="flex justify-end mt-8">
                <button onClick={() => { if (!type) return toast.error('Please select a listing type'); setStep(1); }}
                  className="btn-primary">Next Step <ChevronRight className="w-4 h-4" /></button>
              </div>
            </div>
          )}

          {/* Step 1: Vehicle Details */}
          {step === 1 && (
            <div>
              <h2 className="text-white font-display font-bold text-xl mb-6">
                {type === 'cars' ? 'Car' : type === 'bikes' ? 'Bike' : 'Part'} Details
              </h2>
              <div className="space-y-4">
                {type === 'parts' ? (
                  <>
                    <div>
                      <label className="text-slate-400 text-sm font-medium block mb-1.5">Part Title *</label>
                      <input value={form.title} onChange={e => upd('title', e.target.value)} required placeholder="e.g. Toyota Corolla Front Bumper 2018" className="input-field" />
                    </div>
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Category *</label>
                        <select value={form.category} onChange={e => upd('category', e.target.value)} className="input-field">
                          {PART_CATS.map(c => <option key={c} value={c}>{c}</option>)}
                        </select>
                      </div>
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Condition *</label>
                        <select value={form.condition} onChange={e => upd('condition', e.target.value)} className="input-field">
                          {['New','Used','Refurbished'].map(c => <option key={c} value={c}>{c}</option>)}
                        </select>
                      </div>
                    </div>
                    <div>
                      <label className="text-slate-400 text-sm font-medium block mb-1.5">Brand</label>
                      <input value={form.brand} onChange={e => upd('brand', e.target.value)} placeholder="e.g. Toyota, Bosch" className="input-field" />
                    </div>
                  </>
                ) : (
                  <>
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Make *</label>
                        <select value={form.make} onChange={e => upd('make', e.target.value)} className="input-field">
                          <option value="">Select Make</option>
                          {(type === 'cars' ? CAR_MAKES : BIKE_MAKES).map(m => <option key={m} value={m}>{m}</option>)}
                        </select>
                      </div>
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Model *</label>
                        <input value={form.model} onChange={e => upd('model', e.target.value)} required placeholder="e.g. Corolla" className="input-field" />
                      </div>
                    </div>
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Year *</label>
                        <select value={form.year} onChange={e => upd('year', e.target.value)} className="input-field">
                          <option value="">Select Year</option>
                          {YEARS.map(y => <option key={y} value={y}>{y}</option>)}
                        </select>
                      </div>
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Condition *</label>
                        <select value={form.condition} onChange={e => upd('condition', e.target.value)} className="input-field">
                          {['New','Used','Certified Pre-Owned'].map(c => <option key={c} value={c}>{c}</option>)}
                        </select>
                      </div>
                    </div>
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Mileage (km)</label>
                        <input type="number" value={form.mileage} onChange={e => upd('mileage', e.target.value)} placeholder="e.g. 45000" className="input-field" />
                      </div>
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Engine (CC)</label>
                        <input type="number" value={form.engineCC} onChange={e => upd('engineCC', e.target.value)} placeholder="e.g. 1300" className="input-field" />
                      </div>
                    </div>
                    {type === 'cars' && (
                      <>
                        <div className="grid grid-cols-2 gap-4">
                          <div>
                            <label className="text-slate-400 text-sm font-medium block mb-1.5">Fuel Type *</label>
                            <select value={form.fuelType} onChange={e => upd('fuelType', e.target.value)} className="input-field">
                              <option value="">Select</option>
                              {FUEL_TYPES.map(f => <option key={f} value={f}>{f}</option>)}
                            </select>
                          </div>
                          <div>
                            <label className="text-slate-400 text-sm font-medium block mb-1.5">Transmission *</label>
                            <select value={form.transmission} onChange={e => upd('transmission', e.target.value)} className="input-field">
                              <option value="">Select</option>
                              {TRANSMISSIONS.map(t => <option key={t} value={t}>{t}</option>)}
                            </select>
                          </div>
                        </div>
                        <div className="grid grid-cols-2 gap-4">
                          <div>
                            <label className="text-slate-400 text-sm font-medium block mb-1.5">Body Type</label>
                            <select value={form.bodyType} onChange={e => upd('bodyType', e.target.value)} className="input-field">
                              <option value="">Select</option>
                              {BODY_TYPES.map(b => <option key={b} value={b}>{b}</option>)}
                            </select>
                          </div>
                          <div>
                            <label className="text-slate-400 text-sm font-medium block mb-1.5">Color</label>
                            <input value={form.color} onChange={e => upd('color', e.target.value)} placeholder="e.g. White" className="input-field" />
                          </div>
                        </div>
                        <div className="grid grid-cols-2 gap-4">
                          <div>
                            <label className="text-slate-400 text-sm font-medium block mb-1.5">Registered City</label>
                            <select value={form.registeredCity} onChange={e => upd('registeredCity', e.target.value)} className="input-field">
                              <option value="">Select City</option>
                              {CITIES.map(c => <option key={c} value={c}>{c}</option>)}
                            </select>
                          </div>
                        </div>
                      </>
                    )}
                    {type === 'bikes' && (
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-1.5">Bike Type</label>
                        <select value={form.bikeType} onChange={e => upd('bikeType', e.target.value)} className="input-field">
                          {['Standard','Sports','Cruiser','Dirt','Scooter','Electric'].map(t => <option key={t} value={t}>{t}</option>)}
                        </select>
                      </div>
                    )}
                    {/* Features */}
                    {type === 'cars' && (
                      <div>
                        <label className="text-slate-400 text-sm font-medium block mb-2">Features</label>
                        <div className="grid grid-cols-2 sm:grid-cols-3 gap-2">
                          {FEATURES_LIST.map(f => (
                            <label key={f} className={`flex items-center gap-2 p-2.5 rounded-lg border cursor-pointer transition-all text-sm ${selectedFeatures.includes(f) ? 'border-blue-500 bg-blue-500/10 text-blue-400' : 'border-[#1a2540] bg-[#111827]/50 text-slate-400 hover:border-[#1e3a5f]'}`}>
                              <input type="checkbox" checked={selectedFeatures.includes(f)} onChange={() => toggleFeature(f)} className="hidden" />
                              <div className={`w-4 h-4 rounded border flex items-center justify-center flex-shrink-0 ${selectedFeatures.includes(f) ? 'bg-blue-600 border-blue-600' : 'border-slate-600'}`}>
                                {selectedFeatures.includes(f) && <CheckCircle className="w-3 h-3 text-white" />}
                              </div>
                              {f}
                            </label>
                          ))}
                        </div>
                      </div>
                    )}
                  </>
                )}

                {/* Location */}
                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <label className="text-slate-400 text-sm font-medium block mb-1.5">Listing City *</label>
                    <select value={form.city} onChange={e => upd('city', e.target.value)} className="input-field">
                      <option value="">Select City</option>
                      {CITIES.map(c => <option key={c} value={c}>{c}</option>)}
                    </select>
                  </div>
                  <div>
                    <label className="text-slate-400 text-sm font-medium block mb-1.5">Area / Locality</label>
                    <input value={form.area} onChange={e => upd('area', e.target.value)} placeholder="e.g. DHA Phase 5" className="input-field" />
                  </div>
                </div>

                {/* Description */}
                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-1.5">Description</label>
                  <textarea value={form.description} onChange={e => upd('description', e.target.value)} rows={4}
                    placeholder="Describe the condition, history, and any important details about your listing..."
                    className="input-field resize-none" />
                </div>
              </div>
              <div className="flex gap-3 justify-between mt-8">
                <button onClick={() => setStep(0)} className="btn-secondary">Back</button>
                <button onClick={() => {
                  if (type !== 'parts' && (!form.make || !form.model || !form.year)) return toast.error('Make, model and year are required');
                  if (!form.city) return toast.error('Please select a city');
                  setStep(2);
                }} className="btn-primary">Next Step <ChevronRight className="w-4 h-4" /></button>
              </div>
            </div>
          )}

          {/* Step 2: Photos & Price */}
          {step === 2 && (
            <div>
              <h2 className="text-white font-display font-bold text-xl mb-6">Photos & Pricing</h2>
              <div className="space-y-6">
                {/* Image URLs */}
                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-2">Image URLs (paste direct image links)</label>
                  <div className="space-y-2">
                    {imageUrls.map((url, i) => (
                      <div key={i} className="flex gap-2">
                        <input value={url} onChange={e => handleImgChange(i, e.target.value)}
                          placeholder={`Image ${i + 1} URL (e.g. https://...)`}
                          className="input-field flex-1 text-sm" />
                        {imageUrls.length > 1 && (
                          <button onClick={() => handleRemoveImg(i)} className="p-3 bg-red-500/10 border border-red-500/20 rounded-xl text-red-400 hover:bg-red-500/20 transition-all">
                            <X className="w-4 h-4" />
                          </button>
                        )}
                      </div>
                    ))}
                  </div>
                  {imageUrls.length < 10 && (
                    <button onClick={handleAddImage} className="mt-2 flex items-center gap-2 text-sm text-blue-500 hover:text-blue-400 transition-colors">
                      <Plus className="w-4 h-4" /> Add another image URL
                    </button>
                  )}
                  {imageUrls[0] && (
                    <div className="mt-3 flex gap-2 overflow-x-auto pb-2">
                      {imageUrls.filter(u => u.trim()).map((url, i) => (
                        <img key={i} src={url} alt="" onError={e => e.target.style.display='none'}
                          className="w-20 h-16 object-cover rounded-lg border border-[#1a2540] flex-shrink-0" />
                      ))}
                    </div>
                  )}
                </div>

                <div>
                  <label className="text-slate-400 text-sm font-medium block mb-1.5">Asking Price (PKR) *</label>
                  <div className="relative">
                    <span className="absolute left-4 top-1/2 -translate-y-1/2 text-slate-500 text-sm font-medium">PKR</span>
                    <input type="number" value={form.price} onChange={e => upd('price', e.target.value)} required
                      placeholder="e.g. 2500000"
                      className="input-field pl-14 text-lg font-semibold" />
                  </div>
                  {form.price > 0 && (
                    <p className="text-slate-500 text-xs mt-1">
                      ≈ {form.price >= 10000000 ? `${(form.price/10000000).toFixed(2)} Crore` : `${(form.price/100000).toFixed(2)} Lakh`}
                    </p>
                  )}
                </div>
              </div>
              <div className="flex gap-3 justify-between mt-8">
                <button onClick={() => setStep(1)} className="btn-secondary">Back</button>
                <button onClick={() => { if (!form.price) return toast.error('Please enter a price'); setStep(3); }}
                  className="btn-primary">Review Listing <ChevronRight className="w-4 h-4" /></button>
              </div>
            </div>
          )}

          {/* Step 3: Review & Post */}
          {step === 3 && (
            <div>
              <h2 className="text-white font-display font-bold text-xl mb-6">Review Your Listing</h2>
              <div className="bg-[#111827]/50 rounded-xl p-5 space-y-3 mb-6">
                {imageUrls[0] && (
                  <img src={imageUrls[0]} alt="preview" className="w-full h-48 object-cover rounded-lg" onError={e => e.target.style.display='none'} />
                )}
                <h3 className="text-white font-display font-semibold text-lg">{buildTitle()}</h3>
                <p className="text-blue-500 text-2xl font-display font-bold">
                  PKR {Number(form.price).toLocaleString()}
                </p>
                <div className="grid grid-cols-2 gap-2 text-sm">
                  {form.city && <div><span className="text-slate-500">City: </span><span className="text-slate-300">{form.city}</span></div>}
                  {form.condition && <div><span className="text-slate-500">Condition: </span><span className="text-slate-300">{form.condition}</span></div>}
                  {form.fuelType && <div><span className="text-slate-500">Fuel: </span><span className="text-slate-300">{form.fuelType}</span></div>}
                  {form.transmission && <div><span className="text-slate-500">Trans: </span><span className="text-slate-300">{form.transmission}</span></div>}
                  {form.mileage && <div><span className="text-slate-500">Mileage: </span><span className="text-slate-300">{Number(form.mileage).toLocaleString()} km</span></div>}
                  {selectedFeatures.length > 0 && <div className="col-span-2"><span className="text-slate-500">Features: </span><span className="text-slate-300">{selectedFeatures.slice(0,4).join(', ')}{selectedFeatures.length > 4 ? ` +${selectedFeatures.length - 4} more` : ''}</span></div>}
                </div>
                {form.description && <p className="text-slate-400 text-sm line-clamp-3">{form.description}</p>}
              </div>
              <div className="bg-blue-600/10 border border-blue-600/20 rounded-xl p-4 mb-6">
                <p className="text-blue-400 text-sm">✓ Your listing will be published immediately and visible to buyers across Pakistan.</p>
              </div>
              <div className="flex gap-3 justify-between">
                <button onClick={() => setStep(2)} className="btn-secondary">Back</button>
                <button onClick={handleSubmit} disabled={loading}
                  className="btn-primary disabled:opacity-60 disabled:cursor-not-allowed">
                  {loading ? (
                    <span className="flex items-center gap-2">
                      <div className="w-4 h-4 border-2 border-white/30 border-t-white rounded-full animate-spin" />
                      Posting...
                    </span>
                  ) : (
                    <span className="flex items-center gap-2"><Upload className="w-4 h-4" /> Post Listing Free</span>
                  )}
                </button>
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
