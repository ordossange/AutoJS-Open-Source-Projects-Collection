import React from "react";
import { useState } from "react";
import { Link, useNavigate, useLocation } from "react-router-dom";
import { useAuth } from "../contexts/AuthContext";
import { Mail, Lock, ArrowRight, AlertCircle } from "lucide-react";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();

  const from = location.state?.from?.pathname || "/dashboard";

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setError("");
      setLoading(true);
      await login(email, password);
      navigate(from, { replace: true });
    } catch (err: any) {
      setError("Failed to sign in. Please check your credentials.");
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-[80vh] flex bg-[#0A0A0A]">
      <div className="flex-1 flex items-center justify-center p-6">
        <div className="w-full max-w-md">
          <div className="mb-12">
            <Link to="/" className="inline-block mb-8">
              <span className="text-2xl font-bold tracking-tighter text-white">AUTO<span className="text-[#D4AF37]">X</span></span>
            </Link>
            <h1 className="text-4xl font-light tracking-tighter text-white mb-3">Authenticate</h1>
            <p className="text-white/40 font-light">Access your curation portal and logistics center.</p>
          </div>

          {error && (
            <div className="bg-red-500/10 border border-red-500/20 text-red-400 px-4 py-4 rounded-sm flex items-start mb-8 text-sm font-light">
              <AlertCircle className="w-5 h-5 mr-3 flex-shrink-0 mt-0.5" />
              <span>{error}</span>
            </div>
          )}

          <form onSubmit={handleSubmit} className="space-y-6">
            <div className="space-y-2">
              <label className="block text-[10px] uppercase tracking-widest text-white/50">Email Address</label>
              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                  <Mail className="h-4 w-4 text-white/20" />
                </div>
                <input
                  type="email"
                  required
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  className="w-full pl-12 pr-4 py-4 bg-[#111] border border-white/10 rounded-sm text-white focus:border-[#D4AF37]/50 focus:ring-1 focus:ring-[#D4AF37]/50 outline-none transition-all font-light"
                  placeholder="Enter your email"
                />
              </div>
            </div>

            <div className="space-y-2">
              <div className="flex items-center justify-between">
                <label className="block text-[10px] uppercase tracking-widest text-white/50">Security Key</label>
                <Link to="/forgot-password" className="text-[10px] uppercase tracking-widest text-[#D4AF37] hover:text-white transition-colors">Recover</Link>
              </div>
              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-4 flex items-center pointer-events-none">
                  <Lock className="h-4 w-4 text-white/20" />
                </div>
                <input
                  type="password"
                  required
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  className="w-full pl-12 pr-4 py-4 bg-[#111] border border-white/10 rounded-sm text-white focus:border-[#D4AF37]/50 focus:ring-1 focus:ring-[#D4AF37]/50 outline-none transition-all font-light tracking-widest"
                  placeholder="••••••••"
                />
              </div>
            </div>

            <button
              type="submit"
              disabled={loading}
              className="w-full bg-[#D4AF37] hover:bg-white text-black py-4 rounded-sm font-bold text-[10px] uppercase tracking-widest transition-colors flex justify-center items-center disabled:opacity-50 mt-8"
            >
              {loading ? "Authenticating..." : <>Access Portal <ArrowRight className="ml-2 w-4 h-4" /></>}
            </button>
          </form>

          <p className="mt-8 text-center text-xs text-white/40 font-light">
            Don't have an account? <Link to="/register" className="text-[#D4AF37] hover:text-white font-medium border-b border-[#D4AF37]/30 pb-0.5">Register here</Link>
          </p>
        </div>
      </div>
      
      <div className="hidden lg:block lg:w-1/2 relative border-l border-white/5">
        <img
          src="https://images.unsplash.com/photo-1503376760302-86f1e18d6db9?ixlib=rb-4.0.3&auto=format&fit=crop&w=1600&q=80"
          alt="Luxury Vehicle"
          className="absolute inset-0 h-full w-full object-cover mix-blend-luminosity opacity-40"
        />
        <div className="absolute inset-0 bg-gradient-to-r from-[#0A0A0A] to-transparent"></div>
        <div className="absolute bottom-20 left-20 max-w-md">
          <div className="h-[1px] w-12 bg-[#D4AF37] mb-6"></div>
          <h2 className="text-4xl font-light text-white mb-4 tracking-tighter">Enter the <span className="font-serif italic text-[#D4AF37]">Network</span></h2>
          <p className="text-white/50 font-light leading-relaxed">Direct access to North American wholesale vehicle markets and global routing architecture.</p>
        </div>
      </div>
    </div>
  );
}
