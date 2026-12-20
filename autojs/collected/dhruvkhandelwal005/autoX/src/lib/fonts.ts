import fs from "node:fs";
import os from "node:os";
import path from "node:path";

// On Vercel the server has no fonts. Point fontconfig at the bundled Arimo font.
if (process.env.VERCEL) {
  const fontsDir = path.join(process.cwd(), "fonts");
  const confDir = path.join(os.tmpdir(), "fontconfig");
  const cacheDir = path.join(os.tmpdir(), "fontconfig-cache");
  const confFile = path.join(confDir, "fonts.conf");

  fs.mkdirSync(confDir, { recursive: true });
  fs.mkdirSync(cacheDir, { recursive: true });
  fs.writeFileSync(
    confFile,
    `<?xml version="1.0"?>
<!DOCTYPE fontconfig SYSTEM "fonts.dtd">
<fontconfig>
  <dir>${fontsDir}</dir>
  <cachedir>${cacheDir}</cachedir>
  <alias binding="same"><family>Arial</family><prefer><family>Arimo</family></prefer></alias>
  <alias binding="same"><family>Helvetica</family><prefer><family>Arimo</family></prefer></alias>
  <alias binding="same"><family>sans-serif</family><prefer><family>Arimo</family></prefer></alias>
</fontconfig>`
  );

  process.env.FONTCONFIG_PATH = confDir;
  process.env.FONTCONFIG_FILE = confFile;
}

export {};