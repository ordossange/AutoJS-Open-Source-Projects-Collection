import { motion } from 'framer-motion';

const logos = [
  { name: 'GoHighLevel', color: '#FF6B35' },
  { name: 'OpenAI', color: '#10A37F' },
  { name: 'Zapier', color: '#FF4A00' },
  { name: 'Make', color: '#6D3BF5' },
  { name: 'Google', color: '#4285F4' },
  { name: 'Meta', color: '#0668E1' },
  { name: 'Twilio', color: '#F22F46' },
  { name: 'Stripe', color: '#635BFF' },
];

function LogoItem({ name, color }) {
  return (
    <div className="flex items-center gap-2 flex-shrink-0 opacity-50 hover:opacity-100 transition-opacity duration-300">
      <span className="w-2.5 h-2.5 rounded-full flex-shrink-0" style={{ background: color }} />
      <span className="font-display text-lg font-bold text-muted-foreground whitespace-nowrap">{name}</span>
    </div>
  );
}

export default function SocialProof() {
  return (
    <section className="py-10 border-t border-b border-border bg-card overflow-hidden">
      <div className="max-w-7xl mx-auto px-4 md:px-6">
        <motion.p
          className="text-center text-xs font-medium uppercase tracking-widest text-muted-foreground mb-6"
          initial={{ opacity: 0 }}
          whileInView={{ opacity: 1 }}
          viewport={{ once: true }}
        >
          Powered by Industry-Leading Platforms
        </motion.p>
      </div>
      <div className="relative w-full overflow-hidden [mask-image:linear-gradient(to_right,transparent_0%,black_10%,black_90%,transparent_100%)]">
        <div className="flex gap-12 animate-scroll w-max">
          {[...logos, ...logos, ...logos].map((logo, i) => (
            <LogoItem key={i} {...logo} />
          ))}
        </div>
      </div>
    </section>
  );
}
