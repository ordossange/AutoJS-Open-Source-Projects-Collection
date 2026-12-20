/**
 * Cold Outreach Email Templates
 * Based on Akin Alabi's "How to Sell to Nigerians" framework
 *
 * Variables: {{name}}, {{company}}, {{role}}, {{industry}}, {{hook}}
 */

// ── Branded HTML template (Studio10n × Board10n) ──────────────────────────────
// studio10n.com branding: #F7F7F7 bg, #0B0B0B text, #8C7E52 gold accent,
// white header so dark logo is visible, sharp edges (0px radius).
const BRANDED_HTML = `<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>Studio10n</title>
</head>
<body style="margin:0;padding:0;background:#EFEFEF;font-family:'Helvetica Neue',Helvetica,Arial,sans-serif;-webkit-text-size-adjust:100%;color:#0B0B0B;">

<table width="100%" cellpadding="0" cellspacing="0" border="0" style="background:#EFEFEF;">
<tr><td align="center" style="padding:32px 16px 48px;">

  <table width="600" cellpadding="0" cellspacing="0" border="0" style="max-width:600px;width:100%;">

    <!-- ══ HEADER ══ -->
    <tr>
      <td style="background:#FFFFFF;padding:20px 28px;border-bottom:1px solid #E0E0E0;">
        <table width="100%" cellpadding="0" cellspacing="0" border="0">
          <tr>
            <td style="vertical-align:middle;">
              <img src="https://studio10n.b-cdn.net/logo.png" alt="Studio10n" width="120" height="auto" style="display:block;border:0;max-width:120px;">
            </td>
            <td align="right" style="vertical-align:middle;">
              <span style="font-size:10px;color:#999;letter-spacing:2px;text-transform:uppercase;">Creative Production &nbsp;·&nbsp; Lagos</span>
            </td>
          </tr>
        </table>
      </td>
    </tr>

    <!-- ══ HERO ══ -->
    <tr>
      <td style="background:#F7F7F7;padding:36px 28px 28px;border-left:1px solid #D9D9D9;border-right:1px solid #D9D9D9;border-bottom:1px solid #D9D9D9;">
        <p style="margin:0 0 10px;font-size:10px;color:#8C7E52;text-transform:uppercase;letter-spacing:2.5px;font-weight:700;">Digital Footprint Audit &nbsp;·&nbsp; {{company}}</p>
        <h1 style="margin:0;font-size:26px;font-weight:700;color:#0B0B0B;line-height:1.35;letter-spacing:-0.5px;">We audited {{company}}'s<br>digital presence first.</h1>
      </td>
    </tr>

    <!-- ══ RESEARCH CALLOUT ══ -->
    <tr>
      <td style="padding:0;border-left:1px solid #D9D9D9;border-right:1px solid #D9D9D9;">
        <table width="100%" cellpadding="0" cellspacing="0" border="0">
          <tr>
            <td width="4" style="background:#0B0B0B;">&nbsp;</td>
            <td style="background:#F0EDE5;padding:20px 24px;">
              <p style="margin:0 0 12px;font-size:10px;color:#8C7E52;text-transform:uppercase;letter-spacing:2px;font-weight:700;">What We Found</p>
              {{hook}}
            </td>
          </tr>
        </table>
      </td>
    </tr>

    <!-- ══ BODY ══ -->
    <tr>
      <td style="background:#F7F7F7;padding:32px 28px 8px;border-left:1px solid #D9D9D9;border-right:1px solid #D9D9D9;">
        <p style="margin:0 0 18px;font-size:15px;color:#0B0B0B;line-height:1.8;">Hi {{name}},</p>
        <p style="margin:0 0 18px;font-size:15px;color:#3a3a3a;line-height:1.8;">
          My name is Oluwafemi Akinyele. I run the creative side at <strong style="color:#0B0B0B;">Studio10n</strong>.
        </p>
        <p style="margin:0 0 18px;font-size:15px;color:#3a3a3a;line-height:1.8;">
          What you see above is a real audit  -  reputation, content presence, platform activity, and the gap between where <strong style="color:#0B0B0B;">{{company}}</strong> is now and what's possible. We do this before reaching out to any brand, because the brief we write for a client depends entirely on where they actually are.
        </p>
        <p style="margin:0 0 28px;font-size:15px;color:#3a3a3a;line-height:1.8;">
          The brands winning in your market are not always the ones with the biggest budgets. They are the ones whose content does real work. Real enquiries. Real leads. Real revenue. That is what we build at <strong style="color:#0B0B0B;">Studio10n</strong>. And through <strong style="color:#0B0B0B;">Board10n</strong>, every campaign comes with full operational transparency  -  every deliverable tracked from kickoff to final handover, nothing left to guesswork.
        </p>
      </td>
    </tr>

    <!-- ══ BOARD10N PLATFORM ══ -->
    <tr>
      <td style="background:#F7F7F7;padding:0 28px 28px;border-left:1px solid #D9D9D9;border-right:1px solid #D9D9D9;">
        <table width="100%" cellpadding="0" cellspacing="0" border="0" style="border:1px solid #D9D9D9;background:#fff;">
          <tr>
            <td style="background:#0B0B0B;padding:12px 20px;">
              <p style="margin:0;font-size:10px;color:#aaa;text-transform:uppercase;letter-spacing:2px;font-weight:700;">Board10n &nbsp;·&nbsp; Campaign Operations Platform</p>
            </td>
          </tr>
          <tr>
            <td style="padding:18px 20px;">
              <p style="margin:0 0 16px;font-size:13px;color:#555;line-height:1.7;">Every Studio10n campaign includes full access to <strong style="color:#0B0B0B;">Board10n</strong>  -  your real-time window into every deliverable from kick-off to final handover:</p>
              <table width="100%" cellpadding="0" cellspacing="0" border="0">
                <tr>
                  <td width="50%" style="padding:5px 0;vertical-align:top;">
                    <p style="margin:0;font-size:13px;color:#3a3a3a;"><span style="color:#8C7E52;margin-right:8px;font-weight:700;">&#10003;</span>Live campaign dashboard</p>
                  </td>
                  <td width="50%" style="padding:5px 0;vertical-align:top;">
                    <p style="margin:0;font-size:13px;color:#3a3a3a;"><span style="color:#8C7E52;margin-right:8px;font-weight:700;">&#10003;</span>Content delivery pipeline</p>
                  </td>
                </tr>
                <tr>
                  <td width="50%" style="padding:5px 0;vertical-align:top;">
                    <p style="margin:0;font-size:13px;color:#3a3a3a;"><span style="color:#8C7E52;margin-right:8px;font-weight:700;">&#10003;</span>Engagement &amp; reach tracking</p>
                  </td>
                  <td width="50%" style="padding:5px 0;vertical-align:top;">
                    <p style="margin:0;font-size:13px;color:#3a3a3a;"><span style="color:#8C7E52;margin-right:8px;font-weight:700;">&#10003;</span>Approval &amp; revision flow</p>
                  </td>
                </tr>
                <tr>
                  <td width="50%" style="padding:5px 0;vertical-align:top;">
                    <p style="margin:0;font-size:13px;color:#3a3a3a;"><span style="color:#8C7E52;margin-right:8px;font-weight:700;">&#10003;</span>Sales funnel attribution</p>
                  </td>
                  <td width="50%" style="padding:5px 0;vertical-align:top;">
                    <p style="margin:0;font-size:13px;color:#3a3a3a;"><span style="color:#8C7E52;margin-right:8px;font-weight:700;">&#10003;</span>ROI reporting per asset</p>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
      </td>
    </tr>

    <!-- ══ CTA ══ -->
    <tr>
      <td style="background:#F7F7F7;padding:0 28px 36px;border-left:1px solid #D9D9D9;border-right:1px solid #D9D9D9;">
        <p style="margin:0 0 28px;font-size:15px;color:#3a3a3a;line-height:1.8;">
          If what we found above is relevant to where <strong style="color:#0B0B0B;">{{company}}</strong> is headed, I would like to show you exactly what we would build, what to measure, and what it costs. One conversation is enough.
        </p>
        <table cellpadding="0" cellspacing="0" border="0">
          <tr>
            <td style="background:#0B0B0B;">
              <a href="https://wa.me/234XXXXXXXXXX" style="display:inline-block;padding:14px 32px;color:#F7F7F7;font-size:13px;font-weight:700;text-decoration:none;letter-spacing:1px;text-transform:uppercase;">Book a call &rarr;</a>
            </td>
            <td width="12">&nbsp;</td>
            <td style="border:1px solid #D9D9D9;">
              <a href="https://studio10n.com" style="display:inline-block;padding:13px 24px;color:#555;font-size:13px;text-decoration:none;letter-spacing:0.5px;">See our work</a>
            </td>
          </tr>
        </table>
      </td>
    </tr>

    <!-- ══ MARQUEE BANNER ══ -->
    <tr>
      <td style="background:#0B0B0B;padding:10px 0;overflow:hidden;">
        <p style="margin:0;white-space:nowrap;font-size:11px;font-weight:700;color:#FFFFFF;letter-spacing:3px;text-transform:uppercase;text-align:center;">
          &#9632;&nbsp; VIDEO PRODUCTION &nbsp;&nbsp;&#8226;&nbsp;&nbsp; DESIGN &nbsp;&nbsp;&#8226;&nbsp;&nbsp; PHOTOGRAPHY &nbsp;&nbsp;&#8226;&nbsp;&nbsp; VIDEO PRODUCTION &nbsp;&nbsp;&#8226;&nbsp;&nbsp; DESIGN &nbsp;&nbsp;&#8226;&nbsp;&nbsp; PHOTOGRAPHY &nbsp;&nbsp;&#8226;&nbsp;&nbsp; VIDEO PRODUCTION &nbsp;&#9632;
        </p>
      </td>
    </tr>

    <!-- ══ PHOTO STRIP ══ -->
    <tr>
      <td style="padding:0;line-height:0;font-size:0;">
        <table width="100%" cellpadding="0" cellspacing="0" border="0">
          <tr>
            <td width="25%" style="padding:0;line-height:0;">
              <img src="https://studio10n.b-cdn.net/hero-grid/3P3A8765.JPG?width=300" width="150" height="100" style="display:block;width:100%;height:100px;object-fit:cover;border:0;" alt="">
            </td>
            <td width="25%" style="padding:0;line-height:0;">
              <img src="https://studio10n.b-cdn.net/hero-grid/girl-power-interview.jpg?width=300" width="150" height="100" style="display:block;width:100%;height:100px;object-fit:cover;border:0;" alt="">
            </td>
            <td width="25%" style="padding:0;line-height:0;">
              <img src="https://studio10n.b-cdn.net/hero-grid/DSC03279.jpg?width=300" width="150" height="100" style="display:block;width:100%;height:100px;object-fit:cover;border:0;" alt="">
            </td>
            <td width="25%" style="padding:0;line-height:0;">
              <img src="https://studio10n.b-cdn.net/hero-grid/DSC05858%202.JPG?width=300" width="150" height="100" style="display:block;width:100%;height:100px;object-fit:cover;border:0;" alt="">
            </td>
          </tr>
        </table>
      </td>
    </tr>

    <!-- ══ FOOTER ══ -->
    <tr>
      <td style="background:#F7F7F7;padding:20px 28px;border:1px solid #D9D9D9;border-top:none;">
        <table width="100%" cellpadding="0" cellspacing="0" border="0">
          <tr>
            <td>
              <p style="margin:0;font-size:12px;color:#888;line-height:1.9;">
                <strong style="color:#3a3a3a;">Oluwafemi Akinyele</strong> &nbsp;·&nbsp; Creative Director<br>
                <a href="https://studio10n.com" style="color:#0B0B0B;text-decoration:none;font-weight:600;">studio10n.com</a>
                &nbsp;&nbsp;
                <a href="https://wa.me/234XXXXXXXXXX" style="color:#888;text-decoration:none;">WhatsApp</a>
              </p>
            </td>
            <td align="right" style="vertical-align:middle;">
              <a href="#" style="font-size:10px;color:#ccc;text-decoration:none;letter-spacing:1px;">Unsubscribe</a>
            </td>
          </tr>
        </table>
      </td>
    </tr>

  </table>
</td></tr>
</table>

</body>
</html>`;

