const childProcess = require("child_process");
const fs = require("fs");
const path = require("path");

const androidDumpPath = "/sdcard/ui_dump_formatted_temp.xml";
const outputDirectory = path.join(__dirname, "UI Dump Formatted");
const formattedDumpPath = path.join(outputDirectory, "currentAndroidUI-formatted.txt");

function decodeXml(value) {
  return value
    .replace(/&quot;/g, '"')
    .replace(/&apos;/g, "'")
    .replace(/&lt;/g, "<")
    .replace(/&gt;/g, ">")
    .replace(/&amp;/g, "&")
    .replace(/&#(\d+);/g, (_, code) => String.fromCodePoint(Number(code)))
    .replace(/&#x([\da-f]+);/gi, (_, code) => String.fromCodePoint(parseInt(code, 16)));
}

function getAttributes(nodeXml) {
  const attributes = {};
  const attributePattern = /([\w-]+)="([^"]*)"/g;
  let match;

  while ((match = attributePattern.exec(nodeXml)) !== null) {
    attributes[match[1]] = decodeXml(match[2]);
  }

  return attributes;
}

function parseNodes(xml) {
  const nodes = [];
  const nodePattern = /<node\b[^>]*>/g;
  let match;

  while ((match = nodePattern.exec(xml)) !== null) {
    const attributes = getAttributes(match[0]);
    const boundsMatch = (attributes.bounds || "").match(/\[(\d+),(\d+)\]\[(\d+),(\d+)\]/);

    if (boundsMatch) {
      const left = Number(boundsMatch[1]);
      const top = Number(boundsMatch[2]);
      const right = Number(boundsMatch[3]);
      const bottom = Number(boundsMatch[4]);

      attributes.left = left;
      attributes.top = top;
      attributes.right = right;
      attributes.bottom = bottom;
      attributes.centerX = Math.round((left + right) / 2);
      attributes.centerY = Math.round((top + bottom) / 2);
    }

    nodes.push(attributes);
  }

  return nodes;
}

function hasValue(node, name) {
  return node[name] === "true";
}

function nodeLine(node, index) {
  let line = String(index);

  if (node.class) line += " | CLASS=[" + node.class + "]";
  if (node.text) line += " | TEXT=[" + node.text + "]";
  if (node["content-desc"]) line += " | DESC=[" + node["content-desc"] + "]";
  if (node["resource-id"]) line += " | ID=[" + node["resource-id"] + "]";

  line += " | BOUNDS=[" + node.left + "," + node.top + "," + node.right + "," + node.bottom + "]";
  line += " | CENTER=[" + node.centerX + "," + node.centerY + "]";

  return line;
}

function appendCategory(output, title, nodes) {
  output += "\n========================================\n";
  output += title + " : " + nodes.length + "\n";
  output += "========================================\n\n";

  for (let i = 0; i < nodes.length; i++) {
    output += nodeLine(nodes[i], i) + "\n\n";
  }

  return output;
}

function createFormattedDump(xml) {
  const nodes = parseNodes(xml);
  const packageMatch = xml.match(/<node\b[^>]*\bpackage="([^"]*)"/);
  const packageName = packageMatch ? decodeXml(packageMatch[1]) : "unknown";
  let output = "========================================\n";
  output += "AUTOJS6 UI ELEMENT DUMP\n";
  output += "========================================\n\n";
  output += "Package: " + packageName + "\n\n";

  output = appendCategory(
    output,
    "CLICKABLE ELEMENTS",
    nodes.filter((node) => hasValue(node, "clickable")),
  );
  output = appendCategory(
    output,
    "INPUT ELEMENTS",
    nodes.filter((node) => node.class === "android.widget.EditText" || hasValue(node, "editable")),
  );
  output = appendCategory(
    output,
    "SCROLLABLE ELEMENTS",
    nodes.filter((node) => hasValue(node, "scrollable")),
  );
  output = appendCategory(
    output,
    "CHECKABLE ELEMENTS",
    nodes.filter((node) => hasValue(node, "checkable")),
  );
  output = appendCategory(
    output,
    "FOCUSABLE ELEMENTS",
    nodes.filter((node) => hasValue(node, "focusable")),
  );
  output = appendCategory(
    output,
    "ENABLED ELEMENTS",
    nodes.filter((node) => hasValue(node, "enabled")),
  );

  output += "\n========================================\n";
  output += "END OF UI DUMP\n";
  output += "========================================\n";

  return output;
}

try {
  fs.mkdirSync(outputDirectory, { recursive: true });
  childProcess.execFileSync("adb", ["shell", "rm", "-f", androidDumpPath], { stdio: "ignore" });
  childProcess.execFileSync("adb", ["shell", "uiautomator", "dump", androidDumpPath], { stdio: "inherit" });

  const xml = childProcess.execFileSync("adb", ["exec-out", "cat", androidDumpPath], { encoding: "utf8" });
  childProcess.execFileSync("adb", ["shell", "rm", androidDumpPath], { stdio: "ignore" });
  fs.writeFileSync(formattedDumpPath, createFormattedDump(xml), "utf8");

  console.log("Formatted UI dump saved to " + formattedDumpPath);
} catch (error) {
  console.error("Unable to dump the Android UI. Make sure ADB is installed and the device is connected.");
  process.exitCode = 1;
}
