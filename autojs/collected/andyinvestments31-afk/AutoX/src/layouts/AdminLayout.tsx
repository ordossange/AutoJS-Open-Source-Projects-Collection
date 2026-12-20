import React, { useState, useEffect } from "react";
import { Link, Outlet, useLocation, useNavigate } from "react-router-dom";
import { useAuth } from "../contexts/AuthContext";
import { 
  LayoutDashboard, 
  Car, 
  PlusCircle, 
  Inbox, 
  Settings, 
  LogOut, 
  ExternalLink, 
  Menu, 
  X, 
  ShieldCheck, 
  Bell, 
  ChevronRight,
  Database
} from "lucide-react";
import { collection, query, where, onSnapshot } from "firebase/firestore";
import { db } from "../lib/firebase";

export default function AdminLayout() {
  const { user, profile, isAdmin, loading, logout } = useAuth();
  const [sidebarOpen, setSidebarOpen] = useState(false);
  const [newEnquiriesCount, setNewEnquiriesCount] = useState(0);
  const location = useLocation();
  const navigate = useNavigate();

  // Listen to active/new inquiries count
  useEffect(() => {
    if (!user || !isAdmin) return;
    try {
      const q = query(collection(db, "enquiries"), where("status", "==", "New"));
      const unsubscribe = onSnapshot(q, (snapshot) => {
        setNewEnquiriesCount(snapshot.size);
      }, (err) => {
        console.warn("Enquiries listener warning:", err);
      });
      return () => unsubscribe();
    } catch (err) {
      console.warn("Could not listen to enquiries:", err);
    }
  }, [user, isAdmin]);

  // Auth checking
  useEffect(() => {
    if (!loading && (!user || !isAdmin)) {
      navigate("/admin/login", { state: { from: location }, replace: true });
    }
  }, [user, isAdmin, loading, navigate, location]);

  if (loading) {
    return (
      <div className="min-h-screen bg-[#070707] flex items-center justify-center">
        <div className="flex flex-col items-center gap-4">
          <div className="animate-spin rounded-full h-10 w-10 border-b-2 border-[#D4AF37]"></div>
          <span className="text-xs uppercase tracking-widest text-white/40">
            Authorizing Administrative Workspace...
          </span>
        </div>
      </div>
    );
  }

  if (!user || !isAdmin) {
    return (
      <div className="min-h-screen bg-[#070707] text-white flex flex-col items-center justify-center p-6 text-center">
        <div className="w-16 h-16 rounded-full bg-red-950/50 border border-red-500/30 flex items-center justify-center mb-6 text-red-400">
          <ShieldCheck className="w-8 h-8" />
        </div>
        <h2 className="text-2xl font-light mb-2">Administrative Privilege Required</h2>
        <p className="text-white/50 text-sm max-w-md mb-8">
          Your current session does not have administrative rights. Please sign in with an authorized administrator account.
        </p>
        <div className="flex gap-4">
          <button
            onClick={() => logout().then(() => navigate("/admin/login"))}
            className="bg-[#D4AF37] hover:bg-white text-black text-[10px] font-bold uppercase tracking-widest px-6 py-3 rounded-sm transition-colors"
          >
            Sign In with Admin Account
          </button>
          <Link
            to="/"
            className="border border-white/20 hover:border-white text-white text-[10px] font-bold uppercase tracking-widest px-6 py-3 rounded-sm transition-colors"
          >
            Return to Public Website
          </Link>
        </div>
      </div>
    );
  }

  const navLinks = [
    {
      to: "/admin",
      label: "Overview",
      icon: LayoutDashboard,
      exact: true,
    },
    {
      to: "/admin/inventory",
      label: "Inventory Management",
      icon: Car,
    },
    {
      to: "/admin/inventory/new",
      label: "Add Vehicle",
      icon: PlusCircle,
    },
    {
      to: "/admin/enquiries",
      label: "Customer Enquiries",
      icon: Inbox,
      badge: newEnquiriesCount > 0 ? newEnquiriesCount : undefined,
    },
    {
      to: "/admin/settings",
      label: "Settings & System",
      icon: Settings,
    },
  ];

  const handleLogout = async () => {
    await logout();
    navigate("/admin/login");
  };

  return (
    <div className="min-h-screen bg-[#080808] text-white flex flex-col md:flex-row">
      {/* Mobile Top Bar */}
      <div className="md:hidden flex items-center justify-between p-4 bg-[#111] border-b border-white/10">
        <div className="flex items-center gap-3">
          <button
            onClick={() => setSidebarOpen(!sidebarOpen)}
            className="p-2 text-white/70 hover:text-white"
          >
            {sidebarOpen ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
          </button>
          <span className="font-serif italic text-lg text-white">
            Auto<span className="text-[#D4AF37]">Oxx</span> Admin
          </span>
        </div>
        <div className="flex items-center gap-3">
          {newEnquiriesCount > 0 && (
            <Link
              to="/admin/enquiries"
              className="relative p-2 bg-[#D4AF37]/10 text-[#D4AF37] rounded-sm"
            >
              <Inbox className="w-5 h-5" />
              <span className="absolute -top-1 -right-1 w-4 h-4 rounded-full bg-[#D4AF37] text-black text-[9px] font-bold flex items-center justify-center">
                {newEnquiriesCount}
              </span>
            </Link>
          )}
        </div>
      </div>

      {/* Sidebar Navigation */}
      <aside
        className={`fixed md:sticky top-0 left-0 z-40 h-screen w-64 bg-[#0D0D0D] border-r border-white/10 flex flex-col transition-transform duration-300 ${
          sidebarOpen ? "translate-x-0" : "-translate-x-full md:translate-x-0"
        }`}
      >
        {/* Brand Header */}
        <div className="p-6 border-b border-white/5 bg-[#111]">
          <Link to="/" className="block">
            <span className="font-serif italic text-2xl tracking-wider text-white">
              Auto<span className="text-[#D4AF37]">Oxx</span>
            </span>
          </Link>
          <div className="flex items-center gap-2 mt-2">
            <span className="w-2 h-2 rounded-full bg-green-500 animate-pulse"></span>
            <span className="text-[9px] uppercase font-bold tracking-[0.25em] text-[#D4AF37]">
              Operations Admin
            </span>
          </div>
        </div>

        {/* User Badge */}
        <div className="px-6 py-4 border-b border-white/5 bg-[#090909]">
          <div className="text-[9px] uppercase tracking-widest text-white/40 mb-1">
            Signed in as
          </div>
          <div className="text-xs font-medium text-white truncate">
            {user?.email}
          </div>
        </div>

        {/* Navigation Items */}
        <nav className="flex-1 p-4 space-y-1.5 overflow-y-auto">
          {navLinks.map((link) => {
            const Icon = link.icon;
            const isActive = link.exact
              ? location.pathname === link.to
              : location.pathname.startsWith(link.to);

            return (
              <Link
                key={link.to}
                to={link.to}
                onClick={() => setSidebarOpen(false)}
                className={`flex items-center justify-between px-4 py-3 rounded-sm text-xs font-medium uppercase tracking-wider transition-colors ${
                  isActive
                    ? "bg-[#D4AF37] text-black font-bold"
                    : "text-white/60 hover:text-white hover:bg-white/5"
                }`}
              >
                <div className="flex items-center gap-3">
                  <Icon className="w-4 h-4" />
                  <span>{link.label}</span>
                </div>
                {link.badge !== undefined && (
                  <span
                    className={`px-2 py-0.5 rounded-full text-[10px] font-bold ${
                      isActive
                        ? "bg-black text-[#D4AF37]"
                        : "bg-[#D4AF37] text-black"
                    }`}
                  >
                    {link.badge}
                  </span>
                )}
              </Link>
            );
          })}
        </nav>

        {/* Footer Actions */}
        <div className="p-4 border-t border-white/5 space-y-2 bg-[#090909]">
          <Link
            to="/"
            target="_blank"
            className="flex items-center justify-between w-full px-4 py-2.5 rounded-sm text-[10px] uppercase tracking-widest text-white/50 hover:text-white hover:bg-white/5 transition-colors"
          >
            <span className="flex items-center gap-2">
              <ExternalLink className="w-3.5 h-3.5" />
              Live Marketplace
            </span>
            <ChevronRight className="w-3 h-3 text-white/20" />
          </Link>

          <button
            onClick={handleLogout}
            className="flex items-center gap-2 w-full px-4 py-2.5 rounded-sm text-[10px] uppercase tracking-widest text-red-400/80 hover:text-red-400 hover:bg-red-950/30 transition-colors"
          >
            <LogOut className="w-3.5 h-3.5" />
            Sign Out
          </button>
        </div>
      </aside>

      {/* Main Admin Content Canvas */}
      <main className="flex-1 min-w-0 bg-[#0A0A0A] overflow-y-auto">
        <Outlet />
      </main>
    </div>
  );
}
