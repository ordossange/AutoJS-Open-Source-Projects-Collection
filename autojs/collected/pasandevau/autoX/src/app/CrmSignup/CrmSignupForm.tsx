"use client";

import { motion, AnimatePresence } from "framer-motion";
import { useState } from "react";
import Link from "next/link";
import {
  User,
  Phone,
  Mail,
  Car,
  Calendar,
  Hash,
  MessageSquare,
  Send,
  Loader2,
  CheckCircle2,
  Sparkles,
  Heart,
  PhoneCall,
  CalendarDays,
  XCircle,
  PartyPopper,
} from "lucide-react";

interface FormState {
  name:            string;
  phone:           string;
  email:           string;
  vehicleMake:     string;
  vehicleModel:    string;
  vehicleYear:     string;
  rego:            string;
  serviceInterval: string;
  notes:           string;
}

const initial: FormState = {
  name:            "",
  phone:           "",
  email:           "",
  vehicleMake:     "",
  vehicleModel:    "",
  vehicleYear:     "",
  rego:            "",
  serviceInterval: "",
  notes:           "",
};

const currentYear = new Date().getFullYear();
const yearOptions = Array.from({ length: 30 }, (_, i) => String(currentYear - i));
const intervalOptions = [
  "Every 6 months / 10,000 km",
  "Every 12 months / 15,000 km",
  "Every 12 months / 20,000 km",
  "Every 24 months / 30,000 km",
  "Not sure",
];

