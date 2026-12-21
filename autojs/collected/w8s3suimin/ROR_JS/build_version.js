const fs = require('fs');
const path = require('path');
const crypto = require('crypto');

const appDir = path.join(__dirname, 'App');
const projectJsonPath = path.join(appDir, 'project.json');
const patchNotePath = path.join(appDir, 'PatchNote.md');
const versionJsonPath = path.join(appDir, 'version.json');

// Read version from project.json
const projectData = JSON.parse(fs.readFileSync(projectJsonPath, 'utf8'));
const currentVersion = projectData.versionName;

// Read changelog from PatchNote.md
const patchContent = fs.readFileSync(patchNotePath, 'utf8');
const versionHeader = `## 🚀 v${currentVersion}`;
let changelog = [];
const lines = patchContent.split(/\r?\n/);
let capture = false;
for (const line of lines) {
    if (line.startsWith('## 🚀 v')) {
        if (line.includes(currentVersion)) {
            capture = true;
            continue;
        } else if (capture) {
            break; // hit next version
        }
    }
    if (capture) {
        if (line.trim().startsWith('- ')) {
            changelog.push(line.trim());
        }
    }
}

function getFiles(dir, fileList = []) {
    const files = fs.readdirSync(dir);
    for (const file of files) {
        const fullPath = path.join(dir, file);
        if (fs.statSync(fullPath).isDirectory()) {
            if (file !== 'Config' && file !== '.git') {
                getFiles(fullPath, fileList);
            }
        } else {
            fileList.push(fullPath);
        }
    }
    return fileList;
}

const allFiles = getFiles(appDir);
const relFiles = [];
const hashes = {};

for (const f of allFiles) {
    const relPath = path.relative(appDir, f).replace(/\\/g, '/');
    if (relPath === 'version.json') {
        relFiles.push(relPath);
        continue;
    }
    relFiles.push(relPath);
    
    // Calculate MD5
    let fileBuf = fs.readFileSync(f);
    // Convert CRLF to LF for text files
    const ext = path.extname(f).toLowerCase();
    if (['.js', '.json', '.md'].includes(ext)) {
        let content = fileBuf.toString('utf8');
        content = content.replace(/\r\n/g, '\n');
        fileBuf = Buffer.from(content, 'utf8');
    }
    const hash = crypto.createHash('md5').update(fileBuf).digest('hex');
    hashes[relPath] = hash;
}

const versionData = {
    version: currentVersion,
    changelog: changelog.join('\n'),
    files: relFiles.sort(),
    hashes: hashes
};

fs.writeFileSync(versionJsonPath, JSON.stringify(versionData, null, 2), 'utf-8');
console.log(`version.json generated successfully for v${currentVersion}`);

