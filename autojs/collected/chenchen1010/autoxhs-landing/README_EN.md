<p align="center">
  <img src="assets/banner.svg" alt="AutoXHS Banner" width="800" />
</p>

<p align="center">
  <a href="#"><img src="https://img.shields.io/badge/platform-Windows-blue?style=flat-square" alt="Platform" /></a>
  <a href="#"><img src="https://img.shields.io/badge/Xiaohongshu-Auto%20Publish-red?style=flat-square" alt="Xiaohongshu" /></a>
  <a href="#"><img src="https://img.shields.io/badge/RPA-Powered-purple?style=flat-square" alt="RPA" /></a>
  <a href="#"><img src="https://img.shields.io/badge/pricing-¥599%2Fyear-orange?style=flat-square" alt="Pricing" /></a>
</p>

<p align="center">
  <b>Bulk-publish to Xiaohongshu (RED) driven by Lark Sheets + RPA — simulates real human actions, no API calls, minimal ban risk</b>
</p>

<p align="center">
  <a href="https://autoxhs.qwjxqn.xyz">🚀 Get Started →</a> ｜ <a href="docs/FAQ.md">❓ FAQ</a> ｜ <a href="docs/COMPARISON.md">📊 Comparison</a> ｜ <a href="README.md">中文</a>
</p>

---

## 🤔 Why AutoXHS?

If you're managing multiple Xiaohongshu (RED / 小红书) accounts for marketing, e-commerce, or content distribution, you know the pain:

- 😫 **Repetitive work**: Each post requires manually uploading images, writing titles, body text, and tags — 5-15 minutes per post
- 🔄 **Account switching nightmare**: Logging in and out across multiple accounts, risking posting to the wrong one
- ⏰ **Scheduling pitfalls**: Xiaohongshu does offer native scheduled posting, but heavy use of it throttles your reach. Your only alternatives are to sit at the clock or pay for enterprise scheduling tools.
- 📋 **Content chaos**: Images scattered across folders, spreadsheets prone to errors
- 😰 **Ban anxiety**: Many automation tools use API calls that trigger Xiaohongshu's anti-bot detection

> **In March 2026, Xiaohongshu officially announced a crackdown on AI-operated accounts, banning accounts that rely entirely on API-based automation.** Is your tool safe?

**AutoXHS solves all of this.**

---

## 🛡️ Core Advantages

### 1. Safety First — RPA Simulates Real Human Actions

> The #1 selection criteria in the 2026 Xiaohongshu crackdown era.

| Dimension | AutoXHS (RPA) | API-based Tools | Browser Extensions |
|-----------|--------------|-----------------|-------------------|
| **Safety** | ✅ High (real browser) | ❌ Low (detectable) | ⚠️ Medium |
| **Stability** | ✅ High (mature RPA) | ⚠️ Medium (API may break) | ❌ Low |
| **Ban Risk** | ✅ Very Low | ❌ High | ⚠️ Medium |
| **Maintenance** | ✅ Low | ❌ High (reverse engineering) | ⚠️ Medium |

**Why is RPA safer than API calls?**

- ✅ **Real browser environment**: BitBrowser provides unique fingerprints per account
- ✅ **Complete action chain**: Login → Browse → Create Post → Fill Content → Publish
- ✅ **Natural pacing**: Random delays simulate human operation intervals
- ✅ **Account isolation**: One browser profile + one IP per account

### 2. 📊 Lark Base for Content Management

One Lark (Feishu) Base table handles everything. The bundled template ships with 15 pre-configured fields covering the entire Xiaohongshu composer:

| Title | Body | Cover & Images | Tags | Note Type | Scheduled At | Published |
|-------|------|----------------|------|-----------|--------------|:--------:|
| Daily outfit | … | 📎 3 files | #outfit #OOTD | Image post | 2026-04-14 10:00 | ☐ |
| Recommendations | … | 📎 1 file | #recommendations | Short video | 2026-04-14 14:00 | ☐ |

**Full 15-field schema**: Title, Body, Tags, Cover & Images, Scheduled Time, Location, Mentioned Users, Linked Group Chat, Linked Product, Uploaded Files, Note Type (image / short video), Publishing Account, BitBrowser Profile ID (lookup), Published (checkbox), Task Submitted At.

