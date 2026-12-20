import json
import os
from google import genai
from typing import Dict, Optional

client = genai.Client(api_key=os.getenv("GEMINI_API_KEY") or os.getenv("OPENAI_API_KEY"))

def decode_vin_with_ai(vin: str) -> Dict[str, str]:
    """
    Use AI to decode VIN and extract vehicle information.
    """
    if not vin or len(vin) < 17:
        return {
            "vin": vin,
            "make": "Unknown",
            "model": "Unknown",
            "year": "Unknown",
            "engine": "Unknown",
            "transmission": "Unknown"
        }

    prompt = f"""
    Decode this Vehicle Identification Number (VIN): {vin}

    Extract the following information:
    - Make/Manufacturer
    - Model
    - Year
    - Engine type/size
    - Transmission type

    VIN decoding rules:
    - Position 1-3: World Manufacturer Identifier (WMI)
    - Position 4-8: Vehicle Descriptor Section (VDS)
    - Position 9: Check digit
    - Position 10: Model year
    - Position 11: Assembly plant
    - Position 12-17: Serial number

    Common WMI codes:
    - 1G1: Chevrolet
    - 1FA: Ford
    - 1HG: Honda Accord
    - 2HG: Honda Civic
    - JM1: Mazda
    - WBA: BMW 3 Series
    - WBS: BMW M Series
    - 5UX: BMW X Series
    - 1C4: Jeep
    - 4T1: Toyota Camry
    - 5YJ: Tesla Model 3
    - WDB: Mercedes-Benz

    Model year codes (position 10):
    - A=2010, B=2011, C=2012, D=2013, E=2014, F=2015, G=2016, H=2017, J=2018, K=2019, L=2020, M=2021, N=2022, P=2023, R=2024, S=2025, T=2026, V=2027, W=2028, X=2029, Y=2030
    - 1=2001, 2=2002, 3=2003, 4=2004, 5=2005, 6=2006, 7=2007, 8=2008, 9=2009, 0=2000

    Provide the decoded information in JSON format with keys: make, model, year, engine, transmission
    """

    try:
        response = client.models.generate_content(
            model="gemini-2.0-flash-001",
            contents=prompt,
            temperature=0.1,
            max_output_tokens=200,
        )

        result = (response.text or "").strip()
        decoded = json.loads(result)

        return {
            "vin": vin,
            "make": decoded.get("make", "Unknown"),
            "model": decoded.get("model", "Unknown"),
            "year": decoded.get("year", "Unknown"),
            "engine": decoded.get("engine", "Unknown"),
            "transmission": decoded.get("transmission", "Unknown")
        }

    except Exception as e:
        print(f"Gemini VIN decoding failed: {e}")
        # Fallback to basic decoding
        return decode_vin_basic(vin)

def decode_vin_basic(vin: str) -> Dict[str, str]:
    """
    Basic VIN decoding using static maps (fallback).
    """
    if not vin or len(vin) < 10:
        return {
            "vin": vin,
            "make": "Unknown",
            "model": "Unknown",
            "year": "Unknown",
            "engine": "Unknown",
            "transmission": "Unknown"
        }

    year_code = vin[9] if len(vin) > 9 else ''
    year_map = {
        'A': '2010', 'B': '2011', 'C': '2012', 'D': '2013', 'E': '2014',
        'F': '2015', 'G': '2016', 'H': '2017', 'J': '2018', 'K': '2019',
        'L': '2020', 'M': '2021', 'N': '2022', 'P': '2023', 'R': '2024',
        'S': '2025', 'T': '2026', 'V': '2027', 'W': '2028', 'X': '2029',
        'Y': '2030', '1': '2001', '2': '2002', '3': '2003', '4': '2004',
        '5': '2005', '6': '2006', '7': '2007', '8': '2008', '9': '2009', '0': '2000'
    }
    year = year_map.get(year_code, 'Unknown')

    wmi = vin[:3] if len(vin) >= 3 else ''
    wmi_map = {
        '1G1': 'Chevrolet', '1FA': 'Ford', '1HG': 'Honda', '2HG': 'Honda',
        'JM1': 'Mazda', 'WBA': 'BMW', 'WBS': 'BMW', '5UX': 'BMW',
        '1C4': 'Jeep', '4T1': 'Toyota', '5YJ': 'Tesla', 'WDB': 'Mercedes-Benz'
    }
    make = wmi_map.get(wmi, wmi_map.get(vin[:2], 'Unknown'))

    model_map = {
        'WBS': 'M Series', 'WBA': '3 Series', '1HG': 'Accord', '2HG': 'Civic',
        '1FA': 'F-150', '4T1': 'Camry', '5YJ': 'Model 3', 'WDB': 'C-Class'
    }
    model = model_map.get(wmi, make)

    return {
        "vin": vin,
        "make": make,
        "model": model,
        "year": year,
        "engine": "Unknown",
        "transmission": "Unknown"
    }