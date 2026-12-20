import { Bell } from "lucide-react";

export default function Notifications() {
  return (
    <div className="space-y-10">
      <div className="flex justify-between items-end">
        <div>
          <h1 className="text-3xl font-light text-white tracking-tighter mb-2">Notifications</h1>
          <p className="text-white/40 text-sm font-light">System alerts, outbid warnings, and logistics updates.</p>
        </div>
        <button className="text-[9px] uppercase tracking-widest text-[#D4AF37] hover:text-white transition-colors">
          Mark All Read
        </button>
      </div>

      <div className="bg-[#111] border border-white/5 rounded-sm p-16 text-center">
        <div className="w-16 h-16 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-6">
          <Bell className="w-6 h-6 text-white/30" />
        </div>
        <h3 className="text-2xl font-serif italic text-white mb-3">All Caught Up</h3>
        <p className="text-white/40 font-light max-w-sm mx-auto">You have no unread notifications at this time.</p>
      </div>
    </div>
  );
}
