// place-order.js
// Polymarket CLOB Client - Place Order

const { ClobClient, OrderType, Side } = require("@polymarket/clob-client");
const ethers = require("ethers");
const fs = require("fs");
const readline = require("readline");
const https = require("https");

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

// Fetch JSON from a URL
function fetchJSON(url) {
    return new Promise((resolve, reject) => {
        https.get(url, res => {
            let data = '';
            res.on('data', c => data += c);
            res.on('end', () => {
                try { resolve(JSON.parse(data)); }
                catch (e) { reject(new Error("Invalid JSON response")); }
            });
        }).on('error', reject);
    });
}

// Look up markets from a Polymarket event URL
async function lookupMarkets(eventUrl) {
    const slug = eventUrl.replace(/\/$/, '').split('/').pop();
    const events = await fetchJSON(`https://gamma-api.polymarket.com/events?slug=${encodeURIComponent(slug)}`);
    if (!events.length) throw new Error("Event not found: " + slug);
    const event = events[0];
    const markets = [];
    for (const m of event.markets) {
        if (m.closed) continue;
        const tokens = m.clobTokenIds ? JSON.parse(m.clobTokenIds) : [];
        if (tokens.length >= 2) {
            markets.push({
                question: m.question,
                yesTokenId: tokens[0],
                noTokenId: tokens[1],
            });
        }
    }
    return { title: event.title, markets };
}

// Create readline interface for user input
function askQuestion(query) {
    const rl = readline.createInterface({
        input: process.stdin,
        output: process.stdout
    });
    return new Promise(resolve => rl.question(query, ans => {
        rl.close();
        resolve(ans);
    }));
}

async function placeOrder() {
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
    const proxyAddress = "0x6BBf25Fbc81321B83ceAaD9E63eC2264c35b2C23";

    console.log("\n📂 Config loaded");
    console.log("  Wallet Address: 0xb04B...af8A");
    console.log("  Proxy Address:", proxyAddress);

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

    // Shim ethers v6 wallet to look like ethers v5 for @polymarket/clob-client
    // The CLOB client checks for _signTypedData (ethers v5), but ethers v6 renamed it to signTypedData
    wallet._signTypedData = wallet.signTypedData.bind(wallet);

    // Get order details from user
    console.log("\n📝 Order Details");
    console.log("-".repeat(60));

    let tokenID;
    const input = await askQuestion("Polymarket event URL or Token ID: ");

    if (input.startsWith("http")) {
        // Look up markets from event URL
        console.log("\n🔍 Looking up markets...");
        try {
            const { title, markets } = await lookupMarkets(input);
            console.log(`\n📊 ${title}`);
            if (markets.length === 0) {
                console.error("❌ No open markets found for this event");
                process.exit(1);
            }
            console.log("\nOpen markets:");
            markets.forEach((m, i) => {
                console.log(`  ${i + 1}. ${m.question}`);
            });
            const marketIdx = parseInt(await askQuestion("\nSelect market number: ")) - 1;
            if (marketIdx < 0 || marketIdx >= markets.length) {
                console.error("❌ Invalid selection");
                process.exit(1);
            }
            const selected = markets[marketIdx];
            console.log(`\n  Selected: ${selected.question}`);
            const tokenSide = await askQuestion("  Buy YES or NO token? (YES/NO): ");
            tokenID = tokenSide.toUpperCase() === "NO" ? selected.noTokenId : selected.yesTokenId;
            console.log("  Token ID:", tokenID.substring(0, 20) + "...");
        } catch (e) {
            console.error("❌ Failed to look up markets:", e.message);
            process.exit(1);
        }
    } else {
        tokenID = input.trim();
    }

    const sideInput = await askQuestion("Side (BUY/SELL): ");
    const price = parseFloat(await askQuestion("Price (0-1, e.g., 0.55 for 55%): "));
    const size = parseFloat(await askQuestion("Size (number of shares): "));

    const side = sideInput.toUpperCase() === "SELL" ? Side.SELL : Side.BUY;

    console.log("\n📋 Order Summary");
    console.log("-".repeat(60));
    console.log("  Token ID:", tokenID.substring(0, 30) + "...");
    console.log("  Side:", side === Side.BUY ? "BUY (Yes)" : "SELL (No)");
    console.log("  Price:", price, "($" + (price * 100).toFixed(1) + "¢)");
    console.log("  Size:", size, "shares");
    console.log("  Total:", "$" + (price * size).toFixed(2));

    const confirm = await askQuestion("\nConfirm order? (yes/no): ");
    if (confirm.toLowerCase() !== "yes") {
        console.log("❌ Order cancelled");
        process.exit(0);
    }

    console.log("\n🔌 Connecting to CLOB...");

    try {
        // Create unauthenticated client first to derive API key
        console.log("  Creating API credentials...");
        
        // For proxy wallet (signature_type=1)
        let client = new ClobClient(
            HOST,
            CHAIN_ID,
            wallet,
            undefined, // No creds yet
            1, // signature_type=1 for proxy
            proxyAddress
        );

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

        // Recreate client with API credentials (v5 has no setApiCreds method)
        client = new ClobClient(
            HOST,
            CHAIN_ID,
            wallet,
            apiCreds,
            1, // signature_type=1 for proxy
            proxyAddress
        );

        // Check balance first
        console.log("\n💰 Checking balance...");
        try {
            const balance = await client.getBalanceAllowance({
                asset_type: "CONDITIONAL",
                token_id: tokenID,
            });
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
                tickSize: "0.01",
                negRisk: false
            },
            OrderType.GTC // Good Till Cancelled
        );

        // Check if the response indicates an error
        if (order.error || order.status === 400 || order.status === 401 || order.status === 403) {
            throw new Error(order.error || `Order rejected with status ${order.status}`);
        }

        console.log("\n✅ Order placed successfully!");
        console.log("  Order ID:", order.orderId || order.orderID || order.id || "N/A");
        console.log("  Status:", order.status || "PENDING");
        console.log("  Full Response:", JSON.stringify(order, null, 2));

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

// Check if running in interactive mode
if (process.argv.includes("--help") || process.argv.includes("-h")) {
    console.log("Usage: node place-order.js");
    console.log("");
    console.log("Interactive order placement for Polymarket.");
    console.log("You will be prompted for:");
    console.log("  - Token ID (get from market)");
    console.log("  - Side (BUY/SELL)");
    console.log("  - Price (0-1)");
    console.log("  - Size (shares)");
    console.log("");
    console.log("Requires deposited USDC in Polymarket.");
    process.exit(0);
}

placeOrder();
