'use strict';

/**
 * Resolves the bound IP proxy for a GPO protocol account.
 * Returns a proxy config object or null if no proxy is bound / not found.
 * Proxy passwords are decrypted from the vault — never log them.
 */

const pool  = require('../config/db');
const vault = require('../services/gateway/credentialVault.service');
const proxyHealth = require('../services/proxyHealth.service');
const { withDeadlockRetry } = require('./dbRetry');
const { ensureIpdeepPool } = require('../services/ipdeepProxy.service');
const { ensureB2proxyPool } = require('../services/b2proxyProxy.service');

const POOL_REFILL = {
  ipdeep:  { label: 'IPDeep',  run: (opts) => ensureIpdeepPool(opts) },
  b2proxy: { label: 'B2Proxy', run: (opts) => ensureB2proxyPool(opts) },
};

// The non-primary vendor is kept purely as a backstop: everything runs on the
// primary vendor until it looks broken, then we borrow the other one for a
// while. "Broken" means consecutive real connection failures — not a config
// error, not one unlucky proxy.
const VENDOR_FAIL_THRESHOLD = Number(process.env.PROXY_VENDOR_FAIL_THRESHOLD || 3);
const VENDOR_DEGRADE_MS = Number(process.env.PROXY_VENDOR_DEGRADE_MS || 15 * 60 * 1000);
const vendorState = new Map(); // provider -> { fails, degradedUntil }

function noteVendorFailure(provider) {
  if (!provider || !POOL_REFILL[provider]) return;
  const s = vendorState.get(provider) || { fails: 0, degradedUntil: 0 };
  s.fails += 1;
  if (s.fails >= VENDOR_FAIL_THRESHOLD) {
    s.fails = 0;
    s.degradedUntil = Date.now() + VENDOR_DEGRADE_MS;
    console.warn(`[proxyResolver] ${provider} failed ${VENDOR_FAIL_THRESHOLD}x in a row — falling back to the other vendor for ${Math.round(VENDOR_DEGRADE_MS / 60000)}min`);
  }
  vendorState.set(provider, s);
}

function noteVendorSuccess(provider) {
  if (!provider) return;
  const s = vendorState.get(provider);
  if (s?.fails) { s.fails = 0; vendorState.set(provider, s); }
}

function isVendorDegraded(provider) {
  return (vendorState.get(provider)?.degradedUntil || 0) > Date.now();
}

/**
 * Borrow an idle proxy from another vendor for one call, WITHOUT rebinding.
 *
 * The backstop vendor's rows sit unbound and unused until its counterpart is
 * declared down; then accounts exit through one while their own binding stays
 * exactly where it is, so recovery needs no repair pass — the degrade window
 * lapses and every account is back on its own proxy.
 *
 * The pool is shared but never simultaneously: a borrower takes a short
 * exclusive lease, so two accounts can't surface from one address at the same
 * moment — the correlation a risk engine looks for. Leases expire on their own,
 * so nothing has to be released explicitly when a task dies mid-flight.
 *
 * Capacity is therefore about CONCURRENCY, not account count: N standby rows
 * carry N accounts running tasks at the same instant, not N accounts total.
 */
async function pickStandbyProxy(degradedProvider, accountId) {
  const leaseSec = Math.round(Number(process.env.PROXY_STANDBY_LEASE_MS || 10 * 60 * 1000) / 1000);
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    // Free = never leased, lease expired, or already ours. Ours sorts first, so
    // an account that borrows twice during one outage lands on the same exit
    // instead of surfacing from a new address each task.
    const [[row]] = await conn.execute(
      `SELECT p.id
         FROM ip_proxies p
        WHERE p.status='active'
          AND COALESCE(p.provider,'manual') <> ?
          AND NOT EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id)
          AND (p.lease_account_id IS NULL OR p.lease_account_id=? OR p.lease_until IS NULL OR p.lease_until < NOW())
        ORDER BY (p.lease_account_id = ?) DESC, p.id ASC
        LIMIT 1 FOR UPDATE`,
      [degradedProvider, accountId, accountId]
    );
    if (!row) { await conn.commit(); return null; }

    await conn.execute(
      `UPDATE ip_proxies SET lease_account_id=?, lease_until=DATE_ADD(NOW(), INTERVAL ? SECOND) WHERE id=?`,
      [accountId, leaseSec, row.id]
    );
    await conn.commit();
    return resolveProxy(row.id);
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
}

