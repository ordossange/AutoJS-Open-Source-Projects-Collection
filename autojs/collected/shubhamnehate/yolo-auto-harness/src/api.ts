import * as https from "https";

export interface ChatMessage {
  role: "system" | "user" | "assistant";
  content: string;
}

const API_URL = "https://yolo-auto.com/v1/chat/completions";
const MODEL = "qwen3.8-27b";

export function streamChatCompletion(
  apiKey: string,
  messages: ChatMessage[],
  onToken: (token: string) => void,
  signal: AbortSignal
): Promise<void> {
  return new Promise((resolve, reject) => {
    const body = JSON.stringify({
      model: MODEL,
      messages,
      stream: true,
    });

    const req = https.request(
      API_URL,
      {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${apiKey}`,
          "Content-Length": Buffer.byteLength(body),
        },
      },
      (res) => {
        if (res.statusCode && res.statusCode >= 400) {
          let errBody = "";
          res.setEncoding("utf8");
          res.on("data", (chunk) => (errBody += chunk));
          res.on("end", () =>
            reject(new Error(`Yolo-Auto API error ${res.statusCode}: ${errBody}`))
          );
          return;
        }

        res.setEncoding("utf8");
        let buffer = "";
        res.on("data", (chunk: string) => {
          buffer += chunk;
          const lines = buffer.split("\n");
          buffer = lines.pop() ?? "";
          for (const line of lines) {
            const trimmed = line.trim();
            if (!trimmed.startsWith("data:")) {
              continue;
            }
            const data = trimmed.slice("data:".length).trim();
            if (data === "[DONE]") {
              continue;
            }
            try {
              const json = JSON.parse(data);
              const delta = json.choices?.[0]?.delta?.content;
              if (delta) {
                onToken(delta);
              }
            } catch {
              // ignore malformed SSE chunk
            }
          }
        });
        res.on("end", () => resolve());
        res.on("error", reject);
      }
    );

    req.on("error", (err) => {
      if (!signal.aborted) {
        reject(err);
      }
    });

    signal.addEventListener("abort", () => req.destroy());

    req.write(body);
    req.end();
  });
}

export async function completeChat(
  apiKey: string,
  messages: ChatMessage[],
  signal: AbortSignal
): Promise<string> {
  let text = "";
  await streamChatCompletion(apiKey, messages, (token) => (text += token), signal);
  return text;
}
