// check-balance-v2.js
// Polymarket CLOB Client - Balance Checker (Fixed)

const { ClobClient } = require("@polymarket/clob-client");
const ethers = require("ethers");
const fs = require("fs");

const HOST = "https://clob.polymarket.com";
const CHAIN_ID = 137; // Polygon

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
    console.log("🎯 Polymarket CLOB Client - Balance Check v2");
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

    try {
        // Create provider
        const provider = new ethers.JsonRpcProvider("https://polygon-rpc.com");
        
        // Create wallet with provider
        const wallet = new ethers.Wallet(privateKey, provider);
        console.log("  Wallet Address:", wallet.address);
        console.log("  Proxy/Funder Address:", proxyAddress);

        // Check wallet balance on Polygon
        console.log("\n💰 Checking wallet balance on Polygon...");
        const nativeBalance = await provider.getBalance(wallet.address);
        console.log("  POL Balance:", ethers.formatEther(nativeBalance), "POL");

        // Check USDC balance
        const USDC_CONTRACT = "0x3c499c542cEF5E3811e1192ce70d8cC03d5c3359";
        const usdcAbi = ["function balanceOf(address) view returns (uint256)", "function decimals() view returns (uint8)"];
        const usdcContract = new ethers.Contract(USDC_CONTRACT, usdcAbi, provider);
        
        try {
            const usdcBalance = await usdcContract.balanceOf(wallet.address);
            const usdcDecimals = await usdcContract.decimals();
            console.log("  USDC Balance:", ethers.formatUnits(usdcBalance, usdcDecimals), "USDC");
        } catch (e) {
            console.log("  ⚠️  Could not fetch USDC balance");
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

        // Try to get API key
        console.log("\n🔑 Attempting to create API credentials...");
        console.log("  (This requires deposited funds)");
        
        try {
            // Create signer object that matches ClobSigner interface
            const signer = {
                getAddress: () => Promise.resolve(wallet.address),
                signMessage: (message) => wallet.signMessage(message),
                signTypedData: (domain, types, value) => wallet.signTypedData(domain, types, value),
                _isSigner: true
            };

            const authClient = new ClobClient(
                HOST,
                CHAIN_ID,
                signer,
                undefined,
                1, // signature_type=1 for proxy wallet
                proxyAddress
            );

            const apiCreds = await authClient.createOrDeriveApiKey();
            console.log("  ✅ API credentials created");
            
            authClient.setApiCreds(apiCreds);
            
            console.log("\n💰 Checking Polymarket balance...");
            const balance = await authClient.getBalance();
            console.log("  Balance:", JSON.stringify(balance, null, 2));
            
        } catch (apiError) {
            console.log("  ⚠️  Could not create API credentials");
            console.log("     Reason:", apiError.message);
            console.log("\n  💡 This usually means:");
            console.log("     1. No funds deposited to Polymarket");
            console.log("     2. Deposit not yet confirmed");
            console.log("     3. Need to wait for blockchain confirmation");
        }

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