// Which vendor new pool rows are created from. The other one stays as a
// fallback, so a misconfigured primary still refills the pool.
// Default b2proxy: its sticky exit IP holds far better than ipdeep's (whose
// residential nodes drop early), so it churns less under our hold model.
// ipdeep is the backstop. Overridable via system_settings.proxy_auto_provider.
async function readAutoProvider() {
  try {
    const [[row]] = await pool.execute(
      `SELECT setting_value FROM system_settings WHERE setting_key='proxy_auto_provider' LIMIT 1`
    );
    const v = String(row?.setting_value || '').trim().toLowerCase();
    if (POOL_REFILL[v]) return v;
  } catch { /* settings unavailable — fall through to the default */ }
  return 'b2proxy';
}

async function ensureDynamicProxyPool(opts) {
  const primary = await readAutoProvider();
  const order = [primary, ...Object.keys(POOL_REFILL).filter(k => k !== primary)];
  for (const key of order) {
    try {
      return await POOL_REFILL[key].run(opts);
    } catch (err) {
      console.warn(`[proxyResolver] ${POOL_REFILL[key].label} pool refill skipped: ${err.message}`);
    }
  }
  return null;
}

/**
 * Resolve proxy by ip_proxies.id.
 * Returns { url, type, host, port } or null.
 * `url` is ready for use as ProxyAgent/SocksProxyAgent constructor argument.
 */
async function resolveProxy(proxyId) {
  if (!proxyId) return null;

  const [[row]] = await pool.execute(
    `SELECT host, port, proxy_type, username,
            password_enc, password_iv, password_tag, last_check_ok
     FROM ip_proxies WHERE id=? AND status='active' LIMIT 1`,
    [proxyId]
  );
  if (!row) return null;

  let password = null;
  if (row.password_enc) {
    try {
      password = vault.decrypt(row.password_enc, row.password_iv, row.password_tag)?.password;
    } catch { /* vault error — proceed without password */ }
  }

  const scheme = row.proxy_type === 'socks5' ? 'socks5' : 'http';
  let auth = '';
  if (row.username && password) {
    auth = `${encodeURIComponent(row.username)}:${encodeURIComponent(password)}@`;
  } else if (row.username) {
    auth = `${encodeURIComponent(row.username)}@`;
  }

  return {
    url:    `${scheme}://${auth}${row.host}:${row.port}`,
    type:   row.proxy_type,
    host:   row.host,
    port:   row.port,
    online: row.last_check_ok,
  };
}

/**
 * Look up the proxy bound to a GPO protocol account by mobile number.
 * Returns proxy config or null if none is bound.
 */
async function resolveProxyForMobile(mobileNo) {
  if (!mobileNo) return null;

  const [[account]] = await pool.execute(
    // 放行 active + suspended,只挡 inactive:suspended 视为「临时不通、仍要用」——
    // 仍需解析代理并按粘性动态代理轮换出口 IP;若多行同号,优先取 active 那行。
    `SELECT a.id, a.proxy_id, a.gpo_session_at,
            COALESCE(p.provider,'manual') AS proxy_provider
       FROM gpo_protocol_accounts a
       LEFT JOIN ip_proxies p ON p.id=a.proxy_id
      WHERE a.mobile_no=? AND a.status <> 'inactive'
      ORDER BY (a.status='active') DESC
      LIMIT 1`,
    [mobileNo]
  );
  if (!account) return null;

  // Whole-vendor outage: borrow an idle proxy from the backstop vendor for this
  // call only. The binding is left untouched, so once the degrade window lapses
  // the account is back on its own proxy with nothing to undo.
  if (account.proxy_id && isVendorDegraded(account.proxy_provider)) {
    const standby = await pickStandbyProxy(account.proxy_provider, account.id).catch(() => null);
    if (standby) {
      console.warn(`[proxyResolver] account#${account.id} — ${account.proxy_provider} is degraded; borrowing standby ${standby.host}:${standby.port} (binding unchanged)`);
      return standby;
    }
    console.warn(`[proxyResolver] account#${account.id} — ${account.proxy_provider} is degraded but no standby proxy is free; staying on its own`);
  }

  // Checkout/lease model: a proxy is put on only at login (ensureSession →
  // checkoutProxyForLogin) and taken off at logout/idle/off-shift. So here we
  // just return whatever the account currently holds — its leased proxy if
  // logged in, or null if it holds none (login will check one out). We do NOT
  // rotate or assign on a plain resolve; that would churn IPs and defeat the
  // "same IP while active" guarantee.
  return resolveProxy(account.proxy_id || null);
}

