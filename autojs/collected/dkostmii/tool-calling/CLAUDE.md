# AI Calculator Demo — Tool Calling з Google Gemini

## Огляд проєкту

Це демонстраційний проєкт для лекції **"AI Tool Calling Deep Dive"**. Проєкт показує, як працює Function Calling (Tool Use) на прикладі AI-калькулятора, побудованого на **Google Gemini** з використанням **Python** і бібліотеки **google-genai**.

Студенти побачать, як AI-модель може "викликати" математичні функції, передаючи їм параметри, отримані з природної мови.

## Технології

- **Python 3.11+**
- **google-genai** (Google AI Python SDK)
- **Google AI Studio** для отримання API ключа
- **Модель**: `gemini-3-flash-preview`

## Структура проєкту

```
ai-calculator-demo/
├── CLAUDE.md          # Цей файл
├── README.md          # Інструкція для студентів
├── requirements.txt   # Залежності
├── .env.example       # Шаблон для API ключа
├── calculator.py      # Основний файл демо
└── calculator_auto.py # Версія з автоматичним виконанням функцій
```

## Завдання для Claude Code

### 1. Ініціалізація проєкту

Створи структуру проєкту як описано вище.

### 2. requirements.txt

```
google-genai>=1.0.0
python-dotenv>=1.0.0
```

### 3. .env.example

```
GOOGLE_API_KEY=your_api_key_here
```

### 4. calculator.py — Основний демо-файл

Створи файл `calculator.py` із наступною логікою:

#### 4.1. Визначення функцій-інструментів

Створи **4 чисті Python-функції**, які будуть використовуватися як інструменти:

```python
def add(a: float, b: float) -> float:
    """Додає два числа. Використовуй коли потрібно знайти суму."""
    return a + b

def subtract(a: float, b: float) -> float:
    """Віднімає друге число від першого. Використовуй для різниці."""
    return a - b

def multiply(a: float, b: float) -> float:
    """Множить два числа. Використовуй для добутку."""
    return a * b

def divide(a: float, b: float) -> float:
    """Ділить перше число на друге. Використовуй для частки. Повертає помилку якщо b=0."""
    if b == 0:
        raise ValueError("Ділення на нуль неможливе!")
    return a / b
```

**Важливо**: docstring кожної функції — це description для моделі. Google GenAI автоматично використовує їх.

#### 4.2. Налаштування клієнта

```python
from google import genai
from dotenv import load_dotenv
import os

load_dotenv()

client = genai.Client(api_key=os.getenv("GOOGLE_API_KEY"))
```

#### 4.3. Ручний цикл Tool Calling (для демонстрації)

Реалізуй **ручний цикл** (без automatic_function_calling), щоб показати кожен крок:

1. Відправити повідомлення з tools
2. Отримати відповідь — перевірити чи є `function_call` в `response.candidates[0].content.parts`
3. Якщо є function_call:
   - Вивести в консоль: яку функцію модель обрала і з якими параметрами
   - Виконати відповідну функцію з словника `{name: callable}`
   - Обернути результат у `types.FunctionResponse`
   - Відправити результат назад моделі
4. Якщо немає function_call — вивести текстову відповідь

**Формат виводу в консоль** (для наочності на лекції):

```
╔══════════════════════════════════════╗
║  AI Calculator — Tool Calling Demo  ║
╚══════════════════════════════════════╝

Ви: Скільки буде 25 помножити на 4?

🔧 Модель викликає: multiply(a=25.0, b=4.0)
📊 Результат функції: 100.0

🤖 AI: 25 помножити на 4 дорівнює 100.

────────────────────────────────────
Ви: Поділи 10 на 0

🔧 Модель викликає: divide(a=10.0, b=0.0)
❌ Помилка: Ділення на нуль неможливе!

🤖 AI: На жаль, ділення на нуль неможливе.
```

#### 4.4. Інтерактивний цикл

Зроби `while True` цикл з `input()` для інтерактивної демонстрації. Вихід по команді `exit` або `quit`.

