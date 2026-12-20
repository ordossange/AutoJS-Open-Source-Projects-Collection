import React from "react";
import { useState } from "react";
import { Link } from "react-router-dom";
import { auth } from "../lib/firebase";
import { sendPasswordResetEmail } from "firebase/auth";
import { Mail, ArrowRight, AlertCircle, CheckCircle2 } from "lucide-react";
import { motion } from "motion/react";

export default function ForgotPassword() {
  const [email, setEmail] = useState("");
  const [error, setError] = useState("");
  const [success, setSuccess] = useState(false);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setError("");
      setLoading(true);
      await sendPasswordResetEmail(auth, email);
      setSuccess(true);
    } catch (err: any) {
      setError("Failed to reset password. Please check if the email is correct.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-[80vh] flex bg-[#0A0A0A]">
      <motion.div 
        initial={{ opacity: 0, x: -20 }}
        animate={{ opacity: 1, x: 0 }}
        transition={{ duration: 0.6 }}
        className="flex-1 flex items-center justify-center p-6"
      >
        <div className="w-full max-w-md">
          <div className="mb-12">
            <Link to="/login" className="inline-block mb-8 text-[10px] uppercase tracking-widest text-white/40 hover:text-[#D4AF37] transition-colors">
              &larr; Return to Authentication
            </Link>
            <h1 className="text-4xl font-light tracking-tighter text-white mb-3">Recover Access</h1>
            <p className="text-white/40 font-light">Enter your identity key to reset your credentials.</p>
          </div>

          {error && (
            <div className="bg-red-500/10 border border-red-500/20 text-red-400 px-4 py-4 rounded-sm flex items-start mb-8 text-sm font-light">
              <AlertCircle className="w-5 h-5 mr-3 flex-shrink-0 mt-0.5" />
              <span>{error}</span>
            </div>
          )}

          {success ? (
            <div className="bg-[#111] border border-white/5 p-8 rounded-sm text-center">
              <div className="w-12 h-12 bg-[#D4AF37]/10 text-[#D4AF37] rounded-full flex items-center justify-center mx-auto mb-4 border border-[#D4AF37]/20">
                <CheckCircle2 className="w-6 h-6" />
              </div>
              <h3 className="text-white font-serif italic text-xl mb-2">Instructions Dispatched</h3>
              <p className="text-white/40 text-sm font-light mb-6">Check your inbox for the recovery link.</p>
              <Link to="/login" className="text-[#D4AF37] text-[10px] uppercase tracking-widest font-bold hover:text-white transition-colors">
                Back to Login
              </Link>
            </div>
          ) : (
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

              <button
                type="submit"
                disabled={loading}
                className="w-full bg-[#D4AF37] hover:bg-white text-black py-4 rounded-sm font-bold text-[10px] uppercase tracking-widest transition-colors flex justify-center items-center disabled:opacity-50 mt-8"
              >
                {loading ? "Transmitting..." : <>Send Instructions <ArrowRight className="ml-2 w-4 h-4" /></>}
              </button>
            </form>
          )}
        </div>
      </motion.div>
      
      <div className="hidden lg:block lg:w-1/2 relative border-l border-white/5">
        <img
          src="https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?ixlib=rb-4.0.3&auto=format&fit=crop&w=1600&q=80"
          alt="Luxury Vehicle Dashboard"
          className="absolute inset-0 h-full w-full object-cover mix-blend-luminosity opacity-30"
        />
        <div className="absolute inset-0 bg-gradient-to-r from-[#0A0A0A] to-transparent"></div>
      </div>
    </div>
  );
}
