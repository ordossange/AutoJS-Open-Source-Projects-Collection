// check-deposited-balance.js
// Check Polymarket deposited balance via CLOB API

const { ClobClient } = require("@polymarket/clob-client");
const ethers = require("ethers");
const fs = require("fs");

const HOST = "https://clob.polymarket.com";
const CHAIN_ID = 137; // Polygon

const RPC_URLS = [
    "https://polygon.drpc.org",
    "https://polygon.llamarpc.com"
];

function loadConfig() {
    const configPath = process.env.HOME + "/.config/polymarket/config.json";
    if (!fs.existsSync(configPath)) {
        console.error("❌ Config not found at", configPath);
        return null;
    }
    return JSON.parse(fs.readFileSync(configPath, "utf8"));
}

async function checkDepositedBalance() {
    console.log("=".repeat(60));
    console.log("💰 Polymarket Deposited Balance Check");
    console.log("=".repeat(60));

    const config = loadConfig();
    if (!config) {
        console.error("Failed to load config");
        process.exit(1);
    }

    const privateKey = config.private_key;

    console.log("\n📂 Config loaded");
    console.log("  Chain ID:", config.chain_id);
    console.log("  Signature Type:", config.signature_type);

    let provider;
    for (const rpcUrl of RPC_URLS) {
        try {
            provider = new ethers.JsonRpcProvider(rpcUrl);
            await provider.getNetwork();
            console.log("  ✅ Connected to RPC:", rpcUrl);
            break;
        } catch (e) {
            console.log("  ⚠️  Failed RPC:", rpcUrl);
        }
    }

    if (!provider) {
        console.error("❌ Could not connect to any RPC");
        process.exit(1);
    }

    try {
        const wallet = new ethers.Wallet(privateKey, provider);
        console.log("  Wallet Address:", wallet.address);

        // Create CLOB client with authentication
        console.log("\n🔌 Connecting to CLOB with authentication...");
        
        const client = new ClobClient(HOST, CHAIN_ID, wallet, {
            signatureType: config.signature_type || "proxy",
        });

        // Try to get API credentials
        console.log("  Creating API credentials...");
        try {
            await client.createApiKey();
            console.log("  ✅ API credentials created");
        } catch (e) {
            console.log("  ⚠️  Could not create API credentials:", e.message);
        }

        // Check balance
        console.log("\n💰 Checking deposited balance...");
        try {
            const balance = await client.getBalance();
            console.log("  ✅ Deposited Balance:");
            console.log("     USDC:", balance);
        } catch (e) {
            console.log("  ⚠️  Could not fetch deposited balance:", e.message);
            console.log("\n  This usually means:");
            console.log("  1. No funds deposited to Polymarket yet");
            console.log("  2. Deposit is still pending confirmation");
            console.log("  3. Need to deposit USDC to your proxy wallet first");
        }

        // Check allowances
        console.log("\n🔓 Checking allowances...");
        try {
            const allowances = await client.getAllowances();
            console.log("  Allowances:", allowances);
        } catch (e) {
            console.log("  ⚠️  Could not fetch allowances:", e.message);
        }

        console.log("\n" + "=".repeat(60));
        console.log("✅ Check complete");
        console.log("=".repeat(60));

    } catch (error) {
        console.error("\n❌ Error:", error.message);
        process.exit(1);
    }
}

checkDepositedBalance();
