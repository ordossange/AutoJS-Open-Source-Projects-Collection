import { useState, useEffect, useRef } from 'react';
import { motion, useInView } from 'framer-motion';
import { SectionWrapper } from '@/components/ui/section';

const stats = [
  { value: 100, suffix: '+', label: 'Businesses Automated' },
  { value: 500, suffix: 'K+', label: 'Leads Generated' },
  { value: 10, suffix: 'M+', prefix: '$', label: 'Revenue Driven' },
  { value: 98, suffix: '%', label: 'Client Retention' },
];

function AnimatedCounter({ value, prefix = '', suffix = '', duration = 2 }) {
  const [count, setCount] = useState(0);
  const ref = useRef(null);
  const isInView = useInView(ref, { once: true, margin: '-50px' });

  useEffect(() => {
    if (!isInView) return;
    let start = 0;
    const end = value;
    const increment = end / (duration * 60);
    const timer = setInterval(() => {
      start += increment;
      if (start >= end) {
        setCount(end);
        clearInterval(timer);
      } else {
        setCount(Math.floor(start));
      }
    }, 1000 / 60);
    return () => clearInterval(timer);
  }, [isInView, value, duration]);

  return (
    <span ref={ref} className="font-display text-4xl sm:text-5xl font-black bg-gradient-to-r from-primary via-accent to-cyan bg-clip-text text-transparent leading-none mb-2">
      {prefix}{count}{suffix}
    </span>
  );
}

export default function Stats() {
  return (
    <SectionWrapper id="results" className="overflow-hidden">
      <div className="absolute inset-0 bg-gradient-to-r from-primary/5 to-accent/5" />
      <div className="max-w-7xl mx-auto px-4 md:px-6 relative z-10">
        <motion.div
          className="grid grid-cols-2 lg:grid-cols-4 gap-6"
          initial={{ opacity: 0, y: 30 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true }}
          transition={{ duration: 0.6 }}
        >
          {stats.map((stat, i) => (
            <div
              key={i}
              className="flex flex-col items-center text-center p-8 rounded-xl bg-card/60 border border-border backdrop-blur-xl"
            >
              <AnimatedCounter value={stat.value} prefix={stat.prefix} suffix={stat.suffix} />
              <span className="text-xs font-medium uppercase tracking-wider text-muted-foreground">{stat.label}</span>
            </div>
          ))}
        </motion.div>
      </div>
    </SectionWrapper>
  );
}
