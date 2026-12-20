import React, { useEffect, useState } from "react";
import { useParams, Link, useNavigate, useLocation } from "react-router-dom";
import { doc, getDoc } from "firebase/firestore";
import { db } from "../lib/firebase";
import { Vehicle } from "../types";
import { Car, Clock, ShieldCheck, MapPin, Gauge, Gavel, Heart, Share2, Info, CheckCircle2, ChevronRight, Globe, Mail, MessageSquare } from "lucide-react";
import { cn } from "../lib/utils";
import EnquiryModal from "../components/EnquiryModal";

export default function VehicleDetails() {
  const { id } = useParams();
  const navigate = useNavigate();
  const location = useLocation();
  
  const [vehicle, setVehicle] = useState<Vehicle | null>(null);
  const [loading, setLoading] = useState(true);
  const [activeImage, setActiveImage] = useState(0);
  const [isEnquiryOpen, setIsEnquiryOpen] = useState(false);

  useEffect(() => {
    const fetchVehicle = async () => {
      if (!id) return;
      try {
        const docRef = doc(db, "vehicles", id);
        const docSnap = await getDoc(docRef);
        if (docSnap.exists()) {
          const v = { id: docSnap.id, ...docSnap.data() } as Vehicle;
          setVehicle(v);
        }
      } catch (err) {
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    fetchVehicle();
  }, [id]);

  const handleContact = () => {
    setIsEnquiryOpen(true);
  };

  const handleShare = async () => {
    try {
      await navigator.clipboard.writeText(window.location.href);
      alert("Link copied to clipboard");
    } catch (err) {
      console.error("Failed to copy", err);
    }
  };

  if (loading) return <div className="min-h-screen bg-[#0A0A0A] flex items-center justify-center"><div className="animate-spin rounded-full h-12 w-12 border-b-2 border-[#D4AF37]"></div></div>;
  if (!vehicle) return <div className="min-h-screen bg-[#0A0A0A] text-white flex items-center justify-center p-20 text-xl font-light">Vehicle not found.</div>;

  return (
    <div className="bg-[#0A0A0A] min-h-screen py-12">
      <div className="max-w-7xl mx-auto px-6">
        {/* Breadcrumb */}
        <div className="text-[10px] uppercase tracking-widest text-white/30 mb-8 flex items-center space-x-2">
          <Link to="/" className="hover:text-white transition-colors">Home</Link>
          <ChevronRight className="w-3 h-3 text-white/20" />
          <Link to="/search" className="hover:text-white transition-colors">Inventory</Link>
          <ChevronRight className="w-3 h-3 text-white/20" />
          <span className="text-[#D4AF37]">{vehicle.make} {vehicle.model}</span>
        </div>

        <div className="flex flex-col lg:flex-row gap-12">
          {/* Main Content */}
          <div className="flex-1 min-w-0">
            <div className="flex justify-between items-start mb-8">
              <div>
                <h1 className="text-4xl md:text-5xl font-light text-white tracking-tighter mb-4">{vehicle.year} <span className="font-serif italic">{vehicle.make}</span> {vehicle.model}</h1>
                <div className="flex items-center space-x-6 text-[10px] uppercase tracking-widest text-white/40">
                  <span className="flex items-center"><MapPin className="w-3 h-3 mr-2 text-white/20" /> {vehicle.location}</span>
                  <span className="flex items-center"><ShieldCheck className="w-3 h-3 mr-2 text-white/20" /> {vehicle.titleStatus}</span>
                  <span className="border border-white/10 px-2 py-1 rounded-sm text-[#D4AF37]">Lot: {vehicle.lotNumber || vehicle.id.substring(0,8).toUpperCase()}</span>
                </div>
              </div>
              <div className="flex space-x-2">
                <button onClick={handleShare} className="w-12 h-12 border border-white/10 flex items-center justify-center rounded-sm text-white/40 hover:bg-white/5 hover:text-white transition-colors">
                  <Share2 className="w-5 h-5" />
                </button>
              </div>
            </div>

            {/* Gallery */}
            <div className="bg-[#111] border border-white/5 rounded-sm overflow-hidden mb-12 shadow-2xl">
              <div className="aspect-[16/9] bg-[#050505] relative">
                <img src={vehicle.images[activeImage]} alt={vehicle.title} className="w-full h-full object-contain" />
              </div>
              {vehicle.images.length > 1 && (
                <div className="p-4 flex gap-4 overflow-x-auto border-t border-white/5 bg-[#080808]">
                  {vehicle.images.map((img, idx) => (
                    <button 
                      key={idx} 
                      onClick={() => setActiveImage(idx)}
                      className={cn("relative w-24 h-16 rounded-sm overflow-hidden flex-shrink-0 border transition-all", activeImage === idx ? "border-[#D4AF37]" : "border-transparent opacity-40 hover:opacity-100")}
                    >
                      <img src={img} className="w-full h-full object-cover" alt="thumbnail" />
                    </button>
                  ))}
                </div>
              )}
            </div>

            {/* Specs */}
            <div className="bg-[#111] border border-white/5 rounded-sm overflow-hidden">
              <div className="border-b border-white/5 px-8 py-5 bg-[#080808]">
                <h2 className="text-[11px] uppercase tracking-[0.2em] text-[#D4AF37] font-bold">Technical Specifications</h2>
              </div>
              <div className="p-8 grid grid-cols-1 md:grid-cols-2 gap-x-16 gap-y-6">
                <SpecRow label="VIN" value={vehicle.vin} isMono />
                <SpecRow label="Odometer" value={`${vehicle.mileage.toLocaleString()} mi`} />
                <SpecRow label="Body Style" value={vehicle.bodyType} />
                <SpecRow label="Engine" value="Information available upon request" />
                <SpecRow label="Transmission" value={vehicle.transmission} />
                <SpecRow label="Drive" value={vehicle.drivetrain} />
                <SpecRow label="Fuel Type" value={vehicle.fuel} />
                <SpecRow label="Primary Damage" value={vehicle.damage} />
              </div>
            </div>
          </div>

          {/* Sidebar */}
          <div className="w-full lg:w-96 flex-shrink-0 space-y-6">
            
            {/* Action Box */}
            <div className="bg-[#111] border border-white/5 rounded-sm overflow-hidden shadow-2xl relative">
              <div className="absolute top-0 left-0 w-full h-1 bg-[#D4AF37]"></div>
              <div className="p-8 pt-10">
                {/* Pricing Status */}
                <div className="mb-8">
                  <div className="text-[10px] uppercase tracking-widest text-white/40 mb-2">Estimated Value / Ask</div>
                  <div className="text-4xl font-light text-white tracking-tight">${(vehicle.currentBid || vehicle.price).toLocaleString()}</div>
                  <div className="text-[10px] uppercase tracking-widest text-[#D4AF37] mt-3">Direct Wholesale</div>
                </div>

                <div className="space-y-4 mb-8">
                  <div className="flex items-center text-sm font-light text-white/70">
                    <CheckCircle2 className="w-4 h-4 mr-3 text-[#D4AF37]" /> Verified international export eligible
                  </div>
                  <div className="flex items-center text-sm font-light text-white/70">
                    <CheckCircle2 className="w-4 h-4 mr-3 text-[#D4AF37]" /> Title documentation ready
                  </div>
                </div>

                <button 
                  onClick={handleContact} 
                  className="w-full bg-[#D4AF37] hover:bg-white text-black py-5 rounded-sm font-bold text-[10px] uppercase tracking-widest transition-colors flex items-center justify-center space-x-2"
                >
                  <Mail className="w-4 h-4" />
                  <span>Enquire Now / Contact Specialist</span>
                </button>
              </div>
              <div className="bg-[#080808] p-6 border-t border-white/5 text-[10px] uppercase tracking-widest leading-loose text-white/30 text-center">
                Our specialists will provide total landed costs including ocean freight and customs.
              </div>
            </div>

            {/* Shipping Calculator Teaser */}
            <div className="bg-[#111] border border-white/5 rounded-sm p-8 text-center shadow-xl">
              <div className="w-12 h-12 bg-white/5 rounded-full flex items-center justify-center mx-auto mb-4 border border-white/10">
                <Globe className="w-5 h-5 text-[#D4AF37]" />
              </div>
              <h3 className="font-serif italic text-xl text-white mb-3">Global Routing</h3>
              <p className="text-[11px] font-light leading-relaxed text-white/40 mb-6">Calculate ocean freight and ground transport to your destination.</p>
              <Link to="/shipping" className="block w-full border border-white/20 text-white hover:bg-white hover:text-black py-4 rounded-sm text-[10px] uppercase tracking-widest font-bold transition-colors">
                Launch Calculator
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
    </div>
  );
}

function SpecRow({ label, value, isMono = false }: { label: string, value: string | React.ReactNode, isMono?: boolean }) {
  return (
    <div className="flex justify-between items-center py-3 border-b border-white/5 border-dashed last:border-0">
      <span className="text-white/40 text-[10px] uppercase tracking-widest">{label}</span>
      <span className={cn("text-white font-light text-sm text-right", isMono && "font-mono text-white/80")}>{value}</span>
    </div>
  );
}
