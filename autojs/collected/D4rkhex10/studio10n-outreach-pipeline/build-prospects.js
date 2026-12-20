#!/usr/bin/env node
/**
 * Build final prospects.csv with personalized hooks and template assignments
 * Reads from prospects-with-emails.csv, outputs prospects.csv
 *
 * Also generates whatsapp-messages.csv for WhatsApp outreach
 *
 * Usage: node outreach/build-prospects.js
 */

const fs = require("fs");
const path = require("path");

const INPUT = path.join(__dirname, "prospects-with-emails.csv");
const OUTPUT = path.join(__dirname, "prospects.csv");
const WA_OUTPUT = path.join(__dirname, "whatsapp-messages.csv");
const SOCIAL_CACHE = path.join(__dirname, "prospects-social.json");

function parseCSV(filePath) {
  const content = fs.readFileSync(filePath, "utf-8");
  const lines = content.trim().split("\n");
  const headers = lines[0].split(",").map((h) => h.trim());
  return lines.slice(1).filter(Boolean).map((line) => {
    const values = [];
    let cur = "";
    let inQ = false;
    for (const char of line) {
      if (char === '"') inQ = !inQ;
      else if (char === "," && !inQ) { values.push(cur.trim()); cur = ""; }
      else cur += char;
    }
    values.push(cur.trim());
    const obj = {};
    headers.forEach((h, i) => { obj[h] = values[i] || ""; });
    return obj;
  });
}

// Hook generators by industry and category
const hookGenerators = {
  FMCG: (p) => {
    return `FMCG brands in Nigeria that invest in cinematic product videos get stronger retailer placement and 3x better DTC conversion  -  ${p.name}'s product deserves that visual treatment`;
  },

  Fashion: (p) => {
    const cat = (p.category || "").toLowerCase();
    if (cat.includes("eyewear") || cat.includes("accessories") || cat.includes("bag") || cat.includes("shoe")) {
      return `Accessory brands that show product detail through video  -  texture, movement, how it looks worn  -  convert browsers to buyers at 4x the rate of static images`;
    }
    return `Fashion brands in Lagos that post consistent video content see 40-60% higher engagement  -  ${p.name} has the product, now it needs the visual story to match`;
  },

  "Real Estate": (p) => {
    return `Property developers who show their projects through cinematic video close 2x faster  -  buyers want to feel the space before they visit, not just see the floor plan`;
  },

  "F&B": (p) => {
    return `A 60-second cinematic food video of ${p.name}'s signature dishes would drive more reservations than a month of static posts  -  food video is the highest-ROI content type in Nigerian F&B right now`;
  },

  Fintech: (p) => {
    return `Fintech brands that explain their proposition through story-driven video convert 3x better than those using product screenshots  -  ${p.name}'s offering deserves that kind of visual clarity`;
  },

  Events: (p) => {
    const cat = (p.category || "").toLowerCase();
    if (cat.includes("hotel") || cat.includes("resort")) {
      return `Hotels that showcase their spaces through video get 2-3x more direct bookings than those relying on static photos alone`;
    }
    if (cat.includes("wedding")) {
      return `We've filmed weddings across Lagos and know that great couples choose planners with portfolios that move them. A cinematic wedding showreel could be your best sales tool`;
    }
    if (cat.includes("event venue") || cat.includes("convention") || cat.includes("conference")) {
      return `Your venue hosts incredible events. A cinematic highlight reel could help planners and corporate clients choose ${p.name} over competitors`;
    }
    if (cat.includes("lounge") || cat.includes("bar") || cat.includes("restaurant")) {
      return `A 60-second cinematic video of your space and atmosphere would stop people mid-scroll and bring them through your doors`;
    }
    if (cat.includes("cultural") || cat.includes("museum")) {
      return `Video storytelling could help more people discover the incredible work happening at ${p.name}`;
    }
    if (cat.includes("coworking") || cat.includes("corporate")) {
      return `A sleek video tour of your space would help remote teams and freelancers picture themselves working from ${p.name}`;
    }
    return `A professionally produced video could help ${p.name} stand out in a crowded Lagos market`;
  },

  Education: (p) => {
    const cat = (p.category || "").toLowerCase();
    if (cat.includes("training") || cat.includes("academy") || cat.includes("institute")) {
      return `Enrollment marketing through video converts 3x better than flyers. Your reviews show people love what you do, so the content practically writes itself`;
    }
    if (cat.includes("school") || cat.includes("college")) {
      return `Parents making enrollment decisions want to see what a day at ${p.name} looks like. A campus walkthrough video could be your most powerful admissions tool`;
    }
    if (cat.includes("non-profit") || cat.includes("ngo")) {
      return `Documenting your impact through film helps you tell your story to donors and partners in a way that reports and decks never can`;
    }
    if (cat.includes("recruiter") || cat.includes("hr")) {
      return `A strong employer branding video helps your clients attract top talent faster than any job listing`;
    }
    if (cat.includes("language")) {
      return `A behind-the-scenes video of your classes and student success stories would help prospective students see themselves at ${p.name}`;
    }
    return `We produced education content for AMG and Erilearn. Video storytelling makes complex education products feel simple and exciting`;
  },

  "Consulting & Finance": (p) => {
    const cat = (p.category || "").toLowerCase();
    if (cat.includes("law") || cat.includes("legal")) {
      return `The top firms globally are using video to humanize their brand. A 2-minute firm profile could set ${p.name} apart in a sea of identical websites`;
    }
    if (cat.includes("insurance") || cat.includes("financial")) {
      return `We filmed Providus Bank's end-of-year celebration and saw firsthand how financial brands use video to build trust with clients and staff`;
    }
    if (cat.includes("consulting") || cat.includes("consultant")) {
      return `Your expertise is your product, but it's invisible online. A thought leadership video series could position ${p.name} as the go-to firm in your space`;
    }
    if (cat.includes("training") || cat.includes("hr")) {
      return `Training companies that show their sessions through video get more corporate clients than those who just describe their offerings in text`;
    }
    return `A professionally produced brand video would help ${p.name} stand out and build client trust in seconds`;
  },
};

