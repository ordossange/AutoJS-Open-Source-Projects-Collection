'use client';
import { useState, useEffect, useCallback } from 'react';
import Link from 'next/link';
import { SlidersHorizontal, X, Search, Package, MapPin, Tag } from 'lucide-react';
import { getParts } from '@/lib/api';

const CATEGORIES = ['Engine','Suspension','Brakes','Electrical','Body','Interior','Tyres & Wheels','Exhaust','Cooling','Transmission','Accessories','Other'];
const CONDITIONS = ['New','Used','Refurbished'];
const CITIES = ['Karachi','Lahore','Islamabad','Rawalpindi','Faisalabad','Multan','Peshawar'];

const formatPrice = (p) => p >= 100000 ? `${(p/100000).toFixed(1)}L` : `PKR ${p?.toLocaleString()}`;

export default function PartsPage() {
  const [parts, setParts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [total, setTotal] = useState(0);
  const [pages, setPages] = useState(1);
  const [currentPage, setCurrentPage] = useState(1);
  const [showFilters, setShowFilters] = useState(false);
  const [filters, setFilters] = useState({ category:'', condition:'', city:'', minPrice:'', maxPrice:'', sort:'-createdAt' });

  const fetchParts = useCallback(async (page = 1) => {
    setLoading(true);
    try {
      const params = { page, limit: 12, ...Object.fromEntries(Object.entries(filters).filter(([,v])=>v)) };
      const res = await getParts(params);
      setParts(res.data.parts); setTotal(res.data.total); setPages(res.data.pages); setCurrentPage(page);
    } catch { setParts([]); }
    finally { setLoading(false); }
  }, [filters]);

  useEffect(() => { fetchParts(1); }, [fetchParts]);
  const upd = (k,v) => setFilters(p => ({...p,[k]:v}));
  const clear = () => setFilters({ category:'', condition:'', city:'', minPrice:'', maxPrice:'', sort:'-createdAt' });
  const activeCount = Object.entries(filters).filter(([k,v])=>v&&k!=='sort').length;

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      {/* Hero */}
      <div className="bg-gradient-to-br from-slate-900 to-slate-950 border-b border-[#1a2540] py-10">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <h1 className="text-3xl font-display font-bold text-white mb-1">Auto Parts & Accessories</h1>
          <p className="text-slate-500">{total.toLocaleString()} parts available across Pakistan</p>
        </div>
      </div>

      {/* Category Quick Filter */}
      <div className="bg-[#0b1120]/50 border-b border-[#1a2540] py-4 overflow-x-auto">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex gap-2 min-w-max">
            <button onClick={() => { upd('category',''); fetchParts(1); }}
              className={`px-4 py-2 rounded-full text-sm font-medium whitespace-nowrap transition-all ${!filters.category ? 'bg-blue-600 text-white' : 'bg-[#111827] text-slate-400 hover:text-white border border-[#1a2540]'}`}>
              All Parts
            </button>
            {CATEGORIES.map(cat => (
              <button key={cat} onClick={() => { upd('category', cat); setTimeout(()=>fetchParts(1), 100); }}
                className={`px-4 py-2 rounded-full text-sm font-medium whitespace-nowrap transition-all ${filters.category===cat ? 'bg-blue-600 text-white' : 'bg-[#111827] text-slate-400 hover:text-white border border-[#1a2540]'}`}>
                {cat}
              </button>
            ))}
          </div>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-6">
        <div className="flex items-center justify-between mb-6 flex-wrap gap-3">
          <div className="flex items-center gap-3">
            <select value={filters.sort} onChange={e => upd('sort', e.target.value)}
              className="bg-[#111827] border border-[#1a2540] text-slate-300 rounded-xl px-3 py-2 text-sm focus:outline-none focus:border-blue-500">
              <option value="-createdAt">Newest First</option>
              <option value="price">Price: Low → High</option>
              <option value="-price">Price: High → Low</option>
              <option value="-views">Most Viewed</option>
            </select>
            <button onClick={() => setShowFilters(!showFilters)}
              className={`flex items-center gap-2 px-4 py-2 rounded-xl border text-sm font-medium transition-all ${showFilters ? 'bg-blue-600 border-blue-600 text-white' : 'bg-[#111827] border-[#1a2540] text-slate-300'}`}>
              <SlidersHorizontal className="w-4 h-4" /> Filters
              {activeCount > 0 && <span className="bg-white text-blue-600 text-xs rounded-full w-5 h-5 flex items-center justify-center font-bold">{activeCount}</span>}
            </button>
          </div>
          <Link href="/sell" className="btn-primary py-2 text-sm">+ Post Part</Link>
        </div>

        <div className="flex gap-6">
          {/* Sidebar */}
          {showFilters && (
            <aside className="w-60 flex-shrink-0">
              <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-5 sticky top-24 space-y-4">
                <div className="flex items-center justify-between">
                  <h3 className="text-white font-semibold">Filters</h3>
                  {activeCount > 0 && <button onClick={clear} className="text-xs text-blue-500 flex items-center gap-1"><X className="w-3 h-3"/>Clear</button>}
                </div>
                {[{l:'Condition',f:'condition',opts:CONDITIONS},{l:'City',f:'city',opts:CITIES}].map(({l,f,opts}) => (
                  <div key={f}>
                    <label className="text-xs text-slate-500 font-medium mb-1 block">{l}</label>
                    <select value={filters[f]} onChange={e=>upd(f,e.target.value)} className="w-full bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-3 py-2 text-sm focus:outline-none focus:border-blue-500">
                      <option value="">Any {l}</option>
                      {opts.map(o=><option key={o} value={o}>{o}</option>)}
                    </select>
                  </div>
                ))}
                <div>
                  <label className="text-xs text-slate-500 font-medium mb-2 block">Price Range</label>
                  <div className="flex gap-2">
                    <input type="number" value={filters.minPrice} onChange={e=>upd('minPrice',e.target.value)} placeholder="Min" className="w-1/2 bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-2 py-2 text-xs focus:outline-none focus:border-blue-500"/>
                    <input type="number" value={filters.maxPrice} onChange={e=>upd('maxPrice',e.target.value)} placeholder="Max" className="w-1/2 bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-2 py-2 text-xs focus:outline-none focus:border-blue-500"/>
                  </div>
                </div>
                <button onClick={()=>fetchParts(1)} className="btn-primary w-full justify-center py-2 text-sm"><Search className="w-4 h-4"/>Apply</button>
              </div>
            </aside>
          )}

          {/* Grid */}
          <div className="flex-1 min-w-0">
            {loading ? (
              <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-4">
                {[...Array(12)].map((_,i)=><div key={i} className="card animate-pulse"><div className="aspect-square bg-[#111827]"/><div className="p-4 space-y-2"><div className="h-4 bg-[#111827] rounded w-3/4"/><div className="h-3 bg-[#111827] rounded w-1/2"/></div></div>)}
              </div>
            ) : parts.length === 0 ? (
              <div className="text-center py-20">
                <div className="w-16 h-16 rounded-2xl bg-[#111827] flex items-center justify-center mx-auto mb-4"><Package className="w-8 h-8 text-slate-600"/></div>
                <h3 className="text-white font-semibold mb-2">No parts found</h3>
                <button onClick={clear} className="btn-primary mt-4">Clear Filters</button>
              </div>
            ) : (
              <>
                <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-4">
                  {parts.map(part => (
                    <div key={part._id} className="card group overflow-hidden">
                      <div className="relative aspect-square bg-[#111827] overflow-hidden">
                        <img src={part.thumbnail || part.images?.[0] || `https://source.unsplash.com/400x400/?auto+parts&sig=${part._id}`}
                          alt={part.title} className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                          onError={e=>{e.target.src=`https://source.unsplash.com/400x400/?tools&sig=${Math.random()}`}}/>
                        <span className={`absolute top-2 left-2 badge text-xs ${part.condition==='New'?'bg-green-600/90 text-white':'bg-[#111827]/90 text-slate-300'}`}>{part.condition}</span>
                        {part.isFeatured && <span className="absolute top-2 right-2 badge bg-blue-600 text-white text-xs">Featured</span>}
                      </div>
                      <div className="p-4">
                        <span className="badge bg-[#111827] text-slate-500 text-xs mb-2"><Tag className="w-3 h-3"/>{part.category}</span>
                        <h3 className="text-white font-medium text-sm leading-snug mb-2 line-clamp-2 group-hover:text-blue-400 transition-colors">{part.title}</h3>
                        <div className="text-blue-500 font-display font-bold text-lg mb-2">{formatPrice(part.price)}</div>
                        {part.location?.city && (
                          <div className="flex items-center gap-1 text-slate-600 text-xs mb-3">
                            <MapPin className="w-3 h-3"/>{part.location.city}
                          </div>
                        )}
                        {part.seller?.phone && (
                          <a href={`tel:${part.seller.phone}`}
                            className="w-full flex items-center justify-center gap-2 bg-blue-600 hover:bg-blue-700 text-white text-xs font-semibold py-2 rounded-lg transition-all">
                            Contact Seller
                          </a>
                        )}
                      </div>
                    </div>
                  ))}
                </div>
                {pages > 1 && (
                  <div className="flex items-center justify-center gap-2 mt-8">
                    <button onClick={()=>fetchParts(currentPage-1)} disabled={currentPage===1} className="px-4 py-2 rounded-xl bg-[#111827] border border-[#1a2540] text-slate-300 disabled:opacity-40 text-sm">Prev</button>
                    {[...Array(Math.min(pages,7))].map((_,i)=>(
                      <button key={i} onClick={()=>fetchParts(i+1)} className={`w-10 h-10 rounded-xl text-sm font-medium ${currentPage===i+1?'bg-blue-600 text-white':'bg-[#111827] border border-[#1a2540] text-slate-400'}`}>{i+1}</button>
                    ))}
                    <button onClick={()=>fetchParts(currentPage+1)} disabled={currentPage===pages} className="px-4 py-2 rounded-xl bg-[#111827] border border-[#1a2540] text-slate-300 disabled:opacity-40 text-sm">Next</button>
                  </div>
                )}
              </>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
