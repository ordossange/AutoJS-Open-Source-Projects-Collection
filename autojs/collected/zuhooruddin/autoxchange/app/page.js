'use client';
import { useState, useEffect } from 'react';
import Link from 'next/link';
import { useRouter } from 'next/navigation';
import {
  Search, Car, Bike, Wrench, Shield, Star, ChevronRight,
  ArrowRight, MapPin, TrendingUp, Users, Award, Zap, CheckCircle
} from 'lucide-react';
import { getFeaturedCars, getFeaturedBikes, getFeaturedBlogs } from '@/lib/api';
import CarCard from '@/components/CarCard';

const CITIES    = ['Karachi','Lahore','Islamabad','Rawalpindi','Faisalabad','Multan','Peshawar','Quetta'];
const CAR_MAKES = ['Toyota','Honda','Suzuki','Hyundai','KIA','Mitsubishi','BMW','Mercedes-Benz','Audi','Nissan'];

const STATS = [
  { label: 'Active Listings', value: '25,000+', icon: Car },
  { label: 'Verified Dealers', value: '1,200+', icon: Award },
  { label: 'Happy Users',     value: '500K+',   icon: Users },
  { label: 'Cities Covered',  value: '50+',      icon: MapPin },
];

const SERVICES = [
  { icon: Car,    title: 'Buy & Sell Cars',    desc: 'Browse thousands of verified car listings or sell yours fast.',  href: '/cars',        color: 'blue' },
  { icon: Bike,   title: 'Bikes Marketplace',  desc: 'New and used bikes from top brands across all Pakistan.',        href: '/bikes',       color: 'cyan' },
  { icon: Wrench, title: 'Auto Parts',         desc: 'Genuine & aftermarket parts for every make and model.',          href: '/parts',       color: 'indigo' },
  { icon: Shield, title: 'Car Inspections',    desc: 'Certified engineer inspections before you buy or sell.',         href: '/inspections', color: 'blue' },
  { icon: Star,   title: 'Dealer Profiles',    desc: 'Connect with trusted dealers and explore their full inventory.', href: '/dealers',     color: 'cyan' },
  { icon: Zap,    title: 'Instant Price Check',desc: 'Real-time market value for any vehicle in Pakistan.',            href: '/cars',        color: 'indigo' },
];

const colorMap = {
  blue:   { ring: 'border-blue-600/30 hover:border-blue-500/60',   icon: 'text-blue-400',   bg: 'bg-blue-600/10',   glow: 'hover:shadow-blue-600/10' },
  cyan:   { ring: 'border-cyan-500/30 hover:border-cyan-400/60',   icon: 'text-cyan-400',   bg: 'bg-cyan-500/10',   glow: 'hover:shadow-cyan-500/10' },
  indigo: { ring: 'border-indigo-500/30 hover:border-indigo-400/60',icon: 'text-indigo-400', bg: 'bg-indigo-500/10', glow: 'hover:shadow-indigo-500/10' },
};