// Template assignment
// "branded" is the primary HTML template (Studio10n × Board10n).
// Proven converter (Iyewo response) - use branded for ALL prospects.
// Plain-text fallbacks kept for manual override via --template flag.
const ROTATION_TEMPLATES = ["branded"];

function assignTemplate(industry, index, hasSocialHook) {
  return "branded";
}

// WhatsApp message generator
function generateWhatsAppMessage(p) {
  const industry = p.industry || "Events";
  const name = p.name || "there";
  const company = p.company || name;

  if (industry === "Events") {
    return `Hi, I came across ${company} and your space/events look incredible. I run Studio10n, a video production company in Lagos. We produce cinematic event films and venue showcases for brands like Providus Bank and Lagos Food Fest. I think a short video could really help ${company} stand out online. Would you be open to a quick chat about it?\n\n- Oluwafemi, Studio10n\nstudio10n.com`;
  }
  if (industry === "Education") {
    return `Hi, I noticed ${company} and your reviews are impressive. I run Studio10n, a video production company in Lagos. We've produced education content for organizations like AMG and Erilearn, and I think a campus/program walkthrough video could really boost enrollment and visibility for ${company}. Happy to share some examples if you're interested.\n\n- Oluwafemi, Studio10n\nstudio10n.com`;
  }
  // Finance / Consulting
  return `Hi, I came across ${company} online and I think there's a real opportunity. I run Studio10n, a video production company in Lagos. We've worked with brands like Providus Bank on event films and brand content. A short brand video or thought leadership series could help ${company} build trust and stand out. Worth a quick chat?\n\n- Oluwafemi, Studio10n\nstudio10n.com`;
}

// Clean up email data quality issues
function cleanEmail(email, domain, allEmails) {
  if (!email) return "";
  // Remove URL-encoded spaces
  let clean = email.replace(/%20/g, "").trim();
  // If scraped email is from a staging/placeholder domain, fall back to info@domain
  if (clean.includes("myftpupload.com") || clean.includes("example.com")) {
    clean = `info@${domain}`;
  }
  // If email starts with complaints@ or reservations@, prefer info@ from allEmails or generate
  if (clean.startsWith("complaints@") || clean.startsWith("reservations@")) {
    const alternatives = (allEmails || "").split(";").map((e) => e.trim().replace(/%20/g, ""));
    const better = alternatives.find((e) => e.startsWith("info@") && e.endsWith(`@${domain}`));
    if (better) return better;
    return `info@${domain}`;
  }
  return clean;
}

