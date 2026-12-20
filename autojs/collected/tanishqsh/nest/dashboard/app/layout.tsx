import type { Metadata } from "next";
import { GeistMono } from "geist/font/mono";
import { GeistPixelSquare } from "geist/font/pixel";
import "./globals.css";
import { AgentProvider } from "@/lib/agent-context";
import { AppShell } from "@/lib/app-shell";

export const metadata: Metadata = {
  title: "nest.md",
  description: "A reputation layer for AI agent services",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en" className={`${GeistMono.variable} ${GeistPixelSquare.variable} h-full`}>
      <body className="min-h-full flex flex-col">
        <AgentProvider>
          <AppShell>{children}</AppShell>
        </AgentProvider>
      </body>
    </html>
  );
}
