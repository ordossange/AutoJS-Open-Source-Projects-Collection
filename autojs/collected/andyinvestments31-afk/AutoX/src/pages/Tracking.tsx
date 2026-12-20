import React from "react";
import { useState } from "react";
import { motion, AnimatePresence } from "motion/react";
import { Search, MapPin, Ship, Anchor, PackageCheck, AlertCircle, Clock, ChevronRight } from "lucide-react";

export default function Tracking() {
  const [trackingNumber, setTrackingNumber] = useState("");
  const [isSearching, setIsSearching] = useState(false);
  const [result, setResult] = useState<any>(null);

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    if (!trackingNumber.trim()) return;
    
    setIsSearching(true);
    setResult(null);

    // Simulate API resolution
    setTimeout(() => {
      setIsSearching(false);
      setResult({
        id: trackingNumber.toUpperCase(),
        vessel: "MSC ISABELLA",
        voyage: "UX249A",
        origin: "Miami, FL (USMIA)",
        destination: "Jebel Ali, UAE (AEJEA)",
        status: "IN_TRANSIT",
        lastUpdate: new Date().toISOString(),
        eta: new Date(Date.now() + 14 * 24 * 60 * 60 * 1000).toISOString(),
        events: [
          { date: new Date(Date.now() - 10 * 24 * 60 * 60 * 1000).toISOString(), status: "Booking Confirmed", location: "Miami HQ", completed: true },
          { date: new Date(Date.now() - 8 * 24 * 60 * 60 * 1000).toISOString(), status: "Vehicle Received at Port", location: "Port of Miami", completed: true },
          { date: new Date(Date.now() - 5 * 24 * 60 * 60 * 1000).toISOString(), status: "Customs Cleared (Export)", location: "US Customs", completed: true },
          { date: new Date(Date.now() - 2 * 24 * 60 * 60 * 1000).toISOString(), status: "Loaded on Vessel", location: "MSC ISABELLA", completed: true },
          { date: new Date().toISOString(), status: "Ocean Transit", location: "North Atlantic", completed: false, current: true },
          { date: null, status: "Arrival at Destination", location: "Port of Jebel Ali", completed: false },
          { date: null, status: "Customs Cleared (Import)", location: "UAE Customs", completed: false },
          { date: null, status: "Ready for Collection", location: "Jebel Ali Terminal 3", completed: false },
        ]
      });
    }, 1500);
  };

  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white pb-32">
      {/* Header */}
      <section className="pt-32 pb-16 border-b border-white/5 relative overflow-hidden">
        <div className="absolute inset-0 z-0 opacity-10">
          <div className="absolute inset-0 bg-[linear-gradient(rgba(255,255,255,0.03)_1px,transparent_1px),linear-gradient(90deg,rgba(255,255,255,0.03)_1px,transparent_1px)] bg-[size:40px_40px] [mask-image:radial-gradient(ellipse_60%_60%_at_50%_50%,#000_70%,transparent_100%)]"></div>
        </div>
        
        <div className="max-w-4xl mx-auto px-6 relative z-10 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.8 }}>
            <div className="flex items-center justify-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Global Visibility</span>
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">
              Live <span className="font-serif italic text-[#D4AF37]">Telemetry</span>
            </h1>
            <p className="text-lg text-white/40 font-light leading-relaxed max-w-2xl mx-auto mb-12">
              Enter your Bill of Lading, Container ID, or VIN to trace your asset across the global maritime network in real-time.
            </p>

            <form onSubmit={handleSearch} className="max-w-2xl mx-auto relative">
              <div className="absolute inset-y-0 left-0 pl-6 flex items-center pointer-events-none">
                <Search className="w-5 h-5 text-white/30" />
              </div>
              <input 
                type="text" 
                value={trackingNumber}
                onChange={(e) => setTrackingNumber(e.target.value)}
                placeholder="Tracking ID (e.g. MSCU1234567)" 
                className="w-full bg-[#111]/80 backdrop-blur-md border border-white/10 rounded-sm py-6 pl-16 pr-40 text-white placeholder-white/30 font-mono text-lg uppercase focus:border-[#D4AF37]/50 focus:ring-1 focus:ring-[#D4AF37]/50 outline-none transition-all shadow-2xl"
              />
              <button 
                type="submit"
                disabled={isSearching || !trackingNumber}
                className="absolute right-2 top-2 bottom-2 bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-8 rounded-sm transition-colors disabled:opacity-50 flex items-center"
              >
                {isSearching ? <span className="animate-spin h-4 w-4 border-2 border-black border-t-transparent rounded-full"></span> : "Trace"}
              </button>
            </form>
          </motion.div>
        </div>
      </section>

      {/* Results Area */}
      <section className="max-w-5xl mx-auto px-6 py-16">
        <AnimatePresence mode="wait">
          {!result && !isSearching && (
            <motion.div 
              initial={{ opacity: 0 }} animate={{ opacity: 1 }} exit={{ opacity: 0 }}
              className="border border-white/5 bg-[#111] p-16 text-center rounded-sm"
            >
              <Anchor className="w-12 h-12 text-white/10 mx-auto mb-6" />
              <h3 className="text-xl font-serif italic text-white/50 mb-2">Awaiting Telemetry Query</h3>
              <p className="text-white/30 text-sm font-light">Enter a valid tracking identifier to resolve routing data.</p>
            </motion.div>
          )}

          {isSearching && (
            <motion.div 
              initial={{ opacity: 0 }} animate={{ opacity: 1 }} exit={{ opacity: 0 }}
              className="border border-[#D4AF37]/20 bg-[#111] p-32 text-center rounded-sm relative overflow-hidden"
            >
              <div className="absolute inset-0 flex items-center justify-center opacity-5">
                <div className="w-64 h-64 border border-white rounded-full animate-ping" style={{ animationDuration: '3s' }}></div>
              </div>
              <div className="relative z-10 flex flex-col items-center">
                <span className="animate-spin h-8 w-8 border-2 border-[#D4AF37] border-t-transparent rounded-full mb-6"></span>
                <span className="text-[#D4AF37] text-[10px] uppercase tracking-[0.5em] font-bold">Interrogating Global Ledgers...</span>
              </div>
            </motion.div>
          )}

          {result && !isSearching && (
            <motion.div 
              initial={{ opacity: 0, y: 40 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.6 }}
              className="bg-[#111] border border-white/5 rounded-sm overflow-hidden shadow-2xl"
            >
              {/* Top Banner */}
              <div className="bg-[#050505] border-b border-white/5 p-8 flex flex-col md:flex-row justify-between items-start md:items-center gap-6">
                <div>
                  <div className="text-[10px] uppercase tracking-widest text-white/40 mb-2 flex items-center">
                    <Ship className="w-3 h-3 mr-2 text-[#D4AF37]" /> {result.vessel} • VOYAGE {result.voyage}
                  </div>
                  <h2 className="text-3xl font-mono text-white tracking-wider">{result.id}</h2>
                </div>
                <div className="text-right">
                  <div className="text-[10px] uppercase tracking-widest text-white/40 mb-2">Estimated Arrival</div>
                  <div className="text-xl font-light text-[#D4AF37] tracking-wider">{new Date(result.eta).toLocaleDateString()}</div>
                </div>
              </div>

              {/* Route Summary */}
              <div className="p-8 border-b border-white/5 bg-[#0A0A0A] flex flex-col md:flex-row items-center justify-between gap-8">
                <div className="flex-1 w-full flex flex-col items-center text-center">
                  <MapPin className="w-5 h-5 text-white/30 mb-3" />
                  <span className="text-sm font-light text-white/70 uppercase tracking-widest">{result.origin}</span>
                </div>
                <div className="flex-1 w-full relative flex items-center justify-center px-4">
                  <div className="h-[1px] w-full bg-white/10 relative">
                    <motion.div 
                      initial={{ width: 0 }} animate={{ width: "60%" }} transition={{ duration: 1.5, delay: 0.5 }}
                      className="absolute top-0 left-0 h-full bg-[#D4AF37] shadow-[0_0_10px_#D4AF37]"
                    ></motion.div>
                  </div>
                  <Ship className="absolute text-[#D4AF37] w-6 h-6 animate-pulse" style={{ left: '55%' }} />
                </div>
                <div className="flex-1 w-full flex flex-col items-center text-center">
                  <Anchor className="w-5 h-5 text-[#D4AF37] mb-3" />
                  <span className="text-sm font-light text-white uppercase tracking-widest">{result.destination}</span>
                </div>
              </div>

              {/* Timeline */}
              <div className="p-12 relative">
                <div className="absolute left-[39px] top-12 bottom-12 w-[1px] bg-white/5"></div>
                
                <div className="space-y-10 relative">
                  {result.events.map((event: any, idx: number) => (
                    <motion.div 
                      key={idx}
                      initial={{ opacity: 0, x: -20 }}
                      animate={{ opacity: 1, x: 0 }}
                      transition={{ delay: 0.2 + (idx * 0.1) }}
                      className="flex gap-8 relative"
                    >
                      <div className="flex-shrink-0 w-8 h-8 rounded-full border-2 flex items-center justify-center bg-[#111] z-10 relative" 
                        style={{ 
                          borderColor: event.completed ? '#D4AF37' : event.current ? '#D4AF37' : 'rgba(255,255,255,0.1)',
                          boxShadow: event.current ? '0 0 15px rgba(212,175,55,0.3)' : 'none'
                        }}
                      >
                        {event.completed && <div className="w-2 h-2 bg-[#D4AF37] rounded-full"></div>}
                        {event.current && <div className="w-2 h-2 bg-[#D4AF37] rounded-full animate-ping"></div>}
                      </div>
                      
                      <div className={`pt-1 ${!event.completed && !event.current ? 'opacity-40' : ''}`}>
                        <h4 className="text-lg font-serif italic text-white mb-1 flex items-center">
                          {event.status}
                          {event.current && <span className="ml-3 text-[9px] font-sans font-bold uppercase tracking-widest bg-[#D4AF37]/10 text-[#D4AF37] px-2 py-0.5 rounded-sm border border-[#D4AF37]/20">Active</span>}
                        </h4>
                        <div className="text-xs uppercase tracking-widest text-white/40 font-light flex items-center mt-2">
                          <MapPin className="w-3 h-3 mr-2" /> {event.location}
                          {event.date && (
                            <>
                              <span className="mx-3 text-white/20">•</span>
                              <Clock className="w-3 h-3 mr-2" /> {new Date(event.date).toLocaleString()}
                            </>
                          )}
                        </div>
                      </div>
                    </motion.div>
                  ))}
                </div>
              </div>
            </motion.div>
          )}
        </AnimatePresence>
      </section>
    </div>
  );
}
