// check-deposited-balance-v2.js
// Check Polymarket deposited balance via CLOB API

const { ClobClient } = require("@polymarket/clob-client");
const ethers = require("ethers");
const fs = require("fs");

const HOST = "https://clob.polymarket.com";
const CHAIN_ID = 137;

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
    console.log("💰 Polymarket Deposited Balance Check v2");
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

        // Create CLOB client
        console.log("\n🔌 Connecting to CLOB...");
        
        const client = new ClobClient(HOST, CHAIN_ID, wallet, {
            signatureType: config.signature_type || "proxy",
        });

        // Check API keys
        console.log("\n🔑 Checking API keys...");
        try {
            const apiKeys = await client.getApiKeys();
            console.log("  ✅ API Keys found:");
            console.log("     ", JSON.stringify(apiKeys, null, 2));
        } catch (e) {
            console.log("  ⚠️  No API keys found:", e.message);
            
            // Try to create API key
            console.log("\n  📝 Creating API key...");
            try {
                const newKey = await client.createApiKey();
                console.log("  ✅ API key created:");
                console.log("     ", JSON.stringify(newKey, null, 2));
            } catch (createError) {
                console.log("  ❌ Failed to create API key:", createError.message);
            }
        }

        // Check closed only mode (indicates if trading is restricted)
        console.log("\n🔒 Checking trading status...");
        try {
            const closedOnly = await client.getClosedOnlyMode();
            console.log("  Closed Only Mode:", closedOnly);
        } catch (e) {
            console.log("  ⚠️  Could not check:", e.message);
        }

        console.log("\n" + "=".repeat(60));
        console.log("📋 Summary");
        console.log("=".repeat(60));
        console.log("\nNote: Polymarket CLOB API doesn't expose balance directly.");
        console.log("To check deposited funds, you can:");
        console.log("1. Check PolygonScan for USDC transfers to proxy wallet");
        console.log("2. Try placing a small order to see if funds are available");
        console.log("3. Use Polymarket web UI to verify deposited balance");
        console.log("\n" + "=".repeat(60));
        console.log("✅ Check complete");
        console.log("=".repeat(60));

    } catch (error) {
        console.error("\n❌ Error:", error.message);
        process.exit(1);
    }
}

checkDepositedBalance();
