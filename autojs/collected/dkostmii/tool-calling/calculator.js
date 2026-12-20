/**
 * AI Calculator Demo — ручний режим Tool Calling з Google Gemini (Vercel AI SDK)
 *
 * Tools визначені БЕЗ execute — SDK не виконує їх автоматично.
 * Ми самі обробляємо кожен tool call у циклі, виводимо кроки в консоль,
 * і передаємо результат назад моделі.
 */

import "dotenv/config";
import { createGoogleGenerativeAI } from "@ai-sdk/google";
import { generateText, tool } from "ai";
import { z } from "zod";
import * as readline from "node:readline/promises";

// --- Налаштування провайдера ---

const google = createGoogleGenerativeAI({
  apiKey: process.env.GOOGLE_API_KEY,
});

const MODEL = "gemini-3-flash-preview";

// --- Функції-інструменти ---

/** Додає два числа */
function add(a, b) {
  return a + b;
}

/** Віднімає друге число від першого */
function subtract(a, b) {
  return a - b;
}

/** Множить два числа */
function multiply(a, b) {
  return a * b;
}

/** Ділить перше число на друге */
function divide(a, b) {
  if (b === 0) {
    throw new Error("Ділення на нуль неможливе!");
  }
  return a / b;
}

// Словник функцій для ручного виклику
const calculatorFunctions = { add, subtract, multiply, divide };

// Схема параметрів (спільна для всіх 4 інструментів)
const twoNumbersSchema = z.object({
  a: z.number().describe("Перше число"),
  b: z.number().describe("Друге число"),
});

// Інструменти БЕЗ execute — для ручного режиму
const calculatorTools = {
  add: tool({
    description:
      "Додає два числа. Використовуй коли потрібно знайти суму.",
    parameters: twoNumbersSchema,
  }),
  subtract: tool({
    description:
      "Віднімає друге число від першого. Використовуй для різниці.",
    parameters: twoNumbersSchema,
  }),
  multiply: tool({
    description: "Множить два числа. Використовуй для добутку.",
    parameters: twoNumbersSchema,
  }),
  divide: tool({
    description:
      "Ділить перше число на друге. Використовуй для частки. Повертає помилку якщо b=0.",
    parameters: twoNumbersSchema,
  }),
};

// --- Ручний цикл Tool Calling ---

/**
 * Обробляє запит користувача з покроковим виводом tool calls.
 * Коли tool не має execute, generateText завершується з finishReason === "tool-calls".
 * Ми виконуємо функції вручну і відправляємо результат назад.
 */
async function processMessage(messages, userMessage) {
  messages.push({ role: "user", content: userMessage });

  const maxSteps = 10;

  for (let step = 0; step < maxSteps; step++) {
    const result = await generateText({
      model: google(MODEL),
      messages,
      tools: calculatorTools,
    });

    // Додаємо відповідь моделі до історії (зберігає thought_signature)
    messages.push(...result.response.messages);

    // Якщо модель не викликає інструменти — повертаємо текст
    if (!result.toolCalls || result.toolCalls.length === 0) {
      return result.text;
    }

    // Обробляємо кожен виклик інструменту вручну
    const toolResults = [];

    for (const toolCall of result.toolCalls) {
      const { toolName, args, toolCallId } = toolCall;

      let toolResult;
      try {
        const argsStr = Object.entries(args ?? {})
          .map(([k, v]) => `${k}=${v}`)
          .join(", ");

        console.log(`\n🔧 Модель викликає: ${toolName}(${argsStr})`);

        if (!(toolName in calculatorFunctions)) {
          throw new Error(`Невідома функція: ${toolName}`);
        }
        const fnResult = calculatorFunctions[toolName](args.a, args.b);
        console.log(`📊 Результат функції: ${fnResult}`);
        toolResult = { result: fnResult };
      } catch (e) {
        console.log(`❌ Помилка: ${e.message}`);
        toolResult = { error: e.message };
      }

      toolResults.push({
        type: "tool-result",
        toolCallId,
        toolName,
        result: JSON.stringify(toolResult),
      });
    }

    // Відправляємо результати інструментів назад моделі
    messages.push({ role: "tool", content: toolResults });
  }

  return "Досягнуто максимальну кількість кроків.";
}

// --- Інтерактивний цикл ---

async function main() {
  console.log("╔══════════════════════════════════════╗");
  console.log("║  AI Calculator — Tool Calling Demo   ║");
  console.log("╚══════════════════════════════════════╝");
  console.log("\nВведіть математичний запит або 'exit' для виходу.\n");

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

    try {
      const answer = await processMessage(messages, userInput);
      console.log(`\n🤖 AI: ${answer}`);
    } catch (e) {
      console.log(`\n❌ Помилка: ${e.message}`);
    }

    console.log("\n" + "─".repeat(36));
  }

  rl.close();
}

main();