export default function CrmSignupForm() {
  const [form,    setForm]    = useState<FormState>(initial);
  const [status,  setStatus]  = useState<"idle" | "loading" | "success" | "error">("idle");
  const [errMsg,  setErrMsg]  = useState("");

  function handleChange(
    e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>
  ) {
    setForm((f) => ({ ...f, [e.target.name]: e.target.value }));
  }

  async function handleSubmit(e: React.FormEvent) {
    e.preventDefault();
    setStatus("loading");
    setErrMsg("");

    try {
      const res = await fetch("/api/crm-signup", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(form),
      });
      const data = await res.json();
      if (!res.ok || data.error) {
        setErrMsg(data.error ?? "Something went wrong. Please try again.");
        setStatus("error");
        return;
      }
      setStatus("success");
    } catch {
      setErrMsg("Network error — please check your connection and try again.");
      setStatus("error");
    }
  }

  function reset() {
    setForm(initial);
    setStatus("idle");
    setErrMsg("");
  }

  // ── Success screen ───────────────────────────────────────────────
  if (status === "success") {
    return (
      <motion.div
        initial={{ opacity: 0, scale: 0.96 }}
        animate={{ opacity: 1, scale: 1 }}
        transition={{ duration: 0.45, ease: "easeOut" }}
        className="relative card p-8 sm:p-10 overflow-hidden"
      >
        {/* Decorative gradient halo */}
        <div
          className="absolute -top-20 -right-20 w-64 h-64 rounded-full opacity-20 pointer-events-none"
          style={{ background: "radial-gradient(circle, #FFB300 0%, transparent 70%)" }}
        />
        <div
          className="absolute -bottom-24 -left-16 w-72 h-72 rounded-full opacity-15 pointer-events-none"
          style={{ background: "radial-gradient(circle, #FF8C00 0%, transparent 70%)" }}
        />

        <div className="relative flex flex-col items-center text-center">
          {/* Animated checkmark */}
          <motion.div
            initial={{ scale: 0, rotate: -30 }}
            animate={{ scale: 1, rotate: 0 }}
            transition={{ type: "spring", stiffness: 200, damping: 14, delay: 0.1 }}
            className="relative w-24 h-24 rounded-full flex items-center justify-center mb-6"
            style={{
              background: "linear-gradient(135deg, #FFB300 0%, #FF8C00 100%)",
              boxShadow: "0 12px 40px rgba(255,140,0,0.35)",
            }}
          >
            <PartyPopper size={44} className="text-[#1A1A2E]" strokeWidth={2.4} />

            {/* Confetti-style sparkle particles */}
            {[...Array(6)].map((_, i) => (
              <motion.div
                key={i}
                initial={{ scale: 0, x: 0, y: 0, opacity: 0 }}
                animate={{
                  scale:  [0, 1.2, 0.6],
                  x:     Math.cos((i * Math.PI) / 3) * 60,
                  y:     Math.sin((i * Math.PI) / 3) * 60,
                  opacity: [0, 1, 0],
                }}
                transition={{ duration: 1.1, delay: 0.4 + i * 0.05, ease: "easeOut" }}
                className="absolute"
              >
                <Sparkles size={14} className="text-[#FF8C00]" />
              </motion.div>
            ))}
          </motion.div>

          <motion.h3
            initial={{ opacity: 0, y: 12 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ delay: 0.35, duration: 0.5 }}
            className="text-3xl sm:text-4xl font-extrabold text-[#1A1A2E] mb-3"
          >
            Thank You, {form.name.split(" ")[0] || "Friend"}! 🎉
          </motion.h3>

          <motion.p
            initial={{ opacity: 0, y: 12 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ delay: 0.45, duration: 0.5 }}
            className="text-[#1A1A2E]/65 font-medium max-w-md leading-relaxed"
          >
            You're officially part of the AutoXpert family.{" "}
            {form.email
              ? "Check your inbox — a welcome email is on its way."
              : "We'll be in touch shortly with your welcome offer."}
          </motion.p>

          {/* Summary card */}
          <motion.div
            initial={{ opacity: 0, y: 16 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ delay: 0.55, duration: 0.5 }}
            className="mt-7 w-full max-w-md rounded-2xl border-2 border-[#FFB300]/30 bg-gradient-to-br from-[#FFF9E6] to-white p-5 text-left"
          >
            <div className="flex items-center gap-2 text-[#FF8C00] text-[11px] font-extrabold uppercase tracking-widest mb-3">
              <CheckCircle2 size={14} /> Registration Confirmed
            </div>
            <div className="space-y-2 text-sm font-semibold text-[#1A1A2E]">
              <div className="flex items-center gap-2.5">
                <User size={15} className="text-[#FF8C00] flex-shrink-0" />
                <span>{form.name}</span>
              </div>
              <div className="flex items-center gap-2.5">
                <Car size={15} className="text-[#FF8C00] flex-shrink-0" />
                <span>
                  {[form.vehicleYear, form.vehicleMake, form.vehicleModel].filter(Boolean).join(" ") || "Vehicle details saved"}
                </span>
              </div>
              {form.rego && (
                <div className="flex items-center gap-2.5">
                  <Hash size={15} className="text-[#FF8C00] flex-shrink-0" />
                  <span>Rego: {form.rego}</span>
                </div>
              )}
              {form.serviceInterval && (
                <div className="flex items-center gap-2.5">
                  <Calendar size={15} className="text-[#FF8C00] flex-shrink-0" />
                  <span>{form.serviceInterval}</span>
                </div>
              )}
            </div>
          </motion.div>

          {/* CTAs */}
          <motion.div
            initial={{ opacity: 0, y: 12 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ delay: 0.7, duration: 0.5 }}
            className="mt-7 flex flex-col sm:flex-row gap-3 w-full max-w-md"
          >
            <Link
              href="/bookings"
              className="flex-1 flex items-center justify-center gap-2 btn-brand text-[#1A1A2E] px-5 py-3.5 rounded-xl font-extrabold text-sm"
            >
              <CalendarDays size={16} /> Book Your First Service
            </Link>
            <a
              href="tel:1300096616"
              className="flex-1 flex items-center justify-center gap-2 bg-[#1A1A2E] text-white px-5 py-3.5 rounded-xl font-extrabold text-sm hover:bg-[#2D2D4E] transition-colors"
            >
              <PhoneCall size={16} /> Call 1300 09 66 16
            </a>
          </motion.div>

          <motion.button
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            transition={{ delay: 0.85, duration: 0.5 }}
            onClick={reset}
            className="mt-5 text-xs text-[#1A1A2E]/40 font-semibold hover:text-[#FF8C00] transition-colors underline underline-offset-2"
          >
            Register another vehicle
          </motion.button>

          {/* Small heart line */}
          <motion.p
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            transition={{ delay: 1, duration: 0.5 }}
            className="mt-6 text-xs text-[#1A1A2E]/40 font-medium flex items-center gap-1.5"
          >
            Made with <Heart size={12} className="text-[#FF8C00] fill-[#FF8C00]" /> by the AutoXpert team
          </motion.p>
        </div>
      </motion.div>
    );
  }

  // ── Form ─────────────────────────────────────────────────────────
  return (
    <motion.div
      initial={{ opacity: 0, y: 20 }}
      whileInView={{ opacity: 1, y: 0 }}
      viewport={{ once: true }}
      transition={{ duration: 0.5, ease: "easeOut" }}
      className="card p-7 sm:p-8 relative overflow-hidden"
    >
      {/* Top accent bar */}
      <div
        className="absolute top-0 left-0 right-0 h-1 rounded-t-2xl"
        style={{ background: "linear-gradient(90deg, #FFB300, #FF8C00)" }}
      />

      <div className="flex items-center gap-2.5 mb-1">
        <div className="w-10 h-10 rounded-xl bg-gradient-to-br from-[#FFB300]/20 to-[#FF8C00]/10 flex items-center justify-center">
          <Sparkles size={18} className="text-[#FF8C00]" />
        </div>
        <div>
          <h3 className="text-xl font-extrabold text-[#1A1A2E] leading-tight">Your Details</h3>
          <p className="text-xs text-[#1A1A2E]/50 font-semibold">All fields with * are required</p>
        </div>
      </div>

      <form onSubmit={handleSubmit} className="flex flex-col gap-5 mt-5">
        {/* Personal */}
        <div className="grid grid-cols-1 sm:grid-cols-2 gap-5">
          <Field
            label="Full Name *"
            name="name"
            value={form.name}
            onChange={handleChange}
            required
            placeholder="e.g. Sarah Johnson"
            icon={User}
          />
          <Field
            label="Phone Number *"
            name="phone"
            type="tel"
            value={form.phone}
            onChange={handleChange}
            required
            placeholder="04XX XXX XXX"
            icon={Phone}
          />
        </div>

        <Field
          label="Email Address"
          name="email"
          type="email"
          value={form.email}
          onChange={handleChange}
          placeholder="sarah@example.com"
          icon={Mail}
          hint="We'll send your welcome email & service reminders here."
        />

        {/* Vehicle */}
        <div className="mt-2">
          <div className="flex items-center gap-2 mb-3">
            <div className="flex-1 h-px bg-black/08" />
            <span className="text-[10px] font-extrabold text-[#1A1A2E]/45 uppercase tracking-widest">
              Vehicle Details
            </span>
            <div className="flex-1 h-px bg-black/08" />
          </div>
          <div className="grid grid-cols-1 sm:grid-cols-3 gap-5">
            <Field
              label="Make *"
              name="vehicleMake"
              value={form.vehicleMake}
              onChange={handleChange}
              required
              placeholder="Toyota"
              icon={Car}
            />
            <Field
              label="Model *"
              name="vehicleModel"
              value={form.vehicleModel}
              onChange={handleChange}
              required
              placeholder="Camry"
            />
            <div className="flex flex-col gap-2">
              <label className="text-sm font-bold text-[#1A1A2E]/70">Year</label>
              <div className="relative">
                <Calendar
                  size={16}
                  className="absolute left-4 top-1/2 -translate-y-1/2 text-[#1A1A2E]/30 pointer-events-none"
                />
                <select
                  name="vehicleYear"
                  value={form.vehicleYear}
                  onChange={handleChange}
                  className="w-full pl-11 pr-4 py-3 rounded-xl border border-black/[0.1] bg-[#F8F8F8] text-[#1A1A2E] font-medium text-sm focus:outline-none focus:ring-2 focus:ring-[#FFB300]/40 focus:border-[#FFB300] transition-all appearance-none"
                >
                  <option value="">Select…</option>
                  {yearOptions.map((y) => (
                    <option key={y} value={y}>{y}</option>
                  ))}
                </select>
              </div>
            </div>
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-2 gap-5 mt-5">
            <Field
              label="Registration (Rego)"
              name="rego"
              value={form.rego}
              onChange={handleChange}
              placeholder="e.g. S123 ABC"
              icon={Hash}
            />
            <div className="flex flex-col gap-2">
              <label className="text-sm font-bold text-[#1A1A2E]/70">Service Interval</label>
              <div className="relative">
                <Calendar
                  size={16}
                  className="absolute left-4 top-1/2 -translate-y-1/2 text-[#1A1A2E]/30 pointer-events-none"
                />
                <select
                  name="serviceInterval"
                  value={form.serviceInterval}
                  onChange={handleChange}
                  className="w-full pl-11 pr-4 py-3 rounded-xl border border-black/[0.1] bg-[#F8F8F8] text-[#1A1A2E] font-medium text-sm focus:outline-none focus:ring-2 focus:ring-[#FFB300]/40 focus:border-[#FFB300] transition-all appearance-none"
                >
                  <option value="">Not sure…</option>
                  {intervalOptions.map((i) => (
                    <option key={i} value={i}>{i}</option>
                  ))}
                </select>
              </div>
            </div>
          </div>
        </div>

        {/* Notes */}
        <div className="flex flex-col gap-2">
          <label className="text-sm font-bold text-[#1A1A2E]/70">
            Anything else? <span className="text-[#1A1A2E]/40 font-medium">(optional)</span>
          </label>
          <div className="relative">
            <MessageSquare
              size={16}
              className="absolute left-4 top-4 text-[#1A1A2E]/30 pointer-events-none"
            />
            <textarea
              name="notes"
              rows={3}
              value={form.notes}
              onChange={handleChange}
              placeholder="e.g. It's due for a log book service next month…"
              className="w-full pl-11 pr-4 py-3 rounded-xl border border-black/[0.1] bg-[#F8F8F8] text-[#1A1A2E] font-medium text-sm placeholder:text-[#1A1A2E]/30 focus:outline-none focus:ring-2 focus:ring-[#FFB300]/40 focus:border-[#FFB300] transition-all resize-none"
            />
          </div>
        </div>

        {/* Error message */}
        <AnimatePresence>
          {status === "error" && (
            <motion.div
              initial={{ opacity: 0, y: -6, height: 0 }}
              animate={{ opacity: 1, y: 0, height: "auto" }}
              exit={{ opacity: 0, y: -6, height: 0 }}
              className="flex items-start gap-2.5 text-red-600 text-sm font-semibold bg-red-50 border border-red-200 rounded-xl px-4 py-3"
            >
              <XCircle size={16} className="flex-shrink-0 mt-0.5" />
              <span>{errMsg}</span>
            </motion.div>
          )}
        </AnimatePresence>

        {/* Submit */}
        <motion.button
          type="submit"
          disabled={status === "loading"}
          whileHover={status !== "loading" ? { scale: 1.015 } : {}}
          whileTap={status !== "loading" ? { scale: 0.97 } : {}}
          className="flex items-center justify-center gap-3 btn-brand text-[#1A1A2E] py-4 rounded-xl font-extrabold text-base w-full disabled:opacity-70 mt-1"
        >
          {status === "loading" ? (
            <>
              <Loader2 size={18} className="animate-spin" /> Registering you…
            </>
          ) : (
            <>
              <Send size={18} /> Register Me
            </>
          )}
        </motion.button>

        <p className="text-center text-xs text-[#1A1A2E]/40 font-medium -mt-1 leading-relaxed">
          By registering, you agree to receive service reminders and the occasional member offer from
          AutoXpert Group. We never share your details.{" "}
          <a href="tel:1300096616" className="text-[#FF8C00] font-bold">
            Questions? Call 1300 09 66 16
          </a>
        </p>
      </form>
    </motion.div>
  );
}

