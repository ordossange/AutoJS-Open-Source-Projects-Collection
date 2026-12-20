import React, { useRef, useState } from 'react';
import { RecommendedProduct } from './ChatInterface';
import { motion } from 'motion/react';
import { 
  CreditCard, 
  Landmark, 
  CarFront, 
  ArrowRight, 
  CheckCircle2, 
  Percent, 
  DollarSign, 
  UploadCloud, 
  Sparkles, 
  Zap, 
  Coins, 
  Camera, 
  Check 
} from 'lucide-react';

export const TEST_VEHICLES = [
  {
    id: 'hilux',
    name: 'Toyota Hilux Revo',
    type: 'Pickup Truck',
    year: 2021,
    desc: "Thailand's favorite pickup. Workhorse for farmers and local market vendors.",
    image: 'https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&w=800&q=80',
    color: 'Silver Metallic',
    marketValue: '580,000 THB',
    maxLoan: '493,000 THB'
  },
  {
    id: 'wave',
    name: 'Honda Wave 110i',
    type: 'Motorcycle',
    year: 2023,
    desc: 'The legendary daily scooter. Trusted commuter for millions of Thai families.',
    image: 'https://images.unsplash.com/photo-1568772585407-9361f9bf3a87?auto=format&fit=crop&w=800&q=80',
    color: 'Active Red-Black',
    marketValue: '43,000 THB',
    maxLoan: '36,500 THB'
  },
  {
    id: 'civic',
    name: 'Honda Civic RS',
    type: 'Car (Sedan)',
    year: 2020,
    desc: 'Sleek, reliable family sedan. Modern design with premium comfort.',
    image: 'https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&w=800&q=80',
    color: 'Crystal Black',
    marketValue: '740,000 THB',
    maxLoan: '629,000 THB'
  }
];

interface Props {
  recommendations: RecommendedProduct[];
  onSelectProduct: (product: RecommendedProduct) => void;
  onSelectVehicleImage: (base64: string, hint: string) => void;
  onStartUploadLoading: () => void;
}