// A dynamic (sticky-rotating) proxy row carries its session token in the
// username. In the checkout model we never rotate a leased row's session in
// place (that would destroy the exit IP its owner may reclaim); we only use this
// to label a row as dynamic vs static.
function isDynamicProxyUsername(username) {
  return /-(sessid|session)-/.test(username || '');
}

// ── Checkout / lease model ────────────────────────────────────────────────────
//
// A protocol account does not permanently own a proxy. It CHECKS OUT a free pool
// proxy at login ("puts on the uniform"), holds it while active (sliding lease),
// and RELEASES it back to the pool when logged out / idle past the hold window /
// off-shift / its IP goes bad. Checkout guarantees the exit IP is not shared with
// another online account and — via the ownership ledger — is not one another
// account has recently used, so the IP↔account relationship GPO can observe stays
// one-to-one over time.

// Idle hold window. Refreshed on every checkout/reuse, so an active account keeps
// its (stable) exit IP indefinitely; only an account that stops using it for this
// long has its lease lapse and the proxy reclaimed.
const HOLD_MS = Number(process.env.PROXY_LEASE_TTL_MS || 3 * 60 * 60 * 1000);
// Ownership TTL: an exit IP stays reserved for its last account until this many
// days pass with no use, then returns to the common pool. Sliding — each use
// resets it, so an actively-used IP is effectively pinned to its account.
const IP_OWNER_TTL_DAYS = Number(process.env.PROXY_IP_OWNER_TTL_DAYS || 14);

// GPO is a Philippine platform: only ever log an account in through a Philippine
// exit IP — a foreign exit is a prime risk-control / ban trigger. Enforced at
// checkout as a hard gate (fail closed if we can't confirm PH). Off only via env.
const REQUIRE_PH = process.env.PROXY_REQUIRE_PH !== 'false';
const ALLOWED_COUNTRIES = new Set(
  String(process.env.PROXY_ALLOWED_COUNTRIES || 'PH')
    .split(',').map(s => s.trim().toUpperCase()).filter(Boolean)
);
// Allowed when the gate is off, or the country is known and whitelisted. A null/
// unknown country is NOT allowed under the gate (we won't log in on an exit whose
// country we can't confirm).
function isAllowedCountry(cc) {
  if (!REQUIRE_PH) return true;
  return !!cc && ALLOWED_COUNTRIES.has(String(cc).toUpperCase());
}

// Atomically claim `exitIp` for `accountId`. Returns true if the account now owns
// it — because it was unowned, already ours, or the previous owner's reservation
// had expired — false if a DIFFERENT account holds it within the TTL. The SELECT …
// FOR UPDATE on the primary-key row serializes concurrent claimants, so two logins
// probing the same fresh IP at the same instant cannot both win it (the loser
// backs off and tries another proxy). Expiry is computed in SQL to avoid client
// timezone drift.
async function claimIpOwner(exitIp, accountId) {
  if (!exitIp) return true;
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[o]] = await conn.execute(
      `SELECT account_id,
              (last_used_at < DATE_SUB(NOW(), INTERVAL ? DAY)) AS expired
         FROM proxy_exit_ip_owners WHERE exit_ip=? FOR UPDATE`,
      [IP_OWNER_TTL_DAYS, exitIp]
    );
    if (!o) {
      await conn.execute(
        `INSERT INTO proxy_exit_ip_owners (exit_ip, account_id, last_used_at) VALUES (?,?,NOW())`,
        [exitIp, accountId]
      );
      await conn.commit();
      return true;
    }
    if (String(o.account_id) === String(accountId) || o.expired) {
      await conn.execute(
        `UPDATE proxy_exit_ip_owners SET account_id=?, last_used_at=NOW() WHERE exit_ip=?`,
        [accountId, exitIp]
      );
      await conn.commit();
      return true;
    }
    await conn.commit();
    return false; // owned by another account within the TTL
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    // Duplicate-key/deadlock from a concurrent claimant → treat as lost; the
    // caller will try a different proxy account.
    return false;
  } finally {
    conn.release();
  }
}

