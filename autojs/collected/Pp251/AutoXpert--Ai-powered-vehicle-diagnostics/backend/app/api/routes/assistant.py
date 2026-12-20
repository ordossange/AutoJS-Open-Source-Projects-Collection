import json
import os
import re
from typing import Optional, Dict, Any, List

from fastapi import APIRouter
from pydantic import BaseModel
from google import genai


router = APIRouter(prefix="/assistant", tags=["assistant"])


def _get_client() -> Optional[genai.Client]:
    api_key = os.getenv("GEMINI_API_KEY")
    if not api_key:
        return None
    return genai.Client(api_key=api_key)


class ChatRequest(BaseModel):
    message: str
    fault_code: Optional[str] = None
    fault_title: Optional[str] = None
    fault_description: Optional[str] = None
    live_data: Dict[str, Any] = {}


class ChatResponse(BaseModel):
    summary: str
    severity: str
    safe_to_drive: str
    likely_causes: List[str]
    recommended_actions: List[str]
    estimated_cost: str
    garage_advice: str


FAULT_DB = {
    "P0420": {
        "summary": "P0420 means catalyst system efficiency is below threshold. This usually points to catalytic converter performance issues or oxygen sensor-related readings.",
        "severity": "Medium",
        "safe_to_drive": "Usually yes, for short distances",
        "likely_causes": [
            "Weak or failing catalytic converter",
            "Faulty upstream or downstream oxygen sensor",
            "Exhaust leak",
            "Engine running rich or lean",
        ],
        "recommended_actions": [
            "Inspect oxygen sensor readings",
            "Check exhaust system for leaks",
            "Verify fuel trims and engine condition",
            "Get a diagnostic inspection before replacing parts",
        ],
        "estimated_cost": "AED 450 - AED 2500",
        "garage_advice": "Visit a diagnostic garage if the check engine light stays on or fuel economy drops.",
    },
    "P0043": {
        "summary": "P0043 points to a low signal or control issue in the heated oxygen sensor heater circuit, usually Bank 1 Sensor 3.",
        "severity": "Medium",
        "safe_to_drive": "Usually yes, short term",
        "likely_causes": [
            "Faulty oxygen sensor heater",
            "Damaged wiring or connector",
            "Short to ground in the heater circuit",
            "Exhaust-side sensor failure",
        ],
        "recommended_actions": [
            "Inspect oxygen sensor wiring and plug",
            "Check sensor heater resistance",
            "Replace the affected oxygen sensor if faulty",
            "Inspect for wiring damage near the exhaust",
        ],
        "estimated_cost": "AED 250 - AED 600",
        "garage_advice": "Repair should not be delayed too long because emissions and fuel economy may be affected.",
    },
    "P0171": {
        "summary": "P0171 means the engine is running too lean on Bank 1, which usually means too much air or not enough fuel.",
        "severity": "Medium",
        "safe_to_drive": "Usually yes, but not ideal for long-term driving",
        "likely_causes": [
            "Vacuum leak",
            "Dirty or failing mass air flow sensor",
            "Weak fuel delivery",
            "Unmetered air entering intake",
        ],
        "recommended_actions": [
            "Inspect intake and vacuum lines for leaks",
            "Check mass air flow sensor readings",
            "Check fuel pressure and fuel trims",
            "Inspect for intake gasket leaks",
        ],
        "estimated_cost": "AED 150 - AED 900",
        "garage_advice": "Visit a garage if idle is rough, fuel economy drops, or the engine hesitates.",
    },
}


def extract_fault_code(text: str) -> Optional[str]:
    match = re.search(r"\b([PBCU]\d{4})\b", text.upper())
    return match.group(1) if match else None


def is_safe_to_drive_question(text: str) -> bool:
    keywords = [
        "safe to drive",
        "can i drive",
        "can i still drive",
        "drive with this",
        "is it safe",
        "ok to drive",
    ]
    return any(k in text for k in keywords)


def is_meaning_question(text: str) -> bool:
    keywords = [
        "what does",
        "explain",
        "meaning",
        "what is",
        "what does this code mean",
    ]
    return any(k in text for k in keywords)


def is_oxygen_sensor_question(text: str) -> bool:
    keywords = [
        "oxygen sensor",
        "o2 sensor",
        "sensor heater",
    ]
    return any(k in text for k in keywords)


def build_fault_response(code: str) -> ChatResponse:
    fault = FAULT_DB[code]
    return ChatResponse(
        summary=fault["summary"],
        severity=fault["severity"],
        safe_to_drive=fault["safe_to_drive"],
        likely_causes=fault["likely_causes"],
        recommended_actions=fault["recommended_actions"],
        estimated_cost=fault["estimated_cost"],
        garage_advice=fault["garage_advice"],
    )


