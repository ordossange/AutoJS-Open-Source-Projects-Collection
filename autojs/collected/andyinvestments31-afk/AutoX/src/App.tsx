import { BrowserRouter, Routes, Route, Outlet } from "react-router-dom";
import PublicLayout from "./layouts/PublicLayout";

// Public Pages
import Home from "./pages/Home";
import Search from "./pages/Search";
import Auctions from "./pages/Auctions";
import HowToBuy from "./pages/HowToBuy";
import Financing from "./pages/Financing";
import Contact from "./pages/Contact";
import FAQ from "./pages/FAQ";
import Terms from "./pages/Terms";
import VehicleDetails from "./pages/VehicleDetails";
import ShippingCalculator from "./pages/ShippingCalculator";
import Tracking from "./pages/Tracking";
import Testimonials from "./pages/Testimonials";
import MarketData from "./pages/MarketData";

// Admin Pages & Layout
import AdminLayout from "./layouts/AdminLayout";
import AdminLogin from "./pages/admin/AdminLogin";
import AdminOverview from "./pages/admin/AdminOverview";
import AdminInventoryList from "./pages/admin/AdminInventoryList";
import AdminVehicleForm from "./pages/admin/AdminVehicleForm";
import AdminEnquiries from "./pages/admin/AdminEnquiries";
import AdminSettings from "./pages/admin/AdminSettings";

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Public Routes */}
        <Route element={<PublicLayout><Outlet /></PublicLayout>}>
          <Route path="/" element={<Home />} />
          <Route path="/search" element={<Search />} />
          <Route path="/auctions" element={<Auctions />} />
          <Route path="/how-to-buy" element={<HowToBuy />} />
          <Route path="/financing" element={<Financing />} />
          <Route path="/contact" element={<Contact />} />
          <Route path="/faq" element={<FAQ />} />
          <Route path="/terms" element={<Terms />} />
          <Route path="/vehicle/:id" element={<VehicleDetails />} />
          <Route path="/shipping" element={<ShippingCalculator />} />
          <Route path="/tracking" element={<Tracking />} />
          <Route path="/testimonials" element={<Testimonials />} />
          <Route path="/market-data" element={<MarketData />} />
        </Route>

        {/* Admin Login Route (standalone) */}
        <Route path="/admin/login" element={<AdminLogin />} />

        {/* Protected Admin Routes */}
        <Route path="/admin" element={<AdminLayout />}>
          <Route index element={<AdminOverview />} />
          <Route path="inventory" element={<AdminInventoryList />} />
          <Route path="inventory/new" element={<AdminVehicleForm />} />
          <Route path="inventory/edit/:id" element={<AdminVehicleForm />} />
          <Route path="enquiries" element={<AdminEnquiries />} />
          <Route path="settings" element={<AdminSettings />} />
        </Route>

        {/* 404 Fallback */}
        <Route path="*" element={<PublicLayout><div className="py-32 text-center text-white/50 bg-[#0A0A0A] min-h-screen">404 - Page Not Found</div></PublicLayout>} />
      </Routes>
    </BrowserRouter>
  );
}
