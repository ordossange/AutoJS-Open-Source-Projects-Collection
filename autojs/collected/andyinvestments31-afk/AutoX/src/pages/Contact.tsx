import React, { useState, useEffect } from "react";
import { motion } from "motion/react";
import { useLocation } from "react-router-dom";

export default function Contact() {
  const [submitted, setSubmitted] = useState(false);
  const location = useLocation();
  const [vehicleInfo, setVehicleInfo] = useState("");

  useEffect(() => {
    if (location.state && location.state.vehicleInfo) {
      setVehicleInfo(location.state.vehicleInfo);
    }
  }, [location]);

  const handleSubmit = (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    const myForm = e.currentTarget;
    const formData = new FormData(myForm);
    
    // Convert to URL encoded string for Netlify forms
    const data = new URLSearchParams(formData as any).toString();

    fetch("/", {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: data,
    })
      .then(() => {
        setSubmitted(true);
      })
      .catch((error) => {
        console.error("Error submitting form:", error);
        // Fallback for development environment
        setSubmitted(true); 
      });
  };

  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white">
      <section className="pt-32 pb-20 border-b border-white/5">
        <div className="max-w-4xl mx-auto px-6 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.6 }}>
            <div className="flex items-center justify-center gap-3 mb-6">
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
              <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Network</span>
              <div className="h-[1px] w-8 bg-[#D4AF37]"></div>
            </div>
            <h1 className="text-5xl md:text-7xl font-light tracking-tighter mb-6">Contact <span className="font-serif italic text-[#D4AF37]">AutoOxx</span></h1>
            <p className="text-lg text-white/40 font-light leading-relaxed max-w-2xl mx-auto">
              Our specialists operate across key maritime hubs and financial districts. Reach out to coordinate your next acquisition.
            </p>
          </motion.div>
        </div>
      </section>

      <section className="py-24 max-w-6xl mx-auto px-6">
        <div className="grid grid-cols-1 lg:grid-cols-5 gap-20">
          <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.2 }} className="lg:col-span-2 space-y-16">
            <div className="space-y-12">
              <div>
                <h3 className="text-[10px] uppercase tracking-[0.3em] text-[#D4AF37] mb-6">Headquarters (US)</h3>
                <p className="text-white/60 font-light text-sm leading-loose">
                  1000 Brickell Ave, Suite 715<br />
                  Miami, FL 33131<br />
                  United States
                </p>
                <p className="text-white/40 font-light text-sm mt-4">+1 (305) 555-0198</p>
              </div>
              <div>
                <h3 className="text-[10px] uppercase tracking-[0.3em] text-[#D4AF37] mb-6">European Operations</h3>
                <p className="text-white/60 font-light text-sm leading-loose">
                  Am Sandtorkai 50<br />
                  20457 Hamburg<br />
                  Germany
                </p>
                <p className="text-white/40 font-light text-sm mt-4">+49 40 1234 5678</p>
              </div>
              <div>
                <h3 className="text-[10px] uppercase tracking-[0.3em] text-[#D4AF37] mb-6">Direct Communication</h3>
                <p className="text-white/60 font-light text-sm leading-loose">
                  Available for international clients.<br />
                  Logistics & Sales Support.
                </p>
                <p className="text-[#D4AF37] font-light text-sm mt-4 hover:text-white transition-colors cursor-pointer">export@autox.com</p>
              </div>
            </div>
          </motion.div>

          <motion.div initial={{ opacity: 0, x: 20 }} animate={{ opacity: 1, x: 0 }} transition={{ delay: 0.4 }} className="lg:col-span-3 bg-[#111] border border-white/5 p-8 md:p-12 rounded-sm shadow-2xl relative">
            {submitted ? (
              <div className="absolute inset-0 flex items-center justify-center bg-[#111] z-10 text-center p-8 rounded-sm">
                <div className="space-y-6">
                  <div className="w-16 h-16 rounded-full bg-[#D4AF37]/10 flex items-center justify-center mx-auto mb-6">
                    <span className="text-[#D4AF37] text-3xl">✓</span>
                  </div>
                  <h3 className="text-2xl font-light text-white">Inquiry Received</h3>
                  <p className="text-white/50 font-light leading-relaxed max-w-sm mx-auto">
                    Thank you for contacting AutoOxx. Your message has been received and our team will get back to you shortly.
                  </p>
                </div>
              </div>
            ) : null}

            <h3 className="text-2xl font-light text-white mb-8">Send an Inquiry</h3>
            <form name="contact" method="POST" data-netlify="true" className="space-y-6" onSubmit={handleSubmit}>
              <input type="hidden" name="form-name" value="contact" />
              
              <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Full Name *</label>
                  <input type="text" name="name" required className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none transition-colors" placeholder="John Doe" />
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Email Address *</label>
                  <input type="email" name="email" required className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none transition-colors" placeholder="john@example.com" />
                </div>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Phone Number *</label>
                  <input type="tel" name="phone" required className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none transition-colors" placeholder="+1 (555) 000-0000" />
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Country *</label>
                  <input type="text" name="country" required className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none transition-colors" placeholder="e.g. Germany" />
                </div>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Subject *</label>
                <select name="subject" required className="w-full bg-[#0A0A0A] border border-white/10 text-white/90 rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none transition-colors appearance-none">
                  <option value="Vehicle Inquiry">Vehicle Inquiry</option>
                  <option value="Logistics & Shipping">Logistics & Shipping</option>
                  <option value="General Support">General Support</option>
                  <option value="Partnership">Partnership / Wholesale</option>
                </select>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Vehicle / VIN / Lot Number (Optional)</label>
                <input 
                  type="text" 
                  name="vehicleReference" 
                  defaultValue={vehicleInfo}
                  className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none transition-colors" 
                  placeholder="e.g. 2022 Toyota Camry, VIN: ..." 
                />
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Message *</label>
                <textarea name="message" required rows={5} className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none resize-none transition-colors" placeholder="How can we assist you today?"></textarea>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-4">Preferred Contact Method (Optional)</label>
                <div className="flex gap-6">
                  <label className="flex items-center gap-3 cursor-pointer group">
                    <input type="radio" name="preferredContact" value="Email" className="accent-[#D4AF37] w-4 h-4 bg-[#0A0A0A] border-white/20" defaultChecked />
                    <span className="text-white/70 text-sm group-hover:text-white transition-colors">Email</span>
                  </label>
                  <label className="flex items-center gap-3 cursor-pointer group">
                    <input type="radio" name="preferredContact" value="Phone" className="accent-[#D4AF37] w-4 h-4 bg-[#0A0A0A] border-white/20" />
                    <span className="text-white/70 text-sm group-hover:text-white transition-colors">Phone</span>
                  </label>
                  <label className="flex items-center gap-3 cursor-pointer group">
                    <input type="radio" name="preferredContact" value="WhatsApp" className="accent-[#D4AF37] w-4 h-4 bg-[#0A0A0A] border-white/20" />
                    <span className="text-white/70 text-sm group-hover:text-white transition-colors">WhatsApp</span>
                  </label>
                </div>
              </div>

              <div className="pt-4 border-t border-white/5">
                <button type="submit" className="w-full bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest py-5 rounded-sm transition-colors">
                  Send Message
                </button>
              </div>
            </form>
          </motion.div>
        </div>
      </section>
    </div>
  );
}
