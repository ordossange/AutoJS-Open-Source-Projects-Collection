#!/usr/bin/env node
/**
 * Follow-up emails for opened contacts
 * Replicates the Iyewo approach: specific, researched, personal.
 * Plain text, short, references something concrete about their brand.
 *
 * Usage:
 *   node outreach/followup-opens.js              -- send all
 *   node outreach/followup-opens.js --dry-run    -- preview only
 */
const fs = require("fs");
const path = require("path");
const nodemailer = require("nodemailer");

const envPath = path.join(__dirname, ".env.local");
if (fs.existsSync(envPath)) {
  for (const line of fs.readFileSync(envPath, "utf-8").split("\n")) {
    const match = line.match(/^([^#=]+)=(.*)$/);
    if (match) process.env[match[1].trim()] = match[2].trim();
  }
}

const SMTP_HOST = process.env.SMTP_HOST || "mail.privateemail.com";
const SMTP_PORT = parseInt(process.env.SMTP_PORT || "465");
const SMTP_SECURE = process.env.SMTP_SECURE === "true";
const SMTP_USER = process.env.SMTP_USER;
const SMTP_PASS = process.env.SMTP_PASS;
const FROM_NAME = "Oluwafemi Akinyele";
const FROM_EMAIL = process.env.SMTP_FROM || "hello@studio10n.com";
const SENT_LOG = path.join(__dirname, "sent-log.csv");
const DRY_RUN = process.argv.includes("--dry-run");

// ── Follow-ups: Iyewo-style (specific research, not generic bumps) ──

const contacts = [
  // === HOT: 3x opens ===
  {
    email: "didi.uwem@teamapt.com",
    company: "TeamApt",
    name: "Didi",
    subject: "One thing I noticed about TeamApt's content",
    body: `Hi Didi,

I looked at TeamApt's social channels after sending my earlier email. You're doing a lot right on the product side, but most of the video content is functional - demos, announcements, feature updates.

What's missing is the layer that builds emotional connection. The "why TeamApt" story. A 90-second brand film that makes a merchant feel like they already trust you before they even sign up.

That's what we build at Studio10n. One video. 3 weeks from brief to delivery. Want me to show you what it would look like for TeamApt?

Oluwafemi
studio10n.com | wa.me/234XXXXXXXXXX
`,
  },

  // === HOT: 2x opens ===
  {
    email: "razaq@cowrywise.com",
    company: "Cowrywise",
    name: "Razaq",
    subject: "Cowrywise's biggest content gap (from the outside)",
    body: `Hi Razaq,

Looking at Cowrywise from the outside, the product is clearly strong. But the content doesn't match the ambition. Most of what's online is static - graphics, blog posts, screenshots.

The wealth-tech brands winning right now are the ones that make investing feel human. A 60-second video that shows a real person's first investment journey with Cowrywise would do more for trust than 10 blog posts.

That's the kind of content we produce at Studio10n. Would love 10 minutes to walk you through what we'd recommend.

Oluwafemi
studio10n.com | wa.me/234XXXXXXXXXX
`,
  },
  {
    email: "eneyi@risevest.com",
    company: "Risevest",
    name: "Eneyi",
    subject: "What Rise is missing on the content side",
    body: `Hi Eneyi,

I've been looking at Rise's content more closely. The branding is clean and the messaging is clear. But there's almost no video explaining what it actually feels like to use Rise - the onboarding, the first investment, watching your portfolio grow.

That emotional layer is what converts skeptics into users. A short product story film + 3 social cuts would give your team content that works across IG, TikTok, and paid ads for months.

We can go from brief to delivery in 3 weeks. Want me to put together a quick outline?

Oluwafemi
studio10n.com | wa.me/234XXXXXXXXXX
`,
  },
  {
    email: "norah@kuda.com",
    company: "Kuda",
    name: "Norah",
    subject: "Quick thought on Kuda's social video",
    body: `Hi Norah,

I've been watching Kuda's social output. The brand voice is strong - sharp, funny, relatable. But most of the video content is motion graphics and screen recordings.

What I think would move the needle: real people, real stories. A "day in the life of a Kuda user" series. 15-30 second vertical cuts that feel native to IG Reels and TikTok. We produce that kind of content for brands in Lagos - shot, edited, and delivered fast.

Worth a quick chat? Or WhatsApp me: wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },

  // === WARM: 1x opens, 5 days ago ===
  {
    email: "elias@propertypro.ng",
    company: "PropertyPro",
    name: "Elias",
    subject: "How PropertyPro listings could convert 2x faster",
    body: `Hi Elias,

Bumping my earlier email. I looked at how PropertyPro presents listings and most are static images with descriptions.

Here's what changes conversion: a 30-second cinematic walkthrough of each premium listing. Buyers feel the space before they visit. Agents close faster. We've seen property brands double their enquiry rate with this approach.

We can shoot 5-8 properties in a single day and deliver within a week. Want me to put together a sample brief?

Oluwafemi
studio10n.com | wa.me/234XXXXXXXXXX
`,
  },
  {
    email: "ope@onepipe.io",
    company: "OnePipe",
    name: "Ope",
    subject: "Making OnePipe's API story visual",
    body: `Hi Ope,

Following up on my earlier email. OnePipe's proposition is powerful but it's hard to sell an API with text alone.

What works: a 60-second animated explainer that shows a bank or fintech integrating OnePipe in real-time. Makes the abstract tangible. We produce these for fintech companies - clear, clean, built for investor decks and sales conversations.

10 minutes to walk you through it? Or WhatsApp: wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "misan@risevest.com",
    company: "Risevest",
    name: "Misan",
    subject: "Video content that explains Rise better than any landing page",
    body: `Hi Misan,

Quick follow-up. I looked at Rise's landing page and social channels. The product is clearly solving a real problem, but the content mostly explains what Rise does, not what it feels like to use it.

A short customer story video - someone's actual journey from first sign-up to seeing returns - would build more trust than any feature list. We can produce that in 3 weeks.

Worth 10 minutes? wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "amandine@paystack.com",
    company: "Paystack",
    name: "Amandine",
    subject: "Scaling Paystack's video content without scaling your team",
    body: `Hi Amandine,

Following up on my earlier email. Paystack's brand work is excellent - the question is how to produce more video content without stretching your creative team.

That's exactly what we do at Studio10n. We handle the full pipeline - shooting, editing, color, delivery - so your team stays focused on creative direction. Campaign assets, merchant stories, product launch videos. All delivered on tight timelines.

Happy to show you how it works in practice. 10 minutes? wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "gary.johnson@kuda.com",
    company: "Kuda",
    name: "Gary",
    subject: "One video format Kuda should test",
    body: `Hi Gary,

Quick thought from my earlier email. The format I think would work best for Kuda right now: "street interviews" - asking everyday Nigerians about their banking frustrations, then revealing Kuda as the answer.

It's authentic, shareable, and costs a fraction of a produced campaign. We can shoot 5 of these in a single day and deliver within 48 hours.

Interested? wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "dmitry.filippov@kuda.com",
    company: "Kuda",
    name: "Dmitry",
    subject: "Quick content idea for Kuda",
    body: `Hi Dmitry,

Circling back on my earlier email. One content format that's working really well for fintech brands right now: short customer story videos. Real people, real problems solved, 30-60 seconds. Works across social, ads, and onboarding.

We produce these for brands in Lagos with fast turnaround. Would love to chat about what that looks like for Kuda.

wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "daniel.hegarty@kuda.com",
    company: "Kuda",
    name: "Daniel",
    subject: "Following up - Kuda video content",
    body: `Hi Daniel,

Just bumping my earlier email about Kuda's content. The brands winning attention in Nigerian fintech right now aren't just the ones with the best product - they're the ones telling the best stories on video.

We help fintech brands tell those stories. Fast production, cinematic quality, built for social. Happy to show you examples.

10 minutes? wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "babs@kuda.com",
    company: "Kuda",
    name: "Babs",
    subject: "Kuda video content - quick follow-up",
    body: `Hi Babs,

Following up on my earlier email. I think there's a real opportunity for Kuda to dominate the social video space in Nigerian fintech. The brand voice is already strong - the missing piece is consistent, high-quality video that matches it.

We produce brand films, social content, and campaign assets. Would love to discuss what Kuda needs. Quick call or WhatsApp: wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },

  // === 12 days ago ===
  {
    email: "hello@techdella.com",
    company: "Techdella",
    name: "there",
    subject: "Quick thought on Techdella's content",
    body: `Hi,

Following up on my earlier email about Techdella. I looked at your online presence and think there's an opportunity for video content that showcases your work more effectively - case study videos, agency reels, behind-the-scenes content.

Agencies that show their process through video attract higher-quality clients. We produce that kind of content.

Worth a chat? wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
  {
    email: "enquiries@hiitplc.com",
    company: "HiiT Plc",
    name: "there",
    subject: "How HiiT could use video to drive enrollment",
    body: `Hi,

Bumping my earlier email about HiiT. Education brands that show their classrooms, instructors, and student outcomes through video see significantly higher enrollment than those using brochures and static posts.

A 90-second campus tour + 3 student testimonial clips would give your marketing team content that sells for months. We can produce all of that in a single shoot day.

Interested? wa.me/234XXXXXXXXXX

Oluwafemi
studio10n.com
`,
  },
];

async function main() {
  console.log(`Follow-Up Emails for Opened Contacts`);
  console.log(`=====================================`);
  console.log(`Contacts: ${contacts.length} (skipping Africa Prudential - sent today)`);
  console.log(`Mode: ${DRY_RUN ? "DRY RUN" : "LIVE"}\n`);

  for (const c of contacts) {
    console.log(`  ${c.company.padEnd(20)} | ${c.email}`);
  }
  console.log();

  if (DRY_RUN) {
    console.log("DRY RUN - showing first 3 emails:\n");
    for (const c of contacts.slice(0, 3)) {
      console.log(`To: ${c.email}`);
      console.log(`Subject: ${c.subject}`);
      console.log("---");
      console.log(c.body);
      console.log("===\n");
    }
    return;
  }

  const transporter = nodemailer.createTransport({
    host: SMTP_HOST, port: SMTP_PORT, secure: SMTP_SECURE,
    auth: { user: SMTP_USER, pass: SMTP_PASS },
    connectionTimeout: 15000, greetingTimeout: 10000,
  });

  try { await transporter.verify(); console.log("SMTP connected.\n"); }
  catch (e) { console.error(`SMTP failed: ${e.message}`); process.exit(1); }

  let sent = 0, consecutiveFails = 0;

  for (let i = 0; i < contacts.length; i++) {
    const c = contacts[i];
    process.stdout.write(`  [${i + 1}/${contacts.length}] ${c.email}... `);
    try {
      const info = await transporter.sendMail({
        from: `"${FROM_NAME}" <${FROM_EMAIL}>`,
        to: c.email, subject: c.subject, text: c.body,
      });
      const esc = (v) => (v || "").includes(",") ? `"${v}"` : v;
      fs.appendFileSync(SENT_LOG,
        `${new Date().toISOString()},${c.email},${esc(c.company)},followup,${info.messageId}\n`);
      sent++; consecutiveFails = 0;
      console.log("SENT");
    } catch (e) {
      console.log(`FAILED: ${e.message}`);
      consecutiveFails++;
      if (consecutiveFails >= 3) { console.error("\nCircuit breaker hit. Stopping."); break; }
    }
    if (i < contacts.length - 1) await new Promise(r => setTimeout(r, 8000));
  }

  console.log(`\n${"=".repeat(40)}`);
  console.log(`Sent: ${sent} / ${contacts.length}`);
  console.log(`${"=".repeat(40)}`);
}

main().catch(e => { console.error("Fatal:", e); process.exit(1); });
