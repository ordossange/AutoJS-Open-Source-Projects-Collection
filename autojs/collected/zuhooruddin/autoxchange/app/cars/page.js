'use client';
import { useState, useEffect, useCallback } from 'react';
import { useSearchParams, useRouter } from 'next/navigation';
import { SlidersHorizontal, X, ChevronDown, Grid, List, Search } from 'lucide-react';
import { getCars } from '@/lib/api';
import CarCard from '@/components/CarCard';

const MAKES = ['Toyota', 'Honda', 'Suzuki', 'Hyundai', 'KIA', 'Mitsubishi', 'BMW', 'Mercedes-Benz', 'Audi', 'Nissan', 'Daihatsu', 'Changan'];
const CITIES = ['Karachi', 'Lahore', 'Islamabad', 'Rawalpindi', 'Faisalabad', 'Multan', 'Peshawar', 'Quetta', 'Sialkot', 'Hyderabad'];
const FUEL_TYPES = ['Petrol', 'Diesel', 'Hybrid', 'Electric', 'CNG', 'LPG'];
const TRANSMISSIONS = ['Automatic', 'Manual', 'CVT'];
const CONDITIONS = ['New', 'Used', 'Certified Pre-Owned'];
const BODY_TYPES = ['Sedan', 'SUV', 'Hatchback', 'Coupe', 'Wagon', 'Pickup', 'Van'];
const YEARS = Array.from({ length: 20 }, (_, i) => new Date().getFullYear() - i);
const SORT_OPTIONS = [
  { label: 'Newest First', value: '-createdAt' },
  { label: 'Oldest First', value: 'createdAt' },
  { label: 'Price: Low to High', value: 'price' },
  { label: 'Price: High to Low', value: '-price' },
  { label: 'Most Viewed', value: '-views' },
];

