import Link from "next/link";
import { Phone, Mail, MapPin } from "lucide-react";

const socialLinks = [
  {
    label: "Facebook",
    href: "https://www.facebook.com/profile.php?id=61589604107611",
    icon: (
      <svg viewBox="0 0 24 24" fill="currentColor" className="w-4 h-4">
        <path d="M24 12.073c0-6.627-5.373-12-12-12s-12 5.373-12 12c0 5.99 4.388 10.954 10.125 11.854v-8.385H7.078v-3.47h3.047V9.43c0-3.007 1.792-4.669 4.533-4.669 1.312 0 2.686.235 2.686.235v2.953H15.83c-1.491 0-1.956.925-1.956 1.874v2.25h3.328l-.532 3.47h-2.796v8.385C19.612 23.027 24 18.062 24 12.073z"/>
      </svg>
    ),
    color: "#1877F2",
  },
  {
    label: "Instagram",
    href: "https://www.instagram.com/auto.xpertgroup/",
    icon: (
      <svg viewBox="0 0 24 24" fill="currentColor" className="w-4 h-4">
        <path d="M12 2.163c3.204 0 3.584.012 4.85.07 3.252.148 4.771 1.691 4.919 4.919.058 1.265.069 1.645.069 4.849 0 3.205-.012 3.584-.069 4.849-.149 3.225-1.664 4.771-4.919 4.919-1.266.058-1.644.07-4.85.07-3.204 0-3.584-.012-4.849-.07-3.26-.149-4.771-1.699-4.919-4.92-.058-1.265-.07-1.644-.07-4.849 0-3.204.013-3.583.07-4.849.149-3.227 1.664-4.771 4.919-4.919 1.266-.057 1.645-.069 4.849-.069zM12 0C8.741 0 8.333.014 7.053.072 2.695.272.273 2.69.073 7.052.014 8.333 0 8.741 0 12c0 3.259.014 3.668.072 4.948.2 4.358 2.618 6.78 6.98 6.98C8.333 23.986 8.741 24 12 24c3.259 0 3.668-.014 4.948-.072 4.354-.2 6.782-2.618 6.979-6.98.059-1.28.073-1.689.073-4.948 0-3.259-.014-3.667-.072-4.947-.196-4.354-2.617-6.78-6.979-6.98C15.668.014 15.259 0 12 0zm0 5.838a6.162 6.162 0 100 12.324 6.162 6.162 0 000-12.324zM12 16a4 4 0 110-8 4 4 0 010 8zm6.406-11.845a1.44 1.44 0 100 2.881 1.44 1.44 0 000-2.881z"/>
      </svg>
    ),
    color: "#E1306C",
  },
];

const services = [
  { label: "General Car Servicing", href: "/services/car-servicing" },
  { label: "General Repairs", href: "/services/repairs" },
  { label: "Fleet Services", href: "/services/fleet" },
  { label: "Suspension Repairs", href: "/services/suspension" },
  { label: "Safety & Roadworthy", href: "/services/safety-checks" },
  { label: "Pre-Purchase Inspections", href: "/services/pre-purchase" },
  { label: "24/7 Roadside Assistance", href: "/services/roadside-assistance" },
];

const quickLinks = [
  { label: "About Us", href: "/about" },
  { label: "Book a Service", href: "/bookings" },
  { label: "All Services", href: "/services" },
  { label: "FAQ", href: "/faq" },
  { label: "Blog", href: "/blog" },
  { label: "Car Care Insights", href: "/insights" },
  { label: "Customer Reviews", href: "/#testimonials" },
  { label: "Contact", href: "/#contact" },
];

