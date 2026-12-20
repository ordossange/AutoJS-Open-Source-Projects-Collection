import json
import os
from google import genai
from typing import List, Dict, Any

client = genai.Client(api_key=os.getenv("GEMINI_API_KEY") or os.getenv("OPENAI_API_KEY"))

def recommend_spare_parts(fault_code: str, vehicle_make: str, vehicle_model: str, vehicle_year: str) -> List[Dict[str, Any]]:
    """
    Use AI to recommend spare parts for a specific fault code and vehicle.
    """
    prompt = f"""
    Based on the OBD-II fault code {fault_code}, recommend the most likely spare parts that need replacement or inspection for a {vehicle_year} {vehicle_make} {vehicle_model}.

    For each recommended part, provide:
    - name: The part name
    - price_range: Estimated price range in AED (UAE Dirhams)
    - query: A search query for finding this part online (include vehicle make/model/year and "UAE" or "Dubai")

    Common OBD-II codes and typical fixes:
    - P0420: Catalyst System Efficiency Below Threshold → Usually catalytic converter, oxygen sensors
    - P0171: System Too Lean (Bank 1) → MAF sensor, vacuum leaks, fuel injectors, oxygen sensors
    - P0128: Coolant Thermostat Malfunction → Thermostat, coolant temperature sensor
    - P0300: Random/Multiple Cylinder Misfire → Spark plugs, ignition coils, fuel injectors
    - P0442: Evaporative Emission Control System Leak → Gas cap, purge valve, charcoal canister

    Provide 3-5 most relevant spare parts. Format as JSON array with objects containing name, price_range, query.
    """

    try:
        response = client.models.generate_content(
            model="gemini-2.0-flash-001",
            contents=prompt,
            temperature=0.2,
            max_output_tokens=500,
        )

        result = (response.text or "").strip()
        parts = json.loads(result)

        # Ensure each part has the required fields
        for part in parts:
            if 'name' not in part:
                part['name'] = 'Unknown Part'
            if 'price_range' not in part:
                part['price_range'] = 'AED 100 - AED 500'
            if 'query' not in part:
                part['query'] = f"{vehicle_make} {vehicle_model} {part.get('name', 'spare part')} UAE"

        return parts[:5]  # Limit to 5 parts

    except Exception as e:
        print(f"Gemini spare parts recommendation failed: {e}")
        # Fallback to basic recommendations
        return get_fallback_spare_parts(fault_code, vehicle_make, vehicle_model, vehicle_year)

def get_fallback_spare_parts(fault_code: str, make: str, model: str, year: str) -> List[Dict[str, Any]]:
    """
    Basic fallback spare parts based on fault code.
    """
    base_query = f"{year} {make} {model}"

    fallbacks = {
        'P0420': [
            {"name": "Catalytic Converter", "price_range": "AED 1800 - AED 4000", "query": f"{base_query} catalytic converter UAE"},
            {"name": "Oxygen Sensor", "price_range": "AED 250 - AED 900", "query": f"{base_query} oxygen sensor UAE"},
        ],
        'P0171': [
            {"name": "MAF Sensor", "price_range": "AED 250 - AED 850", "query": f"{base_query} MAF sensor UAE"},
            {"name": "Fuel Injector", "price_range": "AED 350 - AED 1200", "query": f"{base_query} fuel injector UAE"},
        ],
        'P0128': [
            {"name": "Thermostat", "price_range": "AED 180 - AED 650", "query": f"{base_query} thermostat UAE"},
            {"name": "Coolant Temperature Sensor", "price_range": "AED 80 - AED 300", "query": f"{base_query} coolant temperature sensor UAE"},
        ],
    }

    return fallbacks.get(fault_code, [
        {"name": "Diagnostic Replacement Part", "price_range": "AED 100 - AED 500", "query": f"{base_query} spare parts UAE"}
    ])