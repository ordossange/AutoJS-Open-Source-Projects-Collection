import React, { useState } from "react";
import { 
  Settings, 
  Mail, 
  Database, 
  ShieldCheck, 
  Sparkles, 
  CheckCircle2, 
  AlertCircle, 
  Save, 
  Server, 
  ExternalLink,
  Globe
} from "lucide-react";
import { seedDatabase } from "../../lib/seed";
import { useAuth } from "../../contexts/AuthContext";

export default function AdminSettings() {
  const { user, profile } = useAuth();
  const [contactEmail, setContactEmail] = useState("andyinvestments31@gmail.com");
  const [resendApiKey, setResendApiKey] = useState("");
  const [saved, setSaved] = useState(false);
  const [seeding, setSeeding] = useState(false);
  const [seedSuccess, setSeedSuccess] = useState(false);

  const handleSaveSettings = (e: React.FormEvent) => {
    e.preventDefault();
    localStorage.setItem("autox_admin_contact_email", contactEmail);
    setSaved(true);
    setTimeout(() => setSaved(false), 3000);
  };

  const handleRunSeed = async () => {
    if (!confirm("This will seed realistic vehicles with HD images and full specifications into your database. Proceed?")) return;
    setSeeding(true);
    setSeedSuccess(false);
    try {
      await seedDatabase();
      setSeedSuccess(true);
    } catch (err) {
      console.error("Seeding error:", err);
      alert("Failed to seed database.");
    } finally {
      setSeeding(false);
    }
  };

  return (
    <div className="p-6 md:p-10 space-y-10 max-w-5xl mx-auto">
      {/* Header */}
      <div className="pb-6 border-b border-white/10">
        <div className="flex items-center gap-2 mb-1">
          <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.3em]">
            System Configuration
          </span>
        </div>
        <h1 className="text-3xl font-light text-white tracking-tight">
          Platform Settings & Integration
        </h1>
        <p className="text-xs text-white/40 mt-1">
          Configure notification dispatch, administrator access, and data infrastructure.
        </p>
      </div>

      {saved && (
        <div className="p-4 bg-green-950/40 border border-green-500/30 rounded-sm flex items-center gap-3 text-green-200 text-xs">
          <CheckCircle2 className="w-4 h-4 text-green-400 flex-shrink-0" />
          <span>Platform preferences updated successfully.</span>
        </div>
      )}

      {seedSuccess && (
        <div className="p-4 bg-green-950/40 border border-green-500/30 rounded-sm flex items-center gap-3 text-green-200 text-xs">
          <CheckCircle2 className="w-4 h-4 text-green-400 flex-shrink-0" />
          <span>Vehicle catalog populated with rich demonstration records.</span>
        </div>
      )}

      <div className="space-y-8">
        {/* Section 1: Lead Notification Dispatch */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-6">
          <div className="flex items-center gap-2 border-b border-white/5 pb-3">
            <Mail className="w-4 h-4 text-[#D4AF37]" />
            <h2 className="text-sm font-medium text-white uppercase tracking-widest">
              Notification & Lead Routing
            </h2>
          </div>

          <form onSubmit={handleSaveSettings} className="space-y-4">
            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">
                Primary Contact & Notification Recipient
              </label>
              <input
                type="email"
                required
                value={contactEmail}
                onChange={(e) => setContactEmail(e.target.value)}
                placeholder="andyinvestments31@gmail.com"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs font-mono focus:border-[#D4AF37] focus:outline-none"
              />
              <p className="text-[10px] text-white/40 mt-1.5">
                All visitor enquiries from vehicle modals and contact forms will be indexed in the dashboard and routed to this address.
              </p>
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">
                Optional Resend API Key (for Direct Serverless Email)
              </label>
              <input
                type="password"
                value={resendApiKey}
                onChange={(e) => setResendApiKey(e.target.value)}
                placeholder="re_xxxxxxxxxxxxxxxxxxxx"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs font-mono focus:border-[#D4AF37] focus:outline-none"
              />
              <p className="text-[10px] text-white/40 mt-1.5">
                Configurable via Netlify environment variables as <code className="text-[#D4AF37]">RESEND_API_KEY</code>.
              </p>
            </div>

            <div className="pt-2">
              <button
                type="submit"
                className="bg-[#D4AF37] hover:bg-white text-black px-6 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-2"
              >
                <Save className="w-4 h-4" />
                Save Notification Settings
              </button>
            </div>
          </form>
        </div>

        {/* Section 2: Deployment & Infrastructure */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-4">
          <div className="flex items-center gap-2 border-b border-white/5 pb-3">
            <Server className="w-4 h-4 text-[#D4AF37]" />
            <h2 className="text-sm font-medium text-white uppercase tracking-widest">
              Deployment & Host Architecture
            </h2>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4 text-xs">
            <div className="p-4 bg-[#0A0A0A] border border-white/5 rounded-sm">
              <div className="text-[10px] uppercase tracking-widest text-white/40 mb-1">Production Host</div>
              <div className="text-white font-medium">Netlify (GitHub Pipeline)</div>
              <div className="text-[11px] text-[#D4AF37] mt-1 font-mono">autooxx.netlify.app</div>
            </div>

            <div className="p-4 bg-[#0A0A0A] border border-white/5 rounded-sm">
              <div className="text-[10px] uppercase tracking-widest text-white/40 mb-1">Active Database & Auth</div>
              <div className="text-white font-medium">Cloud Firestore & Firebase Auth</div>
              <div className="text-[11px] text-green-400 mt-1 flex items-center gap-1">
                <span className="w-2 h-2 rounded-full bg-green-500"></span> Connected & Synchronized
              </div>
            </div>
          </div>
        </div>

        {/* Section 3: Data Management */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-4">
          <div className="flex items-center gap-2 border-b border-white/5 pb-3">
            <Database className="w-4 h-4 text-[#D4AF37]" />
            <h2 className="text-sm font-medium text-white uppercase tracking-widest">
              Catalog Utilities & Seeding
            </h2>
          </div>

          <p className="text-xs text-white/60 leading-relaxed">
            Need to populate your inventory with high-grade European, American, and Japanese vehicle inventory with clean title & salvage tags?
          </p>

          <div>
            <button
              onClick={handleRunSeed}
              disabled={seeding}
              className="border border-[#D4AF37] text-[#D4AF37] hover:bg-[#D4AF37] hover:text-black px-6 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-2 disabled:opacity-50"
            >
              <Sparkles className="w-4 h-4" />
              <span>{seeding ? "Populating Database..." : "Seed Rich Sample Vehicles"}</span>
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}
