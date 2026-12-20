import { ReactNode, useState } from "react";
import { Link, useNavigate, useLocation } from "react-router-dom";
import { 
  LayoutDashboard, ShoppingCart, Gavel, Heart, CreditCard, 
  Wallet, Truck, FileText, Bell, Settings, LogOut, Menu, X
} from "lucide-react";
import { useAuth } from "../contexts/AuthContext";
import { cn } from "../lib/utils";

export default function DashboardLayout({ children }: { children: ReactNode }) {
  const [sidebarOpen, setSidebarOpen] = useState(false);
  const { user, profile, logout } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();

  const handleLogout = async () => {
    await logout();
    navigate('/login');
  };

  const navItems = [
    { name: "Overview", path: "/dashboard", icon: LayoutDashboard },
    { name: "My Purchases", path: "/dashboard/purchases", icon: ShoppingCart },
    { name: "My Bids", path: "/dashboard/bids", icon: Gavel },
    { name: "Watchlist", path: "/dashboard/watchlist", icon: Heart },
    { name: "Deposits", path: "/dashboard/deposits", icon: Wallet },
    { name: "Payments", path: "/dashboard/payments", icon: CreditCard },
    { name: "Shipping", path: "/dashboard/shipping", icon: Truck },
    { name: "Documents", path: "/dashboard/documents", icon: FileText },
    { name: "Notifications", path: "/dashboard/notifications", icon: Bell },
    { name: "Account Settings", path: "/dashboard/settings", icon: Settings },
  ];

  return (
    <div className="min-h-screen bg-[#0A0A0A] flex flex-col md:flex-row font-sans text-[#E0E0E0] selection:bg-[#D4AF37]/30">
      {/* Mobile Header */}
      <div className="md:hidden bg-[#111] border-b border-white/5 h-20 flex items-center justify-between px-6 sticky top-0 z-50">
        <Link to="/" className="flex items-center">
          <span className="text-2xl font-bold tracking-tighter text-white">AUTO<span className="text-[#D4AF37]">X</span></span>
        </Link>
        <button onClick={() => setSidebarOpen(!sidebarOpen)} className="p-2 text-white/60">
          {sidebarOpen ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
        </button>
      </div>

      {/* Sidebar */}
      <aside className={cn(
        "fixed md:sticky top-0 z-40 h-screen w-72 bg-[#050505] border-r border-white/5 flex flex-col transition-transform duration-300 md:translate-x-0",
        sidebarOpen ? "translate-x-0" : "-translate-x-full"
      )}>
        <div className="h-24 flex items-center px-8 border-b border-white/5 hidden md:flex">
          <Link to="/" className="flex items-center">
            <span className="text-3xl font-bold tracking-tighter text-white">AUTO<span className="text-[#D4AF37]">X</span></span>
          </Link>
        </div>

        <div className="p-8 pb-4 border-b border-white/5">
          <div className="text-[10px] uppercase tracking-[0.2em] text-[#D4AF37] mb-2">Client Portal</div>
          <div className="font-serif italic text-xl text-white truncate">
            {profile?.firstName ? `${profile.firstName} ${profile.lastName || ''}` : user?.email}
          </div>
          <div className="text-[10px] tracking-widest text-white/30 truncate mt-1">{user?.email}</div>
          {user && !user.emailVerified && (
            <div className="mt-4 text-[9px] uppercase tracking-widest text-[#D4AF37] bg-[#D4AF37]/10 p-3 rounded-sm border border-[#D4AF37]/20">
              Verification Required
            </div>
          )}
        </div>

        <nav className="flex-1 overflow-y-auto py-6">
          <ul className="space-y-1 px-4">
            {navItems.map((item) => {
              const Icon = item.icon;
              const isActive = location.pathname === item.path || (item.path !== '/dashboard' && location.pathname.startsWith(item.path));
              return (
                <li key={item.path}>
                  <Link 
                    to={item.path} 
                    onClick={() => setSidebarOpen(false)}
                    className={cn(
                      "flex items-center space-x-4 px-4 py-3 rounded-sm text-[11px] uppercase tracking-[0.15em] transition-all",
                      isActive 
                        ? "bg-white/5 text-[#D4AF37] border-l-2 border-[#D4AF37]" 
                        : "text-white/40 hover:bg-white/5 hover:text-white border-l-2 border-transparent"
                    )}
                  >
                    <Icon className={cn("w-4 h-4", isActive ? "text-[#D4AF37]" : "text-white/20")} />
                    <span>{item.name}</span>
                  </Link>
                </li>
              );
            })}
          </ul>
        </nav>

        <div className="p-6 border-t border-white/5">
          <button 
            onClick={handleLogout}
            className="flex items-center space-x-4 px-4 py-3 w-full rounded-sm text-[10px] uppercase tracking-[0.2em] text-white/40 hover:bg-white/5 hover:text-white transition-colors"
          >
            <LogOut className="w-4 h-4 text-white/20" />
            <span>Disconnect</span>
          </button>
        </div>
      </aside>

      {/* Main Content Overlay for Mobile */}
      {sidebarOpen && (
        <div 
          className="fixed inset-0 bg-black/80 z-30 md:hidden backdrop-blur-sm"
          onClick={() => setSidebarOpen(false)}
        />
      )}

      {/* Main Content */}
      <main className="flex-1 min-w-0 p-6 md:p-12 md:pt-12 overflow-auto h-screen">
        <div className="max-w-6xl mx-auto">
          {children}
        </div>
      </main>
    </div>
  );
}
