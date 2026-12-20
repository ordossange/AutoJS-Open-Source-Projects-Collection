/**
 * AI Calculator Demo — автоматичний режим Tool Calling з Google Gemini (Vercel AI SDK)
 */

import "dotenv/config";
import { createGoogleGenerativeAI } from "@ai-sdk/google";
import { generateText, tool, stepCountIs } from "ai";
import { z } from "zod";
import * as readline from "node:readline/promises";

// --- Налаштування провайдера ---

const google = createGoogleGenerativeAI({
  apiKey: process.env.GOOGLE_API_KEY,
});

const MODEL = "gemini-3-flash-preview";

// --- Схема параметрів ---

const twoNumbersSchema = z.object({
  a: z.number().describe("Перше число"),
  b: z.number().describe("Друге число"),
});

// --- Інструменти з execute — для автоматичного режиму ---

const calculatorTools = {
  add: tool({
    description:
      "Додає два числа. Використовуй коли потрібно знайти суму.",
    parameters: twoNumbersSchema,
    execute: async ({ a, b }) => a + b,
  }),
  subtract: tool({
    description:
      "Віднімає друге число від першого. Використовуй для різниці.",
    parameters: twoNumbersSchema,
    execute: async ({ a, b }) => a - b,
  }),
  multiply: tool({
    description: "Множить два числа. Використовуй для добутку.",
    parameters: twoNumbersSchema,
    execute: async ({ a, b }) => a * b,
  }),
  divide: tool({
    description:
      "Ділить перше число на друге. Використовуй для частки. Повертає помилку якщо b=0.",
    parameters: twoNumbersSchema,
    execute: async ({ a, b }) => {
      if (b === 0) {
        throw new Error("Ділення на нуль неможливе!");
      }
      return a / b;
    },
  }),
  rangeSum: tool({
    description:
      "Обчислює суму всіх цілих чисел від a до b включно. Використовуй для суми діапазону.",
    parameters: twoNumbersSchema,
    execute: async ({ a, b }) => {
      const start = Math.min(a, b);
      const end = Math.max(a, b);
      return ((end - start + 1) * (start + end)) / 2;
    },
  }),
};

// --- Інтерактивний цикл ---

async function main() {
  console.log("╔══════════════════════════════════════════════╗");
  console.log("║  AI Calculator — Automatic Tool Calling Demo ║");
  console.log("╚══════════════════════════════════════════════╝");
  console.log("\nВведіть математичний запит або 'exit' для виходу.");
  console.log("⚡ Режим: автоматичний виклик функцій\n");

  const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout,
  });

  // Історія повідомлень для multi-turn
  const messages = [];

  while (true) {
    let userInput;
    try {
      userInput = await rl.question("Ви: ");
    } catch {
      break;
    }

    userInput = userInput.trim();
    if (!userInput) continue;
    if (userInput.toLowerCase() === "exit" || userInput.toLowerCase() === "quit") {
      console.log("\n👋 До побачення!");
      break;
    }

    messages.push({ role: "user", content: userInput });

    try {
      // Vercel AI SDK автоматично викликає функції та повертає фінальну відповідь
      const result = await generateText({
        model: google(MODEL),
        messages,
        tools: calculatorTools,
        stopWhen: stepCountIs(10),
      });

      messages.push(...result.response.messages);
      console.log(`\n🤖 AI: ${result.text}`);
    } catch (e) {
      console.log(`\n❌ Помилка: ${e.message}`);
    }

    console.log("\n" + "─".repeat(36));
  }

  rl.close();
}

main();
