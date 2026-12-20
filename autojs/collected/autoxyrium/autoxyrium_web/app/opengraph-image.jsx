import { ImageResponse } from "next/og";

export const alt = "AutoXyrium: Intelligence, made intimate.";
export const size = { width: 1200, height: 630 };
export const contentType = "image/png";

export default function Image() {
  return new ImageResponse(
    (
      <div style={{ width: "100%", height: "100%", display: "flex", flexDirection: "column", justifyContent: "space-between", background: "#090E13", color: "#E8EDEF", padding: 72, border: "2px solid #25394A" }}>
        <div style={{ fontSize: 30, color: "#F5B342" }}>AutoXyrium</div>
        <div style={{ fontSize: 76, fontWeight: 800, lineHeight: 1.05, display: "flex" }}>Intelligence, made intimate.</div>
        <div style={{ fontSize: 30, color: "#8FA3B3" }}>Personalised intelligent products · AI, hardware and software</div>
      </div>
    ),
    size,
  );
}
