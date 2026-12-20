import { motion } from 'framer-motion';
import { Home, Building2, Briefcase, Megaphone } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { Card, CardContent } from '@/components/ui/card';

const industries = [
  {
    icon: Home,
    title: 'Home Services',
    subtitle: 'HVAC • Plumbing • Roofing • Electrical',
    description: 'Automate booking, follow-ups, and reviews so your crews stay booked and your phone keeps ringing.',
    gradient: 'from-amber-500 to-red-500',
  },
  {
    icon: Building2,
    title: 'Dental Practices',
    subtitle: 'General • Cosmetic • Orthodontic',
    description: 'Fill your chairs with qualified patients using AI-powered appointment scheduling and automated recall sequences.',
    gradient: 'from-cyan to-primary',
  },
  {
    icon: Briefcase,
    title: 'Law Firms',
    subtitle: 'Personal Injury • Family • Criminal',
    description: 'Capture and qualify case leads 24/7 with AI intake forms, smart routing, and automated client nurturing.',
    gradient: 'from-accent to-pink-500',
  },
  {
    icon: Megaphone,
    title: 'Marketing Agencies',
    subtitle: 'Digital • Social Media • PR',
    description: 'White-label our automation stack to deliver more value to your clients and scale your agency faster.',
    gradient: 'from-green-500 to-cyan',
  },
];

const containerVariants = {
  hidden: {},
  visible: { transition: { staggerChildren: 0.12 } },
};

const cardVariants = {
  hidden: { opacity: 0, y: 30 },
  visible: { opacity: 1, y: 0, transition: { duration: 0.6, ease: [0.22, 1, 0.36, 1] } },
};

export default function Industries() {
  return (
    <SectionWrapper id="industries">
      <div className="max-w-7xl mx-auto px-4 md:px-6">
        <SectionHeader
          label="🎯 Industries We Serve"
          title="Tailored Solutions for"
          titleHighlight="Your Industry"
          subtitle="We specialize in high-ticket service businesses that need consistent lead flow and automated operations."
        />

        <motion.div
          className="grid sm:grid-cols-2 lg:grid-cols-4 gap-6"
          variants={containerVariants}
          initial="hidden"
          whileInView="visible"
          viewport={{ once: true, margin: '-80px' }}
        >
          {industries.map((ind, i) => (
            <motion.div key={i} variants={cardVariants}>
              <Card className="h-full text-center">
                <CardContent className="flex flex-col items-center">
                  <div className={`flex items-center justify-center w-14 h-14 rounded-xl bg-gradient-to-r ${ind.gradient} text-white mb-5`}>
                    <ind.icon className="w-6 h-6" />
                  </div>
                  <h3 className="font-display text-lg font-bold mb-1">{ind.title}</h3>
                  <span className="text-xs text-muted-foreground font-medium tracking-wide mb-3">{ind.subtitle}</span>
                  <p className="text-sm text-muted-foreground leading-relaxed">{ind.description}</p>
                </CardContent>
              </Card>
            </motion.div>
          ))}
        </motion.div>
      </div>
    </SectionWrapper>
  );
}