/* ── Reusable field component ──────────────────────────────────── */
import type { LucideIcon } from "lucide-react";

interface FieldProps {
  label:       string;
  name:        string;
  value:       string;
  onChange:    (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement | HTMLSelectElement>) => void;
  type?:       string;
  required?:   boolean;
  placeholder?:string;
  icon?:       LucideIcon;
  hint?:       string;
}

function Field({
  label,
  name,
  value,
  onChange,
  type = "text",
  required,
  placeholder,
  icon: Icon,
  hint,
}: FieldProps) {
  return (
    <div className="flex flex-col gap-2">
      <label className="text-sm font-bold text-[#1A1A2E]/70">
        {label}
        {hint && <span className="block text-xs font-medium text-[#1A1A2E]/40 mt-0.5">{hint}</span>}
      </label>
      <div className="relative">
        {Icon && (
          <Icon
            size={16}
            className="absolute left-4 top-1/2 -translate-y-1/2 text-[#1A1A2E]/30 pointer-events-none"
          />
        )}
        <input
          type={type}
          name={name}
          value={value}
          onChange={onChange}
          required={required}
          placeholder={placeholder}
          className={`w-full ${Icon ? "pl-11" : "pl-4"} pr-4 py-3 rounded-xl border border-black/[0.1] bg-[#F8F8F8] text-[#1A1A2E] font-medium text-sm placeholder:text-[#1A1A2E]/30 focus:outline-none focus:ring-2 focus:ring-[#FFB300]/40 focus:border-[#FFB300] transition-all`}
        />
      </div>
    </div>
  );
}
