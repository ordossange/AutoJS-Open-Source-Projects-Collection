'use client';
import { useState, useEffect } from 'react';
import Link from 'next/link';
import { usePathname } from 'next/navigation';
import { Menu, X, Car, Bike, Wrench, FileText, User, LogOut, LayoutDashboard, Plus, ChevronDown } from 'lucide-react';
import { useAuthStore } from '@/lib/store';

const navLinks = [
  { label: 'Cars',        href: '/cars' },
  { label: 'Bikes',       href: '/bikes' },
  { label: 'Auto Parts',  href: '/parts' },
  { label: 'Inspections', href: '/inspections' },
  { label: 'Dealers',     href: '/dealers' },
  { label: 'Blog',        href: '/blogs' },
];

export default function Navbar() {
  const [open, setOpen]         = useState(false);
  const [scrolled, setScrolled] = useState(false);
  const [userMenu, setUserMenu] = useState(false);
  const pathname                = usePathname();
  const { user, logout, init }  = useAuthStore();

  useEffect(() => { init(); }, []);
  useEffect(() => {
    const fn = () => setScrolled(window.scrollY > 20);
    window.addEventListener('scroll', fn);
    return () => window.removeEventListener('scroll', fn);
  }, []);
  useEffect(() => { setOpen(false); setUserMenu(false); }, [pathname]);

  const isActive = (href) => pathname === href || pathname.startsWith(href + '/');

  return (
    <header className={`fixed top-0 left-0 right-0 z-50 transition-all duration-300 ${
      scrolled
        ? 'bg-[#05080f]/95 backdrop-blur-xl border-b border-[#1a2540] shadow-2xl shadow-blue-950/50'
        : 'bg-transparent'
    }`}>
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex items-center justify-between h-16">

          {/* Logo */}
          <Link href="/" className="flex items-center gap-2.5 group flex-shrink-0">
            <div className="relative w-9 h-9 rounded-xl bg-gradient-to-br from-blue-500 to-blue-700
                            flex items-center justify-center shadow-lg shadow-blue-600/40
                            group-hover:shadow-blue-500/60 transition-all duration-300">
              <Car className="w-5 h-5 text-white" />
              <span className="absolute -top-0.5 -right-0.5 w-2.5 h-2.5 rounded-full bg-cyan-400
                               border-2 border-[#05080f]" />
            </div>
            <div>
              <p className="text-white font-display font-bold text-lg leading-none">AutoXchange</p>
              <p className="text-cyan-400 text-[10px] font-bold tracking-widest uppercase leading-none mt-0.5">Pakistan</p>
            </div>
          </Link>

          {/* Desktop Nav */}
          <nav className="hidden lg:flex items-center gap-0.5">
            {navLinks.map(({ label, href }) => (
              <Link key={href} href={href}
                className={`relative px-3.5 py-2 rounded-lg text-sm font-medium transition-all duration-200 ${
                  isActive(href)
                    ? 'text-blue-400 bg-blue-600/10'
                    : 'text-slate-400 hover:text-white hover:bg-white/5'
                }`}>
                {label}
                {isActive(href) && (
                  <span className="absolute bottom-0.5 left-1/2 -translate-x-1/2 w-4 h-0.5 bg-blue-500 rounded-full" />
                )}
              </Link>
            ))}
          </nav>

          {/* Right Side */}
          <div className="hidden lg:flex items-center gap-2.5">
            <Link href="/sell"
              className="flex items-center gap-1.5 bg-blue-600 hover:bg-blue-500 text-white
                         text-sm font-semibold px-4 py-2 rounded-xl transition-all
                         shadow-lg shadow-blue-600/25 hover:shadow-blue-500/40">
              <Plus className="w-4 h-4" /> Post Free Ad
            </Link>

            {user ? (
              <div className="relative">
                <button onClick={() => setUserMenu(!userMenu)}
                  className="flex items-center gap-2 bg-[#0b1120] hover:bg-[#111827]
                             border border-[#1a2540] hover:border-blue-600/40
                             rounded-xl px-3 py-2 transition-all">
                  <div className="w-7 h-7 rounded-full bg-gradient-to-br from-blue-500 to-cyan-500
                                  flex items-center justify-center text-xs font-bold text-white">
                    {user.name?.[0]?.toUpperCase()}
                  </div>
                  <span className="text-sm text-white font-medium max-w-[90px] truncate">
                    {user.name?.split(' ')[0]}
                  </span>
                  <ChevronDown className={`w-3.5 h-3.5 text-slate-500 transition-transform ${userMenu ? 'rotate-180' : ''}`} />
                </button>

                {userMenu && (
                  <div className="absolute right-0 top-full mt-2 w-48 bg-[#0b1120]
                                  border border-[#1a2540] rounded-2xl shadow-2xl shadow-blue-950/60
                                  overflow-hidden animate-fade-in">
                    <Link href="/dashboard" className="flex items-center gap-2.5 px-4 py-3 text-sm
                                                       text-slate-300 hover:bg-[#111827] hover:text-white transition-colors">
                      <LayoutDashboard className="w-4 h-4 text-blue-400" /> Dashboard
                    </Link>
                    <Link href="/profile" className="flex items-center gap-2.5 px-4 py-3 text-sm
                                                    text-slate-300 hover:bg-[#111827] hover:text-white transition-colors">
                      <User className="w-4 h-4 text-blue-400" /> Profile
                    </Link>
                    <hr className="border-[#1a2540]" />
                    <button onClick={() => { logout(); setUserMenu(false); }}
                      className="w-full flex items-center gap-2.5 px-4 py-3 text-sm
                                 text-red-400 hover:bg-red-500/10 transition-colors">
                      <LogOut className="w-4 h-4" /> Sign Out
                    </button>
                  </div>
                )}
              </div>
            ) : (
              <Link href="/auth/login"
                className="flex items-center gap-1.5 bg-[#0b1120] hover:bg-[#111827]
                           border border-[#1a2540] hover:border-blue-600/40
                           text-slate-300 hover:text-white text-sm font-medium
                           px-4 py-2 rounded-xl transition-all">
                <User className="w-4 h-4" /> Sign In
              </Link>
            )}
          </div>

          {/* Mobile Toggle */}
          <button onClick={() => setOpen(!open)}
            className="lg:hidden p-2 rounded-xl text-slate-400 hover:text-white hover:bg-[#111827] transition-all">
            {open ? <X className="w-5 h-5" /> : <Menu className="w-5 h-5" />}
          </button>
        </div>
      </div>

      {/* Mobile Menu */}
      {open && (
        <div className="lg:hidden bg-[#05080f]/98 backdrop-blur-xl border-t border-[#1a2540] px-4 py-4 space-y-1">
          {navLinks.map(({ label, href }) => (
            <Link key={href} href={href}
              className={`block px-4 py-3 rounded-xl text-sm font-medium transition-all ${
                isActive(href) ? 'text-blue-400 bg-blue-600/10' : 'text-slate-400 hover:text-white hover:bg-white/5'
              }`}>
              {label}
            </Link>
          ))}
          <div className="pt-3 space-y-2 border-t border-[#1a2540] mt-3">
            <Link href="/sell" className="btn-primary w-full justify-center"><Plus className="w-4 h-4" /> Post Free Ad</Link>
            {user
              ? <button onClick={logout} className="btn-secondary w-full justify-center"><LogOut className="w-4 h-4" /> Sign Out</button>
              : <Link href="/auth/login" className="btn-secondary w-full justify-center"><User className="w-4 h-4" /> Sign In</Link>
            }
          </div>
        </div>
      )}
    </header>
  );
}
