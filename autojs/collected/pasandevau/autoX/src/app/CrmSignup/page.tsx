import type { Metadata } from "next";
import Navigation from "@/components/Navigation";
import Footer from "@/components/Footer";
import CTABanner from "@/components/CTABanner";
import PageHero from "@/components/PageHero";
import CrmSignupForm from "./CrmSignupForm";
import { Gift, Mail, Car, Bell, ShieldCheck, Star } from "lucide-react";

export const metadata: Metadata = {
  title: "Join AutoXpert Group | Free Member Benefits & Service Reminders",
  description:
    "Register your details with AutoXpert Group and unlock exclusive member offers, priority booking, free service reminders and direct access to Adelaide's most trusted mobile mechanic.",
  robots: "index, follow",
};

const perks = [
  {
    icon: Gift,
    title: "Exclusive Member Offers",
    desc: "Discounts and promotions sent straight to your inbox — never posted publicly.",
  },
  {
    icon: Bell,
    title: "Free Service Reminders",
    desc: "We'll keep an eye on your log book and remind you before a service is due.",
  },
  {
    icon: Car,
    title: "Priority Booking",
    desc: "Members skip the queue when you need us most — same-day where possible.",
  },
  {
    icon: ShieldCheck,
    title: "No Spam, Ever",
    desc: "Your details stay with us. Unsubscribe with a single click, any time.",
  },
];

export default function CrmSignupPage() {
  return (
    <>
      <Navigation />
      <main>
        <PageHero
          badge="Free to Join · Takes 30 Seconds"
          title="Join the AutoXpert"
          titleHighlight="Family"
          subtitle="Register your details and your vehicle to unlock member-only offers, free service reminders and priority booking with Adelaide's most trusted mobile mechanic."
        />

        {/* Form + Perks */}
        <section className="section bg-white">
          <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
            <div className="grid grid-cols-1 lg:grid-cols-5 gap-10 lg:gap-16 items-start">

              {/* Left: perks + trust */}
              <div className="lg:col-span-2 flex flex-col gap-5">
                <div className="inline-flex items-center gap-2 bg-[#FFB300]/12 text-[#FF8C00] px-4 py-1.5 rounded-full text-sm font-bold tracking-wide uppercase self-start">
                  Member Benefits
                </div>
                <h2 className="text-3xl sm:text-4xl font-extrabold text-[#1A1A2E] leading-tight">
                  What You Get When
                  <br />
                  <span className="brand-gradient-text">You Join Today</span>
                </h2>
                <p className="text-[#1A1A2E]/60 font-medium leading-relaxed">
                  It feels like a newsletter, but it's so much more. Your registration gives us
                  everything we need to look after you and your car — without you having to
                  explain it all again next time.
                </p>

                <div className="flex flex-col gap-4 mt-2">
                  {perks.map((p) => (
                    <div
                      key={p.title}
                      className="flex items-start gap-4 p-5 rounded-2xl bg-[#F8F8F8] border border-black/[0.05] hover:border-[#FFB300]/30 transition-colors"
                    >
                      <div className="w-11 h-11 rounded-xl bg-gradient-to-br from-[#FFB300]/20 to-[#FF8C00]/10 flex items-center justify-center flex-shrink-0">
                        <p.icon size={20} className="text-[#FF8C00]" strokeWidth={2} />
                      </div>
                      <div>
                        <div className="font-extrabold text-[#1A1A2E] mb-0.5">{p.title}</div>
                        <div className="text-sm text-[#1A1A2E]/55 font-medium leading-relaxed">
                          {p.desc}
                        </div>
                      </div>
                    </div>
                  ))}
                </div>

                {/* Social proof */}
                <div className="mt-2 p-5 rounded-2xl bg-[#1A1A2E] text-white">
                  <div className="flex items-center gap-2 mb-2">
                    <div className="flex">
                      {[...Array(5)].map((_, i) => (
                        <Star key={i} size={15} className="text-[#FFB300] fill-[#FFB300]" />
                      ))}
                    </div>
                    <span className="text-sm font-extrabold">5.0 on Google</span>
                  </div>
                  <p className="text-sm text-white/70 italic font-medium leading-relaxed">
                    "Joined the AutoXpert family 6 months ago — saved me a fortune on my
                    last service with the member discount. The reminders are a lifesaver."
                  </p>
                  <p className="text-xs text-white/40 font-bold mt-2">— Sarah J., Norwood</p>
                </div>

                {/* Privacy note */}
                <div className="flex items-start gap-3 p-4 rounded-2xl bg-[#FFF9E6] border border-[#FFB300]/20">
                  <Mail size={18} className="text-[#FF8C00] flex-shrink-0 mt-0.5" />
                  <p className="text-xs text-[#1A1A2E]/70 font-medium leading-relaxed">
                    We'll send a friendly welcome email and the occasional offer — that's it.
                    <strong className="text-[#1A1A2E]"> No spam, no selling your details.</strong>
                  </p>
                </div>
              </div>

              {/* Right: form card */}
              <div className="lg:col-span-3">
                <CrmSignupForm />
              </div>
            </div>
          </div>
        </section>

        <CTABanner />
      </main>
      <Footer />
    </>
  );
}
