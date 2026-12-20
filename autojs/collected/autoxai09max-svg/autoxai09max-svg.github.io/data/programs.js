/* =====================================================================
   ไฟล์ตั้งค่าข้อมูลเว็บไซต์และรายการโปรแกรม (แก้ไขไฟล์นี้ไฟล์เดียวจบ!)
   วิธีเพิ่มโปรแกรม: คัดลอกบล็อก { ... } ด้านล่างแล้วเปลี่ยนชื่อ/ลิงก์ไฟล์ของคุณ
   ===================================================================== */

window.SITE_CONFIG = {
  siteName: "CYBERVAULT",
  siteTagline: "GAMING SOFTWARE HUB",
  heroBadge: "FAST MIRROR • ZERO BLOATWARE • VERIFIED HASH",
  heroDesc:
    "รวมโปรแกรมจำเป็นสำหรับเกมเมอร์ สตรีมเมอร์ และสายปรับแต่งคอมพิวเตอร์ ดาวน์โหลดตรง ไม่มีตัวติดตั้งแฝง พร้อมรหัสตรวจสอบไฟล์ SHA-256 ทุกตัว",
  communityUrl: "https://discord.com/",
  copyright: "© 2026 CYBERVAULT. Built for Gamers."
};

window.CATEGORIES = [
  { id: "all", label: "ทั้งหมด" },
  { id: "streaming", label: "สตรีม & อัดหน้าจอ" },
  { id: "performance", label: "ปรับแต่ง & เช็คสเปก" },
  { id: "utilities", label: "เครื่องมือพื้นฐาน" },
  { id: "audio-visual", label: "ภาพ & เสียง" },
  { id: "automation", label: "มาโคร & ม็อด" }
];

