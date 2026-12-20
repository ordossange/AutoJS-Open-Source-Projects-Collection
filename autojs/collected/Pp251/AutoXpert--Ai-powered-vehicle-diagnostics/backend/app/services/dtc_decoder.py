from typing import List, Dict

DTC_DB: Dict[str, dict] = {
    "P0420": {
        "title": "Catalyst System Efficiency Below Threshold",
        "severity": "High",
        "short_description": "Catalytic converter performance is below expected efficiency.",
        "simple_explanation": (
            "Your car thinks the catalytic converter is not cleaning exhaust gases properly. "
            "This can happen because the catalytic converter is worn out, the oxygen sensors are "
            "giving bad readings, or there is an exhaust leak."
        ),
        "possible_causes": [
            "Catalytic converter is faulty or worn out",
            "Front or rear oxygen sensor is malfunctioning",
            "Exhaust leak near the catalytic converter or O2 sensor",
            "Engine misfire or fuel mixture problem damaging catalyst performance"
        ],
        "recommended_fixes": [
            "Inspect catalytic converter condition",
            "Check oxygen sensors and sensor wiring",
            "Inspect exhaust system for leaks",
            "Check for engine misfire or fuel trim issues"
        ],
        "safe_to_drive": "Drive short distances cautiously, but fix it soon. Long-term driving may damage emissions components and reduce efficiency.",
        "spare_parts": [
            "Catalytic converter",
            "Oxygen sensor",
            "Exhaust gasket"
        ],
        "estimated_cost_aed": "AED 1800 - AED 4500",
        "recommended_action": "Book a diagnostic inspection soon. Do not ignore it for long."
    },
    "P0171": {
        "title": "System Too Lean (Bank 1)",
        "severity": "Medium",
        "short_description": "The engine is getting too much air or not enough fuel.",
        "simple_explanation": (
            "Your engine is running lean, which means the air-fuel mixture has too much air and not enough fuel. "
            "This may be caused by a vacuum leak, dirty MAF sensor, weak fuel delivery, or intake issues."
        ),
        "possible_causes": [
            "Vacuum leak in intake system",
            "Dirty or faulty MAF sensor",
            "Weak fuel pump or clogged fuel injector",
            "Cracked intake hose"
        ],
        "recommended_fixes": [
            "Inspect intake hoses for cracks or leaks",
            "Clean or test the MAF sensor",
            "Check fuel pressure and injectors",
            "Inspect vacuum lines"
        ],
        "safe_to_drive": "Usually safe for short trips, but performance may suffer. Fix it soon to avoid bigger problems.",
        "spare_parts": [
            "MAF sensor",
            "Vacuum hose",
            "Fuel injector",
            "Air intake hose"
        ],
        "estimated_cost_aed": "AED 350 - AED 1200",
        "recommended_action": "Inspect intake and fuel system soon."
    },
    "P0128": {
        "title": "Coolant Thermostat Temperature Below Regulating Temperature",
        "severity": "Low",
        "short_description": "The engine is not warming up as quickly as expected.",
        "simple_explanation": (
            "The engine computer believes the engine is staying too cool for too long. "
            "This is commonly caused by a thermostat stuck open or an inaccurate coolant temperature sensor."
        ),
        "possible_causes": [
            "Thermostat stuck open",
            "Coolant temperature sensor issue",
            "Low coolant level",
            "Wiring issue to temperature sensor"
        ],
        "recommended_fixes": [
            "Inspect and replace thermostat if needed",
            "Check coolant level",
            "Test coolant temperature sensor",
            "Inspect temperature sensor wiring"
        ],
        "safe_to_drive": "Usually safe to drive for now, but fuel economy and heater performance may be affected.",
        "spare_parts": [
            "Thermostat",
            "Coolant temperature sensor",
            "Coolant"
        ],
        "estimated_cost_aed": "AED 250 - AED 900",
        "recommended_action": "Repair when practical, but it is not usually an emergency."
    }
}

def decode_dtcs(codes: List[str]) -> List[dict]:
    faults = []
    for code in codes:
        if code in DTC_DB:
            item = {
                "code": code,
                "title": DTC_DB[code]["title"],
                "severity": DTC_DB[code]["severity"],
                "explanation": DTC_DB[code]["simple_explanation"],
                "recommended_action": DTC_DB[code]["recommended_action"],
            }
        else:
            item = {
                "code": code,
                "title": "Unknown/Unmapped Code",
                "severity": "Unknown",
                "explanation": "This code is not mapped in the demo database yet.",
                "recommended_action": "Have the vehicle professionally inspected."
            }
        faults.append(item)
    return faults

def get_fault_details(code: str) -> dict:
    if code in DTC_DB:
        return {
            "code": code,
            **DTC_DB[code],
        }

    return {
        "code": code,
        "title": "Unknown/Unmapped Code",
        "severity": "Unknown",
        "short_description": "This code is not available in the current demo database.",
        "simple_explanation": "The app does not yet have a detailed explanation for this code.",
        "possible_causes": [
            "Manufacturer-specific issue",
            "Unsupported code in current demo"
        ],
        "recommended_fixes": [
            "Perform professional scan",
            "Check manufacturer service information"
        ],
        "safe_to_drive": "Use caution. If the vehicle runs badly or warning lights flash, stop driving.",
        "spare_parts": [],
        "estimated_cost_aed": "AED 0 - AED 0",
        "recommended_action": "Seek professional diagnosis if symptoms are severe."
    }