import React, { useState, useEffect } from "react";
import { X, CheckCircle2, AlertCircle, Send, Loader2, ShieldCheck, MapPin, Mail, Phone, Car } from "lucide-react";
import { Vehicle } from "../types";
import { submitEnquiry } from "../lib/enquiries";

export interface EnquiryModalProps {
  isOpen: boolean;
  onClose: () => void;
  vehicle?: Vehicle | null;
  vehicleId?: string;
  vehicleName?: string;
  vehicleReference?: string;
  vehiclePrice?: number | null;
  vehicleImage?: string;
  vehicleVin?: string;
  customTitle?: string;
  customReference?: string;
}

export default function EnquiryModal({
  isOpen,
  onClose,
  vehicle,
  vehicleId,
  vehicleName,
  vehicleReference,
  vehiclePrice,
  vehicleImage,
  vehicleVin,
  customTitle,
  customReference,
}: EnquiryModalProps) {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [phone, setPhone] = useState("");
  const [country, setCountry] = useState("");
  const [preferredContact, setPreferredContact] = useState<"Email" | "Phone" | "WhatsApp">("Email");
  const [message, setMessage] = useState("");
  
  const [status, setStatus] = useState<"idle" | "submitting" | "success" | "error">("idle");
  const [errorMessage, setErrorMessage] = useState("");
  const [submittedRef, setSubmittedRef] = useState("");

  // Dynamically resolve vehicle name, ID, reference, price, and media
  const activeVehicleId = vehicle?.id || vehicleId || "GENERAL";
  const activeVehicleName = vehicle 
    ? (vehicle.title || `${vehicle.year} ${vehicle.make} ${vehicle.model}`) 
    : (vehicleName || customTitle || "General Vehicle Enquiry");
  const activeReference = vehicle?.lotNumber || vehicle?.stockNumber || vehicleReference || (activeVehicleId !== "GENERAL" ? `AUTO-${activeVehicleId.substring(0, 8).toUpperCase()}` : (customReference || "N/A"));
  const activePrice = vehicle ? (vehicle.currentBid || vehicle.price || vehicle.buyNowPrice) : (vehiclePrice ?? null);
  const activeImage = vehicle?.images?.[0] || vehicleImage;
  const activeVin = vehicle?.vin || vehicleVin;
  const activeLocation = vehicle?.location;

  useEffect(() => {
    if (isOpen) {
      setStatus("idle");
      setErrorMessage("");
      if (activeVehicleId !== "GENERAL" || vehicle) {
        setMessage(`Hello, I am interested in acquiring this ${activeVehicleName} (ID/Ref: ${activeReference}). Please provide a complete landed cost breakdown including ocean freight, customs clearance, and title documentation.`);
      } else {
        setMessage("Hello, I would like more information regarding your international export and vehicle procurement services.");
      }
    }
  }, [isOpen, activeVehicleId, activeVehicleName, activeReference, vehicle]);

  if (!isOpen) return null;

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setStatus("submitting");
    setErrorMessage("");

    try {
      const result = await submitEnquiry({
        name,
        email,
        phone,
        country,
        preferredContact,
        message,
        vehicleId: activeVehicleId,
        vehicleName: activeVehicleName,
        itemId: activeVehicleId,
        itemName: activeVehicleName,
        itemReference: activeReference,
        sourceUrl: window.location.href,
      });

      setSubmittedRef(result.id ? `ENQ-${result.id.substring(0, 8).toUpperCase()}` : activeReference);
      setStatus("success");
    } catch (err: any) {
      console.error("Enquiry error:", err);
      setStatus("error");
      setErrorMessage(err.message || "Failed to submit enquiry. Please check your details and try again.");
    }
  };

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center p-4 sm:p-6 overflow-y-auto" id="enquiry-modal-container">
      {/* Backdrop */}
      <div 
        className="fixed inset-0 bg-black/80 backdrop-blur-sm transition-opacity" 
        onClick={onClose}
      />

      {/* Modal Card */}
      <div className="relative w-full max-w-2xl bg-[#111] border border-white/10 rounded-sm shadow-2xl overflow-hidden z-10 my-8">
        {/* Gold top accent line */}
        <div className="h-1 w-full bg-[#D4AF37]" />

        {/* Header */}
        <div className="flex items-center justify-between px-6 py-5 border-b border-white/5 bg-[#0D0D0D]">
          <div>
            <span className="text-[#D4AF37] text-[10px] uppercase font-bold tracking-[0.3em] block">
              Official Inquiry
            </span>
            <h2 className="text-xl font-light text-white tracking-tight">
              Vehicle & Export Consultation
            </h2>
          </div>
          <button
            onClick={onClose}
            className="w-9 h-9 rounded-sm border border-white/10 flex items-center justify-center text-white/50 hover:text-white hover:bg-white/5 transition-colors"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        {/* Content Body */}
        <div className="p-6 md:p-8 max-h-[80vh] overflow-y-auto">
          {/* Dynamically Captured Vehicle Context Banner */}
          <div className="bg-[#0A0A0A] border border-white/10 rounded-sm p-4 mb-6 flex flex-col sm:flex-row items-start sm:items-center gap-4">
            {activeImage ? (
              <div className="w-20 h-14 bg-black rounded-sm overflow-hidden flex-shrink-0 border border-white/5">
                <img src={activeImage} alt={activeVehicleName} className="w-full h-full object-cover" />
              </div>
            ) : (
              <div className="w-20 h-14 bg-white/5 rounded-sm flex items-center justify-center flex-shrink-0 border border-white/5 text-white/30">
                <Car className="w-6 h-6" />
              </div>
            )}
            <div className="flex-1 min-w-0">
              <div className="flex items-center gap-2 flex-wrap mb-1">
                <span className="text-[10px] uppercase tracking-widest text-[#D4AF37] font-bold">
                  Vehicle Target
                </span>
                <span className="text-[10px] uppercase tracking-wider text-white/50 border border-white/10 px-2 py-0.5 rounded-sm font-mono">
                  ID: {activeVehicleId !== "GENERAL" ? activeVehicleId.substring(0, 12) : "GENERAL"}
                </span>
                <span className="text-[10px] uppercase tracking-wider text-white/40 border border-white/10 px-2 py-0.5 rounded-sm">
                  Ref: {activeReference}
                </span>
              </div>
              <h3 className="text-white font-medium text-base truncate">{activeVehicleName}</h3>
              <div className="flex items-center gap-4 text-[11px] text-white/40 font-mono mt-0.5">
                {activeVin && <span>VIN: {activeVin}</span>}
                {activeLocation && <span className="flex items-center font-sans"><MapPin className="w-3 h-3 mr-1 text-white/20" /> {activeLocation}</span>}
              </div>
            </div>
            {activePrice !== null && activePrice !== undefined && (
              <div className="text-right sm:border-l sm:border-white/10 sm:pl-4">
                <div className="text-[9px] uppercase tracking-widest text-white/40">Est. Price</div>
                <div className="text-lg font-light text-[#D4AF37]">${activePrice.toLocaleString()}</div>
              </div>
            )}
          </div>

          {status === "success" ? (
            <div className="py-8 text-center space-y-6">
              <div className="w-16 h-16 rounded-full bg-[#D4AF37]/10 border border-[#D4AF37]/30 flex items-center justify-center mx-auto text-[#D4AF37]">
                <CheckCircle2 className="w-8 h-8" />
              </div>
              <div>
                <h3 className="text-2xl font-light text-white mb-2">Inquiry Successfully Dispatched</h3>
                <p className="text-sm text-white/60 max-w-md mx-auto leading-relaxed">
                  Thank you, <span className="text-white font-medium">{name}</span>. Your inquiry regarding <span className="text-[#D4AF37]">{activeVehicleName}</span> (ID: {activeVehicleId !== "GENERAL" ? activeVehicleId.substring(0, 8).toUpperCase() : "GENERAL"}) has been registered. Our export specialists will respond to <span className="text-white">{email}</span> shortly.
                </p>
              </div>
              <div className="bg-[#0A0A0A] border border-white/5 p-4 rounded-sm max-w-md mx-auto text-left text-xs text-white/40 space-y-1.5">
                <div className="flex justify-between">
                  <span>Vehicle:</span>
                  <span className="text-white/80 font-medium truncate max-w-[200px]">{activeVehicleName}</span>
                </div>
                <div className="flex justify-between">
                  <span>Reference / Lot:</span>
                  <span className="font-mono text-white/80">{activeReference}</span>
                </div>
                <div className="flex justify-between">
                  <span>Tracking / Enquiry ID:</span>
                  <span className="font-mono text-[#D4AF37]">{submittedRef}</span>
                </div>
                <div className="flex justify-between">
                  <span>Preferred Contact:</span>
                  <span className="text-white/80">{preferredContact}</span>
                </div>
                <div className="flex justify-between">
                  <span>Database Status:</span>
                  <span className="text-green-400">Recorded in Enquiry Table</span>
                </div>
              </div>
              <div className="pt-4 flex justify-center gap-4">
                <button
                  onClick={onClose}
                  className="bg-[#D4AF37] hover:bg-white text-black text-[10px] font-bold uppercase tracking-widest px-8 py-3.5 rounded-sm transition-colors"
                >
                  Close Window
                </button>
              </div>
            </div>
          ) : (
            <form onSubmit={handleSubmit} className="space-y-5">
              {status === "error" && (
                <div className="p-4 bg-red-950/40 border border-red-500/30 rounded-sm flex items-start gap-3 text-red-200 text-sm">
                  <AlertCircle className="w-5 h-5 flex-shrink-0 text-red-400 mt-0.5" />
                  <div>
                    <div className="font-medium">Submission Error</div>
                    <div className="text-xs text-red-300/80 mt-0.5">{errorMessage}</div>
                  </div>
                </div>
              )}

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/60 mb-2 font-medium">
                    Full Name <span className="text-[#D4AF37]">*</span>
                  </label>
                  <input
                    type="text"
                    required
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    placeholder="e.g. Alexander Vance"
                    className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-3 px-4 text-sm font-light focus:border-[#D4AF37] focus:outline-none transition-colors"
                  />
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/60 mb-2 font-medium">
                    Email Address <span className="text-[#D4AF37]">*</span>
                  </label>
                  <input
                    type="email"
                    required
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    placeholder="e.g. alexander@brokerage.com"
                    className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-3 px-4 text-sm font-light focus:border-[#D4AF37] focus:outline-none transition-colors"
                  />
                </div>
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/60 mb-2 font-medium">
                    Phone / WhatsApp (Optional)
                  </label>
                  <input
                    type="tel"
                    value={phone}
                    onChange={(e) => setPhone(e.target.value)}
                    placeholder="+1 (555) 234-5678"
                    className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-3 px-4 text-sm font-light focus:border-[#D4AF37] focus:outline-none transition-colors"
                  />
                </div>
                <div>
                  <label className="block text-[10px] uppercase tracking-widest text-white/60 mb-2 font-medium">
                    Destination Port / Country (Optional)
                  </label>
                  <input
                    type="text"
                    value={country}
                    onChange={(e) => setCountry(e.target.value)}
                    placeholder="e.g. Jebel Ali, UAE / Bremerhaven, DE"
                    className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-3 px-4 text-sm font-light focus:border-[#D4AF37] focus:outline-none transition-colors"
                  />
                </div>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/60 mb-2 font-medium">
                  Preferred Contact Method
                </label>
                <div className="grid grid-cols-3 gap-3">
                  {(["Email", "Phone", "WhatsApp"] as const).map((method) => (
                    <button
                      key={method}
                      type="button"
                      onClick={() => setPreferredContact(method)}
                      className={`py-2.5 px-3 rounded-sm border text-xs uppercase tracking-wider transition-all flex items-center justify-center gap-1.5 ${
                        preferredContact === method
                          ? "bg-[#D4AF37]/15 border-[#D4AF37] text-[#D4AF37] font-semibold"
                          : "border-white/10 text-white/60 hover:border-white/20 hover:text-white bg-[#0A0A0A]"
                      }`}
                    >
                      {method === "Email" && <Mail className="w-3.5 h-3.5" />}
                      {method === "Phone" && <Phone className="w-3.5 h-3.5" />}
                      {method === "WhatsApp" && <span className="text-xs">💬</span>}
                      {method}
                    </button>
                  ))}
                </div>
              </div>

              <div>
                <label className="block text-[10px] uppercase tracking-widest text-white/60 mb-2 font-medium">
                  Inquiry Details & Requirements <span className="text-[#D4AF37]">*</span>
                </label>
                <textarea
                  required
                  rows={4}
                  value={message}
                  onChange={(e) => setMessage(e.target.value)}
                  placeholder="Provide any specific shipping destinations, timeline requirements, or title documentation needs..."
                  className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-3 px-4 text-sm font-light focus:border-[#D4AF37] focus:outline-none resize-none transition-colors"
                />
              </div>

              <div className="pt-2 flex items-center justify-between gap-4">
                <div className="text-[10px] uppercase tracking-widest text-white/40 flex items-center gap-1.5">
                  <ShieldCheck className="w-3.5 h-3.5 text-[#D4AF37]" />
                  Direct Wholesale Export Desk
                </div>

                <div className="flex gap-3">
                  <button
                    type="button"
                    onClick={onClose}
                    disabled={status === "submitting"}
                    className="border border-white/10 text-white/60 hover:text-white hover:border-white/20 px-5 py-3 rounded-sm text-[10px] uppercase tracking-widest font-bold transition-colors"
                  >
                    Cancel
                  </button>
                  <button
                    type="submit"
                    disabled={status === "submitting"}
                    className="bg-[#D4AF37] hover:bg-white text-black px-7 py-3 rounded-sm text-[10px] uppercase tracking-widest font-bold transition-colors flex items-center gap-2 disabled:opacity-50"
                  >
                    {status === "submitting" ? (
                      <>
                        <Loader2 className="w-3.5 h-3.5 animate-spin" />
                        Transmitting...
                      </>
                    ) : (
                      <>
                        <Send className="w-3.5 h-3.5" />
                        Send Inquiry
                      </>
                    )}
                  </button>
                </div>
              </div>
            </form>
          )}
        </div>
      </div>
    </div>
  );
}