const templates = {

  // ── Branded HTML (primary template) ────────────────────────────────────────
  branded: {
    subject: "What we found looking at {{company}}'s digital presence",
    body: BRANDED_HTML,
  },


  // Template 1: The Direct Value Pitch
  direct: {
    subject: "Quick question about {{company}}'s video content",
    body: `Hi {{name}},

I came across {{company}} and noticed something. {{hook}}.

I run Studio10n, a video production company in Lagos. We work with brands like Providus Bank and Lagos Food Fest to create video content that actually drives results, not just looks good on a feed.

Here's what I mean: most businesses in Lagos spend money on video that gets 200 views and dies. Our clients get content that their audience watches, shares, and acts on.

I'd love to show you what we could do for {{company}}. No pitch deck, no pressure. Just a 10-minute call to see if there's a fit.

Would you be open to a quick chat this week?

Best,
Oluwafemi
Creative Director, Studio10n
studio10n.com
`
  },

  // Template 2: The Fear/Urgency Hook
  fear: {
    subject: "{{company}}'s competitors are doing this already",
    body: `Hi {{name}},

I'll be direct. Your competitors in the {{industry}} space are investing heavily in video content right now. The brands winning attention in Nigeria are not louder. They just tell better stories.

I run Studio10n. We produce brand films, event coverage, and commercial content for companies across Lagos. Our work has helped clients go from "nobody knows us" to "everyone's talking about us."

I looked at {{company}}'s online presence and I think there's a real opportunity. {{hook}}.

We offer a free consultation where I'll honestly tell you what's possible, what it costs, and whether we're even the right fit. No BS.

Worth a 10-minute call?

Oluwafemi
Studio10n | studio10n.com
`
  },

  // Template 3: The Case Study / Social Proof
  proof: {
    subject: "How we helped a Lagos brand get 10x more engagement",
    body: `Hi {{name}},

When Providus Bank needed to capture their end-of-year celebration, they didn't want a boring highlight reel. They wanted something their staff would actually share. We delivered a cinematic event film that got shared across their entire organization.

I'm Oluwafemi, Creative Director at Studio10n. We're a Lagos-based video production company that works with brands who are serious about standing out.

I noticed {{company}} and thought you might be interested. {{hook}}.

Whether your budget is 500k or 50M, we respect every naira. No padded invoices. No unnecessary extras. Just clear scope and honest pricing.

I'd love to have a quick chat about what video could do for {{company}}. Free consultation, no strings attached.

What does your schedule look like this week?

Oluwafemi
Studio10n | studio10n.com
`
  },

  // Template 4: Social Media Video Weakness Hook
  social: {
    subject: "Your {{company}} videos are losing to your own static posts",
    body: `Hi {{name}},

I was looking at {{company}}'s Instagram and noticed something worth flagging. {{hook}}.

That gap almost always comes down to one thing: production quality. Static posts can get away with a phone camera. Video can't.

I'm Oluwafemi, Creative Director at Studio10n. We produce brand and campaign video for Nigerian companies who are serious about what they put on IG and TikTok  -  the kind that stops people mid-scroll in the first 2 seconds instead of getting tapped past.

We've worked with Providus Bank and Lagos Food Fest. What they had in common before us: great products, forgettable video. That's fixable.

I'd love to show you what a proper campaign video looks like for {{company}}. No pitch deck. A 10-minute call and I'll give you honest feedback on what's possible and what it costs.

Worth a quick chat?

Oluwafemi
Studio10n | studio10n.com
`
  },

  // Template 5: "Lost & Overwhelmed"  -  for prospects who need video but don't know where to start
  lost: {
    subject: "What type of video actually works for {{industry}} brands",
    body: `Hi {{name}},

Most {{industry}} brands we talk to have the same problem. They know they need video, but they're not sure where to start or what will actually move the needle. So they delay. Or they commission the wrong thing.

Here's what we've seen work for companies like {{company}}: a 90-second explainer plus 3 social cuts. This gets you leads, builds trust, and gives your sales team something to send instead of a 12-slide deck. Most clients go from brief to final delivery in 3 weeks.

Want me to send you a breakdown of what we'd recommend for {{company}}?

Oluwafemi
Studio10n | studio10n.com
`
  },

  // Template 6: "Been Burned Before"  -  for prospects who tried video and got mediocre results
  burned: {
    subject: "Why your last video probably didn't perform",
    body: `Hi {{name}},

A lot of companies we speak to have already spent money on video. Some got decent content. Most didn't see results. That's because production quality is only 30% of the equation.

The other 70% is strategy: knowing what to say, to who, and where to place it. That's the gap most production companies ignore. We build video the same way direct-response copywriters write ads. Every second earns its place.

{{hook}}

If your last video didn't deliver, I'd like to show you what we'd do differently. 15 minutes?

Oluwafemi
Studio10n | studio10n.com
`
  },

  // Template 7: "Big Budget, Internal Resistance"  -  for corporate decision-makers who need to justify spend
  executive: {
    subject: "How to justify a video production budget to your CFO",
    body: `Hi {{name}},

Most marketing leads we talk to at companies like {{company}} already know video works. The challenge is convincing finance or the MD that it's worth the line item.

Here's what tends to work: anchor the cost against what you're already spending. If your sales team wastes 2 hours per pitch explaining your product, and you have 4 reps doing 10 pitches a month, that's 80 hours a month in salary cost. One good explainer video eliminates that permanently.

We can help you build that business case before you even commission anything.

Want a one-pager you can take into that conversation?

Oluwafemi
Studio10n | studio10n.com
`
  },

  // Follow-up template (sent 3-4 days after initial)
  followup: {
    subject: "Re: Quick question about {{company}}'s video content",
    body: `Hi {{name}},

Just bumping this up in case it got buried. I know inboxes in Lagos are brutal.

Quick recap. I run Studio10n (studio10n.com), and I think there's a real opportunity for {{company}} to stand out with the right video content.

Happy to jump on a quick call whenever works for you. Or if you prefer, you can WhatsApp us directly: https://wa.me/234XXXXXXXXXX

No pressure either way.

Oluwafemi
Studio10n
`
  }
};

module.exports = templates;
