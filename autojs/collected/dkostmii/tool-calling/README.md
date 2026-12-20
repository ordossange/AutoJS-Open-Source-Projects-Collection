# 🧮 AI Calculator Demo — Tool Calling з Google Gemini

Демонстраційний проєкт для лекції **"AI Tool Calling Deep Dive"**. Показує, як працює **Function Calling (Tool Use)** на прикладі AI-калькулятора, побудованого на Google Gemini з використанням **Vercel AI SDK**.

AI-модель аналізує запит природною мовою, обирає потрібну математичну функцію, передає параметри — і повертає результат у зрозумілій формі.

## Передумови

- Node.js 18+
- Акаунт [Google AI Studio](https://aistudio.google.com/)
- API ключ Google AI

## Як отримати API ключ

1. Зайдіть на [Google AI Studio](https://aistudio.google.com/)
2. Натисніть **"Get API Key"**
3. Створіть новий ключ або використайте існуючий
4. Скопіюйте ключ

## Встановлення

```bash
# Клонування
git clone <repo>
cd ai-calculator-demo

# Залежності
npm install

# API ключ
cp .env.example .env
# Відредагуйте .env і вставте свій GOOGLE_API_KEY
```

## Запуск

```bash
# Ручний режим (покроковий — для навчання)
node calculator.js

# Автоматичний режим
node calculator_auto.js
```

## Приклади запитів

- `Скільки буде 15 + 27?`
- `Помнож 12 на 8`
- `Поділи 100 на 3`
- `Скільки буде 25 * 4 + 10?` (multi-step)
- `Відніми 42 від 100`
- `Поділи 10 на 0` (обробка помилки)
- `Додай 3.14 і 2.71`

## Як це працює

```
Користувач → Запит → Gemini → toolCall JSON → Ваш код → Результат → Gemini → Відповідь
```

1. Користувач вводить запит природною мовою
2. Gemini аналізує запит і генерує `toolCall` з назвою функції та параметрами
3. Ваш код виконує відповідну JavaScript-функцію
4. Результат відправляється назад моделі
5. Gemini формує фінальну відповідь для користувача

## Структура проєкту

| Файл | Опис |
|---|---|
| `CLAUDE.md` | Інструкції для Claude Code |
| `README.md` | Документація проєкту |
| `package.json` | Залежності Node.js |
| `.env.example` | Шаблон для API ключа |
| `calculator.js` | Ручний режим — покроковий Tool Calling |
| `calculator_auto.js` | Автоматичний режим — Gemini сам викликає функції |

## Технології

- **Node.js 18+**
- **[Vercel AI SDK](https://sdk.vercel.ai/)** (`ai`) — уніфікований інтерфейс для AI-моделей
- **[@ai-sdk/google](https://sdk.vercel.ai/providers/ai-sdk-providers/google-generative-ai)** — провайдер Google Gemini
- **[Zod](https://zod.dev/)** — валідація схем параметрів інструментів
- **Модель**: `gemini-3-flash-preview`

## Корисні посилання

- [Google AI Studio](https://aistudio.google.com/)
- [Vercel AI SDK — Tool Calling](https://sdk.vercel.ai/docs/ai-sdk-core/tools-and-tool-calling)
- [Vercel AI SDK — Google Provider](https://sdk.vercel.ai/providers/ai-sdk-providers/google-generative-ai)
