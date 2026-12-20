import React, { useState, useEffect } from "react";
import { Link } from "react-router-dom";
import { 
  Car, 
  Inbox, 
  DollarSign, 
  Plus, 
  ArrowUpRight, 
  CheckCircle2, 
  Clock, 
  AlertCircle, 
  Eye, 
  RefreshCw,
  Sparkles
} from "lucide-react";
import { collection, query, getDocs, limit, orderBy, updateDoc, doc } from "firebase/firestore";
import { db } from "../../lib/firebase";
import { Vehicle, Enquiry } from "../../types";
import { seedDatabase } from "../../lib/seed";

export default function AdminOverview() {
  const [vehicles, setVehicles] = useState<Vehicle[]>([]);
  const [enquiries, setEnquiries] = useState<Enquiry[]>([]);
  const [loading, setLoading] = useState(true);
  const [seeding, setSeeding] = useState(false);

  const fetchData = async () => {
    setLoading(true);
    try {
      // 1. Fetch vehicles
      const vSnapshot = await getDocs(query(collection(db, "vehicles"), limit(100)));
      const vData = vSnapshot.docs.map(d => ({ id: d.id, ...d.data() } as Vehicle));
      setVehicles(vData);

      // 2. Fetch enquiries
      const eSnapshot = await getDocs(query(collection(db, "enquiries"), limit(20)));
      const eData = eSnapshot.docs.map(d => ({ id: d.id, ...d.data() } as Enquiry));
      // Sort newest first
      eData.sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime());
      setEnquiries(eData);
    } catch (err) {
      console.error("Overview fetch error:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const handleSeed = async () => {
    if (confirm("Are you sure you want to seed sample inventory records? This will populate your catalog.")) {
      setSeeding(true);
      try {
        await seedDatabase();
        await fetchData();
      } catch (err) {
        console.error("Seeding error:", err);
      } finally {
        setSeeding(false);
      }
    }
  };

  const handleEnquiryStatusChange = async (enquiryId: string, newStatus: any) => {
    try {
      await updateDoc(doc(db, "enquiries", enquiryId), {
        status: newStatus,
        updatedAt: new Date().toISOString(),
      });
      setEnquiries(prev => prev.map(e => e.id === enquiryId ? { ...e, status: newStatus } : e));
    } catch (err) {
      console.error("Failed to update status:", err);
    }
  };

  // Calculations
  const totalVehicles = vehicles.length;
  const publishedVehicles = vehicles.filter(v => v.published !== false && v.publicationStatus !== "Draft" && v.publicationStatus !== "Archived").length;
  const draftVehicles = totalVehicles - publishedVehicles;
  const newEnquiries = enquiries.filter(e => e.status === "New").length;
  const totalInventoryValuation = vehicles.reduce((sum, v) => sum + (v.price || v.buyNowPrice || 0), 0);

  return (
    <div className="p-6 md:p-10 space-y-10 max-w-7xl mx-auto">
      {/* Top Header */}
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4 pb-6 border-b border-white/10">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.3em]">
              Executive Dashboard
            </span>
          </div>
          <h1 className="text-3xl font-light text-white tracking-tight">
            Marketplace & Inventory Overview
          </h1>
        </div>

        <div className="flex items-center gap-3 flex-wrap">
          <button
            onClick={fetchData}
            disabled={loading}
            className="border border-white/10 hover:border-white/30 text-white/70 hover:text-white px-4 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5"
            title="Refresh latest data"
          >
            <RefreshCw className={`w-3.5 h-3.5 ${loading ? "animate-spin" : ""}`} />
            Refresh
          </button>

          <button
            onClick={handleSeed}
            disabled={seeding}
            className="border border-[#D4AF37]/30 hover:border-[#D4AF37] text-[#D4AF37] hover:bg-[#D4AF37]/10 px-4 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5"
          >
            <Sparkles className="w-3.5 h-3.5" />
            {seeding ? "Seeding..." : "Seed Demo Catalog"}
          </button>

          <Link
            to="/admin/inventory/new"
            className="bg-[#D4AF37] hover:bg-white text-black px-5 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5 shadow-lg"
          >
            <Plus className="w-4 h-4" />
            Add Vehicle
          </Link>
        </div>
      </div>

      {/* Metrics Row */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
        {/* Metric 1 */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 relative overflow-hidden">
          <div className="flex justify-between items-start mb-4">
            <span className="text-[10px] uppercase font-bold tracking-widest text-white/50">
              Total Inventory
            </span>
            <div className="p-2 bg-white/5 rounded-sm text-[#D4AF37]">
              <Car className="w-4 h-4" />
            </div>
          </div>
          <div className="text-3xl font-light text-white mb-2">{totalVehicles}</div>
          <div className="text-xs text-white/40 flex items-center gap-2">
            <span className="text-green-400 font-medium">{publishedVehicles} Published</span>
            <span>•</span>
            <span>{draftVehicles} Drafts</span>
          </div>
        </div>

        {/* Metric 2 */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 relative overflow-hidden">
          <div className="flex justify-between items-start mb-4">
            <span className="text-[10px] uppercase font-bold tracking-widest text-white/50">
              Active Enquiries
            </span>
            <div className="p-2 bg-white/5 rounded-sm text-[#D4AF37]">
              <Inbox className="w-4 h-4" />
            </div>
          </div>
          <div className="text-3xl font-light text-white mb-2">{enquiries.length}</div>
          <div className="text-xs text-white/40 flex items-center gap-2">
            <span className="text-[#D4AF37] font-medium">{newEnquiries} New / Unhandled</span>
            <span>•</span>
            <span>{enquiries.length - newEnquiries} Handled</span>
          </div>
        </div>

        {/* Metric 3 */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 relative overflow-hidden">
          <div className="flex justify-between items-start mb-4">
            <span className="text-[10px] uppercase font-bold tracking-widest text-white/50">
              Catalog Valuation
            </span>
            <div className="p-2 bg-white/5 rounded-sm text-[#D4AF37]">
              <DollarSign className="w-4 h-4" />
            </div>
          </div>
          <div className="text-3xl font-light text-white mb-2">
            ${(totalInventoryValuation / 1000).toFixed(1)}k
          </div>
          <div className="text-xs text-white/40">
            Estimated gross inventory ask
          </div>
        </div>

        {/* Metric 4 */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 relative overflow-hidden">
          <div className="flex justify-between items-start mb-4">
            <span className="text-[10px] uppercase font-bold tracking-widest text-white/50">
              Export Pipelines
            </span>
            <div className="p-2 bg-white/5 rounded-sm text-green-400">
              <CheckCircle2 className="w-4 h-4" />
            </div>
          </div>
          <div className="text-3xl font-light text-white mb-2">5 Ports</div>
          <div className="text-xs text-white/40">
            Miami, Newark, LA, Houston, Savannah
          </div>
        </div>
      </div>

      {/* Main Grid: Recent Enquiries & Recent Inventory */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
        {/* Recent Enquiries Box */}
        <div className="bg-[#111] border border-white/10 rounded-sm overflow-hidden flex flex-col">
          <div className="p-6 border-b border-white/5 flex justify-between items-center bg-[#0D0D0D]">
            <div>
              <span className="text-[#D4AF37] text-[9px] uppercase font-bold tracking-widest block">
                Incoming Leads
              </span>
              <h2 className="text-lg font-light text-white">Recent Customer Enquiries</h2>
            </div>
            <Link
              to="/admin/enquiries"
              className="text-[10px] uppercase tracking-widest text-white/50 hover:text-[#D4AF37] flex items-center gap-1 transition-colors"
            >
              View All <ArrowUpRight className="w-3.5 h-3.5" />
            </Link>
          </div>

          <div className="p-6 flex-1 overflow-x-auto">
            {loading ? (
              <div className="py-12 text-center text-white/30 text-xs animate-pulse">
                Loading enquiries...
              </div>
            ) : enquiries.length === 0 ? (
              <div className="py-12 text-center text-white/30 text-xs">
                No customer enquiries recorded yet. Submissions from vehicle cards will appear here.
              </div>
            ) : (
              <div className="space-y-4">
                {enquiries.slice(0, 5).map((enquiry) => (
                  <div
                    key={enquiry.id || enquiry.createdAt}
                    className="p-4 bg-[#0A0A0A] border border-white/5 rounded-sm flex flex-col sm:flex-row items-start sm:items-center justify-between gap-3"
                  >
                    <div className="min-w-0">
                      <div className="flex items-center gap-2 mb-1">
                        <span className="text-white text-sm font-medium">{enquiry.name}</span>
                        <span className="text-[10px] text-white/40 font-mono">
                          {enquiry.email}
                        </span>
                      </div>
                      <div className="text-xs text-[#D4AF37] truncate font-medium">
                        Target: {enquiry.itemName || enquiry.vehicleInfo || "General"}
                      </div>
                      <div className="text-[11px] text-white/40 line-clamp-1 mt-0.5">
                        "{enquiry.message}"
                      </div>
                    </div>

                    <div className="flex items-center gap-2 flex-shrink-0">
                      <select
                        value={enquiry.status}
                        onChange={(e) => handleEnquiryStatusChange(enquiry.id!, e.target.value)}
                        className={`text-[10px] uppercase font-bold px-2.5 py-1.5 rounded-sm border outline-none bg-[#111] cursor-pointer ${
                          enquiry.status === "New"
                            ? "border-[#D4AF37] text-[#D4AF37]"
                            : enquiry.status === "Contacted"
                            ? "border-blue-400 text-blue-400"
                            : "border-green-400 text-green-400"
                        }`}
                      >
                        <option value="New">New</option>
                        <option value="Contacted">Contacted</option>
                        <option value="Resolved">Resolved</option>
                        <option value="Archived">Archived</option>
                      </select>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>
        </div>

        {/* Recent Inventory Box */}
        <div className="bg-[#111] border border-white/10 rounded-sm overflow-hidden flex flex-col">
          <div className="p-6 border-b border-white/5 flex justify-between items-center bg-[#0D0D0D]">
            <div>
              <span className="text-[#D4AF37] text-[9px] uppercase font-bold tracking-widest block">
                Catalog Health
              </span>
              <h2 className="text-lg font-light text-white">Latest Added Inventory</h2>
            </div>
            <Link
              to="/admin/inventory"
              className="text-[10px] uppercase tracking-widest text-white/50 hover:text-[#D4AF37] flex items-center gap-1 transition-colors"
            >
              Manage All <ArrowUpRight className="w-3.5 h-3.5" />
            </Link>
          </div>

          <div className="p-6 flex-1 overflow-x-auto">
            {loading ? (
              <div className="py-12 text-center text-white/30 text-xs animate-pulse">
                Loading inventory...
              </div>
            ) : vehicles.length === 0 ? (
              <div className="py-12 text-center text-white/30 text-xs">
                No vehicles in database. Click "Add Vehicle" or "Seed Demo Catalog" to populate.
              </div>
            ) : (
              <div className="space-y-3">
                {vehicles.slice(0, 5).map((v) => (
                  <div
                    key={v.id}
                    className="p-3 bg-[#0A0A0A] border border-white/5 rounded-sm flex items-center justify-between gap-4"
                  >
                    <div className="flex items-center gap-3 min-w-0">
                      <img
                        src={v.images?.[0] || "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=200"}
                        alt={v.title}
                        className="w-14 h-10 object-cover rounded-sm border border-white/10 flex-shrink-0"
                      />
                      <div className="min-w-0">
                        <h4 className="text-white text-sm font-medium truncate">{v.year} {v.make} {v.model}</h4>
                        <div className="text-[10px] text-white/40">
                          Lot: {v.lotNumber || v.stockNumber || v.id.substring(0, 8)} • ${v.price?.toLocaleString()}
                        </div>
                      </div>
                    </div>

                    <div className="flex items-center gap-2 flex-shrink-0">
                      {v.featured && (
                        <span className="text-[9px] uppercase font-bold px-2 py-0.5 bg-[#D4AF37]/15 text-[#D4AF37] rounded-sm border border-[#D4AF37]/30">
                          Featured
                        </span>
                      )}
                      <Link
                        to={`/admin/inventory/edit/${v.id}`}
                        className="px-3 py-1.5 border border-white/10 hover:border-white text-white text-[10px] uppercase tracking-wider rounded-sm transition-colors"
                      >
                        Edit
                      </Link>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
