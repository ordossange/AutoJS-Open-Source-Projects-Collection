import React from "react";
import { useState } from "react";
import { useAuth } from "../../contexts/AuthContext";
import { User, Mail, Lock, CheckCircle2 } from "lucide-react";

export default function Settings() {
  const { profile, user } = useAuth();
  const [success, setSuccess] = useState(false);

  const handleSave = (e: React.FormEvent) => {
    e.preventDefault();
    setSuccess(true);
    setTimeout(() => setSuccess(false), 3000);
  };

  return (
    <div className="space-y-10">
      <div>
        <h1 className="text-3xl font-light text-white tracking-tighter mb-2">Account Identity</h1>
        <p className="text-white/40 text-sm font-light">Manage your corporate credentials and contact information.</p>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        <div className="lg:col-span-2 space-y-6">
          <form onSubmit={handleSave} className="bg-[#111] border border-white/5 rounded-sm p-10">
            <h2 className="text-[11px] uppercase tracking-[0.2em] text-[#D4AF37] mb-8">Personal Information</h2>
            
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-6 mb-6">
              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">First Name</label>
                <input type="text" defaultValue={profile?.firstName || ""} className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none" />
              </div>
              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Last Name</label>
                <input type="text" defaultValue={profile?.lastName || ""} className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none" />
              </div>
            </div>

            <div className="mb-6">
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Corporate Entity / Dealership</label>
              <input type="text" defaultValue={profile?.company || ""} className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-4 px-4 font-light focus:border-[#D4AF37]/50 focus:outline-none" />
            </div>

            <div className="mb-8">
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-3">Contact Email</label>
              <input type="email" disabled defaultValue={user?.email || ""} className="w-full bg-[#050505] border border-white/5 text-white/40 rounded-sm py-4 px-4 font-light cursor-not-allowed" />
              <p className="text-[9px] uppercase tracking-widest text-white/30 mt-3">Email address is tied to your secure authentication key.</p>
            </div>

            <div className="flex items-center space-x-6">
              <button type="submit" className="bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-10 py-5 rounded-sm transition-colors">
                Save Updates
              </button>
              {success && (
                <span className="text-[#D4AF37] text-[10px] uppercase tracking-widest flex items-center">
                  <CheckCircle2 className="w-4 h-4 mr-2" /> Identity Updated
                </span>
              )}
            </div>
          </form>

          <div className="bg-[#111] border border-white/5 rounded-sm p-10">
            <h2 className="text-[11px] uppercase tracking-[0.2em] text-red-500 mb-6">Danger Zone</h2>
            <p className="text-white/40 font-light text-sm mb-6">Permanently remove your identity and data from the network.</p>
            <button className="bg-transparent border border-red-500/30 text-red-500 hover:bg-red-500 hover:text-white font-bold text-[10px] uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
              Delete Account
            </button>
          </div>
        </div>

        <div className="space-y-6">
          <div className="bg-[#111] border border-white/5 rounded-sm p-8 text-center">
            <div className="w-20 h-20 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-6">
              <User className="w-8 h-8 text-white/20" />
            </div>
            <h3 className="text-xl font-serif italic text-white mb-2">{profile?.firstName} {profile?.lastName}</h3>
            <p className="text-white/40 text-sm font-light mb-6">{profile?.company || 'Independent Buyer'}</p>
            <div className="border-t border-white/5 pt-6 flex justify-between text-[10px] uppercase tracking-widest">
              <span className="text-white/30">Status</span>
              <span className="text-green-400">Verified</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
