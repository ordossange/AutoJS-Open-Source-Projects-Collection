import React, { useState, useEffect, useMemo } from "react";
import { Link, useNavigate } from "react-router-dom";
import { 
  Plus, 
  Search, 
  Filter, 
  MoreVertical, 
  Edit3, 
  Trash2, 
  Copy, 
  ExternalLink, 
  Eye, 
  EyeOff, 
  Star, 
  StarOff,
  AlertTriangle,
  RefreshCw,
  SlidersHorizontal,
  CheckCircle,
  X
} from "lucide-react";
import { collection, getDocs, doc, deleteDoc, updateDoc, addDoc } from "firebase/firestore";
import { db } from "../../lib/firebase";
import { Vehicle } from "../../types";

export default function AdminInventoryList() {
  const [vehicles, setVehicles] = useState<Vehicle[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchTerm, setSearchTerm] = useState("");
  const [selectedCondition, setSelectedCondition] = useState("ALL");
  const [selectedStatus, setSelectedStatus] = useState("ALL");
  const [selectedPubStatus, setSelectedPubStatus] = useState("ALL");
  
  // Deletion modal state
  const [vehicleToDelete, setVehicleToDelete] = useState<Vehicle | null>(null);
  const [deleting, setDeleting] = useState(false);

  const navigate = useNavigate();

  const fetchInventory = async () => {
    setLoading(true);
    try {
      const snapshot = await getDocs(collection(db, "vehicles"));
      const data = snapshot.docs.map(doc => ({ id: doc.id, ...doc.data() } as Vehicle));
      // Sort with newest/highest price or id
      data.sort((a, b) => (b.year || 0) - (a.year || 0));
      setVehicles(data);
    } catch (err) {
      console.error("Error fetching inventory:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchInventory();
  }, []);

  // Quick toggle Published
  const handleTogglePublished = async (vehicle: Vehicle) => {
    const nextPublished = vehicle.published === false ? true : false;
    const nextPubStatus = nextPublished ? "Published" : "Draft";
    try {
      await updateDoc(doc(db, "vehicles", vehicle.id), {
        published: nextPublished,
        publicationStatus: nextPubStatus,
        updatedAt: new Date().toISOString(),
      });
      setVehicles(prev => prev.map(v => v.id === vehicle.id ? { ...v, published: nextPublished, publicationStatus: nextPubStatus } : v));
    } catch (err) {
      console.error("Error updating publish status:", err);
    }
  };

  // Quick toggle Featured
  const handleToggleFeatured = async (vehicle: Vehicle) => {
    const nextFeatured = !vehicle.featured;
    try {
      await updateDoc(doc(db, "vehicles", vehicle.id), {
        featured: nextFeatured,
        updatedAt: new Date().toISOString(),
      });
      setVehicles(prev => prev.map(v => v.id === vehicle.id ? { ...v, featured: nextFeatured } : v));
    } catch (err) {
      console.error("Error updating featured status:", err);
    }
  };

  // Duplicate Vehicle
  const handleDuplicate = async (vehicle: Vehicle) => {
    try {
      const { id, ...vehicleData } = vehicle;
      const cloneData = {
        ...vehicleData,
        title: `${vehicle.title || `${vehicle.year} ${vehicle.make} ${vehicle.model}`} (Copy)`,
        name: `${vehicle.title || `${vehicle.year} ${vehicle.make} ${vehicle.model}`} (Copy)`,
        stockNumber: `AUTO-${Math.floor(1000 + Math.random() * 9000)}`,
        lotNumber: `LOT${Math.floor(10000000 + Math.random() * 90000000)}`,
        published: false,
        publicationStatus: "Draft",
        createdAt: new Date().toISOString(),
        updatedAt: new Date().toISOString(),
      };
      const docRef = await addDoc(collection(db, "vehicles"), cloneData);
      setVehicles(prev => [{ id: docRef.id, ...cloneData } as Vehicle, ...prev]);
    } catch (err) {
      console.error("Error duplicating vehicle:", err);
    }
  };

  // Delete vehicle
  const handleDeleteConfirm = async () => {
    if (!vehicleToDelete) return;
    setDeleting(true);
    try {
      await deleteDoc(doc(db, "vehicles", vehicleToDelete.id));
      setVehicles(prev => prev.filter(v => v.id !== vehicleToDelete.id));
      setVehicleToDelete(null);
    } catch (err) {
      console.error("Error deleting vehicle:", err);
    } finally {
      setDeleting(false);
    }
  };

  // Filtered dataset
  const filteredVehicles = useMemo(() => {
    return vehicles.filter(v => {
      if (searchTerm) {
        const term = searchTerm.toLowerCase();
        const matches = 
          (v.make || "").toLowerCase().includes(term) ||
          (v.model || "").toLowerCase().includes(term) ||
          (v.title || "").toLowerCase().includes(term) ||
          (v.vin || "").toLowerCase().includes(term) ||
          (v.lotNumber || "").toLowerCase().includes(term) ||
          (v.stockNumber || "").toLowerCase().includes(term);
        if (!matches) return false;
      }
      if (selectedCondition !== "ALL" && v.condition !== selectedCondition) return false;
      if (selectedStatus !== "ALL" && v.status !== selectedStatus) return false;
      if (selectedPubStatus !== "ALL") {
        if (selectedPubStatus === "Published" && (v.published === false || v.publicationStatus === "Draft" || v.publicationStatus === "Archived")) return false;
        if (selectedPubStatus === "Draft" && v.published !== false && v.publicationStatus !== "Draft") return false;
      }
      return true;
    });
  }, [vehicles, searchTerm, selectedCondition, selectedStatus, selectedPubStatus]);

  return (
    <div className="p-6 md:p-10 space-y-8 max-w-7xl mx-auto">
      {/* Header */}
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4 pb-6 border-b border-white/10">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <span className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.3em]">
              Inventory Control
            </span>
          </div>
          <h1 className="text-3xl font-light text-white tracking-tight">
            Vehicle Catalog & Inventory
          </h1>
          <p className="text-xs text-white/40 mt-1">
            Manage your exported fleet, configure specs, pricing, and live availability.
          </p>
        </div>

        <div className="flex items-center gap-3">
          <button
            onClick={fetchInventory}
            disabled={loading}
            className="border border-white/10 hover:border-white/30 text-white/70 hover:text-white px-4 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5"
          >
            <RefreshCw className={`w-3.5 h-3.5 ${loading ? "animate-spin" : ""}`} />
            Refresh
          </button>

          <Link
            to="/admin/inventory/new"
            className="bg-[#D4AF37] hover:bg-white text-black px-5 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5 shadow-lg"
          >
            <Plus className="w-4 h-4" />
            Add New Vehicle
          </Link>
        </div>
      </div>

      {/* Filter and Search Bar */}
      <div className="bg-[#111] border border-white/10 rounded-sm p-4 flex flex-col md:flex-row gap-4 justify-between items-center">
        {/* Search Field */}
        <div className="relative w-full md:w-80">
          <Search className="absolute left-3.5 top-3.5 w-4 h-4 text-white/30" />
          <input
            type="text"
            placeholder="Search make, model, VIN, or Lot #..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 pl-10 pr-4 text-xs font-light focus:border-[#D4AF37] focus:outline-none transition-colors"
          />
          {searchTerm && (
            <button
              onClick={() => setSearchTerm("")}
              className="absolute right-3 top-3 text-white/40 hover:text-white"
            >
              <X className="w-3.5 h-3.5" />
            </button>
          )}
        </div>

        {/* Filter Dropdowns */}
        <div className="flex items-center gap-3 w-full md:w-auto flex-wrap">
          {/* Publication Filter */}
          <select
            value={selectedPubStatus}
            onChange={(e) => setSelectedPubStatus(e.target.value)}
            className="bg-[#0A0A0A] border border-white/10 text-white text-xs py-2 px-3 rounded-sm focus:border-[#D4AF37] focus:outline-none"
          >
            <option value="ALL">All Visibility</option>
            <option value="Published">Published Only</option>
            <option value="Draft">Drafts Only</option>
          </select>

          {/* Condition Filter */}
          <select
            value={selectedCondition}
            onChange={(e) => setSelectedCondition(e.target.value)}
            className="bg-[#0A0A0A] border border-white/10 text-white text-xs py-2 px-3 rounded-sm focus:border-[#D4AF37] focus:outline-none"
          >
            <option value="ALL">All Conditions</option>
            <option value="Clean">Clean Title</option>
            <option value="Salvage">Salvage Title</option>
            <option value="Rebuilt">Rebuilt</option>
          </select>

          {/* Status Filter */}
          <select
            value={selectedStatus}
            onChange={(e) => setSelectedStatus(e.target.value)}
            className="bg-[#0A0A0A] border border-white/10 text-white text-xs py-2 px-3 rounded-sm focus:border-[#D4AF37] focus:outline-none"
          >
            <option value="ALL">All Statuses</option>
            <option value="AVAILABLE">Available</option>
            <option value="IN_TRANSIT">In Transit</option>
            <option value="SOLD">Sold</option>
            <option value="DELIVERED">Delivered</option>
          </select>

          <span className="text-xs text-white/40 font-mono pl-2">
            {filteredVehicles.length} of {vehicles.length}
          </span>
        </div>
      </div>

      {/* Main Inventory Table */}
      <div className="bg-[#111] border border-white/10 rounded-sm overflow-hidden shadow-2xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left border-collapse">
            <thead>
              <tr className="border-b border-white/10 bg-[#090909] text-[10px] uppercase tracking-widest text-white/50">
                <th className="py-4 px-4 font-semibold">Vehicle</th>
                <th className="py-4 px-4 font-semibold">VIN / Lot #</th>
                <th className="py-4 px-4 font-semibold">Price (USD)</th>
                <th className="py-4 px-4 font-semibold">Condition / Port</th>
                <th className="py-4 px-4 font-semibold text-center">Featured</th>
                <th className="py-4 px-4 font-semibold text-center">Status</th>
                <th className="py-4 px-4 font-semibold text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-white/5 text-xs font-light">
              {loading ? (
                <tr>
                  <td colSpan={7} className="py-16 text-center text-white/40">
                    <div className="animate-pulse flex items-center justify-center gap-2">
                      <RefreshCw className="w-4 h-4 animate-spin text-[#D4AF37]" />
                      Loading AutoOxx Inventory...
                    </div>
                  </td>
                </tr>
              ) : filteredVehicles.length === 0 ? (
                <tr>
                  <td colSpan={7} className="py-16 text-center text-white/40">
                    No vehicles match your search or filter criteria.
                  </td>
                </tr>
              ) : (
                filteredVehicles.map((vehicle) => {
                  const isPublished = vehicle.published !== false && vehicle.publicationStatus !== "Draft" && vehicle.publicationStatus !== "Archived";
                  const primaryImage = vehicle.images?.[0] || "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=200";

                  return (
                    <tr key={vehicle.id} className="hover:bg-white/[0.02] transition-colors">
                      {/* Vehicle Column */}
                      <td className="py-4 px-4">
                        <div className="flex items-center gap-3">
                          <img
                            src={primaryImage}
                            alt={vehicle.title || vehicle.model}
                            className="w-16 h-12 object-cover rounded-sm border border-white/10 flex-shrink-0"
                          />
                          <div>
                            <div className="font-medium text-white text-sm hover:text-[#D4AF37] transition-colors">
                              <Link to={`/admin/inventory/edit/${vehicle.id}`}>
                                {vehicle.year} {vehicle.make} {vehicle.model}
                              </Link>
                            </div>
                            <div className="text-[10px] text-white/40 font-mono">
                              {vehicle.bodyType || vehicle.type || "Automobile"} • {vehicle.mileage?.toLocaleString() || "N/A"} mi
                            </div>
                          </div>
                        </div>
                      </td>

                      {/* VIN / Lot */}
                      <td className="py-4 px-4 font-mono text-[11px] text-white/70">
                        <div>{vehicle.vin || "VIN: N/A"}</div>
                        <div className="text-[10px] text-white/40">
                          Lot: {vehicle.lotNumber || vehicle.stockNumber || vehicle.id.substring(0, 8)}
                        </div>
                      </td>

                      {/* Price */}
                      <td className="py-4 px-4 font-medium text-white">
                        <div>${vehicle.price?.toLocaleString() || vehicle.buyNowPrice?.toLocaleString() || "Inquire"}</div>
                        {vehicle.buyNowPrice && vehicle.currentBid && (
                          <div className="text-[10px] text-[#D4AF37] font-mono">
                            Bid: ${vehicle.currentBid.toLocaleString()}
                          </div>
                        )}
                      </td>

                      {/* Condition & Port */}
                      <td className="py-4 px-4">
                        <span
                          className={`inline-block text-[9px] uppercase font-bold px-2 py-0.5 rounded-sm border mb-1 ${
                            vehicle.condition === "Clean"
                              ? "bg-green-950/40 border-green-500/30 text-green-300"
                              : "bg-amber-950/40 border-amber-500/30 text-amber-300"
                          }`}
                        >
                          {vehicle.condition || "Clean"} Title
                        </span>
                        <div className="text-[10px] text-white/40 truncate max-w-[140px]">
                          {vehicle.location || "Port of Miami, FL"}
                        </div>
                      </td>

                      {/* Featured Toggle */}
                      <td className="py-4 px-4 text-center">
                        <button
                          onClick={() => handleToggleFeatured(vehicle)}
                          title={vehicle.featured ? "Remove from Featured" : "Mark as Featured"}
                          className={`p-1.5 rounded-sm transition-colors ${
                            vehicle.featured
                              ? "bg-[#D4AF37]/20 text-[#D4AF37] hover:bg-[#D4AF37]/30"
                              : "text-white/20 hover:text-white/60 hover:bg-white/5"
                          }`}
                        >
                          <Star className={`w-4 h-4 ${vehicle.featured ? "fill-current" : ""}`} />
                        </button>
                      </td>

                      {/* Publication Status Toggle */}
                      <td className="py-4 px-4 text-center">
                        <button
                          onClick={() => handleTogglePublished(vehicle)}
                          className={`inline-flex items-center gap-1.5 px-2.5 py-1 rounded-sm text-[9px] uppercase font-bold transition-colors ${
                            isPublished
                              ? "bg-green-950/50 text-green-400 border border-green-500/30 hover:bg-green-900/50"
                              : "bg-zinc-800 text-zinc-400 border border-zinc-700 hover:bg-zinc-700"
                          }`}
                        >
                          {isPublished ? (
                            <>
                              <Eye className="w-3 h-3" />
                              Published
                            </>
                          ) : (
                            <>
                              <EyeOff className="w-3 h-3" />
                              Draft
                            </>
                          )}
                        </button>
                      </td>

                      {/* Action Menu */}
                      <td className="py-4 px-4 text-right">
                        <div className="flex items-center justify-end gap-1.5">
                          <Link
                            to={`/vehicle/${vehicle.id}`}
                            target="_blank"
                            title="View on Public Website"
                            className="p-1.5 text-white/40 hover:text-white hover:bg-white/5 rounded-sm transition-colors"
                          >
                            <ExternalLink className="w-3.5 h-3.5" />
                          </Link>

                          <Link
                            to={`/admin/inventory/edit/${vehicle.id}`}
                            title="Edit Vehicle"
                            className="p-1.5 text-white/70 hover:text-[#D4AF37] hover:bg-[#D4AF37]/10 rounded-sm transition-colors"
                          >
                            <Edit3 className="w-3.5 h-3.5" />
                          </Link>

                          <button
                            onClick={() => handleDuplicate(vehicle)}
                            title="Duplicate as Draft"
                            className="p-1.5 text-white/40 hover:text-white hover:bg-white/5 rounded-sm transition-colors"
                          >
                            <Copy className="w-3.5 h-3.5" />
                          </button>

                          <button
                            onClick={() => setVehicleToDelete(vehicle)}
                            title="Delete Vehicle"
                            className="p-1.5 text-red-400/60 hover:text-red-400 hover:bg-red-950/40 rounded-sm transition-colors"
                          >
                            <Trash2 className="w-3.5 h-3.5" />
                          </button>
                        </div>
                      </td>
                    </tr>
                  );
                })
              )}
            </tbody>
          </table>
        </div>
      </div>

      {/* Delete Confirmation Modal */}
      {vehicleToDelete && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-black/80 backdrop-blur-sm">
          <div className="bg-[#111] border border-white/10 rounded-sm p-6 max-w-md w-full shadow-2xl relative">
            <div className="flex items-center gap-3 text-red-400 mb-4">
              <AlertTriangle className="w-6 h-6 flex-shrink-0" />
              <h3 className="text-lg font-medium text-white">Confirm Removal</h3>
            </div>
            <p className="text-xs text-white/60 leading-relaxed mb-6">
              Are you sure you want to delete <strong className="text-white">{vehicleToDelete.year} {vehicleToDelete.make} {vehicleToDelete.model}</strong> ({vehicleToDelete.vin || vehicleToDelete.id})? This will permanently remove this record from the catalog.
            </p>
            <div className="flex justify-end gap-3">
              <button
                type="button"
                onClick={() => setVehicleToDelete(null)}
                disabled={deleting}
                className="px-4 py-2.5 border border-white/10 text-white/70 hover:text-white text-[10px] uppercase font-bold tracking-widest rounded-sm transition-colors"
              >
                Cancel
              </button>
              <button
                type="button"
                onClick={handleDeleteConfirm}
                disabled={deleting}
                className="px-5 py-2.5 bg-red-600 hover:bg-red-500 text-white text-[10px] uppercase font-bold tracking-widest rounded-sm transition-colors flex items-center gap-2"
              >
                {deleting ? "Deleting..." : "Permanently Delete"}
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