Зберігай історію чату для multi-turn розмов (використовуй `client.chats.create()` для автоматичного управління історією).

#### 4.5. Обробка помилок

- Обробляй `ValueError` від divide (ділення на 0) — повертай помилку як текст у FunctionResponse
- Обробляй `KeyError` якщо модель викличе неіснуючу функцію
- Обробляй мережеві помилки (`google.genai.errors` або загальні Exception)
- Ніколи не крашни програму — завжди виводь зрозуміле повідомлення

### 5. calculator_auto.py — Автоматичний режим

Створи спрощену версію, яка використовує **automatic_function_calling** від Gemini:

```python
config = types.GenerateContentConfig(
    tools=[calculator_tools],
    automatic_function_calling=types.AutomaticFunctionCallingConfig(
        disable=False
    ),
)
```

Ця версія показує, що Gemini може автоматично викликати функції без ручного циклу. Корисно для порівняння з ручним підходом.

### 6. README.md

Створи README.md **українською** з наступними розділами:

#### Заголовок
```
# 🧮 AI Calculator Demo — Tool Calling з Google Gemini
```

#### Опис
Коротко: що це, навіщо, що демонструє (Function Calling / Tool Use).

#### Передумови
- Python 3.11+
- Акаунт Google AI Studio (https://aistudio.google.com/)
- API ключ Google AI

#### Як отримати API ключ
Крок за кроком:
1. Зайти на https://aistudio.google.com/
2. Натиснути "Get API Key"
3. Створити новий ключ або використати існуючий
4. Скопіювати ключ

#### Встановлення
```bash
# Клонування
git clone <repo>
cd ai-calculator-demo

# Віртуальне середовище
python -m venv venv
source venv/bin/activate  # Linux/Mac
# або venv\Scripts\activate  # Windows

# Залежності
pip install -r requirements.txt

# API ключ
cp .env.example .env
# Відредагуй .env і встав свій GOOGLE_API_KEY
```

#### Запуск
```bash
# Ручний режим (покроковий — для навчання)
python calculator.py

# Автоматичний режим
python calculator_auto.py
```

#### Приклади запитів
Наведи 5-7 прикладів:
- "Скільки буде 15 + 27?"
- "Помнож 12 на 8"
- "Поділи 100 на 3"
- "Скільки буде 25 * 4 + 10?" (multi-step)
- "Відніми 42 від 100"
- "Поділи 10 на 0" (обробка помилки)

#### Як це працює
Коротка схема циклу:
```
Користувач → Запит → Gemini → function_call JSON → Ваш код → Результат → Gemini → Відповідь
```

#### Структура проєкту
Таблиця з описом файлів.

#### Корисні посилання
- Google AI Studio: https://aistudio.google.com/
- Google GenAI Python SDK: https://github.com/google/genai-python
- Документація Gemini Tool Use

## Стиль коду

- Використовуй **type hints** для всіх функцій
- Коментарі **українською** мовою
- Використовуй **f-strings** для форматування
- Назви змінних — англійською, коментарі — українською
- Дотримуйся PEP 8
- Використовуй емодзі у виводі в консоль для наочності (🔧, 📊, 🤖, ❌, ✅)

## Важливі нюанси для реалізації

1. **google-genai vs google-generativeai**: використовуй НОВИЙ SDK `google-genai` (пакет `google-genai`), а НЕ старий `google-generativeai`. Імпорт: `from google import genai`.

2. **Автоматичне визначення tool schema**: `google-genai` автоматично створює schema з Python-функцій (назва, docstring, type hints). Не потрібно вручну писати JSON Schema.

3. **Chat API**: використовуй `client.chats.create()` для управління історією розмови. Це спрощує multi-turn.

4. **Модель**: використовуй `gemini-3-flash-preview` — вона швидка і добре підтримує tool calling.

5. **Error handling в tools**: якщо функція кидає виключення, лови його і повертай текст помилки як FunctionResponse, а не крашни програму. Модель зможе пояснити помилку користувачу.
