import React, { useState, useEffect } from "react";
import { useParams, useNavigate, Link } from "react-router-dom";
import { 
  ArrowLeft, 
  Save, 
  Eye, 
  Image as ImageIcon, 
  Plus, 
  Trash2, 
  Upload, 
  Star, 
  Sparkles,
  CheckCircle2, 
  AlertCircle, 
  Loader2,
  Car
} from "lucide-react";
import { doc, getDoc, setDoc, addDoc, collection } from "firebase/firestore";
import { db } from "../../lib/firebase";
import { Vehicle } from "../../types";

const CURATED_AUTO_PRESETS = [
  { label: "Luxury Sedan", url: "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?auto=format&fit=crop&w=1200&q=80" },
  { label: "German Coupe", url: "https://images.unsplash.com/photo-1580273916550-e323be2ae537?auto=format&fit=crop&w=1200&q=80" },
  { label: "Sport Performance", url: "https://images.unsplash.com/photo-1503376760302-86f1e18d6db9?auto=format&fit=crop&w=1200&q=80" },
  { label: "Premium SUV", url: "https://images.unsplash.com/photo-1605559424843-9e4c228bf1c2?auto=format&fit=crop&w=1200&q=80" },
  { label: "Executive Saloon", url: "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=1200&q=80" },
  { label: "Supercar", url: "https://images.unsplash.com/photo-1583121274602-3e2820c69888?auto=format&fit=crop&w=1200&q=80" },
  { label: "Modern EV", url: "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&w=1200&q=80" },
  { label: "Muscle Truck", url: "https://images.unsplash.com/photo-1494976388531-d1058494cdd8?auto=format&fit=crop&w=1200&q=80" },
];

