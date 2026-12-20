// check-balance.ts
// Polymarket CLOB Client - Balance Checker

import { ClobClient } from "@polymarket/clob-client";
import { Wallet } from "ethers";
import * as fs from "fs";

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
    console.log("🎯 Polymarket CLOB Client - Balance Check");
    console.log("=".repeat(60));

    // Load config
    const config = loadConfig();
    if (!config) {
        console.error("Failed to load config");
        process.exit(1);
    }

    const privateKey = config.private_key;
    const proxyAddress = "0x6BBf25Fbc81321B83ceAaD9E63eC2264c35b2C23"; // Proxy wallet

    console.log("\n📂 Config loaded");
    console.log("  Chain ID:", config.chain_id);
    console.log("  Signature Type:", config.signature_type);

    try {
        // Create wallet from private key
        const wallet = new Wallet(privateKey);
        console.log("  Wallet Address:", wallet.address);

        // Create CLOB client
        console.log("\n🔌 Connecting to CLOB...");
        
        // Level 0: No auth (public data only)
        const publicClient = new ClobClient(HOST, CHAIN_ID);
        
        // Check if API is OK
        const isOk = await publicClient.getOk();
        console.log("  CLOB API Status:", isOk ? "✅ OK" : "❌ Error");

        // Get server time
        const serverTime = await publicClient.getServerTime();
        console.log("  Server Time:", new Date(serverTime).toISOString());

        // Try to create API credentials
        console.log("\n🔑 Creating API credentials...");
        
        // For proxy wallet, we need signature_type=1
        const client = new ClobClient(
            HOST,
            CHAIN_ID,
            wallet,
            undefined, // No creds yet
            1, // signature_type=1 for proxy wallet
            proxyAddress // funder address
        );

        try {
            const apiCreds = await client.createOrDeriveApiKey();
            console.log("  ✅ API credentials created");
            
            // Set credentials
            client.setApiCreds(apiCreds);
            
            // Get balance
            console.log("\n💰 Checking balance...");
            const balance = await client.getBalance();
            console.log("  Balance:", balance);
            
        } catch (apiError: any) {
            console.log("  ⚠️  Could not create API credentials:", apiError.message);
            console.log("     This is normal if no funds are deposited.");
        }

        // Get markets (public endpoint)
        console.log("\n📊 Fetching markets...");
        const markets = await publicClient.getSimplifiedMarkets();
        console.log("  Total markets:", markets.data?.length || 0);
        
        if (markets.data && markets.data.length > 0) {
            console.log("\n  Top 3 markets:");
            markets.data.slice(0, 3).forEach((market: any, i: number) => {
                console.log(`    ${i + 1}. ${market.question || market.slug}`);
            });
        }

        console.log("\n" + "=".repeat(60));
        console.log("✅ Check complete");
        console.log("=".repeat(60));

    } catch (error: any) {
        console.error("\n❌ Error:", error.message);
        console.error(error.stack);
        process.exit(1);
    }
}

checkBalance();
