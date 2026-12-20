import { forwardRef } from "react";
import { cn } from "@/lib/utils";

const SectionWrapper = forwardRef(({ className, children, id, ...props }, ref) => (
  <section
    ref={ref}
    id={id}
    className={cn("relative py-20 md:py-28 lg:py-32", className)}
    {...props}
  >
    {children}
  </section>
));
SectionWrapper.displayName = "SectionWrapper";

function SectionHeader({ label, labelIcon: LabelIcon, title, titleHighlight, subtitle, className }) {
  return (
    <div className={cn("text-center flex flex-col items-center mb-12 md:mb-16", className)}>
      {label && (
        <span className="inline-flex items-center gap-1.5 text-xs font-semibold uppercase tracking-widest text-primary bg-primary/10 border border-primary/20 rounded-full px-3 py-1 mb-5">
          {LabelIcon && <LabelIcon className="w-3.5 h-3.5" />}
          {label}
        </span>
      )}
      <h2 className="font-display text-3xl md:text-4xl lg:text-5xl font-bold tracking-tight mb-4">
        {title}{" "}
        {titleHighlight && (
          <span className="bg-gradient-to-r from-primary via-accent to-cyan bg-clip-text text-transparent">
            {titleHighlight}
          </span>
        )}
      </h2>
      {subtitle && (
        <p className="text-base md:text-lg text-muted-foreground max-w-2xl leading-relaxed">
          {subtitle}
        </p>
      )}
    </div>
  );
}

export { SectionWrapper, SectionHeader };
