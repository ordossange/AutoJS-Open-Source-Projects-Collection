import { motion } from 'framer-motion';
import { ArrowRight, PlayCircle, ShieldCheck, Clock, BarChart3 } from 'lucide-react';
import { Button } from '@/components/ui/button';

const trustBadges = [
  { icon: ShieldCheck, text: 'No Long-Term Contracts' },
  { icon: Clock, text: 'Setup in 7 Days' },
  { icon: BarChart3, text: 'ROI Guaranteed' },
];

export default function Hero() {
  return (
    <section className="relative min-h-screen flex items-center pt-28 pb-16 lg:pt-24 lg:pb-20 overflow-hidden" id="hero">
      {/* Background Effects */}
      <div className="absolute inset-0 bg-gradient-to-br from-[#0F172A] via-[#1E1B4B] to-[#0F172A]" />
      <div className="absolute top-[-200px] left-[-200px] w-[800px] h-[800px] rounded-full bg-[radial-gradient(circle,rgba(37,99,235,0.3)_0%,transparent_70%)] blur-[100px] opacity-40 animate-float" />
      <div className="absolute bottom-[-100px] right-[-100px] w-[600px] h-[600px] rounded-full bg-[radial-gradient(circle,rgba(124,58,237,0.25)_0%,transparent_70%)] blur-[100px] opacity-40 animate-float-reverse" />
      <div className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[400px] h-[400px] rounded-full bg-[radial-gradient(circle,rgba(6,182,212,0.2)_0%,transparent_70%)] blur-[100px] opacity-40 animate-float-slow" />
      <div className="absolute inset-0 bg-[linear-gradient(rgba(148,163,184,0.03)_1px,transparent_1px),linear-gradient(90deg,rgba(148,163,184,0.03)_1px,transparent_1px)] bg-[size:60px_60px]" />

      <div className="relative z-10 w-full max-w-7xl mx-auto px-4 md:px-6 grid lg:grid-cols-2 gap-12 lg:gap-16 items-center">
        {/* Content */}
        <motion.div
          className="flex flex-col lg:items-start items-center lg:text-left text-center"
          initial={{ opacity: 0, y: 40 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.8, ease: [0.22, 1, 0.36, 1] }}
        >
          {/* Badge */}
          <motion.div
            className="inline-flex items-center gap-2 text-sm font-medium text-muted-foreground mb-6 px-3 py-1 bg-primary/8 border border-primary/15 rounded-full"
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            transition={{ delay: 0.2 }}
          >
            <span className="w-2 h-2 rounded-full bg-green-500 animate-pulse-dot" />
            Trusted by 100+ Businesses Across the USA
          </motion.div>

          {/* Headline */}
          <h1 className="font-display text-4xl sm:text-5xl lg:text-6xl xl:text-7xl font-bold tracking-tight leading-[1.1] mb-6">
            AI-Powered Growth
            <br />
            <span className="bg-gradient-to-r from-primary via-accent to-cyan bg-clip-text text-transparent">
              Systems That Scale
            </span>
            <br />
            Your Business
          </h1>

          {/* Subtitle */}
          <p className="text-base md:text-lg text-muted-foreground leading-relaxed mb-8 max-w-xl">
            We build intelligent automation, CRM systems, and lead generation machines
            that put your business growth on autopilot — so you can focus on what matters.
          </p>

          {/* CTAs */}
          <div className="flex flex-col sm:flex-row gap-3 w-full sm:w-auto mb-8">
            <a href="#cta" id="hero-cta-primary">
              <Button size="lg" className="w-full sm:w-auto">
                Book a Free Strategy Call
                <ArrowRight className="w-4 h-4" />
              </Button>
            </a>
            <a href="#how-it-works" id="hero-cta-secondary">
              <Button variant="secondary" size="lg" className="w-full sm:w-auto">
                <PlayCircle className="w-4 h-4" />
                See How It Works
              </Button>
            </a>
          </div>

          {/* Trust Badges */}
          <div className="flex flex-col sm:flex-row gap-4 sm:gap-6">
            {trustBadges.map((badge, i) => (
              <motion.div
                key={i}
                className="flex items-center gap-2 text-sm text-muted-foreground"
                initial={{ opacity: 0, y: 20 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ delay: 0.6 + i * 0.1 }}
              >
                <badge.icon className="w-4 h-4 text-cyan" />
                <span>{badge.text}</span>
              </motion.div>
            ))}
          </div>
        </motion.div>

        {/* Dashboard Visual */}
        <motion.div
          className="relative"
          initial={{ opacity: 0, y: 60, scale: 0.9 }}
          animate={{ opacity: 1, y: 0, scale: 1 }}
          transition={{ duration: 1, delay: 0.3, ease: [0.22, 1, 0.36, 1] }}
        >
          <div className="rounded-2xl border border-border bg-card/60 backdrop-blur-xl overflow-hidden">
            {/* Header */}
            <div className="flex items-center gap-3 px-4 py-3 border-b border-border/50 bg-black/20">
              <div className="flex gap-1.5">
                <span className="w-2.5 h-2.5 rounded-full bg-red-500" />
                <span className="w-2.5 h-2.5 rounded-full bg-amber-500" />
                <span className="w-2.5 h-2.5 rounded-full bg-green-500" />
              </div>
              <span className="text-xs text-muted-foreground font-medium">AutoXinity Dashboard</span>
            </div>
            {/* Body */}
            <div className="p-5 grid grid-cols-3 gap-3">
              {[
                { label: 'Leads This Month', value: '1,247', change: '+34% ↑' },
                { label: 'Appointments Booked', value: '386', change: '+28% ↑' },
                { label: 'Revenue Generated', value: '$142K', change: '+52% ↑' },
              ].map((stat, i) => (
                <div key={i} className="flex flex-col gap-1 p-3 bg-white/2 border border-border/50 rounded-lg">
                  <span className="text-xs text-muted-foreground font-medium">{stat.label}</span>
                  <span className="font-display text-lg sm:text-2xl font-extrabold bg-gradient-to-r from-primary via-accent to-cyan bg-clip-text text-transparent">
                    {stat.value}
                  </span>
                  <span className="text-xs text-green-400 font-semibold">{stat.change}</span>
                </div>
              ))}
              {/* Chart */}
              <div className="col-span-3 p-3 bg-white/2 border border-border/50 rounded-lg h-28">
                <div className="flex items-end gap-1.5 h-full">
                  {[40, 65, 45, 80, 55, 90, 70, 95, 60, 85, 75, 100].map((h, i) => (
                    <motion.div
                      key={i}
                      className="flex-1 bg-gradient-to-t from-primary to-accent rounded-t opacity-80 even:opacity-60"
                      style={{ height: `${h}%` }}
                      initial={{ scaleY: 0 }}
                      animate={{ scaleY: 1 }}
                      transition={{ delay: 0.8 + i * 0.05, duration: 0.5 }}
                    />
                  ))}
                </div>
              </div>
            </div>
          </div>
          {/* Glow */}
          <div className="absolute inset-0 bg-[radial-gradient(circle_at_center,rgba(37,99,235,0.1)_0%,transparent_60%)] pointer-events-none -z-10" />
        </motion.div>
      </div>
    </section>
  );
}
