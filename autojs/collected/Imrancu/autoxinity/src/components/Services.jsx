import { motion } from 'framer-motion';
import { Sparkles, Bot, MessageSquare, Cog, Zap, CalendarCheck, BarChart3, Megaphone, Filter } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { Card, CardContent } from '@/components/ui/card';

const services = [
  {
    icon: Bot,
    title: 'AI Automation',
    description: 'Intelligent systems that work 24/7 to capture leads, answer inquiries, and automate repetitive tasks — freeing your team to close more deals.',
    features: [
      { icon: MessageSquare, text: 'AI Chatbots & Voice Agents' },
      { icon: Sparkles, text: 'Smart Workflow Automation' },
      { icon: Cog, text: 'Custom AI Integrations' },
    ],
    gradient: 'from-primary to-cyan',
  },
  {
    icon: Zap,
    title: 'GHL CRM & Automation',
    description: 'Full GoHighLevel setup and optimization — from pipeline management to automated follow-ups — so no lead ever falls through the cracks.',
    features: [
      { icon: Cog, text: 'Complete CRM Setup & Migration' },
      { icon: MessageSquare, text: 'Automated Nurture Sequences' },
      { icon: CalendarCheck, text: 'Appointment Booking Systems' },
    ],
    gradient: 'from-accent to-pink-500',
  },
  {
    icon: BarChart3,
    title: 'Lead Generation',
    description: 'Data-driven campaigns and high-converting funnels designed to deliver a consistent stream of qualified leads to your business.',
    features: [
      { icon: Megaphone, text: 'Paid Ads (Google & Meta)' },
      { icon: Filter, text: 'High-Converting Funnels' },
      { icon: BarChart3, text: 'SEO & Organic Growth' },
    ],
    gradient: 'from-cyan to-green-500',
  },
];

const containerVariants = {
  hidden: {},
  visible: { transition: { staggerChildren: 0.15 } },
};

const cardVariants = {
  hidden: { opacity: 0, y: 40 },
  visible: { opacity: 1, y: 0, transition: { duration: 0.6, ease: [0.22, 1, 0.36, 1] } },
};

export default function Services() {
  return (
    <SectionWrapper id="services" className="overflow-hidden">
      <div className="absolute top-[-200px] right-[-200px] w-[600px] h-[600px] rounded-full bg-[radial-gradient(circle,rgba(37,99,235,0.15)_0%,transparent_70%)] blur-[80px] pointer-events-none" />

      <div className="max-w-7xl mx-auto px-4 md:px-6 relative z-10">
        <SectionHeader
          labelIcon={Sparkles}
          label="Our Services"
          title="Everything You Need to"
          titleHighlight="Dominate Your Market"
          subtitle="We combine cutting-edge AI technology with proven marketing strategies to create growth systems that deliver real, measurable results."
        />

        <motion.div
          className="grid md:grid-cols-3 gap-6"
          variants={containerVariants}
          initial="hidden"
          whileInView="visible"
          viewport={{ once: true, margin: '-100px' }}
        >
          {services.map((service, i) => (
            <motion.div key={i} variants={cardVariants}>
              <Card className="h-full flex flex-col group relative overflow-hidden">
                <CardContent className="flex flex-col h-full">
                  <div className={`flex items-center justify-center w-14 h-14 rounded-xl bg-gradient-to-r ${service.gradient} text-white mb-5`}>
                    <service.icon className="w-6 h-6" />
                  </div>
                  <h3 className="font-display text-xl font-bold mb-3">{service.title}</h3>
                  <p className="text-sm text-muted-foreground leading-relaxed mb-6 flex-grow">{service.description}</p>
                  <ul className="flex flex-col gap-2.5">
                    {service.features.map((feat, j) => (
                      <li key={j} className="flex items-center gap-2.5 text-sm text-muted-foreground">
                        <feat.icon className="w-4 h-4 text-cyan flex-shrink-0" />
                        <span>{feat.text}</span>
                      </li>
                    ))}
                  </ul>
                </CardContent>
                {/* Shine on hover */}
                <div className="absolute inset-0 bg-gradient-to-tr from-transparent via-white/[0.02] to-transparent opacity-0 group-hover:opacity-100 rotate-0 group-hover:rotate-180 transition-all duration-700 pointer-events-none" />
              </Card>
            </motion.div>
          ))}
        </motion.div>
      </div>
    </SectionWrapper>
  );
}
