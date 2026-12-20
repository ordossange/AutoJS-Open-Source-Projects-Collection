'use client';
import { useState, useEffect } from 'react';
import { useParams, useRouter } from 'next/navigation';
import Link from 'next/link';
import { MapPin, Gauge, Fuel, Cog, Calendar, Phone, MessageCircle, Heart, Share2, Shield, CheckCircle, ArrowLeft, Eye } from 'lucide-react';
import { getBike } from '@/lib/api';
import toast from 'react-hot-toast';

const formatPrice = (p) => {
  if (p >= 10000000) return `PKR ${(p / 10000000).toFixed(2)} Crore`;
  if (p >= 100000) return `PKR ${(p / 100000).toFixed(2)} Lakh`;
  return `PKR ${p?.toLocaleString()}`;
};

export default function BikeDetailPage() {
  const { id } = useParams();
  const router = useRouter();
  const [bike, setBike] = useState(null);
  const [loading, setLoading] = useState(true);
  const [activeImg, setActiveImg] = useState(0);
  const [saved, setSaved] = useState(false);

  useEffect(() => {
    getBike(id)
      .then(r => setBike(r.data.bike))
      .catch(() => toast.error('Bike not found'))
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) return (
    <div className="min-h-screen bg-[#05080f] pt-24 flex items-center justify-center">
      <div className="w-12 h-12 border-2 border-blue-500 border-t-transparent rounded-full animate-spin" />
    </div>
  );

  if (!bike) return (
    <div className="min-h-screen bg-[#05080f] pt-24 flex items-center justify-center">
      <div className="text-center">
        <h2 className="text-white text-2xl font-display font-bold mb-4">Listing Not Found</h2>
        <Link href="/bikes" className="btn-primary">Back to Bikes</Link>
      </div>
    </div>
  );

  const images = bike.images?.length ? bike.images : [`https://source.unsplash.com/800x600/?motorcycle,${bike.make?.toLowerCase()}`];
  const whatsappMsg = encodeURIComponent(`Hi, I'm interested in your ${bike.title} listed on AutoXchange PK. Is it still available?`);

  const specs = [
    { label: 'Make',        value: bike.make },
    { label: 'Model',       value: bike.model },
    { label: 'Year',        value: bike.year },
    { label: 'Mileage',     value: bike.mileage ? `${bike.mileage?.toLocaleString()} km` : 'N/A' },
    { label: 'Engine',      value: bike.engineCC ? `${bike.engineCC}cc` : 'N/A' },
    { label: 'Fuel Type',   value: bike.fuelType },
    { label: 'Bike Type',   value: bike.bikeType },
    { label: 'Color',       value: bike.color },
    { label: 'Condition',   value: bike.condition },
    { label: 'Registered',  value: bike.registeredCity },
  ].filter(s => s.value);

  return (
    <div className="min-h-screen bg-[#05080f] pt-20">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-6">
        {/* Breadcrumb */}
        <div className="flex items-center gap-2 text-sm text-slate-500 mb-6">
          <button onClick={() => router.back()} className="flex items-center gap-1 hover:text-blue-400 transition-colors">
            <ArrowLeft className="w-4 h-4" /> Back
          </button>
          <span>/</span>
          <Link href="/bikes" className="hover:text-blue-400 transition-colors">Bikes</Link>
          <span>/</span>
          <span className="text-slate-400 truncate">{bike.title}</span>
        </div>

        <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
          {/* Left */}
          <div className="lg:col-span-2 space-y-6">
            {/* Gallery */}
            <div className="card overflow-hidden">
              <div className="relative aspect-[16/10] bg-[#111827]">
                <img src={images[activeImg]} alt={bike.title} className="w-full h-full object-cover"
                  onError={e => e.target.src = `https://source.unsplash.com/800x600/?motorcycle`} />
                <div className="absolute bottom-4 right-4 badge bg-[#0b1120]/80 text-slate-300">
                  <Eye className="w-3 h-3" /> {bike.views} views
                </div>
              </div>
              {images.length > 1 && (
                <div className="flex gap-2 p-3 overflow-x-auto">
                  {images.map((img, i) => (
                    <button key={i} onClick={() => setActiveImg(i)}
                      className={`flex-shrink-0 w-20 h-14 rounded-lg overflow-hidden border-2 transition-all ${activeImg === i ? 'border-blue-500' : 'border-[#1a2540] opacity-60'}`}>
                      <img src={img} alt="" className="w-full h-full object-cover" />
                    </button>
                  ))}
                </div>
              )}
            </div>

            {/* Title & Price */}
            <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-6">
              <div className="flex items-start justify-between gap-4 flex-wrap">
                <div>
                  <h1 className="text-2xl font-display font-bold text-white mb-2">{bike.title}</h1>
                  <div className="flex items-center gap-3 text-sm text-slate-500">
                    <span className="flex items-center gap-1"><MapPin className="w-4 h-4" />{bike.location?.city || bike.registeredCity || 'Pakistan'}</span>
                    <span className="flex items-center gap-1"><Calendar className="w-4 h-4" />{new Date(bike.createdAt).toLocaleDateString('en-PK', { day:'numeric', month:'short', year:'numeric' })}</span>
                  </div>
                </div>
                <div className="text-right">
                  <div className="text-3xl font-display font-bold text-blue-500">{formatPrice(bike.price)}</div>
                  <span className={`badge mt-1 ${bike.condition === 'New' ? 'bg-blue-600/20 text-blue-400' : 'bg-[#111827] text-slate-400'}`}>{bike.condition}</span>
                </div>
              </div>

              <div className="grid grid-cols-3 gap-3 mt-6">
                {[
                  { icon: Gauge, label: 'Mileage', value: bike.mileage ? `${(bike.mileage/1000).toFixed(0)}k km` : 'New' },
                  { icon: Cog,   label: 'Engine',  value: bike.engineCC ? `${bike.engineCC}cc` : 'N/A' },
                  { icon: Fuel,  label: 'Fuel',    value: bike.fuelType },
                ].map(({ icon: Icon, label, value }) => (
                  <div key={label} className="bg-[#111827]/60 rounded-xl p-3 text-center">
                    <Icon className="w-5 h-5 text-blue-500 mx-auto mb-1" />
                    <p className="text-slate-500 text-xs">{label}</p>
                    <p className="text-white text-sm font-medium">{value}</p>
                  </div>
                ))}
              </div>
            </div>

            {/* Specs */}
            <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-6">
              <h2 className="text-white font-display font-semibold text-lg mb-4">Specifications</h2>
              <div className="grid grid-cols-2 gap-3">
                {specs.map(({ label, value }) => (
                  <div key={label} className="flex items-center justify-between py-2 border-b border-[#1a2540] last:border-0">
                    <span className="text-slate-500 text-sm">{label}</span>
                    <span className="text-slate-200 text-sm font-medium">{value}</span>
                  </div>
                ))}
              </div>
            </div>

            {bike.description && (
              <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-6">
                <h2 className="text-white font-display font-semibold text-lg mb-4">Description</h2>
                <p className="text-slate-400 text-sm leading-relaxed whitespace-pre-line">{bike.description}</p>
              </div>
            )}
          </div>

          {/* Right: Contact */}
          <div>
            <div className="bg-[#0b1120] border border-[#1a2540] rounded-2xl p-6 sticky top-24">
              <h3 className="text-white font-display font-semibold text-lg mb-4">Contact Seller</h3>
              {bike.seller && (
                <div className="flex items-center gap-3 mb-5 pb-5 border-b border-[#1a2540]">
                  <div className="w-12 h-12 rounded-full bg-gradient-to-br from-blue-500 to-blue-700 flex items-center justify-center text-lg font-bold text-white flex-shrink-0">
                    {bike.seller.name?.[0]?.toUpperCase()}
                  </div>
                  <div>
                    <p className="text-white font-semibold">{bike.seller.name}</p>
                    <p className="text-slate-500 text-xs">{bike.seller.city || 'Pakistan'}</p>
                  </div>
                </div>
              )}
              <div className="space-y-3">
                {bike.seller?.phone && (
                  <a href={`tel:${bike.seller.phone}`} className="btn-primary w-full justify-center">
                    <Phone className="w-4 h-4" /> Call Seller
                  </a>
                )}
                {bike.seller?.phone && (
                  <a href={`https://wa.me/92${bike.seller.phone?.replace(/\D/g,'').slice(-10)}?text=${whatsappMsg}`}
                    target="_blank" rel="noopener noreferrer"
                    className="w-full flex items-center justify-center gap-2 bg-green-600 hover:bg-green-700 text-white font-semibold px-6 py-3 rounded-xl transition-all">
                    <MessageCircle className="w-4 h-4" /> WhatsApp
                  </a>
                )}
                <div className="flex gap-2">
                  <button onClick={() => { setSaved(!saved); toast.success(saved ? 'Removed' : 'Saved!'); }}
                    className={`flex-1 flex items-center justify-center gap-2 py-3 rounded-xl border text-sm font-medium transition-all ${saved ? 'bg-red-500/10 border-red-500/30 text-red-400' : 'bg-[#111827] border-[#1a2540] text-slate-400'}`}>
                    <Heart className={`w-4 h-4 ${saved ? 'fill-current' : ''}`} /> Save
                  </button>
                  <button onClick={() => { navigator.clipboard.writeText(window.location.href); toast.success('Link copied!'); }}
                    className="flex-1 flex items-center justify-center gap-2 py-3 rounded-xl border border-[#1a2540] bg-[#111827] text-slate-400 text-sm font-medium">
                    <Share2 className="w-4 h-4" /> Share
                  </button>
                </div>
              </div>
              <div className="mt-5 pt-5 border-t border-[#1a2540]">
                <p className="text-slate-500 text-xs font-semibold uppercase tracking-wider mb-3">Safety Tips</p>
                <ul className="space-y-2 text-xs text-slate-500">
                  {['Meet in a safe, public location','Verify all documents before paying','Get a test ride in a safe area','Never pay in advance without inspection'].map(t => (
                    <li key={t} className="flex items-start gap-2"><CheckCircle className="w-3.5 h-3.5 text-green-500 flex-shrink-0 mt-0.5" />{t}</li>
                  ))}
                </ul>
              </div>
              <div className="mt-5 pt-5 border-t border-[#1a2540]">
                <Link href="/inspections" className="block w-full text-center bg-blue-600/10 hover:bg-blue-600/20 border border-blue-600/20 text-blue-400 font-medium py-3 rounded-xl transition-all text-sm">
                  <Shield className="w-4 h-4 inline mr-1" /> Book Inspection
                </Link>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
