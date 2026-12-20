import requests
import json


OLLAMA_URL = "http://localhost:11434/api/generate"


def clean_code(text):

    text = text.replace("```python", "")
    text = text.replace("```", "")

    return text.strip()


def ask_llm(prompt):

    full_prompt = f"""
You are an expert Python developer.

ONLY return executable Python code.

DO NOT explain anything.
DO NOT use markdown.
DO NOT use triple backticks.
DO NOT write comments outside code.

Task:
{prompt}
"""

    payload = {
        "model": "llama3",
        "prompt": full_prompt,
        "stream": False
    }

    try:

        response = requests.post(
            OLLAMA_URL,
            json=payload
        )

        data = response.json()

        raw_output = data.get("response", "")

        cleaned = clean_code(raw_output)

        return cleaned

    except Exception as e:

        return f'print("LLM ERROR: {e}")'