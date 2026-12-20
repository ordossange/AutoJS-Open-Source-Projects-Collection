import { motion } from "motion/react";
import { TrendingUp, ArrowUpRight, ArrowDownRight, Activity } from "lucide-react";

export default function MarketData() {
  const currencies = [
    { pair: "USD / EUR", value: "0.9245", change: "+0.12%", up: true },
    { pair: "USD / GBP", value: "0.7891", change: "-0.05%", up: false },
    { pair: "USD / AED", value: "3.6725", change: "0.00%", up: true },
    { pair: "USD / NGN", value: "1542.50", change: "+1.20%", up: true },
    { pair: "USD / JPY", value: "150.32", change: "-0.45%", up: false },
    { pair: "USD / CAD", value: "1.3540", change: "+0.08%", up: true },
  ];

  const indices = [
    { name: "Wholesale Value Index", value: "192.4", change: "+1.2%", trend: [40, 45, 42, 50, 55, 60] },
    { name: "Global Freight Index", value: "2,450", change: "-4.5%", trend: [80, 75, 70, 65, 60, 50] },
    { name: "Salvage Recovery Rate", value: "68.2%", change: "+0.8%", trend: [20, 25, 30, 28, 35, 40] },
    { name: "Average Days to Export", value: "18.4", change: "-2.1%", trend: [50, 48, 45, 42, 40, 38] },
  ];

  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white pb-32">
      <section className="pt-32 pb-16 border-b border-white/5 relative overflow-hidden">
        <div className="max-w-7xl mx-auto px-6 relative z-10">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.8 }}>
            <div className="flex items-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Intelligence</span>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">
              Market <span className="font-serif italic text-[#D4AF37]">Data & Indices</span>
            </h1>
            <p className="text-lg text-white/40 font-light leading-relaxed max-w-2xl">
              Live economic indicators, currency exchange rates, and global automotive wholesale indices to inform your acquisition strategy.
            </p>
          </motion.div>
        </div>
      </section>

      <section className="max-w-7xl mx-auto px-6 py-16">
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          
          {/* Forex Grid */}
          <div className="lg:col-span-1 space-y-6">
            <h3 className="text-[10px] uppercase tracking-[0.3em] text-[#D4AF37] mb-8 border-b border-white/5 pb-4">Live Foreign Exchange</h3>
            <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-1 gap-4">
              {currencies.map((curr, idx) => (
                <motion.div 
                  key={idx}
                  initial={{ opacity: 0, x: -20 }} animate={{ opacity: 1, x: 0 }} transition={{ delay: idx * 0.1 }}
                  className="bg-[#111] border border-white/5 p-5 rounded-sm flex justify-between items-center hover:bg-white/5 transition-colors"
                >
                  <div className="text-xs font-mono text-white/50">{curr.pair}</div>
                  <div className="flex items-center gap-4">
                    <span className="text-lg font-light tracking-wider text-white">{curr.value}</span>
                    <span className={`text-[10px] font-bold flex items-center ${curr.up ? 'text-green-400' : 'text-red-400'}`}>
                      {curr.up ? <ArrowUpRight className="w-3 h-3 mr-1" /> : <ArrowDownRight className="w-3 h-3 mr-1" />}
                      {curr.change}
                    </span>
                  </div>
                </motion.div>
              ))}
            </div>
          </div>

          {/* Core Indices */}
          <div className="lg:col-span-2 space-y-6">
            <h3 className="text-[10px] uppercase tracking-[0.3em] text-[#D4AF37] mb-8 border-b border-white/5 pb-4">Automotive Export Indices</h3>
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {indices.map((index, idx) => (
                <motion.div 
                  key={idx}
                  initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ delay: 0.2 + (idx * 0.1) }}
                  className="bg-[#111] border border-white/5 p-8 rounded-sm relative overflow-hidden group"
                >
                  <Activity className="absolute top-8 right-8 w-16 h-16 text-white/5 group-hover:text-[#D4AF37]/10 transition-colors" />
                  <h4 className="text-[10px] uppercase tracking-[0.2em] text-white/50 mb-2">{index.name}</h4>
                  <div className="flex items-end gap-4 mb-8">
                    <span className="text-5xl font-light text-white tracking-tighter">{index.value}</span>
                    <span className={`text-xs font-bold mb-2 flex items-center ${index.change.startsWith('+') ? 'text-green-400' : 'text-red-400'}`}>
                      {index.change}
                    </span>
                  </div>
                  
                  {/* CSS Sparkline Representation */}
                  <div className="h-10 w-full flex items-end gap-1">
                    {index.trend.map((val, i) => (
                      <motion.div 
                        key={i} 
                        initial={{ height: 0 }} animate={{ height: `${val}%` }} transition={{ duration: 1, delay: 0.5 + (i * 0.1) }}
                        className="flex-1 bg-[#D4AF37]/20 rounded-t-sm"
                      ></motion.div>
                    ))}
                  </div>
                </motion.div>
              ))}
            </div>

            {/* Live Data Ticker Plugin Placeholder */}
            <motion.div 
              initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.8 }}
              className="bg-[#050505] border border-white/10 p-8 rounded-sm mt-8"
            >
              <div className="flex items-center justify-between mb-6">
                <h4 className="text-[10px] uppercase tracking-widest text-[#D4AF37]">Live Port Congestion Plugin</h4>
                <div className="flex items-center gap-2">
                  <div className="w-2 h-2 rounded-full bg-green-500 animate-pulse"></div>
                  <span className="text-[9px] uppercase tracking-widest text-white/30">System Online</span>
                </div>
              </div>
              <div className="space-y-4">
                <div className="flex justify-between items-center text-sm border-b border-white/5 pb-2">
                  <span className="text-white/60 font-light">Port of Miami (USMIA)</span>
                  <span className="text-green-400 font-mono text-xs">Normal (24h)</span>
                </div>
                <div className="flex justify-between items-center text-sm border-b border-white/5 pb-2">
                  <span className="text-white/60 font-light">Port of New York (USNYC)</span>
                  <span className="text-amber-400 font-mono text-xs">Delayed (72h)</span>
                </div>
                <div className="flex justify-between items-center text-sm border-b border-white/5 pb-2">
                  <span className="text-white/60 font-light">Jebel Ali (AEJEA)</span>
                  <span className="text-green-400 font-mono text-xs">Normal (12h)</span>
                </div>
                <div className="flex justify-between items-center text-sm">
                  <span className="text-white/60 font-light">Bremerhaven (DEBRV)</span>
                  <span className="text-green-400 font-mono text-xs">Normal (24h)</span>
                </div>
              </div>
            </motion.div>
          </div>

        </div>
      </section>
    </div>
  );
}
