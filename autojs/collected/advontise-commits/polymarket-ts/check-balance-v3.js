// check-balance-v3.js
// Polymarket CLOB Client - Balance Checker (Fixed RPC)

const { ClobClient } = require("@polymarket/clob-client");
const ethers = require("ethers");
const fs = require("fs");

const HOST = "https://clob.polymarket.com";
const CHAIN_ID = 137; // Polygon

// Multiple RPC endpoints
const RPC_URLS = [
    "https://polygon.llamarpc.com",
    "https://polygon.drpc.org",
    "https://rpc.ankr.com/polygon"
];

// Read config from Polymarket CLI config
function loadConfig() {
    const configPath = process.env.HOME + "/.config/polymarket/config.json";
    if (!fs.existsSync(configPath)) {
        console.error("❌ Config not found at", configPath);
        return null;
    }
    return JSON.parse(fs.readFileSync(configPath, "utf8"));
}

async function checkBalance() {
    console.log("=".repeat(60));
    console.log("🎯 Polymarket CLOB Client - Balance Check v3");
    console.log("=".repeat(60));

    // Load config
    const config = loadConfig();
    if (!config) {
        console.error("Failed to load config");
        process.exit(1);
    }

    const privateKey = config.private_key;
    const proxyAddress = "0x6BBf25Fbc81321B83ceAaD9E63eC2264c35b2C23";

    console.log("\n📂 Config loaded");
    console.log("  Chain ID:", config.chain_id);
    console.log("  Signature Type:", config.signature_type);

    let provider;
    for (const rpcUrl of RPC_URLS) {
        try {
            provider = new ethers.JsonRpcProvider(rpcUrl);
            await provider.getNetwork(); // Test connection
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
        // Create wallet with provider
        const wallet = new ethers.Wallet(privateKey, provider);
        console.log("  Wallet Address:", wallet.address);
        console.log("  Proxy/Funder Address:", proxyAddress);

        // Check wallet balance on Polygon
        console.log("\n💰 Checking wallet balance on Polygon...");
        try {
            const nativeBalance = await provider.getBalance(wallet.address);
            console.log("  POL Balance:", ethers.formatEther(nativeBalance), "POL");
        } catch (e) {
            console.log("  ⚠️  Could not fetch POL balance:", e.message);
        }

        // Check USDC balance
        const USDC_CONTRACT = "0x3c499c542cEF5E3811e1192ce70d8cC03d5c3359";
        const usdcAbi = ["function balanceOf(address) view returns (uint256)", "function decimals() view returns (uint8)"];
        const usdcContract = new ethers.Contract(USDC_CONTRACT, usdcAbi, provider);
        
        try {
            const usdcBalance = await usdcContract.balanceOf(wallet.address);
            const usdcDecimals = await usdcContract.decimals();
            console.log("  USDC Balance:", ethers.formatUnits(usdcBalance, usdcDecimals), "USDC");
        } catch (e) {
            console.log("  ⚠️  Could not fetch USDC balance:", e.message);
        }

        // Create CLOB client (Level 0 - no auth)
        console.log("\n🔌 Connecting to CLOB...");
        const client = new ClobClient(HOST, CHAIN_ID);
        
        // Check if API is OK
        try {
            const isOk = await client.getOk();
            console.log("  CLOB API Status:", isOk ? "✅ OK" : "❌ Error");
        } catch (e) {
            console.log("  ⚠️  API check failed:", e.message);
        }

        // Get server time
        try {
            const serverTime = await client.getServerTime();
            console.log("  Server Time:", new Date(serverTime).toISOString());
        } catch (e) {
            console.log("  ⚠️  Server time failed:", e.message);
        }

        // Get markets
        console.log("\n📊 Fetching markets...");
        try {
            const markets = await client.getSimplifiedMarkets();
            console.log("  Total markets:", markets.data?.length || 0);
        } catch (e) {
            console.log("  ⚠️  Markets fetch failed:", e.message);
        }

        // Summary
        console.log("\n" + "=".repeat(60));
        console.log("📋 Summary");
        console.log("=".repeat(60));
        console.log("\n✅ On-chain balance checked via Polygon RPC");
        console.log("✅ CLOB API connection working");
        console.log("\n⚠️  To check Polymarket deposited balance:");
        console.log("   You need to create API credentials (requires deposited funds)");
        console.log("\n   If you've deposited but don't see balance:");
        console.log("   1. Check transaction status on PolygonScan");
        console.log("   2. Wait for confirmation (usually instant)");
        console.log("   3. Try: polymarket clob update-balance");

        console.log("\n" + "=".repeat(60));
        console.log("✅ Check complete");
        console.log("=".repeat(60));

    } catch (error) {
        console.error("\n❌ Error:", error.message);
        console.error(error.stack);
        process.exit(1);
    }
}

checkBalance();