export default function Footer() {
  const year = new Date().getFullYear();

  return (
    <footer className="bg-[#1A1A2E] text-white">
      {/* Main footer */}
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-16 lg:py-20">
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-10">
          {/* Brand */}
          <div className="lg:col-span-1">
            <Link href="/" className="flex items-center gap-2.5 mb-5">
              <div className="w-11 h-11 rounded-xl overflow-hidden flex-shrink-0">
                <img src="/logo.png" alt="AutoXpert Group" className="w-full h-full object-cover" />
              </div>
              <div>
                <div className="font-extrabold text-xl leading-tight text-white">AutoXpert</div>
                <div className="text-[10px] font-bold tracking-[0.2em] uppercase text-[#FF8C00]">Group</div>
              </div>
            </Link>
            <p className="text-white/50 text-sm font-medium leading-relaxed mb-6">
              Adelaide's most trusted mobile mechanic. We bring the workshop to you —
              expert servicing, repairs & 24/7 roadside assistance.
            </p>
            {/* Contact quick links */}
            <div className="flex flex-col gap-3">
              <a
                href="tel:1300096616"
                className="flex items-center gap-2 text-sm font-semibold text-white/70 hover:text-[#FFB300] transition-colors"
              >
                <Phone size={14} className="text-[#FFB300]" />
                1300 09 66 16
              </a>
              <a
                href="mailto:info@autoxpertgroup.com.au"
                className="flex items-center gap-2 text-sm font-semibold text-white/70 hover:text-[#FFB300] transition-colors"
              >
                <Mail size={14} className="text-[#FFB300]" />
                info@autoxpertgroup.com.au
              </a>
              <div className="flex items-center gap-2 text-sm font-semibold text-white/50">
                <MapPin size={14} className="text-[#FFB300]" />
                Adelaide & Surrounds
              </div>
            </div>
            {/* Social links */}
            <div className="flex items-center gap-3 mt-5">
              {socialLinks.map((s) => (
                <a
                  key={s.label}
                  href={s.href}
                  target="_blank"
                  rel="noreferrer"
                  aria-label={s.label}
                  className="w-9 h-9 rounded-xl flex items-center justify-center transition-all hover:scale-110"
                  style={{ background: `${s.color}22`, color: s.color }}
                >
                  {s.icon}
                </a>
              ))}
            </div>
          </div>

          {/* Services */}
          <div className="lg:col-span-1">
            <h4 className="text-sm font-extrabold text-white uppercase tracking-wider mb-5">
              Our Services
            </h4>
            <ul className="flex flex-col gap-2.5">
              {services.map((s) => (
                <li key={s.href}>
                  <Link
                    href={s.href}
                    className="text-sm text-white/50 font-medium hover:text-[#FFB300] transition-colors"
                  >
                    {s.label}
                  </Link>
                </li>
              ))}
            </ul>
          </div>

          {/* Quick links */}
          <div className="lg:col-span-1">
            <h4 className="text-sm font-extrabold text-white uppercase tracking-wider mb-5">
              Quick Links
            </h4>
            <ul className="flex flex-col gap-2.5">
              {quickLinks.map((l) => (
                <li key={l.label}>
                  <Link
                    href={l.href}
                    className="text-sm text-white/50 font-medium hover:text-[#FFB300] transition-colors"
                  >
                    {l.label}
                  </Link>
                </li>
              ))}
            </ul>
          </div>

          {/* SEO keywords / service areas */}
          <div className="lg:col-span-1">
            <h4 className="text-sm font-extrabold text-white uppercase tracking-wider mb-5">
              Service Areas
            </h4>
            <p className="text-sm text-white/45 font-medium leading-relaxed">
              Adelaide CBD · North Adelaide · Norwood · Prospect · Unley · Burnside · Glenelg · Port Adelaide · Hindmarsh · Bowden · Campbelltown · Modbury · Tea Tree Gully · Mawson Lakes · Marion · Morphett Vale · Noarlunga · Seaford · Salisbury · Elizabeth · Golden Grove · Greenwith
            </p>
            <div className="mt-6 p-4 rounded-xl border border-white/10 bg-white/[0.04]">
              <div className="text-xs text-white/40 font-bold uppercase tracking-wider mb-1">24/7 Emergency</div>
              <a
                href="tel:1300096616"
                className="text-2xl font-extrabold brand-gradient-text hover:opacity-80 transition-opacity"
              >
                1300 09 66 16
              </a>
            </div>
          </div>
        </div>
      </div>

      {/* Bottom bar */}
      <div className="border-t border-white/[0.07]">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-5 flex flex-col sm:flex-row items-center justify-between gap-3">
          <p className="text-xs text-white/35 font-medium">
            © {year} AutoXpert Group. All rights reserved. Adelaide, SA, Australia.
          </p>
          <p className="text-xs text-white/25 font-medium">
            Mobile Mechanic · Roadside Assistance · Car Servicing · Mechanic Near Me
          </p>
        </div>
      </div>
    </footer>
  );
}