export function ProductRecommendations({ 
  recommendations, 
  onSelectProduct, 
  onSelectVehicleImage,
  onStartUploadLoading
}: Props) {
  const fileInputRef = useRef<HTMLInputElement>(null);
  const [isDragging, setIsDragging] = useState(false);

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const file = e.target.files?.[0];
    if (!file) return;
    processFile(file);
  };

  const processFile = (file: File) => {
    onStartUploadLoading();
    const reader = new FileReader();
    reader.onloadend = () => {
      const base64String = reader.result as string;
      onSelectVehicleImage(base64String, file.name);
    };
    reader.readAsDataURL(file);
  };

  const handleDragOver = (e: React.DragEvent) => {
    e.preventDefault();
    setIsDragging(true);
  };

  const handleDragLeave = () => {
    setIsDragging(false);
  };

  const handleDrop = (e: React.DragEvent) => {
    e.preventDefault();
    setIsDragging(false);
    const file = e.dataTransfer.files?.[0];
    if (file) {
      processFile(file);
    }
  };

  const loadTestVehicle = async (id: string) => {
    onStartUploadLoading();
    const vehicle = TEST_VEHICLES.find(v => v.id === id);
    if (!vehicle) return;

    // To provide high-fidelity simulation or actual fetch, we convert its public Unsplash image
    // into a beautiful base64 data structure or fetch it. Since Unsplash allows public access, 
    // we can fetch or just simulate the base64 encoding by sending a request.
    // If fetch fails due to CORS, we can fall back immediately.
    try {
      const response = await fetch(vehicle.image);
      const blob = await response.blob();
      const reader = new FileReader();
      reader.onloadend = () => {
        onSelectVehicleImage(reader.result as string, vehicle.id);
      };
      reader.readAsDataURL(blob);
    } catch (err) {
      console.warn("CORS restriction on direct Unsplash fetch, using local mock image flow.");
      // Fallback: just pass a dummy base64 string with the ID hint
      // The gemini.ts analyzeVehicleImage handles the hint perfectly
      setTimeout(() => {
        onSelectVehicleImage("data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", vehicle.id);
      }, 1000);
    }
  };

  const getIcon = (category: string) => {
    switch (category.toLowerCase()) {
      case 'motorcycle': return <Coins className="w-8 h-8 text-orange-500" />;
      case 'car': return <CarFront className="w-8 h-8 text-orange-500" />;
      case 'pickup truck': return <CarFront className="w-8 h-8 text-orange-500" />;
      default: return <Coins className="w-8 h-8 text-orange-500" />;
    }
  };

  return (
    <div className="flex flex-col gap-12 max-w-6xl mx-auto pb-12 text-slate-900">
      
      {/* Top Section: Interactive Upload Zone & Hero */}
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-8 items-stretch">
        
        {/* Upload Panel (Left - 7 columns) */}
        <div className="lg:col-span-7 flex flex-col">
          <div 
            onDragOver={handleDragOver}
            onDragLeave={handleDragLeave}
            onDrop={handleDrop}
            onClick={() => fileInputRef.current?.click()}
            className={`flex-1 border-2 border-dashed rounded-[32px] p-10 flex flex-col items-center justify-center text-center cursor-pointer transition-all duration-500 ${
              isDragging 
                ? 'border-orange-500 bg-orange-500/5 scale-[0.99] shadow-inner' 
                : 'border-slate-200 hover:border-orange-400 hover:bg-orange-500/[0.01] bg-white shadow-sm hover:shadow-md'
            }`}
          >
            <input 
              type="file" 
              ref={fileInputRef} 
              onChange={handleFileChange} 
              accept="image/*" 
              className="hidden" 
            />
            
            <div className="w-20 h-20 rounded-full bg-orange-50 flex items-center justify-center mb-6 shadow-sm border border-orange-100 text-orange-500">
              <UploadCloud className="w-10 h-10 animate-pulse" />
            </div>
            
            <h3 className="text-2xl font-semibold text-slate-800 mb-2 tracking-tight">
              Upload Your Vehicle Photo
            </h3>
            <p className="text-slate-500 max-w-md mx-auto text-sm mb-4 leading-relaxed">
              Drag & drop a photo of your car or motorcycle here, or click to browse. 
              Our AI Underwriter will instantly estimate its value and approve your loan limit!
            </p>
            
            <div className="flex gap-4 items-center text-xs font-bold text-orange-500 uppercase tracking-wider bg-orange-50 px-4 py-2 rounded-full border border-orange-100">
              <Camera className="w-4 h-4" />
              <span>Supports JPG, PNG (Max 5MB)</span>
            </div>
          </div>
        </div>

        {/* Trust & Info Card (Right - 5 columns) */}
        <div className="lg:col-span-5 bg-slate-900 text-white rounded-[32px] p-8 flex flex-col justify-between relative overflow-hidden shadow-2xl">
          <div className="absolute top-0 right-0 p-16 bg-orange-500/10 rounded-full blur-3xl pointer-events-none" />
          
          <div>
            <div className="flex items-center gap-2 text-orange-400 mb-6">
              <Sparkles className="w-5 h-5" />
              <span className="text-xs font-bold uppercase tracking-widest">Instant Title Loans</span>
            </div>
            <h3 className="text-3xl font-light tracking-tight mb-6 leading-tight">
              Why a Title Loan with <strong className="font-semibold text-orange-400">AutoX</strong>?
            </h3>
            
            <ul className="space-y-5">
              {[
                "Get Cash in 10 Minutes! Quick online check & approval.",
                "No Bank Statement or Guarantor required.",
                "Keep your vehicle to drive! No park-deposit needed.",
                "Highest Loan-to-Value (LTV) in Thailand - up to 85%."
              ].map((item, i) => (
                <li key={i} className="flex items-start gap-3">
                  <div className="w-5 h-5 rounded-full bg-orange-500/20 flex items-center justify-center text-orange-400 mt-0.5 shrink-0">
                    <Check className="w-3.5 h-3.5" />
                  </div>
                  <span className="text-slate-300 text-sm leading-relaxed">{item}</span>
                </li>
              ))}
            </ul>
          </div>

          <div className="mt-10 border-t border-slate-800 pt-6 flex justify-between items-center">
            <div>
              <p className="text-[10px] font-bold text-slate-500 uppercase tracking-wider">Underwritten by</p>
              <h4 className="text-sm font-bold text-orange-400">AutoX Ngern Chaiyo (SCBX Group)</h4>
            </div>
            <div className="flex gap-2 bg-slate-800/50 px-3 py-1.5 rounded-xl border border-slate-800">
              <Zap className="w-4 h-4 text-orange-400 mt-0.5" />
              <span className="text-xs font-bold text-slate-300 font-mono">10 MINS</span>
            </div>
          </div>
        </div>
      </div>

      {/* Middle Section: Quick Start Vehicle Templates */}
      <div>
        <h3 className="text-sm font-bold text-slate-400 uppercase tracking-[0.25em] mb-6">
          Or test instantly with one of our sample vehicles
        </h3>
        
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
          {TEST_VEHICLES.map((item) => (
            <motion.div
              key={item.id}
              whileHover={{ y: -8, scale: 1.02 }}
              onClick={() => loadTestVehicle(item.id)}
              className="bg-white border border-slate-200 rounded-3xl overflow-hidden shadow-sm hover:shadow-xl hover:border-orange-300 transition-all duration-300 cursor-pointer flex flex-col text-left group"
            >
              <div className="h-48 relative overflow-hidden bg-slate-100 shrink-0">
                <img 
                  src={item.image} 
                  alt={item.name}
                  className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500" 
                />
                <div className="absolute inset-0 bg-gradient-to-t from-black/45 to-transparent" />
                <span className="absolute bottom-4 left-4 px-3 py-1 bg-orange-500 text-white text-[10px] font-bold uppercase tracking-widest rounded-full shadow-md">
                  {item.type}
                </span>
              </div>
              
              <div className="p-6 flex-1 flex flex-col justify-between">
                <div>
                  <h4 className="text-xl font-bold text-slate-800 mb-1 leading-tight group-hover:text-orange-600 transition-colors">
                    {item.name}
                  </h4>
                  <p className="text-slate-400 text-xs mb-3 font-semibold">{item.color} • {item.year}</p>
                  <p className="text-slate-500 text-xs leading-relaxed mb-6">
                    {item.desc}
                  </p>
                </div>

                <div className="border-t border-slate-100 pt-4 flex justify-between items-center">
                  <div>
                    <span className="text-[9px] font-bold text-slate-400 uppercase tracking-wider block">Estimated Value</span>
                    <span className="text-sm font-bold text-slate-700">{item.marketValue}</span>
                  </div>
                  <div className="text-right">
                    <span className="text-[9px] font-bold text-orange-500 uppercase tracking-wider block">Max Loan limit</span>
                    <span className="text-sm font-extrabold text-orange-500">{item.maxLoan}</span>
                  </div>
                </div>
              </div>
            </motion.div>
          ))}
        </div>
      </div>

      {/* Bottom Section: Recommended Title Loan Products (if recommended by Chaiyo) */}
      {recommendations.length > 0 && (
        <div className="mt-4 border-t border-slate-100 pt-10 text-left">
          <div className="flex items-center gap-3 mb-8">
            <div className="w-2 h-6 bg-orange-500 rounded-full" />
            <h3 className="text-2xl font-bold text-slate-800 tracking-tight">
              Chaiyo's Tailored Loan Products for You
            </h3>
          </div>
          
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
            {recommendations.map((rec, i) => (
              <motion.div
                key={rec.productId}
                initial={{ opacity: 0, y: 20 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ delay: i * 0.1 }}
                className="bg-white border border-slate-200 rounded-3xl p-6 shadow-sm hover:shadow-xl hover:border-orange-300 transition-all duration-300 flex flex-col cursor-pointer group relative overflow-hidden"
                onClick={() => onSelectProduct(rec)}
              >
                <div className="w-14 h-14 bg-orange-50 rounded-2xl flex items-center justify-center mb-6 border border-orange-100">
                  {getIcon(rec.category)}
                </div>
                
                <span className="text-[10px] uppercase font-bold tracking-widest text-orange-600 mb-2">
                  {rec.category}
                </span>
                <h3 className="text-xl font-bold text-slate-800 mb-3 leading-tight group-hover:text-orange-700 transition-colors">
                  {rec.productName}
                </h3>
                <p className="text-slate-500 text-xs mb-6 leading-relaxed">
                  {rec.reason}
                </p>

                <div className="flex-1 flex flex-col gap-4 mb-8">
                  {(rec.interestRate || rec.feeInfo) && (
                    <div className="flex flex-col gap-2 p-4 bg-slate-50 rounded-2xl border border-slate-100">
                      {rec.interestRate && (
                        <div className="flex items-start gap-2">
                          <Percent className="w-4 h-4 text-slate-400 mt-0.5 shrink-0" />
                          <span className="text-xs text-slate-700 leading-tight"><span className="font-semibold">Rate:</span> {rec.interestRate}</span>
                        </div>
                      )}
                      {rec.feeInfo && (
                        <div className="flex items-start gap-2">
                          <DollarSign className="w-4 h-4 text-slate-400 mt-0.5 shrink-0" />
                          <span className="text-xs text-slate-700 leading-tight"><span className="font-semibold">Fees:</span> {rec.feeInfo}</span>
                        </div>
                      )}
                    </div>
                  )}

                  {rec.features && rec.features.length > 0 && (
                    <ul className="space-y-2.5 mt-2">
                      {rec.features.map((feature, idx) => (
                        <li key={idx} className="flex items-start gap-2.5">
                          <CheckCircle2 className="w-4 h-4 text-orange-500 mt-0.5 shrink-0" />
                          <span className="text-xs text-slate-600 leading-tight">{feature}</span>
                        </li>
                      ))}
                    </ul>
                  )}
                </div>
                
                <div className="flex items-center text-xs font-bold uppercase tracking-wider text-orange-600 group-hover:text-orange-500 transition-colors mt-auto">
                  Select Loan Type
                  <ArrowRight className="w-4 h-4 ml-2 group-hover:translate-x-1 transition-transform" />
                </div>
              </motion.div>
            ))}
          </div>
        </div>
      )}

    </div>
  );
}
