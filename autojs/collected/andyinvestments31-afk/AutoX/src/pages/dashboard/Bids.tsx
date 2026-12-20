import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { collection, query, where, getDocs, doc, getDoc } from "firebase/firestore";
import { db } from "../../lib/firebase";
import { useAuth } from "../../contexts/AuthContext";
import { Vehicle } from "../../components/VehicleCard";
import { Gavel, ExternalLink, ArrowUpRight } from "lucide-react";

interface Bid {
  id: string;
  vehicleId: string;
  amount: number;
  date: string;
  status: string;
  vehicle?: Vehicle;
}

export default function Bids() {
  const { user } = useAuth();
  const [bids, setBids] = useState<Bid[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // Logic remains...
    const fetchBids = async () => {
      if (!user) return;
      try {
        const q = query(collection(db, "bids"), where("userId", "==", user.uid));
        const snapshot = await getDocs(q);
        const bidsData: Bid[] = [];
        for (const document of snapshot.docs) {
          const bid = { id: document.id, ...document.data() } as Bid;
          try {
            const vSnap = await getDoc(doc(db, "vehicles", bid.vehicleId));
            if (vSnap.exists()) {
              bid.vehicle = { id: vSnap.id, ...vSnap.data() } as Vehicle;
            }
          } catch (e) {
            console.error(e);
          }
          bidsData.push(bid);
        }
        bidsData.sort((a, b) => new Date(b.date).getTime() - new Date(a.date).getTime());
        setBids(bidsData);
      } catch (error) {
        console.error(error);
      } finally {
        setLoading(false);
      }
    };
    fetchBids();
  }, [user]);

  if (loading) return <div className="animate-pulse h-32 bg-[#111] border border-white/5 rounded-sm"></div>;

  return (
    <div className="space-y-10">
      <div>
        <h1 className="text-3xl font-light text-white tracking-tighter mb-2">My Bids</h1>
        <p className="text-white/40 text-sm font-light">Track your active auction bids and history.</p>
      </div>

      {bids.length === 0 ? (
        <div className="bg-[#111] border border-white/5 rounded-sm p-16 text-center">
          <div className="w-16 h-16 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-6">
            <Gavel className="w-6 h-6 text-white/30" />
          </div>
          <h3 className="text-2xl font-serif italic text-white mb-3">No active bids</h3>
          <p className="text-white/40 font-light mb-8 max-w-sm mx-auto">You haven't placed any bids recently. Find a vehicle to bid on.</p>
          <Link to="/search" className="inline-block bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
            View Live Auctions
          </Link>
        </div>
      ) : (
        <div className="bg-[#111] border border-white/5 rounded-sm overflow-hidden">
          <div className="overflow-x-auto">
            <table className="w-full text-left text-sm whitespace-nowrap">
              <thead className="bg-[#080808] text-[10px] uppercase tracking-widest text-white/30 border-b border-white/5">
                <tr>
                  <th className="px-8 py-5 font-medium">Vehicle</th>
                  <th className="px-8 py-5 font-medium">Date Placed</th>
                  <th className="px-8 py-5 font-medium">My Bid</th>
                  <th className="px-8 py-5 font-medium">Current High Bid</th>
                  <th className="px-8 py-5 font-medium">Status</th>
                  <th className="px-8 py-5 font-medium text-right">Actions</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-white/5 text-white/70">
                {bids.map(bid => {
                  const isWinning = bid.amount >= (bid.vehicle?.currentBid || 0);
                  return (
                    <tr key={bid.id} className="hover:bg-white/5 transition-colors">
                      <td className="px-8 py-6">
                        <div className="flex items-center space-x-6">
                          <div className="w-16 h-12 bg-[#0A0A0A] border border-white/10 overflow-hidden flex-shrink-0">
                            {bid.vehicle?.images?.[0] && (
                              <img src={bid.vehicle.images[0]} alt="" className="w-full h-full object-cover opacity-60 mix-blend-luminosity hover:mix-blend-normal transition-all" />
                            )}
                          </div>
                          <div>
                            <Link to={`/vehicle/${bid.vehicleId}`} className="font-medium text-white hover:text-[#D4AF37] transition-colors">
                              {bid.vehicle ? `${bid.vehicle.year} ${bid.vehicle.make} ${bid.vehicle.model}` : 'Unknown Vehicle'}
                            </Link>
                            <div className="text-[10px] text-white/30 tracking-widest mt-1">LOT: {bid.vehicle?.lotNumber || 'N/A'}</div>
                          </div>
                        </div>
                      </td>
                      <td className="px-8 py-6 text-white/50 font-light">
                        {new Date(bid.date).toLocaleDateString()}
                      </td>
                      <td className="px-8 py-6 font-mono text-white">
                        ${bid.amount.toLocaleString()}
                      </td>
                      <td className="px-8 py-6 font-mono text-white/50">
                        ${(bid.vehicle?.currentBid || bid.amount).toLocaleString()}
                      </td>
                      <td className="px-8 py-6">
                        <span className={`inline-flex items-center px-3 py-1 rounded-sm text-[9px] uppercase tracking-widest border ${
                          bid.status === 'WON' ? 'bg-green-500/10 text-green-400 border-green-500/20' :
                          isWinning ? 'bg-[#D4AF37]/10 text-[#D4AF37] border-[#D4AF37]/20' :
                          'bg-red-500/10 text-red-400 border-red-500/20'
                        }`}>
                          {bid.status === 'WON' ? 'Won' : isWinning ? 'Winning' : 'Outbid'}
                        </span>
                      </td>
                      <td className="px-8 py-6 text-right">
                        {!isWinning && bid.status !== 'WON' && (
                          <Link to={`/vehicle/${bid.vehicleId}`} className="text-[#D4AF37] hover:text-white text-[10px] uppercase tracking-widest font-bold inline-flex items-center transition-colors">
                            <ArrowUpRight className="w-3 h-3 mr-2" /> Increase Bid
                          </Link>
                        )}
                        <Link to={`/vehicle/${bid.vehicleId}`} className="text-white/30 hover:text-white ml-6 inline-flex transition-colors">
                          <ExternalLink className="w-4 h-4" />
                        </Link>
                      </td>
                    </tr>
                  );
                })}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </div>
  );
}
