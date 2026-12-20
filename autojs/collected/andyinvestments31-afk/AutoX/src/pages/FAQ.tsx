import { useState } from "react";
import { motion } from "motion/react";
import { ChevronDown } from "lucide-react";
import { cn } from "../lib/utils";

export default function FAQ() {
  const [openIdx, setOpenIdx] = useState<number | null>(0);

  const faqs = [
    {
      q: "What is required to participate in live auctions?",
      a: "To bid on inventory, you must complete the identity verification process and maintain a minimum deposit of $1,000 USD. Your purchasing power is 10x your standing deposit."
    },
    {
      q: "How are ocean freight costs calculated?",
      a: "Ocean freight is determined by the vehicle dimensions (CBM), departure port, destination port, and the chosen transport method (RO-RO vs. Container). Our logistics calculator provides precise estimates."
    },
    {
      q: "Do you assist with customs clearance at the destination?",
      a: "We manage all export documentation from the origin country. Import customs clearance, duties, and local taxes at the destination port are the responsibility of the buyer or their designated local broker."
    },
    {
      q: "What forms of payment are accepted?",
      a: "We strictly accept international wire transfers (SWIFT) and approved floor plan financing from our registered institutional partners. Credit cards are only accepted for initial deposits."
    },
    {
      q: "Can I inspect the vehicles before bidding?",
      a: "As a wholesale export platform, all inventory is sold 'As-Is'. We provide extensive high-resolution imagery and detailed condition reports. Third-party independent inspections can be arranged at the buyer's expense prior to auction close."
    }
  ];

  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white">
      <section className="pt-32 pb-20 border-b border-white/5">
        <div className="max-w-4xl mx-auto px-6 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.6 }}>
            <div className="flex items-center justify-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Knowledge Base</span>
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">Frequently Asked <span className="font-serif italic text-[#D4AF37]">Questions</span></h1>
          </motion.div>
        </div>
      </section>

      <section className="py-24 max-w-4xl mx-auto px-6">
        <div className="space-y-4">
          {faqs.map((faq, idx) => (
            <motion.div 
              key={idx}
              initial={{ opacity: 0, y: 10 }}
              animate={{ opacity: 1, y: 0 }}
              transition={{ delay: idx * 0.1 }}
              className="bg-[#111] border border-white/5 rounded-sm overflow-hidden"
            >
              <button 
                onClick={() => setOpenIdx(openIdx === idx ? null : idx)}
                className="w-full px-8 py-6 flex items-center justify-between text-left focus:outline-none"
              >
                <span className="font-serif italic text-lg pr-8">{faq.q}</span>
                <ChevronDown className={cn("w-5 h-5 text-[#D4AF37] transition-transform duration-300 flex-shrink-0", openIdx === idx ? "rotate-180" : "")} />
              </button>
              <div 
                className={cn(
                  "overflow-hidden transition-all duration-300 ease-in-out",
                  openIdx === idx ? "max-h-96 opacity-100" : "max-h-0 opacity-0"
                )}
              >
                <div className="px-8 pb-8 text-white/40 font-light text-sm leading-relaxed border-t border-white/5 pt-6 mx-8">
                  {faq.a}
                </div>
              </div>
            </motion.div>
          ))}
        </div>
      </section>
    </div>
  );
}
