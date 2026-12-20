import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { collection, query, where, getDocs, doc, getDoc } from "firebase/firestore";
import { db } from "../../lib/firebase";
import { useAuth } from "../../contexts/AuthContext";
import { Vehicle } from "../../components/VehicleCard";
import { ShoppingCart, ExternalLink, Truck, DollarSign } from "lucide-react";

interface Purchase {
  id: string;
  vehicleId: string;
  price: number;
  fees: number;
  shippingCost: number;
  total: number;
  date: string;
  status: string;
  vehicle?: Vehicle;
}

export default function Purchases() {
  const { user } = useAuth();
  const [purchases, setPurchases] = useState<Purchase[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchPurchases = async () => {
      if (!user) return;
      try {
        const q = query(collection(db, "purchases"), where("userId", "==", user.uid));
        const snapshot = await getDocs(q);
        
        const purchasesData: Purchase[] = [];
        for (const document of snapshot.docs) {
          const purchase = { id: document.id, ...document.data() } as Purchase;
          try {
            const vSnap = await getDoc(doc(db, "vehicles", purchase.vehicleId));
            if (vSnap.exists()) {
              purchase.vehicle = { id: vSnap.id, ...vSnap.data() } as Vehicle;
            }
          } catch (e) {
            console.error("Error fetching vehicle for purchase", e);
          }
          purchasesData.push(purchase);
        }
        
        purchasesData.sort((a, b) => new Date(b.date).getTime() - new Date(a.date).getTime());
        setPurchases(purchasesData);
      } catch (error) {
        console.error("Error fetching purchases:", error);
      } finally {
        setLoading(false);
      }
    };
    
    fetchPurchases();
  }, [user]);

  if (loading) return <div className="animate-pulse h-32 bg-[#111] border border-white/5 rounded-sm"></div>;

  return (
    <div className="space-y-10">
      <div>
        <h1 className="text-3xl font-light text-white tracking-tighter mb-2">My Purchases</h1>
        <p className="text-white/40 text-sm font-light">Manage your acquired vehicles and track their shipping status.</p>
      </div>

      {purchases.length === 0 ? (
        <div className="bg-[#111] border border-white/5 rounded-sm p-16 text-center">
          <div className="w-16 h-16 bg-[#0A0A0A] border border-white/10 rounded-full flex items-center justify-center mx-auto mb-6">
            <ShoppingCart className="w-6 h-6 text-white/30" />
          </div>
          <h3 className="text-2xl font-serif italic text-white mb-3">No acquisitions yet</h3>
          <p className="text-white/40 font-light mb-8 max-w-sm mx-auto">You haven't purchased any vehicles. Browse our inventory to expand your collection.</p>
          <Link to="/search" className="inline-block bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
            Browse Inventory
          </Link>
        </div>
      ) : (
        <div className="bg-[#111] border border-white/5 rounded-sm overflow-hidden">
          <div className="overflow-x-auto">
            <table className="w-full text-left text-sm whitespace-nowrap">
              <thead className="bg-[#080808] text-[10px] uppercase tracking-widest text-white/30 border-b border-white/5">
                <tr>
                  <th className="px-8 py-5 font-medium">Vehicle</th>
                  <th className="px-8 py-5 font-medium">Date</th>
                  <th className="px-8 py-5 font-medium">Valuation</th>
                  <th className="px-8 py-5 font-medium">Status</th>
                  <th className="px-8 py-5 font-medium text-right">Actions</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-white/5 text-white/70">
                {purchases.map(purchase => (
                  <tr key={purchase.id} className="hover:bg-white/5 transition-colors">
                    <td className="px-8 py-6">
                      <div className="flex items-center space-x-6">
                        <div className="w-16 h-12 bg-[#0A0A0A] border border-white/10 overflow-hidden flex-shrink-0">
                          {purchase.vehicle?.images?.[0] ? (
                            <img src={purchase.vehicle.images[0]} alt="" className="w-full h-full object-cover opacity-60 mix-blend-luminosity hover:mix-blend-normal transition-all" />
                          ) : (
                            <Car className="w-6 h-6 text-white/20 m-auto mt-3" />
                          )}
                        </div>
                        <div>
                          <div className="font-medium text-white hover:text-[#D4AF37] transition-colors cursor-pointer">
                            {purchase.vehicle ? `${purchase.vehicle.year} ${purchase.vehicle.make} ${purchase.vehicle.model}` : 'Unknown Vehicle'}
                          </div>
                          <div className="text-[10px] text-white/30 tracking-widest mt-1">VIN: {purchase.vehicle?.vin || 'N/A'}</div>
                        </div>
                      </div>
                    </td>
                    <td className="px-8 py-6 text-white/50 font-light">
                      {new Date(purchase.date).toLocaleDateString()}
                    </td>
                    <td className="px-8 py-6">
                      <div className="font-mono text-white">${purchase.total.toLocaleString()}</div>
                      <div className="text-[9px] uppercase tracking-widest text-white/30 mt-1">Includes routing</div>
                    </td>
                    <td className="px-8 py-6">
                      <span className={`inline-flex items-center px-3 py-1 rounded-sm text-[9px] uppercase tracking-widest border ${
                        purchase.status === 'COMPLETED' ? 'bg-green-500/10 text-green-400 border-green-500/20' :
                        purchase.status === 'PAID' ? 'bg-blue-500/10 text-blue-400 border-blue-500/20' :
                        'bg-[#D4AF37]/10 text-[#D4AF37] border-[#D4AF37]/20'
                      }`}>
                        {purchase.status.replace('_', ' ')}
                      </span>
                    </td>
                    <td className="px-8 py-6 text-right space-x-6">
                      {purchase.status === 'PENDING_PAYMENT' && (
                        <Link to={`/dashboard/payments?purchase=${purchase.id}`} className="text-[#D4AF37] hover:text-white text-[10px] uppercase tracking-widest font-bold inline-flex items-center transition-colors">
                          <DollarSign className="w-3 h-3 mr-2" /> Remit Funds
                        </Link>
                      )}
                      {(purchase.status === 'PAID' || purchase.status === 'COMPLETED') && (
                        <Link to={`/dashboard/shipping?purchase=${purchase.id}`} className="text-white/70 hover:text-white text-[10px] uppercase tracking-widest font-bold inline-flex items-center transition-colors">
                          <Truck className="w-3 h-3 mr-2" /> Track Logistics
                        </Link>
                      )}
                      <Link to={`/vehicle/${purchase.vehicleId}`} className="text-white/30 hover:text-white inline-flex transition-colors">
                        <ExternalLink className="w-4 h-4" />
                      </Link>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </div>
  );
}

function Car(props: any) {
  return <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" {...props}><path d="M19 17h2c.6 0 1-.4 1-1v-3c0-.9-.7-1.7-1.5-1.9C18.7 10.6 16 10 16 10s-1.3-1.4-2.2-2.3c-.5-.4-1.1-.7-1.8-.7H5c-.6 0-1.1.4-1.4.9l-1.4 2.9A3.7 3.7 0 0 0 2 12v4c0 .6.4 1 1 1h2"/><circle cx="7" cy="17" r="2"/><path d="M9 17h6"/><circle cx="17" cy="17" r="2"/></svg>;
}
