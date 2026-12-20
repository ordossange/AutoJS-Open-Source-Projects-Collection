/**
 * client.js — x402 buyer agent for API Paywall.
 * Handles full flow: hit /protected/:id → get 402 → sign + pay → receive data.
 */
import dotenv from "dotenv";
import { wrapFetchWithPayment, x402Client } from "@x402/fetch";
import { createEd25519Signer } from "@x402/stellar";
import { ExactStellarScheme } from "@x402/stellar/exact/client";
import { fileURLToPath } from "node:url";

dotenv.config({ path: fileURLToPath(new URL("../.env", import.meta.url)), quiet: true });

const BUYER_PRIVATE_KEY = process.env.BUYER_PRIVATE_KEY;
const SERVER_URL        = process.env.SERVER_URL || "http://localhost:3001";
const NETWORK           = process.env.NETWORK    || "stellar:testnet";
const STELLAR_RPC_URL   = process.env.STELLAR_RPC_URL || "https://soroban-testnet.stellar.org";

/**
 * Pay for and retrieve data from a protected API endpoint.
 * @param {string} endpointId  - e.g. "weather"
 * @param {string} param       - query string e.g. "city=London"
 * @param {string} [serverUrl] - override server base URL
 * @param {string} [privateKey]- override buyer keypair
 */
export async function buyFromEndpoint(
    endpointId,
    param      = "",
    serverUrl  = SERVER_URL,
    privateKey = BUYER_PRIVATE_KEY,
) {
    if (!privateKey) throw new Error("No private key. Set BUYER_PRIVATE_KEY in .env.");

    const signer    = createEd25519Signer(privateKey, NETWORK);
    const rpcConfig = { url: STELLAR_RPC_URL };

    const client = new x402Client().register(
        "stellar:*",
        new ExactStellarScheme(signer, rpcConfig)
    );
    const payFetch = wrapFetchWithPayment(fetch, client);

    const url = `${serverUrl}/protected/${endpointId}${param ? "?" + param : ""}`;
    console.log(`\n[Client] → ${url}`);
    console.log(`[Client] Wallet: ${signer.address}`);

    const response = await payFetch(url);

    if (!response.ok) {
        const text = await response.text().catch(() => `HTTP ${response.status}`);
        throw new Error(`${response.status}: ${text}`);
    }

    // Extract Stellar tx hash from x402 PAYMENT-RESPONSE header
    let _txHash = null;
    const paymentResponse = response.headers.get("payment-response");
    if (paymentResponse) {
        try {
            const decoded = JSON.parse(Buffer.from(paymentResponse, "base64").toString("utf8"));
            _txHash = decoded.transaction || null;
        } catch { /* header absent or unparseable */ }
    }

    console.log(`[Client] ✓ Paid and received data (status ${response.status})`);
    if (_txHash) console.log(`[Client] Stellar tx: ${_txHash}`);

    const result = await response.json();
    return { ...result, _buyer: signer.address, _txHash };
}
