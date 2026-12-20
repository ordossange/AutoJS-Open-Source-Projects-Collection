import { motion } from "motion/react";
import { Link } from "react-router-dom";

export default function Financing() {
  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white">
      <section className="pt-32 pb-20 border-b border-white/5">
        <div className="max-w-4xl mx-auto px-6 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.6 }}>
            <div className="flex items-center justify-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Capital</span>
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">Financing <span className="font-serif italic text-[#D4AF37]">& Capital</span></h1>
            <p className="text-lg text-white/40 font-light leading-relaxed max-w-2xl mx-auto">
              Strategic funding options for high-volume dealers and individual acquisitions. We partner with global financial institutions to provide seamless liquidity.
            </p>
          </motion.div>
        </div>
      </section>

      <section className="py-24 max-w-5xl mx-auto px-6">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-16">
          <motion.div initial={{ opacity: 0, x: -20 }} animate={{ opacity: 1, x: 0 }} transition={{ duration: 0.6, delay: 0.2 }} className="space-y-12">
            <div>
              <h3 className="text-2xl font-serif italic text-white mb-4">Floor Plan Financing</h3>
              <p className="text-white/40 font-light text-sm leading-relaxed">Designed exclusively for licensed dealerships, our floor plan integrations allow you to leverage your existing credit lines with major financial institutions directly within our platform, maintaining operational liquidity.</p>
            </div>
            <div>
              <h3 className="text-2xl font-serif italic text-white mb-4">International Letters of Credit</h3>
              <p className="text-white/40 font-light text-sm leading-relaxed">For overseas acquisitions exceeding $100,000 USD, we facilitate secure transactions via irrevocable letters of credit, providing security for both the origin and destination parties.</p>
            </div>
            <div className="p-8 bg-[#111] border border-white/5 rounded-sm">
              <h4 className="text-[10px] uppercase tracking-widest text-[#D4AF37] mb-4">Current Partners</h4>
              <div className="flex flex-wrap gap-4 text-white/30 text-sm font-serif italic">
                <span>NextGear Capital</span> • <span>AFC</span> • <span>Kinetic Finance</span> • <span>Global Capital Partners</span>
              </div>
            </div>
          </motion.div>

          <motion.div initial={{ opacity: 0, x: 20 }} animate={{ opacity: 1, x: 0 }} transition={{ duration: 0.6, delay: 0.3 }} className="bg-[#111] border border-white/5 p-10 rounded-sm">
            <h3 className="text-xl font-light text-white mb-8">Request Capital Review</h3>
            <form className="space-y-6" onSubmit={e => e.preventDefault()}>
              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Entity Name</label>
                <input type="text" className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none" placeholder="Dealership or Business Name" />
              </div>
              <div className="grid grid-cols-2 gap-6">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Contact Email</label>
                  <input type="email" className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none" />
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Phone</label>
                  <input type="tel" className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none" />
                </div>
              </div>
              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Estimated Monthly Volume (USD)</label>
                <select className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none">
                  <option>&lt; $50,000</option>
                  <option>$50,000 - $250,000</option>
                  <option>$250,000 - $1M</option>
                  <option>&gt; $1M</option>
                </select>
              </div>
              <button type="submit" className="w-full bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest py-5 rounded-sm transition-colors mt-4">
                Submit Inquiry
              </button>
            </form>
          </motion.div>
        </div>
      </section>
    </div>
  );
}
