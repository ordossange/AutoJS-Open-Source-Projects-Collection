import { ReactNode, useState, useEffect } from "react";
import { Link, useLocation } from "react-router-dom";
import { Menu, X, ArrowRight, Ship, HelpCircle, MapPin, Mail, Phone } from "lucide-react";

export default function PublicLayout({ children }: { children: ReactNode }) {
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false);
  const [scrolled, setScrolled] = useState(false);
  const location = useLocation();

  useEffect(() => {
    const handleScroll = () => {
      setScrolled(window.scrollY > 20);
    };
    window.addEventListener('scroll', handleScroll);
    return () => window.removeEventListener('scroll', handleScroll);
  }, []);

  useEffect(() => {
    setMobileMenuOpen(false);
    window.scrollTo(0, 0);
  }, [location.pathname]);

  return (
    <div className="min-h-screen bg-[#0A0A0A] flex flex-col font-sans text-[#E0E0E0] selection:bg-[#D4AF37]/30">
      {/* Top Bar */}
      <div className="bg-[#050505] border-b border-white/5 text-white/40 uppercase tracking-[0.2em] text-[9px] py-3 px-8 hidden md:flex justify-between items-center">
        <div className="flex space-x-8">
          <Link to="/shipping" className="hover:text-[#D4AF37] flex items-center space-x-2 transition-colors">
            <Ship className="w-3 h-3" /> <span>Global Shipping</span>
          </Link>
          <Link to="/how-to-buy" className="hover:text-[#D4AF37] flex items-center space-x-2 transition-colors">
            <HelpCircle className="w-3 h-3" /> <span>Methodology</span>
          </Link>
        </div>
        <div className="flex space-x-4">
          <span>EN / USD</span>
        </div>
      </div>

      {/* Main Nav */}
      <header className={`sticky top-0 z-50 transition-all duration-300 ${scrolled ? 'bg-[#0A0A0A]/95 backdrop-blur-md border-b border-white/10 shadow-lg' : 'bg-transparent border-b border-transparent'}`}>
        <div className="max-w-7xl mx-auto px-6 h-24 flex items-center justify-between">
          <Link to="/" className="flex items-center">
            <span className="text-3xl font-bold tracking-tighter text-white">AUTO<span className="text-[#D4AF37]">X</span></span>
          </Link>

          {/* Desktop Nav */}
          <nav className="hidden md:flex space-x-8 items-center h-full">
            <Link to="/" className="text-[10px] uppercase tracking-[0.2em] text-white/70 hover:text-white transition-colors">Home</Link>
            <Link to="/search" className="text-[10px] uppercase tracking-[0.2em] text-white/70 hover:text-white transition-colors">Inventory</Link>
            <Link to="/how-to-buy" className="text-[10px] uppercase tracking-[0.2em] text-white/70 hover:text-white transition-colors">How It Works</Link>
            <Link to="/shipping" className="text-[10px] uppercase tracking-[0.2em] text-white/70 hover:text-white transition-colors">Shipping</Link>
            <Link to="/testimonials" className="text-[10px] uppercase tracking-[0.2em] text-white/70 hover:text-white transition-colors">About Us</Link>
            
            <div className="flex items-center pl-4">
              <Link to="/contact" className="text-[10px] uppercase tracking-widest bg-[#D4AF37] text-black px-6 py-3 rounded-sm hover:bg-white transition-colors font-bold flex items-center space-x-2 shadow-[0_0_15px_rgba(212,175,55,0.15)]">
                <span>Contact Us</span>
              </Link>
            </div>
          </nav>

          {/* Mobile toggle */}
          <button className="md:hidden p-2 text-white/60 hover:text-white transition-colors" onClick={() => setMobileMenuOpen(!mobileMenuOpen)}>
            {mobileMenuOpen ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
          </button>
        </div>

        {/* Mobile Nav */}
        {mobileMenuOpen && (
          <div className="md:hidden bg-[#0A0A0A] border-t border-white/5 p-6 absolute w-full left-0 shadow-2xl h-[calc(100vh-6rem)] overflow-y-auto z-40 flex flex-col">
            <nav className="flex flex-col space-y-6 flex-1">
              <Link to="/" className="text-sm uppercase tracking-[0.2em] text-white/80 hover:text-[#D4AF37]">Home</Link>
              <Link to="/search" className="text-sm uppercase tracking-[0.2em] text-white/80 hover:text-[#D4AF37]">Inventory</Link>
              <Link to="/how-to-buy" className="text-sm uppercase tracking-[0.2em] text-white/80 hover:text-[#D4AF37]">How It Works</Link>
              <Link to="/shipping" className="text-sm uppercase tracking-[0.2em] text-white/80 hover:text-[#D4AF37]">Shipping</Link>
              <Link to="/testimonials" className="text-sm uppercase tracking-[0.2em] text-white/80 hover:text-[#D4AF37]">About Us</Link>
            </nav>
            <div className="pt-8 border-t border-white/5 mt-auto">
              <Link to="/contact" className="flex justify-center items-center text-xs uppercase tracking-[0.2em] bg-[#D4AF37] text-black py-4 rounded-sm font-bold">
                Contact Us
              </Link>
            </div>
          </div>
        )}
      </header>

      <main className="flex-1">
        {children}
      </main>

      {/* Footer */}
      <footer className="bg-[#050505] border-t border-white/5 py-20">
        <div className="max-w-7xl mx-auto px-6 grid grid-cols-1 md:grid-cols-4 gap-12 lg:gap-16">
          <div className="space-y-6">
            <Link to="/" className="inline-block text-3xl font-bold tracking-tighter text-white">AUTO<span className="text-[#D4AF37]">X</span></Link>
            <p className="text-[11px] uppercase tracking-widest text-white/40 leading-relaxed max-w-xs font-light">
              The premier platform for international vehicle curation, auction bidding, and precision global logistics.
            </p>
          </div>
          
          <div className="space-y-6">
            <h4 className="text-[10px] text-[#D4AF37] uppercase tracking-[0.3em] font-bold">Company</h4>
            <ul className="space-y-4 text-[11px] uppercase tracking-widest text-white/40 font-light">
              <li><Link to="/testimonials" className="hover:text-white transition-colors">About Us</Link></li>
              <li><Link to="/how-to-buy" className="hover:text-white transition-colors">How It Works</Link></li>
              <li><Link to="/market-data" className="hover:text-white transition-colors">Market Data</Link></li>
              <li><Link to="/contact" className="hover:text-white transition-colors">Contact</Link></li>
            </ul>
          </div>
          
          <div className="space-y-6">
            <h4 className="text-[10px] text-[#D4AF37] uppercase tracking-[0.3em] font-bold">Services</h4>
            <ul className="space-y-4 text-[11px] uppercase tracking-widest text-white/40 font-light">
              <li><Link to="/search" className="hover:text-white transition-colors">Vehicle Inventory</Link></li>
              <li><Link to="/auctions" className="hover:text-white transition-colors">Auctions & Export</Link></li>
              <li><Link to="/shipping" className="hover:text-white transition-colors">Global Shipping</Link></li>
              <li><Link to="/tracking" className="hover:text-white transition-colors">Live Tracking</Link></li>
            </ul>
          </div>
          
          <div className="space-y-6">
            <h4 className="text-[10px] text-[#D4AF37] uppercase tracking-[0.3em] font-bold">Contact</h4>
            <ul className="space-y-4 text-[11px] uppercase tracking-widest text-white/40 font-light">
              <li className="flex items-start gap-3">
                <MapPin className="w-3.5 h-3.5 text-white/20 mt-0.5 shrink-0" />
                <span>1000 Brickell Ave, Suite 715<br />Miami, FL 33131, USA</span>
              </li>
              <li className="flex items-center gap-3">
                <Mail className="w-3.5 h-3.5 text-white/20 shrink-0" />
                <a href="mailto:export@autox.com" className="hover:text-white transition-colors">export@autox.com</a>
              </li>
              <li className="flex items-center gap-3">
                <Phone className="w-3.5 h-3.5 text-white/20 shrink-0" />
                <a href="tel:+13055550198" className="hover:text-white transition-colors">+1 (305) 555-0198</a>
              </li>
            </ul>
            <div className="pt-4 flex items-center gap-4">
              <Link to="/faq" className="text-[10px] uppercase tracking-widest text-white/30 hover:text-white transition-colors">FAQ</Link>
              <Link to="/terms" className="text-[10px] uppercase tracking-widest text-white/30 hover:text-white transition-colors">Terms</Link>
              <Link to="/admin" className="text-[10px] uppercase tracking-widest text-white/30 hover:text-[#D4AF37] transition-colors flex items-center gap-1">
                <span>Portal</span>
              </Link>
            </div>
          </div>
        </div>
        
        <div className="max-w-7xl mx-auto px-6 mt-20 pt-8 border-t border-white/5 flex flex-col md:flex-row justify-between items-center gap-4 text-[9px] text-white/20 uppercase tracking-[0.4em]">
          <span>© {new Date().getFullYear()} AUTOOXX LOGISTICS & EXPORT</span>
          <div className="flex items-center gap-4">
            <Link to="/admin" className="hover:text-[#D4AF37] transition-colors">Admin Access</Link>
            <span>•</span>
            <span>Global Reach • Precision Logistics</span>
          </div>
        </div>
      </footer>
    </div>
  );
}