// Force-refresh ownership of an IP the account already holds (reuse path): it
// holds the proxy row exclusively, so the IP is definitively its own.
async function recordIpOwner(exitIp, accountId) {
  if (!exitIp) return;
  await pool.execute(
    `INSERT INTO proxy_exit_ip_owners (exit_ip, account_id, last_used_at)
       VALUES (?,?,NOW())
     ON DUPLICATE KEY UPDATE account_id=VALUES(account_id), last_used_at=NOW()`,
    [exitIp, accountId]
  );
}

// Return the account's proxy to the pool: unbind, clear its lease, drop the exit
// IP snapshot. Idempotent — safe to call when nothing is held.
async function releaseProxy(accountId) {
  return withDeadlockRetry(`releaseProxy#${accountId}`, async () => {
    const conn = await pool.getConnection();
    try {
      await conn.beginTransaction();
      const [[a]] = await conn.execute(
        `SELECT proxy_id FROM gpo_protocol_accounts WHERE id=? FOR UPDATE`, [accountId]
      );
      const pid = a?.proxy_id || null;
      await conn.execute(
        `UPDATE gpo_protocol_accounts SET proxy_id=NULL, gpo_session_ip=NULL, updated_at=NOW() WHERE id=?`,
        [accountId]
      );
      if (pid) {
        await conn.execute(
          `UPDATE ip_proxies SET lease_account_id=NULL, lease_until=NULL WHERE id=?`, [pid]
        );
      }
      await conn.commit();
      return pid;
    } catch (err) {
      try { await conn.rollback(); } catch (_) {}
      throw err;
    } finally {
      conn.release();
    }
  });
}

// Atomically lease one free pool proxy to the account (FOR UPDATE, like the
// standby lease), preferring an IP the account already owns, then same vendor.
// "Free" = not owned by any account, lease expired/none, and not reserved for a
// different account within the ownership TTL (best-effort on the stored exit_ip;
// the live IP is re-checked after the probe). Returns { id, username, isDynamic }.
async function leaseFreeProxy(accountId, holdSec, primary, excludeIds = null) {
  const exclude = excludeIds && excludeIds.size ? [...excludeIds] : [];
  const excludeSql = exclude.length ? `AND p.id NOT IN (${exclude.map(() => '?').join(',')})` : '';
  // Never lease a row whose stored exit country is a known non-PH — the live probe
  // in checkout is the authoritative gate, but skipping proven-foreign rows here
  // avoids leasing→probing→rejecting them every round. NULL (never probed) stays
  // eligible and is vetted live.
  const phVals = REQUIRE_PH ? [...ALLOWED_COUNTRIES] : [];
  const phSql = phVals.length ? `AND (p.geo_country IS NULL OR p.geo_country IN (${phVals.map(() => '?').join(',')}))` : '';
  return withDeadlockRetry(`leaseFreeProxy#${accountId}`, async () => {
  const conn = await pool.getConnection();
  try {
    await conn.beginTransaction();
    const [[row]] = await conn.execute(
      `SELECT p.id, p.username
         FROM ip_proxies p
         LEFT JOIN proxy_exit_ip_owners o ON o.exit_ip = p.exit_ip
        WHERE p.status='active'
          ${excludeSql}
          ${phSql}
          AND NOT EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id=p.id)
          AND (p.lease_account_id IS NULL OR p.lease_until IS NULL OR p.lease_until < NOW() OR p.lease_account_id=?)
          AND (o.account_id IS NULL OR o.account_id=? OR o.last_used_at < DATE_SUB(NOW(), INTERVAL ? DAY))
        ORDER BY
          (o.account_id=?) DESC,               -- 1) give the account back its own historical IP
          (COALESCE(p.provider,'manual')=?) DESC, -- 2) prefer the primary vendor
          p.last_checked_at ASC,               -- 3) least-recently-used first (NULLs = never used sort first),
          p.id ASC                             --    so the pool wears evenly and a just-released IP gets a cooldown
        LIMIT 1 FOR UPDATE`,
      [...exclude, ...phVals, accountId, accountId, IP_OWNER_TTL_DAYS, accountId, primary]
    );
    if (!row) { await conn.commit(); return null; }
    await conn.execute(
      `UPDATE ip_proxies SET lease_account_id=?, lease_until=DATE_ADD(NOW(), INTERVAL ? SECOND) WHERE id=?`,
      [accountId, holdSec, row.id]
    );
    await conn.execute(
      `UPDATE gpo_protocol_accounts SET proxy_id=?, updated_at=NOW() WHERE id=?`,
      [row.id, accountId]
    );
    await conn.commit();
    return { id: row.id, username: row.username, isDynamic: isDynamicProxyUsername(row.username) };
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    throw err;
  } finally {
    conn.release();
  }
  });
}

