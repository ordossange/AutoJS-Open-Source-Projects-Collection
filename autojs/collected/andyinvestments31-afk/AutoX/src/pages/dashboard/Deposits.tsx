import { Wallet, ArrowUpRight, ArrowDownRight, Clock } from "lucide-react";
import { Link } from "react-router-dom";

export default function Deposits() {
  const transactions = [
    { id: "TXN-001", date: "2024-03-15", amount: 1500, type: "deposit", status: "completed" },
    { id: "TXN-002", date: "2024-02-28", amount: -400, type: "fee_deduction", status: "completed" },
  ];

  return (
    <div className="space-y-10">
      <div>
        <h1 className="text-3xl font-light text-white tracking-tighter mb-2">Deposits & Capital</h1>
        <p className="text-white/40 text-sm font-light">Manage your purchasing power and view transaction history.</p>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        <div className="lg:col-span-2 bg-[#111] border border-white/5 rounded-sm p-10">
          <h2 className="text-[10px] uppercase tracking-[0.2em] text-[#D4AF37] mb-8">Current Standing</h2>
          <div className="text-6xl font-light text-white tracking-tighter mb-2">$1,100<span className="text-3xl text-white/20">.00</span></div>
          <p className="text-white/40 font-light text-sm mb-10">Available Deposit Balance</p>
          
          <div className="p-6 border border-white/5 bg-[#0A0A0A] rounded-sm mb-10">
            <div className="flex justify-between items-center mb-2">
              <span className="text-sm font-light text-white/60">Current Purchasing Power</span>
              <span className="font-mono text-white">$11,000.00</span>
            </div>
            <div className="w-full bg-[#111] h-1 rounded-full overflow-hidden">
              <div className="bg-[#D4AF37] w-full h-full"></div>
            </div>
            <p className="text-[10px] uppercase tracking-widest text-white/30 mt-4">Power is calculated at 10x your standing deposit.</p>
          </div>

          <div className="flex space-x-4">
            <button className="bg-[#D4AF37] hover:bg-white text-black font-bold text-[10px] uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
              Add Funds
            </button>
            <button className="bg-transparent border border-white/20 hover:border-white text-white font-bold text-[10px] uppercase tracking-widest px-8 py-4 rounded-sm transition-colors">
              Request Refund
            </button>
          </div>
        </div>

        <div className="bg-[#111] border border-white/5 rounded-sm p-10">
          <h2 className="text-[10px] uppercase tracking-[0.2em] text-[#D4AF37] mb-8">Funding Methods</h2>
          <div className="space-y-6">
            <div className="border border-white/5 p-4 rounded-sm hover:border-white/20 transition-colors cursor-pointer">
              <div className="font-serif italic text-white mb-1">Bank Wire (SWIFT)</div>
              <div className="text-[10px] uppercase tracking-widest text-white/40">0% Fee • 2-3 Days</div>
            </div>
            <div className="border border-white/5 p-4 rounded-sm hover:border-white/20 transition-colors cursor-pointer">
              <div className="font-serif italic text-white mb-1">Credit Card</div>
              <div className="text-[10px] uppercase tracking-widest text-white/40">3% Fee • Instant</div>
            </div>
          </div>
        </div>
      </div>

      <div className="bg-[#111] border border-white/5 rounded-sm overflow-hidden">
        <div className="px-8 py-6 border-b border-white/5">
          <h2 className="text-[10px] uppercase tracking-[0.2em] text-white/60">Transaction Ledger</h2>
        </div>
        <table className="w-full text-left text-sm whitespace-nowrap">
          <tbody className="divide-y divide-white/5 text-white/70">
            {transactions.map((txn, idx) => (
              <tr key={idx} className="hover:bg-white/5 transition-colors">
                <td className="px-8 py-6">
                  <div className="flex items-center">
                    {txn.type === 'deposit' ? (
                      <ArrowDownRight className="w-4 h-4 text-green-400 mr-4" />
                    ) : (
                      <ArrowUpRight className="w-4 h-4 text-red-400 mr-4" />
                    )}
                    <div>
                      <div className="font-medium text-white">{txn.type === 'deposit' ? 'Wire Deposit' : 'Auction Fee Deduction'}</div>
                      <div className="text-[10px] text-white/30 tracking-widest mt-1">{txn.id}</div>
                    </div>
                  </div>
                </td>
                <td className="px-8 py-6 text-white/50 font-light">
                  {txn.date}
                </td>
                <td className="px-8 py-6 font-mono text-white text-right">
                  {txn.amount > 0 ? '+' : ''}{txn.amount.toLocaleString()} USD
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
