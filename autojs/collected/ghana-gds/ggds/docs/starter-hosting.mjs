// The server settings that go with every website the starter makes, so a site passes ggds-check's "Address and
// server" and "Speed" checks on the hosting institutions actually have: Apache (.htaccess: most shared hosting and
// cPanel), nginx, and Netlify or Cloudflare Pages (_headers). Plus the DNS records for the email domain checks.
// Runs in the browser (the website builder) and in Node (the build), so no Node imports.

/** The security headers GGDS asks for. The policy works because the pages have no inline script or style. */
export const SECURITY_HEADERS = [
  ['Content-Security-Policy', "default-src 'self'; style-src 'self'; script-src 'self'; img-src 'self' data:; form-action 'self'; frame-ancestors 'none'; base-uri 'self'; object-src 'none'"],
  ['Strict-Transport-Security', 'max-age=31536000; includeSubDomains'],
  ['X-Content-Type-Options', 'nosniff'],
  ['X-Frame-Options', 'DENY'],
  ['Referrer-Policy', 'strict-origin-when-cross-origin'],
  ['Permissions-Policy', 'camera=(), microphone=(), geolocation=(), payment=(), usb=(), interest-cohort=()'],
];

/** The form-action in the policy must allow the server the forms send to, when it is another address. */
const headersFor = (formsOrigin) => SECURITY_HEADERS.map(([k, v]) => [k, formsOrigin && k === 'Content-Security-Policy' ? v.replace("form-action 'self'", `form-action 'self' ${formsOrigin}`) : v]);

/** The domain the email records are for: the website's address without www. */
const mailDomain = (host) => String(host ?? '').replace(/^www\./, '');

