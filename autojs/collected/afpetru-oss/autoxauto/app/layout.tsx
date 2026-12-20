
export const metadata = {
  title: "autoXauto – MVP",
  description: "Canje de autos estilo Tinder",
};

import "./globals.css";
import React from "react";

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="es">
      <body>{children}</body>
    </html>
  );
}
