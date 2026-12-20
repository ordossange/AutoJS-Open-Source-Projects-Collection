# คู่มือปรับแต่ง ฝากไฟล์ และจดโดเมนฟรีสำหรับเว็บดาวน์โหลดโปรแกรม

เว็บนี้สร้างแบบ Static (HTML + CSS + JS) ไม่ต้องใช้ฐานข้อมูลหรือเช่า Server เสียเงิน สามารถอัปออนไลน์ได้ฟรีทันทีพร้อม HTTPS (กุญแจสีเขียว)

---

## 1. แก้ไขชื่อเว็บและเพิ่มโปรแกรมของตัวเอง
เปิดไฟล์ `data/programs.js` แล้วแก้ได้ทันที:
- **`SITE_CONFIG`**: เปลี่ยนชื่อเว็บ (`siteName`), คำโปรย, ลิงก์ Discord/ติดต่อ
- **`PROGRAMS`**: เพิ่ม/ลบ/แก้ไขโปรแกรม เปลี่ยน `downloadUrl` เป็นลิงก์ไฟล์ของคุณ และเปลี่ยน `sha256` ให้ตรงกับไฟล์จริง

หาค่า SHA-256 ของไฟล์ `.exe` / `.zip` บน Windows ด้วย PowerShell:
```powershell
Get-FileHash .\ชื่อไฟล์ของคุณ.exe -Algorithm SHA256
```

---

## 2. ฝากไฟล์โปรแกรม (.exe / .zip) ที่ไหนฟรี?
> อย่าอัปไฟล์โปรแกรมขนาดใหญ่รวมไว้ในโฟลเดอร์เว็บโดยตรง เพราะเว็บโฮสต์ฟรีมักจำกัดขนาดไฟล์ไม่เกิน 25–100 MB

แนะนำตัวเลือกฟรีที่ดีที่สุด:
1. **GitHub Releases (แนะนำสุด)** — อัปไฟล์ได้ไฟล์ละสูงสุด **2 GB** ฟรี ไม่จำกัด Bandwidth ได้ลิงก์โหลดตรง (`Direct Download`)
2. **Cloudflare R2** — พื้นที่ฟรี **10 GB/เดือน** ฟรีค่า Bandwidth ออก (Egress) เหมาะสำหรับทำ Direct Link ความเร็วสูง
3. **MediaFire / Google Drive / Pixeldrain** — ใช้งานง่าย เหมาะสำหรับทำลิงก์สำรอง (Mirror)

---

## 3. วิธีอัปเว็บไซต์ขึ้นออนไลน์ฟรี (ได้โดเมนย่อยฟรีทันที)

### วิธี A: Cloudflare Pages (แนะนำ — เร็วมาก ฟรี Bandwidth ไม่จำกัด)
1. สมัครฟรีที่ `dash.cloudflare.com`
2. ไปที่ **Workers & Pages** → **Create** → **Pages** → **Upload assets**
3. ตั้งชื่อโปรเจกต์ (จะได้เว็บชื่อ `https://ชื่อของคุณ.pages.dev`)
4. ลากโฟลเดอร์นี้ทั้งโฟลเดอร์วางแล้วกด **Deploy site** → เสร็จภายใน 30 วินาที

### วิธี B: Netlify Drop (เร็วที่สุด ไม่ต้องใช้ Git)
1. เข้า `app.netlify.com/drop`
2. ลากโฟลเดอร์โปรเจกต์นี้วางลงหน้าเว็บ
3. ได้ลิงก์ `https://ชื่อของคุณ.netlify.app` ทันที (เปลี่ยนชื่อซับโดเมนได้ใน Site settings)

### วิธี C: GitHub Pages (ใช้คู่กับ GitHub Releases สะดวกมาก)
1. สร้าง Repository ใหม่บน GitHub (ตั้งเป็น Public)
2. อัปโหลดไฟล์ทั้งหมดในโฟลเดอร์นี้ขึ้น Repo
3. ไปที่ **Settings** → **Pages** → เลือก Branch `main` → กด **Save**
4. ได้เว็บ `https://username.github.io/ชื่อ-repo/`

---

## 4. วิธีจดโดเมนฟรี (Free Custom Domain) มาผูกกับเว็บ

> หมายเหตุ: บริการ `.tk / .ml / .ga` (Freenom) ปิดให้บริการไปแล้ว ให้ใช้ทางเลือกฟรีที่ใช้งานได้จริงด้านล่างแทน

| ผู้ให้บริการ | นามสกุลที่ได้ | จุดเด่น | วิธีผูกกับเว็บ |
| :--- | :--- | :--- | :--- |
| **DigitalPlat FreeDomain** (`domain.digitalplat.org`) | `.dpdns.org`, `.qzz.io`, `.xx.kg` | ฟรี ผูก Cloudflare DNS ได้ทันที ไม่ต้องรอนาน | เพิ่มโดเมนเข้า Cloudflare แล้วชี้ CNAME ไปที่ Cloudflare Pages / Netlify |
| **NIC.eu.org** (`nic.eu.org`) | `.eu.org` | ฟรีตลอดชีพ โดเมนดูน่าเชื่อถือ มีอายุยาวนาน | สมัครและกรอก Nameserver ของ Cloudflare (รอทีมงานอนุมัติ ~1–4 สัปดาห์) |
| **is-a.dev** (`is-a.dev`) | `.is-a.dev` | ฟรีตลอดชีพ เหมาะกับเว็บสาย Tech / Software / Tool | ส่ง Pull Request ไฟล์ JSON ระบุ CNAME ไปที่ `username.github.io` |
| **FreeDNS** (`freedns.afraid.org`) | หลายร้อยนามสกุลฟรี | สมัครไว ตั้ง Record CNAME / A ได้เลย | ตั้ง CNAME ชี้ไปที่ `ชื่อเว็บ.pages.dev` หรือ `ชื่อเว็บ.netlify.app` |

### ขั้นตอนผูกโดเมนฟรีเข้ากับ Cloudflare Pages / Netlify
1. ไปที่หน้าตั้งค่าโปรเจกต์ใน Cloudflare Pages (หรือ Netlify) → **Custom domains** → พิมพ์โดเมนฟรีที่คุณจดไว้
2. นำค่า **CNAME** ที่ระบบให้ไปกรอกในหน้าจัดการ DNS ของผู้ให้บริการโดเมนฟรี
3. รอระบบออกใบรับรอง **SSL/HTTPS ฟรีอัตโนมัติ** (ประมาณ 5–15 นาที) ก็เข้าใช้งานด้วยชื่อโดเมนของคุณได้ทันที