/** Files to add to the website, as { path: text }. host: the website's address; formsOrigin: where forms send, if not this site. */
export function hostingFiles({ host, formsOrigin = '' } = {}) {
  const headers = headersFor(formsOrigin);
  const domain = mailDomain(host);
  return {
    '.htaccess': `# Apache (most shared hosting and cPanel): security headers, HTTPS only, compression and caching.
# Upload this file with the website. It needs mod_headers, mod_rewrite, mod_deflate and mod_expires, which most
# hosts have. Check the result with: npx @ggds/check https://${host}

ServerSignature Off
Options -Indexes
ErrorDocument 404 /404.html
DirectoryIndex index.html

# Your institution's records and these settings are not web pages: refuse them if they were uploaded by mistake.
RedirectMatch 404 ^/(governance|hosting)(/|$)
RedirectMatch 404 ^/(README|HANDOVER)\.md$

<IfModule mod_rewrite.c>
  RewriteEngine On
  RewriteCond %{HTTPS} !=on
  RewriteCond %{HTTP:X-Forwarded-Proto} !=https
  RewriteRule ^ https://%{HTTP_HOST}%{REQUEST_URI} [L,R=301]
</IfModule>

<IfModule mod_headers.c>
${headers.map(([k, v]) => `  Header always set ${k} "${v}"`).join('\n')}
  Header unset X-Powered-By
</IfModule>

<IfModule mod_deflate.c>
  AddOutputFilterByType DEFLATE text/html text/css text/plain application/javascript text/javascript application/json image/svg+xml
</IfModule>

<IfModule mod_expires.c>
  ExpiresActive On
  ExpiresByType text/html "access plus 0 seconds"
  ExpiresByType text/css "access plus 7 days"
  ExpiresByType application/javascript "access plus 7 days"
  ExpiresByType text/javascript "access plus 7 days"
  ExpiresByType image/svg+xml "access plus 30 days"
  ExpiresByType image/png "access plus 30 days"
  ExpiresByType image/jpeg "access plus 30 days"
  ExpiresByType image/webp "access plus 30 days"
</IfModule>
`,
    '_headers': `# Netlify and Cloudflare Pages read this file: the security headers for every page, and caching.
# Both serve 404.html for a page that does not exist, and both use HTTPS.
/*
${headers.map(([k, v]) => `  ${k}: ${v}`).join('\n')}

/ggds/*
  Cache-Control: public, max-age=604800

/assets/*
  Cache-Control: public, max-age=604800
`,
    'hosting/nginx.conf': `# nginx: put this server block in your configuration, change root to the folder you uploaded the website to,
# and set the certificate paths. Then: sudo nginx -t && sudo systemctl reload nginx

server {
  listen 80;
  listen [::]:80;
  server_name ${host};
  return 301 https://$host$request_uri;
}

server {
  listen 443 ssl;
  listen [::]:443 ssl;
  http2 on;
  server_name ${host};
  root /var/www/${domain || 'website'};
  index index.html;
  server_tokens off;

  ssl_certificate     /etc/letsencrypt/live/${host}/fullchain.pem;
  ssl_certificate_key /etc/letsencrypt/live/${host}/privkey.pem;

${headers.map(([k, v]) => `  add_header ${k} "${v}" always;`).join('\n')}

  gzip on;
  gzip_types text/css application/javascript text/javascript application/json image/svg+xml text/plain;

  location ~* \\.(css|js|svg|png|jpe?g|webp|woff2)$ {
${headers.map(([k, v]) => `    add_header ${k} "${v}" always;`).join('\n')}
    add_header Cache-Control "public, max-age=604800" always;
  }

  error_page 404 /404.html;
  # Your institution's records and these settings are not web pages.
  location ~ ^/(governance|hosting)(/|$) { return 404; }
  location ~ ^/(README|HANDOVER)\.md$ { return 404; }
  location / { try_files $uri $uri.html $uri/ =404; }
}
`,
    'hosting/dns-records.txt': `DNS records for ${domain || 'your domain'}: they stop people forging email from your address, and say who may
issue your website's certificates. Ask whoever runs your domain (for .gov.gh, NITA) to add them. Change the SPF
record to the servers that really send your email first: the one below allows only the servers in your MX records.

Type   Name                   Value
TXT    ${domain || 'example.gov.gh'}${' '.repeat(Math.max(1, 23 - (domain || 'example.gov.gh').length))}v=spf1 mx -all
TXT    _dmarc.${domain || 'example.gov.gh'}${' '.repeat(Math.max(1, 16 - (domain || 'example.gov.gh').length))}v=DMARC1; p=quarantine; rua=mailto:dmarc@${domain || 'example.gov.gh'}
CAA    ${domain || 'example.gov.gh'}${' '.repeat(Math.max(1, 23 - (domain || 'example.gov.gh').length))}0 issue "letsencrypt.org"

If your certificate comes from another authority, put its name in the CAA record instead of letsencrypt.org.
Check them, with the website, with: npx @ggds/check https://${host}
`,
  };
}

