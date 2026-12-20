'use client';
import { useState, useEffect, useCallback } from 'react';
import { MapPin, Phone, Star, Shield, Search, Building2, Car, Bike, Wrench } from 'lucide-react';
import { getDealers } from '@/lib/api';

const CITIES = ['Karachi','Lahore','Islamabad','Rawalpindi','Faisalabad','Multan','Peshawar','Quetta'];
const TYPES = ['Car','Bike','Both','Parts'];

export default function DealersPage() {
  const [dealers, setDealers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [total, setTotal] = useState(0);
  const [filters, setFilters] = useState({ city:'', dealerType:'' });

  const fetchDealers = useCallback(async () => {
    setLoading(true);
    try {
      const params = Object.fromEntries(Object.entries(filters).filter(([,v])=>v));
      const res = await getDealers(params);
      setDealers(res.data.dealers || []); setTotal(res.data.total || 0);
    } catch { setDealers([]); }
    finally { setLoading(false); }
  }, [filters]);

  useEffect(() => { fetchDealers(); }, [fetchDealers]);

  const TypeIcon = ({ type }) => {
    if (type === 'Car') return <Car className="w-4 h-4" />;
    if (type === 'Bike') return <Bike className="w-4 h-4" />;
    if (type === 'Parts') return <Wrench className="w-4 h-4" />;
    return <Building2 className="w-4 h-4" />;
  };

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      {/* Header */}
      <div className="bg-gradient-to-br from-slate-900 to-slate-950 border-b border-[#1a2540] py-12">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="md:flex items-end justify-between gap-6">
            <div>
              <p className="text-blue-500 text-sm font-semibold uppercase tracking-wider mb-1">Trusted Network</p>
              <h1 className="text-3xl font-display font-bold text-white mb-2">Verified Car Dealers</h1>
              <p className="text-slate-500">{total} dealers across Pakistan</p>
            </div>
            <div className="flex flex-col sm:flex-row gap-3 mt-6 md:mt-0">
              <select value={filters.dealerType} onChange={e=>setFilters(p=>({...p,dealerType:e.target.value}))}
                className="bg-[#111827] border border-[#1a2540] text-slate-300 rounded-xl px-4 py-2.5 text-sm focus:outline-none focus:border-blue-500">
                <option value="">All Types</option>
                {TYPES.map(t=><option key={t} value={t}>{t} Dealer</option>)}
              </select>
              <select value={filters.city} onChange={e=>setFilters(p=>({...p,city:e.target.value}))}
                className="bg-[#111827] border border-[#1a2540] text-slate-300 rounded-xl px-4 py-2.5 text-sm focus:outline-none focus:border-blue-500">
                <option value="">All Cities</option>
                {CITIES.map(c=><option key={c} value={c}>{c}</option>)}
              </select>
            </div>
          </div>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-10">
        {loading ? (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
            {[...Array(9)].map((_,i)=>(
              <div key={i} className="card animate-pulse">
                <div className="h-28 bg-[#111827]"/>
                <div className="p-5 space-y-3">
                  <div className="flex gap-3"><div className="w-14 h-14 rounded-xl bg-[#111827] flex-shrink-0"/><div className="flex-1 space-y-2"><div className="h-4 bg-[#111827] rounded w-3/4"/><div className="h-3 bg-[#111827] rounded w-1/2"/></div></div>
                  <div className="h-3 bg-[#111827] rounded"/><div className="h-3 bg-[#111827] rounded w-2/3"/>
                </div>
              </div>
            ))}
          </div>
        ) : dealers.length === 0 ? (
          <div className="text-center py-20">
            <Building2 className="w-12 h-12 text-slate-700 mx-auto mb-4"/>
            <h3 className="text-white font-semibold mb-2">No dealers found</h3>
            <p className="text-slate-500 text-sm">Try changing your filters</p>
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-5">
            {dealers.map(dealer => (
              <div key={dealer._id} className="card group overflow-hidden hover:-translate-y-1 transition-all duration-300">
                {/* Cover */}
                <div className="relative h-24 bg-gradient-to-br from-slate-800 to-slate-700 overflow-hidden">
                  {dealer.coverImage
                    ? <img src={dealer.coverImage} alt="" className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"/>
                    : <div className="w-full h-full bg-gradient-to-br from-blue-600/20 to-slate-800 flex items-center justify-center"><Building2 className="w-8 h-8 text-blue-500/40"/></div>
                  }
                  {dealer.isFeatured && (
                    <span className="absolute top-2 right-2 badge bg-blue-600 text-white"><Star className="w-3 h-3"/>Featured</span>
                  )}
                  {dealer.isVerified && (
                    <span className="absolute top-2 left-2 badge bg-green-600/90 text-white"><Shield className="w-3 h-3"/>Verified</span>
                  )}
                </div>

                <div className="p-5">
                  <div className="flex items-start gap-3 -mt-8 mb-4">
                    <div className="w-14 h-14 rounded-xl bg-[#0b1120] border-2 border-[#1a2540] flex items-center justify-center flex-shrink-0 overflow-hidden shadow-xl">
                      {dealer.logo
                        ? <img src={dealer.logo} alt="" className="w-full h-full object-cover"/>
                        : <span className="text-white font-display font-bold text-xl">{dealer.businessName?.[0]}</span>
                      }
                    </div>
                    <div className="pt-8 min-w-0">
                      <h3 className="text-white font-display font-semibold text-base leading-tight truncate group-hover:text-blue-400 transition-colors">{dealer.businessName}</h3>
                      <div className="flex items-center gap-1 text-slate-500 text-xs mt-0.5">
                        <MapPin className="w-3 h-3 flex-shrink-0"/><span className="truncate">{dealer.city}{dealer.area ? `, ${dealer.area}` : ''}</span>
                      </div>
                    </div>
                  </div>

                  {dealer.description && (
                    <p className="text-slate-500 text-xs leading-relaxed mb-4 line-clamp-2">{dealer.description}</p>
                  )}

                  <div className="flex items-center gap-2 mb-4 flex-wrap">
                    <span className="badge bg-[#111827] border border-[#1a2540] text-slate-400 text-xs">
                      <TypeIcon type={dealer.dealerType}/>{dealer.dealerType} Dealer
                    </span>
                    {dealer.totalListings > 0 && (
                      <span className="badge bg-[#111827] border border-[#1a2540] text-slate-400 text-xs">{dealer.totalListings} listings</span>
                    )}
                    {dealer.rating > 0 && (
                      <span className="badge bg-yellow-600/10 border border-yellow-600/20 text-yellow-400 text-xs">
                        <Star className="w-3 h-3 fill-current"/>{dealer.rating.toFixed(1)}
                      </span>
                    )}
                  </div>

                  <div className="grid grid-cols-2 gap-2">
                    {dealer.phone && (
                      <a href={`tel:${dealer.phone}`}
                        className="flex items-center justify-center gap-1.5 bg-[#111827] hover:bg-blue-600/10 border border-[#1a2540] hover:border-blue-600/30 text-slate-300 hover:text-blue-400 text-xs font-medium py-2.5 rounded-xl transition-all">
                        <Phone className="w-3.5 h-3.5"/>Call
                      </a>
                    )}
                    {dealer.whatsapp && (
                      <a href={`https://wa.me/92${dealer.whatsapp?.replace(/\D/g,'').slice(-10)}`} target="_blank" rel="noopener noreferrer"
                        className="flex items-center justify-center gap-1.5 bg-green-600/10 hover:bg-green-600/20 border border-green-600/20 text-green-400 text-xs font-medium py-2.5 rounded-xl transition-all">
                        WhatsApp
                      </a>
                    )}
                    {!dealer.whatsapp && !dealer.phone && (
                      <span className="col-span-2 text-center text-slate-600 text-xs py-2">No contact info available</span>
                    )}
                  </div>

                  {dealer.workingHours && (
                    <p className="text-slate-600 text-xs mt-3 text-center">
                      🕐 {dealer.workingHours.days} · {dealer.workingHours.open} – {dealer.workingHours.close}
                    </p>
                  )}
                </div>
              </div>
            ))}
          </div>
        )}
      </div>

      {/* Become a dealer CTA */}
      <section className="bg-gradient-to-r from-blue-600/10 to-slate-900 border-t border-[#1a2540] py-14 mt-8">
        <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
          <Building2 className="w-12 h-12 text-blue-500 mx-auto mb-4"/>
          <h2 className="text-2xl font-display font-bold text-white mb-3">Are You a Car Dealer?</h2>
          <p className="text-slate-400 mb-6 max-w-xl mx-auto">Create your verified dealer profile on AutoXchange PK and reach thousands of buyers every day. Free to join!</p>
          <div className="flex flex-col sm:flex-row gap-3 justify-center">
            <a href="/auth/register" className="btn-primary px-8">Create Dealer Profile — Free</a>
            <a href="/sell" className="btn-secondary px-8">Post Your First Ad</a>
          </div>
        </div>
      </section>
    </div>
  );
}
