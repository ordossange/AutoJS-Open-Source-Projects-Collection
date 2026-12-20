import React from "react";
import { useState } from "react";
import { Ship, Anchor, Calculator, ArrowRight, Truck, Clock } from "lucide-react";

export default function ShippingCalculator() {
  const [origin, setOrigin] = useState("Miami, FL");
  const [destination, setDestination] = useState("");
  const [vehicleType, setVehicleType] = useState("Sedan");
  const [method, setMethod] = useState("RORO");
  const [estimate, setEstimate] = useState<any>(null);
  const [loading, setLoading] = useState(false);

  const calculateShipping = (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    
    setTimeout(() => {
      let base = 800;
      if (destination === "Nigeria" || destination === "Ghana") base = 1200;
      if (destination === "UAE") base = 1100;
      if (destination === "Germany" || destination === "UK") base = 900;
      
      let groundTransport = 400;
      if (origin === "Los Angeles, CA" && (destination === "UK" || destination === "Germany")) {
        groundTransport = 800; 
      }
      
      let vehicleMultiplier = 1;
      if (vehicleType === "SUV" || vehicleType === "Truck") vehicleMultiplier = 1.3;
      
      let methodMultiplier = 1;
      if (method === "Container (Shared)") methodMultiplier = 1.2;
      if (method === "Container (Exclusive)") methodMultiplier = 2.5;
      
      const oceanFreight = Math.floor(base * vehicleMultiplier * methodMultiplier);
      const docFees = 150;
      const total = oceanFreight + groundTransport + docFees;
      
      setEstimate({
        oceanFreight,
        groundTransport,
        docFees,
        total,
        transitTime: "30 - 45 Days"
      });
      setLoading(false);
    }, 1000);
  };

  return (
    <div className="bg-[#0A0A0A] min-h-screen py-20">
      <div className="max-w-7xl mx-auto px-6">
        <div className="text-center max-w-3xl mx-auto mb-16">
          <div className="flex items-center justify-center gap-3 mb-6">
            <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Logistics</span>
            <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
          </div>
          <h1 className="text-5xl md:text-6xl font-light tracking-tighter text-white mb-6">Routing & <span className="font-serif italic text-[#D4AF37]">Freight</span></h1>
          <p className="text-lg text-white/40 font-light max-w-xl mx-auto">
            Compute precision estimates for ocean freight and ground transportation to global destinations.
          </p>
        </div>

        <div className="grid grid-cols-1 lg:grid-cols-12 gap-8 max-w-6xl mx-auto">
          {/* Form */}
          <div className="lg:col-span-7 bg-[#111] rounded-sm border border-white/5 overflow-hidden">
            <div className="p-8 border-b border-white/5 bg-[#080808]">
              <h2 className="text-[11px] uppercase tracking-[0.2em] text-white flex items-center"><Ship className="w-4 h-4 mr-3 text-[#D4AF37]" /> Origin & Destination</h2>
            </div>
            <form onSubmit={calculateShipping} className="p-8 space-y-8">
              <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Origin Port</label>
                  <select required value={origin} onChange={e => setOrigin(e.target.value)} className="w-full px-4 py-4 bg-[#0A0A0A] border border-white/10 rounded-sm focus:border-[#D4AF37]/50 outline-none text-white text-sm">
                    <option value="Miami, FL">Miami, FL (East Coast)</option>
                    <option value="New York, NY">New York, NY (East Coast)</option>
                    <option value="Houston, TX">Houston, TX (Gulf)</option>
                    <option value="Los Angeles, CA">Los Angeles, CA (West Coast)</option>
                    <option value="Chicago, IL">Chicago, IL (Inland)</option>
                  </select>
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Destination</label>
                  <select required value={destination} onChange={e => setDestination(e.target.value)} className="w-full px-4 py-4 bg-[#0A0A0A] border border-white/10 rounded-sm focus:border-[#D4AF37]/50 outline-none text-white text-sm">
                    <option value="">Select territory...</option>
                    <option value="Nigeria">Nigeria (Lagos)</option>
                    <option value="Ghana">Ghana (Tema)</option>
                    <option value="UAE">UAE (Jebel Ali)</option>
                    <option value="UK">United Kingdom (Southampton)</option>
                    <option value="Germany">Germany (Bremerhaven)</option>
                    <option value="Georgia">Georgia (Poti)</option>
                  </select>
                </div>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Classification</label>
                  <select required value={vehicleType} onChange={e => setVehicleType(e.target.value)} className="w-full px-4 py-4 bg-[#0A0A0A] border border-white/10 rounded-sm focus:border-[#D4AF37]/50 outline-none text-white text-sm">
                    <option value="Sedan">Sedan / Coupe</option>
                    <option value="SUV">SUV / Minivan</option>
                    <option value="Truck">Pickup Truck</option>
                    <option value="Motorcycle">Motorcycle</option>
                  </select>
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Transit Method</label>
                  <select required value={method} onChange={e => setMethod(e.target.value)} className="w-full px-4 py-4 bg-[#0A0A0A] border border-white/10 rounded-sm focus:border-[#D4AF37]/50 outline-none text-white text-sm">
                    <option value="RORO">RO-RO (Roll-on/Roll-off)</option>
                    <option value="Container (Shared)">Shared Container</option>
                    <option value="Container (Exclusive)">Exclusive 20ft Container</option>
                  </select>
                </div>
              </div>

              <button 
                type="submit" 
                disabled={loading || !destination}
                className="w-full bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest py-5 rounded-sm transition-colors disabled:opacity-50 disabled:cursor-not-allowed flex justify-center items-center mt-4"
              >
                {loading ? (
                  <><span className="animate-spin h-4 w-4 border-2 border-black border-t-transparent rounded-full mr-3"></span> Computing...</>
                ) : (
                  <>Generate Quote <ArrowRight className="w-4 h-4 ml-3" /></>
                )}
              </button>
            </form>
          </div>

          {/* Results */}
          <div className="lg:col-span-5">
            {estimate ? (
              <div className="bg-[#050505] rounded-sm border border-[#D4AF37]/20 overflow-hidden text-white relative h-full flex flex-col animate-in fade-in zoom-in duration-500">
                <div className="absolute top-0 right-0 p-8 opacity-5 pointer-events-none">
                  <Anchor className="w-40 h-40" />
                </div>
                <div className="p-10 border-b border-white/5 relative z-10 flex-1">
                  <h3 className="text-[11px] uppercase tracking-[0.2em] text-[#D4AF37] mb-8">Freight Estimate</h3>
                  
                  <div className="space-y-6">
                    <div className="flex justify-between items-center pb-6 border-b border-white/5 border-dashed">
                      <span className="text-white/50 text-sm font-light flex items-center"><Ship className="w-4 h-4 mr-3 text-white/20" /> Ocean Routing</span>
                      <span className="font-mono text-white tracking-wider">${estimate.oceanFreight.toLocaleString()}</span>
                    </div>
                    <div className="flex justify-between items-center pb-6 border-b border-white/5 border-dashed">
                      <span className="text-white/50 text-sm font-light flex items-center"><Truck className="w-4 h-4 mr-3 text-white/20" /> Ground Transport</span>
                      <span className="font-mono text-white tracking-wider">${estimate.groundTransport.toLocaleString()}</span>
                    </div>
                    <div className="flex justify-between items-center pb-6 border-b border-white/5 border-dashed">
                      <span className="text-white/50 text-sm font-light">Documentation</span>
                      <span className="font-mono text-white tracking-wider">${estimate.docFees.toLocaleString()}</span>
                    </div>
                  </div>
                </div>
                
                <div className="p-10 bg-[#111] relative z-10 border-t border-white/5">
                  <div className="flex justify-between items-end mb-4">
                    <span className="text-white/40 text-[10px] uppercase tracking-widest">Total Valuation</span>
                    <span className="text-5xl font-light tracking-tighter">${estimate.total.toLocaleString()}</span>
                  </div>
                  <div className="text-[#D4AF37] text-[10px] uppercase tracking-widest flex items-center mt-6">
                    <Clock className="w-3 h-3 mr-2" /> Transit: {estimate.transitTime}
                  </div>
                </div>
              </div>
            ) : (
              <div className="bg-[#111] rounded-sm border border-white/5 border-dashed h-full flex flex-col items-center justify-center p-12 text-center min-h-[400px]">
                <Ship className="w-12 h-12 text-white/10 mb-6" />
                <h3 className="text-white/50 font-serif italic text-xl mb-3">Awaiting Parameters</h3>
                <p className="text-white/30 text-sm font-light max-w-xs">Define origin, destination, and payload details to generate a structural estimate.</p>
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
