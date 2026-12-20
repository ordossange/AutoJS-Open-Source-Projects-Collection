import React from "react";
import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Search, ChevronRight, Activity, MapPin, ArrowRight } from "lucide-react";
import VehicleCard from "../components/VehicleCard";
import { Vehicle } from "../types";
import { collection, query, limit, getDocs, where } from "firebase/firestore";
import { db } from "../lib/firebase";
import { seedDatabase } from "../lib/seed";
import { motion } from "motion/react";

// Animated Text Component
const RevealText = ({ text, className }: { text: string, className?: string }) => {
  return (
    <motion.span 
      className={`inline-block ${className}`}
      initial="hidden"
      whileInView="visible"
      viewport={{ once: true }}
      variants={{
        visible: { transition: { staggerChildren: 0.05 } },
        hidden: {}
      }}
    >
      {text.split("").map((char, index) => (
        <motion.span
          key={index}
          className="inline-block"
          variants={{
            hidden: { opacity: 0, y: 20 },
            visible: { opacity: 1, y: 0, transition: { duration: 0.5, ease: "easeOut" } }
          }}
        >
          {char === " " ? "\u00A0" : char}
        </motion.span>
      ))}
    </motion.span>
  );
};

export default function Home() {
  const [featuredVehicles, setFeaturedVehicles] = useState<Vehicle[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchQuery, setSearchQuery] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const fetchVehicles = async () => {
      try {
        const q = query(collection(db, "vehicles"), limit(4));
        const snapshot = await getDocs(q);
        
        if (snapshot.empty) {
          console.log("Database empty, seeding...");
          await seedDatabase();
          const newSnapshot = await getDocs(q);
          const vehicles = newSnapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Vehicle));
          setFeaturedVehicles(vehicles);
        } else {
          const vehicles = snapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Vehicle));
          setFeaturedVehicles(vehicles);
        }
      } catch (error) {
        console.error("Error fetching vehicles:", error);
      } finally {
        setLoading(false);
      }
    };

    fetchVehicles();
  }, []);

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();
    if (searchQuery.trim()) {
      navigate(`/search?q=${encodeURIComponent(searchQuery)}`);
    } else {
      navigate(`/search`);
    }
  };

  return (
    <div className="flex flex-col bg-[#0A0A0A]">
      {/* Hero Section */}
      <section className="relative pt-32 pb-40 overflow-hidden border-b border-white/5">
        <div className="absolute inset-0 z-0 opacity-20 grayscale">
          <img 
            src="https://images.unsplash.com/photo-1573273787173-0eb81a833b34?ixlib=rb-4.0.3&auto=format&fit=crop&w=2000&q=80" 
            alt="Vehicles waiting for export at port" 
            className="w-full h-full object-cover"
          />
          <div className="absolute inset-0 bg-gradient-to-t from-[#0A0A0A] via-[#0A0A0A]/80 to-transparent"></div>
        </div>
        
        <div className="max-w-7xl mx-auto px-6 relative z-10 flex gap-16 flex-col lg:flex-row items-center">
          <div className="flex-1 space-y-8">
            <motion.div 
              initial={{ opacity: 0, x: -20 }} animate={{ opacity: 1, x: 0 }} transition={{ duration: 0.8 }}
              className="flex items-center gap-3"
            >
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Volume IV: 2024</span>
            </motion.div>
            
            <h1 className="text-6xl md:text-8xl font-light leading-[0.9] tracking-tighter text-white">
              <RevealText text="GLOBAL" /> <br /> 
              <motion.span 
                initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.5, duration: 1 }}
                className="italic font-serif text-[#D4AF37]"
              >
                & Exports
              </motion.span>
            </h1>
            
            <motion.p 
              initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ delay: 0.8, duration: 0.8 }}
              className="text-lg text-white/40 max-w-xl leading-relaxed font-light"
            >
              Exploring the intersection of automotive permanence and global logistics. Curated wholesale vehicles direct from North American auctions.
            </motion.p>

            {/* Main Search Bar */}
            <motion.div 
              initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ delay: 1, duration: 0.8 }}
              className="p-2 border border-white/10 rounded-sm bg-[#111]/80 backdrop-blur-md flex flex-col md:flex-row gap-2 max-w-2xl mt-8 shadow-2xl"
            >
              <div className="flex-1 relative">
                <div className="absolute inset-y-0 left-0 pl-5 flex items-center pointer-events-none">
                  <Search className="w-4 h-4 text-white/30" />
                </div>
                <form onSubmit={handleSearch}>
                  <input
                    type="text"
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                    placeholder="Search curated inventory by make or VIN..."
                    className="w-full pl-12 pr-4 py-4 bg-transparent border-none outline-none text-white placeholder:text-white/20 text-sm tracking-wide font-light"
                  />
                </form>
              </div>
              <button 
                onClick={handleSearch}
                className="bg-[#D4AF37] hover:bg-white text-black px-10 py-4 text-[10px] font-bold uppercase tracking-widest transition-colors rounded-sm"
              >
                Discover
              </button>
            </motion.div>

            <motion.div 
              initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 1.2, duration: 1 }}
              className="mt-12 flex gap-12"
            >
              <div className="flex flex-col">
                <span className="text-3xl font-light text-white">42K</span>
                <span className="text-[9px] uppercase tracking-[0.2em] text-white/30 mt-1">Vehicles</span>
              </div>
              <div className="flex flex-col">
                <span className="text-3xl font-light text-white">104</span>
                <span className="text-[9px] uppercase tracking-[0.2em] text-white/30 mt-1">Destinations</span>
              </div>
              <div className="flex flex-col">
                <span className="text-3xl font-light text-[#D4AF37]">Live</span>
                <span className="text-[9px] uppercase tracking-[0.2em] text-[#D4AF37]/50 mt-1 flex items-center gap-2">
                  <span className="w-1.5 h-1.5 rounded-full bg-[#D4AF37] animate-pulse"></span> Market API
                </span>
              </div>
            </motion.div>
          </div>
          
          <div className="hidden lg:flex flex-1 gap-6 items-end h-[340px]">
             <motion.div initial={{ height: 0 }} animate={{ height: "100%" }} transition={{ delay: 0.2, duration: 1 }} className="w-1/3 bg-[#111] border border-white/10 relative overflow-hidden group">
               <img src="https://images.unsplash.com/photo-1605559424843-9e4c228bf1c2?ixlib=rb-4.0.3&auto=format&fit=crop&w=600&q=80" className="w-full h-full object-cover opacity-40 mix-blend-luminosity group-hover:scale-105 transition-transform duration-1000" alt="" />
               <div className="absolute bottom-4 left-4 text-[9px] uppercase tracking-widest text-white/50">Frame 01</div>
             </motion.div>
             <motion.div initial={{ height: 0 }} animate={{ height: "260px" }} transition={{ delay: 0.4, duration: 1 }} className="w-5/12 bg-[#161616] border border-white/10 relative overflow-hidden group">
               <img src="https://images.unsplash.com/photo-1583121274602-3e2820c69888?ixlib=rb-4.0.3&auto=format&fit=crop&w=600&q=80" className="w-full h-full object-cover opacity-50 mix-blend-luminosity group-hover:scale-105 transition-transform duration-1000" alt="" />
               <div className="absolute bottom-4 left-4 text-[9px] uppercase tracking-widest text-white/50">Frame 02</div>
             </motion.div>
             <motion.div initial={{ height: 0 }} animate={{ height: "180px" }} transition={{ delay: 0.6, duration: 1 }} className="w-1/4 bg-[#0F0F0F] border border-white/10 relative overflow-hidden group">
               <img src="https://images.unsplash.com/photo-1549399542-7e3f8b79c341?ixlib=rb-4.0.3&auto=format&fit=crop&w=600&q=80" className="w-full h-full object-cover opacity-30 mix-blend-luminosity group-hover:scale-105 transition-transform duration-1000" alt="" />
               <div className="absolute bottom-4 left-4 text-[9px] uppercase tracking-widest text-white/50">Frame 03</div>
             </motion.div>
          </div>
        </div>
      </section>

      {/* Real-time Market Ticker */}
      <div className="bg-[#D4AF37] text-black overflow-hidden py-3 border-b border-white/5">
        <div className="flex whitespace-nowrap animate-[marquee_20s_linear_infinite]">
          {[1, 2, 3].map((set) => (
            <div key={set} className="flex items-center space-x-12 px-6">
              <span className="text-[10px] uppercase tracking-[0.2em] font-bold">USD/EUR 0.9245 <span className="text-green-800 ml-1">↑</span></span>
              <span className="text-black/20">•</span>
              <span className="text-[10px] uppercase tracking-[0.2em] font-bold">W-Index 192.4 <span className="text-green-800 ml-1">↑</span></span>
              <span className="text-black/20">•</span>
              <span className="text-[10px] uppercase tracking-[0.2em] font-bold">Port of Miami: Normal</span>
              <span className="text-black/20">•</span>
              <span className="text-[10px] uppercase tracking-[0.2em] font-bold">Jebel Ali: Normal</span>
              <span className="text-black/20">•</span>
              <span className="text-[10px] uppercase tracking-[0.2em] font-bold">Avg Transit: 18.4 Days</span>
              <span className="text-black/20">•</span>
            </div>
          ))}
        </div>
      </div>

      {/* Value Props */}
      <section className="py-20 bg-[#080808] border-b border-white/5">
        <div className="max-w-7xl mx-auto px-6">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-16">
            {[
              { title: "Global Logistics", text: "We handle all ocean and ground logistics, customs, and documentation to your destination port with precision." },
              { title: "Secure Transactions", text: "Your funds are held securely. Full transparency on vehicle condition, history, and all associated fees." },
              { title: "Live Auctions", text: "Bid in real-time alongside local dealers, or use our automated bidding system to secure your vehicle seamlessly." }
            ].map((prop, idx) => (
              <motion.div 
                key={idx}
                initial={{ opacity: 0, y: 20 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true }}
                transition={{ duration: 0.6, delay: idx * 0.2 }}
                className="flex flex-col space-y-6"
              >
                <div className="h-[1px] w-12 bg-[#D4AF37]"></div>
                <div>
                  <h3 className="text-lg font-serif italic text-white mb-3">{prop.title}</h3>
                  <p className="text-white/40 text-sm font-light leading-relaxed">{prop.text}</p>
                </div>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* Featured Inventory */}
      <section className="py-32 bg-[#0A0A0A] border-b border-white/5">
        <div className="max-w-7xl mx-auto px-6">
          <div className="flex flex-col md:flex-row justify-between items-end mb-16 gap-6">
            <div className="space-y-4">
              <h3 className="text-[#D4AF37] text-[10px] uppercase tracking-[0.3em]">Selected Works</h3>
              <h2 className="text-4xl md:text-5xl font-light text-white tracking-tighter">Featured <span className="font-serif italic text-[#D4AF37]">Inventory</span></h2>
            </div>
            <Link to="/search" className="flex items-center text-[10px] uppercase tracking-widest text-white/50 hover:text-white transition-colors pb-2 border-b border-transparent hover:border-white/20">
              View Collection <ChevronRight className="w-3 h-3 ml-2" />
            </Link>
          </div>

          {loading ? (
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
              {[1, 2, 3, 4].map(i => (
                <div key={i} className="bg-[#111] rounded-sm border border-white/5 h-[420px] animate-pulse"></div>
              ))}
            </div>
          ) : (
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
              {featuredVehicles.map(vehicle => (
                <VehicleCard key={vehicle.id} vehicle={vehicle} />
              ))}
            </div>
          )}
        </div>
      </section>

      {/* Live Tracking CTA */}
      <section className="py-24 bg-[#050505] border-b border-white/5">
        <div className="max-w-7xl mx-auto px-6 flex flex-col md:flex-row items-center gap-16">
          <div className="flex-1 space-y-8">
            <h3 className="text-[#D4AF37] text-[10px] uppercase tracking-[0.3em] flex items-center">
              <Activity className="w-3 h-3 mr-2" /> Telemetry Active
            </h3>
            <h2 className="text-4xl md:text-5xl font-light text-white tracking-tighter">
              Pinpoint Logistics <span className="font-serif italic text-[#D4AF37]">Tracking</span>
            </h2>
            <p className="text-white/40 text-lg font-light leading-relaxed max-w-lg">
              Trace your asset from the North American auction floor directly to your destination port. Enter your tracking ID for real-time maritime visibility.
            </p>
            <Link to="/tracking" className="inline-flex items-center text-[10px] uppercase tracking-widest font-bold bg-white text-black hover:bg-[#D4AF37] px-8 py-4 rounded-sm transition-colors">
              Access Tracker <ArrowRight className="w-4 h-4 ml-3" />
            </Link>
          </div>
          <div className="flex-1 w-full bg-[#111] border border-white/5 p-8 rounded-sm relative overflow-hidden">
             <div className="absolute top-0 right-0 p-4">
               <div className="flex items-center gap-2">
                 <span className="w-2 h-2 rounded-full bg-green-500 animate-pulse"></span>
                 <span className="text-[8px] uppercase tracking-widest text-white/30">Live Sync</span>
               </div>
             </div>
             <div className="space-y-6">
               <div className="border-b border-white/5 pb-4">
                 <div className="text-[10px] uppercase tracking-widest text-white/50 mb-1">Vessel</div>
                 <div className="font-mono text-white tracking-widest">MSC ISABELLA</div>
               </div>
               <div className="flex justify-between items-center relative">
                 <div className="w-full h-[1px] bg-white/10 absolute top-1/2 -translate-y-1/2"></div>
                 <div className="w-1/2 h-[1px] bg-[#D4AF37] absolute top-1/2 -translate-y-1/2 shadow-[0_0_8px_#D4AF37]"></div>
                 <div className="relative z-10 w-3 h-3 bg-[#D4AF37] rounded-full border-2 border-[#111]"></div>
                 <div className="relative z-10 w-3 h-3 bg-[#D4AF37] rounded-full border-2 border-[#111] animate-pulse"></div>
                 <div className="relative z-10 w-3 h-3 bg-[#111] rounded-full border-2 border-white/20"></div>
               </div>
               <div className="flex justify-between text-[9px] uppercase tracking-widest text-white/40">
                 <span>Miami</span>
                 <span>Ocean Transit</span>
                 <span>Jebel Ali</span>
               </div>
             </div>
          </div>
        </div>
      </section>

      {/* Advisory Snippet */}
      <section className="py-24 bg-[#0A0A0A] border-b border-white/5">
        <div className="max-w-7xl mx-auto px-6 text-center">
          <div className="mb-16 space-y-4">
            <h3 className="text-[#D4AF37] text-[10px] uppercase tracking-[0.3em]">Reputation</h3>
            <h2 className="text-4xl md:text-5xl font-light text-white tracking-tighter">Client <span className="font-serif italic text-[#D4AF37]">Advisory</span></h2>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8 mb-12">
            {[
              { name: "Ahmed Al-Fayed", company: "Gulf Auto Brokers", location: "Dubai", text: "Flawless execution from Miami to Jebel Ali. The logistics pipeline is completely transparent." },
              { name: "Marcus Thorne", company: "Thorne Logistics", location: "London", text: "AUTOX reduced our procurement overhead by 40%. The API integration for automated bidding is unparalleled." },
              { name: "Elena Rostova", company: "AutoExport EU", location: "Hamburg", text: "The only platform we trust for high-volume salvage acquisitions. Their customs documentation is always pristine." }
            ].map((review, idx) => (
              <div key={idx} className="bg-[#111] border border-white/5 p-8 text-left rounded-sm">
                <p className="text-white/60 font-light text-sm leading-loose mb-6">"{review.text}"</p>
                <div className="border-t border-white/5 pt-4">
                  <div className="font-serif italic text-white">{review.name}</div>
                  <div className="text-[9px] uppercase tracking-widest text-[#D4AF37] mt-1">{review.company} • {review.location}</div>
                </div>
              </div>
            ))}
          </div>
          
          <Link to="/testimonials" className="inline-block text-[10px] uppercase tracking-widest text-white/50 hover:text-white transition-colors border-b border-white/20 pb-1">
            Read all 15 Global Reviews
          </Link>
        </div>
      </section>

      {/* Categories */}
      <section className="py-32 bg-[#080808] border-t border-white/5">
        <div className="max-w-7xl mx-auto px-6">
          <div className="text-center mb-16 space-y-4">
            <h3 className="text-[#D4AF37] text-[10px] uppercase tracking-[0.3em]">Curation</h3>
            <h2 className="text-4xl md:text-5xl font-light text-white tracking-tighter">Browse by <span className="font-serif italic text-[#D4AF37]">Form</span></h2>
          </div>
          
          <div className="grid grid-cols-2 md:grid-cols-4 gap-6">
            {[
              { name: "SUVs & Crossovers", img: "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" },
              { name: "Sedans", img: "https://images.unsplash.com/photo-1494976388531-d1058494cdd8?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" },
              { name: "Pickup Trucks", img: "https://images.unsplash.com/photo-1559416523-140ddc3d238c?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" },
              { name: "Luxury & Exotic", img: "https://images.unsplash.com/photo-1503376760302-86f1e18d6db9?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=80" },
            ].map((cat, idx) => (
              <motion.div 
                key={cat.name}
                initial={{ opacity: 0, scale: 0.95 }}
                whileInView={{ opacity: 1, scale: 1 }}
                viewport={{ once: true }}
                transition={{ duration: 0.5, delay: idx * 0.1 }}
              >
                <Link to={`/search?type=${encodeURIComponent(cat.name)}`} className="group relative rounded-sm overflow-hidden aspect-[4/5] flex items-end border border-white/5">
                  <img src={cat.img} alt={cat.name} className="absolute inset-0 w-full h-full object-cover transition-transform duration-1000 group-hover:scale-105 opacity-60 mix-blend-luminosity group-hover:mix-blend-normal group-hover:opacity-80" />
                  <div className="absolute inset-0 bg-gradient-to-t from-[#0A0A0A] via-transparent to-transparent"></div>
                  <div className="relative p-6 w-full text-center">
                    <h3 className="text-white font-serif italic text-xl">{cat.name}</h3>
                  </div>
                </Link>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-32 bg-[#0A0A0A] border-t border-white/5 relative overflow-hidden">
        <div className="max-w-4xl mx-auto px-6 relative z-10 text-center">
          <div className="h-[1px] w-12 bg-[#D4AF37] mx-auto mb-8"></div>
          <h2 className="text-4xl md:text-6xl font-light text-white mb-6 tracking-tighter">Ready to acquire your <br/><span className="font-serif italic text-[#D4AF37]">next vehicle?</span></h2>
          <p className="text-white/40 text-lg mb-12 max-w-2xl mx-auto font-light leading-relaxed">
            Join thousands of exclusive international buyers. Explore our curated inventory and contact our specialists to arrange export logistics.
          </p>
          <div className="flex flex-col sm:flex-row justify-center items-center gap-6">
            <Link to="/search" className="bg-[#D4AF37] text-black hover:bg-white text-[10px] font-bold uppercase tracking-widest px-10 py-5 rounded-sm w-full sm:w-auto transition-colors">
              Explore Inventory
            </Link>
            <Link to="/contact" className="bg-transparent text-white/70 hover:text-white border border-white/20 text-[10px] font-bold uppercase tracking-widest px-10 py-5 rounded-sm w-full sm:w-auto transition-colors">
              Contact Specialists
            </Link>
          </div>
        </div>
      </section>
      
      {/* Tailwind Keyframes for Marquee */}
      <style dangerouslySetInnerHTML={{__html: `
        @keyframes marquee {
          0% { transform: translateX(0%); }
          100% { transform: translateX(-33.33%); }
        }
      `}} />
    </div>
  );
}