/*
  หมายเหตุ: ลิงก์ตัวอย่างด้านล่างชี้ไปยังหน้าดาวน์โหลดทางการของโปรแกรมฟรี/โอเพนซอร์ส
  คุณสามารถเปลี่ยน downloadUrl เป็นลิงก์ไฟล์ .exe / .zip ของตัวเองได้ทันที
  (เช่น GitHub Releases, Cloudflare R2, Google Drive หรือ MediaFire)
*/
window.PROGRAMS = [
  {
    id: "obs-studio",
    name: "OBS Studio",
    shortCode: "OBS",
    accent: "linear-gradient(135deg, #00f0ff, #2563eb)",
    version: "v31.0.2",
    category: "streaming",
    categoryLabel: "สตรีม & อัดหน้าจอ",
    os: ["Windows", "macOS", "Linux"],
    sizeMB: 138,
    updatedAt: "2026-11-28",
    downloads: 48290,
    badge: "HOT",
    featured: true,
    verified: true,
    shortDesc: "โปรแกรมอัดหน้าจอและไลฟ์สตรีมอันดับ 1 ของสายเกมมิ่ง รองรับ NVENC / AV1 เฟรมเรตนิ่ง ไม่กินสเปก",
    highlights: [
      "รองรับการสตรีม YouTube, Twitch, Kick และ TikTok Live",
      "แยกแทร็กเสียงเกม / เสียงไมค์ / Discord ได้อิสระ",
      "รองรับปลั๊กอิน Overlay และเอฟเฟกต์กล้องไม่จำกัด",
      "โอเพนซอร์สฟรี 100% ไม่มีลายน้ำ"
    ],
    requirements: "Windows 10/11 64-bit, DirectX 10.1+, RAM 4GB ขึ้นไป",
    sha256: "", // วางค่า SHA-256 จริงของไฟล์ .exe/.zip ที่นี่ (หาได้ด้วย Get-FileHash)
    downloadUrl: "https://obsproject.com/download",
    mirrors: [
      { label: "GitHub Releases", url: "https://github.com/obsproject/obs-studio/releases" },
      { label: "Official Website", url: "https://obsproject.com/download" }
    ]
  },
  {
    id: "hwinfo64",
    name: "HWiNFO64",
    shortCode: "HW",
    accent: "linear-gradient(135deg, #d946ef, #7c3aed)",
    version: "v8.20",
    category: "performance",
    categoryLabel: "ปรับแต่ง & เช็คสเปก",
    os: ["Windows"],
    sizeMB: 16,
    updatedAt: "2026-12-05",
    downloads: 27410,
    badge: "NEW",
    featured: false,
    verified: true,
    shortDesc: "ตรวจวัดอุณหภูมิ CPU / GPU, รอบพัดลม, แรงดันไฟ และเชื่อมต่อแสดงผล FPS Overlay ในเกมแบบเรียลไทม์",
    highlights: [
      "อ่านค่าเซนเซอร์ฮาร์ดแวร์ได้ละเอียดและแม่นยำที่สุด",
      "รองรับการแสดง OSD ในเกมร่วมกับ RivaTuner (RTSS)",
      "มีรุ่น Portable พกใส่แฟลชไดรฟ์ใช้งานได้ทันที"
    ],
    requirements: "Windows 7/10/11 (32-bit & 64-bit), พื้นที่ว่าง 40MB",
    sha256: "",
    downloadUrl: "https://www.hwinfo.com/download/",
    mirrors: [
      { label: "Official Installer", url: "https://www.hwinfo.com/download/" }
    ]
  },
  {
    id: "7zip",
    name: "7-Zip Extreme",
    shortCode: "7Z",
    accent: "linear-gradient(135deg, #22c55e, #0d9488)",
    version: "v24.09",
    category: "utilities",
    categoryLabel: "เครื่องมือพื้นฐาน",
    os: ["Windows", "Linux"],
    sizeMB: 1.6,
    updatedAt: "2026-11-30",
    downloads: 63920,
    badge: "HOT",
    featured: false,
    verified: true,
    shortDesc: "โปรแกรมแตกไฟล์และบีบอัด .zip / .rar / .7z ที่เบาและเร็วที่สุด ฟรีถาวรไม่มีหน้าต่างเด้งให้ซื้อไลเซนส์",
    highlights: [
      "แตกไฟล์เกมขนาดใหญ่และไฟล์ม็อดได้รวดเร็ว",
      "รองรับการเข้ารหัส AES-256 ป้องกันไฟล์สำคัญ",
      "ขนาดตัวติดตั้งไม่ถึง 2MB ไม่หนักเครื่อง"
    ],
    requirements: "Windows 7/8/10/11, พื้นที่ว่าง 10MB",
    sha256: "",
    downloadUrl: "https://www.7-zip.org/download.html",
    mirrors: [
      { label: "7-Zip Official", url: "https://www.7-zip.org/download.html" },
      { label: "GitHub Mirror", url: "https://github.com/ip7z/7zip/releases" }
    ]
  },
  {
    id: "sharex",
    name: "ShareX Capture",
    shortCode: "SX",
    accent: "linear-gradient(135deg, #38bdf8, #6366f1)",
    version: "v17.0",
    category: "streaming",
    categoryLabel: "สตรีม & อัดหน้าจอ",
    os: ["Windows"],
    sizeMB: 24,
    updatedAt: "2026-11-18",
    downloads: 19350,
    badge: "",
    featured: false,
    verified: true,
    shortDesc: "แคปหน้าจอ อัด GIF ไฮไลต์ในเกม ใส่ลูกศร/เบลอข้อมูล และอัปโหลดแชร์ลิงก์อัตโนมัติในปุ่มเดียว",
    highlights: [
      "ตั้งคีย์ลัดแคปเฉพาะหน้าต่างเกมหรือพื้นที่ที่เลือกได้",
      "อัดเป็นคลิป MP4 / GIF ส่งลง Discord ได้ทันที",
      "ฟรี 100% Open-Source ไม่มีโฆษณา"
    ],
    requirements: "Windows 10/11, .NET Runtime",
    sha256: "",
    downloadUrl: "https://getsharex.com/",
    mirrors: [
      { label: "GitHub Releases", url: "https://github.com/ShareX/ShareX/releases" },
      { label: "Official Site", url: "https://getsharex.com/" }
    ]
  },
  {
    id: "autohotkey",
    name: "AutoHotkey v2",
    shortCode: "AHK",
    accent: "linear-gradient(135deg, #f59e0b, #ef4444)",
    version: "v2.0.19",
    category: "automation",
    categoryLabel: "มาโคร & ม็อด",
    os: ["Windows"],
    sizeMB: 3.4,
    updatedAt: "2026-11-10",
    downloads: 15840,
    badge: "",
    featured: false,
    verified: true,
    shortDesc: "สร้างสคริปต์คีย์ลัด ปรับปุ่มเมาส์/คีย์บอร์ด และจัดการหน้าต่างโปรแกรมอัตโนมัติตามสไตล์เกมเมอร์",
    highlights: [
      "รีแมปปุ่มคีย์บอร์ดและสร้าง Shortcut เปิดเกม/สตรีมในคลิกเดียว",
      "เบา ประหยัดแรม รันเบื้องหลังได้ลื่นไหล",
      "มีชุมชนแจกสคริปต์สำเร็จรูปขนาดใหญ่"
    ],
    requirements: "Windows 7/10/11",
    sha256: "",
    downloadUrl: "https://www.autohotkey.com/",
    mirrors: [
      { label: "GitHub Releases", url: "https://github.com/AutoHotkey/AutoHotkey/releases" }
    ]
  },
  {
    id: "audacity",
    name: "Audacity Audio Lab",
    shortCode: "AUD",
    accent: "linear-gradient(135deg, #ec4899, #f97316)",
    version: "v3.7.1",
    category: "audio-visual",
    categoryLabel: "ภาพ & เสียง",
    os: ["Windows", "macOS", "Linux"],
    sizeMB: 41,
    updatedAt: "2026-12-01",
    downloads: 22190,
    badge: "NEW",
    featured: false,
    verified: true,
    shortDesc: "ตัดต่อเสียงพากย์ ลดเสียงรบกวนไมโครโฟน ทำซาวด์เอฟเฟกต์สำหรับคลิปเกมและพอดแคสต์",
    highlights: [
      "ตัดเสียงพัดลมและ Noise รบกวนได้สะอาด",
      "รองรับปลั๊กอิน VST3 และส่งออก MP3 / WAV / FLAC",
      "ใช้งานง่าย เปิดไฟล์ไวแม้คอมสเปกกลาง"
    ],
    requirements: "Windows 10/11, macOS 12+, Linux",
    sha256: "",
    downloadUrl: "https://www.audacityteam.org/download/",
    mirrors: [
      { label: "GitHub Releases", url: "https://github.com/audacity/audacity/releases" },
      { label: "Official Download", url: "https://www.audacityteam.org/download/" }
    ]
  },
  {
    id: "playnite",
    name: "Playnite Launcher",
    shortCode: "PLY",
    accent: "linear-gradient(135deg, #06b6d4, #8b5cf6)",
    version: "v10.35",
    category: "performance",
    categoryLabel: "ปรับแต่ง & เช็คสเปก",
    os: ["Windows"],
    sizeMB: 52,
    updatedAt: "2026-12-08",
    downloads: 31400,
    badge: "HOT",
    featured: false,
    verified: true,
    shortDesc: "รวมคลังเกมจาก Steam, Epic, GOG, Xbox และ Emulator ไว้ในหน้าเดียว พร้อมโหมดจอย Fullscreen สุดเท่",
    highlights: [
      "ซิงค์เกมและเวลาเล่นจากทุกแพลตฟอร์มอัตโนมัติ",
      "เปลี่ยนธีมหน้า Launcher แนวคอนโซล/เกมมิ่งได้อิสระ",
      "รองรับ Emulator หลากหลายเครื่องเกม"
    ],
    requirements: "Windows 10/11 64-bit",
    sha256: "",
    downloadUrl: "https://playnite.link/",
    mirrors: [
      { label: "GitHub Releases", url: "https://github.com/JosefNemec/Playnite/releases" }
    ]
  },
  {
    id: "vlc-player",
    name: "VLC Media Player",
    shortCode: "VLC",
    accent: "linear-gradient(135deg, #fb923c, #ea580c)",
    version: "v3.0.21",
    category: "audio-visual",
    categoryLabel: "ภาพ & เสียง",
    os: ["Windows", "macOS", "Linux"],
    sizeMB: 44,
    updatedAt: "2026-11-12",
    downloads: 54760,
    badge: "",
    featured: false,
    verified: true,
    shortDesc: "เปิดดูคลิปรีเพลย์เกมความละเอียดสูง 4K 60FPS ได้ทุกนามสกุล (.mkv, .mp4, .avi) โดยไม่ต้องลง Codec เพิ่ม",
    highlights: [
      "รองรับ Hardware Decoding เปิดคลิป 4K ลื่นไม่กระตุก",
      "เล่นได้แทบทุกไฟล์วิดีโอและเสียงโดยไม่ติดปัญหา Codec",
      "โอเพนซอร์ส ไม่มีโฆษณา ไม่มีสปายแวร์"
    ],
    requirements: "Windows 7-11, macOS, Linux",
    sha256: "",
    downloadUrl: "https://www.videolan.org/vlc/",
    mirrors: [
      { label: "VideoLAN Official", url: "https://www.videolan.org/vlc/" }
    ]
  }
];
