import { useState } from 'react';
import { motion } from 'framer-motion';
import { CalendarCheck, Loader2, CheckCircle2 } from 'lucide-react';
import { SectionWrapper } from '@/components/ui/section';
import { Button } from '@/components/ui/button';

export default function CTA() {
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    phone: '',
    industry: '',
    service: ''
  });
  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState(false);
  const [error, setError] = useState('');

  const handleChange = (e) => {
    setFormData(prev => ({ ...prev, [e.target.name]: e.target.value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');

    try {
      const res = await fetch('http://localhost:5000/api/leads', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData),
      });

      const data = await res.json();

      if (res.ok) {
        setSuccess(true);
        setFormData({ name: '', email: '', phone: '', industry: '', service: '' });
      } else {
        setError(data.error || 'Something went wrong. Please try again.');
      }
    } catch (err) {
      setError('Failed to connect to the server. Please ensure the backend is running.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <SectionWrapper id="cta" className="overflow-hidden">
      {/* Orbs */}
      <div className="absolute top-[-200px] left-[-100px] w-[600px] h-[600px] rounded-full bg-[radial-gradient(circle,rgba(37,99,235,0.2)_0%,transparent_70%)] blur-[120px]" />
      <div className="absolute bottom-[-200px] right-[-100px] w-[500px] h-[500px] rounded-full bg-[radial-gradient(circle,rgba(124,58,237,0.15)_0%,transparent_70%)] blur-[120px]" />
      <div className="absolute inset-0 bg-[linear-gradient(rgba(148,163,184,0.03)_1px,transparent_1px),linear-gradient(90deg,rgba(148,163,184,0.03)_1px,transparent_1px)] bg-[size:60px_60px]" />

      <div className="max-w-7xl mx-auto px-4 md:px-6 relative z-10 grid lg:grid-cols-2 gap-12 lg:gap-20 items-center">
        
        {/* Left Side Content */}
        <motion.div
          className="flex flex-col items-center lg:items-start text-center lg:text-left"
          initial={{ opacity: 0, y: 40 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true }}
          transition={{ duration: 0.7, ease: [0.22, 1, 0.36, 1] }}
        >
          <div className="flex items-center justify-center w-16 h-16 rounded-xl bg-gradient-to-r from-primary to-accent text-white mb-6">
            <CalendarCheck className="w-7 h-7" />
          </div>

          <h2 className="font-display text-3xl md:text-4xl lg:text-5xl font-bold tracking-tight mb-5">
            Ready to{' '}
            <span className="bg-gradient-to-r from-primary via-accent to-cyan bg-clip-text text-transparent">
              10x Your Business
            </span>
            ?
          </h2>

          <p className="text-base md:text-lg text-muted-foreground leading-relaxed mb-8 max-w-xl">
            Book a free strategy call with our team. We'll analyze your current setup,
            identify the biggest growth opportunities, and show you exactly how our
            AI-powered systems can transform your business.
          </p>

          <div className="flex items-center gap-2 text-sm font-medium text-amber-400 mb-6">
            <span className="w-2 h-2 rounded-full bg-amber-400 animate-pulse-dot" />
            Limited spots available this month — Only 5 remaining
          </div>

          <div className="flex flex-wrap justify-center lg:justify-start gap-4 md:gap-6 text-sm text-muted-foreground">
            <span>✓ No obligation</span>
            <span>✓ 100% free</span>
            <span>✓ 30-min call</span>
            <span>✓ Custom plan</span>
          </div>
        </motion.div>

        {/* Right Side Form */}
        <motion.div
          className="p-6 md:p-8 bg-card/80 border border-border rounded-2xl backdrop-blur-xl shadow-xl w-full max-w-lg mx-auto"
          initial={{ opacity: 0, scale: 0.95 }}
          whileInView={{ opacity: 1, scale: 1 }}
          viewport={{ once: true }}
          transition={{ duration: 0.7, delay: 0.2, ease: [0.22, 1, 0.36, 1] }}
        >
          {success ? (
            <div className="flex flex-col items-center justify-center text-center py-10">
              <CheckCircle2 className="w-16 h-16 text-green-500 mb-4" />
              <h3 className="font-display text-2xl font-bold mb-2">Request Received!</h3>
              <p className="text-muted-foreground">
                Thank you! We will be in touch shortly to schedule your free strategy call.
              </p>
              <Button className="mt-8" onClick={() => setSuccess(false)}>Book Another</Button>
            </div>
          ) : (
            <form onSubmit={handleSubmit} className="flex flex-col gap-4">
              <h3 className="font-display text-xl font-bold mb-2">Claim Your Spot Now</h3>
              
              {error && (
                <div className="p-3 bg-red-500/10 border border-red-500/20 rounded-lg text-sm text-red-500">
                  {error}
                </div>
              )}
              
              <div className="grid grid-cols-1 gap-4">
                <input
                  type="text"
                  name="name"
                  placeholder="Full Name *"
                  required
                  value={formData.name}
                  onChange={handleChange}
                  className="w-full bg-background border border-border rounded-lg px-4 py-3 text-sm focus:outline-none focus:ring-2 focus:ring-primary/50 transition-colors"
                />
                <input
                  type="email"
                  name="email"
                  placeholder="Work Email *"
                  required
                  value={formData.email}
                  onChange={handleChange}
                  className="w-full bg-background border border-border rounded-lg px-4 py-3 text-sm focus:outline-none focus:ring-2 focus:ring-primary/50 transition-colors"
                />
                <input
                  type="tel"
                  name="phone"
                  placeholder="Phone Number"
                  value={formData.phone}
                  onChange={handleChange}
                  className="w-full bg-background border border-border rounded-lg px-4 py-3 text-sm focus:outline-none focus:ring-2 focus:ring-primary/50 transition-colors"
                />
                
                <div className="grid grid-cols-2 gap-4">
                  <select
                    name="industry"
                    value={formData.industry}
                    onChange={handleChange}
                    className="w-full bg-background border border-border rounded-lg px-4 py-3 text-sm focus:outline-none focus:ring-2 focus:ring-primary/50 transition-colors text-muted-foreground"
                  >
                    <option value="" disabled>Industry</option>
                    <option value="home-services">Home Services</option>
                    <option value="dental">Dental</option>
                    <option value="legal">Legal</option>
                    <option value="agency">Agency</option>
                    <option value="other">Other</option>
                  </select>
                  
                  <select
                    name="service"
                    value={formData.service}
                    onChange={handleChange}
                    className="w-full bg-background border border-border rounded-lg px-4 py-3 text-sm focus:outline-none focus:ring-2 focus:ring-primary/50 transition-colors text-muted-foreground"
                  >
                    <option value="" disabled>Service</option>
                    <option value="ai-automation">AI Automation</option>
                    <option value="ghl-crm">GoHighLevel CRM</option>
                    <option value="lead-generation">Lead Gen</option>
                    <option value="all">Full Package</option>
                  </select>
                </div>
              </div>

              <Button type="submit" size="xl" className="w-full mt-2" disabled={loading}>
                {loading ? (
                  <><Loader2 className="w-5 h-5 animate-spin mr-2" /> Submitting...</>
                ) : (
                  'Book Free Strategy Call'
                )}
              </Button>
              <p className="text-xs text-center text-muted-foreground mt-2">
                Your information is 100% secure and will not be shared.
              </p>
            </form>
          )}
        </motion.div>

      </div>
    </SectionWrapper>
  );
}
