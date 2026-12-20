import React, { useState, useRef } from 'react';
import { OnboardingFormDisplay } from './components/OnboardingForm';
import { ChatInterface, ChatInterfaceRef, RecommendedProduct } from './components/ChatInterface';
import { ProductRecommendations } from './components/ProductRecommendations';
import { OnboardingForm, cn } from './lib/utils';
import { analyzeVehicleImage } from './lib/gemini';
import { 
  CreditCard, 
  ArrowLeft, 
  CheckCircle2, 
  PartyPopper, 
  Loader2, 
  FileCheck, 
  Sparkles, 
  QrCode, 
  PiggyBank, 
  Coins 
} from 'lucide-react';
import { motion, AnimatePresence } from 'motion/react';

export default function App() {
  const [formData, setFormData] = useState<OnboardingForm>({});
  const [phase, setPhase] = useState<'discovery' | 'onboarding' | 'confirmation'>('discovery');
  const [recommendations, setRecommendations] = useState<RecommendedProduct[]>([]);
  const [selectedProduct, setSelectedProduct] = useState<RecommendedProduct | null>(null);
  const [isUnderwriting, setIsUnderwriting] = useState(false);
  const [loadingStatus, setLoadingStatus] = useState('');
  
  const chatRef = useRef<ChatInterfaceRef>(null);

  const handleFormUpdate = (newData: Partial<OnboardingForm>) => {
    setFormData(prev => ({ ...prev, ...newData }));
  };

  const handleRecommendations = (recs: RecommendedProduct[]) => {
    setRecommendations(recs);
  };

  const handleSelectProduct = (product: RecommendedProduct) => {
    setSelectedProduct(product);
    
    // Pre-fill vehicleType based on category if selected
    let type: 'car' | 'motorcycle' | 'pickup' = 'car';
    if (product.category.toLowerCase().includes('motorcycle')) type = 'motorcycle';
    else if (product.category.toLowerCase().includes('pickup')) type = 'pickup';
    
    setFormData(prev => ({ ...prev, vehicleType: type }));
    setPhase('onboarding');
    if (chatRef.current) {
      chatRef.current.sendSystemMessage(`Customer selected the ${product.productName}. Acknowledge this choice and ask them to upload a photo of their vehicle to get a customized appraisal!`);
    }
  };

  // Image Underwriting Handler
  const handleSelectVehicleImage = async (base64: string, hint: string) => {
    setIsUnderwriting(true);
    setLoadingStatus('Uploading image to AutoX Secure Server...');
    
    setTimeout(() => setLoadingStatus('Gemini Multimodal Underwriter analyzing body structure...'), 600);
    setTimeout(() => setLoadingStatus('Verifying Thailand automobile valuation databases...'), 1200);
    
    try {
      const result = await analyzeVehicleImage(base64, hint);
      
      // Update form data with Gemini underwriting results
      const updatedData: OnboardingForm = {
        ...formData,
        vehicleType: result.vehicleType,
        make: result.make,
        model: result.model,
        year: result.year,
        color: result.color,
        licensePlate: result.licensePlate,
        isAuthenticPhoto: result.isAuthenticPhoto,
        fakeDetectionReason: result.fakeDetectionReason,
        conditionScore: result.conditionScore,
        conditionSummary: result.conditionSummary,
        estimatedValueThb: result.estimatedValueThb,
        maxLoanLimitThb: result.maxLoanLimitThb,
        requestedAmount: result.requestedAmount,
        tenureMonths: result.tenureMonths,
        imageUrl: base64 // preserve image preview
      };
      
      setFormData(updatedData);
      setIsUnderwriting(false);
      setPhase('onboarding');
      
      if (chatRef.current) {
        let textMessage = '';
        if (result.isAuthenticPhoto === false) {
          textMessage = `Oh! Sawatdee ka. I have completed the visual scan, but our Gemini 3.1 Flash vision inspection raised an authenticity flag! ⚠️ The uploaded photo may be stock, digital, or non-authentic: "${result.fakeDetectionReason}". Please verify the details on the dashboard. We can proceed, but our branch will require a manual override.`;
        } else {
          const plateStr = result.licensePlate && result.licensePlate !== 'NOT_FOUND' 
            ? `license plate "${result.licensePlate}"` 
            : "license plate";
          textMessage = `Wow! Awesome! Sawatdee ka! I just completed the scan of your vehicle with Gemini 3.1 Flash. I see a beautiful ${result.color} ${result.make} ${result.model} (${result.year}) in fantastic condition! I detected ${plateStr}. Market value: ${result.estimatedValueThb.toLocaleString()} Baht. After applying a strict 25% discount, I've approved your loan cap at ${result.maxLoanLimitThb.toLocaleString()} Baht! 🇹🇭 Sawatdee ka! Check the Loan Builder on your screen!`;
        }
        chatRef.current.sendSystemMessage(textMessage);
      }
    } catch (err) {
      console.error("Underwriting failed:", err);
      setIsUnderwriting(false);
    }
  };

  const handleSubmitApplication = () => {
    setPhase('confirmation');
    if (chatRef.current) {
      chatRef.current.sendSystemMessage(`Chaiyo! Title Loan Application Submitted successfully! Amount: ${formData.requestedAmount?.toLocaleString()} THB for ${formData.tenureMonths} months against ${formData.make} ${formData.model}. Congratulate them and provide the cashout QR code details.`);
    }
  };

  const handleReset = () => {
    setFormData({});
    setPhase('discovery');
    setSelectedProduct(null);
    setRecommendations([]);
  };

  // Validate if basic profile onboarding is filled (Name, Phone, National ID, Occupation)
  const isFormComplete = 
    formData.fullName && 
    formData.phoneNumber && 
    formData.nationalId && 
    formData.nationalId.length === 13 &&
    formData.occupation &&
    formData.requestedAmount;

  return (
    <div className="flex w-full min-h-screen bg-slate-100 overflow-hidden font-sans text-slate-900">
      {/* Left Sidebar: Assistant Interface */}
      <aside className="w-[450px] bg-slate-950 text-white flex flex-col shrink-0 border-r border-slate-900 relative z-10 shadow-2xl">
        <ChatInterface 
          ref={chatRef} 
          onFormUpdate={handleFormUpdate} 
          onRecommendations={handleRecommendations}
        />
      </aside>

      {/* Main Content: Dynamic Views */}
      <main className="flex-1 p-10 overflow-y-auto bg-slate-100 flex flex-col relative">
        <div className="absolute inset-0 bg-[linear-gradient(to_right,#f9731604_1px,transparent_1px),linear-gradient(to_bottom,#f9731604_1px,transparent_1px)] bg-[size:24px_24px] pointer-events-none"></div>
        
        {/* Loading Screen for AI Underwriting */}
        <AnimatePresence>
          {isUnderwriting && (
            <motion.div 
              initial={{ opacity: 0 }}
              exit={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              className="absolute inset-0 z-50 bg-slate-900/80 backdrop-blur-md flex flex-col items-center justify-center text-white p-8"
            >
              <div className="relative mb-8">
                <Loader2 className="w-16 h-16 text-orange-500 animate-spin" />
                <Sparkles className="w-6 h-6 text-yellow-400 absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 animate-pulse" />
              </div>
              <h3 className="text-2xl font-extrabold tracking-tight text-orange-400 mb-2">AutoX Underwriting Engine</h3>
              <p className="text-slate-300 font-medium text-sm animate-pulse">{loadingStatus}</p>
            </motion.div>
          )}
        </AnimatePresence>

        {phase === 'discovery' ? (
          <motion.div 
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            className="relative z-10 flex flex-col h-full max-w-5xl mx-auto w-full pt-4"
          >
            <header className="mb-10 text-left">
              <div className="flex items-center gap-2 text-orange-600 mb-2.5">
                <span className="w-8 h-0.5 bg-orange-600"></span>
                <span className="text-[10px] font-bold uppercase tracking-widest">AutoX Ngern Chaiyo</span>
              </div>
              <h2 className="text-4xl font-black text-slate-800 tracking-tight leading-tight">
                Get Instant Cash against your vehicle
              </h2>
              <p className="text-slate-500 mt-2 text-base max-w-2xl">
                Speak with Chaiyo, upload a photo, or select a test vehicle below to calculate your credit line instantly.
              </p>
            </header>
            
            <ProductRecommendations 
              recommendations={recommendations} 
              onSelectProduct={handleSelectProduct}
              onSelectVehicleImage={handleSelectVehicleImage}
              onStartUploadLoading={() => {
                setIsUnderwriting(true);
                setLoadingStatus('Initializing AutoX secure channel...');
              }}
            />
          </motion.div>
        ) : phase === 'onboarding' ? (
          <motion.div 
            initial={{ opacity: 0, x: 20 }}
            animate={{ opacity: 1, x: 0 }}
            className="relative z-10 flex flex-col max-w-5xl mx-auto w-full"
          >
            <button 
              onClick={() => setPhase('discovery')}
              className="flex items-center text-xs font-bold text-slate-400 hover:text-slate-700 transition-colors mb-8 uppercase tracking-widest bg-slate-200/50 self-start px-4 py-2 rounded-full border border-slate-200 shadow-sm"
            >
              <ArrowLeft className="w-4 h-4 mr-2" />
              Back to appraisal
            </button>

            <header className="mb-8 flex flex-col md:flex-row justify-between items-start md:items-end gap-6">
              <div>
                <div className="flex items-center space-x-2 text-orange-600 mb-2">
                  <span className="w-8 h-px bg-orange-600"></span>
                  <span className="text-[9px] font-extrabold uppercase tracking-widest">
                    {formData.year} {formData.make} {formData.model} Appraisal
                  </span>
                </div>
                <h2 className="text-4xl font-black text-slate-800 tracking-tight">Loan Offer & Application</h2>
                <p className="text-slate-400 mt-1 text-sm font-medium">
                  Review AI underwriting and customize loan terms.
                </p>
              </div>
              
              <div className="text-right shrink-0">
                <div className="flex space-x-2 mb-2">
                  {[1, 2, 3, 4].map((s) => {
                    // Calculate progressive steps completed
                    let filled = 0;
                    if (formData.requestedAmount) filled++;
                    if (formData.fullName) filled++;
                    if (formData.nationalId && formData.nationalId.length === 13) filled++;
                    if (formData.phoneNumber) filled++;
                    if (formData.occupation) filled++;
                    
                    const total = 5;
                    const progress = (filled / total) * 4;
                    return (
                      <div 
                        key={s} 
                        className={cn(
                          "w-8 h-1.5 rounded-full transition-colors duration-500",
                          progress >= s ? "bg-orange-500" : "bg-slate-200"
                        )} 
                      />
                    );
                  })}
                </div>
                <span className="text-[9px] font-bold text-slate-400 uppercase tracking-widest">Progress Form Completed</span>
              </div>
            </header>

            <div className="flex-1 bg-white border border-slate-200 p-8 rounded-[36px] shadow-md mb-10">
              <OnboardingFormDisplay data={formData} onFormUpdate={handleFormUpdate} />
            </div>

            <footer className="flex justify-between items-center border-t border-slate-200 pt-6 pb-4">
              <div className="flex items-center gap-2 text-slate-400">
                <CreditCard className="w-5 h-5 text-orange-500/60" />
                <span className="text-[9px] font-bold uppercase tracking-wider font-mono">AutoX Co., Ltd • Thailand</span>
              </div>
              <div className="flex gap-4">
                <button 
                  onClick={handleReset}
                  className="px-6 py-3.5 text-xs font-bold text-slate-400 uppercase tracking-widest hover:text-slate-600 transition-colors"
                >
                  Cancel
                </button>
                <button 
                  onClick={handleSubmitApplication}
                  disabled={!isFormComplete}
                  className={cn(
                    "px-10 py-4 bg-orange-500 text-slate-950 rounded-2xl text-xs font-extrabold uppercase tracking-[0.15em] shadow-xl transition-all duration-300 flex items-center gap-2.5",
                    !isFormComplete 
                      ? "opacity-30 cursor-not-allowed scale-95 bg-slate-300 text-slate-500 shadow-none" 
                      : "hover:bg-orange-400 hover:-translate-y-0.5 hover:shadow-orange-500/20"
                  )}
                >
                  <FileCheck className="w-4.5 h-4.5" />
                  Confirm & Submit Application
                </button>
              </div>
            </footer>
          </motion.div>
        ) : (
          <motion.div 
            initial={{ opacity: 0, scale: 0.95 }}
            animate={{ opacity: 1, scale: 1 }}
            className="relative z-10 flex flex-col items-center justify-center min-h-[80vh] max-w-2xl mx-auto text-center"
          >
            <div className="w-24 h-24 bg-orange-50 text-orange-500 rounded-full flex items-center justify-center mb-8 shadow-lg shadow-orange-500/10 border border-orange-100">
              <CheckCircle2 className="w-12 h-12" />
            </div>
            <h2 className="text-4xl font-black text-slate-800 tracking-tight mb-2">Loan Approved! Sawatdee ka!</h2>
            <p className="text-slate-500 text-sm font-medium mb-8 max-w-md leading-relaxed">
              Chaiyo! Your title loan application against your <strong>{formData.make} {formData.model}</strong> is instantly approved by the AutoX Underwriting engine.
            </p>
            
            {/* Spectacular Digital Ngern Chaiyo Loan Card */}
            <div className="w-full max-w-md bg-gradient-to-br from-slate-950 to-slate-900 text-white rounded-3xl p-6 border border-slate-800 shadow-2xl relative overflow-hidden mb-10 text-left select-none">
              {/* Glowing holographic elements */}
              <div className="absolute top-0 right-0 w-44 h-44 bg-orange-500/10 rounded-full blur-3xl pointer-events-none" />
              <div className="absolute bottom-0 left-0 w-24 h-24 bg-yellow-500/5 rounded-full blur-2xl pointer-events-none" />
              
              {/* Card Header */}
              <div className="flex justify-between items-start mb-8">
                <div>
                  <span className="text-[10px] font-extrabold text-orange-400 tracking-[0.25em] block">AUTOX</span>
                  <span className="text-[8px] font-bold text-slate-500 tracking-widest block">NGERN CHAIYO CARD</span>
                </div>
                <div className="flex gap-1 bg-orange-500/10 px-2.5 py-1 rounded-lg border border-orange-500/20">
                  <Sparkles className="w-3.5 h-3.5 text-orange-400 mt-0.5 shrink-0" />
                  <span className="text-[8px] font-black tracking-widest text-orange-400">INSTANT APPROVAL</span>
                </div>
              </div>

              {/* Chip & Card Info */}
              <div className="flex justify-between items-center mb-8">
                <div className="w-11 h-8 bg-gradient-to-br from-amber-400 to-yellow-200 rounded-lg border border-yellow-300/40 flex items-center justify-center shadow-inner">
                  <div className="w-6 h-5 border-r border-b border-slate-700/30 rounded-sm" />
                </div>
                <span className="text-xs font-mono tracking-[0.2em] text-slate-400 font-semibold">9823 4819 8374 0129</span>
              </div>

              {/* Valuation & Repayment */}
              <div className="grid grid-cols-2 gap-4 mb-8 border-t border-b border-slate-800 py-4">
                <div>
                  <span className="text-[8px] font-bold text-slate-500 uppercase tracking-wider block">Approved Cash</span>
                  <span className="text-xl font-black text-orange-400 font-mono">{(formData.requestedAmount || 25000).toLocaleString()} <span className="text-[10px] font-bold text-slate-300">THB</span></span>
                </div>
                <div>
                  <span className="text-[8px] font-bold text-slate-500 uppercase tracking-wider block">Monthly Repayment</span>
                  <span className="text-xl font-black text-white font-mono">
                    {Math.round(((formData.requestedAmount || 25000) / (formData.tenureMonths || 24)) + ((formData.requestedAmount || 25000) * ((formData.vehicleType === 'motorcycle' ? 1.2 : formData.vehicleType === 'pickup' ? 0.99 : 1.1) / 100))).toLocaleString()} <span className="text-[10px] font-bold text-slate-400">THB</span>
                  </span>
                </div>
              </div>

              {/* Footer */}
              <div className="flex justify-between items-end">
                <div>
                  <span className="text-[8px] font-bold text-slate-500 uppercase tracking-wider block">Card Holder</span>
                  <span className="text-xs font-extrabold tracking-wide text-slate-200">{formData.fullName}</span>
                </div>
                <div className="text-right">
                  <span className="text-[8px] font-bold text-slate-500 uppercase tracking-wider block">Asset Collateral</span>
                  <span className="text-xs font-extrabold text-slate-200">{formData.make} {formData.model}</span>
                </div>
              </div>
            </div>

            {/* ATM QR code */}
            <div className="bg-white border border-slate-200 p-6 rounded-[28px] w-full mb-10 shadow-sm flex flex-col md:flex-row items-center gap-6 text-left">
              <div className="w-28 h-28 bg-slate-50 rounded-2xl border border-slate-100 flex items-center justify-center shrink-0 shadow-inner text-slate-800">
                <QrCode className="w-20 h-20 text-slate-800" />
              </div>
              <div>
                <h4 className="text-slate-800 font-bold mb-1 flex items-center gap-1.5 text-base">
                  <PiggyBank className="w-5 h-5 text-orange-500" />
                  How to claim your cash?
                </h4>
                <p className="text-slate-500 text-xs leading-relaxed">
                  Bring your vehicle and its Blue Registration Book (for cars) or Green Book (for motorcycles) to any of our 1,200 Ngern Chaiyo branches. 
                  Or, scan the QR code on your mobile banking app to instantly transfer the approved cash to your Siam Commercial Bank (SCB) account!
                </p>
              </div>
            </div>

            <button 
              onClick={handleReset}
              className="px-12 py-4.5 bg-slate-900 text-white rounded-2xl text-xs font-bold uppercase tracking-[0.2em] shadow-2xl hover:bg-slate-800 hover:-translate-y-0.5 transition-all duration-300 flex items-center gap-2"
            >
              <Coins className="w-4 h-4 text-orange-400" />
              Underwrite Another Vehicle
            </button>
          </motion.div>
        )}
      </main>
    </div>
  );
}
