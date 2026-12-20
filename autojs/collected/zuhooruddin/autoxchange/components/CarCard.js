'use client';
import Link from 'next/link';
import { MapPin, Gauge, Fuel, Cog, Eye, Star, Shield } from 'lucide-react';

const formatPrice = (p) => {
  if (!p) return 'Contact for Price';
  if (p >= 10000000) return `PKR ${(p / 10000000).toFixed(1)} Cr`;
  if (p >= 100000)   return `PKR ${(p / 100000).toFixed(1)} Lakh`;
  return `PKR ${p?.toLocaleString()}`;
};

export default function CarCard({ car, type = 'car' }) {
  const href   = type === 'bike' ? `/bikes/${car._id}` : `/cars/${car._id}`;
  const imgSrc = car.thumbnail || car.images?.[0]
    || `https://source.unsplash.com/400x280/?${type},${car.make?.toLowerCase()}&sig=${car._id}`;

  return (
    <Link href={href}
      className="group bg-[#0b1120] border border-[#1a2540] rounded-2xl overflow-hidden
                 hover:border-blue-600/40 hover:shadow-xl hover:shadow-blue-950/60
                 hover:-translate-y-1 transition-all duration-300 block">

      {/* Image */}
      <div className="relative overflow-hidden aspect-[16/10]">
        <img
          src={imgSrc}
          alt={car.title}
          className="w-full h-full object-cover transition-transform duration-500 group-hover:scale-105"
          onError={e => { e.target.src = `https://source.unsplash.com/400x280/?${type}&sig=${Math.random()}`; }}
        />

        {/* Top badges */}
        <div className="absolute top-3 left-3 flex flex-wrap gap-1.5">
          {car.isFeatured && (
            <span className="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-xs font-semibold
                             bg-blue-600/90 text-white backdrop-blur-sm">
              <Star className="w-3 h-3 fill-current" /> Featured
            </span>
          )}
          {car.isVerified && (
            <span className="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-xs font-semibold
                             bg-cyan-500/90 text-[#05080f] backdrop-blur-sm">
              <Shield className="w-3 h-3" /> Verified
            </span>
          )}
        </div>

        {/* Views */}
        <div className="absolute top-3 right-3">
          <span className="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-xs
                           bg-[#05080f]/80 text-slate-400 backdrop-blur-sm">
            <Eye className="w-3 h-3" /> {car.views || 0}
          </span>
        </div>

        {/* Price overlay */}
        <div className="absolute inset-x-0 bottom-0 h-20
                        bg-gradient-to-t from-[#05080f] via-[#05080f]/60 to-transparent" />
        <div className="absolute bottom-3 left-3">
          <span className="text-xl font-display font-bold text-white drop-shadow-lg">
            {formatPrice(car.price)}
          </span>
        </div>

        {/* Condition pill */}
        <div className="absolute bottom-3 right-3">
          <span className={`text-xs font-semibold px-2 py-0.5 rounded-full
            ${car.condition === 'New'
              ? 'bg-blue-500/90 text-white'
              : 'bg-[#111827]/90 text-slate-400'}`}>
            {car.condition}
          </span>
        </div>
      </div>

      {/* Body */}
      <div className="p-4">
        <h3 className="text-white font-semibold text-sm leading-snug mb-1.5
                       group-hover:text-blue-400 transition-colors line-clamp-1">
          {car.title}
        </h3>

        <div className="flex items-center gap-1.5 text-slate-500 text-xs mb-3">
          <MapPin className="w-3 h-3 flex-shrink-0" />
          <span>{car.location?.city || car.registeredCity || 'Pakistan'}</span>
          <span className="text-slate-700">·</span>
          <span>{car.year}</span>
        </div>

        {/* Quick specs */}
        <div className="grid grid-cols-3 gap-2">
          {[
            { icon: Gauge, val: car.mileage != null ? `${Math.round(car.mileage / 1000)}k km` : 'New' },
            { icon: Fuel,  val: car.fuelType || '—' },
            { icon: Cog,   val: car.transmission || (car.engineCC ? `${car.engineCC}cc` : '—') },
          ].map(({ icon: Icon, val }) => (
            <div key={val}
              className="flex flex-col items-center bg-[#111827]/80 rounded-xl py-2 px-1 gap-1">
              <Icon className="w-3.5 h-3.5 text-blue-500" />
              <span className="text-slate-400 text-[10px] leading-none text-center truncate w-full text-center">
                {val}
              </span>
            </div>
          ))}
        </div>

        {/* Seller */}
        {car.seller && (
          <div className="mt-3 pt-3 border-t border-[#1a2540] flex items-center gap-2">
            <div className="w-5 h-5 rounded-full bg-gradient-to-br from-blue-500 to-cyan-500
                            flex items-center justify-center text-[10px] font-bold text-white flex-shrink-0">
              {car.seller?.name?.[0]?.toUpperCase() || 'S'}
            </div>
            <span className="text-slate-600 text-xs truncate">{car.seller?.name || 'Private Seller'}</span>
          </div>
        )}
      </div>
    </Link>
  );
}