// Per-account checkout serialization (in-process). Two concurrent logins for one
// account must not each lease a different proxy: without this, one binding
// clobbers the other and leaves an orphaned lease that no account points at (the
// sweep can't reclaim it until the 3h lease lapses). Serialized, the second caller
// takes the reuse path and lands on the same proxy the first checked out. This
// module already relies on in-process state (vendorState), so single-process is
// the existing assumption; a clustered deployment would need a DB advisory lock.
const _checkoutChain = new Map();
async function withAccountCheckoutLock(accountId, fn) {
  const prev = _checkoutChain.get(accountId) || Promise.resolve();
  let release;
  const mine = new Promise((res) => { release = res; });
  const tail = prev.then(() => mine);
  _checkoutChain.set(accountId, tail);
  try { await prev; } catch (_) { /* prior holder errored — still our turn */ }
  try {
    return await fn();
  } finally {
    release();
    // Drop the map entry if nobody chained after us, to bound growth.
    if (_checkoutChain.get(accountId) === tail) _checkoutChain.delete(accountId);
  }
}

/**
 * Check out a proxy for a login. Reuses the account's currently-held proxy while
 * its lease is valid (stable IP across token refreshes, and — sliding lease —
 * indefinitely while active); otherwise leases a free proxy whose live exit IP is
 * not shared with an online account and not owned by another account within the
 * TTL. On a conflict it does NOT rotate the leased row (that would destroy the
 * exit IP its rightful owner may reclaim) — it returns that row to the pool and
 * tries a DIFFERENT proxy account, until it finds a clean one. Returns { proxy,
 * exit_ip } (exit_ip is what the caller records as gpo_session_ip), or null if no
 * un-correlated proxy is available (caller must not log in proxy-less).
 *
 * Serialized per account so concurrent logins converge on one proxy.
 */
function checkoutProxyForLogin(accountId, opts = {}) {
  return withAccountCheckoutLock(accountId, () => _checkoutProxyForLogin(accountId, opts));
}

