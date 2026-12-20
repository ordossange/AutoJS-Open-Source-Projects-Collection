import "./globals.css";
import Script from "next/script";
import { Archivo, Instrument_Sans, IBM_Plex_Mono } from "next/font/google";
import { SiteHeader } from "@/components/SiteHeader";
import { SiteFooter } from "@/components/SiteFooter";
import { SITE } from "@/lib/site";

const display = Archivo({ subsets: ["latin"], display: "swap", variable: "--font-display", axes: ["wdth"] });
const body = Instrument_Sans({ subsets: ["latin"], display: "swap", variable: "--font-body" });
const mono = IBM_Plex_Mono({ subsets: ["latin"], weight: ["400", "500"], display: "swap", variable: "--font-mono" });

const DESCRIPTION =
  "AutoXyrium is a technology and product innovation company building personalised intelligent products at the intersection of AI, hardware and software. Intelligence, made intimate.";

export const metadata = {
  metadataBase: new URL(SITE.url),
  title: { default: "AutoXyrium | Intelligence, made intimate.", template: "%s | AutoXyrium" },
  description: DESCRIPTION,
  icons: { icon: "/favicon.svg" },
  alternates: { canonical: "/" },
  openGraph: { title: "AutoXyrium | Intelligence, made intimate.", description: DESCRIPTION, url: SITE.url, siteName: "AutoXyrium", type: "website" },
  twitter: { card: "summary_large_image", title: "AutoXyrium | Intelligence, made intimate.", description: DESCRIPTION },
};

export const viewport = { themeColor: "#090E13", width: "device-width", initialScale: 1 };

const jsonLd = {
  "@context": "https://schema.org",
  "@graph": [
    { "@type": "Organization", name: SITE.company, url: SITE.url, email: SITE.emails.desk, slogan: SITE.tagline, founder: { "@type": "Person", name: SITE.name } },
    { "@type": "Person", name: SITE.name, alternateName: ["Thuh", "Thuhbest"], jobTitle: "Founder", url: SITE.url, email: SITE.emails.thuh, worksFor: { "@type": "Organization", name: SITE.company } },
  ],
};

export default function RootLayout({ children }) {
  const plausible = process.env.NEXT_PUBLIC_PLAUSIBLE_DOMAIN;
  return (
    <html lang="en" className={`${display.variable} ${body.variable} ${mono.variable}`}>
      <body>
        <a href="#main" className="sr-only focus:not-sr-only focus:fixed focus:top-3 focus:left-3 focus:z-[100] focus:bg-signal focus:text-ink focus:px-4 focus:py-2">Skip to content</a>
        <SiteHeader />
        <div id="main">{children}</div>
        <SiteFooter />
        <script type="application/ld+json" dangerouslySetInnerHTML={{ __html: JSON.stringify(jsonLd) }} />
        {plausible ? <Script defer data-domain={plausible} src="https://plausible.io/js/script.js" strategy="afterInteractive" /> : null}
      </body>
    </html>
  );
}
