import React, { useState, useEffect, useMemo } from "react";
import { Link } from "react-router-dom";
import { 
  Inbox, 
  Search, 
  Filter, 
  Mail, 
  Phone, 
  MapPin, 
  Calendar, 
  CheckCircle, 
  Clock, 
  Trash2, 
  ExternalLink, 
  Eye, 
  RefreshCw, 
  Send,
  X,
  MessageSquare
} from "lucide-react";
import { collection, getDocs, doc, deleteDoc, updateDoc } from "firebase/firestore";
import { db } from "../../lib/firebase";
import { Enquiry } from "../../types";

export default function AdminEnquiries() {
  const [enquiries, setEnquiries] = useState<Enquiry[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState("");
  const [statusFilter, setStatusFilter] = useState("ALL");
  const [selectedEnquiry, setSelectedEnquiry] = useState<Enquiry | null>(null);
  const [deletingId, setDeletingId] = useState<string | null>(null);

  const fetchEnquiries = async () => {
    setLoading(true);
    try {
      const snapshot = await getDocs(collection(db, "enquiries"));
      const data = snapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Enquiry));
      data.sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime());
      setEnquiries(data);
    } catch (err) {
      console.error("Error fetching enquiries:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchEnquiries();
  }, []);

  const handleStatusChange = async (enquiryId: string, newStatus: any) => {
    try {
      await updateDoc(doc(db, "enquiries", enquiryId), {
        status: newStatus,
        updatedAt: new Date().toISOString(),
      });
      setEnquiries(prev => prev.map(e => e.id === enquiryId ? { ...e, status: newStatus } : e));
      if (selectedEnquiry && selectedEnquiry.id === enquiryId) {
        setSelectedEnquiry(prev => prev ? { ...prev, status: newStatus } : null);
      }
    } catch (err) {
      console.error("Error updating status:", err);
    }
  };

  const handleDeleteEnquiry = async (enquiryId: string) => {
    if (!confirm("Are you sure you want to remove this enquiry?")) return;
    setDeletingId(enquiryId);
    try {
      await deleteDoc(doc(db, "enquiries", enquiryId));
      setEnquiries(prev => prev.filter(e => e.id !== enquiryId));
      if (selectedEnquiry?.id === enquiryId) setSelectedEnquiry(null);
    } catch (err) {
      console.error("Error deleting enquiry:", err);
    } finally {
      setDeletingId(null);
    }
  };

  const filteredEnquiries = useMemo(() => {
    return enquiries.filter(e => {
      if (searchTerm) {
        const term = searchTerm.toLowerCase();
        const matches = 
          (e.name || "").toLowerCase().includes(term) ||
          (e.email || "").toLowerCase().includes(term) ||
          (e.phone || "").toLowerCase().includes(term) ||
          (e.vehicleName || "").toLowerCase().includes(term) ||
          (e.vehicleId || "").toLowerCase().includes(term) ||
          (e.itemName || "").toLowerCase().includes(term) ||
          (e.itemId || "").toLowerCase().includes(term) ||
          (e.itemReference || "").toLowerCase().includes(term) ||
          (e.vehicleInfo || "").toLowerCase().includes(term) ||
          (e.message || "").toLowerCase().includes(term);
        if (!matches) return false;
      }
      if (statusFilter !== "ALL" && e.status !== statusFilter) return false;
      return true;
    });
  }, [enquiries, searchTerm, statusFilter]);

  return (
    <div className="p-6 md:p-10 space-y-8 max-w-7xl mx-auto">
      {/* Top Header */}
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4 pb-6 border-b border-white/10">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.3em]">
              Customer Communications
            </span>
          </div>
          <h1 className="text-3xl font-light text-white tracking-tight">
            Customer Enquiries & Direct Leads
          </h1>
          <p className="text-xs text-white/40 mt-1">
            Manage inquiries submitted via vehicle cards, spec pages, and contact dispatch.
          </p>
        </div>

        <div className="flex items-center gap-3">
          <button
            onClick={fetchEnquiries}
            disabled={loading}
            className="border border-white/10 hover:border-white/30 text-white/70 hover:text-white px-4 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5"
          >
            <RefreshCw className={`w-3.5 h-3.5 ${loading ? "animate-spin" : ""}`} />
            Refresh
          </button>
        </div>
      </div>

      {/* Filter Bar */}
      <div className="bg-[#111] border border-white/10 rounded-sm p-4 flex flex-col md:flex-row gap-4 justify-between items-center">
        <div className="relative w-full md:w-80">
          <Search className="absolute left-3.5 top-3.5 w-4 h-4 text-white/30" />
          <input
            type="text"
            placeholder="Search by name, email, vehicle..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 pl-10 pr-4 text-xs font-light focus:border-[#D4AF37] focus:outline-none"
          />
        </div>

        <div className="flex items-center gap-3 w-full md:w-auto">
          <select
            value={statusFilter}
            onChange={(e) => setStatusFilter(e.target.value)}
            className="bg-[#0A0A0A] border border-white/10 text-white text-xs py-2 px-3 rounded-sm focus:border-[#D4AF37] focus:outline-none"
          >
            <option value="ALL">All Statuses</option>
            <option value="New">New Leads Only</option>
            <option value="Contacted">Contacted</option>
            <option value="Resolved">Resolved</option>
            <option value="Archived">Archived</option>
          </select>

          <span className="text-xs text-white/40 font-mono">
            {filteredEnquiries.length} Enquiries
          </span>
        </div>
      </div>

      {/* Enquiries Table */}
      <div className="bg-[#111] border border-white/10 rounded-sm overflow-hidden shadow-2xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left border-collapse">
            <thead>
              <tr className="border-b border-white/10 bg-[#090909] text-[10px] uppercase tracking-widest text-white/50">
                <th className="py-4 px-4 font-semibold">Customer</th>
                <th className="py-4 px-4 font-semibold">Target Vehicle / Subject</th>
                <th className="py-4 px-4 font-semibold">Destination</th>
                <th className="py-4 px-4 font-semibold">Date Submitted</th>
                <th className="py-4 px-4 font-semibold text-center">Status</th>
                <th className="py-4 px-4 font-semibold text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-white/5 text-xs font-light">
              {loading ? (
                <tr>
                  <td colSpan={6} className="py-16 text-center text-white/40">
                    <div className="animate-pulse flex items-center justify-center gap-2">
                      <RefreshCw className="w-4 h-4 animate-spin text-[#D4AF37]" />
                      Loading enquiries...
                    </div>
                  </td>
                </tr>
              ) : filteredEnquiries.length === 0 ? (
                <tr>
                  <td colSpan={6} className="py-16 text-center text-white/40">
                    No customer enquiries found matching current filters.
                  </td>
                </tr>
              ) : (
                filteredEnquiries.map((enquiry) => (
                  <tr key={enquiry.id || enquiry.createdAt} className="hover:bg-white/[0.02] transition-colors">
                    {/* Customer Info */}
                    <td className="py-4 px-4">
                      <div className="font-medium text-white text-sm">{enquiry.name}</div>
                      <div className="text-[11px] text-white/50 font-mono flex items-center gap-2 mt-0.5">
                        <Mail className="w-3 h-3 text-[#D4AF37]" />
                        <a href={`mailto:${enquiry.email}`} className="hover:text-white transition-colors">
                          {enquiry.email}
                        </a>
                      </div>
                      {enquiry.phone && (
                        <div className="text-[10px] text-white/40 flex items-center gap-1.5 mt-0.5">
                          <Phone className="w-3 h-3" />
                          <span>{enquiry.phone}</span>
                        </div>
                      )}
                    </td>

                    {/* Target Vehicle */}
                    <td className="py-4 px-4">
                      <div className="text-white font-medium text-xs">
                        {enquiry.vehicleName || enquiry.itemName || enquiry.vehicleInfo || enquiry.subject || "General Inquiry"}
                      </div>
                      <div className="flex items-center gap-2 flex-wrap mt-0.5">
                        {enquiry.itemReference && (
                          <span className="text-[10px] text-[#D4AF37] font-mono">
                            Ref: {enquiry.itemReference}
                          </span>
                        )}
                        {(enquiry.vehicleId || enquiry.itemId) && (enquiry.vehicleId || enquiry.itemId) !== "GENERAL" && (
                          <span className="text-[10px] text-white/40 font-mono">
                            ID: {(enquiry.vehicleId || enquiry.itemId)?.substring(0, 8)}
                          </span>
                        )}
                      </div>
                      <div className="text-[11px] text-white/40 line-clamp-1 mt-1 max-w-xs">
                        "{enquiry.message}"
                      </div>
                    </td>

                    {/* Country/Destination */}
                    <td className="py-4 px-4 text-white/70">
                      {enquiry.country || "Not specified"}
                    </td>

                    {/* Date */}
                    <td className="py-4 px-4 text-white/40 font-mono text-[11px]">
                      {new Date(enquiry.createdAt).toLocaleDateString()} {new Date(enquiry.createdAt).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}
                    </td>

                    {/* Status Dropdown */}
                    <td className="py-4 px-4 text-center">
                      <select
                        value={enquiry.status}
                        onChange={(e) => handleStatusChange(enquiry.id!, e.target.value)}
                        className={`text-[10px] uppercase font-bold px-2.5 py-1 rounded-sm border outline-none bg-[#0A0A0A] cursor-pointer ${
                          enquiry.status === "New"
                            ? "border-[#D4AF37] text-[#D4AF37]"
                            : enquiry.status === "Contacted"
                            ? "border-blue-400 text-blue-400"
                            : enquiry.status === "Resolved"
                            ? "border-green-400 text-green-400"
                            : "border-zinc-600 text-zinc-400"
                        }`}
                      >
                        <option value="New">New</option>
                        <option value="Contacted">Contacted</option>
                        <option value="Resolved">Resolved</option>
                        <option value="Archived">Archived</option>
                      </select>
                    </td>

                    {/* Actions */}
                    <td className="py-4 px-4 text-right">
                      <div className="flex items-center justify-end gap-1.5">
                        <button
                          onClick={() => setSelectedEnquiry(enquiry)}
                          title="View Full Details"
                          className="p-1.5 text-white/70 hover:text-[#D4AF37] hover:bg-[#D4AF37]/10 rounded-sm transition-colors"
                        >
                          <Eye className="w-3.5 h-3.5" />
                        </button>

                        <a
                          href={`mailto:${enquiry.email}?subject=${encodeURIComponent(`AutoOxx Enquiry Follow-up: ${enquiry.itemName || "Vehicle Export"}`)}&body=${encodeURIComponent(`Dear ${enquiry.name},\n\nThank you for reaching out regarding ${enquiry.itemName || "our export inventory"}.\n\n`)}`}
                          title="Reply via Email"
                          className="p-1.5 text-[#D4AF37]/80 hover:text-[#D4AF37] hover:bg-[#D4AF37]/10 rounded-sm transition-colors"
                        >
                          <Send className="w-3.5 h-3.5" />
                        </a>

                        <button
                          onClick={() => handleDeleteEnquiry(enquiry.id!)}
                          disabled={deletingId === enquiry.id}
                          title="Delete Enquiry"
                          className="p-1.5 text-red-400/60 hover:text-red-400 hover:bg-red-950/40 rounded-sm transition-colors"
                        >
                          <Trash2 className="w-3.5 h-3.5" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      </div>

      {/* Detailed Modal View */}
      {selectedEnquiry && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-black/80 backdrop-blur-sm">
          <div className="bg-[#111] border border-white/10 rounded-sm p-6 max-w-xl w-full shadow-2xl relative">
            <button
              onClick={() => setSelectedEnquiry(null)}
              className="absolute top-5 right-5 text-white/40 hover:text-white"
            >
              <X className="w-5 h-5" />
            </button>

            <div className="flex items-center gap-2 mb-4">
              <span className="text-[#D4AF37] text-[10px] uppercase font-bold tracking-widest">
                Enquiry Details
              </span>
              <span className="text-white/30">•</span>
              <span className="text-[10px] text-white/40 font-mono">
                {new Date(selectedEnquiry.createdAt).toLocaleString()}
              </span>
            </div>

            <h3 className="text-xl font-light text-white mb-4">
              {selectedEnquiry.vehicleName || selectedEnquiry.itemName || selectedEnquiry.vehicleInfo || selectedEnquiry.subject || "Customer Inquiry"}
            </h3>

            {/* Customer Details Box */}
            <div className="bg-[#0A0A0A] border border-white/5 rounded-sm p-4 space-y-2 mb-6">
              <div className="flex justify-between text-xs">
                <span className="text-white/40">Name:</span>
                <span className="text-white font-medium">{selectedEnquiry.name}</span>
              </div>
              <div className="flex justify-between text-xs">
                <span className="text-white/40">Email:</span>
                <a href={`mailto:${selectedEnquiry.email}`} className="text-[#D4AF37] hover:underline font-mono">
                  {selectedEnquiry.email}
                </a>
              </div>
              {selectedEnquiry.phone && (
                <div className="flex justify-between text-xs">
                  <span className="text-white/40">Phone:</span>
                  <span className="text-white font-mono">{selectedEnquiry.phone}</span>
                </div>
              )}
              {selectedEnquiry.country && (
                <div className="flex justify-between text-xs">
                  <span className="text-white/40">Destination:</span>
                  <span className="text-white">{selectedEnquiry.country}</span>
                </div>
              )}
              {(selectedEnquiry.vehicleId || selectedEnquiry.itemId) && (selectedEnquiry.vehicleId || selectedEnquiry.itemId) !== "GENERAL" && (
                <div className="flex justify-between text-xs">
                  <span className="text-white/40">Vehicle ID:</span>
                  <span className="text-white font-mono">{selectedEnquiry.vehicleId || selectedEnquiry.itemId}</span>
                </div>
              )}
              {selectedEnquiry.itemReference && (
                <div className="flex justify-between text-xs">
                  <span className="text-white/40">Inventory Lot / Ref:</span>
                  <span className="text-white font-mono">{selectedEnquiry.itemReference}</span>
                </div>
              )}
            </div>

            {/* Message Body */}
            <div className="mb-6">
              <div className="text-[10px] uppercase tracking-widest text-white/40 mb-2">Message Content:</div>
              <div className="p-4 bg-[#0A0A0A] border border-white/5 rounded-sm text-xs text-white/80 leading-relaxed font-light whitespace-pre-wrap">
                {selectedEnquiry.message}
              </div>
            </div>

            {/* Footer controls */}
            <div className="flex justify-between items-center pt-4 border-t border-white/5">
              <div className="flex items-center gap-2">
                <span className="text-xs text-white/50">Status:</span>
                <select
                  value={selectedEnquiry.status}
                  onChange={(e) => handleStatusChange(selectedEnquiry.id!, e.target.value)}
                  className="bg-[#0A0A0A] border border-white/10 text-white text-xs py-1.5 px-3 rounded-sm"
                >
                  <option value="New">New</option>
                  <option value="Contacted">Contacted</option>
                  <option value="Resolved">Resolved</option>
                  <option value="Archived">Archived</option>
                </select>
              </div>

              <div className="flex gap-3">
                <a
                  href={`mailto:${selectedEnquiry.email}?subject=${encodeURIComponent(`AutoOxx Inquiry: ${selectedEnquiry.itemName || "Vehicle Export"}`)}`}
                  className="bg-[#D4AF37] hover:bg-white text-black text-[10px] font-bold uppercase tracking-widest px-4 py-2.5 rounded-sm transition-colors flex items-center gap-2"
                >
                  <Mail className="w-3.5 h-3.5" />
                  Reply via Email
                </a>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