function loadSentEmails() {
  const sentLog = path.join(__dirname, "sent-log.csv");
  const emails  = new Set();
  const domains = new Set();
  if (!fs.existsSync(sentLog)) return { emails, domains };
  const lines = fs.readFileSync(sentLog, "utf-8").trim().split("\n");
  for (const line of lines) {
    const parts = line.split(",");
    const email = (parts[1] || "").trim().replace(/"/g, "");
    if (email.includes("@")) {
      emails.add(email.toLowerCase());
      const d = email.split("@")[1].toLowerCase().replace(/^www\./, "");
      if (d.includes(".")) domains.add(d);
    }
  }
  return { emails, domains };
}

function main() {
  const prospects = parseCSV(INPUT);
  console.log(`Loaded ${prospects.length} prospects from ${INPUT}\n`);

  // Load social-research.js cache (keyed by domain → { hook, platform, ... })
  const socialCache = fs.existsSync(SOCIAL_CACHE)
    ? JSON.parse(fs.readFileSync(SOCIAL_CACHE, "utf-8"))
    : {};

  // Filter out already-sent contacts
  const { emails: sentEmails, domains: sentDomains } = loadSentEmails();
  console.log(`Sent log: ${sentEmails.size} emails across ${sentDomains.size} domains`);
  const unsent = prospects.filter(p => {
    const email  = (p.email  || "").toLowerCase();
    const domain = (p.domain || "").toLowerCase();
    if (email  && sentEmails.has(email))   { console.log(`  SKIP [sent] ${p.name}  -  ${email}`);  return false; }
    if (domain && sentDomains.has(domain)) { console.log(`  SKIP [sent] ${p.name}  -  ${domain}`); return false; }
    return true;
  });
  console.log(`After sent filter: ${unsent.length} / ${prospects.length} remaining\n`);

  // Deduplicate by domain (e.g. Alliance Française in both Events and Education)
  const seenDomains = new Set();
  const deduped = unsent.filter((p) => {
    if (!p.domain || seenDomains.has(p.domain)) {
      if (p.domain) console.log(`  Dedup: skipping ${p.name} (${p.domain}) - already seen`);
      return false;
    }
    seenDomains.add(p.domain);
    return true;
  });
  console.log(`After dedup: ${deduped.length} unique domains\n`);

  const emailProspects = [];
  const waProspects = [];
  let industryIndex = {};

  for (const p of deduped) {
    const ind = p.industry || "Events";
    if (!industryIndex[ind]) industryIndex[ind] = 0;

    // Clean email
    p.email = cleanEmail(p.email, p.domain, p.allEmails);

    const hookGen = hookGenerators[ind] || hookGenerators["Events"];
    // Prefer social-research.js cache hook → CSV socialHook → generic fallback
    const cachedResearch = socialCache[p.domain] || null;
    const cachedHook = cachedResearch && cachedResearch.hook && cachedResearch.hook.trim();
    const hook = cachedHook || (p.socialHook && p.socialHook.trim()) || hookGen(p);
    const hasSocialHook = !!(cachedHook || (p.socialHook && p.socialHook.trim()));
    const template = assignTemplate(ind, industryIndex[ind], hasSocialHook);
    industryIndex[ind]++;

    // Only exclude emails from domains with no working mail server
    const BAD_SOURCES = new Set(['mx-failed']);
    if (p.email && !BAD_SOURCES.has(p.emailSource)) {
      emailProspects.push({
        name: p.contactName || p.name,    // Named contact if found, else company name
        email: p.email,
        company: p.name,
        role: p.contactRole || "",
        industry: ind,
        hook,
        template,
      });
    }

    // WhatsApp for all with phone numbers
    if (p.phone) {
      waProspects.push({
        name: p.name,
        phone: p.phone,
        company: p.name,
        industry: ind,
        message: generateWhatsAppMessage({ ...p, company: p.name }),
      });
    }
  }

  // Add Chuvie Decor back (existing prospect, already sent direct + followup)
  // Don't add to email list since already sent

  console.log(`Email prospects: ${emailProspects.length}`);
  console.log(`WhatsApp prospects: ${waProspects.length}`);

  // Write email prospects CSV
  const emailHeader = "name,email,company,role,industry,hook,template";
  const emailRows = emailProspects.map((p) => {
    const esc = (v) => (v || "").includes(",") || (v || "").includes('"') ? `"${(v || "").replace(/"/g, '""')}"` : (v || "");
    return [p.name, p.email, p.company, p.role, p.industry, p.hook, p.template].map(esc).join(",");
  });
  fs.writeFileSync(OUTPUT, [emailHeader, ...emailRows].join("\n") + "\n");
  console.log(`\nWritten email prospects to ${OUTPUT}`);

  // Write WhatsApp messages CSV
  const waHeader = "name,phone,company,industry,message";
  const waRows = waProspects.map((p) => {
    const esc = (v) => (v || "").includes(",") || (v || "").includes('"') || (v || "").includes("\n")
      ? `"${(v || "").replace(/"/g, '""')}"` : (v || "");
    return [p.name, p.phone, p.company, p.industry, p.message].map(esc).join(",");
  });
  fs.writeFileSync(WA_OUTPUT, [waHeader, ...waRows].join("\n") + "\n");
  console.log(`Written WhatsApp messages to ${WA_OUTPUT}`);

  // Print summary by industry and template
  console.log("\n=== Template Distribution ===");
  const tplCount = {};
  for (const p of emailProspects) {
    const key = `${p.industry} / ${p.template}`;
    tplCount[key] = (tplCount[key] || 0) + 1;
  }
  for (const [key, count] of Object.entries(tplCount).sort()) {
    console.log(`  ${key}: ${count}`);
  }
}

main();
