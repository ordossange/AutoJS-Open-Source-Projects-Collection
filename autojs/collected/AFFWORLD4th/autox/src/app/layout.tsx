import type { Metadata } from "next";
import { Outfit } from "next/font/google";
import "./globals.css";

const outfit = Outfit({
  subsets: ["latin"],
  variable: "--font-outfit",
});

export const metadata: Metadata = {
  title: "AutoX | Premium Pre-Owned Cars in Dubai, UAE",
  description: "Experience the best car buying and selling platform in the UAE. Quality pre-owned cars, competitive financing, and seamless experience inspired by luxury.",
  keywords: ["used cars dubai", "pre-owned cars UAE", "buy cars dubai", "sell cars UAE", "AutoX"],
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body className={outfit.variable}>
        {children}
      </body>
    </html>
  );
}