export default function CarsPage() {
  const searchParams = useSearchParams();
  const router = useRouter();
  const [cars, setCars] = useState([]);
  const [loading, setLoading] = useState(true);
  const [total, setTotal] = useState(0);
  const [pages, setPages] = useState(1);
  const [currentPage, setCurrentPage] = useState(1);
  const [showFilters, setShowFilters] = useState(false);
  const [filters, setFilters] = useState({
    make: searchParams.get('make') || '',
    model: '',
    year: '',
    city: searchParams.get('city') || '',
    fuelType: '',
    transmission: '',
    condition: searchParams.get('condition') || '',
    bodyType: '',
    minPrice: '',
    maxPrice: '',
    sort: '-createdAt',
  });

  const fetchCars = useCallback(async (page = 1) => {
    setLoading(true);
    try {
      const params = { page, limit: 12, ...Object.fromEntries(Object.entries(filters).filter(([, v]) => v)) };
      const res = await getCars(params);
      setCars(res.data.cars);
      setTotal(res.data.total);
      setPages(res.data.pages);
      setCurrentPage(page);
    } catch (e) {
      setCars([]);
    } finally {
      setLoading(false);
    }
  }, [filters]);

  useEffect(() => { fetchCars(1); }, [fetchCars]);

  const updateFilter = (key, value) => setFilters(prev => ({ ...prev, [key]: value }));
  const clearFilters = () => setFilters({ make: '', model: '', year: '', city: '', fuelType: '', transmission: '', condition: '', bodyType: '', minPrice: '', maxPrice: '', sort: '-createdAt' });
  const activeCount = Object.entries(filters).filter(([k, v]) => v && k !== 'sort').length;

  const FilterSelect = ({ label, field, options }) => (
    <div>
      <label className="text-xs text-slate-500 font-medium mb-1 block">{label}</label>
      <select value={filters[field]} onChange={e => updateFilter(field, e.target.value)}
        className="w-full bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-3 py-2 text-sm focus:outline-none focus:border-blue-500">
        <option value="">Any {label}</option>
        {options.map(o => <option key={o} value={o}>{o}</option>)}
      </select>
    </div>
  );

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      {/* Header */}
      <div className="bg-[#0b1120] border-b border-[#1a2540] py-6">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex items-center justify-between flex-wrap gap-4">
            <div>
              <h1 className="text-2xl font-display font-bold text-white">Cars for Sale</h1>
              <p className="text-slate-500 text-sm mt-0.5">{total.toLocaleString()} listings found</p>
            </div>
            <div className="flex items-center gap-3">
              <select value={filters.sort} onChange={e => updateFilter('sort', e.target.value)}
                className="bg-[#111827] border border-[#1a2540] text-slate-300 rounded-xl px-3 py-2 text-sm focus:outline-none focus:border-blue-500">
                {SORT_OPTIONS.map(o => <option key={o.value} value={o.value}>{o.label}</option>)}
              </select>
              <button onClick={() => setShowFilters(!showFilters)}
                className={`flex items-center gap-2 px-4 py-2 rounded-xl border text-sm font-medium transition-all ${showFilters ? 'bg-blue-600 border-blue-600 text-white' : 'bg-[#111827] border-[#1a2540] text-slate-300 hover:border-blue-500'}`}>
                <SlidersHorizontal className="w-4 h-4" />
                Filters {activeCount > 0 && <span className="bg-white text-blue-600 text-xs rounded-full w-5 h-5 flex items-center justify-center font-bold">{activeCount}</span>}
              </button>
            </div>
          </div>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-6">
        <div className="flex gap-6">
          {/* Sidebar Filters */}
          <aside className={`${showFilters ? 'block' : 'hidden'} lg:block w-full lg:w-64 flex-shrink-0`}>
            <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-5 sticky top-24 space-y-4">
              <div className="flex items-center justify-between">
                <h3 className="text-white font-semibold font-display">Filters</h3>
                {activeCount > 0 && (
                  <button onClick={clearFilters} className="flex items-center gap-1 text-xs text-blue-500 hover:text-blue-400">
                    <X className="w-3 h-3" /> Clear all
                  </button>
                )}
              </div>

              <FilterSelect label="Make" field="make" options={MAKES} />
              <div>
                <label className="text-xs text-slate-500 font-medium mb-1 block">Model</label>
                <input value={filters.model} onChange={e => updateFilter('model', e.target.value)}
                  placeholder="e.g. Corolla" className="w-full bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-3 py-2 text-sm focus:outline-none focus:border-blue-500" />
              </div>
              <FilterSelect label="Year" field="year" options={YEARS} />
              <FilterSelect label="City" field="city" options={CITIES} />
              <FilterSelect label="Fuel Type" field="fuelType" options={FUEL_TYPES} />
              <FilterSelect label="Transmission" field="transmission" options={TRANSMISSIONS} />
              <FilterSelect label="Condition" field="condition" options={CONDITIONS} />
              <FilterSelect label="Body Type" field="bodyType" options={BODY_TYPES} />

              <div>
                <label className="text-xs text-slate-500 font-medium mb-2 block">Price Range (PKR)</label>
                <div className="flex gap-2">
                  <input type="number" value={filters.minPrice} onChange={e => updateFilter('minPrice', e.target.value)}
                    placeholder="Min" className="w-1/2 bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-3 py-2 text-xs focus:outline-none focus:border-blue-500" />
                  <input type="number" value={filters.maxPrice} onChange={e => updateFilter('maxPrice', e.target.value)}
                    placeholder="Max" className="w-1/2 bg-[#111827] border border-[#1a2540] text-slate-300 rounded-lg px-3 py-2 text-xs focus:outline-none focus:border-blue-500" />
                </div>
              </div>

              <button onClick={() => fetchCars(1)} className="btn-primary w-full justify-center py-2.5 text-sm">
                <Search className="w-4 h-4" /> Apply Filters
              </button>
            </div>
          </aside>

          {/* Listings */}
          <div className="flex-1 min-w-0">
            {loading ? (
              <div className="grid grid-cols-1 sm:grid-cols-2 xl:grid-cols-3 gap-5">
                {[...Array(12)].map((_, i) => (
                  <div key={i} className="card animate-pulse">
                    <div className="aspect-[16/10] bg-[#111827]" />
                    <div className="p-4 space-y-2">
                      <div className="h-4 bg-[#111827] rounded w-3/4" />
                      <div className="h-3 bg-[#111827] rounded w-1/2" />
                      <div className="grid grid-cols-3 gap-2 mt-3">
                        {[...Array(3)].map((_, j) => <div key={j} className="h-12 bg-[#111827] rounded-lg" />)}
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            ) : cars.length === 0 ? (
              <div className="text-center py-20">
                <div className="w-16 h-16 rounded-2xl bg-[#111827] flex items-center justify-center mx-auto mb-4">
                  <Search className="w-8 h-8 text-slate-600" />
                </div>
                <h3 className="text-white font-semibold text-lg mb-2">No cars found</h3>
                <p className="text-slate-500 text-sm mb-6">Try adjusting your filters to see more results.</p>
                <button onClick={clearFilters} className="btn-primary">Clear Filters</button>
              </div>
            ) : (
              <>
                <div className="grid grid-cols-1 sm:grid-cols-2 xl:grid-cols-3 gap-5">
                  {cars.map(car => <CarCard key={car._id} car={car} />)}
                </div>

                {/* Pagination */}
                {pages > 1 && (
                  <div className="flex items-center justify-center gap-2 mt-8">
                    <button onClick={() => fetchCars(currentPage - 1)} disabled={currentPage === 1}
                      className="px-4 py-2 rounded-xl bg-[#111827] border border-[#1a2540] text-slate-300 hover:border-blue-500 disabled:opacity-40 disabled:cursor-not-allowed transition-all text-sm">
                      Previous
                    </button>
                    {[...Array(Math.min(pages, 7))].map((_, i) => {
                      const page = i + 1;
                      return (
                        <button key={page} onClick={() => fetchCars(page)}
                          className={`w-10 h-10 rounded-xl text-sm font-medium transition-all ${currentPage === page ? 'bg-blue-600 text-white' : 'bg-[#111827] border border-[#1a2540] text-slate-400 hover:border-blue-500'}`}>
                          {page}
                        </button>
                      );
                    })}
                    <button onClick={() => fetchCars(currentPage + 1)} disabled={currentPage === pages}
                      className="px-4 py-2 rounded-xl bg-[#111827] border border-[#1a2540] text-slate-300 hover:border-blue-500 disabled:opacity-40 disabled:cursor-not-allowed transition-all text-sm">
                      Next
                    </button>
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
