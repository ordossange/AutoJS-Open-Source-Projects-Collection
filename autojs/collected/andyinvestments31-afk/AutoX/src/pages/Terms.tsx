import { motion } from "motion/react";

export default function Terms() {
  return (
    <div className="bg-[#0A0A0A] min-h-screen text-white">
      <section className="pt-32 pb-20 border-b border-white/5">
        <div className="max-w-4xl mx-auto px-6 text-center">
          <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} transition={{ duration: 0.6 }}>
            <h1 className="text-4xl md:text-5xl font-light tracking-tighter mb-6">Terms of <span className="font-serif italic text-[#D4AF37]">Service</span></h1>
            <p className="text-[#D4AF37] text-[10px] font-bold uppercase tracking-[0.5em]">Last Updated: August 2024</p>
          </motion.div>
        </div>
      </section>

      <section className="py-24 max-w-4xl mx-auto px-6 text-white/60 font-light text-sm leading-relaxed space-y-12">
        <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.2 }}>
          <h2 className="text-xl font-serif italic text-white mb-6">1. Acceptance of Terms</h2>
          <p>By accessing and utilizing the AUTOX platform, you acknowledge and agree to be bound by these comprehensive Terms of Service. This agreement governs your participation in our wholesale automotive marketplace, bidding protocols, and international logistics services.</p>
        </motion.div>
        
        <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.3 }}>
          <h2 className="text-xl font-serif italic text-white mb-6">2. Member Obligations & Verification</h2>
          <p className="mb-4">To engage in active bidding or direct acquisition, users must complete our strict identity and corporate verification processes. Misrepresentation of dealer credentials or financial standing will result in immediate termination of network access.</p>
          <p>Members are solely responsible for maintaining the confidentiality of their credentials and all activities occurring under their authenticated session.</p>
        </motion.div>

        <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.4 }}>
          <h2 className="text-xl font-serif italic text-white mb-6">3. Bidding & Acquisition Protocol</h2>
          <p className="mb-4">All bids submitted through the platform are legally binding electronic contracts. By placing a bid or initiating a 'Buy Now' protocol, you commit to remitting the full balance, including applicable auction fees and logistics costs, within 72 hours of auction close.</p>
          <p>Failure to remit payment will result in the forfeiture of your security deposit and permanent suspension from the network.</p>
        </motion.div>

        <motion.div initial={{ opacity: 0 }} animate={{ opacity: 1 }} transition={{ delay: 0.5 }}>
          <h2 className="text-xl font-serif italic text-white mb-6">4. As-Is Condition & Export</h2>
          <p className="mb-4">AUTOX acts exclusively as an export facilitator. All vehicles are sold strictly "AS-IS, WHERE-IS" with all faults. We disclaim all warranties, express or implied, regarding the condition, merchantability, or fitness for a particular purpose of any vehicle.</p>
          <p>It is the buyer's sole responsibility to ensure the vehicle complies with the import regulations, emissions standards, and customs requirements of their destination territory.</p>
        </motion.div>
      </section>
    </div>
  );
}
