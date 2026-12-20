import { useState } from "react";
import { Link } from "react-router-dom";
import { MapPin, Gauge, ChevronRight, MessageSquare } from "lucide-react";
import { Vehicle } from "../types";
import EnquiryModal from "./EnquiryModal";

export type { Vehicle };

interface VehicleCardProps {
  key?: string | number;
  vehicle: Vehicle;
}

export default function VehicleCard({ vehicle }: VehicleCardProps) {
  const [isEnquiryOpen, setIsEnquiryOpen] = useState(false);
  const imageUrl = vehicle.images?.[0] || "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80";

  return (
    <>
      <div className="bg-[#111] border border-white/5 flex flex-col transition-all hover:border-white/20 hover:shadow-[0_0_30px_rgba(255,255,255,0.02)] group relative rounded-sm overflow-hidden">
        {/* Image */}
        <div className="relative aspect-[4/3] overflow-hidden bg-[#0A0A0A]">
          <img 
            src={imageUrl} 
            alt={vehicle.title || `${vehicle.year} ${vehicle.make} ${vehicle.model}`}
            className="w-full h-full object-cover transition-transform duration-700 group-hover:scale-105 opacity-80 group-hover:opacity-100 mix-blend-luminosity hover:mix-blend-normal"
          />
          <div className="absolute top-4 left-4 flex flex-col gap-2">
            {vehicle.isBuyNow && (
              <span className="bg-[#D4AF37] text-black text-[9px] font-bold uppercase tracking-widest px-3 py-1.5 rounded-sm shadow-xl">DIRECT EXPORT</span>
            )}
            {vehicle.condition === 'Clean' && (
              <span className="bg-white/10 backdrop-blur-md text-white border border-white/10 text-[9px] font-bold uppercase tracking-widest px-3 py-1.5 rounded-sm">CLEAN TITLE</span>
            )}
          </div>
          <div className="absolute bottom-4 left-4">
            <span className="bg-black/80 backdrop-blur-md text-white/50 text-[9px] uppercase tracking-[0.2em] px-3 py-1.5 rounded-sm border border-white/5">
              LOT #{vehicle.lotNumber || vehicle.stockNumber || vehicle.id.substring(0, 8).toUpperCase()}
            </span>
          </div>
        </div>

        {/* Content */}
        <div className="p-6 flex-1 flex flex-col">
          <h3 className="font-serif italic text-xl text-white mb-2 line-clamp-1">
            <Link to={`/vehicle/${vehicle.id}`} className="hover:text-[#D4AF37] transition-colors">
              {vehicle.year} {vehicle.make} {vehicle.model}
            </Link>
          </h3>
          
          <div className="text-[10px] uppercase tracking-[0.15em] text-white/30 mb-6 line-clamp-1">
            {vehicle.damage || "Normal Wear"} • {vehicle.titleStatus || "Clean Title"}
          </div>

          {/* Specs Grid */}
          <div className="grid grid-cols-2 gap-y-3 mb-6 border-b border-white/5 pb-6">
            <div className="flex flex-col gap-1">
              <span className="text-[9px] uppercase tracking-[0.2em] text-white/20">Mileage</span>
              <span className="text-xs text-white/70 tracking-wider flex items-center">
                <Gauge className="w-3 h-3 mr-1.5 text-white/20" />
                {vehicle.mileage ? vehicle.mileage.toLocaleString() : "—"} mi
              </span>
            </div>
            <div className="flex flex-col gap-1">
              <span className="text-[9px] uppercase tracking-[0.2em] text-white/20">Location</span>
              <span className="text-xs text-white/70 tracking-wider flex items-center truncate">
                <MapPin className="w-3 h-3 mr-1.5 text-white/20" />
                {vehicle.location || "Miami, FL"}
              </span>
            </div>
          </div>

          <div className="mt-auto flex items-end justify-between gap-2">
            <div className="flex flex-col gap-1">
              <span className="text-[9px] uppercase tracking-widest text-[#D4AF37]">Est Value</span>
              <span className="font-light text-2xl text-white tracking-tight">
                ${(vehicle.currentBid || vehicle.price || vehicle.buyNowPrice || 0).toLocaleString()}
              </span>
            </div>
            
            <div className="flex items-center gap-2">
              <button 
                type="button"
                onClick={() => setIsEnquiryOpen(true)}
                className="px-3.5 h-10 rounded-sm bg-[#D4AF37]/10 hover:bg-[#D4AF37] text-[#D4AF37] hover:text-black border border-[#D4AF37]/30 text-[10px] font-bold uppercase tracking-widest flex items-center justify-center transition-all"
                title="Enquire about this vehicle"
              >
                <MessageSquare className="w-3.5 h-3.5 mr-1" />
                Enquire
              </button>
              <Link 
                to={`/vehicle/${vehicle.id}`}
                className="px-4 h-10 rounded-sm border border-white/10 text-white text-[10px] font-bold uppercase tracking-widest flex items-center justify-center hover:bg-white hover:text-black transition-colors"
              >
                Details <ChevronRight className="w-3 h-3 ml-1" />
              </Link>
            </div>
          </div>
        </div>
      </div>

      <EnquiryModal 
        isOpen={isEnquiryOpen} 
        onClose={() => setIsEnquiryOpen(false)} 
        vehicle={vehicle} 
      />
    </>
  );
}
