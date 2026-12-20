import './globals.css';
import { Toaster } from 'react-hot-toast';
import Navbar from '@/components/Navbar';
import Footer from '@/components/Footer';

export const metadata = {
  title: 'AutoXchange PK – Buy & Sell Cars, Bikes & Auto Parts in Pakistan',
  description: 'Pakistan\'s premier automobile marketplace. Buy & sell cars, bikes, auto parts. Get expert inspections, verified listings, and dealer profiles.',
  keywords: 'buy car pakistan, sell car pakistan, used cars, bikes, auto parts, car marketplace',
};

export default function RootLayout({ children }) {
  return (
    <html lang="en">
      <body>
        <Navbar />
        <main className="min-h-screen">{children}</main>
        <Footer />
        <Toaster
          position="top-right"
          toastOptions={{
            style: { background: '#1e293b', color: '#f1f5f9', border: '1px solid #334155' },
            success: { iconTheme: { primary: '#ea580c', secondary: '#fff' } },
          }}
        />
      </body>
    </html>
  );
}