/** The "Put it online" part of the starter's README: one route for each kind of hosting. */
export const hostingGuide = (host) => `## Put it online

The website is a folder of files: any web host can serve it. Pick the route that matches what you have. Each one
comes with the server settings already written, so the website passes the GGDS checks for security and speed.

**Shared hosting or cPanel** (most hosts in Ghana). Open the File Manager, go to \`public_html\`, and upload
everything in this folder, including \`.htaccess\` (it may be hidden: turn on "show hidden files"). Turn on the free
SSL certificate (often called AutoSSL or Let's Encrypt) in cPanel.

**Your own server with nginx.** Copy the folder to \`/var/www/\`, then use \`hosting/nginx.conf\`. A free certificate:
\`sudo certbot --nginx -d ${host}\`.

**Your own server with Apache.** Copy the folder to the website's document root. \`.htaccess\` holds the settings;
make sure \`AllowOverride All\` is set for that folder.

**Netlify or Cloudflare Pages** (free, no server to look after). Drag this folder onto
https://app.netlify.com/drop, or make a Cloudflare Pages project and upload it. \`_headers\` holds the settings.
Then connect your address (${host}) in the project's domain settings.

**Your address.** Ask whoever runs your domain (for .gov.gh, NITA) to point ${host} at your host, and to add the
records in \`hosting/dns-records.txt\`.

**Do not upload \`governance/\`.** It holds your institution's registers and forms: keep it with your records.

**Check it.** When it is live: \`npx @ggds/check https://${host}\`. It checks every page, the server settings and the
email records, and says how to fix anything that fails. Run it every week (Volume III B3.11): \`--evidence\` writes the
website review form.

## Keep it safe and working

What Volume III of the Government Digital Presence Governance Framework asks of whoever runs the website:

- **The domain and certificate stay the institution's** (B1.2, B1.7). Register ${host.replace(/^www\./, '')} in the
  institution's name, not a person's or a contractor's, and renew the HTTPS certificate before it runs out:
  \`npx @ggds/check\` warns 30 days before.
- **Administrators** (B2.1, F2). Each person has their own account, with two-step verification, and only the access
  they need. Remove access within 24 hours of someone leaving. Record everyone in
  \`governance/administrative-access-register.csv\` and review it every quarter.
- **Backups** (B1.8). Back up the website and its settings on a schedule, keep copies away from the server, and test a
  restore at least twice a year: \`governance/backup-restoration-test-record.md\`.
- **Security testing** (B2.9). A vulnerability scan and penetration test at least once a year, and after any big change:
  \`governance/security-testing-record.md\`.
- **Before a big change goes live** (B2.8): \`governance/deployment-approval-record.md\`.
- **Moving to new hosting** (B1.6): \`governance/migration-plan.md\`.
- **If something goes wrong** (F4): contain it, keep the evidence, and report a compromise or data breach to the Cyber
  Security Authority within 24 hours: \`governance/incident-escalation-form.md\`.
`;

/**
 * HANDOVER.md: one page for the IT team or web host who puts the website online, in their words. site: the
 * normalised settings (docs/starter-site.mjs).
 */
export const handover = (site) => `# Handover: the ${site.name} website

For the IT team or web host who puts this website online. It was made with the
[GGDS website builder](https://ghana-gds.github.io/ggds/builder.html), so it follows the Ghana Government Design System.

## What it is

A website of plain HTML, CSS and JavaScript files. There is no database and no code to run on the server: any web
server or static hosting can serve it. It runs under a strict Content Security Policy (no inline scripts or styles).

## Put it online

1. Copy every file in this folder to the web root for **${site.host}**, including the hidden \`.htaccess\`.
2. Serve it over HTTPS only.
3. The security headers, HTTPS redirect, compression and caching are already written for:
   - Apache and cPanel: \`.htaccess\` (needs mod_headers, mod_rewrite, mod_deflate and mod_expires);
   - Netlify and Cloudflare Pages: \`_headers\`;
   - nginx: \`hosting/nginx.conf\`, a server block to adapt.
4. Add the DNS records in \`hosting/dns-records.txt\`: they stop people forging email from the institution's domain.
   Addresses that end in .gov.gh are managed by the National Information Technology Agency (NITA).
5. ${site.forms ? `The forms send their answers to **${site.forms}**, with a hidden field \`form\` saying which form. That server must check every answer again, and reply with the next page.` : 'The forms do not send anything yet: they show the next page of the example. When the institution has a server to receive applications, complaints and messages, make the website again in the builder with its address ("For your developer: forms"), or change each form\'s \`action\`.'}
6. ${site.live ? 'Search engines may find it.' : 'Search engines are asked not to list it yet (\`noindex\` in each page). When the example words are rewritten, make the website again in the builder with "Ready to go live", or remove that line from each page.'}
7. Check it: \`npx @ggds/check https://${site.host}\`. It tests the page parts, accessibility, the security headers, the email
   records and speed, each against its clause in Volume III. Run it every week.
8. Do not upload \`governance/\`: it holds the institution's registers and forms (the Apache and nginx settings refuse
   it if it is uploaded by mistake). Give it to the institution's implementation coordinator.
9. Keep it safe: two-step verification for every administrator, backups with a restore test twice a year, a security
   test every year, and the certificate renewed before it runs out. The README's "Keep it safe and working" says how.

## Changing it later

The institution's settings and words are in \`ggds-site.json\`. Opening it in the builder makes the same website again,
changed, or with a newer GGDS. The README says how the files are organised.
`;
