import React from "react";
import { useState, useEffect, useMemo } from "react";
import { useSearchParams } from "react-router-dom";
import { Search as SearchIcon, Filter, X, SlidersHorizontal } from "lucide-react";
import VehicleCard from "../components/VehicleCard";
import { Vehicle } from "../types";
import { collection, query, getDocs } from "firebase/firestore";
import { db } from "../lib/firebase";
import { seedDatabase } from "../lib/seed";

export default function Search() {
  const [searchParams, setSearchParams] = useSearchParams();
  const initialQuery = searchParams.get("q") || "";
  const initialType = searchParams.get("type") || "";
  
  const [searchTerm, setSearchTerm] = useState(initialQuery);
  const [showFilters, setShowFilters] = useState(false);
  const [vehicles, setVehicles] = useState<Vehicle[]>([]);
  const [loading, setLoading] = useState(true);

  // Filters state
  const [filters, setFilters] = useState({
    make: initialType && !['Clean', 'Salvage', 'Electric'].includes(initialType) ? initialType : "",
    condition: ['Clean', 'Salvage'].includes(initialType) ? initialType : "",
    yearMin: "",
    yearMax: "",
    type: "",
  });

  useEffect(() => {
    const fetchVehicles = async () => {
      try {
        const q = query(collection(db, "vehicles"));
        const snapshot = await getDocs(q);
        
        if (snapshot.empty) {
          await seedDatabase();
          const newSnapshot = await getDocs(q);
          const data = newSnapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Vehicle));
          setVehicles(data);
        } else {
          const data = snapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Vehicle));
          setVehicles(data);
        }
      } catch (error) {
        console.error("Error fetching vehicles:", error);
      } finally {
        setLoading(false);
      }
    };
    fetchVehicles();
  }, []);

  const handleFilterChange = (key: string, value: string) => {
    setFilters(prev => ({ ...prev, [key]: value }));
  };

  const clearFilters = () => {
    setFilters({ make: "", condition: "", yearMin: "", yearMax: "", type: "" });
    setSearchTerm("");
    setSearchParams({});
  };

  const filteredVehicles = useMemo(() => {
    return vehicles.filter(v => {
      // Exclude drafts or unpublished unless published flag is true or default
      if (v.published === false || v.publicationStatus === "Draft" || v.publicationStatus === "Archived") {
        return false;
      }
      if (searchTerm) {
        const term = searchTerm.toLowerCase();
        const matchesSearch = (v.make || "").toLowerCase().includes(term) || 
                              (v.model || "").toLowerCase().includes(term) || 
                              (v.title || "").toLowerCase().includes(term) ||
                              (v.vin || "").toLowerCase().includes(term) ||
                              (v.lotNumber || "").toLowerCase().includes(term) ||
                              (v.stockNumber || "").toLowerCase().includes(term);
        if (!matchesSearch) return false;
      }
      if (filters.make && v.make !== filters.make) return false;
      if (filters.condition && v.condition !== filters.condition) return false;
      if (filters.type && (v.bodyType !== filters.type && v.type !== filters.type && v.category !== filters.type)) return false;
      if (filters.yearMin && v.year < parseInt(filters.yearMin)) return false;
      if (filters.yearMax && v.year > parseInt(filters.yearMax)) return false;
      return true;
    });
  }, [vehicles, searchTerm, filters]);

  const uniqueMakes = useMemo(() => Array.from(new Set(vehicles.map(v => v.make))).sort(), [vehicles]);
  const uniqueTypes = useMemo(() => Array.from(new Set(vehicles.map(v => v.bodyType).filter(Boolean))).sort(), [vehicles]);

  return (
    <div className="bg-[#0A0A0A] min-h-screen pb-20">
      {/* Header Search Area */}
      <div className="bg-[#080808] border-b border-white/5 py-12">
        <div className="max-w-7xl mx-auto px-6">
          <div className="flex items-center gap-3 mb-6">
            <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Inventory</span>
          </div>
          <h1 className="text-4xl md:text-5xl font-light tracking-tighter text-white mb-8">Curated <span className="font-serif italic text-[#D4AF37]">Collection</span></h1>
          
          <div className="flex flex-col md:flex-row gap-4">
            <div className="flex-1 relative">
              <SearchIcon className="absolute left-4 top-4 w-5 h-5 text-white/30" />
              <input 
                type="text" 
                placeholder="Search by make, model, or keyword..." 
                value={searchTerm} 
                onChange={(e) => setSearchTerm(e.target.value)} 
                className="w-full pl-12 pr-4 py-4 bg-[#111] border border-white/10 rounded-sm text-white placeholder-white/30 focus:border-[#D4AF37]/50 focus:ring-1 focus:ring-[#D4AF37]/50 outline-none text-sm tracking-wide font-light"
              />
            </div>
            <button onClick={() => setShowFilters(!showFilters)} className="md:hidden flex items-center justify-center bg-[#111] border border-white/10 text-white px-6 py-4 rounded-sm text-[10px] uppercase tracking-widest font-bold">
              <SlidersHorizontal className="w-4 h-4 mr-2" /> Filters
            </button>
          </div>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-6 py-8 flex flex-col md:flex-row gap-8">
        {/* Sidebar Filters */}
        <div className={`md:w-64 flex-shrink-0 ${showFilters ? 'block' : 'hidden md:block'}`}>
          <div className="bg-[#111] border border-white/5 rounded-sm p-6 sticky top-32">
            <div className="flex justify-between items-center mb-6 border-b border-white/5 pb-4">
              <h2 className="text-sm font-medium text-white uppercase tracking-widest">Filters</h2>
              <button onClick={clearFilters} className="text-[9px] uppercase tracking-widest text-white/40 hover:text-[#D4AF37] transition-colors">Clear All</button>
            </div>

            <div className="space-y-6">
              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Make</label>
                <select value={filters.make} onChange={(e) => handleFilterChange('make', e.target.value)} className="w-full bg-[#0A0A0A] border border-white/10 text-white text-sm rounded-sm py-2 px-3 focus:outline-none focus:border-[#D4AF37]/50">
                  <option value="">All Makes</option>
                  {uniqueMakes.map(make => <option key={make} value={make}>{make}</option>)}
                </select>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Condition</label>
                <select value={filters.condition} onChange={(e) => handleFilterChange('condition', e.target.value)} className="w-full bg-[#0A0A0A] border border-white/10 text-white text-sm rounded-sm py-2 px-3 focus:outline-none focus:border-[#D4AF37]/50">
                  <option value="">All Conditions</option>
                  <option value="Clean">Clean Title</option>
                  <option value="Salvage">Salvage Title</option>
                </select>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Body Type</label>
                <select value={filters.type} onChange={(e) => handleFilterChange('type', e.target.value)} className="w-full bg-[#0A0A0A] border border-white/10 text-white text-sm rounded-sm py-2 px-3 focus:outline-none focus:border-[#D4AF37]/50">
                  <option value="">All Types</option>
                  {uniqueTypes.map(t => <option key={t as string} value={t as string}>{t as string}</option>)}
                </select>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Year Range</label>
                <div className="flex items-center space-x-2">
                  <input type="number" placeholder="Min" value={filters.yearMin} onChange={(e) => handleFilterChange('yearMin', e.target.value)} className="w-full bg-[#0A0A0A] border border-white/10 text-white text-sm rounded-sm py-2 px-3 focus:outline-none focus:border-[#D4AF37]/50" />
                  <span className="text-white/30">-</span>
                  <input type="number" placeholder="Max" value={filters.yearMax} onChange={(e) => handleFilterChange('yearMax', e.target.value)} className="w-full bg-[#0A0A0A] border border-white/10 text-white text-sm rounded-sm py-2 px-3 focus:outline-none focus:border-[#D4AF37]/50" />
                </div>
              </div>
            </div>
          </div>
        </div>

        {/* Results */}
        <div className="flex-1">
          <div className="mb-6 flex justify-between items-center text-[10px] uppercase tracking-widest text-white/40">
            <span>{filteredVehicles.length} Vehicles Available</span>
            <div className="flex items-center space-x-2">
              <span>Sort by:</span>
              <select className="bg-transparent border-none text-white focus:ring-0 cursor-pointer outline-none">
                <option value="newest" className="bg-[#111]">Newest Added</option>
                <option value="price_asc" className="bg-[#111]">Price: Low to High</option>
                <option value="price_desc" className="bg-[#111]">Price: High to Low</option>
                <option value="year_desc" className="bg-[#111]">Year: Newest</option>
              </select>
            </div>
          </div>

          {loading ? (
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
              {[1, 2, 3, 4, 5, 6].map(i => (
                <div key={i} className="bg-[#111] border border-white/5 h-[420px] rounded-sm animate-pulse"></div>
              ))}
            </div>
          ) : filteredVehicles.length > 0 ? (
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
              {filteredVehicles.map(vehicle => (
                <VehicleCard key={vehicle.id} vehicle={vehicle} />
              ))}
            </div>
          ) : (
            <div className="bg-[#111] border border-white/5 py-24 text-center rounded-sm">
              <div className="w-16 h-16 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-4">
                <SearchIcon className="w-6 h-6 text-white/30" />
              </div>
              <h3 className="text-xl font-serif italic text-white mb-2">No vehicles found</h3>
              <p className="text-white/40 text-sm font-light max-w-sm mx-auto">Try adjusting your filters or search terms to broaden your results.</p>
              <button onClick={clearFilters} className="mt-6 text-[10px] font-bold uppercase tracking-widest text-[#D4AF37] border border-[#D4AF37]/30 px-6 py-3 rounded-sm hover:bg-[#D4AF37] hover:text-black transition-colors">
                Clear Filters
              </button>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
