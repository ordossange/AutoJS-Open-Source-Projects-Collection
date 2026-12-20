import { useState, useEffect } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { Star, ChevronLeft, ChevronRight } from 'lucide-react';
import { SectionWrapper, SectionHeader } from '@/components/ui/section';
import { Badge } from '@/components/ui/badge';

const testimonials = [
  {
    name: 'Michael Rodriguez',
    role: 'Owner, Rodriguez HVAC',
    avatar: 'MR',
    rating: 5,
    text: `AutoXinity completely transformed our business. We went from 5 leads a month to over 80. Their AI chatbot handles inquiries 24/7 and books appointments automatically. Best investment we've ever made.`,
    industry: 'Home Services',
  },
  {
    name: 'Dr. Sarah Chen',
    role: 'Founder, Bright Smile Dental',
    avatar: 'SC',
    rating: 5,
    text: `We were skeptical about AI automation at first, but the results speak for themselves. Our recall rate went from 40% to 92%, and we've added $30K/month in new patient revenue. Incredible team.`,
    industry: 'Dental',
  },
  {
    name: 'James Mitchell',
    role: 'Managing Partner, Mitchell & Associates',
    avatar: 'JM',
    rating: 5,
    text: `The GoHighLevel setup they built for our firm is a game-changer. Every lead gets instant follow-up, our intake is automated, and we've cut our CPA by 60%. They truly understand legal marketing.`,
    industry: 'Legal',
  },
  {
    name: 'Amanda Torres',
    role: 'CEO, Torres Digital Agency',
    avatar: 'AT',
    rating: 5,
    text: `White-labeling AutoXinity's automation stack allowed us to 3x our agency revenue. Our clients love the results, and we can deliver more without hiring more people. An absolute must for scaling.`,
    industry: 'Agency',
  },
];

export default function Testimonials() {
  const [current, setCurrent] = useState(0);
  const [direction, setDirection] = useState(0);

  const next = () => { setDirection(1); setCurrent((p) => (p + 1) % testimonials.length); };
  const prev = () => { setDirection(-1); setCurrent((p) => (p - 1 + testimonials.length) % testimonials.length); };

  useEffect(() => {
    const timer = setInterval(next, 6000);
    return () => clearInterval(timer);
  }, []);

  const variants = {
    enter: (d) => ({ x: d > 0 ? 200 : -200, opacity: 0 }),
    center: { x: 0, opacity: 1 },
    exit: (d) => ({ x: d > 0 ? -200 : 200, opacity: 0 }),
  };

  const t = testimonials[current];

  return (
    <SectionWrapper id="testimonials" className="bg-card">
      <div className="max-w-7xl mx-auto px-4 md:px-6">
        <SectionHeader
          label="⭐ Testimonials"
          title="Trusted by Businesses"
          titleHighlight="Across the USA"
        />

        <div className="flex items-center gap-6 max-w-3xl mx-auto">
          {/* Prev */}
          <button
            onClick={prev}
            className="hidden md:flex items-center justify-center w-11 h-11 rounded-full bg-card border border-border text-muted-foreground hover:border-primary/30 hover:text-foreground transition-all flex-shrink-0 cursor-pointer"
            aria-label="Previous"
            id="testimonial-prev"
          >
            <ChevronLeft className="w-5 h-5" />
          </button>

          {/* Card */}
          <div className="flex-1 overflow-hidden relative min-h-[300px] md:min-h-[280px] flex items-center">
            <AnimatePresence mode="wait" custom={direction}>
              <motion.div
                key={current}
                className="absolute inset-0 rounded-xl border border-border bg-card/60 backdrop-blur-xl p-6 md:p-8 flex flex-col items-center justify-center text-center"
                custom={direction}
                variants={variants}
                initial="enter"
                animate="center"
                exit="exit"
                transition={{ duration: 0.4, ease: [0.22, 1, 0.36, 1] }}
              >
                <div className="flex gap-1 text-amber-400 text-lg mb-4">
                  {Array.from({ length: t.rating }).map((_, i) => (
                    <Star key={i} className="w-5 h-5 fill-current" />
                  ))}
                </div>
                <p className="text-base md:text-lg text-muted-foreground italic leading-relaxed mb-6 max-w-xl">
                  "{t.text}"
                </p>
                <div className="flex items-center gap-3 flex-wrap justify-center">
                  <div className="w-12 h-12 rounded-full bg-gradient-to-r from-primary to-accent flex items-center justify-center font-display font-bold text-sm text-white">
                    {t.avatar}
                  </div>
                  <div className="text-left">
                    <span className="block text-sm font-semibold">{t.name}</span>
                    <span className="block text-xs text-muted-foreground">{t.role}</span>
                  </div>
                  <Badge variant="cyan">{t.industry}</Badge>
                </div>
              </motion.div>
            </AnimatePresence>
          </div>

          {/* Next */}
          <button
            onClick={next}
            className="hidden md:flex items-center justify-center w-11 h-11 rounded-full bg-card border border-border text-muted-foreground hover:border-primary/30 hover:text-foreground transition-all flex-shrink-0 cursor-pointer"
            aria-label="Next"
            id="testimonial-next"
          >
            <ChevronRight className="w-5 h-5" />
          </button>
        </div>

        {/* Dots */}
        <div className="flex justify-center gap-2 mt-6">
          {testimonials.map((_, i) => (
            <button
              key={i}
              className={`h-2.5 rounded-full transition-all duration-300 cursor-pointer ${
                i === current
                  ? 'w-7 bg-primary shadow-[0_0_10px_rgba(37,99,235,0.4)]'
                  : 'w-2.5 bg-border'
              }`}
              onClick={() => { setDirection(i > current ? 1 : -1); setCurrent(i); }}
              aria-label={`Go to testimonial ${i + 1}`}
            />
          ))}
        </div>
      </div>
    </SectionWrapper>
  );
}
