const http = require("http");
const { URL } = require("url");

const args = parseArgs(process.argv.slice(2));
const PORT = Number(args.port || 3000);
const DEVICE_ID = args.deviceId || "android-device-1";
const TIMEOUT_MS = Number(args.timeoutMs || 60000);
const command = {
  id: `${Date.now()}-${Math.random().toString(16).slice(2, 8)}`,
  createdAt: new Date().toISOString(),
  payload: {
    x: args.x !== undefined ? Number(args.x) : 540,
    y: args.y !== undefined ? Number(args.y) : 1200,
  },
};

let commandDelivered = false;
let finished = false;
let timeoutHandle = null;

function parseArgs(argv) {
  const result = {};

  for (let i = 0; i < argv.length; i++) {
    const item = argv[i];
    if (!item.startsWith("--")) {
      continue;
    }

    const key = item.slice(2);
    const next = argv[i + 1];
    if (next && !next.startsWith("--")) {
      result[key] = next;
      i += 1;
    } else {
      result[key] = true;
    }
  }

  return result;
}

function readJson(req) {
  return new Promise((resolve, reject) => {
    let raw = "";

    req.on("data", chunk => {
      raw += chunk;
    });

    req.on("end", () => {
      if (!raw) {
        resolve({});
        return;
      }

      try {
        resolve(JSON.parse(raw));
      } catch (error) {
        reject(error);
      }
    });

    req.on("error", reject);
  });
}

function writeJson(res, statusCode, body) {
  res.writeHead(statusCode, { "Content-Type": "application/json; charset=utf-8" });
  res.end(JSON.stringify(body));
}

function finishSuccess(clipboard) {
  if (finished) {
    return;
  }

  finished = true;
  clearTimeout(timeoutHandle);
  console.log(clipboard || "");
  server.close(() => process.exit(0));
}

function finishError(message) {
  if (finished) {
    return;
  }

  finished = true;
  clearTimeout(timeoutHandle);
  console.error(message);
  server.close(() => process.exit(1));
}

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url, `http://${req.headers.host}`);

  if (req.method === "GET" && url.pathname === "/health") {
    writeJson(res, 200, { ok: true, now: new Date().toISOString() });
    return;
  }

  if (req.method === "GET" && url.pathname === "/interrupt/next") {
    const deviceId = url.searchParams.get("deviceId") || "android-device-1";

    if (deviceId !== DEVICE_ID) {
      writeJson(res, 200, { ok: true, pending: false, command: null });
      return;
    }

    if (commandDelivered) {
      writeJson(res, 200, { ok: true, pending: false, command: null });
      return;
    }

    commandDelivered = true;
    writeJson(res, 200, { ok: true, pending: true, command });
    return;
  }

  if (req.method === "POST" && url.pathname === "/clipboard") {
    try {
      const body = await readJson(req);

      if (body.deviceId !== DEVICE_ID) {
        writeJson(res, 400, { ok: false, error: "deviceId mismatch" });
        return;
      }

      if (body.commandId !== command.id) {
        writeJson(res, 400, { ok: false, error: "commandId mismatch" });
        return;
      }

      writeJson(res, 200, { ok: true });
      finishSuccess(body.clipboard);
    } catch (error) {
      writeJson(res, 400, { ok: false, error: error.message });
    }
    return;
  }

  writeJson(res, 404, { ok: false, error: "Not Found" });
});

timeoutHandle = setTimeout(() => {
  finishError(`timed out after ${TIMEOUT_MS}ms waiting for Auto.js result`);
}, TIMEOUT_MS);

server.listen(PORT, "0.0.0.0", () => {
  console.error(
    `waiting for Auto.js device=${DEVICE_ID} port=${PORT} timeoutMs=${TIMEOUT_MS} commandId=${command.id}`
  );
});
