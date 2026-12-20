const childProcess = require("child_process");
const fs = require("fs");
const path = require("path");

const androidDumpPath = "/sdcard/ui_dump_temp.xml";
const outputDirectory = path.join(__dirname, "UI Dump");
const readableXmlPath = path.join(outputDirectory, "currentAndroidUI-readable.xml");
const htmlPath = path.join(outputDirectory, "currentAndroidUI.html");

function formatXml(xml) {
  const tokens = xml.replace(/>\s*</g, "><").match(/<[^>]+>|[^<]+/g) || [];
  let depth = 0;
  const lines = [];

  for (const token of tokens) {
    if (!token.trim()) {
      continue;
    }

    if (token.startsWith("</")) {
      depth--;
    }

    lines.push("  ".repeat(Math.max(depth, 0)) + token.trim());

    if (token.startsWith("<") && !token.startsWith("</") && !token.startsWith("<?") && !token.startsWith("<!") && !token.endsWith("/>")) {
      depth++;
    }
  }

  return lines.join("\n") + "\n";
}

function escapeHtml(value) {
  return value.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;");
}

try {
  fs.mkdirSync(outputDirectory, { recursive: true });
  childProcess.execFileSync("adb", ["shell", "rm", "-f", androidDumpPath], { stdio: "ignore" });
  childProcess.execFileSync("adb", ["shell", "uiautomator", "dump", androidDumpPath], { stdio: "inherit" });

  const xml = childProcess.execFileSync("adb", ["exec-out", "cat", androidDumpPath], { encoding: "utf8" });
  childProcess.execFileSync("adb", ["shell", "rm", androidDumpPath], { stdio: "ignore" });
  const readableXml = formatXml(xml);
  fs.writeFileSync(readableXmlPath, readableXml, "utf8");
  fs.writeFileSync(
    htmlPath,
    "<!doctype html>\n" +
      '<html><head><meta charset="utf-8"><title>Android UI Dump</title>' +
      "<style>body{font-family:Consolas,monospace;background:#f5f5f5;color:#222;margin:20px}pre{background:#fff;border:1px solid #ccc;padding:16px;white-space:pre-wrap;overflow:auto}</style>" +
      "</head><body><h1>Android UI Dump</h1><pre>" +
      escapeHtml(readableXml) +
      "</pre></body></html>\n",
    "utf8",
  );

  console.log("Readable XML saved to " + readableXmlPath);
  console.log("HTML viewer saved to " + htmlPath);
} catch (error) {
  console.error("Unable to dump the Android UI. Make sure ADB is installed and the device is connected.");
  process.exitCode = 1;
}
