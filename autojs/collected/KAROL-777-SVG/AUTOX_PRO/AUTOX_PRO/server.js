import http from "node:http";
import fs from "node:fs";
import path from "node:path";
import crypto from "node:crypto";
import { fileURLToPath } from "node:url";

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const PUBLIC = path.join(__dirname, "client");
const DATA_DIR = path.join(__dirname, "data");
const STORE_FILE = path.join(DATA_DIR, "store.json");
const PORT = Number(process.env.PORT || 3000);
const SESSION_SECRET = process.env.SESSION_SECRET || "local-development-secret-change-before-deploy";
const ADMIN_EMAIL = (process.env.ADMIN_EMAIL || "").toLowerCase();

fs.mkdirSync(DATA_DIR, { recursive: true });
if (!fs.existsSync(STORE_FILE)) fs.writeFileSync(STORE_FILE, JSON.stringify({ users: [], builds: [] }, null, 2));

const sessions = new Map();
const attempts = new Map();

function readStore() {
  try { return JSON.parse(fs.readFileSync(STORE_FILE, "utf8")); }
  catch { return { users: [], builds: [] }; }
}
function writeStore(data) {
  const temp = STORE_FILE + ".tmp";
  fs.writeFileSync(temp, JSON.stringify(data, null, 2));
  fs.renameSync(temp, STORE_FILE);
}
function send(res, status, data, headers = {}) {
  res.writeHead(status, { "Content-Type": "application/json; charset=utf-8", "Cache-Control": "no-store", ...headers });
  res.end(JSON.stringify(data));
}
function parseCookies(req) {
  return Object.fromEntries((req.headers.cookie || "").split(";").map(x => x.trim()).filter(Boolean).map(x => {
    const i = x.indexOf("="); return [x.slice(0, i), decodeURIComponent(x.slice(i + 1))];
  }));
}
function getUser(req) {
  const token = parseCookies(req).autox_session;
  const session = token && sessions.get(token);
  if (!session || session.expires < Date.now()) return null;
  const store = readStore();
  return store.users.find(u => u.id === session.userId) || null;
}
function publicUser(u) { return { id: u.id, name: u.name, email: u.email, role: u.role, createdAt: u.createdAt }; }
function readBody(req) {
  return new Promise((resolve, reject) => {
    let body = "";
    req.on("data", chunk => { body += chunk; if (body.length > 1_000_000) reject(new Error("Request too large")); });
    req.on("end", () => { try { resolve(body ? JSON.parse(body) : {}); } catch { reject(new Error("Invalid JSON")); } });
    req.on("error", reject);
  });
}
function rateLimit(req, res) {
  const ip = req.socket.remoteAddress || "unknown";
  const now = Date.now();
  const item = attempts.get(ip) || { count: 0, reset: now + 10 * 60 * 1000 };
  if (now > item.reset) { item.count = 0; item.reset = now + 10 * 60 * 1000; }
  item.count++;
  attempts.set(ip, item);
  if (item.count > 40) { send(res, 429, { error: "Juda ko'p urinish. Birozdan keyin qayta urinib ko'ring." }); return false; }
  return true;
}
function hashPassword(password, salt = crypto.randomBytes(16).toString("hex")) {
  const hash = crypto.scryptSync(password, salt, 64).toString("hex");
  return { salt, hash };
}
function verifyPassword(password, user) {
  const hash = crypto.scryptSync(password, user.salt, 64);
  const expected = Buffer.from(user.passwordHash, "hex");
  return expected.length === hash.length && crypto.timingSafeEqual(hash, expected);
}
function createSession(userId) {
  const token = crypto.randomBytes(32).toString("hex");
  sessions.set(token, { userId, expires: Date.now() + 7 * 24 * 60 * 60 * 1000 });
  const secure = process.env.NODE_ENV === "production" ? "; Secure" : "";
  return `autox_session=${encodeURIComponent(token)}; HttpOnly; SameSite=Strict; Path=/; Max-Age=604800${secure}`;
}

