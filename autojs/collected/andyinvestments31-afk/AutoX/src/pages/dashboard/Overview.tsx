import { useAuth } from "../../contexts/AuthContext";
import { Link } from "react-router-dom";
import { ShoppingCart, Gavel, Wallet, Search } from "lucide-react";

export default function DashboardOverview() {
  const { profile } = useAuth();

  return (
    <div className="space-y-12">
      <div>
        <div className="flex items-center gap-3 mb-4">
          <div className="h-[1px] w-6 bg-[#D4AF37]"></div>
          <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Portal</span>
        </div>
        <h1 className="text-4xl md:text-5xl font-light text-white tracking-tighter">Welcome back, <span className="font-serif italic text-[#D4AF37]">{profile?.firstName || 'Client'}</span></h1>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        {/* Stat Cards */}
        <div className="bg-[#111] border border-white/5 rounded-sm p-8">
          <div className="flex items-center justify-between mb-8">
            <h3 className="text-[10px] uppercase tracking-[0.2em] text-white/40">Active Bids</h3>
            <div className="p-3 bg-white/5 rounded-sm border border-white/10 text-white/50"><Gavel className="w-5 h-5" /></div>
          </div>
          <div className="text-5xl font-light text-white tracking-tighter">0</div>
        </div>
        
        <div className="bg-[#111] border border-white/5 rounded-sm p-8">
          <div className="flex items-center justify-between mb-8">
            <h3 className="text-[10px] uppercase tracking-[0.2em] text-white/40">Purchases</h3>
            <div className="p-3 bg-white/5 rounded-sm border border-white/10 text-white/50"><ShoppingCart className="w-5 h-5" /></div>
          </div>
          <div className="text-5xl font-light text-white tracking-tighter">0</div>
        </div>

        <div className="bg-[#111] border border-white/5 rounded-sm p-8">
          <div className="flex items-center justify-between mb-8">
            <h3 className="text-[10px] uppercase tracking-[0.2em] text-white/40">Deposit Balance</h3>
            <div className="p-3 bg-white/5 rounded-sm border border-white/10 text-white/50"><Wallet className="w-5 h-5" /></div>
          </div>
          <div className="text-5xl font-light text-[#D4AF37] tracking-tighter">$0<span className="text-2xl text-white/20">.00</span></div>
          <div className="mt-6">
            <Link to="/dashboard/deposits" className="text-[9px] uppercase tracking-[0.2em] text-[#D4AF37] hover:text-white transition-colors border-b border-[#D4AF37]/30 hover:border-white pb-1">Fund Account</Link>
          </div>
        </div>
      </div>

      {/* Quick Actions */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="bg-[#050505] border border-[#D4AF37]/20 rounded-sm p-10 relative overflow-hidden group">
          <div className="absolute top-0 right-0 p-8 opacity-5 group-hover:opacity-10 transition-opacity">
             <Search className="w-32 h-32 text-[#D4AF37]" />
          </div>
          <h3 className="text-2xl font-light text-white mb-3">Explore Inventory</h3>
          <p className="text-white/40 font-light text-sm mb-8 max-w-sm">Browse our curated collection of clean and salvage title vehicles.</p>
          <Link to="/search" className="inline-block bg-[#D4AF37] text-black hover:bg-white text-[10px] font-bold uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
            View Collection
          </Link>
        </div>

        <div className="bg-[#111] border border-white/5 rounded-sm p-10">
          <h3 className="text-2xl font-light text-white mb-3">Identity Settings</h3>
          <p className="text-white/40 font-light text-sm mb-8">Update your profile, documentation, and communication preferences.</p>
          <Link to="/dashboard/settings" className="inline-block bg-transparent border border-white/20 text-white hover:bg-white hover:text-black text-[10px] font-bold uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
            Manage Identity
          </Link>
        </div>
      </div>
    </div>
  );
}
