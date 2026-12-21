'use strict';
const dns = require('dns').promises;
const net = require('net');
const http = require('http');
const https = require('https');
const { validateNotifyUrl, isPrivateHost } = require('./urlSafety');

async function resolvePublic(host, lookup = dns.lookup.bind(dns)) {
  host = host.replace(/^\[|\]$/g, '');
  const addresses = net.isIP(host) ? [{ address: host, family: net.isIP(host) }] : await lookup(host, { all: true, verbatim: true });
  if (!addresses.length || addresses.some(a => !net.isIP(a.address) || isPrivateHost(a.address))) throw new Error('Unsafe callback destination');
  return addresses;
}

async function post(url, payload, { lookup, request, timeoutMs = 12000, maxBytes = 65536 } = {}) {
  let timer;
  let req;
  let timedOut = false;
  const operation = async () => {
    const error = validateNotifyUrl(url);
    if (error) throw new Error(error);
    const parsed = new URL(url);
    const addresses = await resolvePublic(parsed.hostname, lookup);
    if (timedOut) throw new Error('Callback deadline exceeded');
    const data = JSON.stringify(payload);
    return new Promise((resolve, reject) => {
      const send = request || (parsed.protocol === 'https:' ? https.request : http.request);
      req = send({ protocol: parsed.protocol, hostname: parsed.hostname.replace(/^\[|\]$/g, ''),
        port: parsed.port || undefined, path: parsed.pathname + parsed.search, method: 'POST', agent: false,
        // Pin validated resolution, retaining the original hostname for TLS SNI/Host.
        lookup: (_host, options, cb) => options?.all ? cb(null, addresses) : cb(null, addresses[0].address, addresses[0].family),
        headers: { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(data) },
      }, res => {
        let bytes = 0;
        const chunks = [];
        res.on('data', chunk => {
          bytes += chunk.length;
          if (bytes > maxBytes) { res.destroy(); req.destroy(); reject(new Error('Callback response too large')); }
          else chunks.push(chunk);
        });
        res.on('end', () => resolve({ status: res.statusCode, body: Buffer.concat(chunks).toString('utf8') }));
        res.on('error', reject);
        res.on('aborted', () => reject(new Error('Callback response aborted')));
      });
      req.on('error', reject);
      req.end(data);
    });
  };
  try {
    return await Promise.race([operation(), new Promise((_, reject) => {
      timer = setTimeout(() => { timedOut = true; req?.destroy(); reject(new Error('Callback deadline exceeded')); }, timeoutMs);
    })]);
  } catch (err) { return { status: 0, body: err.message }; }
  finally { clearTimeout(timer); }
}
module.exports = { post, resolvePublic };
