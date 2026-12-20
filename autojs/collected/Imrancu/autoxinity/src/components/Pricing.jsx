import { motion } from 'framer-motion';
import { Check, Star, Zap, Activity, Rocket, ArrowRight } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { Card, CardContent } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { cn } from '@/lib/utils';

const plans = [
  {
    name: 'Foundation',
    title: 'Revenue Leak Fix',
    price: '$1,500',
    type: 'fixed',
    description: 'Stop losing opportunities and capture more of your existing leads.',
    icon: Activity,
    cta: 'Fix My Revenue Leaks',
    gradient: 'from-amber-500 to-red-500',
    popular: false,
    includes: [
      'Full system audit',
      'CRM restructuring',
      'Fix broken automations',
      'Lead response system',
      'Prioritized action plan',
      'Documentation of changes',
    ],
    delivery: ['Updated CRM structure', 'Change documentation'],
  },
  {
    name: 'Conversion System',
    title: 'Most Popular',
    price: '$5,000',
    type: 'fixed',
    description: 'Turn more leads into booked appointments automatically.',
    icon: Zap,
    cta: 'Build My System',
    gradient: 'from-primary to-cyan',
    popular: true,
    includes: [
      'Everything in Revenue Leak Fix',
      'Lead capture + routing',
      'Multi-step follow-up (SMS + email)',
      'Booking workflow',
      'Reminder system',
      'Pipeline automation',
      'Basic dashboard',
    ],
    bonus: ['Strategy session', 'System documentation'],
  },
  {
    name: 'Growth',
    title: 'Revenue Optimization',
    price: '$10,000',
    type: 'fixed',
    description: 'Increase revenue per lead and improve conversion efficiency.',
    icon: Rocket,
    cta: 'Optimize My Revenue',
    gradient: 'from-accent to-pink-500',
    popular: false,
    includes: [
      'Everything in Conversion System',
      'Multi-pipeline setup',
      'Advanced nurturing campaigns',
      'Re-engagement system',
      'Lead scoring',
      'Custom dashboards',
      'Funnel optimization',
      'Integrations',
    ],
    delivery: ['14-day post-launch support', 'Performance review'],
  },
  {
    name: 'Premium',
    title: 'Revenue Engine',
    price: '$15,000',
    type: 'custom',
    description: 'Recover and generate significant additional revenue from existing leads — without increasing ad spend.',
    icon: Star,
    cta: 'Book Strategy Call',
    gradient: 'from-green-400 to-cyan',
    popular: false,
    includes: [
      'Everything in Revenue Optimization',
      'Multi-channel automation',
      'AI lead qualification system',
      'AI voice agent (calls + booking)',
      'Advanced conditional workflows',
      'Full funnel + pipeline architecture',
      'Integrations (Make, Zapier, APIs)',
      'Conversion-focused copy',
    ],
    delivery: ['Full system build', '30-day optimization', 'Performance refinement'],
  },
];

const containerVariants = {
  hidden: {},
  visible: { transition: { staggerChildren: 0.1 } },
};

const cardVariants = {
  hidden: { opacity: 0, y: 40 },
  visible: { opacity: 1, y: 0, transition: { duration: 0.6, ease: [0.22, 1, 0.36, 1] } },
};

