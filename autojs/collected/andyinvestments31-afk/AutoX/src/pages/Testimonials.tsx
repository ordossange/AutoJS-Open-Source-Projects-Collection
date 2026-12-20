import { motion } from "motion/react";
import { Star, Quote } from "lucide-react";

export default function Testimonials() {
  const reviews = [
    { name: "Ahmed Al-Fayed", company: "Gulf Auto Brokers", location: "Dubai, UAE", rating: 5, text: "Flawless execution from Miami to Jebel Ali. The logistics pipeline is completely transparent, and the vehicle quality consistently matches their detailed condition reports." },
    { name: "Marcus Thorne", company: "Thorne Logistics", location: "London, UK", rating: 5, text: "AUTOX reduced our procurement overhead by 40%. The API integration for automated bidding is unparalleled in the wholesale export space." },
    { name: "Elena Rostova", company: "AutoExport EU", location: "Hamburg, Germany", rating: 5, text: "The only platform we trust for high-volume salvage acquisitions. Their customs documentation is always pristine, avoiding costly port delays." },
    { name: "David Chen", company: "Pacific Imports", location: "Sydney, Australia", rating: 5, text: "Incredible user interface. The real-time bidding latency is practically non-existent, giving us a true competitive edge on the auction floor." },
    { name: "Samuel Okafor", company: "West African Motors", location: "Lagos, Nigeria", rating: 4, text: "Excellent RO-RO shipping rates. The dashboard makes tracking multiple assets across the Atlantic incredibly straightforward." },
    { name: "Maria Gonzalez", company: "LatAm Auto Group", location: "Bogotá, Colombia", rating: 5, text: "The floor plan financing integration allowed us to scale our inventory by 300% in one quarter. A highly professional operation." },
    { name: "Hiroshi Tanaka", company: "Tanaka Wholesale", location: "Tokyo, Japan", rating: 5, text: "Precision and reliability. The 'Buy Now' protocol operates flawlessly, and the asset verification process gives us complete peace of mind." },
    { name: "Jean-Luc Dubois", company: "L'Auto Royale", location: "Paris, France", rating: 5, text: "An elegant solution to a historically chaotic industry. AUTOX has refined international vehicle acquisition into an exact science." },
    { name: "Oleg Ivanov", company: "Eurasian Motors", location: "Tbilisi, Georgia", rating: 5, text: "Their shipping calculator is accurate down to the dollar. No hidden fees, no surprises. What you calculate is exactly what you remit." },
    { name: "Sarah Jenkins", company: "Independent Dealer", location: "Toronto, Canada", rating: 5, text: "As an independent dealer, the ability to tap directly into US wholesale markets without broker fees has completely transformed my business model." },
    { name: "Carlos Mendoza", company: "Mendoza Fleet Solutions", location: "Mexico City, Mexico", rating: 4, text: "Solid platform. The multi-vehicle purchase workflows and consolidated invoicing save my accounting team hours every week." },
    { name: "Arthur Shelby", company: "Shelby Company Imports", location: "Birmingham, UK", rating: 5, text: "Top-tier inventory selection. The filtering system allows us to isolate exact makes and conditions instantly during fast-paced auction hours." },
    { name: "Faisal Al-Saud", company: "Desert Auto House", location: "Riyadh, Saudi Arabia", rating: 5, text: "The dedicated account management for high-volume buyers is exceptional. They handle the complex logistics so we can focus on sales." },
    { name: "Viktor Krum", company: "Balkan Auto", location: "Sofia, Bulgaria", rating: 5, text: "Their handling of Salvage Titles and export documentation is the best in the industry. Highly recommended for rebuilders." },
    { name: "Emma Wright", company: "Global Fleet Partners", location: "Auckland, New Zealand", rating: 5, text: "The elegant dark mode interface isn't just aesthetic—it drastically reduces eye strain during 12-hour auction monitoring sessions." }
  ];

  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white pb-32">
      <section className="pt-32 pb-20 border-b border-white/5 relative overflow-hidden">
        <div className="absolute inset-0 z-0 opacity-20 mix-blend-luminosity">
          <img src="https://images.unsplash.com/photo-1555529733-0e670560f8e1?ixlib=rb-4.0.3&auto=format&fit=crop&w=2000&q=80" alt="Architecture" className="w-full h-full object-cover" />
          <div className="absolute inset-0 bg-gradient-to-t from-[#0A0A0A] via-[#0A0A0A]/80 to-transparent"></div>
        </div>
        
        <div className="max-w-4xl mx-auto px-6 relative z-10 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.8 }}>
            <div className="flex items-center justify-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Global Reputation</span>
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">
              Client <span className="font-serif italic text-[#D4AF37]">Advisory</span>
            </h1>
            <p className="text-lg text-white/40 font-light leading-relaxed max-w-2xl mx-auto">
              Testimonials and performance reviews from our verified international network of automotive brokers, dealerships, and logistics partners.
            </p>
          </motion.div>
        </div>
      </section>

      <section className="max-w-7xl mx-auto px-6 py-24">
        <div className="columns-1 md:columns-2 lg:columns-3 gap-8 space-y-8">
          {reviews.map((review, idx) => (
            <motion.div 
              key={idx}
              initial={{ opacity: 0, y: 20 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true, margin: "-50px" }}
              transition={{ duration: 0.5, delay: (idx % 3) * 0.1 }}
              className="break-inside-avoid bg-[#111] border border-white/5 rounded-sm p-8 hover:border-white/20 transition-colors group relative overflow-hidden"
            >
              <Quote className="absolute top-6 right-6 w-12 h-12 text-white/5 group-hover:text-white/10 transition-colors" />
              <div className="flex mb-6">
                {[...Array(review.rating)].map((_, i) => (
                  <Star key={i} className="w-3 h-3 text-[#D4AF37] fill-[#D4AF37] mr-1" />
                ))}
              </div>
              <p className="text-white/70 font-light text-sm leading-loose mb-8 relative z-10">
                "{review.text}"
              </p>
              <div className="border-t border-white/5 pt-6 relative z-10">
                <div className="font-serif italic text-white text-lg">{review.name}</div>
                <div className="text-[#D4AF37] text-[9px] uppercase tracking-widest mt-1">{review.company}</div>
                <div className="text-white/30 text-[9px] uppercase tracking-widest mt-1">{review.location}</div>
              </div>
            </motion.div>
          ))}
        </div>
      </section>
    </div>
  );
}
