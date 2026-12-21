'use strict';

/**
 * EZPayTechs Platform API Provider — Philippines
 *
 * Request envelope: { appId, sign, param }
 * Signature: SHA256withRSA over the raw JSON param string.
 * Callback envelope: { sign, param }, verified with EZPay platform public key.
 */

const crypto = require('crypto');

function trimBaseUrl(baseUrl) {
  return String(baseUrl || '').replace(/\/+$/, '');
}

function normalizePrivateKey(privateKey) {
  const raw = String(privateKey || '').trim();
  if (!raw) return '';
  if (raw.includes('BEGIN')) return raw.replace(/\\n/g, '\n');
  return `-----BEGIN PRIVATE KEY-----
REDACTED
-----END PRIVATE KEY-----`;
}

function normalizePublicKey(publicKey) {
  const raw = String(publicKey || '').trim();
  if (!raw) return '';
  if (raw.includes('BEGIN')) return raw.replace(/\\n/g, '\n');
  return `-----BEGIN PUBLIC KEY-----\n${raw.match(/.{1,64}/g).join('\n')}\n-----END PUBLIC KEY-----`;
}

function signParam(paramString, privateKey) {
  const signer = crypto.createSign('RSA-SHA256');
  signer.update(paramString, 'utf8');
  signer.end();
  return signer.sign(normalizePrivateKey(privateKey), 'base64');
}

function verifyParam(paramString, signature, publicKey) {
  if (!paramString || !signature || !publicKey) return false;
  const verifier = crypto.createVerify('RSA-SHA256');
  verifier.update(paramString, 'utf8');
  verifier.end();
  return verifier.verify(normalizePublicKey(publicKey), String(signature), 'base64');
}

function buildEnvelope(creds, params) {
  const param = JSON.stringify(params);
  return {
    appId: creds.appId,
    sign: signParam(param, creds.privateKey),
    param,
  };
}

async function request(creds, path, params) {
  const url = trimBaseUrl(creds.baseUrl) + path;
  const resp = await fetch(url, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(buildEnvelope(creds, params)),
  });
  const text = await resp.text();
  let json;
  try { json = JSON.parse(text); } catch { json = { _raw: text }; }

  if (!resp.ok) {
    const err = new Error(`EZPay HTTP ${resp.status} on ${path}: ${text.slice(0, 200)}`);
    err.status = resp.status;
    err.body = json;
    throw err;
  }
  if (Number(json.code) !== 10000) {
    const err = new Error(`EZPay error ${json.code}: ${json.message || 'unknown'}`);
    err.ezpayCode = json.code;
    err.body = json;
    throw err;
  }
  return json.data || {};
}

function cents(amount) {
  return Math.round(Number(amount || 0) * 100);
}

function normalizeTransfer(method, bankCode) {
  const raw = String(bankCode || method || 'GCASH').trim().toUpperCase();
  const walletMap = { GCASH: true, MAYA: true, PAYMAYA: true, GRABPAY: true, OMNIPAY: true, COINS: true, SHOPEE: true };
  const transferCode = raw === 'MAYA' ? 'PAYMAYA' : raw;
  return { payMethodCode: walletMap[transferCode] ? 'EWALLET' : 'BANK', transferCode };
}

function normalizePayChannel(method, creds) {
  const m = String(method || 'GCASH').trim().toUpperCase();
  return creds.channels?.[m] || creds.channels?.QRPH || creds.channelCode || 'PH_GCASH_URL';
}

async function createPayout(creds, order) {
  const transfer = normalizeTransfer(order.paymentMethod, order.beneficiaryBankCode || order.beneficiaryBank);
  return request(creds, '/open-api/philippines/disbursement/transfer', {
    timestamp: Date.now(),
    mchOrderId: String(order.merchantOrderNo || order.orderId),
    idempotencyId: String(order.idempotencyId || order.merchantOrderNo || order.orderId),
    amount: cents(order.amount),
    accountNo: String(order.beneficiaryAccount || order.account),
    accountName: String(order.beneficiaryName || order.name || order.beneficiaryAccount || order.account),
    payMethodCode: transfer.payMethodCode,
    transferCode: transfer.transferCode,
    remark: order.remark || undefined,
  });
}

async function queryPayout(creds, merchantOrderNo) {
  return request(creds, '/open-api/philippines/disbursement/check', {
    mchOrderId: String(merchantOrderNo),
    timestamp: Date.now(),
  });
}

async function createDeposit(creds, order) {
  return request(creds, '/open-api/philippines/payment/generate', {
    timestamp: Date.now(),
    mchOrderId: String(order.merchantOrderNo || order.orderId),
    amount: cents(order.amount),
    customerName: order.customerName || order.payerName || 'PayGPO User',
    channelCode: normalizePayChannel(order.paymentMethod, creds),
    notifyUrl: order.callbackUrl || creds.depositCallbackUrl,
    redirectUrl: order.returnUrl || creds.returnUrl || order.callbackUrl || creds.depositCallbackUrl,
    email: order.email || creds.defaultEmail || 'user@example.com',
    mobile: order.mobile || order.payerMobile || creds.defaultMobile || '09123456789',
    remark: order.remark || undefined,
  });
}

async function queryDeposit(creds, merchantOrderNo) {
  return request(creds, '/open-api/philippines/payment/check', {
    mchOrderId: String(merchantOrderNo),
    timestamp: Date.now(),
  });
}

async function getBalance(creds, countryCode = 'PH') {
  return request(creds, '/open-api/account/balance', {
    countryCode: countryCode || creds.countryCode || 'PH',
    timestamp: Date.now(),
  });
}

function parseCallback(body, publicKey) {
  const paramString = String(body?.param || '');
  const signature = String(body?.sign || '');
  if (!verifyParam(paramString, signature, publicKey)) return null;
  try { return JSON.parse(paramString); } catch { return null; }
}

function mapStatus(status) {
  const s = String(status || '').trim().toUpperCase();
  if (s === 'COMPLETED') return 'success';
  if (s === 'FAILED') return 'failed';
  return null;
}

module.exports = {
  buildEnvelope,
  signParam,
  verifyParam,
  parseCallback,
  getBalance,
  createDeposit,
  queryDeposit,
  createPayout,
  queryPayout,
  mapDepositStatus: mapStatus,
  mapPayoutStatus: mapStatus,
};