export default function HomePage() {
  const router = useRouter();
  const [searchType, setSearchType] = useState('cars');
  const [searchMake, setSearchMake] = useState('');
  const [searchCity, setSearchCity] = useState('');
  const [featuredCars,  setFeaturedCars]  = useState([]);
  const [featuredBikes, setFeaturedBikes] = useState([]);
  const [blogs,         setBlogs]         = useState([]);
  const [loading,       setLoading]       = useState(true);

  useEffect(() => {
    Promise.all([getFeaturedCars(), getFeaturedBikes(), getFeaturedBlogs()])
      .then(([c, b, bl]) => {
        setFeaturedCars(c.data.cars   || []);
        setFeaturedBikes(b.data.bikes || []);
        setBlogs(bl.data.blogs        || []);
      })
      .catch(() => {})
      .finally(() => setLoading(false));
  }, []);

  const handleSearch = (e) => {
    e.preventDefault();
    const p = new URLSearchParams();
    if (searchMake) p.set('make', searchMake);
    if (searchCity) p.set('city', searchCity);
    router.push(`/${searchType}?${p.toString()}`);
  };

  return (
    <div className="bg-[#05080f]">

      {/* ═══════════════════════════════ HERO ═══════════════════════════════ */}
      <section className="relative min-h-screen flex items-center justify-center overflow-hidden">

        {/* Background layers */}
        <div className="absolute inset-0 pointer-events-none">
          {/* Deep radial glows */}
          <div className="absolute top-0 left-1/2 -translate-x-1/2 w-[900px] h-[500px]
                          bg-blue-600/10 blur-[120px] rounded-full" />
          <div className="absolute bottom-0 right-0 w-[600px] h-[400px]
                          bg-cyan-500/6 blur-[100px] rounded-full" />
          {/* Grid */}
          <div className="absolute inset-0 hero-grid opacity-100" />
          {/* Vignette */}
          <div className="absolute inset-0 bg-gradient-to-b from-[#05080f] via-transparent to-[#05080f]" />
        </div>

        <div className="relative max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 pt-28 pb-16 text-center">

          {/* Pill badge */}
          <div className="inline-flex items-center gap-2 bg-blue-600/10 border border-blue-600/25
                          rounded-full px-4 py-2 text-blue-400 text-sm font-medium mb-8">
            <span className="w-1.5 h-1.5 rounded-full bg-blue-400 animate-pulse" />
            Pakistan's #1 Automobile Marketplace
          </div>

          {/* Headline */}
          <h1 className="text-5xl sm:text-6xl md:text-7xl lg:text-8xl font-display font-bold
                         text-white leading-[1.05] tracking-tight mb-6">
            Find Your
            <br />
            <span className="text-transparent bg-clip-text
                             bg-gradient-to-r from-blue-400 via-cyan-400 to-blue-300">
              Perfect Drive
            </span>
          </h1>

          <p className="text-slate-400 text-lg md:text-xl max-w-2xl mx-auto mb-12 leading-relaxed">
            Buy &amp; sell cars, bikes, and auto parts across Pakistan.
            Verified listings, expert inspections, and trusted dealers — all in one place.
          </p>

          {/* ── Search Box ── */}
          <div className="max-w-3xl mx-auto">
            <div className="bg-[#0b1120]/90 backdrop-blur-xl border border-[#1a2540]
                            rounded-2xl p-2.5 shadow-2xl shadow-blue-950/50">
              {/* Type tabs */}
              <div className="flex gap-1 mb-3 px-1">
                {[
                  { id: 'cars',  label: 'Cars',  icon: Car },
                  { id: 'bikes', label: 'Bikes', icon: Bike },
                  { id: 'parts', label: 'Parts', icon: Wrench },
                ].map(({ id, label, icon: Icon }) => (
                  <button key={id} onClick={() => setSearchType(id)}
                    className={`flex items-center gap-1.5 px-5 py-2 rounded-xl text-sm font-semibold transition-all ${
                      searchType === id
                        ? 'bg-blue-600 text-white shadow-lg shadow-blue-600/30'
                        : 'text-slate-500 hover:text-slate-300 hover:bg-white/5'
                    }`}>
                    <Icon className="w-4 h-4" /> {label}
                  </button>
                ))}
              </div>

              <form onSubmit={handleSearch} className="flex flex-col sm:flex-row gap-2">
                <select value={searchMake} onChange={e => setSearchMake(e.target.value)}
                  className="flex-1 input-field text-sm py-3">
                  <option value="">All Makes</option>
                  {CAR_MAKES.map(m => <option key={m} value={m}>{m}</option>)}
                </select>
                <select value={searchCity} onChange={e => setSearchCity(e.target.value)}
                  className="flex-1 input-field text-sm py-3">
                  <option value="">All Cities</option>
                  {CITIES.map(c => <option key={c} value={c}>{c}</option>)}
                </select>
                <button type="submit"
                  className="flex items-center justify-center gap-2 bg-blue-600 hover:bg-blue-500
                             text-white font-bold px-7 py-3 rounded-xl transition-all
                             shadow-lg shadow-blue-600/30 hover:shadow-blue-500/50 sm:w-auto w-full">
                  <Search className="w-4 h-4" /> Search
                </button>
              </form>
            </div>

            {/* Quick searches */}
            <div className="flex flex-wrap justify-center gap-2 mt-5">
              {['Toyota Corolla','Honda Civic','Suzuki Alto','Honda CD 70'].map(q => (
                <button key={q}
                  onClick={() => setSearchMake(q.split(' ')[0])}
                  className="text-xs bg-[#0b1120]/80 hover:bg-blue-600/10 border border-[#1a2540]
                             hover:border-blue-600/30 text-slate-500 hover:text-blue-400
                             px-3 py-1.5 rounded-full transition-all duration-200">
                  {q}
                </button>
              ))}
            </div>
          </div>

          {/* Stats row */}
          <div className="grid grid-cols-2 md:grid-cols-4 gap-3 max-w-3xl mx-auto mt-16">
            {STATS.map(({ label, value, icon: Icon }) => (
              <div key={label}
                className="bg-white/[0.03] backdrop-blur-md border border-white/[0.06]
                           rounded-2xl p-4 text-center">
                <Icon className="w-5 h-5 text-blue-500 mx-auto mb-2" />
                <p className="text-white font-display font-bold text-xl">{value}</p>
                <p className="text-slate-600 text-xs mt-0.5">{label}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* ═══════════════════════════ SERVICES ═══════════════════════════════ */}
      <section className="py-24 px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto">
        <div className="text-center mb-14">
          <p className="text-blue-500 text-xs font-bold uppercase tracking-widest mb-3">
            Everything You Need
          </p>
          <h2 className="section-title">Complete Automotive Platform</h2>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          {SERVICES.map(({ icon: Icon, title, desc, href, color }) => {
            const c = colorMap[color];
            return (
              <Link key={title} href={href}
                className={`group relative bg-[#0b1120] border ${c.ring}
                            rounded-2xl p-6 transition-all duration-300
                            hover:-translate-y-1 hover:shadow-xl ${c.glow}`}>
                <div className={`w-12 h-12 rounded-xl ${c.bg} flex items-center justify-center mb-5
                                group-hover:scale-110 transition-transform duration-300`}>
                  <Icon className={`w-6 h-6 ${c.icon}`} />
                </div>
                <h3 className="text-white font-display font-bold text-lg mb-2">{title}</h3>
                <p className="text-slate-500 text-sm leading-relaxed mb-5">{desc}</p>
                <span className={`flex items-center gap-1 text-sm font-semibold ${c.icon}
                                 group-hover:gap-2 transition-all`}>
                  Explore <ChevronRight className="w-4 h-4" />
                </span>
              </Link>
            );
          })}
        </div>
      </section>

      {/* ══════════════════════════ FEATURED CARS ════════════════════════════ */}
      <section className="py-20 px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto">
        <div className="flex items-end justify-between mb-10">
          <div>
            <p className="text-blue-500 text-xs font-bold uppercase tracking-widest mb-2">Top Picks</p>
            <h2 className="section-title">Featured Cars</h2>
          </div>
          <Link href="/cars?featured=true" className="btn-outline py-2 text-sm">
            View All <ArrowRight className="w-4 h-4" />
          </Link>
        </div>

        {loading ? (
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            {[...Array(8)].map((_, i) => (
              <div key={i} className="bg-[#0b1120] border border-[#1a2540] rounded-2xl animate-pulse">
                <div className="aspect-[16/10] bg-[#111827] rounded-t-2xl" />
                <div className="p-4 space-y-2">
                  <div className="h-4 bg-[#111827] rounded w-3/4" />
                  <div className="h-3 bg-[#111827] rounded w-1/2" />
                </div>
              </div>
            ))}
          </div>
        ) : (
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            {featuredCars.slice(0, 8).map(car => <CarCard key={car._id} car={car} />)}
          </div>
        )}
      </section>

      {/* ══════════════════════════ CTA BANNER ═══════════════════════════════ */}
      <section className="px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto py-6">
        <div className="relative overflow-hidden rounded-3xl
                        bg-gradient-to-br from-blue-700 via-blue-600 to-indigo-700 p-10 md:p-14">
          {/* Decorative blobs */}
          <div className="absolute -top-16 -right-16 w-64 h-64 bg-white/5 rounded-full" />
          <div className="absolute -bottom-10 -left-10 w-48 h-48 bg-black/10 rounded-full" />
          <div className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2
                          w-full h-full bg-[radial-gradient(ellipse_at_center,_rgba(6,182,212,0.15)_0%,_transparent_70%)]" />

          <div className="relative flex flex-col md:flex-row items-center justify-between gap-8">
            <div>
              <h2 className="text-white font-display font-bold text-3xl md:text-4xl mb-3">
                Ready to Sell Your Car?
              </h2>
              <p className="text-blue-100 text-lg max-w-md">
                Post your listing in minutes and reach thousands of genuine buyers across Pakistan.
              </p>
              <div className="flex flex-wrap gap-3 mt-5">
                {['Free to list','Reach 500K+ buyers','WhatsApp integration'].map(f => (
                  <span key={f} className="flex items-center gap-1.5 text-blue-100 text-sm">
                    <CheckCircle className="w-4 h-4 text-cyan-300" /> {f}
                  </span>
                ))}
              </div>
            </div>
            <div className="flex flex-col sm:flex-row gap-3 flex-shrink-0">
              <Link href="/sell"
                className="bg-white text-blue-700 hover:bg-blue-50 font-bold px-8 py-4
                           rounded-xl transition-all shadow-xl inline-flex items-center gap-2">
                <Car className="w-5 h-5" /> Sell Now — Free
              </Link>
              <Link href="/inspections"
                className="bg-blue-500/30 hover:bg-blue-500/50 text-white font-semibold
                           px-8 py-4 rounded-xl border border-white/20 transition-all
                           inline-flex items-center gap-2">
                <Shield className="w-5 h-5" /> Book Inspection
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* ══════════════════════════ FEATURED BIKES ═══════════════════════════ */}
      {!loading && featuredBikes.length > 0 && (
        <section className="py-20 px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto">
          <div className="flex items-end justify-between mb-10">
            <div>
              <p className="text-cyan-500 text-xs font-bold uppercase tracking-widest mb-2">Two Wheelers</p>
              <h2 className="section-title">Featured Bikes</h2>
            </div>
            <Link href="/bikes" className="btn-outline py-2 text-sm">
              View All <ArrowRight className="w-4 h-4" />
            </Link>
          </div>
          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            {featuredBikes.slice(0, 4).map(bike => <CarCard key={bike._id} car={bike} type="bike" />)}
          </div>
        </section>
      )}

      {/* ══════════════════════════ BLOG PREVIEW ═════════════════════════════ */}
      {!loading && blogs.length > 0 && (
        <section className="py-20 px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto">
          <div className="flex items-end justify-between mb-10">
            <div>
              <p className="text-blue-500 text-xs font-bold uppercase tracking-widest mb-2">Expert Insights</p>
              <h2 className="section-title">Latest from the Blog</h2>
            </div>
            <Link href="/blogs" className="btn-outline py-2 text-sm">
              View All <ArrowRight className="w-4 h-4" />
            </Link>
          </div>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            {blogs.slice(0, 3).map(blog => (
              <Link key={blog._id} href={`/blogs/${blog.slug}`}
                className="group bg-[#0b1120] border border-[#1a2540] rounded-2xl overflow-hidden
                           hover:border-blue-600/40 hover:-translate-y-1 transition-all duration-300">
                <div className="aspect-[16/9] overflow-hidden relative">
                  <img
                    src={blog.coverImage || `https://source.unsplash.com/600x338/?car&sig=${blog._id}`}
                    alt={blog.title}
                    className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                  />
                  <span className="absolute top-3 left-3 text-xs font-semibold px-2.5 py-1
                                   rounded-full bg-blue-600/90 text-white">
                    {blog.category}
                  </span>
                </div>
                <div className="p-5">
                  <h3 className="text-white font-semibold text-base leading-snug mb-2
                                 group-hover:text-blue-400 transition-colors line-clamp-2">
                    {blog.title}
                  </h3>
                  <p className="text-slate-500 text-sm line-clamp-2 mb-3">{blog.excerpt}</p>
                  <div className="flex items-center gap-2 text-xs text-slate-600">
                    <span>{blog.readTime} min read</span>
                    <span>·</span>
                    <span>{blog.views} views</span>
                  </div>
                </div>
              </Link>
            ))}
          </div>
        </section>
      )}

      {/* ══════════════════════════ TRUST SECTION ════════════════════════════ */}
      <section className="py-20 px-4 sm:px-6 lg:px-8 max-w-7xl mx-auto">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-5">
          {[
            { icon: Shield,     title: 'Verified Listings',  desc: 'Every listing passes our verification process. Buy with confidence knowing details are accurate.' },
            { icon: TrendingUp, title: 'Best Market Prices', desc: 'Our price intelligence ensures you always get fair value whether buying or selling your vehicle.' },
            { icon: Users,      title: 'Largest Community',  desc: 'Join 500,000+ active users across Pakistan making smart automobile decisions every day.' },
          ].map(({ icon: Icon, title, desc }) => (
            <div key={title}
              className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-8 text-center
                         hover:border-blue-600/30 transition-all duration-300">
              <div className="w-14 h-14 rounded-2xl bg-blue-600/10 border border-blue-600/20
                              flex items-center justify-center mx-auto mb-5">
                <Icon className="w-7 h-7 text-blue-400" />
              </div>
              <h3 className="text-white font-display font-bold text-lg mb-3">{title}</h3>
              <p className="text-slate-500 text-sm leading-relaxed">{desc}</p>
            </div>
          ))}
        </div>
      </section>

    </div>
  );
}