async function _checkoutProxyForLogin(accountId, { maxAttempts = 6, avoidProxyId = null, avoidExitIp = null } = {}) {
  const holdSec = Math.round(HOLD_MS / 1000);

  // 1) Reuse the held proxy while its lease is valid — unless we were told to
  //    avoid it (a failover away from a bad IP). Refresh the hold window in ONE
  //    atomic guarded UPDATE: if the sweep (or a release) pulled the proxy in the
  //    meantime, affectedRows=0 and we fall through to a fresh checkout rather
  //    than resurrecting a lease on a row no account owns.
  if (!avoidProxyId) {
    const [upd] = await pool.execute(
      `UPDATE ip_proxies p
         JOIN gpo_protocol_accounts a ON a.proxy_id = p.id
          SET p.lease_until = DATE_ADD(NOW(), INTERVAL ? SECOND)
        WHERE a.id=? AND p.status='active'
          AND p.lease_account_id=a.id AND p.lease_until IS NOT NULL AND p.lease_until > NOW()`,
      [holdSec, accountId]
    ).catch(() => [{ affectedRows: 0 }]); // deadlock/error → treat as miss, fresh checkout
    if (upd.affectedRows > 0) {
      const [[held]] = await pool.execute(
        `SELECT p.id, p.exit_ip FROM gpo_protocol_accounts a JOIN ip_proxies p ON p.id=a.proxy_id WHERE a.id=? LIMIT 1`,
        [accountId]
      );
      if (held?.id) {
        if (held.exit_ip) await recordIpOwner(held.exit_ip, accountId).catch(() => {});
        return { proxy: await resolveProxy(held.id), exit_ip: held.exit_ip || null };
      }
    }
  }

  // 2) Fresh checkout — clear any stale (expired) binding, then lease and vet.
  await releaseProxy(accountId).catch(() => {});
  await ensureDynamicProxyPool();
  const primary = await readAutoProvider();
  const taken = await loggedInExitIps(accountId);
  if (avoidExitIp) taken.add(avoidExitIp); // never re-pick the IP we're failing away from
  const tried = new Set(avoidProxyId ? [avoidProxyId] : []);
  let refilled = false;

  for (let attempt = 1; attempt <= maxAttempts; attempt += 1) {
    let leased = await leaseFreeProxy(accountId, holdSec, primary, tried);
    if (!leased && !refilled) {
      // Ran out of untried free rows — make more, once.
      await ensureDynamicProxyPool({ minAvailable: 1, createCount: 20 });
      refilled = true;
      leased = await leaseFreeProxy(accountId, holdSec, primary, tried);
    }
    if (!leased) {
      console.error(`[proxyResolver] account#${accountId} — pool exhausted, no free proxy to check out`);
      return null;
    }
    tried.add(leased.id);

    const checked = await proxyHealth.checkProxyById(pool, leased.id).catch(() => null);
    const exitIp = checked?.result?.exit_ip || null;
    const country = checked?.result?.country || null;
    const probeOk = !!checked?.result?.ok;
    if (probeOk) noteVendorSuccess(primary); else noteVendorFailure(primary);

    let conflict =
        !exitIp                    ? 'unreadable'
      : !isAllowedCountry(country) ? 'non-ph'          // foreign exit → never log in through it
      : taken.has(exitIp)          ? 'online-duplicate'
      : null;

    // Ownership is the arbiter: an atomic claim both rejects an IP owned by
    // another account and resolves the concurrent-login race (only one of two
    // simultaneous claimants on the same fresh IP wins).
    if (!conflict && probeOk) {
      const won = await claimIpOwner(exitIp, accountId).catch(() => false);
      if (won) {
        return { proxy: await resolveProxy(leased.id), exit_ip: exitIp };
      }
      conflict = 'owned-by-other';
    }

    // Contested = correlated with another account (dup/owned) OR a foreign exit.
    // All three must fail closed: we never knowingly log in on such a proxy.
    const contested = conflict === 'online-duplicate' || conflict === 'owned-by-other' || conflict === 'non-ph';

    if (attempt >= maxAttempts) {
      if (contested) {
        // Fail closed: never knowingly log an account in on an IP another account
        // uses/owns, or on a non-PH exit. Refuse; the caller surfaces a login
        // failure and never falls back to a proxy-less direct connection. A repeat
        // alert means the clean PH pool is too small.
        console.error(`[proxyResolver] account#${accountId} — ALERT: no clean PH exit IP after ${maxAttempts} tries (last=${exitIp || 'n/a'}, country=${country || 'n/a'}, reason=${conflict}); refusing checkout`);
        await releaseProxy(accountId).catch(() => {});
        return null;
      }
      // Only unreadable / probe-fail — not proven contested. Fall back to the
      // proxy's last-known exit IP (sticky exits rarely move) so this account
      // still contributes a dedup snapshot instead of a blind spot. But under the
      // PH gate we may only proceed if that last-known exit is itself PH — an
      // unconfirmable country fails closed rather than risk a foreign login.
      const [[r]] = await pool.execute(`SELECT exit_ip, geo_country FROM ip_proxies WHERE id=? LIMIT 1`, [leased.id]).catch(() => [[]]);
      const fallbackIp = r?.exit_ip || null;
      if (REQUIRE_PH && !isAllowedCountry(r?.geo_country)) {
        console.error(`[proxyResolver] account#${accountId} — ALERT: exit IP unreadable and last-known country=${r?.geo_country || 'n/a'} not confirmed PH after ${maxAttempts} tries; refusing checkout`);
        await releaseProxy(accountId).catch(() => {});
        return null;
      }
      if (fallbackIp && !taken.has(fallbackIp)) {
        await claimIpOwner(fallbackIp, accountId).catch(() => {});
      }
      console.warn(`[proxyResolver] account#${accountId} — exit IP unverified after ${maxAttempts} tries; proceeding via PH proxy with last-known IP ${fallbackIp || 'n/a'}`);
      return { proxy: await resolveProxy(leased.id), exit_ip: fallbackIp };
    }

    // Return this row to the pool (its IP stays intact for its rightful owner)
    // and try a different proxy account next round.
    await releaseProxy(accountId).catch(() => {});
  }
  return null; // defensive: only reachable if maxAttempts < 1
}