const catalog = [
  { brand:"BMW", model:"M1", years:"1978–1981", type:"Coupe", power:"277 hp", tag:"Classic", imageQuery:"BMW M1 1979 car" },
  { brand:"BMW", model:"M2", years:"2016–hozirgacha", type:"Coupe", power:"453 hp", tag:"Performance", imageQuery:"BMW M2 G87" },
  { brand:"BMW", model:"M3", years:"1986–hozirgacha", type:"Sedan / Touring", power:"523 hp", tag:"Performance", imageQuery:"BMW M3 G80" },
  { brand:"BMW", model:"M4", years:"2014–hozirgacha", type:"Coupe / Convertible", power:"523 hp", tag:"Performance", imageQuery:"BMW M4 G82" },
  { brand:"BMW", model:"M5", years:"1984–hozirgacha", type:"Sedan", power:"717 hp", tag:"Luxury performance", imageQuery:"BMW M5 G90" },
  { brand:"BMW", model:"M6", years:"1983–2018", type:"Coupe / Gran Coupe", power:"600 hp", tag:"Grand tourer", imageQuery:"BMW M6 F13" },
  { brand:"BMW", model:"M8", years:"2019–hozirgacha", type:"Coupe / Gran Coupe", power:"617 hp", tag:"Grand tourer", imageQuery:"BMW M8 Competition" },
  { brand:"BMW", model:"X3 M", years:"2019–2024", type:"SUV", power:"503 hp", tag:"SUV", imageQuery:"BMW X3 M Competition" },
  { brand:"BMW", model:"X5 M", years:"2010–hozirgacha", type:"SUV", power:"617 hp", tag:"SUV", imageQuery:"BMW X5 M Competition" },
  { brand:"BMW", model:"i4 M50", years:"2022–hozirgacha", type:"Electric Gran Coupe", power:"536 hp", tag:"Electric", imageQuery:"BMW i4 M50" },
  { brand:"Mercedes-Benz", model:"AMG A 45 S", years:"2019–hozirgacha", type:"Hatchback", power:"416 hp", tag:"AMG", imageQuery:"Mercedes AMG A45 S" },
  { brand:"Mercedes-Benz", model:"AMG C 63", years:"2008–hozirgacha", type:"Sedan / Coupe", power:"671 hp", tag:"AMG", imageQuery:"Mercedes AMG C63" },
  { brand:"Mercedes-Benz", model:"AMG E 63 S", years:"2017–2023", type:"Sedan / Wagon", power:"603 hp", tag:"AMG", imageQuery:"Mercedes AMG E63 S" },
  { brand:"Mercedes-Benz", model:"AMG GT", years:"2015–hozirgacha", type:"Coupe", power:"577 hp", tag:"Sports car", imageQuery:"Mercedes AMG GT" },
  { brand:"Mercedes-Benz", model:"AMG GT 63 S", years:"2019–hozirgacha", type:"4-door Coupe", power:"630 hp", tag:"AMG", imageQuery:"Mercedes AMG GT 63 S" },
  { brand:"Audi", model:"RS 3", years:"2011–hozirgacha", type:"Sedan / Sportback", power:"394 hp", tag:"RS", imageQuery:"Audi RS3" },
  { brand:"Audi", model:"RS 4 Avant", years:"1999–hozirgacha", type:"Wagon", power:"444 hp", tag:"RS", imageQuery:"Audi RS4 Avant" },
  { brand:"Audi", model:"RS 5", years:"2010–hozirgacha", type:"Coupe / Sportback", power:"444 hp", tag:"RS", imageQuery:"Audi RS5" },
  { brand:"Audi", model:"RS 6 Avant", years:"2002–hozirgacha", type:"Wagon", power:"621 hp", tag:"RS", imageQuery:"Audi RS6 Avant" },
  { brand:"Audi", model:"R8", years:"2006–2024", type:"Supercar", power:"602 hp", tag:"Supercar", imageQuery:"Audi R8 V10" },
  { brand:"Porsche", model:"911 Carrera", years:"1964–hozirgacha", type:"Coupe", power:"388 hp", tag:"Sports car", imageQuery:"Porsche 911 Carrera" },
  { brand:"Porsche", model:"911 GT3 RS", years:"2003–hozirgacha", type:"Track-focused", power:"518 hp", tag:"Track", imageQuery:"Porsche 911 GT3 RS" },
  { brand:"Porsche", model:"Taycan Turbo GT", years:"2024–hozirgacha", type:"Electric sedan", power:"1,019 hp", tag:"Electric", imageQuery:"Porsche Taycan Turbo GT" },
  { brand:"Porsche", model:"Cayenne Turbo GT", years:"2021–hozirgacha", type:"SUV", power:"650 hp", tag:"SUV", imageQuery:"Porsche Cayenne Turbo GT" },
  { brand:"Lamborghini", model:"Huracán", years:"2014–2024", type:"Supercar", power:"631 hp", tag:"Supercar", imageQuery:"Lamborghini Huracan" },
  { brand:"Lamborghini", model:"Revuelto", years:"2023–hozirgacha", type:"Hybrid supercar", power:"1,001 hp", tag:"Hybrid", imageQuery:"Lamborghini Revuelto" },
  { brand:"Lamborghini", model:"Urus SE", years:"2024–hozirgacha", type:"Plug-in hybrid SUV", power:"789 hp", tag:"SUV", imageQuery:"Lamborghini Urus SE" },
  { brand:"Ferrari", model:"296 GTB", years:"2021–hozirgacha", type:"Hybrid berlinetta", power:"819 hp", tag:"Hybrid", imageQuery:"Ferrari 296 GTB" },
  { brand:"Ferrari", model:"SF90 Stradale", years:"2019–2024", type:"Hybrid supercar", power:"986 hp", tag:"Hybrid", imageQuery:"Ferrari SF90 Stradale" },
  { brand:"Ferrari", model:"12Cilindri", years:"2024–hozirgacha", type:"Grand tourer", power:"819 hp", tag:"GT", imageQuery:"Ferrari 12Cilindri" },
  { brand:"Toyota", model:"GR Supra", years:"2019–hozirgacha", type:"Coupe", power:"382 hp", tag:"Sports car", imageQuery:"Toyota GR Supra" },
  { brand:"Toyota", model:"GR Yaris", years:"2020–hozirgacha", type:"Hot hatch", power:"300 hp", tag:"Rally", imageQuery:"Toyota GR Yaris" },
  { brand:"Nissan", model:"GT-R", years:"2007–2024", type:"Coupe", power:"565 hp", tag:"Sports car", imageQuery:"Nissan GT R R35" },
  { brand:"Nissan", model:"Z", years:"2022–hozirgacha", type:"Coupe", power:"400 hp", tag:"Sports car", imageQuery:"Nissan Z" },
  { brand:"Ford", model:"Mustang Dark Horse", years:"2024–hozirgacha", type:"Coupe", power:"500 hp", tag:"Muscle", imageQuery:"Ford Mustang Dark Horse" },
  { brand:"Ford", model:"GT", years:"2017–2022", type:"Supercar", power:"660 hp", tag:"Supercar", imageQuery:"Ford GT 2017" },
  { brand:"Chevrolet", model:"Corvette Z06", years:"2023–hozirgacha", type:"Coupe", power:"670 hp", tag:"Sports car", imageQuery:"Chevrolet Corvette Z06 C8" },
  { brand:"McLaren", model:"750S", years:"2023–hozirgacha", type:"Supercar", power:"740 hp", tag:"Supercar", imageQuery:"McLaren 750S" },
  { brand:"McLaren", model:"Artura", years:"2022–hozirgacha", type:"Hybrid supercar", power:"690 hp", tag:"Hybrid", imageQuery:"McLaren Artura" },
  { brand:"Aston Martin", model:"Vantage", years:"2005–hozirgacha", type:"Coupe", power:"656 hp", tag:"GT", imageQuery:"Aston Martin Vantage" },
  { brand:"Bugatti", model:"Chiron", years:"2016–2024", type:"Hypercar", power:"1,479 hp", tag:"Hypercar", imageQuery:"Bugatti Chiron" },
  { brand:"Tesla", model:"Model S Plaid", years:"2021–hozirgacha", type:"Electric sedan", power:"1,020 hp", tag:"Electric", imageQuery:"Tesla Model S Plaid" }
];

