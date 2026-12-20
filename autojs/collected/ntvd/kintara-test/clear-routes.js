const fs = require('fs');
const path = require('path');
const ROUTES_DIR = process.env.KINTARA_ROUTES_DIR || './routes';
if (!fs.existsSync(ROUTES_DIR)) { console.log('No routes/ dir.'); process.exit(0); }
const files = fs.readdirSync(ROUTES_DIR).filter(f => f.endsWith('.json'));
for (const f of files) fs.unlinkSync(path.join(ROUTES_DIR, f));
console.log(`Deleted ${files.length} route(s).`);
