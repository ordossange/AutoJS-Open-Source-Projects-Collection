import React from "react";
import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { collection, query, getDocs, limit, orderBy } from "firebase/firestore";
import { db } from "../lib/firebase";
import VehicleCard from "../components/VehicleCard";
import { Vehicle } from "../types";
import { Search as SearchIcon, Clock, Gavel } from "lucide-react";
import { motion } from "motion/react";

export default function Auctions() {
  const [vehicles, setVehicles] = useState<Vehicle[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchAuctions = async () => {
      try {
        const q = query(collection(db, "vehicles"), limit(24));
        const snapshot = await getDocs(q);
        const data = snapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Vehicle));
        // Filter to show vehicles that are published and have bidding/export data
        setVehicles(data.filter(v => v.published !== false && v.publicationStatus !== 'Draft' && v.publicationStatus !== 'Archived'));
      } catch (error) {
        console.error("Error fetching auctions:", error);
      } finally {
        setLoading(false);
      }
    };
    fetchAuctions();
  }, []);

  return (
    <div className="bg-[#0A0A0A] min-h-screen pb-24">
      {/* Header */}
      <div className="bg-[#080808] border-b border-white/5 pt-20 pb-16">
        <div className="max-w-7xl mx-auto px-6">
          <motion.div initial={{ opacity: 0, y: 10 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.5 }}>
            <div className="flex items-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Live Platform</span>
            </div>
            <h1 className="text-5xl md:text-6xl font-light tracking-tighter text-white mb-6">Active <span className="font-serif italic text-[#D4AF37]">Auctions</span></h1>
            <p className="text-white/40 font-light max-w-xl text-lg leading-relaxed">
              Real-time bidding events for premium inventory. Participate globally alongside verified automotive professionals.
            </p>
          </motion.div>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-6 py-16">
        <div className="flex justify-between items-center mb-10 border-b border-white/5 pb-6">
          <h2 className="text-sm font-medium text-white uppercase tracking-widest flex items-center">
            <Clock className="w-4 h-4 mr-3 text-[#D4AF37]" /> Bidding Ends Soon
          </h2>
          <div className="text-[10px] uppercase tracking-widest text-white/40">
            {vehicles.length} Vehicles Listed
          </div>
        </div>

        {loading ? (
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6">
            {[1, 2, 3, 4, 5, 6].map(i => (
              <div key={i} className="bg-[#111] border border-white/5 h-[420px] rounded-sm animate-pulse"></div>
            ))}
          </div>
        ) : vehicles.length > 0 ? (
          <motion.div 
            initial={{ opacity: 0 }} 
            animate={{ opacity: 1 }} 
            transition={{ duration: 0.5, delay: 0.2 }}
            className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6"
          >
            {vehicles.map(vehicle => (
              <VehicleCard key={vehicle.id} vehicle={vehicle} />
            ))}
          </motion.div>
        ) : (
          <div className="bg-[#111] border border-white/5 py-32 text-center rounded-sm">
            <div className="w-16 h-16 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-6">
              <Gavel className="w-6 h-6 text-white/30" />
            </div>
            <h3 className="text-2xl font-serif italic text-white mb-3">No active auctions</h3>
            <p className="text-white/40 text-sm font-light max-w-sm mx-auto">All current bidding events have concluded. Please check back shortly for our upcoming schedules.</p>
          </div>
        )}
      </div>
    </div>
  );
}