const mime = { ".html":"text/html; charset=utf-8", ".css":"text/css; charset=utf-8", ".js":"text/javascript; charset=utf-8", ".svg":"image/svg+xml", ".json":"application/json", ".png":"image/png", ".jpg":"image/jpeg", ".webp":"image/webp" };

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url || "/", `http://${req.headers.host || "localhost"}`);
  if (url.pathname.startsWith("/api/")) {
    if (req.method === "OPTIONS") { res.writeHead(204, { "Access-Control-Allow-Origin": `http://${req.headers.host}`, "Access-Control-Allow-Headers":"Content-Type", "Access-Control-Allow-Methods":"GET,POST,DELETE,OPTIONS" }); return res.end(); }
    if (url.pathname === "/api/health") return send(res, 200, { ok: true, service: "AUTOX API" });
    if (url.pathname === "/api/cars" && req.method === "GET") return send(res, 200, catalog);
    if (url.pathname === "/api/auth/register" && req.method === "POST") {
      if (!rateLimit(req, res)) return;
      try {
        const body = await readBody(req);
        const name = String(body.name || "").trim();
        const email = String(body.email || "").trim().toLowerCase();
        const password = String(body.password || "");
        if (name.length < 2 || name.length > 50) return send(res, 400, { error: "Ism 2–50 belgi bo'lishi kerak." });
        if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) return send(res, 400, { error: "Email manzili noto'g'ri." });
        if (password.length < 8) return send(res, 400, { error: "Parol kamida 8 belgidan iborat bo'lishi kerak." });
        const store = readStore();
        if (store.users.some(u => u.email === email)) return send(res, 409, { error: "Bu email bilan hisob mavjud." });
        const credentials = hashPassword(password);
        const user = { id: crypto.randomUUID(), name, email, ...credentials, passwordHash: credentials.hash, role: ADMIN_EMAIL && email === ADMIN_EMAIL ? "admin" : "user", createdAt: new Date().toISOString() };
        delete user.hash;
        store.users.push(user); writeStore(store);
        return send(res, 201, { user: publicUser(user) }, { "Set-Cookie": createSession(user.id) });
      } catch (e) { return send(res, 400, { error: e.message || "So'rov xatosi." }); }
    }
    if (url.pathname === "/api/auth/login" && req.method === "POST") {
      if (!rateLimit(req, res)) return;
      try {
        const body = await readBody(req);
        const email = String(body.email || "").trim().toLowerCase();
        const password = String(body.password || "");
        const store = readStore();
        const user = store.users.find(u => u.email === email);
        if (!user || !verifyPassword(password, user)) return send(res, 401, { error: "Email yoki parol noto'g'ri." });
        return send(res, 200, { user: publicUser(user) }, { "Set-Cookie": createSession(user.id) });
      } catch (e) { return send(res, 400, { error: e.message || "So'rov xatosi." }); }
    }
    if (url.pathname === "/api/auth/me" && req.method === "GET") {
      const user = getUser(req);
      return user ? send(res, 200, { user: publicUser(user) }) : send(res, 401, { error: "Kirish talab qilinadi." });
    }
    if (url.pathname === "/api/auth/logout" && req.method === "POST") {
      const token = parseCookies(req).autox_session;
      if (token) sessions.delete(token);
      return send(res, 200, { ok: true }, { "Set-Cookie": "autox_session=; HttpOnly; SameSite=Strict; Path=/; Max-Age=0" });
    }
    if (url.pathname === "/api/builds" && req.method === "GET") {
      const user = getUser(req);
      if (!user) return send(res, 401, { error: "Saqlangan konfiguratsiyalar uchun tizimga kiring." });
      const store = readStore();
      return send(res, 200, store.builds.filter(b => b.userId === user.id).sort((a,b) => b.createdAt.localeCompare(a.createdAt)));
    }
    if (url.pathname === "/api/builds" && req.method === "POST") {
      const user = getUser(req);
      if (!user) return send(res, 401, { error: "Konfiguratsiyani saqlash uchun tizimga kiring." });
      try {
        const body = await readBody(req);
        const car = catalog.find(c => c.brand === body.brand && c.model === body.model);
        if (!car) return send(res, 400, { error: "Avtomobil katalogdan topilmadi." });
        const build = { id: crypto.randomUUID(), userId: user.id, brand: car.brand, model: car.model, imageQuery: car.imageQuery, options: body.options || {}, name: String(body.name || `${car.brand} ${car.model}`).slice(0, 70), createdAt: new Date().toISOString() };
        const store = readStore(); store.builds.push(build); writeStore(store);
        return send(res, 201, build);
      } catch (e) { return send(res, 400, { error: e.message || "Saqlashda xatolik." }); }
    }
    if (url.pathname.startsWith("/api/builds/") && req.method === "DELETE") {
      const user = getUser(req);
      if (!user) return send(res, 401, { error: "Tizimga kiring." });
      const id = url.pathname.split("/").pop();
      const store = readStore(); store.builds = store.builds.filter(b => !(b.id === id && b.userId === user.id)); writeStore(store);
      return send(res, 200, { ok: true });
    }
    return send(res, 404, { error: "API endpoint topilmadi." });
  }

  let filePath = path.join(PUBLIC, decodeURIComponent(url.pathname === "/" ? "/index.html" : url.pathname));
  if (!filePath.startsWith(PUBLIC)) { res.writeHead(403); return res.end("Forbidden"); }
  if (!fs.existsSync(filePath) || fs.statSync(filePath).isDirectory()) filePath = path.join(PUBLIC, "index.html");
  const ext = path.extname(filePath);
  res.writeHead(200, { "Content-Type": mime[ext] || "application/octet-stream", "X-Content-Type-Options":"nosniff", "Referrer-Policy":"strict-origin-when-cross-origin" });
  fs.createReadStream(filePath).pipe(res);
});

server.listen(PORT, () => console.log(`AUTOX running: http://localhost:${PORT}`));