// Under the checkout/lease model a "failover" means the account's current exit IP
// is bad (blocked / disconnected): release it and check out a fresh, unshared one.
// Signature kept for existing callers; returns the new proxy config (or null).
async function failoverProxyForAccount(accountId, { reason = 'precautionary' } = {}) {
  // Capture the IP we're abandoning so checkout won't hand it straight back.
  const [[cur]] = await pool.execute(
    `SELECT p.id, p.exit_ip
       FROM gpo_protocol_accounts a JOIN ip_proxies p ON p.id=a.proxy_id
      WHERE a.id=? LIMIT 1`,
    [accountId]
  ).catch(() => [[]]);
  const avoidProxyId = cur?.id || null;
  const avoidExitIp  = cur?.exit_ip || null;

  // The old IP is blocked/dead — drop its ownership so affinity doesn't pull the
  // account back onto it next login (it returns to the common pool). The bad
  // proxy itself is released inside checkout's (locked) fresh path, which
  // avoidProxyId forces by skipping the reuse branch.
  if (avoidExitIp) {
    await pool.execute(`DELETE FROM proxy_exit_ip_owners WHERE exit_ip=? AND account_id=?`, [avoidExitIp, accountId]).catch(() => {});
  }
  const co = await checkoutProxyForLogin(accountId, { avoidProxyId, avoidExitIp }).catch((err) => {
    console.error(`[proxyResolver] account#${accountId} failover checkout failed: ${err.message}`);
    return null;
  });
  // If the account is mid-session (already online), keep its exit-IP snapshot
  // accurate so other accounts still dedup against its new IP.
  if (co?.exit_ip) {
    await pool.execute(
      `UPDATE gpo_protocol_accounts SET gpo_session_ip=? WHERE id=? AND gpo_session_at IS NOT NULL`,
      [co.exit_ip, accountId]
    ).catch(() => {});
  }
  void reason;
  return co?.proxy || null;
}

async function currentProxyIdForAccount(accountId) {
  const [[row]] = await pool.execute(
    `SELECT proxy_id FROM gpo_protocol_accounts WHERE id=? LIMIT 1`, [accountId]
  );
  return row?.proxy_id || null;
}

// Exit IPs that logged-in accounts are currently exiting from. Gated on
// gpo_session_at IS NOT NULL, so a stale gpo_session_ip left on a logged-out
// account never counts as taken. The account being logged in is excluded.
async function loggedInExitIps(excludeAccountId) {
  const [rows] = await pool.execute(
    `SELECT gpo_session_ip FROM gpo_protocol_accounts
      WHERE gpo_session_at IS NOT NULL
        AND gpo_session_ip IS NOT NULL
        AND id <> ?`,
    [excludeAccountId]
  );
  return new Set(rows.map(r => r.gpo_session_ip));
}

// Probe an account's current proxy and return its live exit IP (or null).
// Also refreshes ip_proxies.exit_ip as a side effect.
async function probeAccountExitIp(accountId) {
  const proxyId = await currentProxyIdForAccount(accountId);
  if (!proxyId) return null;
  const checked = await proxyHealth.checkProxyById(pool, proxyId).catch(() => null);
  if (checked?.result?.exit_ip) return checked.result.exit_ip;
  // Live probe failed — fall back to the row's last-known exit IP (sticky exits
  // rarely move) so the session still records a dedup snapshot.
  const [[r]] = await pool.execute(`SELECT exit_ip FROM ip_proxies WHERE id=? LIMIT 1`, [proxyId]).catch(() => [[]]);
  return r?.exit_ip || null;
}

module.exports = {
  resolveProxy,
  resolveProxyForMobile,
  failoverProxyForAccount,
  ensureDynamicProxyPool,
  checkoutProxyForLogin,
  releaseProxy,
  probeAccountExitIp,
};