export default function AdminVehicleForm() {
  const { id } = useParams();
  const navigate = useNavigate();
  const isEditing = Boolean(id);

  const [loading, setLoading] = useState(isEditing);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState("");
  const [successMsg, setSuccessMsg] = useState("");

  const [formData, setFormData] = useState<Partial<Vehicle>>({
    year: new Date().getFullYear(),
    make: "Toyota",
    model: "Camry SE",
    title: "",
    name: "",
    stockNumber: `AUTO-${Math.floor(1000 + Math.random() * 9000)}`,
    lotNumber: `LOT${Math.floor(10000000 + Math.random() * 90000000)}`,
    vin: "1HGCM826X3A" + Math.floor(100000 + Math.random() * 900000),
    slug: "",
    price: 24500,
    buyNowPrice: 26000,
    currentBid: 22000,
    currency: "USD",
    mileage: 32000,
    bodyType: "Sedan",
    type: "Sedan",
    category: "Sedan",
    fuel: "Gasoline",
    transmission: "Automatic",
    drivetrain: "AWD",
    condition: "Clean",
    titleStatus: "Clean Title - Direct Export",
    damage: "Normal Wear / Clean Run & Drive",
    location: "Port of Miami, FL",
    status: "AVAILABLE",
    availability: "In Stock",
    featured: false,
    published: true,
    publicationStatus: "Published",
    description: "Export-ready vehicle with full mechanical inspection passed and clean title history. Suitable for immediate ocean transit.",
    images: [
      "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?auto=format&fit=crop&w=1200&q=80"
    ]
  });

  const [newImageUrl, setNewImageUrl] = useState("");

  useEffect(() => {
    if (!id) return;
    const fetchVehicle = async () => {
      try {
        const docRef = doc(db, "vehicles", id);
        const snap = await getDoc(docRef);
        if (snap.exists()) {
          setFormData({ id: snap.id, ...snap.data() } as Vehicle);
        } else {
          setError("Vehicle not found.");
        }
      } catch (err: any) {
        console.error("Error fetching vehicle:", err);
        setError(err.message || "Failed to load vehicle.");
      } finally {
        setLoading(false);
      }
    };
    fetchVehicle();
  }, [id]);

  const handleChange = (field: keyof Vehicle, value: any) => {
    setFormData(prev => ({ ...prev, [field]: value }));
  };

  const handleAddImage = (url: string) => {
    if (!url.trim()) return;
    setFormData(prev => ({
      ...prev,
      images: [...(prev.images || []), url.trim()]
    }));
    setNewImageUrl("");
  };

  const handleRemoveImage = (index: number) => {
    setFormData(prev => ({
      ...prev,
      images: (prev.images || []).filter((_, i) => i !== index)
    }));
  };

  const handleSetPrimaryImage = (index: number) => {
    setFormData(prev => {
      const imgs = [...(prev.images || [])];
      const selected = imgs.splice(index, 1)[0];
      return { ...prev, images: [selected, ...imgs] };
    });
  };

  const handleFileUpload = (e: React.ChangeEvent<HTMLInputElement>) => {
    const files = e.target.files;
    if (!files || files.length === 0) return;

    Array.from(files).forEach((file: File) => {
      const reader = new FileReader();
      reader.onload = (event) => {
        const dataUrl = event.target?.result as string;
        if (dataUrl) {
          handleAddImage(dataUrl);
        }
      };
      reader.readAsDataURL(file);
    });
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setSaving(true);
    setError("");
    setSuccessMsg("");

    try {
      const title = formData.title || `${formData.year} ${formData.make} ${formData.model}`;
      const slug = formData.slug || `${formData.year}-${formData.make}-${formData.model}`.toLowerCase().replace(/[^a-z0-9]+/g, "-");

      const payload = {
        ...formData,
        title,
        name: title,
        slug,
        type: formData.bodyType || formData.type || "Sedan",
        category: formData.bodyType || formData.category || "Sedan",
        price: Number(formData.price) || 0,
        buyNowPrice: formData.buyNowPrice ? Number(formData.buyNowPrice) : null,
        currentBid: formData.currentBid ? Number(formData.currentBid) : null,
        mileage: Number(formData.mileage) || 0,
        year: Number(formData.year) || new Date().getFullYear(),
        updatedAt: new Date().toISOString(),
        publishedAt: formData.published ? (formData.publishedAt || new Date().toISOString()) : null,
      };

      if (isEditing && id) {
        await setDoc(doc(db, "vehicles", id), payload, { merge: true });
        setSuccessMsg("Vehicle specifications updated successfully.");
      } else {
        const docRef = await addDoc(collection(db, "vehicles"), {
          ...payload,
          createdAt: new Date().toISOString(),
        });
        setSuccessMsg("Vehicle created successfully.");
        setTimeout(() => navigate(`/admin/inventory/edit/${docRef.id}`), 1000);
      }
    } catch (err: any) {
      console.error("Save error:", err);
      setError(err.message || "Failed to save vehicle.");
    } finally {
      setSaving(false);
    }
  };

  if (loading) {
    return (
      <div className="p-12 text-center text-white/40 flex items-center justify-center gap-2">
        <Loader2 className="w-5 h-5 animate-spin text-[#D4AF37]" />
        Loading vehicle editor...
      </div>
    );
  }

  return (
    <div className="p-6 md:p-10 space-y-8 max-w-5xl mx-auto">
      {/* Back button & Title */}
      <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center gap-4 pb-6 border-b border-white/10">
        <div>
          <Link
            to="/admin/inventory"
            className="inline-flex items-center gap-1.5 text-xs text-white/50 hover:text-white uppercase tracking-wider mb-2 transition-colors"
          >
            <ArrowLeft className="w-3.5 h-3.5" />
            Back to Inventory
          </Link>
          <h1 className="text-3xl font-light text-white tracking-tight">
            {isEditing ? "Edit Vehicle Specifications" : "Register New Vehicle"}
          </h1>
          <p className="text-xs text-white/40 mt-1">
            {isEditing ? `Ref: ${formData.stockNumber || id}` : "Add an automotive unit to the export inventory"}
          </p>
        </div>

        <div className="flex items-center gap-3">
          {isEditing && id && (
            <Link
              to={`/vehicle/${id}`}
              target="_blank"
              className="border border-white/10 hover:border-white/30 text-white/70 hover:text-white px-4 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-1.5"
            >
              <Eye className="w-3.5 h-3.5" />
              Preview Public
            </Link>
          )}

          <button
            onClick={handleSubmit}
            disabled={saving}
            className="bg-[#D4AF37] hover:bg-white text-black px-6 py-2.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-2 shadow-lg disabled:opacity-50"
          >
            {saving ? <Loader2 className="w-4 h-4 animate-spin" /> : <Save className="w-4 h-4" />}
            <span>{saving ? "Saving Data..." : "Save Vehicle"}</span>
          </button>
        </div>
      </div>

      {/* Messages */}
      {error && (
        <div className="p-4 bg-red-950/40 border border-red-500/30 rounded-sm flex items-center gap-3 text-red-200 text-xs">
          <AlertCircle className="w-4 h-4 text-red-400 flex-shrink-0" />
          <span>{error}</span>
        </div>
      )}
      {successMsg && (
        <div className="p-4 bg-green-950/40 border border-green-500/30 rounded-sm flex items-center gap-3 text-green-200 text-xs">
          <CheckCircle2 className="w-4 h-4 text-green-400 flex-shrink-0" />
          <span>{successMsg}</span>
        </div>
      )}

      <form onSubmit={handleSubmit} className="space-y-8">
        {/* SECTION 1: Core Vehicle Identification */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-6">
          <h2 className="text-sm font-medium text-white uppercase tracking-widest border-b border-white/5 pb-3 flex items-center gap-2">
            <Car className="w-4 h-4 text-[#D4AF37]" />
            Core Identification
          </h2>

          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Year *</label>
              <input
                type="number"
                required
                value={formData.year || 2023}
                onChange={(e) => handleChange("year", parseInt(e.target.value))}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Make *</label>
              <input
                type="text"
                required
                value={formData.make || ""}
                onChange={(e) => handleChange("make", e.target.value)}
                placeholder="e.g. Toyota, BMW, Mercedes-Benz"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Model & Trim *</label>
              <input
                type="text"
                required
                value={formData.model || ""}
                onChange={(e) => handleChange("model", e.target.value)}
                placeholder="e.g. Camry SE, 330i M Sport"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Body Type / Category</label>
              <select
                value={formData.bodyType || "Sedan"}
                onChange={(e) => {
                  handleChange("bodyType", e.target.value);
                  handleChange("type", e.target.value);
                  handleChange("category", e.target.value);
                }}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="Sedan">Sedan</option>
                <option value="SUV">SUV / Crossover</option>
                <option value="Truck">Truck / Pickup</option>
                <option value="Coupe">Coupe / Sports Car</option>
                <option value="Wagon">Wagon / Touring</option>
                <option value="Convertible">Convertible</option>
              </select>
            </div>
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-3 gap-5 pt-2">
            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">VIN (17 Characters) *</label>
              <input
                type="text"
                required
                value={formData.vin || ""}
                onChange={(e) => handleChange("vin", e.target.value.toUpperCase())}
                placeholder="1HGCM826X3A102948"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Stock Reference ID</label>
              <input
                type="text"
                value={formData.stockNumber || ""}
                onChange={(e) => handleChange("stockNumber", e.target.value.toUpperCase())}
                placeholder="AUTO-1024"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Auction Lot #</label>
              <input
                type="text"
                value={formData.lotNumber || ""}
                onChange={(e) => handleChange("lotNumber", e.target.value.toUpperCase())}
                placeholder="LOT84920194"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>
          </div>
        </div>

        {/* SECTION 2: Pricing & Export Logistics */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-6">
          <h2 className="text-sm font-medium text-white uppercase tracking-widest border-b border-white/5 pb-3 flex items-center gap-2">
            <span className="text-[#D4AF37] font-serif font-bold">$</span>
            Pricing, Valuation & Port
          </h2>

          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Base Price (USD) *</label>
              <input
                type="number"
                required
                value={formData.price ?? 0}
                onChange={(e) => handleChange("price", parseFloat(e.target.value))}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Buy Now Price (USD)</label>
              <input
                type="number"
                value={formData.buyNowPrice || ""}
                onChange={(e) => handleChange("buyNowPrice", e.target.value ? parseFloat(e.target.value) : null)}
                placeholder="Optional"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Current Bid (USD)</label>
              <input
                type="number"
                value={formData.currentBid || ""}
                onChange={(e) => handleChange("currentBid", e.target.value ? parseFloat(e.target.value) : null)}
                placeholder="Optional"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Dispatch Port Location</label>
              <select
                value={formData.location || "Port of Miami, FL"}
                onChange={(e) => handleChange("location", e.target.value)}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="Port of Miami, FL">Port of Miami, FL</option>
                <option value="Port of Newark, NY/NJ">Port of Newark, NY/NJ</option>
                <option value="Port of Los Angeles, CA">Port of Los Angeles, CA</option>
                <option value="Port of Houston, TX">Port of Houston, TX</option>
                <option value="Port of Savannah, GA">Port of Savannah, GA</option>
              </select>
            </div>
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-3 gap-5 pt-2">
            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Condition Title</label>
              <select
                value={formData.condition || "Clean"}
                onChange={(e) => {
                  const cond = e.target.value;
                  handleChange("condition", cond);
                  handleChange("titleStatus", cond === "Salvage" ? "Salvage Title - Export Ready" : "Clean Title - Direct Export");
                }}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="Clean">Clean Title</option>
                <option value="Salvage">Salvage Title</option>
                <option value="Rebuilt">Rebuilt</option>
              </select>
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Operational Status</label>
              <select
                value={formData.status || "AVAILABLE"}
                onChange={(e) => handleChange("status", e.target.value)}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="AVAILABLE">AVAILABLE (In Stock)</option>
                <option value="IN_TRANSIT">IN TRANSIT (Ocean/Rail)</option>
                <option value="SOLD">SOLD</option>
                <option value="DELIVERED">DELIVERED</option>
              </select>
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Damage Description</label>
              <input
                type="text"
                value={formData.damage || ""}
                onChange={(e) => handleChange("damage", e.target.value)}
                placeholder="e.g. Normal Wear / Front End Damage"
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>
          </div>
        </div>

        {/* SECTION 3: Technical Specifications */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-6">
          <h2 className="text-sm font-medium text-white uppercase tracking-widest border-b border-white/5 pb-3">
            Technical Telemetry
          </h2>

          <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-5">
            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Mileage (Miles)</label>
              <input
                type="number"
                value={formData.mileage || 0}
                onChange={(e) => handleChange("mileage", parseInt(e.target.value))}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white font-mono rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Transmission</label>
              <select
                value={formData.transmission || "Automatic"}
                onChange={(e) => handleChange("transmission", e.target.value)}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="Automatic">Automatic</option>
                <option value="Manual">Manual</option>
                <option value="Dual-Clutch / PDK">Dual-Clutch / PDK</option>
                <option value="CVT">CVT</option>
              </select>
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Drivetrain</label>
              <select
                value={formData.drivetrain || "AWD"}
                onChange={(e) => handleChange("drivetrain", e.target.value)}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="AWD">AWD (All-Wheel Drive)</option>
                <option value="FWD">FWD (Front-Wheel Drive)</option>
                <option value="RWD">RWD (Rear-Wheel Drive)</option>
                <option value="4WD">4WD (Four-Wheel Drive)</option>
              </select>
            </div>

            <div>
              <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Fuel Type</label>
              <select
                value={formData.fuel || "Gasoline"}
                onChange={(e) => handleChange("fuel", e.target.value)}
                className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2.5 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              >
                <option value="Gasoline">Gasoline</option>
                <option value="Diesel">Diesel</option>
                <option value="Hybrid">Hybrid</option>
                <option value="Electric">Electric / EV</option>
              </select>
            </div>
          </div>

          <div>
            <label className="block text-[10px] uppercase tracking-widest text-white/50 mb-2">Vehicle Overview & Description</label>
            <textarea
              rows={4}
              value={formData.description || ""}
              onChange={(e) => handleChange("description", e.target.value)}
              placeholder="Provide export details, condition notes, mechanical audit telemetry..."
              className="w-full bg-[#0A0A0A] border border-white/10 text-white rounded-sm p-3 text-xs font-light focus:border-[#D4AF37] focus:outline-none"
            />
          </div>
        </div>

        {/* SECTION 4: Gallery & Media */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-6">
          <div className="flex justify-between items-center border-b border-white/5 pb-3">
            <h2 className="text-sm font-medium text-white uppercase tracking-widest flex items-center gap-2">
              <ImageIcon className="w-4 h-4 text-[#D4AF37]" />
              Vehicle Imagery & Gallery
            </h2>
            <span className="text-[10px] text-white/40">
              {(formData.images || []).length} Photo(s) Attached
            </span>
          </div>

          {/* Current Gallery Grid */}
          <div className="grid grid-cols-2 sm:grid-cols-4 gap-4">
            {(formData.images || []).map((imgUrl, idx) => (
              <div key={idx} className="relative group rounded-sm overflow-hidden border border-white/10 bg-black aspect-video">
                <img src={imgUrl} alt={`Upload ${idx}`} className="w-full h-full object-cover" />
                
                {/* Primary Tag */}
                {idx === 0 && (
                  <span className="absolute top-2 left-2 bg-[#D4AF37] text-black text-[8px] font-bold uppercase tracking-wider px-1.5 py-0.5 rounded-xs">
                    Primary
                  </span>
                )}

                {/* Hover overlay controls */}
                <div className="absolute inset-0 bg-black/70 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center gap-2">
                  {idx !== 0 && (
                    <button
                      type="button"
                      onClick={() => handleSetPrimaryImage(idx)}
                      title="Set as Primary"
                      className="p-1.5 bg-white/10 hover:bg-[#D4AF37] hover:text-black text-white rounded-sm text-[9px] uppercase font-bold"
                    >
                      Make Main
                    </button>
                  )}
                  <button
                    type="button"
                    onClick={() => handleRemoveImage(idx)}
                    title="Remove Photo"
                    className="p-1.5 bg-red-900/60 hover:bg-red-600 text-white rounded-sm"
                  >
                    <Trash2 className="w-3.5 h-3.5" />
                  </button>
                </div>
              </div>
            ))}
          </div>

          {/* Add Image Inputs */}
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4 pt-2">
            {/* Direct URL input */}
            <div className="flex gap-2">
              <input
                type="url"
                placeholder="Paste image URL (https://...)"
                value={newImageUrl}
                onChange={(e) => setNewImageUrl(e.target.value)}
                className="flex-1 bg-[#0A0A0A] border border-white/10 text-white rounded-sm py-2 px-3 text-xs focus:border-[#D4AF37] focus:outline-none"
              />
              <button
                type="button"
                onClick={() => handleAddImage(newImageUrl)}
                className="px-4 py-2 bg-white/10 hover:bg-white/20 text-white text-[10px] uppercase font-bold tracking-wider rounded-sm transition-colors"
              >
                Add URL
              </button>
            </div>

            {/* Local file upload */}
            <div>
              <label className="flex items-center justify-center gap-2 px-4 py-2 border border-white/15 hover:border-[#D4AF37] bg-[#0A0A0A] text-white/70 hover:text-white rounded-sm text-xs cursor-pointer transition-colors">
                <Upload className="w-4 h-4 text-[#D4AF37]" />
                <span>Upload Photos from Device</span>
                <input
                  type="file"
                  multiple
                  accept="image/*"
                  onChange={handleFileUpload}
                  className="hidden"
                />
              </label>
            </div>
          </div>

          {/* Quick presets */}
          <div>
            <div className="text-[10px] uppercase tracking-widest text-white/40 mb-2">
              Quick Automotive Presets:
            </div>
            <div className="flex flex-wrap gap-2">
              {CURATED_AUTO_PRESETS.map((preset, idx) => (
                <button
                  key={idx}
                  type="button"
                  onClick={() => handleAddImage(preset.url)}
                  className="text-[10px] px-2.5 py-1 bg-white/5 hover:bg-[#D4AF37]/20 hover:text-[#D4AF37] border border-white/10 rounded-sm text-white/60 transition-colors"
                >
                  + {preset.label}
                </button>
              ))}
            </div>
          </div>
        </div>

        {/* SECTION 5: Publishing & Visibility */}
        <div className="bg-[#111] border border-white/10 rounded-sm p-6 space-y-4">
          <h2 className="text-sm font-medium text-white uppercase tracking-widest border-b border-white/5 pb-3">
            Marketplace Visibility
          </h2>

          <div className="flex flex-col sm:flex-row gap-6">
            <label className="flex items-center gap-3 cursor-pointer">
              <input
                type="checkbox"
                checked={formData.published !== false && formData.publicationStatus !== "Draft"}
                onChange={(e) => {
                  const isPub = e.target.checked;
                  handleChange("published", isPub);
                  handleChange("publicationStatus", isPub ? "Published" : "Draft");
                }}
                className="w-4 h-4 rounded-xs text-[#D4AF37] focus:ring-[#D4AF37] bg-[#0A0A0A] border-white/20"
              />
              <div>
                <span className="text-xs font-medium text-white block">Published on Public Marketplace</span>
                <span className="text-[10px] text-white/40">Vehicle will be live and searchable by international buyers</span>
              </div>
            </label>

            <label className="flex items-center gap-3 cursor-pointer">
              <input
                type="checkbox"
                checked={Boolean(formData.featured)}
                onChange={(e) => handleChange("featured", e.target.checked)}
                className="w-4 h-4 rounded-xs text-[#D4AF37] focus:ring-[#D4AF37] bg-[#0A0A0A] border-white/20"
              />
              <div>
                <span className="text-xs font-medium text-white block">Featured in Homepage Showcase</span>
                <span className="text-[10px] text-white/40">Promote this vehicle on the primary curated landing deck</span>
              </div>
            </label>
          </div>
        </div>

        {/* Bottom Actions */}
        <div className="flex justify-between items-center pt-4 border-t border-white/10">
          <Link
            to="/admin/inventory"
            className="px-5 py-3 border border-white/10 hover:border-white/30 text-white/70 hover:text-white text-[10px] uppercase font-bold tracking-widest rounded-sm transition-colors"
          >
            Cancel
          </Link>

          <button
            type="submit"
            disabled={saving}
            className="bg-[#D4AF37] hover:bg-white text-black px-8 py-3.5 rounded-sm text-[10px] font-bold uppercase tracking-widest transition-colors flex items-center gap-2 shadow-xl disabled:opacity-50"
          >
            {saving ? <Loader2 className="w-4 h-4 animate-spin" /> : <Save className="w-4 h-4" />}
            <span>{isEditing ? "Update Specifications" : "Register Vehicle & Publish"}</span>
          </button>
        </div>
      </form>
    </div>
  );
}