def build_rule_based_answer(req: ChatRequest) -> ChatResponse:
    text = req.message.lower().strip()
    detected_code = req.fault_code.upper() if req.fault_code else extract_fault_code(req.message)

    if detected_code and detected_code in FAULT_DB:
        return build_fault_response(detected_code)

    if is_safe_to_drive_question(text):
        return ChatResponse(
            summary="Driving safety depends on the exact fault code and whether the engine is overheating, misfiring, or losing power.",
            severity="Unknown",
            safe_to_drive="Need exact fault code to confirm",
            likely_causes=["Fault code not provided"],
            recommended_actions=[
                "Share the fault code",
                "Check whether the engine is overheating",
                "Stop driving if the vehicle shakes badly or loses power",
            ],
            estimated_cost="Unknown until diagnosis",
            garage_advice="If the car misfires, overheats, or flashes the check engine light, visit a garage immediately.",
        )

    if is_oxygen_sensor_question(text):
        return ChatResponse(
            summary="Oxygen sensor faults usually affect emissions, fuel trims, and fuel economy. Heater circuit faults often point to wiring, connector, or sensor failure.",
            severity="Medium",
            safe_to_drive="Usually yes, short term",
            likely_causes=[
                "Failed oxygen sensor",
                "Heater circuit problem",
                "Damaged wiring",
                "Exhaust leak affecting readings",
            ],
            recommended_actions=[
                "Scan for exact fault code",
                "Inspect sensor wiring and connector",
                "Check live O2 readings if available",
                "Replace sensor only after confirming failure",
            ],
            estimated_cost="AED 200 - AED 900",
            garage_advice="A diagnostic garage can confirm whether the issue is the sensor, wiring, or exhaust-related.",
        )

    if is_meaning_question(text):
        return ChatResponse(
            summary="I can explain any diagnostic fault code, but I need the exact code such as P0420 or P0043.",
            severity="Info",
            safe_to_drive="Need exact fault code",
            likely_causes=["Fault code not included in the question"],
            recommended_actions=[
                "Send the exact code",
                "Example: Explain P0420",
            ],
            estimated_cost="Not available yet",
            garage_advice="Once you share the code, I can explain it properly.",
        )

    return ChatResponse(
        summary="I can help explain fault codes, repair urgency, likely causes, safe-to-drive status, and next steps.",
        severity="Info",
        safe_to_drive="Need more details",
        likely_causes=["Insufficient diagnostic context"],
        recommended_actions=[
            "Share the exact fault code",
            "Describe the symptom",
            "Provide live data if available",
        ],
        estimated_cost="Not available yet",
        garage_advice="Send a code like P0420 or describe the issue clearly.",
    )


def _build_gemini_prompt(req: ChatRequest) -> str:
    parts = [
        "You are AutoXpert AI, a professional automotive diagnostics assistant.",
        "Return valid JSON only.",
        "Use exactly these keys:",
        "summary, severity, safe_to_drive, likely_causes, recommended_actions, estimated_cost, garage_advice",
        "Do not use markdown. Do not wrap the response in code fences.",
        f"User question: {req.message}",
    ]

    if req.fault_code:
        parts.append(f"Fault code: {req.fault_code}")
    if req.fault_title:
        parts.append(f"Fault title: {req.fault_title}")
    if req.fault_description:
        parts.append(f"Fault description: {req.fault_description}")
    if req.live_data:
        parts.append(f"Live data: {json.dumps(req.live_data)}")

    return "\n".join(parts)


def _extract_json(text: str) -> Dict[str, Any]:
    text = text.strip()
    if text.startswith("{") and text.endswith("}"):
        return json.loads(text)

    match = re.search(r"(\{.*\})", text, re.S)
    if not match:
        raise ValueError("No JSON object found in Gemini response")

    return json.loads(match.group(1))


def build_gemini_assistant_answer(req: ChatRequest) -> ChatResponse:
    client = _get_client()
    if client is None:
        print("Gemini assistant fallback: GEMINI_API_KEY not found")
        return build_rule_based_answer(req)

    try:
        response = client.models.generate_content(
            model="gemini-2.0-flash-001",
            contents=_build_gemini_prompt(req),
        )
        content = response.text or ""
        data = _extract_json(content)

        return ChatResponse(
            summary=str(data.get("summary", "No summary available")),
            severity=str(data.get("severity", "Unknown")),
            safe_to_drive=str(data.get("safe_to_drive", "Unknown")),
            likely_causes=[str(x) for x in data.get("likely_causes", [])],
            recommended_actions=[str(x) for x in data.get("recommended_actions", [])],
            estimated_cost=str(data.get("estimated_cost", "Unknown")),
            garage_advice=str(
                data.get("garage_advice", "Professional inspection recommended")
            ),
        )
    except Exception as exc:
        print(f"Gemini assistant fallback: {exc}")
        return build_rule_based_answer(req)


@router.post("/chat", response_model=ChatResponse)
def chat_assistant(req: ChatRequest):
    return build_gemini_assistant_answer(req)