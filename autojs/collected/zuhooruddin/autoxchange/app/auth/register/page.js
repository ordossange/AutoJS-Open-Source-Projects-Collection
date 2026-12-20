'use client';
import { useState } from 'react';
import Link from 'next/link';
import { useRouter } from 'next/navigation';
import { Car, Eye, EyeOff, Lock, Mail, User, Phone, MapPin } from 'lucide-react';
import { register } from '@/lib/api';
import { useAuthStore } from '@/lib/store';
import toast from 'react-hot-toast';

const CITIES = ['Karachi', 'Lahore', 'Islamabad', 'Rawalpindi', 'Faisalabad', 'Multan', 'Peshawar', 'Quetta', 'Sialkot', 'Hyderabad'];

export default function RegisterPage() {
  const router = useRouter();
  const { setAuth } = useAuthStore();
  const [form, setForm] = useState({ name: '', email: '', password: '', confirmPassword: '', phone: '', city: '' });
  const [showPw, setShowPw] = useState(false);
  const [loading, setLoading] = useState(false);

  const upd = (k, v) => setForm(p => ({ ...p, [k]: v }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (form.password !== form.confirmPassword) return toast.error('Passwords do not match');
    if (form.password.length < 6) return toast.error('Password must be at least 6 characters');
    setLoading(true);
    try {
      const res = await register({ name: form.name, email: form.email, password: form.password, phone: form.phone, city: form.city });
      setAuth(res.data.token, res.data.user);
      toast.success(`Welcome to AutoXchange PK, ${res.data.user.name}!`);
      router.push('/');
    } catch (err) {
      toast.error(err.response?.data?.message || 'Registration failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-[#05080f] flex items-center justify-center px-4 py-20">
      <div className="absolute inset-0 bg-[radial-gradient(ellipse_at_center,_rgba(234,88,12,0.08)_0%,_transparent_60%)]" />
      <div className="relative w-full max-w-md">
        <div className="text-center mb-8">
          <Link href="/" className="inline-flex items-center gap-2">
            <div className="w-12 h-12 rounded-2xl bg-gradient-to-br from-blue-500 to-blue-700 flex items-center justify-center shadow-xl shadow-blue-600/30">
              <Car className="w-7 h-7 text-white" />
            </div>
          </Link>
          <h1 className="text-2xl font-display font-bold text-white mt-4">Create Account</h1>
          <p className="text-slate-500 text-sm mt-1">Join Pakistan's #1 automobile marketplace</p>
        </div>

        <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-8 shadow-2xl">
          <form onSubmit={handleSubmit} className="space-y-4">
            <div>
              <label className="text-slate-400 text-sm font-medium block mb-1.5">Full Name</label>
              <div className="relative">
                <User className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500" />
                <input type="text" required value={form.name} onChange={e => upd('name', e.target.value)}
                  placeholder="Muhammad Ali" className="input-field pl-11" />
              </div>
            </div>

            <div>
              <label className="text-slate-400 text-sm font-medium block mb-1.5">Email Address</label>
              <div className="relative">
                <Mail className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500" />
                <input type="email" required value={form.email} onChange={e => upd('email', e.target.value)}
                  placeholder="you@example.com" className="input-field pl-11" />
              </div>
            </div>

            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="text-slate-400 text-sm font-medium block mb-1.5">Phone Number</label>
                <div className="relative">
                  <Phone className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500" />
                  <input type="tel" value={form.phone} onChange={e => upd('phone', e.target.value)}
                    placeholder="0300-1234567" className="input-field pl-11" />
                </div>
              </div>
              <div>
                <label className="text-slate-400 text-sm font-medium block mb-1.5">City</label>
                <div className="relative">
                  <MapPin className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500 pointer-events-none" />
                  <select value={form.city} onChange={e => upd('city', e.target.value)} className="input-field pl-11 appearance-none">
                    <option value="">Select City</option>
                    {CITIES.map(c => <option key={c} value={c}>{c}</option>)}
                  </select>
                </div>
              </div>
            </div>

            <div>
              <label className="text-slate-400 text-sm font-medium block mb-1.5">Password</label>
              <div className="relative">
                <Lock className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500" />
                <input type={showPw ? 'text' : 'password'} required value={form.password} onChange={e => upd('password', e.target.value)}
                  placeholder="At least 6 characters" className="input-field pl-11 pr-11" />
                <button type="button" onClick={() => setShowPw(!showPw)} className="absolute right-4 top-1/2 -translate-y-1/2 text-slate-500 hover:text-slate-300">
                  {showPw ? <EyeOff className="w-4 h-4" /> : <Eye className="w-4 h-4" />}
                </button>
              </div>
            </div>

            <div>
              <label className="text-slate-400 text-sm font-medium block mb-1.5">Confirm Password</label>
              <div className="relative">
                <Lock className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-slate-500" />
                <input type="password" required value={form.confirmPassword} onChange={e => upd('confirmPassword', e.target.value)}
                  placeholder="Repeat your password" className="input-field pl-11" />
              </div>
            </div>

            <button type="submit" disabled={loading}
              className="btn-primary w-full justify-center py-3.5 text-base disabled:opacity-60 disabled:cursor-not-allowed mt-2">
              {loading ? (
                <span className="flex items-center gap-2">
                  <div className="w-4 h-4 border-2 border-white/30 border-t-white rounded-full animate-spin" />
                  Creating Account...
                </span>
              ) : 'Create Free Account'}
            </button>

            <p className="text-slate-600 text-xs text-center">
              By registering, you agree to our{' '}
              <Link href="/terms" className="text-blue-500 hover:text-blue-400">Terms of Use</Link> and{' '}
              <Link href="/privacy" className="text-blue-500 hover:text-blue-400">Privacy Policy</Link>
            </p>
          </form>

          <div className="mt-6 pt-6 border-t border-[#1a2540] text-center">
            <p className="text-slate-500 text-sm">
              Already have an account?{' '}
              <Link href="/auth/login" className="text-blue-500 hover:text-blue-400 font-medium">Sign in</Link>
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
