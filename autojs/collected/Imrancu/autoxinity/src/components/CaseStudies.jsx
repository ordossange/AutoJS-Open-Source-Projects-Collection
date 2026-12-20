import { motion } from 'framer-motion';
import { ArrowUpRight } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { Card, CardContent } from '@/components/ui/card';

const cases = [
  {
    industry: 'Home Services',
    company: 'Elite Roofing Co.',
    metrics: [
      { label: 'Monthly Leads', before: '5', after: '85' },
      { label: 'Cost Per Lead', before: '$120', after: '$18' },
      { label: 'Revenue', before: '$15K/mo', after: '$95K/mo' },
    ],
    description: 'Implemented AI chatbot, Google Ads funnel, and GHL automation pipeline to capture and convert roofing leads at scale.',
    gradient: 'from-amber-500 to-red-500',
  },
  {
    industry: 'Dental',
    company: 'Smile Studio Dental',
    metrics: [
      { label: 'New Patients/Mo', before: '8', after: '47' },
      { label: 'Recall Rate', before: '40%', after: '92%' },
      { label: 'Revenue', before: '$25K/mo', after: '$78K/mo' },
    ],
    description: 'Built automated patient acquisition system with AI recall sequences, review management, and appointment booking chatbot.',
    gradient: 'from-cyan to-primary',
  },
  {
    industry: 'Legal',
    company: 'Justice First Law',
    metrics: [
      { label: 'Case Leads/Mo', before: '12', after: '65' },
      { label: 'Intake Time', before: '48hrs', after: '5min' },
      { label: 'Revenue', before: '$40K/mo', after: '$180K/mo' },
    ],
    description: 'Deployed AI-powered legal intake system with instant lead qualification, automated follow-up, and CRM case tracking.',
    gradient: 'from-accent to-pink-500',
  },
];

const containerVariants = { hidden: {}, visible: { transition: { staggerChildren: 0.15 } } };
const cardVariants = {
  hidden: { opacity: 0, y: 40 },
  visible: { opacity: 1, y: 0, transition: { duration: 0.6, ease: [0.22, 1, 0.36, 1] } },
};

export default function CaseStudies() {
  return (
    <SectionWrapper id="case-studies">
      <div className="max-w-7xl mx-auto px-4 md:px-6">
        <SectionHeader
          label="📊 Case Studies"
          title="Real Results,"
          titleHighlight="Real Businesses"
          subtitle="See how our automation systems have transformed businesses just like yours."
        />

        <motion.div
          className="grid md:grid-cols-3 gap-6"
          variants={containerVariants}
          initial="hidden"
          whileInView="visible"
          viewport={{ once: true, margin: '-80px' }}
        >
          {cases.map((c, i) => (
            <motion.div key={i} variants={cardVariants}>
              <Card className="h-full flex flex-col">
                <CardContent className="flex flex-col h-full">
                  {/* Header */}
                  <div className="mb-5">
                    <span className={`inline-block text-xs font-semibold text-white px-3 py-1 rounded-full bg-gradient-to-r ${c.gradient} mb-3`}>
                      {c.industry}
                    </span>
                    <h3 className="font-display text-lg font-bold">{c.company}</h3>
                  </div>

                  {/* Metrics */}
                  <div className="flex flex-col gap-3 mb-5 p-4 bg-white/[0.02] border border-border/50 rounded-lg">
                    {c.metrics.map((m, j) => (
                      <div key={j} className="flex justify-between items-center">
                        <span className="text-sm text-muted-foreground">{m.label}</span>
                        <div className="flex items-center gap-2">
                          <span className="text-sm text-muted-foreground line-through opacity-60">{m.before}</span>
                          <ArrowUpRight className="w-3.5 h-3.5 text-green-400" />
                          <span className="font-display text-lg font-extrabold bg-gradient-to-r from-primary via-accent to-cyan bg-clip-text text-transparent">
                            {m.after}
                          </span>
                        </div>
                      </div>
                    ))}
                  </div>

                  <p className="text-sm text-muted-foreground leading-relaxed mt-auto">{c.description}</p>
                </CardContent>
              </Card>
            </motion.div>
          ))}
        </motion.div>
      </div>
    </SectionWrapper>
  );
}
