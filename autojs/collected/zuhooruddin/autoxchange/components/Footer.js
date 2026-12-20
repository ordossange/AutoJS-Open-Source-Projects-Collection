'use client';
import Link from 'next/link';
import { Car, Phone, Mail, MapPin, Facebook, Instagram, Youtube, Twitter } from 'lucide-react';

const footerLinks = {
  'Browse': [
    { label: 'Used Cars',  href: '/cars?condition=Used' },
    { label: 'New Cars',   href: '/cars?condition=New' },
    { label: 'Bikes',      href: '/bikes' },
    { label: 'Auto Parts', href: '/parts' },
    { label: 'Dealers',    href: '/dealers' },
  ],
  'Services': [
    { label: 'Sell My Car',    href: '/sell' },
    { label: 'Car Inspection', href: '/inspections' },
    { label: 'Price Check',    href: '/cars' },
    { label: 'Dealer Profile', href: '/dealers' },
    { label: 'Featured Ads',   href: '/sell' },
  ],
  'Company': [
    { label: 'About Us',       href: '/about' },
    { label: 'Blog',           href: '/blogs' },
    { label: 'Contact',        href: '/contact' },
    { label: 'Privacy Policy', href: '/privacy' },
    { label: 'Terms of Use',   href: '/terms' },
  ],
};

const cities = ['Karachi', 'Lahore', 'Islamabad', 'Rawalpindi', 'Faisalabad', 'Multan', 'Peshawar'];
const socials = [
  { Icon: Facebook, href: '#' },
  { Icon: Instagram, href: '#' },
  { Icon: Youtube, href: '#' },
  { Icon: Twitter, href: '#' },
];

export default function Footer() {
  return (
    <footer className="bg-[#05080f] border-t border-[#1a2540] mt-20">
      {/* Top accent bar */}
      <div className="h-px bg-gradient-to-r from-transparent via-blue-600/50 to-transparent" />

      {/* Contact strip */}
      <div className="bg-[#0b1120]/60 border-b border-[#1a2540] py-4">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8
                        flex flex-wrap items-center justify-between gap-4">
          <div className="flex flex-wrap items-center gap-6 text-sm text-slate-500">
            <span className="flex items-center gap-2 hover:text-slate-300 transition-colors">
              <Phone className="w-4 h-4 text-blue-500" /> 0311-AUTOXPK
            </span>
            <span className="flex items-center gap-2 hover:text-slate-300 transition-colors">
              <Mail className="w-4 h-4 text-blue-500" /> info@autoxchange.pk
            </span>
            <span className="flex items-center gap-2">
              <MapPin className="w-4 h-4 text-blue-500" /> Islamabad, Pakistan
            </span>
          </div>
          <div className="flex items-center gap-2">
            {socials.map(({ Icon, href }, i) => (
              <a key={i} href={href}
                className="w-8 h-8 rounded-lg bg-[#111827] hover:bg-blue-600 border border-[#1a2540]
                           hover:border-blue-600 flex items-center justify-center transition-all duration-200">
                <Icon className="w-4 h-4 text-slate-500 hover:text-white transition-colors" />
              </a>
            ))}
          </div>
        </div>
      </div>

      {/* Main footer */}
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-14">
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-5 gap-10">

          {/* Brand column */}
          <div className="lg:col-span-2">
            <Link href="/" className="flex items-center gap-2.5 mb-5">
              <div className="w-10 h-10 rounded-xl bg-gradient-to-br from-blue-500 to-blue-700
                              flex items-center justify-center shadow-lg shadow-blue-600/30">
                <Car className="w-6 h-6 text-white" />
              </div>
              <div>
                <p className="text-white font-display font-bold text-xl leading-none">AutoXchange</p>
                <p className="text-cyan-400 text-xs font-bold tracking-widest uppercase leading-none mt-0.5">Pakistan</p>
              </div>
            </Link>

            <p className="text-slate-500 text-sm leading-relaxed mb-6 max-w-xs">
              Pakistan's most trusted automobile marketplace. Buy, sell, and discover
              cars, bikes, and auto parts with complete confidence.
            </p>

            {/* Cities */}
            <div>
              <p className="text-xs text-slate-600 uppercase tracking-widest mb-3 font-semibold">Browse by City</p>
              <div className="flex flex-wrap gap-2">
                {cities.map(city => (
                  <Link key={city} href={`/cars?city=${city}`}
                    className="text-xs bg-[#0b1120] hover:bg-blue-600/10 hover:text-blue-400
                               text-slate-500 px-2.5 py-1 rounded-lg border border-[#1a2540]
                               hover:border-blue-600/30 transition-all duration-200">
                    {city}
                  </Link>
                ))}
              </div>
            </div>
          </div>

          {/* Link columns */}
          {Object.entries(footerLinks).map(([section, links]) => (
            <div key={section}>
              <h4 className="text-white font-display font-semibold text-sm mb-4 uppercase tracking-wider">
                {section}
              </h4>
              <ul className="space-y-2.5">
                {links.map(({ label, href }) => (
                  <li key={label}>
                    <Link href={href}
                      className="text-slate-500 hover:text-blue-400 text-sm transition-colors duration-200
                                 flex items-center gap-1.5 group">
                      <span className="w-1 h-1 rounded-full bg-slate-700 group-hover:bg-blue-500 transition-colors" />
                      {label}
                    </Link>
                  </li>
                ))}
              </ul>
            </div>
          ))}
        </div>
      </div>

      {/* Bottom bar */}
      <div className="border-t border-[#1a2540] py-5">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8
                        flex flex-col sm:flex-row items-center justify-between gap-2">
          <p className="text-slate-600 text-sm">
            © {new Date().getFullYear()} <span className="text-slate-500">AutoXchange PK</span>. All rights reserved.
          </p>
          <div className="flex items-center gap-1.5">
            <div className="w-2 h-2 rounded-full bg-blue-500 animate-pulse" />
            <p className="text-slate-600 text-xs">Pakistan's #1 Online Automobile Platform</p>
          </div>
        </div>
      </div>
    </footer>
  );
}
