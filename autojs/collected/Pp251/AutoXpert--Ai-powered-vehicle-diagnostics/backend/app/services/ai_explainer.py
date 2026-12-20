import json
import os
import re
from typing import Any, Dict, Optional

from google import genai


def _get_client() -> Optional[genai.Client]:
    api_key = os.getenv("GEMINI_API_KEY")
    if not api_key:
        return None
    return genai.Client(api_key=api_key)


FAULT_DB = {
    "P0420": {
        "code": "P0420",
        "title": "Catalyst System Efficiency Below Threshold",
        "description": "The catalytic converter is not performing efficiently enough according to the oxygen sensor readings.",
        "severity": "Medium",
        "causes": [
            "Weak or failing catalytic converter",
            "Faulty oxygen sensor",
            "Exhaust leak",
            "Engine running rich or lean",
        ],
        "recommended_actions": [
            "Inspect oxygen sensor readings",
            "Check for exhaust leaks",
            "Inspect fuel trims and engine condition",
            "Perform proper diagnosis before replacing the catalytic converter",
        ],
        "safe_to_drive": "Usually yes for short distances, but prolonged driving is not ideal.",
        "estimated_cost": "AED 450 - AED 2500",
        "spare_parts": [
            "Catalytic converter",
            "Upstream oxygen sensor",
            "Downstream oxygen sensor",
            "Exhaust gaskets",
        ],
    },
    "P0171": {
        "code": "P0171",
        "title": "System Too Lean (Bank 1)",
        "description": "The engine is getting too much air or not enough fuel on Bank 1.",
        "severity": "Medium",
        "causes": [
            "Vacuum leak",
            "Dirty or failing MAF sensor",
            "Weak fuel pump",
            "Intake leak",
        ],
        "recommended_actions": [
            "Inspect intake and vacuum lines",
            "Check MAF sensor readings",
            "Check fuel pressure",
            "Inspect intake gasket leaks",
        ],
        "safe_to_drive": "Usually yes, but not ideal if the engine hesitates or runs rough.",
        "estimated_cost": "AED 150 - AED 900",
        "spare_parts": [
            "MAF sensor",
            "Vacuum hoses",
            "Fuel filter",
            "Intake gasket",
        ],
    },
    "P0043": {
        "code": "P0043",
        "title": "Heated Oxygen Sensor Heater Control Circuit Low",
        "description": "A low signal or control issue has been detected in the oxygen sensor heater circuit.",
        "severity": "Medium",
        "causes": [
            "Failed oxygen sensor heater",
            "Damaged wiring",
            "Connector issue",
            "Short to ground",
        ],
        "recommended_actions": [
            "Inspect oxygen sensor wiring and plug",
            "Check heater resistance",
            "Replace the affected sensor if faulty",
            "Inspect heat damage near the exhaust",
        ],
        "safe_to_drive": "Usually yes in the short term.",
        "estimated_cost": "AED 250 - AED 600",
        "spare_parts": [
            "Oxygen sensor",
            "Sensor connector",
            "Wiring repair kit",
        ],
    },
}


def _extract_json(text: str) -> Dict[str, Any]:
    text = text.strip()
    if text.startswith("{") and text.endswith("}"):
        return json.loads(text)

    match = re.search(r"(\{.*\})", text, re.S)
    if not match:
        raise ValueError("No JSON found in Gemini response")

    return json.loads(match.group(1))


def _fallback_fault(code: str) -> Dict[str, Any]:
    code = code.upper()
    if code in FAULT_DB:
        return FAULT_DB[code]

    return {
        "code": code,
        "title": f"Fault code {code}",
        "description": "No exact local rule-based explanation is available for this code.",
        "severity": "Unknown",
        "causes": ["Unknown until proper diagnosis"],
        "recommended_actions": [
            "Run a full diagnostic scan",
            "Check live sensor data",
            "Inspect symptoms before replacing parts",
        ],
        "safe_to_drive": "Depends on symptoms. Avoid driving if the engine misfires, overheats, or loses power.",
        "estimated_cost": "Unknown until diagnosis",
        "spare_parts": [],
    }


def explain_fault_with_ai(
    code: str,
    make: Optional[str] = None,
    model: Optional[str] = None,
    year: Optional[int] = None,
    engine: Optional[str] = None,
) -> Dict[str, Any]:
    client = _get_client()
    if client is None:
        print("Gemini fault explainer fallback: GEMINI_API_KEY not found")
        return _fallback_fault(code)

    prompt = f"""
You are an automotive diagnostic AI.

Explain OBD-II fault code: {code}

Vehicle:
Make: {make}
Model: {model}
Year: {year}
Engine: {engine}

Return JSON ONLY with exactly these keys:
{{
  "code": "...",
  "title": "...",
  "description": "...",
  "severity": "...",
  "causes": ["...", "..."],
  "recommended_actions": ["...", "..."],
  "safe_to_drive": "...",
  "estimated_cost": "...",
  "spare_parts": ["...", "..."]
}}

Guidelines:
- Keep the explanation practical and owner-friendly.
- Use UAE-style pricing in AED when possible.
- Do not add markdown.
- Do not add code fences.
"""

    try:
        response = client.models.generate_content(
            model="gemini-2.0-flash-001",
            contents=prompt,
        )
        data = _extract_json(response.text or "")

        return {
            "code": str(data.get("code", code)).upper(),
            "title": str(data.get("title", f"Fault code {code}")),
            "description": str(data.get("description", "No description available.")),
            "severity": str(data.get("severity", "Unknown")),
            "causes": [str(x) for x in data.get("causes", [])],
            "recommended_actions": [str(x) for x in data.get("recommended_actions", [])],
            "safe_to_drive": str(data.get("safe_to_drive", "Unknown")),
            "estimated_cost": str(data.get("estimated_cost", "Unknown")),
            "spare_parts": [str(x) for x in data.get("spare_parts", [])],
        }
    except Exception as exc:
        print(f"Gemini fault explainer fallback: {exc}")
        return _fallback_fault(code)