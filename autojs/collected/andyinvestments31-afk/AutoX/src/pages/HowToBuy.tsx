import { motion } from "motion/react";
import { Search, Mail, Wallet, Ship, ArrowRight } from "lucide-react";
import { Link } from "react-router-dom";

export default function HowToBuy() {
  const steps = [
    {
      num: "01",
      title: "Explore Inventory",
      desc: "Browse our curated selection of export-ready vehicles. Filter by make, model, damage type, and title status to find the perfect asset for your market.",
      icon: Search
    },
    {
      num: "02",
      title: "Submit Inquiry",
      desc: "Once you identify a vehicle of interest, submit a direct inquiry. Our specialists will calculate total landed costs including ocean freight and customs to your destination port.",
      icon: Mail
    },
    {
      num: "03",
      title: "Secure Payment",
      desc: "Complete the transaction via secure international wire transfer. All funds are handled transparently, with no hidden auction fees or surprise logistics costs.",
      icon: Wallet
    },
    {
      num: "04",
      title: "Global Logistics",
      desc: "We orchestrate complete ocean freight and ground transport to your specified destination port, handling all customs and title documentation.",
      icon: Ship
    }
  ];

  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white">
      {/* Hero */}
      <section className="relative pt-32 pb-24 border-b border-white/5 overflow-hidden">
        <div className="absolute inset-0 z-0 opacity-20">
          <img 
            src="https://images.unsplash.com/photo-1493238792000-8113da705763?ixlib=rb-4.0.3&auto=format&fit=crop&w=2000&q=80" 
            className="w-full h-full object-cover mix-blend-luminosity" 
            alt="Methodology" 
          />
          <div className="absolute inset-0 bg-gradient-to-t from-[#0A0A0A] via-[#0A0A0A]/80 to-transparent"></div>
        </div>
        <div className="max-w-4xl mx-auto px-6 relative z-10 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.6 }}>
            <div className="flex items-center justify-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Process</span>
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">The <span className="font-serif italic text-[#D4AF37]">Methodology</span></h1>
            <p className="text-lg text-white/40 font-light leading-relaxed max-w-2xl mx-auto">
              A streamlined architecture for international automotive acquisition. Precision at every stage, from curation to delivery.
            </p>
          </motion.div>
        </div>
      </section>

      {/* Steps */}
      <section className="py-24 max-w-6xl mx-auto px-6">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-x-16 gap-y-20">
          {steps.map((step, idx) => (
            <motion.div 
              key={step.num}
              initial={{ opacity: 0, y: 20 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true }}
              transition={{ duration: 0.5, delay: idx * 0.1 }}
              className="flex gap-8 group"
            >
              <div className="flex-shrink-0 relative">
                <span className="text-6xl font-light text-white/5 transition-colors group-hover:text-white/10">{step.num}</span>
                <div className="absolute top-8 left-6 w-12 h-12 bg-[#111] border border-[#D4AF37]/20 rounded-sm flex items-center justify-center text-[#D4AF37]">
                  <step.icon className="w-5 h-5" />
                </div>
              </div>
              <div className="pt-2">
                <h3 className="text-2xl font-serif italic text-white mb-4">{step.title}</h3>
                <p className="text-white/40 font-light text-sm leading-relaxed">{step.desc}</p>
              </div>
            </motion.div>
          ))}
        </div>
      </section>

      {/* CTA */}
      <section className="py-24 bg-[#050505] border-t border-white/5 text-center">
        <div className="max-w-2xl mx-auto px-6">
          <h2 className="text-3xl font-light tracking-tighter text-white mb-8">Ready to acquire?</h2>
          <Link to="/search" className="inline-flex items-center bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-10 py-5 rounded-sm transition-colors">
            Explore Inventory <ArrowRight className="w-4 h-4 ml-3" />
          </Link>
        </div>
      </section>
    </div>
  );
}
