import { useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { Plus, Minus } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { cn } from '@/lib/utils';

const faqs = [
  {
    question: 'What exactly does AutoXinity do?',
    answer: 'We build AI-powered growth systems for businesses. This includes setting up GoHighLevel CRM, building AI chatbots and voice agents, creating automated lead generation funnels, and integrating everything into a seamless workflow that runs on autopilot.',
  },
  {
    question: 'How long does it take to see results?',
    answer: 'Most of our clients start seeing leads within the first 7-14 days of launch. Full results typically materialize within 30-60 days as we optimize your campaigns, automation sequences, and AI systems based on real data.',
  },
  {
    question: 'Do I need to know anything about GoHighLevel or AI?',
    answer: 'Absolutely not! We handle 100% of the technical setup, training, and optimization. You just focus on running your business and closing deals. We provide full training and ongoing support.',
  },
  {
    question: 'What industries do you work with?',
    answer: 'We specialize in home services (HVAC, plumbing, roofing), dental practices, law firms, and marketing agencies. However, our systems can be adapted for any service-based business that generates leads and books appointments.',
  },
  {
    question: 'How much does it cost?',
    answer: "Our solutions are customized based on your business needs, so pricing varies. We offer packages starting at competitive rates with no long-term contracts. Book a free strategy call and we'll provide a custom quote.",
  },
  {
    question: 'What if I already have a CRM?',
    answer: "No problem! We can either migrate your existing data to GoHighLevel for a more powerful solution, or integrate our AI and automation systems with your current CRM. We'll recommend the best approach during your strategy call.",
  },
  {
    question: 'Do you offer ongoing support?',
    answer: 'Yes! Every client gets ongoing support, performance monitoring, and regular optimization. We treat your business like our own and are committed to your long-term success.',
  },
  {
    question: 'What makes AutoXinity different from other agencies?',
    answer: "We combine cutting-edge AI technology with proven marketing strategies AND full CRM automation — most agencies only do one. Plus, we focus exclusively on lead generation and automation, so we're experts at delivering measurable ROI.",
  },
];

function FAQItem({ faq, isOpen, onToggle }) {
  return (
    <div
      className={cn(
        'rounded-xl border bg-card/60 backdrop-blur-xl overflow-hidden transition-all duration-300',
        isOpen ? 'border-primary/20 shadow-[0_0_30px_rgba(37,99,235,0.08)]' : 'border-border'
      )}
    >
      <button
        className="flex justify-between items-center w-full px-5 md:px-6 py-4 md:py-5 text-left text-sm md:text-base font-semibold text-foreground hover:text-primary transition-colors cursor-pointer"
        onClick={onToggle}
        aria-expanded={isOpen}
      >
        <span>{faq.question}</span>
        <span
          className={cn(
            'flex items-center justify-center w-8 h-8 rounded-full flex-shrink-0 transition-all duration-300 ml-4',
            isOpen
              ? 'bg-gradient-to-r from-primary to-accent text-white'
              : 'bg-primary/10 text-primary'
          )}
        >
          {isOpen ? <Minus className="w-4 h-4" /> : <Plus className="w-4 h-4" />}
        </span>
      </button>
      <AnimatePresence>
        {isOpen && (
          <motion.div
            initial={{ height: 0, opacity: 0 }}
            animate={{ height: 'auto', opacity: 1 }}
            exit={{ height: 0, opacity: 0 }}
            transition={{ duration: 0.3, ease: [0.22, 1, 0.36, 1] }}
            className="overflow-hidden"
          >
            <p className="px-5 md:px-6 pb-4 md:pb-5 text-sm text-muted-foreground leading-relaxed">
              {faq.answer}
            </p>
          </motion.div>
        )}
      </AnimatePresence>
    </div>
  );
}

export default function FAQ() {
  const [openIndex, setOpenIndex] = useState(0);

  return (
    <SectionWrapper id="faq">
      <div className="max-w-7xl mx-auto px-4 md:px-6">
        <SectionHeader
          label="❓ FAQ"
          title="Frequently Asked"
          titleHighlight="Questions"
          subtitle="Everything you need to know about working with us."
        />

        <motion.div
          className="max-w-3xl mx-auto flex flex-col gap-3"
          initial={{ opacity: 0, y: 30 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true }}
          transition={{ duration: 0.6 }}
        >
          {faqs.map((faq, i) => (
            <FAQItem
              key={i}
              faq={faq}
              isOpen={openIndex === i}
              onToggle={() => setOpenIndex(openIndex === i ? -1 : i)}
            />
          ))}
        </motion.div>
      </div>
    </SectionWrapper>
  );
}