- 📝 **Team collaboration** — Multiple editors working in the same base
- 📅 **System-level scheduling** — Yingdao RPA polls the table on your schedule (we avoid Xiaohongshu's native scheduler to sidestep its reach throttling)
- 📊 **Status tracking** — Successful posts are auto-checked and timestamped
- 🔄 **Batch operations** — 50 posts are as easy as 5

### 3. ⚡ Zero Code Required

**No programming. No Python. No technical skills needed.**

- Yingdao RPA provides a visual interface
- Workflows are pre-built — ready to use out of the box
- Lark Base is intuitive for everyone

### 4. 🔢 Multi-Account + System-Level Scheduling

- Manage multiple Xiaohongshu accounts simultaneously
- Independent browser environment per account
- Scheduled by **system time**, not Xiaohongshu's native scheduler (avoiding reach throttling)
- Set it once, let it run daily

### 5. 🧰 Image & Short-Video Posts — Most Complete Feature Coverage

Most tools only handle image posts with title + body. AutoXHS supports **both image and short-video notes** and covers every practical field in the Xiaohongshu composer:

| Feature | Image post | Short video |
|---------|:-----:|:-----:|
| Link to group chat | ✅ | ✅ |
| Link to product | ✅ | ✅ |
| Scheduled publish | ✅ | ✅ |
| @ mention users | ✅ | ✅ |
| File upload (image/video) | ✅ | ✅ |
| Location tagging | ✅ | ✅ |

> For operators running account matrices or affiliate/commerce accounts, linked group chats and linked products are must-haves — tools that support both are rare.

---

## ⚖️ Manual vs AutoXHS

| Dimension | Manual Publishing | AutoXHS |
|-----------|------------------|---------|
| **Time per post** | 5-15 minutes | Automated |
| **10 posts** | 1-2 hours | Minutes to prepare, auto-execute |
| **Multi-account** | Constant login switching | One base manages all |
| **Scheduled posting** | Manual timing | System-scheduled, no throttling risk |
| **Content management** | Scattered files | Structured Lark Base |
| **Error rate** | High | Low (standardized workflow) |

---

## 🔧 How It Works — 3 Steps

```
Step 1                    Step 2                    Step 3
📊 Prepare content   →   🤖 Yingdao runs on    →   ✅ Auto-published
in Lark Base              schedule, polling          Posts go live,
(title, body, images,     the base via               checkbox flipped,
schedule, @, location…)   BitBrowser                 timestamped back
```

**That's it.** No server setup. No coding. Configure Yingdao once, then just maintain content in Lark Base.

---

## 💰 Pricing

<table>
  <tr>
    <th></th>
    <th align="center">🔸 Annual Membership</th>
  </tr>
  <tr>
    <td><b>Price</b></td>
    <td align="center"><b>¥599</b> / year<br /><sub>~¥50 / month</sub></td>
  </tr>
  <tr>
    <td><b>Includes</b></td>
    <td align="center">Full RPA workflow + Lark Base template + Video & written guides + Platform-change responsiveness + 1-on-1 tech support</td>
  </tr>
</table>

### 🎁 Referral Rewards

- Use a friend's invite code at checkout → **¥30 off immediately** (pay ¥569)
- Every paying customer gets their own invite code automatically
- For each friend who pays via your link, you earn **¥100 cash back**
- Settled monthly via WeChat transfer, unlimited invites

<p align="center">
  <a href="https://autoxhs.qwjxqn.xyz">
    <img src="https://img.shields.io/badge/🚀 Get AutoXHS Now-635bff?style=for-the-badge&labelColor=635bff" alt="Get Started" />
  </a>
</p>

> 💡 Compared to Yingdao RPA platform alone (¥2,499/year, workflow not included), AutoXHS is a ready-to-use solution at a fraction of the cost. When Xiaohongshu changes its publishing flow, we push the fix and the client auto-updates — you don't have to touch anything.

---

## 🔒 Safety Statement

### Why RPA is the safest approach in 2026

In March 2026, Xiaohongshu's official moderation team announced a ban on AI-operated accounts. This means:

1. **API-based tools are high risk**: Detectable HTTP headers, no real browser fingerprint, incomplete action chains
2. **Xiaohongshu has no public publishing API**: All API-based publishing involves reverse engineering
3. **Anti-bot systems are upgrading**: Multi-dimensional detection of IP, device fingerprint, and behavior patterns

**AutoXHS's RPA approach avoids these risks entirely** — all operations happen in real browsers with real fingerprints and natural human-like behavior patterns.

> ⚠️ **Important**: AutoXHS is a publishing assistant, not an "AI autopilot." We recommend creating your own content and using AutoXHS to improve publishing efficiency. Please comply with Xiaohongshu's community guidelines.

---

## 📬 Contact

- 🌐 Website: [autoxhs.qwjxqn.xyz](https://autoxhs.qwjxqn.xyz)

---

<p align="center">
  <sub>AutoXHS — Smarter, safer Xiaohongshu operations</sub>
</p>

<p align="center">
  <sub>© 2026 AutoXHS. Commercial software; source code is not open. This repository is for product promotion only.</sub>
</p>
