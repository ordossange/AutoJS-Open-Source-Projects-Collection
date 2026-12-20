// place-order-auto.js
// Polymarket CLOB Client - Place Order (Non-interactive version)

const { ClobClient, OrderType, Side } = require("@polymarket/clob-client");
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

async function placeOrder(tokenID, sideInput, price, size) {
    console.log("=".repeat(60));
    console.log("🎯 Polymarket CLOB Client - Place Order");
    console.log("=".repeat(60));

    // Load config
    const config = loadConfig();
    if (!config) {
        console.error("Failed to load config");
        process.exit(1);
    }

    const privateKey = config.private_key;
    const proxyAddress = config.proxy_address || "0x6BBf25Fbc81321B83ceAaD9E63eC2264c35b2C23";
    // signature_type can be "proxy" (1) or "EOA" (0)
    const isProxy = config.signature_type === "proxy";
    const signatureType = isProxy ? 1 : 0;

    console.log("\n📂 Config loaded");
    console.log("  Wallet Address: 0xb04B...af8A");
    console.log("  Proxy Address:", proxyAddress);
    console.log("  Signature Type:", config.signature_type, "(" + signatureType + ")");

    // Connect to RPC
    let provider;
    for (const rpcUrl of RPC_URLS) {
        try {
            provider = new ethers.JsonRpcProvider(rpcUrl);
            await provider.getNetwork();
            console.log("  ✅ Connected to RPC");
            break;
        } catch (e) {}
    }

    if (!provider) {
        console.error("❌ Could not connect to any RPC");
        process.exit(1);
    }

    // Create wallet
    const wallet = new ethers.Wallet(privateKey, provider);

    // Parse order details
    const side = sideInput.toUpperCase() === "SELL" ? Side.SELL : Side.BUY;

    console.log("\n📋 Order Summary");
    console.log("-".repeat(60));
    console.log("  Token ID:", tokenID.substring(0, 30) + "...");
    console.log("  Side:", side === Side.BUY ? "BUY (Yes)" : "SELL (No)");
    console.log("  Price:", price, "($" + (price * 100).toFixed(1) + "¢)");
    console.log("  Size:", size, "shares");
    console.log("  Total:", "$" + (price * size).toFixed(2));

    console.log("\n🔌 Connecting to CLOB...");

    try {
        // Create authenticated client
        console.log("  Creating API credentials...");
        
        // Create client with appropriate signature type
        // Try passing wallet._signingKey() for compatibility
        const client = new ClobClient(
            HOST,
            CHAIN_ID,
            wallet,
            undefined, // No creds yet
            signatureType, // Use config signature_type (0 = EOA, 1 = proxy)
            signatureType === 1 ? proxyAddress : undefined
        );
        
        // Debug: Check if client has signer
        console.log("  Client signer:", client.signer ? "✓" : "✗");
        if (client.signer) {
            console.log("  Signer address:", await client.signer.getAddress?.() || "N/A");
        }

        // Create or derive API key
        let apiCreds;
        try {
            apiCreds = await client.createOrDeriveApiKey();
            console.log("  ✅ API credentials created");
        } catch (e) {
            console.error("\n❌ Failed to create API credentials");
            console.error("   Reason:", e.message);
            console.log("\n💡 You need to deposit USDC to Polymarket first:");
            console.log("   polymarket clob update-balance");
            process.exit(1);
        }

        // Set API credentials
        client.setApiCreds(apiCreds);

        // Check balance first
        console.log("\n💰 Checking balance...");
        try {
            const balance = await client.getBalance();
            console.log("  Balance:", JSON.stringify(balance, null, 2));
        } catch (e) {
            console.log("  ⚠️  Could not fetch balance:", e.message);
        }

        // Place order
        console.log("\n📤 Placing order...");
        
        const order = await client.createAndPostOrder(
            {
                tokenID: tokenID,
                price: price,
                side: side,
                size: size,
            },
            {
                tickSize: "0.001",
                negRisk: false
            },
            OrderType.GTC // Good Till Cancelled
        );

        console.log("\n✅ Order placed successfully!");
        console.log("  Order ID:", order.orderId || order.id || "N/A");
        console.log("  Status:", order.status || "PENDING");
        console.log("  Transaction Hash:", order.transactionHash || order.txHash || "N/A");

    } catch (error) {
        console.error("\n❌ Error placing order:");
        console.error("   ", error.message);
        if (error.message.includes("insufficient")) {
            console.log("\n💡 Insufficient balance. Deposit more USDC:");
            console.log("   polymarket clob update-balance");
        }
        process.exit(1);
    }

    console.log("\n" + "=".repeat(60));
    console.log("✅ Done");
    console.log("=".repeat(60));
}

// Parse command line arguments
const args = process.argv.slice(2);

if (args.length < 4 || args.includes("--help") || args.includes("-h")) {
    console.log("Usage: node place-order-auto.js <token_id> <BUY|SELL> <price> <size>");
    console.log("");
    console.log("Examples:");
    console.log('  node place-order-auto.js "1234567890..." BUY 0.55 100');
    console.log('  node place-order-auto.js "1234567890..." SELL 0.45 50');
    console.log("");
    console.log("Arguments:");
    console.log("  token_id  - The token ID from the market");
    console.log("  side      - BUY or SELL");
    console.log("  price     - Price between 0-1 (e.g., 0.55 for 55¢)");
    console.log("  size      - Number of shares to buy/sell");
    console.log("");
    console.log("Requires deposited USDC in Polymarket.");
    process.exit(0);
}

const [tokenID, side, price, size] = args;

placeOrder(tokenID, side, parseFloat(price), parseFloat(size));
