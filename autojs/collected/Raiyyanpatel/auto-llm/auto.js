require('dotenv').config();
const { chromium } = require('playwright');
const localtunnel = require('localtunnel');
const { spawn } = require('child_process');
const https = require('https');
const nodemailer = require('nodemailer');


const EMAIL = process.env.EMAIL;
const APP_PASS = process.env.APP_PASS;
const TUNNEL_PORT = parseInt(process.env.TUNNEL_PORT) || 11434;


process.env.OLLAMA_HOST = process.env.OLLAMA_HOST || "0.0.0.0";


function getIP() {
    return new Promise(res => {
        https.get('https://api.ipify.org', r => {
            let d = '';
            r.on('data', c => d += c);
            r.on('end', () => res(d));
        });
    });
}


function startLLM() {
    console.log("Starting Ollama with 0.0.0.0...");

    const ollama = spawn('ollama', ['serve'], {
        env: { ...process.env, OLLAMA_HOST: "0.0.0.0" },
        shell: true
    });

    ollama.stdout.on('data', data => {
        console.log(`OLLAMA: ${data}`);
    });

    ollama.stderr.on('data', data => {
        console.log(`OLLAMA ERROR: ${data}`);
    });
}


async function sendMail(url) {
    let transporter = nodemailer.createTransport({
        service: 'gmail',
        auth: {
            user: EMAIL,
            pass: APP_PASS
        }
    });

    await transporter.sendMail({
        from: EMAIL,
        to: EMAIL,
        subject: '🚀 Your LLM Public URL',
        text: `Your LLM is live:\n\n${url}/api/tags`
    });
}

(async () => {
    console.log("Getting IP...");
    const ip = await getIP();
    console.log("IP:", ip);

    startLLM();


    await new Promise(r => setTimeout(r, 10000));

    console.log("Starting tunnel...");
    const tunnel = await localtunnel({ port: TUNNEL_PORT });

    const url = tunnel.url;
    console.log("Tunnel URL:", url);

    tunnel.on('close', () => {
        console.log('❌ Tunnel closed!');
    });

    console.log("Opening browser for verification...");

    const browser = await chromium.launch({ headless: true });
    const page = await browser.newPage();

    await page.goto(url);

    try {
        await page.waitForSelector('input', { timeout: 10000 });
        await page.fill('input', ip);
        await page.keyboard.press('Enter');
        console.log("✅ Verification done");
    } catch {
        console.log("No verification page");
    }

    console.log("Testing endpoint...");


    const test = await fetch(`${url}/api/tags`);
    const data = await test.json();
    console.log("Models:", data.models?.length);

    console.log("Sending email...");
    await sendMail(url);

    console.log("✅ Email sent");
    console.log("🚀 WORKING URL:", `${url}/api/tags`);


    setInterval(() => {
        console.log("⏳ Still running...");
    }, 60000);
})();