import { motion } from 'framer-motion';
import { Phone, Zap, BarChart3 } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { Card, CardContent } from '@/components/ui/card';

const steps = [
  {
    number: '01',
    icon: Phone,
    title: 'Discovery Call',
    description: 'We hop on a free strategy call to understand your business, current challenges, goals, and identify the highest-impact growth opportunities.',
  },
  {
    number: '02',
    icon: Zap,
    title: 'Custom Strategy',
    description: 'Our team designs a tailored AI-powered growth system — from CRM pipelines and automation workflows to lead generation funnels and follow-up sequences.',
  },
  {
    number: '03',
    icon: BarChart3,
    title: 'Launch & Scale',
    description: 'We deploy your growth system, monitor performance in real-time, optimize for maximum ROI, and scale what works — while you focus on closing deals.',
  },
];

export default function HowItWorks() {
  return (
    <SectionWrapper id="how-it-works" className="bg-card">
      <div className="max-w-7xl mx-auto px-4 md:px-6">
        <SectionHeader
          label="⚡ How It Works"
          title="From Zero to Growth in"
          titleHighlight="3 Simple Steps"
          subtitle="We've streamlined the entire process so you can go from first call to a fully operational growth system in as little as 7 days."
        />

        <div className="relative grid md:grid-cols-3 gap-8">
          {/* Connecting Line */}
          <div className="hidden md:block absolute top-8 left-[15%] right-[15%] h-0.5 bg-gradient-to-r from-primary via-accent to-cyan opacity-25 z-0" />

          {steps.map((step, i) => (
            <motion.div
              key={i}
              className="flex flex-col items-center text-center relative z-10"
              initial={{ opacity: 0, y: 40 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true, margin: '-50px' }}
              transition={{ delay: i * 0.15, duration: 0.6, ease: [0.22, 1, 0.36, 1] }}
            >
              {/* Number Circle */}
              <div className="relative mb-6">
                <div className="w-16 h-16 rounded-full bg-gradient-to-r from-primary to-accent flex items-center justify-center">
                  <span className="font-display text-lg font-extrabold text-white">{step.number}</span>
                </div>
                <div className="absolute -inset-2 rounded-full bg-gradient-to-r from-primary to-accent opacity-20 blur-xl" />
              </div>

              <Card className="w-full text-center">
                <CardContent className="flex flex-col items-center">
                  <step.icon className="w-7 h-7 text-cyan mb-3" />
                  <h3 className="font-display text-xl font-bold mb-3">{step.title}</h3>
                  <p className="text-sm text-muted-foreground leading-relaxed">{step.description}</p>
                </CardContent>
              </Card>
            </motion.div>
          ))}
        </div>
      </div>
    </SectionWrapper>
  );
}
