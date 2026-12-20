import { Heart } from "lucide-react";
import { Link } from "react-router-dom";

export default function Watchlist() {
  return (
    <div className="space-y-10">
      <div>
        <h1 className="text-3xl font-light text-white tracking-tighter mb-2">My Watchlist</h1>
        <p className="text-white/40 text-sm font-light">Monitor specific inventory lots for price drops or upcoming auction events.</p>
      </div>

      <div className="bg-[#111] border border-white/5 rounded-sm p-16 text-center">
        <div className="w-16 h-16 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-6">
          <Heart className="w-6 h-6 text-white/30" />
        </div>
        <h3 className="text-2xl font-serif italic text-white mb-3">No tracking items</h3>
        <p className="text-white/40 font-light mb-8 max-w-sm mx-auto">You haven't added any vehicles to your watchlist. Browse inventory to start monitoring lots.</p>
        <Link to="/search" className="inline-block bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
          Browse Inventory
        </Link>
      </div>
    </div>
  );
}