export default function Pricing() {
  return (
    <SectionWrapper id="pricing" className="overflow-hidden bg-card/30">
      {/* Background elements */}
      <div className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[800px] h-[800px] rounded-full bg-[radial-gradient(circle,rgba(37,99,235,0.05)_0%,transparent_70%)] blur-[80px] pointer-events-none" />

      <div className="max-w-[1400px] mx-auto px-4 md:px-6 relative z-10">
        <SectionHeader
          label="Pricing"
          title="Invest Based on"
          titleHighlight="Revenue Impact"
          subtitle="Not priced based on tasks. Priced based on the value of improving your conversions and recovering lost revenue."
        />

        <motion.div
          className="grid md:grid-cols-2 xl:grid-cols-4 gap-6 lg:gap-8"
          variants={containerVariants}
          initial="hidden"
          whileInView="visible"
          viewport={{ once: true, margin: '-50px' }}
        >
          {plans.map((plan, i) => (
            <motion.div key={i} variants={cardVariants} className="flex h-full">
              <Card className={cn(
                "relative flex flex-col w-full h-full overflow-hidden transition-all duration-300",
                plan.popular ? "border-primary/50 shadow-[0_0_30px_rgba(37,99,235,0.15)] -translate-y-2 lg:-translate-y-4" : "hover:-translate-y-2 border-border/60"
              )}>
                {plan.popular && (
                  <div className="absolute top-0 inset-x-0 h-1 bg-gradient-to-r from-primary via-accent to-cyan" />
                )}
                
                <CardContent className="flex flex-col flex-1 p-6 sm:p-8">
                  {/* Header */}
                  <div className="mb-6">
                    <div className="flex justify-between items-start mb-4">
                      <Badge variant={plan.popular ? "default" : "secondary"} className="mb-2 uppercase tracking-wider text-[10px]">
                        {plan.name}
                      </Badge>
                      <div className={`p-2 rounded-lg bg-gradient-to-br ${plan.gradient} bg-opacity-10 text-white`}>
                        <plan.icon className="w-5 h-5" />
                      </div>
                    </div>
                    <h3 className="font-display text-2xl font-bold tracking-tight mb-2">{plan.title}</h3>
                    <p className="text-sm text-muted-foreground leading-relaxed min-h-[60px]">{plan.description}</p>
                  </div>

                  {/* Price */}
                  <div className="mb-8 pb-8 border-b border-border/50">
                    <div className="flex items-baseline gap-1">
                      <span className="font-display text-4xl font-black bg-gradient-to-r from-white to-white/70 bg-clip-text text-transparent">
                        {plan.price}
                      </span>
                      <span className="text-sm font-medium text-muted-foreground">/{plan.type}</span>
                    </div>
                  </div>

                  {/* Features */}
                  <div className="flex-1 flex flex-col gap-6 mb-8">
                    <div>
                      <span className="text-xs font-bold uppercase tracking-wider text-muted-foreground mb-4 block">Includes</span>
                      <ul className="flex flex-col gap-3">
                        {plan.includes.map((feature, j) => (
                          <li key={j} className="flex items-start gap-3">
                            <Check className="w-4 h-4 text-primary shrink-0 mt-0.5" />
                            <span className="text-sm text-foreground/80 leading-tight">{feature}</span>
                          </li>
                        ))}
                      </ul>
                    </div>

                    {(plan.delivery || plan.bonus) && (
                      <div className="mt-auto pt-6 border-t border-border/20">
                        <span className="text-xs font-bold uppercase tracking-wider text-amber-500 mb-3 block">
                          {plan.delivery ? 'Delivery' : 'Bonus'}
                        </span>
                        <ul className="flex flex-col gap-2">
                          {(plan.delivery || plan.bonus).map((item, j) => (
                            <li key={j} className="flex items-start gap-2 text-sm text-amber-500/90 font-medium">
                              <span className="shrink-0">•</span>
                              <span className="leading-tight">{item}</span>
                            </li>
                          ))}
                        </ul>
                      </div>
                    )}
                  </div>

                  {/* CTA Button */}
                  <a href="#cta" className="mt-auto block" id={`pricing-cta-${i}`}>
                    <Button 
                      variant={plan.popular ? "default" : "secondary"} 
                      size="lg" 
                      className={cn("w-full group", plan.popular ? "" : "border-border")}
                    >
                      {plan.cta}
                      <ArrowRight className="w-4 h-4 ml-2 transition-transform group-hover:translate-x-1" />
                    </Button>
                  </a>
                </CardContent>
                
                {plan.popular && (
                  <div className="absolute inset-0 bg-gradient-to-b from-primary/5 to-transparent pointer-events-none -z-10" />
                )}
              </Card>
            </motion.div>
          ))}
        </motion.div>

        {/* Info box at bottom */}
        <motion.div 
          className="mt-16 text-center"
          initial={{ opacity: 0 }}
          whileInView={{ opacity: 1 }}
          viewport={{ once: true }}
          transition={{ delay: 0.5 }}
        >
          <p className="text-sm md:text-base text-muted-foreground">
            Looking for something specific? We also create fully tailored solutions. <a href="#cta" className="text-primary hover:underline underline-offset-4 font-medium transition-colors">Let's talk on a strategy call.</a>
          </p>
        </motion.div>
      </div>
    </SectionWrapper>
  );
}
